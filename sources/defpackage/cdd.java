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
public final class cdd implements v35, w35 {
    public final o35 b;
    public final uo c;
    public final qib d;
    public final int i;
    public final qdd j;
    public boolean k;
    public final y35 o;
    public final LinkedList a = new LinkedList();
    public final HashSet e = new HashSet();
    public final HashMap f = new HashMap();
    public final ArrayList l = new ArrayList();
    public su2 m = null;
    public int n = 0;

    public cdd(y35 y35Var, s35 s35Var) {
        this.o = y35Var;
        Looper looper = y35Var.y.getLooper();
        p17 a = s35Var.a();
        qqa qqaVar = qqa.a;
        ag4 ag4Var = new ag4((et) a.b, null, (String) a.c, (String) a.d, qqaVar);
        o35 a2 = s35Var.d.a.a(s35Var.a, looper, ag4Var, s35Var.e, this, this);
        gz gzVar = s35Var.c;
        if (gzVar != null && (a2 instanceof gh0)) {
            a2.y = gzVar;
        } else {
            String str = s35Var.b;
            if (str != null && (a2 instanceof gh0)) {
                a2.x = str;
            }
        }
        this.b = a2;
        this.c = s35Var.f;
        this.d = new qib((byte) 9);
        this.i = s35Var.h;
        if (a2.w()) {
            Context context = y35Var.e;
            le9 le9Var = y35Var.y;
            p17 a3 = s35Var.a();
            this.j = new qdd(context, le9Var, new ag4((et) a3.b, null, (String) a3.c, (String) a3.d, qqaVar));
            return;
        }
        this.j = null;
    }

