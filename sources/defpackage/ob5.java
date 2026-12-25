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
public final class ob5 implements ze7, uf7, cga, zn0, p2b, na1, kxb, q9c, ol1, ue7, gzc, up4, SuccessContinuation, gv4, n68 {
    public static volatile ob5 b;
    public static volatile ob5 d;
    public Object a;
    public static final Object c = new Object();
    public static final rud e = new rud((byte) 3);

    public ob5(byte b2) {
        switch (b2) {
            case 1:
                this.a = new ConcurrentHashMap();
                return;
            case 2:
                o1f o1fVar = o1f.c;
                mkd mkdVar = new mkd(new qze[]{xr5.e, e}, (byte) 10);
                Charset charset = oue.a;
                this.a = mkdVar;
                return;
            case 19:
                this.a = new LinkedHashMap();
                return;
            case 28:
                this.a = new jv6();
                return;
            case 29:
                this.a = new HashMap();
                return;
            default:
                this.a = new HashSet();
                return;
        }
    }

    public static ob5 y() {
        if (d == null) {
            synchronized (c) {
                if (d == null) {
                    d = new ob5((byte) 1);
                }
            }
        }
        ob5 ob5Var = d;
        rjf.h(ob5Var);
        return ob5Var;
    }

    @Override
    public final void A() {
        ba1 ba1Var = (ba1) this.a;
        fa1 fa1Var = ba1Var.h0;
        if (fa1Var != null && fa1Var.j.size() > 0) {
            ba1Var.h0.d();
            m91 m91Var = ba1Var.Q;
            if (m91Var != null) {
                m91Var.f(false);
                ba1Var.Q.e();
            }
        }
    }

    @Override
    public final int A1() {
        ie0 ie0Var = (ie0) this.a;
        mo0 mo0Var = ie0Var.e0;
        return d7c.q1(ie0Var.f0, mo0Var.a(mo0Var.b));
    }

