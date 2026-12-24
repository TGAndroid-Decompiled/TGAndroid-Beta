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
public final class no7 implements Callable {
    public final byte a;
    public final Object b;

    public no7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object call() {
        boolean z;
        jrd jrdVar;
        int i;
        String str;
        pj0 pj0Var;
        pj0 pj0Var2;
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
                ly lyVar = (ly) this.b;
                lyVar.d.set(true);
                try {
                    Process.setThreadPriority(10);
                    lyVar.a();
                    Binder.flushPendingCommands();
                    return null;
                } catch (Throwable th) {
                    try {
                        lyVar.c.set(true);
                        throw th;
                    } finally {
                        lyVar.b(null);
                    }
                }
            case 1:
                ArrayList arrayList = new ArrayList();
                Iterator it = ((jt) ((ShortcutInfoCompatSaverImpl) this.b).b.values()).iterator();
                while (true) {
                    mt mtVar = (mt) it;
                    if (mtVar.hasNext()) {
                        lva lvaVar = ((rva) mtVar.next()).c;
                        ?? obj = new Object();
                        obj.a = lvaVar.a;
                        obj.b = lvaVar.b;
                        Intent[] intentArr = lvaVar.c;
                        obj.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                        obj.d = lvaVar.d;
                        obj.e = lvaVar.e;
                        obj.f = lvaVar.f;
                        obj.g = lvaVar.g;
                        obj.h = lvaVar.h;
                        obj.k = lvaVar.k;
                        obj.l = lvaVar.l;
                        obj.m = lvaVar.m;
                        ih8[] ih8VarArr = lvaVar.i;
                        if (ih8VarArr != null) {
                            obj.i = (ih8[]) Arrays.copyOf(ih8VarArr, ih8VarArr.length);
                        }
                        if (lvaVar.j != null) {
                            obj.j = new HashSet(lvaVar.j);
                        }
                        PersistableBundle persistableBundle = lvaVar.n;
                        if (persistableBundle != null) {
                            obj.n = persistableBundle;
                        }
                        if (!TextUtils.isEmpty(obj.e)) {
                            Intent[] intentArr2 = obj.c;
                            if (intentArr2 != null && intentArr2.length != 0) {
                                arrayList.add(obj);
                            }
                        } else {
                            vi6.i("Shortcut must have a non-empty label");
                            return null;
                        }
                    } else {
                        return arrayList;
                    }
                }
                vi6.i("Shortcut must have an intent");
                return null;
            case 2:
                return BitmapFactory.decodeFile(((rva) this.b).b);
            case 3:
                bwd bwdVar = (bwd) this.b;
                ej0 ej0Var = bwdVar.d;
                synchronized (ej0Var.a) {
                    if (ej0Var.b != 3) {
                        if (ej0Var.b == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        synchronized (ej0Var.a) {
                            jrdVar = ej0Var.i;
                        }
                        ej0 ej0Var2 = bwdVar.d;
                        if (jrdVar == null) {
                            ej0Var2.k(0);
                            pj0 pj0Var3 = w2e.h;
                            ej0Var2.j(107, pj0Var3);
                            bwdVar.c(pj0Var3);
                        } else {
                            String packageName = ej0Var2.g.getPackageName();
                            int i3 = 25;
                            int i4 = 3;
                            int i5 = 25;
                            while (true) {
                                if (i5 >= 3) {
                                    try {
                                        yqd yqdVar = (yqd) jrdVar;
                                        Parcel X = yqdVar.X();
                                        X.writeInt(i5);
                                        X.writeString(packageName);
                                        X.writeString("subs");
                                        Parcel Y = yqdVar.Y(X, 1);
                                        int readInt = Y.readInt();
                                        Y.recycle();
                                        if (readInt == 0) {
                                            d0e.g("BillingClient", "highestLevelSupportedForSubs: " + i5);
                                            i4 = readInt;
                                        } else {
                                            i5--;
                                            i4 = readInt;
                                        }
                                    } catch (Exception e) {
                                        d0e.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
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
                                        if (vu8.c(i, 42)) {
                                            str = e2e.a(e);
                                        } else {
                                            str = null;
                                        }
                                        bwdVar.d.k(0);
                                        if (z14) {
                                            pj0Var = w2e.h;
                                        } else {
                                            pj0Var = w2e.f;
                                        }
                                        bwdVar.b(pj0Var, i, str, z);
                                        if (z14) {
                                            pj0Var2 = w2e.h;
                                        } else {
                                            pj0Var2 = w2e.f;
                                        }
                                        bwdVar.c(pj0Var2);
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
                            ej0Var2.k = z2;
                            if (i5 < 3) {
                                d0e.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                i2 = 9;
                            } else {
                                i2 = 1;
                            }
                            while (true) {
                                if (i3 >= 3) {
                                    yqd yqdVar2 = (yqd) jrdVar;
                                    Parcel X2 = yqdVar2.X();
                                    X2.writeInt(i3);
                                    X2.writeString(packageName);
                                    X2.writeString("inapp");
                                    Parcel Y2 = yqdVar2.Y(X2, 1);
                                    int readInt2 = Y2.readInt();
                                    Y2.recycle();
                                    if (readInt2 == 0) {
                                        ej0Var2.l = i3;
                                        d0e.g("BillingClient", "mHighestLevelSupportedForInApp: " + i3);
                                        i4 = readInt2;
                                    } else {
                                        i3--;
                                        i4 = readInt2;
                                    }
                                }
                            }
                            int i6 = ej0Var2.l;
                            ej0Var2.l = i6;
                            if (i6 >= 26) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            ej0Var2.w = z3;
                            if (i6 >= 24) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            ej0Var2.v = z4;
                            if (i6 >= 21) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            ej0Var2.u = z5;
                            if (i6 >= 20) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            ej0Var2.t = z6;
                            if (i6 >= 19) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            ej0Var2.s = z7;
                            if (i6 >= 17) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            ej0Var2.r = z8;
                            if (i6 >= 16) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            ej0Var2.q = z9;
                            if (i6 >= 15) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            ej0Var2.p = z10;
                            if (i6 >= 14) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            ej0Var2.o = z11;
                            if (i6 >= 9) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            ej0Var2.n = z12;
                            if (i6 < 6) {
                                z13 = false;
                            }
                            ej0Var2.m = z13;
                            if (i6 < 3) {
                                d0e.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                i2 = 36;
                            }
                            ej0.p(ej0Var2, i4);
                            if (i4 != 0) {
                                pj0 pj0Var4 = w2e.a;
                                bwdVar.b(pj0Var4, i2, null, z);
                                bwdVar.c(pj0Var4);
                            } else {
                                try {
                                    Long a = bwdVar.a(z);
                                    if (z) {
                                        p0f s = h1f.s();
                                        s.b();
                                        h1f.r((h1f) s.b, 6);
                                        x9f r = faf.r();
                                        r.c(false);
                                        r.d();
                                        if (a != null) {
                                            long longValue = a.longValue();
                                            r.b();
                                            faf.p((faf) r.b, longValue);
                                        }
                                        ej0 ej0Var3 = bwdVar.d;
                                        s.b();
                                        h1f.q((h1f) s.b, (faf) r.a());
                                        ej0Var3.i((h1f) s.a());
                                    } else {
                                        q8f p = b9f.p();
                                        o1f s2 = h2f.s();
                                        s2.b();
                                        h2f.r((h2f) s2.b, 0);
                                        p.b();
                                        b9f.n((b9f) p.b, (h2f) s2.a());
                                        if (a != null) {
                                            long longValue2 = a.longValue();
                                            p.b();
                                            b9f.o((b9f) p.b, longValue2);
                                        }
                                        bwdVar.d.h.I((b9f) p.a());
                                    }
                                } catch (Throwable th2) {
                                    d0e.i("BillingClient", "Unable to log.", th2);
                                }
                                bwdVar.c(w2e.g);
                            }
                        }
                    }
                }
                return null;
            case 4:
                return ((Context) this.b).getSharedPreferences("google_sdk_flags", 0);
            case 5:
                return z96.c.a(((vgf) this.b).g);
            case 6:
                return z96.c.a(((hkf) this.b).g);
            case 7:
                return z96.c.a(((cnf) this.b).g);
            case 8:
                return z96.c.a(((jwf) this.b).a);
            default:
                return z96.c.a(((uxf) this.b).g);
        }
    }
}
