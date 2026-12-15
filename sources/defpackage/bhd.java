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
public final class bhd implements d65, e65 {
    public final w55 b;
    public final hp c;
    public final bza d;
    public final int i;
    public final phd j;
    public boolean k;
    public final g65 o;
    public final LinkedList a = new LinkedList();
    public final HashSet e = new HashSet();
    public final HashMap f = new HashMap();
    public final ArrayList l = new ArrayList();
    public mv2 m = null;
    public int n = 0;

    public bhd(g65 g65Var, a65 a65Var) {
        this.o = g65Var;
        Looper looper = g65Var.y.getLooper();
        s37 a = a65Var.a();
        hua huaVar = hua.a;
        eh4 eh4Var = new eh4((rt) a.b, null, (String) a.c, (String) a.d, huaVar);
        w55 a2 = a65Var.d.a.a(a65Var.a, looper, eh4Var, a65Var.e, this, this);
        qz qzVar = a65Var.c;
        if (qzVar != null && (a2 instanceof rh0)) {
            a2.y = qzVar;
        } else {
            String str = a65Var.b;
            if (str != null && (a2 instanceof rh0)) {
                a2.x = str;
            }
        }
        this.b = a2;
        this.c = a65Var.f;
        this.d = new bza((byte) 10);
        this.i = a65Var.h;
        if (a2.w()) {
            Context context = g65Var.e;
            xh9 xh9Var = g65Var.y;
            s37 a3 = a65Var.a();
            this.j = new phd(context, xh9Var, new eh4((rt) a3.b, null, (String) a3.c, (String) a3.d, huaVar));
            return;
        }
        this.j = null;
    }

