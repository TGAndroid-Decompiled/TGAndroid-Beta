package defpackage;

import android.util.SparseBooleanArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class jg7 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public jg7(lj7 lj7Var, TLRPC.messages_Dialogs messages_dialogs, ArrayList arrayList, int i, boolean z, long[] jArr, int i2) {
        this.e = lj7Var;
        this.f = messages_dialogs;
        this.h = arrayList;
        this.b = i;
        this.c = z;
        this.n = jArr;
        this.d = i2;
    }

    @Override
    public final void run() {
        float[] fArr;
        byte b = this.a;
        Object obj = this.n;
        Object obj2 = this.h;
        Object obj3 = this.f;
        boolean z = this.c;
        Object obj4 = this.e;
        switch (b) {
            case 0:
                lj7 lj7Var = (lj7) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                long[] jArr = (long[]) obj;
                SparseBooleanArray sparseBooleanArray = lj7Var.X1;
                SparseBooleanArray sparseBooleanArray2 = lj7Var.W1;
                lj7Var.k4(((TLRPC.messages_Dialogs) obj3).users, true);
                if (arrayList != null) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        long j = ((TLRPC.UserFull) arrayList.get(i)).id;
                        lj7Var.d1.k(j, (TLRPC.UserFull) arrayList.get(i));
                        lj7Var.l4.N(j);
                    }
                }
                SparseBooleanArray sparseBooleanArray3 = lj7Var.V1;
                int i2 = this.b;
                sparseBooleanArray3.put(i2, false);
                if (z) {
                    sparseBooleanArray2.put(i2, false);
                    sparseBooleanArray.put(i2, false);
                } else if (jArr[0] == 2147483647L) {
                    if (i2 == 0) {
                        lj7Var.O = Integer.MIN_VALUE;
                    }
                    sparseBooleanArray2.put(i2, true);
                    sparseBooleanArray.put(i2, true);
                } else {
                    lj7Var.d3(i2, 0, this.d, false, null);
                }
                lj7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            default:
                shb shbVar = (shb) obj4;
                lp3 lp3Var = (lp3) obj3;
                khb khbVar = (khb) obj2;
                String[] strArr = (String[]) obj;
                fg fgVar = shbVar.j;
                if (!shbVar.h) {
                    int i3 = shbVar.l;
                    int i4 = this.b;
                    if (i3 == i4 && shbVar.m) {
                        shbVar.l = -1;
                    }
                    int i5 = this.d;
                    if (z) {
                        shbVar.g(shb.b(shbVar.w.get()), i5);
                        return;
                    } else if (lp3Var != null) {
                        shb.K = shbVar.b;
                        shb.L = lp3Var;
                        shbVar.f = lp3Var;
                        shbVar.a();
                        if (khbVar.a != null && !shbVar.i(i4)) {
                            shbVar.k.put(Integer.valueOf(i4), khbVar);
                        }
                        String str = strArr[0];
                        if (str != null && fgVar != null) {
                            fgVar.b(str);
                        }
                        Runnable runnable = shbVar.e;
                        if (runnable != null) {
                            runnable.run();
                            return;
                        }
                        return;
                    } else {
                        String str2 = strArr[0];
                        if (str2 != null) {
                            if (fgVar != null) {
                                fgVar.b(str2);
                                return;
                            }
                            return;
                        } else if (i5 < 2 && khbVar != null && (fArr = khbVar.a) != null && fArr.length / 16 >= (khbVar.c - khbVar.b) - 2000) {
                            shbVar.g(i4 + 1, i5 + 1);
                            return;
                        } else {
                            return;
                        }
                    }
                }
                return;
        }
    }

    public jg7(shb shbVar, int i, boolean z, int i2, lp3 lp3Var, khb khbVar, String[] strArr) {
        this.e = shbVar;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.f = lp3Var;
        this.h = khbVar;
        this.n = strArr;
    }
}
