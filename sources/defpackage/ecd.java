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
public final class ecd implements z25, a35 {
    public final s25 b;
    public final go c;
    public final qob d;
    public final int i;
    public final scd j;
    public boolean k;
    public final c35 o;
    public final LinkedList a = new LinkedList();
    public final HashSet e = new HashSet();
    public final HashMap f = new HashMap();
    public final ArrayList l = new ArrayList();
    public zt2 m = null;
    public int n = 0;

    public ecd(c35 c35Var, w25 w25Var) {
        this.o = c35Var;
        Looper looper = c35Var.y.getLooper();
        u07 a = w25Var.a();
        aqa aqaVar = aqa.a;
        df4 df4Var = new df4((qs) a.b, null, (String) a.c, (String) a.d, aqaVar);
        s25 a2 = w25Var.d.a.a(w25Var.a, looper, df4Var, w25Var.e, this, this);
        sy syVar = w25Var.c;
        if (syVar != null && (a2 instanceof sg0)) {
            a2.y = syVar;
        } else {
            String str = w25Var.b;
            if (str != null && (a2 instanceof sg0)) {
                a2.x = str;
            }
        }
        this.b = a2;
        this.c = w25Var.f;
        this.d = new qob((byte) 6);
        this.i = w25Var.h;
        if (a2.w()) {
            Context context = c35Var.e;
            vd9 vd9Var = c35Var.y;
            u07 a3 = w25Var.a();
            this.j = new scd(context, vd9Var, new df4((qs) a3.b, null, (String) a3.c, (String) a3.d, aqaVar));
            return;
        }
        this.j = null;
    }

