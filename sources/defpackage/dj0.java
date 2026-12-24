package defpackage;

import android.accounts.Account;
import android.content.AttributionSource;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class dj0 {
    public static final pg4[] D = new pg4[0];
    public boolean A;
    public volatile lff B;
    public final AtomicInteger C;
    public int a;
    public long b;
    public long c;
    public int d;
    public long e;
    public volatile String f;
    public tz g;
    public final Context h;
    public final Looper i;
    public final w1g j;
    public final i4e k;
    public final Object l;
    public final Object m;
    public dyd n;
    public bj0 o;
    public IInterface p;
    public final ArrayList q;
    public eme r;
    public byte s;
    public final vld t;
    public final eg9 u;
    public final short v;
    public final String w;
    public volatile String x;
    public volatile x00 y;
    public vx2 z;

    public dj0(Context context, Looper looper, w1g w1gVar, int i, vld vldVar, eg9 eg9Var, String str) {
        Object obj = cc5.d;
        this.f = null;
        this.l = new Object();
        this.m = new Object();
        this.q = new ArrayList();
        this.s = (byte) 1;
        this.z = null;
        this.A = false;
        this.B = null;
        this.C = new AtomicInteger(0);
        zkf.i(context, "Context must not be null");
        this.h = context;
        zkf.i(looper, "Looper must not be null");
        this.i = looper;
        zkf.i(w1gVar, "Supervisor must not be null");
        this.j = w1gVar;
        this.k = new i4e(this, looper);
        this.v = i;
        this.t = vldVar;
        this.u = eg9Var;
        this.w = str;
    }

    public final void A(int i, IInterface iInterface) {
        boolean z;
        boolean z2;
        tz tzVar;
        boolean z3 = false;
        if (i != 4) {
            z = false;
        } else {
            z = true;
        }
        if (iInterface == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z == z2) {
            z3 = true;
        }
        zkf.b(z3);
        synchronized (this.l) {
            this.s = i;
            this.p = iInterface;
            Bundle bundle = null;
            if (i != 1) {
                if (i != 2 && i != 3) {
                    if (i == 4) {
                        zkf.h(iInterface);
                        IInterface iInterface2 = iInterface;
                        this.c = System.currentTimeMillis();
                    }
                } else {
                    eme emeVar = this.r;
                    if (emeVar != null && (tzVar = this.g) != null) {
                        String str = (String) tzVar.c;
                        String str2 = (String) tzVar.d;
                        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 70 + String.valueOf(str2).length());
                        sb.append("Calling connect() while still connected, missing disconnect() for ");
                        sb.append(str);
                        sb.append(" on ");
                        sb.append(str2);
                        Log.e("GmsClient", sb.toString());
                        w1g w1gVar = this.j;
                        String str3 = (String) this.g.c;
                        zkf.h(str3);
                        String str4 = (String) this.g.d;
                        if (this.w == null) {
                            this.h.getClass();
                        }
                        w1gVar.c(str3, str4, emeVar, this.g.b);
                        this.C.incrementAndGet();
                    }
                    eme emeVar2 = new eme(this, this.C.get());
                    this.r = emeVar2;
                    String o = o();
                    String n = n();
                    boolean p = p();
                    this.g = new tz(o, n, p, (byte) 15);
                    if (p && i() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf((String) this.g.c)));
                    }
                    w1g w1gVar2 = this.j;
                    String str5 = (String) this.g.c;
                    zkf.h(str5);
                    String str6 = (String) this.g.d;
                    String str7 = this.w;
                    if (str7 == null) {
                        str7 = this.h.getClass().getName();
                    }
                    vx2 b = w1gVar2.b(new kvf(str5, str6, this.g.b), emeVar2, str7);
                    if (!b.d()) {
                        tz tzVar2 = this.g;
                        String str8 = (String) tzVar2.c;
                        String str9 = (String) tzVar2.d;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str8).length() + 34 + String.valueOf(str9).length());
                        sb2.append("unable to connect to service: ");
                        sb2.append(str8);
                        sb2.append(" on ");
                        sb2.append(str9);
                        Log.w("GmsClient", sb2.toString());
                        int i2 = b.b;
                        if (i2 == -1) {
                            i2 = 16;
                        }
                        if (b.c != null) {
                            bundle = new Bundle();
                            bundle.putParcelable("pendingIntent", b.c);
                        }
                        int i3 = this.C.get();
                        uye uyeVar = new uye(this, i2, bundle);
                        i4e i4eVar = this.k;
                        i4eVar.sendMessage(i4eVar.obtainMessage(7, i3, -1, uyeVar));
                    }
                }
            } else {
                eme emeVar3 = this.r;
                if (emeVar3 != null) {
                    w1g w1gVar3 = this.j;
                    String str10 = (String) this.g.c;
                    zkf.h(str10);
                    String str11 = (String) this.g.d;
                    if (this.w == null) {
                        this.h.getClass();
                    }
                    w1gVar3.c(str10, str11, emeVar3, this.g.b);
                    this.r = null;
                }
            }
        }
    }

    public void a(bj0 bj0Var) {
        zkf.i(bj0Var, "Connection progress callbacks cannot be null.");
        this.o = bj0Var;
        A(2, null);
    }

    public IInterface b(IBinder iBinder) {
        iBinder.getClass();
        int i = wv5.b;
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
        if (queryLocalInterface instanceof xv5) {
            return (xv5) queryLocalInterface;
        }
        return new vv5(iBinder);
    }

    public void c() {
        this.C.incrementAndGet();
        ArrayList arrayList = this.q;
        synchronized (arrayList) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((lxd) arrayList.get(i)).d();
            }
            arrayList.clear();
        }
        synchronized (this.m) {
            this.n = null;
        }
        A(1, null);
    }

    public final void d(String str) {
        this.f = str;
        c();
    }

    public void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        byte b;
        IInterface iInterface;
        dyd dydVar;
        long j;
        synchronized (this.l) {
            b = this.s;
            iInterface = this.p;
        }
        synchronized (this.m) {
            dydVar = this.n;
        }
        printWriter.append((CharSequence) str).append("mConnectState=");
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    if (b != 4) {
                        if (b != 5) {
                            printWriter.print("UNKNOWN");
                        } else {
                            printWriter.print("DISCONNECTING");
                        }
                    } else {
                        printWriter.print("CONNECTED");
                    }
                } else {
                    printWriter.print("LOCAL_CONNECTING");
                }
            } else {
                printWriter.print("REMOTE_CONNECTING");
            }
        } else {
            printWriter.print("DISCONNECTED");
        }
        printWriter.append(" mService=");
        if (iInterface == null) {
            printWriter.append("null");
        } else {
            printWriter.append((CharSequence) l()).append("@").append((CharSequence) Integer.toHexString(System.identityHashCode(iInterface.asBinder())));
        }
        printWriter.append(" mServiceBroker=");
        if (dydVar == null) {
            printWriter.println("null");
        } else {
            printWriter.append("IGmsServiceBroker@").println(Integer.toHexString(System.identityHashCode(dydVar.a)));
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
        if (this.c > 0) {
            PrintWriter append = printWriter.append((CharSequence) str).append("lastConnectedTime=");
            long j2 = this.c;
            String format = simpleDateFormat.format(new Date(j2));
            j = 0;
            StringBuilder sb = new StringBuilder(String.valueOf(j2).length() + 1 + String.valueOf(format).length());
            sb.append(j2);
            sb.append(" ");
            sb.append(format);
            append.println(sb.toString());
        } else {
            j = 0;
        }
        if (this.b > j) {
            printWriter.append((CharSequence) str).append("lastSuspendedCause=");
            int i = this.a;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        printWriter.append((CharSequence) String.valueOf(i));
                    } else {
                        printWriter.append("CAUSE_DEAD_OBJECT_EXCEPTION");
                    }
                } else {
                    printWriter.append("CAUSE_NETWORK_LOST");
                }
            } else {
                printWriter.append("CAUSE_SERVICE_DISCONNECTED");
            }
            PrintWriter append2 = printWriter.append(" lastSuspendedTime=");
            long j3 = this.b;
            String format2 = simpleDateFormat.format(new Date(j3));
            StringBuilder sb2 = new StringBuilder(String.valueOf(j3).length() + 1 + String.valueOf(format2).length());
            sb2.append(j3);
            sb2.append(" ");
            sb2.append(format2);
            append2.println(sb2.toString());
        }
        if (this.e > j) {
            printWriter.append((CharSequence) str).append("lastFailedStatus=").append((CharSequence) gse.a(this.d));
            PrintWriter append3 = printWriter.append(" lastFailedTime=");
            long j4 = this.e;
            String format3 = simpleDateFormat.format(new Date(j4));
            StringBuilder sb3 = new StringBuilder(String.valueOf(j4).length() + 1 + String.valueOf(format3).length());
            sb3.append(j4);
            sb3.append(" ");
            sb3.append(format3);
            append3.println(sb3.toString());
        }
    }

    public pg4[] f() {
        return D;
    }

    public Bundle g() {
        return null;
    }

    public Bundle h() {
        return new Bundle();
    }

    public int i() {
        return 17895000;
    }

    public void j(hv5 hv5Var, Set set) {
        String attributionTag;
        Bundle h = h();
        if (Build.VERSION.SDK_INT < 31) {
            attributionTag = this.x;
        } else if (this.y == null) {
            attributionTag = this.x;
        } else {
            AttributionSource attributionSource = this.y.a;
            if (attributionSource == null) {
                attributionTag = this.x;
            } else if (attributionSource.getAttributionTag() == null) {
                attributionTag = this.x;
            } else {
                attributionTag = attributionSource.getAttributionTag();
            }
        }
        String str = attributionTag;
        short s = this.v;
        int i = dc5.a;
        Scope[] scopeArr = e55.I;
        Bundle bundle = new Bundle();
        pg4[] pg4VarArr = e55.J;
        e55 e55Var = new e55(6, s, i, null, null, scopeArr, bundle, null, pg4VarArr, pg4VarArr, true, 0, false, str);
        e55Var.d = this.h.getPackageName();
        e55Var.h = h;
        if (set != null) {
            e55Var.f = (Scope[]) set.toArray(new Scope[0]);
        }
        if (w()) {
            e55Var.n = new Account("<<default account>>", "com.google");
            if (hv5Var != null) {
                e55Var.e = hv5Var.asBinder();
            }
        } else if (this instanceof syd) {
            e55Var.n = null;
        }
        e55Var.r = D;
        e55Var.s = f();
        if (x()) {
            e55Var.y = true;
        }
        try {
            synchronized (this.m) {
                dyd dydVar = this.n;
                if (dydVar != null) {
                    dydVar.a(new fge(this, this.C.get()), e55Var);
                } else {
                    Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                }
            }
        } catch (DeadObjectException e) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i2 = this.C.get();
            i4e i4eVar = this.k;
            i4eVar.sendMessage(i4eVar.obtainMessage(6, i2, 3));
        } catch (RemoteException e2) {
            e = e2;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            u(8, null, null, this.C.get());
        } catch (SecurityException e3) {
            throw e3;
        } catch (RuntimeException e4) {
            e = e4;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            u(8, null, null, this.C.get());
        }
    }

    public final IInterface k() {
        IInterface iInterface;
        synchronized (this.l) {
            if (this.s != 5) {
                if (q()) {
                    IInterface iInterface2 = this.p;
                    zkf.i(iInterface2, "Client is connected but service is null");
                    iInterface = iInterface2;
                } else {
                    throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
                }
            } else {
                throw new DeadObjectException();
            }
        }
        return iInterface;
    }

    public String l() {
        return "com.google.android.gms.identitycredentials.internal.IIdentityCredentialService";
    }

    public Intent m() {
        throw new UnsupportedOperationException("Not a sign in API");
    }

    public String n() {
        return "com.google.android.gms.identitycredentials.service.START";
    }

    public String o() {
        return "com.google.android.gms";
    }

    public boolean p() {
        if (i() >= 211700000) {
            return true;
        }
        return false;
    }

    public final boolean q() {
        boolean z;
        synchronized (this.l) {
            if (this.s == 4) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    public final boolean r() {
        boolean z;
        synchronized (this.l) {
            byte b = this.s;
            z = true;
            if (b != 2 && b != 3) {
                z = false;
            }
        }
        return z;
    }

    public void s(vx2 vx2Var) {
        this.d = vx2Var.b;
        this.e = System.currentTimeMillis();
    }

    public void t(int i) {
        this.a = i;
        this.b = System.currentTimeMillis();
    }

    public void u(int i, IBinder iBinder, Bundle bundle, int i2) {
        kre kreVar = new kre(this, i, iBinder, bundle);
        i4e i4eVar = this.k;
        i4eVar.sendMessage(i4eVar.obtainMessage(1, i2, -1, kreVar));
    }

    public boolean v() {
        return true;
    }

    public boolean w() {
        return false;
    }

    public boolean x() {
        return this instanceof nv9;
    }

    public final boolean y(int i, int i2, IInterface iInterface) {
        synchronized (this.l) {
            if (this.s != i) {
                return false;
            }
            A(i2, iInterface);
            return true;
        }
    }

    public final void z() {
        byte b;
        int i;
        synchronized (this.l) {
            b = this.s;
        }
        if (b == 3) {
            this.A = true;
            i = 5;
        } else {
            i = 4;
        }
        i4e i4eVar = this.k;
        i4eVar.sendMessage(i4eVar.obtainMessage(i, this.C.get(), 16));
    }
}
