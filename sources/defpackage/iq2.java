package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.a;
public final class iq2 extends mq2 {
    public final byte h;
    public final oq2 n;

    public iq2(oq2 oq2Var, Context context, byte b) {
        super(oq2Var, context);
        int i;
        this.h = b;
        switch (b) {
            case 1:
                this.n = oq2Var;
                super(oq2Var, context);
                fhc fhcVar = new fhc(context, oq2Var.a, 0, false, new cq2(oq2Var, (byte) 5), new dq2(oq2Var, (byte) 5), null, oq2Var.H0);
                this.d = fhcVar;
                fhcVar.x1();
                fhc fhcVar2 = this.d;
                fhcVar2.g3.r = false;
                fhcVar2.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, pl.M(60.0f) + pl.n);
                this.d.j(new hq2(this, (byte) 2));
                this.c.addView(this.d, 0, j0f.c(-1.0f, -1));
                a aVar = new a(context, oq2Var.H0);
                this.a = aVar;
                aVar.setOccupyStatusBar(false);
                a aVar2 = this.a;
                int i2 = lvb.G6;
                jwb.l(aVar2, 5, i2, oq2Var.H0);
                jwb.l(this.a, 3, lvb.z8, oq2Var.H0);
                this.a.setBackButtonImage(2131231246);
                jwb.l(this.a, 1, lvb.y8, oq2Var.H0);
                this.a.setTitle(ag6.M0(2131751843, null));
                this.a.getTitleTextView().setTranslationX(-pl.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new fp2(this, (byte) 5));
                this.c.addView(this.a, j0f.e(-1, 56, 48));
                LinearLayout i3 = io9.i(context, 0);
                i3.setPadding(pl.M(7.0f), 0, pl.M(7.0f), pl.M(12.0f));
                b61 b61Var = new b61(oq2Var.H0, context, true);
                b61Var.e();
                int i4 = lvb.d6;
                b61Var.setColor(mo2.f(0.125f, lvb.v0(i4, oq2Var.H0), lvb.v0(i2, oq2Var.H0)));
                b61Var.setText(ag6.M0(2131751857, null));
                b61Var.f();
                if (b61Var.getBackground() != null) {
                    Drawable background = b61Var.getBackground();
                    hvb hvbVar = oq2Var.H0;
                    b61Var.setBackground(background);
                    ewb o = jwb.o(b61Var, true);
                    o.d = background;
                    o.e = null;
                    o.f = null;
                    if (background != null) {
                        dwb dwbVar = new dwb();
                        o.e = dwbVar;
                        dwbVar.c(i4, i2, 3, 0.125f, hvbVar);
                        dwbVar.g = jwb.t(background);
                    }
                }
                b61Var.setOnClickListener(new View.OnClickListener(this) {
                    public final iq2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        iq2 iq2Var = this.b;
                        switch (b2) {
                            case 0:
                                iq2Var.n.C1.f(false, true);
                                return;
                            default:
                                iq2Var.n.C1.f(true, true);
                                return;
                        }
                    }
                });
                i3.addView(b61Var, j0f.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                b61 b61Var2 = new b61(oq2Var.H0, context, true);
                b61Var2.setText(ag6.M0(2131751859, null));
                b61Var2.f();
                b61Var2.setOnClickListener(new View.OnClickListener(this) {
                    public final iq2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        iq2 iq2Var = this.b;
                        switch (b2) {
                            case 0:
                                iq2Var.n.C1.f(false, true);
                                return;
                            default:
                                iq2Var.n.C1.f(true, true);
                                return;
                        }
                    }
                });
                i3.addView(b61Var2, j0f.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                this.c.addView(i3, j0f.f(-2.0f, -1, 80, 0, 0, 0, pl.n));
                a();
                return;
            default:
                this.n = oq2Var;
                pl.D2(this.b);
                fhc fhcVar3 = new fhc(context, oq2Var.a, 0, false, new cq2(oq2Var, (byte) 3), new dq2(oq2Var, (byte) 2), null, oq2Var.H0);
                this.d = fhcVar3;
                fhcVar3.x1();
                fhc fhcVar4 = this.d;
                fhcVar4.g3.r = false;
                fhcVar4.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, pl.M(60.0f) + pl.n);
                this.c.addView(oq2Var.w1, j0f.g());
                this.c.addView(this.d, 0, j0f.c(-1.0f, -1));
                this.c.addView(oq2Var.y1, j0f.g());
                a aVar3 = new a(context, oq2Var.H0);
                this.a = aVar3;
                aVar3.setOccupyStatusBar(false);
                jwb.l(this.a, 5, lvb.G6, oq2Var.H0);
                jwb.l(this.a, 3, lvb.z8, oq2Var.H0);
                a aVar4 = this.a;
                boolean z = oq2Var.D1;
                if (z) {
                    i = 2131231247;
                } else {
                    i = 2131231246;
                }
                aVar4.setBackButtonImage(i);
                jwb.l(this.a, 1, lvb.y8, oq2Var.H0);
                this.a.setTitle(ag6.M0(2131751945, null));
                this.a.getTitleTextView().setTranslationX(-pl.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new fp2(this, (byte) 3));
                this.c.addView(this.a, j0f.e(-1, 56, 48));
                this.c.addView(oq2Var.u1, j0f.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
                r6 w = this.a.w();
                w.setGlassMode(true);
                w.setTranslationX(-pl.M(7.0f));
                w.a(3, 2131232510);
                b61 b61Var3 = new b61(oq2Var.H0, getContext(), true);
                oq2Var.o1 = b61Var3;
                b61Var3.f();
                oq2Var.o1.setText(ag6.M0(2131747505, null));
                oq2Var.o1.setOnClickListener(new s91(this, (byte) 19));
                if (z) {
                    oq2Var.o1.setVisibility(8);
                }
                this.c.addView(oq2Var.o1, j0f.f(48.0f, -1, 80, pl.M(12.0f), 0, pl.M(12.0f), pl.M(12.0f) + pl.n));
                a();
                return;
        }
    }

    @Override
    public final float b() {
        switch (this.h) {
            case 0:
                return kte.a(this.n.i1.e) * super.b();
            default:
                return super.b();
        }
    }

    @Override
    public final void c() {
        switch (this.h) {
            case 0:
                super.c();
                this.n.u1.setTranslationY(Math.max(pl.M(8.0f) + pl.m, b() + pl.M(4.0f)));
                return;
            default:
                super.c();
                return;
        }
    }
}
