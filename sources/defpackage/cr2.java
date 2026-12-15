package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.a;
public final class cr2 extends gr2 {
    public final byte h;
    public final ir2 n;

    public cr2(ir2 ir2Var, Context context, byte b) {
        super(ir2Var, context);
        int i;
        this.h = b;
        switch (b) {
            case 1:
                this.n = ir2Var;
                super(ir2Var, context);
                yjc yjcVar = new yjc(context, ir2Var.a, 0, false, new wq2(ir2Var, (byte) 5), new xq2(ir2Var, (byte) 5), null, ir2Var.H0);
                this.d = yjcVar;
                yjcVar.y1();
                yjc yjcVar2 = this.d;
                yjcVar2.h3.r = false;
                yjcVar2.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, bm.M(60.0f) + bm.n);
                this.d.k(new br2(this, (byte) 2));
                this.c.addView(this.d, 0, j3f.c(-1.0f, -1));
                a aVar = new a(context, ir2Var.H0);
                this.a = aVar;
                aVar.setOccupyStatusBar(false);
                a aVar2 = this.a;
                int i2 = eyb.A6;
                gzb.l(aVar2, 5, i2, ir2Var.H0);
                gzb.l(this.a, 3, eyb.t8, ir2Var.H0);
                this.a.setBackButtonImage(2131231246);
                gzb.l(this.a, 1, eyb.s8, ir2Var.H0);
                this.a.setTitle(ii6.M0(2131751845, null));
                this.a.getTitleTextView().setTranslationX(-bm.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new ui2(this, (byte) 6));
                this.c.addView(this.a, j3f.e(-1, 56, 48));
                LinearLayout i3 = qs9.i(context, 0);
                i3.setPadding(bm.M(7.0f), 0, bm.M(7.0f), bm.M(12.0f));
                o61 o61Var = new o61(ir2Var.H0, context, true);
                o61Var.e();
                int i4 = eyb.X5;
                o61Var.setColor(hp2.f(0.125f, eyb.u0(i4, ir2Var.H0), eyb.u0(i2, ir2Var.H0)));
                o61Var.setText(ii6.M0(2131751859, null));
                o61Var.f();
                if (o61Var.getBackground() != null) {
                    Drawable background = o61Var.getBackground();
                    ayb aybVar = ir2Var.H0;
                    o61Var.setBackground(background);
                    bzb o = gzb.o(o61Var, true);
                    o.d = background;
                    o.e = null;
                    o.f = null;
                    if (background != null) {
                        azb azbVar = new azb();
                        o.e = azbVar;
                        azbVar.c(i4, i2, 3, 0.125f, aybVar);
                        azbVar.g = gzb.t(background);
                    }
                }
                o61Var.setOnClickListener(new View.OnClickListener(this) {
                    public final cr2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        cr2 cr2Var = this.b;
                        switch (b2) {
                            case 0:
                                cr2Var.n.C1.f(false, true);
                                return;
                            default:
                                cr2Var.n.C1.f(true, true);
                                return;
                        }
                    }
                });
                i3.addView(o61Var, j3f.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                o61 o61Var2 = new o61(ir2Var.H0, context, true);
                o61Var2.setText(ii6.M0(2131751861, null));
                o61Var2.f();
                o61Var2.setOnClickListener(new View.OnClickListener(this) {
                    public final cr2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        cr2 cr2Var = this.b;
                        switch (b2) {
                            case 0:
                                cr2Var.n.C1.f(false, true);
                                return;
                            default:
                                cr2Var.n.C1.f(true, true);
                                return;
                        }
                    }
                });
                i3.addView(o61Var2, j3f.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                this.c.addView(i3, j3f.f(-2.0f, -1, 80, 0, 0, 0, bm.n));
                a();
                return;
            default:
                this.n = ir2Var;
                bm.E2(this.b);
                yjc yjcVar3 = new yjc(context, ir2Var.a, 0, false, new wq2(ir2Var, (byte) 3), new xq2(ir2Var, (byte) 2), null, ir2Var.H0);
                this.d = yjcVar3;
                yjcVar3.y1();
                yjc yjcVar4 = this.d;
                yjcVar4.h3.r = false;
                yjcVar4.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, bm.M(60.0f) + bm.n);
                this.c.addView(ir2Var.w1, j3f.g());
                this.c.addView(this.d, 0, j3f.c(-1.0f, -1));
                this.c.addView(ir2Var.y1, j3f.g());
                a aVar3 = new a(context, ir2Var.H0);
                this.a = aVar3;
                aVar3.setOccupyStatusBar(false);
                gzb.l(this.a, 5, eyb.A6, ir2Var.H0);
                gzb.l(this.a, 3, eyb.t8, ir2Var.H0);
                a aVar4 = this.a;
                boolean z = ir2Var.D1;
                if (z) {
                    i = 2131231247;
                } else {
                    i = 2131231246;
                }
                aVar4.setBackButtonImage(i);
                gzb.l(this.a, 1, eyb.s8, ir2Var.H0);
                this.a.setTitle(ii6.M0(2131751947, null));
                this.a.getTitleTextView().setTranslationX(-bm.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new ui2(this, (byte) 4));
                this.c.addView(this.a, j3f.e(-1, 56, 48));
                this.c.addView(ir2Var.u1, j3f.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
                s6 x = this.a.x();
                x.setGlassMode(true);
                x.setTranslationX(-bm.M(7.0f));
                x.a(3, 2131232512);
                o61 o61Var3 = new o61(ir2Var.H0, getContext(), true);
                ir2Var.o1 = o61Var3;
                o61Var3.f();
                ir2Var.o1.setText(ii6.M0(2131747473, null));
                ir2Var.o1.setOnClickListener(new x81(this, (byte) 20));
                if (z) {
                    ir2Var.o1.setVisibility(8);
                }
                this.c.addView(ir2Var.o1, j3f.f(48.0f, -1, 80, bm.M(12.0f), 0, bm.M(12.0f), bm.M(12.0f) + bm.n));
                a();
                return;
        }
    }

    @Override
    public final float b() {
        switch (this.h) {
            case 0:
                return iwe.a(this.n.i1.e) * super.b();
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
