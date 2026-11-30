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
public final class abd implements b25, c25 {
    public final v15 b;
    public final ho c;
    public final ylc d;
    public final int i;
    public final obd j;
    public boolean k;
    public final e25 o;
    public final LinkedList a = new LinkedList();
    public final HashSet e = new HashSet();
    public final HashMap f = new HashMap();
    public final ArrayList l = new ArrayList();
    public gt2 m = null;
    public int n = 0;

    public abd(e25 e25Var, y15 y15Var) {
        this.o = e25Var;
        Looper looper = e25Var.y.getLooper();
        wz6 a = y15Var.a();
        soa soaVar = soa.a;
        ie4 ie4Var = new ie4((rs) a.b, null, (String) a.c, (String) a.d, soaVar);
        v15 a2 = y15Var.d.a.a(y15Var.a, looper, ie4Var, y15Var.e, this, this);
        gy gyVar = y15Var.c;
        if (gyVar != null && (a2 instanceof hg0)) {
            a2.y = gyVar;
        } else {
            String str = y15Var.b;
            if (str != null && (a2 instanceof hg0)) {
                a2.x = str;
            }
        }
        this.b = a2;
        this.c = y15Var.f;
        this.d = new ylc((byte) 4);
        this.i = y15Var.h;
        if (a2.w()) {
            Context context = e25Var.e;
            qc9 qc9Var = e25Var.y;
            wz6 a3 = y15Var.a();
            this.j = new obd(context, qc9Var, new ie4((rs) a3.b, null, (String) a3.c, (String) a3.d, soaVar));
            return;
        }
        this.j = null;
    }

