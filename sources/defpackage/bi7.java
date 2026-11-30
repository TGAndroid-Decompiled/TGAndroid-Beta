package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.os.Binder;
import android.os.DeadObjectException;
import android.os.Parcel;
import android.os.PersistableBundle;
import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Callable;
public final class bi7 implements Callable {
    public final byte a;
    public final Object b;

    public bi7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object call() {
        boolean z;
        ufd ufdVar;
        int i;
        String str;
        gi0 gi0Var;
        gi0 gi0Var2;
        boolean z2;
        int i2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13 = true;
        switch (this.a) {
            case 0:
                nx nxVar = (nx) this.b;
                nxVar.d.set(true);
                try {
                    Process.setThreadPriority(10);
                    nxVar.a();
                    Binder.flushPendingCommands();
                    return null;
                } catch (Throwable th) {
                    try {
                        nxVar.c.set(true);
                        throw th;
                    } finally {
                        nxVar.b(null);
                    }
                }
            case 1:
                ArrayList arrayList = new ArrayList();
                Iterator it = ((js) ((ShortcutInfoCompatSaverImpl) this.b).b.values()).iterator();
                while (true) {
                    ms msVar = (ms) it;
                    if (msVar.hasNext()) {
                        tma tmaVar = ((zma) msVar.next()).c;
                        ?? obj = new Object();
                        obj.a = tmaVar.a;
                        obj.b = tmaVar.b;
                        Intent[] intentArr = tmaVar.c;
                        obj.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                        obj.d = tmaVar.d;
                        obj.e = tmaVar.e;
                        obj.f = tmaVar.f;
                        obj.g = tmaVar.g;
                        obj.h = tmaVar.h;
                        obj.k = tmaVar.k;
                        obj.l = tmaVar.l;
                        obj.m = tmaVar.m;
                        z88[] z88VarArr = tmaVar.i;
                        if (z88VarArr != null) {
                            obj.i = (z88[]) Arrays.copyOf(z88VarArr, z88VarArr.length);
                        }
                        if (tmaVar.j != null) {
                            obj.j = new HashSet(tmaVar.j);
                        }
                        PersistableBundle persistableBundle = tmaVar.n;
                        if (persistableBundle != null) {
                            obj.n = persistableBundle;
                        }
                        if (!TextUtils.isEmpty(obj.e)) {
                            Intent[] intentArr2 = obj.c;
                            if (intentArr2 != null && intentArr2.length != 0) {
                                arrayList.add(obj);
                            }
                        } else {
                            kr5.i("Shortcut must have a non-empty label");
                            return null;
                        }
                    } else {
                        return arrayList;
                    }
                }
                kr5.i("Shortcut must have an intent");
                return null;
            case 2:
                return BitmapFactory.decodeFile(((zma) this.b).b);
            case 3:
                kkd kkdVar = (kkd) this.b;
                vh0 vh0Var = kkdVar.d;
                synchronized (vh0Var.a) {
                    if (vh0Var.b != 3) {
                        if (vh0Var.b == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        synchronized (vh0Var.a) {
                            ufdVar = vh0Var.i;
                        }
                        vh0 vh0Var2 = kkdVar.d;
                        if (ufdVar == null) {
                            vh0Var2.k(0);
                            gi0 gi0Var3 = erd.h;
                            vh0Var2.j(107, gi0Var3);
                            kkdVar.c(gi0Var3);
                        } else {
                            String packageName = vh0Var2.g.getPackageName();
                            int i3 = 25;
                            int i4 = 3;
                            int i5 = 25;
                            while (true) {
                                if (i5 >= 3) {
                                    try {
                                        jfd jfdVar = (jfd) ufdVar;
                                        Parcel X = jfdVar.X();
                                        X.writeInt(i5);
                                        X.writeString(packageName);
                                        X.writeString("subs");
                                        Parcel Y = jfdVar.Y(X, 1);
                                        int readInt = Y.readInt();
                                        Y.recycle();
                                        if (readInt == 0) {
                                            lod.g("BillingClient", "highestLevelSupportedForSubs: " + i5);
                                            i4 = readInt;
                                        } else {
                                            i5--;
                                            i4 = readInt;
                                        }
                                    } catch (Exception e) {
                                        lod.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
                                        boolean z14 = e instanceof DeadObjectException;
                                        if (z14) {
                                            i = 91;
                                        } else if (e instanceof RemoteException) {
                                            i = 90;
                                        } else if (e instanceof SecurityException) {
                                            i = 92;
                                        } else {
                                            i = 42;
                                        }
                                        if (km8.c(i, 42)) {
                                            str = mqd.a(e);
                                        } else {
                                            str = null;
                                        }
                                        kkdVar.d.k(0);
                                        if (z14) {
                                            gi0Var = erd.h;
                                        } else {
                                            gi0Var = erd.f;
                                        }
                                        kkdVar.b(gi0Var, i, str, z);
                                        if (z14) {
                                            gi0Var2 = erd.h;
                                        } else {
                                            gi0Var2 = erd.f;
                                        }
                                        kkdVar.c(gi0Var2);
                                    }
                                } else {
                                    i5 = 0;
                                }
                            }
                            if (i5 >= 3) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            vh0Var2.k = z2;
                            if (i5 < 3) {
                                lod.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                i2 = 9;
                            } else {
                                i2 = 1;
                            }
                            while (true) {
                                if (i3 >= 3) {
                                    jfd jfdVar2 = (jfd) ufdVar;
                                    Parcel X2 = jfdVar2.X();
                                    X2.writeInt(i3);
                                    X2.writeString(packageName);
                                    X2.writeString("inapp");
                                    Parcel Y2 = jfdVar2.Y(X2, 1);
                                    int readInt2 = Y2.readInt();
                                    Y2.recycle();
                                    if (readInt2 == 0) {
                                        vh0Var2.l = i3;
                                        lod.g("BillingClient", "mHighestLevelSupportedForInApp: " + i3);
                                        i4 = readInt2;
                                    } else {
                                        i3--;
                                        i4 = readInt2;
                                    }
                                }
                            }
                            int i6 = vh0Var2.l;
                            vh0Var2.l = i6;
                            if (i6 >= 26) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            vh0Var2.w = z3;
                            if (i6 >= 24) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            vh0Var2.v = z4;
                            if (i6 >= 21) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            vh0Var2.u = z5;
                            if (i6 >= 20) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            vh0Var2.t = z6;
                            if (i6 >= 19) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            vh0Var2.s = z7;
                            if (i6 >= 17) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            vh0Var2.r = z8;
                            if (i6 >= 16) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            vh0Var2.q = z9;
                            if (i6 >= 15) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            vh0Var2.p = z10;
                            if (i6 >= 14) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            vh0Var2.o = z11;
                            if (i6 >= 9) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            vh0Var2.n = z12;
                            if (i6 < 6) {
                                z13 = false;
                            }
                            vh0Var2.m = z13;
                            if (i6 < 3) {
                                lod.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                i2 = 36;
                            }
                            vh0.p(vh0Var2, i4);
                            if (i4 != 0) {
                                gi0 gi0Var4 = erd.a;
                                kkdVar.b(gi0Var4, i2, null, z);
                                kkdVar.c(gi0Var4);
                            } else {
                                try {
                                    Long a = kkdVar.a(z);
                                    if (z) {
                                        bpe s = tpe.s();
                                        s.b();
                                        tpe.r((tpe) s.b, 6);
                                        jye r = rye.r();
                                        r.c(false);
                                        r.d();
                                        if (a != null) {
                                            long longValue = a.longValue();
                                            r.b();
                                            rye.p((rye) r.b, longValue);
                                        }
                                        vh0 vh0Var3 = kkdVar.d;
                                        s.b();
                                        tpe.q((tpe) s.b, (rye) r.a());
                                        vh0Var3.i((tpe) s.a());
                                    } else {
                                        cxe p = nxe.p();
                                        aqe s2 = tqe.s();
                                        s2.b();
                                        tqe.r((tqe) s2.b, 0);
                                        p.b();
                                        nxe.n((nxe) p.b, (tqe) s2.a());
                                        if (a != null) {
                                            long longValue2 = a.longValue();
                                            p.b();
                                            nxe.o((nxe) p.b, longValue2);
                                        }
                                        kkdVar.d.h.o((nxe) p.a());
                                    }
                                } catch (Throwable th2) {
                                    lod.i("BillingClient", "Unable to log.", th2);
                                }
                                kkdVar.c(erd.g);
                            }
                        }
                    }
                }
                return null;
            case 4:
                return ((Context) this.b).getSharedPreferences("google_sdk_flags", 0);
            case 5:
                return x36.c.a(((g5f) this.b).g);
            case 6:
                return x36.c.a(((t8f) this.b).g);
            case 7:
                return x36.c.a(((nbf) this.b).g);
            case 8:
                return x36.c.a(((ukf) this.b).a);
            default:
                return x36.c.a(((fmf) this.b).g);
        }
    }
}
