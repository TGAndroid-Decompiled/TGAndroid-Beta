package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.p;
public final class ssb implements View.OnClickListener {
    public final byte a;
    public int b = 0;
    public final stb c;

    public ssb(stb stbVar, byte b) {
        this.a = b;
        this.c = stbVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        stb stbVar = this.c;
        switch (b) {
            case 0:
                stbVar.H0.setRotation(this.b);
                this.b -= 45;
                stbVar.H0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(r53.g).start();
                itb[] itbVarArr = stbVar.y0;
                itb itbVar = itbVarArr[0];
                if (itbVar != null) {
                    Drawable background = itbVar.getBackground();
                    if (background instanceof lj7) {
                        ((lj7) background).v(false);
                    } else {
                        zqb zqbVar = stbVar.w;
                        if (stbVar.b == 2) {
                            stbVar.j1 += 45;
                            while (true) {
                                int i = stbVar.j1;
                                if (i >= 360) {
                                    stbVar.j1 = i - 360;
                                } else {
                                    stbVar.f1(stbVar.b1, 0, true);
                                }
                            }
                        } else if (zqbVar != null) {
                            zqbVar.n += 45;
                            while (true) {
                                int i2 = zqbVar.n;
                                if (i2 >= 360) {
                                    zqbVar.n = i2 - 360;
                                } else {
                                    brb.r1(false, false);
                                }
                            }
                        }
                    }
                }
                itb itbVar2 = itbVarArr[1];
                if (itbVar2 != null) {
                    Drawable background2 = itbVar2.getBackground();
                    if (background2 instanceof lj7) {
                        ((lj7) background2).v(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                nqb nqbVar = stbVar.T;
                stbVar.I0.setRotation(this.b);
                this.b -= 45;
                stbVar.I0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(r53.g).start();
                zqb zqbVar2 = stbVar.w;
                if (zqbVar2.i) {
                    if (nqbVar.j() != null) {
                        nqbVar.j().v(false);
                        return;
                    }
                    return;
                }
                int i3 = zqbVar2.h;
                int i4 = zqbVar2.e;
                if (i3 != 0) {
                    if (i4 == 0) {
                        i4 = zqbVar2.c;
                    }
                    zqbVar2.e = zqbVar2.f;
                    zqbVar2.f = zqbVar2.g;
                    zqbVar2.g = i3;
                    zqbVar2.h = i4;
                    i3 = i4;
                } else {
                    if (i4 == 0) {
                        i4 = zqbVar2.c;
                    }
                    zqbVar2.e = zqbVar2.f;
                    zqbVar2.f = zqbVar2.g;
                    zqbVar2.g = i4;
                }
                stbVar.X.e(i3, 3);
                stbVar.X.e(zqbVar2.g, 2);
                stbVar.X.e(zqbVar2.f, 1);
                p pVar = stbVar.X;
                int i5 = zqbVar2.e;
                if (i5 == 0) {
                    i5 = zqbVar2.c;
                }
                pVar.e(i5, 0);
                stbVar.M0[1].b(0, zqbVar2.e);
                stbVar.M0[1].b(1, zqbVar2.f);
                stbVar.M0[1].b(2, zqbVar2.g);
                stbVar.M0[1].b(3, zqbVar2.h);
                brb.r1(true, true);
                stbVar.w0.j1();
                return;
        }
    }
}
