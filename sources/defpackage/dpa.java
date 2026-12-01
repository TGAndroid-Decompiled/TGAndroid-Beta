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
public final class dpa extends yx0 implements jr7 {
    public final b1a h1;
    public final c30 i1;
    public final Drawable j1;
    public TextView k1;
    public int l1;
    public boolean m1;
    public final cpa n1;
    public int o1;

    public dpa(Context context, cpa cpaVar, ysb ysbVar) {
        super(1, ysbVar, context, false);
        nr7.e().b(this, nr7.G4);
        this.n1 = cpaVar;
        G();
        Drawable mutate = context.getResources().getDrawable(2131232747).mutate();
        this.j1 = mutate;
        int i = ctb.h5;
        mutate.setColorFilter(new PorterDuffColorFilter(ctb.v0(i, this.H0), PorterDuff.Mode.MULTIPLY));
        g56 g56Var = new g56((byte) 24, context, this);
        this.b = g56Var;
        g56Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, 0, i2, 0);
        b1a b1aVar = new b1a((byte) 3, context, this);
        this.h1 = b1aVar;
        getContext();
        b1aVar.setLayoutManager(new b86(1, false));
        c30 c30Var = new c30(this, context, (byte) 15);
        this.i1 = c30Var;
        b1aVar.setAdapter(c30Var);
        b1aVar.setVerticalScrollBarEnabled(false);
        b1aVar.setClipToPadding(false);
        b1aVar.setEnabled(true);
        aub.l(b1aVar, 21, ctb.A5, ysbVar);
        b1aVar.setOnScrollListener(new vt7(this, (byte) 23));
        b1aVar.setOnItemClickListener(new k89(this, (byte) 9));
        this.b.addView(b1aVar, uxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        View view = new View(context);
        view.setBackgroundResource(2131231244);
        this.b.addView(view, uxe.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        b6 b6Var = new b6(context, (byte) 26);
        aub.h(ctb.d6, null, b6Var);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        int i3 = ctb.Zi;
        aub.X(textView, i3, null);
        textView.setGravity(17);
        rf0 f0 = ctb.f0(ctb.w0(null, i3, false) & 268435455, 0, -1);
        wtb g = aub.g(i3, 15);
        textView.setBackground(f0);
        aub.j(textView, f0, null, g, null);
        textView.setPadding(gl.M(33.0f), 0, gl.M(33.0f), 0);
        textView.setText(ve6.M0(2131752562, null).toUpperCase());
        textView.setTypeface(gl.o());
        b6Var.addView(textView, uxe.e(-2, -1, 51));
        LinearLayout i4 = mm9.i(context, 0);
        rf0 f02 = ctb.f0(ctb.w0(null, i3, false) & 268435455, 0, -1);
        wtb g2 = aub.g(i3, 15);
        i4.setBackground(f02);
        aub.j(i4, f02, null, g2, null);
        i4.setPadding(gl.M(33.0f), 0, gl.M(33.0f), 0);
        b6Var.addView(i4, uxe.e(-2, -1, 53));
        TextView textView2 = new TextView(context);
        yo8.v(textView2, 1, 13.0f);
        aub.X(textView2, ctb.cj, null);
        textView2.setGravity(17);
        int M = gl.M(11.0f);
        int i5 = ctb.bj;
        ShapeDrawable b0 = ctb.b0(M, ctb.w0(null, i5, false));
        wtb M2 = aub.M(i5);
        textView2.setBackground(b0);
        aub.j(textView2, b0, M2, null, null);
        textView2.setMinWidth(gl.M(23.0f));
        textView2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), gl.M(1.0f));
        TextView m = yo8.m(i4, textView2, uxe.t(-2, 23, 16, 0, 0, 10, 0), context);
        m.setTextSize(1, 14.0f);
        aub.X(m, i3, null);
        m.setGravity(17);
        m.setCompoundDrawablePadding(gl.M(8.0f));
        m.setText(ve6.M0(2131745360, null).toUpperCase());
        m.setTypeface(gl.o());
        i4.addView(m, uxe.r(-2, -2, 16));
        aub.h(i, ysbVar, b6Var);
        this.b.addView(b6Var, uxe.e(-1, 48, 83));
        textView.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
        aub.X(textView, ctb.q7, ysbVar);
        textView.setText(ve6.M0(2131744489, null));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final dpa b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                dpa dpaVar = this.b;
                switch (b) {
                    case 0:
                        for (int i6 = 0; i6 < 4; i6++) {
                            Utilities.d.c(new gg6(pg6.f(i6), (byte) 5));
                        }
                        dpaVar.dismiss();
                        return;
                    default:
                        dpaVar.dismiss();
                        return;
                }
            }
        });
        aub.X(m, ctb.n5, ysbVar);
        m.setText(ve6.M0(2131751998, null).toUpperCase());
        i4.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
        i4.setOnClickListener(new View.OnClickListener(this) {
            public final dpa b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                dpa dpaVar = this.b;
                switch (b) {
                    case 0:
                        for (int i6 = 0; i6 < 4; i6++) {
                            Utilities.d.c(new gg6(pg6.f(i6), (byte) 5));
                        }
                        dpaVar.dismiss();
                        return;
                    default:
                        dpaVar.dismiss();
                        return;
                }
            }
        });
        textView2.setVisibility(8);
        c30Var.f();
    }

    public static og6 y0(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            ArrayList arrayList = pg6.f(i2).J;
            if (i >= arrayList.size()) {
                i -= arrayList.size();
            } else {
                return (og6) arrayList.get(i);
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
        if (i == nr7.G4) {
            if (pg6.g() == 0) {
                dismiss();
            } else {
                this.i1.f();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        nr7.e().n(this, nr7.G4);
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int v0 = ctb.v0(ctb.h5, this.H0);
            Drawable drawable = this.j1;
            if (drawable != null && v0 != this.o1) {
                this.o1 = v0;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    public final void z0() {
        b1a b1aVar = this.h1;
        if (b1aVar.getChildCount() <= 0) {
            int paddingTop = b1aVar.getPaddingTop();
            this.l1 = paddingTop;
            b1aVar.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = b1aVar.getChildAt(0);
        db9 db9Var = (db9) b1aVar.H(childAt);
        int top = childAt.getTop() - gl.M(8.0f);
        if (top > 0 && db9Var != null && db9Var.b() == 0) {
            i = top;
        }
        if (this.l1 != i) {
            this.l1 = i;
            b1aVar.setTopGlowOffset(i);
            this.b.invalidate();
        }
    }
}
