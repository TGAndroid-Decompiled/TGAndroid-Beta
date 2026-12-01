package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
public final class dcd implements a35, b35 {
    public final t25 b;
    public final go c;
    public final pob d;
    public final int i;
    public final rcd j;
    public boolean k;
    public final d35 o;
    public final LinkedList a = new LinkedList();
    public final HashSet e = new HashSet();
    public final HashMap f = new HashMap();
    public final ArrayList l = new ArrayList();
    public zt2 m = null;
    public int n = 0;

    public dcd(d35 d35Var, x25 x25Var) {
        this.o = d35Var;
        Looper looper = d35Var.y.getLooper();
        v07 a = x25Var.a();
        zpa zpaVar = zpa.a;
        ef4 ef4Var = new ef4((qs) a.b, null, (String) a.c, (String) a.d, zpaVar);
        t25 a2 = x25Var.d.a.a(x25Var.a, looper, ef4Var, x25Var.e, this, this);
        sy syVar = x25Var.c;
        if (syVar != null && (a2 instanceof sg0)) {
            a2.y = syVar;
        } else {
            String str = x25Var.b;
            if (str != null && (a2 instanceof sg0)) {
                a2.x = str;
            }
        }
        this.b = a2;
        this.c = x25Var.f;
        this.d = new pob((byte) 6);
        this.i = x25Var.h;
        if (a2.w()) {
            Context context = d35Var.e;
            ud9 ud9Var = d35Var.y;
            v07 a3 = x25Var.a();
            this.j = new rcd(context, ud9Var, new ef4((qs) a3.b, null, (String) a3.c, (String) a3.d, zpaVar));
            return;
        }
        this.j = null;
    }

