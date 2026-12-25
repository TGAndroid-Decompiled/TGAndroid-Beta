package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class fl5 implements h06 {
    public float a;
    public TLRPC.FileLocation b;
    public TLRPC.FileLocation c;
    public tz5 d;
    public final long e;
    public final ul5 f;

    public fl5(ul5 ul5Var, long j) {
        this.f = ul5Var;
        this.e = j;
    }

    @Override
    public final boolean C() {
        return false;
    }

    @Override
    public final void M(float f) {
        this.f.k1.O(this.d, f);
        a(f);
    }

    public final void a(float f) {
        this.a = f;
        dl5 dl5Var = this.f.I1;
        if (dl5Var != null) {
            for (int i = 0; i < dl5Var.getChildCount(); i++) {
                View childAt = dl5Var.getChildAt(i);
                if (childAt instanceof io5) {
                    io5 io5Var = (io5) childAt;
                    if (io5Var.c()) {
                        eo5 eo5Var = io5Var.y;
                        eo5Var.setProgress(f);
                        if (f < 1.0f) {
                            cn.X3(eo5Var, true, 1.0f, true, true);
                        } else {
                            cn.X3(eo5Var, false, 1.0f, true, true);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        cn.g3(new el1(this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize));
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final dt8 getCloseIntoObject() {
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
