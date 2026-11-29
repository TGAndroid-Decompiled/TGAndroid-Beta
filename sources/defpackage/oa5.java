package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class oa5 implements tp5 {
    public float a;
    public TLRPC.FileLocation b;
    public TLRPC.FileLocation c;
    public ep5 d;
    public final long e;
    public final db5 f;

    public oa5(db5 db5Var, long j) {
        this.f = db5Var;
        this.e = j;
    }

    @Override
    public final void H(float f) {
        this.f.l1.O(this.d, f);
        a(f);
    }

    @Override
    public final void U(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        hm.c3(new yi1(this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize, (byte) 3));
    }

    public final void a(float f) {
        this.a = f;
        la5 la5Var = this.f.J1;
        if (la5Var != null) {
            for (int i = 0; i < la5Var.getChildCount(); i++) {
                View childAt = la5Var.getChildAt(i);
                if (childAt instanceof td5) {
                    td5 td5Var = (td5) childAt;
                    if (td5Var.c()) {
                        pd5 pd5Var = td5Var.y;
                        pd5Var.setProgress(f);
                        if (f < 1.0f) {
                            hm.T3(pd5Var, true, 1.0f, true, true);
                        } else {
                            hm.T3(pd5Var, false, 1.0f, true, true);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final pf8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final boolean w() {
        return false;
    }

    @Override
    public final void T() {
    }

    @Override
    public final void O(boolean z, boolean z2) {
    }
}
