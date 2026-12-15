package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ff5 implements hu5 {
    public float a;
    public TLRPC.FileLocation b;
    public TLRPC.FileLocation c;
    public st5 d;
    public final long e;
    public final uf5 f;

    public ff5(uf5 uf5Var, long j) {
        this.f = uf5Var;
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
        df5 df5Var = this.f.F1;
        if (df5Var != null) {
            for (int i = 0; i < df5Var.getChildCount(); i++) {
                View childAt = df5Var.getChildAt(i);
                if (childAt instanceof ji5) {
                    ji5 ji5Var = (ji5) childAt;
                    if (ji5Var.c()) {
                        fi5 fi5Var = ji5Var.y;
                        fi5Var.setProgress(f);
                        if (f < 1.0f) {
                            bm.W3(fi5Var, true, 1.0f, true, true);
                        } else {
                            bm.W3(fi5Var, false, 1.0f, true, true);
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
    public final yl8 getCloseIntoObject() {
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
