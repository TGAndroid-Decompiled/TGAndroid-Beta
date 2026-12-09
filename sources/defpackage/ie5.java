package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ie5 implements lt5 {
    public float a;
    public TLRPC.FileLocation b;
    public TLRPC.FileLocation c;
    public ws5 d;
    public final long e;
    public final xe5 f;

    public ie5(xe5 xe5Var, long j) {
        this.f = xe5Var;
        this.e = j;
    }

    @Override
    public final void J(float f) {
        this.f.h1.O(this.d, f);
        a(f);
    }

    @Override
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        bm.f3(new jj1(this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize, (byte) 3));
    }

    public final void a(float f) {
        this.a = f;
        ge5 ge5Var = this.f.F1;
        if (ge5Var != null) {
            for (int i = 0; i < ge5Var.getChildCount(); i++) {
                View childAt = ge5Var.getChildAt(i);
                if (childAt instanceof mh5) {
                    mh5 mh5Var = (mh5) childAt;
                    if (mh5Var.c()) {
                        ih5 ih5Var = mh5Var.y;
                        ih5Var.setProgress(f);
                        if (f < 1.0f) {
                            bm.W3(ih5Var, true, 1.0f, true, true);
                        } else {
                            bm.W3(ih5Var, false, 1.0f, true, true);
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
    public final el8 getCloseIntoObject() {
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
