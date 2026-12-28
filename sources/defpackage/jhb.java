package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class jhb extends dz0 implements uv7 {
    public final int k1;
    public ArrayList l1;
    public final p5c m1;
    public final kf9 n1;
    public final vc o1;
    public final TextView p1;

    public jhb(Context context, final int i, boolean z, p5c p5cVar, final d8f d8fVar, final wie wieVar) {
        super(1, wieVar, context, false);
        int i2;
        D();
        gj7.w1(i).S1().T();
        this.k1 = i;
        this.l1 = gj7.w1(i).S1().T;
        this.m1 = p5cVar;
        this.b = new fq0(this, context, wieVar);
        kf9 kf9Var = new kf9(context, wieVar);
        this.n1 = kf9Var;
        int i3 = this.v0;
        kf9Var.setPadding(i3, 0, i3, 0);
        vc vcVar = new vc(this, (byte) 19);
        this.o1 = vcVar;
        kf9Var.setAdapter(vcVar);
        kf9Var.setLayoutManager(new tb6());
        this.b.addView(kf9Var, nqh.e(-1, -1, 119));
        kf9Var.setOnItemClickListener(new ye9() {
            @Override
            public final void f(int i4, View view) {
                if (i4 <= 1) {
                    return;
                }
                jhb jhbVar = jhb.this;
                p5c p5cVar2 = (p5c) jhbVar.l1.get(i4 - 2);
                int i5 = (p5cVar2.channel_id > 0L ? 1 : (p5cVar2.channel_id == 0L ? 0 : -1));
                d8f d8fVar2 = d8fVar;
                if (i5 == 0 && p5cVar2.chat_id == 0) {
                    d8fVar2.a(p5cVar2);
                    jhbVar.dismiss();
                    return;
                }
                Context context2 = jhbVar.getContext();
                wie wieVar2 = wieVar;
                ze zeVar = new ze(3, wieVar2, context2);
                zeVar.r(200L);
                gj7.w1(i).S1().j(fj3.m(p5cVar2), new bg7(zeVar, d8fVar2, p5cVar2, (byte) 17), true, wieVar2);
                jhbVar.dismiss();
            }
        });
        kf9Var.setOnScrollListener(new hsa(this, (byte) 8));
        TextView textView = new TextView(getContext());
        this.p1 = textView;
        cke.X(textView, aje.A6, wieVar);
        textView.setTextSize(1, 20.0f);
        textView.setPadding(nm.M(22.0f) + this.v0, nm.M(2.0f), nm.M(22.0f) + this.v0, nm.M(14.0f));
        cke.h(aje.b5, wieVar, textView);
        textView.setTypeface(nm.o());
        if (z) {
            i2 = 2131743967;
        } else {
            i2 = 2131743968;
        }
        textView.setText(ki6.M0(i2, null));
        this.b.addView(textView, nqh.c(-2.0f, -1));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.f3) {
            this.l1 = gj7.w1(this.k1).S1().T;
            this.o1.f();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.f(this.k1).b(this, yv7.f3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.f(this.k1).n(this, yv7.f3);
    }

    @Override
    public final boolean z() {
        if (z0() > ((int) (nm.q.y * 0.5f))) {
            return true;
        }
        return false;
    }

    public final float z0() {
        int U;
        float measuredHeight = this.b.getMeasuredHeight();
        int i = 0;
        while (true) {
            kf9 kf9Var = this.n1;
            if (i < kf9Var.getChildCount()) {
                View childAt = kf9Var.getChildAt(i);
                if (childAt != null && (U = RecyclerView.U(childAt)) != -1 && U > 0) {
                    measuredHeight = Math.min(nm.V1(measuredHeight, childAt.getY(), childAt.getAlpha()), measuredHeight);
                }
                i++;
            } else {
                return measuredHeight;
            }
        }
    }
}
