package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class hjb extends vy0 implements ov7 {
    public final int h1;
    public ArrayList i1;
    public final TLRPC.InputPeer j1;
    public final eg9 k1;
    public final gjb l1;
    public final TextView m1;

    public hjb(Context context, final int i, boolean z, TLRPC.InputPeer inputPeer, final zmc zmcVar, final ayb aybVar) {
        super(1, aybVar, context, false);
        int i2;
        G();
        mj7.s1(i).O1().T();
        this.h1 = i;
        this.i1 = mj7.s1(i).O1().T;
        this.j1 = inputPeer;
        this.b = new ejb(this, context, aybVar);
        eg9 eg9Var = new eg9(context, aybVar);
        this.k1 = eg9Var;
        int i3 = this.s0;
        eg9Var.setPadding(i3, 0, i3, 0);
        gjb gjbVar = new gjb(this);
        this.l1 = gjbVar;
        eg9Var.setAdapter(gjbVar);
        eg9Var.setLayoutManager(new ob6());
        this.b.addView(eg9Var, j3f.e(-1, -1, 119));
        eg9Var.setOnItemClickListener(new sf9() {
            @Override
            public final void c(int i4, View view) {
                if (i4 <= 1) {
                    return;
                }
                hjb hjbVar = hjb.this;
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) hjbVar.i1.get(i4 - 2);
                int i5 = (inputPeer2.channel_id > 0L ? 1 : (inputPeer2.channel_id == 0L ? 0 : -1));
                zmc zmcVar2 = zmcVar;
                if (i5 == 0 && inputPeer2.chat_id == 0) {
                    zmcVar2.a(inputPeer2);
                    hjbVar.dismiss();
                    return;
                }
                Context context2 = hjbVar.getContext();
                ayb aybVar2 = aybVar;
                de deVar = new de(3, aybVar2, context2);
                deVar.r(200L);
                mj7.s1(i).O1().j(si3.m(inputPeer2), new yt7(deVar, zmcVar2, inputPeer2, (byte) 13), true, aybVar2);
                hjbVar.dismiss();
            }
        });
        eg9Var.setOnScrollListener(new fjb(this));
        TextView textView = new TextView(getContext());
        this.m1 = textView;
        gzb.X(textView, eyb.A6, aybVar);
        textView.setTextSize(1, 20.0f);
        textView.setPadding(bm.M(22.0f) + this.s0, bm.M(2.0f), bm.M(22.0f) + this.s0, bm.M(14.0f));
        gzb.h(eyb.b5, aybVar, textView);
        textView.setTypeface(bm.o());
        if (z) {
            i2 = 2131744074;
        } else {
            i2 = 2131744075;
        }
        textView.setText(ii6.M0(i2, null));
        this.b.addView(textView, j3f.c(-2.0f, -1));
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
        if (i == sv7.f3) {
            this.i1 = mj7.s1(this.h1).O1().T;
            this.l1.f();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        sv7.f(this.h1).b(this, sv7.f3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sv7.f(this.h1).n(this, sv7.f3);
    }

    public final float y0() {
        int T;
        float measuredHeight = this.b.getMeasuredHeight();
        int i = 0;
        while (true) {
            eg9 eg9Var = this.k1;
            if (i < eg9Var.getChildCount()) {
                View childAt = eg9Var.getChildAt(i);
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
