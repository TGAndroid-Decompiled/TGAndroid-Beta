package defpackage;

import android.webkit.JavascriptInterface;
public final class ri8 {
    public final ph8 a;

    public ri8(ph8 ph8Var) {
        this.a = ph8Var;
    }

    @JavascriptInterface
    public void onPlayerError(String str) {
        ol.d3(new mi7(this, Integer.parseInt(str), (byte) 8));
    }

    @JavascriptInterface
    public void onPlayerLoaded() {
        ol.d3(new pi8(this, (byte) 0));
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
        ph8 ph8Var = this.a;
        ph8Var.I = i * 1000;
        String str = ph8Var.s;
        if (str != null) {
            ph8Var.g(str);
            ph8Var.s = null;
        }
    }

    @JavascriptInterface
    public void onPlayerStateChange(String str) {
        boolean z;
        int i;
        int parseInt = Integer.parseInt(str);
        ph8 ph8Var = this.a;
        boolean z2 = ph8Var.H;
        boolean z3 = false;
        if (parseInt != 1 && parseInt != 3) {
            z = false;
        } else {
            z = true;
        }
        ph8Var.H = z;
        ph8Var.a(z2);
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
        if (i == 3 && ph8Var.h.getVisibility() != 4) {
            ol.e3(new pi8(this, (byte) 1), 300L);
        }
        ol.d3(new sv6(this, z3, i, (byte) 1));
    }
}
