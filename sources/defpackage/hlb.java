package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class hlb extends ry0 implements tw7 {
    public final int h1;
    public ArrayList i1;
    public final TLRPC.InputPeer j1;
    public final bi9 k1;
    public final glb l1;
    public final TextView m1;

    public hlb(Context context, final int i, boolean z, TLRPC.InputPeer inputPeer, final cqc cqcVar, final k0c k0cVar) {
        super(1, k0cVar, context, false);
        int i2;
        F();
        pk7.u1(i).Q1().T();
        this.h1 = i;
        this.i1 = pk7.u1(i).Q1().T;
        this.j1 = inputPeer;
        this.b = new elb(this, context, k0cVar);
        bi9 bi9Var = new bi9(context, k0cVar);
        this.k1 = bi9Var;
        int i3 = this.s0;
        bi9Var.setPadding(i3, 0, i3, 0);
        glb glbVar = new glb(this);
        this.l1 = glbVar;
        bi9Var.setAdapter(glbVar);
        bi9Var.setLayoutManager(new cc6());
        this.b.addView(bi9Var, n6f.e(-1, -1, 119));
        bi9Var.setOnItemClickListener(new ph9() {
            @Override
            public final void e(int i4, View view) {
                if (i4 <= 1) {
                    return;
                }
                hlb hlbVar = hlb.this;
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) hlbVar.i1.get(i4 - 2);
                int i5 = (inputPeer2.channel_id > 0L ? 1 : (inputPeer2.channel_id == 0L ? 0 : -1));
                cqc cqcVar2 = cqcVar;
                if (i5 == 0 && inputPeer2.chat_id == 0) {
                    cqcVar2.a(inputPeer2);
                    hlbVar.dismiss();
                    return;
                }
                Context context2 = hlbVar.getContext();
                k0c k0cVar2 = k0cVar;
                de deVar = new de(3, k0cVar2, context2);
                deVar.r(200L);
                pk7.u1(i).Q1().j(qi3.m(inputPeer2), new dv7(deVar, cqcVar2, inputPeer2, (byte) 16), true, k0cVar2);
                hlbVar.dismiss();
            }
        });
        bi9Var.setOnScrollListener(new flb(this));
        TextView textView = new TextView(getContext());
        this.m1 = textView;
        r1c.X(textView, p0c.A6, k0cVar);
        textView.setTextSize(1, 20.0f);
        textView.setPadding(bm.M(22.0f) + this.s0, bm.M(2.0f), bm.M(22.0f) + this.s0, bm.M(14.0f));
        r1c.h(p0c.b5, k0cVar, textView);
        textView.setTypeface(bm.o());
        if (z) {
            i2 = 2131743995;
        } else {
            i2 = 2131743996;
        }
        textView.setText(wi6.M0(i2, null));
        this.b.addView(textView, n6f.c(-2.0f, -1));
    }

    @Override
    public final boolean A() {
        if (z0() > ((int) (bm.q.y * 0.5f))) {
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.f3) {
            this.i1 = pk7.u1(this.h1).Q1().T;
            this.l1.f();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw7.f(this.h1).b(this, xw7.f3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.f(this.h1).n(this, xw7.f3);
    }

    public final float z0() {
        int U;
        float measuredHeight = this.b.getMeasuredHeight();
        int i = 0;
        while (true) {
            bi9 bi9Var = this.k1;
            if (i < bi9Var.getChildCount()) {
                View childAt = bi9Var.getChildAt(i);
                if (childAt != null && (U = RecyclerView.U(childAt)) != -1 && U > 0) {
                    measuredHeight = Math.min(bm.V1(measuredHeight, childAt.getY(), childAt.getAlpha()), measuredHeight);
                }
                i++;
            } else {
                return measuredHeight;
            }
        }
    }
}
