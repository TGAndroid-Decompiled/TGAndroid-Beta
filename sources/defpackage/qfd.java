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
public final class qfd implements n55, o55 {
    public final h55 b;
    public final gp c;
    public final vec d;
    public final int i;
    public final egd j;
    public boolean k;
    public final q55 o;
    public final LinkedList a = new LinkedList();
    public final HashSet e = new HashSet();
    public final HashMap f = new HashMap();
    public final ArrayList l = new ArrayList();
    public bv2 m = null;
    public int n = 0;

    public qfd(q55 q55Var, k55 k55Var) {
        this.o = q55Var;
        Looper looper = q55Var.y.getLooper();
        j37 a = k55Var.a();
        fta ftaVar = fta.a;
        rg4 rg4Var = new rg4((qt) a.b, null, (String) a.c, (String) a.d, ftaVar);
        h55 a2 = k55Var.d.a.a(k55Var.a, looper, rg4Var, k55Var.e, this, this);
        rz rzVar = k55Var.c;
        if (rzVar != null && (a2 instanceof qh0)) {
            a2.y = rzVar;
        } else {
            String str = k55Var.b;
            if (str != null && (a2 instanceof qh0)) {
                a2.x = str;
            }
        }
        this.b = a2;
        this.c = k55Var.f;
        this.d = new vec((byte) 7);
        this.i = k55Var.h;
        if (a2.w()) {
            Context context = q55Var.e;
            eh9 eh9Var = q55Var.y;
            j37 a3 = k55Var.a();
            this.j = new egd(context, eh9Var, new rg4((qt) a3.b, null, (String) a3.c, (String) a3.d, ftaVar));
            return;
        }
        this.j = null;
    }

