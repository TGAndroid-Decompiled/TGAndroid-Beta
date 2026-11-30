package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class on7 extends ye8 {
    public final int a;
    public final y57 b;
    public final zn7 c;

    public on7(zn7 zn7Var, int i, y57 y57Var) {
        this.c = zn7Var;
        this.a = i;
        this.b = y57Var;
    }

    @Override
    public final ff8 M(y57 y57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        de0 de0Var;
        if (y57Var != null) {
            zn7 zn7Var = this.c;
            wn7[] wn7VarArr = zn7Var.b;
            int length = wn7VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                vn7 vn7Var = wn7VarArr[i2].f;
                if (vn7Var != null && vn7Var.H) {
                    for (int i3 = 0; i3 < vn7Var.getChildCount(); i3++) {
                        View childAt = vn7Var.getChildAt(i3);
                        if (childAt instanceof la4) {
                            la4 la4Var = (la4) childAt;
                            ArrayList<y57> media = la4Var.getMedia();
                            for (int i4 = 0; i4 < media.size(); i4++) {
                                y57 y57Var2 = media.get(i4);
                                if (y57Var2.e1() == y57Var.e1() && y57.B0(y57Var2.k) == y57.B0(y57Var.k)) {
                                    ArrayList arrayList = la4Var.F;
                                    if (i4 >= 0 && i4 < arrayList.size()) {
                                        de0Var = (de0) arrayList.get(i4);
                                    } else {
                                        de0Var = null;
                                    }
                                    if (de0Var != null && de0Var.isAttachedToWindow() && de0Var.getAlpha() > 0.0f) {
                                        int[] iArr = new int[2];
                                        de0Var.getLocationInWindow(iArr);
                                        ff8 ff8Var = new ff8();
                                        ff8Var.b = iArr[0];
                                        ff8Var.c = iArr[1];
                                        ff8Var.d = vn7Var;
                                        vn7Var.getLocationInWindow(iArr);
                                        ff8Var.n = -iArr[1];
                                        ImageReceiver imageReceiver = de0Var.getImageReceiver();
                                        ff8Var.a = imageReceiver;
                                        ff8Var.e = imageReceiver.p();
                                        ff8Var.h = ff8Var.a.z();
                                        ff8Var.f = y57.B0(y57Var.k);
                                        ff8Var.j = zn7Var.p0();
                                        return ff8Var;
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
    public final void Y(cv1 cv1Var) {
        this.c.G0(cv1Var, this.a, this.b);
    }
}
