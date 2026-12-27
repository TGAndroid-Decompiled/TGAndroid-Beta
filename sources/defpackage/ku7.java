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
public final class ku7 implements Callable {
    public final byte a;
    public final Object b;

    public ku7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object call() {
        boolean z;
        gkf gkfVar;
        int i;
        String str;
        yk0 yk0Var;
        yk0 yk0Var2;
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
                oz ozVar = (oz) this.b;
                ozVar.d.set(true);
                try {
                    Process.setThreadPriority(10);
                    ozVar.a();
                    Binder.flushPendingCommands();
                    return null;
                } catch (Throwable th) {
                    try {
                        ozVar.c.set(true);
                        throw th;
                    } finally {
                        ozVar.b(null);
                    }
                }
            case 1:
                ArrayList arrayList = new ArrayList();
                Iterator it = ((iu) ((ShortcutInfoCompatSaverImpl) this.b).b.values()).iterator();
                while (true) {
                    mu muVar = (mu) it;
                    if (muVar.hasNext()) {
                        t2b t2bVar = ((z2b) muVar.next()).c;
                        ?? obj = new Object();
                        obj.a = t2bVar.a;
                        obj.b = t2bVar.b;
                        Intent[] intentArr = t2bVar.c;
                        obj.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                        obj.d = t2bVar.d;
                        obj.e = t2bVar.e;
                        obj.f = t2bVar.f;
                        obj.g = t2bVar.g;
                        obj.h = t2bVar.h;
                        obj.k = t2bVar.k;
                        obj.l = t2bVar.l;
                        obj.m = t2bVar.m;
                        sn8[] sn8VarArr = t2bVar.i;
                        if (sn8VarArr != null) {
                            obj.i = (sn8[]) Arrays.copyOf(sn8VarArr, sn8VarArr.length);
                        }
                        if (t2bVar.j != null) {
                            obj.j = new HashSet(t2bVar.j);
                        }
                        PersistableBundle persistableBundle = t2bVar.n;
                        if (persistableBundle != null) {
                            obj.n = persistableBundle;
                        }
                        if (!TextUtils.isEmpty(obj.e)) {
                            Intent[] intentArr2 = obj.c;
                            if (intentArr2 != null && intentArr2.length != 0) {
                                arrayList.add(obj);
                            }
                        } else {
                            po6.j("Shortcut must have a non-empty label");
                            return null;
                        }
                    } else {
                        return arrayList;
                    }
                }
                po6.j("Shortcut must have an intent");
                return null;
            case 2:
                return BitmapFactory.decodeFile(((z2b) this.b).b);
            case 3:
                uof uofVar = (uof) this.b;
                nk0 nk0Var = uofVar.d;
                synchronized (nk0Var.a) {
                    if (nk0Var.b != 3) {
                        if (nk0Var.b == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        synchronized (nk0Var.a) {
                            gkfVar = nk0Var.i;
                        }
                        nk0 nk0Var2 = uofVar.d;
                        if (gkfVar == null) {
                            nk0Var2.k(0);
                            yk0 yk0Var3 = pvf.h;
                            nk0Var2.j(107, yk0Var3);
                            uofVar.c(yk0Var3);
                        } else {
                            String packageName = nk0Var2.g.getPackageName();
                            int i3 = 25;
                            int i4 = 3;
                            int i5 = 25;
                            while (true) {
                                if (i5 >= 3) {
                                    try {
                                        vjf vjfVar = (vjf) gkfVar;
                                        Parcel X = vjfVar.X();
                                        X.writeInt(i5);
                                        X.writeString(packageName);
                                        X.writeString("subs");
                                        Parcel Y = vjfVar.Y(X, 1);
                                        int readInt = Y.readInt();
                                        Y.recycle();
                                        if (readInt == 0) {
                                            vsf.g("BillingClient", "highestLevelSupportedForSubs: " + i5);
                                            i4 = readInt;
                                        } else {
                                            i5--;
                                            i4 = readInt;
                                        }
                                    } catch (Exception e) {
                                        vsf.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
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
                                        if (g19.c(i, 42)) {
                                            str = xuf.a(e);
                                        } else {
                                            str = null;
                                        }
                                        uofVar.d.k(0);
                                        if (z14) {
                                            yk0Var = pvf.h;
                                        } else {
                                            yk0Var = pvf.f;
                                        }
                                        uofVar.b(yk0Var, i, str, z);
                                        if (z14) {
                                            yk0Var2 = pvf.h;
                                        } else {
                                            yk0Var2 = pvf.f;
                                        }
                                        uofVar.c(yk0Var2);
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
                            nk0Var2.k = z2;
                            if (i5 < 3) {
                                vsf.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                i2 = 9;
                            } else {
                                i2 = 1;
                            }
                            while (true) {
                                if (i3 >= 3) {
                                    vjf vjfVar2 = (vjf) gkfVar;
                                    Parcel X2 = vjfVar2.X();
                                    X2.writeInt(i3);
                                    X2.writeString(packageName);
                                    X2.writeString("inapp");
                                    Parcel Y2 = vjfVar2.Y(X2, 1);
                                    int readInt2 = Y2.readInt();
                                    Y2.recycle();
                                    if (readInt2 == 0) {
                                        nk0Var2.l = i3;
                                        vsf.g("BillingClient", "mHighestLevelSupportedForInApp: " + i3);
                                        i4 = readInt2;
                                    } else {
                                        i3--;
                                        i4 = readInt2;
                                    }
                                }
                            }
                            int i6 = nk0Var2.l;
                            nk0Var2.l = i6;
                            if (i6 >= 26) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            nk0Var2.w = z3;
                            if (i6 >= 24) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            nk0Var2.v = z4;
                            if (i6 >= 21) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            nk0Var2.u = z5;
                            if (i6 >= 20) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            nk0Var2.t = z6;
                            if (i6 >= 19) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            nk0Var2.s = z7;
                            if (i6 >= 17) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            nk0Var2.r = z8;
                            if (i6 >= 16) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            nk0Var2.q = z9;
                            if (i6 >= 15) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            nk0Var2.p = z10;
                            if (i6 >= 14) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            nk0Var2.o = z11;
                            if (i6 >= 9) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            nk0Var2.n = z12;
                            if (i6 < 6) {
                                z13 = false;
                            }
                            nk0Var2.m = z13;
                            if (i6 < 3) {
                                vsf.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                i2 = 36;
                            }
                            nk0.p(nk0Var2, i4);
                            if (i4 != 0) {
                                yk0 yk0Var4 = pvf.a;
                                uofVar.b(yk0Var4, i2, null, z);
                                uofVar.c(yk0Var4);
                            } else {
                                try {
                                    Long a = uofVar.a(z);
                                    if (z) {
                                        htg s = ztg.s();
                                        s.b();
                                        ztg.r((ztg) s.b, 6);
                                        p2h r = x2h.r();
                                        r.c(false);
                                        r.d();
                                        if (a != null) {
                                            long longValue = a.longValue();
                                            r.b();
                                            x2h.p((x2h) r.b, longValue);
                                        }
                                        nk0 nk0Var3 = uofVar.d;
                                        s.b();
                                        ztg.q((ztg) s.b, (x2h) r.a());
                                        nk0Var3.i((ztg) s.a());
                                    } else {
                                        i1h p = t1h.p();
                                        gug s2 = zug.s();
                                        s2.b();
                                        zug.r((zug) s2.b, 0);
                                        p.b();
                                        t1h.n((t1h) p.b, (zug) s2.a());
                                        if (a != null) {
                                            long longValue2 = a.longValue();
                                            p.b();
                                            t1h.o((t1h) p.b, longValue2);
                                        }
                                        uofVar.d.h.N((t1h) p.a());
                                    }
                                } catch (Throwable th2) {
                                    vsf.i("BillingClient", "Unable to log.", th2);
                                }
                                uofVar.c(pvf.g);
                            }
                        }
                    }
                }
                return null;
            case 4:
                return ((Context) this.b).getSharedPreferences("google_sdk_flags", 0);
            case 5:
                return sf6.c.a(((m9h) this.b).g);
            case 6:
                return sf6.c.a(((zch) this.b).g);
            case 7:
                return sf6.c.a(((tfh) this.b).g);
            case 8:
                return sf6.c.a(((zoh) this.b).a);
            default:
                return sf6.c.a(((lqh) this.b).g);
        }
    }
}
