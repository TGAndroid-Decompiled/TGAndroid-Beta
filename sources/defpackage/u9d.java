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
public final class u9d implements c25, d25 {
    public final w15 b;
    public final hp c;
    public final nmb d;
    public final int i;
    public final iad j;
    public boolean k;
    public final f25 o;
    public final LinkedList a = new LinkedList();
    public final HashSet e = new HashSet();
    public final HashMap f = new HashMap();
    public final ArrayList l = new ArrayList();
    public cu2 m = null;
    public int n = 0;

    public u9d(f25 f25Var, z15 z15Var) {
        this.o = f25Var;
        Looper looper = f25Var.y.getLooper();
        oz6 a = z15Var.a();
        una unaVar = una.a;
        q0c q0cVar = new q0c((st) a.b, null, (String) a.c, (String) a.d, unaVar);
        w15 a2 = z15Var.d.a.a(z15Var.a, looper, q0cVar, z15Var.e, this, this);
        gz gzVar = z15Var.c;
        if (gzVar != null && (a2 instanceof ih0)) {
            a2.y = gzVar;
        } else {
            String str = z15Var.b;
            if (str != null && (a2 instanceof ih0)) {
                a2.x = str;
            }
        }
        this.b = a2;
        this.c = z15Var.f;
        this.d = new nmb((byte) 6);
        this.i = z15Var.h;
        if (a2.w()) {
            Context context = f25Var.e;
            tb9 tb9Var = f25Var.y;
            oz6 a3 = z15Var.a();
            this.j = new iad(context, tb9Var, new q0c((st) a3.b, null, (String) a3.c, (String) a3.d, unaVar));
            return;
        }
        this.j = null;
    }

