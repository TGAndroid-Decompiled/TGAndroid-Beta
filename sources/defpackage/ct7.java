package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class ct7 extends ul8 {
    public ImageReceiver a;
    public final int b;
    public final db7 c;
    public final pt7 d;

    public ct7(pt7 pt7Var, int i, db7 db7Var) {
        this.d = pt7Var;
        this.b = i;
        this.c = db7Var;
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
    public final bm8 M(db7 db7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        mf0 mf0Var;
        if (db7Var != null) {
            pt7 pt7Var = this.d;
            lt7[] lt7VarArr = pt7Var.b;
            int length = lt7VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                kt7 kt7Var = lt7VarArr[i2].g;
                if (kt7Var != null && kt7Var.H) {
                    for (int i3 = 0; i3 < kt7Var.getChildCount(); i3++) {
                        View childAt = kt7Var.getChildAt(i3);
                        if (childAt instanceof fd4) {
                            fd4 fd4Var = (fd4) childAt;
                            ArrayList<db7> media = fd4Var.getMedia();
                            for (int i4 = 0; i4 < media.size(); i4++) {
                                db7 db7Var2 = media.get(i4);
                                if (db7Var2.f1() == db7Var.f1() && db7.B0(db7Var2.k) == db7.B0(db7Var.k)) {
                                    ArrayList arrayList = fd4Var.M;
                                    if (i4 >= 0 && i4 < arrayList.size()) {
                                        mf0Var = (mf0) arrayList.get(i4);
                                    } else {
                                        mf0Var = null;
                                    }
                                    if (mf0Var != null && mf0Var.isAttachedToWindow() && mf0Var.getAlpha() > 0.0f) {
                                        int[] iArr = new int[2];
                                        mf0Var.getLocationInWindow(iArr);
                                        bm8 bm8Var = new bm8();
                                        bm8Var.b = iArr[0];
                                        bm8Var.c = iArr[1];
                                        bm8Var.d = kt7Var;
                                        kt7Var.getLocationInWindow(iArr);
                                        bm8Var.n = -iArr[1];
                                        ImageReceiver imageReceiver = mf0Var.getImageReceiver();
                                        bm8Var.a = imageReceiver;
                                        bm8Var.e = imageReceiver.p();
                                        bm8Var.h = bm8Var.a.z();
                                        bm8Var.f = db7.B0(db7Var.k);
                                        bm8Var.j = pt7Var.N0();
                                        this.a = bm8Var.a;
                                        return bm8Var;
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
        this.d.F1(gw1Var, this.b, this.c);
    }
}
