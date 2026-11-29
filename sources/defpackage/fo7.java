package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class fo7 extends if8 {
    public final int a;
    public final s67 b;
    public final qo7 c;

    public fo7(int i, s67 s67Var, qo7 qo7Var) {
        this.c = qo7Var;
        this.a = i;
        this.b = s67Var;
    }

    @Override
    public final pf8 M(s67 s67Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        df0 df0Var;
        if (s67Var != null) {
            qo7 qo7Var = this.c;
            oo7[] oo7VarArr = qo7Var.b;
            int length = oo7VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                no7 no7Var = oo7VarArr[i2].f;
                if (no7Var != null && no7Var.H) {
                    for (int i3 = 0; i3 < no7Var.getChildCount(); i3++) {
                        View childAt = no7Var.getChildAt(i3);
                        if (childAt instanceof ya4) {
                            ya4 ya4Var = (ya4) childAt;
                            ArrayList<s67> media = ya4Var.getMedia();
                            for (int i4 = 0; i4 < media.size(); i4++) {
                                s67 s67Var2 = media.get(i4);
                                if (s67Var2.e1() == s67Var.e1() && s67.B0(s67Var2.k) == s67.B0(s67Var.k)) {
                                    ArrayList arrayList = ya4Var.F;
                                    if (i4 >= 0 && i4 < arrayList.size()) {
                                        df0Var = (df0) arrayList.get(i4);
                                    } else {
                                        df0Var = null;
                                    }
                                    if (df0Var != null && df0Var.isAttachedToWindow() && df0Var.getAlpha() > 0.0f) {
                                        int[] iArr = new int[2];
                                        df0Var.getLocationInWindow(iArr);
                                        pf8 pf8Var = new pf8();
                                        pf8Var.b = iArr[0];
                                        pf8Var.c = iArr[1];
                                        pf8Var.d = no7Var;
                                        no7Var.getLocationInWindow(iArr);
                                        pf8Var.n = -iArr[1];
                                        ImageReceiver imageReceiver = df0Var.getImageReceiver();
                                        pf8Var.a = imageReceiver;
                                        pf8Var.e = imageReceiver.p();
                                        pf8Var.h = pf8Var.a.z();
                                        pf8Var.f = s67.B0(s67Var.k);
                                        pf8Var.j = qo7Var.p0();
                                        return pf8Var;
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
    public final void Y(zv1 zv1Var) {
        this.c.B0(zv1Var, this.a, this.b);
    }
}
