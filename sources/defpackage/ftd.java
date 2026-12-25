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
public final class ftd implements bc5, cc5 {
    public final vb5 b;
    public final iq c;
    public final t7b d;
    public final int i;
    public final ttd j;
    public boolean k;
    public final ec5 o;
    public final LinkedList a = new LinkedList();
    public final HashSet e = new HashSet();
    public final HashMap f = new HashMap();
    public final ArrayList l = new ArrayList();
    public tx2 m = null;
    public int n = 0;

    public ftd(ec5 ec5Var, yb5 yb5Var) {
        this.o = ec5Var;
        Looper looper = ec5Var.y.getLooper();
        ma7 a = yb5Var.a();
        v2b v2bVar = v2b.a;
        yl4 yl4Var = new yl4((tu) a.b, null, (String) a.c, (String) a.d, v2bVar);
        vb5 a2 = yb5Var.d.a.a(yb5Var.a, looper, yl4Var, yb5Var.e, this, this);
        x00 x00Var = yb5Var.c;
        if (x00Var != null && (a2 instanceof dj0)) {
            a2.y = x00Var;
        } else {
            String str = yb5Var.b;
            if (str != null && (a2 instanceof dj0)) {
                a2.x = str;
            }
        }
        this.b = a2;
        this.c = yb5Var.f;
        this.d = new t7b((byte) 11);
        this.i = yb5Var.h;
        if (a2.w()) {
            Context context = ec5Var.e;
            rp9 rp9Var = ec5Var.y;
            ma7 a3 = yb5Var.a();
            this.j = new ttd(context, rp9Var, new yl4((tu) a3.b, null, (String) a3.c, (String) a3.d, v2bVar));
            return;
        }
        this.j = null;
    }

