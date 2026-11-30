package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.media.MediaExtractor;
import android.os.Handler;
import android.os.Parcel;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.Closeable;
import java.io.File;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.xml.sax.Attributes;
public final class gbb implements lbb, d2a, oo3, OnCompleteListener, hd9, ohd, nid {
    public final byte a;
    public Object b;
    public Object c;

    public gbb(Attributes attributes, HashMap hashMap) {
        this.a = (byte) 2;
        this.c = attributes;
        String k = ekb.k("style", attributes);
        if (k != null) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(new ckb(k));
            return;
        }
        String k2 = ekb.k("class", attributes);
        if (k2 != null) {
            this.b = new ArrayList();
            for (String str : k2.split(" ")) {
                ckb ckbVar = (ckb) hashMap.get(str.trim());
                if (ckbVar != null) {
                    ((ArrayList) this.b).add(ckbVar);
                }
            }
        }
    }

    public static String u(gbb gbbVar) {
        List<String> list = (List) gbbVar.c;
        StringBuilder sb = new StringBuilder("com.google.android.gms.cast.CATEGORY_CAST");
        String str = (String) gbbVar.b;
        if (str != null) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            if (upperCase.matches("[A-F0-9]+")) {
                sb.append("/");
                sb.append(upperCase);
            } else {
                wd6.i("Invalid application ID: ".concat(str));
                return null;
            }
        }
        if (list != null) {
            if (!list.isEmpty()) {
                if (str == null) {
                    sb.append("/");
                }
                sb.append("/");
                boolean z = true;
                for (String str2 : list) {
                    sd1.b(str2);
                    if (!z) {
                        sb.append(",");
                    }
                    if (!sd1.a.matcher(str2).matches()) {
                        StringBuilder sb2 = new StringBuilder(str2.length());
                        for (int i = 0; i < str2.length(); i++) {
                            char charAt = str2.charAt(i);
                            if ((charAt < 'A' || charAt > 'Z') && ((charAt < 'a' || charAt > 'z') && ((charAt < '0' || charAt > '9') && charAt != '_' && charAt != '-' && charAt != '.' && charAt != ':'))) {
                                sb2.append(String.format("%%%04x", Integer.valueOf(charAt)));
                            } else {
                                sb2.append(charAt);
                            }
                        }
                        str2 = sb2.toString();
                    }
                    sb.append(str2);
                    z = false;
                }
            } else {
                wd6.i("Must specify at least one namespace");
                return null;
            }
        }
        if (str == null && list == null) {
            sb.append("/");
        }
        if (list == null) {
            sb.append("/");
        }
        sb.append("//ALLOW_IPV6");
        return sb.toString();
    }

    @Override
    public final void a(String str, String str2) {
        wrc wrcVar = (wrc) this.c;
        po3 po3Var = (po3) this.b;
        if (!wrcVar.K) {
            if (po3Var == wrcVar.f) {
                wrcVar.a(str, str2);
            }
        } else if (po3Var == wrcVar.V) {
            wrcVar.V = null;
            if (!str.isEmpty()) {
                wrcVar.w(po3Var, str);
            }
            wrcVar.g();
            Log.d("VoiceLive", "field: final words in (" + wrcVar.M.size() + " words)");
            wrcVar.q();
        } else if (po3Var != wrcVar.f) {
        } else {
            Log.d("VoiceLive", "field: recogniser ended by itself error=" + str2);
            if (!str.isEmpty()) {
                wrcVar.w(po3Var, str);
            }
            wrcVar.f = null;
            if (j7f.a == wrcVar) {
                j7f.a = null;
            }
            wrcVar.d = null;
            wrcVar.e = null;
            wrcVar.g();
            wrcVar.q();
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        int i;
        switch (this.a) {
            case 11:
                fcd fcdVar = new fcd((sb4) this.b, (TaskCompletionSource) obj2, (byte) 1);
                wbd wbdVar = (wbd) ((tcd) obj).k();
                Parcel c = wbdVar.c();
                kbd.c(c, fcdVar);
                kbd.b(c, (fo) this.c);
                c.writeStrongBinder(null);
                wbdVar.d(c, 2);
                return;
            default:
                sb4 sb4Var = (sb4) this.b;
                gwd gwdVar = (gwd) obj;
                c8e c8eVar = new c8e(sb4Var, (TaskCompletionSource) obj2);
                Context context = sb4Var.a;
                try {
                    i = x7d.a(context).e(0, context.getPackageName()).versionCode;
                } catch (PackageManager.NameNotFoundException unused) {
                    i = 0;
                }
                mc9 mc9Var = (mc9) this.c;
                mc9Var.f = i;
                i2e i2eVar = (i2e) gwdVar.k();
                io ioVar = new io(new mq2(-1, -1, 0, true), true);
                ioVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
                int i2 = rpd.a;
                obtain.writeStrongBinder(c8eVar);
                obtain.writeInt(1);
                mc9Var.writeToParcel(obtain, 0);
                obtain.writeInt(1);
                ioVar.writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    i2eVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
        }
    }

    @Override
    public final void b(i18 i18Var) {
        gac gacVar = (gac) this.c;
        SparseArray sparseArray = gacVar.h;
        ae1 ae1Var = (ae1) this.b;
        if (i18Var.A() == 0 && (i18Var.A() & 128) != 0) {
            i18Var.O(6);
            int a = i18Var.a() / 4;
            for (int i = 0; i < a; i++) {
                i18Var.k(0, 4, ae1Var.b);
                ae1Var.l(0);
                int f = ae1Var.f(16);
                ae1Var.n(3);
                if (f == 0) {
                    ae1Var.n(13);
                } else {
                    int f2 = ae1Var.f(13);
                    if (sparseArray.get(f2) == null) {
                        sparseArray.put(f2, new e2a(new b6c(gacVar, f2)));
                        gacVar.n++;
                    }
                }
            }
            if (gacVar.a != 2) {
                sparseArray.remove(0);
            }
        }
    }

    @Override
    public final void b0(String str, long j, int i, zhd zhdVar, long j2, long j3) {
        int i2;
        gid gidVar = (gid) this.c;
        if (((nid) this.b) != null) {
            if (i == 2001) {
                Object[] objArr = {Integer.valueOf(gidVar.i)};
                rg6 rg6Var = gidVar.a;
                Log.w(rg6Var.a, rg6Var.d("Possibility of local queue out of sync with receiver queue. Refetching sequence number. Current Local Sequence Number = %d", objArr));
                Iterator it = ((kd9) gidVar.h.b).i.iterator();
                while (it.hasNext()) {
                    ((jd9) it.next()).o();
                }
                i2 = 2001;
            } else {
                i2 = i;
            }
            ((nid) this.b).b0(str, j, i2, zhdVar, j2, j3);
        }
    }

    @Override
    public final void d(String[] strArr, float[] fArr, int i) {
        po3 po3Var = (po3) this.b;
        wrc wrcVar = (wrc) this.c;
        if (po3Var == wrcVar.f) {
            String[] j = on3.j(strArr, fArr, i);
            wrcVar.J = j;
            zrc zrcVar = wrcVar.h;
            if (zrcVar != null) {
                zrcVar.setDetected(j);
            }
            orc orcVar = wrcVar.L;
            if (orcVar != null) {
                orcVar.setDetected(wrcVar.J);
            }
        }
    }

    @Override
    public final void e(float f) {
        po3 po3Var = (po3) this.b;
        wrc wrcVar = (wrc) this.c;
        if (po3Var == wrcVar.f) {
            wrcVar.e(f);
        }
    }

    @Override
    public final void f(String str) {
        ((wrc) this.c).p((po3) this.b, str, -1);
    }

    @Override
    public final String g() {
        StringBuilder sb = new StringBuilder();
        sb.append((String) this.b);
        sb.append("|");
        File file = (File) this.c;
        sb.append(file.length());
        sb.append("|");
        sb.append(file.lastModified());
        return sb.toString();
    }

    @Override
    public final void h(int i, String str) {
        ((wrc) this.c).p((po3) this.b, str, i);
    }

    @Override
    public final void i(String str) {
        po3 po3Var = (po3) this.b;
        wrc wrcVar = (wrc) this.c;
        if (po3Var == wrcVar.f) {
            wrcVar.i(str);
        }
    }

    public final void j(ub9 ub9Var, a49 a49Var) {
        ps psVar = (ps) this.b;
        llc llcVar = (llc) psVar.get(ub9Var);
        if (llcVar == null) {
            llcVar = llc.a();
            psVar.put(ub9Var, llcVar);
        }
        llcVar.c = a49Var;
        llcVar.a |= 8;
    }

    public final void k(ba3 ba3Var) {
        synchronized (ba3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new tjc(this, ba3Var, (byte) 1));
        }
    }

    @Override
    public final Closeable l(MediaExtractor mediaExtractor) {
        mediaExtractor.setDataSource((String) this.b);
        return null;
    }

    public final String m(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        String str2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                str2 = (String) ((ckb) arrayList.get(i)).a.get(str);
                if (str2 != null) {
                    break;
                }
            }
        }
        if (str2 == null) {
            return ekb.k(str, (Attributes) this.c);
        }
        return str2;
    }

    public final java.lang.Integer n(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gbb.n(java.lang.String):java.lang.Integer");
    }

    public final boolean o() {
        zuc zucVar = (zuc) this.c;
        if (zucVar.R0 <= 0.0f && !zucVar.t0()) {
            return false;
        }
        return true;
    }

    @Override
    public final void onComplete(Task task) {
        switch (this.a) {
            case 9:
                n8d n8dVar = (n8d) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                synchronized (n8dVar.f) {
                    n8dVar.e.remove(taskCompletionSource);
                }
                return;
            default:
                ((Map) ((ylc) this.c).c).remove((TaskCompletionSource) this.b);
                return;
        }
    }

    public final a49 p(ub9 ub9Var, int i) {
        llc llcVar;
        a49 a49Var;
        ps psVar = (ps) this.b;
        int d = psVar.d(ub9Var);
        if (d >= 0 && (llcVar = (llc) psVar.i(d)) != null) {
            int i2 = llcVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                llcVar.a = i3;
                if (i == 4) {
                    a49Var = llcVar.b;
                } else if (i == 8) {
                    a49Var = llcVar.c;
                } else {
                    wd6.i("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    psVar.g(d);
                    llcVar.a = 0;
                    llcVar.b = null;
                    llcVar.c = null;
                    llc.d.q0(llcVar);
                }
                return a49Var;
            }
        }
        return null;
    }

    public final void q(ub9 ub9Var) {
        llc llcVar = (llc) ((ps) this.b).get(ub9Var);
        if (llcVar == null) {
            return;
        }
        llcVar.a &= -2;
    }

    public final void r(ub9 ub9Var) {
        ps psVar = (ps) this.b;
        ik6 ik6Var = (ik6) this.c;
        int m = ik6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            } else if (ub9Var == ik6Var.n(m)) {
                Object[] objArr = ik6Var.c;
                Object obj = objArr[m];
                Object obj2 = yjd.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    ik6Var.a = true;
                }
            } else {
                m--;
            }
        }
        llc llcVar = (llc) psVar.get(ub9Var);
        if (llcVar != null) {
            psVar.remove(ub9Var);
            llcVar.a = 0;
            llcVar.b = null;
            llcVar.c = null;
            llc.d.q0(llcVar);
        }
    }

    public final void s(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new g9b(this, obj, SystemClock.elapsedRealtime(), (byte) 14));
        }
    }

    public final void t(fkc fkcVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new sac(this, fkcVar, (byte) 23));
        }
    }

    @Override
    public final void t0(String str, long j, long j2, long j3) {
        nid nidVar = (nid) this.b;
        if (nidVar != null) {
            nidVar.t0(str, j, j2, j3);
        }
    }

    public final String toString() {
        switch (this.a) {
            case 8:
                return "Bounds{lower=" + ((os5) this.b) + " upper=" + ((os5) this.c) + "}";
            default:
                return super.toString();
        }
    }

    @Override
    public final Object zzp() {
        boolean z;
        Map map;
        ofd ofdVar = (ofd) this.b;
        xed xedVar = (xed) this.c;
        xedVar.getClass();
        if (ofd.e()) {
            z = ((Boolean) ofd.c(new qx7("gms:phenotype:phenotype_flag:debug_disable_caching"))).booleanValue();
        } else {
            z = false;
        }
        if (z) {
            map = xedVar.a();
        } else {
            map = xedVar.e;
        }
        if (map == null) {
            synchronized (xedVar.d) {
                Map map2 = xedVar.e;
                map = map2;
                if (map2 == null) {
                    HashMap a = xedVar.a();
                    xedVar.e = a;
                    map = a;
                }
            }
        }
        if (map == null) {
            map = Collections.EMPTY_MAP;
        }
        return (String) map.get(ofdVar.b);
    }

    @Override
    public final void c(rwb rwbVar, r84 r84Var, iac iacVar) {
    }

    public gbb(Context context) {
        this.a = (byte) 16;
        this.b = context;
    }

    public gbb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public gbb(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public gbb(String str, List list) {
        this.a = (byte) 22;
        this.b = str;
        this.c = list;
    }

    public gbb(ylc ylcVar, TaskCompletionSource taskCompletionSource) {
        this.a = (byte) 12;
        this.b = taskCompletionSource;
        Objects.requireNonNull(ylcVar);
        this.c = ylcVar;
    }

    public gbb(z1d z1dVar) {
        this.a = (byte) 20;
        this.b = z1dVar == null ? null : z1dVar.b;
    }

    public gbb(byte b) {
        this.a = b;
        switch (b) {
            case 17:
                this.b = new ConcurrentHashMap(16, 0.75f, 10);
                this.c = new ReferenceQueue();
                return;
            default:
                this.b = new npa(0);
                this.c = new ik6();
                return;
        }
    }

    public gbb(Handler handler, ujc ujcVar) {
        this.a = (byte) 4;
        if (ujcVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = ujcVar;
    }

    public gbb(wrc wrcVar) {
        this.a = (byte) 6;
        this.c = wrcVar;
    }

    public gbb(gac gacVar) {
        this.a = (byte) 3;
        this.c = gacVar;
        this.b = new ae1(4, new byte[4]);
    }

    public gbb(byte b, boolean z) {
        this.a = b;
    }
}
