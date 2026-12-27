package defpackage;

import android.graphics.Bitmap;
import android.text.TextUtils;
import java.io.IOException;
import java.io.RandomAccessFile;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.RLottieNative;
public class pj9 extends qj9 {
    public volatile RLottieNative W0;
    public boolean X0;
    public boolean Y0;
    public volatile boolean Z0;
    public boolean a1;
    public final int b1;
    public int c1;

    public pj9(String str, int i, int i2) {
        super(i, i2);
        String str2;
        this.b1 = -1;
        this.N = (byte) 1;
        if ("🎲".equals(str)) {
            str2 = an.z2(null, 2131623999);
            this.b1 = 60;
        } else if ("🎯".equals(str)) {
            str2 = an.z2(null, 2131623996);
        } else {
            str2 = null;
        }
        getPaint().setFlags(2);
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        this.o0 = RLottieNative.b(str2, this.e, null, null);
    }

    @Override
    public void d() {
        byte b = this.N;
        if (b == 1) {
            int i = this.e0 + 1;
            int i2 = this.b1;
            if (i2 == -1) {
                i2 = this.e[0];
            }
            if (i < i2) {
                this.e0 = i;
                return;
            }
            this.e0 = 0;
            this.R = false;
            if (this.W0 != null) {
                this.N = (byte) 2;
            }
            if (this.H) {
                this.y = null;
                this.H = false;
            }
        } else if (b == 2) {
            int i3 = this.e0 + 1;
            if (i3 < this.c1) {
                this.e0 = i3;
                return;
            }
            this.R = true;
            this.Q++;
        }
    }

    @Override
    public int e() {
        if (this.n0) {
            return 3;
        }
        if (this.o0 == null || (this.N == 2 && this.W0 == null)) {
            return 2;
        }
        return 1;
    }

    @Override
    public void l() {
        if (this.Z) {
            i();
            if (this.T == null && this.o0 != null) {
                z(true);
            }
        }
        if (this.o0 == null && this.W0 == null && this.D0 == null) {
            A();
            return;
        }
        this.X = true;
        if (!r()) {
            stop();
        }
        if (this.m0) {
            E();
        }
    }

    @Override
    public final boolean s() {
        return this.a1;
    }

    @Override
    public final boolean v() {
        return false;
    }

    @Override
    public int x(Bitmap bitmap, boolean z) {
        RLottieNative rLottieNative;
        byte b = this.N;
        if (b == 1) {
            rLottieNative = this.o0;
        } else if (b == 2) {
            rLottieNative = this.W0;
            if (this.Z0) {
                this.e0 = this.c1 - 1;
            }
        } else {
            rLottieNative = this.o0;
        }
        if (rLottieNative.c(this.e0, bitmap, z) < 0) {
            return 2;
        }
        return 1;
    }

    @Override
    public void y(boolean z) {
        this.m0 = false;
        this.n0 = true;
        i();
        g();
        if (!this.a1 && !this.X0) {
            if (this.T == null && !this.z0) {
                z(z);
                bn0 bn0Var = this.D0;
                if (bn0Var != null) {
                    RandomAccessFile randomAccessFile = bn0Var.s;
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        bn0Var.s = null;
                    }
                    bn0Var.r = true;
                    this.D0 = null;
                }
                A();
                return;
            }
            this.Z = true;
            return;
        }
        this.Y0 = true;
    }

    @Override
    public final void z(boolean z) {
        RLottieNative rLottieNative = this.o0;
        RLottieNative rLottieNative2 = this.W0;
        this.o0 = null;
        this.W0 = null;
        if (rLottieNative == null && rLottieNative2 == null) {
            return;
        }
        wg9 wg9Var = new wg9(rLottieNative, rLottieNative2, (byte) 12);
        if (z) {
            lv3.a(wg9Var);
        } else {
            Utilities.e.b(wg9Var);
        }
    }
}
