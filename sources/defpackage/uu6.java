package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import j$.util.Objects;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.HashSet;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.ThemeActivity;
public class uu6 implements i68, rr, ui6, pc1, mfa, wd7, qm9, b2b, p26, fo9, ck, gk9, SuccessContinuation, gia, km6, rba, zda, pm2 {
    public static uu6 c;
    public final Object a;
    public static final Object b = new Object();
    public static final rdf d = new rdf((byte) 1);

    public uu6(byte b2) {
        fkf fkfVar;
        switch (b2) {
            case 2:
                if (Build.VERSION.SDK_INT >= 26) {
                    this.a = new w4(this);
                    return;
                } else {
                    this.a = new w4(this);
                    return;
                }
            case 22:
                this.a = new cib(lrc.b);
                return;
            default:
                try {
                    fkfVar = (fkf) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    fkfVar = d;
                }
                fkf[] fkfVarArr = {rdf.b, fkfVar};
                ?? obj = new Object();
                obj.a = fkfVarArr;
                Charset charset = hef.a;
                this.a = obj;
                return;
        }
    }

    public static uu6 c0() {
        uu6 uu6Var;
        synchronized (b) {
            uu6Var = c;
            if (uu6Var == null) {
                HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                handlerThread.start();
                uu6 uu6Var2 = new uu6(handlerThread.getLooper());
                c = uu6Var2;
                uu6Var = uu6Var2;
            }
        }
        return uu6Var;
    }

