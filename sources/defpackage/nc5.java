package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class nc5 implements rr5 {
    public float a;
    public TLRPC.FileLocation b;
    public TLRPC.FileLocation c;
    public cr5 d;
    public final long e;
    public final dd5 f;

    public nc5(dd5 dd5Var, long j) {
        this.f = dd5Var;
        this.e = j;
    }

    @Override
    public final void J(float f) {
        this.f.h1.O(this.d, f);
        a(f);
    }

    @Override
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        ol.d3(new zi1(this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize, (byte) 3));
    }

    public final void a(float f) {
        this.a = f;
        lc5 lc5Var = this.f.F1;
        if (lc5Var != null) {
            for (int i = 0; i < lc5Var.getChildCount(); i++) {
                View childAt = lc5Var.getChildAt(i);
                if (childAt instanceof tf5) {
                    tf5 tf5Var = (tf5) childAt;
                    if (tf5Var.c()) {
                        pf5 pf5Var = tf5Var.y;
                        pf5Var.setProgress(f);
                        if (f < 1.0f) {
                            ol.U3(pf5Var, true, 1.0f, true, true);
                        } else {
                            ol.U3(pf5Var, false, 1.0f, true, true);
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
    public final hi8 getCloseIntoObject() {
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
