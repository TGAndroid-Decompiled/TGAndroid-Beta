package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.a;
public final class it2 extends mt2 {
    public final byte h;
    public final ot2 n;

    public it2(ot2 ot2Var, Context context, byte b) {
        super(ot2Var, context);
        int i;
        this.h = b;
        switch (b) {
            case 1:
                this.n = ot2Var;
                super(ot2Var, context);
                ptc ptcVar = new ptc(context, ot2Var.a, 0, false, new dt2(ot2Var, (byte) 5), new et2(ot2Var, (byte) 5), null, ot2Var.K0);
                this.d = ptcVar;
                ptcVar.z1();
                ptc ptcVar2 = this.d;
                ptcVar2.j3.r = false;
                ptcVar2.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, cn.M(60.0f) + cn.n);
                this.d.l(new zs2(this, (byte) 3));
                this.c.addView(this.d, 0, eff.c(-1.0f, -1));
                a aVar = new a(context, ot2Var.K0);
                this.a = aVar;
                aVar.setOccupyStatusBar(false);
                a aVar2 = this.a;
                int i2 = d7c.A6;
                f8c.l(aVar2, 5, i2, ot2Var.K0);
                f8c.l(this.a, 3, d7c.t8, ot2Var.K0);
                this.a.setBackButtonImage(2131231249);
                f8c.l(this.a, 1, d7c.s8, ot2Var.K0);
                this.a.setTitle(uo6.M0(2131751809, null));
                this.a.getTitleTextView().setTranslationX(-cn.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new zk2(this, (byte) 6));
                this.c.addView(this.a, eff.e(-1, 56, 48));
                LinearLayout j = hd9.j(context, 0);
                j.setPadding(cn.M(7.0f), 0, cn.M(7.0f), cn.M(12.0f));
                d81 d81Var = new d81(ot2Var.K0, context, true);
                d81Var.e();
                int i3 = d7c.X5;
                d81Var.setColor(mr2.f(0.125f, d7c.u0(i3, ot2Var.K0), d7c.u0(i2, ot2Var.K0)));
                d81Var.setText(uo6.M0(2131751823, null));
                d81Var.f();
                if (d81Var.getBackground() != null) {
                    Drawable background = d81Var.getBackground();
                    z6c z6cVar = ot2Var.K0;
                    d81Var.setBackground(background);
                    a8c o = f8c.o(d81Var, true);
                    o.d = background;
                    o.e = null;
                    o.f = null;
                    if (background != null) {
                        z7c z7cVar = new z7c();
                        o.e = z7cVar;
                        z7cVar.c(i3, i2, 3, 0.125f, z6cVar);
                        z7cVar.g = f8c.t(background);
                    }
                }
                d81Var.setOnClickListener(new View.OnClickListener(this) {
                    public final it2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        it2 it2Var = this.b;
                        switch (b2) {
                            case 0:
                                it2Var.n.F1.f(false, true);
                                return;
                            default:
                                it2Var.n.F1.f(true, true);
                                return;
                        }
                    }
                });
                j.addView(d81Var, eff.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                d81 d81Var2 = new d81(ot2Var.K0, context, true);
                d81Var2.setText(uo6.M0(2131751825, null));
                d81Var2.f();
                d81Var2.setOnClickListener(new View.OnClickListener(this) {
                    public final it2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        it2 it2Var = this.b;
                        switch (b2) {
                            case 0:
                                it2Var.n.F1.f(false, true);
                                return;
                            default:
                                it2Var.n.F1.f(true, true);
                                return;
                        }
                    }
                });
                j.addView(d81Var2, eff.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                this.c.addView(j, eff.f(-2.0f, -1, 80, 0, 0, 0, cn.n));
                a();
                return;
            default:
                this.n = ot2Var;
                cn.F2(this.b);
                ptc ptcVar3 = new ptc(context, ot2Var.a, 0, false, new dt2(ot2Var, (byte) 3), new et2(ot2Var, (byte) 2), null, ot2Var.K0);
                this.d = ptcVar3;
                ptcVar3.z1();
                ptc ptcVar4 = this.d;
                ptcVar4.j3.r = false;
                ptcVar4.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, cn.M(60.0f) + cn.n);
                this.c.addView(ot2Var.z1, eff.g());
                this.c.addView(this.d, 0, eff.c(-1.0f, -1));
                this.c.addView(ot2Var.B1, eff.g());
                a aVar3 = new a(context, ot2Var.K0);
                this.a = aVar3;
                aVar3.setOccupyStatusBar(false);
                f8c.l(this.a, 5, d7c.A6, ot2Var.K0);
                f8c.l(this.a, 3, d7c.t8, ot2Var.K0);
                a aVar4 = this.a;
                boolean z = ot2Var.G1;
                if (z) {
                    i = 2131231250;
                } else {
                    i = 2131231249;
                }
                aVar4.setBackButtonImage(i);
                f8c.l(this.a, 1, d7c.s8, ot2Var.K0);
                this.a.setTitle(uo6.M0(2131751911, null));
                this.a.getTitleTextView().setTranslationX(-cn.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new zk2(this, (byte) 4));
                this.c.addView(this.a, eff.e(-1, 56, 48));
                this.c.addView(ot2Var.x1, eff.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
                s6 z2 = this.a.z();
                z2.setGlassMode(true);
                z2.setTranslationX(-cn.M(7.0f));
                z2.a(3, 2131232517);
                d81 d81Var3 = new d81(ot2Var.K0, getContext(), true);
                ot2Var.r1 = d81Var3;
                d81Var3.f();
                ot2Var.r1.setText(uo6.M0(2131747396, null));
                ot2Var.r1.setOnClickListener(new x91(this, (byte) 21));
                if (z) {
                    ot2Var.r1.setVisibility(8);
                }
                this.c.addView(ot2Var.r1, eff.f(48.0f, -1, 80, cn.M(12.0f), 0, cn.M(12.0f), cn.M(12.0f) + cn.n));
                a();
                return;
        }
    }

    @Override
    public final float b() {
        switch (this.h) {
            case 0:
                return e9f.a(this.n.l1.e) * super.b();
            default:
                return super.b();
        }
    }

    @Override
    public final void c() {
        switch (this.h) {
            case 0:
                super.c();
                this.n.x1.setTranslationY(Math.max(cn.M(8.0f) + cn.m, b() + cn.M(4.0f)));
                return;
            default:
                super.c();
                return;
        }
    }
}
