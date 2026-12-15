package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class df5 implements fu5 {
    public float a;
    public TLRPC.FileLocation b;
    public TLRPC.FileLocation c;
    public qt5 d;
    public final long e;
    public final sf5 f;

    public df5(sf5 sf5Var, long j) {
        this.f = sf5Var;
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
        bf5 bf5Var = this.f.F1;
        if (bf5Var != null) {
            for (int i = 0; i < bf5Var.getChildCount(); i++) {
                View childAt = bf5Var.getChildAt(i);
                if (childAt instanceof hi5) {
                    hi5 hi5Var = (hi5) childAt;
                    if (hi5Var.c()) {
                        di5 di5Var = hi5Var.y;
                        di5Var.setProgress(f);
                        if (f < 1.0f) {
                            bm.W3(di5Var, true, 1.0f, true, true);
                        } else {
                            bm.W3(di5Var, false, 1.0f, true, true);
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
    public final vl8 getCloseIntoObject() {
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
