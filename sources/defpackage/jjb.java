package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class jjb extends vy0 implements qv7 {
    public final int h1;
    public ArrayList i1;
    public final TLRPC.InputPeer j1;
    public final gg9 k1;
    public final ijb l1;
    public final TextView m1;

    public jjb(Context context, final int i, boolean z, TLRPC.InputPeer inputPeer, final cnc cncVar, final cyb cybVar) {
        super(1, cybVar, context, false);
        int i2;
        G();
        oj7.s1(i).O1().T();
        this.h1 = i;
        this.i1 = oj7.s1(i).O1().T;
        this.j1 = inputPeer;
        this.b = new gjb(this, context, cybVar);
        gg9 gg9Var = new gg9(context, cybVar);
        this.k1 = gg9Var;
        int i3 = this.s0;
        gg9Var.setPadding(i3, 0, i3, 0);
        ijb ijbVar = new ijb(this);
        this.l1 = ijbVar;
        gg9Var.setAdapter(ijbVar);
        gg9Var.setLayoutManager(new qb6());
        this.b.addView(gg9Var, l3f.e(-1, -1, 119));
        gg9Var.setOnItemClickListener(new uf9() {
            @Override
            public final void c(int i4, View view) {
                if (i4 <= 1) {
                    return;
                }
                jjb jjbVar = jjb.this;
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) jjbVar.i1.get(i4 - 2);
                int i5 = (inputPeer2.channel_id > 0L ? 1 : (inputPeer2.channel_id == 0L ? 0 : -1));
                cnc cncVar2 = cncVar;
                if (i5 == 0 && inputPeer2.chat_id == 0) {
                    cncVar2.a(inputPeer2);
                    jjbVar.dismiss();
                    return;
                }
                Context context2 = jjbVar.getContext();
                cyb cybVar2 = cybVar;
                de deVar = new de(3, cybVar2, context2);
                deVar.r(200L);
                oj7.s1(i).O1().j(si3.m(inputPeer2), new au7(deVar, cncVar2, inputPeer2, (byte) 13), true, cybVar2);
                jjbVar.dismiss();
            }
        });
        gg9Var.setOnScrollListener(new hjb(this));
        TextView textView = new TextView(getContext());
        this.m1 = textView;
        izb.X(textView, gyb.A6, cybVar);
        textView.setTextSize(1, 20.0f);
        textView.setPadding(bm.M(22.0f) + this.s0, bm.M(2.0f), bm.M(22.0f) + this.s0, bm.M(14.0f));
        izb.h(gyb.b5, cybVar, textView);
        textView.setTypeface(bm.o());
        if (z) {
            i2 = 2131744074;
        } else {
            i2 = 2131744075;
        }
        textView.setText(ki6.M0(i2, null));
        this.b.addView(textView, l3f.c(-2.0f, -1));
    }

    @Override
    public final boolean A() {
        if (y0() > ((int) (bm.q.y * 0.5f))) {
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.f3) {
            this.i1 = oj7.s1(this.h1).O1().T;
            this.l1.f();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uv7.f(this.h1).b(this, uv7.f3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uv7.f(this.h1).n(this, uv7.f3);
    }

    public final float y0() {
        int T;
        float measuredHeight = this.b.getMeasuredHeight();
        int i = 0;
        while (true) {
            gg9 gg9Var = this.k1;
            if (i < gg9Var.getChildCount()) {
                View childAt = gg9Var.getChildAt(i);
                if (childAt != null && (T = RecyclerView.T(childAt)) != -1 && T > 0) {
                    measuredHeight = Math.min(bm.U1(measuredHeight, childAt.getY(), childAt.getAlpha()), measuredHeight);
                }
                i++;
            } else {
                return measuredHeight;
            }
        }
    }
}
