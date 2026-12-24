package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class dtb extends i01 implements f38 {
    public final int k1;
    public ArrayList l1;
    public final TLRPC.InputPeer m1;
    public final uo9 n1;
    public final ctb o1;
    public final TextView p1;

    public dtb(Context context, final int i, boolean z, TLRPC.InputPeer inputPeer, final kyc kycVar, final h8c h8cVar) {
        super(1, h8cVar, context, false);
        int i2;
        E();
        pq7.v1(i).R1().T();
        this.k1 = i;
        this.l1 = pq7.v1(i).R1().T;
        this.m1 = inputPeer;
        this.b = new atb(this, context, h8cVar);
        uo9 uo9Var = new uo9(context, h8cVar);
        this.n1 = uo9Var;
        int i3 = this.v0;
        uo9Var.setPadding(i3, 0, i3, 0);
        ctb ctbVar = new ctb(this);
        this.o1 = ctbVar;
        uo9Var.setAdapter(ctbVar);
        uo9Var.setLayoutManager(new di6());
        this.b.addView(uo9Var, mgf.e(-1, -1, 119));
        uo9Var.setOnItemClickListener(new io9() {
            @Override
            public final void d(int i4, View view) {
                if (i4 <= 1) {
                    return;
                }
                dtb dtbVar = dtb.this;
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) dtbVar.l1.get(i4 - 2);
                int i5 = (inputPeer2.channel_id > 0L ? 1 : (inputPeer2.channel_id == 0L ? 0 : -1));
                kyc kycVar2 = kycVar;
                if (i5 == 0 && inputPeer2.chat_id == 0) {
                    kycVar2.a(inputPeer2);
                    dtbVar.dismiss();
                    return;
                }
                Context context2 = dtbVar.getContext();
                h8c h8cVar2 = h8cVar;
                ef efVar = new ef(3, h8cVar2, context2);
                efVar.r(200L);
                pq7.v1(i).R1().j(km3.m(inputPeer2), new n18(efVar, kycVar2, inputPeer2, (byte) 16), true, h8cVar2);
                dtbVar.dismiss();
            }
        });
        uo9Var.setOnScrollListener(new btb(this));
        TextView textView = new TextView(getContext());
        this.p1 = textView;
        n9c.X(textView, l8c.A6, h8cVar);
        textView.setTextSize(1, 20.0f);
        textView.setPadding(cn.M(22.0f) + this.v0, cn.M(2.0f), cn.M(22.0f) + this.v0, cn.M(14.0f));
        n9c.h(l8c.b5, h8cVar, textView);
        textView.setTypeface(cn.o());
        if (z) {
            i2 = 2131743964;
        } else {
            i2 = 2131743965;
        }
        textView.setText(xo6.M0(i2, null));
        this.b.addView(textView, mgf.c(-2.0f, -1));
    }

    @Override
    public final boolean A() {
        if (z0() > ((int) (cn.q.y * 0.5f))) {
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.f3) {
            this.l1 = pq7.v1(this.k1).R1().T;
            this.o1.f();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        j38.f(this.k1).b(this, j38.f3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.f(this.k1).n(this, j38.f3);
    }

    public final float z0() {
        int U;
        float measuredHeight = this.b.getMeasuredHeight();
        int i = 0;
        while (true) {
            uo9 uo9Var = this.n1;
            if (i < uo9Var.getChildCount()) {
                View childAt = uo9Var.getChildAt(i);
                if (childAt != null && (U = RecyclerView.U(childAt)) != -1 && U > 0) {
                    measuredHeight = Math.min(cn.V1(measuredHeight, childAt.getY(), childAt.getAlpha()), measuredHeight);
                }
                i++;
            } else {
                return measuredHeight;
            }
        }
    }
}
