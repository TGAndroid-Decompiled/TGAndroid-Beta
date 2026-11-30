package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.a;
public final class ap2 extends fp2 {
    public final byte h;
    public final hp2 n;

    public ap2(hp2 hp2Var, Context context, byte b) {
        super(hp2Var, context);
        int i;
        this.h = b;
        switch (b) {
            case 1:
                this.n = hp2Var;
                super(hp2Var, context);
                odc odcVar = new odc(context, hp2Var.a, 0, false, new vo2(hp2Var, (byte) 5), new wo2(hp2Var, (byte) 5), null, hp2Var.J0);
                this.d = odcVar;
                odcVar.u1();
                odc odcVar2 = this.d;
                odcVar2.g3.r = false;
                odcVar2.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, hl.M(60.0f) + hl.n);
                this.d.j(new dp2(this, (byte) 1));
                this.c.addView(this.d, 0, rwe.c(-1.0f, -1));
                a aVar = new a(context, hp2Var.J0);
                this.a = aVar;
                aVar.setOccupyStatusBar(false);
                a aVar2 = this.a;
                int i2 = xrb.G6;
                vsb.l(aVar2, 5, i2, hp2Var.J0);
                vsb.l(this.a, 3, xrb.z8, hp2Var.J0);
                this.a.setBackButtonImage(2131231246);
                vsb.l(this.a, 1, xrb.y8, hp2Var.J0);
                this.a.setTitle(xd6.M0(2131751843, null));
                this.a.getTitleTextView().setTranslationX(-hl.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new ug2(this, (byte) 6));
                this.c.addView(this.a, rwe.e(-1, 56, 48));
                LinearLayout i3 = jl9.i(context, 0);
                i3.setPadding(hl.M(7.0f), 0, hl.M(7.0f), hl.M(12.0f));
                d51 d51Var = new d51(hp2Var.J0, context, true);
                d51Var.e();
                int i4 = xrb.d6;
                d51Var.setColor(fn2.f(0.125f, xrb.v0(i4, hp2Var.J0), xrb.v0(i2, hp2Var.J0)));
                d51Var.setText(xd6.M0(2131751857, null));
                d51Var.f();
                if (d51Var.getBackground() != null) {
                    Drawable background = d51Var.getBackground();
                    trb trbVar = hp2Var.J0;
                    d51Var.setBackground(background);
                    qsb o = vsb.o(d51Var, true);
                    o.d = background;
                    o.e = null;
                    o.f = null;
                    if (background != null) {
                        psb psbVar = new psb();
                        o.e = psbVar;
                        psbVar.c(i4, i2, 3, 0.125f, trbVar);
                        psbVar.g = vsb.t(background);
                    }
                }
                d51Var.setOnClickListener(new View.OnClickListener(this) {
                    public final ap2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        ap2 ap2Var = this.b;
                        switch (b2) {
                            case 0:
                                ap2Var.n.G1.f(false, true);
                                return;
                            default:
                                ap2Var.n.G1.f(true, true);
                                return;
                        }
                    }
                });
                i3.addView(d51Var, rwe.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                d51 d51Var2 = new d51(hp2Var.J0, context, true);
                d51Var2.setText(xd6.M0(2131751859, null));
                d51Var2.f();
                d51Var2.setOnClickListener(new View.OnClickListener(this) {
                    public final ap2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        ap2 ap2Var = this.b;
                        switch (b2) {
                            case 0:
                                ap2Var.n.G1.f(false, true);
                                return;
                            default:
                                ap2Var.n.G1.f(true, true);
                                return;
                        }
                    }
                });
                i3.addView(d51Var2, rwe.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                this.c.addView(i3, rwe.f(-2.0f, -1, 80, 0, 0, 0, hl.n));
                a();
                return;
            default:
                this.n = hp2Var;
                hl.C2(this.b);
                odc odcVar3 = new odc(context, hp2Var.a, 0, false, new vo2(hp2Var, (byte) 3), new wo2(hp2Var, (byte) 2), null, hp2Var.J0);
                this.d = odcVar3;
                odcVar3.u1();
                odc odcVar4 = this.d;
                odcVar4.g3.r = false;
                odcVar4.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, hl.M(60.0f) + hl.n);
                this.c.addView(hp2Var.A1, rwe.g());
                this.c.addView(this.d, 0, rwe.c(-1.0f, -1));
                this.c.addView(hp2Var.C1, rwe.g());
                a aVar3 = new a(context, hp2Var.J0);
                this.a = aVar3;
                aVar3.setOccupyStatusBar(false);
                vsb.l(this.a, 5, xrb.G6, hp2Var.J0);
                vsb.l(this.a, 3, xrb.z8, hp2Var.J0);
                a aVar4 = this.a;
                boolean z = hp2Var.H1;
                if (z) {
                    i = 2131231247;
                } else {
                    i = 2131231246;
                }
                aVar4.setBackButtonImage(i);
                vsb.l(this.a, 1, xrb.y8, hp2Var.J0);
                this.a.setTitle(xd6.M0(2131751945, null));
                this.a.getTitleTextView().setTranslationX(-hl.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new ug2(this, (byte) 4));
                this.c.addView(this.a, rwe.e(-1, 56, 48));
                this.c.addView(hp2Var.y1, rwe.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
                r6 t = this.a.t();
                t.setGlassMode(true);
                t.setTranslationX(-hl.M(7.0f));
                t.a(3, 2131232505);
                d51 d51Var3 = new d51(hp2Var.J0, getContext(), true);
                hp2Var.s1 = d51Var3;
                d51Var3.f();
                hp2Var.s1.setText(xd6.M0(2131747550, null));
                hp2Var.s1.setOnClickListener(new t81(this, (byte) 19));
                if (z) {
                    hp2Var.s1.setVisibility(8);
                }
                this.c.addView(hp2Var.s1, rwe.f(48.0f, -1, 80, hl.M(12.0f), 0, hl.M(12.0f), hl.M(12.0f) + hl.n));
                a();
                return;
        }
    }

    @Override
    public final float b() {
        switch (this.h) {
            case 0:
                return ope.a(this.n.m1.e) * super.b();
            default:
                return super.b();
        }
    }

    @Override
    public final void c() {
        switch (this.h) {
            case 0:
                super.c();
                this.n.y1.setTranslationY(Math.max(hl.M(8.0f) + hl.m, b() + hl.M(4.0f)));
                return;
            default:
                super.c();
                return;
        }
    }
}
