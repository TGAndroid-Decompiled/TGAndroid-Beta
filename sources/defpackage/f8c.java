package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.q;
public final class f8c implements View.OnClickListener {
    public final byte a;
    public int b = 0;
    public final f9c c;

    public f8c(f9c f9cVar, byte b) {
        this.a = b;
        this.c = f9cVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        f9c f9cVar = this.c;
        switch (b) {
            case 0:
                f9cVar.K0.setRotation(this.b);
                this.b -= 45;
                f9cVar.K0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(i83.g).start();
                v8c[] v8cVarArr = f9cVar.B0;
                v8c v8cVar = v8cVarArr[0];
                if (v8cVar != null) {
                    Drawable background = v8cVar.getBackground();
                    if (background instanceof rt7) {
                        ((rt7) background).y(false);
                    } else {
                        h6c h6cVar = f9cVar.w;
                        if (f9cVar.b == 2) {
                            f9cVar.m1 += 45;
                            while (true) {
                                int i = f9cVar.m1;
                                if (i >= 360) {
                                    f9cVar.m1 = i - 360;
                                } else {
                                    f9cVar.n1(f9cVar.e1, 0, true);
                                }
                            }
                        } else if (h6cVar != null) {
                            h6cVar.n += 45;
                            while (true) {
                                int i2 = h6cVar.n;
                                if (i2 >= 360) {
                                    h6cVar.n = i2 - 360;
                                } else {
                                    j6c.r1(false, false);
                                }
                            }
                        }
                    }
                }
                v8c v8cVar2 = v8cVarArr[1];
                if (v8cVar2 != null) {
                    Drawable background2 = v8cVar2.getBackground();
                    if (background2 instanceof rt7) {
                        ((rt7) background2).y(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                x5c x5cVar = f9cVar.W;
                f9cVar.L0.setRotation(this.b);
                this.b -= 45;
                f9cVar.L0.animate().rotationBy(-45.0f).setDuration(300L).setInterpolator(i83.g).start();
                h6c h6cVar2 = f9cVar.w;
                if (h6cVar2.i) {
                    if (x5cVar.k() != null) {
                        x5cVar.k().y(false);
                        return;
                    }
                    return;
                }
                int i3 = h6cVar2.h;
                int i4 = h6cVar2.e;
                if (i3 != 0) {
                    if (i4 == 0) {
                        i4 = h6cVar2.c;
                    }
                    h6cVar2.e = h6cVar2.f;
                    h6cVar2.f = h6cVar2.g;
                    h6cVar2.g = i3;
                    h6cVar2.h = i4;
                    i3 = i4;
                } else {
                    if (i4 == 0) {
                        i4 = h6cVar2.c;
                    }
                    h6cVar2.e = h6cVar2.f;
                    h6cVar2.f = h6cVar2.g;
                    h6cVar2.g = i4;
                }
                f9cVar.a0.e(i3, 3);
                f9cVar.a0.e(h6cVar2.g, 2);
                f9cVar.a0.e(h6cVar2.f, 1);
                q qVar = f9cVar.a0;
                int i5 = h6cVar2.e;
                if (i5 == 0) {
                    i5 = h6cVar2.c;
                }
                qVar.e(i5, 0);
                f9cVar.P0[1].b(0, h6cVar2.e);
                f9cVar.P0[1].b(1, h6cVar2.f);
                f9cVar.P0[1].b(2, h6cVar2.g);
                f9cVar.P0[1].b(3, h6cVar2.h);
                j6c.r1(true, true);
                f9cVar.z0.m1();
                return;
        }
    }
}
