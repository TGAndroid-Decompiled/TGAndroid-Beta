package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class b08 extends ws8 {
    public ImageReceiver a;
    public final int b;
    public final qh7 c;
    public final o08 d;

    public b08(o08 o08Var, int i, qh7 qh7Var) {
        this.d = o08Var;
        this.b = i;
        this.c = qh7Var;
    }

    @Override
    public final void C() {
        ImageReceiver imageReceiver = this.a;
        if (imageReceiver != null) {
            imageReceiver.u0(true, true);
        }
        this.a = null;
    }

    @Override
    public final dt8 M(qh7 qh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        yg0 yg0Var;
        if (qh7Var != null) {
            o08 o08Var = this.d;
            k08[] k08VarArr = o08Var.b;
            int length = k08VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                j08 j08Var = k08VarArr[i2].h;
                if (j08Var != null && j08Var.K) {
                    for (int i3 = 0; i3 < j08Var.getChildCount(); i3++) {
                        View childAt = j08Var.getChildAt(i3);
                        if (childAt instanceof vh4) {
                            vh4 vh4Var = (vh4) childAt;
                            ArrayList<qh7> media = vh4Var.getMedia();
                            for (int i4 = 0; i4 < media.size(); i4++) {
                                qh7 qh7Var2 = media.get(i4);
                                if (qh7Var2.i1() == qh7Var.i1() && qh7.E0(qh7Var2.k) == qh7.E0(qh7Var.k)) {
                                    ArrayList arrayList = vh4Var.Q;
                                    if (i4 >= 0 && i4 < arrayList.size()) {
                                        yg0Var = (yg0) arrayList.get(i4);
                                    } else {
                                        yg0Var = null;
                                    }
                                    if (yg0Var != null && yg0Var.isAttachedToWindow() && yg0Var.getAlpha() > 0.0f) {
                                        int[] iArr = new int[2];
                                        yg0Var.getLocationInWindow(iArr);
                                        dt8 dt8Var = new dt8();
                                        dt8Var.b = iArr[0];
                                        dt8Var.c = iArr[1];
                                        dt8Var.d = j08Var;
                                        j08Var.getLocationInWindow(iArr);
                                        dt8Var.n = -iArr[1];
                                        ImageReceiver imageReceiver = yg0Var.getImageReceiver();
                                        dt8Var.a = imageReceiver;
                                        dt8Var.e = imageReceiver.o();
                                        dt8Var.h = dt8Var.a.y();
                                        dt8Var.f = qh7.E0(qh7Var.k);
                                        dt8Var.j = o08Var.R0();
                                        this.a = dt8Var.a;
                                        return dt8Var;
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
    public final void Y(wx1 wx1Var) {
        this.d.K1(wx1Var, this.b, this.c);
    }
}
