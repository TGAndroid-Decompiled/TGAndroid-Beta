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
public final class khd implements f65, g65 {
    public final y55 b;
    public final hp c;
    public final qgc d;
    public final int i;
    public final yhd j;
    public boolean k;
    public final i65 o;
    public final LinkedList a = new LinkedList();
    public final HashSet e = new HashSet();
    public final HashMap f = new HashMap();
    public final ArrayList l = new ArrayList();
    public mv2 m = null;
    public int n = 0;

    public khd(i65 i65Var, c65 c65Var) {
        this.o = i65Var;
        Looper looper = i65Var.y.getLooper();
        v37 a = c65Var.a();
        kua kuaVar = kua.a;
        gh4 gh4Var = new gh4((rt) a.b, null, (String) a.c, (String) a.d, kuaVar);
        y55 a2 = c65Var.d.a.a(c65Var.a, looper, gh4Var, c65Var.e, this, this);
        qz qzVar = c65Var.c;
        if (qzVar != null && (a2 instanceof rh0)) {
            a2.y = qzVar;
        } else {
            String str = c65Var.b;
            if (str != null && (a2 instanceof rh0)) {
                a2.x = str;
            }
        }
        this.b = a2;
        this.c = c65Var.f;
        this.d = new qgc((byte) 7);
        this.i = c65Var.h;
        if (a2.w()) {
            Context context = i65Var.e;
            ai9 ai9Var = i65Var.y;
            v37 a3 = c65Var.a();
            this.j = new yhd(context, ai9Var, new gh4((rt) a3.b, null, (String) a3.c, (String) a3.d, kuaVar));
            return;
        }
        this.j = null;
    }

