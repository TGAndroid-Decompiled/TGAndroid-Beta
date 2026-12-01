package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ub5 implements yq5 {
    public float a;
    public TLRPC.FileLocation b;
    public TLRPC.FileLocation c;
    public jq5 d;
    public final long e;
    public final jc5 f;

    public ub5(jc5 jc5Var, long j) {
        this.f = jc5Var;
        this.e = j;
    }

    @Override
    public final void H(float f) {
        this.f.h1.O(this.d, f);
        a(f);
    }

    @Override
    public final void U(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        gl.d3(new mi1(this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize, (byte) 3));
    }

    public final void a(float f) {
        this.a = f;
        sb5 sb5Var = this.f.F1;
        if (sb5Var != null) {
            for (int i = 0; i < sb5Var.getChildCount(); i++) {
                View childAt = sb5Var.getChildAt(i);
                if (childAt instanceof af5) {
                    af5 af5Var = (af5) childAt;
                    if (af5Var.c()) {
                        we5 we5Var = af5Var.y;
                        we5Var.setProgress(f);
                        if (f < 1.0f) {
                            gl.U3(we5Var, true, 1.0f, true, true);
                        } else {
                            gl.U3(we5Var, false, 1.0f, true, true);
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
    public final rh8 getCloseIntoObject() {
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
