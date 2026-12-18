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
public final class bsd implements wa5, xa5 {
    public final oa5 b;
    public final ip c;
    public final iga d;
    public final int i;
    public final psd j;
    public boolean k;
    public final za5 o;
    public final LinkedList a = new LinkedList();
    public final HashSet e = new HashSet();
    public final HashMap f = new HashMap();
    public final ArrayList l = new ArrayList();
    public sw2 m = null;
    public int n = 0;

    public bsd(za5 za5Var, ta5 ta5Var) {
        this.o = za5Var;
        Looper looper = za5Var.y.getLooper();
        p97 a = ta5Var.a();
        h2b h2bVar = h2b.a;
        wk4 wk4Var = new wk4((tt) a.b, null, (String) a.c, (String) a.d, h2bVar);
        oa5 a2 = ta5Var.d.a.a(ta5Var.a, looper, wk4Var, ta5Var.e, this, this);
        vz vzVar = ta5Var.c;
        if (vzVar != null && (a2 instanceof di0)) {
            a2.y = vzVar;
        } else {
            String str = ta5Var.b;
            if (str != null && (a2 instanceof di0)) {
                a2.x = str;
            }
        }
        this.b = a2;
        this.c = ta5Var.f;
        this.d = new iga((byte) 14);
        this.i = ta5Var.h;
        if (a2.w()) {
            Context context = za5Var.e;
            yo9 yo9Var = za5Var.y;
            p97 a3 = ta5Var.a();
            this.j = new psd(context, yo9Var, new wk4((tt) a3.b, null, (String) a3.c, (String) a3.d, h2bVar));
            return;
        }
        this.j = null;
    }

