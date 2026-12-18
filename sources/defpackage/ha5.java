package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class ha5 implements be7, we7, mfa, zm0, b2b, p91, x8c, rk1, wd7, hyc, oo4, SuccessContinuation, du4, m58, o0b {
    public static volatile ha5 b;
    public static volatile ha5 d;
    public Object a;
    public static final Object c = new Object();
    public static final ntd e = new ntd((byte) 3);

    public ha5(byte b2) {
        switch (b2) {
            case 1:
                this.a = new ConcurrentHashMap();
                return;
            case 2:
                j0f j0fVar = j0f.c;
                grd grdVar = new grd(new lye[]{uq5.e, e}, (byte) 9);
                Charset charset = ite.a;
                this.a = grdVar;
                return;
            case 18:
                this.a = new LinkedHashMap();
                return;
            case 28:
                this.a = new cu6();
                return;
            default:
                this.a = new HashSet();
                return;
        }
    }

    public static void r(re3 re3Var, ita itaVar) {
        String str = itaVar.a;
        if (str != null) {
            re3Var.y("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        re3Var.y("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        re3Var.y("X-CRASHLYTICS-API-CLIENT-VERSION", "20.1.1");
        re3Var.y("Accept", "application/json");
        re3Var.y("X-CRASHLYTICS-DEVICE-MODEL", itaVar.b);
        String str2 = itaVar.c;
        if (str2 != null) {
            re3Var.y("X-CRASHLYTICS-OS-BUILD-VERSION", str2);
        }
        String str3 = itaVar.d;
        if (str3 != null) {
            re3Var.y("X-CRASHLYTICS-OS-DISPLAY-VERSION", str3);
        }
        String str4 = itaVar.e.c().a;
        if (str4 != null) {
            re3Var.y("X-CRASHLYTICS-INSTALLATION-ID", str4);
        }
    }

    public static ha5 u() {
        if (d == null) {
            synchronized (c) {
                if (d == null) {
                    d = new ha5((byte) 1);
                }
            }
        }
        ha5 ha5Var = d;
        mif.h(ha5Var);
        return ha5Var;
    }

    public static HashMap y(ita itaVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("build_version", itaVar.h);
        hashMap.put("display_version", itaVar.g);
        hashMap.put("source", Integer.toString(itaVar.i));
        String str = itaVar.f;
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("instance", str);
        }
        return hashMap;
    }

    public final JSONObject A(tt5 tt5Var) {
        String str = (String) this.a;
        int i = tt5Var.b;
        ipf ipfVar = ipf.d;
        ipfVar.w4("Settings response code was: " + i);
        if (i != 200 && i != 201 && i != 202 && i != 203) {
            String str2 = "Settings request failed; (status: " + i + ") from " + str;
            if (ipfVar.C1(6)) {
                Log.e("FirebaseCrashlytics", str2, null);
            }
            return null;
        }
        String str3 = tt5Var.c;
        try {
            return new JSONObject(str3);
        } catch (Exception e2) {
            ipfVar.z4("Failed to parse settings JSON from ".concat(str), e2);
            ipfVar.z4("Settings response " + str3, null);
            return null;
        }
    }

    public final fl2 B() {
        boolean z;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (fl2 fl2Var : ((LinkedHashMap) this.a).values()) {
            arrayList.add(fl2Var.b);
            arrayList2.add(fl2Var.c);
            arrayList3.add(fl2Var.d);
            arrayList4.add(fl2Var.e);
        }
        int[][] iArr = (int[][]) arrayList.toArray(new int[arrayList.size()]);
        long j = 0;
        for (int[] iArr2 : iArr) {
            j += iArr2.length;
        }
        int i = (int) j;
        if (j == i) {
            z = true;
        } else {
            z = false;
        }
        nif.d(j, "the total number of elements (%s) in the arrays must fit in an int", z);
        int[] iArr3 = new int[i];
        int i2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, i2, iArr4.length);
            i2 += iArr4.length;
        }
        return new fl2(iArr3, tef.a((long[][]) arrayList2.toArray(new long[arrayList2.size()])), tef.a((long[][]) arrayList3.toArray(new long[arrayList3.size()])), tef.a((long[][]) arrayList4.toArray(new long[arrayList4.size()])));
    }

    public final void C(Context context, ServiceConnection serviceConnection) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        if (!(serviceConnection instanceof ivf) && concurrentHashMap.containsKey(serviceConnection)) {
            try {
                try {
                    context.unbindService((ServiceConnection) concurrentHashMap.get(serviceConnection));
                } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
                }
                return;
            } finally {
                concurrentHashMap.remove(serviceConnection);
            }
        }
        try {
            context.unbindService(serviceConnection);
        } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused2) {
        }
    }

    @Override
    public final int C1() {
        id0 id0Var = (id0) this.a;
        nn0 nn0Var = id0Var.e0;
        return j6c.p1(id0Var.f0, nn0Var.a(nn0Var.b));
    }

    @Override
    public final void D(boolean z) {
        ((v8d) this.a).setLanguagePillHidden(z);
    }

    public final boolean E(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((wod.a(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (!(serviceConnection instanceof ivf)) {
            ServiceConnection serviceConnection2 = (ServiceConnection) concurrentHashMap.putIfAbsent(serviceConnection, serviceConnection);
            if (serviceConnection2 != null && serviceConnection != serviceConnection2) {
                Log.w("ConnectionTracker", String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection, str, intent.getAction()));
            }
            try {
                boolean bindService = context.bindService(intent, serviceConnection, i);
                if (!bindService) {
                    return false;
                }
                return bindService;
            } finally {
                concurrentHashMap.remove(serviceConnection, serviceConnection);
            }
        }
        return context.bindService(intent, serviceConnection, i);
    }

    @Override
    public final Paint.FontMetricsInt F() {
        return ((d42) this.a).Q1.getEditText().getPaint().getFontMetricsInt();
    }

    @Override
    public final int G0() {
        id0 id0Var = (id0) this.a;
        nn0 nn0Var = id0Var.e0;
        return lq2.f(id0Var.f0, 352321535, nn0Var.a(nn0Var.d));
    }

    @Override
    public final float H() {
        return y40.d(9.66f, zh0.h(xu0.g0((xu0) this.a).b), 0);
    }

    @Override
    public final int I() {
        return xu0.h0((xu0) this.a).d;
    }

    @Override
    public final void J(RectF rectF) {
        rectF.set(((v8d) this.a).W);
    }

    @Override
    public final float J0() {
        return -1.0f;
    }

    @Override
    public final float K0() {
        return -1.0f;
    }

    @Override
    public final View L() {
        return (v8d) this.a;
    }

    @Override
    public final int O() {
        id0 id0Var = (id0) this.a;
        nn0 nn0Var = id0Var.e0;
        return lq2.f(id0Var.f0, 553648127, nn0Var.a(nn0Var.c));
    }

    @Override
    public final boolean P(de7 de7Var) {
        Window.Callback callback;
        cq cqVar = (cq) this.a;
        if (de7Var == de7Var.k() && cqVar.S && (callback = cqVar.f.getCallback()) != null && !cqVar.d0) {
            callback.onMenuOpened(108, de7Var);
            return true;
        }
        return true;
    }

    @Override
    public final void W(int i, int i2, CharSequence charSequence, boolean z) {
        d42 d42Var = (d42) this.a;
        if (d42Var.i0() == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(d42Var.i0().getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                m14.l(spannableStringBuilder, d42Var.i0().getEditText().getPaint().getFontMetricsInt(), false);
            }
            d42Var.i0().setText(spannableStringBuilder);
            d42Var.i0().setSelection(i + charSequence.length());
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
    }

    @Override
    public final boolean a() {
        ck1 ck1Var = (ck1) this.a;
        if (ck1.u0(ck1Var) != null) {
            return ck1.v0(ck1Var).a();
        }
        return j6c.I.o();
    }

    @Override
    public final boolean b(ho4 ho4Var) {
        return false;
    }

    @Override
    public final void b1(Object obj) {
        ef6 ef6Var = (ef6) obj;
        dl3 dl3Var = (dl3) this.a;
        if (ef6Var != null && dl3Var.v0) {
            cq4.f(dl3Var, " did not return a View from onCreateView() or this was called before onCreateView().", "Fragment ");
        }
    }

    @Override
    public final void c1(de7 de7Var) {
        it8 it8Var = ((ActionMenuView) this.a).O;
        if (it8Var != null) {
            it8Var.c1(de7Var);
        }
    }

    @Override
    public final void clear() {
        ((c91) this.a).p0();
    }

    @Override
    public final Object d(eu4 eu4Var, v03 v03Var) {
        Object d2 = ((bb4) this.a).d(new ac3(eu4Var, (byte) 0), v03Var);
        if (d2 == r13.a) {
            return d2;
        }
        return fsc.a;
    }

    @Override
    public final void e(w81 w81Var, f91 f91Var, boolean z) {
        HashSet hashSet;
        int i;
        c91 c91Var = (c91) this.a;
        if (w81Var != null) {
            if (c91Var.h0.j.size() <= 0 && !z) {
                if (c91Var.K > 0 && c91Var.getParentActivity() != null) {
                    w81Var.getClass();
                    g91 g91Var = new g91(true);
                    SparseArray sparseArray = w81Var.d;
                    Object obj = sparseArray.get(0);
                    ArrayList arrayList = g91Var.d;
                    if (obj != null) {
                        arrayList.addAll(((x81) sparseArray.get(0)).b);
                    }
                    if (sparseArray.get(1) != null) {
                        arrayList.addAll(((x81) sparseArray.get(1)).b);
                    }
                    Object obj2 = sparseArray.get(2);
                    ArrayList arrayList2 = g91Var.e;
                    if (obj2 != null) {
                        arrayList2.addAll(((x81) sparseArray.get(2)).b);
                    }
                    Object obj3 = sparseArray.get(3);
                    ArrayList arrayList3 = g91Var.f;
                    if (obj3 != null) {
                        arrayList3.addAll(((x81) sparseArray.get(3)).b);
                    }
                    Object obj4 = sparseArray.get(4);
                    ArrayList arrayList4 = g91Var.g;
                    if (obj4 != null) {
                        arrayList4.addAll(((x81) sparseArray.get(4)).b);
                    }
                    int i2 = 0;
                    while (true) {
                        int size = arrayList.size();
                        hashSet = g91Var.j;
                        if (i2 >= size) {
                            break;
                        }
                        hashSet.add((f91) arrayList.get(i2));
                        if (((f91) arrayList.get(i2)).d == 0) {
                            g91Var.r += ((f91) arrayList.get(i2)).c;
                            i = i2;
                        } else {
                            i = i2;
                            g91Var.s += ((f91) arrayList.get(i)).c;
                        }
                        i2 = i + 1;
                    }
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        hashSet.add((f91) arrayList2.get(i3));
                        g91Var.t += ((f91) arrayList2.get(i3)).c;
                    }
                    for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                        hashSet.add((f91) arrayList3.get(i4));
                        g91Var.u += ((f91) arrayList3.get(i4)).c;
                    }
                    for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                        hashSet.add((f91) arrayList4.get(i5));
                        g91Var.v += ((f91) arrayList4.get(i5)).c;
                    }
                    g91Var.m = true;
                    g91Var.n = true;
                    g91Var.o = true;
                    g91Var.p = true;
                    g91Var.q = true;
                    Collections.sort(arrayList, new wa((byte) 14));
                    Collections.sort(arrayList2, new wa((byte) 14));
                    Collections.sort(arrayList3, new wa((byte) 14));
                    Collections.sort(arrayList4, new wa((byte) 14));
                    Collections.sort(g91Var.h, new wa((byte) 14));
                    nk3 nk3Var = new nk3(c91Var, w81Var, g91Var, new yk2(c91Var, w81Var, false, (byte) 12));
                    c91Var.d0 = nk3Var;
                    c91Var.showDialog(nk3Var);
                    return;
                }
                return;
            }
            g91 g91Var2 = c91Var.h0;
            HashSet hashSet2 = g91Var2.j;
            HashSet hashSet3 = g91Var2.l;
            long j = w81Var.a;
            SparseArray sparseArray2 = w81Var.d;
            if (!hashSet3.contains(Long.valueOf(j))) {
                for (int i6 = 0; i6 < sparseArray2.size(); i6++) {
                    ArrayList arrayList5 = ((x81) sparseArray2.valueAt(i6)).b;
                    int size2 = arrayList5.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj5 = arrayList5.get(i7);
                        i7++;
                        f91 f91Var2 = (f91) obj5;
                        if (hashSet2.add(f91Var2)) {
                            g91Var2.k += f91Var2.c;
                        }
                    }
                }
            } else {
                for (int i8 = 0; i8 < sparseArray2.size(); i8++) {
                    ArrayList arrayList6 = ((x81) sparseArray2.valueAt(i8)).b;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj6 = arrayList6.get(i9);
                        i9++;
                        f91 f91Var3 = (f91) obj6;
                        if (hashSet2.remove(f91Var3)) {
                            g91Var2.k -= f91Var3.c;
                        }
                    }
                }
            }
            g91Var2.c();
            c91Var.Q.e();
            c91Var.F0();
        } else if (f91Var != null) {
            c91Var.h0.i(f91Var);
            c91Var.Q.e();
            c91Var.F0();
        }
    }

    @Override
    public final void f(de7 de7Var, boolean z) {
        boolean z2;
        int i;
        bq bqVar;
        cq cqVar = (cq) this.a;
        de7 k = de7Var.k();
        int i2 = 0;
        if (k != de7Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            de7Var = k;
        }
        bq[] bqVarArr = cqVar.Y;
        if (bqVarArr != null) {
            i = bqVarArr.length;
        } else {
            i = 0;
        }
        while (true) {
            if (i2 < i) {
                bqVar = bqVarArr[i2];
                if (bqVar != null && bqVar.h == de7Var) {
                    break;
                }
                i2++;
            } else {
                bqVar = null;
                break;
            }
        }
        if (bqVar != null) {
            if (z2) {
                cqVar.f(bqVar.a, bqVar, k);
                cqVar.h(bqVar, true);
                return;
            }
            cqVar.h(bqVar, z);
        }
    }

    @Override
    public final int g0() {
        ay ayVar = (ay) this.a;
        return ayVar.c - ayVar.b;
    }

    @Override
    public final CharSequence getContentDescription() {
        ay ayVar = (ay) this.a;
        byte b2 = ayVar.b;
        return String.valueOf(Math.round((ayVar.a.getProgress() * (ayVar.c - b2)) + b2));
    }

    @Override
    public final void h(ug7 ug7Var) {
        ns2 ns2Var = (ns2) this.a;
        ns2Var.s1.presentFragment(dea.M(ns2Var.a, ug7Var));
        ns2Var.dismiss();
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final void invalidate() {
        ((bf2) ((se2) this.a).b).invalidate();
    }

    @Override
    public final int j() {
        id0 id0Var = (id0) this.a;
        nn0 nn0Var = id0Var.e0;
        return j6c.p1(id0Var.f0, nn0Var.a(nn0Var.e));
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l() {
        c91 c91Var = (c91) this.a;
        g91 g91Var = c91Var.h0;
        if (g91Var != null && g91Var.j.size() > 0) {
            c91Var.h0.d();
            o81 o81Var = c91Var.Q;
            if (o81Var != null) {
                o81Var.f(false);
                c91Var.Q.e();
            }
        }
    }

    @Override
    public final void m(boolean z) {
        ck1 ck1Var = (ck1) this.a;
        if (ck1.w0(ck1Var) instanceof bk1) {
            ck1 ck1Var2 = ((bk1) ck1.x0(ck1Var)).a;
            ck1Var2.N = !ck1Var2.N;
            ck1Var2.s1();
            ck1Var2.o1(false);
        }
        ck1Var.j1(a(), false);
        ck1Var.o1(false);
    }

    @Override
    public final void n(boolean z, float f) {
        byte b2;
        ay ayVar = (ay) this.a;
        int round = Math.round(((ayVar.c - b2) * f) + ayVar.b);
        if (round != hwa.V0) {
            hwa.V0 = round;
            SharedPreferences.Editor edit = ep7.e1().edit();
            edit.putInt("iv_font_size", hwa.V0);
            edit.commit();
            ayVar.f.y0[0].getAdapter().H.clear();
            o oVar = ayVar.f;
            for (int i = 0; i < 2; i++) {
                oVar.y0[i].c.f();
                dy dyVar = oVar.y0[i].c;
                ArrayList arrayList = dyVar.d;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i2);
                    if (pageBlock != null) {
                        pageBlock.cachedWidth = 0;
                        pageBlock.cachedHeight = 0;
                    }
                }
                Utilities.e.a(dyVar.P);
                Utilities.e.c(dyVar.P, 100L);
            }
            ayVar.invalidate();
        }
    }

    @Override
    public final float n1() {
        return 0.0f;
    }

    @Override
    public final int o1() {
        return 0;
    }

    @Override
    public final void p(boolean z) {
        fo0 fo0Var = ((xu0) this.a).s;
        if (fo0Var != null) {
            fo0Var.a(z, true);
        }
    }

    public final void q(fl2 fl2Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.a;
        long[] jArr = fl2Var.e;
        if (jArr.length > 0 && !linkedHashMap.containsKey(Long.valueOf(jArr[0]))) {
            linkedHashMap.put(Long.valueOf(fl2Var.e[0]), fl2Var);
        }
    }

    public final SparseIntArray t(long j) {
        return (SparseIntArray) ((cu6) this.a).f(j);
    }

    @Override
    public final Task then(Object obj) {
        nsa nsaVar = (nsa) obj;
        t23 t23Var = ((r23) this.a).e;
        if (nsaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
            return Tasks.forResult(null);
        }
        o23 o23Var = t23.r;
        return Tasks.whenAll(t23Var.h(), t23Var.m.h((d43) t23Var.e.b, null));
    }

    public final StringBuilder v() {
        x1 x1Var = (x1) this.a;
        if (x1Var instanceof gd8) {
            StringBuilder sb = ((gd8) x1Var).b.b;
            if (sb.length() != 0) {
                return sb;
            }
            return null;
        }
        return null;
    }

    @Override
    public final boolean x(de7 de7Var, MenuItem menuItem) {
        h9 h9Var = ((ActionMenuView) this.a).T;
        if (h9Var != null) {
            Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((pf9) h9Var).b).d0.c).iterator();
            while (it.hasNext()) {
                if (((wx4) it.next()).a.p()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final Set z() {
        Set unmodifiableSet;
        synchronized (((HashSet) this.a)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) this.a);
        }
        return unmodifiableSet;
    }

    @Override
    public final int z0() {
        return 0;
    }

    @Override
    public final void c() {
    }

    @Override
    public final void dismiss() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void X(String str) {
    }

    public ha5(Object obj, Object obj2) {
        this.a = obj;
    }

    @Override
    public final void Q(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override
    public final void g(ug7 ug7Var, View view, int i) {
    }

    @Override
    public final void s(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    public ha5(Object obj) {
        this.a = obj;
    }
}
