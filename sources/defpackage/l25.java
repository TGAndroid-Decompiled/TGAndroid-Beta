package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.util.SparseArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import j$.util.DesugarCollections;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.o;
public final class l25 implements h57, c67, o3a, ba6, upa, x71, ljb, mvb, zi1, c57, y94, l0a, g53, wd6, vz9, f2a, ek2 {
    public static volatile l25 b;
    public static volatile l25 d;
    public final Object a;
    public static final Object c = new Object();
    public static final xld e = new xld((byte) 2);

    public l25(byte b2) {
        switch (b2) {
            case 1:
                this.a = new ConcurrentHashMap();
                return;
            case 2:
                ske skeVar = ske.c;
                kge kgeVar = new kge(new uie[]{kpf.h, e});
                Charset charset = rde.a;
                this.a = kgeVar;
                return;
            case 23:
                this.a = new ru8(zw4.l, (byte) 5);
                return;
            default:
                this.a = new HashSet();
                return;
        }
    }

    public static l25 N() {
        if (d == null) {
            synchronized (c) {
                if (d == null) {
                    d = new l25((byte) 1);
                }
            }
        }
        l25 l25Var = d;
        x1f.h(l25Var);
        return l25Var;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final boolean B(j57 j57Var, MenuItem menuItem) {
        e9 e9Var = ((ActionMenuView) this.a).Q;
        if (e9Var != null) {
            Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((bc9) e9Var).b).a0.c).iterator();
            while (it.hasNext()) {
                if (((bs4) it.next()).a.p()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override
    public final void C(tg3 tg3Var) {
        ((yk3) this.a).c5(tg3Var);
    }

    @Override
    public final void D(float f, int i) {
        u92 u92Var = (u92) this.a;
        u92Var.c.setLayerType(0, null);
        if (f == 0.0f && !u92Var.P) {
            u92Var.c.setVisibility(4);
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                u92Var.F.setFocusableInTouchMode(false);
            }
        }
        or7.e().k(or7.k1, 512);
    }

    @Override
    public final void E(boolean z) {
        ((etc) this.a).setLanguagePillHidden(z);
    }

    @Override
    public final void F() {
        ((vc0) this.a).a.invalidate();
    }

    @Override
    public final boolean F1(int i) {
        return true;
    }

    @Override
    public final void G(RectF rectF) {
        rectF.set(((etc) this.a).R);
    }

    @Override
    public final fl6 G0() {
        return null;
    }

    @Override
    public final void H() {
        l71 l71Var = (l71) this.a;
        p71 p71Var = l71Var.e0;
        if (p71Var != null && p71Var.j.size() > 0) {
            l71Var.e0.d();
            x61 x61Var = l71Var.N;
            if (x61Var != null) {
                x61Var.f(false);
                l71Var.N.e();
            }
        }
    }

    @Override
    public final void I(float f, float f2) {
        ((ActionBarLayout) yk3.k1(((rk3) this.a).u0)).p();
    }

    @Override
    public final View J() {
        return (etc) this.a;
    }

    @Override
    public final void K(boolean z) {
        ki1 ki1Var = (ki1) this.a;
        if (ki1.p0(ki1Var) instanceof ji1) {
            ki1 ki1Var2 = ((ji1) ki1.q0(ki1Var)).a;
            ki1Var2.K = !ki1Var2.K;
            ki1Var2.k1();
            ki1Var2.g1(false);
        }
        ki1Var.b1(b(), false);
        ki1Var.g1(false);
    }

    @Override
    public final boolean L(j57 j57Var) {
        Window.Callback callback;
        ap apVar = (ap) this.a;
        if (j57Var == j57Var.k() && apVar.P && (callback = apVar.f.getCallback()) != null && !apVar.a0) {
            callback.onMenuOpened(108, j57Var);
            return true;
        }
        return true;
    }

    public final defpackage.bb3 M(defpackage.wj4 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l25.M(wj4):bb3");
    }

    public final Set O() {
        Set unmodifiableSet;
        synchronized (((HashSet) this.a)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) this.a);
        }
        return unmodifiableSet;
    }

    @Override
    public final void P() {
        ((r43) this.a).d.invalidate();
    }

