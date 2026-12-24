package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.a;
public final class kt2 extends ot2 {
    public final byte h;
    public final qt2 n;

    public kt2(qt2 qt2Var, Context context, byte b) {
        super(qt2Var, context);
        int i;
        this.h = b;
        switch (b) {
            case 1:
                this.n = qt2Var;
                super(qt2Var, context);
                yuc yucVar = new yuc(context, qt2Var.a, 0, false, new ft2(qt2Var, (byte) 5), new gt2(qt2Var, (byte) 5), null, qt2Var.K0);
                this.d = yucVar;
                yucVar.z1();
                yuc yucVar2 = this.d;
                yucVar2.j3.r = false;
                yucVar2.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, cn.M(60.0f) + cn.n);
                this.d.l(new bt2(this, (byte) 3));
                this.c.addView(this.d, 0, mgf.c(-1.0f, -1));
                a aVar = new a(context, qt2Var.K0);
                this.a = aVar;
                aVar.setOccupyStatusBar(false);
                a aVar2 = this.a;
                int i2 = l8c.A6;
                n9c.l(aVar2, 5, i2, qt2Var.K0);
                n9c.l(this.a, 3, l8c.t8, qt2Var.K0);
                this.a.setBackButtonImage(2131231249);
                n9c.l(this.a, 1, l8c.s8, qt2Var.K0);
                this.a.setTitle(xo6.M0(2131751809, null));
                this.a.getTitleTextView().setTranslationX(-cn.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new bl2(this, (byte) 6));
                this.c.addView(this.a, mgf.e(-1, 56, 48));
                LinearLayout j = dg9.j(context, 0);
                j.setPadding(cn.M(7.0f), 0, cn.M(7.0f), cn.M(12.0f));
                f81 f81Var = new f81(qt2Var.K0, context, true);
                f81Var.e();
                int i3 = l8c.X5;
                f81Var.setColor(or2.f(0.125f, l8c.u0(i3, qt2Var.K0), l8c.u0(i2, qt2Var.K0)));
                f81Var.setText(xo6.M0(2131751823, null));
                f81Var.f();
                if (f81Var.getBackground() != null) {
                    Drawable background = f81Var.getBackground();
                    h8c h8cVar = qt2Var.K0;
                    f81Var.setBackground(background);
                    i9c o = n9c.o(f81Var, true);
                    o.d = background;
                    o.e = null;
                    o.f = null;
                    if (background != null) {
                        h9c h9cVar = new h9c();
                        o.e = h9cVar;
                        h9cVar.c(i3, i2, 3, 0.125f, h8cVar);
                        h9cVar.g = n9c.t(background);
                    }
                }
                f81Var.setOnClickListener(new View.OnClickListener(this) {
                    public final kt2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        kt2 kt2Var = this.b;
                        switch (b2) {
                            case 0:
                                kt2Var.n.F1.f(false, true);
                                return;
                            default:
                                kt2Var.n.F1.f(true, true);
                                return;
                        }
                    }
                });
                j.addView(f81Var, mgf.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                f81 f81Var2 = new f81(qt2Var.K0, context, true);
                f81Var2.setText(xo6.M0(2131751825, null));
                f81Var2.f();
                f81Var2.setOnClickListener(new View.OnClickListener(this) {
                    public final kt2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        kt2 kt2Var = this.b;
                        switch (b2) {
                            case 0:
                                kt2Var.n.F1.f(false, true);
                                return;
                            default:
                                kt2Var.n.F1.f(true, true);
                                return;
                        }
                    }
                });
                j.addView(f81Var2, mgf.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                this.c.addView(j, mgf.f(-2.0f, -1, 80, 0, 0, 0, cn.n));
                a();
                return;
            default:
                this.n = qt2Var;
                cn.F2(this.b);
                yuc yucVar3 = new yuc(context, qt2Var.a, 0, false, new ft2(qt2Var, (byte) 3), new gt2(qt2Var, (byte) 2), null, qt2Var.K0);
                this.d = yucVar3;
                yucVar3.z1();
                yuc yucVar4 = this.d;
                yucVar4.j3.r = false;
                yucVar4.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, cn.M(60.0f) + cn.n);
                this.c.addView(qt2Var.z1, mgf.g());
                this.c.addView(this.d, 0, mgf.c(-1.0f, -1));
                this.c.addView(qt2Var.B1, mgf.g());
                a aVar3 = new a(context, qt2Var.K0);
                this.a = aVar3;
                aVar3.setOccupyStatusBar(false);
                n9c.l(this.a, 5, l8c.A6, qt2Var.K0);
                n9c.l(this.a, 3, l8c.t8, qt2Var.K0);
                a aVar4 = this.a;
                boolean z = qt2Var.G1;
                if (z) {
                    i = 2131231250;
                } else {
                    i = 2131231249;
                }
                aVar4.setBackButtonImage(i);
                n9c.l(this.a, 1, l8c.s8, qt2Var.K0);
                this.a.setTitle(xo6.M0(2131751911, null));
                this.a.getTitleTextView().setTranslationX(-cn.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new bl2(this, (byte) 4));
                this.c.addView(this.a, mgf.e(-1, 56, 48));
                this.c.addView(qt2Var.x1, mgf.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
                s6 y = this.a.y();
                y.setGlassMode(true);
                y.setTranslationX(-cn.M(7.0f));
                y.a(3, 2131232517);
                f81 f81Var3 = new f81(qt2Var.K0, getContext(), true);
                qt2Var.r1 = f81Var3;
                f81Var3.f();
                qt2Var.r1.setText(xo6.M0(2131747393, null));
                qt2Var.r1.setOnClickListener(new z91(this, (byte) 21));
                if (z) {
                    qt2Var.r1.setVisibility(8);
                }
                this.c.addView(qt2Var.r1, mgf.f(48.0f, -1, 80, cn.M(12.0f), 0, cn.M(12.0f), cn.M(12.0f) + cn.n));
                a();
                return;
        }
    }

    @Override
    public final float b() {
        switch (this.h) {
            case 0:
                return y9f.a(this.n.l1.e) * super.b();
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
