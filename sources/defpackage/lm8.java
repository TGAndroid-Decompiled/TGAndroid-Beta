package defpackage;

import android.webkit.JavascriptInterface;
public final class lm8 {
    public final jl8 a;

    public lm8(jl8 jl8Var) {
        this.a = jl8Var;
    }

    @JavascriptInterface
    public void onPlayerError(String str) {
        bm.f3(new mi7(this, Integer.parseInt(str), (byte) 11));
    }

    @JavascriptInterface
    public void onPlayerLoaded() {
        bm.f3(new jm8(this, (byte) 0));
    }

    @JavascriptInterface
    public void onPlayerNotifyBufferedPosition(float f) {
        this.a.K = f;
    }

    @JavascriptInterface
    public void onPlayerNotifyCurrentPosition(int i) {
        this.a.J = i * 1000;
    }

    @JavascriptInterface
    public void onPlayerNotifyDuration(int i) {
        jl8 jl8Var = this.a;
        jl8Var.I = i * 1000;
        String str = jl8Var.s;
        if (str != null) {
            jl8Var.g(str);
            jl8Var.s = null;
        }
    }

    @JavascriptInterface
    public void onPlayerStateChange(String str) {
        boolean z;
        int i;
        int parseInt = Integer.parseInt(str);
        jl8 jl8Var = this.a;
        boolean z2 = jl8Var.H;
        boolean z3 = false;
        if (parseInt != 1 && parseInt != 3) {
            z = false;
        } else {
            z = true;
        }
        jl8Var.H = z;
        jl8Var.a(z2);
        if (parseInt != 0) {
            if (parseInt != 1) {
                i = 2;
                if (parseInt != 2) {
                    if (parseInt != 3) {
                        i = 1;
                    }
                } else {
                    i = 3;
                }
            } else {
                i = 3;
            }
            z3 = true;
        } else {
            i = 4;
        }
        if (i == 3 && jl8Var.h.getVisibility() != 4) {
            bm.g3(new jm8(this, (byte) 1), 300L);
        }
        bm.f3(new dy6(this, z3, i, (byte) 1));
    }
}