    public final void a() {
        w55 w55Var = this.b;
        g65 g65Var = this.o;
        z6f.d(g65Var.y);
        this.m = null;
        i(mv2.f);
        if (this.k) {
            xh9 xh9Var = g65Var.y;
            hp hpVar = this.c;
            xh9Var.removeMessages(11, hpVar);
            g65Var.y.removeMessages(9, hpVar);
            this.k = false;
        }
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            ohd ohdVar = ((nhd) it.next()).a;
            if (j(ohdVar.b) != null) {
                it.remove();
            } else {
                try {
                    ohdVar.e.a.accept(w55Var, new TaskCompletionSource());
                } catch (DeadObjectException unused) {
                    onConnectionSuspended(3);
                    w55Var.d("DeadObjectException thrown while calling register listener method.");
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
        z6f.d(this.o.y);
        this.m = null;
        this.k = true;
        String str = this.b.f;
        bza bzaVar = this.d;
        bzaVar.getClass();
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
        bzaVar.y(new Status(20, sb.toString(), null, null), true);
        hp hpVar = this.c;
        g65 g65Var = this.o;
        xh9 xh9Var = g65Var.y;
        xh9Var.sendMessageDelayed(Message.obtain(xh9Var, 9, hpVar), 5000L);
        xh9 xh9Var2 = g65Var.y;
        xh9Var2.sendMessageDelayed(Message.obtain(xh9Var2, 11, hpVar), 120000L);
        SparseIntArray sparseIntArray = (SparseIntArray) g65Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        for (nhd nhdVar : this.f.values()) {
            nhdVar.getClass();
        }
    }

    public final boolean c(mv2 mv2Var) {
        synchronized (g65.H) {
            this.o.getClass();
        }
        return false;
    }

    public final void d() {
        LinkedList linkedList = this.a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            eid eidVar = (eid) arrayList.get(i);
            if (this.b.q()) {
                if (e(eidVar)) {
                    linkedList.remove(eidVar);
                }
            } else {
                return;
            }
        }
    }

    public final boolean e(eid eidVar) {
        if (!(eidVar instanceof jhd)) {
            bza bzaVar = this.d;
            w55 w55Var = this.b;
            eidVar.c(bzaVar, w55Var.w());
            try {
                eidVar.d(this);
                return true;
            } catch (DeadObjectException unused) {
                onConnectionSuspended(1);
                w55Var.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        jhd jhdVar = (jhd) eidVar;
        vb4 j = j(jhdVar.f(this));
        if (j == null) {
            bza bzaVar2 = this.d;
            w55 w55Var2 = this.b;
            eidVar.c(bzaVar2, w55Var2.w());
            try {
                eidVar.d(this);
                return true;
            } catch (DeadObjectException unused2) {
                onConnectionSuspended(1);
                w55Var2.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        String name = this.b.getClass().getName();
        String str = j.a;
        long b = j.b();
        int length = name.length();
        StringBuilder sb = new StringBuilder(length + 53 + String.valueOf(str).length() + 2 + String.valueOf(b).length() + 2);
        a37.u(sb, name, " could not execute call because it requires feature (", str, ", ");
        sb.append(b);
        sb.append(").");
        Log.w("GoogleApiManager", sb.toString());
        g65 g65Var = this.o;
        if (g65Var.E && jhdVar.g(this)) {
            int h = jhdVar.h(this);
            chd chdVar = new chd(this.c, j);
            ArrayList arrayList = this.l;
            int indexOf = arrayList.indexOf(chdVar);
            if (indexOf >= 0) {
                chd chdVar2 = (chd) arrayList.get(indexOf);
                g65Var.y.removeMessages(15, chdVar2);
                g65Var.y.sendMessageDelayed(Message.obtain(g65Var.y, 15, chdVar2), 5000L);
                return false;
            }
            arrayList.add(chdVar);
            g65Var.y.sendMessageDelayed(Message.obtain(g65Var.y, 15, chdVar), 5000L);
            g65Var.y.sendMessageDelayed(Message.obtain(g65Var.y, 16, chdVar), 120000L);
            mv2 mv2Var = new mv2(1, 2, null, null, Integer.valueOf(h));
            if (!c(mv2Var)) {
                if (g65Var.g(mv2Var, this.i)) {
                    String str2 = j.a;
                    long b2 = j.b();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 55 + String.valueOf(b2).length());
                    zs8.A("Notification displayed for missing feature: ", str2, ", version: ", sb2);
                    sb2.append(b2);
                    Log.w("GoogleApiManager", sb2.toString());
                    return false;
                }
                return false;
            }
            String str3 = j.a;
            long b3 = j.b();
            StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 61 + String.valueOf(b3).length());
            zs8.A("A dialog should be displayed for missing feature: ", str3, ", version: ", sb3);
            sb3.append(b3);
            Log.w("GoogleApiManager", sb3.toString());
            return false;
        }
        jhdVar.b(new dkc(j));
        return true;
    }

    public final void f(Status status, RuntimeException runtimeException, boolean z) {
        boolean z2;
        z6f.d(this.o.y);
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
                eid eidVar = (eid) it.next();
                if (!z || eidVar.a == 2) {
                    if (status != null) {
                        eidVar.a(status);
                    } else {
                        eidVar.b(runtimeException);
                    }
                    it.remove();
                }
            }
            return;
        }
        ei6.j("Status XOR exception should be null");
    }

    public final void g(Status status) {
        z6f.d(this.o.y);
        f(status, null, false);
    }

    public final void h() {
        g65 g65Var = this.o;
        xh9 xh9Var = g65Var.y;
        hp hpVar = this.c;
        xh9Var.removeMessages(12, hpVar);
        xh9 xh9Var2 = g65Var.y;
        xh9Var2.sendMessageDelayed(xh9Var2.obtainMessage(12, hpVar), g65Var.a);
    }

    public final void i(mv2 mv2Var) {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (x5f.a(mv2Var, mv2.f)) {
                    w55 w55Var = this.b;
                    if (!w55Var.q() || w55Var.g == null) {
                        im4.j("Failed to connect when checking package");
                        return;
                    }
                }
                throw null;
            }
            gfc.e();
            return;
        }
        hashSet.clear();
    }

    public final vb4 j(vb4[] vb4VarArr) {
        vb4[] vb4VarArr2;
        if (vb4VarArr != null && vb4VarArr.length != 0) {
            d2f d2fVar = this.b.B;
            if (d2fVar == null) {
                vb4VarArr2 = null;
            } else {
                vb4VarArr2 = d2fVar.b;
            }
            if (vb4VarArr2 == null) {
                vb4VarArr2 = new vb4[0];
            }
            iva ivaVar = new iva(vb4VarArr2.length);
            for (vb4 vb4Var : vb4VarArr2) {
                ivaVar.put(vb4Var.a, Long.valueOf(vb4Var.b()));
            }
            for (vb4 vb4Var2 : vb4VarArr) {
                Long l = (Long) ivaVar.get(vb4Var2.a);
                if (l == null || l.longValue() < vb4Var2.b()) {
                    return vb4Var2;
                }
            }
        }
        return null;
    }

    public final void k(mv2 mv2Var) {
        z6f.d(this.o.y);
        w55 w55Var = this.b;
        String name = w55Var.getClass().getName();
        String valueOf = String.valueOf(mv2Var);
        StringBuilder sb = new StringBuilder(name.length() + 25 + valueOf.length());
        sb.append("onSignInFailed for ");
        sb.append(name);
        sb.append(" with ");
        sb.append(valueOf);
        w55Var.d(sb.toString());
        l(mv2Var, null);
    }

    public final void l(mv2 mv2Var, RuntimeException runtimeException) {
        fua fuaVar;
        g65 g65Var = this.o;
        z6f.d(g65Var.y);
        phd phdVar = this.j;
        if (phdVar != null && (fuaVar = phdVar.j) != null) {
            fuaVar.c();
        }
        z6f.d(this.o.y);
        this.m = null;
        SparseIntArray sparseIntArray = (SparseIntArray) g65Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        i(mv2Var);
        if ((this.b instanceof qid) && mv2Var.b != 24) {
            g65Var.b = true;
            xh9 xh9Var = g65Var.y;
            xh9Var.sendMessageDelayed(xh9Var.obtainMessage(19), 300000L);
        }
        int i = mv2Var.b;
        if (i == 4) {
            g(g65.G);
        } else if (i == 25) {
            g(g65.d(this.c, mv2Var));
        } else {
            LinkedList linkedList = this.a;
            if (linkedList.isEmpty()) {
                this.m = mv2Var;
            } else if (runtimeException != null) {
                z6f.d(g65Var.y);
                f(null, runtimeException, false);
            } else {
                boolean z = g65Var.E;
                hp hpVar = this.c;
                if (z) {
                    f(g65.d(hpVar, mv2Var), null, true);
                    if (!linkedList.isEmpty() && !c(mv2Var) && !g65Var.g(mv2Var, this.i)) {
                        if (mv2Var.b == 18) {
                            this.k = true;
                        }
                        if (this.k) {
                            xh9 xh9Var2 = g65Var.y;
                            xh9Var2.sendMessageDelayed(Message.obtain(xh9Var2, 9, hpVar), 5000L);
                            return;
                        }
                        g(g65.d(hpVar, mv2Var));
                        return;
                    }
                    return;
                }
                g(g65.d(hpVar, mv2Var));
            }
        }
    }

    public final void m(eid eidVar) {
        z6f.d(this.o.y);
        boolean q = this.b.q();
        LinkedList linkedList = this.a;
        if (q) {
            if (e(eidVar)) {
                h();
                return;
            } else {
                linkedList.add(eidVar);
                return;
            }
        }
        linkedList.add(eidVar);
        mv2 mv2Var = this.m;
        if (mv2Var != null && mv2Var.b()) {
            l(this.m, null);
        } else {
            o();
        }
    }

    public final void n() {
        g65 g65Var = this.o;
        z6f.d(g65Var.y);
        Status status = g65.F;
        g(status);
        this.d.y(status, false);
        for (me6 me6Var : (me6[]) this.f.keySet().toArray(new me6[0])) {
            m(new zhd(me6Var, new TaskCompletionSource()));
        }
        i(new mv2(4, null, null));
        if (this.b.q()) {
            g65Var.y.post(new xta(new uz8(this, (byte) 24), (byte) 21));
        }
    }

    public final void o() {
        g65 g65Var = this.o;
        z6f.d(g65Var.y);
        w55 w55Var = this.b;
        if (!w55Var.q() && !w55Var.r()) {
            try {
                int s = g65Var.h.s(g65Var.e, w55Var);
                if (s != 0) {
                    mv2 mv2Var = new mv2(s, null, null);
                    String name = w55Var.getClass().getName();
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
                dhd dhdVar = new dhd(g65Var, w55Var, this.c);
                if (w55Var.w()) {
                    phd phdVar = this.j;
                    z6f.h(phdVar);
                    fua fuaVar = phdVar.j;
                    if (fuaVar != null) {
                        fuaVar.c();
                    }
                    eh4 eh4Var = phdVar.i;
                    eh4Var.h = Integer.valueOf(System.identityHashCode(phdVar));
                    yx5 yx5Var = phdVar.e;
                    Context context = phdVar.c;
                    xh9 xh9Var = phdVar.d;
                    phdVar.j = (fua) yx5Var.a(context, xh9Var.getLooper(), eh4Var, (hua) eh4Var.f, phdVar, phdVar);
                    phdVar.k = dhdVar;
                    Set set = phdVar.f;
                    if (set != null && !set.isEmpty()) {
                        fua fuaVar2 = phdVar.j;
                        fuaVar2.getClass();
                        fuaVar2.a(new qh0(fuaVar2));
                    } else {
                        xh9Var.post(new xta(phdVar));
                    }
                }
                try {
                    w55Var.a(dhdVar);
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
        g65 g65Var = this.o;
        if (Looper.myLooper() == g65Var.y.getLooper()) {
            a();
            return;
        }
        g65Var.y.post(new xta(this, (byte) 20));
    }

    @Override
    public final void onConnectionFailed(mv2 mv2Var) {
        l(mv2Var, null);
    }

    @Override
    public final void onConnectionSuspended(int i) {
        g65 g65Var = this.o;
        if (Looper.myLooper() == g65Var.y.getLooper()) {
            b(i);
            return;
        }
        g65Var.y.post(new pg0(this, i, (byte) 5));
    }
}
