package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.a;
public final class qq2 extends uq2 {
    public final byte h;
    public final wq2 n;

    public qq2(wq2 wq2Var, Context context, byte b) {
        super(wq2Var, context);
        int i;
        this.h = b;
        switch (b) {
            case 1:
                this.n = wq2Var;
                super(wq2Var, context);
                whc whcVar = new whc(context, wq2Var.a, 0, false, new kq2(wq2Var, (byte) 5), new lq2(wq2Var, (byte) 5), null, wq2Var.H0);
                this.d = whcVar;
                whcVar.y1();
                whc whcVar2 = this.d;
                whcVar2.h3.r = false;
                whcVar2.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, am.M(60.0f) + am.n);
                this.d.j(new pq2(this, (byte) 2));
                this.c.addView(this.d, 0, b1f.c(-1.0f, -1));
                a aVar = new a(context, wq2Var.H0);
                this.a = aVar;
                aVar.setOccupyStatusBar(false);
                a aVar2 = this.a;
                int i2 = jwb.G6;
                hxb.l(aVar2, 5, i2, wq2Var.H0);
                hxb.l(this.a, 3, jwb.z8, wq2Var.H0);
                this.a.setBackButtonImage(2131231246);
                hxb.l(this.a, 1, jwb.y8, wq2Var.H0);
                this.a.setTitle(jh6.M0(2131751845, null));
                this.a.getTitleTextView().setTranslationX(-am.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new ii2(this, (byte) 6));
                this.c.addView(this.a, b1f.e(-1, 56, 48));
                LinearLayout j = gp9.j(context, 0);
                j.setPadding(am.M(7.0f), 0, am.M(7.0f), am.M(12.0f));
                l61 l61Var = new l61(wq2Var.H0, context, true);
                l61Var.e();
                int i3 = jwb.d6;
                l61Var.setColor(vo2.f(0.125f, jwb.w0(i3, wq2Var.H0), jwb.w0(i2, wq2Var.H0)));
                l61Var.setText(jh6.M0(2131751859, null));
                l61Var.f();
                if (l61Var.getBackground() != null) {
                    Drawable background = l61Var.getBackground();
                    ewb ewbVar = wq2Var.H0;
                    l61Var.setBackground(background);
                    cxb o = hxb.o(l61Var, true);
                    o.d = background;
                    o.e = null;
                    o.f = null;
                    if (background != null) {
                        bxb bxbVar = new bxb();
                        o.e = bxbVar;
                        bxbVar.c(i3, i2, 3, 0.125f, ewbVar);
                        bxbVar.g = hxb.t(background);
                    }
                }
                l61Var.setOnClickListener(new View.OnClickListener(this) {
                    public final qq2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        qq2 qq2Var = this.b;
                        switch (b2) {
                            case 0:
                                qq2Var.n.C1.f(false, true);
                                return;
                            default:
                                qq2Var.n.C1.f(true, true);
                                return;
                        }
                    }
                });
                j.addView(l61Var, b1f.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                l61 l61Var2 = new l61(wq2Var.H0, context, true);
                l61Var2.setText(jh6.M0(2131751861, null));
                l61Var2.f();
                l61Var2.setOnClickListener(new View.OnClickListener(this) {
                    public final qq2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        qq2 qq2Var = this.b;
                        switch (b2) {
                            case 0:
                                qq2Var.n.C1.f(false, true);
                                return;
                            default:
                                qq2Var.n.C1.f(true, true);
                                return;
                        }
                    }
                });
                j.addView(l61Var2, b1f.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                this.c.addView(j, b1f.f(-2.0f, -1, 80, 0, 0, 0, am.n));
                a();
                return;
            default:
                this.n = wq2Var;
                am.E2(this.b);
                whc whcVar3 = new whc(context, wq2Var.a, 0, false, new kq2(wq2Var, (byte) 3), new lq2(wq2Var, (byte) 2), null, wq2Var.H0);
                this.d = whcVar3;
                whcVar3.y1();
                whc whcVar4 = this.d;
                whcVar4.h3.r = false;
                whcVar4.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, am.M(60.0f) + am.n);
                this.c.addView(wq2Var.w1, b1f.g());
                this.c.addView(this.d, 0, b1f.c(-1.0f, -1));
                this.c.addView(wq2Var.y1, b1f.g());
                a aVar3 = new a(context, wq2Var.H0);
                this.a = aVar3;
                aVar3.setOccupyStatusBar(false);
                hxb.l(this.a, 5, jwb.G6, wq2Var.H0);
                hxb.l(this.a, 3, jwb.z8, wq2Var.H0);
                a aVar4 = this.a;
                boolean z = wq2Var.D1;
                if (z) {
                    i = 2131231247;
                } else {
                    i = 2131231246;
                }
                aVar4.setBackButtonImage(i);
                hxb.l(this.a, 1, jwb.y8, wq2Var.H0);
                this.a.setTitle(jh6.M0(2131751947, null));
                this.a.getTitleTextView().setTranslationX(-am.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new ii2(this, (byte) 4));
                this.c.addView(this.a, b1f.e(-1, 56, 48));
                this.c.addView(wq2Var.u1, b1f.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
                s6 x = this.a.x();
                x.setGlassMode(true);
                x.setTranslationX(-am.M(7.0f));
                x.a(3, 2131232512);
                l61 l61Var3 = new l61(wq2Var.H0, getContext(), true);
                wq2Var.o1 = l61Var3;
                l61Var3.f();
                wq2Var.o1.setText(jh6.M0(2131747489, null));
                wq2Var.o1.setOnClickListener(new u81(this, (byte) 20));
                if (z) {
                    wq2Var.o1.setVisibility(8);
                }
                this.c.addView(wq2Var.o1, b1f.f(48.0f, -1, 80, am.M(12.0f), 0, am.M(12.0f), am.M(12.0f) + am.n));
                a();
                return;
        }
    }

    @Override
    public final float b() {
        switch (this.h) {
            case 0:
                return aue.a(this.n.i1.e) * super.b();
            default:
                return super.b();
        }
    }

    @Override
    public final void c() {
        switch (this.h) {
            case 0:
                super.c();
                this.n.u1.setTranslationY(Math.max(am.M(8.0f) + am.m, b() + am.M(4.0f)));
                return;
            default:
                super.c();
                return;
        }
    }
}
