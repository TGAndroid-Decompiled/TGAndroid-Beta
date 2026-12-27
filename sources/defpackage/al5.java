package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class al5 implements d06 {
    public float a;
    public TLRPC.FileLocation b;
    public TLRPC.FileLocation c;
    public oz5 d;
    public final long e;
    public final pl5 f;

    public al5(pl5 pl5Var, long j) {
        this.f = pl5Var;
        this.e = j;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void L(float f) {
        this.f.k1.O(this.d, f);
        a(f);
    }

    public final void a(float f) {
        this.a = f;
        yk5 yk5Var = this.f.I1;
        if (yk5Var != null) {
            for (int i = 0; i < yk5Var.getChildCount(); i++) {
                View childAt = yk5Var.getChildAt(i);
                if (childAt instanceof do5) {
                    do5 do5Var = (do5) childAt;
                    if (do5Var.c()) {
                        zn5 zn5Var = do5Var.y;
                        zn5Var.setProgress(f);
                        if (f < 1.0f) {
                            an.Y3(zn5Var, true, 1.0f, true, true);
                        } else {
                            an.Y3(zn5Var, false, 1.0f, true, true);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        an.h3(new al1(this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize));
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final zt8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final void a0() {
    }

    @Override
    public final void U(boolean z, boolean z2) {
    }
}
