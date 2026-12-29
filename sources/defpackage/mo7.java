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
public final class mo7 implements Callable {
    public final byte a;
    public final Object b;

    public mo7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object call() {
        boolean z;
        heg hegVar;
        int i;
        String str;
        fk0 fk0Var;
        fk0 fk0Var2;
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
                zy zyVar = (zy) this.b;
                zyVar.d.set(true);
                try {
                    Process.setThreadPriority(10);
                    zyVar.a();
                    Binder.flushPendingCommands();
                    return null;
                } catch (Throwable th) {
                    try {
                        zyVar.c.set(true);
                        throw th;
                    } finally {
                        zyVar.b(null);
                    }
                }
            case 1:
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ut) ((ShortcutInfoCompatSaverImpl) this.b).b.values()).iterator();
                while (true) {
                    yt ytVar = (yt) it;
                    if (ytVar.hasNext()) {
                        ota otaVar = ((uta) ytVar.next()).c;
                        ?? obj = new Object();
                        obj.a = otaVar.a;
                        obj.b = otaVar.b;
                        Intent[] intentArr = otaVar.c;
                        obj.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                        obj.d = otaVar.d;
                        obj.e = otaVar.e;
                        obj.f = otaVar.f;
                        obj.g = otaVar.g;
                        obj.h = otaVar.h;
                        obj.k = otaVar.k;
                        obj.l = otaVar.l;
                        obj.m = otaVar.m;
                        gh8[] gh8VarArr = otaVar.i;
                        if (gh8VarArr != null) {
                            obj.i = (gh8[]) Arrays.copyOf(gh8VarArr, gh8VarArr.length);
                        }
                        if (otaVar.j != null) {
                            obj.j = new HashSet(otaVar.j);
                        }
                        PersistableBundle persistableBundle = otaVar.n;
                        if (persistableBundle != null) {
                            obj.n = persistableBundle;
                        }
                        if (!TextUtils.isEmpty(obj.e)) {
                            Intent[] intentArr2 = obj.c;
                            if (intentArr2 != null && intentArr2.length != 0) {
                                arrayList.add(obj);
                            }
                        } else {
                            ej6.j("Shortcut must have a non-empty label");
                            return null;
                        }
                    } else {
                        return arrayList;
                    }
                }
                ej6.j("Shortcut must have an intent");
                return null;
            case 2:
                return BitmapFactory.decodeFile(((uta) this.b).b);
            case 3:
                uig uigVar = (uig) this.b;
                uj0 uj0Var = uigVar.d;
                synchronized (uj0Var.a) {
                    if (uj0Var.b != 3) {
                        if (uj0Var.b == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        synchronized (uj0Var.a) {
                            hegVar = uj0Var.i;
                        }
                        uj0 uj0Var2 = uigVar.d;
                        if (hegVar == null) {
                            uj0Var2.k(0);
                            fk0 fk0Var3 = qpg.h;
                            uj0Var2.j(107, fk0Var3);
                            uigVar.c(fk0Var3);
                        } else {
                            String packageName = uj0Var2.g.getPackageName();
                            int i3 = 25;
                            int i4 = 3;
                            int i5 = 25;
                            while (true) {
                                if (i5 >= 3) {
                                    try {
                                        wdg wdgVar = (wdg) hegVar;
                                        Parcel X = wdgVar.X();
                                        X.writeInt(i5);
                                        X.writeString(packageName);
                                        X.writeString("subs");
                                        Parcel Y = wdgVar.Y(X, 1);
                                        int readInt = Y.readInt();
                                        Y.recycle();
                                        if (readInt == 0) {
                                            xmg.g("BillingClient", "highestLevelSupportedForSubs: " + i5);
                                            i4 = readInt;
                                        } else {
                                            i5--;
                                            i4 = readInt;
                                        }
                                    } catch (Exception e) {
                                        xmg.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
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
                                        if (nu8.c(i, 42)) {
                                            str = yog.a(e);
                                        } else {
                                            str = null;
                                        }
                                        uigVar.d.k(0);
                                        if (z14) {
                                            fk0Var = qpg.h;
                                        } else {
                                            fk0Var = qpg.f;
                                        }
                                        uigVar.b(fk0Var, i, str, z);
                                        if (z14) {
                                            fk0Var2 = qpg.h;
                                        } else {
                                            fk0Var2 = qpg.f;
                                        }
                                        uigVar.c(fk0Var2);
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
                            uj0Var2.k = z2;
                            if (i5 < 3) {
                                xmg.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                i2 = 9;
                            } else {
                                i2 = 1;
                            }
                            while (true) {
                                if (i3 >= 3) {
                                    wdg wdgVar2 = (wdg) hegVar;
                                    Parcel X2 = wdgVar2.X();
                                    X2.writeInt(i3);
                                    X2.writeString(packageName);
                                    X2.writeString("inapp");
                                    Parcel Y2 = wdgVar2.Y(X2, 1);
                                    int readInt2 = Y2.readInt();
                                    Y2.recycle();
                                    if (readInt2 == 0) {
                                        uj0Var2.l = i3;
                                        xmg.g("BillingClient", "mHighestLevelSupportedForInApp: " + i3);
                                        i4 = readInt2;
                                    } else {
                                        i3--;
                                        i4 = readInt2;
                                    }
                                }
                            }
                            int i6 = uj0Var2.l;
                            uj0Var2.l = i6;
                            if (i6 >= 26) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            uj0Var2.w = z3;
                            if (i6 >= 24) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            uj0Var2.v = z4;
                            if (i6 >= 21) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            uj0Var2.u = z5;
                            if (i6 >= 20) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            uj0Var2.t = z6;
                            if (i6 >= 19) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            uj0Var2.s = z7;
                            if (i6 >= 17) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            uj0Var2.r = z8;
                            if (i6 >= 16) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            uj0Var2.q = z9;
                            if (i6 >= 15) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            uj0Var2.p = z10;
                            if (i6 >= 14) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            uj0Var2.o = z11;
                            if (i6 >= 9) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            uj0Var2.n = z12;
                            if (i6 < 6) {
                                z13 = false;
                            }
                            uj0Var2.m = z13;
                            if (i6 < 3) {
                                xmg.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                i2 = 36;
                            }
                            uj0.p(uj0Var2, i4);
                            if (i4 != 0) {
                                fk0 fk0Var4 = qpg.a;
                                uigVar.b(fk0Var4, i2, null, z);
                                uigVar.c(fk0Var4);
                            } else {
                                try {
                                    Long a = uigVar.a(z);
                                    if (z) {
                                        inh s = aoh.s();
                                        s.b();
                                        aoh.r((aoh) s.b, 6);
                                        qwh r = ywh.r();
                                        r.c(false);
                                        r.d();
                                        if (a != null) {
                                            long longValue = a.longValue();
                                            r.b();
                                            ywh.p((ywh) r.b, longValue);
                                        }
                                        uj0 uj0Var3 = uigVar.d;
                                        s.b();
                                        aoh.q((aoh) s.b, (ywh) r.a());
                                        uj0Var3.i((aoh) s.a());
                                    } else {
                                        jvh p = uvh.p();
                                        hoh s2 = aph.s();
                                        s2.b();
                                        aph.r((aph) s2.b, 0);
                                        p.b();
                                        uvh.n((uvh) p.b, (aph) s2.a());
                                        if (a != null) {
                                            long longValue2 = a.longValue();
                                            p.b();
                                            uvh.o((uvh) p.b, longValue2);
                                        }
                                        uigVar.d.h.r1((uvh) p.a());
                                    }
                                } catch (Throwable th2) {
                                    xmg.i("BillingClient", "Unable to log.", th2);
                                }
                                uigVar.c(qpg.g);
                            }
                        }
                    }
                }
                return null;
            case 4:
                return ((Context) this.b).getSharedPreferences("google_sdk_flags", 0);
            case 5:
                return u96.c.a(((n3i) this.b).g);
            case 6:
                return u96.c.a(((a7i) this.b).g);
            case 7:
                return u96.c.a(((v9i) this.b).g);
            case 8:
                return u96.c.a(((bji) this.b).a);
            default:
                return u96.c.a(((mki) this.b).g);
        }
    }
}
