package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class vgb extends qy0 implements ut7 {
    public final int h1;
    public ArrayList i1;
    public final TLRPC.InputPeer j1;
    public final ce9 k1;
    public final ugb l1;
    public final TextView m1;

    public vgb(Context context, final int i, boolean z, TLRPC.InputPeer inputPeer, final mkc mkcVar, final nvb nvbVar) {
        super(1, nvbVar, context, false);
        int i2;
        F();
        qh7.s1(i).O1().T();
        this.h1 = i;
        this.i1 = qh7.s1(i).O1().T;
        this.j1 = inputPeer;
        this.b = new sgb(this, context, nvbVar);
        ce9 ce9Var = new ce9(context, nvbVar);
        this.k1 = ce9Var;
        int i3 = this.s0;
        ce9Var.setPadding(i3, 0, i3, 0);
        ugb ugbVar = new ugb(this);
        this.l1 = ugbVar;
        ce9Var.setAdapter(ugbVar);
        ce9Var.setLayoutManager(new l96());
        this.b.addView(ce9Var, n0f.e(-1, -1, 119));
        ce9Var.setOnItemClickListener(new qd9() {
            @Override
            public final void d(int i4, View view) {
                if (i4 <= 1) {
                    return;
                }
                vgb vgbVar = vgb.this;
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) vgbVar.i1.get(i4 - 2);
                int i5 = (inputPeer2.channel_id > 0L ? 1 : (inputPeer2.channel_id == 0L ? 0 : -1));
                mkc mkcVar2 = mkcVar;
                if (i5 == 0 && inputPeer2.chat_id == 0) {
                    mkcVar2.a(inputPeer2);
                    vgbVar.dismiss();
                    return;
                }
                Context context2 = vgbVar.getContext();
                nvb nvbVar2 = nvbVar;
                wd wdVar = new wd(3, nvbVar2, context2);
                wdVar.t(200L);
                qh7.s1(i).O1().j(ai3.m(inputPeer2), new ds7(wdVar, mkcVar2, inputPeer2, (byte) 13), true, nvbVar2);
                vgbVar.dismiss();
            }
        });
        ce9Var.setOnScrollListener(new tgb(this));
        TextView textView = new TextView(getContext());
        this.m1 = textView;
        qwb.X(textView, svb.G6, nvbVar);
        textView.setTextSize(1, 20.0f);
        textView.setPadding(ul.M(22.0f) + this.s0, ul.M(2.0f), ul.M(22.0f) + this.s0, ul.M(14.0f));
        qwb.h(svb.h5, nvbVar, textView);
        textView.setTypeface(ul.o());
        if (z) {
            i2 = 2131744113;
        } else {
            i2 = 2131744114;
        }
        textView.setText(fg6.M0(i2, null));
        this.b.addView(textView, n0f.c(-2.0f, -1));
    }

    @Override
    public final boolean A() {
        if (y0() > ((int) (ul.q.y * 0.5f))) {
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.f3) {
            this.i1 = qh7.s1(this.h1).O1().T;
            this.l1.f();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yt7.f(this.h1).b(this, yt7.f3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.f(this.h1).n(this, yt7.f3);
    }

    public final float y0() {
        int S;
        float measuredHeight = this.b.getMeasuredHeight();
        int i = 0;
        while (true) {
            ce9 ce9Var = this.k1;
            if (i < ce9Var.getChildCount()) {
                View childAt = ce9Var.getChildAt(i);
                if (childAt != null && (S = RecyclerView.S(childAt)) != -1 && S > 0) {
                    measuredHeight = Math.min(ul.T1(measuredHeight, childAt.getY(), childAt.getAlpha()), measuredHeight);
                }
                i++;
            } else {
                return measuredHeight;
            }
        }
    }
}
