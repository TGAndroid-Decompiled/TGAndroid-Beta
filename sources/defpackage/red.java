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
public final class red implements d45, e45 {
    public final w35 b;
    public final uo c;
    public final dkb d;
    public final int i;
    public final ffd j;
    public boolean k;
    public final g45 o;
    public final LinkedList a = new LinkedList();
    public final HashSet e = new HashSet();
    public final HashMap f = new HashMap();
    public final ArrayList l = new ArrayList();
    public su2 m = null;
    public int n = 0;

    public red(g45 g45Var, a45 a45Var) {
        this.o = g45Var;
        Looper looper = g45Var.y.getLooper();
        z17 a = a45Var.a();
        wra wraVar = wra.a;
        jg4 jg4Var = new jg4((et) a.b, null, (String) a.c, (String) a.d, wraVar);
        w35 a2 = a45Var.d.a.a(a45Var.a, looper, jg4Var, a45Var.e, this, this);
        gz gzVar = a45Var.c;
        if (gzVar != null && (a2 instanceof gh0)) {
            a2.y = gzVar;
        } else {
            String str = a45Var.b;
            if (str != null && (a2 instanceof gh0)) {
                a2.x = str;
            }
        }
        this.b = a2;
        this.c = a45Var.f;
        this.d = new dkb((byte) 9);
        this.i = a45Var.h;
        if (a2.w()) {
            Context context = g45Var.e;
            qf9 qf9Var = g45Var.y;
            z17 a3 = a45Var.a();
            this.j = new ffd(context, qf9Var, new jg4((et) a3.b, null, (String) a3.c, (String) a3.d, wraVar));
            return;
        }
        this.j = null;
    }

