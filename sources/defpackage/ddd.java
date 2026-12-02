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
public final class ddd implements u35, v35 {
    public final n35 b;
    public final to c;
    public final qib d;
    public final int i;
    public final rdd j;
    public boolean k;
    public final x35 o;
    public final LinkedList a = new LinkedList();
    public final HashSet e = new HashSet();
    public final HashMap f = new HashMap();
    public final ArrayList l = new ArrayList();
    public ru2 m = null;
    public int n = 0;

    public ddd(x35 x35Var, r35 r35Var) {
        this.o = x35Var;
        Looper looper = x35Var.y.getLooper();
        o17 a = r35Var.a();
        qqa qqaVar = qqa.a;
        zf4 zf4Var = new zf4((dt) a.b, null, (String) a.c, (String) a.d, qqaVar);
        n35 a2 = r35Var.d.a.a(r35Var.a, looper, zf4Var, r35Var.e, this, this);
        fz fzVar = r35Var.c;
        if (fzVar != null && (a2 instanceof fh0)) {
            a2.y = fzVar;
        } else {
            String str = r35Var.b;
            if (str != null && (a2 instanceof fh0)) {
                a2.x = str;
            }
        }
        this.b = a2;
        this.c = r35Var.f;
        this.d = new qib((byte) 9);
        this.i = r35Var.h;
        if (a2.w()) {
            Context context = x35Var.e;
            le9 le9Var = x35Var.y;
            o17 a3 = r35Var.a();
            this.j = new rdd(context, le9Var, new zf4((dt) a3.b, null, (String) a3.c, (String) a3.d, qqaVar));
            return;
        }
        this.j = null;
    }

