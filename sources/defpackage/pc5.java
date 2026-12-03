package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class pc5 implements tr5 {
    public float a;
    public TLRPC.FileLocation b;
    public TLRPC.FileLocation c;
    public er5 d;
    public final long e;
    public final fd5 f;

    public pc5(fd5 fd5Var, long j) {
        this.f = fd5Var;
        this.e = j;
    }

    @Override
    public final void J(float f) {
        this.f.h1.O(this.d, f);
        a(f);
    }

    @Override
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        pl.e3(new aj1(this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize, (byte) 3));
    }

    public final void a(float f) {
        this.a = f;
        nc5 nc5Var = this.f.F1;
        if (nc5Var != null) {
            for (int i = 0; i < nc5Var.getChildCount(); i++) {
                View childAt = nc5Var.getChildAt(i);
                if (childAt instanceof vf5) {
                    vf5 vf5Var = (vf5) childAt;
                    if (vf5Var.c()) {
                        rf5 rf5Var = vf5Var.y;
                        rf5Var.setProgress(f);
                        if (f < 1.0f) {
                            pl.V3(rf5Var, true, 1.0f, true, true);
                        } else {
                            pl.V3(rf5Var, false, 1.0f, true, true);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final ii8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final void U() {
    }

    @Override
    public final void P(boolean z, boolean z2) {
    }
}