    public final void a() {
        vb5 vb5Var = this.b;
        ec5 ec5Var = this.o;
        rjf.d(ec5Var.y);
        this.m = null;
        i(tx2.f);
        if (this.k) {
            rp9 rp9Var = ec5Var.y;
            iq iqVar = this.c;
            rp9Var.removeMessages(11, iqVar);
            ec5Var.y.removeMessages(9, iqVar);
            this.k = false;
        }
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            std stdVar = ((rtd) it.next()).a;
            if (j(stdVar.b) != null) {
                it.remove();
            } else {
                try {
                    stdVar.e.a.accept(vb5Var, new TaskCompletionSource());
                } catch (DeadObjectException unused) {
                    onConnectionSuspended(3);
                    vb5Var.d("DeadObjectException thrown while calling register listener method.");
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
        rjf.d(this.o.y);
        this.m = null;
        this.k = true;
        String str = this.b.f;
        t7b t7bVar = this.d;
        t7bVar.getClass();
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
        t7bVar.I(new Status(20, sb.toString(), null, null), true);
        iq iqVar = this.c;
        ec5 ec5Var = this.o;
        rp9 rp9Var = ec5Var.y;
        rp9Var.sendMessageDelayed(Message.obtain(rp9Var, 9, iqVar), 5000L);
        rp9 rp9Var2 = ec5Var.y;
        rp9Var2.sendMessageDelayed(Message.obtain(rp9Var2, 11, iqVar), 120000L);
        SparseIntArray sparseIntArray = (SparseIntArray) ec5Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        for (rtd rtdVar : this.f.values()) {
            rtdVar.getClass();
        }
    }

    public final boolean c(tx2 tx2Var) {
        synchronized (ec5.K) {
            this.o.getClass();
        }
        return false;
    }

    public final void d() {
        LinkedList linkedList = this.a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            iud iudVar = (iud) arrayList.get(i);
            if (this.b.q()) {
                if (e(iudVar)) {
                    linkedList.remove(iudVar);
                }
            } else {
                return;
            }
        }
    }

    public final boolean e(iud iudVar) {
        if (!(iudVar instanceof ntd)) {
            t7b t7bVar = this.d;
            vb5 vb5Var = this.b;
            iudVar.c(t7bVar, vb5Var.w());
            try {
                iudVar.d(this);
                return true;
            } catch (DeadObjectException unused) {
                onConnectionSuspended(1);
                vb5Var.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        ntd ntdVar = (ntd) iudVar;
        ng4 j = j(ntdVar.f(this));
        if (j == null) {
            t7b t7bVar2 = this.d;
            vb5 vb5Var2 = this.b;
            iudVar.c(t7bVar2, vb5Var2.w());
            try {
                iudVar.d(this);
                return true;
            } catch (DeadObjectException unused2) {
                onConnectionSuspended(1);
                vb5Var2.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        String name = this.b.getClass().getName();
        String str = j.a;
        long b = j.b();
        int length = name.length();
        StringBuilder sb = new StringBuilder(length + 53 + String.valueOf(str).length() + 2 + String.valueOf(b).length() + 2);
        jz6.w(sb, name, " could not execute call because it requires feature (", str, ", ");
        sb.append(b);
        sb.append(").");
        Log.w("GoogleApiManager", sb.toString());
        ec5 ec5Var = this.o;
        if (ec5Var.H && ntdVar.g(this)) {
            int h = ntdVar.h(this);
            gtd gtdVar = new gtd(this.c, j);
            ArrayList arrayList = this.l;
            int indexOf = arrayList.indexOf(gtdVar);
            if (indexOf >= 0) {
                gtd gtdVar2 = (gtd) arrayList.get(indexOf);
                ec5Var.y.removeMessages(15, gtdVar2);
                ec5Var.y.sendMessageDelayed(Message.obtain(ec5Var.y, 15, gtdVar2), 5000L);
                return false;
            }
            arrayList.add(gtdVar);
            ec5Var.y.sendMessageDelayed(Message.obtain(ec5Var.y, 15, gtdVar), 5000L);
            ec5Var.y.sendMessageDelayed(Message.obtain(ec5Var.y, 16, gtdVar), 120000L);
            tx2 tx2Var = new tx2(1, 2, null, null, Integer.valueOf(h));
            if (!c(tx2Var)) {
                if (ec5Var.g(tx2Var, this.i)) {
                    String str2 = j.a;
                    long b2 = j.b();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 55 + String.valueOf(b2).length());
                    k09.A("Notification displayed for missing feature: ", str2, ", version: ", sb2);
                    sb2.append(b2);
                    Log.w("GoogleApiManager", sb2.toString());
                    return false;
                }
                return false;
            }
            String str3 = j.a;
            long b3 = j.b();
            StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 61 + String.valueOf(b3).length());
            k09.A("A dialog should be displayed for missing feature: ", str3, ", version: ", sb3);
            sb3.append(b3);
            Log.w("GoogleApiManager", sb3.toString());
            return false;
        }
        ntdVar.b(new fuc(j));
        return true;
    }

    public final void f(Status status, RuntimeException runtimeException, boolean z) {
        boolean z2;
        rjf.d(this.o.y);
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
                iud iudVar = (iud) it.next();
                if (!z || iudVar.a == 2) {
                    if (status != null) {
                        iudVar.a(status);
                    } else {
                        iudVar.b(runtimeException);
                    }
                    it.remove();
                }
            }
            return;
        }
        to6.k("Status XOR exception should be null");
    }

    public final void g(Status status) {
        rjf.d(this.o.y);
        f(status, null, false);
    }

    public final void h() {
        ec5 ec5Var = this.o;
        rp9 rp9Var = ec5Var.y;
        iq iqVar = this.c;
        rp9Var.removeMessages(12, iqVar);
        rp9 rp9Var2 = ec5Var.y;
        rp9Var2.sendMessageDelayed(rp9Var2.obtainMessage(12, iqVar), ec5Var.a);
    }

    public final void i(tx2 tx2Var) {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (lif.a(tx2Var, tx2.f)) {
                    vb5 vb5Var = this.b;
                    if (!vb5Var.q() || vb5Var.g == null) {
                        hr4.g("Failed to connect when checking package");
                        return;
                    }
                }
                throw null;
            }
            qac.n();
            return;
        }
        hashSet.clear();
    }

    public final ng4 j(ng4[] ng4VarArr) {
        ng4[] ng4VarArr2;
        if (ng4VarArr != null && ng4VarArr.length != 0) {
            cef cefVar = this.b.B;
            if (cefVar == null) {
                ng4VarArr2 = null;
            } else {
                ng4VarArr2 = cefVar.b;
            }
            if (ng4VarArr2 == null) {
                ng4VarArr2 = new ng4[0];
            }
            f4b f4bVar = new f4b(ng4VarArr2.length);
            for (ng4 ng4Var : ng4VarArr2) {
                f4bVar.put(ng4Var.a, Long.valueOf(ng4Var.b()));
            }
            for (ng4 ng4Var2 : ng4VarArr) {
                Long l = (Long) f4bVar.get(ng4Var2.a);
                if (l == null || l.longValue() < ng4Var2.b()) {
                    return ng4Var2;
                }
            }
        }
        return null;
    }

    public final void k(tx2 tx2Var) {
        rjf.d(this.o.y);
        vb5 vb5Var = this.b;
        String name = vb5Var.getClass().getName();
        String valueOf = String.valueOf(tx2Var);
        StringBuilder sb = new StringBuilder(name.length() + 25 + valueOf.length());
        sb.append("onSignInFailed for ");
        sb.append(name);
        sb.append(" with ");
        sb.append(valueOf);
        vb5Var.d(sb.toString());
        l(tx2Var, null);
    }

    public final void l(tx2 tx2Var, RuntimeException runtimeException) {
        t2b t2bVar;
        ec5 ec5Var = this.o;
        rjf.d(ec5Var.y);
        ttd ttdVar = this.j;
        if (ttdVar != null && (t2bVar = ttdVar.j) != null) {
            t2bVar.c();
        }
        rjf.d(this.o.y);
        this.m = null;
        SparseIntArray sparseIntArray = (SparseIntArray) ec5Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        i(tx2Var);
        if ((this.b instanceof vud) && tx2Var.b != 24) {
            ec5Var.b = true;
            rp9 rp9Var = ec5Var.y;
            rp9Var.sendMessageDelayed(rp9Var.obtainMessage(19), 300000L);
        }
        int i = tx2Var.b;
        if (i == 4) {
            g(ec5.J);
        } else if (i == 25) {
            g(ec5.d(this.c, tx2Var));
        } else {
            LinkedList linkedList = this.a;
            if (linkedList.isEmpty()) {
                this.m = tx2Var;
            } else if (runtimeException != null) {
                rjf.d(ec5Var.y);
                f(null, runtimeException, false);
            } else {
                boolean z = ec5Var.H;
                iq iqVar = this.c;
                if (z) {
                    f(ec5.d(iqVar, tx2Var), null, true);
                    if (!linkedList.isEmpty() && !c(tx2Var) && !ec5Var.g(tx2Var, this.i)) {
                        if (tx2Var.b == 18) {
                            this.k = true;
                        }
                        if (this.k) {
                            rp9 rp9Var2 = ec5Var.y;
                            rp9Var2.sendMessageDelayed(Message.obtain(rp9Var2, 9, iqVar), 5000L);
                            return;
                        }
                        g(ec5.d(iqVar, tx2Var));
                        return;
                    }
                    return;
                }
                g(ec5.d(iqVar, tx2Var));
            }
        }
    }

    public final void m(iud iudVar) {
        rjf.d(this.o.y);
        boolean q = this.b.q();
        LinkedList linkedList = this.a;
        if (q) {
            if (e(iudVar)) {
                h();
                return;
            } else {
                linkedList.add(iudVar);
                return;
            }
        }
        linkedList.add(iudVar);
        tx2 tx2Var = this.m;
        if (tx2Var != null && tx2Var.b()) {
            l(this.m, null);
        } else {
            o();
        }
    }

    public final void n() {
        ec5 ec5Var = this.o;
        rjf.d(ec5Var.y);
        Status status = ec5.I;
        g(status);
        this.d.I(status, false);
        for (cl6 cl6Var : (cl6[]) this.f.keySet().toArray(new cl6[0])) {
            m(new dud(cl6Var, new TaskCompletionSource()));
        }
        i(new tx2(4, null, null));
        if (this.b.q()) {
            ec5Var.y.post(new l2b(new kkd(this, (byte) 1), (byte) 23));
        }
    }

    public final void o() {
        ec5 ec5Var = this.o;
        rjf.d(ec5Var.y);
        vb5 vb5Var = this.b;
        if (!vb5Var.q() && !vb5Var.r()) {
            try {
                int G = ec5Var.h.G(ec5Var.e, vb5Var);
                if (G != 0) {
                    tx2 tx2Var = new tx2(G, null, null);
                    String name = vb5Var.getClass().getName();
                    String tx2Var2 = tx2Var.toString();
                    StringBuilder sb = new StringBuilder(name.length() + 35 + tx2Var2.length());
                    sb.append("The service for ");
                    sb.append(name);
                    sb.append(" is not available: ");
                    sb.append(tx2Var2);
                    Log.w("GoogleApiManager", sb.toString());
                    l(tx2Var, null);
                    return;
                }
                htd htdVar = new htd(ec5Var, vb5Var, this.c);
                if (vb5Var.w()) {
                    ttd ttdVar = this.j;
                    rjf.h(ttdVar);
                    t2b t2bVar = ttdVar.j;
                    if (t2bVar != null) {
                        t2bVar.c();
                    }
                    yl4 yl4Var = ttdVar.i;
                    yl4Var.h = Integer.valueOf(System.identityHashCode(ttdVar));
                    k46 k46Var = ttdVar.e;
                    Context context = ttdVar.c;
                    rp9 rp9Var = ttdVar.d;
                    ttdVar.j = (t2b) k46Var.a(context, rp9Var.getLooper(), yl4Var, (v2b) yl4Var.f, ttdVar, ttdVar);
                    ttdVar.k = htdVar;
                    Set set = ttdVar.f;
                    if (set != null && !set.isEmpty()) {
                        t2b t2bVar2 = ttdVar.j;
                        t2bVar2.getClass();
                        t2bVar2.a(new cj0(t2bVar2));
                    } else {
                        rp9Var.post(new l2b(ttdVar));
                    }
                }
                try {
                    vb5Var.a(htdVar);
                } catch (SecurityException e) {
                    l(new tx2(10, null, null), e);
                }
            } catch (IllegalStateException e2) {
                l(new tx2(10, null, null), e2);
            }
        }
    }

    @Override
    public final void onConnected(Bundle bundle) {
        ec5 ec5Var = this.o;
        if (Looper.myLooper() == ec5Var.y.getLooper()) {
            a();
            return;
        }
        ec5Var.y.post(new l2b(this, (byte) 22));
    }

    @Override
    public final void onConnectionFailed(tx2 tx2Var) {
        l(tx2Var, null);
    }

    @Override
    public final void onConnectionSuspended(int i) {
        ec5 ec5Var = this.o;
        if (Looper.myLooper() == ec5Var.y.getLooper()) {
            b(i);
            return;
        }
        ec5Var.y.post(new bi0(this, i, (byte) 5));
    }
}
