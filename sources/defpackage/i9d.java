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
public final class i9d implements h15, i15 {
    public final a15 b;
    public final go c;
    public final qkc d;
    public final int i;
    public final w9d j;
    public boolean k;
    public final k15 o;
    public final LinkedList a = new LinkedList();
    public final HashSet e = new HashSet();
    public final HashMap f = new HashMap();
    public final ArrayList l = new ArrayList();
    public ft2 m = null;
    public int n = 0;

    public i9d(k15 k15Var, e15 e15Var) {
        this.o = k15Var;
        Looper looper = k15Var.y.getLooper();
        vy6 a = e15Var.a();
        lna lnaVar = lna.a;
        f0c f0cVar = new f0c((rs) a.b, null, (String) a.c, (String) a.d, lnaVar);
        a15 a2 = e15Var.d.a.a(e15Var.a, looper, f0cVar, e15Var.e, this, this);
        gy gyVar = e15Var.c;
        if (gyVar != null && (a2 instanceof hg0)) {
            a2.y = gyVar;
        } else {
            String str = e15Var.b;
            if (str != null && (a2 instanceof hg0)) {
                a2.x = str;
            }
        }
        this.b = a2;
        this.c = e15Var.f;
        this.d = new qkc((byte) 4);
        this.i = e15Var.h;
        if (a2.w()) {
            Context context = k15Var.e;
            jb9 jb9Var = k15Var.y;
            vy6 a3 = e15Var.a();
            this.j = new w9d(context, jb9Var, new f0c((rs) a3.b, null, (String) a3.c, (String) a3.d, lnaVar));
            return;
        }
        this.j = null;
    }

