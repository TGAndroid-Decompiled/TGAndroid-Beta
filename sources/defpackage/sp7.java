package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class sp7 extends hh8 {
    public final int a;
    public final z77 b;
    public final dq7 c;

    public sp7(dq7 dq7Var, int i, z77 z77Var) {
        this.c = dq7Var;
        this.a = i;
        this.b = z77Var;
    }

    @Override
    public final oh8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ne0 ne0Var;
        if (z77Var != null) {
            dq7 dq7Var = this.c;
            aq7[] aq7VarArr = dq7Var.b;
            int length = aq7VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                zp7 zp7Var = aq7VarArr[i2].f;
                if (zp7Var != null && zp7Var.H) {
                    for (int i3 = 0; i3 < zp7Var.getChildCount(); i3++) {
                        View childAt = zp7Var.getChildAt(i3);
                        if (childAt instanceof mb4) {
                            mb4 mb4Var = (mb4) childAt;
                            ArrayList<z77> media = mb4Var.getMedia();
                            for (int i4 = 0; i4 < media.size(); i4++) {
                                z77 z77Var2 = media.get(i4);
                                if (z77Var2.e1() == z77Var.e1() && z77.B0(z77Var2.k) == z77.B0(z77Var.k)) {
                                    ArrayList arrayList = mb4Var.F;
                                    if (i4 >= 0 && i4 < arrayList.size()) {
                                        ne0Var = (ne0) arrayList.get(i4);
                                    } else {
                                        ne0Var = null;
                                    }
                                    if (ne0Var != null && ne0Var.isAttachedToWindow() && ne0Var.getAlpha() > 0.0f) {
                                        int[] iArr = new int[2];
                                        ne0Var.getLocationInWindow(iArr);
                                        oh8 oh8Var = new oh8();
                                        oh8Var.b = iArr[0];
                                        oh8Var.c = iArr[1];
                                        oh8Var.d = zp7Var;
                                        zp7Var.getLocationInWindow(iArr);
                                        oh8Var.n = -iArr[1];
                                        ImageReceiver imageReceiver = ne0Var.getImageReceiver();
                                        oh8Var.a = imageReceiver;
                                        oh8Var.e = imageReceiver.p();
                                        oh8Var.h = oh8Var.a.z();
                                        oh8Var.f = z77.B0(z77Var.k);
                                        oh8Var.j = dq7Var.s0();
                                        return oh8Var;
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
    public final void Y(ov1 ov1Var) {
        this.c.P0(ov1Var, this.a, this.b);
    }
}