    public final void a() {
        t25 t25Var = this.b;
        d35 d35Var = this.o;
        w1f.d(d35Var.y);
        this.m = null;
        i(zt2.f);
        if (this.k) {
            ud9 ud9Var = d35Var.y;
            go goVar = this.c;
            ud9Var.removeMessages(11, goVar);
            d35Var.y.removeMessages(9, goVar);
            this.k = false;
        }
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            qcd qcdVar = ((pcd) it.next()).a;
            if (j(qcdVar.b) != null) {
                it.remove();
            } else {
                try {
                    qcdVar.e.a.accept(t25Var, new TaskCompletionSource());
                } catch (DeadObjectException unused) {
                    onConnectionSuspended(3);
                    t25Var.d("DeadObjectException thrown while calling register listener method.");
                } catch (RemoteException e) {
                    e = e;
                    Log.e("GoogleApiManager", "Failed to register listener on re-connection.", e);
                    it.remove();
                } catch (RuntimeException e2) {
                    e = e2;
                    Log.e("GoogleApiManager", "Failed to register listener on re-connection.", e);
                    it.remove();
                }
            }
        }
        d();
        h();
    }

    public final void b(int i) {
        w1f.d(this.o.y);
        this.m = null;
        this.k = true;
        String str = this.b.f;
        pob pobVar = this.d;
        pobVar.getClass();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i == 1) {
            sb.append(" due to service disconnection.");
        } else if (i == 3) {
            sb.append(" due to dead object exception.");
        }
        if (str != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(str);
        }
        pobVar.o(new Status(20, sb.toString(), null, null), true);
        go goVar = this.c;
        d35 d35Var = this.o;
        ud9 ud9Var = d35Var.y;
        ud9Var.sendMessageDelayed(Message.obtain(ud9Var, 9, goVar), 5000L);
        ud9 ud9Var2 = d35Var.y;
        ud9Var2.sendMessageDelayed(Message.obtain(ud9Var2, 11, goVar), 120000L);
        SparseIntArray sparseIntArray = (SparseIntArray) d35Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        for (pcd pcdVar : this.f.values()) {
            pcdVar.getClass();
        }
    }

    public final boolean c(zt2 zt2Var) {
        synchronized (d35.H) {
            this.o.getClass();
        }
        return false;
    }

    public final void d() {
        LinkedList linkedList = this.a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            gdd gddVar = (gdd) arrayList.get(i);
            if (this.b.q()) {
                if (e(gddVar)) {
                    linkedList.remove(gddVar);
                }
            } else {
                return;
            }
        }
    }

    public final boolean e(gdd gddVar) {
        if (!(gddVar instanceof lcd)) {
            pob pobVar = this.d;
            t25 t25Var = this.b;
            gddVar.c(pobVar, t25Var.w());
            try {
                gddVar.d(this);
                return true;
            } catch (DeadObjectException unused) {
                onConnectionSuspended(1);
                t25Var.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        lcd lcdVar = (lcd) gddVar;
        ha4 j = j(lcdVar.f(this));
        if (j == null) {
            pob pobVar2 = this.d;
            t25 t25Var2 = this.b;
            gddVar.c(pobVar2, t25Var2.w());
            try {
                gddVar.d(this);
                return true;
            } catch (DeadObjectException unused2) {
                onConnectionSuspended(1);
                t25Var2.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        String name = this.b.getClass().getName();
        String str = j.a;
        long b = j.b();
        int length = name.length();
        StringBuilder sb = new StringBuilder(length + 53 + String.valueOf(str).length() + 2 + String.valueOf(b).length() + 2);
        sw6.v(sb, name, " could not execute call because it requires feature (", str, ", ");
        sb.append(b);
        sb.append(").");
        Log.w("GoogleApiManager", sb.toString());
        d35 d35Var = this.o;
        if (d35Var.E && lcdVar.g(this)) {
            int h = lcdVar.h(this);
            ecd ecdVar = new ecd(this.c, j);
            ArrayList arrayList = this.l;
            int indexOf = arrayList.indexOf(ecdVar);
            if (indexOf >= 0) {
                ecd ecdVar2 = (ecd) arrayList.get(indexOf);
                d35Var.y.removeMessages(15, ecdVar2);
                d35Var.y.sendMessageDelayed(Message.obtain(d35Var.y, 15, ecdVar2), 5000L);
                return false;
            }
            arrayList.add(ecdVar);
            d35Var.y.sendMessageDelayed(Message.obtain(d35Var.y, 15, ecdVar), 5000L);
            d35Var.y.sendMessageDelayed(Message.obtain(d35Var.y, 16, ecdVar), 120000L);
            zt2 zt2Var = new zt2(1, 2, null, null, Integer.valueOf(h));
            if (!c(zt2Var)) {
                if (d35Var.g(zt2Var, this.i)) {
                    String str2 = j.a;
                    long b2 = j.b();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 55 + String.valueOf(b2).length());
                    yo8.z("Notification displayed for missing feature: ", str2, ", version: ", sb2);
                    sb2.append(b2);
                    Log.w("GoogleApiManager", sb2.toString());
                    return false;
                }
                return false;
            }
            String str3 = j.a;
            long b3 = j.b();
            StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 61 + String.valueOf(b3).length());
            yo8.z("A dialog should be displayed for missing feature: ", str3, ", version: ", sb3);
            sb3.append(b3);
            Log.w("GoogleApiManager", sb3.toString());
            return false;
        }
        lcdVar.b(new hfc(j));
        return true;
    }

    public final void f(Status status, RuntimeException runtimeException, boolean z) {
        boolean z2;
        w1f.d(this.o.y);
        boolean z3 = true;
        if (status != null) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (runtimeException != null) {
            z3 = false;
        }
        if (z2 != z3) {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                gdd gddVar = (gdd) it.next();
                if (!z || gddVar.a == 2) {
                    if (status != null) {
                        gddVar.a(status);
                    } else {
                        gddVar.b(runtimeException);
                    }
                    it.remove();
                }
            }
            return;
        }
        ue6.j("Status XOR exception should be null");
    }

    public final void g(Status status) {
        w1f.d(this.o.y);
        f(status, null, false);
    }

    public final void h() {
        d35 d35Var = this.o;
        ud9 ud9Var = d35Var.y;
        go goVar = this.c;
        ud9Var.removeMessages(12, goVar);
        ud9 ud9Var2 = d35Var.y;
        ud9Var2.sendMessageDelayed(ud9Var2.obtainMessage(12, goVar), d35Var.a);
    }

    public final void i(zt2 zt2Var) {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (r0f.a(zt2Var, zt2.f)) {
                    t25 t25Var = this.b;
                    if (!t25Var.q() || t25Var.g == null) {
                        kk4.j("Failed to connect when checking package");
                        return;
                    }
                }
                throw null;
            }
            kic.d();
            return;
        }
        hashSet.clear();
    }

    public final ha4 j(ha4[] ha4VarArr) {
        ha4[] ha4VarArr2;
        if (ha4VarArr != null && ha4VarArr.length != 0) {
            gxe gxeVar = this.b.B;
            if (gxeVar == null) {
                ha4VarArr2 = null;
            } else {
                ha4VarArr2 = gxeVar.b;
            }
            if (ha4VarArr2 == null) {
                ha4VarArr2 = new ha4[0];
            }
            uqa uqaVar = new uqa(ha4VarArr2.length);
            for (ha4 ha4Var : ha4VarArr2) {
                uqaVar.put(ha4Var.a, Long.valueOf(ha4Var.b()));
            }
            for (ha4 ha4Var2 : ha4VarArr) {
                Long l = (Long) uqaVar.get(ha4Var2.a);
                if (l == null || l.longValue() < ha4Var2.b()) {
                    return ha4Var2;
                }
            }
        }
        return null;
    }

    public final void k(zt2 zt2Var) {
        w1f.d(this.o.y);
        t25 t25Var = this.b;
        String name = t25Var.getClass().getName();
        String valueOf = String.valueOf(zt2Var);
        StringBuilder sb = new StringBuilder(name.length() + 25 + valueOf.length());
        sb.append("onSignInFailed for ");
        sb.append(name);
        sb.append(" with ");
        sb.append(valueOf);
        t25Var.d(sb.toString());
        l(zt2Var, null);
    }

    public final void l(zt2 zt2Var, RuntimeException runtimeException) {
        xpa xpaVar;
        d35 d35Var = this.o;
        w1f.d(d35Var.y);
        rcd rcdVar = this.j;
        if (rcdVar != null && (xpaVar = rcdVar.j) != null) {
            xpaVar.c();
        }
        w1f.d(this.o.y);
        this.m = null;
        SparseIntArray sparseIntArray = (SparseIntArray) d35Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        i(zt2Var);
        if ((this.b instanceof rdd) && zt2Var.b != 24) {
            d35Var.b = true;
            ud9 ud9Var = d35Var.y;
            ud9Var.sendMessageDelayed(ud9Var.obtainMessage(19), 300000L);
        }
        int i = zt2Var.b;
        if (i == 4) {
            g(d35.G);
        } else if (i == 25) {
            g(d35.d(this.c, zt2Var));
        } else {
            LinkedList linkedList = this.a;
            if (linkedList.isEmpty()) {
                this.m = zt2Var;
            } else if (runtimeException != null) {
                w1f.d(d35Var.y);
                f(null, runtimeException, false);
            } else {
                boolean z = d35Var.E;
                go goVar = this.c;
                if (z) {
                    f(d35.d(goVar, zt2Var), null, true);
                    if (!linkedList.isEmpty() && !c(zt2Var) && !d35Var.g(zt2Var, this.i)) {
                        if (zt2Var.b == 18) {
                            this.k = true;
                        }
                        if (this.k) {
                            ud9 ud9Var2 = d35Var.y;
                            ud9Var2.sendMessageDelayed(Message.obtain(ud9Var2, 9, goVar), 5000L);
                            return;
                        }
                        g(d35.d(goVar, zt2Var));
                        return;
                    }
                    return;
                }
                g(d35.d(goVar, zt2Var));
            }
        }
    }

    public final void m(gdd gddVar) {
        w1f.d(this.o.y);
        boolean q = this.b.q();
        LinkedList linkedList = this.a;
        if (q) {
            if (e(gddVar)) {
                h();
                return;
            } else {
                linkedList.add(gddVar);
                return;
            }
        }
        linkedList.add(gddVar);
        zt2 zt2Var = this.m;
        if (zt2Var != null && zt2Var.b()) {
            l(this.m, null);
        } else {
            o();
        }
    }

    public final void n() {
        d35 d35Var = this.o;
        w1f.d(d35Var.y);
        Status status = d35.F;
        g(status);
        this.d.o(status, false);
        for (cb6 cb6Var : (cb6[]) this.f.keySet().toArray(new cb6[0])) {
            m(new bdd(cb6Var, new TaskCompletionSource()));
        }
        i(new zt2(4, null, null));
        if (this.b.q()) {
            d35Var.y.post(new zoa(new ic9(this, (byte) 23), (byte) 23));
        }
    }

    public final void o() {
        d35 d35Var = this.o;
        w1f.d(d35Var.y);
        t25 t25Var = this.b;
        if (!t25Var.q() && !t25Var.r()) {
            try {
                int k = d35Var.h.k(d35Var.e, t25Var);
                if (k != 0) {
                    zt2 zt2Var = new zt2(k, null, null);
                    String name = t25Var.getClass().getName();
                    String zt2Var2 = zt2Var.toString();
                    StringBuilder sb = new StringBuilder(name.length() + 35 + zt2Var2.length());
                    sb.append("The service for ");
                    sb.append(name);
                    sb.append(" is not available: ");
                    sb.append(zt2Var2);
                    Log.w("GoogleApiManager", sb.toString());
                    l(zt2Var, null);
                    return;
                }
                fcd fcdVar = new fcd(d35Var, t25Var, this.c);
                if (t25Var.w()) {
                    rcd rcdVar = this.j;
                    w1f.h(rcdVar);
                    xpa xpaVar = rcdVar.j;
                    if (xpaVar != null) {
                        xpaVar.c();
                    }
                    ef4 ef4Var = rcdVar.i;
                    ef4Var.h = Integer.valueOf(System.identityHashCode(rcdVar));
                    su5 su5Var = rcdVar.e;
                    Context context = rcdVar.c;
                    ud9 ud9Var = rcdVar.d;
                    rcdVar.j = (xpa) su5Var.a(context, ud9Var.getLooper(), ef4Var, (zpa) ef4Var.f, rcdVar, rcdVar);
                    rcdVar.k = fcdVar;
                    Set set = rcdVar.f;
                    if (set != null && !set.isEmpty()) {
                        xpa xpaVar2 = rcdVar.j;
                        xpaVar2.getClass();
                        xpaVar2.a(new rg0(xpaVar2));
                    } else {
                        ud9Var.post(new zoa(rcdVar));
                    }
                }
                try {
                    t25Var.a(fcdVar);
                } catch (SecurityException e) {
                    l(new zt2(10, null, null), e);
                }
            } catch (IllegalStateException e2) {
                l(new zt2(10, null, null), e2);
            }
        }
    }

    @Override
    public final void onConnected(Bundle bundle) {
        d35 d35Var = this.o;
        if (Looper.myLooper() == d35Var.y.getLooper()) {
            a();
            return;
        }
        d35Var.y.post(new zoa(this, (byte) 22));
    }

    @Override
    public final void onConnectionFailed(zt2 zt2Var) {
        l(zt2Var, null);
    }

    @Override
    public final void onConnectionSuspended(int i) {
        d35 d35Var = this.o;
        if (Looper.myLooper() == d35Var.y.getLooper()) {
            b(i);
            return;
        }
        d35Var.y.post(new qf0(this, i, (byte) 5));
    }
}
