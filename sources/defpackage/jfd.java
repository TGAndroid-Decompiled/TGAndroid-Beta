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
public final class jfd implements n55, o55 {
    public final h55 b;
    public final gp c;
    public final qec d;
    public final int i;
    public final xfd j;
    public boolean k;
    public final q55 o;
    public final LinkedList a = new LinkedList();
    public final HashSet e = new HashSet();
    public final HashMap f = new HashMap();
    public final ArrayList l = new ArrayList();
    public av2 m = null;
    public int n = 0;

    public jfd(q55 q55Var, k55 k55Var) {
        this.o = q55Var;
        Looper looper = q55Var.y.getLooper();
        x27 a = k55Var.a();
        ysa ysaVar = ysa.a;
        qg4 qg4Var = new qg4((qt) a.b, null, (String) a.c, (String) a.d, ysaVar);
        h55 a2 = k55Var.d.a.a(k55Var.a, looper, qg4Var, k55Var.e, this, this);
        pz pzVar = k55Var.c;
        if (pzVar != null && (a2 instanceof rh0)) {
            a2.y = pzVar;
        } else {
            String str = k55Var.b;
            if (str != null && (a2 instanceof rh0)) {
                a2.x = str;
            }
        }
        this.b = a2;
        this.c = k55Var.f;
        this.d = new qec((byte) 7);
        this.i = k55Var.h;
        if (a2.w()) {
            Context context = q55Var.e;
            vg9 vg9Var = q55Var.y;
            x27 a3 = k55Var.a();
            this.j = new xfd(context, vg9Var, new qg4((qt) a3.b, null, (String) a3.c, (String) a3.d, ysaVar));
            return;
        }
        this.j = null;
    }

