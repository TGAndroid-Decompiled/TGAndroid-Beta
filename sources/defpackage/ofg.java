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
public final class ofg implements c55, d55 {
    public final w45 b;
    public final vp c;
    public final k49 d;
    public final int i;
    public final dgg j;
    public boolean k;
    public final f55 o;
    public final LinkedList a = new LinkedList();
    public final HashSet e = new HashSet();
    public final HashMap f = new HashMap();
    public final ArrayList l = new ArrayList();
    public gt2 m = null;
    public int n = 0;

    public ofg(f55 f55Var, z45 z45Var) {
        this.o = f55Var;
        Looper looper = f55Var.y.getLooper();
        oh2 a = z45Var.a();
        rna rnaVar = rna.a;
        xf4 xf4Var = new xf4((eu) a.b, null, (String) a.c, (String) a.d, rnaVar);
        w45 a2 = z45Var.d.a.a(z45Var.a, looper, xf4Var, z45Var.e, this, this);
        c00 c00Var = z45Var.c;
        if (c00Var != null && (a2 instanceof bi0)) {
            a2.y = c00Var;
        } else {
            String str = z45Var.b;
            if (str != null && (a2 instanceof bi0)) {
                a2.x = str;
            }
        }
        this.b = a2;
        this.c = z45Var.f;
        this.d = new k49((byte) 23);
        this.i = z45Var.h;
        if (a2.w()) {
            Context context = f55Var.e;
            od9 od9Var = f55Var.y;
            oh2 a3 = z45Var.a();
            this.j = new dgg(context, od9Var, new xf4((eu) a3.b, null, (String) a3.c, (String) a3.d, rnaVar));
            return;
        }
        this.j = null;
    }

