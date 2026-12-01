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
                qec qecVar = new qec(context, aq2Var.a, 0, false, new op2(aq2Var, (byte) 5), new pp2(aq2Var, (byte) 5), null, aq2Var.H0);
                this.d = qecVar;
                qecVar.x1();
                qec qecVar2 = this.d;
                qecVar2.g3.r = false;
                qecVar2.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, gl.M(60.0f) + gl.n);
                this.d.j(new tp2(this, (byte) 2));
                this.c.addView(this.d, 0, rxe.c(-1.0f, -1));
                a aVar = new a(context, aq2Var.H0);
                this.a = aVar;
                aVar.setOccupyStatusBar(false);
                a aVar2 = this.a;
                int i2 = zsb.G6;
                xtb.l(aVar2, 5, i2, aq2Var.H0);
                xtb.l(this.a, 3, zsb.z8, aq2Var.H0);
                this.a.setBackButtonImage(2131231246);
                xtb.l(this.a, 1, zsb.y8, aq2Var.H0);
                this.a.setTitle(ue6.M0(2131751843, null));
                this.a.getTitleTextView().setTranslationX(-gl.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new ro2(this, (byte) 5));
                this.c.addView(this.a, rxe.e(-1, 56, 48));
                LinearLayout i3 = jm9.i(context, 0);
                i3.setPadding(gl.M(7.0f), 0, gl.M(7.0f), gl.M(12.0f));
                o51 o51Var = new o51(aq2Var.H0, context, true);
                o51Var.e();
                int i4 = zsb.d6;
                o51Var.setColor(yn2.f(0.125f, zsb.v0(i4, aq2Var.H0), zsb.v0(i2, aq2Var.H0)));
                o51Var.setText(ue6.M0(2131751857, null));
                o51Var.f();
                if (o51Var.getBackground() != null) {
                    Drawable background = o51Var.getBackground();
                    vsb vsbVar = aq2Var.H0;
                    o51Var.setBackground(background);
                    stb o = xtb.o(o51Var, true);
                    o.d = background;
                    o.e = null;
                    o.f = null;
                    if (background != null) {
                        rtb rtbVar = new rtb();
                        o.e = rtbVar;
                        rtbVar.c(i4, i2, 3, 0.125f, vsbVar);
                        rtbVar.g = xtb.t(background);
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
                i3.addView(o51Var, rxe.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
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
                i3.addView(o51Var2, rxe.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
                this.c.addView(i3, rxe.f(-2.0f, -1, 80, 0, 0, 0, gl.n));
                a();
                return;
            default:
                this.n = aq2Var;
                gl.C2(this.b);
                qec qecVar3 = new qec(context, aq2Var.a, 0, false, new op2(aq2Var, (byte) 3), new pp2(aq2Var, (byte) 2), null, aq2Var.H0);
                this.d = qecVar3;
                qecVar3.x1();
                qec qecVar4 = this.d;
                qecVar4.g3.r = false;
                qecVar4.setClipToPadding(false);
                this.d.setPadding(0, 0, 0, gl.M(60.0f) + gl.n);
                this.c.addView(aq2Var.w1, rxe.g());
                this.c.addView(this.d, 0, rxe.c(-1.0f, -1));
                this.c.addView(aq2Var.y1, rxe.g());
                a aVar3 = new a(context, aq2Var.H0);
                this.a = aVar3;
                aVar3.setOccupyStatusBar(false);
                xtb.l(this.a, 5, zsb.G6, aq2Var.H0);
                xtb.l(this.a, 3, zsb.z8, aq2Var.H0);
                a aVar4 = this.a;
                boolean z = aq2Var.D1;
                if (z) {
                    i = 2131231247;
                } else {
                    i = 2131231246;
                }
                aVar4.setBackButtonImage(i);
                xtb.l(this.a, 1, zsb.y8, aq2Var.H0);
                this.a.setTitle(ue6.M0(2131751945, null));
                this.a.getTitleTextView().setTranslationX(-gl.M(18.0f));
                this.a.setActionBarMenuOnItemClick(new ro2(this, (byte) 3));
                this.c.addView(this.a, rxe.e(-1, 56, 48));
                this.c.addView(aq2Var.u1, rxe.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
                r6 x = this.a.x();
                x.setGlassMode(true);
                x.setTranslationX(-gl.M(7.0f));
                x.a(3, 2131232505);
                o51 o51Var3 = new o51(aq2Var.H0, getContext(), true);
                aq2Var.o1 = o51Var3;
                o51Var3.f();
                aq2Var.o1.setText(ue6.M0(2131747550, null));
                aq2Var.o1.setOnClickListener(new f91(this, (byte) 19));
                if (z) {
                    aq2Var.o1.setVisibility(8);
                }
                this.c.addView(aq2Var.o1, rxe.f(48.0f, -1, 80, gl.M(12.0f), 0, gl.M(12.0f), gl.M(12.0f) + gl.n));
                a();
                return;
        }
    }

    @Override
    public final float b() {
        switch (this.h) {
            case 0:
                return sqe.a(this.n.i1.e) * super.b();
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