    public final void a() {
        w15 w15Var = this.b;
        f25 f25Var = this.o;
        hze.d(f25Var.y);
        this.m = null;
        i(cu2.f);
        if (this.k) {
            tb9 tb9Var = f25Var.y;
            hp hpVar = this.c;
            tb9Var.removeMessages(11, hpVar);
            f25Var.y.removeMessages(9, hpVar);
            this.k = false;
        }
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            had hadVar = ((gad) it.next()).a;
            if (j(hadVar.b) != null) {
                it.remove();
            } else {
                try {
                    hadVar.e.a.accept(w15Var, new TaskCompletionSource());
                } catch (DeadObjectException unused) {
                    onConnectionSuspended(3);
                    w15Var.d("DeadObjectException thrown while calling register listener method.");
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
        hze.d(this.o.y);
        this.m = null;
        this.k = true;
        String str = this.b.f;
        nmb nmbVar = this.d;
        nmbVar.getClass();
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
        nmbVar.p(new Status(20, sb.toString(), null, null), true);
        hp hpVar = this.c;
        f25 f25Var = this.o;
        tb9 tb9Var = f25Var.y;
        tb9Var.sendMessageDelayed(Message.obtain(tb9Var, 9, hpVar), 5000L);
        tb9 tb9Var2 = f25Var.y;
        tb9Var2.sendMessageDelayed(Message.obtain(tb9Var2, 11, hpVar), 120000L);
        SparseIntArray sparseIntArray = (SparseIntArray) f25Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        for (gad gadVar : this.f.values()) {
            gadVar.getClass();
        }
    }

    public final boolean c(cu2 cu2Var) {
        synchronized (f25.H) {
            this.o.getClass();
        }
        return false;
    }

    public final void d() {
        LinkedList linkedList = this.a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            xad xadVar = (xad) arrayList.get(i);
            if (this.b.q()) {
                if (e(xadVar)) {
                    linkedList.remove(xadVar);
                }
            } else {
                return;
            }
        }
    }

    public final boolean e(xad xadVar) {
        if (!(xadVar instanceof cad)) {
            nmb nmbVar = this.d;
            w15 w15Var = this.b;
            xadVar.c(nmbVar, w15Var.w());
            try {
                xadVar.d(this);
                return true;
            } catch (DeadObjectException unused) {
                onConnectionSuspended(1);
                w15Var.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        cad cadVar = (cad) xadVar;
        da4 j = j(cadVar.f(this));
        if (j == null) {
            nmb nmbVar2 = this.d;
            w15 w15Var2 = this.b;
            xadVar.c(nmbVar2, w15Var2.w());
            try {
                xadVar.d(this);
                return true;
            } catch (DeadObjectException unused2) {
                onConnectionSuspended(1);
                w15Var2.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        String name = this.b.getClass().getName();
        String str = j.a;
        long b = j.b();
        int length = name.length();
        StringBuilder sb = new StringBuilder(length + 53 + String.valueOf(str).length() + 2 + String.valueOf(b).length() + 2);
        ow6.u(sb, name, " could not execute call because it requires feature (", str, ", ");
        sb.append(b);
        sb.append(").");
        Log.w("GoogleApiManager", sb.toString());
        f25 f25Var = this.o;
        if (f25Var.E && cadVar.g(this)) {
            int h = cadVar.h(this);
            v9d v9dVar = new v9d(this.c, j);
            ArrayList arrayList = this.l;
            int indexOf = arrayList.indexOf(v9dVar);
            if (indexOf >= 0) {
                v9d v9dVar2 = (v9d) arrayList.get(indexOf);
                f25Var.y.removeMessages(15, v9dVar2);
                f25Var.y.sendMessageDelayed(Message.obtain(f25Var.y, 15, v9dVar2), 5000L);
                return false;
            }
            arrayList.add(v9dVar);
            f25Var.y.sendMessageDelayed(Message.obtain(f25Var.y, 15, v9dVar), 5000L);
            f25Var.y.sendMessageDelayed(Message.obtain(f25Var.y, 16, v9dVar), 120000L);
            cu2 cu2Var = new cu2(1, 2, null, null, Integer.valueOf(h));
            if (!c(cu2Var)) {
                if (f25Var.g(cu2Var, this.i)) {
                    String str2 = j.a;
                    long b2 = j.b();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 55 + String.valueOf(b2).length());
                    um8.z("Notification displayed for missing feature: ", str2, ", version: ", sb2);
                    sb2.append(b2);
                    Log.w("GoogleApiManager", sb2.toString());
                    return false;
                }
                return false;
            }
            String str3 = j.a;
            long b3 = j.b();
            StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 61 + String.valueOf(b3).length());
            um8.z("A dialog should be displayed for missing feature: ", str3, ", version: ", sb3);
            sb3.append(b3);
            Log.w("GoogleApiManager", sb3.toString());
            return false;
        }
        cadVar.b(new gdc(j));
        return true;
    }

    public final void f(Status status, RuntimeException runtimeException, boolean z) {
        boolean z2;
        hze.d(this.o.y);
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
                xad xadVar = (xad) it.next();
                if (!z || xadVar.a == 2) {
                    if (status != null) {
                        xadVar.a(status);
                    } else {
                        xadVar.b(runtimeException);
                    }
                    it.remove();
                }
            }
            return;
        }
        no5.i("Status XOR exception should be null");
    }

    public final void g(Status status) {
        hze.d(this.o.y);
        f(status, null, false);
    }

    public final void h() {
        f25 f25Var = this.o;
        tb9 tb9Var = f25Var.y;
        hp hpVar = this.c;
        tb9Var.removeMessages(12, hpVar);
        tb9 tb9Var2 = f25Var.y;
        tb9Var2.sendMessageDelayed(tb9Var2.obtainMessage(12, hpVar), f25Var.a);
    }

    public final void i(cu2 cu2Var) {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (fye.a(cu2Var, cu2.f)) {
                    w15 w15Var = this.b;
                    if (!w15Var.q() || w15Var.g == null) {
                        qj4.k("Failed to connect when checking package");
                        return;
                    }
                }
                throw null;
            }
            xjc.d();
            return;
        }
        hashSet.clear();
    }

    public final da4 j(da4[] da4VarArr) {
        da4[] da4VarArr2;
        if (da4VarArr != null && da4VarArr.length != 0) {
            xue xueVar = this.b.B;
            if (xueVar == null) {
                da4VarArr2 = null;
            } else {
                da4VarArr2 = xueVar.b;
            }
            if (da4VarArr2 == null) {
                da4VarArr2 = new da4[0];
            }
            poa poaVar = new poa(da4VarArr2.length);
            for (da4 da4Var : da4VarArr2) {
                poaVar.put(da4Var.a, Long.valueOf(da4Var.b()));
            }
            for (da4 da4Var2 : da4VarArr) {
                Long l = (Long) poaVar.get(da4Var2.a);
                if (l == null || l.longValue() < da4Var2.b()) {
                    return da4Var2;
                }
            }
        }
        return null;
    }

    public final void k(cu2 cu2Var) {
        hze.d(this.o.y);
        w15 w15Var = this.b;
        String name = w15Var.getClass().getName();
        String valueOf = String.valueOf(cu2Var);
        StringBuilder sb = new StringBuilder(name.length() + 25 + valueOf.length());
        sb.append("onSignInFailed for ");
        sb.append(name);
        sb.append(" with ");
        sb.append(valueOf);
        w15Var.d(sb.toString());
        l(cu2Var, null);
    }

    public final void l(cu2 cu2Var, RuntimeException runtimeException) {
        sna snaVar;
        f25 f25Var = this.o;
        hze.d(f25Var.y);
        iad iadVar = this.j;
        if (iadVar != null && (snaVar = iadVar.j) != null) {
            snaVar.c();
        }
        hze.d(this.o.y);
        this.m = null;
        SparseIntArray sparseIntArray = (SparseIntArray) f25Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        i(cu2Var);
        if ((this.b instanceof ibd) && cu2Var.b != 24) {
            f25Var.b = true;
            tb9 tb9Var = f25Var.y;
            tb9Var.sendMessageDelayed(tb9Var.obtainMessage(19), 300000L);
        }
        int i = cu2Var.b;
        if (i == 4) {
            g(f25.G);
        } else if (i == 25) {
            g(f25.d(this.c, cu2Var));
        } else {
            LinkedList linkedList = this.a;
            if (linkedList.isEmpty()) {
                this.m = cu2Var;
            } else if (runtimeException != null) {
                hze.d(f25Var.y);
                f(null, runtimeException, false);
            } else {
                boolean z = f25Var.E;
                hp hpVar = this.c;
                if (z) {
                    f(f25.d(hpVar, cu2Var), null, true);
                    if (!linkedList.isEmpty() && !c(cu2Var) && !f25Var.g(cu2Var, this.i)) {
                        if (cu2Var.b == 18) {
                            this.k = true;
                        }
                        if (this.k) {
                            tb9 tb9Var2 = f25Var.y;
                            tb9Var2.sendMessageDelayed(Message.obtain(tb9Var2, 9, hpVar), 5000L);
                            return;
                        }
                        g(f25.d(hpVar, cu2Var));
                        return;
                    }
                    return;
                }
                g(f25.d(hpVar, cu2Var));
            }
        }
    }

    public final void m(xad xadVar) {
        hze.d(this.o.y);
        boolean q = this.b.q();
        LinkedList linkedList = this.a;
        if (q) {
            if (e(xadVar)) {
                h();
                return;
            } else {
                linkedList.add(xadVar);
                return;
            }
        }
        linkedList.add(xadVar);
        cu2 cu2Var = this.m;
        if (cu2Var != null && cu2Var.b()) {
            l(this.m, null);
        } else {
            o();
        }
    }

    public final void n() {
        f25 f25Var = this.o;
        hze.d(f25Var.y);
        Status status = f25.F;
        g(status);
        this.d.p(status, false);
        for (w96 w96Var : (w96[]) this.f.keySet().toArray(new w96[0])) {
            m(new sad(w96Var, new TaskCompletionSource()));
        }
        i(new cu2(4, null, null));
        if (this.b.q()) {
            f25Var.y.post(new mpa(new dr8(this, (byte) 28), (byte) 21));
        }
    }

    public final void o() {
        f25 f25Var = this.o;
        hze.d(f25Var.y);
        w15 w15Var = this.b;
        if (!w15Var.q() && !w15Var.r()) {
            try {
                int n = f25Var.h.n(f25Var.e, w15Var);
                if (n != 0) {
                    cu2 cu2Var = new cu2(n, null, null);
                    String name = w15Var.getClass().getName();
                    String cu2Var2 = cu2Var.toString();
                    StringBuilder sb = new StringBuilder(name.length() + 35 + cu2Var2.length());
                    sb.append("The service for ");
                    sb.append(name);
                    sb.append(" is not available: ");
                    sb.append(cu2Var2);
                    Log.w("GoogleApiManager", sb.toString());
                    l(cu2Var, null);
                    return;
                }
                w9d w9dVar = new w9d(f25Var, w15Var, this.c);
                if (w15Var.w()) {
                    iad iadVar = this.j;
                    hze.h(iadVar);
                    sna snaVar = iadVar.j;
                    if (snaVar != null) {
                        snaVar.c();
                    }
                    q0c q0cVar = iadVar.i;
                    q0cVar.h = Integer.valueOf(System.identityHashCode(iadVar));
                    mt5 mt5Var = iadVar.e;
                    Context context = iadVar.c;
                    tb9 tb9Var = iadVar.d;
                    iadVar.j = (sna) mt5Var.a(context, tb9Var.getLooper(), q0cVar, (una) q0cVar.f, iadVar, iadVar);
                    iadVar.k = w9dVar;
                    Set set = iadVar.f;
                    if (set != null && !set.isEmpty()) {
                        sna snaVar2 = iadVar.j;
                        snaVar2.getClass();
                        snaVar2.a(new hh0(snaVar2));
                    } else {
                        tb9Var.post(new mpa(iadVar));
                    }
                }
                try {
                    w15Var.a(w9dVar);
                } catch (SecurityException e) {
                    l(new cu2(10, null, null), e);
                }
            } catch (IllegalStateException e2) {
                l(new cu2(10, null, null), e2);
            }
        }
    }

    @Override
    public final void onConnected(Bundle bundle) {
        f25 f25Var = this.o;
        if (Looper.myLooper() == f25Var.y.getLooper()) {
            a();
            return;
        }
        f25Var.y.post(new mpa(this, (byte) 20));
    }

    @Override
    public final void onConnectionFailed(cu2 cu2Var) {
        l(cu2Var, null);
    }

    @Override
    public final void onConnectionSuspended(int i) {
        f25 f25Var = this.o;
        if (Looper.myLooper() == f25Var.y.getLooper()) {
            b(i);
            return;
        }
        f25Var.y.post(new gg0(this, i, (byte) 5));
    }
}
