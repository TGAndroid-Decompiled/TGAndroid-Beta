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
public final class ct7 implements Callable {
    public final byte a;
    public final Object b;

    public ct7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object call() {
        boolean z;
        lyd lydVar;
        int i;
        String str;
        bk0 bk0Var;
        bk0 bk0Var2;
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
                qy qyVar = (qy) this.b;
                qyVar.d.set(true);
                try {
                    Process.setThreadPriority(10);
                    qyVar.a();
                    Binder.flushPendingCommands();
                    return null;
                } catch (Throwable th) {
                    try {
                        qyVar.c.set(true);
                        throw th;
                    } finally {
                        qyVar.b(null);
                    }
                }
            case 1:
                ArrayList arrayList = new ArrayList();
                Iterator it = ((kt) ((ShortcutInfoCompatSaverImpl) this.b).b.values()).iterator();
                while (true) {
                    ot otVar = (ot) it;
                    if (otVar.hasNext()) {
                        n1b n1bVar = ((t1b) otVar.next()).c;
                        ?? obj = new Object();
                        obj.a = n1bVar.a;
                        obj.b = n1bVar.b;
                        Intent[] intentArr = n1bVar.c;
                        obj.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                        obj.d = n1bVar.d;
                        obj.e = n1bVar.e;
                        obj.f = n1bVar.f;
                        obj.g = n1bVar.g;
                        obj.h = n1bVar.h;
                        obj.k = n1bVar.k;
                        obj.l = n1bVar.l;
                        obj.m = n1bVar.m;
                        km8[] km8VarArr = n1bVar.i;
                        if (km8VarArr != null) {
                            obj.i = (km8[]) Arrays.copyOf(km8VarArr, km8VarArr.length);
                        }
                        if (n1bVar.j != null) {
                            obj.j = new HashSet(n1bVar.j);
                        }
                        PersistableBundle persistableBundle = n1bVar.n;
                        if (persistableBundle != null) {
                            obj.n = persistableBundle;
                        }
                        if (!TextUtils.isEmpty(obj.e)) {
                            Intent[] intentArr2 = obj.c;
                            if (intentArr2 != null && intentArr2.length != 0) {
                                arrayList.add(obj);
                            }
                        } else {
                            nn6.k("Shortcut must have a non-empty label");
                            return null;
                        }
                    } else {
                        return arrayList;
                    }
                }
                nn6.k("Shortcut must have an intent");
                return null;
            case 2:
                return BitmapFactory.decodeFile(((t1b) this.b).b);
            case 3:
                y2e y2eVar = (y2e) this.b;
                qj0 qj0Var = y2eVar.d;
                synchronized (qj0Var.a) {
                    if (qj0Var.b != 3) {
                        if (qj0Var.b == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        synchronized (qj0Var.a) {
                            lydVar = qj0Var.i;
                        }
                        qj0 qj0Var2 = y2eVar.d;
                        if (lydVar == null) {
                            qj0Var2.k(0);
                            bk0 bk0Var3 = s9e.h;
                            qj0Var2.j(107, bk0Var3);
                            y2eVar.c(bk0Var3);
                        } else {
                            String packageName = qj0Var2.g.getPackageName();
                            int i3 = 25;
                            int i4 = 3;
                            int i5 = 25;
                            while (true) {
                                if (i5 >= 3) {
                                    try {
                                        ayd aydVar = (ayd) lydVar;
                                        Parcel X = aydVar.X();
                                        X.writeInt(i5);
                                        X.writeString(packageName);
                                        X.writeString("subs");
                                        Parcel Y = aydVar.Y(X, 1);
                                        int readInt = Y.readInt();
                                        Y.recycle();
                                        if (readInt == 0) {
                                            z6e.g("BillingClient", "highestLevelSupportedForSubs: " + i5);
                                            i4 = readInt;
                                        } else {
                                            i5--;
                                            i4 = readInt;
                                        }
                                    } catch (Exception e) {
                                        z6e.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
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
                                        if (wz8.c(i, 42)) {
                                            str = a9e.a(e);
                                        } else {
                                            str = null;
                                        }
                                        y2eVar.d.k(0);
                                        if (z14) {
                                            bk0Var = s9e.h;
                                        } else {
                                            bk0Var = s9e.f;
                                        }
                                        y2eVar.b(bk0Var, i, str, z);
                                        if (z14) {
                                            bk0Var2 = s9e.h;
                                        } else {
                                            bk0Var2 = s9e.f;
                                        }
                                        y2eVar.c(bk0Var2);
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
                            qj0Var2.k = z2;
                            if (i5 < 3) {
                                z6e.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                i2 = 9;
                            } else {
                                i2 = 1;
                            }
                            while (true) {
                                if (i3 >= 3) {
                                    ayd aydVar2 = (ayd) lydVar;
                                    Parcel X2 = aydVar2.X();
                                    X2.writeInt(i3);
                                    X2.writeString(packageName);
                                    X2.writeString("inapp");
                                    Parcel Y2 = aydVar2.Y(X2, 1);
                                    int readInt2 = Y2.readInt();
                                    Y2.recycle();
                                    if (readInt2 == 0) {
                                        qj0Var2.l = i3;
                                        z6e.g("BillingClient", "mHighestLevelSupportedForInApp: " + i3);
                                        i4 = readInt2;
                                    } else {
                                        i3--;
                                        i4 = readInt2;
                                    }
                                }
                            }
                            int i6 = qj0Var2.l;
                            qj0Var2.l = i6;
                            if (i6 >= 26) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            qj0Var2.w = z3;
                            if (i6 >= 24) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            qj0Var2.v = z4;
                            if (i6 >= 21) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            qj0Var2.u = z5;
                            if (i6 >= 20) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            qj0Var2.t = z6;
                            if (i6 >= 19) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            qj0Var2.s = z7;
                            if (i6 >= 17) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            qj0Var2.r = z8;
                            if (i6 >= 16) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            qj0Var2.q = z9;
                            if (i6 >= 15) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            qj0Var2.p = z10;
                            if (i6 >= 14) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            qj0Var2.o = z11;
                            if (i6 >= 9) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            qj0Var2.n = z12;
                            if (i6 < 6) {
                                z13 = false;
                            }
                            qj0Var2.m = z13;
                            if (i6 < 3) {
                                z6e.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                i2 = 36;
                            }
                            qj0.p(qj0Var2, i4);
                            if (i4 != 0) {
                                bk0 bk0Var4 = s9e.a;
                                y2eVar.b(bk0Var4, i2, null, z);
                                y2eVar.c(bk0Var4);
                            } else {
                                try {
                                    Long a = y2eVar.a(z);
                                    if (z) {
                                        o7f s = g8f.s();
                                        s.b();
                                        g8f.r((g8f) s.b, 6);
                                        wgf r = ehf.r();
                                        r.c(false);
                                        r.d();
                                        if (a != null) {
                                            long longValue = a.longValue();
                                            r.b();
                                            ehf.p((ehf) r.b, longValue);
                                        }
                                        qj0 qj0Var3 = y2eVar.d;
                                        s.b();
                                        g8f.q((g8f) s.b, (ehf) r.a());
                                        qj0Var3.i((g8f) s.a());
                                    } else {
                                        pff p = agf.p();
                                        n8f s2 = g9f.s();
                                        s2.b();
                                        g9f.r((g9f) s2.b, 0);
                                        p.b();
                                        agf.n((agf) p.b, (g9f) s2.a());
                                        if (a != null) {
                                            long longValue2 = a.longValue();
                                            p.b();
                                            agf.o((agf) p.b, longValue2);
                                        }
                                        y2eVar.d.h.V((agf) p.a());
                                    }
                                } catch (Throwable th2) {
                                    z6e.i("BillingClient", "Unable to log.", th2);
                                }
                                y2eVar.c(s9e.g);
                            }
                        }
                    }
                }
                return null;
            case 4:
                return ((Context) this.b).getSharedPreferences("google_sdk_flags", 0);
            case 5:
                return re6.c.a(((tnf) this.b).g);
            case 6:
                return re6.c.a(((grf) this.b).g);
            case 7:
                return re6.c.a(((auf) this.b).g);
            case 8:
                return re6.c.a(((h3g) this.b).a);
            default:
                return re6.c.a(((s4g) this.b).g);
        }
    }
}
