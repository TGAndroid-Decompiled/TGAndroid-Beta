package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class rra extends dz0 implements uv7 {
    public final sc8 k1;
    public final m82 l1;
    public final Drawable m1;
    public TextView n1;
    public int o1;
    public boolean p1;
    public final qra q1;
    public int r1;

    public rra(Context context, qra qraVar, wie wieVar) {
        super(1, wieVar, context, false);
        yv7.e().b(this, yv7.M4);
        this.q1 = qraVar;
        D();
        Drawable mutate = context.getResources().getDrawable(2131232760).mutate();
        this.m1 = mutate;
        int i = aje.b5;
        mutate.setColorFilter(new PorterDuffColorFilter(aje.u0(i, this.K0), PorterDuff.Mode.MULTIPLY));
        sx5 sx5Var = new sx5((byte) 28, context, this);
        this.b = sx5Var;
        sx5Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.setPadding(i2, 0, i2, 0);
        sc8 sc8Var = new sc8((byte) 6, context, this);
        this.k1 = sc8Var;
        getContext();
        sc8Var.setLayoutManager(new tb6(1, false));
        m82 m82Var = new m82(this, context, (byte) 24);
        this.l1 = m82Var;
        sc8Var.setAdapter(m82Var);
        sc8Var.setVerticalScrollBarEnabled(false);
        sc8Var.setClipToPadding(false);
        sc8Var.setEnabled(true);
        cke.l(sc8Var, 21, aje.u5, wieVar);
        sc8Var.setOnScrollListener(new rc7(this, (byte) 29));
        sc8Var.setOnItemClickListener(new i79(this, (byte) 11));
        this.b.addView(sc8Var, nqh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        View view = new View(context);
        view.setBackgroundResource(2131231247);
        this.b.addView(view, nqh.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        am8 am8Var = new am8(context, (byte) 0);
        cke.h(aje.X5, null, am8Var);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        int i3 = aje.Ri;
        cke.X(textView, i3, null);
        textView.setGravity(17);
        wu9 d0 = aje.d0(aje.v0(null, i3, false) & 268435455, 0, -1);
        yje g = cke.g(i3, 15);
        textView.setBackground(d0);
        cke.j(textView, d0, null, g, null);
        textView.setPadding(nm.M(33.0f), 0, nm.M(33.0f), 0);
        textView.setText(ki6.M0(2131752532, null).toUpperCase());
        textView.setTypeface(nm.o());
        am8Var.addView(textView, nqh.e(-2, -1, 51));
        LinearLayout j = g59.j(context, 0);
        wu9 d02 = aje.d0(aje.v0(null, i3, false) & 268435455, 0, -1);
        yje g2 = cke.g(i3, 15);
        j.setBackground(d02);
        cke.j(j, d02, null, g2, null);
        j.setPadding(nm.M(33.0f), 0, nm.M(33.0f), 0);
        am8Var.addView(j, nqh.e(-2, -1, 53));
        TextView textView2 = new TextView(context);
        vs8.w(textView2, 1, 13.0f);
        cke.X(textView2, aje.Ui, null);
        textView2.setGravity(17);
        int M = nm.M(11.0f);
        int i4 = aje.Ti;
        ShapeDrawable Z = aje.Z(M, aje.v0(null, i4, false));
        yje M2 = cke.M(i4);
        textView2.setBackground(Z);
        cke.j(textView2, Z, M2, null, null);
        textView2.setMinWidth(nm.M(23.0f));
        textView2.setPadding(nm.M(8.0f), 0, nm.M(8.0f), nm.M(1.0f));
        TextView l = g59.l(j, textView2, nqh.t(-2, 23, 16, 0, 0, 10, 0), context);
        l.setTextSize(1, 14.0f);
        cke.X(l, i3, null);
        l.setGravity(17);
        l.setCompoundDrawablePadding(nm.M(8.0f));
        l.setText(ki6.M0(2131745196, null).toUpperCase());
        l.setTypeface(nm.o());
        j.addView(l, nqh.r(-2, -2, 16));
        cke.h(i, wieVar, am8Var);
        this.b.addView(am8Var, nqh.e(-1, 48, 83));
        textView.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
        cke.X(textView, aje.k7, wieVar);
        textView.setText(ki6.M0(2131744293, null));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final rra b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                rra rraVar = this.b;
                switch (b) {
                    case 0:
                        for (int i5 = 0; i5 < 4; i5++) {
                            Utilities.d.b(new vj6(ek6.f(i5), (byte) 5));
                        }
                        rraVar.dismiss();
                        return;
                    default:
                        rraVar.dismiss();
                        return;
                }
            }
        });
        cke.X(l, aje.h5, wieVar);
        l.setText(ki6.M0(2131751964, null).toUpperCase());
        j.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
        j.setOnClickListener(new View.OnClickListener(this) {
            public final rra b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                rra rraVar = this.b;
                switch (b) {
                    case 0:
                        for (int i5 = 0; i5 < 4; i5++) {
                            Utilities.d.b(new vj6(ek6.f(i5), (byte) 5));
                        }
                        rraVar.dismiss();
                        return;
                    default:
                        rraVar.dismiss();
                        return;
                }
            }
        });
        textView2.setVisibility(8);
        m82Var.f();
    }

    public static dk6 z0(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            ArrayList arrayList = ek6.f(i2).M;
            if (i >= arrayList.size()) {
                i -= arrayList.size();
            } else {
                return (dk6) arrayList.get(i);
            }
        }
        return null;
    }

    public final void A0() {
        sc8 sc8Var = this.k1;
        if (sc8Var.getChildCount() <= 0) {
            int paddingTop = sc8Var.getPaddingTop();
            this.o1 = paddingTop;
            sc8Var.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = sc8Var.getChildAt(0);
        ue9 ue9Var = (ue9) sc8Var.J(childAt);
        int top = childAt.getTop() - nm.M(8.0f);
        if (top > 0 && ue9Var != null && ue9Var.b() == 0) {
            i = top;
        }
        if (this.o1 != i) {
            this.o1 = i;
            sc8Var.setTopGlowOffset(i);
            this.b.invalidate();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.M4) {
            if (ek6.g() == 0) {
                dismiss();
            } else {
                this.l1.f();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        yv7.e().n(this, yv7.M4);
    }

    @Override
    public final void m0() {
        try {
            super.m0();
            int u0 = aje.u0(aje.b5, this.K0);
            Drawable drawable = this.m1;
            if (drawable != null && u0 != this.r1) {
                this.r1 = u0;
                drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        return false;
    }
}
