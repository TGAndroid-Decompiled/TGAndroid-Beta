package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.p;
public final class dyb implements View.OnClickListener {
    public final byte a;
    public int b = 0;
    public final dzb c;

    public dyb(dzb dzbVar, byte b) {
        this.a = b;
        this.c = dzbVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        dzb dzbVar = this.c;
        switch (b) {
            case 0:
                dzbVar.H0.setRotation(this.b);
                this.b -= 45;
                dzbVar.H0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(t63.g).start();
                tyb[] tybVarArr = dzbVar.y0;
                tyb tybVar = tybVarArr[0];
                if (tybVar != null) {
                    Drawable background = tybVar.getBackground();
                    if (background instanceof kn7) {
                        ((kn7) background).x(false);
                    } else {
                        lwb lwbVar = dzbVar.w;
                        if (dzbVar.b == 2) {
                            dzbVar.j1 += 45;
                            while (true) {
                                int i = dzbVar.j1;
                                if (i >= 360) {
                                    dzbVar.j1 = i - 360;
                                } else {
                                    dzbVar.f1(dzbVar.b1, 0, true);
                                }
                            }
                        } else if (lwbVar != null) {
                            lwbVar.n += 45;
                            while (true) {
                                int i2 = lwbVar.n;
                                if (i2 >= 360) {
                                    lwbVar.n = i2 - 360;
                                } else {
                                    nwb.t1(false, false);
                                }
                            }
                        }
                    }
                }
                tyb tybVar2 = tybVarArr[1];
                if (tybVar2 != null) {
                    Drawable background2 = tybVar2.getBackground();
                    if (background2 instanceof kn7) {
                        ((kn7) background2).x(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                awb awbVar = dzbVar.T;
                dzbVar.I0.setRotation(this.b);
                this.b -= 45;
                dzbVar.I0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(t63.g).start();
                lwb lwbVar2 = dzbVar.w;
                if (lwbVar2.i) {
                    if (awbVar.j() != null) {
                        awbVar.j().x(false);
                        return;
                    }
                    return;
                }
                int i3 = lwbVar2.h;
                int i4 = lwbVar2.e;
                if (i3 != 0) {
                    if (i4 == 0) {
                        i4 = lwbVar2.c;
                    }
                    lwbVar2.e = lwbVar2.f;
                    lwbVar2.f = lwbVar2.g;
                    lwbVar2.g = i3;
                    lwbVar2.h = i4;
                    i3 = i4;
                } else {
                    if (i4 == 0) {
                        i4 = lwbVar2.c;
                    }
                    lwbVar2.e = lwbVar2.f;
                    lwbVar2.f = lwbVar2.g;
                    lwbVar2.g = i4;
                }
                dzbVar.X.e(i3, 3);
                dzbVar.X.e(lwbVar2.g, 2);
                dzbVar.X.e(lwbVar2.f, 1);
                p pVar = dzbVar.X;
                int i5 = lwbVar2.e;
                if (i5 == 0) {
                    i5 = lwbVar2.c;
                }
                pVar.e(i5, 0);
                dzbVar.M0[1].b(0, lwbVar2.e);
                dzbVar.M0[1].b(1, lwbVar2.f);
                dzbVar.M0[1].b(2, lwbVar2.g);
                dzbVar.M0[1].b(3, lwbVar2.h);
                nwb.t1(true, true);
                dzbVar.w0.m1();
                return;
        }
    }
}
