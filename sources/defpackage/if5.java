package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class if5 implements ku5 {
    public float a;
    public TLRPC.FileLocation b;
    public TLRPC.FileLocation c;
    public vt5 d;
    public final long e;
    public final xf5 f;

    public if5(xf5 xf5Var, long j) {
        this.f = xf5Var;
        this.e = j;
    }

    @Override
    public final void J(float f) {
        this.f.h1.O(this.d, f);
        a(f);
    }

    @Override
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        bm.f3(new nj1(this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize));
    }

    public final void a(float f) {
        this.a = f;
        gf5 gf5Var = this.f.F1;
        if (gf5Var != null) {
            for (int i = 0; i < gf5Var.getChildCount(); i++) {
                View childAt = gf5Var.getChildAt(i);
                if (childAt instanceof mi5) {
                    mi5 mi5Var = (mi5) childAt;
                    if (mi5Var.c()) {
                        ii5 ii5Var = mi5Var.y;
                        ii5Var.setProgress(f);
                        if (f < 1.0f) {
                            bm.W3(ii5Var, true, 1.0f, true, true);
                        } else {
                            bm.W3(ii5Var, false, 1.0f, true, true);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final boolean e() {
        return true;
    }

    @Override
    public final bm8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void U() {
    }

    @Override
    public final void P(boolean z, boolean z2) {
    }
}
