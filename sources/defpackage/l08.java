package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class l08 extends st8 {
    public ImageReceiver a;
    public final int b;
    public final vh7 c;
    public final y08 d;

    public l08(y08 y08Var, int i, vh7 vh7Var) {
        this.d = y08Var;
        this.b = i;
        this.c = vh7Var;
    }

    @Override
    public final void C() {
        ImageReceiver imageReceiver = this.a;
        if (imageReceiver != null) {
            imageReceiver.u0(true, true);
        }
        this.a = null;
    }

    @Override
    public final zt8 M(vh7 vh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        vg0 vg0Var;
        if (vh7Var != null) {
            y08 y08Var = this.d;
            u08[] u08VarArr = y08Var.b;
            int length = u08VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                t08 t08Var = u08VarArr[i2].h;
                if (t08Var != null && t08Var.K) {
                    for (int i3 = 0; i3 < t08Var.getChildCount(); i3++) {
                        View childAt = t08Var.getChildAt(i3);
                        if (childAt instanceof qh4) {
                            qh4 qh4Var = (qh4) childAt;
                            ArrayList<vh7> media = qh4Var.getMedia();
                            for (int i4 = 0; i4 < media.size(); i4++) {
                                vh7 vh7Var2 = media.get(i4);
                                if (vh7Var2.i1() == vh7Var.i1() && vh7.E0(vh7Var2.k) == vh7.E0(vh7Var.k)) {
                                    ArrayList arrayList = qh4Var.Q;
                                    if (i4 >= 0 && i4 < arrayList.size()) {
                                        vg0Var = (vg0) arrayList.get(i4);
                                    } else {
                                        vg0Var = null;
                                    }
                                    if (vg0Var != null && vg0Var.isAttachedToWindow() && vg0Var.getAlpha() > 0.0f) {
                                        int[] iArr = new int[2];
                                        vg0Var.getLocationInWindow(iArr);
                                        zt8 zt8Var = new zt8();
                                        zt8Var.b = iArr[0];
                                        zt8Var.c = iArr[1];
                                        zt8Var.d = t08Var;
                                        t08Var.getLocationInWindow(iArr);
                                        zt8Var.n = -iArr[1];
                                        ImageReceiver imageReceiver = vg0Var.getImageReceiver();
                                        zt8Var.a = imageReceiver;
                                        zt8Var.e = imageReceiver.o();
                                        zt8Var.h = zt8Var.a.y();
                                        zt8Var.f = vh7.E0(vh7Var.k);
                                        zt8Var.j = y08Var.R0();
                                        this.a = zt8Var.a;
                                        return zt8Var;
                                    }
                                }
                            }
                            continue;
                        }
                    }
                    continue;
                }
                i2++;
            }
        }
        return null;
    }

    @Override
    public final void Y(rx1 rx1Var) {
        this.d.K1(rx1Var, this.b, this.c);
    }
}
