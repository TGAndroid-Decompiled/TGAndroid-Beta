package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class up7 extends lh8 {
    public final int a;
    public final z77 b;
    public final hq7 c;

    public up7(hq7 hq7Var, int i, z77 z77Var) {
        this.c = hq7Var;
        this.a = i;
        this.b = z77Var;
    }

    @Override
    public final sh8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ne0 ne0Var;
        if (z77Var != null) {
            hq7 hq7Var = this.c;
            eq7[] eq7VarArr = hq7Var.b;
            int length = eq7VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                dq7 dq7Var = eq7VarArr[i2].g;
                if (dq7Var != null && dq7Var.H) {
                    for (int i3 = 0; i3 < dq7Var.getChildCount(); i3++) {
                        View childAt = dq7Var.getChildAt(i3);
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
                                        sh8 sh8Var = new sh8();
                                        sh8Var.b = iArr[0];
                                        sh8Var.c = iArr[1];
                                        sh8Var.d = dq7Var;
                                        dq7Var.getLocationInWindow(iArr);
                                        sh8Var.n = -iArr[1];
                                        ImageReceiver imageReceiver = ne0Var.getImageReceiver();
                                        sh8Var.a = imageReceiver;
                                        sh8Var.e = imageReceiver.p();
                                        sh8Var.h = sh8Var.a.z();
                                        sh8Var.f = z77.B0(z77Var.k);
                                        sh8Var.j = hq7Var.w0();
                                        return sh8Var;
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
        this.c.a1(ov1Var, this.a, this.b);
    }
}
