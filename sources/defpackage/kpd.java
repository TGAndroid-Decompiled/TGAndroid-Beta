package defpackage;

import android.content.Context;
import java.lang.ref.ReferenceQueue;
import java.util.Set;
public final class kpd implements ts2, gme, gv3 {
    public final byte a;

    public kpd(byte b) {
        this.a = b;
    }

    public static boolean b(int i, byte[] bArr) {
        int i2;
        int i3 = 0;
        while (true) {
            if (i3 >= i) {
                break;
            } else if (bArr[i3] >= 0) {
                i3++;
            } else {
                while (i3 < i) {
                    int i4 = i3 + 1;
                    i2 = bArr[i3];
                    if (i2 < 0) {
                        if (i2 < -32) {
                            if (i4 < i) {
                                if (i2 >= -62) {
                                    i3 += 2;
                                    if (bArr[i4] > -65) {
                                    }
                                }
                                i2 = -1;
                                break;
                            }
                            break;
                        } else if (i2 < -16) {
                            if (i4 >= i - 1) {
                                i2 = evf.a(bArr, i4, i);
                                break;
                            }
                            int i5 = i3 + 2;
                            char c = bArr[i4];
                            if (c <= -65 && ((i2 != -32 || c >= -96) && (i2 != -19 || c < -96))) {
                                i3 += 3;
                                if (bArr[i5] > -65) {
                                }
                            }
                            i2 = -1;
                            break;
                        } else if (i4 >= i - 2) {
                            i2 = evf.a(bArr, i4, i);
                            break;
                        } else {
                            int i6 = i3 + 2;
                            int i7 = bArr[i4];
                            if (i7 <= -65) {
                                if ((((i7 + 112) + (i2 << 28)) >> 30) == 0) {
                                    int i8 = i3 + 3;
                                    if (bArr[i6] <= -65) {
                                        i3 += 4;
                                        if (bArr[i8] > -65) {
                                        }
                                    }
                                }
                            }
                            i2 = -1;
                            break;
                        }
                    }
                    i3 = i4;
                }
            }
        }
        i2 = 0;
        if (i2 != 0) {
            return false;
        }
        return true;
    }

    @Override
    public final zd0 a(Context context, String str, fv3 fv3Var) {
        zd0 zd0Var = new zd0();
        zd0Var.a = fv3Var.b(context, str);
        int i = 1;
        int a = fv3Var.a(context, str, true);
        zd0Var.b = a;
        int i2 = zd0Var.a;
        if (i2 == 0) {
            i2 = 0;
            if (a == 0) {
                i = 0;
                zd0Var.c = i;
                return zd0Var;
            }
        }
        if (a < i2) {
            i = -1;
        }
        zd0Var.c = i;
        return zd0Var;
    }

    @Override
    public final Object e0(ao2 ao2Var) {
        switch (this.a) {
            case 0:
                return new om7();
            default:
                nk2 nk2Var = new nk2();
                pw pwVar = new pw((byte) 15);
                ReferenceQueue referenceQueue = nk2Var.a;
                Set set = nk2Var.b;
                set.add(new f1e(nk2Var, referenceQueue, set, pwVar));
                Thread thread = new Thread(new qzd(referenceQueue, set, (byte) 16), "MlKitCleaner");
                thread.setDaemon(true);
                thread.start();
                return nk2Var;
        }
    }

    @Override
    public final qoe zzb(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }

    @Override
    public final boolean zzc(Class cls) {
        return false;
    }
}
