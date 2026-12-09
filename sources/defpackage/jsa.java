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
public final class jsa extends vy0 implements zu7 {
    public final t3a h1;
    public final a40 i1;
    public final Drawable j1;
    public TextView k1;
    public int l1;
    public boolean m1;
    public final isa n1;
    public int o1;

    public jsa(Context context, isa isaVar, iwb iwbVar) {
        super(1, iwbVar, context, false);
        dv7.e().b(this, dv7.I4);
        this.n1 = isaVar;
        G();
        Drawable mutate = context.getResources().getDrawable(2131232755).mutate();
        this.j1 = mutate;
        int i = nwb.h5;
        mutate.setColorFilter(new PorterDuffColorFilter(nwb.w0(i, this.H0), PorterDuff.Mode.MULTIPLY));
        i46 i46Var = new i46((byte) 25, context, this);
        this.b = i46Var;
        i46Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, 0, i2, 0);
        t3a t3aVar = new t3a((byte) 4, context, this);
        this.h1 = t3aVar;
        getContext();
        t3aVar.setLayoutManager(new ra6(1, false));
        a40 a40Var = new a40(this, context, (byte) 15);
        this.i1 = a40Var;
        t3aVar.setAdapter(a40Var);
        t3aVar.setVerticalScrollBarEnabled(false);
        t3aVar.setClipToPadding(false);
        t3aVar.setEnabled(true);
        lxb.l(t3aVar, 21, nwb.A5, iwbVar);
        t3aVar.setOnScrollListener(new no7(this, (byte) 25));
        t3aVar.setOnItemClickListener(new lb9(this, (byte) 10));
        this.b.addView(t3aVar, k1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        View view = new View(context);
        view.setBackgroundResource(2131231244);
        this.b.addView(view, k1f.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        b6 b6Var = new b6(context, (byte) 26);
        lxb.h(nwb.d6, null, b6Var);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        int i3 = nwb.Xi;
        lxb.X(textView, i3, null);
        textView.setGravity(17);
        pg0 f0 = nwb.f0(nwb.x0(null, i3, false) & 268435455, 0, -1);
        hxb g = lxb.g(i3, 15);
        textView.setBackground(f0);
        lxb.j(textView, f0, null, g, null);
        textView.setPadding(bm.M(33.0f), 0, bm.M(33.0f), 0);
        textView.setText(kh6.M0(2131752563, null).toUpperCase());
        textView.setTypeface(bm.o());
        b6Var.addView(textView, k1f.e(-2, -1, 51));
        LinearLayout j = op9.j(context, 0);
        pg0 f02 = nwb.f0(nwb.x0(null, i3, false) & 268435455, 0, -1);
        hxb g2 = lxb.g(i3, 15);
        j.setBackground(f02);
        lxb.j(j, f02, null, g2, null);
        j.setPadding(bm.M(33.0f), 0, bm.M(33.0f), 0);
        b6Var.addView(j, k1f.e(-2, -1, 53));
        TextView textView2 = new TextView(context);
        js8.v(textView2, 1, 13.0f);
        lxb.X(textView2, nwb.aj, null);
        textView2.setGravity(17);
        int M = bm.M(11.0f);
        int i4 = nwb.Zi;
        ShapeDrawable b0 = nwb.b0(M, nwb.x0(null, i4, false));
        hxb M2 = lxb.M(i4);
        textView2.setBackground(b0);
        lxb.j(textView2, b0, M2, null, null);
        textView2.setMinWidth(bm.M(23.0f));
        textView2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), bm.M(1.0f));
        TextView m = js8.m(j, textView2, k1f.t(-2, 23, 16, 0, 0, 10, 0), context);
        m.setTextSize(1, 14.0f);
        lxb.X(m, i3, null);
        m.setGravity(17);
        m.setCompoundDrawablePadding(bm.M(8.0f));
        m.setText(kh6.M0(2131745304, null).toUpperCase());
        m.setTypeface(bm.o());
        j.addView(m, k1f.r(-2, -2, 16));
        lxb.h(i, iwbVar, b6Var);
        this.b.addView(b6Var, k1f.e(-1, 48, 83));
        textView.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
        lxb.X(textView, nwb.q7, iwbVar);
        textView.setText(kh6.M0(2131744430, null));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final jsa b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                jsa jsaVar = this.b;
                switch (b) {
                    case 0:
                        for (int i5 = 0; i5 < 4; i5++) {
                            Utilities.d.b(new vi6(ej6.f(i5), (byte) 5));
                        }
                        jsaVar.dismiss();
                        return;
                    default:
                        jsaVar.dismiss();
                        return;
                }
            }
        });
        lxb.X(m, nwb.n5, iwbVar);
        m.setText(kh6.M0(2131751999, null).toUpperCase());
        j.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
        j.setOnClickListener(new View.OnClickListener(this) {
            public final jsa b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                jsa jsaVar = this.b;
                switch (b) {
                    case 0:
                        for (int i5 = 0; i5 < 4; i5++) {
                            Utilities.d.b(new vi6(ej6.f(i5), (byte) 5));
                        }
                        jsaVar.dismiss();
                        return;
                    default:
                        jsaVar.dismiss();
                        return;
                }
            }
        });
        textView2.setVisibility(8);
        a40Var.f();
    }

    public static dj6 y0(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            ArrayList arrayList = ej6.f(i2).J;
            if (i >= arrayList.size()) {
                i -= arrayList.size();
            } else {
                return (dj6) arrayList.get(i);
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
        if (i == dv7.I4) {
            if (ej6.g() == 0) {
                dismiss();
            } else {
                this.i1.f();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        dv7.e().n(this, dv7.I4);
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int w0 = nwb.w0(nwb.h5, this.H0);
            Drawable drawable = this.j1;
            if (drawable != null && w0 != this.o1) {
                this.o1 = w0;
                drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final void z0() {
        t3a t3aVar = this.h1;
        if (t3aVar.getChildCount() <= 0) {
            int paddingTop = t3aVar.getPaddingTop();
            this.l1 = paddingTop;
            t3aVar.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = t3aVar.getChildAt(0);
        re9 re9Var = (re9) t3aVar.H(childAt);
        int top = childAt.getTop() - bm.M(8.0f);
        if (top > 0 && re9Var != null && re9Var.b() == 0) {
            i = top;
        }
        if (this.l1 != i) {
            this.l1 = i;
            t3aVar.setTopGlowOffset(i);
            this.b.invalidate();
        }
    }
}