    public static Task h0(Callable callable) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        mke.a(1, new a15(callable, taskCompletionSource, (byte) 21));
        return taskCompletionSource.getTask();
    }

    @Override
    public final boolean A() {
        return true;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        ta2 ta2Var = (ta2) this.a;
        ta2Var.W(z, i, i2, 0L, false);
        ui7 ui7Var = ta2Var.o0;
        if (ui7Var != null) {
            ui7Var.g();
            ta2Var.o0 = null;
        }
    }

    @Override
    public final void C(String str) {
        nx0 nx0Var = (nx0) this.a;
        try {
            nx0Var.T = System.currentTimeMillis();
            nx0Var.v("qr_text_received", new JSONObject().put("data", str));
        } catch (JSONException e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final boolean D() {
        return true;
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final Paint.FontMetricsInt F() {
        return ((ud1) this.a).f.getEditText().getPaint().getFontMetricsInt();
    }

    @Override
    public final void G(nm6 nm6Var, long j, long j2, int i) {
        od8 od8Var = (od8) nm6Var;
        ja3 ja3Var = (ja3) this.a;
        hm6 hm6Var = new hm6(od8Var.a, od8Var.b, j);
        if (i != 0) {
            sjb sjbVar = od8Var.d;
            hm6Var.d = sjbVar.c;
            hm6Var.e = sjbVar.d;
            hm6Var.f = j2;
            hm6Var.g = sjbVar.b;
        }
        ja3Var.r.v(new im6(hm6Var), od8Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override
    public final float H() {
        return y40.d(9.66f, zh0.h(((rl1) this.a).X0), 0);
    }

    @Override
    public final int I() {
        rl1 rl1Var = (rl1) this.a;
        return rl1Var.Y0 + rl1Var.Z0;
    }

    @Override
    public final boolean J(View view) {
        return false;
    }

    @Override
    public final cod J0(View view, cod codVar) {
        boolean z;
        cod codVar2;
        int b2;
        int c2;
        boolean z2;
        int color;
        int d2 = codVar.d();
        cq cqVar = (cq) this.a;
        Context context = cqVar.e;
        int d3 = codVar.d();
        ActionBarContextView actionBarContextView = cqVar.H;
        int i = 8;
        if (actionBarContextView != null && (actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cqVar.H.getLayoutParams();
            boolean z3 = true;
            if (cqVar.H.isShown()) {
                if (cqVar.p0 == null) {
                    cqVar.p0 = new Rect();
                    cqVar.q0 = new Rect();
                }
                Rect rect = cqVar.p0;
                Rect rect2 = cqVar.q0;
                rect.set(codVar.b(), codVar.d(), codVar.c(), codVar.a());
                ViewGroup viewGroup = cqVar.N;
                Method method = z3d.a;
                if (method != null) {
                    try {
                        method.invoke(viewGroup, rect, rect2);
                    } catch (Exception e) {
                        Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e);
                    }
                }
                int i2 = rect.top;
                int i3 = rect.left;
                int i4 = rect.right;
                ViewGroup viewGroup2 = cqVar.N;
                WeakHashMap weakHashMap = c2d.a;
                cod a = v1d.a(viewGroup2);
                if (a == null) {
                    c2 = 0;
                    b2 = 0;
                } else {
                    b2 = a.b();
                    c2 = a.c();
                }
                if (marginLayoutParams.topMargin == i2 && marginLayoutParams.leftMargin == i3 && marginLayoutParams.rightMargin == i4) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i2;
                    marginLayoutParams.leftMargin = i3;
                    marginLayoutParams.rightMargin = i4;
                    z2 = true;
                }
                if (i2 > 0 && cqVar.P == null) {
                    View view2 = new View(context);
                    cqVar.P = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = b2;
                    layoutParams.rightMargin = c2;
                    cqVar.N.addView(cqVar.P, -1, layoutParams);
                } else {
                    View view3 = cqVar.P;
                    if (view3 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
                        int i5 = marginLayoutParams2.height;
                        int i6 = marginLayoutParams.topMargin;
                        if (i5 != i6 || marginLayoutParams2.leftMargin != b2 || marginLayoutParams2.rightMargin != c2) {
                            marginLayoutParams2.height = i6;
                            marginLayoutParams2.leftMargin = b2;
                            marginLayoutParams2.rightMargin = c2;
                            cqVar.P.setLayoutParams(marginLayoutParams2);
                        }
                    }
                }
                View view4 = cqVar.P;
                if (view4 == null) {
                    z3 = false;
                }
                if (z3 && view4.getVisibility() != 0) {
                    View view5 = cqVar.P;
                    if ((view5.getWindowSystemUiVisibility() & 8192) != 0) {
                        color = context.getColor(2131099654);
                    } else {
                        color = context.getColor(2131099653);
                    }
                    view5.setBackgroundColor(color);
                }
                if (!cqVar.U && z3) {
                    d3 = 0;
                }
                z = z3;
                z3 = z2;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z = false;
                z3 = false;
            }
            if (z3) {
                cqVar.H.setLayoutParams(marginLayoutParams);
            }
        } else {
            z = false;
        }
        View view6 = cqVar.P;
        if (view6 != null) {
            if (z) {
                i = 0;
            }
            view6.setVisibility(i);
        }
        if (d2 != d3) {
            codVar2 = codVar.f(codVar.b(), d3, codVar.c(), codVar.a());
        } else {
            codVar2 = codVar;
        }
        return c2d.i(view, codVar2);
    }

    @Override
    public final void L() {
        ((fe0) this.a).a.invalidate();
    }

    @Override
    public final boolean M(String str, ic1 ic1Var) {
        return false;
    }

    @Override
    public final String O0() {
        return ((nx0) this.a).m0;
    }

    @Override
    public final void P(View view, boolean z) {
        if (z == ((ChatAttachAlertPhotoLayout) this.a).c0 && (view instanceof mn8)) {
            mn8 mn8Var = (mn8) view;
            mn8Var.y.c(mn8Var);
        }
    }

    @Override
    public final boolean S() {
        return false;
    }

    @Override
    public final boolean U(int i) {
        p07 N = ((ChatAttachAlertPhotoLayout) this.a).V.N(i);
        if (N != null && ChatAttachAlertPhotoLayout.V1.containsKey(Integer.valueOf(N.C))) {
            return true;
        }
        return false;
    }

    @Override
    public final lm6 V(nm6 nm6Var, long j, long j2, IOException iOException, int i) {
        int size;
        int i2;
        lm6 lm6Var;
        wn6 wn6Var;
        od8 od8Var = (od8) nm6Var;
        ja3 ja3Var = (ja3) this.a;
        hm6 hm6Var = new hm6(od8Var.a, od8Var.b, j);
        sjb sjbVar = od8Var.d;
        hm6Var.d = sjbVar.c;
        hm6Var.e = sjbVar.d;
        hm6Var.f = j2;
        hm6Var.g = sjbVar.b;
        im6 im6Var = new im6(hm6Var);
        rd rdVar = new rd(iOException, i, (byte) 6);
        synchronized (ja3Var.u) {
            size = ja3Var.B.size();
            xu4 listIterator = ja3Var.B.listIterator(0);
            i2 = 0;
            while (listIterator.hasNext()) {
                Long l = (Long) ja3Var.A.get(((wn6) listIterator.next()).b);
                if (l != null && l.longValue() > j) {
                    i2++;
                }
            }
        }
        fm6 fm6Var = new fm6(false, size, i2, 1, 0);
        ja3Var.n.getClass();
        gm6 e = ewe.e(fm6Var, rdVar);
        if (e != null && e.a == 1) {
            Uri uri = od8Var.b.a;
            synchronized (ja3Var.u) {
                xu4 listIterator2 = ja3Var.B.listIterator(0);
                while (true) {
                    if (listIterator2.hasNext()) {
                        wn6Var = (wn6) listIterator2.next();
                        if (uri.equals(wn6Var.a)) {
                            break;
                        }
                    } else {
                        wn6Var = null;
                        break;
                    }
                }
                if (wn6Var != null) {
                    ja3Var.A.put(wn6Var.b, Long.valueOf(e.b + j));
                }
            }
            if (wn6Var != null) {
                ja3Var.I.postDelayed(ja3Var.w, 0L);
                ja3Var.r.t(im6Var, od8Var.c, iOException, true);
                ja3Var.n.getClass();
                return p97.y;
            }
        }
        ja3Var.n.getClass();
        long g = ewe.g(rdVar);
        if (g == -9223372036854775807L) {
            lm6Var = p97.H;
        } else {
            lm6Var = new lm6(0, g);
        }
        boolean a = lm6Var.a();
        ja3Var.r.t(im6Var, od8Var.c, iOException, !a);
        if (!a) {
            ja3Var.n.getClass();
        }
        return lm6Var;
    }

    @Override
    public final boolean V0(int i, View view) {
        return false;
    }

    @Override
    public final void W(int i, int i2, CharSequence charSequence, boolean z) {
        od1 od1Var = ((ud1) this.a).f;
        if (od1Var == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(od1Var.getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                m14.l(spannableStringBuilder, od1Var.getEditText().getPaint().getFontMetricsInt(), false);
            }
            od1Var.setText(spannableStringBuilder);
            od1Var.setSelection(i + charSequence.length());
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public v4 Y(int i) {
        return null;
    }

    public v4 Z(int i) {
        return null;
    }

    @Override
    public final void a(float f) {
        ll3 ll3Var = (ll3) this.a;
        kl3[] kl3VarArr = ll3Var.f;
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i != 0 || kl3VarArr[1].getVisibility() == 0) {
            if (ll3Var.r) {
                kl3 kl3Var = kl3VarArr[0];
                kl3Var.setTranslationX((-f) * kl3Var.getMeasuredWidth());
                kl3VarArr[1].setTranslationX(kl3VarArr[0].getMeasuredWidth() - (f * kl3VarArr[0].getMeasuredWidth()));
            } else {
                kl3 kl3Var2 = kl3VarArr[0];
                kl3Var2.setTranslationX(kl3Var2.getMeasuredWidth() * f);
                kl3VarArr[1].setTranslationX((f * kl3VarArr[0].getMeasuredWidth()) - kl3VarArr[0].getMeasuredWidth());
            }
            if (i == 0) {
                kl3 kl3Var3 = kl3VarArr[0];
                kl3VarArr[0] = kl3VarArr[1];
                kl3VarArr[1] = kl3Var3;
                kl3Var3.setVisibility(8);
            }
        }
    }

    public final aib a0() {
        Object objectVolatile = ey.a.getObjectVolatile((cib) this.a, cib.e);
        if (objectVolatile == x1e.a) {
            objectVolatile = null;
        }
        return (aib) objectVolatile;
    }

    @Override
    public final boolean b0(float f, float f2) {
        return ((uo3) this.a).i0.isInPreviewMode();
    }

    @Override
    public final void d(int i, boolean z) {
        boolean z2;
        ll3 ll3Var = (ll3) this.a;
        kl3[] kl3VarArr = ll3Var.f;
        if (kl3VarArr[0].f == i) {
            return;
        }
        if (i == ll3Var.e.getFirstTabId()) {
            z2 = true;
        } else {
            z2 = false;
        }
        ll3Var.x = z2;
        kl3 kl3Var = kl3VarArr[1];
        kl3Var.f = i;
        kl3Var.setVisibility(0);
        ll3Var.y0(true);
        ll3Var.r = z;
    }

    @Override
    public final boolean d0(View view, float f, float f2) {
        return false;
    }

    public boolean e0(int i, int i2, Bundle bundle) {
        return false;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        ug7 messageObject;
        ci1 ci1Var = (ci1) this.a;
        HashSet hashSet = ci1Var.u0;
        if ((view instanceof hn1) && (messageObject = ((hn1) view).getMessageObject()) != null) {
            long j = messageObject.J0;
            if (j != -1) {
                if (hashSet.contains(Long.valueOf(j))) {
                    hashSet.remove(Long.valueOf(messageObject.J0));
                } else {
                    hashSet.add(Long.valueOf(messageObject.J0));
                }
                ci1Var.i1(true);
                ci1Var.W0();
                ci1Var.I.f();
                return;
            }
        }
        ci1Var.U0(view, f, f2);
    }

    public final JSONObject f0() {
        FileInputStream fileInputStream;
        JSONObject jSONObject;
        FileInputStream fileInputStream2 = null;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Checking for cached settings...", null);
        }
        try {
            File file = (File) this.a;
            if (file.exists()) {
                fileInputStream = new FileInputStream(file);
                try {
                    try {
                        jSONObject = new JSONObject(yq2.l(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e) {
                        e = e;
                        Log.e("FirebaseCrashlytics", "Failed to fetch cached settings", e);
                        yq2.b(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    yq2.b(fileInputStream2, "Error while closing settings cache file.");
                    throw th;
                }
            } else {
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Settings file does not exist.", null);
                }
                jSONObject = null;
            }
            yq2.b(fileInputStream2, "Error while closing settings cache file.");
            return jSONObject;
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            yq2.b(fileInputStream2, "Error while closing settings cache file.");
            throw th;
        }
    }

    @Override
    public final void finish() {
        Point point = cm.q;
        if (point.x > point.y) {
            ((bp3) this.a).finishPreviewFragment();
        }
    }

    @Override
    public final void g(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a;
        chatAttachAlertPhotoLayout.d0 = z ? (byte) 1 : (byte) 0;
        chatAttachAlertPhotoLayout.T.i1(true);
    }

    @Override
    public final int g0() {
        return 0;
    }

    @Override
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    public final void i0(defpackage.aib r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uu6.i0(aib):void");
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final boolean k(float f) {
        return false;
    }

    @Override
    public final void l(float f) {
        Point point = cm.q;
        if (point.x > point.y) {
            ((bp3) this.a).movePreviewFragment(f);
        }
    }

    @Override
    public final void n(boolean z, float f) {
        x6c x6cVar = (x6c) ((b11) this.a);
        int i = (int) (j6c.q * 100.0f);
        int i2 = (int) (f * 100.0f);
        j6c.q = f;
        if (i != i2) {
            ThemeActivity themeActivity = x6cVar.f.e;
            lm9 lm9Var = (lm9) themeActivity.b.N(themeActivity.j0);
            if (lm9Var != null) {
                ((r3c) lm9Var.a).setText(on6.a0("AutoNightBrightnessInfo", null, 2131753780, Integer.valueOf((int) (j6c.q * 100.0f))));
            }
            j6c.B(true);
        }
    }

    @Override
    public final void o(nm6 nm6Var, long j, long j2, boolean z) {
        ((ja3) this.a).x((od8) nm6Var, j, j2);
    }

    @Override
    public final void onDismiss() {
        nx0 nx0Var = (nx0) this.a;
        nx0Var.v("scan_qr_popup_closed", null);
        nx0Var.l0 = false;
    }

    @Override
    public final void p(boolean z) {
        Runnable runnable = ((rl1) this.a).V0;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final boolean r0() {
        return false;
    }

    @Override
    public final boolean t(int i) {
        if (((ChatAttachAlertPhotoLayout) this.a).V.d(i) == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final Task then(Object obj) {
        nsa nsaVar = (nsa) obj;
        o97 o97Var = (o97) this.a;
        if (nsaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings at app startup. Cannot send cached reports", null);
            return Tasks.forResult(null);
        }
        t23 t23Var = (t23) o97Var.b;
        o23 o23Var = t23.r;
        t23Var.h();
        t23Var.m.h((d43) t23Var.e.b, null);
        t23Var.q.trySetResult(null);
        return Tasks.forResult(null);
    }

    @Override
    public final void u(yk3 yk3Var) {
        ((bp3) this.a).k5(yk3Var);
    }

    @Override
    public final void v(float f, float f2) {
        ((ActionBarLayout) ((e) ((uo3) this.a).i0).parentLayout).o();
    }

    @Override
    public final void x(nm6 nm6Var, long j, long j2) {
        int size;
        long j3;
        od8 od8Var = (od8) nm6Var;
        ja3 ja3Var = (ja3) this.a;
        hm6 hm6Var = new hm6(od8Var.a, od8Var.b, j);
        sjb sjbVar = od8Var.d;
        hm6Var.d = sjbVar.c;
        hm6Var.e = sjbVar.d;
        hm6Var.f = j2;
        hm6Var.g = sjbVar.b;
        im6 im6Var = new im6(hm6Var);
        ja3Var.n.getClass();
        ja3Var.r.q(im6Var, od8Var.c);
        aa3 aa3Var = (aa3) od8Var.f;
        aa3 aa3Var2 = ja3Var.J;
        if (aa3Var2 == null) {
            size = 0;
        } else {
            size = aa3Var2.l.size();
        }
        long j4 = aa3Var.b(0).b;
        int i = 0;
        while (i < size && ja3Var.J.b(i).b < j4) {
            i++;
        }
        if (aa3Var.d) {
            if (size - i > aa3Var.l.size()) {
                v0e.g("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j5 = ja3Var.P;
                j3 = -9223372036854775807L;
                if (j5 != -9223372036854775807L && aa3Var.h * 1000 <= j5) {
                    v0e.g("DashMediaSource", "Loaded stale dynamic manifest: " + aa3Var.h + ", " + ja3Var.P);
                } else {
                    ja3Var.O = 0;
                }
            }
            int i2 = ja3Var.O;
            ja3Var.O = i2 + 1;
            if (i2 < ja3Var.n.f(od8Var.c)) {
                ja3Var.I.postDelayed(ja3Var.w, Math.min((ja3Var.O - 1) * 1000, 5000));
                return;
            }
            ja3Var.H = new IOException();
            return;
        }
        j3 = -9223372036854775807L;
        ja3Var.J = aa3Var;
        ja3Var.K &= aa3Var.d;
        ja3Var.L = j - j2;
        ja3Var.M = j;
        ja3Var.Q += i;
        Uri uri = od8Var.b.a;
        synchronized (ja3Var.u) {
            xu4 listIterator = ja3Var.B.listIterator(0);
            while (true) {
                if (!listIterator.hasNext()) {
                    break;
                } else if (uri.equals(((wn6) listIterator.next()).a)) {
                    if (!aa3Var.m.isEmpty()) {
                        ja3Var.B = aa3Var.m;
                    } else {
                        ja3Var.B = uz5.u(new wn6(aje.a(od8Var.d.c)));
                    }
                }
            }
        }
        aa3 aa3Var3 = ja3Var.J;
        if (aa3Var3.d && ja3Var.N == j3) {
            pa5 pa5Var = aa3Var3.i;
            if (pa5Var != null) {
                String str = pa5Var.b;
                if (!Objects.equals(str, "urn:mpeg:dash:utc:direct:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:direct:2012")) {
                    if (!Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
                        if (!Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
                            if (!Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
                                ja3Var.y(new IOException("Unsupported UTC timing scheme"));
                                return;
                            } else {
                                ja3Var.w();
                                return;
                            }
                        }
                        ja3Var.A(pa5Var, new Object());
                        return;
                    }
                    ja3Var.A(pa5Var, new Object());
                    return;
                }
                try {
                    ja3Var.N = ovc.a0(pa5Var.c) - ja3Var.M;
                    ja3Var.z(true);
                    return;
                } catch (md8 e) {
                    ja3Var.y(e);
                    return;
                }
            }
            ja3Var.w();
            return;
        }
        ja3Var.z(true);
    }

    @Override
    public final void z(View view, vk9 vk9Var, boolean z, boolean z2) {
        gh2 gh2Var = (gh2) this.a;
        gh2Var.a.Ab(null, gh2Var.e, gh2Var.b, view, 0.0f, 0.0f, vk9Var, false, z, z2, false);
        cm.f3(new og2(this, (byte) 1));
    }

    @Override
    public final void N() {
    }

    @Override
    public final void O() {
    }

    @Override
    public final void R() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void w() {
    }

    public void T(int i) {
    }

    @Override
    public final void X(String str) {
    }

    public void b(int i) {
    }

    @Override
    public final void i(boolean z) {
    }

    @Override
    public final void x1(pu7 pu7Var) {
    }

    @Override
    public final void m(float f, float f2) {
    }

    @Override
    public final void Q(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override
    public final void h(View view, float f, float f2) {
    }

    @Override
    public final void j0(View view, float f, float f2) {
    }

    @Override
    public final void r(View view, float f, float f2) {
    }

    @Override
    public final void s(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    @Override
    public final void y(View view, float f, float f2) {
    }

    public uu6(Looper looper) {
        Handler handler = new Handler(looper);
        Looper.getMainLooper();
        this.a = handler;
    }

    public uu6(Object obj) {
        this.a = obj;
    }

    public uu6(wk4 wk4Var) {
        this.a = new File((File) wk4Var.c, "com.crashlytics.settings.json");
    }

    public uu6(boolean z) {
        this.a = new AtomicBoolean(z);
    }

    public uu6(EditText editText) {
        this.a = new yk2(editText);
    }

    @Override
    public final void K(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