    public final Set B() {
        Set unmodifiableSet;
        synchronized (((HashSet) this.a)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) this.a);
        }
        return unmodifiableSet;
    }

    public final gm2 C() {
        boolean z;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (gm2 gm2Var : ((LinkedHashMap) this.a).values()) {
            arrayList.add(gm2Var.b);
            arrayList2.add(gm2Var.c);
            arrayList3.add(gm2Var.d);
            arrayList4.add(gm2Var.e);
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
        tjf.d(j, "the total number of elements (%s) in the arrays must fit in an int", z);
        int[] iArr3 = new int[i];
        int i2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, i2, iArr4.length);
            i2 += iArr4.length;
        }
        return new gm2(iArr3, bgf.a((long[][]) arrayList2.toArray(new long[arrayList2.size()])), bgf.a((long[][]) arrayList3.toArray(new long[arrayList3.size()])), bgf.a((long[][]) arrayList4.toArray(new long[arrayList4.size()])));
    }

    @Override
    public final void D(boolean z) {
        ((x9d) this.a).setLanguagePillHidden(z);
    }

    @Override
    public final Paint.FontMetricsInt E() {
        return ((y42) this.a).Q1.getEditText().getPaint().getFontMetricsInt();
    }

    @Override
    public final int E0() {
        ie0 ie0Var = (ie0) this.a;
        mo0 mo0Var = ie0Var.e0;
        return mr2.f(ie0Var.f0, 352321535, mo0Var.a(mo0Var.d));
    }

    public final void F(Context context, ServiceConnection serviceConnection) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        if (!(serviceConnection instanceof mwf) && concurrentHashMap.containsKey(serviceConnection)) {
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

    public final boolean G(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((cqd.a(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (!(serviceConnection instanceof mwf)) {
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
        rectF.set(((x9d) this.a).W);
    }

    @Override
    public final float I0() {
        return -1.0f;
    }

    @Override
    public final float J0() {
        return -1.0f;
    }

    @Override
    public final float N() {
        return y50.d(9.66f, zi0.h(vv0.g0((vv0) this.a).b), 0);
    }

    @Override
    public final View O() {
        return (x9d) this.a;
    }

    @Override
    public final boolean P(bf7 bf7Var) {
        Window.Callback callback;
        cr crVar = (cr) this.a;
        if (bf7Var == bf7Var.k() && crVar.S && (callback = crVar.f.getCallback()) != null && !crVar.d0) {
            callback.onMenuOpened(108, bf7Var);
            return true;
        }
        return true;
    }

    @Override
    public final void P1(bf7 bf7Var) {
        dv8 dv8Var = ((ActionMenuView) this.a).O;
        if (dv8Var != null) {
            dv8Var.P1(bf7Var);
        }
    }

    @Override
    public final int R() {
        return vv0.h0((vv0) this.a).d;
    }

    @Override
    public final void W(int i, int i2, CharSequence charSequence, boolean z) {
        y42 y42Var = (y42) this.a;
        if (y42Var.i0() == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(y42Var.i0().getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                s24.l(spannableStringBuilder, y42Var.i0().getEditText().getPaint().getFontMetricsInt(), false);
            }
            y42Var.i0().setText(spannableStringBuilder);
            y42Var.i0().setSelection(i + charSequence.length());
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
    }

    @Override
    public final boolean a() {
        yk1 yk1Var = (yk1) this.a;
        if (yk1.v0(yk1Var) != null) {
            return yk1.w0(yk1Var).a();
        }
        return d7c.I.o();
    }

    @Override
    public final boolean b(mp4 mp4Var) {
        return false;
    }

    @Override
    public final void clear() {
        ((ba1) this.a).p0();
    }

    @Override
    public final int d(long j) {
        if (j < 0) {
            return 0;
        }
        return -1;
    }

    @Override
    public final Object e(hv4 hv4Var, v13 v13Var) {
        Object e2 = ((yi4) this.a).e(new cd3(hv4Var, (byte) 0), v13Var);
        if (e2 == r23.a) {
            return e2;
        }
        return etc.a;
    }

    @Override
    public final int e0() {
        bz bzVar = (bz) this.a;
        return bzVar.c - bzVar.b;
    }

    @Override
    public final void f(bf7 bf7Var, boolean z) {
        boolean z2;
        int i;
        br brVar;
        cr crVar = (cr) this.a;
        bf7 k = bf7Var.k();
        int i2 = 0;
        if (k != bf7Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            bf7Var = k;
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
                if (brVar != null && brVar.h == bf7Var) {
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
    public final CharSequence getContentDescription() {
        bz bzVar = (bz) this.a;
        byte b2 = bzVar.b;
        return String.valueOf(Math.round((bzVar.a.getProgress() * (bzVar.c - b2)) + b2));
    }

    @Override
    public final void h(u91 u91Var, ea1 ea1Var, boolean z) {
        HashSet hashSet;
        int i;
        ba1 ba1Var = (ba1) this.a;
        if (u91Var != null) {
            if (ba1Var.h0.j.size() <= 0 && !z) {
                if (ba1Var.K > 0 && ba1Var.getParentActivity() != null) {
                    u91Var.getClass();
                    fa1 fa1Var = new fa1(true);
                    SparseArray sparseArray = u91Var.d;
                    Object obj = sparseArray.get(0);
                    ArrayList arrayList = fa1Var.d;
                    if (obj != null) {
                        arrayList.addAll(((v91) sparseArray.get(0)).b);
                    }
                    if (sparseArray.get(1) != null) {
                        arrayList.addAll(((v91) sparseArray.get(1)).b);
                    }
                    Object obj2 = sparseArray.get(2);
                    ArrayList arrayList2 = fa1Var.e;
                    if (obj2 != null) {
                        arrayList2.addAll(((v91) sparseArray.get(2)).b);
                    }
                    Object obj3 = sparseArray.get(3);
                    ArrayList arrayList3 = fa1Var.f;
                    if (obj3 != null) {
                        arrayList3.addAll(((v91) sparseArray.get(3)).b);
                    }
                    Object obj4 = sparseArray.get(4);
                    ArrayList arrayList4 = fa1Var.g;
                    if (obj4 != null) {
                        arrayList4.addAll(((v91) sparseArray.get(4)).b);
                    }
                    int i2 = 0;
                    while (true) {
                        int size = arrayList.size();
                        hashSet = fa1Var.j;
                        if (i2 >= size) {
                            break;
                        }
                        hashSet.add((ea1) arrayList.get(i2));
                        if (((ea1) arrayList.get(i2)).d == 0) {
                            fa1Var.r += ((ea1) arrayList.get(i2)).c;
                            i = i2;
                        } else {
                            i = i2;
                            fa1Var.s += ((ea1) arrayList.get(i)).c;
                        }
                        i2 = i + 1;
                    }
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        hashSet.add((ea1) arrayList2.get(i3));
                        fa1Var.t += ((ea1) arrayList2.get(i3)).c;
                    }
                    for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                        hashSet.add((ea1) arrayList3.get(i4));
                        fa1Var.u += ((ea1) arrayList3.get(i4)).c;
                    }
                    for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                        hashSet.add((ea1) arrayList4.get(i5));
                        fa1Var.v += ((ea1) arrayList4.get(i5)).c;
                    }
                    fa1Var.m = true;
                    fa1Var.n = true;
                    fa1Var.o = true;
                    fa1Var.p = true;
                    fa1Var.q = true;
                    Collections.sort(arrayList, new wa((byte) 14));
                    Collections.sort(arrayList2, new wa((byte) 14));
                    Collections.sort(arrayList3, new wa((byte) 14));
                    Collections.sort(arrayList4, new wa((byte) 14));
                    Collections.sort(fa1Var.h, new wa((byte) 14));
                    pl3 pl3Var = new pl3(ba1Var, u91Var, fa1Var, new la7(ba1Var, u91Var, false, (byte) 11));
                    ba1Var.d0 = pl3Var;
                    ba1Var.showDialog(pl3Var);
                    return;
                }
                return;
            }
            fa1 fa1Var2 = ba1Var.h0;
            HashSet hashSet2 = fa1Var2.j;
            HashSet hashSet3 = fa1Var2.l;
            long j = u91Var.a;
            SparseArray sparseArray2 = u91Var.d;
            if (!hashSet3.contains(Long.valueOf(j))) {
                for (int i6 = 0; i6 < sparseArray2.size(); i6++) {
                    ArrayList arrayList5 = ((v91) sparseArray2.valueAt(i6)).b;
                    int size2 = arrayList5.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj5 = arrayList5.get(i7);
                        i7++;
                        ea1 ea1Var2 = (ea1) obj5;
                        if (hashSet2.add(ea1Var2)) {
                            fa1Var2.k += ea1Var2.c;
                        }
                    }
                }
            } else {
                for (int i8 = 0; i8 < sparseArray2.size(); i8++) {
                    ArrayList arrayList6 = ((v91) sparseArray2.valueAt(i8)).b;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj6 = arrayList6.get(i9);
                        i9++;
                        ea1 ea1Var3 = (ea1) obj6;
                        if (hashSet2.remove(ea1Var3)) {
                            fa1Var2.k -= ea1Var3.c;
                        }
                    }
                }
            }
            fa1Var2.c();
            ba1Var.Q.e();
            ba1Var.F0();
        } else if (ea1Var != null) {
            ba1Var.h0.i(ea1Var);
            ba1Var.Q.e();
            ba1Var.F0();
        }
    }

    @Override
    public final int i() {
        ie0 ie0Var = (ie0) this.a;
        mo0 mo0Var = ie0Var.e0;
        return d7c.q1(ie0Var.f0, mo0Var.a(mo0Var.e));
    }

    @Override
    public final void invalidate() {
        ((dg2) ((uf2) this.a).b).invalidate();
    }

    @Override
    public final long j(int i) {
        boolean z;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        tjf.f(z);
        return 0L;
    }

    @Override
    public final int j0() {
        ie0 ie0Var = (ie0) this.a;
        mo0 mo0Var = ie0Var.e0;
        return mr2.f(ie0Var.f0, 553648127, mo0Var.a(mo0Var.c));
    }

    @Override
    public final void j1(Object obj) {
        kg6 kg6Var = (kg6) obj;
        fm3 fm3Var = (fm3) this.a;
        if (kg6Var != null && fm3Var.v0) {
            hr4.e(fm3Var, " did not return a View from onCreateView() or this was called before onCreateView().", "Fragment ");
        }
    }

    @Override
    public final void k(qh7 qh7Var) {
        ot2 ot2Var = (ot2) this.a;
        ot2Var.s1.presentFragment(sea.M(ot2Var.a, qh7Var));
        ot2Var.dismiss();
    }

    @Override
    public final float k1() {
        return 0.0f;
    }

    @Override
    public final int l1() {
        return 0;
    }

    @Override
    public final boolean m(bf7 bf7Var, MenuItem menuItem) {
        h9 h9Var = ((ActionMenuView) this.a).T;
        if (h9Var != null) {
            Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((ap8) h9Var).b).d0.c).iterator();
            while (it.hasNext()) {
                if (((yy4) it.next()).a.p()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override
    public final void n(boolean z, float f) {
        byte b2;
        bz bzVar = (bz) this.a;
        int round = Math.round(((bzVar.c - b2) * f) + bzVar.b);
        if (round != xwa.V0) {
            xwa.V0 = round;
            SharedPreferences.Editor edit = cq7.g1().edit();
            edit.putInt("iv_font_size", xwa.V0);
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
        ep0 ep0Var = ((vv0) this.a).s;
        if (ep0Var != null) {
            ep0Var.a(z, true);
        }
    }

    @Override
    public final Task then(Object obj) {
        eta etaVar = (eta) obj;
        t33 t33Var = ((r33) this.a).e;
        if (etaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
            return Tasks.forResult(null);
        }
        o33 o33Var = t33.r;
        return Tasks.whenAll(t33Var.h(), t33Var.m.h((e53) t33Var.e.b, null));
    }

    @Override
    public final void u(boolean z) {
        yk1 yk1Var = (yk1) this.a;
        if (yk1.x0(yk1Var) instanceof xk1) {
            yk1 yk1Var2 = ((xk1) yk1.y0(yk1Var)).a;
            yk1Var2.N = !yk1Var2.N;
            yk1Var2.s1();
            yk1Var2.o1(false);
        }
        yk1Var.j1(a(), false);
        yk1Var.o1(false);
    }

    public final void v(gm2 gm2Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.a;
        long[] jArr = gm2Var.e;
        if (jArr.length > 0 && !linkedHashMap.containsKey(Long.valueOf(jArr[0]))) {
            linkedHashMap.put(Long.valueOf(gm2Var.e[0]), gm2Var);
        }
    }

    public final SparseIntArray x(long j) {
        return (SparseIntArray) ((jv6) this.a).f(j);
    }

    @Override
    public final int x0() {
        return 0;
    }

    public final StringBuilder z() {
        x1 x1Var = (x1) this.a;
        if (x1Var instanceof vd8) {
            StringBuilder sb = ((vd8) x1Var).b.b;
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
    public final void g(qh7 qh7Var, View view, int i) {
    }

    @Override
    public final void t(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    public ob5(Object obj) {
        this.a = obj;
    }
}
