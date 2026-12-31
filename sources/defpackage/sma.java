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
public final class sma extends sy0 implements ss7 {
    public final u98 k1;
    public final qma l1;
    public final Drawable m1;
    public TextView n1;
    public int o1;
    public boolean p1;
    public final rma q1;
    public int r1;

    public sma(Context context, rma rmaVar, wue wueVar) {
        super(1, wueVar, context, false);
        ws7.e().b(this, ws7.M4);
        this.q1 = rmaVar;
        D();
        Drawable mutate = context.getResources().getDrawable(2131232760).mutate();
        this.m1 = mutate;
        int i = ave.b5;
        mutate.setColorFilter(new PorterDuffColorFilter(ave.u0(i, this.K0), PorterDuff.Mode.MULTIPLY));
        ju5 ju5Var = new ju5((byte) 29, context, this);
        this.b = ju5Var;
        ju5Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.setPadding(i2, 0, i2, 0);
        u98 u98Var = new u98((byte) 7, context, this);
        this.k1 = u98Var;
        getContext();
        u98Var.setLayoutManager(new l86(1, false));
        qma qmaVar = new qma(this, context, (byte) 0);
        this.l1 = qmaVar;
        u98Var.setAdapter(qmaVar);
        u98Var.setVerticalScrollBarEnabled(false);
        u98Var.setClipToPadding(false);
        u98Var.setEnabled(true);
        bwe.l(u98Var, 21, ave.u5, wueVar);
        u98Var.setOnScrollListener(new pma(this, (byte) 0));
        u98Var.setOnItemClickListener(new t39(this, (byte) 11));
        this.b.addView(u98Var, g2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        View view = new View(context);
        view.setBackgroundResource(2131231247);
        this.b.addView(view, g2i.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        yi8 yi8Var = new yi8(context, (byte) 0);
        bwe.h(ave.X5, null, yi8Var);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        int i3 = ave.Ri;
        bwe.X(textView, i3, null);
        textView.setGravity(17);
        rq9 d0 = ave.d0(ave.v0(null, i3, false) & 268435455, 0, -1);
        xve g = bwe.g(i3, 15);
        textView.setBackground(d0);
        bwe.j(textView, d0, null, g, null);
        textView.setPadding(pm.M(33.0f), 0, pm.M(33.0f), 0);
        textView.setText(rf6.M0(2131752532, null).toUpperCase());
        textView.setTypeface(pm.o());
        yi8Var.addView(textView, g2i.e(-2, -1, 51));
        LinearLayout j = dd8.j(context, 0);
        rq9 d02 = ave.d0(ave.v0(null, i3, false) & 268435455, 0, -1);
        xve g2 = bwe.g(i3, 15);
        j.setBackground(d02);
        bwe.j(j, d02, null, g2, null);
        j.setPadding(pm.M(33.0f), 0, pm.M(33.0f), 0);
        yi8Var.addView(j, g2i.e(-2, -1, 53));
        TextView textView2 = new TextView(context);
        qp8.w(textView2, 1, 13.0f);
        bwe.X(textView2, ave.Ui, null);
        textView2.setGravity(17);
        int M = pm.M(11.0f);
        int i4 = ave.Ti;
        ShapeDrawable Z = ave.Z(M, ave.v0(null, i4, false));
        xve M2 = bwe.M(i4);
        textView2.setBackground(Z);
        bwe.j(textView2, Z, M2, null, null);
        textView2.setMinWidth(pm.M(23.0f));
        textView2.setPadding(pm.M(8.0f), 0, pm.M(8.0f), pm.M(1.0f));
        TextView l = dd8.l(j, textView2, g2i.t(-2, 23, 16, 0, 0, 10, 0), context);
        l.setTextSize(1, 14.0f);
        bwe.X(l, i3, null);
        l.setGravity(17);
        l.setCompoundDrawablePadding(pm.M(8.0f));
        l.setText(rf6.M0(2131745163, null).toUpperCase());
        l.setTypeface(pm.o());
        j.addView(l, g2i.r(-2, -2, 16));
        bwe.h(i, wueVar, yi8Var);
        this.b.addView(yi8Var, g2i.e(-1, 48, 83));
        textView.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
        bwe.X(textView, ave.k7, wueVar);
        textView.setText(rf6.M0(2131744258, null));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final sma b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                sma smaVar = this.b;
                switch (b) {
                    case 0:
                        for (int i5 = 0; i5 < 4; i5++) {
                            Utilities.d.b(new ah6(ih6.f(i5), (byte) 5));
                        }
                        smaVar.dismiss();
                        return;
                    default:
                        smaVar.dismiss();
                        return;
                }
            }
        });
        bwe.X(l, ave.h5, wueVar);
        l.setText(rf6.M0(2131751964, null).toUpperCase());
        j.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
        j.setOnClickListener(new View.OnClickListener(this) {
            public final sma b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                sma smaVar = this.b;
                switch (b) {
                    case 0:
                        for (int i5 = 0; i5 < 4; i5++) {
                            Utilities.d.b(new ah6(ih6.f(i5), (byte) 5));
                        }
                        smaVar.dismiss();
                        return;
                    default:
                        smaVar.dismiss();
                        return;
                }
            }
        });
        textView2.setVisibility(8);
        qmaVar.f();
    }

    public static hh6 y0(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            ArrayList arrayList = ih6.f(i2).M;
            if (i >= arrayList.size()) {
                i -= arrayList.size();
            } else {
                return (hh6) arrayList.get(i);
            }
        }
        return null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.M4) {
            if (ih6.g() == 0) {
                dismiss();
            } else {
                this.l1.f();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ws7.e().n(this, ws7.M4);
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int u0 = ave.u0(ave.b5, this.K0);
            Drawable drawable = this.m1;
            if (drawable != null && u0 != this.r1) {
                this.r1 = u0;
                drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0() {
        u98 u98Var = this.k1;
        if (u98Var.getChildCount() <= 0) {
            int paddingTop = u98Var.getPaddingTop();
            this.o1 = paddingTop;
            u98Var.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = u98Var.getChildAt(0);
        bb9 bb9Var = (bb9) u98Var.J(childAt);
        int top = childAt.getTop() - pm.M(8.0f);
        if (top > 0 && bb9Var != null && bb9Var.b() == 0) {
            i = top;
        }
        if (this.o1 != i) {
            this.o1 = i;
            u98Var.setTopGlowOffset(i);
            this.b.invalidate();
        }
    }
}
