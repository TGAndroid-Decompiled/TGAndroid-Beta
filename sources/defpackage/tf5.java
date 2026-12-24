package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class tf5 implements uu5 {
    public float a;
    public TLRPC.FileLocation b;
    public TLRPC.FileLocation c;
    public gu5 d;
    public final long e;
    public final jg5 f;

    public tf5(jg5 jg5Var, long j) {
        this.f = jg5Var;
        this.e = j;
    }

    @Override
    public final void I(float f) {
        this.f.h1.O(this.d, f);
        a(f);
    }

    @Override
    public final void U(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        bm.g3(new kj1(this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize));
    }

    public final void a(float f) {
        this.a = f;
        rf5 rf5Var = this.f.F1;
        if (rf5Var != null) {
            for (int i = 0; i < rf5Var.getChildCount(); i++) {
                View childAt = rf5Var.getChildAt(i);
                if (childAt instanceof xi5) {
                    xi5 xi5Var = (xi5) childAt;
                    if (xi5Var.c()) {
                        ti5 ti5Var = xi5Var.y;
                        ti5Var.setProgress(f);
                        if (f < 1.0f) {
                            bm.X3(ti5Var, true, 1.0f, true, true);
                        } else {
                            bm.X3(ti5Var, false, 1.0f, true, true);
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
    public final rn8 getCloseIntoObject() {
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
    public final void T() {
    }

    @Override
    public final void O(boolean z, boolean z2) {
    }
}