    public final void a() {
        s25 s25Var = this.b;
        c35 c35Var = this.o;
        x1f.d(c35Var.y);
        this.m = null;
        i(zt2.f);
        if (this.k) {
            vd9 vd9Var = c35Var.y;
            go goVar = this.c;
            vd9Var.removeMessages(11, goVar);
            c35Var.y.removeMessages(9, goVar);
            this.k = false;
        }
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            rcd rcdVar = ((qcd) it.next()).a;
            if (j(rcdVar.b) != null) {
                it.remove();
            } else {
                try {
                    rcdVar.e.a.accept(s25Var, new TaskCompletionSource());
                } catch (DeadObjectException unused) {
                    onConnectionSuspended(3);
                    s25Var.d("DeadObjectException thrown while calling register listener method.");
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
        x1f.d(this.o.y);
        this.m = null;
        this.k = true;
        String str = this.b.f;
        qob qobVar = this.d;
        qobVar.getClass();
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
        qobVar.o(new Status(20, sb.toString(), null, null), true);
        go goVar = this.c;
        c35 c35Var = this.o;
        vd9 vd9Var = c35Var.y;
        vd9Var.sendMessageDelayed(Message.obtain(vd9Var, 9, goVar), 5000L);
        vd9 vd9Var2 = c35Var.y;
        vd9Var2.sendMessageDelayed(Message.obtain(vd9Var2, 11, goVar), 120000L);
        SparseIntArray sparseIntArray = (SparseIntArray) c35Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        for (qcd qcdVar : this.f.values()) {
            qcdVar.getClass();
        }
    }

    public final boolean c(zt2 zt2Var) {
        synchronized (c35.H) {
            this.o.getClass();
        }
        return false;
    }

    public final void d() {
        LinkedList linkedList = this.a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            hdd hddVar = (hdd) arrayList.get(i);
            if (this.b.q()) {
                if (e(hddVar)) {
                    linkedList.remove(hddVar);
                }
            } else {
                return;
            }
        }
    }

    public final boolean e(hdd hddVar) {
        if (!(hddVar instanceof mcd)) {
            qob qobVar = this.d;
            s25 s25Var = this.b;
            hddVar.c(qobVar, s25Var.w());
            try {
                hddVar.d(this);
                return true;
            } catch (DeadObjectException unused) {
                onConnectionSuspended(1);
                s25Var.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        mcd mcdVar = (mcd) hddVar;
        ga4 j = j(mcdVar.f(this));
        if (j == null) {
            qob qobVar2 = this.d;
            s25 s25Var2 = this.b;
            hddVar.c(qobVar2, s25Var2.w());
            try {
                hddVar.d(this);
                return true;
            } catch (DeadObjectException unused2) {
                onConnectionSuspended(1);
                s25Var2.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        String name = this.b.getClass().getName();
        String str = j.a;
        long b = j.b();
        int length = name.length();
        StringBuilder sb = new StringBuilder(length + 53 + String.valueOf(str).length() + 2 + String.valueOf(b).length() + 2);
        rw6.v(sb, name, " could not execute call because it requires feature (", str, ", ");
        sb.append(b);
        sb.append(").");
        Log.w("GoogleApiManager", sb.toString());
        c35 c35Var = this.o;
        if (c35Var.E && mcdVar.g(this)) {
            int h = mcdVar.h(this);
            fcd fcdVar = new fcd(this.c, j);
            ArrayList arrayList = this.l;
            int indexOf = arrayList.indexOf(fcdVar);
            if (indexOf >= 0) {
                fcd fcdVar2 = (fcd) arrayList.get(indexOf);
                c35Var.y.removeMessages(15, fcdVar2);
                c35Var.y.sendMessageDelayed(Message.obtain(c35Var.y, 15, fcdVar2), 5000L);
                return false;
            }
            arrayList.add(fcdVar);
            c35Var.y.sendMessageDelayed(Message.obtain(c35Var.y, 15, fcdVar), 5000L);
            c35Var.y.sendMessageDelayed(Message.obtain(c35Var.y, 16, fcdVar), 120000L);
            zt2 zt2Var = new zt2(1, 2, null, null, Integer.valueOf(h));
            if (!c(zt2Var)) {
                if (c35Var.g(zt2Var, this.i)) {
                    String str2 = j.a;
                    long b2 = j.b();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 55 + String.valueOf(b2).length());
                    zo8.z("Notification displayed for missing feature: ", str2, ", version: ", sb2);
                    sb2.append(b2);
                    Log.w("GoogleApiManager", sb2.toString());
                    return false;
                }
                return false;
            }
            String str3 = j.a;
            long b3 = j.b();
            StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 61 + String.valueOf(b3).length());
            zo8.z("A dialog should be displayed for missing feature: ", str3, ", version: ", sb3);
            sb3.append(b3);
            Log.w("GoogleApiManager", sb3.toString());
            return false;
        }
        mcdVar.b(new jfc(j));
        return true;
    }

    public final void f(Status status, RuntimeException runtimeException, boolean z) {
        boolean z2;
        x1f.d(this.o.y);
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
                hdd hddVar = (hdd) it.next();
                if (!z || hddVar.a == 2) {
                    if (status != null) {
                        hddVar.a(status);
                    } else {
                        hddVar.b(runtimeException);
                    }
                    it.remove();
                }
            }
            return;
        }
        te6.i("Status XOR exception should be null");
    }

    public final void g(Status status) {
        x1f.d(this.o.y);
        f(status, null, false);
    }

    public final void h() {
        c35 c35Var = this.o;
        vd9 vd9Var = c35Var.y;
        go goVar = this.c;
        vd9Var.removeMessages(12, goVar);
        vd9 vd9Var2 = c35Var.y;
        vd9Var2.sendMessageDelayed(vd9Var2.obtainMessage(12, goVar), c35Var.a);
    }

    public final void i(zt2 zt2Var) {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (s0f.a(zt2Var, zt2.f)) {
                    s25 s25Var = this.b;
                    if (!s25Var.q() || s25Var.g == null) {
                        kk4.i("Failed to connect when checking package");
                        return;
                    }
                }
                throw null;
            }
            nic.d();
            return;
        }
        hashSet.clear();
    }

    public final ga4 j(ga4[] ga4VarArr) {
        ga4[] ga4VarArr2;
        if (ga4VarArr != null && ga4VarArr.length != 0) {
            hxe hxeVar = this.b.B;
            if (hxeVar == null) {
                ga4VarArr2 = null;
            } else {
                ga4VarArr2 = hxeVar.b;
            }
            if (ga4VarArr2 == null) {
                ga4VarArr2 = new ga4[0];
            }
            vqa vqaVar = new vqa(ga4VarArr2.length);
            for (ga4 ga4Var : ga4VarArr2) {
                vqaVar.put(ga4Var.a, Long.valueOf(ga4Var.b()));
            }
            for (ga4 ga4Var2 : ga4VarArr) {
                Long l = (Long) vqaVar.get(ga4Var2.a);
                if (l == null || l.longValue() < ga4Var2.b()) {
                    return ga4Var2;
                }
            }
        }
        return null;
    }

    public final void k(zt2 zt2Var) {
        x1f.d(this.o.y);
        s25 s25Var = this.b;
        String name = s25Var.getClass().getName();
        String valueOf = String.valueOf(zt2Var);
        StringBuilder sb = new StringBuilder(name.length() + 25 + valueOf.length());
        sb.append("onSignInFailed for ");
        sb.append(name);
        sb.append(" with ");
        sb.append(valueOf);
        s25Var.d(sb.toString());
        l(zt2Var, null);
    }

    public final void l(zt2 zt2Var, RuntimeException runtimeException) {
        ypa ypaVar;
        c35 c35Var = this.o;
        x1f.d(c35Var.y);
        scd scdVar = this.j;
        if (scdVar != null && (ypaVar = scdVar.j) != null) {
            ypaVar.c();
        }
        x1f.d(this.o.y);
        this.m = null;
        SparseIntArray sparseIntArray = (SparseIntArray) c35Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        i(zt2Var);
        if ((this.b instanceof sdd) && zt2Var.b != 24) {
            c35Var.b = true;
            vd9 vd9Var = c35Var.y;
            vd9Var.sendMessageDelayed(vd9Var.obtainMessage(19), 300000L);
        }
        int i = zt2Var.b;
        if (i == 4) {
            g(c35.G);
        } else if (i == 25) {
            g(c35.d(this.c, zt2Var));
        } else {
            LinkedList linkedList = this.a;
            if (linkedList.isEmpty()) {
                this.m = zt2Var;
            } else if (runtimeException != null) {
                x1f.d(c35Var.y);
                f(null, runtimeException, false);
            } else {
                boolean z = c35Var.E;
                go goVar = this.c;
                if (z) {
                    f(c35.d(goVar, zt2Var), null, true);
                    if (!linkedList.isEmpty() && !c(zt2Var) && !c35Var.g(zt2Var, this.i)) {
                        if (zt2Var.b == 18) {
                            this.k = true;
                        }
                        if (this.k) {
                            vd9 vd9Var2 = c35Var.y;
                            vd9Var2.sendMessageDelayed(Message.obtain(vd9Var2, 9, goVar), 5000L);
                            return;
                        }
                        g(c35.d(goVar, zt2Var));
                        return;
                    }
                    return;
                }
                g(c35.d(goVar, zt2Var));
            }
        }
    }

    public final void m(hdd hddVar) {
        x1f.d(this.o.y);
        boolean q = this.b.q();
        LinkedList linkedList = this.a;
        if (q) {
            if (e(hddVar)) {
                h();
                return;
            } else {
                linkedList.add(hddVar);
                return;
            }
        }
        linkedList.add(hddVar);
        zt2 zt2Var = this.m;
        if (zt2Var != null && zt2Var.b()) {
            l(this.m, null);
        } else {
            o();
        }
    }

    public final void n() {
        c35 c35Var = this.o;
        x1f.d(c35Var.y);
        Status status = c35.F;
        g(status);
        this.d.o(status, false);
        for (cb6 cb6Var : (cb6[]) this.f.keySet().toArray(new cb6[0])) {
            m(new cdd(cb6Var, new TaskCompletionSource()));
        }
        i(new zt2(4, null, null));
        if (this.b.q()) {
            c35Var.y.post(new apa(new jc9(this, (byte) 23), (byte) 23));
        }
    }

    public final void o() {
        c35 c35Var = this.o;
        x1f.d(c35Var.y);
        s25 s25Var = this.b;
        if (!s25Var.q() && !s25Var.r()) {
            try {
                int k = c35Var.h.k(c35Var.e, s25Var);
                if (k != 0) {
                    zt2 zt2Var = new zt2(k, null, null);
                    String name = s25Var.getClass().getName();
                    String zt2Var2 = zt2Var.toString();
                    StringBuilder sb = new StringBuilder(name.length() + 35 + zt2Var2.length());
                    sb.append("The service for ");
                    sb.append(name);
                    sb.append(" is not available: ");
                    sb.append(zt2Var2);
                    Log.w("GoogleApiManager", sb.toString());
                    l(zt2Var, null);
                    return;
                }
                gcd gcdVar = new gcd(c35Var, s25Var, this.c);
                if (s25Var.w()) {
                    scd scdVar = this.j;
                    x1f.h(scdVar);
                    ypa ypaVar = scdVar.j;
                    if (ypaVar != null) {
                        ypaVar.c();
                    }
                    df4 df4Var = scdVar.i;
                    df4Var.h = Integer.valueOf(System.identityHashCode(scdVar));
                    ru5 ru5Var = scdVar.e;
                    Context context = scdVar.c;
                    vd9 vd9Var = scdVar.d;
                    scdVar.j = (ypa) ru5Var.a(context, vd9Var.getLooper(), df4Var, (aqa) df4Var.f, scdVar, scdVar);
                    scdVar.k = gcdVar;
                    Set set = scdVar.f;
                    if (set != null && !set.isEmpty()) {
                        ypa ypaVar2 = scdVar.j;
                        ypaVar2.getClass();
                        ypaVar2.a(new rg0(ypaVar2));
                    } else {
                        vd9Var.post(new apa(scdVar));
                    }
                }
                try {
                    s25Var.a(gcdVar);
                } catch (SecurityException e) {
                    l(new zt2(10, null, null), e);
                }
            } catch (IllegalStateException e2) {
                l(new zt2(10, null, null), e2);
            }
        }
    }

    @Override
    public final void onConnected(Bundle bundle) {
        c35 c35Var = this.o;
        if (Looper.myLooper() == c35Var.y.getLooper()) {
            a();
            return;
        }
        c35Var.y.post(new apa(this, (byte) 22));
    }

    @Override
    public final void onConnectionFailed(zt2 zt2Var) {
        l(zt2Var, null);
    }

    @Override
    public final void onConnectionSuspended(int i) {
        c35 c35Var = this.o;
        if (Looper.myLooper() == c35Var.y.getLooper()) {
            b(i);
            return;
        }
        c35Var.y.post(new qf0(this, i, (byte) 5));
    }
}