    public final void a() {
        n35 n35Var = this.b;
        x35 x35Var = this.o;
        v2f.d(x35Var.y);
        this.m = null;
        i(ru2.f);
        if (this.k) {
            le9 le9Var = x35Var.y;
            to toVar = this.c;
            le9Var.removeMessages(11, toVar);
            x35Var.y.removeMessages(9, toVar);
            this.k = false;
        }
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            qdd qddVar = ((pdd) it.next()).a;
            if (j(qddVar.b) != null) {
                it.remove();
            } else {
                try {
                    qddVar.e.a.accept(n35Var, new TaskCompletionSource());
                } catch (DeadObjectException unused) {
                    onConnectionSuspended(3);
                    n35Var.d("DeadObjectException thrown while calling register listener method.");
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
        v2f.d(this.o.y);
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
        to toVar = this.c;
        x35 x35Var = this.o;
        le9 le9Var = x35Var.y;
        le9Var.sendMessageDelayed(Message.obtain(le9Var, 9, toVar), 5000L);
        le9 le9Var2 = x35Var.y;
        le9Var2.sendMessageDelayed(Message.obtain(le9Var2, 11, toVar), 120000L);
        SparseIntArray sparseIntArray = (SparseIntArray) x35Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        for (pdd pddVar : this.f.values()) {
            pddVar.getClass();
        }
    }

    public final boolean c(ru2 ru2Var) {
        synchronized (x35.H) {
            this.o.getClass();
        }
        return false;
    }

    public final void d() {
        LinkedList linkedList = this.a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ged gedVar = (ged) arrayList.get(i);
            if (this.b.q()) {
                if (e(gedVar)) {
                    linkedList.remove(gedVar);
                }
            } else {
                return;
            }
        }
    }

    public final boolean e(ged gedVar) {
        if (!(gedVar instanceof ldd)) {
            qib qibVar = this.d;
            n35 n35Var = this.b;
            gedVar.c(qibVar, n35Var.w());
            try {
                gedVar.d(this);
                return true;
            } catch (DeadObjectException unused) {
                onConnectionSuspended(1);
                n35Var.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        ldd lddVar = (ldd) gedVar;
        bb4 j = j(lddVar.f(this));
        if (j == null) {
            qib qibVar2 = this.d;
            n35 n35Var2 = this.b;
            gedVar.c(qibVar2, n35Var2.w());
            try {
                gedVar.d(this);
                return true;
            } catch (DeadObjectException unused2) {
                onConnectionSuspended(1);
                n35Var2.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        String name = this.b.getClass().getName();
        String str = j.a;
        long b = j.b();
        int length = name.length();
        StringBuilder sb = new StringBuilder(length + 53 + String.valueOf(str).length() + 2 + String.valueOf(b).length() + 2);
        ny6.u(sb, name, " could not execute call because it requires feature (", str, ", ");
        sb.append(b);
        sb.append(").");
        Log.w("GoogleApiManager", sb.toString());
        x35 x35Var = this.o;
        if (x35Var.E && lddVar.g(this)) {
            int h = lddVar.h(this);
            edd eddVar = new edd(this.c, j);
            ArrayList arrayList = this.l;
            int indexOf = arrayList.indexOf(eddVar);
            if (indexOf >= 0) {
                edd eddVar2 = (edd) arrayList.get(indexOf);
                x35Var.y.removeMessages(15, eddVar2);
                x35Var.y.sendMessageDelayed(Message.obtain(x35Var.y, 15, eddVar2), 5000L);
                return false;
            }
            arrayList.add(eddVar);
            x35Var.y.sendMessageDelayed(Message.obtain(x35Var.y, 15, eddVar), 5000L);
            x35Var.y.sendMessageDelayed(Message.obtain(x35Var.y, 16, eddVar), 120000L);
            ru2 ru2Var = new ru2(1, 2, null, null, Integer.valueOf(h));
            if (!c(ru2Var)) {
                if (x35Var.g(ru2Var, this.i)) {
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
        lddVar.b(new egc(j));
        return true;
    }

    public final void f(Status status, RuntimeException runtimeException, boolean z) {
        boolean z2;
        v2f.d(this.o.y);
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
                ged gedVar = (ged) it.next();
                if (!z || gedVar.a == 2) {
                    if (status != null) {
                        gedVar.a(status);
                    } else {
                        gedVar.b(runtimeException);
                    }
                    it.remove();
                }
            }
            return;
        }
        of6.i("Status XOR exception should be null");
    }

    public final void g(Status status) {
        v2f.d(this.o.y);
        f(status, null, false);
    }

    public final void h() {
        x35 x35Var = this.o;
        le9 le9Var = x35Var.y;
        to toVar = this.c;
        le9Var.removeMessages(12, toVar);
        le9 le9Var2 = x35Var.y;
        le9Var2.sendMessageDelayed(le9Var2.obtainMessage(12, toVar), x35Var.a);
    }

    public final void i(ru2 ru2Var) {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (q1f.a(ru2Var, ru2.f)) {
                    n35 n35Var = this.b;
                    if (!n35Var.q() || n35Var.g == null) {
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
            fye fyeVar = this.b.B;
            if (fyeVar == null) {
                bb4VarArr2 = null;
            } else {
                bb4VarArr2 = fyeVar.b;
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

    public final void k(ru2 ru2Var) {
        v2f.d(this.o.y);
        n35 n35Var = this.b;
        String name = n35Var.getClass().getName();
        String valueOf = String.valueOf(ru2Var);
        StringBuilder sb = new StringBuilder(name.length() + 25 + valueOf.length());
        sb.append("onSignInFailed for ");
        sb.append(name);
        sb.append(" with ");
        sb.append(valueOf);
        n35Var.d(sb.toString());
        l(ru2Var, null);
    }

    public final void l(ru2 ru2Var, RuntimeException runtimeException) {
        oqa oqaVar;
        x35 x35Var = this.o;
        v2f.d(x35Var.y);
        rdd rddVar = this.j;
        if (rddVar != null && (oqaVar = rddVar.j) != null) {
            oqaVar.c();
        }
        v2f.d(this.o.y);
        this.m = null;
        SparseIntArray sparseIntArray = (SparseIntArray) x35Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        i(ru2Var);
        if ((this.b instanceof red) && ru2Var.b != 24) {
            x35Var.b = true;
            le9 le9Var = x35Var.y;
            le9Var.sendMessageDelayed(le9Var.obtainMessage(19), 300000L);
        }
        int i = ru2Var.b;
        if (i == 4) {
            g(x35.G);
        } else if (i == 25) {
            g(x35.d(this.c, ru2Var));
        } else {
            LinkedList linkedList = this.a;
            if (linkedList.isEmpty()) {
                this.m = ru2Var;
            } else if (runtimeException != null) {
                v2f.d(x35Var.y);
                f(null, runtimeException, false);
            } else {
                boolean z = x35Var.E;
                to toVar = this.c;
                if (z) {
                    f(x35.d(toVar, ru2Var), null, true);
                    if (!linkedList.isEmpty() && !c(ru2Var) && !x35Var.g(ru2Var, this.i)) {
                        if (ru2Var.b == 18) {
                            this.k = true;
                        }
                        if (this.k) {
                            le9 le9Var2 = x35Var.y;
                            le9Var2.sendMessageDelayed(Message.obtain(le9Var2, 9, toVar), 5000L);
                            return;
                        }
                        g(x35.d(toVar, ru2Var));
                        return;
                    }
                    return;
                }
                g(x35.d(toVar, ru2Var));
            }
        }
    }

    public final void m(ged gedVar) {
        v2f.d(this.o.y);
        boolean q = this.b.q();
        LinkedList linkedList = this.a;
        if (q) {
            if (e(gedVar)) {
                h();
                return;
            } else {
                linkedList.add(gedVar);
                return;
            }
        }
        linkedList.add(gedVar);
        ru2 ru2Var = this.m;
        if (ru2Var != null && ru2Var.b()) {
            l(this.m, null);
        } else {
            o();
        }
    }

    public final void n() {
        x35 x35Var = this.o;
        v2f.d(x35Var.y);
        Status status = x35.F;
        g(status);
        this.d.x(status, false);
        for (wb6 wb6Var : (wb6[]) this.f.keySet().toArray(new wb6[0])) {
            m(new bed(wb6Var, new TaskCompletionSource()));
        }
        i(new ru2(4, null, null));
        if (this.b.q()) {
            x35Var.y.post(new ppa(new yt8(this, (byte) 28), (byte) 23));
        }
    }

    public final void o() {
        x35 x35Var = this.o;
        v2f.d(x35Var.y);
        n35 n35Var = this.b;
        if (!n35Var.q() && !n35Var.r()) {
            try {
                int v = x35Var.h.v(x35Var.e, n35Var);
                if (v != 0) {
                    ru2 ru2Var = new ru2(v, null, null);
                    String name = n35Var.getClass().getName();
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
                fdd fddVar = new fdd(x35Var, n35Var, this.c);
                if (n35Var.w()) {
                    rdd rddVar = this.j;
                    v2f.h(rddVar);
                    oqa oqaVar = rddVar.j;
                    if (oqaVar != null) {
                        oqaVar.c();
                    }
                    zf4 zf4Var = rddVar.i;
                    zf4Var.h = Integer.valueOf(System.identityHashCode(rddVar));
                    mv5 mv5Var = rddVar.e;
                    Context context = rddVar.c;
                    le9 le9Var = rddVar.d;
                    rddVar.j = (oqa) mv5Var.a(context, le9Var.getLooper(), zf4Var, (qqa) zf4Var.f, rddVar, rddVar);
                    rddVar.k = fddVar;
                    Set set = rddVar.f;
                    if (set != null && !set.isEmpty()) {
                        oqa oqaVar2 = rddVar.j;
                        oqaVar2.getClass();
                        oqaVar2.a(new eh0(oqaVar2));
                    } else {
                        le9Var.post(new ppa(rddVar));
                    }
                }
                try {
                    n35Var.a(fddVar);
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
        x35 x35Var = this.o;
        if (Looper.myLooper() == x35Var.y.getLooper()) {
            a();
            return;
        }
        x35Var.y.post(new ppa(this, (byte) 22));
    }

    @Override
    public final void onConnectionFailed(ru2 ru2Var) {
        l(ru2Var, null);
    }

    @Override
    public final void onConnectionSuspended(int i) {
        x35 x35Var = this.o;
        if (Looper.myLooper() == x35Var.y.getLooper()) {
            b(i);
            return;
        }
        x35Var.y.post(new dg0(this, i, (byte) 5));
    }
}
