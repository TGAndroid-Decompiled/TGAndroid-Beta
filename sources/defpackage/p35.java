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
public final class p35 implements m67, h77, m5a, gb6, qra, k81, rlb, uxb, mj1, h67, sa4, i2a, z53, cf6, s1a, c4a, rk2 {
    public static volatile p35 b;
    public static volatile p35 d;
    public final Object a;
    public static final Object c = new Object();
    public static final mod e = new mod((byte) 2);

    public p35(byte b2) {
        switch (b2) {
            case 1:
                this.a = new ConcurrentHashMap();
                return;
            case 2:
                fne fneVar = fne.c;
                wyd wydVar = new wyd(new hle[]{yrf.h, e});
                Charset charset = fge.a;
                this.a = wydVar;
                return;
            case 23:
                this.a = new ct8(dy4.l, (byte) 6);
                return;
            default:
                this.a = new HashSet();
                return;
        }
    }

    public static p35 N() {
        if (d == null) {
            synchronized (c) {
                if (d == null) {
                    d = new p35((byte) 1);
                }
            }
        }
        p35 p35Var = d;
        n4f.h(p35Var);
        return p35Var;
    }

    @Override
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        ((ha2) this.a).j0(f);
    }

    @Override
    public final boolean B(o67 o67Var, MenuItem menuItem) {
        f9 f9Var = ((ActionMenuView) this.a).Q;
        if (f9Var != null) {
            Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((e59) f9Var).b).a0.c).iterator();
            while (it.hasNext()) {
                if (((et4) it.next()).a.p()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override
    public final void C(mh3 mh3Var) {
        ((rl3) this.a).c5(mh3Var);
    }

    @Override
    public final void D(boolean z) {
        ((ovc) this.a).setLanguagePillHidden(z);
    }

    @Override
    public final boolean D1(int i) {
        return true;
    }

    @Override
    public final void E() {
        ((jd0) this.a).a.invalidate();
    }

    @Override
    public final lm6 E0() {
        return null;
    }

    @Override
    public final void F(RectF rectF) {
        rectF.set(((ovc) this.a).T);
    }

    @Override
    public final void G() {
        y71 y71Var = (y71) this.a;
        c81 c81Var = y71Var.e0;
        if (c81Var != null && c81Var.j.size() > 0) {
            y71Var.e0.d();
            k71 k71Var = y71Var.N;
            if (k71Var != null) {
                k71Var.f(false);
                y71Var.N.e();
            }
        }
    }

    @Override
    public final View H() {
        return (ovc) this.a;
    }

    @Override
    public final void I(float f, float f2) {
        ((ActionBarLayout) rl3.k1(((kl3) this.a).y0)).p();
    }

    @Override
    public final void J(float f, int i) {
        ha2 ha2Var = (ha2) this.a;
        ha2Var.c.setLayerType(0, null);
        if (f == 0.0f && !ha2Var.P) {
            ha2Var.c.setVisibility(4);
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                ha2Var.F.setFocusableInTouchMode(false);
            }
        }
        rt7.e().k(rt7.m1, 512);
    }

    @Override
    public final void K(boolean z) {
        xi1 xi1Var = (xi1) this.a;
        if (xi1.p0(xi1Var) instanceof wi1) {
            xi1 xi1Var2 = ((wi1) xi1.q0(xi1Var)).a;
            xi1Var2.K = !xi1Var2.K;
            xi1Var2.k1();
            xi1Var2.g1(false);
        }
        xi1Var.b1(b(), false);
        xi1Var.g1(false);
    }

    @Override
    public final boolean L(o67 o67Var) {
        Window.Callback callback;
        op opVar = (op) this.a;
        if (o67Var == o67Var.k() && opVar.P && (callback = opVar.f.getCallback()) != null && !opVar.a0) {
            callback.onMenuOpened(108, o67Var);
            return true;
        }
        return true;
    }

    public final defpackage.ub3 M(defpackage.bl4 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p35.M(bl4):ub3");
    }

    @Override
    public final void O() {
        ((k53) this.a).d.invalidate();
    }

    public final Set P() {
        Set unmodifiableSet;
        synchronized (((HashSet) this.a)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) this.a);
        }
        return unmodifiableSet;
    }

    public final void Q(Context context, ServiceConnection serviceConnection) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        if (!(serviceConnection instanceof eif) && concurrentHashMap.containsKey(serviceConnection)) {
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

    public final void R(int i, Object obj, w0a w0aVar) {
        om2 om2Var = (om2) this.a;
        om2Var.A(i, 3);
        w0aVar.i((p3) obj, om2Var.a);
        om2Var.A(i, 4);
    }

    @Override
    public final void R1(o67 o67Var) {
        ct8 ct8Var = ((ActionMenuView) this.a).L;
        if (ct8Var != null) {
            ct8Var.R1(o67Var);
        }
    }

    public final boolean S(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((obd.a(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (!(serviceConnection instanceof eif)) {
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
    public final boolean W0(float f, float f2) {
        return ((kl3) this.a).y0.isInPreviewMode();
    }

    @Override
    public final Paint.FontMetricsInt X() {
        return ((w22) this.a).N1.getEditText().getPaint().getFontMetricsInt();
    }

    @Override
    public final boolean Y0(View view, float f, float f2) {
        return false;
    }

    @Override
    public final boolean Z1() {
        return false;
    }

    @Override
    public final void a(float f) {
        zh3 zh3Var = (zh3) this.a;
        yh3[] yh3VarArr = zh3Var.f;
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i != 0 || yh3VarArr[1].getVisibility() == 0) {
            if (zh3Var.r) {
                yh3 yh3Var = yh3VarArr[0];
                yh3Var.setTranslationX((-f) * yh3Var.getMeasuredWidth());
                yh3VarArr[1].setTranslationX(yh3VarArr[0].getMeasuredWidth() - (f * yh3VarArr[0].getMeasuredWidth()));
            } else {
                yh3 yh3Var2 = yh3VarArr[0];
                yh3Var2.setTranslationX(yh3Var2.getMeasuredWidth() * f);
                yh3VarArr[1].setTranslationX((f * yh3VarArr[0].getMeasuredWidth()) - yh3VarArr[0].getMeasuredWidth());
            }
            if (i == 0) {
                yh3 yh3Var3 = yh3VarArr[0];
                yh3VarArr[0] = yh3VarArr[1];
                yh3VarArr[1] = yh3Var3;
                yh3Var3.setVisibility(8);
            }
        }
    }

    @Override
    public final boolean b() {
        xi1 xi1Var = (xi1) this.a;
        if (xi1.n0(xi1Var) != null) {
            return xi1.o0(xi1Var).b();
        }
        return lvb.I.o();
    }

    @Override
    public final float b0() {
        return a10.d(9.66f, dh0.h(zt0.Z((zt0) this.a).b), 0);
    }

    @Override
    public final void c(int i, boolean z) {
        boolean z2;
        zh3 zh3Var = (zh3) this.a;
        yh3[] yh3VarArr = zh3Var.f;
        if (yh3VarArr[0].f == i) {
            return;
        }
        if (i == zh3Var.e.getFirstTabId()) {
            z2 = true;
        } else {
            z2 = false;
        }
        zh3Var.x = z2;
        yh3 yh3Var = yh3VarArr[1];
        yh3Var.f = i;
        yh3Var.setVisibility(0);
        zh3Var.r0(true);
        zh3Var.r = z;
    }

    @Override
    public final lm6 c1() {
        return null;
    }

    @Override
    public final void clear() {
        ((y71) this.a).i0();
    }

    @Override
    public final boolean e0() {
        return true;
    }

    @Override
    public final void f(o67 o67Var, boolean z) {
        boolean z2;
        int i;
        np npVar;
        op opVar = (op) this.a;
        o67 k = o67Var.k();
        int i2 = 0;
        if (k != o67Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            o67Var = k;
        }
        np[] npVarArr = opVar.V;
        if (npVarArr != null) {
            i = npVarArr.length;
        } else {
            i = 0;
        }
        while (true) {
            if (i2 < i) {
                npVar = npVarArr[i2];
                if (npVar != null && npVar.h == o67Var) {
                    break;
                }
                i2++;
            } else {
                npVar = null;
                break;
            }
        }
        if (npVar != null) {
            if (z2) {
                opVar.f(npVar.a, npVar, k);
                opVar.h(npVar, true);
                return;
            }
            opVar.h(npVar, z);
        }
    }

    @Override
    public final void finish() {
        Point point = pl.q;
        if (point.x > point.y) {
            ((rl3) this.a).finishPreviewFragment();
        }
    }

    @Override
    public final void g() {
        h83 h83Var = (h83) this.a;
        h83Var.F.g();
        IOException iOException = h83Var.H;
        if (iOException == null) {
            return;
        }
        throw iOException;
    }

    @Override
    public final int g0() {
        return zt0.a0((zt0) this.a).d;
    }

    @Override
    public final CharSequence getContentDescription() {
        ox oxVar = (ox) this.a;
        byte b2 = oxVar.b;
        return String.valueOf(Math.round((oxVar.a.getProgress() * (oxVar.c - b2)) + b2));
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
    public final void i(s71 s71Var, b81 b81Var, boolean z) {
        HashSet hashSet;
        int i;
        y71 y71Var = (y71) this.a;
        if (s71Var != null) {
            if (y71Var.e0.j.size() <= 0 && !z) {
                if (y71Var.H > 0 && y71Var.getParentActivity() != null) {
                    s71Var.getClass();
                    c81 c81Var = new c81(true);
                    SparseArray sparseArray = s71Var.d;
                    Object obj = sparseArray.get(0);
                    ArrayList arrayList = c81Var.d;
                    if (obj != null) {
                        arrayList.addAll(((t71) sparseArray.get(0)).b);
                    }
                    if (sparseArray.get(1) != null) {
                        arrayList.addAll(((t71) sparseArray.get(1)).b);
                    }
                    Object obj2 = sparseArray.get(2);
                    ArrayList arrayList2 = c81Var.e;
                    if (obj2 != null) {
                        arrayList2.addAll(((t71) sparseArray.get(2)).b);
                    }
                    Object obj3 = sparseArray.get(3);
                    ArrayList arrayList3 = c81Var.f;
                    if (obj3 != null) {
                        arrayList3.addAll(((t71) sparseArray.get(3)).b);
                    }
                    Object obj4 = sparseArray.get(4);
                    ArrayList arrayList4 = c81Var.g;
                    if (obj4 != null) {
                        arrayList4.addAll(((t71) sparseArray.get(4)).b);
                    }
                    int i2 = 0;
                    while (true) {
                        int size = arrayList.size();
                        hashSet = c81Var.j;
                        if (i2 >= size) {
                            break;
                        }
                        hashSet.add((b81) arrayList.get(i2));
                        if (((b81) arrayList.get(i2)).d == 0) {
                            c81Var.r += ((b81) arrayList.get(i2)).c;
                            i = i2;
                        } else {
                            i = i2;
                            c81Var.s += ((b81) arrayList.get(i)).c;
                        }
                        i2 = i + 1;
                    }
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        hashSet.add((b81) arrayList2.get(i3));
                        c81Var.t += ((b81) arrayList2.get(i3)).c;
                    }
                    for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                        hashSet.add((b81) arrayList3.get(i4));
                        c81Var.u += ((b81) arrayList3.get(i4)).c;
                    }
                    for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                        hashSet.add((b81) arrayList4.get(i5));
                        c81Var.v += ((b81) arrayList4.get(i5)).c;
                    }
                    c81Var.m = true;
                    c81Var.n = true;
                    c81Var.o = true;
                    c81Var.p = true;
                    c81Var.q = true;
                    Collections.sort(arrayList, new ta((byte) 14));
                    Collections.sort(arrayList2, new ta((byte) 14));
                    Collections.sort(arrayList3, new ta((byte) 14));
                    Collections.sort(arrayList4, new ta((byte) 14));
                    Collections.sort(c81Var.h, new ta((byte) 14));
                    bh3 bh3Var = new bh3(y71Var, s71Var, c81Var, new y17(y71Var, s71Var, (byte) 11));
                    y71Var.a0 = bh3Var;
                    y71Var.showDialog(bh3Var);
                    return;
                }
                return;
            }
            c81 c81Var2 = y71Var.e0;
            HashSet hashSet2 = c81Var2.j;
            HashSet hashSet3 = c81Var2.l;
            long j = s71Var.a;
            SparseArray sparseArray2 = s71Var.d;
            if (!hashSet3.contains(Long.valueOf(j))) {
                for (int i6 = 0; i6 < sparseArray2.size(); i6++) {
                    ArrayList arrayList5 = ((t71) sparseArray2.valueAt(i6)).b;
                    int size2 = arrayList5.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj5 = arrayList5.get(i7);
                        i7++;
                        b81 b81Var2 = (b81) obj5;
                        if (hashSet2.add(b81Var2)) {
                            c81Var2.k += b81Var2.c;
                        }
                    }
                }
            } else {
                for (int i8 = 0; i8 < sparseArray2.size(); i8++) {
                    ArrayList arrayList6 = ((t71) sparseArray2.valueAt(i8)).b;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj6 = arrayList6.get(i9);
                        i9++;
                        b81 b81Var3 = (b81) obj6;
                        if (hashSet2.remove(b81Var3)) {
                            c81Var2.k -= b81Var3.c;
                        }
                    }
                }
            }
            c81Var2.c();
            y71Var.N.e();
            y71Var.x0();
        } else if (b81Var != null) {
            y71Var.e0.i(b81Var);
            y71Var.N.e();
            y71Var.x0();
        }
    }

    @Override
    public final int i0() {
        ox oxVar = (ox) this.a;
        return oxVar.c - oxVar.b;
    }

    @Override
    public final long k(int i) {
        boolean z;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        q4f.f(z);
        return 0L;
    }

    @Override
    public final void n(boolean z, float f) {
        byte b2;
        ox oxVar = (ox) this.a;
        int round = Math.round(((oxVar.c - b2) * f) + oxVar.b);
        if (round != tla.U0) {
            tla.U0 = round;
            SharedPreferences.Editor edit = kh7.e1().edit();
            edit.putInt("iv_font_size", tla.U0);
            edit.commit();
            oxVar.f.v0[0].getAdapter().E.clear();
            o oVar = oxVar.f;
            for (int i = 0; i < 2; i++) {
                oVar.v0[i].c.f();
                qx qxVar = oVar.v0[i].c;
                ArrayList arrayList = qxVar.d;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i2);
                    if (pageBlock != null) {
                        pageBlock.cachedWidth = 0;
                        pageBlock.cachedHeight = 0;
                    }
                }
                Utilities.e.a(qxVar.M);
                Utilities.e.c(qxVar.M, 100L);
            }
            oxVar.invalidate();
        }
    }

    @Override
    public final void o(int i) {
        pl.e3(new be2(this, (byte) 5));
    }

    @Override
    public final List p(long j) {
        if (j >= 0) {
            return (List) this.a;
        }
        return Collections.EMPTY_LIST;
    }

    @Override
    public final boolean q() {
        return false;
    }

    @Override
    public final boolean r(float f) {
        return false;
    }

    @Override
    public final void t(boolean z) {
        dn0 dn0Var = ((zt0) this.a).s;
        if (dn0Var != null) {
            dn0Var.a(z, true);
        }
    }

    @Override
    public final void v(float f) {
        Point point = pl.q;
        if (point.x > point.y) {
            ((rl3) this.a).movePreviewFragment(f);
        }
    }

    @Override
    public final boolean x0(int i, View view) {
        return false;
    }

    @Override
    public final int y() {
        return 1;
    }

    @Override
    public final void y0(int i, int i2, CharSequence charSequence, boolean z) {
        w22 w22Var = (w22) this.a;
        if (w22Var.j0() == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(w22Var.j0().getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                ux3.l(spannableStringBuilder, w22Var.j0().getEditText().getPaint().getFontMetricsInt(), false);
            }
            w22Var.j0().setText(spannableStringBuilder);
            w22Var.j0().setSelection(i + charSequence.length());
        } catch (Exception e2) {
            ef4.g(e2, true);
        }
    }

    @Override
    public final boolean z() {
        return false;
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
    public final void p0() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void v0() {
    }

    @Override
    public final void w0() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void F0(String str) {
    }

    @Override
    public final void Y1(ArrayList arrayList) {
    }

    @Override
    public final void Z(boolean z) {
    }

    @Override
    public final void l(boolean z) {
    }

    @Override
    public final void q0(boolean z) {
    }

    @Override
    public final void m(float f, float f2) {
    }

    public p35(dp5 dp5Var) {
        n4f.h(dp5Var);
        this.a = dp5Var;
    }

    public p35(om2 om2Var) {
        Charset charset = tv5.a;
        this.a = om2Var;
        om2Var.a = this;
    }

    @Override
    public final void E1(View view, float f, float f2) {
    }

    @Override
    public final void j(View view, float f, float f2) {
    }

    @Override
    public final void k0(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override
    public final void s(View view, float f, float f2) {
    }

    @Override
    public final void w(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    public p35(Object obj) {
        this.a = obj;
    }

    public p35(TextView textView) {
        this.a = new d14(textView);
    }
}
