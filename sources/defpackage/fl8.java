package defpackage;

import android.webkit.JavascriptInterface;
public final class fl8 {
    public final ck8 a;

    public fl8(ck8 ck8Var) {
        this.a = ck8Var;
    }

    @JavascriptInterface
    public void onPlayerError(String str) {
        am.f3(new jh7(this, Integer.parseInt(str), (byte) 11));
    }

    @JavascriptInterface
    public void onPlayerLoaded() {
        am.f3(new dl8(this, (byte) 0));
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
        ck8 ck8Var = this.a;
        ck8Var.I = i * 1000;
        String str = ck8Var.s;
        if (str != null) {
            ck8Var.g(str);
            ck8Var.s = null;
        }
    }

    @JavascriptInterface
    public void onPlayerStateChange(String str) {
        boolean z;
        int i;
        int parseInt = Integer.parseInt(str);
        ck8 ck8Var = this.a;
        boolean z2 = ck8Var.H;
        boolean z3 = false;
        if (parseInt != 1 && parseInt != 3) {
            z = false;
        } else {
            z = true;
        }
        ck8Var.H = z;
        ck8Var.a(z2);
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
        if (i == 3 && ck8Var.h.getVisibility() != 4) {
            am.g3(new dl8(this, (byte) 1), 300L);
        }
        am.f3(new cx6(this, z3, i, (byte) 1));
    }
}
