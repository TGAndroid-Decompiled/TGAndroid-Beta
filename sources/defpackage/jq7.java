package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class jq7 extends ai8 {
    public final int a;
    public final s87 b;
    public final wq7 c;

    public jq7(wq7 wq7Var, int i, s87 s87Var) {
        this.c = wq7Var;
        this.a = i;
        this.b = s87Var;
    }

    @Override
    public final hi8 M(s87 s87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        af0 af0Var;
        if (s87Var != null) {
            wq7 wq7Var = this.c;
            tq7[] tq7VarArr = wq7Var.b;
            int length = tq7VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                sq7 sq7Var = tq7VarArr[i2].g;
                if (sq7Var != null && sq7Var.H) {
                    for (int i3 = 0; i3 < sq7Var.getChildCount(); i3++) {
                        View childAt = sq7Var.getChildAt(i3);
                        if (childAt instanceof gc4) {
                            gc4 gc4Var = (gc4) childAt;
                            ArrayList<s87> media = gc4Var.getMedia();
                            for (int i4 = 0; i4 < media.size(); i4++) {
                                s87 s87Var2 = media.get(i4);
                                if (s87Var2.e1() == s87Var.e1() && s87.B0(s87Var2.k) == s87.B0(s87Var.k)) {
                                    ArrayList arrayList = gc4Var.G;
                                    if (i4 >= 0 && i4 < arrayList.size()) {
                                        af0Var = (af0) arrayList.get(i4);
                                    } else {
                                        af0Var = null;
                                    }
                                    if (af0Var != null && af0Var.isAttachedToWindow() && af0Var.getAlpha() > 0.0f) {
                                        int[] iArr = new int[2];
                                        af0Var.getLocationInWindow(iArr);
                                        hi8 hi8Var = new hi8();
                                        hi8Var.b = iArr[0];
                                        hi8Var.c = iArr[1];
                                        hi8Var.d = sq7Var;
                                        sq7Var.getLocationInWindow(iArr);
                                        hi8Var.n = -iArr[1];
                                        ImageReceiver imageReceiver = af0Var.getImageReceiver();
                                        hi8Var.a = imageReceiver;
                                        hi8Var.e = imageReceiver.p();
                                        hi8Var.h = hi8Var.a.z();
                                        hi8Var.f = s87.B0(s87Var.k);
                                        hi8Var.j = wq7Var.x0();
                                        return hi8Var;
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