    public final void a() {
        h55 h55Var = this.b;
        q55 q55Var = this.o;
        o5f.d(q55Var.y);
        this.m = null;
        i(bv2.f);
        if (this.k) {
            eh9 eh9Var = q55Var.y;
            gp gpVar = this.c;
            eh9Var.removeMessages(11, gpVar);
            q55Var.y.removeMessages(9, gpVar);
            this.k = false;
        }
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            dgd dgdVar = ((cgd) it.next()).a;
            if (j(dgdVar.b) != null) {
                it.remove();
            } else {
                try {
                    dgdVar.e.a.accept(h55Var, new TaskCompletionSource());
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
        o5f.d(this.o.y);
        this.m = null;
        this.k = true;
        String str = this.b.f;
        vec vecVar = this.d;
        vecVar.getClass();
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
        vecVar.y(new Status(20, sb.toString(), null, null), true);
        gp gpVar = this.c;
        q55 q55Var = this.o;
        eh9 eh9Var = q55Var.y;
        eh9Var.sendMessageDelayed(Message.obtain(eh9Var, 9, gpVar), 5000L);
        eh9 eh9Var2 = q55Var.y;
        eh9Var2.sendMessageDelayed(Message.obtain(eh9Var2, 11, gpVar), 120000L);
        SparseIntArray sparseIntArray = (SparseIntArray) q55Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        for (cgd cgdVar : this.f.values()) {
            cgdVar.getClass();
        }
    }

    public final boolean c(bv2 bv2Var) {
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
            tgd tgdVar = (tgd) arrayList.get(i);
            if (this.b.q()) {
                if (e(tgdVar)) {
                    linkedList.remove(tgdVar);
                }
            } else {
                return;
            }
        }
    }

    public final boolean e(tgd tgdVar) {
        if (!(tgdVar instanceof yfd)) {
            vec vecVar = this.d;
            h55 h55Var = this.b;
            tgdVar.c(vecVar, h55Var.w());
            try {
                tgdVar.d(this);
                return true;
            } catch (DeadObjectException unused) {
                onConnectionSuspended(1);
                h55Var.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        yfd yfdVar = (yfd) tgdVar;
        ib4 j = j(yfdVar.f(this));
        if (j == null) {
            vec vecVar2 = this.d;
            h55 h55Var2 = this.b;
            tgdVar.c(vecVar2, h55Var2.w());
            try {
                tgdVar.d(this);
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
        j07.u(sb, name, " could not execute call because it requires feature (", str, ", ");
        sb.append(b);
        sb.append(").");
        Log.w("GoogleApiManager", sb.toString());
        q55 q55Var = this.o;
        if (q55Var.E && yfdVar.g(this)) {
            int h = yfdVar.h(this);
            rfd rfdVar = new rfd(this.c, j);
            ArrayList arrayList = this.l;
            int indexOf = arrayList.indexOf(rfdVar);
            if (indexOf >= 0) {
                rfd rfdVar2 = (rfd) arrayList.get(indexOf);
                q55Var.y.removeMessages(15, rfdVar2);
                q55Var.y.sendMessageDelayed(Message.obtain(q55Var.y, 15, rfdVar2), 5000L);
                return false;
            }
            arrayList.add(rfdVar);
            q55Var.y.sendMessageDelayed(Message.obtain(q55Var.y, 15, rfdVar), 5000L);
            q55Var.y.sendMessageDelayed(Message.obtain(q55Var.y, 16, rfdVar), 120000L);
            bv2 bv2Var = new bv2(1, 2, null, null, Integer.valueOf(h));
            if (!c(bv2Var)) {
                if (q55Var.g(bv2Var, this.i)) {
                    String str2 = j.a;
                    long b2 = j.b();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 55 + String.valueOf(b2).length());
                    js8.z("Notification displayed for missing feature: ", str2, ", version: ", sb2);
                    sb2.append(b2);
                    Log.w("GoogleApiManager", sb2.toString());
                    return false;
                }
                return false;
            }
            String str3 = j.a;
            long b3 = j.b();
            StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 61 + String.valueOf(b3).length());
            js8.z("A dialog should be displayed for missing feature: ", str3, ", version: ", sb3);
            sb3.append(b3);
            Log.w("GoogleApiManager", sb3.toString());
            return false;
        }
        yfdVar.b(new uic(j));
        return true;
    }

    public final void f(Status status, RuntimeException runtimeException, boolean z) {
        boolean z2;
        o5f.d(this.o.y);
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
                tgd tgdVar = (tgd) it.next();
                if (!z || tgdVar.a == 2) {
                    if (status != null) {
                        tgdVar.a(status);
                    } else {
                        tgdVar.b(runtimeException);
                    }
                    it.remove();
                }
            }
            return;
        }
        jh6.j("Status XOR exception should be null");
    }

    public final void g(Status status) {
        o5f.d(this.o.y);
        f(status, null, false);
    }

    public final void h() {
        q55 q55Var = this.o;
        eh9 eh9Var = q55Var.y;
        gp gpVar = this.c;
        eh9Var.removeMessages(12, gpVar);
        eh9 eh9Var2 = q55Var.y;
        eh9Var2.sendMessageDelayed(eh9Var2.obtainMessage(12, gpVar), q55Var.a);
    }

    public final void i(bv2 bv2Var) {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (m4f.a(bv2Var, bv2.f)) {
                    h55 h55Var = this.b;
                    if (!h55Var.q() || h55Var.g == null) {
                        ul4.j("Failed to connect when checking package");
                        return;
                    }
                }
                throw null;
            }
            ffc.d();
            return;
        }
        hashSet.clear();
    }

    public final ib4 j(ib4[] ib4VarArr) {
        ib4[] ib4VarArr2;
        if (ib4VarArr != null && ib4VarArr.length != 0) {
            t0f t0fVar = this.b.B;
            if (t0fVar == null) {
                ib4VarArr2 = null;
            } else {
                ib4VarArr2 = t0fVar.b;
            }
            if (ib4VarArr2 == null) {
                ib4VarArr2 = new ib4[0];
            }
            hua huaVar = new hua(ib4VarArr2.length);
            for (ib4 ib4Var : ib4VarArr2) {
                huaVar.put(ib4Var.a, Long.valueOf(ib4Var.b()));
            }
            for (ib4 ib4Var2 : ib4VarArr) {
                Long l = (Long) huaVar.get(ib4Var2.a);
                if (l == null || l.longValue() < ib4Var2.b()) {
                    return ib4Var2;
                }
            }
        }
        return null;
    }

    public final void k(bv2 bv2Var) {
        o5f.d(this.o.y);
        h55 h55Var = this.b;
        String name = h55Var.getClass().getName();
        String valueOf = String.valueOf(bv2Var);
        StringBuilder sb = new StringBuilder(name.length() + 25 + valueOf.length());
        sb.append("onSignInFailed for ");
        sb.append(name);
        sb.append(" with ");
        sb.append(valueOf);
        h55Var.d(sb.toString());
        l(bv2Var, null);
    }

    public final void l(bv2 bv2Var, RuntimeException runtimeException) {
        dta dtaVar;
        q55 q55Var = this.o;
        o5f.d(q55Var.y);
        egd egdVar = this.j;
        if (egdVar != null && (dtaVar = egdVar.j) != null) {
            dtaVar.c();
        }
        o5f.d(this.o.y);
        this.m = null;
        SparseIntArray sparseIntArray = (SparseIntArray) q55Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        i(bv2Var);
        if ((this.b instanceof fhd) && bv2Var.b != 24) {
            q55Var.b = true;
            eh9 eh9Var = q55Var.y;
            eh9Var.sendMessageDelayed(eh9Var.obtainMessage(19), 300000L);
        }
        int i = bv2Var.b;
        if (i == 4) {
            g(q55.G);
        } else if (i == 25) {
            g(q55.d(this.c, bv2Var));
        } else {
            LinkedList linkedList = this.a;
            if (linkedList.isEmpty()) {
                this.m = bv2Var;
            } else if (runtimeException != null) {
                o5f.d(q55Var.y);
                f(null, runtimeException, false);
            } else {
                boolean z = q55Var.E;
                gp gpVar = this.c;
                if (z) {
                    f(q55.d(gpVar, bv2Var), null, true);
                    if (!linkedList.isEmpty() && !c(bv2Var) && !q55Var.g(bv2Var, this.i)) {
                        if (bv2Var.b == 18) {
                            this.k = true;
                        }
                        if (this.k) {
                            eh9 eh9Var2 = q55Var.y;
                            eh9Var2.sendMessageDelayed(Message.obtain(eh9Var2, 9, gpVar), 5000L);
                            return;
                        }
                        g(q55.d(gpVar, bv2Var));
                        return;
                    }
                    return;
                }
                g(q55.d(gpVar, bv2Var));
            }
        }
    }

    public final void m(tgd tgdVar) {
        o5f.d(this.o.y);
        boolean q = this.b.q();
        LinkedList linkedList = this.a;
        if (q) {
            if (e(tgdVar)) {
                h();
                return;
            } else {
                linkedList.add(tgdVar);
                return;
            }
        }
        linkedList.add(tgdVar);
        bv2 bv2Var = this.m;
        if (bv2Var != null && bv2Var.b()) {
            l(this.m, null);
        } else {
            o();
        }
    }

    public final void n() {
        q55 q55Var = this.o;
        o5f.d(q55Var.y);
        Status status = q55.F;
        g(status);
        this.d.y(status, false);
        for (rd6 rd6Var : (rd6[]) this.f.keySet().toArray(new rd6[0])) {
            m(new ogd(rd6Var, new TaskCompletionSource()));
        }
        i(new bv2(4, null, null));
        if (this.b.q()) {
            q55Var.y.post(new fsa(new sm9(this, (byte) 21), (byte) 22));
        }
    }

    public final void o() {
        q55 q55Var = this.o;
        o5f.d(q55Var.y);
        h55 h55Var = this.b;
        if (!h55Var.q() && !h55Var.r()) {
            try {
                int w = q55Var.h.w(q55Var.e, h55Var);
                if (w != 0) {
                    bv2 bv2Var = new bv2(w, null, null);
                    String name = h55Var.getClass().getName();
                    String bv2Var2 = bv2Var.toString();
                    StringBuilder sb = new StringBuilder(name.length() + 35 + bv2Var2.length());
                    sb.append("The service for ");
                    sb.append(name);
                    sb.append(" is not available: ");
                    sb.append(bv2Var2);
                    Log.w("GoogleApiManager", sb.toString());
                    l(bv2Var, null);
                    return;
                }
                sfd sfdVar = new sfd(q55Var, h55Var, this.c);
                if (h55Var.w()) {
                    egd egdVar = this.j;
                    o5f.h(egdVar);
                    dta dtaVar = egdVar.j;
                    if (dtaVar != null) {
                        dtaVar.c();
                    }
                    rg4 rg4Var = egdVar.i;
                    rg4Var.h = Integer.valueOf(System.identityHashCode(egdVar));
                    ex5 ex5Var = egdVar.e;
                    Context context = egdVar.c;
                    eh9 eh9Var = egdVar.d;
                    egdVar.j = (dta) ex5Var.a(context, eh9Var.getLooper(), rg4Var, (fta) rg4Var.f, egdVar, egdVar);
                    egdVar.k = sfdVar;
                    Set set = egdVar.f;
                    if (set != null && !set.isEmpty()) {
                        dta dtaVar2 = egdVar.j;
                        dtaVar2.getClass();
                        dtaVar2.a(new ph0(dtaVar2));
                    } else {
                        eh9Var.post(new fsa(egdVar));
                    }
                }
                try {
                    h55Var.a(sfdVar);
                } catch (SecurityException e) {
                    l(new bv2(10, null, null), e);
                }
            } catch (IllegalStateException e2) {
                l(new bv2(10, null, null), e2);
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
        q55Var.y.post(new fsa(this, (byte) 21));
    }

    @Override
    public final void onConnectionFailed(bv2 bv2Var) {
        l(bv2Var, null);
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
