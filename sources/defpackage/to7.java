package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class to7 extends gg8 {
    public final int a;
    public final a77 b;
    public final ep7 c;

    public to7(ep7 ep7Var, int i, a77 a77Var) {
        this.c = ep7Var;
        this.a = i;
        this.b = a77Var;
    }

    @Override
    public final ng8 M(a77 a77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        de0 de0Var;
        if (a77Var != null) {
            ep7 ep7Var = this.c;
            bp7[] bp7VarArr = ep7Var.b;
            int length = bp7VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                ap7 ap7Var = bp7VarArr[i2].f;
                if (ap7Var != null && ap7Var.H) {
                    for (int i3 = 0; i3 < ap7Var.getChildCount(); i3++) {
                        View childAt = ap7Var.getChildAt(i3);
                        if (childAt instanceof ra4) {
                            ra4 ra4Var = (ra4) childAt;
                            ArrayList<a77> media = ra4Var.getMedia();
                            for (int i4 = 0; i4 < media.size(); i4++) {
                                a77 a77Var2 = media.get(i4);
                                if (a77Var2.e1() == a77Var.e1() && a77.B0(a77Var2.k) == a77.B0(a77Var.k)) {
                                    ArrayList arrayList = ra4Var.F;
                                    if (i4 >= 0 && i4 < arrayList.size()) {
                                        de0Var = (de0) arrayList.get(i4);
                                    } else {
                                        de0Var = null;
                                    }
                                    if (de0Var != null && de0Var.isAttachedToWindow() && de0Var.getAlpha() > 0.0f) {
                                        int[] iArr = new int[2];
                                        de0Var.getLocationInWindow(iArr);
                                        ng8 ng8Var = new ng8();
                                        ng8Var.b = iArr[0];
                                        ng8Var.c = iArr[1];
                                        ng8Var.d = ap7Var;
                                        ap7Var.getLocationInWindow(iArr);
                                        ng8Var.n = -iArr[1];
                                        ImageReceiver imageReceiver = de0Var.getImageReceiver();
                                        ng8Var.a = imageReceiver;
                                        ng8Var.e = imageReceiver.p();
                                        ng8Var.h = ng8Var.a.z();
                                        ng8Var.f = a77.B0(a77Var.k);
                                        ng8Var.j = ep7Var.s0();
                                        return ng8Var;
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
        this.c.P0(cv1Var, this.a, this.b);
    }
}
