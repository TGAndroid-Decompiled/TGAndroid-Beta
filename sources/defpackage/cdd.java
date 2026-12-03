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
public final class cdd implements t35, u35 {
    public final m35 b;
    public final to c;
    public final pib d;
    public final int i;
    public final qdd j;
    public boolean k;
    public final w35 o;
    public final LinkedList a = new LinkedList();
    public final HashSet e = new HashSet();
    public final HashMap f = new HashMap();
    public final ArrayList l = new ArrayList();
    public ru2 m = null;
    public int n = 0;

    public cdd(w35 w35Var, q35 q35Var) {
        this.o = w35Var;
        Looper looper = w35Var.y.getLooper();
        n17 a = q35Var.a();
        pqa pqaVar = pqa.a;
        yf4 yf4Var = new yf4((dt) a.b, null, (String) a.c, (String) a.d, pqaVar);
        m35 a2 = q35Var.d.a.a(q35Var.a, looper, yf4Var, q35Var.e, this, this);
        fz fzVar = q35Var.c;
        if (fzVar != null && (a2 instanceof fh0)) {
            a2.y = fzVar;
        } else {
            String str = q35Var.b;
            if (str != null && (a2 instanceof fh0)) {
                a2.x = str;
            }
        }
        this.b = a2;
        this.c = q35Var.f;
        this.d = new pib((byte) 9);
        this.i = q35Var.h;
        if (a2.w()) {
            Context context = w35Var.e;
            ke9 ke9Var = w35Var.y;
            n17 a3 = q35Var.a();
            this.j = new qdd(context, ke9Var, new yf4((dt) a3.b, null, (String) a3.c, (String) a3.d, pqaVar));
            return;
        }
        this.j = null;
    }

