package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.a;
public final class nq2 extends rq2 {
    public final byte h;
    public final tq2 n;

    public nq2(tq2 tq2Var, Context context, byte b) {
        super(tq2Var, context);
        int i;
        this.h = b;
        switch (b) {
            case 1:
                this.n = tq2Var;
                super(tq2Var, context);
                t4f t4fVar = new t4f(context, tq2Var.a, 0, false, new iq2(tq2Var, (byte) 5), new jq2(tq2Var, (byte) 5), null, tq2Var.K0);
                this.d = t4fVar;
                t4fVar.z1();
                t4f t4fVar2 = this.d;
                t4fVar2.j3.r = false;
                t4fVar2.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, nm.M(60.0f) + nm.n);
                this.d.l(new eq2(this, (byte) 3));
                this.c.addView(this.d, 0, nqh.c(-1.0f, -1));
                a aVar = new a(context, tq2Var.K0);
                this.a = aVar;
                aVar.setOccupyStatusBar(false);
                a aVar2 = this.a;
                int i2 = aje.A6;
                cke.l(aVar2, 5, i2, tq2Var.K0);
                cke.l(this.a, 3, aje.t8, tq2Var.K0);
                this.a.setBackButtonImage(2131231249);
                cke.l(this.a, 1, aje.s8, tq2Var.K0);
                this.a.setTitle(ki6.M0(2131751809, null));
                this.a.getTitleTextView().setTranslationX(-nm.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new fi2(this, (byte) 6));
                this.c.addView(this.a, nqh.e(-1, 56, 48));
                LinearLayout j = g59.j(context, 0);
                j.setPadding(nm.M(7.0f), 0, nm.M(7.0f), nm.M(12.0f));
                v61 v61Var = new v61(tq2Var.K0, context, true);
                v61Var.e();
                int i3 = aje.X5;
                v61Var.setColor(ro2.f(0.125f, aje.u0(i3, tq2Var.K0), aje.u0(i2, tq2Var.K0)));
                v61Var.setText(ki6.M0(2131751823, null));
                v61Var.f();
                if (v61Var.getBackground() != null) {
                    Drawable background = v61Var.getBackground();
                    wie wieVar = tq2Var.K0;
                    v61Var.setBackground(background);
                    xje o = cke.o(v61Var, true);
                    o.d = background;
                    o.e = null;
                    o.f = null;
                    if (background != null) {
                        wje wjeVar = new wje();
                        o.e = wjeVar;
                        wjeVar.c(i3, i2, 3, 0.125f, wieVar);
                        wjeVar.g = cke.t(background);
                    }
                }
                v61Var.setOnClickListener(new View.OnClickListener(this) {
                    public final nq2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        nq2 nq2Var = this.b;
                        switch (b2) {
                            case 0:
                                nq2Var.n.F1.f(false, true);
                                return;
                            default:
                                nq2Var.n.F1.f(true, true);
                                return;
                        }
                    }
                });
                j.addView(v61Var, nqh.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                v61 v61Var2 = new v61(tq2Var.K0, context, true);
                v61Var2.setText(ki6.M0(2131751825, null));
                v61Var2.f();
                v61Var2.setOnClickListener(new View.OnClickListener(this) {
                    public final nq2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        nq2 nq2Var = this.b;
                        switch (b2) {
                            case 0:
                                nq2Var.n.F1.f(false, true);
                                return;
                            default:
                                nq2Var.n.F1.f(true, true);
                                return;
                        }
                    }
                });
                j.addView(v61Var2, nqh.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                this.c.addView(j, nqh.f(-2.0f, -1, 80, 0, 0, 0, nm.n));
                a();
                return;
            default:
                this.n = tq2Var;
                nm.F2(this.b);
                t4f t4fVar3 = new t4f(context, tq2Var.a, 0, false, new iq2(tq2Var, (byte) 3), new jq2(tq2Var, (byte) 2), null, tq2Var.K0);
                this.d = t4fVar3;
                t4fVar3.z1();
                t4f t4fVar4 = this.d;
                t4fVar4.j3.r = false;
                t4fVar4.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, nm.M(60.0f) + nm.n);
                this.c.addView(tq2Var.z1, nqh.g());
                this.c.addView(this.d, 0, nqh.c(-1.0f, -1));
                this.c.addView(tq2Var.B1, nqh.g());
                a aVar3 = new a(context, tq2Var.K0);
                this.a = aVar3;
                aVar3.setOccupyStatusBar(false);
                cke.l(this.a, 5, aje.A6, tq2Var.K0);
                cke.l(this.a, 3, aje.t8, tq2Var.K0);
                a aVar4 = this.a;
                boolean z = tq2Var.G1;
                if (z) {
                    i = 2131231250;
                } else {
                    i = 2131231249;
                }
                aVar4.setBackButtonImage(i);
                cke.l(this.a, 1, aje.s8, tq2Var.K0);
                this.a.setTitle(ki6.M0(2131751911, null));
                this.a.getTitleTextView().setTranslationX(-nm.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new fi2(this, (byte) 4));
                this.c.addView(this.a, nqh.e(-1, 56, 48));
                this.c.addView(tq2Var.x1, nqh.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
                r6 y = this.a.y();
                y.setGlassMode(true);
                y.setTranslationX(-nm.M(7.0f));
                y.a(3, 2131232517);
                v61 v61Var3 = new v61(tq2Var.K0, getContext(), true);
                tq2Var.r1 = v61Var3;
                v61Var3.f();
                tq2Var.r1.setText(ki6.M0(2131747396, null));
                tq2Var.r1.setOnClickListener(new o81(this, (byte) 21));
                if (z) {
                    tq2Var.r1.setVisibility(8);
                }
                this.c.addView(tq2Var.r1, nqh.f(48.0f, -1, 80, nm.M(12.0f), 0, nm.M(12.0f), nm.M(12.0f) + nm.n));
                a();
                return;
        }
    }

    @Override
    public final float b() {
        switch (this.h) {
            case 0:
                return qkh.a(this.n.l1.e) * super.b();
            default:
                return super.b();
        }
    }

    @Override
    public final void c() {
        switch (this.h) {
            case 0:
                super.c();
                this.n.x1.setTranslationY(Math.max(nm.M(8.0f) + nm.m, b() + nm.M(4.0f)));
                return;
            default:
                super.c();
                return;
        }
    }
}
