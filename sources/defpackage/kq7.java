package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class kq7 extends bi8 {
    public final int a;
    public final t87 b;
    public final xq7 c;

    public kq7(xq7 xq7Var, int i, t87 t87Var) {
        this.c = xq7Var;
        this.a = i;
        this.b = t87Var;
    }

    @Override
    public final ii8 M(t87 t87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        af0 af0Var;
        if (t87Var != null) {
            xq7 xq7Var = this.c;
            uq7[] uq7VarArr = xq7Var.b;
            int length = uq7VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                tq7 tq7Var = uq7VarArr[i2].g;
                if (tq7Var != null && tq7Var.H) {
                    for (int i3 = 0; i3 < tq7Var.getChildCount(); i3++) {
                        View childAt = tq7Var.getChildAt(i3);
                        if (childAt instanceof hc4) {
                            hc4 hc4Var = (hc4) childAt;
                            ArrayList<t87> media = hc4Var.getMedia();
                            for (int i4 = 0; i4 < media.size(); i4++) {
                                t87 t87Var2 = media.get(i4);
                                if (t87Var2.e1() == t87Var.e1() && t87.B0(t87Var2.k) == t87.B0(t87Var.k)) {
                                    ArrayList arrayList = hc4Var.G;
                                    if (i4 >= 0 && i4 < arrayList.size()) {
                                        af0Var = (af0) arrayList.get(i4);
                                    } else {
                                        af0Var = null;
                                    }
                                    if (af0Var != null && af0Var.isAttachedToWindow() && af0Var.getAlpha() > 0.0f) {
                                        int[] iArr = new int[2];
                                        af0Var.getLocationInWindow(iArr);
                                        ii8 ii8Var = new ii8();
                                        ii8Var.b = iArr[0];
                                        ii8Var.c = iArr[1];
                                        ii8Var.d = tq7Var;
                                        tq7Var.getLocationInWindow(iArr);
                                        ii8Var.n = -iArr[1];
                                        ImageReceiver imageReceiver = af0Var.getImageReceiver();
                                        ii8Var.a = imageReceiver;
                                        ii8Var.e = imageReceiver.p();
                                        ii8Var.h = ii8Var.a.z();
                                        ii8Var.f = t87.B0(t87Var.k);
                                        ii8Var.j = xq7Var.x0();
                                        return ii8Var;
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
    public final void Y(bw1 bw1Var) {
        this.c.c1(bw1Var, this.a, this.b);
    }
}