    public final void a() {
        m35 m35Var = this.b;
        w35 w35Var = this.o;
        u2f.d(w35Var.y);
        this.m = null;
        i(ru2.f);
        if (this.k) {
            ke9 ke9Var = w35Var.y;
            to toVar = this.c;
            ke9Var.removeMessages(11, toVar);
            w35Var.y.removeMessages(9, toVar);
            this.k = false;
        }
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            pdd pddVar = ((odd) it.next()).a;
            if (j(pddVar.b) != null) {
                it.remove();
            } else {
                try {
                    pddVar.e.a.accept(m35Var, new TaskCompletionSource());
                } catch (DeadObjectException unused) {
                    onConnectionSuspended(3);
                    m35Var.d("DeadObjectException thrown while calling register listener method.");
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
        u2f.d(this.o.y);
        this.m = null;
        this.k = true;
        String str = this.b.f;
        pib pibVar = this.d;
        pibVar.getClass();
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
        pibVar.x(new Status(20, sb.toString(), null, null), true);
        to toVar = this.c;
        w35 w35Var = this.o;
        ke9 ke9Var = w35Var.y;
        ke9Var.sendMessageDelayed(Message.obtain(ke9Var, 9, toVar), 5000L);
        ke9 ke9Var2 = w35Var.y;
        ke9Var2.sendMessageDelayed(Message.obtain(ke9Var2, 11, toVar), 120000L);
        SparseIntArray sparseIntArray = (SparseIntArray) w35Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        for (odd oddVar : this.f.values()) {
            oddVar.getClass();
        }
    }

    public final boolean c(ru2 ru2Var) {
        synchronized (w35.H) {
            this.o.getClass();
        }
        return false;
    }

    public final void d() {
        LinkedList linkedList = this.a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            fed fedVar = (fed) arrayList.get(i);
            if (this.b.q()) {
                if (e(fedVar)) {
                    linkedList.remove(fedVar);
                }
            } else {
                return;
            }
        }
    }

    public final boolean e(fed fedVar) {
        if (!(fedVar instanceof kdd)) {
            pib pibVar = this.d;
            m35 m35Var = this.b;
            fedVar.c(pibVar, m35Var.w());
            try {
                fedVar.d(this);
                return true;
            } catch (DeadObjectException unused) {
                onConnectionSuspended(1);
                m35Var.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        kdd kddVar = (kdd) fedVar;
        ab4 j = j(kddVar.f(this));
        if (j == null) {
            pib pibVar2 = this.d;
            m35 m35Var2 = this.b;
            fedVar.c(pibVar2, m35Var2.w());
            try {
                fedVar.d(this);
                return true;
            } catch (DeadObjectException unused2) {
                onConnectionSuspended(1);
                m35Var2.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        String name = this.b.getClass().getName();
        String str = j.a;
        long b = j.b();
        int length = name.length();
        StringBuilder sb = new StringBuilder(length + 53 + String.valueOf(str).length() + 2 + String.valueOf(b).length() + 2);
        my6.u(sb, name, " could not execute call because it requires feature (", str, ", ");
        sb.append(b);
        sb.append(").");
        Log.w("GoogleApiManager", sb.toString());
        w35 w35Var = this.o;
        if (w35Var.E && kddVar.g(this)) {
            int h = kddVar.h(this);
            ddd dddVar = new ddd(this.c, j);
            ArrayList arrayList = this.l;
            int indexOf = arrayList.indexOf(dddVar);
            if (indexOf >= 0) {
                ddd dddVar2 = (ddd) arrayList.get(indexOf);
                w35Var.y.removeMessages(15, dddVar2);
                w35Var.y.sendMessageDelayed(Message.obtain(w35Var.y, 15, dddVar2), 5000L);
                return false;
            }
            arrayList.add(dddVar);
            w35Var.y.sendMessageDelayed(Message.obtain(w35Var.y, 15, dddVar), 5000L);
            w35Var.y.sendMessageDelayed(Message.obtain(w35Var.y, 16, dddVar), 120000L);
            ru2 ru2Var = new ru2(1, 2, null, null, Integer.valueOf(h));
            if (!c(ru2Var)) {
                if (w35Var.g(ru2Var, this.i)) {
                    String str2 = j.a;
                    long b2 = j.b();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 55 + String.valueOf(b2).length());
                    np8.z("Notification displayed for missing feature: ", str2, ", version: ", sb2);
                    sb2.append(b2);
                    Log.w("GoogleApiManager", sb2.toString());
                    return false;
                }
                return false;
            }
            String str3 = j.a;
            long b3 = j.b();
            StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 61 + String.valueOf(b3).length());
            np8.z("A dialog should be displayed for missing feature: ", str3, ", version: ", sb3);
            sb3.append(b3);
            Log.w("GoogleApiManager", sb3.toString());
            return false;
        }
        kddVar.b(new dgc(j));
        return true;
    }

    public final void f(Status status, RuntimeException runtimeException, boolean z) {
        boolean z2;
        u2f.d(this.o.y);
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
                fed fedVar = (fed) it.next();
                if (!z || fedVar.a == 2) {
                    if (status != null) {
                        fedVar.a(status);
                    } else {
                        fedVar.b(runtimeException);
                    }
                    it.remove();
                }
            }
            return;
        }
        nf6.i("Status XOR exception should be null");
    }

    public final void g(Status status) {
        u2f.d(this.o.y);
        f(status, null, false);
    }

    public final void h() {
        w35 w35Var = this.o;
        ke9 ke9Var = w35Var.y;
        to toVar = this.c;
        ke9Var.removeMessages(12, toVar);
        ke9 ke9Var2 = w35Var.y;
        ke9Var2.sendMessageDelayed(ke9Var2.obtainMessage(12, toVar), w35Var.a);
    }

    public final void i(ru2 ru2Var) {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (p1f.a(ru2Var, ru2.f)) {
                    m35 m35Var = this.b;
                    if (!m35Var.q() || m35Var.g == null) {
                        dl4.i("Failed to connect when checking package");
                        return;
                    }
                }
                throw null;
            }
            qkc.c();
            return;
        }
        hashSet.clear();
    }

    public final ab4 j(ab4[] ab4VarArr) {
        ab4[] ab4VarArr2;
        if (ab4VarArr != null && ab4VarArr.length != 0) {
            eye eyeVar = this.b.B;
            if (eyeVar == null) {
                ab4VarArr2 = null;
            } else {
                ab4VarArr2 = eyeVar.b;
            }
            if (ab4VarArr2 == null) {
                ab4VarArr2 = new ab4[0];
            }
            kra kraVar = new kra(ab4VarArr2.length);
            for (ab4 ab4Var : ab4VarArr2) {
                kraVar.put(ab4Var.a, Long.valueOf(ab4Var.b()));
            }
            for (ab4 ab4Var2 : ab4VarArr) {
                Long l = (Long) kraVar.get(ab4Var2.a);
                if (l == null || l.longValue() < ab4Var2.b()) {
                    return ab4Var2;
                }
            }
        }
        return null;
    }

    public final void k(ru2 ru2Var) {
        u2f.d(this.o.y);
        m35 m35Var = this.b;
        String name = m35Var.getClass().getName();
        String valueOf = String.valueOf(ru2Var);
        StringBuilder sb = new StringBuilder(name.length() + 25 + valueOf.length());
        sb.append("onSignInFailed for ");
        sb.append(name);
        sb.append(" with ");
        sb.append(valueOf);
        m35Var.d(sb.toString());
        l(ru2Var, null);
    }

    public final void l(ru2 ru2Var, RuntimeException runtimeException) {
        nqa nqaVar;
        w35 w35Var = this.o;
        u2f.d(w35Var.y);
        qdd qddVar = this.j;
        if (qddVar != null && (nqaVar = qddVar.j) != null) {
            nqaVar.c();
        }
        u2f.d(this.o.y);
        this.m = null;
        SparseIntArray sparseIntArray = (SparseIntArray) w35Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        i(ru2Var);
        if ((this.b instanceof qed) && ru2Var.b != 24) {
            w35Var.b = true;
            ke9 ke9Var = w35Var.y;
            ke9Var.sendMessageDelayed(ke9Var.obtainMessage(19), 300000L);
        }
        int i = ru2Var.b;
        if (i == 4) {
            g(w35.G);
        } else if (i == 25) {
            g(w35.d(this.c, ru2Var));
        } else {
            LinkedList linkedList = this.a;
            if (linkedList.isEmpty()) {
                this.m = ru2Var;
            } else if (runtimeException != null) {
                u2f.d(w35Var.y);
                f(null, runtimeException, false);
            } else {
                boolean z = w35Var.E;
                to toVar = this.c;
                if (z) {
                    f(w35.d(toVar, ru2Var), null, true);
                    if (!linkedList.isEmpty() && !c(ru2Var) && !w35Var.g(ru2Var, this.i)) {
                        if (ru2Var.b == 18) {
                            this.k = true;
                        }
                        if (this.k) {
                            ke9 ke9Var2 = w35Var.y;
                            ke9Var2.sendMessageDelayed(Message.obtain(ke9Var2, 9, toVar), 5000L);
                            return;
                        }
                        g(w35.d(toVar, ru2Var));
                        return;
                    }
                    return;
                }
                g(w35.d(toVar, ru2Var));
            }
        }
    }

    public final void m(fed fedVar) {
        u2f.d(this.o.y);
        boolean q = this.b.q();
        LinkedList linkedList = this.a;
        if (q) {
            if (e(fedVar)) {
                h();
                return;
            } else {
                linkedList.add(fedVar);
                return;
            }
        }
        linkedList.add(fedVar);
        ru2 ru2Var = this.m;
        if (ru2Var != null && ru2Var.b()) {
            l(this.m, null);
        } else {
            o();
        }
    }

    public final void n() {
        w35 w35Var = this.o;
        u2f.d(w35Var.y);
        Status status = w35.F;
        g(status);
        this.d.x(status, false);
        for (vb6 vb6Var : (vb6[]) this.f.keySet().toArray(new vb6[0])) {
            m(new aed(vb6Var, new TaskCompletionSource()));
        }
        i(new ru2(4, null, null));
        if (this.b.q()) {
            w35Var.y.post(new opa(new xt8(this, (byte) 28), (byte) 23));
        }
    }

    public final void o() {
        w35 w35Var = this.o;
        u2f.d(w35Var.y);
        m35 m35Var = this.b;
        if (!m35Var.q() && !m35Var.r()) {
            try {
                int v = w35Var.h.v(w35Var.e, m35Var);
                if (v != 0) {
                    ru2 ru2Var = new ru2(v, null, null);
                    String name = m35Var.getClass().getName();
                    String ru2Var2 = ru2Var.toString();
                    StringBuilder sb = new StringBuilder(name.length() + 35 + ru2Var2.length());
                    sb.append("The service for ");
                    sb.append(name);
                    sb.append(" is not available: ");
                    sb.append(ru2Var2);
                    Log.w("GoogleApiManager", sb.toString());
                    l(ru2Var, null);
                    return;
                }
                edd eddVar = new edd(w35Var, m35Var, this.c);
                if (m35Var.w()) {
                    qdd qddVar = this.j;
                    u2f.h(qddVar);
                    nqa nqaVar = qddVar.j;
                    if (nqaVar != null) {
                        nqaVar.c();
                    }
                    yf4 yf4Var = qddVar.i;
                    yf4Var.h = Integer.valueOf(System.identityHashCode(qddVar));
                    lv5 lv5Var = qddVar.e;
                    Context context = qddVar.c;
                    ke9 ke9Var = qddVar.d;
                    qddVar.j = (nqa) lv5Var.a(context, ke9Var.getLooper(), yf4Var, (pqa) yf4Var.f, qddVar, qddVar);
                    qddVar.k = eddVar;
                    Set set = qddVar.f;
                    if (set != null && !set.isEmpty()) {
                        nqa nqaVar2 = qddVar.j;
                        nqaVar2.getClass();
                        nqaVar2.a(new eh0(nqaVar2));
                    } else {
                        ke9Var.post(new opa(qddVar));
                    }
                }
                try {
                    m35Var.a(eddVar);
                } catch (SecurityException e) {
                    l(new ru2(10, null, null), e);
                }
            } catch (IllegalStateException e2) {
                l(new ru2(10, null, null), e2);
            }
        }
    }

    @Override
    public final void onConnected(Bundle bundle) {
        w35 w35Var = this.o;
        if (Looper.myLooper() == w35Var.y.getLooper()) {
            a();
            return;
        }
        w35Var.y.post(new opa(this, (byte) 22));
    }

    @Override
    public final void onConnectionFailed(ru2 ru2Var) {
        l(ru2Var, null);
    }

    @Override
    public final void onConnectionSuspended(int i) {
        w35 w35Var = this.o;
        if (Looper.myLooper() == w35Var.y.getLooper()) {
            b(i);
            return;
        }
        w35Var.y.post(new dg0(this, i, (byte) 5));
    }
}
