package defpackage;

import android.content.Context;
import java.lang.ref.ReferenceQueue;
import java.util.Set;
public final class ntd implements ju2, lye, iy3 {
    public final byte a;

    public ntd(byte b) {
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
                                i2 = i7g.a(bArr, i4, i);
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
                            i2 = i7g.a(bArr, i4, i);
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
    public final le0 a(Context context, String str, hy3 hy3Var) {
        le0 le0Var = new le0();
        le0Var.a = hy3Var.b(context, str);
        int i = 1;
        int a = hy3Var.a(context, str, true);
        le0Var.b = a;
        int i2 = le0Var.a;
        if (i2 == 0) {
            i2 = 0;
            if (a == 0) {
                i = 0;
                le0Var.c = i;
                return le0Var;
            }
        }
        if (a < i2) {
            i = -1;
        }
        le0Var.c = i;
        return le0Var;
    }

    @Override
    public final Object x(pp2 pp2Var) {
        switch (this.a) {
            case 1:
                return new vs7();
            default:
                cm2 cm2Var = new cm2();
                rw rwVar = new rw((byte) 15);
                ReferenceQueue referenceQueue = cm2Var.a;
                Set set = cm2Var.b;
                set.add(new jde(cm2Var, referenceQueue, set, rwVar));
                Thread thread = new Thread(new a15(referenceQueue, set, (byte) 19), "MlKitCleaner");
                thread.setDaemon(true);
                thread.start();
                return cm2Var;
        }
    }

    @Override
    public final v0f zzb(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }

    @Override
    public final boolean zzc(Class cls) {
        return false;
    }
}
