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
public final class apa extends yx0 implements gr7 {
    public final y0a h1;
    public final c30 i1;
    public final Drawable j1;
    public TextView k1;
    public int l1;
    public boolean m1;
    public final zoa n1;
    public int o1;

    public apa(Context context, zoa zoaVar, vsb vsbVar) {
        super(1, vsbVar, context, false);
        kr7.e().b(this, kr7.G4);
        this.n1 = zoaVar;
        G();
        Drawable mutate = context.getResources().getDrawable(2131232747).mutate();
        this.j1 = mutate;
        int i = zsb.h5;
        mutate.setColorFilter(new PorterDuffColorFilter(zsb.v0(i, this.H0), PorterDuff.Mode.MULTIPLY));
        f56 f56Var = new f56((byte) 24, context, this);
        this.b = f56Var;
        f56Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, 0, i2, 0);
        y0a y0aVar = new y0a((byte) 3, context, this);
        this.h1 = y0aVar;
        getContext();
        y0aVar.setLayoutManager(new a86(1, false));
        c30 c30Var = new c30(this, context, (byte) 15);
        this.i1 = c30Var;
        y0aVar.setAdapter(c30Var);
        y0aVar.setVerticalScrollBarEnabled(false);
        y0aVar.setClipToPadding(false);
        y0aVar.setEnabled(true);
        xtb.l(y0aVar, 21, zsb.A5, vsbVar);
        y0aVar.setOnScrollListener(new st7(this, (byte) 23));
        y0aVar.setOnItemClickListener(new h89(this, (byte) 9));
        this.b.addView(y0aVar, rxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        View view = new View(context);
        view.setBackgroundResource(2131231244);
        this.b.addView(view, rxe.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        b6 b6Var = new b6(context, (byte) 26);
        xtb.h(zsb.d6, null, b6Var);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        int i3 = zsb.Zi;
        xtb.X(textView, i3, null);
        textView.setGravity(17);
        rf0 f0 = zsb.f0(zsb.w0(null, i3, false) & 268435455, 0, -1);
        ttb g = xtb.g(i3, 15);
        textView.setBackground(f0);
        xtb.j(textView, f0, null, g, null);
        textView.setPadding(gl.M(33.0f), 0, gl.M(33.0f), 0);
        textView.setText(ue6.M0(2131752562, null).toUpperCase());
        textView.setTypeface(gl.o());
        b6Var.addView(textView, rxe.e(-2, -1, 51));
        LinearLayout i4 = jm9.i(context, 0);
        rf0 f02 = zsb.f0(zsb.w0(null, i3, false) & 268435455, 0, -1);
        ttb g2 = xtb.g(i3, 15);
        i4.setBackground(f02);
        xtb.j(i4, f02, null, g2, null);
        i4.setPadding(gl.M(33.0f), 0, gl.M(33.0f), 0);
        b6Var.addView(i4, rxe.e(-2, -1, 53));
        TextView textView2 = new TextView(context);
        vo8.v(textView2, 1, 13.0f);
        xtb.X(textView2, zsb.cj, null);
        textView2.setGravity(17);
        int M = gl.M(11.0f);
        int i5 = zsb.bj;
        ShapeDrawable b0 = zsb.b0(M, zsb.w0(null, i5, false));
        ttb M2 = xtb.M(i5);
        textView2.setBackground(b0);
        xtb.j(textView2, b0, M2, null, null);
        textView2.setMinWidth(gl.M(23.0f));
        textView2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), gl.M(1.0f));
        TextView m = vo8.m(i4, textView2, rxe.t(-2, 23, 16, 0, 0, 10, 0), context);
        m.setTextSize(1, 14.0f);
        xtb.X(m, i3, null);
        m.setGravity(17);
        m.setCompoundDrawablePadding(gl.M(8.0f));
        m.setText(ue6.M0(2131745360, null).toUpperCase());
        m.setTypeface(gl.o());
        i4.addView(m, rxe.r(-2, -2, 16));
        xtb.h(i, vsbVar, b6Var);
        this.b.addView(b6Var, rxe.e(-1, 48, 83));
        textView.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
        xtb.X(textView, zsb.q7, vsbVar);
        textView.setText(ue6.M0(2131744489, null));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final apa b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                apa apaVar = this.b;
                switch (b) {
                    case 0:
                        for (int i6 = 0; i6 < 4; i6++) {
                            Utilities.d.c(new fg6(og6.f(i6), (byte) 5));
                        }
                        apaVar.dismiss();
                        return;
                    default:
                        apaVar.dismiss();
                        return;
                }
            }
        });
        xtb.X(m, zsb.n5, vsbVar);
        m.setText(ue6.M0(2131751998, null).toUpperCase());
        i4.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
        i4.setOnClickListener(new View.OnClickListener(this) {
            public final apa b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                apa apaVar = this.b;
                switch (b) {
                    case 0:
                        for (int i6 = 0; i6 < 4; i6++) {
                            Utilities.d.c(new fg6(og6.f(i6), (byte) 5));
                        }
                        apaVar.dismiss();
                        return;
                    default:
                        apaVar.dismiss();
                        return;
                }
            }
        });
        textView2.setVisibility(8);
        c30Var.f();
    }

    public static ng6 y0(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            ArrayList arrayList = og6.f(i2).J;
            if (i >= arrayList.size()) {
                i -= arrayList.size();
            } else {
                return (ng6) arrayList.get(i);
            }
        }
        return null;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == kr7.G4) {
            if (og6.g() == 0) {
                dismiss();
            } else {
                this.i1.f();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        kr7.e().n(this, kr7.G4);
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int v0 = zsb.v0(zsb.h5, this.H0);
            Drawable drawable = this.j1;
            if (drawable != null && v0 != this.o1) {
                this.o1 = v0;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final void z0() {
        y0a y0aVar = this.h1;
        if (y0aVar.getChildCount() <= 0) {
            int paddingTop = y0aVar.getPaddingTop();
            this.l1 = paddingTop;
            y0aVar.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = y0aVar.getChildAt(0);
        ab9 ab9Var = (ab9) y0aVar.H(childAt);
        int top = childAt.getTop() - gl.M(8.0f);
        if (top > 0 && ab9Var != null && ab9Var.b() == 0) {
            i = top;
        }
        if (this.l1 != i) {
            this.l1 = i;
            y0aVar.setTopGlowOffset(i);
            this.b.invalidate();
        }
    }
}
