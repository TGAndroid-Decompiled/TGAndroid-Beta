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
public final class tpa extends ly0 implements as7 {
    public final s1a h1;
    public final q30 i1;
    public final Drawable j1;
    public TextView k1;
    public int l1;
    public boolean m1;
    public final spa n1;
    public int o1;

    public tpa(Context context, spa spaVar, stb stbVar) {
        super(1, stbVar, context, false);
        es7.e().b(this, es7.G4);
        this.n1 = spaVar;
        F();
        Drawable mutate = context.getResources().getDrawable(2131232748).mutate();
        this.j1 = mutate;
        int i = wtb.h5;
        mutate.setColorFilter(new PorterDuffColorFilter(wtb.v0(i, this.H0), PorterDuff.Mode.MULTIPLY));
        b66 b66Var = new b66((byte) 24, context, this);
        this.b = b66Var;
        b66Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, 0, i2, 0);
        s1a s1aVar = new s1a((byte) 3, context, this);
        this.h1 = s1aVar;
        getContext();
        s1aVar.setLayoutManager(new w86(1, false));
        q30 q30Var = new q30(this, context, (byte) 15);
        this.i1 = q30Var;
        s1aVar.setAdapter(q30Var);
        s1aVar.setVerticalScrollBarEnabled(false);
        s1aVar.setClipToPadding(false);
        s1aVar.setEnabled(true);
        uub.l(s1aVar, 21, wtb.A5, stbVar);
        s1aVar.setOnScrollListener(new mu7(this, (byte) 23));
        s1aVar.setOnItemClickListener(new d99(this, (byte) 9));
        this.b.addView(s1aVar, sye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        View view = new View(context);
        view.setBackgroundResource(2131231244);
        this.b.addView(view, sye.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        b6 b6Var = new b6(context, (byte) 26);
        uub.h(wtb.d6, null, b6Var);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        int i3 = wtb.Zi;
        uub.X(textView, i3, null);
        textView.setGravity(17);
        fg0 f0 = wtb.f0(wtb.w0(null, i3, false) & 268435455, 0, -1);
        qub g = uub.g(i3, 15);
        textView.setBackground(f0);
        uub.j(textView, f0, null, g, null);
        textView.setPadding(pl.M(33.0f), 0, pl.M(33.0f), 0);
        textView.setText(qf6.M0(2131752562, null).toUpperCase());
        textView.setTypeface(pl.o());
        b6Var.addView(textView, sye.e(-2, -1, 51));
        LinearLayout i4 = ep9.i(context, 0);
        fg0 f02 = wtb.f0(wtb.w0(null, i3, false) & 268435455, 0, -1);
        qub g2 = uub.g(i3, 15);
        i4.setBackground(f02);
        uub.j(i4, f02, null, g2, null);
        i4.setPadding(pl.M(33.0f), 0, pl.M(33.0f), 0);
        b6Var.addView(i4, sye.e(-2, -1, 53));
        TextView textView2 = new TextView(context);
        op8.v(textView2, 1, 13.0f);
        uub.X(textView2, wtb.cj, null);
        textView2.setGravity(17);
        int M = pl.M(11.0f);
        int i5 = wtb.bj;
        ShapeDrawable b0 = wtb.b0(M, wtb.w0(null, i5, false));
        qub M2 = uub.M(i5);
        textView2.setBackground(b0);
        uub.j(textView2, b0, M2, null, null);
        textView2.setMinWidth(pl.M(23.0f));
        textView2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), pl.M(1.0f));
        TextView m = op8.m(i4, textView2, sye.t(-2, 23, 16, 0, 0, 10, 0), context);
        m.setTextSize(1, 14.0f);
        uub.X(m, i3, null);
        m.setGravity(17);
        m.setCompoundDrawablePadding(pl.M(8.0f));
        m.setText(qf6.M0(2131745353, null).toUpperCase());
        m.setTypeface(pl.o());
        i4.addView(m, sye.r(-2, -2, 16));
        uub.h(i, stbVar, b6Var);
        this.b.addView(b6Var, sye.e(-1, 48, 83));
        textView.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
        uub.X(textView, wtb.q7, stbVar);
        textView.setText(qf6.M0(2131744481, null));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final tpa b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                tpa tpaVar = this.b;
                switch (b) {
                    case 0:
                        for (int i6 = 0; i6 < 4; i6++) {
                            Utilities.d.b(new bh6(kh6.f(i6), (byte) 5));
                        }
                        tpaVar.dismiss();
                        return;
                    default:
                        tpaVar.dismiss();
                        return;
                }
            }
        });
        uub.X(m, wtb.n5, stbVar);
        m.setText(qf6.M0(2131751998, null).toUpperCase());
        i4.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
        i4.setOnClickListener(new View.OnClickListener(this) {
            public final tpa b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                tpa tpaVar = this.b;
                switch (b) {
                    case 0:
                        for (int i6 = 0; i6 < 4; i6++) {
                            Utilities.d.b(new bh6(kh6.f(i6), (byte) 5));
                        }
                        tpaVar.dismiss();
                        return;
                    default:
                        tpaVar.dismiss();
                        return;
                }
            }
        });
        textView2.setVisibility(8);
        q30Var.f();
    }

    public static jh6 y0(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            ArrayList arrayList = kh6.f(i2).J;
            if (i >= arrayList.size()) {
                i -= arrayList.size();
            } else {
                return (jh6) arrayList.get(i);
            }
        }
        return null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.G4) {
            if (kh6.g() == 0) {
                dismiss();
            } else {
                this.i1.f();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        es7.e().n(this, es7.G4);
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int v0 = wtb.v0(wtb.h5, this.H0);
            Drawable drawable = this.j1;
            if (drawable != null && v0 != this.o1) {
                this.o1 = v0;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0() {
        s1a s1aVar = this.h1;
        if (s1aVar.getChildCount() <= 0) {
            int paddingTop = s1aVar.getPaddingTop();
            this.l1 = paddingTop;
            s1aVar.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = s1aVar.getChildAt(0);
        wb9 wb9Var = (wb9) s1aVar.H(childAt);
        int top = childAt.getTop() - pl.M(8.0f);
        if (top > 0 && wb9Var != null && wb9Var.b() == 0) {
            i = top;
        }
        if (this.l1 != i) {
            this.l1 = i;
            s1aVar.setTopGlowOffset(i);
            this.b.invalidate();
        }
    }
}
