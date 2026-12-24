package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.a;
public final class ar2 extends er2 {
    public final byte h;
    public final gr2 n;

    public ar2(gr2 gr2Var, Context context, byte b) {
        super(gr2Var, context);
        int i;
        this.h = b;
        switch (b) {
            case 1:
                this.n = gr2Var;
                super(gr2Var, context);
                pmc pmcVar = new pmc(context, gr2Var.a, 0, false, new uq2(gr2Var, (byte) 5), new vq2(gr2Var, (byte) 5), null, gr2Var.H0);
                this.d = pmcVar;
                pmcVar.z1();
                pmc pmcVar2 = this.d;
                pmcVar2.g3.r = false;
                pmcVar2.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, bm.M(60.0f) + bm.n);
                this.d.l(new zq2(this, (byte) 2));
                this.c.addView(this.d, 0, n6f.c(-1.0f, -1));
                a aVar = new a(context, gr2Var.H0);
                this.a = aVar;
                aVar.setOccupyStatusBar(false);
                a aVar2 = this.a;
                int i2 = p0c.A6;
                r1c.l(aVar2, 5, i2, gr2Var.H0);
                r1c.l(this.a, 3, p0c.t8, gr2Var.H0);
                this.a.setBackButtonImage(2131231248);
                r1c.l(this.a, 1, p0c.s8, gr2Var.H0);
                this.a.setTitle(wi6.M0(2131751842, null));
                this.a.getTitleTextView().setTranslationX(-bm.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new ui2(this, (byte) 6));
                this.c.addView(this.a, n6f.e(-1, 56, 48));
                LinearLayout i3 = nu9.i(context, 0);
                i3.setPadding(bm.M(7.0f), 0, bm.M(7.0f), bm.M(12.0f));
                l61 l61Var = new l61(gr2Var.H0, context, true);
                l61Var.e();
                int i4 = p0c.X5;
                l61Var.setColor(fp2.f(0.125f, p0c.u0(i4, gr2Var.H0), p0c.u0(i2, gr2Var.H0)));
                l61Var.setText(wi6.M0(2131751856, null));
                l61Var.f();
                if (l61Var.getBackground() != null) {
                    Drawable background = l61Var.getBackground();
                    k0c k0cVar = gr2Var.H0;
                    l61Var.setBackground(background);
                    m1c o = r1c.o(l61Var, true);
                    o.d = background;
                    o.e = null;
                    o.f = null;
                    if (background != null) {
                        l1c l1cVar = new l1c();
                        o.e = l1cVar;
                        l1cVar.c(i4, i2, 3, 0.125f, k0cVar);
                        l1cVar.g = r1c.t(background);
                    }
                }
                l61Var.setOnClickListener(new View.OnClickListener(this) {
                    public final ar2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        ar2 ar2Var = this.b;
                        switch (b2) {
                            case 0:
                                ar2Var.n.C1.f(false, true);
                                return;
                            default:
                                ar2Var.n.C1.f(true, true);
                                return;
                        }
                    }
                });
                i3.addView(l61Var, n6f.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                l61 l61Var2 = new l61(gr2Var.H0, context, true);
                l61Var2.setText(wi6.M0(2131751858, null));
                l61Var2.f();
                l61Var2.setOnClickListener(new View.OnClickListener(this) {
                    public final ar2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        ar2 ar2Var = this.b;
                        switch (b2) {
                            case 0:
                                ar2Var.n.C1.f(false, true);
                                return;
                            default:
                                ar2Var.n.C1.f(true, true);
                                return;
                        }
                    }
                });
                i3.addView(l61Var2, n6f.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                this.c.addView(i3, n6f.f(-2.0f, -1, 80, 0, 0, 0, bm.n));
                a();
                return;
            default:
                this.n = gr2Var;
                bm.F2(this.b);
                pmc pmcVar3 = new pmc(context, gr2Var.a, 0, false, new uq2(gr2Var, (byte) 3), new vq2(gr2Var, (byte) 2), null, gr2Var.H0);
                this.d = pmcVar3;
                pmcVar3.z1();
                pmc pmcVar4 = this.d;
                pmcVar4.g3.r = false;
                pmcVar4.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, bm.M(60.0f) + bm.n);
                this.c.addView(gr2Var.w1, n6f.g());
                this.c.addView(this.d, 0, n6f.c(-1.0f, -1));
                this.c.addView(gr2Var.y1, n6f.g());
                a aVar3 = new a(context, gr2Var.H0);
                this.a = aVar3;
                aVar3.setOccupyStatusBar(false);
                r1c.l(this.a, 5, p0c.A6, gr2Var.H0);
                r1c.l(this.a, 3, p0c.t8, gr2Var.H0);
                a aVar4 = this.a;
                boolean z = gr2Var.D1;
                if (z) {
                    i = 2131231249;
                } else {
                    i = 2131231248;
                }
                aVar4.setBackButtonImage(i);
                r1c.l(this.a, 1, p0c.s8, gr2Var.H0);
                this.a.setTitle(wi6.M0(2131751944, null));
                this.a.getTitleTextView().setTranslationX(-bm.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new ui2(this, (byte) 4));
                this.c.addView(this.a, n6f.e(-1, 56, 48));
                this.c.addView(gr2Var.u1, n6f.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
                s6 w = this.a.w();
                w.setGlassMode(true);
                w.setTranslationX(-bm.M(7.0f));
                w.a(3, 2131232516);
                l61 l61Var3 = new l61(gr2Var.H0, getContext(), true);
                gr2Var.o1 = l61Var3;
                l61Var3.f();
                gr2Var.o1.setText(wi6.M0(2131747424, null));
                gr2Var.o1.setOnClickListener(new u81(this, (byte) 20));
                if (z) {
                    gr2Var.o1.setVisibility(8);
                }
                this.c.addView(gr2Var.o1, n6f.f(48.0f, -1, 80, bm.M(12.0f), 0, bm.M(12.0f), bm.M(12.0f) + bm.n));
                a();
                return;
        }
    }

    @Override
    public final float b() {
        switch (this.h) {
            case 0:
                return kze.a(this.n.i1.e) * super.b();
            default:
                return super.b();
        }
    }

    @Override
    public final void c() {
        switch (this.h) {
            case 0:
                super.c();
                this.n.u1.setTranslationY(Math.max(bm.M(8.0f) + bm.m, b() + bm.M(4.0f)));
                return;
            default:
                super.c();
                return;
        }
    }
}
