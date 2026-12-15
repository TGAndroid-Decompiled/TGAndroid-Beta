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
public final class ohd implements i65, j65 {
    public final b65 b;
    public final hp c;
    public final ugc d;
    public final int i;
    public final cid j;
    public boolean k;
    public final l65 o;
    public final LinkedList a = new LinkedList();
    public final HashSet e = new HashSet();
    public final HashMap f = new HashMap();
    public final ArrayList l = new ArrayList();
    public mv2 m = null;
    public int n = 0;

    public ohd(l65 l65Var, f65 f65Var) {
        this.o = l65Var;
        Looper looper = l65Var.y.getLooper();
        y37 a = f65Var.a();
        nua nuaVar = nua.a;
        hh4 hh4Var = new hh4((rt) a.b, null, (String) a.c, (String) a.d, nuaVar);
        b65 a2 = f65Var.d.a.a(f65Var.a, looper, hh4Var, f65Var.e, this, this);
        qz qzVar = f65Var.c;
        if (qzVar != null && (a2 instanceof rh0)) {
            a2.y = qzVar;
        } else {
            String str = f65Var.b;
            if (str != null && (a2 instanceof rh0)) {
                a2.x = str;
            }
        }
        this.b = a2;
        this.c = f65Var.f;
        this.d = new ugc((byte) 7);
        this.i = f65Var.h;
        if (a2.w()) {
            Context context = l65Var.e;
            di9 di9Var = l65Var.y;
            y37 a3 = f65Var.a();
            this.j = new cid(context, di9Var, new hh4((rt) a3.b, null, (String) a3.c, (String) a3.d, nuaVar));
            return;
        }
        this.j = null;
    }

