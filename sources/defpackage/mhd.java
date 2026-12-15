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
public final class mhd implements g65, h65 {
    public final z55 b;
    public final hp c;
    public final sgc d;
    public final int i;
    public final aid j;
    public boolean k;
    public final j65 o;
    public final LinkedList a = new LinkedList();
    public final HashSet e = new HashSet();
    public final HashMap f = new HashMap();
    public final ArrayList l = new ArrayList();
    public mv2 m = null;
    public int n = 0;

    public mhd(j65 j65Var, d65 d65Var) {
        this.o = j65Var;
        Looper looper = j65Var.y.getLooper();
        w37 a = d65Var.a();
        lua luaVar = lua.a;
        hh4 hh4Var = new hh4((rt) a.b, null, (String) a.c, (String) a.d, luaVar);
        z55 a2 = d65Var.d.a.a(d65Var.a, looper, hh4Var, d65Var.e, this, this);
        qz qzVar = d65Var.c;
        if (qzVar != null && (a2 instanceof rh0)) {
            a2.y = qzVar;
        } else {
            String str = d65Var.b;
            if (str != null && (a2 instanceof rh0)) {
                a2.x = str;
            }
        }
        this.b = a2;
        this.c = d65Var.f;
        this.d = new sgc((byte) 7);
        this.i = d65Var.h;
        if (a2.w()) {
            Context context = j65Var.e;
            bi9 bi9Var = j65Var.y;
            w37 a3 = d65Var.a();
            this.j = new aid(context, bi9Var, new hh4((rt) a3.b, null, (String) a3.c, (String) a3.d, luaVar));
            return;
        }
        this.j = null;
    }

