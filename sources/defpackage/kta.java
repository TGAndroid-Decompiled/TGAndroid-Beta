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
public final class kta extends vy0 implements kv7 {
    public final tc9 h1;
    public final t82 i1;
    public final Drawable j1;
    public TextView k1;
    public int l1;
    public boolean m1;
    public final jta n1;
    public int o1;

    public kta(Context context, jta jtaVar, rxb rxbVar) {
        super(1, rxbVar, context, false);
        ov7.e().b(this, ov7.I4);
        this.n1 = jtaVar;
        G();
        Drawable mutate = context.getResources().getDrawable(2131232755).mutate();
        this.j1 = mutate;
        int i = vxb.b5;
        mutate.setColorFilter(new PorterDuffColorFilter(vxb.u0(i, this.H0), PorterDuff.Mode.MULTIPLY));
        q86 q86Var = new q86((byte) 24, context, this);
        this.b = q86Var;
        q86Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, 0, i2, 0);
        tc9 tc9Var = new tc9((byte) 5, context, this);
        this.h1 = tc9Var;
        getContext();
        tc9Var.setLayoutManager(new lb6(1, false));
        t82 t82Var = new t82(this, context, (byte) 14);
        this.i1 = t82Var;
        tc9Var.setAdapter(t82Var);
        tc9Var.setVerticalScrollBarEnabled(false);
        tc9Var.setClipToPadding(false);
        tc9Var.setEnabled(true);
        xyb.l(tc9Var, 21, vxb.u5, rxbVar);
        tc9Var.setOnScrollListener(new wo7(this, (byte) 25));
        tc9Var.setOnItemClickListener(new dc9(this, (byte) 10));
        this.b.addView(tc9Var, x2f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        View view = new View(context);
        view.setBackgroundResource(2131231244);
        this.b.addView(view, x2f.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        b6 b6Var = new b6(context, (byte) 26);
        xyb.h(vxb.X5, null, b6Var);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        int i3 = vxb.Ri;
        xyb.X(textView, i3, null);
        textView.setGravity(17);
        tv9 c0 = vxb.c0(vxb.v0(null, i3, false) & 268435455, 0, -1);
        tyb g = xyb.g(i3, 15);
        textView.setBackground(c0);
        xyb.j(textView, c0, null, g, null);
        textView.setPadding(bm.M(33.0f), 0, bm.M(33.0f), 0);
        textView.setText(fi6.M0(2131752564, null).toUpperCase());
        textView.setTypeface(bm.o());
        b6Var.addView(textView, x2f.e(-2, -1, 51));
        LinearLayout i4 = ms9.i(context, 0);
        tv9 c02 = vxb.c0(vxb.v0(null, i3, false) & 268435455, 0, -1);
        tyb g2 = xyb.g(i3, 15);
        i4.setBackground(c02);
        xyb.j(i4, c02, null, g2, null);
        i4.setPadding(bm.M(33.0f), 0, bm.M(33.0f), 0);
        b6Var.addView(i4, x2f.e(-2, -1, 53));
        TextView textView2 = new TextView(context);
        zs8.w(textView2, 1, 13.0f);
        xyb.X(textView2, vxb.Ui, null);
        textView2.setGravity(17);
        int M = bm.M(11.0f);
        int i5 = vxb.Ti;
        ShapeDrawable Y = vxb.Y(M, vxb.v0(null, i5, false));
        tyb M2 = xyb.M(i5);
        textView2.setBackground(Y);
        xyb.j(textView2, Y, M2, null, null);
        textView2.setMinWidth(bm.M(23.0f));
        textView2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), bm.M(1.0f));
        TextView m = zs8.m(i4, textView2, x2f.t(-2, 23, 16, 0, 0, 10, 0), context);
        m.setTextSize(1, 14.0f);
        xyb.X(m, i3, null);
        m.setGravity(17);
        m.setCompoundDrawablePadding(bm.M(8.0f));
        m.setText(fi6.M0(2131745274, null).toUpperCase());
        m.setTypeface(bm.o());
        i4.addView(m, x2f.r(-2, -2, 16));
        xyb.h(i, rxbVar, b6Var);
        this.b.addView(b6Var, x2f.e(-1, 48, 83));
        textView.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
        xyb.X(textView, vxb.k7, rxbVar);
        textView.setText(fi6.M0(2131744400, null));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final kta b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                kta ktaVar = this.b;
                switch (b) {
                    case 0:
                        for (int i6 = 0; i6 < 4; i6++) {
                            Utilities.d.b(new qj6(zj6.f(i6), (byte) 5));
                        }
                        ktaVar.dismiss();
                        return;
                    default:
                        ktaVar.dismiss();
                        return;
                }
            }
        });
        xyb.X(m, vxb.h5, rxbVar);
        m.setText(fi6.M0(2131752000, null).toUpperCase());
        i4.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
        i4.setOnClickListener(new View.OnClickListener(this) {
            public final kta b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                kta ktaVar = this.b;
                switch (b) {
                    case 0:
                        for (int i6 = 0; i6 < 4; i6++) {
                            Utilities.d.b(new qj6(zj6.f(i6), (byte) 5));
                        }
                        ktaVar.dismiss();
                        return;
                    default:
                        ktaVar.dismiss();
                        return;
                }
            }
        });
        textView2.setVisibility(8);
        t82Var.f();
    }

    public static yj6 y0(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            ArrayList arrayList = zj6.f(i2).J;
            if (i >= arrayList.size()) {
                i -= arrayList.size();
            } else {
                return (yj6) arrayList.get(i);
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
        if (i == ov7.I4) {
            if (zj6.g() == 0) {
                dismiss();
            } else {
                this.i1.f();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ov7.e().n(this, ov7.I4);
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int u0 = vxb.u0(vxb.b5, this.H0);
            Drawable drawable = this.j1;
            if (drawable != null && u0 != this.o1) {
                this.o1 = u0;
                drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void z0() {
        tc9 tc9Var = this.h1;
        if (tc9Var.getChildCount() <= 0) {
            int paddingTop = tc9Var.getPaddingTop();
            this.l1 = paddingTop;
            tc9Var.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = tc9Var.getChildAt(0);
        kf9 kf9Var = (kf9) tc9Var.I(childAt);
        int top = childAt.getTop() - bm.M(8.0f);
        if (top > 0 && kf9Var != null && kf9Var.b() == 0) {
            i = top;
        }
        if (this.l1 != i) {
            this.l1 = i;
            tc9Var.setTopGlowOffset(i);
            this.b.invalidate();
        }
    }
}
