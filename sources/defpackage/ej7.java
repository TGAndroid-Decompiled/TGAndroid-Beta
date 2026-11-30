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
public final class ej7 implements Callable {
    public final byte a;
    public final Object b;

    public ej7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object call() {
        boolean z;
        mhd mhdVar;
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
                        aoa aoaVar = ((goa) msVar.next()).c;
                        ?? obj = new Object();
                        obj.a = aoaVar.a;
                        obj.b = aoaVar.b;
                        Intent[] intentArr = aoaVar.c;
                        obj.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                        obj.d = aoaVar.d;
                        obj.e = aoaVar.e;
                        obj.f = aoaVar.f;
                        obj.g = aoaVar.g;
                        obj.h = aoaVar.h;
                        obj.k = aoaVar.k;
                        obj.l = aoaVar.l;
                        obj.m = aoaVar.m;
                        ga8[] ga8VarArr = aoaVar.i;
                        if (ga8VarArr != null) {
                            obj.i = (ga8[]) Arrays.copyOf(ga8VarArr, ga8VarArr.length);
                        }
                        if (aoaVar.j != null) {
                            obj.j = new HashSet(aoaVar.j);
                        }
                        PersistableBundle persistableBundle = aoaVar.n;
                        if (persistableBundle != null) {
                            obj.n = persistableBundle;
                        }
                        if (!TextUtils.isEmpty(obj.e)) {
                            Intent[] intentArr2 = obj.c;
                            if (intentArr2 != null && intentArr2.length != 0) {
                                arrayList.add(obj);
                            }
                        } else {
                            wd6.i("Shortcut must have a non-empty label");
                            return null;
                        }
                    } else {
                        return arrayList;
                    }
                }
                wd6.i("Shortcut must have an intent");
                return null;
            case 2:
                return BitmapFactory.decodeFile(((goa) this.b).b);
            case 3:
                cmd cmdVar = (cmd) this.b;
                vh0 vh0Var = cmdVar.d;
                synchronized (vh0Var.a) {
                    if (vh0Var.b != 3) {
                        if (vh0Var.b == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        synchronized (vh0Var.a) {
                            mhdVar = vh0Var.i;
                        }
                        vh0 vh0Var2 = cmdVar.d;
                        if (mhdVar == null) {
                            vh0Var2.k(0);
                            gi0 gi0Var3 = wsd.h;
                            vh0Var2.j(107, gi0Var3);
                            cmdVar.c(gi0Var3);
                        } else {
                            String packageName = vh0Var2.g.getPackageName();
                            int i3 = 25;
                            int i4 = 3;
                            int i5 = 25;
                            while (true) {
                                if (i5 >= 3) {
                                    try {
                                        bhd bhdVar = (bhd) mhdVar;
                                        Parcel X = bhdVar.X();
                                        X.writeInt(i5);
                                        X.writeString(packageName);
                                        X.writeString("subs");
                                        Parcel Y = bhdVar.Y(X, 1);
                                        int readInt = Y.readInt();
                                        Y.recycle();
                                        if (readInt == 0) {
                                            dqd.g("BillingClient", "highestLevelSupportedForSubs: " + i5);
                                            i4 = readInt;
                                        } else {
                                            i5--;
                                            i4 = readInt;
                                        }
                                    } catch (Exception e) {
                                        dqd.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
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
                                        if (tn8.c(i, 42)) {
                                            str = esd.a(e);
                                        } else {
                                            str = null;
                                        }
                                        cmdVar.d.k(0);
                                        if (z14) {
                                            gi0Var = wsd.h;
                                        } else {
                                            gi0Var = wsd.f;
                                        }
                                        cmdVar.b(gi0Var, i, str, z);
                                        if (z14) {
                                            gi0Var2 = wsd.h;
                                        } else {
                                            gi0Var2 = wsd.f;
                                        }
                                        cmdVar.c(gi0Var2);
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
                                dqd.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                i2 = 9;
                            } else {
                                i2 = 1;
                            }
                            while (true) {
                                if (i3 >= 3) {
                                    bhd bhdVar2 = (bhd) mhdVar;
                                    Parcel X2 = bhdVar2.X();
                                    X2.writeInt(i3);
                                    X2.writeString(packageName);
                                    X2.writeString("inapp");
                                    Parcel Y2 = bhdVar2.Y(X2, 1);
                                    int readInt2 = Y2.readInt();
                                    Y2.recycle();
                                    if (readInt2 == 0) {
                                        vh0Var2.l = i3;
                                        dqd.g("BillingClient", "mHighestLevelSupportedForInApp: " + i3);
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
                                dqd.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                i2 = 36;
                            }
                            vh0.p(vh0Var2, i4);
                            if (i4 != 0) {
                                gi0 gi0Var4 = wsd.a;
                                cmdVar.b(gi0Var4, i2, null, z);
                                cmdVar.c(gi0Var4);
                            } else {
                                try {
                                    Long a = cmdVar.a(z);
                                    if (z) {
                                        tqe s = lre.s();
                                        s.b();
                                        lre.r((lre) s.b, 6);
                                        c0f r = k0f.r();
                                        r.c(false);
                                        r.d();
                                        if (a != null) {
                                            long longValue = a.longValue();
                                            r.b();
                                            k0f.p((k0f) r.b, longValue);
                                        }
                                        vh0 vh0Var3 = cmdVar.d;
                                        s.b();
                                        lre.q((lre) s.b, (k0f) r.a());
                                        vh0Var3.i((lre) s.a());
                                    } else {
                                        vye p = gze.p();
                                        sre s2 = lse.s();
                                        s2.b();
                                        lse.r((lse) s2.b, 0);
                                        p.b();
                                        gze.n((gze) p.b, (lse) s2.a());
                                        if (a != null) {
                                            long longValue2 = a.longValue();
                                            p.b();
                                            gze.o((gze) p.b, longValue2);
                                        }
                                        cmdVar.d.h.o((gze) p.a());
                                    }
                                } catch (Throwable th2) {
                                    dqd.i("BillingClient", "Unable to log.", th2);
                                }
                                cmdVar.c(wsd.g);
                            }
                        }
                    }
                }
                return null;
            case 4:
                return ((Context) this.b).getSharedPreferences("google_sdk_flags", 0);
            case 5:
                return a56.c.a(((z6f) this.b).g);
            case 6:
                return a56.c.a(((laf) this.b).g);
            case 7:
                return a56.c.a(((fdf) this.b).g);
            case 8:
                return a56.c.a(((mmf) this.b).a);
            default:
                return a56.c.a(((xnf) this.b).g);
        }
    }
}
