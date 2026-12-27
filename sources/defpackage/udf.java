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
public final class udf implements yb5, zb5 {
    public final sb5 b;
    public final gq c;
    public final l8b d;
    public final int i;
    public final ief j;
    public boolean k;
    public final bc5 o;
    public final LinkedList a = new LinkedList();
    public final HashSet e = new HashSet();
    public final HashMap f = new HashMap();
    public final ArrayList l = new ArrayList();
    public nx2 m = null;
    public int n = 0;

    public udf(bc5 bc5Var, vb5 vb5Var) {
        this.o = bc5Var;
        Looper looper = bc5Var.y.getLooper();
        ta7 a = vb5Var.a();
        n3b n3bVar = n3b.a;
        tl4 tl4Var = new tl4((ru) a.b, null, (String) a.c, (String) a.d, n3bVar);
        sb5 a2 = vb5Var.d.a.a(vb5Var.a, looper, tl4Var, vb5Var.e, this, this);
        v00 v00Var = vb5Var.c;
        if (v00Var != null && (a2 instanceof aj0)) {
            a2.y = v00Var;
        } else {
            String str = vb5Var.b;
            if (str != null && (a2 instanceof aj0)) {
                a2.x = str;
            }
        }
        this.b = a2;
        this.c = vb5Var.f;
        this.d = new l8b((byte) 11);
        this.i = vb5Var.h;
        if (a2.w()) {
            Context context = bc5Var.e;
            lq9 lq9Var = bc5Var.y;
            ta7 a3 = vb5Var.a();
            this.j = new ief(context, lq9Var, new tl4((ru) a3.b, null, (String) a3.c, (String) a3.d, n3bVar));
            return;
        }
        this.j = null;
    }

