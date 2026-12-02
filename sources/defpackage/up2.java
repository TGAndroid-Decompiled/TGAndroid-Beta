package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.a;
public final class up2 extends yp2 {
    public final byte h;
    public final aq2 n;

    public up2(aq2 aq2Var, Context context, byte b) {
        super(aq2Var, context);
        int i;
        this.h = b;
        switch (b) {
            case 1:
                this.n = aq2Var;
                super(aq2Var, context);
                vec vecVar = new vec(context, aq2Var.a, 0, false, new op2(aq2Var, (byte) 5), new pp2(aq2Var, (byte) 5), null, aq2Var.H0);
                this.d = vecVar;
                vecVar.x1();
                vec vecVar2 = this.d;
                vecVar2.g3.r = false;
                vecVar2.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, gl.M(60.0f) + gl.n);
                this.d.j(new tp2(this, (byte) 2));
                this.c.addView(this.d, 0, vxe.c(-1.0f, -1));
                a aVar = new a(context, aq2Var.H0);
                this.a = aVar;
                aVar.setOccupyStatusBar(false);
                a aVar2 = this.a;
                int i2 = etb.G6;
                cub.l(aVar2, 5, i2, aq2Var.H0);
                cub.l(this.a, 3, etb.z8, aq2Var.H0);
                this.a.setBackButtonImage(2131231246);
                cub.l(this.a, 1, etb.y8, aq2Var.H0);
                this.a.setTitle(ue6.M0(2131751843, null));
                this.a.getTitleTextView().setTranslationX(-gl.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new ro2(this, (byte) 5));
                this.c.addView(this.a, vxe.e(-1, 56, 48));
                LinearLayout i3 = nm9.i(context, 0);
                i3.setPadding(gl.M(7.0f), 0, gl.M(7.0f), gl.M(12.0f));
                o51 o51Var = new o51(aq2Var.H0, context, true);
                o51Var.e();
                int i4 = etb.d6;
                o51Var.setColor(yn2.f(0.125f, etb.v0(i4, aq2Var.H0), etb.v0(i2, aq2Var.H0)));
                o51Var.setText(ue6.M0(2131751857, null));
                o51Var.f();
                if (o51Var.getBackground() != null) {
                    Drawable background = o51Var.getBackground();
                    atb atbVar = aq2Var.H0;
                    o51Var.setBackground(background);
                    xtb o = cub.o(o51Var, true);
                    o.d = background;
                    o.e = null;
                    o.f = null;
                    if (background != null) {
                        wtb wtbVar = new wtb();
                        o.e = wtbVar;
                        wtbVar.c(i4, i2, 3, 0.125f, atbVar);
                        wtbVar.g = cub.t(background);
                    }
                }
                o51Var.setOnClickListener(new View.OnClickListener(this) {
                    public final up2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        up2 up2Var = this.b;
                        switch (b2) {
                            case 0:
                                up2Var.n.C1.f(false, true);
                                return;
                            default:
                                up2Var.n.C1.f(true, true);
                                return;
                        }
                    }
                });
                i3.addView(o51Var, vxe.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                o51 o51Var2 = new o51(aq2Var.H0, context, true);
                o51Var2.setText(ue6.M0(2131751859, null));
                o51Var2.f();
                o51Var2.setOnClickListener(new View.OnClickListener(this) {
                    public final up2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        up2 up2Var = this.b;
                        switch (b2) {
                            case 0:
                                up2Var.n.C1.f(false, true);
                                return;
                            default:
                                up2Var.n.C1.f(true, true);
                                return;
                        }
                    }
                });
                i3.addView(o51Var2, vxe.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                this.c.addView(i3, vxe.f(-2.0f, -1, 80, 0, 0, 0, gl.n));
                a();
                return;
            default:
                this.n = aq2Var;
                gl.C2(this.b);
                vec vecVar3 = new vec(context, aq2Var.a, 0, false, new op2(aq2Var, (byte) 3), new pp2(aq2Var, (byte) 2), null, aq2Var.H0);
                this.d = vecVar3;
                vecVar3.x1();
                vec vecVar4 = this.d;
                vecVar4.g3.r = false;
                vecVar4.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, gl.M(60.0f) + gl.n);
                this.c.addView(aq2Var.w1, vxe.g());
                this.c.addView(this.d, 0, vxe.c(-1.0f, -1));
                this.c.addView(aq2Var.y1, vxe.g());
                a aVar3 = new a(context, aq2Var.H0);
                this.a = aVar3;
                aVar3.setOccupyStatusBar(false);
                cub.l(this.a, 5, etb.G6, aq2Var.H0);
                cub.l(this.a, 3, etb.z8, aq2Var.H0);
                a aVar4 = this.a;
                boolean z = aq2Var.D1;
                if (z) {
                    i = 2131231247;
                } else {
                    i = 2131231246;
                }
                aVar4.setBackButtonImage(i);
                cub.l(this.a, 1, etb.y8, aq2Var.H0);
                this.a.setTitle(ue6.M0(2131751945, null));
                this.a.getTitleTextView().setTranslationX(-gl.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new ro2(this, (byte) 3));
                this.c.addView(this.a, vxe.e(-1, 56, 48));
                this.c.addView(aq2Var.u1, vxe.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
                r6 x = this.a.x();
                x.setGlassMode(true);
                x.setTranslationX(-gl.M(7.0f));
                x.a(3, 2131232506);
                o51 o51Var3 = new o51(aq2Var.H0, getContext(), true);
                aq2Var.o1 = o51Var3;
                o51Var3.f();
                aq2Var.o1.setText(ue6.M0(2131747545, null));
                aq2Var.o1.setOnClickListener(new f91(this, (byte) 19));
                if (z) {
                    aq2Var.o1.setVisibility(8);
                }
                this.c.addView(aq2Var.o1, vxe.f(48.0f, -1, 80, gl.M(12.0f), 0, gl.M(12.0f), gl.M(12.0f) + gl.n));
                a();
                return;
        }
    }

    @Override
    public final float b() {
        switch (this.h) {
            case 0:
                return wqe.a(this.n.i1.e) * super.b();
            default:
                return super.b();
        }
    }

    @Override
    public final void c() {
        switch (this.h) {
            case 0:
                super.c();
                this.n.u1.setTranslationY(Math.max(gl.M(8.0f) + gl.m, b() + gl.M(4.0f)));
                return;
            default:
                super.c();
                return;
        }
    }
}
