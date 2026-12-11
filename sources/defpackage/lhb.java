package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class lhb extends vy0 implements nu7 {
    public final int h1;
    public ArrayList i1;
    public final TLRPC.InputPeer j1;
    public final ye9 k1;
    public final khb l1;
    public final TextView m1;

    public lhb(Context context, final int i, boolean z, TLRPC.InputPeer inputPeer, final xkc xkcVar, final ewb ewbVar) {
        super(1, ewbVar, context, false);
        int i2;
        F();
        li7.s1(i).O1().T();
        this.h1 = i;
        this.i1 = li7.s1(i).O1().T;
        this.j1 = inputPeer;
        this.b = new ihb(this, context, ewbVar);
        ye9 ye9Var = new ye9(context, ewbVar);
        this.k1 = ye9Var;
        int i3 = this.s0;
        ye9Var.setPadding(i3, 0, i3, 0);
        khb khbVar = new khb(this);
        this.l1 = khbVar;
        ye9Var.setAdapter(khbVar);
        ye9Var.setLayoutManager(new pa6());
        this.b.addView(ye9Var, b1f.e(-1, -1, 119));
        ye9Var.setOnItemClickListener(new me9() {
            @Override
            public final void d(int i4, View view) {
                if (i4 <= 1) {
                    return;
                }
                lhb lhbVar = lhb.this;
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) lhbVar.i1.get(i4 - 2);
                int i5 = (inputPeer2.channel_id > 0L ? 1 : (inputPeer2.channel_id == 0L ? 0 : -1));
                xkc xkcVar2 = xkcVar;
                if (i5 == 0 && inputPeer2.chat_id == 0) {
                    xkcVar2.a(inputPeer2);
                    lhbVar.dismiss();
                    return;
                }
                Context context2 = lhbVar.getContext();
                ewb ewbVar2 = ewbVar;
                ce ceVar = new ce(3, ewbVar2, context2);
                ceVar.r(200L);
                li7.s1(i).O1().j(fi3.m(inputPeer2), new xs7(ceVar, xkcVar2, inputPeer2, (byte) 13), true, ewbVar2);
                lhbVar.dismiss();
            }
        });
        ye9Var.setOnScrollListener(new jhb(this));
        TextView textView = new TextView(getContext());
        this.m1 = textView;
        hxb.X(textView, jwb.G6, ewbVar);
        textView.setTextSize(1, 20.0f);
        textView.setPadding(am.M(22.0f) + this.s0, am.M(2.0f), am.M(22.0f) + this.s0, am.M(14.0f));
        hxb.h(jwb.h5, ewbVar, textView);
        textView.setTypeface(am.o());
        if (z) {
            i2 = 2131744090;
        } else {
            i2 = 2131744091;
        }
        textView.setText(jh6.M0(i2, null));
        this.b.addView(textView, b1f.c(-2.0f, -1));
    }

    @Override
    public final boolean A() {
        if (y0() > ((int) (am.q.y * 0.5f))) {
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.f3) {
            this.i1 = li7.s1(this.h1).O1().T;
            this.l1.f();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ru7.f(this.h1).b(this, ru7.f3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ru7.f(this.h1).n(this, ru7.f3);
    }

    public final float y0() {
        int S;
        float measuredHeight = this.b.getMeasuredHeight();
        int i = 0;
        while (true) {
            ye9 ye9Var = this.k1;
            if (i < ye9Var.getChildCount()) {
                View childAt = ye9Var.getChildAt(i);
                if (childAt != null && (S = RecyclerView.S(childAt)) != -1 && S > 0) {
                    measuredHeight = Math.min(am.U1(measuredHeight, childAt.getY(), childAt.getAlpha()), measuredHeight);
                }
                i++;
            } else {
                return measuredHeight;
            }
        }
    }
}
