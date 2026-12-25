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
public final class au7 implements Callable {
    public final byte a;
    public final Object b;

    public au7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object call() {
        boolean z;
        qzd qzdVar;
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
                        b2b b2bVar = ((h2b) ouVar.next()).c;
                        ?? obj = new Object();
                        obj.a = b2bVar.a;
                        obj.b = b2bVar.b;
                        Intent[] intentArr = b2bVar.c;
                        obj.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                        obj.d = b2bVar.d;
                        obj.e = b2bVar.e;
                        obj.f = b2bVar.f;
                        obj.g = b2bVar.g;
                        obj.h = b2bVar.h;
                        obj.k = b2bVar.k;
                        obj.l = b2bVar.l;
                        obj.m = b2bVar.m;
                        wm8[] wm8VarArr = b2bVar.i;
                        if (wm8VarArr != null) {
                            obj.i = (wm8[]) Arrays.copyOf(wm8VarArr, wm8VarArr.length);
                        }
                        if (b2bVar.j != null) {
                            obj.j = new HashSet(b2bVar.j);
                        }
                        PersistableBundle persistableBundle = b2bVar.n;
                        if (persistableBundle != null) {
                            obj.n = persistableBundle;
                        }
                        if (!TextUtils.isEmpty(obj.e)) {
                            Intent[] intentArr2 = obj.c;
                            if (intentArr2 != null && intentArr2.length != 0) {
                                arrayList.add(obj);
                            }
                        } else {
                            to6.k("Shortcut must have a non-empty label");
                            return null;
                        }
                    } else {
                        return arrayList;
                    }
                }
                to6.k("Shortcut must have an intent");
                return null;
            case 2:
                return BitmapFactory.decodeFile(((h2b) this.b).b);
            case 3:
                e4e e4eVar = (e4e) this.b;
                qk0 qk0Var = e4eVar.d;
                synchronized (qk0Var.a) {
                    if (qk0Var.b != 3) {
                        if (qk0Var.b == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        synchronized (qk0Var.a) {
                            qzdVar = qk0Var.i;
                        }
                        qk0 qk0Var2 = e4eVar.d;
                        if (qzdVar == null) {
                            qk0Var2.k(0);
                            bl0 bl0Var3 = zae.h;
                            qk0Var2.j(107, bl0Var3);
                            e4eVar.c(bl0Var3);
                        } else {
                            String packageName = qk0Var2.g.getPackageName();
                            int i3 = 25;
                            int i4 = 3;
                            int i5 = 25;
                            while (true) {
                                if (i5 >= 3) {
                                    try {
                                        fzd fzdVar = (fzd) qzdVar;
                                        Parcel X = fzdVar.X();
                                        X.writeInt(i5);
                                        X.writeString(packageName);
                                        X.writeString("subs");
                                        Parcel Y = fzdVar.Y(X, 1);
                                        int readInt = Y.readInt();
                                        Y.recycle();
                                        if (readInt == 0) {
                                            f8e.g("BillingClient", "highestLevelSupportedForSubs: " + i5);
                                            i4 = readInt;
                                        } else {
                                            i5--;
                                            i4 = readInt;
                                        }
                                    } catch (Exception e) {
                                        f8e.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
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
                                        if (k09.c(i, 42)) {
                                            str = hae.a(e);
                                        } else {
                                            str = null;
                                        }
                                        e4eVar.d.k(0);
                                        if (z14) {
                                            bl0Var = zae.h;
                                        } else {
                                            bl0Var = zae.f;
                                        }
                                        e4eVar.b(bl0Var, i, str, z);
                                        if (z14) {
                                            bl0Var2 = zae.h;
                                        } else {
                                            bl0Var2 = zae.f;
                                        }
                                        e4eVar.c(bl0Var2);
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
                                f8e.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                i2 = 9;
                            } else {
                                i2 = 1;
                            }
                            while (true) {
                                if (i3 >= 3) {
                                    fzd fzdVar2 = (fzd) qzdVar;
                                    Parcel X2 = fzdVar2.X();
                                    X2.writeInt(i3);
                                    X2.writeString(packageName);
                                    X2.writeString("inapp");
                                    Parcel Y2 = fzdVar2.Y(X2, 1);
                                    int readInt2 = Y2.readInt();
                                    Y2.recycle();
                                    if (readInt2 == 0) {
                                        qk0Var2.l = i3;
                                        f8e.g("BillingClient", "mHighestLevelSupportedForInApp: " + i3);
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
                                f8e.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                i2 = 36;
                            }
                            qk0.p(qk0Var2, i4);
                            if (i4 != 0) {
                                bl0 bl0Var4 = zae.a;
                                e4eVar.b(bl0Var4, i2, null, z);
                                e4eVar.c(bl0Var4);
                            } else {
                                try {
                                    Long a = e4eVar.a(z);
                                    if (z) {
                                        s8f s = k9f.s();
                                        s.b();
                                        k9f.r((k9f) s.b, 6);
                                        aif r = iif.r();
                                        r.c(false);
                                        r.d();
                                        if (a != null) {
                                            long longValue = a.longValue();
                                            r.b();
                                            iif.p((iif) r.b, longValue);
                                        }
                                        qk0 qk0Var3 = e4eVar.d;
                                        s.b();
                                        k9f.q((k9f) s.b, (iif) r.a());
                                        qk0Var3.i((k9f) s.a());
                                    } else {
                                        tgf p = ehf.p();
                                        r9f s2 = kaf.s();
                                        s2.b();
                                        kaf.r((kaf) s2.b, 0);
                                        p.b();
                                        ehf.n((ehf) p.b, (kaf) s2.a());
                                        if (a != null) {
                                            long longValue2 = a.longValue();
                                            p.b();
                                            ehf.o((ehf) p.b, longValue2);
                                        }
                                        e4eVar.d.h.O((ehf) p.a());
                                    }
                                } catch (Throwable th2) {
                                    f8e.i("BillingClient", "Unable to log.", th2);
                                }
                                e4eVar.c(zae.g);
                            }
                        }
                    }
                }
                return null;
            case 4:
                return ((Context) this.b).getSharedPreferences("google_sdk_flags", 0);
            case 5:
                return xf6.c.a(((xof) this.b).g);
            case 6:
                return xf6.c.a(((ksf) this.b).g);
            case 7:
                return xf6.c.a(((evf) this.b).g);
            case 8:
                return xf6.c.a(((k4g) this.b).a);
            default:
                return xf6.c.a(((v5g) this.b).g);
        }
    }
}
