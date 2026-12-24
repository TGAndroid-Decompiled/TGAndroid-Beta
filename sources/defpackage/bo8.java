package defpackage;

import android.webkit.JavascriptInterface;
public final class bo8 {
    public final ym8 a;

    public bo8(ym8 ym8Var) {
        this.a = ym8Var;
    }

    @JavascriptInterface
    public void onPlayerError(String str) {
        bm.g3(new cm7(this, Integer.parseInt(str), (byte) 10));
    }

    @JavascriptInterface
    public void onPlayerLoaded() {
        bm.g3(new zn8(this, (byte) 0));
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
        ym8 ym8Var = this.a;
        ym8Var.I = i * 1000;
        String str = ym8Var.s;
        if (str != null) {
            ym8Var.g(str);
            ym8Var.s = null;
        }
    }

    @JavascriptInterface
    public void onPlayerStateChange(String str) {
        boolean z;
        int i;
        int parseInt = Integer.parseInt(str);
        ym8 ym8Var = this.a;
        boolean z2 = ym8Var.H;
        boolean z3 = false;
        if (parseInt != 1 && parseInt != 3) {
            z = false;
        } else {
            z = true;
        }
        ym8Var.H = z;
        ym8Var.a(z2);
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
        if (i == 3 && ym8Var.h.getVisibility() != 4) {
            bm.h3(new zn8(this, (byte) 1), 300L);
        }
        bm.g3(new dz6(this, z3, i, (byte) 1));
    }
}
