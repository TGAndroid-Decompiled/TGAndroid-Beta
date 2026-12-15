package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ejb extends vy0 implements nv7 {
    public final int h1;
    public ArrayList i1;
    public final TLRPC.InputPeer j1;
    public final dg9 k1;
    public final djb l1;
    public final TextView m1;

    public ejb(Context context, final int i, boolean z, TLRPC.InputPeer inputPeer, final xmc xmcVar, final yxb yxbVar) {
        super(1, yxbVar, context, false);
        int i2;
        G();
        lj7.s1(i).O1().T();
        this.h1 = i;
        this.i1 = lj7.s1(i).O1().T;
        this.j1 = inputPeer;
        this.b = new bjb(this, context, yxbVar);
        dg9 dg9Var = new dg9(context, yxbVar);
        this.k1 = dg9Var;
        int i3 = this.s0;
        dg9Var.setPadding(i3, 0, i3, 0);
        djb djbVar = new djb(this);
        this.l1 = djbVar;
        dg9Var.setAdapter(djbVar);
        dg9Var.setLayoutManager(new nb6());
        this.b.addView(dg9Var, h3f.e(-1, -1, 119));
        dg9Var.setOnItemClickListener(new rf9() {
            @Override
            public final void c(int i4, View view) {
                if (i4 <= 1) {
                    return;
                }
                ejb ejbVar = ejb.this;
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) ejbVar.i1.get(i4 - 2);
                int i5 = (inputPeer2.channel_id > 0L ? 1 : (inputPeer2.channel_id == 0L ? 0 : -1));
                xmc xmcVar2 = xmcVar;
                if (i5 == 0 && inputPeer2.chat_id == 0) {
                    xmcVar2.a(inputPeer2);
                    ejbVar.dismiss();
                    return;
                }
                Context context2 = ejbVar.getContext();
                yxb yxbVar2 = yxbVar;
                de deVar = new de(3, yxbVar2, context2);
                deVar.r(200L);
                lj7.s1(i).O1().j(si3.m(inputPeer2), new xt7(deVar, xmcVar2, inputPeer2, (byte) 13), true, yxbVar2);
                ejbVar.dismiss();
            }
        });
        dg9Var.setOnScrollListener(new cjb(this));
        TextView textView = new TextView(getContext());
        this.m1 = textView;
        ezb.X(textView, cyb.A6, yxbVar);
        textView.setTextSize(1, 20.0f);
        textView.setPadding(bm.M(22.0f) + this.s0, bm.M(2.0f), bm.M(22.0f) + this.s0, bm.M(14.0f));
        ezb.h(cyb.b5, yxbVar, textView);
        textView.setTypeface(bm.o());
        if (z) {
            i2 = 2131744074;
        } else {
            i2 = 2131744075;
        }
        textView.setText(hi6.M0(i2, null));
        this.b.addView(textView, h3f.c(-2.0f, -1));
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
        if (i == rv7.f3) {
            this.i1 = lj7.s1(this.h1).O1().T;
            this.l1.f();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rv7.f(this.h1).b(this, rv7.f3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rv7.f(this.h1).n(this, rv7.f3);
    }

    public final float y0() {
        int T;
        float measuredHeight = this.b.getMeasuredHeight();
        int i = 0;
        while (true) {
            dg9 dg9Var = this.k1;
            if (i < dg9Var.getChildCount()) {
                View childAt = dg9Var.getChildAt(i);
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