    public final void a() {
        oa5 oa5Var = this.b;
        za5 za5Var = this.o;
        mif.d(za5Var.y);
        this.m = null;
        i(sw2.f);
        if (this.k) {
            yo9 yo9Var = za5Var.y;
            ip ipVar = this.c;
            yo9Var.removeMessages(11, ipVar);
            za5Var.y.removeMessages(9, ipVar);
            this.k = false;
        }
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            osd osdVar = ((nsd) it.next()).a;
            if (j(osdVar.b) != null) {
                it.remove();
            } else {
                try {
                    osdVar.e.a.accept(oa5Var, new TaskCompletionSource());
                } catch (DeadObjectException unused) {
                    onConnectionSuspended(3);
                    oa5Var.d("DeadObjectException thrown while calling register listener method.");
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
        mif.d(this.o.y);
        this.m = null;
        this.k = true;
        String str = this.b.f;
        iga igaVar = this.d;
        igaVar.getClass();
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
        igaVar.P(new Status(20, sb.toString(), null, null), true);
        ip ipVar = this.c;
        za5 za5Var = this.o;
        yo9 yo9Var = za5Var.y;
        yo9Var.sendMessageDelayed(Message.obtain(yo9Var, 9, ipVar), 5000L);
        yo9 yo9Var2 = za5Var.y;
        yo9Var2.sendMessageDelayed(Message.obtain(yo9Var2, 11, ipVar), 120000L);
        SparseIntArray sparseIntArray = (SparseIntArray) za5Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        for (nsd nsdVar : this.f.values()) {
            nsdVar.getClass();
        }
    }

    public final boolean c(sw2 sw2Var) {
        synchronized (za5.K) {
            this.o.getClass();
        }
        return false;
    }

    public final void d() {
        LinkedList linkedList = this.a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            etd etdVar = (etd) arrayList.get(i);
            if (this.b.q()) {
                if (e(etdVar)) {
                    linkedList.remove(etdVar);
                }
            } else {
                return;
            }
        }
    }

    public final boolean e(etd etdVar) {
        if (!(etdVar instanceof jsd)) {
            iga igaVar = this.d;
            oa5 oa5Var = this.b;
            etdVar.c(igaVar, oa5Var.w());
            try {
                etdVar.d(this);
                return true;
            } catch (DeadObjectException unused) {
                onConnectionSuspended(1);
                oa5Var.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        jsd jsdVar = (jsd) etdVar;
        lf4 j = j(jsdVar.f(this));
        if (j == null) {
            iga igaVar2 = this.d;
            oa5 oa5Var2 = this.b;
            etdVar.c(igaVar2, oa5Var2.w());
            try {
                etdVar.d(this);
                return true;
            } catch (DeadObjectException unused2) {
                onConnectionSuspended(1);
                oa5Var2.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        String name = this.b.getClass().getName();
        String str = j.a;
        long b = j.b();
        int length = name.length();
        StringBuilder sb = new StringBuilder(length + 53 + String.valueOf(str).length() + 2 + String.valueOf(b).length() + 2);
        ny6.v(sb, name, " could not execute call because it requires feature (", str, ", ");
        sb.append(b);
        sb.append(").");
        Log.w("GoogleApiManager", sb.toString());
        za5 za5Var = this.o;
        if (za5Var.H && jsdVar.g(this)) {
            int h = jsdVar.h(this);
            csd csdVar = new csd(this.c, j);
            ArrayList arrayList = this.l;
            int indexOf = arrayList.indexOf(csdVar);
            if (indexOf >= 0) {
                csd csdVar2 = (csd) arrayList.get(indexOf);
                za5Var.y.removeMessages(15, csdVar2);
                za5Var.y.sendMessageDelayed(Message.obtain(za5Var.y, 15, csdVar2), 5000L);
                return false;
            }
            arrayList.add(csdVar);
            za5Var.y.sendMessageDelayed(Message.obtain(za5Var.y, 15, csdVar), 5000L);
            za5Var.y.sendMessageDelayed(Message.obtain(za5Var.y, 16, csdVar), 120000L);
            sw2 sw2Var = new sw2(1, 2, null, null, Integer.valueOf(h));
            if (!c(sw2Var)) {
                if (za5Var.g(sw2Var, this.i)) {
                    String str2 = j.a;
                    long b2 = j.b();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 55 + String.valueOf(b2).length());
                    wz8.A("Notification displayed for missing feature: ", str2, ", version: ", sb2);
                    sb2.append(b2);
                    Log.w("GoogleApiManager", sb2.toString());
                    return false;
                }
                return false;
            }
            String str3 = j.a;
            long b3 = j.b();
            StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 61 + String.valueOf(b3).length());
            wz8.A("A dialog should be displayed for missing feature: ", str3, ", version: ", sb3);
            sb3.append(b3);
            Log.w("GoogleApiManager", sb3.toString());
            return false;
        }
        jsdVar.b(new gtc(j));
        return true;
    }

    public final void f(Status status, RuntimeException runtimeException, boolean z) {
        boolean z2;
        mif.d(this.o.y);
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
                etd etdVar = (etd) it.next();
                if (!z || etdVar.a == 2) {
                    if (status != null) {
                        etdVar.a(status);
                    } else {
                        etdVar.b(runtimeException);
                    }
                    it.remove();
                }
            }
            return;
        }
        nn6.k("Status XOR exception should be null");
    }

    public final void g(Status status) {
        mif.d(this.o.y);
        f(status, null, false);
    }

    public final void h() {
        za5 za5Var = this.o;
        yo9 yo9Var = za5Var.y;
        ip ipVar = this.c;
        yo9Var.removeMessages(12, ipVar);
        yo9 yo9Var2 = za5Var.y;
        yo9Var2.sendMessageDelayed(yo9Var2.obtainMessage(12, ipVar), za5Var.a);
    }

    public final void i(sw2 sw2Var) {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (ghf.a(sw2Var, sw2.f)) {
                    oa5 oa5Var = this.b;
                    if (!oa5Var.q() || oa5Var.g == null) {
                        cq4.i("Failed to connect when checking package");
                        return;
                    }
                }
                throw null;
            }
            nhc.g();
            return;
        }
        hashSet.clear();
    }

    public final lf4 j(lf4[] lf4VarArr) {
        lf4[] lf4VarArr2;
        if (lf4VarArr != null && lf4VarArr.length != 0) {
            ycf ycfVar = this.b.B;
            if (ycfVar == null) {
                lf4VarArr2 = null;
            } else {
                lf4VarArr2 = ycfVar.b;
            }
            if (lf4VarArr2 == null) {
                lf4VarArr2 = new lf4[0];
            }
            j3b j3bVar = new j3b(lf4VarArr2.length);
            for (lf4 lf4Var : lf4VarArr2) {
                j3bVar.put(lf4Var.a, Long.valueOf(lf4Var.b()));
            }
            for (lf4 lf4Var2 : lf4VarArr) {
                Long l = (Long) j3bVar.get(lf4Var2.a);
                if (l == null || l.longValue() < lf4Var2.b()) {
                    return lf4Var2;
                }
            }
        }
        return null;
    }

    public final void k(sw2 sw2Var) {
        mif.d(this.o.y);
        oa5 oa5Var = this.b;
        String name = oa5Var.getClass().getName();
        String valueOf = String.valueOf(sw2Var);
        StringBuilder sb = new StringBuilder(name.length() + 25 + valueOf.length());
        sb.append("onSignInFailed for ");
        sb.append(name);
        sb.append(" with ");
        sb.append(valueOf);
        oa5Var.d(sb.toString());
        l(sw2Var, null);
    }

    public final void l(sw2 sw2Var, RuntimeException runtimeException) {
        f2b f2bVar;
        za5 za5Var = this.o;
        mif.d(za5Var.y);
        psd psdVar = this.j;
        if (psdVar != null && (f2bVar = psdVar.j) != null) {
            f2bVar.c();
        }
        mif.d(this.o.y);
        this.m = null;
        SparseIntArray sparseIntArray = (SparseIntArray) za5Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        i(sw2Var);
        if ((this.b instanceof rtd) && sw2Var.b != 24) {
            za5Var.b = true;
            yo9 yo9Var = za5Var.y;
            yo9Var.sendMessageDelayed(yo9Var.obtainMessage(19), 300000L);
        }
        int i = sw2Var.b;
        if (i == 4) {
            g(za5.J);
        } else if (i == 25) {
            g(za5.d(this.c, sw2Var));
        } else {
            LinkedList linkedList = this.a;
            if (linkedList.isEmpty()) {
                this.m = sw2Var;
            } else if (runtimeException != null) {
                mif.d(za5Var.y);
                f(null, runtimeException, false);
            } else {
                boolean z = za5Var.H;
                ip ipVar = this.c;
                if (z) {
                    f(za5.d(ipVar, sw2Var), null, true);
                    if (!linkedList.isEmpty() && !c(sw2Var) && !za5Var.g(sw2Var, this.i)) {
                        if (sw2Var.b == 18) {
                            this.k = true;
                        }
                        if (this.k) {
                            yo9 yo9Var2 = za5Var.y;
                            yo9Var2.sendMessageDelayed(Message.obtain(yo9Var2, 9, ipVar), 5000L);
                            return;
                        }
                        g(za5.d(ipVar, sw2Var));
                        return;
                    }
                    return;
                }
                g(za5.d(ipVar, sw2Var));
            }
        }
    }

    public final void m(etd etdVar) {
        mif.d(this.o.y);
        boolean q = this.b.q();
        LinkedList linkedList = this.a;
        if (q) {
            if (e(etdVar)) {
                h();
                return;
            } else {
                linkedList.add(etdVar);
                return;
            }
        }
        linkedList.add(etdVar);
        sw2 sw2Var = this.m;
        if (sw2Var != null && sw2Var.b()) {
            l(this.m, null);
        } else {
            o();
        }
    }

    public final void n() {
        za5 za5Var = this.o;
        mif.d(za5Var.y);
        Status status = za5.I;
        g(status);
        this.d.P(status, false);
        for (vj6 vj6Var : (vj6[]) this.f.keySet().toArray(new vj6[0])) {
            m(new zsd(vj6Var, new TaskCompletionSource()));
        }
        i(new sw2(4, null, null));
        if (this.b.q()) {
            za5Var.y.post(new x1b(new pf9(this, (byte) 22), (byte) 22));
        }
    }

    public final void o() {
        za5 za5Var = this.o;
        mif.d(za5Var.y);
        oa5 oa5Var = this.b;
        if (!oa5Var.q() && !oa5Var.r()) {
            try {
                int N = za5Var.h.N(za5Var.e, oa5Var);
                if (N != 0) {
                    sw2 sw2Var = new sw2(N, null, null);
                    String name = oa5Var.getClass().getName();
                    String sw2Var2 = sw2Var.toString();
                    StringBuilder sb = new StringBuilder(name.length() + 35 + sw2Var2.length());
                    sb.append("The service for ");
                    sb.append(name);
                    sb.append(" is not available: ");
                    sb.append(sw2Var2);
                    Log.w("GoogleApiManager", sb.toString());
                    l(sw2Var, null);
                    return;
                }
                dsd dsdVar = new dsd(za5Var, oa5Var, this.c);
                if (oa5Var.w()) {
                    psd psdVar = this.j;
                    mif.h(psdVar);
                    f2b f2bVar = psdVar.j;
                    if (f2bVar != null) {
                        f2bVar.c();
                    }
                    wk4 wk4Var = psdVar.i;
                    wk4Var.h = Integer.valueOf(System.identityHashCode(psdVar));
                    g36 g36Var = psdVar.e;
                    Context context = psdVar.c;
                    yo9 yo9Var = psdVar.d;
                    psdVar.j = (f2b) g36Var.a(context, yo9Var.getLooper(), wk4Var, (h2b) wk4Var.f, psdVar, psdVar);
                    psdVar.k = dsdVar;
                    Set set = psdVar.f;
                    if (set != null && !set.isEmpty()) {
                        f2b f2bVar2 = psdVar.j;
                        f2bVar2.getClass();
                        f2bVar2.a(new ci0(f2bVar2));
                    } else {
                        yo9Var.post(new x1b(psdVar));
                    }
                }
                try {
                    oa5Var.a(dsdVar);
                } catch (SecurityException e) {
                    l(new sw2(10, null, null), e);
                }
            } catch (IllegalStateException e2) {
                l(new sw2(10, null, null), e2);
            }
        }
    }

    @Override
    public final void onConnected(Bundle bundle) {
        za5 za5Var = this.o;
        if (Looper.myLooper() == za5Var.y.getLooper()) {
            a();
            return;
        }
        za5Var.y.post(new x1b(this, (byte) 21));
    }

    @Override
    public final void onConnectionFailed(sw2 sw2Var) {
        l(sw2Var, null);
    }

    @Override
    public final void onConnectionSuspended(int i) {
        za5 za5Var = this.o;
        if (Looper.myLooper() == za5Var.y.getLooper()) {
            b(i);
            return;
        }
        za5Var.y.post(new ah0(this, i, (byte) 5));
    }
}