    public final void a() {
        y55 y55Var = this.b;
        i65 i65Var = this.o;
        j7f.d(i65Var.y);
        this.m = null;
        i(mv2.f);
        if (this.k) {
            ai9 ai9Var = i65Var.y;
            hp hpVar = this.c;
            ai9Var.removeMessages(11, hpVar);
            i65Var.y.removeMessages(9, hpVar);
            this.k = false;
        }
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            xhd xhdVar = ((whd) it.next()).a;
            if (j(xhdVar.b) != null) {
                it.remove();
            } else {
                try {
                    xhdVar.e.a.accept(y55Var, new TaskCompletionSource());
                } catch (DeadObjectException unused) {
                    onConnectionSuspended(3);
                    y55Var.d("DeadObjectException thrown while calling register listener method.");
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
        j7f.d(this.o.y);
        this.m = null;
        this.k = true;
        String str = this.b.f;
        qgc qgcVar = this.d;
        qgcVar.getClass();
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
        qgcVar.A(new Status(20, sb.toString(), null, null), true);
        hp hpVar = this.c;
        i65 i65Var = this.o;
        ai9 ai9Var = i65Var.y;
        ai9Var.sendMessageDelayed(Message.obtain(ai9Var, 9, hpVar), 5000L);
        ai9 ai9Var2 = i65Var.y;
        ai9Var2.sendMessageDelayed(Message.obtain(ai9Var2, 11, hpVar), 120000L);
        SparseIntArray sparseIntArray = (SparseIntArray) i65Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        for (whd whdVar : this.f.values()) {
            whdVar.getClass();
        }
    }

    public final boolean c(mv2 mv2Var) {
        synchronized (i65.H) {
            this.o.getClass();
        }
        return false;
    }

    public final void d() {
        LinkedList linkedList = this.a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            nid nidVar = (nid) arrayList.get(i);
            if (this.b.q()) {
                if (e(nidVar)) {
                    linkedList.remove(nidVar);
                }
            } else {
                return;
            }
        }
    }

    public final boolean e(nid nidVar) {
        if (!(nidVar instanceof shd)) {
            qgc qgcVar = this.d;
            y55 y55Var = this.b;
            nidVar.c(qgcVar, y55Var.w());
            try {
                nidVar.d(this);
                return true;
            } catch (DeadObjectException unused) {
                onConnectionSuspended(1);
                y55Var.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        shd shdVar = (shd) nidVar;
        xb4 j = j(shdVar.f(this));
        if (j == null) {
            qgc qgcVar2 = this.d;
            y55 y55Var2 = this.b;
            nidVar.c(qgcVar2, y55Var2.w());
            try {
                nidVar.d(this);
                return true;
            } catch (DeadObjectException unused2) {
                onConnectionSuspended(1);
                y55Var2.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        String name = this.b.getClass().getName();
        String str = j.a;
        long b = j.b();
        int length = name.length();
        StringBuilder sb = new StringBuilder(length + 53 + String.valueOf(str).length() + 2 + String.valueOf(b).length() + 2);
        d37.u(sb, name, " could not execute call because it requires feature (", str, ", ");
        sb.append(b);
        sb.append(").");
        Log.w("GoogleApiManager", sb.toString());
        i65 i65Var = this.o;
        if (i65Var.E && shdVar.g(this)) {
            int h = shdVar.h(this);
            lhd lhdVar = new lhd(this.c, j);
            ArrayList arrayList = this.l;
            int indexOf = arrayList.indexOf(lhdVar);
            if (indexOf >= 0) {
                lhd lhdVar2 = (lhd) arrayList.get(indexOf);
                i65Var.y.removeMessages(15, lhdVar2);
                i65Var.y.sendMessageDelayed(Message.obtain(i65Var.y, 15, lhdVar2), 5000L);
                return false;
            }
            arrayList.add(lhdVar);
            i65Var.y.sendMessageDelayed(Message.obtain(i65Var.y, 15, lhdVar), 5000L);
            i65Var.y.sendMessageDelayed(Message.obtain(i65Var.y, 16, lhdVar), 120000L);
            mv2 mv2Var = new mv2(1, 2, null, null, Integer.valueOf(h));
            if (!c(mv2Var)) {
                if (i65Var.g(mv2Var, this.i)) {
                    String str2 = j.a;
                    long b2 = j.b();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 55 + String.valueOf(b2).length());
                    ct8.A("Notification displayed for missing feature: ", str2, ", version: ", sb2);
                    sb2.append(b2);
                    Log.w("GoogleApiManager", sb2.toString());
                    return false;
                }
                return false;
            }
            String str3 = j.a;
            long b3 = j.b();
            StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 61 + String.valueOf(b3).length());
            ct8.A("A dialog should be displayed for missing feature: ", str3, ", version: ", sb3);
            sb3.append(b3);
            Log.w("GoogleApiManager", sb3.toString());
            return false;
        }
        shdVar.b(new kkc(j));
        return true;
    }

    public final void f(Status status, RuntimeException runtimeException, boolean z) {
        boolean z2;
        j7f.d(this.o.y);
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
                nid nidVar = (nid) it.next();
                if (!z || nidVar.a == 2) {
                    if (status != null) {
                        nidVar.a(status);
                    } else {
                        nidVar.b(runtimeException);
                    }
                    it.remove();
                }
            }
            return;
        }
        gi6.j("Status XOR exception should be null");
    }

    public final void g(Status status) {
        j7f.d(this.o.y);
        f(status, null, false);
    }

    public final void h() {
        i65 i65Var = this.o;
        ai9 ai9Var = i65Var.y;
        hp hpVar = this.c;
        ai9Var.removeMessages(12, hpVar);
        ai9 ai9Var2 = i65Var.y;
        ai9Var2.sendMessageDelayed(ai9Var2.obtainMessage(12, hpVar), i65Var.a);
    }

    public final void i(mv2 mv2Var) {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (h6f.a(mv2Var, mv2.f)) {
                    y55 y55Var = this.b;
                    if (!y55Var.q() || y55Var.g == null) {
                        km4.j("Failed to connect when checking package");
                        return;
                    }
                }
                throw null;
            }
            nfc.e();
            return;
        }
        hashSet.clear();
    }

    public final xb4 j(xb4[] xb4VarArr) {
        xb4[] xb4VarArr2;
        if (xb4VarArr != null && xb4VarArr.length != 0) {
            n2f n2fVar = this.b.B;
            if (n2fVar == null) {
                xb4VarArr2 = null;
            } else {
                xb4VarArr2 = n2fVar.b;
            }
            if (xb4VarArr2 == null) {
                xb4VarArr2 = new xb4[0];
            }
            lva lvaVar = new lva(xb4VarArr2.length);
            for (xb4 xb4Var : xb4VarArr2) {
                lvaVar.put(xb4Var.a, Long.valueOf(xb4Var.b()));
            }
            for (xb4 xb4Var2 : xb4VarArr) {
                Long l = (Long) lvaVar.get(xb4Var2.a);
                if (l == null || l.longValue() < xb4Var2.b()) {
                    return xb4Var2;
                }
            }
        }
        return null;
    }

    public final void k(mv2 mv2Var) {
        j7f.d(this.o.y);
        y55 y55Var = this.b;
        String name = y55Var.getClass().getName();
        String valueOf = String.valueOf(mv2Var);
        StringBuilder sb = new StringBuilder(name.length() + 25 + valueOf.length());
        sb.append("onSignInFailed for ");
        sb.append(name);
        sb.append(" with ");
        sb.append(valueOf);
        y55Var.d(sb.toString());
        l(mv2Var, null);
    }

    public final void l(mv2 mv2Var, RuntimeException runtimeException) {
        iua iuaVar;
        i65 i65Var = this.o;
        j7f.d(i65Var.y);
        yhd yhdVar = this.j;
        if (yhdVar != null && (iuaVar = yhdVar.j) != null) {
            iuaVar.c();
        }
        j7f.d(this.o.y);
        this.m = null;
        SparseIntArray sparseIntArray = (SparseIntArray) i65Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        i(mv2Var);
        if ((this.b instanceof zid) && mv2Var.b != 24) {
            i65Var.b = true;
            ai9 ai9Var = i65Var.y;
            ai9Var.sendMessageDelayed(ai9Var.obtainMessage(19), 300000L);
        }
        int i = mv2Var.b;
        if (i == 4) {
            g(i65.G);
        } else if (i == 25) {
            g(i65.d(this.c, mv2Var));
        } else {
            LinkedList linkedList = this.a;
            if (linkedList.isEmpty()) {
                this.m = mv2Var;
            } else if (runtimeException != null) {
                j7f.d(i65Var.y);
                f(null, runtimeException, false);
            } else {
                boolean z = i65Var.E;
                hp hpVar = this.c;
                if (z) {
                    f(i65.d(hpVar, mv2Var), null, true);
                    if (!linkedList.isEmpty() && !c(mv2Var) && !i65Var.g(mv2Var, this.i)) {
                        if (mv2Var.b == 18) {
                            this.k = true;
                        }
                        if (this.k) {
                            ai9 ai9Var2 = i65Var.y;
                            ai9Var2.sendMessageDelayed(Message.obtain(ai9Var2, 9, hpVar), 5000L);
                            return;
                        }
                        g(i65.d(hpVar, mv2Var));
                        return;
                    }
                    return;
                }
                g(i65.d(hpVar, mv2Var));
            }
        }
    }

    public final void m(nid nidVar) {
        j7f.d(this.o.y);
        boolean q = this.b.q();
        LinkedList linkedList = this.a;
        if (q) {
            if (e(nidVar)) {
                h();
                return;
            } else {
                linkedList.add(nidVar);
                return;
            }
        }
        linkedList.add(nidVar);
        mv2 mv2Var = this.m;
        if (mv2Var != null && mv2Var.b()) {
            l(this.m, null);
        } else {
            o();
        }
    }

    public final void n() {
        i65 i65Var = this.o;
        j7f.d(i65Var.y);
        Status status = i65.F;
        g(status);
        this.d.A(status, false);
        for (oe6 oe6Var : (oe6[]) this.f.keySet().toArray(new oe6[0])) {
            m(new iid(oe6Var, new TaskCompletionSource()));
        }
        i(new mv2(4, null, null));
        if (this.b.q()) {
            i65Var.y.post(new aua(new zz8(this, (byte) 24), (byte) 22));
        }
    }

    public final void o() {
        i65 i65Var = this.o;
        j7f.d(i65Var.y);
        y55 y55Var = this.b;
        if (!y55Var.q() && !y55Var.r()) {
            try {
                int y = i65Var.h.y(i65Var.e, y55Var);
                if (y != 0) {
                    mv2 mv2Var = new mv2(y, null, null);
                    String name = y55Var.getClass().getName();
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
                mhd mhdVar = new mhd(i65Var, y55Var, this.c);
                if (y55Var.w()) {
                    yhd yhdVar = this.j;
                    j7f.h(yhdVar);
                    iua iuaVar = yhdVar.j;
                    if (iuaVar != null) {
                        iuaVar.c();
                    }
                    gh4 gh4Var = yhdVar.i;
                    gh4Var.h = Integer.valueOf(System.identityHashCode(yhdVar));
                    ay5 ay5Var = yhdVar.e;
                    Context context = yhdVar.c;
                    ai9 ai9Var = yhdVar.d;
                    yhdVar.j = (iua) ay5Var.a(context, ai9Var.getLooper(), gh4Var, (kua) gh4Var.f, yhdVar, yhdVar);
                    yhdVar.k = mhdVar;
                    Set set = yhdVar.f;
                    if (set != null && !set.isEmpty()) {
                        iua iuaVar2 = yhdVar.j;
                        iuaVar2.getClass();
                        iuaVar2.a(new qh0(iuaVar2));
                    } else {
                        ai9Var.post(new aua(yhdVar));
                    }
                }
                try {
                    y55Var.a(mhdVar);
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
        i65 i65Var = this.o;
        if (Looper.myLooper() == i65Var.y.getLooper()) {
            a();
            return;
        }
        i65Var.y.post(new aua(this, (byte) 21));
    }

    @Override
    public final void onConnectionFailed(mv2 mv2Var) {
        l(mv2Var, null);
    }

    @Override
    public final void onConnectionSuspended(int i) {
        i65 i65Var = this.o;
        if (Looper.myLooper() == i65Var.y.getLooper()) {
            b(i);
            return;
        }
        i65Var.y.post(new pg0(this, i, (byte) 5));
    }
}
