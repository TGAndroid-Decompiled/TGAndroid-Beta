package defpackage;

import android.webkit.JavascriptInterface;
public final class ci8 {
    public final ah8 a;

    public ci8(ah8 ah8Var) {
        this.a = ah8Var;
    }

    @JavascriptInterface
    public void onPlayerError(String str) {
        gl.d3(new xh7(this, Integer.parseInt(str), (byte) 7));
    }

    @JavascriptInterface
    public void onPlayerLoaded() {
        gl.d3(new ai8(this, (byte) 0));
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
        ah8 ah8Var = this.a;
        ah8Var.I = i * 1000;
        String str = ah8Var.s;
        if (str != null) {
            ah8Var.g(str);
            ah8Var.s = null;
        }
    }

    @JavascriptInterface
    public void onPlayerStateChange(String str) {
        boolean z;
        int i;
        int parseInt = Integer.parseInt(str);
        ah8 ah8Var = this.a;
        boolean z2 = ah8Var.H;
        boolean z3 = false;
        if (parseInt != 1 && parseInt != 3) {
            z = false;
        } else {
            z = true;
        }
        ah8Var.H = z;
        ah8Var.a(z2);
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
        if (i == 3 && ah8Var.h.getVisibility() != 4) {
            gl.e3(new ai8(this, (byte) 1), 300L);
        }
        gl.d3(new zu6(this, z3, i, (byte) 1));
    }
}