    public final void Q(Context context, ServiceConnection serviceConnection) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        if (!(serviceConnection instanceof qff) && concurrentHashMap.containsKey(serviceConnection)) {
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

    public final void R(int i, Object obj, zy9 zy9Var) {
        am2 am2Var = (am2) this.a;
        am2Var.A(i, 3);
        zy9Var.i((p3) obj, am2Var.a);
        am2Var.A(i, 4);
    }

    public final boolean S(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((b9d.a(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (!(serviceConnection instanceof qff)) {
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
    public final void T1(j57 j57Var) {
        ru8 ru8Var = ((ActionMenuView) this.a).L;
        if (ru8Var != null) {
            ru8Var.T1(j57Var);
        }
    }

    @Override
    public final Paint.FontMetricsInt X() {
        return ((j22) this.a).N1.getEditText().getPaint().getFontMetricsInt();
    }

    @Override
    public final void a(float f) {
        gh3 gh3Var = (gh3) this.a;
        fh3[] fh3VarArr = gh3Var.f;
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i != 0 || fh3VarArr[1].getVisibility() == 0) {
            if (gh3Var.r) {
                fh3 fh3Var = fh3VarArr[0];
                fh3Var.setTranslationX((-f) * fh3Var.getMeasuredWidth());
                fh3VarArr[1].setTranslationX(fh3VarArr[0].getMeasuredWidth() - (f * fh3VarArr[0].getMeasuredWidth()));
            } else {
                fh3 fh3Var2 = fh3VarArr[0];
                fh3Var2.setTranslationX(fh3Var2.getMeasuredWidth() * f);
                fh3VarArr[1].setTranslationX((f * fh3VarArr[0].getMeasuredWidth()) - fh3VarArr[0].getMeasuredWidth());
            }
            if (i == 0) {
                fh3 fh3Var3 = fh3VarArr[0];
                fh3VarArr[0] = fh3VarArr[1];
                fh3VarArr[1] = fh3Var3;
                fh3Var3.setVisibility(8);
            }
        }
    }

    @Override
    public final boolean a1(float f, float f2) {
        return ((rk3) this.a).u0.isInPreviewMode();
    }

    @Override
    public final boolean b() {
        ki1 ki1Var = (ki1) this.a;
        if (ki1.n0(ki1Var) != null) {
            return ki1.o0(ki1Var).b();
        }
        return etb.I.o();
    }

    @Override
    public final boolean b2() {
        return false;
    }

    @Override
    public final void c(int i, boolean z) {
        boolean z2;
        gh3 gh3Var = (gh3) this.a;
        fh3[] fh3VarArr = gh3Var.f;
        if (fh3VarArr[0].f == i) {
            return;
        }
        if (i == gh3Var.e.getFirstTabId()) {
            z2 = true;
        } else {
            z2 = false;
        }
        gh3Var.x = z2;
        fh3 fh3Var = fh3VarArr[1];
        fh3Var.f = i;
        fh3Var.setVisibility(0);
        gh3Var.r0(true);
        gh3Var.r = z;
    }

    @Override
    public final float c0() {
        return m00.d(9.66f, pg0.h(mt0.Z((mt0) this.a).b), 0);
    }

    @Override
    public final boolean c1(View view, float f, float f2) {
        return false;
    }

    @Override
    public final void clear() {
        ((l71) this.a).i0();
    }

    @Override
    public final fl6 e1() {
        return null;
    }

    @Override
    public final void f(j57 j57Var, boolean z) {
        boolean z2;
        int i;
        zo zoVar;
        ap apVar = (ap) this.a;
        j57 k = j57Var.k();
        int i2 = 0;
        if (k != j57Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            j57Var = k;
        }
        zo[] zoVarArr = apVar.V;
        if (zoVarArr != null) {
            i = zoVarArr.length;
        } else {
            i = 0;
        }
        while (true) {
            if (i2 < i) {
                zoVar = zoVarArr[i2];
                if (zoVar != null && zoVar.h == j57Var) {
                    break;
                }
                i2++;
            } else {
                zoVar = null;
                break;
            }
        }
        if (zoVar != null) {
            if (z2) {
                apVar.f(zoVar.a, zoVar, k);
                apVar.h(zoVar, true);
                return;
            }
            apVar.h(zoVar, z);
        }
    }

    @Override
    public final boolean f0() {
        return true;
    }

    @Override
    public final void finish() {
        Point point = gl.q;
        if (point.x > point.y) {
            ((yk3) this.a).finishPreviewFragment();
        }
    }

    @Override
    public final void g() {
        o73 o73Var = (o73) this.a;
        o73Var.F.g();
        IOException iOException = o73Var.H;
        if (iOException == null) {
            return;
        }
        throw iOException;
    }

    @Override
    public final CharSequence getContentDescription() {
        ax axVar = (ax) this.a;
        byte b2 = axVar.b;
        return String.valueOf(Math.round((axVar.a.getProgress() * (axVar.c - b2)) + b2));
    }

    @Override
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override
    public final int h(long j) {
        if (j < 0) {
            return 0;
        }
        return -1;
    }

    @Override
    public final int h0() {
        return mt0.a0((mt0) this.a).d;
    }

    @Override
    public final int j0() {
        ax axVar = (ax) this.a;
        return axVar.c - axVar.b;
    }

    @Override
    public final void k(float f) {
        Point point = gl.q;
        if (point.x > point.y) {
            ((yk3) this.a).movePreviewFragment(f);
        }
    }

    @Override
    public final void m(f71 f71Var, o71 o71Var, boolean z) {
        HashSet hashSet;
        int i;
        l71 l71Var = (l71) this.a;
        if (f71Var != null) {
            if (l71Var.e0.j.size() <= 0 && !z) {
                if (l71Var.H > 0 && l71Var.getParentActivity() != null) {
                    f71Var.getClass();
                    p71 p71Var = new p71(true);
                    SparseArray sparseArray = f71Var.d;
                    Object obj = sparseArray.get(0);
                    ArrayList arrayList = p71Var.d;
                    if (obj != null) {
                        arrayList.addAll(((g71) sparseArray.get(0)).b);
                    }
                    if (sparseArray.get(1) != null) {
                        arrayList.addAll(((g71) sparseArray.get(1)).b);
                    }
                    Object obj2 = sparseArray.get(2);
                    ArrayList arrayList2 = p71Var.e;
                    if (obj2 != null) {
                        arrayList2.addAll(((g71) sparseArray.get(2)).b);
                    }
                    Object obj3 = sparseArray.get(3);
                    ArrayList arrayList3 = p71Var.f;
                    if (obj3 != null) {
                        arrayList3.addAll(((g71) sparseArray.get(3)).b);
                    }
                    Object obj4 = sparseArray.get(4);
                    ArrayList arrayList4 = p71Var.g;
                    if (obj4 != null) {
                        arrayList4.addAll(((g71) sparseArray.get(4)).b);
                    }
                    int i2 = 0;
                    while (true) {
                        int size = arrayList.size();
                        hashSet = p71Var.j;
                        if (i2 >= size) {
                            break;
                        }
                        hashSet.add((o71) arrayList.get(i2));
                        if (((o71) arrayList.get(i2)).d == 0) {
                            p71Var.r += ((o71) arrayList.get(i2)).c;
                            i = i2;
                        } else {
                            i = i2;
                            p71Var.s += ((o71) arrayList.get(i)).c;
                        }
                        i2 = i + 1;
                    }
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        hashSet.add((o71) arrayList2.get(i3));
                        p71Var.t += ((o71) arrayList2.get(i3)).c;
                    }
                    for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                        hashSet.add((o71) arrayList3.get(i4));
                        p71Var.u += ((o71) arrayList3.get(i4)).c;
                    }
                    for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                        hashSet.add((o71) arrayList4.get(i5));
                        p71Var.v += ((o71) arrayList4.get(i5)).c;
                    }
                    p71Var.m = true;
                    p71Var.n = true;
                    p71Var.o = true;
                    p71Var.p = true;
                    p71Var.q = true;
                    Collections.sort(arrayList, new sa((byte) 14));
                    Collections.sort(arrayList2, new sa((byte) 14));
                    Collections.sort(arrayList3, new sa((byte) 14));
                    Collections.sort(arrayList4, new sa((byte) 14));
                    Collections.sort(p71Var.h, new sa((byte) 14));
                    ig3 ig3Var = new ig3(l71Var, f71Var, p71Var, new t07(l71Var, f71Var, (byte) 11));
                    l71Var.a0 = ig3Var;
                    l71Var.showDialog(ig3Var);
                    return;
                }
                return;
            }
            p71 p71Var2 = l71Var.e0;
            HashSet hashSet2 = p71Var2.j;
            HashSet hashSet3 = p71Var2.l;
            long j = f71Var.a;
            SparseArray sparseArray2 = f71Var.d;
            if (!hashSet3.contains(Long.valueOf(j))) {
                for (int i6 = 0; i6 < sparseArray2.size(); i6++) {
                    ArrayList arrayList5 = ((g71) sparseArray2.valueAt(i6)).b;
                    int size2 = arrayList5.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj5 = arrayList5.get(i7);
                        i7++;
                        o71 o71Var2 = (o71) obj5;
                        if (hashSet2.add(o71Var2)) {
                            p71Var2.k += o71Var2.c;
                        }
                    }
                }
            } else {
                for (int i8 = 0; i8 < sparseArray2.size(); i8++) {
                    ArrayList arrayList6 = ((g71) sparseArray2.valueAt(i8)).b;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj6 = arrayList6.get(i9);
                        i9++;
                        o71 o71Var3 = (o71) obj6;
                        if (hashSet2.remove(o71Var3)) {
                            p71Var2.k -= o71Var3.c;
                        }
                    }
                }
            }
            p71Var2.c();
            l71Var.N.e();
            l71Var.x0();
        } else if (o71Var != null) {
            l71Var.e0.i(o71Var);
            l71Var.N.e();
            l71Var.x0();
        }
    }

