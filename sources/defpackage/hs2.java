package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.a;
public final class hs2 extends ls2 {
    public final byte h;
    public final ns2 n;

    public hs2(ns2 ns2Var, Context context, byte b) {
        super(ns2Var, context);
        int i;
        this.h = b;
        switch (b) {
            case 1:
                this.n = ns2Var;
                super(ns2Var, context);
                qsc qscVar = new qsc(context, ns2Var.a, 0, false, new bs2(ns2Var, (byte) 5), new cs2(ns2Var, (byte) 5), null, ns2Var.K0);
                this.d = qscVar;
                qscVar.y1();
                qsc qscVar2 = this.d;
                qscVar2.k3.r = false;
                qscVar2.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, cm.M(60.0f) + cm.n);
                this.d.l(new gs2(this, (byte) 2));
                this.c.addView(this.d, 0, zdf.c(-1.0f, -1));
                a aVar = new a(context, ns2Var.K0);
                this.a = aVar;
                aVar.setOccupyStatusBar(false);
                a aVar2 = this.a;
                int i2 = j6c.A6;
                m7c.l(aVar2, 5, i2, ns2Var.K0);
                m7c.l(this.a, 3, j6c.t8, ns2Var.K0);
                this.a.setBackButtonImage(2131231248);
                m7c.l(this.a, 1, j6c.s8, ns2Var.K0);
                this.a.setTitle(on6.M0(2131751845, null));
                this.a.getTitleTextView().setTranslationX(-cm.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new xj2(this, (byte) 6));
                this.c.addView(this.a, zdf.e(-1, 56, 48));
                LinearLayout k = le9.k(context, 0);
                k.setPadding(cm.M(7.0f), 0, cm.M(7.0f), cm.M(12.0f));
                f71 f71Var = new f71(ns2Var.K0, context, true);
                f71Var.e();
                int i3 = j6c.X5;
                f71Var.setColor(lq2.f(0.125f, j6c.u0(i3, ns2Var.K0), j6c.u0(i2, ns2Var.K0)));
                f71Var.setText(on6.M0(2131751859, null));
                f71Var.f();
                if (f71Var.getBackground() != null) {
                    Drawable background = f71Var.getBackground();
                    f6c f6cVar = ns2Var.K0;
                    f71Var.setBackground(background);
                    h7c o = m7c.o(f71Var, true);
                    o.d = background;
                    o.e = null;
                    o.f = null;
                    if (background != null) {
                        g7c g7cVar = new g7c();
                        o.e = g7cVar;
                        g7cVar.c(i3, i2, 3, 0.125f, f6cVar);
                        g7cVar.g = m7c.t(background);
                    }
                }
                f71Var.setOnClickListener(new View.OnClickListener(this) {
                    public final hs2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        hs2 hs2Var = this.b;
                        switch (b2) {
                            case 0:
                                hs2Var.n.F1.f(false, true);
                                return;
                            default:
                                hs2Var.n.F1.f(true, true);
                                return;
                        }
                    }
                });
                k.addView(f71Var, zdf.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                f71 f71Var2 = new f71(ns2Var.K0, context, true);
                f71Var2.setText(on6.M0(2131751861, null));
                f71Var2.f();
                f71Var2.setOnClickListener(new View.OnClickListener(this) {
                    public final hs2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        hs2 hs2Var = this.b;
                        switch (b2) {
                            case 0:
                                hs2Var.n.F1.f(false, true);
                                return;
                            default:
                                hs2Var.n.F1.f(true, true);
                                return;
                        }
                    }
                });
                k.addView(f71Var2, zdf.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                this.c.addView(k, zdf.f(-2.0f, -1, 80, 0, 0, 0, cm.n));
                a();
                return;
            default:
                this.n = ns2Var;
                cm.E2(this.b);
                qsc qscVar3 = new qsc(context, ns2Var.a, 0, false, new bs2(ns2Var, (byte) 3), new cs2(ns2Var, (byte) 2), null, ns2Var.K0);
                this.d = qscVar3;
                qscVar3.y1();
                qsc qscVar4 = this.d;
                qscVar4.k3.r = false;
                qscVar4.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, cm.M(60.0f) + cm.n);
                this.c.addView(ns2Var.z1, zdf.g());
                this.c.addView(this.d, 0, zdf.c(-1.0f, -1));
                this.c.addView(ns2Var.B1, zdf.g());
                a aVar3 = new a(context, ns2Var.K0);
                this.a = aVar3;
                aVar3.setOccupyStatusBar(false);
                m7c.l(this.a, 5, j6c.A6, ns2Var.K0);
                m7c.l(this.a, 3, j6c.t8, ns2Var.K0);
                a aVar4 = this.a;
                boolean z = ns2Var.G1;
                if (z) {
                    i = 2131231249;
                } else {
                    i = 2131231248;
                }
                aVar4.setBackButtonImage(i);
                m7c.l(this.a, 1, j6c.s8, ns2Var.K0);
                this.a.setTitle(on6.M0(2131751947, null));
                this.a.getTitleTextView().setTranslationX(-cm.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new xj2(this, (byte) 4));
                this.c.addView(this.a, zdf.e(-1, 56, 48));
                this.c.addView(ns2Var.x1, zdf.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
                s6 w = this.a.w();
                w.setGlassMode(true);
                w.setTranslationX(-cm.M(7.0f));
                w.a(3, 2131232516);
                f71 f71Var3 = new f71(ns2Var.K0, getContext(), true);
                ns2Var.r1 = f71Var3;
                f71Var3.f();
                ns2Var.r1.setText(on6.M0(2131747437, null));
                ns2Var.r1.setOnClickListener(new o91(this, (byte) 20));
                if (z) {
                    ns2Var.r1.setVisibility(8);
                }
                this.c.addView(ns2Var.r1, zdf.f(48.0f, -1, 80, cm.M(12.0f), 0, cm.M(12.0f), cm.M(12.0f) + cm.n));
                a();
                return;
        }
    }

    @Override
    public final float b() {
        switch (this.h) {
            case 0:
                return l7f.a(this.n.l1.e) * super.b();
            default:
                return super.b();
        }
    }

    @Override
    public final void c() {
        switch (this.h) {
            case 0:
                super.c();
                this.n.x1.setTranslationY(Math.max(cm.M(8.0f) + cm.m, b() + cm.M(4.0f)));
                return;
            default:
                super.c();
                return;
        }
    }
}
