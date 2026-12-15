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
public final class ota extends vy0 implements ov7 {
    public final xc9 h1;
    public final t82 i1;
    public final Drawable j1;
    public TextView k1;
    public int l1;
    public boolean m1;
    public final nta n1;
    public int o1;

    public ota(Context context, nta ntaVar, ayb aybVar) {
        super(1, aybVar, context, false);
        sv7.e().b(this, sv7.I4);
        this.n1 = ntaVar;
        G();
        Drawable mutate = context.getResources().getDrawable(2131232755).mutate();
        this.j1 = mutate;
        int i = eyb.b5;
        mutate.setColorFilter(new PorterDuffColorFilter(eyb.u0(i, this.H0), PorterDuff.Mode.MULTIPLY));
        t86 t86Var = new t86((byte) 24, context, this);
        this.b = t86Var;
        t86Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, 0, i2, 0);
        xc9 xc9Var = new xc9((byte) 5, context, this);
        this.h1 = xc9Var;
        getContext();
        xc9Var.setLayoutManager(new ob6(1, false));
        t82 t82Var = new t82(this, context, (byte) 14);
        this.i1 = t82Var;
        xc9Var.setAdapter(t82Var);
        xc9Var.setVerticalScrollBarEnabled(false);
        xc9Var.setClipToPadding(false);
        xc9Var.setEnabled(true);
        gzb.l(xc9Var, 21, eyb.u5, aybVar);
        xc9Var.setOnScrollListener(new ap7(this, (byte) 25));
        xc9Var.setOnItemClickListener(new hc9(this, (byte) 10));
        this.b.addView(xc9Var, j3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        View view = new View(context);
        view.setBackgroundResource(2131231244);
        this.b.addView(view, j3f.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        b6 b6Var = new b6(context, (byte) 26);
        gzb.h(eyb.X5, null, b6Var);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        int i3 = eyb.Ri;
        gzb.X(textView, i3, null);
        textView.setGravity(17);
        xv9 c0 = eyb.c0(eyb.v0(null, i3, false) & 268435455, 0, -1);
        czb g = gzb.g(i3, 15);
        textView.setBackground(c0);
        gzb.j(textView, c0, null, g, null);
        textView.setPadding(bm.M(33.0f), 0, bm.M(33.0f), 0);
        textView.setText(ii6.M0(2131752564, null).toUpperCase());
        textView.setTypeface(bm.o());
        b6Var.addView(textView, j3f.e(-2, -1, 51));
        LinearLayout i4 = qs9.i(context, 0);
        xv9 c02 = eyb.c0(eyb.v0(null, i3, false) & 268435455, 0, -1);
        czb g2 = gzb.g(i3, 15);
        i4.setBackground(c02);
        gzb.j(i4, c02, null, g2, null);
        i4.setPadding(bm.M(33.0f), 0, bm.M(33.0f), 0);
        b6Var.addView(i4, j3f.e(-2, -1, 53));
        TextView textView2 = new TextView(context);
        dt8.w(textView2, 1, 13.0f);
        gzb.X(textView2, eyb.Ui, null);
        textView2.setGravity(17);
        int M = bm.M(11.0f);
        int i5 = eyb.Ti;
        ShapeDrawable Y = eyb.Y(M, eyb.v0(null, i5, false));
        czb M2 = gzb.M(i5);
        textView2.setBackground(Y);
        gzb.j(textView2, Y, M2, null, null);
        textView2.setMinWidth(bm.M(23.0f));
        textView2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), bm.M(1.0f));
        TextView m = dt8.m(i4, textView2, j3f.t(-2, 23, 16, 0, 0, 10, 0), context);
        m.setTextSize(1, 14.0f);
        gzb.X(m, i3, null);
        m.setGravity(17);
        m.setCompoundDrawablePadding(bm.M(8.0f));
        m.setText(ii6.M0(2131745274, null).toUpperCase());
        m.setTypeface(bm.o());
        i4.addView(m, j3f.r(-2, -2, 16));
        gzb.h(i, aybVar, b6Var);
        this.b.addView(b6Var, j3f.e(-1, 48, 83));
        textView.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
        gzb.X(textView, eyb.k7, aybVar);
        textView.setText(ii6.M0(2131744400, null));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final ota b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ota otaVar = this.b;
                switch (b) {
                    case 0:
                        for (int i6 = 0; i6 < 4; i6++) {
                            Utilities.d.b(new tj6(ck6.f(i6), (byte) 5));
                        }
                        otaVar.dismiss();
                        return;
                    default:
                        otaVar.dismiss();
                        return;
                }
            }
        });
        gzb.X(m, eyb.h5, aybVar);
        m.setText(ii6.M0(2131752000, null).toUpperCase());
        i4.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
        i4.setOnClickListener(new View.OnClickListener(this) {
            public final ota b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ota otaVar = this.b;
                switch (b) {
                    case 0:
                        for (int i6 = 0; i6 < 4; i6++) {
                            Utilities.d.b(new tj6(ck6.f(i6), (byte) 5));
                        }
                        otaVar.dismiss();
                        return;
                    default:
                        otaVar.dismiss();
                        return;
                }
            }
        });
        textView2.setVisibility(8);
        t82Var.f();
    }

    public static bk6 y0(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            ArrayList arrayList = ck6.f(i2).J;
            if (i >= arrayList.size()) {
                i -= arrayList.size();
            } else {
                return (bk6) arrayList.get(i);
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
        if (i == sv7.I4) {
            if (ck6.g() == 0) {
                dismiss();
            } else {
                this.i1.f();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        sv7.e().n(this, sv7.I4);
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int u0 = eyb.u0(eyb.b5, this.H0);
            Drawable drawable = this.j1;
            if (drawable != null && u0 != this.o1) {
                this.o1 = u0;
                drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void z0() {
        xc9 xc9Var = this.h1;
        if (xc9Var.getChildCount() <= 0) {
            int paddingTop = xc9Var.getPaddingTop();
            this.l1 = paddingTop;
            xc9Var.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = xc9Var.getChildAt(0);
        of9 of9Var = (of9) xc9Var.I(childAt);
        int top = childAt.getTop() - bm.M(8.0f);
        if (top > 0 && of9Var != null && of9Var.b() == 0) {
            i = top;
        }
        if (this.l1 != i) {
            this.l1 = i;
            xc9Var.setTopGlowOffset(i);
            this.b.invalidate();
        }
    }
}