    public final void a() {
        b65 b65Var = this.b;
        l65 l65Var = this.o;
        n7f.d(l65Var.y);
        this.m = null;
        i(mv2.f);
        if (this.k) {
            di9 di9Var = l65Var.y;
            hp hpVar = this.c;
            di9Var.removeMessages(11, hpVar);
            l65Var.y.removeMessages(9, hpVar);
            this.k = false;
        }
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            bid bidVar = ((aid) it.next()).a;
            if (j(bidVar.b) != null) {
                it.remove();
            } else {
                try {
                    bidVar.e.a.accept(b65Var, new TaskCompletionSource());
                } catch (DeadObjectException unused) {
                    onConnectionSuspended(3);
                    b65Var.d("DeadObjectException thrown while calling register listener method.");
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
        n7f.d(this.o.y);
        this.m = null;
        this.k = true;
        String str = this.b.f;
        ugc ugcVar = this.d;
        ugcVar.getClass();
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
        ugcVar.A(new Status(20, sb.toString(), null, null), true);
        hp hpVar = this.c;
        l65 l65Var = this.o;
        di9 di9Var = l65Var.y;
        di9Var.sendMessageDelayed(Message.obtain(di9Var, 9, hpVar), 5000L);
        di9 di9Var2 = l65Var.y;
        di9Var2.sendMessageDelayed(Message.obtain(di9Var2, 11, hpVar), 120000L);
        SparseIntArray sparseIntArray = (SparseIntArray) l65Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        for (aid aidVar : this.f.values()) {
            aidVar.getClass();
        }
    }

    public final boolean c(mv2 mv2Var) {
        synchronized (l65.H) {
            this.o.getClass();
        }
        return false;
    }

    public final void d() {
        LinkedList linkedList = this.a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            rid ridVar = (rid) arrayList.get(i);
            if (this.b.q()) {
                if (e(ridVar)) {
                    linkedList.remove(ridVar);
                }
            } else {
                return;
            }
        }
    }

    public final boolean e(rid ridVar) {
        if (!(ridVar instanceof whd)) {
            ugc ugcVar = this.d;
            b65 b65Var = this.b;
            ridVar.c(ugcVar, b65Var.w());
            try {
                ridVar.d(this);
                return true;
            } catch (DeadObjectException unused) {
                onConnectionSuspended(1);
                b65Var.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        whd whdVar = (whd) ridVar;
        yb4 j = j(whdVar.f(this));
        if (j == null) {
            ugc ugcVar2 = this.d;
            b65 b65Var2 = this.b;
            ridVar.c(ugcVar2, b65Var2.w());
            try {
                ridVar.d(this);
                return true;
            } catch (DeadObjectException unused2) {
                onConnectionSuspended(1);
                b65Var2.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        String name = this.b.getClass().getName();
        String str = j.a;
        long b = j.b();
        int length = name.length();
        StringBuilder sb = new StringBuilder(length + 53 + String.valueOf(str).length() + 2 + String.valueOf(b).length() + 2);
        g37.u(sb, name, " could not execute call because it requires feature (", str, ", ");
        sb.append(b);
        sb.append(").");
        Log.w("GoogleApiManager", sb.toString());
        l65 l65Var = this.o;
        if (l65Var.E && whdVar.g(this)) {
            int h = whdVar.h(this);
            phd phdVar = new phd(this.c, j);
            ArrayList arrayList = this.l;
            int indexOf = arrayList.indexOf(phdVar);
            if (indexOf >= 0) {
                phd phdVar2 = (phd) arrayList.get(indexOf);
                l65Var.y.removeMessages(15, phdVar2);
                l65Var.y.sendMessageDelayed(Message.obtain(l65Var.y, 15, phdVar2), 5000L);
                return false;
            }
            arrayList.add(phdVar);
            l65Var.y.sendMessageDelayed(Message.obtain(l65Var.y, 15, phdVar), 5000L);
            l65Var.y.sendMessageDelayed(Message.obtain(l65Var.y, 16, phdVar), 120000L);
            mv2 mv2Var = new mv2(1, 2, null, null, Integer.valueOf(h));
            if (!c(mv2Var)) {
                if (l65Var.g(mv2Var, this.i)) {
                    String str2 = j.a;
                    long b2 = j.b();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 55 + String.valueOf(b2).length());
                    ft8.A("Notification displayed for missing feature: ", str2, ", version: ", sb2);
                    sb2.append(b2);
                    Log.w("GoogleApiManager", sb2.toString());
                    return false;
                }
                return false;
            }
            String str3 = j.a;
            long b3 = j.b();
            StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 61 + String.valueOf(b3).length());
            ft8.A("A dialog should be displayed for missing feature: ", str3, ", version: ", sb3);
            sb3.append(b3);
            Log.w("GoogleApiManager", sb3.toString());
            return false;
        }
        whdVar.b(new okc(j));
        return true;
    }

    public final void f(Status status, RuntimeException runtimeException, boolean z) {
        boolean z2;
        n7f.d(this.o.y);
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
                rid ridVar = (rid) it.next();
                if (!z || ridVar.a == 2) {
                    if (status != null) {
                        ridVar.a(status);
                    } else {
                        ridVar.b(runtimeException);
                    }
                    it.remove();
                }
            }
            return;
        }
        ji6.j("Status XOR exception should be null");
    }

    public final void g(Status status) {
        n7f.d(this.o.y);
        f(status, null, false);
    }

    public final void h() {
        l65 l65Var = this.o;
        di9 di9Var = l65Var.y;
        hp hpVar = this.c;
        di9Var.removeMessages(12, hpVar);
        di9 di9Var2 = l65Var.y;
        di9Var2.sendMessageDelayed(di9Var2.obtainMessage(12, hpVar), l65Var.a);
    }

    public final void i(mv2 mv2Var) {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (l6f.a(mv2Var, mv2.f)) {
                    b65 b65Var = this.b;
                    if (!b65Var.q() || b65Var.g == null) {
                        lm4.j("Failed to connect when checking package");
                        return;
                    }
                }
                throw null;
            }
            rfc.e();
            return;
        }
        hashSet.clear();
    }

    public final yb4 j(yb4[] yb4VarArr) {
        yb4[] yb4VarArr2;
        if (yb4VarArr != null && yb4VarArr.length != 0) {
            r2f r2fVar = this.b.B;
            if (r2fVar == null) {
                yb4VarArr2 = null;
            } else {
                yb4VarArr2 = r2fVar.b;
            }
            if (yb4VarArr2 == null) {
                yb4VarArr2 = new yb4[0];
            }
            ova ovaVar = new ova(yb4VarArr2.length);
            for (yb4 yb4Var : yb4VarArr2) {
                ovaVar.put(yb4Var.a, Long.valueOf(yb4Var.b()));
            }
            for (yb4 yb4Var2 : yb4VarArr) {
                Long l = (Long) ovaVar.get(yb4Var2.a);
                if (l == null || l.longValue() < yb4Var2.b()) {
                    return yb4Var2;
                }
            }
        }
        return null;
    }

    public final void k(mv2 mv2Var) {
        n7f.d(this.o.y);
        b65 b65Var = this.b;
        String name = b65Var.getClass().getName();
        String valueOf = String.valueOf(mv2Var);
        StringBuilder sb = new StringBuilder(name.length() + 25 + valueOf.length());
        sb.append("onSignInFailed for ");
        sb.append(name);
        sb.append(" with ");
        sb.append(valueOf);
        b65Var.d(sb.toString());
        l(mv2Var, null);
    }

    public final void l(mv2 mv2Var, RuntimeException runtimeException) {
        lua luaVar;
        l65 l65Var = this.o;
        n7f.d(l65Var.y);
        cid cidVar = this.j;
        if (cidVar != null && (luaVar = cidVar.j) != null) {
            luaVar.c();
        }
        n7f.d(this.o.y);
        this.m = null;
        SparseIntArray sparseIntArray = (SparseIntArray) l65Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        i(mv2Var);
        if ((this.b instanceof djd) && mv2Var.b != 24) {
            l65Var.b = true;
            di9 di9Var = l65Var.y;
            di9Var.sendMessageDelayed(di9Var.obtainMessage(19), 300000L);
        }
        int i = mv2Var.b;
        if (i == 4) {
            g(l65.G);
        } else if (i == 25) {
            g(l65.d(this.c, mv2Var));
        } else {
            LinkedList linkedList = this.a;
            if (linkedList.isEmpty()) {
                this.m = mv2Var;
            } else if (runtimeException != null) {
                n7f.d(l65Var.y);
                f(null, runtimeException, false);
            } else {
                boolean z = l65Var.E;
                hp hpVar = this.c;
                if (z) {
                    f(l65.d(hpVar, mv2Var), null, true);
                    if (!linkedList.isEmpty() && !c(mv2Var) && !l65Var.g(mv2Var, this.i)) {
                        if (mv2Var.b == 18) {
                            this.k = true;
                        }
                        if (this.k) {
                            di9 di9Var2 = l65Var.y;
                            di9Var2.sendMessageDelayed(Message.obtain(di9Var2, 9, hpVar), 5000L);
                            return;
                        }
                        g(l65.d(hpVar, mv2Var));
                        return;
                    }
                    return;
                }
                g(l65.d(hpVar, mv2Var));
            }
        }
    }

    public final void m(rid ridVar) {
        n7f.d(this.o.y);
        boolean q = this.b.q();
        LinkedList linkedList = this.a;
        if (q) {
            if (e(ridVar)) {
                h();
                return;
            } else {
                linkedList.add(ridVar);
                return;
            }
        }
        linkedList.add(ridVar);
        mv2 mv2Var = this.m;
        if (mv2Var != null && mv2Var.b()) {
            l(this.m, null);
        } else {
            o();
        }
    }

    public final void n() {
        l65 l65Var = this.o;
        n7f.d(l65Var.y);
        Status status = l65.F;
        g(status);
        this.d.A(status, false);
        for (re6 re6Var : (re6[]) this.f.keySet().toArray(new re6[0])) {
            m(new mid(re6Var, new TaskCompletionSource()));
        }
        i(new mv2(4, null, null));
        if (this.b.q()) {
            l65Var.y.post(new dua(new c09(this, (byte) 24), (byte) 22));
        }
    }

    public final void o() {
        l65 l65Var = this.o;
        n7f.d(l65Var.y);
        b65 b65Var = this.b;
        if (!b65Var.q() && !b65Var.r()) {
            try {
                int y = l65Var.h.y(l65Var.e, b65Var);
                if (y != 0) {
                    mv2 mv2Var = new mv2(y, null, null);
                    String name = b65Var.getClass().getName();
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
                qhd qhdVar = new qhd(l65Var, b65Var, this.c);
                if (b65Var.w()) {
                    cid cidVar = this.j;
                    n7f.h(cidVar);
                    lua luaVar = cidVar.j;
                    if (luaVar != null) {
                        luaVar.c();
                    }
                    hh4 hh4Var = cidVar.i;
                    hh4Var.h = Integer.valueOf(System.identityHashCode(cidVar));
                    dy5 dy5Var = cidVar.e;
                    Context context = cidVar.c;
                    di9 di9Var = cidVar.d;
                    cidVar.j = (lua) dy5Var.a(context, di9Var.getLooper(), hh4Var, (nua) hh4Var.f, cidVar, cidVar);
                    cidVar.k = qhdVar;
                    Set set = cidVar.f;
                    if (set != null && !set.isEmpty()) {
                        lua luaVar2 = cidVar.j;
                        luaVar2.getClass();
                        luaVar2.a(new qh0(luaVar2));
                    } else {
                        di9Var.post(new dua(cidVar));
                    }
                }
                try {
                    b65Var.a(qhdVar);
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
        l65 l65Var = this.o;
        if (Looper.myLooper() == l65Var.y.getLooper()) {
            a();
            return;
        }
        l65Var.y.post(new dua(this, (byte) 21));
    }

    @Override
    public final void onConnectionFailed(mv2 mv2Var) {
        l(mv2Var, null);
    }

    @Override
    public final void onConnectionSuspended(int i) {
        l65 l65Var = this.o;
        if (Looper.myLooper() == l65Var.y.getLooper()) {
            b(i);
            return;
        }
        l65Var.y.post(new pg0(this, i, (byte) 5));
    }
}
