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
public abstract class fh0 {
    public static final bb4[] D = new bb4[0];
    public boolean A;
    public volatile fye B;
    public final AtomicInteger C;
    public int a;
    public long b;
    public long c;
    public int d;
    public long e;
    public volatile String f;
    public dy g;
    public final Context h;
    public final Looper i;
    public final skf j;
    public final bnd k;
    public final Object l;
    public final Object m;
    public qgd n;
    public dh0 o;
    public IInterface p;
    public final ArrayList q;
    public w4e r;
    public byte s;
    public final gw8 t;
    public final v59 u;
    public final short v;
    public final String w;
    public volatile String x;
    public volatile fz y;
    public ru2 z;

    public fh0(Context context, Looper looper, skf skfVar, int i, gw8 gw8Var, v59 v59Var, String str) {
        Object obj = s35.d;
        this.f = null;
        this.l = new Object();
        this.m = new Object();
        this.q = new ArrayList();
        this.s = (byte) 1;
        this.z = null;
        this.A = false;
        this.B = null;
        this.C = new AtomicInteger(0);
        v2f.i(context, "Context must not be null");
        this.h = context;
        v2f.i(looper, "Looper must not be null");
        this.i = looper;
        v2f.i(skfVar, "Supervisor must not be null");
        this.j = skfVar;
        this.k = new bnd(this, looper);
        this.v = i;
        this.t = gw8Var;
        this.u = v59Var;
        this.w = str;
    }

    public final void A(int i, IInterface iInterface) {
        boolean z;
        boolean z2;
        dy dyVar;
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
        v2f.b(z3);
        synchronized (this.l) {
            this.s = i;
            this.p = iInterface;
            Bundle bundle = null;
            if (i != 1) {
                if (i != 2 && i != 3) {
                    if (i == 4) {
                        v2f.h(iInterface);
                        IInterface iInterface2 = iInterface;
                        this.c = System.currentTimeMillis();
                    }
                } else {
                    w4e w4eVar = this.r;
                    if (w4eVar != null && (dyVar = this.g) != null) {
                        String str = (String) dyVar.c;
                        String str2 = (String) dyVar.d;
                        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 70 + String.valueOf(str2).length());
                        sb.append("Calling connect() while still connected, missing disconnect() for ");
                        sb.append(str);
                        sb.append(" on ");
                        sb.append(str2);
                        Log.e("GmsClient", sb.toString());
                        skf skfVar = this.j;
                        String str3 = (String) this.g.c;
                        v2f.h(str3);
                        String str4 = (String) this.g.d;
                        if (this.w == null) {
                            this.h.getClass();
                        }
                        skfVar.c(str3, str4, w4eVar, this.g.b);
                        this.C.incrementAndGet();
                    }
                    w4e w4eVar2 = new w4e(this, this.C.get());
                    this.r = w4eVar2;
                    String o = o();
                    String n = n();
                    boolean p = p();
                    this.g = new dy(o, n, p);
                    if (p && i() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf((String) this.g.c)));
                    }
                    skf skfVar2 = this.j;
                    String str5 = (String) this.g.c;
                    v2f.h(str5);
                    String str6 = (String) this.g.d;
                    String str7 = this.w;
                    if (str7 == null) {
                        str7 = this.h.getClass().getName();
                    }
                    ru2 b = skfVar2.b(new gef(str5, str6, this.g.b), w4eVar2, str7);
                    if (!b.c()) {
                        dy dyVar2 = this.g;
                        String str8 = (String) dyVar2.c;
                        String str9 = (String) dyVar2.d;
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
                        ohe oheVar = new ohe(this, i2, bundle);
                        bnd bndVar = this.k;
                        bndVar.sendMessage(bndVar.obtainMessage(7, i3, -1, oheVar));
                    }
                }
            } else {
                w4e w4eVar3 = this.r;
                if (w4eVar3 != null) {
                    skf skfVar3 = this.j;
                    String str10 = (String) this.g.c;
                    v2f.h(str10);
                    String str11 = (String) this.g.d;
                    if (this.w == null) {
                        this.h.getClass();
                    }
                    skfVar3.c(str10, str11, w4eVar3, this.g.b);
                    this.r = null;
                }
            }
        }
    }

    public void a(dh0 dh0Var) {
        v2f.i(dh0Var, "Connection progress callbacks cannot be null.");
        this.o = dh0Var;
        A(2, null);
    }

    public IInterface b(IBinder iBinder) {
        iBinder.getClass();
        int i = gn5.b;
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
        if (queryLocalInterface instanceof hn5) {
            return (hn5) queryLocalInterface;
        }
        return new fn5(iBinder);
    }

    public void c() {
        this.C.incrementAndGet();
        ArrayList arrayList = this.q;
        synchronized (arrayList) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((xfd) arrayList.get(i)).d();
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
        qgd qgdVar;
        long j;
        synchronized (this.l) {
            b = this.s;
            iInterface = this.p;
        }
        synchronized (this.m) {
            qgdVar = this.n;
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
        if (qgdVar == null) {
            printWriter.println("null");
        } else {
            printWriter.append("IGmsServiceBroker@").println(Integer.toHexString(System.identityHashCode(qgdVar.a)));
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
            printWriter.append((CharSequence) str).append("lastFailedStatus=").append((CharSequence) i4e.a(this.d));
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

    public bb4[] f() {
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

    public void j(rm5 rm5Var, Set set) {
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
        int i = t35.a;
        Scope[] scopeArr = py4.F;
        Bundle bundle = new Bundle();
        bb4[] bb4VarArr = py4.G;
        py4 py4Var = new py4(6, s, i, null, null, scopeArr, bundle, null, bb4VarArr, bb4VarArr, true, 0, false, str);
        py4Var.d = this.h.getPackageName();
        py4Var.h = h;
        if (set != null) {
            py4Var.f = (Scope[]) set.toArray(new Scope[0]);
        }
        if (w()) {
            py4Var.n = new Account("<<default account>>", "com.google");
            if (rm5Var != null) {
                py4Var.e = rm5Var.asBinder();
            }
        } else if (this instanceof fhd) {
            py4Var.n = null;
        }
        py4Var.r = D;
        py4Var.s = f();
        if (x()) {
            py4Var.y = true;
        }
        try {
            synchronized (this.m) {
                qgd qgdVar = this.n;
                if (qgdVar != null) {
                    qgdVar.a(new yyd(this, this.C.get()), py4Var);
                } else {
                    Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                }
            }
        } catch (DeadObjectException e) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i2 = this.C.get();
            bnd bndVar = this.k;
            bndVar.sendMessage(bndVar.obtainMessage(6, i2, 3));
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
                    v2f.i(iInterface2, "Client is connected but service is null");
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

    public void s(ru2 ru2Var) {
        this.d = ru2Var.b;
        this.e = System.currentTimeMillis();
    }

    public void t(int i) {
        this.a = i;
        this.b = System.currentTimeMillis();
    }

    public void u(int i, IBinder iBinder, Bundle bundle, int i2) {
        dae daeVar = new dae(this, i, iBinder, bundle);
        bnd bndVar = this.k;
        bndVar.sendMessage(bndVar.obtainMessage(1, i2, -1, daeVar));
    }

    public boolean v() {
        return true;
    }

    public boolean w() {
        return false;
    }

    public boolean x() {
        return this instanceof mj9;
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
        bnd bndVar = this.k;
        bndVar.sendMessage(bndVar.obtainMessage(i, this.C.get(), 16));
    }
}
