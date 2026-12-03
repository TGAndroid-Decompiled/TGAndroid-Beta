package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class kq7 extends bi8 {
    public final int a;
    public final u87 b;
    public final xq7 c;

    public kq7(xq7 xq7Var, int i, u87 u87Var) {
        this.c = xq7Var;
        this.a = i;
        this.b = u87Var;
    }

    @Override
    public final ii8 M(u87 u87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        bf0 bf0Var;
        if (u87Var != null) {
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
                            ArrayList<u87> media = hc4Var.getMedia();
                            for (int i4 = 0; i4 < media.size(); i4++) {
                                u87 u87Var2 = media.get(i4);
                                if (u87Var2.f1() == u87Var.f1() && u87.B0(u87Var2.k) == u87.B0(u87Var.k)) {
                                    ArrayList arrayList = hc4Var.G;
                                    if (i4 >= 0 && i4 < arrayList.size()) {
                                        bf0Var = (bf0) arrayList.get(i4);
                                    } else {
                                        bf0Var = null;
                                    }
                                    if (bf0Var != null && bf0Var.isAttachedToWindow() && bf0Var.getAlpha() > 0.0f) {
                                        int[] iArr = new int[2];
                                        bf0Var.getLocationInWindow(iArr);
                                        ii8 ii8Var = new ii8();
                                        ii8Var.b = iArr[0];
                                        ii8Var.c = iArr[1];
                                        ii8Var.d = tq7Var;
                                        tq7Var.getLocationInWindow(iArr);
                                        ii8Var.n = -iArr[1];
                                        ImageReceiver imageReceiver = bf0Var.getImageReceiver();
                                        ii8Var.a = imageReceiver;
                                        ii8Var.e = imageReceiver.p();
                                        ii8Var.h = ii8Var.a.z();
                                        ii8Var.f = u87.B0(u87Var.k);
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
    public final void Y(cw1 cw1Var) {
        this.c.c1(cw1Var, this.a, this.b);
    }
}
