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
public final class spa extends ky0 implements zr7 {
    public final r1a h1;
    public final p30 i1;
    public final Drawable j1;
    public TextView k1;
    public int l1;
    public boolean m1;
    public final rpa n1;
    public int o1;

    public spa(Context context, rpa rpaVar, rtb rtbVar) {
        super(1, rtbVar, context, false);
        ds7.e().b(this, ds7.G4);
        this.n1 = rpaVar;
        F();
        Drawable mutate = context.getResources().getDrawable(2131232748).mutate();
        this.j1 = mutate;
        int i = wtb.h5;
        mutate.setColorFilter(new PorterDuffColorFilter(wtb.v0(i, this.H0), PorterDuff.Mode.MULTIPLY));
        z56 z56Var = new z56((byte) 24, context, this);
        this.b = z56Var;
        z56Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, 0, i2, 0);
        r1a r1aVar = new r1a((byte) 3, context, this);
        this.h1 = r1aVar;
        getContext();
        r1aVar.setLayoutManager(new u86(1, false));
        p30 p30Var = new p30(this, context, (byte) 15);
        this.i1 = p30Var;
        r1aVar.setAdapter(p30Var);
        r1aVar.setVerticalScrollBarEnabled(false);
        r1aVar.setClipToPadding(false);
        r1aVar.setEnabled(true);
        uub.l(r1aVar, 21, wtb.A5, rtbVar);
        r1aVar.setOnScrollListener(new lu7(this, (byte) 23));
        r1aVar.setOnItemClickListener(new c99(this, (byte) 9));
        this.b.addView(r1aVar, sye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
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
        eg0 f0 = wtb.f0(wtb.w0(null, i3, false) & 268435455, 0, -1);
        qub g = uub.g(i3, 15);
        textView.setBackground(f0);
        uub.j(textView, f0, null, g, null);
        textView.setPadding(ol.M(33.0f), 0, ol.M(33.0f), 0);
        textView.setText(of6.M0(2131752562, null).toUpperCase());
        textView.setTypeface(ol.o());
        b6Var.addView(textView, sye.e(-2, -1, 51));
        LinearLayout j = cn9.j(context, 0);
        eg0 f02 = wtb.f0(wtb.w0(null, i3, false) & 268435455, 0, -1);
        qub g2 = uub.g(i3, 15);
        j.setBackground(f02);
        uub.j(j, f02, null, g2, null);
        j.setPadding(ol.M(33.0f), 0, ol.M(33.0f), 0);
        b6Var.addView(j, sye.e(-2, -1, 53));
        TextView textView2 = new TextView(context);
        np8.v(textView2, 1, 13.0f);
        uub.X(textView2, wtb.cj, null);
        textView2.setGravity(17);
        int M = ol.M(11.0f);
        int i4 = wtb.bj;
        ShapeDrawable b0 = wtb.b0(M, wtb.w0(null, i4, false));
        qub M2 = uub.M(i4);
        textView2.setBackground(b0);
        uub.j(textView2, b0, M2, null, null);
        textView2.setMinWidth(ol.M(23.0f));
        textView2.setPadding(ol.M(8.0f), 0, ol.M(8.0f), ol.M(1.0f));
        TextView m = np8.m(j, textView2, sye.t(-2, 23, 16, 0, 0, 10, 0), context);
        m.setTextSize(1, 14.0f);
        uub.X(m, i3, null);
        m.setGravity(17);
        m.setCompoundDrawablePadding(ol.M(8.0f));
        m.setText(of6.M0(2131745355, null).toUpperCase());
        m.setTypeface(ol.o());
        j.addView(m, sye.r(-2, -2, 16));
        uub.h(i, rtbVar, b6Var);
        this.b.addView(b6Var, sye.e(-1, 48, 83));
        textView.setPadding(ol.M(18.0f), 0, ol.M(18.0f), 0);
        uub.X(textView, wtb.q7, rtbVar);
        textView.setText(of6.M0(2131744483, null));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final spa b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                spa spaVar = this.b;
                switch (b) {
                    case 0:
                        for (int i5 = 0; i5 < 4; i5++) {
                            Utilities.d.c(new zg6(ih6.f(i5), (byte) 5));
                        }
                        spaVar.dismiss();
                        return;
                    default:
                        spaVar.dismiss();
                        return;
                }
            }
        });
        uub.X(m, wtb.n5, rtbVar);
        m.setText(of6.M0(2131751998, null).toUpperCase());
        j.setPadding(ol.M(18.0f), 0, ol.M(18.0f), 0);
        j.setOnClickListener(new View.OnClickListener(this) {
            public final spa b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                spa spaVar = this.b;
                switch (b) {
                    case 0:
                        for (int i5 = 0; i5 < 4; i5++) {
                            Utilities.d.c(new zg6(ih6.f(i5), (byte) 5));
                        }
                        spaVar.dismiss();
                        return;
                    default:
                        spaVar.dismiss();
                        return;
                }
            }
        });
        textView2.setVisibility(8);
        p30Var.f();
    }

    public static hh6 y0(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            ArrayList arrayList = ih6.f(i2).J;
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
        if (i == ds7.G4) {
            if (ih6.g() == 0) {
                dismiss();
            } else {
                this.i1.f();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ds7.e().n(this, ds7.G4);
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
            ue4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0() {
        r1a r1aVar = this.h1;
        if (r1aVar.getChildCount() <= 0) {
            int paddingTop = r1aVar.getPaddingTop();
            this.l1 = paddingTop;
            r1aVar.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = r1aVar.getChildAt(0);
        vb9 vb9Var = (vb9) r1aVar.H(childAt);
        int top = childAt.getTop() - ol.M(8.0f);
        if (top > 0 && vb9Var != null && vb9Var.b() == 0) {
            i = top;
        }
        if (this.l1 != i) {
            this.l1 = i;
            r1aVar.setTopGlowOffset(i);
            this.b.invalidate();
        }
    }
}
