package defpackage;

import android.webkit.JavascriptInterface;
public final class ik8 {
    public final fj8 a;

    public ik8(fj8 fj8Var) {
        this.a = fj8Var;
    }

    @JavascriptInterface
    public void onPlayerError(String str) {
        ul.e3(new ej7(this, Integer.parseInt(str), (byte) 10));
    }

    @JavascriptInterface
    public void onPlayerLoaded() {
        ul.e3(new gk8(this, (byte) 0));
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
        fj8 fj8Var = this.a;
        fj8Var.I = i * 1000;
        String str = fj8Var.s;
        if (str != null) {
            fj8Var.g(str);
            fj8Var.s = null;
        }
    }

    @JavascriptInterface
    public void onPlayerStateChange(String str) {
        boolean z;
        int i;
        int parseInt = Integer.parseInt(str);
        fj8 fj8Var = this.a;
        boolean z2 = fj8Var.H;
        boolean z3 = false;
        if (parseInt != 1 && parseInt != 3) {
            z = false;
        } else {
            z = true;
        }
        fj8Var.H = z;
        fj8Var.a(z2);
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
        if (i == 3 && fj8Var.h.getVisibility() != 4) {
            ul.f3(new gk8(this, (byte) 1), 300L);
        }
        ul.e3(new kw6(this, z3, i, (byte) 1));
    }
}
