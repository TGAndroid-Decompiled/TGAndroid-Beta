package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Messenger;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.xml.sax.Attributes;
public final class pib implements v3a, cq3, nkb, sa4, bf9, qkd, OnCompleteListener, mud, hgd, Continuation {
    public final byte a;
    public Object b;
    public Object c;

    public pib(Attributes attributes, HashMap hashMap) {
        this.a = (byte) 1;
        this.c = attributes;
        String k = cmb.k("style", attributes);
        if (k != null) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(new amb(k));
            return;
        }
        String k2 = cmb.k("class", attributes);
        if (k2 != null) {
            this.b = new ArrayList();
            for (String str : k2.split(" ")) {
                amb ambVar = (amb) hashMap.get(str.trim());
                if (ambVar != null) {
                    ((ArrayList) this.b).add(ambVar);
                }
            }
        }
    }

    private final void j(java.lang.Object r50, java.lang.Object r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pib.j(java.lang.Object, java.lang.Object):void");
    }

    public final void A(mse mseVar, long j, boolean z) {
        try {
            ase aseVar = (ase) mseVar.g();
            mye myeVar = (mye) mseVar.o().g();
            myeVar.b();
            mze.n((mze) myeVar.b, z);
            aseVar.b();
            mse.r((mse) aseVar.b, (mze) myeVar.a());
            mse mseVar2 = (mse) aseVar.a();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            swe sweVar = (swe) this.b;
            if (i != 0) {
                hwe hweVar = (hwe) sweVar.g();
                hweVar.b();
                swe.r((swe) hweVar.b, j);
                sweVar = (swe) hweVar.a();
            }
            I(mseVar2, sweVar);
        } catch (Throwable th) {
            gsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void B(mse mseVar, int i, long j, boolean z) {
        try {
            hwe hweVar = (hwe) ((swe) this.b).g();
            hweVar.b();
            swe.p((swe) hweVar.b, i);
            this.b = (swe) hweVar.a();
            ase aseVar = (ase) mseVar.g();
            mye myeVar = (mye) mseVar.o().g();
            myeVar.b();
            mze.n((mze) myeVar.b, z);
            aseVar.b();
            mse.r((mse) aseVar.b, (mze) myeVar.a());
            mse mseVar2 = (mse) aseVar.a();
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            swe sweVar = (swe) this.b;
            if (i2 != 0) {
                hwe hweVar2 = (hwe) sweVar.g();
                hweVar2.b();
                swe.r((swe) hweVar2.b, j);
                sweVar = (swe) hweVar2.a();
            }
            I(mseVar2, sweVar);
        } catch (Throwable th) {
            gsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void C(cve cveVar) {
        try {
            sze t = a0f.t();
            t.c((swe) this.b);
            t.b();
            a0f.p((a0f) t.b, cveVar);
            ((l41) this.c).o((a0f) t.a());
        } catch (Throwable th) {
            gsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        n9d n9dVar = (n9d) this.c;
        n9dVar.c.a(f);
        n9dVar.d.a(f);
        n9dVar.b.a(f);
        ((Runnable) this.b).run();
    }

    @Override
    public final void E(byte[] r19, int r20, int r21, defpackage.mkb r22, defpackage.kv2 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pib.E(byte[], int, int, mkb, kv2):void");
    }

    public final void F(g1f g1fVar) {
        try {
            sze t = a0f.t();
            t.c((swe) this.b);
            t.b();
            a0f.r((a0f) t.b, g1fVar);
            ((l41) this.c).o((a0f) t.a());
        } catch (Throwable th) {
            gsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void G(float r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pib.G(float, int):void");
    }

    public final void H(v1f v1fVar) {
        if (v1fVar == null) {
            return;
        }
        try {
            sze t = a0f.t();
            t.c((swe) this.b);
            t.b();
            a0f.s((a0f) t.b, v1fVar);
            ((l41) this.c).o((a0f) t.a());
        } catch (Throwable th) {
            gsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void I(mse mseVar, swe sweVar) {
        if (mseVar == null) {
            return;
        }
        try {
            sze t = a0f.t();
            t.c(sweVar);
            t.b();
            a0f.n((a0f) t.b, mseVar);
            ((l41) this.c).o((a0f) t.a());
        } catch (Throwable th) {
            gsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void J(mte mteVar, swe sweVar) {
        try {
            sze t = a0f.t();
            t.c(sweVar);
            t.b();
            a0f.o((a0f) t.b, mteVar);
            ((l41) this.c).o((a0f) t.a());
        } catch (Throwable th) {
            gsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final int K() {
        return 1;
    }

    @Override
    public final void a(String str, String str2) {
        vtc vtcVar = (vtc) this.c;
        dq3 dq3Var = (dq3) this.b;
        if (!vtcVar.K) {
            if (dq3Var == vtcVar.f) {
                vtcVar.a(str, str2);
            }
        } else if (dq3Var == vtcVar.V) {
            vtcVar.V = null;
            if (!str.isEmpty()) {
                vtcVar.v(dq3Var, str);
            }
            vtcVar.g();
            ue4.b("VoiceLive: field: final words in (" + vtcVar.M.size() + " words)");
            vtcVar.p();
        } else if (dq3Var != vtcVar.f) {
        } else {
            ue4.b("VoiceLive: field: recogniser ended by itself error=" + str2);
            if (!str.isEmpty()) {
                vtcVar.v(dq3Var, str);
            }
            vtcVar.f = null;
            if (m9f.a == vtcVar) {
                m9f.a = null;
            }
            vtcVar.d = null;
            vtcVar.e = null;
            vtcVar.g();
            vtcVar.p();
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 11:
                hed hedVar = new hed((id4) this.b, (TaskCompletionSource) obj2, (byte) 0);
                ydd yddVar = (ydd) ((ved) obj).k();
                Parcel c = yddVar.c();
                mdd.c(c, hedVar);
                mdd.b(c, (ro) this.c);
                yddVar.d(c, 1);
                return;
            case 14:
                j(obj, obj2);
                return;
            default:
                kqd kqdVar = (kqd) this.b;
                String str = (String) this.c;
                ssf ssfVar = (ssf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                if (kqdVar.G == 2) {
                    z = true;
                }
                u2f.j("Not connected to device", z);
                hid hidVar = (hid) ssfVar.k();
                Parcel R = hidVar.R();
                R.writeString(str);
                hidVar.W(R, 5);
                synchronized (kqdVar.t) {
                    if (kqdVar.q != null) {
                        taskCompletionSource.setException(qxd.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        kqdVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override
    public final void b(c38 c38Var) {
        gcc gccVar = (gcc) this.c;
        SparseArray sparseArray = gccVar.h;
        ze1 ze1Var = (ze1) this.b;
        if (c38Var.A() == 0 && (c38Var.A() & 128) != 0) {
            c38Var.O(6);
            int a = c38Var.a() / 4;
            for (int i = 0; i < a; i++) {
                c38Var.k(0, 4, ze1Var.b);
                ze1Var.l(0);
                int f = ze1Var.f(16);
                ze1Var.n(3);
                if (f == 0) {
                    ze1Var.n(13);
                } else {
                    int f2 = ze1Var.f(13);
                    if (sparseArray.get(f2) == null) {
                        sparseArray.put(f2, new w3a(new a8c(gccVar, f2)));
                        gccVar.n++;
                    }
                }
            }
            if (gccVar.a != 2) {
                sparseArray.remove(0);
            }
        }
    }

    @Override
    public final void b0(String str, long j, int i, bkd bkdVar, long j2, long j3) {
        ((jkd) this.c).g = null;
        qkd qkdVar = (qkd) this.b;
        if (qkdVar != null) {
            qkdVar.b0(str, j, i, bkdVar, j2, j3);
        }
    }

    @Override
    public final void d(String[] strArr, float[] fArr, int i) {
        dq3 dq3Var = (dq3) this.b;
        vtc vtcVar = (vtc) this.c;
        if (dq3Var == vtcVar.f) {
            String[] j = cp3.j(strArr, fArr, i);
            vtcVar.J = j;
            ytc ytcVar = vtcVar.h;
            if (ytcVar != null) {
                ytcVar.setDetected(j);
            }
            ntc ntcVar = vtcVar.L;
            if (ntcVar != null) {
                ntcVar.setDetected(vtcVar.J);
            }
        }
    }

    @Override
    public final void e(float f) {
        dq3 dq3Var = (dq3) this.b;
        vtc vtcVar = (vtc) this.c;
        if (dq3Var == vtcVar.f) {
            vtcVar.e(f);
        }
    }

    @Override
    public final void f(String str) {
        ((vtc) this.c).o((dq3) this.b, str, -1);
    }

    @Override
    public final void g(Bitmap bitmap) {
        ipb ipbVar = (ipb) this.b;
        ipbVar.c = bitmap;
        kgf kgfVar = (kgf) this.c;
        kgfVar.l = ipbVar;
        kgfVar.b();
    }

    @Override
    public final void h(int i, String str) {
        ((vtc) this.c).o((dq3) this.b, str, i);
    }

    @Override
    public final void i(String str) {
        dq3 dq3Var = (dq3) this.b;
        vtc vtcVar = (vtc) this.c;
        if (dq3Var == vtcVar.f) {
            vtcVar.i(str);
        }
    }

    public final void k(od9 od9Var, v59 v59Var) {
        bt btVar = (bt) this.b;
        nnc nncVar = (nnc) btVar.get(od9Var);
        if (nncVar == null) {
            nncVar = nnc.a();
            btVar.put(od9Var, nncVar);
        }
        nncVar.c = v59Var;
        nncVar.a |= 8;
    }

    public final void l(ob3 ob3Var) {
        synchronized (ob3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new vlc(this, ob3Var, (byte) 1));
        }
    }

    public final String m(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        String str2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                str2 = (String) ((amb) arrayList.get(i)).a.get(str);
                if (str2 != null) {
                    break;
                }
            }
        }
        if (str2 == null) {
            return cmb.k(str, (Attributes) this.c);
        }
        return str2;
    }

    public final java.lang.Integer n(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pib.n(java.lang.String):java.lang.Integer");
    }

    public final boolean o() {
        xwc xwcVar = (xwc) this.c;
        if (xwcVar.R0 <= 0.0f && !xwcVar.u0()) {
            return false;
        }
        return true;
    }

    @Override
    public final void onComplete(Task task) {
        boolean z;
        boolean z2;
        le1 le1Var;
        boolean z3;
        String str;
        aod aodVar = (aod) this.b;
        le1 le1Var2 = (le1) this.c;
        h07 h07Var = aodVar.b;
        ii6 ii6Var = aod.i;
        if (task.isSuccessful()) {
            Bundle bundle = (Bundle) task.getResult();
            if (bundle != null && bundle.containsKey("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED")) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (true != z3) {
                str = "not existed";
            } else {
                str = "existed";
            }
            ii6Var.b("The module-to-client output switcher flag %s", str);
            if (z3) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(ii6Var.a, ii6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(le1Var2.y)));
                if (!z && le1Var2.y) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (h07Var == null && (le1Var = aodVar.c) != null) {
                    boolean z4 = le1Var.w;
                    boolean z5 = le1Var.s;
                    i07 i07Var = new i07();
                    if (Build.VERSION.SDK_INT >= 30) {
                        i07Var.b = z2;
                        i07Var.d = z4;
                        i07Var.c = z5;
                    }
                    h07.i(new j07(i07Var));
                    Log.i(ii6Var.a, ii6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(aodVar.f), Boolean.valueOf(z2), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                    if (z4) {
                        ipd ipdVar = aodVar.e;
                        u2f.h(ipdVar);
                        gnd gndVar = new gnd(ipdVar);
                        h07.b();
                        h07.c().f = gndVar;
                        qgf.a(scf.CAST_TRANSFER_TO_LOCAL_ENABLED);
                        return;
                    }
                    return;
                }
            }
        }
        z = true;
        Log.i(ii6Var.a, ii6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(le1Var2.y)));
        if (!z) {
        }
        z2 = false;
        if (h07Var == null) {
        }
    }

    public final v59 p(od9 od9Var, int i) {
        nnc nncVar;
        v59 v59Var;
        bt btVar = (bt) this.b;
        int d = btVar.d(od9Var);
        if (d >= 0 && (nncVar = (nnc) btVar.i(d)) != null) {
            int i2 = nncVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                nncVar.a = i3;
                if (i == 4) {
                    v59Var = nncVar.b;
                } else if (i == 8) {
                    v59Var = nncVar.c;
                } else {
                    nf6.i("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    btVar.g(d);
                    nncVar.a = 0;
                    nncVar.b = null;
                    nncVar.c = null;
                    nnc.d.r0(nncVar);
                }
                return v59Var;
            }
        }
        return null;
    }

    public final void q(od9 od9Var) {
        nnc nncVar = (nnc) ((bt) this.b).get(od9Var);
        if (nncVar == null) {
            return;
        }
        nncVar.a &= -2;
    }

    public final void r(od9 od9Var) {
        bt btVar = (bt) this.b;
        zl6 zl6Var = (zl6) this.c;
        int m = zl6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            } else if (od9Var == zl6Var.n(m)) {
                Object[] objArr = zl6Var.c;
                Object obj = objArr[m];
                Object obj2 = bmd.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    zl6Var.a = true;
                }
            } else {
                m--;
            }
        }
        nnc nncVar = (nnc) btVar.get(od9Var);
        if (nncVar != null) {
            btVar.remove(od9Var);
            nncVar.a = 0;
            nncVar.b = null;
            nncVar.c = null;
            nnc.d.r0(nncVar);
        }
    }

    @Override
    public final dkb s(int i, int i2, byte[] bArr) {
        return cn9.c(this, bArr, i2);
    }

    public final void t(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new dbb(this, obj, SystemClock.elapsedRealtime(), (byte) 14));
        }
    }

    @Override
    public final void t0(String str, long j, long j2, long j3) {
        qkd qkdVar = (qkd) this.b;
        if (qkdVar != null) {
            qkdVar.t0(str, j, j2, j3);
        }
    }

    @Override
    public final Object then(Task task) {
        dv9 dv9Var = (dv9) this.b;
        Bundle bundle = (Bundle) this.c;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        if (bundle2 != null && bundle2.containsKey("google.messenger")) {
            return dv9Var.d(bundle).onSuccessTask(oq3.d, ohd.a);
        }
        return task;
    }

    public final void u(hmc hmcVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new bac(this, hmcVar, (byte) 24));
        }
    }

    public final int v(Context context, m35 m35Var) {
        u2f.h(context);
        u2f.h(m35Var);
        int i = 0;
        if (!m35Var.v()) {
            return 0;
        }
        int i2 = m35Var.i();
        int w = w(i2);
        if (w != -1) {
            return w;
        }
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            int i3 = 0;
            while (true) {
                if (i3 < sparseIntArray.size()) {
                    int keyAt = sparseIntArray.keyAt(i3);
                    if (keyAt > i2 && sparseIntArray.get(keyAt) == 0) {
                        break;
                    }
                    i3++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i == -1) {
                i = ((s35) this.c).c(context, i2);
            }
            sparseIntArray.put(i2, i);
        }
        return i;
    }

    public final int w(int i) {
        int i2;
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(i, -1);
        }
        return i2;
    }

    public final void x(Status status, boolean z) {
        HashMap hashMap;
        HashMap hashMap2;
        Map map = (Map) this.b;
        synchronized (map) {
            hashMap = new HashMap(map);
        }
        Map map2 = (Map) this.c;
        synchronized (map2) {
            hashMap2 = new HashMap(map2);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).e(status);
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((TaskCompletionSource) entry2.getKey()).trySetException(new no(status));
            }
        }
    }

    public final void y(mse mseVar) {
        try {
            I(mseVar, (swe) this.b);
        } catch (Throwable th) {
            gsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void z(mse mseVar, int i, long j) {
        try {
            hwe hweVar = (hwe) ((swe) this.b).g();
            hweVar.b();
            swe.p((swe) hweVar.b, i);
            swe sweVar = (swe) hweVar.a();
            this.b = sweVar;
            if (j != 0) {
                hwe hweVar2 = (hwe) sweVar.g();
                hweVar2.b();
                swe.r((swe) hweVar2.b, j);
                sweVar = (swe) hweVar2.a();
            }
            I(mseVar, sweVar);
        } catch (Throwable th) {
            gsd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void reset() {
    }

    @Override
    public final void c(ryb rybVar, ga4 ga4Var, icc iccVar) {
    }

    public pib(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public pib(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public pib(Context context) {
        this.a = (byte) 25;
        this.c = new AtomicLong(-1L);
        this.b = new q35(context, id4.o, new gqb("mlkit:vision"), p35.c);
    }

    public pib(Context context, swe sweVar) {
        this.a = (byte) 17;
        l41 l41Var = new l41((byte) 12);
        try {
            fbc.b(context);
            l41Var.c = fbc.a().c(o61.e).a("PLAY_BILLING_LIBRARY", new q54("proto"), new Object());
        } catch (Throwable unused) {
            l41Var.b = true;
        }
        this.c = l41Var;
        this.b = sweVar;
    }

    public pib(IBinder iBinder) {
        this.a = (byte) 24;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new ryd(iBinder);
            this.b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public pib(myd mydVar) {
        this.a = (byte) 22;
        this.c = new Object();
        this.b = mydVar;
        qdf.O3();
    }

    public pib(s35 s35Var) {
        this.a = (byte) 10;
        this.b = new SparseIntArray();
        u2f.h(s35Var);
        this.c = s35Var;
    }

    public pib(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.b = new c38();
                this.c = new a6d();
                return;
            case 8:
            default:
                this.b = new kra(0);
                this.c = new zl6();
                return;
            case 9:
                this.b = DesugarCollections.synchronizedMap(new WeakHashMap());
                this.c = DesugarCollections.synchronizedMap(new WeakHashMap());
                return;
        }
    }

    public pib(Handler handler, wlc wlcVar) {
        this.a = (byte) 3;
        if (wlcVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = wlcVar;
    }

    public pib(vtc vtcVar) {
        this.a = (byte) 5;
        this.c = vtcVar;
    }

    public pib(gcc gccVar) {
        this.a = (byte) 2;
        this.c = gccVar;
        this.b = new ze1(4, new byte[4]);
    }

    public pib(byte b, boolean z) {
        this.a = b;
    }
}
