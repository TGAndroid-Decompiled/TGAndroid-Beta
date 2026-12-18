package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class arb extends jz0 implements r18 {
    public final int k1;
    public ArrayList l1;
    public final TLRPC.InputPeer m1;
    public final bn9 n1;
    public final zqb o1;
    public final TextView p1;

    public arb(Context context, final int i, boolean z, TLRPC.InputPeer inputPeer, final yvc yvcVar, final f6c f6cVar) {
        super(1, f6cVar, context, false);
        int i2;
        D();
        ep7.s1(i).O1().T();
        this.k1 = i;
        this.l1 = ep7.s1(i).O1().T;
        this.m1 = inputPeer;
        this.b = new xqb(this, context, f6cVar);
        bn9 bn9Var = new bn9(context, f6cVar);
        this.n1 = bn9Var;
        int i3 = this.v0;
        bn9Var.setPadding(i3, 0, i3, 0);
        zqb zqbVar = new zqb(this);
        this.o1 = zqbVar;
        bn9Var.setAdapter(zqbVar);
        bn9Var.setLayoutManager(new ug6());
        this.b.addView(bn9Var, zdf.e(-1, -1, 119));
        bn9Var.setOnItemClickListener(new pm9() {
            @Override
            public final void d(int i4, View view) {
                if (i4 <= 1) {
                    return;
                }
                arb arbVar = arb.this;
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) arbVar.l1.get(i4 - 2);
                int i5 = (inputPeer2.channel_id > 0L ? 1 : (inputPeer2.channel_id == 0L ? 0 : -1));
                yvc yvcVar2 = yvcVar;
                if (i5 == 0 && inputPeer2.chat_id == 0) {
                    yvcVar2.a(inputPeer2);
                    arbVar.dismiss();
                    return;
                }
                Context context2 = arbVar.getContext();
                f6c f6cVar2 = f6cVar;
                ee eeVar = new ee(3, f6cVar2, context2);
                eeVar.r(200L);
                ep7.s1(i).O1().j(gl3.m(inputPeer2), new a08(eeVar, yvcVar2, inputPeer2, (byte) 13), true, f6cVar2);
                arbVar.dismiss();
            }
        });
        bn9Var.setOnScrollListener(new yqb(this));
        TextView textView = new TextView(getContext());
        this.p1 = textView;
        m7c.X(textView, j6c.A6, f6cVar);
        textView.setTextSize(1, 20.0f);
        textView.setPadding(cm.M(22.0f) + this.v0, cm.M(2.0f), cm.M(22.0f) + this.v0, cm.M(14.0f));
        m7c.h(j6c.b5, f6cVar, textView);
        textView.setTypeface(cm.o());
        if (z) {
            i2 = 2131744038;
        } else {
            i2 = 2131744039;
        }
        textView.setText(on6.M0(i2, null));
        this.b.addView(textView, zdf.c(-2.0f, -1));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.f3) {
            this.l1 = ep7.s1(this.k1).O1().T;
            this.o1.f();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.f(this.k1).b(this, v18.f3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(this.k1).n(this, v18.f3);
    }

    public final float x0() {
        int U;
        float measuredHeight = this.b.getMeasuredHeight();
        int i = 0;
        while (true) {
            bn9 bn9Var = this.n1;
            if (i < bn9Var.getChildCount()) {
                View childAt = bn9Var.getChildAt(i);
                if (childAt != null && (U = RecyclerView.U(childAt)) != -1 && U > 0) {
                    measuredHeight = Math.min(cm.U1(measuredHeight, childAt.getY(), childAt.getAlpha()), measuredHeight);
                }
                i++;
            } else {
                return measuredHeight;
            }
        }
    }

    @Override
    public final boolean z() {
        if (x0() > ((int) (cm.q.y * 0.5f))) {
            return true;
        }
        return false;
    }
}