    public final void a() {
        a15 a15Var = this.b;
        k15 k15Var = this.o;
        vye.d(k15Var.y);
        this.m = null;
        i(ft2.f);
        if (this.k) {
            jb9 jb9Var = k15Var.y;
            go goVar = this.c;
            jb9Var.removeMessages(11, goVar);
            k15Var.y.removeMessages(9, goVar);
            this.k = false;
        }
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            v9d v9dVar = ((u9d) it.next()).a;
            if (j(v9dVar.b) != null) {
                it.remove();
            } else {
                try {
                    v9dVar.e.a.accept(a15Var, new TaskCompletionSource());
                } catch (DeadObjectException unused) {
                    onConnectionSuspended(3);
                    a15Var.d("DeadObjectException thrown while calling register listener method.");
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
        vye.d(this.o.y);
        this.m = null;
        this.k = true;
        String str = this.b.f;
        qkc qkcVar = this.d;
        qkcVar.getClass();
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
        qkcVar.g(new Status(20, sb.toString(), null, null), true);
        go goVar = this.c;
        k15 k15Var = this.o;
        jb9 jb9Var = k15Var.y;
        jb9Var.sendMessageDelayed(Message.obtain(jb9Var, 9, goVar), 5000L);
        jb9 jb9Var2 = k15Var.y;
        jb9Var2.sendMessageDelayed(Message.obtain(jb9Var2, 11, goVar), 120000L);
        SparseIntArray sparseIntArray = (SparseIntArray) k15Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        for (u9d u9dVar : this.f.values()) {
            u9dVar.getClass();
        }
    }

    public final boolean c(ft2 ft2Var) {
        synchronized (k15.H) {
            this.o.getClass();
        }
        return false;
    }

    public final void d() {
        LinkedList linkedList = this.a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            lad ladVar = (lad) arrayList.get(i);
            if (this.b.q()) {
                if (e(ladVar)) {
                    linkedList.remove(ladVar);
                }
            } else {
                return;
            }
        }
    }

    public final boolean e(lad ladVar) {
        if (!(ladVar instanceof q9d)) {
            qkc qkcVar = this.d;
            a15 a15Var = this.b;
            ladVar.c(qkcVar, a15Var.w());
            try {
                ladVar.d(this);
                return true;
            } catch (DeadObjectException unused) {
                onConnectionSuspended(1);
                a15Var.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        q9d q9dVar = (q9d) ladVar;
        j94 j = j(q9dVar.f(this));
        if (j == null) {
            qkc qkcVar2 = this.d;
            a15 a15Var2 = this.b;
            ladVar.c(qkcVar2, a15Var2.w());
            try {
                ladVar.d(this);
                return true;
            } catch (DeadObjectException unused2) {
                onConnectionSuspended(1);
                a15Var2.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        String name = this.b.getClass().getName();
        String str = j.a;
        long b = j.b();
        int length = name.length();
        StringBuilder sb = new StringBuilder(length + 53 + String.valueOf(str).length() + 2 + String.valueOf(b).length() + 2);
        uv6.u(sb, name, " could not execute call because it requires feature (", str, ", ");
        sb.append(b);
        sb.append(").");
        Log.w("GoogleApiManager", sb.toString());
        k15 k15Var = this.o;
        if (k15Var.E && q9dVar.g(this)) {
            int h = q9dVar.h(this);
            j9d j9dVar = new j9d(this.c, j);
            ArrayList arrayList = this.l;
            int indexOf = arrayList.indexOf(j9dVar);
            if (indexOf >= 0) {
                j9d j9dVar2 = (j9d) arrayList.get(indexOf);
                k15Var.y.removeMessages(15, j9dVar2);
                k15Var.y.sendMessageDelayed(Message.obtain(k15Var.y, 15, j9dVar2), 5000L);
                return false;
            }
            arrayList.add(j9dVar);
            k15Var.y.sendMessageDelayed(Message.obtain(k15Var.y, 15, j9dVar), 5000L);
            k15Var.y.sendMessageDelayed(Message.obtain(k15Var.y, 16, j9dVar), 120000L);
            ft2 ft2Var = new ft2(1, 2, null, null, Integer.valueOf(h));
            if (!c(ft2Var)) {
                if (k15Var.g(ft2Var, this.i)) {
                    String str2 = j.a;
                    long b2 = j.b();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 55 + String.valueOf(b2).length());
                    km8.z("Notification displayed for missing feature: ", str2, ", version: ", sb2);
                    sb2.append(b2);
                    Log.w("GoogleApiManager", sb2.toString());
                    return false;
                }
                return false;
            }
            String str3 = j.a;
            long b3 = j.b();
            StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 61 + String.valueOf(b3).length());
            km8.z("A dialog should be displayed for missing feature: ", str3, ", version: ", sb3);
            sb3.append(b3);
            Log.w("GoogleApiManager", sb3.toString());
            return false;
        }
        q9dVar.b(new vcc(j));
        return true;
    }

    public final void f(Status status, RuntimeException runtimeException, boolean z) {
        boolean z2;
        vye.d(this.o.y);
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
                lad ladVar = (lad) it.next();
                if (!z || ladVar.a == 2) {
                    if (status != null) {
                        ladVar.a(status);
                    } else {
                        ladVar.b(runtimeException);
                    }
                    it.remove();
                }
            }
            return;
        }
        kr5.i("Status XOR exception should be null");
    }

    public final void g(Status status) {
        vye.d(this.o.y);
        f(status, null, false);
    }

    public final void h() {
        k15 k15Var = this.o;
        jb9 jb9Var = k15Var.y;
        go goVar = this.c;
        jb9Var.removeMessages(12, goVar);
        jb9 jb9Var2 = k15Var.y;
        jb9Var2.sendMessageDelayed(jb9Var2.obtainMessage(12, goVar), k15Var.a);
    }

    public final void i(ft2 ft2Var) {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (txe.a(ft2Var, ft2.f)) {
                    a15 a15Var = this.b;
                    if (!a15Var.q() || a15Var.g == null) {
                        uj4.l("Failed to connect when checking package");
                        return;
                    }
                }
                throw null;
            }
            wtb.o();
            return;
        }
        hashSet.clear();
    }

    public final j94 j(j94[] j94VarArr) {
        j94[] j94VarArr2;
        if (j94VarArr != null && j94VarArr.length != 0) {
            lue lueVar = this.b.B;
            if (lueVar == null) {
                j94VarArr2 = null;
            } else {
                j94VarArr2 = lueVar.b;
            }
            if (j94VarArr2 == null) {
                j94VarArr2 = new j94[0];
            }
            goa goaVar = new goa(j94VarArr2.length);
            for (j94 j94Var : j94VarArr2) {
                goaVar.put(j94Var.a, Long.valueOf(j94Var.b()));
            }
            for (j94 j94Var2 : j94VarArr) {
                Long l = (Long) goaVar.get(j94Var2.a);
                if (l == null || l.longValue() < j94Var2.b()) {
                    return j94Var2;
                }
            }
        }
        return null;
    }

    public final void k(ft2 ft2Var) {
        vye.d(this.o.y);
        a15 a15Var = this.b;
        String name = a15Var.getClass().getName();
        String valueOf = String.valueOf(ft2Var);
        StringBuilder sb = new StringBuilder(name.length() + 25 + valueOf.length());
        sb.append("onSignInFailed for ");
        sb.append(name);
        sb.append(" with ");
        sb.append(valueOf);
        a15Var.d(sb.toString());
        l(ft2Var, null);
    }

    public final void l(ft2 ft2Var, RuntimeException runtimeException) {
        jna jnaVar;
        k15 k15Var = this.o;
        vye.d(k15Var.y);
        w9d w9dVar = this.j;
        if (w9dVar != null && (jnaVar = w9dVar.j) != null) {
            jnaVar.c();
        }
        vye.d(this.o.y);
        this.m = null;
        SparseIntArray sparseIntArray = (SparseIntArray) k15Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        i(ft2Var);
        if ((this.b instanceof wad) && ft2Var.b != 24) {
            k15Var.b = true;
            jb9 jb9Var = k15Var.y;
            jb9Var.sendMessageDelayed(jb9Var.obtainMessage(19), 300000L);
        }
        int i = ft2Var.b;
        if (i == 4) {
            g(k15.G);
        } else if (i == 25) {
            g(k15.d(this.c, ft2Var));
        } else {
            LinkedList linkedList = this.a;
            if (linkedList.isEmpty()) {
                this.m = ft2Var;
            } else if (runtimeException != null) {
                vye.d(k15Var.y);
                f(null, runtimeException, false);
            } else {
                boolean z = k15Var.E;
                go goVar = this.c;
                if (z) {
                    f(k15.d(goVar, ft2Var), null, true);
                    if (!linkedList.isEmpty() && !c(ft2Var) && !k15Var.g(ft2Var, this.i)) {
                        if (ft2Var.b == 18) {
                            this.k = true;
                        }
                        if (this.k) {
                            jb9 jb9Var2 = k15Var.y;
                            jb9Var2.sendMessageDelayed(Message.obtain(jb9Var2, 9, goVar), 5000L);
                            return;
                        }
                        g(k15.d(goVar, ft2Var));
                        return;
                    }
                    return;
                }
                g(k15.d(goVar, ft2Var));
            }
        }
    }

    public final void m(lad ladVar) {
        vye.d(this.o.y);
        boolean q = this.b.q();
        LinkedList linkedList = this.a;
        if (q) {
            if (e(ladVar)) {
                h();
                return;
            } else {
                linkedList.add(ladVar);
                return;
            }
        }
        linkedList.add(ladVar);
        ft2 ft2Var = this.m;
        if (ft2Var != null && ft2Var.b()) {
            l(this.m, null);
        } else {
            o();
        }
    }

    public final void n() {
        k15 k15Var = this.o;
        vye.d(k15Var.y);
        Status status = k15.F;
        g(status);
        this.d.g(status, false);
        for (b96 b96Var : (b96[]) this.f.keySet().toArray(new b96[0])) {
            m(new gad(b96Var, new TaskCompletionSource()));
        }
        i(new ft2(4, null, null));
        if (this.b.q()) {
            k15Var.y.post(new pxa(new gh9(this, (byte) 21), (byte) 20));
        }
    }

    public final void o() {
        k15 k15Var = this.o;
        vye.d(k15Var.y);
        a15 a15Var = this.b;
        if (!a15Var.q() && !a15Var.r()) {
            try {
                int e = k15Var.h.e(k15Var.e, a15Var);
                if (e != 0) {
                    ft2 ft2Var = new ft2(e, null, null);
                    String name = a15Var.getClass().getName();
                    String ft2Var2 = ft2Var.toString();
                    StringBuilder sb = new StringBuilder(name.length() + 35 + ft2Var2.length());
                    sb.append("The service for ");
                    sb.append(name);
                    sb.append(" is not available: ");
                    sb.append(ft2Var2);
                    Log.w("GoogleApiManager", sb.toString());
                    l(ft2Var, null);
                    return;
                }
                k9d k9dVar = new k9d(k15Var, a15Var, this.c);
                if (a15Var.w()) {
                    w9d w9dVar = this.j;
                    vye.h(w9dVar);
                    jna jnaVar = w9dVar.j;
                    if (jnaVar != null) {
                        jnaVar.c();
                    }
                    f0c f0cVar = w9dVar.i;
                    f0cVar.h = Integer.valueOf(System.identityHashCode(w9dVar));
                    rs5 rs5Var = w9dVar.e;
                    Context context = w9dVar.c;
                    jb9 jb9Var = w9dVar.d;
                    w9dVar.j = (jna) rs5Var.a(context, jb9Var.getLooper(), f0cVar, (lna) f0cVar.f, w9dVar, w9dVar);
                    w9dVar.k = k9dVar;
                    Set set = w9dVar.f;
                    if (set != null && !set.isEmpty()) {
                        jna jnaVar2 = w9dVar.j;
                        jnaVar2.getClass();
                        jnaVar2.a(new gg0(jnaVar2));
                    } else {
                        jb9Var.post(new pxa(w9dVar));
                    }
                }
                try {
                    a15Var.a(k9dVar);
                } catch (SecurityException e2) {
                    l(new ft2(10, null, null), e2);
                }
            } catch (IllegalStateException e3) {
                l(new ft2(10, null, null), e3);
            }
        }
    }

    @Override
    public final void onConnected(Bundle bundle) {
        k15 k15Var = this.o;
        if (Looper.myLooper() == k15Var.y.getLooper()) {
            a();
            return;
        }
        k15Var.y.post(new pxa(this, (byte) 19));
    }

    @Override
    public final void onConnectionFailed(ft2 ft2Var) {
        l(ft2Var, null);
    }

    @Override
    public final void onConnectionSuspended(int i) {
        k15 k15Var = this.o;
        if (Looper.myLooper() == k15Var.y.getLooper()) {
            b(i);
            return;
        }
        k15Var.y.post(new gf0(this, i, (byte) 5));
    }
}