    public final void a() {
        sb5 sb5Var = this.b;
        bc5 bc5Var = this.o;
        g4h.d(bc5Var.y);
        this.m = null;
        i(nx2.f);
        if (this.k) {
            lq9 lq9Var = bc5Var.y;
            gq gqVar = this.c;
            lq9Var.removeMessages(11, gqVar);
            bc5Var.y.removeMessages(9, gqVar);
            this.k = false;
        }
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            hef hefVar = ((gef) it.next()).a;
            if (j(hefVar.b) != null) {
                it.remove();
            } else {
                try {
                    hefVar.e.a.accept(sb5Var, new TaskCompletionSource());
                } catch (DeadObjectException unused) {
                    onConnectionSuspended(3);
                    sb5Var.d("DeadObjectException thrown while calling register listener method.");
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
        g4h.d(this.o.y);
        this.m = null;
        this.k = true;
        String str = this.b.f;
        l8b l8bVar = this.d;
        l8bVar.getClass();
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
        l8bVar.H(new Status(20, sb.toString(), null, null), true);
        gq gqVar = this.c;
        bc5 bc5Var = this.o;
        lq9 lq9Var = bc5Var.y;
        lq9Var.sendMessageDelayed(Message.obtain(lq9Var, 9, gqVar), 5000L);
        lq9 lq9Var2 = bc5Var.y;
        lq9Var2.sendMessageDelayed(Message.obtain(lq9Var2, 11, gqVar), 120000L);
        SparseIntArray sparseIntArray = (SparseIntArray) bc5Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        for (gef gefVar : this.f.values()) {
            gefVar.getClass();
        }
    }

    public final boolean c(nx2 nx2Var) {
        synchronized (bc5.K) {
            this.o.getClass();
        }
        return false;
    }

    public final void d() {
        LinkedList linkedList = this.a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            xef xefVar = (xef) arrayList.get(i);
            if (this.b.q()) {
                if (e(xefVar)) {
                    linkedList.remove(xefVar);
                }
            } else {
                return;
            }
        }
    }

    public final boolean e(xef xefVar) {
        if (!(xefVar instanceof cef)) {
            l8b l8bVar = this.d;
            sb5 sb5Var = this.b;
            xefVar.c(l8bVar, sb5Var.w());
            try {
                xefVar.d(this);
                return true;
            } catch (DeadObjectException unused) {
                onConnectionSuspended(1);
                sb5Var.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        cef cefVar = (cef) xefVar;
        ig4 j = j(cefVar.f(this));
        if (j == null) {
            l8b l8bVar2 = this.d;
            sb5 sb5Var2 = this.b;
            xefVar.c(l8bVar2, sb5Var2.w());
            try {
                xefVar.d(this);
                return true;
            } catch (DeadObjectException unused2) {
                onConnectionSuspended(1);
                sb5Var2.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        String name = this.b.getClass().getName();
        String str = j.a;
        long b = j.b();
        int length = name.length();
        StringBuilder sb = new StringBuilder(length + 53 + String.valueOf(str).length() + 2 + String.valueOf(b).length() + 2);
        qz6.w(sb, name, " could not execute call because it requires feature (", str, ", ");
        sb.append(b);
        sb.append(").");
        Log.w("GoogleApiManager", sb.toString());
        bc5 bc5Var = this.o;
        if (bc5Var.H && cefVar.g(this)) {
            int h = cefVar.h(this);
            vdf vdfVar = new vdf(this.c, j);
            ArrayList arrayList = this.l;
            int indexOf = arrayList.indexOf(vdfVar);
            if (indexOf >= 0) {
                vdf vdfVar2 = (vdf) arrayList.get(indexOf);
                bc5Var.y.removeMessages(15, vdfVar2);
                bc5Var.y.sendMessageDelayed(Message.obtain(bc5Var.y, 15, vdfVar2), 5000L);
                return false;
            }
            arrayList.add(vdfVar);
            bc5Var.y.sendMessageDelayed(Message.obtain(bc5Var.y, 15, vdfVar), 5000L);
            bc5Var.y.sendMessageDelayed(Message.obtain(bc5Var.y, 16, vdfVar), 120000L);
            nx2 nx2Var = new nx2(1, 2, null, null, Integer.valueOf(h));
            if (!c(nx2Var)) {
                if (bc5Var.g(nx2Var, this.i)) {
                    String str2 = j.a;
                    long b2 = j.b();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 55 + String.valueOf(b2).length());
                    g19.A("Notification displayed for missing feature: ", str2, ", version: ", sb2);
                    sb2.append(b2);
                    Log.w("GoogleApiManager", sb2.toString());
                    return false;
                }
                return false;
            }
            String str3 = j.a;
            long b3 = j.b();
            StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 61 + String.valueOf(b3).length());
            g19.A("A dialog should be displayed for missing feature: ", str3, ", version: ", sb3);
            sb3.append(b3);
            Log.w("GoogleApiManager", sb3.toString());
            return false;
        }
        cefVar.b(new see(j));
        return true;
    }

    public final void f(Status status, RuntimeException runtimeException, boolean z) {
        boolean z2;
        g4h.d(this.o.y);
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
                xef xefVar = (xef) it.next();
                if (!z || xefVar.a == 2) {
                    if (status != null) {
                        xefVar.a(status);
                    } else {
                        xefVar.b(runtimeException);
                    }
                    it.remove();
                }
            }
            return;
        }
        po6.j("Status XOR exception should be null");
    }

    public final void g(Status status) {
        g4h.d(this.o.y);
        f(status, null, false);
    }

    public final void h() {
        bc5 bc5Var = this.o;
        lq9 lq9Var = bc5Var.y;
        gq gqVar = this.c;
        lq9Var.removeMessages(12, gqVar);
        lq9 lq9Var2 = bc5Var.y;
        lq9Var2.sendMessageDelayed(lq9Var2.obtainMessage(12, gqVar), bc5Var.a);
    }

    public final void i(nx2 nx2Var) {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (a3h.a(nx2Var, nx2.f)) {
                    sb5 sb5Var = this.b;
                    if (!sb5Var.q() || sb5Var.g == null) {
                        ar4.i("Failed to connect when checking package");
                        return;
                    }
                }
                throw null;
            }
            zwd.f();
            return;
        }
        hashSet.clear();
    }

    public final ig4 j(ig4[] ig4VarArr) {
        ig4[] ig4VarArr2;
        if (ig4VarArr != null && ig4VarArr.length != 0) {
            ryg rygVar = this.b.B;
            if (rygVar == null) {
                ig4VarArr2 = null;
            } else {
                ig4VarArr2 = rygVar.b;
            }
            if (ig4VarArr2 == null) {
                ig4VarArr2 = new ig4[0];
            }
            x4b x4bVar = new x4b(ig4VarArr2.length);
            for (ig4 ig4Var : ig4VarArr2) {
                x4bVar.put(ig4Var.a, Long.valueOf(ig4Var.b()));
            }
            for (ig4 ig4Var2 : ig4VarArr) {
                Long l = (Long) x4bVar.get(ig4Var2.a);
                if (l == null || l.longValue() < ig4Var2.b()) {
                    return ig4Var2;
                }
            }
        }
        return null;
    }

    public final void k(nx2 nx2Var) {
        g4h.d(this.o.y);
        sb5 sb5Var = this.b;
        String name = sb5Var.getClass().getName();
        String valueOf = String.valueOf(nx2Var);
        StringBuilder sb = new StringBuilder(name.length() + 25 + valueOf.length());
        sb.append("onSignInFailed for ");
        sb.append(name);
        sb.append(" with ");
        sb.append(valueOf);
        sb5Var.d(sb.toString());
        l(nx2Var, null);
    }

    public final void l(nx2 nx2Var, RuntimeException runtimeException) {
        l3b l3bVar;
        bc5 bc5Var = this.o;
        g4h.d(bc5Var.y);
        ief iefVar = this.j;
        if (iefVar != null && (l3bVar = iefVar.j) != null) {
            l3bVar.c();
        }
        g4h.d(this.o.y);
        this.m = null;
        SparseIntArray sparseIntArray = (SparseIntArray) bc5Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        i(nx2Var);
        if ((this.b instanceof kff) && nx2Var.b != 24) {
            bc5Var.b = true;
            lq9 lq9Var = bc5Var.y;
            lq9Var.sendMessageDelayed(lq9Var.obtainMessage(19), 300000L);
        }
        int i = nx2Var.b;
        if (i == 4) {
            g(bc5.J);
        } else if (i == 25) {
            g(bc5.d(this.c, nx2Var));
        } else {
            LinkedList linkedList = this.a;
            if (linkedList.isEmpty()) {
                this.m = nx2Var;
            } else if (runtimeException != null) {
                g4h.d(bc5Var.y);
                f(null, runtimeException, false);
            } else {
                boolean z = bc5Var.H;
                gq gqVar = this.c;
                if (z) {
                    f(bc5.d(gqVar, nx2Var), null, true);
                    if (!linkedList.isEmpty() && !c(nx2Var) && !bc5Var.g(nx2Var, this.i)) {
                        if (nx2Var.b == 18) {
                            this.k = true;
                        }
                        if (this.k) {
                            lq9 lq9Var2 = bc5Var.y;
                            lq9Var2.sendMessageDelayed(Message.obtain(lq9Var2, 9, gqVar), 5000L);
                            return;
                        }
                        g(bc5.d(gqVar, nx2Var));
                        return;
                    }
                    return;
                }
                g(bc5.d(gqVar, nx2Var));
            }
        }
    }

    public final void m(xef xefVar) {
        g4h.d(this.o.y);
        boolean q = this.b.q();
        LinkedList linkedList = this.a;
        if (q) {
            if (e(xefVar)) {
                h();
                return;
            } else {
                linkedList.add(xefVar);
                return;
            }
        }
        linkedList.add(xefVar);
        nx2 nx2Var = this.m;
        if (nx2Var != null && nx2Var.b()) {
            l(this.m, null);
        } else {
            o();
        }
    }

    public final void n() {
        bc5 bc5Var = this.o;
        g4h.d(bc5Var.y);
        Status status = bc5.I;
        g(status);
        this.d.H(status, false);
        for (yk6 yk6Var : (yk6[]) this.f.keySet().toArray(new yk6[0])) {
            m(new sef(yk6Var, new TaskCompletionSource()));
        }
        i(new nx2(4, null, null));
        if (this.b.q()) {
            bc5Var.y.post(new d3b(new c89(this, (byte) 28), (byte) 23));
        }
    }

    public final void o() {
        bc5 bc5Var = this.o;
        g4h.d(bc5Var.y);
        sb5 sb5Var = this.b;
        if (!sb5Var.q() && !sb5Var.r()) {
            try {
                int F = bc5Var.h.F(bc5Var.e, sb5Var);
                if (F != 0) {
                    nx2 nx2Var = new nx2(F, null, null);
                    String name = sb5Var.getClass().getName();
                    String nx2Var2 = nx2Var.toString();
                    StringBuilder sb = new StringBuilder(name.length() + 35 + nx2Var2.length());
                    sb.append("The service for ");
                    sb.append(name);
                    sb.append(" is not available: ");
                    sb.append(nx2Var2);
                    Log.w("GoogleApiManager", sb.toString());
                    l(nx2Var, null);
                    return;
                }
                wdf wdfVar = new wdf(bc5Var, sb5Var, this.c);
                if (sb5Var.w()) {
                    ief iefVar = this.j;
                    g4h.h(iefVar);
                    l3b l3bVar = iefVar.j;
                    if (l3bVar != null) {
                        l3bVar.c();
                    }
                    tl4 tl4Var = iefVar.i;
                    tl4Var.h = Integer.valueOf(System.identityHashCode(iefVar));
                    f46 f46Var = iefVar.e;
                    Context context = iefVar.c;
                    lq9 lq9Var = iefVar.d;
                    iefVar.j = (l3b) f46Var.a(context, lq9Var.getLooper(), tl4Var, (n3b) tl4Var.f, iefVar, iefVar);
                    iefVar.k = wdfVar;
                    Set set = iefVar.f;
                    if (set != null && !set.isEmpty()) {
                        l3b l3bVar2 = iefVar.j;
                        l3bVar2.getClass();
                        l3bVar2.a(new zi0(l3bVar2));
                    } else {
                        lq9Var.post(new d3b(iefVar));
                    }
                }
                try {
                    sb5Var.a(wdfVar);
                } catch (SecurityException e) {
                    l(new nx2(10, null, null), e);
                }
            } catch (IllegalStateException e2) {
                l(new nx2(10, null, null), e2);
            }
        }
    }

    @Override
    public final void onConnected(Bundle bundle) {
        bc5 bc5Var = this.o;
        if (Looper.myLooper() == bc5Var.y.getLooper()) {
            a();
            return;
        }
        bc5Var.y.post(new d3b(this, (byte) 22));
    }

    @Override
    public final void onConnectionFailed(nx2 nx2Var) {
        l(nx2Var, null);
    }

    @Override
    public final void onConnectionSuspended(int i) {
        bc5 bc5Var = this.o;
        if (Looper.myLooper() == bc5Var.y.getLooper()) {
            b(i);
            return;
        }
        bc5Var.y.post(new yh0(this, i, (byte) 5));
    }
}