    @Override
    public final void n(boolean z, float f) {
        byte b2;
        ax axVar = (ax) this.a;
        int round = Math.round(((axVar.c - b2) * f) + axVar.b);
        if (round != wja.V0) {
            wja.V0 = round;
            SharedPreferences.Editor edit = fg7.e1().edit();
            edit.putInt("iv_font_size", wja.V0);
            edit.commit();
            axVar.f.v0[0].getAdapter().E.clear();
            o oVar = axVar.f;
            for (int i = 0; i < 2; i++) {
                oVar.v0[i].c.f();
                cx cxVar = oVar.v0[i].c;
                ArrayList arrayList = cxVar.d;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i2);
                    if (pageBlock != null) {
                        pageBlock.cachedWidth = 0;
                        pageBlock.cachedHeight = 0;
                    }
                }
                Utilities.e.a(cxVar.M);
                Utilities.e.d(cxVar.M, 100L);
            }
            axVar.invalidate();
        }
    }

    @Override
    public final void o(int i) {
        gl.d3(new od2(this, (byte) 5));
    }

    @Override
    public final boolean p() {
        return false;
    }

    @Override
    public final boolean q(float f) {
        return false;
    }

    @Override
    public final void s(boolean z) {
        qm0 qm0Var = ((mt0) this.a).s;
        if (qm0Var != null) {
            qm0Var.a(z, true);
        }
    }

    @Override
    public final long u(int i) {
        boolean z;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        y1f.f(z);
        return 0L;
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        ((u92) this.a).j0(f);
    }

    @Override
    public final List w(long j) {
        if (j >= 0) {
            return (List) this.a;
        }
        return Collections.EMPTY_LIST;
    }

    @Override
    public final boolean w0(int i, View view) {
        return false;
    }

    @Override
    public final int y() {
        return 1;
    }

    @Override
    public final void z0(int i, int i2, CharSequence charSequence, boolean z) {
        j22 j22Var = (j22) this.a;
        if (j22Var.j0() == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(j22Var.j0().getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                yw3.l(spannableStringBuilder, j22Var.j0().getEditText().getPaint().getFontMetricsInt(), false);
            }
            j22Var.j0().setText(spannableStringBuilder);
            j22Var.j0().setSelection(i + charSequence.length());
        } catch (Exception e2) {
            zd4.g(e2, true);
        }
    }

    @Override
    public final void d() {
    }

    @Override
    public final void dismiss() {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void q0() {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void x0() {
    }

    @Override
    public final void y0() {
    }

    @Override
    public final void E0(String str) {
    }

    @Override
    public final void a0(boolean z) {
    }

    @Override
    public final void a2(ArrayList arrayList) {
    }

    @Override
    public final void l(boolean z) {
    }

    @Override
    public final void r0(boolean z) {
    }

    @Override
    public final void j(float f, float f2) {
    }

    public l25(ao5 ao5Var) {
        x1f.h(ao5Var);
        this.a = ao5Var;
    }

    public l25(am2 am2Var) {
        Charset charset = pu5.a;
        this.a = am2Var;
        am2Var.a = this;
    }

    @Override
    public final void G1(View view, float f, float f2) {
    }

    @Override
    public final void i(View view, float f, float f2) {
    }

    @Override
    public final void l0(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override
    public final void r(View view, float f, float f2) {
    }

    @Override
    public final void z(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    public l25(Object obj) {
        this.a = obj;
    }

    public l25(TextView textView) {
        this.a = new h04(textView);
    }
}
