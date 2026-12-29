package defpackage;

import android.webkit.JavascriptInterface;
public final class qn8 {
    public final pm8 a;

    public qn8(pm8 pm8Var) {
        this.a = pm8Var;
    }

    @JavascriptInterface
    public void onPlayerError(String str) {
        nm.h3(new yl7(this, Integer.parseInt(str), (byte) 10));
    }

    @JavascriptInterface
    public void onPlayerLoaded() {
        nm.h3(new on8(this, (byte) 0));
    }

    @JavascriptInterface
    public void onPlayerNotifyBufferedPosition(float f) {
        this.a.N = f;
    }

    @JavascriptInterface
    public void onPlayerNotifyCurrentPosition(int i) {
        this.a.M = i * 1000;
    }

    @JavascriptInterface
    public void onPlayerNotifyDuration(int i) {
        pm8 pm8Var = this.a;
        pm8Var.L = i * 1000;
        String str = pm8Var.s;
        if (str != null) {
            pm8Var.f(str);
            pm8Var.s = null;
        }
    }

    @JavascriptInterface
    public void onPlayerStateChange(String str) {
        boolean z;
        int i;
        int parseInt = Integer.parseInt(str);
        pm8 pm8Var = this.a;
        boolean z2 = pm8Var.K;
        boolean z3 = false;
        if (parseInt != 1 && parseInt != 3) {
            z = false;
        } else {
            z = true;
        }
        pm8Var.K = z;
        pm8Var.a(z2);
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
        if (i == 3 && pm8Var.h.getVisibility() != 4) {
            nm.i3(new on8(this, (byte) 1), 300L);
        }
        nm.h3(new lz6(this, z3, i, (byte) 1));
    }
}
