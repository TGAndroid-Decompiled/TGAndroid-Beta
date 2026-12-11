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
public final class bsa extends vy0 implements nu7 {
    public final k3a h1;
    public final t82 i1;
    public final Drawable j1;
    public TextView k1;
    public int l1;
    public boolean m1;
    public final asa n1;
    public int o1;

    public bsa(Context context, asa asaVar, ewb ewbVar) {
        super(1, ewbVar, context, false);
        ru7.e().b(this, ru7.I4);
        this.n1 = asaVar;
        F();
        Drawable mutate = context.getResources().getDrawable(2131232755).mutate();
        this.j1 = mutate;
        int i = jwb.h5;
        mutate.setColorFilter(new PorterDuffColorFilter(jwb.w0(i, this.H0), PorterDuff.Mode.MULTIPLY));
        u76 u76Var = new u76((byte) 24, context, this);
        this.b = u76Var;
        u76Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, 0, i2, 0);
        k3a k3aVar = new k3a((byte) 4, context, this);
        this.h1 = k3aVar;
        getContext();
        k3aVar.setLayoutManager(new pa6(1, false));
        t82 t82Var = new t82(this, context, (byte) 14);
        this.i1 = t82Var;
        k3aVar.setAdapter(t82Var);
        k3aVar.setVerticalScrollBarEnabled(false);
        k3aVar.setClipToPadding(false);
        k3aVar.setEnabled(true);
        hxb.l(k3aVar, 21, jwb.A5, ewbVar);
        k3aVar.setOnScrollListener(new ao7(this, (byte) 25));
        k3aVar.setOnItemClickListener(new cb9(this, (byte) 10));
        this.b.addView(k3aVar, b1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        View view = new View(context);
        view.setBackgroundResource(2131231244);
        this.b.addView(view, b1f.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        b6 b6Var = new b6(context, (byte) 26);
        hxb.h(jwb.d6, null, b6Var);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        int i3 = jwb.Xi;
        hxb.X(textView, i3, null);
        textView.setGravity(17);
        pg0 f0 = jwb.f0(jwb.x0(null, i3, false) & 268435455, 0, -1);
        dxb g = hxb.g(i3, 15);
        textView.setBackground(f0);
        hxb.j(textView, f0, null, g, null);
        textView.setPadding(am.M(33.0f), 0, am.M(33.0f), 0);
        textView.setText(jh6.M0(2131752564, null).toUpperCase());
        textView.setTypeface(am.o());
        b6Var.addView(textView, b1f.e(-2, -1, 51));
        LinearLayout j = gp9.j(context, 0);
        pg0 f02 = jwb.f0(jwb.x0(null, i3, false) & 268435455, 0, -1);
        dxb g2 = hxb.g(i3, 15);
        j.setBackground(f02);
        hxb.j(j, f02, null, g2, null);
        j.setPadding(am.M(33.0f), 0, am.M(33.0f), 0);
        b6Var.addView(j, b1f.e(-2, -1, 53));
        TextView textView2 = new TextView(context);
        zr8.v(textView2, 1, 13.0f);
        hxb.X(textView2, jwb.aj, null);
        textView2.setGravity(17);
        int M = am.M(11.0f);
        int i4 = jwb.Zi;
        ShapeDrawable b0 = jwb.b0(M, jwb.x0(null, i4, false));
        dxb M2 = hxb.M(i4);
        textView2.setBackground(b0);
        hxb.j(textView2, b0, M2, null, null);
        textView2.setMinWidth(am.M(23.0f));
        textView2.setPadding(am.M(8.0f), 0, am.M(8.0f), am.M(1.0f));
        TextView m = zr8.m(j, textView2, b1f.t(-2, 23, 16, 0, 0, 10, 0), context);
        m.setTextSize(1, 14.0f);
        hxb.X(m, i3, null);
        m.setGravity(17);
        m.setCompoundDrawablePadding(am.M(8.0f));
        m.setText(jh6.M0(2131745290, null).toUpperCase());
        m.setTypeface(am.o());
        j.addView(m, b1f.r(-2, -2, 16));
        hxb.h(i, ewbVar, b6Var);
        this.b.addView(b6Var, b1f.e(-1, 48, 83));
        textView.setPadding(am.M(18.0f), 0, am.M(18.0f), 0);
        hxb.X(textView, jwb.q7, ewbVar);
        textView.setText(jh6.M0(2131744416, null));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final bsa b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                bsa bsaVar = this.b;
                switch (b) {
                    case 0:
                        for (int i5 = 0; i5 < 4; i5++) {
                            Utilities.d.b(new ui6(dj6.f(i5), (byte) 5));
                        }
                        bsaVar.dismiss();
                        return;
                    default:
                        bsaVar.dismiss();
                        return;
                }
            }
        });
        hxb.X(m, jwb.n5, ewbVar);
        m.setText(jh6.M0(2131752000, null).toUpperCase());
        j.setPadding(am.M(18.0f), 0, am.M(18.0f), 0);
        j.setOnClickListener(new View.OnClickListener(this) {
            public final bsa b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                bsa bsaVar = this.b;
                switch (b) {
                    case 0:
                        for (int i5 = 0; i5 < 4; i5++) {
                            Utilities.d.b(new ui6(dj6.f(i5), (byte) 5));
                        }
                        bsaVar.dismiss();
                        return;
                    default:
                        bsaVar.dismiss();
                        return;
                }
            }
        });
        textView2.setVisibility(8);
        t82Var.f();
    }

    public static cj6 y0(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            ArrayList arrayList = dj6.f(i2).J;
            if (i >= arrayList.size()) {
                i -= arrayList.size();
            } else {
                return (cj6) arrayList.get(i);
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
        if (i == ru7.I4) {
            if (dj6.g() == 0) {
                dismiss();
            } else {
                this.i1.f();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ru7.e().n(this, ru7.I4);
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int w0 = jwb.w0(jwb.h5, this.H0);
            Drawable drawable = this.j1;
            if (drawable != null && w0 != this.o1) {
                this.o1 = w0;
                drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void z0() {
        k3a k3aVar = this.h1;
        if (k3aVar.getChildCount() <= 0) {
            int paddingTop = k3aVar.getPaddingTop();
            this.l1 = paddingTop;
            k3aVar.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = k3aVar.getChildAt(0);
        ie9 ie9Var = (ie9) k3aVar.H(childAt);
        int top = childAt.getTop() - am.M(8.0f);
        if (top > 0 && ie9Var != null && ie9Var.b() == 0) {
            i = top;
        }
        if (this.l1 != i) {
            this.l1 = i;
            k3aVar.setTopGlowOffset(i);
            this.b.invalidate();
        }
    }
}
