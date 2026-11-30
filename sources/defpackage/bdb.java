package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class bdb extends nx0 implements hq7 {
    public final int l1;
    public ArrayList m1;
    public final TLRPC.InputPeer n1;
    public final ra9 o1;
    public final adb p1;
    public final TextView q1;

    public bdb(Context context, final int i, boolean z, TLRPC.InputPeer inputPeer, final ngc ngcVar, final trb trbVar) {
        super(1, trbVar, context, false);
        int i2;
        J();
        ef7.s1(i).O1().T();
        this.l1 = i;
        this.m1 = ef7.s1(i).O1().T;
        this.n1 = inputPeer;
        this.b = new ycb(this, context, trbVar);
        ra9 ra9Var = new ra9(context, trbVar);
        this.o1 = ra9Var;
        int i3 = this.u0;
        ra9Var.setPadding(i3, 0, i3, 0);
        adb adbVar = new adb(this);
        this.p1 = adbVar;
        ra9Var.setAdapter(adbVar);
        ra9Var.setLayoutManager(new e76());
        this.b.addView(ra9Var, rwe.e(-1, -1, 119));
        ra9Var.setOnItemClickListener(new fa9() {
            @Override
            public final void d(int i4, View view) {
                if (i4 <= 1) {
                    return;
                }
                bdb bdbVar = bdb.this;
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) bdbVar.m1.get(i4 - 2);
                int i5 = (inputPeer2.channel_id > 0L ? 1 : (inputPeer2.channel_id == 0L ? 0 : -1));
                ngc ngcVar2 = ngcVar;
                if (i5 == 0 && inputPeer2.chat_id == 0) {
                    ngcVar2.a(inputPeer2);
                    bdbVar.dismiss();
                    return;
                }
                Context context2 = bdbVar.getContext();
                trb trbVar2 = trbVar;
                id idVar = new id(3, trbVar2, context2);
                idVar.q(200L);
                ef7.s1(i).O1().j(ig3.m(inputPeer2), new jp7(idVar, ngcVar2, inputPeer2, (byte) 13), true, trbVar2);
                bdbVar.dismiss();
            }
        });
        ra9Var.setOnScrollListener(new zcb(this));
        TextView textView = new TextView(getContext());
        this.q1 = textView;
        vsb.X(textView, xrb.G6, trbVar);
        textView.setTextSize(1, 20.0f);
        textView.setPadding(hl.M(22.0f) + this.u0, hl.M(2.0f), hl.M(22.0f) + this.u0, hl.M(14.0f));
        vsb.h(xrb.h5, trbVar, textView);
        textView.setTypeface(hl.o());
        if (z) {
            i2 = 2131744163;
        } else {
            i2 = 2131744164;
        }
        textView.setText(xd6.M0(i2, null));
        this.b.addView(textView, rwe.c(-2.0f, -1));
    }

    @Override
    public final boolean D() {
        if (E0() > ((int) (hl.q.y * 0.5f))) {
            return true;
        }
        return false;
    }

    public final float E0() {
        int S;
        float measuredHeight = this.b.getMeasuredHeight();
        int i = 0;
        while (true) {
            ra9 ra9Var = this.o1;
            if (i < ra9Var.getChildCount()) {
                View childAt = ra9Var.getChildAt(i);
                if (childAt != null && (S = RecyclerView.S(childAt)) != -1 && S > 0) {
                    measuredHeight = Math.min(hl.S1(measuredHeight, childAt.getY(), childAt.getAlpha()), measuredHeight);
                }
                i++;
            } else {
                return measuredHeight;
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.d3) {
            this.m1 = ef7.s1(this.l1).O1().T;
            this.p1.f();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.f(this.l1).b(this, lq7.d3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.f(this.l1).n(this, lq7.d3);
    }
}
