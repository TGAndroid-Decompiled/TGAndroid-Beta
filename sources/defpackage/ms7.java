package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class ms7 extends xk8 {
    public ImageReceiver a;
    public final int b;
    public final pa7 c;
    public final zs7 d;

    public ms7(zs7 zs7Var, int i, pa7 pa7Var) {
        this.d = zs7Var;
        this.b = i;
        this.c = pa7Var;
    }

    @Override
    public final void C() {
        ImageReceiver imageReceiver = this.a;
        if (imageReceiver != null) {
            imageReceiver.v0(true, true);
        }
        this.a = null;
    }

    @Override
    public final el8 M(pa7 pa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        lf0 lf0Var;
        if (pa7Var != null) {
            zs7 zs7Var = this.d;
            vs7[] vs7VarArr = zs7Var.b;
            int length = vs7VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                us7 us7Var = vs7VarArr[i2].g;
                if (us7Var != null && us7Var.H) {
                    for (int i3 = 0; i3 < us7Var.getChildCount(); i3++) {
                        View childAt = us7Var.getChildAt(i3);
                        if (childAt instanceof qc4) {
                            qc4 qc4Var = (qc4) childAt;
                            ArrayList<pa7> media = qc4Var.getMedia();
                            for (int i4 = 0; i4 < media.size(); i4++) {
                                pa7 pa7Var2 = media.get(i4);
                                if (pa7Var2.f1() == pa7Var.f1() && pa7.B0(pa7Var2.k) == pa7.B0(pa7Var.k)) {
                                    ArrayList arrayList = qc4Var.M;
                                    if (i4 >= 0 && i4 < arrayList.size()) {
                                        lf0Var = (lf0) arrayList.get(i4);
                                    } else {
                                        lf0Var = null;
                                    }
                                    if (lf0Var != null && lf0Var.isAttachedToWindow() && lf0Var.getAlpha() > 0.0f) {
                                        int[] iArr = new int[2];
                                        lf0Var.getLocationInWindow(iArr);
                                        el8 el8Var = new el8();
                                        el8Var.b = iArr[0];
                                        el8Var.c = iArr[1];
                                        el8Var.d = us7Var;
                                        us7Var.getLocationInWindow(iArr);
                                        el8Var.n = -iArr[1];
                                        ImageReceiver imageReceiver = lf0Var.getImageReceiver();
                                        el8Var.a = imageReceiver;
                                        el8Var.e = imageReceiver.p();
                                        el8Var.h = el8Var.a.z();
                                        el8Var.f = pa7.B0(pa7Var.k);
                                        el8Var.j = zs7Var.M0();
                                        this.a = el8Var.a;
                                        return el8Var;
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
    public final void Y(kw1 kw1Var) {
        this.d.E1(kw1Var, this.b, this.c);
    }
}
