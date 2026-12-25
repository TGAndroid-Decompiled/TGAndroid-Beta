package defpackage;

import android.webkit.JavascriptInterface;
public final class nt8 {
    public final ls8 a;

    public nt8(ls8 ls8Var) {
        this.a = ls8Var;
    }

    @JavascriptInterface
    public void onPlayerError(String str) {
        cn.g3(new pr7(this, Integer.parseInt(str), (byte) 10));
    }

    @JavascriptInterface
    public void onPlayerLoaded() {
        cn.g3(new lt8(this, (byte) 0));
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
        ls8 ls8Var = this.a;
        ls8Var.L = i * 1000;
        String str = ls8Var.s;
        if (str != null) {
            ls8Var.g(str);
            ls8Var.s = null;
        }
    }

    @JavascriptInterface
    public void onPlayerStateChange(String str) {
        boolean z;
        int i;
        int parseInt = Integer.parseInt(str);
        ls8 ls8Var = this.a;
        boolean z2 = ls8Var.K;
        boolean z3 = false;
        if (parseInt != 1 && parseInt != 3) {
            z = false;
        } else {
            z = true;
        }
        ls8Var.K = z;
        ls8Var.a(z2);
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
        if (i == 3 && ls8Var.h.getVisibility() != 4) {
            cn.h3(new lt8(this, (byte) 1), 300L);
        }
        cn.g3(new s47(this, z3, i, (byte) 1));
    }
}
