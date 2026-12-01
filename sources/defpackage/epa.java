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
public final class epa extends yx0 implements kr7 {
    public final c1a h1;
    public final c30 i1;
    public final Drawable j1;
    public TextView k1;
    public int l1;
    public boolean m1;
    public final dpa n1;
    public int o1;

    public epa(Context context, dpa dpaVar, atb atbVar) {
        super(1, atbVar, context, false);
        or7.e().b(this, or7.G4);
        this.n1 = dpaVar;
        G();
        Drawable mutate = context.getResources().getDrawable(2131232748).mutate();
        this.j1 = mutate;
        int i = etb.h5;
        mutate.setColorFilter(new PorterDuffColorFilter(etb.v0(i, this.H0), PorterDuff.Mode.MULTIPLY));
        f56 f56Var = new f56((byte) 24, context, this);
        this.b = f56Var;
        f56Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, 0, i2, 0);
        c1a c1aVar = new c1a((byte) 3, context, this);
        this.h1 = c1aVar;
        getContext();
        c1aVar.setLayoutManager(new a86(1, false));
        c30 c30Var = new c30(this, context, (byte) 15);
        this.i1 = c30Var;
        c1aVar.setAdapter(c30Var);
        c1aVar.setVerticalScrollBarEnabled(false);
        c1aVar.setClipToPadding(false);
        c1aVar.setEnabled(true);
        cub.l(c1aVar, 21, etb.A5, atbVar);
        c1aVar.setOnScrollListener(new wt7(this, (byte) 23));
        c1aVar.setOnItemClickListener(new l89(this, (byte) 9));
        this.b.addView(c1aVar, vxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        View view = new View(context);
        view.setBackgroundResource(2131231244);
        this.b.addView(view, vxe.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        b6 b6Var = new b6(context, (byte) 26);
        cub.h(etb.d6, null, b6Var);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        int i3 = etb.Zi;
        cub.X(textView, i3, null);
        textView.setGravity(17);
        rf0 f0 = etb.f0(etb.w0(null, i3, false) & 268435455, 0, -1);
        ytb g = cub.g(i3, 15);
        textView.setBackground(f0);
        cub.j(textView, f0, null, g, null);
        textView.setPadding(gl.M(33.0f), 0, gl.M(33.0f), 0);
        textView.setText(ue6.M0(2131752562, null).toUpperCase());
        textView.setTypeface(gl.o());
        b6Var.addView(textView, vxe.e(-2, -1, 51));
        LinearLayout i4 = nm9.i(context, 0);
        rf0 f02 = etb.f0(etb.w0(null, i3, false) & 268435455, 0, -1);
        ytb g2 = cub.g(i3, 15);
        i4.setBackground(f02);
        cub.j(i4, f02, null, g2, null);
        i4.setPadding(gl.M(33.0f), 0, gl.M(33.0f), 0);
        b6Var.addView(i4, vxe.e(-2, -1, 53));
        TextView textView2 = new TextView(context);
        zo8.v(textView2, 1, 13.0f);
        cub.X(textView2, etb.cj, null);
        textView2.setGravity(17);
        int M = gl.M(11.0f);
        int i5 = etb.bj;
        ShapeDrawable b0 = etb.b0(M, etb.w0(null, i5, false));
        ytb M2 = cub.M(i5);
        textView2.setBackground(b0);
        cub.j(textView2, b0, M2, null, null);
        textView2.setMinWidth(gl.M(23.0f));
        textView2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), gl.M(1.0f));
        TextView m = zo8.m(i4, textView2, vxe.t(-2, 23, 16, 0, 0, 10, 0), context);
        m.setTextSize(1, 14.0f);
        cub.X(m, i3, null);
        m.setGravity(17);
        m.setCompoundDrawablePadding(gl.M(8.0f));
        m.setText(ue6.M0(2131745358, null).toUpperCase());
        m.setTypeface(gl.o());
        i4.addView(m, vxe.r(-2, -2, 16));
        cub.h(i, atbVar, b6Var);
        this.b.addView(b6Var, vxe.e(-1, 48, 83));
        textView.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
        cub.X(textView, etb.q7, atbVar);
        textView.setText(ue6.M0(2131744487, null));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final epa b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                epa epaVar = this.b;
                switch (b) {
                    case 0:
                        for (int i6 = 0; i6 < 4; i6++) {
                            Utilities.d.c(new fg6(og6.f(i6), (byte) 5));
                        }
                        epaVar.dismiss();
                        return;
                    default:
                        epaVar.dismiss();
                        return;
                }
            }
        });
        cub.X(m, etb.n5, atbVar);
        m.setText(ue6.M0(2131751998, null).toUpperCase());
        i4.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
        i4.setOnClickListener(new View.OnClickListener(this) {
            public final epa b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                epa epaVar = this.b;
                switch (b) {
                    case 0:
                        for (int i6 = 0; i6 < 4; i6++) {
                            Utilities.d.c(new fg6(og6.f(i6), (byte) 5));
                        }
                        epaVar.dismiss();
                        return;
                    default:
                        epaVar.dismiss();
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
        if (i == or7.G4) {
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
        or7.e().n(this, or7.G4);
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int v0 = etb.v0(etb.h5, this.H0);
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
        c1a c1aVar = this.h1;
        if (c1aVar.getChildCount() <= 0) {
            int paddingTop = c1aVar.getPaddingTop();
            this.l1 = paddingTop;
            c1aVar.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = c1aVar.getChildAt(0);
        eb9 eb9Var = (eb9) c1aVar.H(childAt);
        int top = childAt.getTop() - gl.M(8.0f);
        if (top > 0 && eb9Var != null && eb9Var.b() == 0) {
            i = top;
        }
        if (this.l1 != i) {
            this.l1 = i;
            c1aVar.setTopGlowOffset(i);
            this.b.invalidate();
        }
    }
}
