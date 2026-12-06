package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class dr7 extends qj8 {
    public ImageReceiver a;
    public final int b;
    public final k97 c;
    public final rr7 d;

    public dr7(rr7 rr7Var, int i, k97 k97Var) {
        this.d = rr7Var;
        this.b = i;
        this.c = k97Var;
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
    public final xj8 M(k97 k97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        gf0 gf0Var;
        if (k97Var != null) {
            rr7 rr7Var = this.d;
            nr7[] nr7VarArr = rr7Var.b;
            int length = nr7VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                mr7 mr7Var = nr7VarArr[i2].g;
                if (mr7Var != null && mr7Var.H) {
                    for (int i3 = 0; i3 < mr7Var.getChildCount(); i3++) {
                        View childAt = mr7Var.getChildAt(i3);
                        if (childAt instanceof mc4) {
                            mc4 mc4Var = (mc4) childAt;
                            ArrayList<k97> media = mc4Var.getMedia();
                            for (int i4 = 0; i4 < media.size(); i4++) {
                                k97 k97Var2 = media.get(i4);
                                if (k97Var2.f1() == k97Var.f1() && k97.B0(k97Var2.k) == k97.B0(k97Var.k)) {
                                    ArrayList arrayList = mc4Var.M;
                                    if (i4 >= 0 && i4 < arrayList.size()) {
                                        gf0Var = (gf0) arrayList.get(i4);
                                    } else {
                                        gf0Var = null;
                                    }
                                    if (gf0Var != null && gf0Var.isAttachedToWindow() && gf0Var.getAlpha() > 0.0f) {
                                        int[] iArr = new int[2];
                                        gf0Var.getLocationInWindow(iArr);
                                        xj8 xj8Var = new xj8();
                                        xj8Var.b = iArr[0];
                                        xj8Var.c = iArr[1];
                                        xj8Var.d = mr7Var;
                                        mr7Var.getLocationInWindow(iArr);
                                        xj8Var.n = -iArr[1];
                                        ImageReceiver imageReceiver = gf0Var.getImageReceiver();
                                        xj8Var.a = imageReceiver;
                                        xj8Var.e = imageReceiver.p();
                                        xj8Var.h = xj8Var.a.z();
                                        xj8Var.f = k97.B0(k97Var.k);
                                        xj8Var.j = rr7Var.J0();
                                        this.a = xj8Var.a;
                                        return xj8Var;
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
    public final void Y(gw1 gw1Var) {
        this.d.B1(gw1Var, this.b, this.c);
    }
}