    public final void a() {
        o35 o35Var = this.b;
        y35 y35Var = this.o;
        u2f.d(y35Var.y);
        this.m = null;
        i(su2.f);
        if (this.k) {
            le9 le9Var = y35Var.y;
            uo uoVar = this.c;
            le9Var.removeMessages(11, uoVar);
            y35Var.y.removeMessages(9, uoVar);
            this.k = false;
        }
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            pdd pddVar = ((odd) it.next()).a;
            if (j(pddVar.b) != null) {
                it.remove();
            } else {
                try {
                    pddVar.e.a.accept(o35Var, new TaskCompletionSource());
                } catch (DeadObjectException unused) {
                    onConnectionSuspended(3);
                    o35Var.d("DeadObjectException thrown while calling register listener method.");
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
        qib qibVar = this.d;
        qibVar.getClass();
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
        qibVar.x(new Status(20, sb.toString(), null, null), true);
        uo uoVar = this.c;
        y35 y35Var = this.o;
        le9 le9Var = y35Var.y;
        le9Var.sendMessageDelayed(Message.obtain(le9Var, 9, uoVar), 5000L);
        le9 le9Var2 = y35Var.y;
        le9Var2.sendMessageDelayed(Message.obtain(le9Var2, 11, uoVar), 120000L);
        SparseIntArray sparseIntArray = (SparseIntArray) y35Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        for (odd oddVar : this.f.values()) {
            oddVar.getClass();
        }
    }

    public final boolean c(su2 su2Var) {
        synchronized (y35.H) {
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
            qib qibVar = this.d;
            o35 o35Var = this.b;
            fedVar.c(qibVar, o35Var.w());
            try {
                fedVar.d(this);
                return true;
            } catch (DeadObjectException unused) {
                onConnectionSuspended(1);
                o35Var.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        kdd kddVar = (kdd) fedVar;
        bb4 j = j(kddVar.f(this));
        if (j == null) {
            qib qibVar2 = this.d;
            o35 o35Var2 = this.b;
            fedVar.c(qibVar2, o35Var2.w());
            try {
                fedVar.d(this);
                return true;
            } catch (DeadObjectException unused2) {
                onConnectionSuspended(1);
                o35Var2.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        String name = this.b.getClass().getName();
        String str = j.a;
        long b = j.b();
        int length = name.length();
        StringBuilder sb = new StringBuilder(length + 53 + String.valueOf(str).length() + 2 + String.valueOf(b).length() + 2);
        x07.u(sb, name, " could not execute call because it requires feature (", str, ", ");
        sb.append(b);
        sb.append(").");
        Log.w("GoogleApiManager", sb.toString());
        y35 y35Var = this.o;
        if (y35Var.E && kddVar.g(this)) {
            int h = kddVar.h(this);
            ddd dddVar = new ddd(this.c, j);
            ArrayList arrayList = this.l;
            int indexOf = arrayList.indexOf(dddVar);
            if (indexOf >= 0) {
                ddd dddVar2 = (ddd) arrayList.get(indexOf);
                y35Var.y.removeMessages(15, dddVar2);
                y35Var.y.sendMessageDelayed(Message.obtain(y35Var.y, 15, dddVar2), 5000L);
                return false;
            }
            arrayList.add(dddVar);
            y35Var.y.sendMessageDelayed(Message.obtain(y35Var.y, 15, dddVar), 5000L);
            y35Var.y.sendMessageDelayed(Message.obtain(y35Var.y, 16, dddVar), 120000L);
            su2 su2Var = new su2(1, 2, null, null, Integer.valueOf(h));
            if (!c(su2Var)) {
                if (y35Var.g(su2Var, this.i)) {
                    String str2 = j.a;
                    long b2 = j.b();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 55 + String.valueOf(b2).length());
                    op8.z("Notification displayed for missing feature: ", str2, ", version: ", sb2);
                    sb2.append(b2);
                    Log.w("GoogleApiManager", sb2.toString());
                    return false;
                }
                return false;
            }
            String str3 = j.a;
            long b3 = j.b();
            StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 61 + String.valueOf(b3).length());
            op8.z("A dialog should be displayed for missing feature: ", str3, ", version: ", sb3);
            sb3.append(b3);
            Log.w("GoogleApiManager", sb3.toString());
            return false;
        }
        kddVar.b(new egc(j));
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
        pf6.i("Status XOR exception should be null");
    }

    public final void g(Status status) {
        u2f.d(this.o.y);
        f(status, null, false);
    }

    public final void h() {
        y35 y35Var = this.o;
        le9 le9Var = y35Var.y;
        uo uoVar = this.c;
        le9Var.removeMessages(12, uoVar);
        le9 le9Var2 = y35Var.y;
        le9Var2.sendMessageDelayed(le9Var2.obtainMessage(12, uoVar), y35Var.a);
    }

    public final void i(su2 su2Var) {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (p1f.a(su2Var, su2.f)) {
                    o35 o35Var = this.b;
                    if (!o35Var.q() || o35Var.g == null) {
                        el4.i("Failed to connect when checking package");
                        return;
                    }
                }
                throw null;
            }
            rkc.c();
            return;
        }
        hashSet.clear();
    }

    public final bb4 j(bb4[] bb4VarArr) {
        bb4[] bb4VarArr2;
        if (bb4VarArr != null && bb4VarArr.length != 0) {
            eye eyeVar = this.b.B;
            if (eyeVar == null) {
                bb4VarArr2 = null;
            } else {
                bb4VarArr2 = eyeVar.b;
            }
            if (bb4VarArr2 == null) {
                bb4VarArr2 = new bb4[0];
            }
            lra lraVar = new lra(bb4VarArr2.length);
            for (bb4 bb4Var : bb4VarArr2) {
                lraVar.put(bb4Var.a, Long.valueOf(bb4Var.b()));
            }
            for (bb4 bb4Var2 : bb4VarArr) {
                Long l = (Long) lraVar.get(bb4Var2.a);
                if (l == null || l.longValue() < bb4Var2.b()) {
                    return bb4Var2;
                }
            }
        }
        return null;
    }

    public final void k(su2 su2Var) {
        u2f.d(this.o.y);
        o35 o35Var = this.b;
        String name = o35Var.getClass().getName();
        String valueOf = String.valueOf(su2Var);
        StringBuilder sb = new StringBuilder(name.length() + 25 + valueOf.length());
        sb.append("onSignInFailed for ");
        sb.append(name);
        sb.append(" with ");
        sb.append(valueOf);
        o35Var.d(sb.toString());
        l(su2Var, null);
    }

    public final void l(su2 su2Var, RuntimeException runtimeException) {
        oqa oqaVar;
        y35 y35Var = this.o;
        u2f.d(y35Var.y);
        qdd qddVar = this.j;
        if (qddVar != null && (oqaVar = qddVar.j) != null) {
            oqaVar.c();
        }
        u2f.d(this.o.y);
        this.m = null;
        SparseIntArray sparseIntArray = (SparseIntArray) y35Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        i(su2Var);
        if ((this.b instanceof qed) && su2Var.b != 24) {
            y35Var.b = true;
            le9 le9Var = y35Var.y;
            le9Var.sendMessageDelayed(le9Var.obtainMessage(19), 300000L);
        }
        int i = su2Var.b;
        if (i == 4) {
            g(y35.G);
        } else if (i == 25) {
            g(y35.d(this.c, su2Var));
        } else {
            LinkedList linkedList = this.a;
            if (linkedList.isEmpty()) {
                this.m = su2Var;
            } else if (runtimeException != null) {
                u2f.d(y35Var.y);
                f(null, runtimeException, false);
            } else {
                boolean z = y35Var.E;
                uo uoVar = this.c;
                if (z) {
                    f(y35.d(uoVar, su2Var), null, true);
                    if (!linkedList.isEmpty() && !c(su2Var) && !y35Var.g(su2Var, this.i)) {
                        if (su2Var.b == 18) {
                            this.k = true;
                        }
                        if (this.k) {
                            le9 le9Var2 = y35Var.y;
                            le9Var2.sendMessageDelayed(Message.obtain(le9Var2, 9, uoVar), 5000L);
                            return;
                        }
                        g(y35.d(uoVar, su2Var));
                        return;
                    }
                    return;
                }
                g(y35.d(uoVar, su2Var));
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
        su2 su2Var = this.m;
        if (su2Var != null && su2Var.b()) {
            l(this.m, null);
        } else {
            o();
        }
    }

    public final void n() {
        y35 y35Var = this.o;
        u2f.d(y35Var.y);
        Status status = y35.F;
        g(status);
        this.d.x(status, false);
        for (xb6 xb6Var : (xb6[]) this.f.keySet().toArray(new xb6[0])) {
            m(new aed(xb6Var, new TaskCompletionSource()));
        }
        i(new su2(4, null, null));
        if (this.b.q()) {
            y35Var.y.post(new ppa(new yt8(this, (byte) 28), (byte) 23));
        }
    }

    public final void o() {
        y35 y35Var = this.o;
        u2f.d(y35Var.y);
        o35 o35Var = this.b;
        if (!o35Var.q() && !o35Var.r()) {
            try {
                int v = y35Var.h.v(y35Var.e, o35Var);
                if (v != 0) {
                    su2 su2Var = new su2(v, null, null);
                    String name = o35Var.getClass().getName();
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
                edd eddVar = new edd(y35Var, o35Var, this.c);
                if (o35Var.w()) {
                    qdd qddVar = this.j;
                    u2f.h(qddVar);
                    oqa oqaVar = qddVar.j;
                    if (oqaVar != null) {
                        oqaVar.c();
                    }
                    ag4 ag4Var = qddVar.i;
                    ag4Var.h = Integer.valueOf(System.identityHashCode(qddVar));
                    nv5 nv5Var = qddVar.e;
                    Context context = qddVar.c;
                    le9 le9Var = qddVar.d;
                    qddVar.j = (oqa) nv5Var.a(context, le9Var.getLooper(), ag4Var, (qqa) ag4Var.f, qddVar, qddVar);
                    qddVar.k = eddVar;
                    Set set = qddVar.f;
                    if (set != null && !set.isEmpty()) {
                        oqa oqaVar2 = qddVar.j;
                        oqaVar2.getClass();
                        oqaVar2.a(new fh0(oqaVar2));
                    } else {
                        le9Var.post(new ppa(qddVar));
                    }
                }
                try {
                    o35Var.a(eddVar);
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
        y35 y35Var = this.o;
        if (Looper.myLooper() == y35Var.y.getLooper()) {
            a();
            return;
        }
        y35Var.y.post(new ppa(this, (byte) 22));
    }

    @Override
    public final void onConnectionFailed(su2 su2Var) {
        l(su2Var, null);
    }

    @Override
    public final void onConnectionSuspended(int i) {
        y35 y35Var = this.o;
        if (Looper.myLooper() == y35Var.y.getLooper()) {
            b(i);
            return;
        }
        y35Var.y.post(new eg0(this, i, (byte) 5));
    }
}
