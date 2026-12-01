package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class beb extends yx0 implements gr7 {
    public final int h1;
    public ArrayList i1;
    public final TLRPC.InputPeer j1;
    public final qb9 k1;
    public final aeb l1;
    public final TextView m1;

    public beb(Context context, final int i, boolean z, TLRPC.InputPeer inputPeer, final phc phcVar, final vsb vsbVar) {
        super(1, vsbVar, context, false);
        int i2;
        G();
        fg7.s1(i).O1().T();
        this.h1 = i;
        this.i1 = fg7.s1(i).O1().T;
        this.j1 = inputPeer;
        this.b = new ydb(this, context, vsbVar);
        qb9 qb9Var = new qb9(context, vsbVar);
        this.k1 = qb9Var;
        int i3 = this.s0;
        qb9Var.setPadding(i3, 0, i3, 0);
        aeb aebVar = new aeb(this);
        this.l1 = aebVar;
        qb9Var.setAdapter(aebVar);
        qb9Var.setLayoutManager(new a86());
        this.b.addView(qb9Var, rxe.e(-1, -1, 119));
        qb9Var.setOnItemClickListener(new eb9() {
            @Override
            public final void c(int i4, View view) {
                if (i4 <= 1) {
                    return;
                }
                beb bebVar = beb.this;
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) bebVar.i1.get(i4 - 2);
                int i5 = (inputPeer2.channel_id > 0L ? 1 : (inputPeer2.channel_id == 0L ? 0 : -1));
                phc phcVar2 = phcVar;
                if (i5 == 0 && inputPeer2.chat_id == 0) {
                    phcVar2.a(inputPeer2);
                    bebVar.dismiss();
                    return;
                }
                Context context2 = bebVar.getContext();
                vsb vsbVar2 = vsbVar;
                hd hdVar = new hd(3, vsbVar2, context2);
                hdVar.q(200L);
                fg7.s1(i).O1().j(bh3.m(inputPeer2), new iq7(hdVar, phcVar2, inputPeer2, (byte) 13), true, vsbVar2);
                bebVar.dismiss();
            }
        });
        qb9Var.setOnScrollListener(new zdb(this));
        TextView textView = new TextView(getContext());
        this.m1 = textView;
        xtb.X(textView, zsb.G6, vsbVar);
        textView.setTextSize(1, 20.0f);
        textView.setPadding(gl.M(22.0f) + this.s0, gl.M(2.0f), gl.M(22.0f) + this.s0, gl.M(14.0f));
        xtb.h(zsb.h5, vsbVar, textView);
        textView.setTypeface(gl.o());
        if (z) {
            i2 = 2131744163;
        } else {
            i2 = 2131744164;
        }
        textView.setText(ue6.M0(i2, null));
        this.b.addView(textView, rxe.c(-2.0f, -1));
    }

    @Override
    public final boolean A() {
        if (y0() > ((int) (gl.q.y * 0.5f))) {
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == kr7.d3) {
            this.i1 = fg7.s1(this.h1).O1().T;
            this.l1.f();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kr7.f(this.h1).b(this, kr7.d3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kr7.f(this.h1).n(this, kr7.d3);
    }

    public final float y0() {
        int S;
        float measuredHeight = this.b.getMeasuredHeight();
        int i = 0;
        while (true) {
            qb9 qb9Var = this.k1;
            if (i < qb9Var.getChildCount()) {
                View childAt = qb9Var.getChildAt(i);
                if (childAt != null && (S = RecyclerView.S(childAt)) != -1 && S > 0) {
                    measuredHeight = Math.min(gl.S1(measuredHeight, childAt.getY(), childAt.getAlpha()), measuredHeight);
                }
                i++;
            } else {
                return measuredHeight;
            }
        }
    }
}
