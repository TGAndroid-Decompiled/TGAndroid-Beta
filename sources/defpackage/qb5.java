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
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class qb5 implements of7, jg7, cha, ao0, p3b, pa1, pyb, zac, ql1, jf7, s0d, wp4, SuccessContinuation, iv4, b78 {
    public static volatile qb5 b;
    public static volatile qb5 d;
    public Object a;
    public static final Object c = new Object();
    public static final awd e = new awd((byte) 3);

    public qb5(byte b2) {
        switch (b2) {
            case 1:
                this.a = new ConcurrentHashMap();
                return;
            case 2:
                x2f x2fVar = x2f.c;
                vld vldVar = new vld(new z0f[]{bs5.e, e}, (byte) 10);
                Charset charset = xve.a;
                this.a = vldVar;
                return;
            case 19:
                this.a = new LinkedHashMap();
                return;
            case 28:
                this.a = new mv6();
                return;
            case 29:
                this.a = new HashMap();
                return;
            default:
                this.a = new HashSet();
                return;
        }
    }

    public static qb5 y() {
        if (d == null) {
            synchronized (c) {
                if (d == null) {
                    d = new qb5((byte) 1);
                }
            }
        }
        qb5 qb5Var = d;
        zkf.h(qb5Var);
        return qb5Var;
    }

    @Override
    public final void A() {
        da1 da1Var = (da1) this.a;
        ha1 ha1Var = da1Var.h0;
        if (ha1Var != null && ha1Var.j.size() > 0) {
            da1Var.h0.d();
            o91 o91Var = da1Var.Q;
            if (o91Var != null) {
                o91Var.f(false);
                da1Var.Q.e();
            }
        }
    }

    public final Set B() {
        Set unmodifiableSet;
        synchronized (((HashSet) this.a)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) this.a);
        }
        return unmodifiableSet;
    }

    @Override
    public final int B1() {
        ie0 ie0Var = (ie0) this.a;
        no0 no0Var = ie0Var.e0;
        return l8c.q1(ie0Var.f0, no0Var.a(no0Var.b));
    }

    public final im2 C() {
        boolean z;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (im2 im2Var : ((LinkedHashMap) this.a).values()) {
            arrayList.add(im2Var.b);
            arrayList2.add(im2Var.c);
            arrayList3.add(im2Var.d);
            arrayList4.add(im2Var.e);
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
        alf.d(j, "the total number of elements (%s) in the arrays must fit in an int", z);
        int[] iArr3 = new int[i];
        int i2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, i2, iArr4.length);
            i2 += iArr4.length;
        }
        return new im2(iArr3, ghf.a((long[][]) arrayList2.toArray(new long[arrayList2.size()])), ghf.a((long[][]) arrayList3.toArray(new long[arrayList3.size()])), ghf.a((long[][]) arrayList4.toArray(new long[arrayList4.size()])));
    }

    @Override
    public final void D(boolean z) {
        ((hbd) this.a).setLanguagePillHidden(z);
    }

    @Override
    public final Paint.FontMetricsInt E() {
        return ((a52) this.a).Q1.getEditText().getPaint().getFontMetricsInt();
    }

    public final void F(Context context, ServiceConnection serviceConnection) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        if (!(serviceConnection instanceof vxf) && concurrentHashMap.containsKey(serviceConnection)) {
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
    public final int F0() {
        ie0 ie0Var = (ie0) this.a;
        no0 no0Var = ie0Var.e0;
        return or2.f(ie0Var.f0, 352321535, no0Var.a(no0Var.d));
    }

    public final boolean G(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((lrd.a(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (!(serviceConnection instanceof vxf)) {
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
    public final void H(RectF rectF) {
        rectF.set(((hbd) this.a).W);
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
    public final float N() {
        return y50.d(9.66f, zi0.h(wv0.g0((wv0) this.a).b), 0);
    }

    @Override
    public final View O() {
        return (hbd) this.a;
    }

    @Override
    public final boolean P(qf7 qf7Var) {
        Window.Callback callback;
        cr crVar = (cr) this.a;
        if (qf7Var == qf7Var.k() && crVar.S && (callback = crVar.f.getCallback()) != null && !crVar.d0) {
            callback.onMenuOpened(108, qf7Var);
            return true;
        }
        return true;
    }

    @Override
    public final void P1(qf7 qf7Var) {
        dw8 dw8Var = ((ActionMenuView) this.a).O;
        if (dw8Var != null) {
            dw8Var.P1(qf7Var);
        }
    }

    @Override
    public final int R() {
        return wv0.h0((wv0) this.a).d;
    }

    @Override
    public final void W(int i, int i2, CharSequence charSequence, boolean z) {
        a52 a52Var = (a52) this.a;
        if (a52Var.i0() == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a52Var.i0().getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                u24.l(spannableStringBuilder, a52Var.i0().getEditText().getPaint().getFontMetricsInt(), false);
            }
            a52Var.i0().setText(spannableStringBuilder);
            a52Var.i0().setSelection(i + charSequence.length());
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
    }

    @Override
    public final boolean a() {
        al1 al1Var = (al1) this.a;
        if (al1.u0(al1Var) != null) {
            return al1.w0(al1Var).a();
        }
        return l8c.I.o();
    }

    @Override
    public final boolean b(op4 op4Var) {
        return false;
    }

    @Override
    public final void clear() {
        ((da1) this.a).p0();
    }

    @Override
    public final int d(long j) {
        if (j < 0) {
            return 0;
        }
        return -1;
    }

    @Override
    public final Object e(jv4 jv4Var, x13 x13Var) {
        Object e2 = ((aj4) this.a).e(new ed3(jv4Var, (byte) 0), x13Var);
        if (e2 == t23.a) {
            return e2;
        }
        return nuc.a;
    }

    @Override
    public final void f(qf7 qf7Var, boolean z) {
        boolean z2;
        int i;
        br brVar;
        cr crVar = (cr) this.a;
        qf7 k = qf7Var.k();
        int i2 = 0;
        if (k != qf7Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            qf7Var = k;
        }
        br[] brVarArr = crVar.Y;
        if (brVarArr != null) {
            i = brVarArr.length;
        } else {
            i = 0;
        }
        while (true) {
            if (i2 < i) {
                brVar = brVarArr[i2];
                if (brVar != null && brVar.h == qf7Var) {
                    break;
                }
                i2++;
            } else {
                brVar = null;
                break;
            }
        }
        if (brVar != null) {
            if (z2) {
                crVar.f(brVar.a, brVar, k);
                crVar.h(brVar, true);
                return;
            }
            crVar.h(brVar, z);
        }
    }

    @Override
    public final int f0() {
        bz bzVar = (bz) this.a;
        return bzVar.c - bzVar.b;
    }

    @Override
    public final CharSequence getContentDescription() {
        bz bzVar = (bz) this.a;
        byte b2 = bzVar.b;
        return String.valueOf(Math.round((bzVar.a.getProgress() * (bzVar.c - b2)) + b2));
    }

    @Override
    public final void h(w91 w91Var, ga1 ga1Var, boolean z) {
        HashSet hashSet;
        int i;
        da1 da1Var = (da1) this.a;
        if (w91Var != null) {
            if (da1Var.h0.j.size() <= 0 && !z) {
                if (da1Var.K > 0 && da1Var.getParentActivity() != null) {
                    w91Var.getClass();
                    ha1 ha1Var = new ha1(true);
                    SparseArray sparseArray = w91Var.d;
                    Object obj = sparseArray.get(0);
                    ArrayList arrayList = ha1Var.d;
                    if (obj != null) {
                        arrayList.addAll(((x91) sparseArray.get(0)).b);
                    }
                    if (sparseArray.get(1) != null) {
                        arrayList.addAll(((x91) sparseArray.get(1)).b);
                    }
                    Object obj2 = sparseArray.get(2);
                    ArrayList arrayList2 = ha1Var.e;
                    if (obj2 != null) {
                        arrayList2.addAll(((x91) sparseArray.get(2)).b);
                    }
                    Object obj3 = sparseArray.get(3);
                    ArrayList arrayList3 = ha1Var.f;
                    if (obj3 != null) {
                        arrayList3.addAll(((x91) sparseArray.get(3)).b);
                    }
                    Object obj4 = sparseArray.get(4);
                    ArrayList arrayList4 = ha1Var.g;
                    if (obj4 != null) {
                        arrayList4.addAll(((x91) sparseArray.get(4)).b);
                    }
                    int i2 = 0;
                    while (true) {
                        int size = arrayList.size();
                        hashSet = ha1Var.j;
                        if (i2 >= size) {
                            break;
                        }
                        hashSet.add((ga1) arrayList.get(i2));
                        if (((ga1) arrayList.get(i2)).d == 0) {
                            ha1Var.r += ((ga1) arrayList.get(i2)).c;
                            i = i2;
                        } else {
                            i = i2;
                            ha1Var.s += ((ga1) arrayList.get(i)).c;
                        }
                        i2 = i + 1;
                    }
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        hashSet.add((ga1) arrayList2.get(i3));
                        ha1Var.t += ((ga1) arrayList2.get(i3)).c;
                    }
                    for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                        hashSet.add((ga1) arrayList3.get(i4));
                        ha1Var.u += ((ga1) arrayList3.get(i4)).c;
                    }
                    for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                        hashSet.add((ga1) arrayList4.get(i5));
                        ha1Var.v += ((ga1) arrayList4.get(i5)).c;
                    }
                    ha1Var.m = true;
                    ha1Var.n = true;
                    ha1Var.o = true;
                    ha1Var.p = true;
                    ha1Var.q = true;
                    Collections.sort(arrayList, new wa((byte) 14));
                    Collections.sort(arrayList2, new wa((byte) 14));
                    Collections.sort(arrayList3, new wa((byte) 14));
                    Collections.sort(arrayList4, new wa((byte) 14));
                    Collections.sort(ha1Var.h, new wa((byte) 14));
                    rl3 rl3Var = new rl3(da1Var, w91Var, ha1Var, new ab7(da1Var, w91Var, false, (byte) 11));
                    da1Var.d0 = rl3Var;
                    da1Var.showDialog(rl3Var);
                    return;
                }
                return;
            }
            ha1 ha1Var2 = da1Var.h0;
            HashSet hashSet2 = ha1Var2.j;
            HashSet hashSet3 = ha1Var2.l;
            long j = w91Var.a;
            SparseArray sparseArray2 = w91Var.d;
            if (!hashSet3.contains(Long.valueOf(j))) {
                for (int i6 = 0; i6 < sparseArray2.size(); i6++) {
                    ArrayList arrayList5 = ((x91) sparseArray2.valueAt(i6)).b;
                    int size2 = arrayList5.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj5 = arrayList5.get(i7);
                        i7++;
                        ga1 ga1Var2 = (ga1) obj5;
                        if (hashSet2.add(ga1Var2)) {
                            ha1Var2.k += ga1Var2.c;
                        }
                    }
                }
            } else {
                for (int i8 = 0; i8 < sparseArray2.size(); i8++) {
                    ArrayList arrayList6 = ((x91) sparseArray2.valueAt(i8)).b;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj6 = arrayList6.get(i9);
                        i9++;
                        ga1 ga1Var3 = (ga1) obj6;
                        if (hashSet2.remove(ga1Var3)) {
                            ha1Var2.k -= ga1Var3.c;
                        }
                    }
                }
            }
            ha1Var2.c();
            da1Var.Q.e();
            da1Var.F0();
        } else if (ga1Var != null) {
            da1Var.h0.i(ga1Var);
            da1Var.Q.e();
            da1Var.F0();
        }
    }

    @Override
    public final int i() {
        ie0 ie0Var = (ie0) this.a;
        no0 no0Var = ie0Var.e0;
        return l8c.q1(ie0Var.f0, no0Var.a(no0Var.e));
    }

    @Override
    public final void invalidate() {
        ((eg2) ((vf2) this.a).b).invalidate();
    }

    @Override
    public final long j(int i) {
        boolean z;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        alf.f(z);
        return 0L;
    }

    @Override
    public final void k(fi7 fi7Var) {
        qt2 qt2Var = (qt2) this.a;
        qt2Var.s1.presentFragment(sfa.M(qt2Var.a, fi7Var));
        qt2Var.dismiss();
    }

    @Override
    public final int k0() {
        ie0 ie0Var = (ie0) this.a;
        no0 no0Var = ie0Var.e0;
        return or2.f(ie0Var.f0, 553648127, no0Var.a(no0Var.c));
    }

    @Override
    public final void k1(Object obj) {
        ng6 ng6Var = (ng6) obj;
        hm3 hm3Var = (hm3) this.a;
        if (ng6Var != null && hm3Var.v0) {
            jr4.f(hm3Var, " did not return a View from onCreateView() or this was called before onCreateView().", "Fragment ");
        }
    }

    @Override
    public final float l1() {
        return 0.0f;
    }

    @Override
    public final boolean m(qf7 qf7Var, MenuItem menuItem) {
        h9 h9Var = ((ActionMenuView) this.a).T;
        if (h9Var != null) {
            Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((zp8) h9Var).b).d0.c).iterator();
            while (it.hasNext()) {
                if (((az4) it.next()).a.p()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override
    public final int m1() {
        return 0;
    }

    @Override
    public final void n(boolean z, float f) {
        byte b2;
        bz bzVar = (bz) this.a;
        int round = Math.round(((bzVar.c - b2) * f) + bzVar.b);
        if (round != yxa.V0) {
            yxa.V0 = round;
            SharedPreferences.Editor edit = pq7.f1().edit();
            edit.putInt("iv_font_size", yxa.V0);
            edit.commit();
            bzVar.f.y0[0].getAdapter().H.clear();
            o oVar = bzVar.f;
            for (int i = 0; i < 2; i++) {
                oVar.y0[i].c.f();
                dz dzVar = oVar.y0[i].c;
                ArrayList arrayList = dzVar.d;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i2);
                    if (pageBlock != null) {
                        pageBlock.cachedWidth = 0;
                        pageBlock.cachedHeight = 0;
                    }
                }
                Utilities.e.a(dzVar.P);
                Utilities.e.c(dzVar.P, 100L);
            }
            bzVar.invalidate();
        }
    }

    @Override
    public final boolean o() {
        return false;
    }

    @Override
    public final List p(long j) {
        if (j >= 0) {
            return (List) this.a;
        }
        return Collections.EMPTY_LIST;
    }

    @Override
    public final int q() {
        return 1;
    }

    @Override
    public final boolean r() {
        return false;
    }

    @Override
    public final void s(boolean z) {
        fp0 fp0Var = ((wv0) this.a).s;
        if (fp0Var != null) {
            fp0Var.a(z, true);
        }
    }

    @Override
    public final Task then(Object obj) {
        eua euaVar = (eua) obj;
        v33 v33Var = ((t33) this.a).e;
        if (euaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
            return Tasks.forResult(null);
        }
        q33 q33Var = v33.r;
        return Tasks.whenAll(v33Var.h(), v33Var.m.h((g53) v33Var.e.b, null));
    }

    @Override
    public final void u(boolean z) {
        al1 al1Var = (al1) this.a;
        if (al1.x0(al1Var) instanceof zk1) {
            al1 al1Var2 = ((zk1) al1.y0(al1Var)).a;
            al1Var2.N = !al1Var2.N;
            al1Var2.s1();
            al1Var2.o1(false);
        }
        al1Var.j1(a(), false);
        al1Var.o1(false);
    }

    public final void v(im2 im2Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.a;
        long[] jArr = im2Var.e;
        if (jArr.length > 0 && !linkedHashMap.containsKey(Long.valueOf(jArr[0]))) {
            linkedHashMap.put(Long.valueOf(im2Var.e[0]), im2Var);
        }
    }

    public final SparseIntArray x(long j) {
        return (SparseIntArray) ((mv6) this.a).f(j);
    }

    @Override
    public final int y0() {
        return 0;
    }

    public final StringBuilder z() {
        x1 x1Var = (x1) this.a;
        if (x1Var instanceof ve8) {
            StringBuilder sb = ((ve8) x1Var).b.b;
            if (sb.length() != 0) {
                return sb;
            }
            return null;
        }
        return null;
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

    @Override
    public final void J(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override
    public final void g(fi7 fi7Var, View view, int i) {
    }

    @Override
    public final void t(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    public qb5(Object obj) {
        this.a = obj;
    }
}
