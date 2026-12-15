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
public final class qta extends vy0 implements qv7 {
    public final zc9 h1;
    public final t82 i1;
    public final Drawable j1;
    public TextView k1;
    public int l1;
    public boolean m1;
    public final pta n1;
    public int o1;

    public qta(Context context, pta ptaVar, cyb cybVar) {
        super(1, cybVar, context, false);
        uv7.e().b(this, uv7.I4);
        this.n1 = ptaVar;
        G();
        Drawable mutate = context.getResources().getDrawable(2131232755).mutate();
        this.j1 = mutate;
        int i = gyb.b5;
        mutate.setColorFilter(new PorterDuffColorFilter(gyb.u0(i, this.H0), PorterDuff.Mode.MULTIPLY));
        v86 v86Var = new v86((byte) 24, context, this);
        this.b = v86Var;
        v86Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, 0, i2, 0);
        zc9 zc9Var = new zc9((byte) 5, context, this);
        this.h1 = zc9Var;
        getContext();
        zc9Var.setLayoutManager(new qb6(1, false));
        t82 t82Var = new t82(this, context, (byte) 14);
        this.i1 = t82Var;
        zc9Var.setAdapter(t82Var);
        zc9Var.setVerticalScrollBarEnabled(false);
        zc9Var.setClipToPadding(false);
        zc9Var.setEnabled(true);
        izb.l(zc9Var, 21, gyb.u5, cybVar);
        zc9Var.setOnScrollListener(new cp7(this, (byte) 25));
        zc9Var.setOnItemClickListener(new jc9(this, (byte) 10));
        this.b.addView(zc9Var, l3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        View view = new View(context);
        view.setBackgroundResource(2131231244);
        this.b.addView(view, l3f.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        b6 b6Var = new b6(context, (byte) 26);
        izb.h(gyb.X5, null, b6Var);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        int i3 = gyb.Ri;
        izb.X(textView, i3, null);
        textView.setGravity(17);
        zv9 c0 = gyb.c0(gyb.v0(null, i3, false) & 268435455, 0, -1);
        ezb g = izb.g(i3, 15);
        textView.setBackground(c0);
        izb.j(textView, c0, null, g, null);
        textView.setPadding(bm.M(33.0f), 0, bm.M(33.0f), 0);
        textView.setText(ki6.M0(2131752564, null).toUpperCase());
        textView.setTypeface(bm.o());
        b6Var.addView(textView, l3f.e(-2, -1, 51));
        LinearLayout i4 = ss9.i(context, 0);
        zv9 c02 = gyb.c0(gyb.v0(null, i3, false) & 268435455, 0, -1);
        ezb g2 = izb.g(i3, 15);
        i4.setBackground(c02);
        izb.j(i4, c02, null, g2, null);
        i4.setPadding(bm.M(33.0f), 0, bm.M(33.0f), 0);
        b6Var.addView(i4, l3f.e(-2, -1, 53));
        TextView textView2 = new TextView(context);
        ft8.w(textView2, 1, 13.0f);
        izb.X(textView2, gyb.Ui, null);
        textView2.setGravity(17);
        int M = bm.M(11.0f);
        int i5 = gyb.Ti;
        ShapeDrawable Y = gyb.Y(M, gyb.v0(null, i5, false));
        ezb M2 = izb.M(i5);
        textView2.setBackground(Y);
        izb.j(textView2, Y, M2, null, null);
        textView2.setMinWidth(bm.M(23.0f));
        textView2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), bm.M(1.0f));
        TextView m = ft8.m(i4, textView2, l3f.t(-2, 23, 16, 0, 0, 10, 0), context);
        m.setTextSize(1, 14.0f);
        izb.X(m, i3, null);
        m.setGravity(17);
        m.setCompoundDrawablePadding(bm.M(8.0f));
        m.setText(ki6.M0(2131745274, null).toUpperCase());
        m.setTypeface(bm.o());
        i4.addView(m, l3f.r(-2, -2, 16));
        izb.h(i, cybVar, b6Var);
        this.b.addView(b6Var, l3f.e(-1, 48, 83));
        textView.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
        izb.X(textView, gyb.k7, cybVar);
        textView.setText(ki6.M0(2131744400, null));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final qta b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                qta qtaVar = this.b;
                switch (b) {
                    case 0:
                        for (int i6 = 0; i6 < 4; i6++) {
                            Utilities.d.b(new vj6(ek6.f(i6), (byte) 5));
                        }
                        qtaVar.dismiss();
                        return;
                    default:
                        qtaVar.dismiss();
                        return;
                }
            }
        });
        izb.X(m, gyb.h5, cybVar);
        m.setText(ki6.M0(2131752000, null).toUpperCase());
        i4.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
        i4.setOnClickListener(new View.OnClickListener(this) {
            public final qta b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                qta qtaVar = this.b;
                switch (b) {
                    case 0:
                        for (int i6 = 0; i6 < 4; i6++) {
                            Utilities.d.b(new vj6(ek6.f(i6), (byte) 5));
                        }
                        qtaVar.dismiss();
                        return;
                    default:
                        qtaVar.dismiss();
                        return;
                }
            }
        });
        textView2.setVisibility(8);
        t82Var.f();
    }

    public static dk6 y0(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            ArrayList arrayList = ek6.f(i2).J;
            if (i >= arrayList.size()) {
                i -= arrayList.size();
            } else {
                return (dk6) arrayList.get(i);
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
        if (i == uv7.I4) {
            if (ek6.g() == 0) {
                dismiss();
            } else {
                this.i1.f();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        uv7.e().n(this, uv7.I4);
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int u0 = gyb.u0(gyb.b5, this.H0);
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
        zc9 zc9Var = this.h1;
        if (zc9Var.getChildCount() <= 0) {
            int paddingTop = zc9Var.getPaddingTop();
            this.l1 = paddingTop;
            zc9Var.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = zc9Var.getChildAt(0);
        qf9 qf9Var = (qf9) zc9Var.I(childAt);
        int top = childAt.getTop() - bm.M(8.0f);
        if (top > 0 && qf9Var != null && qf9Var.b() == 0) {
            i = top;
        }
        if (this.l1 != i) {
            this.l1 = i;
            zc9Var.setTopGlowOffset(i);
            this.b.invalidate();
        }
    }
}
