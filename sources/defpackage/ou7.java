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
public final class ou7 implements Callable {
    public final byte a;
    public final Object b;

    public ou7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object call() {
        boolean z;
        z0e z0eVar;
        int i;
        String str;
        bl0 bl0Var;
        bl0 bl0Var2;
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
                qz qzVar = (qz) this.b;
                qzVar.d.set(true);
                try {
                    Process.setThreadPriority(10);
                    qzVar.a();
                    Binder.flushPendingCommands();
                    return null;
                } catch (Throwable th) {
                    try {
                        qzVar.c.set(true);
                        throw th;
                    } finally {
                        qzVar.b(null);
                    }
                }
            case 1:
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ku) ((ShortcutInfoCompatSaverImpl) this.b).b.values()).iterator();
                while (true) {
                    ou ouVar = (ou) it;
                    if (ouVar.hasNext()) {
                        b3b b3bVar = ((h3b) ouVar.next()).c;
                        ?? obj = new Object();
                        obj.a = b3bVar.a;
                        obj.b = b3bVar.b;
                        Intent[] intentArr = b3bVar.c;
                        obj.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                        obj.d = b3bVar.d;
                        obj.e = b3bVar.e;
                        obj.f = b3bVar.f;
                        obj.g = b3bVar.g;
                        obj.h = b3bVar.h;
                        obj.k = b3bVar.k;
                        obj.l = b3bVar.l;
                        obj.m = b3bVar.m;
                        wn8[] wn8VarArr = b3bVar.i;
                        if (wn8VarArr != null) {
                            obj.i = (wn8[]) Arrays.copyOf(wn8VarArr, wn8VarArr.length);
                        }
                        if (b3bVar.j != null) {
                            obj.j = new HashSet(b3bVar.j);
                        }
                        PersistableBundle persistableBundle = b3bVar.n;
                        if (persistableBundle != null) {
                            obj.n = persistableBundle;
                        }
                        if (!TextUtils.isEmpty(obj.e)) {
                            Intent[] intentArr2 = obj.c;
                            if (intentArr2 != null && intentArr2.length != 0) {
                                arrayList.add(obj);
                            }
                        } else {
                            wo6.j("Shortcut must have a non-empty label");
                            return null;
                        }
                    } else {
                        return arrayList;
                    }
                }
                wo6.j("Shortcut must have an intent");
                return null;
            case 2:
                return BitmapFactory.decodeFile(((h3b) this.b).b);
            case 3:
                n5e n5eVar = (n5e) this.b;
                qk0 qk0Var = n5eVar.d;
                synchronized (qk0Var.a) {
                    if (qk0Var.b != 3) {
                        if (qk0Var.b == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        synchronized (qk0Var.a) {
                            z0eVar = qk0Var.i;
                        }
                        qk0 qk0Var2 = n5eVar.d;
                        if (z0eVar == null) {
                            qk0Var2.k(0);
                            bl0 bl0Var3 = hce.h;
                            qk0Var2.j(107, bl0Var3);
                            n5eVar.c(bl0Var3);
                        } else {
                            String packageName = qk0Var2.g.getPackageName();
                            int i3 = 25;
                            int i4 = 3;
                            int i5 = 25;
                            while (true) {
                                if (i5 >= 3) {
                                    try {
                                        o0e o0eVar = (o0e) z0eVar;
                                        Parcel X = o0eVar.X();
                                        X.writeInt(i5);
                                        X.writeString(packageName);
                                        X.writeString("subs");
                                        Parcel Y = o0eVar.Y(X, 1);
                                        int readInt = Y.readInt();
                                        Y.recycle();
                                        if (readInt == 0) {
                                            o9e.g("BillingClient", "highestLevelSupportedForSubs: " + i5);
                                            i4 = readInt;
                                        } else {
                                            i5--;
                                            i4 = readInt;
                                        }
                                    } catch (Exception e) {
                                        o9e.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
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
                                        if (j19.c(i, 42)) {
                                            str = pbe.a(e);
                                        } else {
                                            str = null;
                                        }
                                        n5eVar.d.k(0);
                                        if (z14) {
                                            bl0Var = hce.h;
                                        } else {
                                            bl0Var = hce.f;
                                        }
                                        n5eVar.b(bl0Var, i, str, z);
                                        if (z14) {
                                            bl0Var2 = hce.h;
                                        } else {
                                            bl0Var2 = hce.f;
                                        }
                                        n5eVar.c(bl0Var2);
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
                            qk0Var2.k = z2;
                            if (i5 < 3) {
                                o9e.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                i2 = 9;
                            } else {
                                i2 = 1;
                            }
                            while (true) {
                                if (i3 >= 3) {
                                    o0e o0eVar2 = (o0e) z0eVar;
                                    Parcel X2 = o0eVar2.X();
                                    X2.writeInt(i3);
                                    X2.writeString(packageName);
                                    X2.writeString("inapp");
                                    Parcel Y2 = o0eVar2.Y(X2, 1);
                                    int readInt2 = Y2.readInt();
                                    Y2.recycle();
                                    if (readInt2 == 0) {
                                        qk0Var2.l = i3;
                                        o9e.g("BillingClient", "mHighestLevelSupportedForInApp: " + i3);
                                        i4 = readInt2;
                                    } else {
                                        i3--;
                                        i4 = readInt2;
                                    }
                                }
                            }
                            int i6 = qk0Var2.l;
                            qk0Var2.l = i6;
                            if (i6 >= 26) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            qk0Var2.w = z3;
                            if (i6 >= 24) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            qk0Var2.v = z4;
                            if (i6 >= 21) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            qk0Var2.u = z5;
                            if (i6 >= 20) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            qk0Var2.t = z6;
                            if (i6 >= 19) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            qk0Var2.s = z7;
                            if (i6 >= 17) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            qk0Var2.r = z8;
                            if (i6 >= 16) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            qk0Var2.q = z9;
                            if (i6 >= 15) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            qk0Var2.p = z10;
                            if (i6 >= 14) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            qk0Var2.o = z11;
                            if (i6 >= 9) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            qk0Var2.n = z12;
                            if (i6 < 6) {
                                z13 = false;
                            }
                            qk0Var2.m = z13;
                            if (i6 < 3) {
                                o9e.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                i2 = 36;
                            }
                            qk0.p(qk0Var2, i4);
                            if (i4 != 0) {
                                bl0 bl0Var4 = hce.a;
                                n5eVar.b(bl0Var4, i2, null, z);
                                n5eVar.c(bl0Var4);
                            } else {
                                try {
                                    Long a = n5eVar.a(z);
                                    if (z) {
                                        baf s = taf.s();
                                        s.b();
                                        taf.r((taf) s.b, 6);
                                        jjf r = rjf.r();
                                        r.c(false);
                                        r.d();
                                        if (a != null) {
                                            long longValue = a.longValue();
                                            r.b();
                                            rjf.p((rjf) r.b, longValue);
                                        }
                                        qk0 qk0Var3 = n5eVar.d;
                                        s.b();
                                        taf.q((taf) s.b, (rjf) r.a());
                                        qk0Var3.i((taf) s.a());
                                    } else {
                                        cif p = nif.p();
                                        abf s2 = tbf.s();
                                        s2.b();
                                        tbf.r((tbf) s2.b, 0);
                                        p.b();
                                        nif.n((nif) p.b, (tbf) s2.a());
                                        if (a != null) {
                                            long longValue2 = a.longValue();
                                            p.b();
                                            nif.o((nif) p.b, longValue2);
                                        }
                                        n5eVar.d.h.O((nif) p.a());
                                    }
                                } catch (Throwable th2) {
                                    o9e.i("BillingClient", "Unable to log.", th2);
                                }
                                n5eVar.c(hce.g);
                            }
                        }
                    }
                }
                return null;
            case 4:
                return ((Context) this.b).getSharedPreferences("google_sdk_flags", 0);
            case 5:
                return ag6.c.a(((gqf) this.b).g);
            case 6:
                return ag6.c.a(((ttf) this.b).g);
            case 7:
                return ag6.c.a(((nwf) this.b).g);
            case 8:
                return ag6.c.a(((t5g) this.b).a);
            default:
                return ag6.c.a(((e7g) this.b).g);
        }
    }
}