    public final void a() {
        w45 w45Var = this.b;
        f55 f55Var = this.o;
        z6i.d(f55Var.y);
        this.m = null;
        i(gt2.f);
        if (this.k) {
            od9 od9Var = f55Var.y;
            vp vpVar = this.c;
            od9Var.removeMessages(11, vpVar);
            f55Var.y.removeMessages(9, vpVar);
            this.k = false;
        }
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            bgg bggVar = ((agg) it.next()).a;
            if (j(bggVar.b) != null) {
                it.remove();
            } else {
                try {
                    bggVar.e.a.accept(w45Var, new TaskCompletionSource());
                } catch (DeadObjectException unused) {
                    onConnectionSuspended(3);
                    w45Var.d("DeadObjectException thrown while calling register listener method.");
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
        z6i.d(this.o.y);
        this.m = null;
        this.k = true;
        String str = this.b.f;
        k49 k49Var = this.d;
        k49Var.getClass();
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
        k49Var.H0(new Status(20, sb.toString(), null, null), true);
        vp vpVar = this.c;
        f55 f55Var = this.o;
        od9 od9Var = f55Var.y;
        od9Var.sendMessageDelayed(Message.obtain(od9Var, 9, vpVar), 5000L);
        od9 od9Var2 = f55Var.y;
        od9Var2.sendMessageDelayed(Message.obtain(od9Var2, 11, vpVar), 120000L);
        SparseIntArray sparseIntArray = (SparseIntArray) f55Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        for (agg aggVar : this.f.values()) {
            aggVar.getClass();
        }
    }

    public final boolean c(gt2 gt2Var) {
        synchronized (f55.K) {
            this.o.getClass();
        }
        return false;
    }

    public final void d() {
        LinkedList linkedList = this.a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            sgg sggVar = (sgg) arrayList.get(i);
            if (this.b.q()) {
                if (e(sggVar)) {
                    linkedList.remove(sggVar);
                }
            } else {
                return;
            }
        }
    }

    public final boolean e(sgg sggVar) {
        if (!(sggVar instanceof wfg)) {
            k49 k49Var = this.d;
            w45 w45Var = this.b;
            sggVar.c(k49Var, w45Var.w());
            try {
                sggVar.d(this);
                return true;
            } catch (DeadObjectException unused) {
                onConnectionSuspended(1);
                w45Var.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        wfg wfgVar = (wfg) sggVar;
        sa4 j = j(wfgVar.f(this));
        if (j == null) {
            k49 k49Var2 = this.d;
            w45 w45Var2 = this.b;
            sggVar.c(k49Var2, w45Var2.w());
            try {
                sggVar.d(this);
                return true;
            } catch (DeadObjectException unused2) {
                onConnectionSuspended(1);
                w45Var2.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        String name = this.b.getClass().getName();
        String str = j.a;
        long b = j.b();
        int length = name.length();
        StringBuilder sb = new StringBuilder(length + 53 + String.valueOf(str).length() + 2 + String.valueOf(b).length() + 2);
        dd8.r(sb, name, " could not execute call because it requires feature (", str, ", ");
        sb.append(b);
        sb.append(").");
        Log.w("GoogleApiManager", sb.toString());
        f55 f55Var = this.o;
        if (f55Var.H && wfgVar.g(this)) {
            int h = wfgVar.h(this);
            pfg pfgVar = new pfg(this.c, j);
            ArrayList arrayList = this.l;
            int indexOf = arrayList.indexOf(pfgVar);
            if (indexOf >= 0) {
                pfg pfgVar2 = (pfg) arrayList.get(indexOf);
                f55Var.y.removeMessages(15, pfgVar2);
                f55Var.y.sendMessageDelayed(Message.obtain(f55Var.y, 15, pfgVar2), 5000L);
                return false;
            }
            arrayList.add(pfgVar);
            f55Var.y.sendMessageDelayed(Message.obtain(f55Var.y, 15, pfgVar), 5000L);
            f55Var.y.sendMessageDelayed(Message.obtain(f55Var.y, 16, pfgVar), 120000L);
            gt2 gt2Var = new gt2(1, 2, null, null, Integer.valueOf(h));
            if (!c(gt2Var)) {
                if (f55Var.g(gt2Var, this.i)) {
                    String str2 = j.a;
                    long b2 = j.b();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 55 + String.valueOf(b2).length());
                    qp8.A("Notification displayed for missing feature: ", str2, ", version: ", sb2);
                    sb2.append(b2);
                    Log.w("GoogleApiManager", sb2.toString());
                    return false;
                }
                return false;
            }
            String str3 = j.a;
            long b3 = j.b();
            StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 61 + String.valueOf(b3).length());
            qp8.A("A dialog should be displayed for missing feature: ", str3, ", version: ", sb3);
            sb3.append(b3);
            Log.w("GoogleApiManager", sb3.toString());
            return false;
        }
        wfgVar.b(new fhf(j));
        return true;
    }

    public final void f(Status status, RuntimeException runtimeException, boolean z) {
        boolean z2;
        z6i.d(this.o.y);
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
                sgg sggVar = (sgg) it.next();
                if (!z || sggVar.a == 2) {
                    if (status != null) {
                        sggVar.a(status);
                    } else {
                        sggVar.b(runtimeException);
                    }
                    it.remove();
                }
            }
            return;
        }
        qf6.j("Status XOR exception should be null");
    }

    public final void g(Status status) {
        z6i.d(this.o.y);
        f(status, null, false);
    }

    public final void h() {
        f55 f55Var = this.o;
        od9 od9Var = f55Var.y;
        vp vpVar = this.c;
        od9Var.removeMessages(12, vpVar);
        od9 od9Var2 = f55Var.y;
        od9Var2.sendMessageDelayed(od9Var2.obtainMessage(12, vpVar), f55Var.a);
    }

    public final void i(gt2 gt2Var) {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (t5i.a(gt2Var, gt2.f)) {
                    w45 w45Var = this.b;
                    if (!w45Var.q() || w45Var.g == null) {
                        tk4.h("Failed to connect when checking package");
                        return;
                    }
                }
                throw null;
            }
            v8f.e();
            return;
        }
        hashSet.clear();
    }

    public final sa4 j(sa4[] sa4VarArr) {
        sa4[] sa4VarArr2;
        if (sa4VarArr != null && sa4VarArr.length != 0) {
            g0i g0iVar = this.b.B;
            if (g0iVar == null) {
                sa4VarArr2 = null;
            } else {
                sa4VarArr2 = g0iVar.b;
            }
            if (sa4VarArr2 == null) {
                sa4VarArr2 = new sa4[0];
            }
            zoa zoaVar = new zoa(sa4VarArr2.length);
            for (sa4 sa4Var : sa4VarArr2) {
                zoaVar.put(sa4Var.a, Long.valueOf(sa4Var.b()));
            }
            for (sa4 sa4Var2 : sa4VarArr) {
                Long l = (Long) zoaVar.get(sa4Var2.a);
                if (l == null || l.longValue() < sa4Var2.b()) {
                    return sa4Var2;
                }
            }
        }
        return null;
    }

    public final void k(gt2 gt2Var) {
        z6i.d(this.o.y);
        w45 w45Var = this.b;
        String name = w45Var.getClass().getName();
        String valueOf = String.valueOf(gt2Var);
        StringBuilder sb = new StringBuilder(name.length() + 25 + valueOf.length());
        sb.append("onSignInFailed for ");
        sb.append(name);
        sb.append(" with ");
        sb.append(valueOf);
        w45Var.d(sb.toString());
        l(gt2Var, null);
    }

    public final void l(gt2 gt2Var, RuntimeException runtimeException) {
        pna pnaVar;
        f55 f55Var = this.o;
        z6i.d(f55Var.y);
        dgg dggVar = this.j;
        if (dggVar != null && (pnaVar = dggVar.j) != null) {
            pnaVar.c();
        }
        z6i.d(this.o.y);
        this.m = null;
        SparseIntArray sparseIntArray = (SparseIntArray) f55Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        i(gt2Var);
        if ((this.b instanceof dhg) && gt2Var.b != 24) {
            f55Var.b = true;
            od9 od9Var = f55Var.y;
            od9Var.sendMessageDelayed(od9Var.obtainMessage(19), 300000L);
        }
        int i = gt2Var.b;
        if (i == 4) {
            g(f55.J);
        } else if (i == 25) {
            g(f55.d(this.c, gt2Var));
        } else {
            LinkedList linkedList = this.a;
            if (linkedList.isEmpty()) {
                this.m = gt2Var;
            } else if (runtimeException != null) {
                z6i.d(f55Var.y);
                f(null, runtimeException, false);
            } else {
                boolean z = f55Var.H;
                vp vpVar = this.c;
                if (z) {
                    f(f55.d(vpVar, gt2Var), null, true);
                    if (!linkedList.isEmpty() && !c(gt2Var) && !f55Var.g(gt2Var, this.i)) {
                        if (gt2Var.b == 18) {
                            this.k = true;
                        }
                        if (this.k) {
                            od9 od9Var2 = f55Var.y;
                            od9Var2.sendMessageDelayed(Message.obtain(od9Var2, 9, vpVar), 5000L);
                            return;
                        }
                        g(f55.d(vpVar, gt2Var));
                        return;
                    }
                    return;
                }
                g(f55.d(vpVar, gt2Var));
            }
        }
    }

    public final void m(sgg sggVar) {
        z6i.d(this.o.y);
        boolean q = this.b.q();
        LinkedList linkedList = this.a;
        if (q) {
            if (e(sggVar)) {
                h();
                return;
            } else {
                linkedList.add(sggVar);
                return;
            }
        }
        linkedList.add(sggVar);
        gt2 gt2Var = this.m;
        if (gt2Var != null && gt2Var.b()) {
            l(this.m, null);
        } else {
            o();
        }
    }

    public final void n() {
        f55 f55Var = this.o;
        z6i.d(f55Var.y);
        Status status = f55.I;
        g(status);
        this.d.H0(status, false);
        for (jb6 jb6Var : (jb6[]) this.f.keySet().toArray(new jb6[0])) {
            m(new ngg(jb6Var, new TaskCompletionSource()));
        }
        i(new gt2(4, null, null));
        if (this.b.q()) {
            f55Var.y.post(new o6a(new y6g(this, (byte) 1), (byte) 29));
        }
    }

    public final void o() {
        f55 f55Var = this.o;
        z6i.d(f55Var.y);
        w45 w45Var = this.b;
        if (!w45Var.q() && !w45Var.r()) {
            try {
                int C0 = f55Var.h.C0(f55Var.e, w45Var);
                if (C0 != 0) {
                    gt2 gt2Var = new gt2(C0, null, null);
                    String name = w45Var.getClass().getName();
                    String gt2Var2 = gt2Var.toString();
                    StringBuilder sb = new StringBuilder(name.length() + 35 + gt2Var2.length());
                    sb.append("The service for ");
                    sb.append(name);
                    sb.append(" is not available: ");
                    sb.append(gt2Var2);
                    Log.w("GoogleApiManager", sb.toString());
                    l(gt2Var, null);
                    return;
                }
                qfg qfgVar = new qfg(f55Var, w45Var, this.c);
                if (w45Var.w()) {
                    dgg dggVar = this.j;
                    z6i.h(dggVar);
                    pna pnaVar = dggVar.j;
                    if (pnaVar != null) {
                        pnaVar.c();
                    }
                    xf4 xf4Var = dggVar.i;
                    xf4Var.h = Integer.valueOf(System.identityHashCode(dggVar));
                    iv5 iv5Var = dggVar.e;
                    Context context = dggVar.c;
                    od9 od9Var = dggVar.d;
                    dggVar.j = (pna) iv5Var.a(context, od9Var.getLooper(), xf4Var, (rna) xf4Var.f, dggVar, dggVar);
                    dggVar.k = qfgVar;
                    Set set = dggVar.f;
                    if (set != null && !set.isEmpty()) {
                        pna pnaVar2 = dggVar.j;
                        pnaVar2.getClass();
                        pnaVar2.a(new ai0(pnaVar2));
                    } else {
                        od9Var.post(new cgg(dggVar));
                    }
                }
                try {
                    w45Var.a(qfgVar);
                } catch (SecurityException e) {
                    l(new gt2(10, null, null), e);
                }
            } catch (IllegalStateException e2) {
                l(new gt2(10, null, null), e2);
            }
        }
    }

    @Override
    public final void onConnected(Bundle bundle) {
        f55 f55Var = this.o;
        if (Looper.myLooper() == f55Var.y.getLooper()) {
            a();
            return;
        }
        f55Var.y.post(new o6a(this, (byte) 28));
    }

    @Override
    public final void onConnectionFailed(gt2 gt2Var) {
        l(gt2Var, null);
    }

    @Override
    public final void onConnectionSuspended(int i) {
        f55 f55Var = this.o;
        if (Looper.myLooper() == f55Var.y.getLooper()) {
            b(i);
            return;
        }
        f55Var.y.post(new zg0(this, i, (byte) 5));
    }
}