    public final void a() {
        z55 z55Var = this.b;
        j65 j65Var = this.o;
        l7f.d(j65Var.y);
        this.m = null;
        i(mv2.f);
        if (this.k) {
            bi9 bi9Var = j65Var.y;
            hp hpVar = this.c;
            bi9Var.removeMessages(11, hpVar);
            j65Var.y.removeMessages(9, hpVar);
            this.k = false;
        }
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            zhd zhdVar = ((yhd) it.next()).a;
            if (j(zhdVar.b) != null) {
                it.remove();
            } else {
                try {
                    zhdVar.e.a.accept(z55Var, new TaskCompletionSource());
                } catch (DeadObjectException unused) {
                    onConnectionSuspended(3);
                    z55Var.d("DeadObjectException thrown while calling register listener method.");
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
        l7f.d(this.o.y);
        this.m = null;
        this.k = true;
        String str = this.b.f;
        sgc sgcVar = this.d;
        sgcVar.getClass();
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
        sgcVar.A(new Status(20, sb.toString(), null, null), true);
        hp hpVar = this.c;
        j65 j65Var = this.o;
        bi9 bi9Var = j65Var.y;
        bi9Var.sendMessageDelayed(Message.obtain(bi9Var, 9, hpVar), 5000L);
        bi9 bi9Var2 = j65Var.y;
        bi9Var2.sendMessageDelayed(Message.obtain(bi9Var2, 11, hpVar), 120000L);
        SparseIntArray sparseIntArray = (SparseIntArray) j65Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        for (yhd yhdVar : this.f.values()) {
            yhdVar.getClass();
        }
    }

    public final boolean c(mv2 mv2Var) {
        synchronized (j65.H) {
            this.o.getClass();
        }
        return false;
    }

    public final void d() {
        LinkedList linkedList = this.a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            pid pidVar = (pid) arrayList.get(i);
            if (this.b.q()) {
                if (e(pidVar)) {
                    linkedList.remove(pidVar);
                }
            } else {
                return;
            }
        }
    }

    public final boolean e(pid pidVar) {
        if (!(pidVar instanceof uhd)) {
            sgc sgcVar = this.d;
            z55 z55Var = this.b;
            pidVar.c(sgcVar, z55Var.w());
            try {
                pidVar.d(this);
                return true;
            } catch (DeadObjectException unused) {
                onConnectionSuspended(1);
                z55Var.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        uhd uhdVar = (uhd) pidVar;
        yb4 j = j(uhdVar.f(this));
        if (j == null) {
            sgc sgcVar2 = this.d;
            z55 z55Var2 = this.b;
            pidVar.c(sgcVar2, z55Var2.w());
            try {
                pidVar.d(this);
                return true;
            } catch (DeadObjectException unused2) {
                onConnectionSuspended(1);
                z55Var2.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        String name = this.b.getClass().getName();
        String str = j.a;
        long b = j.b();
        int length = name.length();
        StringBuilder sb = new StringBuilder(length + 53 + String.valueOf(str).length() + 2 + String.valueOf(b).length() + 2);
        e37.u(sb, name, " could not execute call because it requires feature (", str, ", ");
        sb.append(b);
        sb.append(").");
        Log.w("GoogleApiManager", sb.toString());
        j65 j65Var = this.o;
        if (j65Var.E && uhdVar.g(this)) {
            int h = uhdVar.h(this);
            nhd nhdVar = new nhd(this.c, j);
            ArrayList arrayList = this.l;
            int indexOf = arrayList.indexOf(nhdVar);
            if (indexOf >= 0) {
                nhd nhdVar2 = (nhd) arrayList.get(indexOf);
                j65Var.y.removeMessages(15, nhdVar2);
                j65Var.y.sendMessageDelayed(Message.obtain(j65Var.y, 15, nhdVar2), 5000L);
                return false;
            }
            arrayList.add(nhdVar);
            j65Var.y.sendMessageDelayed(Message.obtain(j65Var.y, 15, nhdVar), 5000L);
            j65Var.y.sendMessageDelayed(Message.obtain(j65Var.y, 16, nhdVar), 120000L);
            mv2 mv2Var = new mv2(1, 2, null, null, Integer.valueOf(h));
            if (!c(mv2Var)) {
                if (j65Var.g(mv2Var, this.i)) {
                    String str2 = j.a;
                    long b2 = j.b();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 55 + String.valueOf(b2).length());
                    dt8.A("Notification displayed for missing feature: ", str2, ", version: ", sb2);
                    sb2.append(b2);
                    Log.w("GoogleApiManager", sb2.toString());
                    return false;
                }
                return false;
            }
            String str3 = j.a;
            long b3 = j.b();
            StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 61 + String.valueOf(b3).length());
            dt8.A("A dialog should be displayed for missing feature: ", str3, ", version: ", sb3);
            sb3.append(b3);
            Log.w("GoogleApiManager", sb3.toString());
            return false;
        }
        uhdVar.b(new mkc(j));
        return true;
    }

    public final void f(Status status, RuntimeException runtimeException, boolean z) {
        boolean z2;
        l7f.d(this.o.y);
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
                pid pidVar = (pid) it.next();
                if (!z || pidVar.a == 2) {
                    if (status != null) {
                        pidVar.a(status);
                    } else {
                        pidVar.b(runtimeException);
                    }
                    it.remove();
                }
            }
            return;
        }
        hi6.j("Status XOR exception should be null");
    }

    public final void g(Status status) {
        l7f.d(this.o.y);
        f(status, null, false);
    }

    public final void h() {
        j65 j65Var = this.o;
        bi9 bi9Var = j65Var.y;
        hp hpVar = this.c;
        bi9Var.removeMessages(12, hpVar);
        bi9 bi9Var2 = j65Var.y;
        bi9Var2.sendMessageDelayed(bi9Var2.obtainMessage(12, hpVar), j65Var.a);
    }

    public final void i(mv2 mv2Var) {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (j6f.a(mv2Var, mv2.f)) {
                    z55 z55Var = this.b;
                    if (!z55Var.q() || z55Var.g == null) {
                        lm4.j("Failed to connect when checking package");
                        return;
                    }
                }
                throw null;
            }
            pfc.e();
            return;
        }
        hashSet.clear();
    }

    public final yb4 j(yb4[] yb4VarArr) {
        yb4[] yb4VarArr2;
        if (yb4VarArr != null && yb4VarArr.length != 0) {
            p2f p2fVar = this.b.B;
            if (p2fVar == null) {
                yb4VarArr2 = null;
            } else {
                yb4VarArr2 = p2fVar.b;
            }
            if (yb4VarArr2 == null) {
                yb4VarArr2 = new yb4[0];
            }
            mva mvaVar = new mva(yb4VarArr2.length);
            for (yb4 yb4Var : yb4VarArr2) {
                mvaVar.put(yb4Var.a, Long.valueOf(yb4Var.b()));
            }
            for (yb4 yb4Var2 : yb4VarArr) {
                Long l = (Long) mvaVar.get(yb4Var2.a);
                if (l == null || l.longValue() < yb4Var2.b()) {
                    return yb4Var2;
                }
            }
        }
        return null;
    }

    public final void k(mv2 mv2Var) {
        l7f.d(this.o.y);
        z55 z55Var = this.b;
        String name = z55Var.getClass().getName();
        String valueOf = String.valueOf(mv2Var);
        StringBuilder sb = new StringBuilder(name.length() + 25 + valueOf.length());
        sb.append("onSignInFailed for ");
        sb.append(name);
        sb.append(" with ");
        sb.append(valueOf);
        z55Var.d(sb.toString());
        l(mv2Var, null);
    }

    public final void l(mv2 mv2Var, RuntimeException runtimeException) {
        jua juaVar;
        j65 j65Var = this.o;
        l7f.d(j65Var.y);
        aid aidVar = this.j;
        if (aidVar != null && (juaVar = aidVar.j) != null) {
            juaVar.c();
        }
        l7f.d(this.o.y);
        this.m = null;
        SparseIntArray sparseIntArray = (SparseIntArray) j65Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        i(mv2Var);
        if ((this.b instanceof bjd) && mv2Var.b != 24) {
            j65Var.b = true;
            bi9 bi9Var = j65Var.y;
            bi9Var.sendMessageDelayed(bi9Var.obtainMessage(19), 300000L);
        }
        int i = mv2Var.b;
        if (i == 4) {
            g(j65.G);
        } else if (i == 25) {
            g(j65.d(this.c, mv2Var));
        } else {
            LinkedList linkedList = this.a;
            if (linkedList.isEmpty()) {
                this.m = mv2Var;
            } else if (runtimeException != null) {
                l7f.d(j65Var.y);
                f(null, runtimeException, false);
            } else {
                boolean z = j65Var.E;
                hp hpVar = this.c;
                if (z) {
                    f(j65.d(hpVar, mv2Var), null, true);
                    if (!linkedList.isEmpty() && !c(mv2Var) && !j65Var.g(mv2Var, this.i)) {
                        if (mv2Var.b == 18) {
                            this.k = true;
                        }
                        if (this.k) {
                            bi9 bi9Var2 = j65Var.y;
                            bi9Var2.sendMessageDelayed(Message.obtain(bi9Var2, 9, hpVar), 5000L);
                            return;
                        }
                        g(j65.d(hpVar, mv2Var));
                        return;
                    }
                    return;
                }
                g(j65.d(hpVar, mv2Var));
            }
        }
    }

    public final void m(pid pidVar) {
        l7f.d(this.o.y);
        boolean q = this.b.q();
        LinkedList linkedList = this.a;
        if (q) {
            if (e(pidVar)) {
                h();
                return;
            } else {
                linkedList.add(pidVar);
                return;
            }
        }
        linkedList.add(pidVar);
        mv2 mv2Var = this.m;
        if (mv2Var != null && mv2Var.b()) {
            l(this.m, null);
        } else {
            o();
        }
    }

    public final void n() {
        j65 j65Var = this.o;
        l7f.d(j65Var.y);
        Status status = j65.F;
        g(status);
        this.d.A(status, false);
        for (pe6 pe6Var : (pe6[]) this.f.keySet().toArray(new pe6[0])) {
            m(new kid(pe6Var, new TaskCompletionSource()));
        }
        i(new mv2(4, null, null));
        if (this.b.q()) {
            j65Var.y.post(new bua(new a09(this, (byte) 24), (byte) 22));
        }
    }

    public final void o() {
        j65 j65Var = this.o;
        l7f.d(j65Var.y);
        z55 z55Var = this.b;
        if (!z55Var.q() && !z55Var.r()) {
            try {
                int y = j65Var.h.y(j65Var.e, z55Var);
                if (y != 0) {
                    mv2 mv2Var = new mv2(y, null, null);
                    String name = z55Var.getClass().getName();
                    String mv2Var2 = mv2Var.toString();
                    StringBuilder sb = new StringBuilder(name.length() + 35 + mv2Var2.length());
                    sb.append("The service for ");
                    sb.append(name);
                    sb.append(" is not available: ");
                    sb.append(mv2Var2);
                    Log.w("GoogleApiManager", sb.toString());
                    l(mv2Var, null);
                    return;
                }
                ohd ohdVar = new ohd(j65Var, z55Var, this.c);
                if (z55Var.w()) {
                    aid aidVar = this.j;
                    l7f.h(aidVar);
                    jua juaVar = aidVar.j;
                    if (juaVar != null) {
                        juaVar.c();
                    }
                    hh4 hh4Var = aidVar.i;
                    hh4Var.h = Integer.valueOf(System.identityHashCode(aidVar));
                    by5 by5Var = aidVar.e;
                    Context context = aidVar.c;
                    bi9 bi9Var = aidVar.d;
                    aidVar.j = (jua) by5Var.a(context, bi9Var.getLooper(), hh4Var, (lua) hh4Var.f, aidVar, aidVar);
                    aidVar.k = ohdVar;
                    Set set = aidVar.f;
                    if (set != null && !set.isEmpty()) {
                        jua juaVar2 = aidVar.j;
                        juaVar2.getClass();
                        juaVar2.a(new qh0(juaVar2));
                    } else {
                        bi9Var.post(new bua(aidVar));
                    }
                }
                try {
                    z55Var.a(ohdVar);
                } catch (SecurityException e) {
                    l(new mv2(10, null, null), e);
                }
            } catch (IllegalStateException e2) {
                l(new mv2(10, null, null), e2);
            }
        }
    }

    @Override
    public final void onConnected(Bundle bundle) {
        j65 j65Var = this.o;
        if (Looper.myLooper() == j65Var.y.getLooper()) {
            a();
            return;
        }
        j65Var.y.post(new bua(this, (byte) 21));
    }

    @Override
    public final void onConnectionFailed(mv2 mv2Var) {
        l(mv2Var, null);
    }

    @Override
    public final void onConnectionSuspended(int i) {
        j65 j65Var = this.o;
        if (Looper.myLooper() == j65Var.y.getLooper()) {
            b(i);
            return;
        }
        j65Var.y.post(new pg0(this, i, (byte) 5));
    }
}
