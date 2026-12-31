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
public final class gk7 implements Callable {
    public final byte a;
    public final Object b;

    public gk7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object call() {
        boolean z;
        wlg wlgVar;
        int i;
        String str;
        zj0 zj0Var;
        zj0 zj0Var2;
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
                vy vyVar = (vy) this.b;
                vyVar.d.set(true);
                try {
                    Process.setThreadPriority(10);
                    vyVar.a();
                    Binder.flushPendingCommands();
                    return null;
                } catch (Throwable th) {
                    try {
                        vyVar.c.set(true);
                        throw th;
                    } finally {
                        vyVar.b(null);
                    }
                }
            case 1:
                ArrayList arrayList = new ArrayList();
                Iterator it = ((vt) ((ShortcutInfoCompatSaverImpl) this.b).b.values()).iterator();
                while (true) {
                    zt ztVar = (zt) it;
                    if (ztVar.hasNext()) {
                        wma wmaVar = ((cna) ztVar.next()).c;
                        ?? obj = new Object();
                        obj.a = wmaVar.a;
                        obj.b = wmaVar.b;
                        Intent[] intentArr = wmaVar.c;
                        obj.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                        obj.d = wmaVar.d;
                        obj.e = wmaVar.e;
                        obj.f = wmaVar.f;
                        obj.g = wmaVar.g;
                        obj.h = wmaVar.h;
                        obj.k = wmaVar.k;
                        obj.l = wmaVar.l;
                        obj.m = wmaVar.m;
                        kc8[] kc8VarArr = wmaVar.i;
                        if (kc8VarArr != null) {
                            obj.i = (kc8[]) Arrays.copyOf(kc8VarArr, kc8VarArr.length);
                        }
                        if (wmaVar.j != null) {
                            obj.j = new HashSet(wmaVar.j);
                        }
                        PersistableBundle persistableBundle = wmaVar.n;
                        if (persistableBundle != null) {
                            obj.n = persistableBundle;
                        }
                        if (!TextUtils.isEmpty(obj.e)) {
                            Intent[] intentArr2 = obj.c;
                            if (intentArr2 != null && intentArr2.length != 0) {
                                arrayList.add(obj);
                            }
                        } else {
                            qf6.j("Shortcut must have a non-empty label");
                            return null;
                        }
                    } else {
                        return arrayList;
                    }
                }
                qf6.j("Shortcut must have an intent");
                return null;
            case 2:
                return BitmapFactory.decodeFile(((cna) this.b).b);
            case 3:
                kqg kqgVar = (kqg) this.b;
                oj0 oj0Var = kqgVar.d;
                synchronized (oj0Var.a) {
                    if (oj0Var.b != 3) {
                        if (oj0Var.b == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        synchronized (oj0Var.a) {
                            wlgVar = oj0Var.i;
                        }
                        oj0 oj0Var2 = kqgVar.d;
                        if (wlgVar == null) {
                            oj0Var2.k(0);
                            zj0 zj0Var3 = exg.h;
                            oj0Var2.j(107, zj0Var3);
                            kqgVar.c(zj0Var3);
                        } else {
                            String packageName = oj0Var2.g.getPackageName();
                            int i3 = 25;
                            int i4 = 3;
                            int i5 = 25;
                            while (true) {
                                if (i5 >= 3) {
                                    try {
                                        llg llgVar = (llg) wlgVar;
                                        Parcel X = llgVar.X();
                                        X.writeInt(i5);
                                        X.writeString(packageName);
                                        X.writeString("subs");
                                        Parcel Y = llgVar.Y(X, 1);
                                        int readInt = Y.readInt();
                                        Y.recycle();
                                        if (readInt == 0) {
                                            mug.g("BillingClient", "highestLevelSupportedForSubs: " + i5);
                                            i4 = readInt;
                                        } else {
                                            i5--;
                                            i4 = readInt;
                                        }
                                    } catch (Exception e) {
                                        mug.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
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
                                        if (qp8.c(i, 42)) {
                                            str = nwg.a(e);
                                        } else {
                                            str = null;
                                        }
                                        kqgVar.d.k(0);
                                        if (z14) {
                                            zj0Var = exg.h;
                                        } else {
                                            zj0Var = exg.f;
                                        }
                                        kqgVar.b(zj0Var, i, str, z);
                                        if (z14) {
                                            zj0Var2 = exg.h;
                                        } else {
                                            zj0Var2 = exg.f;
                                        }
                                        kqgVar.c(zj0Var2);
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
                            oj0Var2.k = z2;
                            if (i5 < 3) {
                                mug.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                i2 = 9;
                            } else {
                                i2 = 1;
                            }
                            while (true) {
                                if (i3 >= 3) {
                                    llg llgVar2 = (llg) wlgVar;
                                    Parcel X2 = llgVar2.X();
                                    X2.writeInt(i3);
                                    X2.writeString(packageName);
                                    X2.writeString("inapp");
                                    Parcel Y2 = llgVar2.Y(X2, 1);
                                    int readInt2 = Y2.readInt();
                                    Y2.recycle();
                                    if (readInt2 == 0) {
                                        oj0Var2.l = i3;
                                        mug.g("BillingClient", "mHighestLevelSupportedForInApp: " + i3);
                                        i4 = readInt2;
                                    } else {
                                        i3--;
                                        i4 = readInt2;
                                    }
                                }
                            }
                            int i6 = oj0Var2.l;
                            oj0Var2.l = i6;
                            if (i6 >= 26) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            oj0Var2.w = z3;
                            if (i6 >= 24) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            oj0Var2.v = z4;
                            if (i6 >= 21) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            oj0Var2.u = z5;
                            if (i6 >= 20) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            oj0Var2.t = z6;
                            if (i6 >= 19) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            oj0Var2.s = z7;
                            if (i6 >= 17) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            oj0Var2.r = z8;
                            if (i6 >= 16) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            oj0Var2.q = z9;
                            if (i6 >= 15) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            oj0Var2.p = z10;
                            if (i6 >= 14) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            oj0Var2.o = z11;
                            if (i6 >= 9) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            oj0Var2.n = z12;
                            if (i6 < 6) {
                                z13 = false;
                            }
                            oj0Var2.m = z13;
                            if (i6 < 3) {
                                mug.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                i2 = 36;
                            }
                            oj0.p(oj0Var2, i4);
                            if (i4 != 0) {
                                zj0 zj0Var4 = exg.a;
                                kqgVar.b(zj0Var4, i2, null, z);
                                kqgVar.c(zj0Var4);
                            } else {
                                try {
                                    Long a = kqgVar.a(z);
                                    if (z) {
                                        wuh s = ovh.s();
                                        s.b();
                                        ovh.r((ovh) s.b, 6);
                                        e4i r = m4i.r();
                                        r.c(false);
                                        r.d();
                                        if (a != null) {
                                            long longValue = a.longValue();
                                            r.b();
                                            m4i.p((m4i) r.b, longValue);
                                        }
                                        oj0 oj0Var3 = kqgVar.d;
                                        s.b();
                                        ovh.q((ovh) s.b, (m4i) r.a());
                                        oj0Var3.i((ovh) s.a());
                                    } else {
                                        y2i p = j3i.p();
                                        vvh s2 = owh.s();
                                        s2.b();
                                        owh.r((owh) s2.b, 0);
                                        p.b();
                                        j3i.n((j3i) p.b, (owh) s2.a());
                                        if (a != null) {
                                            long longValue2 = a.longValue();
                                            p.b();
                                            j3i.o((j3i) p.b, longValue2);
                                        }
                                        kqgVar.d.h.g((j3i) p.a());
                                    }
                                } catch (Throwable th2) {
                                    mug.i("BillingClient", "Unable to log.", th2);
                                }
                                kqgVar.c(exg.g);
                            }
                        }
                    }
                }
                return null;
            case 4:
                return ((Context) this.b).getSharedPreferences("google_sdk_flags", 0);
            case 5:
                return j66.c.a(((bbi) this.b).g);
            case 6:
                return j66.c.a(((nei) this.b).g);
            case 7:
                return j66.c.a(((hhi) this.b).g);
            case 8:
                return j66.c.a(((mqi) this.b).a);
            default:
                return j66.c.a(((xri) this.b).g);
        }
    }
}