    public final void a() {
        v15 v15Var = this.b;
        e25 e25Var = this.o;
        r0f.d(e25Var.y);
        this.m = null;
        i(gt2.f);
        if (this.k) {
            qc9 qc9Var = e25Var.y;
            ho hoVar = this.c;
            qc9Var.removeMessages(11, hoVar);
            e25Var.y.removeMessages(9, hoVar);
            this.k = false;
        }
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            nbd nbdVar = ((mbd) it.next()).a;
            if (j(nbdVar.b) != null) {
                it.remove();
            } else {
                try {
                    nbdVar.e.a.accept(v15Var, new TaskCompletionSource());
                } catch (DeadObjectException unused) {
                    onConnectionSuspended(3);
                    v15Var.d("DeadObjectException thrown while calling register listener method.");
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
        r0f.d(this.o.y);
        this.m = null;
        this.k = true;
        String str = this.b.f;
        ylc ylcVar = this.d;
        ylcVar.getClass();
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
        ylcVar.h(new Status(20, sb.toString(), null, null), true);
        ho hoVar = this.c;
        e25 e25Var = this.o;
        qc9 qc9Var = e25Var.y;
        qc9Var.sendMessageDelayed(Message.obtain(qc9Var, 9, hoVar), 5000L);
        qc9 qc9Var2 = e25Var.y;
        qc9Var2.sendMessageDelayed(Message.obtain(qc9Var2, 11, hoVar), 120000L);
        SparseIntArray sparseIntArray = (SparseIntArray) e25Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        for (mbd mbdVar : this.f.values()) {
            mbdVar.getClass();
        }
    }

    public final boolean c(gt2 gt2Var) {
        synchronized (e25.H) {
            this.o.getClass();
        }
        return false;
    }

    public final void d() {
        LinkedList linkedList = this.a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            dcd dcdVar = (dcd) arrayList.get(i);
            if (this.b.q()) {
                if (e(dcdVar)) {
                    linkedList.remove(dcdVar);
                }
            } else {
                return;
            }
        }
    }

    public final boolean e(dcd dcdVar) {
        if (!(dcdVar instanceof ibd)) {
            ylc ylcVar = this.d;
            v15 v15Var = this.b;
            dcdVar.c(ylcVar, v15Var.w());
            try {
                dcdVar.d(this);
                return true;
            } catch (DeadObjectException unused) {
                onConnectionSuspended(1);
                v15Var.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        ibd ibdVar = (ibd) dcdVar;
        l94 j = j(ibdVar.f(this));
        if (j == null) {
            ylc ylcVar2 = this.d;
            v15 v15Var2 = this.b;
            dcdVar.c(ylcVar2, v15Var2.w());
            try {
                dcdVar.d(this);
                return true;
            } catch (DeadObjectException unused2) {
                onConnectionSuspended(1);
                v15Var2.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        String name = this.b.getClass().getName();
        String str = j.a;
        long b = j.b();
        int length = name.length();
        StringBuilder sb = new StringBuilder(length + 53 + String.valueOf(str).length() + 2 + String.valueOf(b).length() + 2);
        uv6.v(sb, name, " could not execute call because it requires feature (", str, ", ");
        sb.append(b);
        sb.append(").");
        Log.w("GoogleApiManager", sb.toString());
        e25 e25Var = this.o;
        if (e25Var.E && ibdVar.g(this)) {
            int h = ibdVar.h(this);
            bbd bbdVar = new bbd(this.c, j);
            ArrayList arrayList = this.l;
            int indexOf = arrayList.indexOf(bbdVar);
            if (indexOf >= 0) {
                bbd bbdVar2 = (bbd) arrayList.get(indexOf);
                e25Var.y.removeMessages(15, bbdVar2);
                e25Var.y.sendMessageDelayed(Message.obtain(e25Var.y, 15, bbdVar2), 5000L);
                return false;
            }
            arrayList.add(bbdVar);
            e25Var.y.sendMessageDelayed(Message.obtain(e25Var.y, 15, bbdVar), 5000L);
            e25Var.y.sendMessageDelayed(Message.obtain(e25Var.y, 16, bbdVar), 120000L);
            gt2 gt2Var = new gt2(1, 2, null, null, Integer.valueOf(h));
            if (!c(gt2Var)) {
                if (e25Var.g(gt2Var, this.i)) {
                    String str2 = j.a;
                    long b2 = j.b();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 55 + String.valueOf(b2).length());
                    tn8.z("Notification displayed for missing feature: ", str2, ", version: ", sb2);
                    sb2.append(b2);
                    Log.w("GoogleApiManager", sb2.toString());
                    return false;
                }
                return false;
            }
            String str3 = j.a;
            long b3 = j.b();
            StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 61 + String.valueOf(b3).length());
            tn8.z("A dialog should be displayed for missing feature: ", str3, ", version: ", sb3);
            sb3.append(b3);
            Log.w("GoogleApiManager", sb3.toString());
            return false;
        }
        ibdVar.b(new cec(j));
        return true;
    }

    public final void f(Status status, RuntimeException runtimeException, boolean z) {
        boolean z2;
        r0f.d(this.o.y);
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
                dcd dcdVar = (dcd) it.next();
                if (!z || dcdVar.a == 2) {
                    if (status != null) {
                        dcdVar.a(status);
                    } else {
                        dcdVar.b(runtimeException);
                    }
                    it.remove();
                }
            }
            return;
        }
        wd6.i("Status XOR exception should be null");
    }

    public final void g(Status status) {
        r0f.d(this.o.y);
        f(status, null, false);
    }

    public final void h() {
        e25 e25Var = this.o;
        qc9 qc9Var = e25Var.y;
        ho hoVar = this.c;
        qc9Var.removeMessages(12, hoVar);
        qc9 qc9Var2 = e25Var.y;
        qc9Var2.sendMessageDelayed(qc9Var2.obtainMessage(12, hoVar), e25Var.a);
    }

    public final void i(gt2 gt2Var) {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (nze.a(gt2Var, gt2.f)) {
                    v15 v15Var = this.b;
                    if (!v15Var.q() || v15Var.g == null) {
                        oj4.i("Failed to connect when checking package");
                        return;
                    }
                }
                throw null;
            }
            fhc.d();
            return;
        }
        hashSet.clear();
    }

    public final l94 j(l94[] l94VarArr) {
        l94[] l94VarArr2;
        if (l94VarArr != null && l94VarArr.length != 0) {
            ewe eweVar = this.b.B;
            if (eweVar == null) {
                l94VarArr2 = null;
            } else {
                l94VarArr2 = eweVar.b;
            }
            if (l94VarArr2 == null) {
                l94VarArr2 = new l94[0];
            }
            npa npaVar = new npa(l94VarArr2.length);
            for (l94 l94Var : l94VarArr2) {
                npaVar.put(l94Var.a, Long.valueOf(l94Var.b()));
            }
            for (l94 l94Var2 : l94VarArr) {
                Long l = (Long) npaVar.get(l94Var2.a);
                if (l == null || l.longValue() < l94Var2.b()) {
                    return l94Var2;
                }
            }
        }
        return null;
    }

    public final void k(gt2 gt2Var) {
        r0f.d(this.o.y);
        v15 v15Var = this.b;
        String name = v15Var.getClass().getName();
        String valueOf = String.valueOf(gt2Var);
        StringBuilder sb = new StringBuilder(name.length() + 25 + valueOf.length());
        sb.append("onSignInFailed for ");
        sb.append(name);
        sb.append(" with ");
        sb.append(valueOf);
        v15Var.d(sb.toString());
        l(gt2Var, null);
    }

    public final void l(gt2 gt2Var, RuntimeException runtimeException) {
        qoa qoaVar;
        e25 e25Var = this.o;
        r0f.d(e25Var.y);
        obd obdVar = this.j;
        if (obdVar != null && (qoaVar = obdVar.j) != null) {
            qoaVar.c();
        }
        r0f.d(this.o.y);
        this.m = null;
        SparseIntArray sparseIntArray = (SparseIntArray) e25Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        i(gt2Var);
        if ((this.b instanceof ocd) && gt2Var.b != 24) {
            e25Var.b = true;
            qc9 qc9Var = e25Var.y;
            qc9Var.sendMessageDelayed(qc9Var.obtainMessage(19), 300000L);
        }
        int i = gt2Var.b;
        if (i == 4) {
            g(e25.G);
        } else if (i == 25) {
            g(e25.d(this.c, gt2Var));
        } else {
            LinkedList linkedList = this.a;
            if (linkedList.isEmpty()) {
                this.m = gt2Var;
            } else if (runtimeException != null) {
                r0f.d(e25Var.y);
                f(null, runtimeException, false);
            } else {
                boolean z = e25Var.E;
                ho hoVar = this.c;
                if (z) {
                    f(e25.d(hoVar, gt2Var), null, true);
                    if (!linkedList.isEmpty() && !c(gt2Var) && !e25Var.g(gt2Var, this.i)) {
                        if (gt2Var.b == 18) {
                            this.k = true;
                        }
                        if (this.k) {
                            qc9 qc9Var2 = e25Var.y;
                            qc9Var2.sendMessageDelayed(Message.obtain(qc9Var2, 9, hoVar), 5000L);
                            return;
                        }
                        g(e25.d(hoVar, gt2Var));
                        return;
                    }
                    return;
                }
                g(e25.d(hoVar, gt2Var));
            }
        }
    }

    public final void m(dcd dcdVar) {
        r0f.d(this.o.y);
        boolean q = this.b.q();
        LinkedList linkedList = this.a;
        if (q) {
            if (e(dcdVar)) {
                h();
                return;
            } else {
                linkedList.add(dcdVar);
                return;
            }
        }
        linkedList.add(dcdVar);
        gt2 gt2Var = this.m;
        if (gt2Var != null && gt2Var.b()) {
            l(this.m, null);
        } else {
            o();
        }
    }

    public final void n() {
        e25 e25Var = this.o;
        r0f.d(e25Var.y);
        Status status = e25.F;
        g(status);
        this.d.h(status, false);
        for (ea6 ea6Var : (ea6[]) this.f.keySet().toArray(new ea6[0])) {
            m(new ybd(ea6Var, new TaskCompletionSource()));
        }
        i(new gt2(4, null, null));
        if (this.b.q()) {
            e25Var.y.post(new mqa(new es8(this, (byte) 28), (byte) 21));
        }
    }

    public final void o() {
        e25 e25Var = this.o;
        r0f.d(e25Var.y);
        v15 v15Var = this.b;
        if (!v15Var.q() && !v15Var.r()) {
            try {
                int f = e25Var.h.f(e25Var.e, v15Var);
                if (f != 0) {
                    gt2 gt2Var = new gt2(f, null, null);
                    String name = v15Var.getClass().getName();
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
                cbd cbdVar = new cbd(e25Var, v15Var, this.c);
                if (v15Var.w()) {
                    obd obdVar = this.j;
                    r0f.h(obdVar);
                    qoa qoaVar = obdVar.j;
                    if (qoaVar != null) {
                        qoaVar.c();
                    }
                    ie4 ie4Var = obdVar.i;
                    ie4Var.h = Integer.valueOf(System.identityHashCode(obdVar));
                    ut5 ut5Var = obdVar.e;
                    Context context = obdVar.c;
                    qc9 qc9Var = obdVar.d;
                    obdVar.j = (qoa) ut5Var.a(context, qc9Var.getLooper(), ie4Var, (soa) ie4Var.f, obdVar, obdVar);
                    obdVar.k = cbdVar;
                    Set set = obdVar.f;
                    if (set != null && !set.isEmpty()) {
                        qoa qoaVar2 = obdVar.j;
                        qoaVar2.getClass();
                        qoaVar2.a(new gg0(qoaVar2));
                    } else {
                        qc9Var.post(new mqa(obdVar));
                    }
                }
                try {
                    v15Var.a(cbdVar);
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
        e25 e25Var = this.o;
        if (Looper.myLooper() == e25Var.y.getLooper()) {
            a();
            return;
        }
        e25Var.y.post(new mqa(this, (byte) 20));
    }

    @Override
    public final void onConnectionFailed(gt2 gt2Var) {
        l(gt2Var, null);
    }

    @Override
    public final void onConnectionSuspended(int i) {
        e25 e25Var = this.o;
        if (Looper.myLooper() == e25Var.y.getLooper()) {
            b(i);
            return;
        }
        e25Var.y.post(new gf0(this, i, (byte) 5));
    }
}
