package defpackage;

import android.content.Context;
import java.lang.ref.ReferenceQueue;
import java.util.Set;
public final class rud implements kv2, qze, oz3 {
    public final byte a;

    public rud(byte b) {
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
                                i2 = l8g.a(bArr, i4, i);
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
                            i2 = l8g.a(bArr, i4, i);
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
    public final lf0 a(Context context, String str, nz3 nz3Var) {
        lf0 lf0Var = new lf0();
        lf0Var.a = nz3Var.b(context, str);
        int i = 1;
        int a = nz3Var.a(context, str, true);
        lf0Var.b = a;
        int i2 = lf0Var.a;
        if (i2 == 0) {
            i2 = 0;
            if (a == 0) {
                i = 0;
                lf0Var.c = i;
                return lf0Var;
            }
        }
        if (a < i2) {
            i = -1;
        }
        lf0Var.c = i;
        return lf0Var;
    }

    @Override
    public final Object w(pq2 pq2Var) {
        switch (this.a) {
            case 1:
                return new tt7();
            default:
                dn2 dn2Var = new dn2();
                rx rxVar = new rx((byte) 15);
                ReferenceQueue referenceQueue = dn2Var.a;
                Set set = dn2Var.b;
                set.add(new ree(dn2Var, referenceQueue, set, rxVar));
                Thread thread = new Thread(new d25(referenceQueue, set, (byte) 19), "MlKitCleaner");
                thread.setDaemon(true);
                thread.start();
                return dn2Var;
        }
    }

    @Override
    public final a2f zzb(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }

    @Override
    public final boolean zzc(Class cls) {
        return false;
    }
}
