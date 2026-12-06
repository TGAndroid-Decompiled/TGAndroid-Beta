package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ed5 implements hs5 {
    public float a;
    public TLRPC.FileLocation b;
    public TLRPC.FileLocation c;
    public sr5 d;
    public final long e;
    public final td5 f;

    public ed5(td5 td5Var, long j) {
        this.f = td5Var;
        this.e = j;
    }

    @Override
    public final void I(float f) {
        this.f.h1.O(this.d, f);
        a(f);
    }

    @Override
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        ul.e3(new fj1(this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize, (byte) 3));
    }

    public final void a(float f) {
        this.a = f;
        bd5 bd5Var = this.f.F1;
        if (bd5Var != null) {
            for (int i = 0; i < bd5Var.getChildCount(); i++) {
                View childAt = bd5Var.getChildAt(i);
                if (childAt instanceof ig5) {
                    ig5 ig5Var = (ig5) childAt;
                    if (ig5Var.c()) {
                        eg5 eg5Var = ig5Var.y;
                        eg5Var.setProgress(f);
                        if (f < 1.0f) {
                            ul.V3(eg5Var, true, 1.0f, true, true);
                        } else {
                            ul.V3(eg5Var, false, 1.0f, true, true);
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
    public final xj8 getCloseIntoObject() {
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
