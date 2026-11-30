package defpackage;

import android.webkit.JavascriptInterface;
public final class pf8 {
    public final ne8 a;

    public pf8(ne8 ne8Var) {
        this.a = ne8Var;
    }

    @JavascriptInterface
    public void onPlayerError(String str) {
        gl.d3(new vf7(this, Integer.parseInt(str), (byte) 8));
    }

    @JavascriptInterface
    public void onPlayerLoaded() {
        gl.d3(new nf8(this, (byte) 0));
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
        ne8 ne8Var = this.a;
        ne8Var.I = i * 1000;
        String str = ne8Var.s;
        if (str != null) {
            ne8Var.g(str);
            ne8Var.s = null;
        }
    }

    @JavascriptInterface
    public void onPlayerStateChange(String str) {
        boolean z;
        int i;
        int parseInt = Integer.parseInt(str);
        ne8 ne8Var = this.a;
        boolean z2 = ne8Var.H;
        boolean z3 = false;
        if (parseInt != 1 && parseInt != 3) {
            z = false;
        } else {
            z = true;
        }
        ne8Var.H = z;
        ne8Var.a(z2);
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
        if (i == 3 && ne8Var.h.getVisibility() != 4) {
            gl.e3(new nf8(this, (byte) 1), 300L);
        }
        gl.d3(new at6(this, z3, i, (byte) 1));
    }
}
