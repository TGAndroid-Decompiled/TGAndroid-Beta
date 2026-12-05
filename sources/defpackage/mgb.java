package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class mgb extends ly0 implements nt7 {
    public final int h1;
    public ArrayList i1;
    public final TLRPC.InputPeer j1;
    public final td9 k1;
    public final lgb l1;
    public final TextView m1;

    public mgb(Context context, final int i, boolean z, TLRPC.InputPeer inputPeer, final fkc fkcVar, final hvb hvbVar) {
        super(1, hvbVar, context, false);
        int i2;
        F();
        kh7.s1(i).O1().T();
        this.h1 = i;
        this.i1 = kh7.s1(i).O1().T;
        this.j1 = inputPeer;
        this.b = new jgb(this, context, hvbVar);
        td9 td9Var = new td9(context, hvbVar);
        this.k1 = td9Var;
        int i3 = this.s0;
        td9Var.setPadding(i3, 0, i3, 0);
        lgb lgbVar = new lgb(this);
        this.l1 = lgbVar;
        td9Var.setAdapter(lgbVar);
        td9Var.setLayoutManager(new g96());
        this.b.addView(td9Var, j0f.e(-1, -1, 119));
        td9Var.setOnItemClickListener(new hd9() {
            @Override
            public final void c(int i4, View view) {
                if (i4 <= 1) {
                    return;
                }
                mgb mgbVar = mgb.this;
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) mgbVar.i1.get(i4 - 2);
                int i5 = (inputPeer2.channel_id > 0L ? 1 : (inputPeer2.channel_id == 0L ? 0 : -1));
                fkc fkcVar2 = fkcVar;
                if (i5 == 0 && inputPeer2.chat_id == 0) {
                    fkcVar2.a(inputPeer2);
                    mgbVar.dismiss();
                    return;
                }
                Context context2 = mgbVar.getContext();
                hvb hvbVar2 = hvbVar;
                qd qdVar = new qd(3, hvbVar2, context2);
                qdVar.q(200L);
                kh7.s1(i).O1().j(uh3.m(inputPeer2), new xr7(qdVar, fkcVar2, inputPeer2, (byte) 13), true, hvbVar2);
                mgbVar.dismiss();
            }
        });
        td9Var.setOnScrollListener(new kgb(this));
        TextView textView = new TextView(getContext());
        this.m1 = textView;
        jwb.X(textView, lvb.G6, hvbVar);
        textView.setTextSize(1, 20.0f);
        textView.setPadding(pl.M(22.0f) + this.s0, pl.M(2.0f), pl.M(22.0f) + this.s0, pl.M(14.0f));
        jwb.h(lvb.h5, hvbVar, textView);
        textView.setTypeface(pl.o());
        if (z) {
            i2 = 2131744112;
        } else {
            i2 = 2131744113;
        }
        textView.setText(ag6.M0(i2, null));
        this.b.addView(textView, j0f.c(-2.0f, -1));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.f3) {
            this.i1 = kh7.s1(this.h1).O1().T;
            this.l1.f();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rt7.f(this.h1).b(this, rt7.f3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rt7.f(this.h1).n(this, rt7.f3);
    }

    public final float y0() {
        int S;
        float measuredHeight = this.b.getMeasuredHeight();
        int i = 0;
        while (true) {
            td9 td9Var = this.k1;
            if (i < td9Var.getChildCount()) {
                View childAt = td9Var.getChildAt(i);
                if (childAt != null && (S = RecyclerView.S(childAt)) != -1 && S > 0) {
                    measuredHeight = Math.min(pl.T1(measuredHeight, childAt.getY(), childAt.getAlpha()), measuredHeight);
                }
                i++;
            } else {
                return measuredHeight;
            }
        }
    }

    @Override
    public final boolean z() {
        if (y0() > ((int) (pl.q.y * 0.5f))) {
            return true;
        }
        return false;
    }
}
