package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class pv2 implements l87, g97, u7a, jm0, hua, y81, oob, s0c, xj1, g87, bk, ld9, SuccessContinuation, naa, gh6, lz7, b69, uj4 {
    public static volatile pv2 c;
    public final Object a;
    public static final Object b = new Object();
    public static final jrd d = new jrd((byte) 2);

    public pv2(byte b2) {
        switch (b2) {
            case 1:
                dqe dqeVar = dqe.c;
                vle vleVar = new vle(new foe[]{wuf.h, d});
                Charset charset = cje.a;
                this.a = vleVar;
                return;
            case 22:
                this.a = new jab(wic.b);
                return;
            default:
                this.a = new ConcurrentHashMap();
                return;
        }
    }

    public static void P(lp3 lp3Var, kla klaVar) {
        String str = klaVar.a;
        if (str != null) {
            lp3Var.z("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        lp3Var.z("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        lp3Var.z("X-CRASHLYTICS-API-CLIENT-VERSION", "20.1.1");
        lp3Var.z("Accept", "application/json");
        lp3Var.z("X-CRASHLYTICS-DEVICE-MODEL", klaVar.b);
        String str2 = klaVar.c;
        if (str2 != null) {
            lp3Var.z("X-CRASHLYTICS-OS-BUILD-VERSION", str2);
        }
        String str3 = klaVar.d;
        if (str3 != null) {
            lp3Var.z("X-CRASHLYTICS-OS-DISPLAY-VERSION", str3);
        }
        String str4 = klaVar.e.c().a;
        if (str4 != null) {
            lp3Var.z("X-CRASHLYTICS-INSTALLATION-ID", str4);
        }
    }

    public static pv2 R() {
        if (c == null) {
            synchronized (b) {
                if (c == null) {
                    c = new pv2((byte) 0);
                }
            }
        }
        pv2 pv2Var = c;
        n7f.h(pv2Var);
        return pv2Var;
    }

    public static HashMap U(kla klaVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("build_version", klaVar.h);
        hashMap.put("display_version", klaVar.g);
        hashMap.put("source", Integer.toString(klaVar.i));
        String str = klaVar.f;
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("instance", str);
        }
        return hashMap;
    }

    @Override
    public final int A0() {
        xc0 xc0Var = (xc0) this.a;
        xm0 xm0Var = xc0Var.b0;
        return hp2.f(xc0Var.c0, 352321535, xm0Var.a(xm0Var.d));
    }

    @Override
    public final void A2(Object obj) {
        aa6 aa6Var = (aa6) obj;
        pi3 pi3Var = (pi3) this.a;
        if (aa6Var != null && pi3Var.s0) {
            lm4.h(pi3Var, " did not return a View from onCreateView() or this was called before onCreateView().", "Fragment ");
        }
    }

    @Override
    public final float B() {
        return o40.d(9.66f, oh0.h(ju0.a0((ju0) this.a).b), 0);
    }

    @Override
    public final boolean C(n87 n87Var, MenuItem menuItem) {
        h9 h9Var = ((ActionMenuView) this.a).Q;
        if (h9Var != null) {
            Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((u89) h9Var).b).a0.c).iterator();
            while (it.hasNext()) {
                if (((bu4) it.next()).a.p()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override
    public final int D() {
        return ju0.b0((ju0) this.a).d;
    }

    @Override
    public final View E() {
        return (myc) this.a;
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final void H(int i, int i2, boolean z) {
        q92 q92Var = (q92) this.a;
        q92Var.X(z, i, i2, 0L, false);
        ed7 ed7Var = q92Var.l0;
        if (ed7Var != null) {
            ed7Var.g();
            q92Var.l0 = null;
        }
    }

    @Override
    public final boolean I(n87 n87Var) {
        Window.Callback callback;
        bq bqVar = (bq) this.a;
        if (n87Var == n87Var.k() && bqVar.P && (callback = bqVar.f.getCallback()) != null && !bqVar.a0) {
            callback.onMenuOpened(108, n87Var);
            return true;
        }
        return true;
    }

    @Override
    public final void J(int i, int i2, CharSequence charSequence, boolean z) {
        b32 b32Var = (b32) this.a;
        if (b32Var.j0() == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(b32Var.j0().getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                ry3.l(spannableStringBuilder, b32Var.j0().getEditText().getPaint().getFontMetricsInt(), false);
            }
            b32Var.j0().setText(spannableStringBuilder);
            b32Var.j0().setSelection(i + charSequence.length());
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final float J0() {
        return -1.0f;
    }

    @Override
    public final boolean K() {
        return !((yu6) this.a).p.r();
    }

    @Override
    public final float K0() {
        return -1.0f;
    }

    @Override
    public final int K1() {
        xc0 xc0Var = (xc0) this.a;
        xm0 xm0Var = xc0Var.b0;
        return gyb.p1(xc0Var.c0, xm0Var.a(xm0Var.e));
    }

    @Override
    public final int M() {
        xc0 xc0Var = (xc0) this.a;
        xm0 xm0Var = xc0Var.b0;
        return hp2.f(xc0Var.c0, 553648127, xm0Var.a(xm0Var.c));
    }

    @Override
    public final void N(boolean z) {
        ij1 ij1Var = (ij1) this.a;
        if (ij1.q0(ij1Var) instanceof hj1) {
            ij1 ij1Var2 = ((hj1) ij1.r0(ij1Var)).a;
            ij1Var2.K = !ij1Var2.K;
            ij1Var2.l1();
            ij1Var2.h1(false);
        }
        ij1Var.c1(a(), false);
        ij1Var.h1(false);
    }

    public final hab Q() {
        Object objectVolatile = cy.a.getObjectVolatile((jab) this.a, jab.e);
        if (objectVolatile == prd.a) {
            objectVolatile = null;
        }
        return (hab) objectVolatile;
    }

    @Override
    public final void R1(n87 n87Var) {
        lv8 lv8Var = ((ActionMenuView) this.a).L;
        if (lv8Var != null) {
            lv8Var.R1(n87Var);
        }
    }

    public final StringBuilder S() {
        y1 y1Var = (y1) this.a;
        if (y1Var instanceof s68) {
            StringBuilder sb = ((s68) y1Var).b.b;
            if (sb.length() != 0) {
                return sb;
            }
            return null;
        }
        return null;
    }

    public final JSONObject V(bp5 bp5Var) {
        String str = (String) this.a;
        int i = bp5Var.b;
        yle yleVar = yle.b;
        yleVar.k("Settings response code was: " + i);
        if (i != 200 && i != 201 && i != 202 && i != 203) {
            String str2 = "Settings request failed; (status: " + i + ") from " + str;
            if (yleVar.g(6)) {
                Log.e("FirebaseCrashlytics", str2, null);
            }
            return null;
        }
        String str3 = bp5Var.c;
        try {
            return new JSONObject(str3);
        } catch (Exception e) {
            yleVar.l("Failed to parse settings JSON from ".concat(str), e);
            yleVar.l("Settings response " + str3, null);
            return null;
        }
    }

    public final void W(defpackage.hab r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pv2.W(hab):void");
    }

    public final void X(Context context, ServiceConnection serviceConnection) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        if (!(serviceConnection instanceof blf) && concurrentHashMap.containsKey(serviceConnection)) {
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

    public final boolean Y(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((led.a(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (!(serviceConnection instanceof blf)) {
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
    public final boolean a() {
        ij1 ij1Var = (ij1) this.a;
        if (ij1.o0(ij1Var) != null) {
            return ij1.p0(ij1Var).a();
        }
        return gyb.I.o();
    }

    @Override
    public final int b(long j) {
        if (j < 0) {
            return 0;
        }
        return -1;
    }

    @Override
    public final void c(f81 f81Var, o81 o81Var, boolean z) {
        HashSet hashSet;
        int i;
        l81 l81Var = (l81) this.a;
        if (f81Var != null) {
            if (l81Var.e0.j.size() <= 0 && !z) {
                if (l81Var.H > 0 && l81Var.getParentActivity() != null) {
                    f81Var.getClass();
                    p81 p81Var = new p81(true);
                    SparseArray sparseArray = f81Var.d;
                    Object obj = sparseArray.get(0);
                    ArrayList arrayList = p81Var.d;
                    if (obj != null) {
                        arrayList.addAll(((g81) sparseArray.get(0)).b);
                    }
                    if (sparseArray.get(1) != null) {
                        arrayList.addAll(((g81) sparseArray.get(1)).b);
                    }
                    Object obj2 = sparseArray.get(2);
                    ArrayList arrayList2 = p81Var.e;
                    if (obj2 != null) {
                        arrayList2.addAll(((g81) sparseArray.get(2)).b);
                    }
                    Object obj3 = sparseArray.get(3);
                    ArrayList arrayList3 = p81Var.f;
                    if (obj3 != null) {
                        arrayList3.addAll(((g81) sparseArray.get(3)).b);
                    }
                    Object obj4 = sparseArray.get(4);
                    ArrayList arrayList4 = p81Var.g;
                    if (obj4 != null) {
                        arrayList4.addAll(((g81) sparseArray.get(4)).b);
                    }
                    int i2 = 0;
                    while (true) {
                        int size = arrayList.size();
                        hashSet = p81Var.j;
                        if (i2 >= size) {
                            break;
                        }
                        hashSet.add((o81) arrayList.get(i2));
                        if (((o81) arrayList.get(i2)).d == 0) {
                            p81Var.r += ((o81) arrayList.get(i2)).c;
                            i = i2;
                        } else {
                            i = i2;
                            p81Var.s += ((o81) arrayList.get(i)).c;
                        }
                        i2 = i + 1;
                    }
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        hashSet.add((o81) arrayList2.get(i3));
                        p81Var.t += ((o81) arrayList2.get(i3)).c;
                    }
                    for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                        hashSet.add((o81) arrayList3.get(i4));
                        p81Var.u += ((o81) arrayList3.get(i4)).c;
                    }
                    for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                        hashSet.add((o81) arrayList4.get(i5));
                        p81Var.v += ((o81) arrayList4.get(i5)).c;
                    }
                    p81Var.m = true;
                    p81Var.n = true;
                    p81Var.o = true;
                    p81Var.p = true;
                    p81Var.q = true;
                    Collections.sort(arrayList, new wa((byte) 14));
                    Collections.sort(arrayList2, new wa((byte) 14));
                    Collections.sort(arrayList3, new wa((byte) 14));
                    Collections.sort(arrayList4, new wa((byte) 14));
                    Collections.sort(p81Var.h, new wa((byte) 14));
                    yh3 yh3Var = new yh3(l81Var, f81Var, p81Var, new x37(l81Var, f81Var, (byte) 10));
                    l81Var.a0 = yh3Var;
                    l81Var.showDialog(yh3Var);
                    return;
                }
                return;
            }
            p81 p81Var2 = l81Var.e0;
            HashSet hashSet2 = p81Var2.j;
            HashSet hashSet3 = p81Var2.l;
            long j = f81Var.a;
            SparseArray sparseArray2 = f81Var.d;
            if (!hashSet3.contains(Long.valueOf(j))) {
                for (int i6 = 0; i6 < sparseArray2.size(); i6++) {
                    ArrayList arrayList5 = ((g81) sparseArray2.valueAt(i6)).b;
                    int size2 = arrayList5.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj5 = arrayList5.get(i7);
                        i7++;
                        o81 o81Var2 = (o81) obj5;
                        if (hashSet2.add(o81Var2)) {
                            p81Var2.k += o81Var2.c;
                        }
                    }
                }
            } else {
                for (int i8 = 0; i8 < sparseArray2.size(); i8++) {
                    ArrayList arrayList6 = ((g81) sparseArray2.valueAt(i8)).b;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj6 = arrayList6.get(i9);
                        i9++;
                        o81 o81Var3 = (o81) obj6;
                        if (hashSet2.remove(o81Var3)) {
                            p81Var2.k -= o81Var3.c;
                        }
                    }
                }
            }
            p81Var2.c();
            l81Var.N.e();
            l81Var.y0();
        } else if (o81Var != null) {
            l81Var.e0.i(o81Var);
            l81Var.N.e();
            l81Var.y0();
        }
    }

    @Override
    public final float c1() {
        return 0.0f;
    }

    @Override
    public final void clear() {
        ((l81) this.a).j0();
    }

    @Override
    public final long d(int i) {
        boolean z;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        o7f.f(z);
        return 0L;
    }

    @Override
    public final void e(n87 n87Var, boolean z) {
        boolean z2;
        int i;
        aq aqVar;
        bq bqVar = (bq) this.a;
        n87 k = n87Var.k();
        int i2 = 0;
        if (k != n87Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            n87Var = k;
        }
        aq[] aqVarArr = bqVar.V;
        if (aqVarArr != null) {
            i = aqVarArr.length;
        } else {
            i = 0;
        }
        while (true) {
            if (i2 < i) {
                aqVar = aqVarArr[i2];
                if (aqVar != null && aqVar.h == n87Var) {
                    break;
                }
                i2++;
            } else {
                aqVar = null;
                break;
            }
        }
        if (aqVar != null) {
            if (z2) {
                bqVar.f(aqVar.a, aqVar, k);
                bqVar.h(aqVar, true);
                return;
            }
            bqVar.h(aqVar, z);
        }
    }

    @Override
    public final List g(long j) {
        if (j >= 0) {
            return (List) this.a;
        }
        return Collections.EMPTY_LIST;
    }

    @Override
    public final int g1() {
        return 0;
    }

    @Override
    public final Object mo22get() {
        return new x74((d69) ((ax5) this.a).a);
    }

    @Override
    public final float getBlurAngle() {
        return ((yu6) this.a).t;
    }

    @Override
    public final float getBlurExcludeBlurSize() {
        return ((yu6) this.a).s;
    }

    @Override
    public final PointF getBlurExcludePoint() {
        return ((yu6) this.a).r;
    }

    @Override
    public final float getBlurExcludeSize() {
        return ((yu6) this.a).q;
    }

    @Override
    public final int getBlurType() {
        return ((yu6) this.a).n;
    }

    @Override
    public final CharSequence getContentDescription() {
        yx yxVar = (yx) this.a;
        byte b2 = yxVar.b;
        return String.valueOf(Math.round((yxVar.a.getProgress() * (yxVar.c - b2)) + b2));
    }

    @Override
    public final float getContrastValue() {
        return o40.B(((yu6) this.a).d, 100.0f, 0.3f, 1.0f);
    }

    @Override
    public final float getEnhanceValue() {
        return ((yu6) this.a).a / 100.0f;
    }

    @Override
    public final float getExposureValue() {
        return ((yu6) this.a).c / 100.0f;
    }

    @Override
    public final float getFadeValue() {
        return ((yu6) this.a).g / 100.0f;
    }

    @Override
    public final float getGrainValue() {
        return (((yu6) this.a).m / 100.0f) * 0.04f;
    }

    @Override
    public final float getHighlightsValue() {
        return o40.A(((yu6) this.a).j, 0.75f, 100.0f, 100.0f);
    }

    @Override
    public final float getSaturationValue() {
        float f = ((yu6) this.a).f / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    @Override
    public final float getShadowsValue() {
        return o40.A(((yu6) this.a).k, 0.55f, 100.0f, 100.0f);
    }

    @Override
    public final float getSharpenValue() {
        return o40.B(((yu6) this.a).o, 100.0f, 0.6f, 0.11f);
    }

    @Override
    public final float getSoftenSkinValue() {
        return ((yu6) this.a).b / 100.0f;
    }

    @Override
    public final int getTintHighlightsColor() {
        return ((yu6) this.a).i;
    }

    @Override
    public final float getTintHighlightsIntensityValue() {
        if (((yu6) this.a).i == 0) {
            return 0.0f;
        }
        return 0.5f;
    }

    @Override
    public final int getTintShadowsColor() {
        return ((yu6) this.a).h;
    }

    @Override
    public final float getTintShadowsIntensityValue() {
        if (((yu6) this.a).h == 0) {
            return 0.0f;
        }
        return 0.5f;
    }

    @Override
    public final float getVignetteValue() {
        return ((yu6) this.a).l / 100.0f;
    }

    @Override
    public final float getWarmthValue() {
        return ((yu6) this.a).e / 100.0f;
    }

    @Override
    public final int h() {
        return 1;
    }

    @Override
    public final int h1() {
        xc0 xc0Var = (xc0) this.a;
        xm0 xm0Var = xc0Var.b0;
        return gyb.p1(xc0Var.c0, xm0Var.a(xm0Var.b));
    }

    @Override
    public final void i(jh6 jh6Var, long j, long j2, boolean z) {
        ((d93) this.a).x((a78) jh6Var, j, j2);
    }

    @Override
    public final ByteBuffer j() {
        yu6 yu6Var = (yu6) this.a;
        yu6Var.p.c();
        return (ByteBuffer) yu6Var.p.f;
    }

    @Override
    public final int j0() {
        return 0;
    }

    @Override
    public final void k(boolean z, float f) {
        byte b2;
        yx yxVar = (yx) this.a;
        int round = Math.round(((yxVar.c - b2) * f) + yxVar.b);
        if (round != joa.V0) {
            joa.V0 = round;
            SharedPreferences.Editor edit = oj7.e1().edit();
            edit.putInt("iv_font_size", joa.V0);
            edit.commit();
            yxVar.f.v0[0].getAdapter().E.clear();
            o oVar = yxVar.f;
            for (int i = 0; i < 2; i++) {
                oVar.v0[i].c.f();
                ay ayVar = oVar.v0[i].c;
                ArrayList arrayList = ayVar.d;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i2);
                    if (pageBlock != null) {
                        pageBlock.cachedWidth = 0;
                        pageBlock.cachedHeight = 0;
                    }
                }
                Utilities.e.a(ayVar.M);
                Utilities.e.c(ayVar.M, 100L);
            }
            yxVar.invalidate();
        }
    }

    @Override
    public final void l(jh6 jh6Var, long j, long j2) {
        int size;
        long j3;
        a78 a78Var = (a78) jh6Var;
        d93 d93Var = (d93) this.a;
        dh6 dh6Var = new dh6(a78Var.a, a78Var.b, j);
        acb acbVar = a78Var.d;
        dh6Var.d = acbVar.c;
        dh6Var.e = acbVar.d;
        dh6Var.f = j2;
        dh6Var.g = acbVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        d93Var.n.getClass();
        d93Var.r.p(eh6Var, a78Var.c);
        u83 u83Var = (u83) a78Var.f;
        u83 u83Var2 = d93Var.J;
        if (u83Var2 == null) {
            size = 0;
        } else {
            size = u83Var2.l.size();
        }
        long j4 = u83Var.b(0).b;
        int i = 0;
        while (i < size && d93Var.J.b(i).b < j4) {
            i++;
        }
        if (u83Var.d) {
            if (size - i > u83Var.l.size()) {
                nqd.f("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j5 = d93Var.P;
                j3 = -9223372036854775807L;
                if (j5 != -9223372036854775807L && u83Var.h * 1000 <= j5) {
                    nqd.f("DashMediaSource", "Loaded stale dynamic manifest: " + u83Var.h + ", " + d93Var.P);
                } else {
                    d93Var.O = 0;
                }
            }
            int i2 = d93Var.O;
            d93Var.O = i2 + 1;
            if (i2 < d93Var.n.v3(a78Var.c)) {
                d93Var.I.postDelayed(d93Var.w, Math.min((d93Var.O - 1) * 1000, 5000));
                return;
            }
            d93Var.H = new IOException();
            return;
        }
        j3 = -9223372036854775807L;
        d93Var.J = u83Var;
        d93Var.K &= u83Var.d;
        d93Var.L = j - j2;
        d93Var.M = j;
        d93Var.Q += i;
        Uri uri = a78Var.b.a;
        synchronized (d93Var.u) {
            zu5 listIterator = d93Var.B.listIterator(0);
            while (true) {
                if (!listIterator.hasNext()) {
                    break;
                } else if (uri.equals(((si6) listIterator.next()).a)) {
                    if (!u83Var.m.isEmpty()) {
                        d93Var.B = u83Var.m;
                    } else {
                        d93Var.B = bv5.u(new si6(r7e.a(a78Var.d.c)));
                    }
                }
            }
        }
        u83 u83Var3 = d93Var.J;
        if (u83Var3.d && d93Var.N == j3) {
            j5 j5Var = u83Var3.i;
            if (j5Var != null) {
                String str = j5Var.b;
                if (!Objects.equals(str, "urn:mpeg:dash:utc:direct:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:direct:2012")) {
                    if (!Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
                        if (!Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
                            if (!Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
                                d93Var.y(new IOException("Unsupported UTC timing scheme"));
                                return;
                            } else {
                                d93Var.w();
                                return;
                            }
                        }
                        d93Var.A(j5Var, new ytf((byte) 16));
                        return;
                    }
                    d93Var.A(j5Var, new Object());
                    return;
                }
                try {
                    d93Var.N = smc.W(j5Var.c) - d93Var.M;
                    d93Var.z(true);
                    return;
                } catch (y68 e) {
                    d93Var.y(e);
                    return;
                }
            }
            d93Var.w();
            return;
        }
        d93Var.z(true);
    }

    @Override
    public final void m(View view, ae9 ae9Var, boolean z, boolean z2) {
        dg2 dg2Var = (dg2) this.a;
        dg2Var.a.tb(null, dg2Var.e, dg2Var.b, view, 0.0f, 0.0f, ae9Var, false, z, z2, false);
        bm.f3(new pe2(this, (byte) 2));
    }

    @Override
    public final boolean n() {
        return true;
    }

    @Override
    public final boolean o() {
        return false;
    }

    @Override
    public final boolean p() {
        return false;
    }

    @Override
    public final int p0() {
        yx yxVar = (yx) this.a;
        return yxVar.c - yxVar.b;
    }

    @Override
    public final void q(boolean z) {
        on0 on0Var = ((ju0) this.a).s;
        if (on0Var != null) {
            on0Var.a(z, true);
        }
    }

    @Override
    public final void r(jh6 jh6Var, long j, long j2, int i) {
        a78 a78Var = (a78) jh6Var;
        d93 d93Var = (d93) this.a;
        dh6 dh6Var = new dh6(a78Var.a, a78Var.b, j);
        if (i != 0) {
            acb acbVar = a78Var.d;
            dh6Var.d = acbVar.c;
            dh6Var.e = acbVar.d;
            dh6Var.f = j2;
            dh6Var.g = acbVar.b;
        }
        d93Var.r.u(new eh6(dh6Var), a78Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override
    public final void s(boolean z) {
        ((myc) this.a).setLanguagePillHidden(z);
    }

    @Override
    public final Task then(Object obj) {
        qka qkaVar = (qka) obj;
        vj2 vj2Var = (vj2) this.a;
        if (qkaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings at app startup. Cannot send cached reports", null);
            return Tasks.forResult(null);
        }
        o13 o13Var = (o13) vj2Var.c;
        j13 j13Var = o13.r;
        o13Var.h();
        o13Var.m.h((y23) o13Var.e.b, null);
        o13Var.q.trySetResult(null);
        return Tasks.forResult(null);
    }

    @Override
    public final void v(RectF rectF) {
        rectF.set(((myc) this.a).T);
    }

    @Override
    public final void w() {
        l81 l81Var = (l81) this.a;
        p81 p81Var = l81Var.e0;
        if (p81Var != null && p81Var.j.size() > 0) {
            l81Var.e0.d();
            x71 x71Var = l81Var.N;
            if (x71Var != null) {
                x71Var.f(false);
                l81Var.N.e();
            }
        }
    }

    @Override
    public final Paint.FontMetricsInt x() {
        return ((b32) this.a).N1.getEditText().getPaint().getFontMetricsInt();
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final hh6 z(jh6 jh6Var, long j, long j2, IOException iOException, int i) {
        int size;
        int i2;
        hh6 hh6Var;
        si6 si6Var;
        a78 a78Var = (a78) jh6Var;
        d93 d93Var = (d93) this.a;
        dh6 dh6Var = new dh6(a78Var.a, a78Var.b, j);
        acb acbVar = a78Var.d;
        dh6Var.d = acbVar.c;
        dh6Var.e = acbVar.d;
        dh6Var.f = j2;
        dh6Var.g = acbVar.b;
        eh6 eh6Var = new eh6(dh6Var);
        qd qdVar = new qd(iOException, i, (byte) 8);
        synchronized (d93Var.u) {
            size = d93Var.B.size();
            zu5 listIterator = d93Var.B.listIterator(0);
            i2 = 0;
            while (listIterator.hasNext()) {
                Long l = (Long) d93Var.A.get(((si6) listIterator.next()).b);
                if (l != null && l.longValue() > j) {
                    i2++;
                }
            }
        }
        bh6 bh6Var = new bh6(false, size, i2, 1, 0);
        d93Var.n.getClass();
        ch6 u3 = cif.u3(bh6Var, qdVar);
        if (u3 != null && u3.a == 1) {
            Uri uri = a78Var.b.a;
            synchronized (d93Var.u) {
                zu5 listIterator2 = d93Var.B.listIterator(0);
                while (true) {
                    if (listIterator2.hasNext()) {
                        si6Var = (si6) listIterator2.next();
                        if (uri.equals(si6Var.a)) {
                            break;
                        }
                    } else {
                        si6Var = null;
                        break;
                    }
                }
                if (si6Var != null) {
                    d93Var.A.put(si6Var.b, Long.valueOf(u3.b + j));
                }
            }
            if (si6Var != null) {
                d93Var.I.postDelayed(d93Var.w, 0L);
                d93Var.r.s(eh6Var, a78Var.c, iOException, true);
                d93Var.n.getClass();
                return y37.y;
            }
        }
        d93Var.n.getClass();
        long w3 = cif.w3(qdVar);
        if (w3 == -9223372036854775807L) {
            hh6Var = y37.E;
        } else {
            hh6Var = new hh6(0, w3);
        }
        boolean a = hh6Var.a();
        d93Var.r.s(eh6Var, a78Var.c, iOException, !a);
        if (!a) {
            d93Var.n.getClass();
        }
        return hh6Var;
    }

    @Override
    public final void A() {
    }

    @Override
    public final void dismiss() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void L(String str) {
    }

    public pv2(Object obj) {
        this.a = obj;
    }

    public pv2(String str, ytf ytfVar) {
        this.a = str;
    }

    public pv2(EditText editText) {
        this.a = new x37(editText, (byte) 23);
    }

    @Override
    public final void F(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override
    public final void f(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    @Override
    public final void t(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
