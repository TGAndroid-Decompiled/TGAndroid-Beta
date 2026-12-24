package defpackage;

import android.graphics.Bitmap;
import java.lang.ref.WeakReference;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.RLottieNative;
public final class cza extends bd9 {
    public int a1;
    public int b1;
    public int c1;
    public Bitmap d1;
    public final RLottieNative[] e1;
    public final int[] f1;
    public final int[] g1;
    public final RLottieNative[] h1;
    public final int[] i1;
    public final int[] j1;
    public boolean k1;

    public cza(String str, int i, int i2) {
        super(str, i, i2);
        this.e1 = new RLottieNative[5];
        this.f1 = new int[5];
        this.g1 = new int[5];
        this.h1 = new RLottieNative[3];
        this.i1 = new int[3];
        this.j1 = new int[3];
    }

    public static int T(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return 4;
        }
        return 3;
    }

    public final void S(boolean z) {
        int i = 0;
        int i2 = 0;
        while (true) {
            RLottieNative[] rLottieNativeArr = this.e1;
            if (i2 >= rLottieNativeArr.length) {
                break;
            }
            RLottieNative rLottieNative = rLottieNativeArr[i2];
            if (rLottieNative != null) {
                if (z && rLottieNative == this.l0) {
                    this.l0 = null;
                }
                this.e1[i2].d();
                this.e1[i2] = null;
            }
            i2++;
        }
        while (true) {
            RLottieNative[] rLottieNativeArr2 = this.h1;
            if (i < rLottieNativeArr2.length) {
                RLottieNative rLottieNative2 = rLottieNativeArr2[i];
                if (rLottieNative2 != null) {
                    if (z && rLottieNative2 == this.T0) {
                        this.T0 = null;
                    }
                    this.h1[i].d();
                    this.h1[i] = null;
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final int e() {
        if (this.k0) {
            return 3;
        }
        if (this.l0 == null || (this.K == 2 && this.T0 == null)) {
            return 2;
        }
        return 1;
    }

    @Override
    public final void l() {
        if (this.W) {
            i();
            if (this.Q == null) {
                S(false);
            }
        }
        if (this.l0 == null && this.T0 == null) {
            A();
            return;
        }
        this.U = true;
        if (!r()) {
            stop();
        }
        E();
    }

    @Override
    public final int x(Bitmap bitmap, boolean z) {
        Runnable runnable;
        boolean z2;
        if (this.d1 == null) {
            try {
                this.d1 = Bitmap.createBitmap(this.b, this.c, Bitmap.Config.ARGB_8888);
            } catch (Throwable th) {
                zf4.g(th, true);
                return 2;
            }
        }
        int i = -1;
        if (this.K == 1) {
            int i2 = 0;
            while (true) {
                RLottieNative[] rLottieNativeArr = this.e1;
                if (i2 >= rLottieNativeArr.length) {
                    break;
                }
                RLottieNative rLottieNative = rLottieNativeArr[i2];
                int i3 = this.g1[i2];
                Bitmap bitmap2 = this.d1;
                if (i2 == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                i = rLottieNative.c(i3, bitmap2, z2);
                if (i2 != 0) {
                    int[] iArr = this.g1;
                    int i4 = iArr[i2] + 1;
                    if (i4 < this.f1[i2]) {
                        iArr[i2] = i4;
                    } else if (i2 != 4) {
                        iArr[i2] = 0;
                        this.O = false;
                        if (this.T0 != null) {
                            this.K = (byte) 2;
                        }
                    }
                }
                i2++;
            }
        } else {
            if (this.W0) {
                int i5 = 0;
                while (true) {
                    int[] iArr2 = this.j1;
                    if (i5 >= iArr2.length) {
                        break;
                    }
                    iArr2[i5] = this.i1[i5] - 1;
                    i5++;
                }
            }
            if (this.k1) {
                int[] iArr3 = this.g1;
                int i6 = iArr3[0] + 1;
                if (i6 < this.f1[0]) {
                    iArr3[0] = i6;
                } else {
                    iArr3[0] = -1;
                }
            }
            this.e1[0].c(Math.max(this.g1[0], 0), this.d1, true);
            int i7 = 0;
            while (true) {
                RLottieNative[] rLottieNativeArr2 = this.h1;
                if (i7 >= rLottieNativeArr2.length) {
                    break;
                }
                RLottieNative rLottieNative2 = rLottieNativeArr2[i7];
                int i8 = this.j1[i7];
                if (i8 < 0) {
                    i8 = this.i1[i7] - 1;
                }
                rLottieNative2.c(i8, this.d1, false);
                if (!this.O) {
                    int[] iArr4 = this.j1;
                    int i9 = iArr4[i7] + 1;
                    if (i9 < this.i1[i7]) {
                        iArr4[i7] = i9;
                    } else {
                        iArr4[i7] = -1;
                    }
                }
                i7++;
            }
            int c = this.e1[4].c(this.g1[4], this.d1, false);
            int[] iArr5 = this.g1;
            int i10 = iArr5[4] + 1;
            if (i10 < this.f1[4]) {
                iArr5[4] = i10;
            }
            int[] iArr6 = this.j1;
            if (iArr6[0] == -1 && iArr6[1] == -1 && iArr6[2] == -1) {
                this.O = true;
                this.N++;
            }
            int i11 = this.a1;
            int i12 = this.c1;
            if (i11 == i12 && i12 == this.b1) {
                if (this.j1[0] == this.i1[0] - 100) {
                    this.k1 = true;
                    if (i11 == 5) {
                        WeakReference weakReference = this.I;
                        if (weakReference == null) {
                            runnable = null;
                        } else {
                            runnable = (Runnable) weakReference.get();
                        }
                        if (runnable != null) {
                            bm.g3(runnable);
                        }
                    }
                }
            } else {
                this.g1[0] = -1;
            }
            i = c;
        }
        if (i < 0) {
            return 2;
        }
        Utilities.copyBitmaps(this.d1, bitmap);
        return 1;
    }

    @Override
    public final void y(boolean z) {
        this.j0 = false;
        this.k0 = true;
        i();
        g();
        if (!this.X0 && !this.U0) {
            if (this.Q == null) {
                S(true);
                A();
                return;
            }
            this.W = true;
            return;
        }
        this.V0 = true;
    }

    @Override
    public final void d() {
    }
}
