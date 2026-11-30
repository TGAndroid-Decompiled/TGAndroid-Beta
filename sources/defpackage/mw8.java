package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class mw8 implements cmc {
    public final tw8 a;

    public mw8(tw8 tw8Var) {
        this.a = tw8Var;
    }

    @Override
    public final void a(int i) {
        boolean z;
        tw8 tw8Var = this.a;
        int i2 = tw8Var.p1;
        int i3 = 0;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        if (i != i2) {
            tw8Var.p1 = i;
        }
        ne7 ne7Var = tw8Var.T0;
        if (ne7Var != null) {
            sw8 sw8Var = tw8Var.E0;
            if (sw8Var != null) {
                i3 = sw8Var.j();
            }
            ne7Var.b(i - i3, z);
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        mp5 mp5Var;
        tw8 tw8Var = this.a;
        tw8Var.B(f, i);
        if (i2 == 0) {
            int k = tw8Var.E0.k(i);
            if (tw8Var.j1) {
                k--;
            }
            tw8Var.getCurrentItemView();
            int childCount = tw8Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = tw8Var.getChildAt(i3);
                if (childAt instanceof de0) {
                    sw8 sw8Var = tw8Var.E0;
                    int k2 = sw8Var.k(sw8Var.d.indexOf(childAt));
                    if (tw8Var.j1) {
                        k2--;
                    }
                    ImageReceiver imageReceiver = ((de0) childAt).getImageReceiver();
                    boolean z = imageReceiver.u0;
                    if (k2 >= 0 && k2 < tw8Var.X0.size()) {
                        if (k2 == k) {
                            if (!z) {
                                imageReceiver.u0 = true;
                                imageReceiver.w0(false);
                            }
                            mp5 mp5Var2 = (mp5) tw8Var.X0.get(k2);
                            if (mp5Var2 != null) {
                                zc4 H = zc4.H(tw8Var.M0);
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = mp5Var2.f;
                                if (tL_fileLocationToBeDeprecated != null) {
                                    zc4.K.c(new hy3(H, tL_fileLocationToBeDeprecated, (byte) 18));
                                }
                            }
                        } else if (z) {
                            lm m = imageReceiver.m();
                            if (m != null && (mp5Var = (mp5) tw8Var.X0.get(k2)) != null) {
                                m.y(mp5Var.j, false, true);
                            }
                            imageReceiver.u0 = false;
                            imageReceiver.x0();
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void c(int i) {
    }
}