    public final void a() {
        h55 h55Var = this.b;
        q55 q55Var = this.o;
        f5f.d(q55Var.y);
        this.m = null;
        i(av2.f);
        if (this.k) {
            vg9 vg9Var = q55Var.y;
            gp gpVar = this.c;
            vg9Var.removeMessages(11, gpVar);
            q55Var.y.removeMessages(9, gpVar);
            this.k = false;
        }
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            wfd wfdVar = ((vfd) it.next()).a;
            if (j(wfdVar.b) != null) {
                it.remove();
            } else {
                try {
                    wfdVar.e.a.accept(h55Var, new TaskCompletionSource());
                } catch (DeadObjectException unused) {
                    onConnectionSuspended(3);
                    h55Var.d("DeadObjectException thrown while calling register listener method.");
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
        f5f.d(this.o.y);
        this.m = null;
        this.k = true;
        String str = this.b.f;
        qec qecVar = this.d;
        qecVar.getClass();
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
        qecVar.A(new Status(20, sb.toString(), null, null), true);
        gp gpVar = this.c;
        q55 q55Var = this.o;
        vg9 vg9Var = q55Var.y;
        vg9Var.sendMessageDelayed(Message.obtain(vg9Var, 9, gpVar), 5000L);
        vg9 vg9Var2 = q55Var.y;
        vg9Var2.sendMessageDelayed(Message.obtain(vg9Var2, 11, gpVar), 120000L);
        SparseIntArray sparseIntArray = (SparseIntArray) q55Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        for (vfd vfdVar : this.f.values()) {
            vfdVar.getClass();
        }
    }

    public final boolean c(av2 av2Var) {
        synchronized (q55.H) {
            this.o.getClass();
        }
        return false;
    }

    public final void d() {
        LinkedList linkedList = this.a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            mgd mgdVar = (mgd) arrayList.get(i);
            if (this.b.q()) {
                if (e(mgdVar)) {
                    linkedList.remove(mgdVar);
                }
            } else {
                return;
            }
        }
    }

    public final boolean e(mgd mgdVar) {
        if (!(mgdVar instanceof rfd)) {
            qec qecVar = this.d;
            h55 h55Var = this.b;
            mgdVar.c(qecVar, h55Var.w());
            try {
                mgdVar.d(this);
                return true;
            } catch (DeadObjectException unused) {
                onConnectionSuspended(1);
                h55Var.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        rfd rfdVar = (rfd) mgdVar;
        hb4 j = j(rfdVar.f(this));
        if (j == null) {
            qec qecVar2 = this.d;
            h55 h55Var2 = this.b;
            mgdVar.c(qecVar2, h55Var2.w());
            try {
                mgdVar.d(this);
                return true;
            } catch (DeadObjectException unused2) {
                onConnectionSuspended(1);
                h55Var2.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        String name = this.b.getClass().getName();
        String str = j.a;
        long b = j.b();
        int length = name.length();
        StringBuilder sb = new StringBuilder(length + 53 + String.valueOf(str).length() + 2 + String.valueOf(b).length() + 2);
        xz6.u(sb, name, " could not execute call because it requires feature (", str, ", ");
        sb.append(b);
        sb.append(").");
        Log.w("GoogleApiManager", sb.toString());
        q55 q55Var = this.o;
        if (q55Var.E && rfdVar.g(this)) {
            int h = rfdVar.h(this);
            kfd kfdVar = new kfd(this.c, j);
            ArrayList arrayList = this.l;
            int indexOf = arrayList.indexOf(kfdVar);
            if (indexOf >= 0) {
                kfd kfdVar2 = (kfd) arrayList.get(indexOf);
                q55Var.y.removeMessages(15, kfdVar2);
                q55Var.y.sendMessageDelayed(Message.obtain(q55Var.y, 15, kfdVar2), 5000L);
                return false;
            }
            arrayList.add(kfdVar);
            q55Var.y.sendMessageDelayed(Message.obtain(q55Var.y, 15, kfdVar), 5000L);
            q55Var.y.sendMessageDelayed(Message.obtain(q55Var.y, 16, kfdVar), 120000L);
            av2 av2Var = new av2(1, 2, null, null, Integer.valueOf(h));
            if (!c(av2Var)) {
                if (q55Var.g(av2Var, this.i)) {
                    String str2 = j.a;
                    long b2 = j.b();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 55 + String.valueOf(b2).length());
                    zr8.z("Notification displayed for missing feature: ", str2, ", version: ", sb2);
                    sb2.append(b2);
                    Log.w("GoogleApiManager", sb2.toString());
                    return false;
                }
                return false;
            }
            String str3 = j.a;
            long b3 = j.b();
            StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 61 + String.valueOf(b3).length());
            zr8.z("A dialog should be displayed for missing feature: ", str3, ", version: ", sb3);
            sb3.append(b3);
            Log.w("GoogleApiManager", sb3.toString());
            return false;
        }
        rfdVar.b(new kic(j));
        return true;
    }

    public final void f(Status status, RuntimeException runtimeException, boolean z) {
        boolean z2;
        f5f.d(this.o.y);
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
                mgd mgdVar = (mgd) it.next();
                if (!z || mgdVar.a == 2) {
                    if (status != null) {
                        mgdVar.a(status);
                    } else {
                        mgdVar.b(runtimeException);
                    }
                    it.remove();
                }
            }
            return;
        }
        ih6.i("Status XOR exception should be null");
    }

    public final void g(Status status) {
        f5f.d(this.o.y);
        f(status, null, false);
    }

    public final void h() {
        q55 q55Var = this.o;
        vg9 vg9Var = q55Var.y;
        gp gpVar = this.c;
        vg9Var.removeMessages(12, gpVar);
        vg9 vg9Var2 = q55Var.y;
        vg9Var2.sendMessageDelayed(vg9Var2.obtainMessage(12, gpVar), q55Var.a);
    }

    public final void i(av2 av2Var) {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (d4f.a(av2Var, av2.f)) {
                    h55 h55Var = this.b;
                    if (!h55Var.q() || h55Var.g == null) {
                        ul4.i("Failed to connect when checking package");
                        return;
                    }
                }
                throw null;
            }
            odc.d();
            return;
        }
        hashSet.clear();
    }

    public final hb4 j(hb4[] hb4VarArr) {
        hb4[] hb4VarArr2;
        if (hb4VarArr != null && hb4VarArr.length != 0) {
            k0f k0fVar = this.b.B;
            if (k0fVar == null) {
                hb4VarArr2 = null;
            } else {
                hb4VarArr2 = k0fVar.b;
            }
            if (hb4VarArr2 == null) {
                hb4VarArr2 = new hb4[0];
            }
            aua auaVar = new aua(hb4VarArr2.length);
            for (hb4 hb4Var : hb4VarArr2) {
                auaVar.put(hb4Var.a, Long.valueOf(hb4Var.b()));
            }
            for (hb4 hb4Var2 : hb4VarArr) {
                Long l = (Long) auaVar.get(hb4Var2.a);
                if (l == null || l.longValue() < hb4Var2.b()) {
                    return hb4Var2;
                }
            }
        }
        return null;
    }

    public final void k(av2 av2Var) {
        f5f.d(this.o.y);
        h55 h55Var = this.b;
        String name = h55Var.getClass().getName();
        String valueOf = String.valueOf(av2Var);
        StringBuilder sb = new StringBuilder(name.length() + 25 + valueOf.length());
        sb.append("onSignInFailed for ");
        sb.append(name);
        sb.append(" with ");
        sb.append(valueOf);
        h55Var.d(sb.toString());
        l(av2Var, null);
    }

    public final void l(av2 av2Var, RuntimeException runtimeException) {
        wsa wsaVar;
        q55 q55Var = this.o;
        f5f.d(q55Var.y);
        xfd xfdVar = this.j;
        if (xfdVar != null && (wsaVar = xfdVar.j) != null) {
            wsaVar.c();
        }
        f5f.d(this.o.y);
        this.m = null;
        SparseIntArray sparseIntArray = (SparseIntArray) q55Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        i(av2Var);
        if ((this.b instanceof xgd) && av2Var.b != 24) {
            q55Var.b = true;
            vg9 vg9Var = q55Var.y;
            vg9Var.sendMessageDelayed(vg9Var.obtainMessage(19), 300000L);
        }
        int i = av2Var.b;
        if (i == 4) {
            g(q55.G);
        } else if (i == 25) {
            g(q55.d(this.c, av2Var));
        } else {
            LinkedList linkedList = this.a;
            if (linkedList.isEmpty()) {
                this.m = av2Var;
            } else if (runtimeException != null) {
                f5f.d(q55Var.y);
                f(null, runtimeException, false);
            } else {
                boolean z = q55Var.E;
                gp gpVar = this.c;
                if (z) {
                    f(q55.d(gpVar, av2Var), null, true);
                    if (!linkedList.isEmpty() && !c(av2Var) && !q55Var.g(av2Var, this.i)) {
                        if (av2Var.b == 18) {
                            this.k = true;
                        }
                        if (this.k) {
                            vg9 vg9Var2 = q55Var.y;
                            vg9Var2.sendMessageDelayed(Message.obtain(vg9Var2, 9, gpVar), 5000L);
                            return;
                        }
                        g(q55.d(gpVar, av2Var));
                        return;
                    }
                    return;
                }
                g(q55.d(gpVar, av2Var));
            }
        }
    }

    public final void m(mgd mgdVar) {
        f5f.d(this.o.y);
        boolean q = this.b.q();
        LinkedList linkedList = this.a;
        if (q) {
            if (e(mgdVar)) {
                h();
                return;
            } else {
                linkedList.add(mgdVar);
                return;
            }
        }
        linkedList.add(mgdVar);
        av2 av2Var = this.m;
        if (av2Var != null && av2Var.b()) {
            l(this.m, null);
        } else {
            o();
        }
    }

    public final void n() {
        q55 q55Var = this.o;
        f5f.d(q55Var.y);
        Status status = q55.F;
        g(status);
        this.d.A(status, false);
        for (qd6 qd6Var : (qd6[]) this.f.keySet().toArray(new qd6[0])) {
            m(new hgd(qd6Var, new TaskCompletionSource()));
        }
        i(new av2(4, null, null));
        if (this.b.q()) {
            q55Var.y.post(new osa(new q79(this, (byte) 25), (byte) 21));
        }
    }

    public final void o() {
        q55 q55Var = this.o;
        f5f.d(q55Var.y);
        h55 h55Var = this.b;
        if (!h55Var.q() && !h55Var.r()) {
            try {
                int y = q55Var.h.y(q55Var.e, h55Var);
                if (y != 0) {
                    av2 av2Var = new av2(y, null, null);
                    String name = h55Var.getClass().getName();
                    String av2Var2 = av2Var.toString();
                    StringBuilder sb = new StringBuilder(name.length() + 35 + av2Var2.length());
                    sb.append("The service for ");
                    sb.append(name);
                    sb.append(" is not available: ");
                    sb.append(av2Var2);
                    Log.w("GoogleApiManager", sb.toString());
                    l(av2Var, null);
                    return;
                }
                lfd lfdVar = new lfd(q55Var, h55Var, this.c);
                if (h55Var.w()) {
                    xfd xfdVar = this.j;
                    f5f.h(xfdVar);
                    wsa wsaVar = xfdVar.j;
                    if (wsaVar != null) {
                        wsaVar.c();
                    }
                    qg4 qg4Var = xfdVar.i;
                    qg4Var.h = Integer.valueOf(System.identityHashCode(xfdVar));
                    cx5 cx5Var = xfdVar.e;
                    Context context = xfdVar.c;
                    vg9 vg9Var = xfdVar.d;
                    xfdVar.j = (wsa) cx5Var.a(context, vg9Var.getLooper(), qg4Var, (ysa) qg4Var.f, xfdVar, xfdVar);
                    xfdVar.k = lfdVar;
                    Set set = xfdVar.f;
                    if (set != null && !set.isEmpty()) {
                        wsa wsaVar2 = xfdVar.j;
                        wsaVar2.getClass();
                        wsaVar2.a(new qh0(wsaVar2));
                    } else {
                        vg9Var.post(new osa(xfdVar));
                    }
                }
                try {
                    h55Var.a(lfdVar);
                } catch (SecurityException e) {
                    l(new av2(10, null, null), e);
                }
            } catch (IllegalStateException e2) {
                l(new av2(10, null, null), e2);
            }
        }
    }

    @Override
    public final void onConnected(Bundle bundle) {
        q55 q55Var = this.o;
        if (Looper.myLooper() == q55Var.y.getLooper()) {
            a();
            return;
        }
        q55Var.y.post(new osa(this, (byte) 20));
    }

    @Override
    public final void onConnectionFailed(av2 av2Var) {
        l(av2Var, null);
    }

    @Override
    public final void onConnectionSuspended(int i) {
        q55 q55Var = this.o;
        if (Looper.myLooper() == q55Var.y.getLooper()) {
            b(i);
            return;
        }
        q55Var.y.post(new og0(this, i, (byte) 5));
    }
}