    public final void a() {
        w35 w35Var = this.b;
        g45 g45Var = this.o;
        n4f.d(g45Var.y);
        this.m = null;
        i(su2.f);
        if (this.k) {
            qf9 qf9Var = g45Var.y;
            uo uoVar = this.c;
            qf9Var.removeMessages(11, uoVar);
            g45Var.y.removeMessages(9, uoVar);
            this.k = false;
        }
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            efd efdVar = ((dfd) it.next()).a;
            if (j(efdVar.b) != null) {
                it.remove();
            } else {
                try {
                    efdVar.e.a.accept(w35Var, new TaskCompletionSource());
                } catch (DeadObjectException unused) {
                    onConnectionSuspended(3);
                    w35Var.d("DeadObjectException thrown while calling register listener method.");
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
        n4f.d(this.o.y);
        this.m = null;
        this.k = true;
        String str = this.b.f;
        dkb dkbVar = this.d;
        dkbVar.getClass();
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
        dkbVar.C(new Status(20, sb.toString(), null, null), true);
        uo uoVar = this.c;
        g45 g45Var = this.o;
        qf9 qf9Var = g45Var.y;
        qf9Var.sendMessageDelayed(Message.obtain(qf9Var, 9, uoVar), 5000L);
        qf9 qf9Var2 = g45Var.y;
        qf9Var2.sendMessageDelayed(Message.obtain(qf9Var2, 11, uoVar), 120000L);
        SparseIntArray sparseIntArray = (SparseIntArray) g45Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        for (dfd dfdVar : this.f.values()) {
            dfdVar.getClass();
        }
    }

    public final boolean c(su2 su2Var) {
        synchronized (g45.H) {
            this.o.getClass();
        }
        return false;
    }

    public final void d() {
        LinkedList linkedList = this.a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ufd ufdVar = (ufd) arrayList.get(i);
            if (this.b.q()) {
                if (e(ufdVar)) {
                    linkedList.remove(ufdVar);
                }
            } else {
                return;
            }
        }
    }

    public final boolean e(ufd ufdVar) {
        if (!(ufdVar instanceof zed)) {
            dkb dkbVar = this.d;
            w35 w35Var = this.b;
            ufdVar.c(dkbVar, w35Var.w());
            try {
                ufdVar.d(this);
                return true;
            } catch (DeadObjectException unused) {
                onConnectionSuspended(1);
                w35Var.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        zed zedVar = (zed) ufdVar;
        ab4 j = j(zedVar.f(this));
        if (j == null) {
            dkb dkbVar2 = this.d;
            w35 w35Var2 = this.b;
            ufdVar.c(dkbVar2, w35Var2.w());
            try {
                ufdVar.d(this);
                return true;
            } catch (DeadObjectException unused2) {
                onConnectionSuspended(1);
                w35Var2.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        String name = this.b.getClass().getName();
        String str = j.a;
        long b = j.b();
        int length = name.length();
        StringBuilder sb = new StringBuilder(length + 53 + String.valueOf(str).length() + 2 + String.valueOf(b).length() + 2);
        wx6.v(sb, name, " could not execute call because it requires feature (", str, ", ");
        sb.append(b);
        sb.append(").");
        Log.w("GoogleApiManager", sb.toString());
        g45 g45Var = this.o;
        if (g45Var.E && zedVar.g(this)) {
            int h = zedVar.h(this);
            sed sedVar = new sed(this.c, j);
            ArrayList arrayList = this.l;
            int indexOf = arrayList.indexOf(sedVar);
            if (indexOf >= 0) {
                sed sedVar2 = (sed) arrayList.get(indexOf);
                g45Var.y.removeMessages(15, sedVar2);
                g45Var.y.sendMessageDelayed(Message.obtain(g45Var.y, 15, sedVar2), 5000L);
                return false;
            }
            arrayList.add(sedVar);
            g45Var.y.sendMessageDelayed(Message.obtain(g45Var.y, 15, sedVar), 5000L);
            g45Var.y.sendMessageDelayed(Message.obtain(g45Var.y, 16, sedVar), 120000L);
            su2 su2Var = new su2(1, 2, null, null, Integer.valueOf(h));
            if (!c(su2Var)) {
                if (g45Var.g(su2Var, this.i)) {
                    String str2 = j.a;
                    long b2 = j.b();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 55 + String.valueOf(b2).length());
                    xq8.z("Notification displayed for missing feature: ", str2, ", version: ", sb2);
                    sb2.append(b2);
                    Log.w("GoogleApiManager", sb2.toString());
                    return false;
                }
                return false;
            }
            String str3 = j.a;
            long b3 = j.b();
            StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 61 + String.valueOf(b3).length());
            xq8.z("A dialog should be displayed for missing feature: ", str3, ", version: ", sb3);
            sb3.append(b3);
            Log.w("GoogleApiManager", sb3.toString());
            return false;
        }
        zedVar.b(new thc(j));
        return true;
    }

    public final void f(Status status, RuntimeException runtimeException, boolean z) {
        boolean z2;
        n4f.d(this.o.y);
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
                ufd ufdVar = (ufd) it.next();
                if (!z || ufdVar.a == 2) {
                    if (status != null) {
                        ufdVar.a(status);
                    } else {
                        ufdVar.b(runtimeException);
                    }
                    it.remove();
                }
            }
            return;
        }
        zf6.i("Status XOR exception should be null");
    }

    public final void g(Status status) {
        n4f.d(this.o.y);
        f(status, null, false);
    }

    public final void h() {
        g45 g45Var = this.o;
        qf9 qf9Var = g45Var.y;
        uo uoVar = this.c;
        qf9Var.removeMessages(12, uoVar);
        qf9 qf9Var2 = g45Var.y;
        qf9Var2.sendMessageDelayed(qf9Var2.obtainMessage(12, uoVar), g45Var.a);
    }

    public final void i(su2 su2Var) {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (k3f.a(su2Var, su2.f)) {
                    w35 w35Var = this.b;
                    if (!w35Var.q() || w35Var.g == null) {
                        ol4.i("Failed to connect when checking package");
                        return;
                    }
                }
                throw null;
            }
            ucc.d();
            return;
        }
        hashSet.clear();
    }

    public final ab4 j(ab4[] ab4VarArr) {
        ab4[] ab4VarArr2;
        if (ab4VarArr != null && ab4VarArr.length != 0) {
            vze vzeVar = this.b.B;
            if (vzeVar == null) {
                ab4VarArr2 = null;
            } else {
                ab4VarArr2 = vzeVar.b;
            }
            if (ab4VarArr2 == null) {
                ab4VarArr2 = new ab4[0];
            }
            xsa xsaVar = new xsa(ab4VarArr2.length);
            for (ab4 ab4Var : ab4VarArr2) {
                xsaVar.put(ab4Var.a, Long.valueOf(ab4Var.b()));
            }
            for (ab4 ab4Var2 : ab4VarArr) {
                Long l = (Long) xsaVar.get(ab4Var2.a);
                if (l == null || l.longValue() < ab4Var2.b()) {
                    return ab4Var2;
                }
            }
        }
        return null;
    }

    public final void k(su2 su2Var) {
        n4f.d(this.o.y);
        w35 w35Var = this.b;
        String name = w35Var.getClass().getName();
        String valueOf = String.valueOf(su2Var);
        StringBuilder sb = new StringBuilder(name.length() + 25 + valueOf.length());
        sb.append("onSignInFailed for ");
        sb.append(name);
        sb.append(" with ");
        sb.append(valueOf);
        w35Var.d(sb.toString());
        l(su2Var, null);
    }

    public final void l(su2 su2Var, RuntimeException runtimeException) {
        ura uraVar;
        g45 g45Var = this.o;
        n4f.d(g45Var.y);
        ffd ffdVar = this.j;
        if (ffdVar != null && (uraVar = ffdVar.j) != null) {
            uraVar.c();
        }
        n4f.d(this.o.y);
        this.m = null;
        SparseIntArray sparseIntArray = (SparseIntArray) g45Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        i(su2Var);
        if ((this.b instanceof ggd) && su2Var.b != 24) {
            g45Var.b = true;
            qf9 qf9Var = g45Var.y;
            qf9Var.sendMessageDelayed(qf9Var.obtainMessage(19), 300000L);
        }
        int i = su2Var.b;
        if (i == 4) {
            g(g45.G);
        } else if (i == 25) {
            g(g45.d(this.c, su2Var));
        } else {
            LinkedList linkedList = this.a;
            if (linkedList.isEmpty()) {
                this.m = su2Var;
            } else if (runtimeException != null) {
                n4f.d(g45Var.y);
                f(null, runtimeException, false);
            } else {
                boolean z = g45Var.E;
                uo uoVar = this.c;
                if (z) {
                    f(g45.d(uoVar, su2Var), null, true);
                    if (!linkedList.isEmpty() && !c(su2Var) && !g45Var.g(su2Var, this.i)) {
                        if (su2Var.b == 18) {
                            this.k = true;
                        }
                        if (this.k) {
                            qf9 qf9Var2 = g45Var.y;
                            qf9Var2.sendMessageDelayed(Message.obtain(qf9Var2, 9, uoVar), 5000L);
                            return;
                        }
                        g(g45.d(uoVar, su2Var));
                        return;
                    }
                    return;
                }
                g(g45.d(uoVar, su2Var));
            }
        }
    }

    public final void m(ufd ufdVar) {
        n4f.d(this.o.y);
        boolean q = this.b.q();
        LinkedList linkedList = this.a;
        if (q) {
            if (e(ufdVar)) {
                h();
                return;
            } else {
                linkedList.add(ufdVar);
                return;
            }
        }
        linkedList.add(ufdVar);
        su2 su2Var = this.m;
        if (su2Var != null && su2Var.b()) {
            l(this.m, null);
        } else {
            o();
        }
    }

    public final void n() {
        g45 g45Var = this.o;
        n4f.d(g45Var.y);
        Status status = g45.F;
        g(status);
        this.d.C(status, false);
        for (hc6 hc6Var : (hc6[]) this.f.keySet().toArray(new hc6[0])) {
            m(new pfd(hc6Var, new TaskCompletionSource()));
        }
        i(new su2(4, null, null));
        if (this.b.q()) {
            g45Var.y.post(new wqa(new vp8(this, (byte) 29), (byte) 23));
        }
    }

    public final void o() {
        g45 g45Var = this.o;
        n4f.d(g45Var.y);
        w35 w35Var = this.b;
        if (!w35Var.q() && !w35Var.r()) {
            try {
                int z = g45Var.h.z(g45Var.e, w35Var);
                if (z != 0) {
                    su2 su2Var = new su2(z, null, null);
                    String name = w35Var.getClass().getName();
                    String su2Var2 = su2Var.toString();
                    StringBuilder sb = new StringBuilder(name.length() + 35 + su2Var2.length());
                    sb.append("The service for ");
                    sb.append(name);
                    sb.append(" is not available: ");
                    sb.append(su2Var2);
                    Log.w("GoogleApiManager", sb.toString());
                    l(su2Var, null);
                    return;
                }
                ted tedVar = new ted(g45Var, w35Var, this.c);
                if (w35Var.w()) {
                    ffd ffdVar = this.j;
                    n4f.h(ffdVar);
                    ura uraVar = ffdVar.j;
                    if (uraVar != null) {
                        uraVar.c();
                    }
                    jg4 jg4Var = ffdVar.i;
                    jg4Var.h = Integer.valueOf(System.identityHashCode(ffdVar));
                    vv5 vv5Var = ffdVar.e;
                    Context context = ffdVar.c;
                    qf9 qf9Var = ffdVar.d;
                    ffdVar.j = (ura) vv5Var.a(context, qf9Var.getLooper(), jg4Var, (wra) jg4Var.f, ffdVar, ffdVar);
                    ffdVar.k = tedVar;
                    Set set = ffdVar.f;
                    if (set != null && !set.isEmpty()) {
                        ura uraVar2 = ffdVar.j;
                        uraVar2.getClass();
                        uraVar2.a(new fh0(uraVar2));
                    } else {
                        qf9Var.post(new wqa(ffdVar));
                    }
                }
                try {
                    w35Var.a(tedVar);
                } catch (SecurityException e) {
                    l(new su2(10, null, null), e);
                }
            } catch (IllegalStateException e2) {
                l(new su2(10, null, null), e2);
            }
        }
    }

    @Override
    public final void onConnected(Bundle bundle) {
        g45 g45Var = this.o;
        if (Looper.myLooper() == g45Var.y.getLooper()) {
            a();
            return;
        }
        g45Var.y.post(new wqa(this, (byte) 22));
    }

    @Override
    public final void onConnectionFailed(su2 su2Var) {
        l(su2Var, null);
    }

    @Override
    public final void onConnectionSuspended(int i) {
        g45 g45Var = this.o;
        if (Looper.myLooper() == g45Var.y.getLooper()) {
            b(i);
            return;
        }
        g45Var.y.post(new eg0(this, i, (byte) 5));
    }
}
