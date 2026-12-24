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
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.ThemeActivity;
public class ew6 implements x78, rs, dk6, od1, cha, jf7, jo9, p3b, w36, yp9, cl, am9, SuccessContinuation, vja, tn6, fda, ofa, sn2 {
    public static ew6 c;
    public final Object a;
    public static final Object b = new Object();
    public static final egf d = new egf((byte) 1);

    public ew6(byte b2) {
        smf smfVar;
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
                this.a = new akb(ttc.b);
                return;
            default:
                try {
                    smfVar = (smf) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    smfVar = d;
                }
                smf[] smfVarArr = {egf.b, smfVar};
                ?? obj = new Object();
                obj.a = smfVarArr;
                Charset charset = ugf.a;
                this.a = obj;
                return;
        }
    }

    public static ew6 b0() {
        ew6 ew6Var;
        synchronized (b) {
            ew6Var = c;
            if (ew6Var == null) {
                HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                handlerThread.start();
                ew6 ew6Var2 = new ew6(handlerThread.getLooper());
                c = ew6Var2;
                ew6Var = ew6Var2;
            }
        }
        return ew6Var;
    }

    public static Task g0(Callable callable) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        ide.a(1, new f25(callable, taskCompletionSource, (byte) 21));
        return taskCompletionSource.getTask();
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final rqd A1(View view, rqd rqdVar) {
        boolean z;
        rqd rqdVar2;
        int b2;
        int c2;
        boolean z2;
        int color;
        int d2 = rqdVar.d();
        cr crVar = (cr) this.a;
        Context context = crVar.e;
        int d3 = rqdVar.d();
        ActionBarContextView actionBarContextView = crVar.H;
        int i = 8;
        if (actionBarContextView != null && (actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) crVar.H.getLayoutParams();
            boolean z3 = true;
            if (crVar.H.isShown()) {
                if (crVar.p0 == null) {
                    crVar.p0 = new Rect();
                    crVar.q0 = new Rect();
                }
                Rect rect = crVar.p0;
                Rect rect2 = crVar.q0;
                rect.set(rqdVar.b(), rqdVar.d(), rqdVar.c(), rqdVar.a());
                ViewGroup viewGroup = crVar.N;
                Method method = j6d.a;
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
                ViewGroup viewGroup2 = crVar.N;
                WeakHashMap weakHashMap = m4d.a;
                rqd a = f4d.a(viewGroup2);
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
                if (i2 > 0 && crVar.P == null) {
                    View view2 = new View(context);
                    crVar.P = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = b2;
                    layoutParams.rightMargin = c2;
                    crVar.N.addView(crVar.P, -1, layoutParams);
                } else {
                    View view3 = crVar.P;
                    if (view3 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
                        int i5 = marginLayoutParams2.height;
                        int i6 = marginLayoutParams.topMargin;
                        if (i5 != i6 || marginLayoutParams2.leftMargin != b2 || marginLayoutParams2.rightMargin != c2) {
                            marginLayoutParams2.height = i6;
                            marginLayoutParams2.leftMargin = b2;
                            marginLayoutParams2.rightMargin = c2;
                            crVar.P.setLayoutParams(marginLayoutParams2);
                        }
                    }
                }
                View view4 = crVar.P;
                if (view4 == null) {
                    z3 = false;
                }
                if (z3 && view4.getVisibility() != 0) {
                    View view5 = crVar.P;
                    if ((view5.getWindowSystemUiVisibility() & 8192) != 0) {
                        color = context.getColor(2131099654);
                    } else {
                        color = context.getColor(2131099653);
                    }
                    view5.setBackgroundColor(color);
                }
                if (!crVar.U && z3) {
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
                crVar.H.setLayoutParams(marginLayoutParams);
            }
        } else {
            z = false;
        }
        View view6 = crVar.P;
        if (view6 != null) {
            if (z) {
                i = 0;
            }
            view6.setVisibility(i);
        }
        if (d2 != d3) {
            rqdVar2 = rqdVar.f(rqdVar.b(), d3, rqdVar.c(), rqdVar.a());
        } else {
            rqdVar2 = rqdVar;
        }
        return m4d.i(view, rqdVar2);
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        qb2 qb2Var = (qb2) this.a;
        qb2Var.W(z, i, i2, 0L, false);
        fk7 fk7Var = qb2Var.o0;
        if (fk7Var != null) {
            fk7Var.g();
            qb2Var.o0 = null;
        }
    }

    @Override
    public final void C(String str) {
        my0 my0Var = (my0) this.a;
        try {
            my0Var.T = System.currentTimeMillis();
            my0Var.v("qr_text_received", new JSONObject().put("data", str));
        } catch (JSONException e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final boolean D() {
        return true;
    }

    @Override
    public final Paint.FontMetricsInt E() {
        return ((te1) this.a).f.getEditText().getPaint().getFontMetricsInt();
    }

    @Override
    public final void F(wn6 wn6Var, long j, long j2, int i) {
        df8 df8Var = (df8) wn6Var;
        nb3 nb3Var = (nb3) this.a;
        qn6 qn6Var = new qn6(df8Var.a, df8Var.b, j);
        if (i != 0) {
            qlb qlbVar = df8Var.d;
            qn6Var.d = qlbVar.c;
            qn6Var.e = qlbVar.d;
            qn6Var.f = j2;
            qn6Var.g = qlbVar.b;
        }
        nb3Var.r.v(new rn6(qn6Var), df8Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override
    public final boolean G(View view) {
        return false;
    }

    @Override
    public final void I() {
        ((ff0) this.a).a.invalidate();
    }

    @Override
    public final void K(cm3 cm3Var) {
        ((gq3) this.a).k5(cm3Var);
    }

    @Override
    public final boolean L(String str, hd1 hd1Var) {
        return false;
    }

    @Override
    public final float N() {
        return y50.d(9.66f, zi0.h(((pm1) this.a).X0), 0);
    }

    @Override
    public final void O(View view, boolean z) {
        if (z == ((ChatAttachAlertPhotoLayout) this.a).c0 && (view instanceof yo8)) {
            yo8 yo8Var = (yo8) view;
            yo8Var.y.c(yo8Var);
        }
    }

    @Override
    public final boolean Q() {
        return false;
    }

    @Override
    public final int R() {
        pm1 pm1Var = (pm1) this.a;
        return pm1Var.Y0 + pm1Var.Z0;
    }

    @Override
    public final boolean T(int i) {
        a27 N = ((ChatAttachAlertPhotoLayout) this.a).V.N(i);
        if (N != null && ChatAttachAlertPhotoLayout.V1.containsKey(Integer.valueOf(N.C))) {
            return true;
        }
        return false;
    }

    @Override
    public final un6 V(wn6 wn6Var, long j, long j2, IOException iOException, int i) {
        int size;
        int i2;
        un6 un6Var;
        fp6 fp6Var;
        df8 df8Var = (df8) wn6Var;
        nb3 nb3Var = (nb3) this.a;
        qn6 qn6Var = new qn6(df8Var.a, df8Var.b, j);
        qlb qlbVar = df8Var.d;
        qn6Var.d = qlbVar.c;
        qn6Var.e = qlbVar.d;
        qn6Var.f = j2;
        qn6Var.g = qlbVar.b;
        rn6 rn6Var = new rn6(qn6Var);
        re reVar = new re(iOException, i, (byte) 6);
        synchronized (nb3Var.u) {
            size = nb3Var.B.size();
            bw4 listIterator = nb3Var.B.listIterator(0);
            i2 = 0;
            while (listIterator.hasNext()) {
                Long l = (Long) nb3Var.A.get(((fp6) listIterator.next()).b);
                if (l != null && l.longValue() > j) {
                    i2++;
                }
            }
        }
        on6 on6Var = new on6(false, size, i2, 1, 0);
        nb3Var.n.getClass();
        pn6 d2 = sye.d(on6Var, reVar);
        if (d2 != null && d2.a == 1) {
            Uri uri = df8Var.b.a;
            synchronized (nb3Var.u) {
                bw4 listIterator2 = nb3Var.B.listIterator(0);
                while (true) {
                    if (listIterator2.hasNext()) {
                        fp6Var = (fp6) listIterator2.next();
                        if (uri.equals(fp6Var.a)) {
                            break;
                        }
                    } else {
                        fp6Var = null;
                        break;
                    }
                }
                if (fp6Var != null) {
                    nb3Var.A.put(fp6Var.b, Long.valueOf(d2.b + j));
                }
            }
            if (fp6Var != null) {
                nb3Var.I.postDelayed(nb3Var.w, 0L);
                nb3Var.r.t(rn6Var, df8Var.c, iOException, true);
                nb3Var.n.getClass();
                return bb7.y;
            }
        }
        nb3Var.n.getClass();
        long i3 = sye.i(reVar);
        if (i3 == -9223372036854775807L) {
            un6Var = bb7.H;
        } else {
            un6Var = new un6(0, i3);
        }
        boolean a = un6Var.a();
        nb3Var.r.t(rn6Var, df8Var.c, iOException, !a);
        if (!a) {
            nb3Var.n.getClass();
        }
        return un6Var;
    }

    @Override
    public final void W(int i, int i2, CharSequence charSequence, boolean z) {
        ne1 ne1Var = ((te1) this.a).f;
        if (ne1Var == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ne1Var.getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                u24.l(spannableStringBuilder, ne1Var.getEditText().getPaint().getFontMetricsInt(), false);
            }
            ne1Var.setText(spannableStringBuilder);
            ne1Var.setSelection(i + charSequence.length());
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public v4 Y(int i) {
        return null;
    }

    @Override
    public final boolean Y0(int i, View view) {
        return false;
    }

    public v4 Z(int i) {
        return null;
    }

    @Override
    public final void a(float f) {
        pm3 pm3Var = (pm3) this.a;
        om3[] om3VarArr = pm3Var.f;
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i != 0 || om3VarArr[1].getVisibility() == 0) {
            if (pm3Var.r) {
                om3 om3Var = om3VarArr[0];
                om3Var.setTranslationX((-f) * om3Var.getMeasuredWidth());
                om3VarArr[1].setTranslationX(om3VarArr[0].getMeasuredWidth() - (f * om3VarArr[0].getMeasuredWidth()));
            } else {
                om3 om3Var2 = om3VarArr[0];
                om3Var2.setTranslationX(om3Var2.getMeasuredWidth() * f);
                om3VarArr[1].setTranslationX((f * om3VarArr[0].getMeasuredWidth()) - om3VarArr[0].getMeasuredWidth());
            }
            if (i == 0) {
                om3 om3Var3 = om3VarArr[0];
                om3VarArr[0] = om3VarArr[1];
                om3VarArr[1] = om3Var3;
                om3Var3.setVisibility(8);
            }
        }
    }

    public final yjb a0() {
        Object objectVolatile = ez.a.getObjectVolatile((akb) this.a, akb.e);
        if (objectVolatile == l4e.a) {
            objectVolatile = null;
        }
        return (yjb) objectVolatile;
    }

    public boolean c0(int i, int i2, Bundle bundle) {
        return false;
    }

    @Override
    public final void d(int i, boolean z) {
        boolean z2;
        pm3 pm3Var = (pm3) this.a;
        om3[] om3VarArr = pm3Var.f;
        if (om3VarArr[0].f == i) {
            return;
        }
        if (i == pm3Var.e.getFirstTabId()) {
            z2 = true;
        } else {
            z2 = false;
        }
        pm3Var.x = z2;
        om3 om3Var = om3VarArr[1];
        om3Var.f = i;
        om3Var.setVisibility(0);
        pm3Var.z0(true);
        pm3Var.r = z;
    }

    public final JSONObject d0() {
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
                        jSONObject = new JSONObject(bs2.l(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e) {
                        e = e;
                        Log.e("FirebaseCrashlytics", "Failed to fetch cached settings", e);
                        bs2.b(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    bs2.b(fileInputStream2, "Error while closing settings cache file.");
                    throw th;
                }
            } else {
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Settings file does not exist.", null);
                }
                jSONObject = null;
            }
            bs2.b(fileInputStream2, "Error while closing settings cache file.");
            return jSONObject;
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            bs2.b(fileInputStream2, "Error while closing settings cache file.");
            throw th;
        }
    }

    @Override
    public final boolean e0(float f, float f2) {
        return ((zp3) this.a).i0.isInPreviewMode();
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        fi7 messageObject;
        aj1 aj1Var = (aj1) this.a;
        HashSet hashSet = aj1Var.u0;
        if ((view instanceof fo1) && (messageObject = ((fo1) view).getMessageObject()) != null) {
            long j = messageObject.J0;
            if (j != -1) {
                if (hashSet.contains(Long.valueOf(j))) {
                    hashSet.remove(Long.valueOf(messageObject.J0));
                } else {
                    hashSet.add(Long.valueOf(messageObject.J0));
                }
                aj1Var.i1(true);
                aj1Var.W0();
                aj1Var.I.f();
                return;
            }
        }
        aj1Var.U0(view, f, f2);
    }

    @Override
    public final int f0() {
        return 0;
    }

    @Override
    public final void finish() {
        Point point = cn.q;
        if (point.x > point.y) {
            ((gq3) this.a).finishPreviewFragment();
        }
    }

    @Override
    public final void g(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a;
        chatAttachAlertPhotoLayout.d0 = z ? (byte) 1 : (byte) 0;
        chatAttachAlertPhotoLayout.T.j1(true);
    }

    @Override
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    public final void h0(defpackage.yjb r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ew6.h0(yjb):void");
    }

    @Override
    public final boolean i0(View view, float f, float f2) {
        return false;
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
    public final void l(wn6 wn6Var, long j, long j2, boolean z) {
        ((nb3) this.a).x((df8) wn6Var, j, j2);
    }

    @Override
    public final void n(boolean z, float f) {
        y8c y8cVar = (y8c) ((b21) this.a);
        int i = (int) (l8c.q * 100.0f);
        int i2 = (int) (f * 100.0f);
        l8c.q = f;
        if (i != i2) {
            ThemeActivity themeActivity = y8cVar.f.e;
            eo9 eo9Var = (eo9) themeActivity.b.N(themeActivity.j0);
            if (eo9Var != null) {
                ((s5c) eo9Var.a).setText(xo6.a0("AutoNightBrightnessInfo", null, 2131753748, Integer.valueOf((int) (l8c.q * 100.0f))));
            }
            l8c.B(true);
        }
    }

    @Override
    public final void onDismiss() {
        my0 my0Var = (my0) this.a;
        my0Var.v("scan_qr_popup_closed", null);
        my0Var.l0 = false;
    }

    @Override
    public final boolean p(int i) {
        if (((ChatAttachAlertPhotoLayout) this.a).V.d(i) == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void r(float f) {
        Point point = cn.q;
        if (point.x > point.y) {
            ((gq3) this.a).movePreviewFragment(f);
        }
    }

    @Override
    public final void s(boolean z) {
        Runnable runnable = ((pm1) this.a).V0;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final Task then(Object obj) {
        eua euaVar = (eua) obj;
        bm2 bm2Var = (bm2) this.a;
        if (euaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings at app startup. Cannot send cached reports", null);
            return Tasks.forResult(null);
        }
        v33 v33Var = (v33) bm2Var.c;
        q33 q33Var = v33.r;
        v33Var.h();
        v33Var.m.h((g53) v33Var.e.b, null);
        v33Var.q.trySetResult(null);
        return Tasks.forResult(null);
    }

    @Override
    public final void u(wn6 wn6Var, long j, long j2) {
        int size;
        long j3;
        df8 df8Var = (df8) wn6Var;
        nb3 nb3Var = (nb3) this.a;
        qn6 qn6Var = new qn6(df8Var.a, df8Var.b, j);
        qlb qlbVar = df8Var.d;
        qn6Var.d = qlbVar.c;
        qn6Var.e = qlbVar.d;
        qn6Var.f = j2;
        qn6Var.g = qlbVar.b;
        rn6 rn6Var = new rn6(qn6Var);
        nb3Var.n.getClass();
        nb3Var.r.q(rn6Var, df8Var.c);
        eb3 eb3Var = (eb3) df8Var.f;
        eb3 eb3Var2 = nb3Var.J;
        if (eb3Var2 == null) {
            size = 0;
        } else {
            size = eb3Var2.l.size();
        }
        long j4 = eb3Var.b(0).b;
        int i = 0;
        while (i < size && nb3Var.J.b(i).b < j4) {
            i++;
        }
        if (eb3Var.d) {
            if (size - i > eb3Var.l.size()) {
                j3e.g("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j5 = nb3Var.P;
                j3 = -9223372036854775807L;
                if (j5 != -9223372036854775807L && eb3Var.h * 1000 <= j5) {
                    j3e.g("DashMediaSource", "Loaded stale dynamic manifest: " + eb3Var.h + ", " + nb3Var.P);
                } else {
                    nb3Var.O = 0;
                }
            }
            int i2 = nb3Var.O;
            nb3Var.O = i2 + 1;
            if (i2 < nb3Var.n.e(df8Var.c)) {
                nb3Var.I.postDelayed(nb3Var.w, Math.min((nb3Var.O - 1) * 1000, 5000));
                return;
            }
            nb3Var.H = new IOException();
            return;
        }
        j3 = -9223372036854775807L;
        nb3Var.J = eb3Var;
        nb3Var.K &= eb3Var.d;
        nb3Var.L = j - j2;
        nb3Var.M = j;
        nb3Var.Q += i;
        Uri uri = df8Var.b.a;
        synchronized (nb3Var.u) {
            bw4 listIterator = nb3Var.B.listIterator(0);
            while (true) {
                if (!listIterator.hasNext()) {
                    break;
                } else if (uri.equals(((fp6) listIterator.next()).a)) {
                    if (!eb3Var.m.isEmpty()) {
                        nb3Var.B = eb3Var.m;
                    } else {
                        nb3Var.B = b16.u(new fp6(qle.a(df8Var.d.c)));
                    }
                }
            }
        }
        eb3 eb3Var3 = nb3Var.J;
        if (eb3Var3.d && nb3Var.N == j3) {
            z53 z53Var = eb3Var3.i;
            if (z53Var != null) {
                String str = z53Var.b;
                if (!Objects.equals(str, "urn:mpeg:dash:utc:direct:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:direct:2012")) {
                    if (!Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
                        if (!Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
                            if (!Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
                                nb3Var.y(new IOException("Unsupported UTC timing scheme"));
                                return;
                            } else {
                                nb3Var.w();
                                return;
                            }
                        }
                        nb3Var.A(z53Var, new Object());
                        return;
                    }
                    nb3Var.A(z53Var, new Object());
                    return;
                }
                try {
                    nb3Var.N = ayc.a0(z53Var.c) - nb3Var.M;
                    nb3Var.z(true);
                    return;
                } catch (bf8 e) {
                    nb3Var.y(e);
                    return;
                }
            }
            nb3Var.w();
            return;
        }
        nb3Var.z(true);
    }

    @Override
    public final void v(float f, float f2) {
        ((ActionBarLayout) gq3.q1(((zp3) this.a).i0)).p();
    }

    @Override
    public final String w0() {
        return ((my0) this.a).m0;
    }

    @Override
    public final boolean x0() {
        return false;
    }

    @Override
    public final void y(View view, pm9 pm9Var, boolean z, boolean z2) {
        ji2 ji2Var = (ji2) this.a;
        ji2Var.a.Db(null, ji2Var.e, ji2Var.b, view, 0.0f, 0.0f, pm9Var, false, z, z2, false);
        cn.g3(new mg2(this, (byte) 3));
    }

    @Override
    public final boolean z() {
        return true;
    }

    @Override
    public final void M() {
    }

    @Override
    public final void P() {
    }

    @Override
    public final void U() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void o() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void K0(bw7 bw7Var) {
    }

    @Override
    public void S(int i) {
    }

    @Override
    public final void X(String str) {
    }

    @Override
    public void b(int i) {
    }

    @Override
    public final void i(boolean z) {
    }

    @Override
    public final void m(float f, float f2) {
    }

    @Override
    public final void J(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override
    public final void h(View view, float f, float f2) {
    }

    @Override
    public final void q(View view, float f, float f2) {
    }

    @Override
    public final void r0(View view, float f, float f2) {
    }

    @Override
    public final void t(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    @Override
    public final void x(View view, float f, float f2) {
    }

    public ew6(Looper looper) {
        Handler handler = new Handler(looper);
        Looper.getMainLooper();
        this.a = handler;
    }

    public ew6(Object obj) {
        this.a = obj;
    }

    public ew6(am4 am4Var) {
        this.a = new File((File) am4Var.c, "com.crashlytics.settings.json");
    }

    public ew6(boolean z) {
        this.a = new AtomicBoolean(z);
    }

    public ew6(EditText editText) {
        this.a = new ab7(editText);
    }

    @Override
    public final void H(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
