package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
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
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.HashSet;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ThemeActivity;
public class al6 implements qu7, qq, fu7, l2a, ma1, e47, ga9, moa, dt5, hj, v79, SuccessContinuation, d5a, tc6, i09, wg4 {
    public static al6 d;
    public final byte a;
    public final Object b;
    public static final Object c = new Object();
    public static final xwe e = new xwe((byte) 1);

    public al6(byte b) {
        k3f k3fVar;
        this.a = b;
        switch (b) {
            case 2:
                if (Build.VERSION.SDK_INT >= 26) {
                    this.b = new w4(this);
                    return;
                } else {
                    this.b = new w4(this);
                    return;
                }
            case 23:
                this.b = new e4b(mcc.b);
                return;
            default:
                try {
                    k3fVar = (k3f) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    k3fVar = e;
                }
                k3f[] k3fVarArr = {xwe.b, k3fVar};
                ?? obj = new Object();
                obj.a = k3fVarArr;
                Charset charset = nxe.a;
                this.b = obj;
                return;
        }
    }

    public static al6 A(int i) {
        boolean z;
        Point point = hl.q;
        int i2 = (int) (point.x * 0.5f);
        int i3 = (int) (point.y * 0.5f);
        if (i2 == i3) {
            return new al6(i2, i3, new int[0]);
        }
        if (i == 3) {
            return new al6(i2, i3, new int[]{i3, i2});
        }
        boolean z2 = true;
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        if (i2 >= i3) {
            z2 = false;
        }
        if (z == z2) {
            return new al6(i2, i3, new int[0]);
        }
        return new al6(i3, i2, new int[0]);
    }

    public static Task F(Callable callable) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        irb.c(1, new avd(callable, taskCompletionSource, (byte) 18));
        return taskCompletionSource.getTask();
    }

    public static al6 u() {
        al6 al6Var;
        synchronized (c) {
            al6Var = d;
            if (al6Var == null) {
                HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                handlerThread.start();
                al6 al6Var2 = new al6(handlerThread.getLooper());
                d = al6Var2;
                al6Var = al6Var2;
            }
        }
        return al6Var;
    }

    @Override
    public final boolean C(String str, fa1 fa1Var) {
        return false;
    }

    public boolean D(int i, int i2, Bundle bundle) {
        return false;
    }

    public final JSONObject E() {
        FileInputStream fileInputStream;
        JSONObject jSONObject;
        FileInputStream fileInputStream2 = null;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Checking for cached settings...", null);
        }
        try {
            File file = (File) this.b;
            if (file.exists()) {
                fileInputStream = new FileInputStream(file);
                try {
                    try {
                        jSONObject = new JSONObject(tn2.l(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e2) {
                        e = e2;
                        Log.e("FirebaseCrashlytics", "Failed to fetch cached settings", e);
                        tn2.b(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    tn2.b(fileInputStream2, "Error while closing settings cache file.");
                    throw th;
                }
            } else {
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Settings file does not exist.", null);
                }
                jSONObject = null;
            }
            tn2.b(fileInputStream2, "Error while closing settings cache file.");
            return jSONObject;
        } catch (Exception e3) {
            e = e3;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            tn2.b(fileInputStream2, "Error while closing settings cache file.");
            throw th;
        }
    }

    public final void G(defpackage.c4b r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.al6.G(c4b):void");
    }

    @Override
    public final a7d O(View view, a7d a7dVar) {
        boolean z;
        a7d a7dVar2;
        int b;
        int c2;
        boolean z2;
        int color;
        int d2 = a7dVar.d();
        bp bpVar = (bp) this.b;
        Context context = bpVar.e;
        int d3 = a7dVar.d();
        ActionBarContextView actionBarContextView = bpVar.E;
        int i = 8;
        if (actionBarContextView != null && (actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bpVar.E.getLayoutParams();
            boolean z3 = true;
            if (bpVar.E.isShown()) {
                if (bpVar.m0 == null) {
                    bpVar.m0 = new Rect();
                    bpVar.n0 = new Rect();
                }
                Rect rect = bpVar.m0;
                Rect rect2 = bpVar.n0;
                rect.set(a7dVar.b(), a7dVar.d(), a7dVar.c(), a7dVar.a());
                ViewGroup viewGroup = bpVar.K;
                Method method = enc.a;
                if (method != null) {
                    try {
                        method.invoke(viewGroup, rect, rect2);
                    } catch (Exception e2) {
                        Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e2);
                    }
                }
                int i2 = rect.top;
                int i3 = rect.left;
                int i4 = rect.right;
                ViewGroup viewGroup2 = bpVar.K;
                WeakHashMap weakHashMap = hlc.a;
                a7d a = alc.a(viewGroup2);
                if (a == null) {
                    c2 = 0;
                    b = 0;
                } else {
                    b = a.b();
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
                if (i2 > 0 && bpVar.M == null) {
                    View view2 = new View(context);
                    bpVar.M = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = b;
                    layoutParams.rightMargin = c2;
                    bpVar.K.addView(bpVar.M, -1, layoutParams);
                } else {
                    View view3 = bpVar.M;
                    if (view3 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
                        int i5 = marginLayoutParams2.height;
                        int i6 = marginLayoutParams.topMargin;
                        if (i5 != i6 || marginLayoutParams2.leftMargin != b || marginLayoutParams2.rightMargin != c2) {
                            marginLayoutParams2.height = i6;
                            marginLayoutParams2.leftMargin = b;
                            marginLayoutParams2.rightMargin = c2;
                            bpVar.M.setLayoutParams(marginLayoutParams2);
                        }
                    }
                }
                View view4 = bpVar.M;
                if (view4 == null) {
                    z3 = false;
                }
                if (z3 && view4.getVisibility() != 0) {
                    View view5 = bpVar.M;
                    if ((view5.getWindowSystemUiVisibility() & 8192) != 0) {
                        color = context.getColor(2131099654);
                    } else {
                        color = context.getColor(2131099653);
                    }
                    view5.setBackgroundColor(color);
                }
                if (!bpVar.R && z3) {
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
                bpVar.E.setLayoutParams(marginLayoutParams);
            }
        } else {
            z = false;
        }
        View view6 = bpVar.M;
        if (view6 != null) {
            if (z) {
                i = 0;
            }
            view6.setVisibility(i);
        }
        if (d2 != d3) {
            a7dVar2 = a7dVar.f(a7dVar.b(), d3, a7dVar.c(), a7dVar.a());
        } else {
            a7dVar2 = a7dVar;
        }
        return hlc.i(view, a7dVar2);
    }

    @Override
    public final void R0(wc6 wc6Var, long j, long j2, int i) {
        n18 n18Var = (n18) wc6Var;
        u63 u63Var = (u63) this.b;
        qc6 qc6Var = new qc6(n18Var.a, n18Var.b, j);
        if (i != 0) {
            v5b v5bVar = n18Var.d;
            qc6Var.d = v5bVar.c;
            qc6Var.e = v5bVar.d;
            qc6Var.f = j2;
            qc6Var.g = v5bVar.b;
        }
        u63Var.r.v(new rc6(qc6Var), n18Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override
    public final void W0(int i, int i2, CharSequence charSequence, boolean z) {
        mb1 mb1Var = ((sb1) this.b).f;
        if (mb1Var == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(mb1Var.getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                bw3.l(spannableStringBuilder, mb1Var.getEditText().getPaint().getFontMetricsInt(), false);
            }
            mb1Var.setText(spannableStringBuilder);
            mb1Var.setSelection(i + charSequence.length());
        } catch (Exception e2) {
            ed4.g(e2, true);
        }
    }

    @Override
    public final void a(View view, k89 k89Var, boolean z, boolean z2) {
        ge2 ge2Var = (ge2) this.b;
        ge2Var.a.vb(null, ge2Var.e, ge2Var.b, view, 0.0f, 0.0f, k89Var, false, z, z2, false);
        hl.d3(new fe2(this, (byte) 0));
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final float c0() {
        return b00.d(9.66f, eg0.f(((kj1) this.b).U0), 0);
    }

    @Override
    public final uc6 c2(wc6 wc6Var, long j, long j2, IOException iOException, int i) {
        int size;
        int i2;
        uc6 uc6Var;
        fe6 fe6Var;
        n18 n18Var = (n18) wc6Var;
        u63 u63Var = (u63) this.b;
        qc6 qc6Var = new qc6(n18Var.a, n18Var.b, j);
        v5b v5bVar = n18Var.d;
        qc6Var.d = v5bVar.c;
        qc6Var.e = v5bVar.d;
        qc6Var.f = j2;
        qc6Var.g = v5bVar.b;
        rc6 rc6Var = new rc6(qc6Var);
        ed edVar = new ed(iOException, i, (byte) 8);
        synchronized (u63Var.u) {
            size = u63Var.B.size();
            qq5 listIterator = u63Var.B.listIterator(0);
            i2 = 0;
            while (listIterator.hasNext()) {
                Long l = (Long) u63Var.A.get(((fe6) listIterator.next()).b);
                if (l != null && l.longValue() > j) {
                    i2++;
                }
            }
        }
        oc6 oc6Var = new oc6(false, size, i2, 1, 0);
        u63Var.n.getClass();
        pc6 u3 = obf.u3(oc6Var, edVar);
        if (u3 != null && u3.a == 1) {
            Uri uri = n18Var.b.a;
            synchronized (u63Var.u) {
                qq5 listIterator2 = u63Var.B.listIterator(0);
                while (true) {
                    if (listIterator2.hasNext()) {
                        fe6Var = (fe6) listIterator2.next();
                        if (uri.equals(fe6Var.a)) {
                            break;
                        }
                    } else {
                        fe6Var = null;
                        break;
                    }
                }
                if (fe6Var != null) {
                    u63Var.A.put(fe6Var.b, Long.valueOf(u3.b + j));
                }
            }
            if (fe6Var != null) {
                u63Var.I.postDelayed(u63Var.w, 0L);
                u63Var.r.s(rc6Var, n18Var.c, iOException, true);
                u63Var.n.getClass();
                return wz6.y;
            }
        }
        u63Var.n.getClass();
        long w3 = obf.w3(edVar);
        if (w3 == -9223372036854775807L) {
            uc6Var = wz6.E;
        } else {
            uc6Var = new uc6(0, w3);
        }
        boolean a = uc6Var.a();
        u63Var.r.s(rc6Var, n18Var.c, iOException, !a);
        if (!a) {
            u63Var.n.getClass();
        }
        return uc6Var;
    }

    @Override
    public final ByteBuffer d() {
        wq6 wq6Var = (wq6) this.b;
        wq6Var.p.c();
        return (ByteBuffer) wq6Var.p.f;
    }

    @Override
    public final void d1(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                CharSequence charSequence = (CharSequence) obj;
                bj0 bj0Var = (bj0) obj2;
                if (charSequence != null) {
                    if (bj0Var.S()) {
                        bj0Var.X(charSequence);
                    }
                    mj0 mj0Var = bj0Var.m0;
                    cm7 cm7Var = mj0Var.q;
                    if (cm7Var == null) {
                        cm7Var = new cm7();
                        mj0Var.q = cm7Var;
                    }
                    mj0.f(cm7Var, null);
                    return;
                }
                return;
            default:
                fg3 fg3Var = (fg3) obj2;
                if (((n56) obj) != null && fg3Var.s0) {
                    oj4.g(fg3Var, " did not return a View from onCreateView() or this was called before onCreateView().", "Fragment ");
                    return;
                }
                return;
        }
    }

    @Override
    public final String e0() {
        return ((rv0) this.b).j0;
    }

    @Override
    public final void f0(wc6 wc6Var, long j, long j2) {
        int size;
        long j3;
        n18 n18Var = (n18) wc6Var;
        u63 u63Var = (u63) this.b;
        qc6 qc6Var = new qc6(n18Var.a, n18Var.b, j);
        v5b v5bVar = n18Var.d;
        qc6Var.d = v5bVar.c;
        qc6Var.e = v5bVar.d;
        qc6Var.f = j2;
        qc6Var.g = v5bVar.b;
        rc6 rc6Var = new rc6(qc6Var);
        u63Var.n.getClass();
        u63Var.r.p(rc6Var, n18Var.c);
        l63 l63Var = (l63) n18Var.f;
        l63 l63Var2 = u63Var.J;
        if (l63Var2 == null) {
            size = 0;
        } else {
            size = l63Var2.l.size();
        }
        long j4 = l63Var.b(0).b;
        int i = 0;
        while (i < size && u63Var.J.b(i).b < j4) {
            i++;
        }
        if (l63Var.d) {
            if (size - i > l63Var.l.size()) {
                xjd.f("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j5 = u63Var.P;
                j3 = -9223372036854775807L;
                if (j5 != -9223372036854775807L && l63Var.h * 1000 <= j5) {
                    xjd.f("DashMediaSource", "Loaded stale dynamic manifest: " + l63Var.h + ", " + u63Var.P);
                } else {
                    u63Var.O = 0;
                }
            }
            int i2 = u63Var.O;
            u63Var.O = i2 + 1;
            if (i2 < u63Var.n.v3(n18Var.c)) {
                u63Var.I.postDelayed(u63Var.w, Math.min((u63Var.O - 1) * 1000, 5000));
                return;
            }
            u63Var.H = new IOException();
            return;
        }
        j3 = -9223372036854775807L;
        u63Var.J = l63Var;
        u63Var.K &= l63Var.d;
        u63Var.L = j - j2;
        u63Var.M = j;
        u63Var.Q += i;
        Uri uri = n18Var.b.a;
        synchronized (u63Var.u) {
            qq5 listIterator = u63Var.B.listIterator(0);
            while (true) {
                if (!listIterator.hasNext()) {
                    break;
                } else if (uri.equals(((fe6) listIterator.next()).a)) {
                    if (!l63Var.m.isEmpty()) {
                        u63Var.B = l63Var.m;
                    } else {
                        u63Var.B = sq5.u(new fe6(w0e.a(n18Var.d.c)));
                    }
                }
            }
        }
        l63 l63Var3 = u63Var.J;
        if (l63Var3.d && u63Var.N == j3) {
            j5 j5Var = l63Var3.i;
            if (j5Var != null) {
                String str = j5Var.b;
                if (!Objects.equals(str, "urn:mpeg:dash:utc:direct:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:direct:2012")) {
                    if (!Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
                        if (!Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
                            if (!Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
                                u63Var.y(new IOException("Unsupported UTC timing scheme"));
                                return;
                            } else {
                                u63Var.w();
                                return;
                            }
                        }
                        u63Var.A(j5Var, new jnf((byte) 16));
                        return;
                    }
                    u63Var.A(j5Var, new Object());
                    return;
                }
                try {
                    u63Var.N = egc.W(j5Var.c) - u63Var.M;
                    u63Var.z(true);
                    return;
                } catch (l18 e2) {
                    u63Var.y(e2);
                    return;
                }
            }
            u63Var.w();
            return;
        }
        u63Var.z(true);
    }

    @Override
    public final boolean g() {
        return false;
    }

    @Override
    public final Object mo8get() {
        return new j54((k09) ((h44) this.b).b);
    }

    @Override
    public final float getBlurAngle() {
        return ((wq6) this.b).t;
    }

    @Override
    public final float getBlurExcludeBlurSize() {
        return ((wq6) this.b).s;
    }

    @Override
    public final PointF getBlurExcludePoint() {
        return ((wq6) this.b).r;
    }

    @Override
    public final float getBlurExcludeSize() {
        return ((wq6) this.b).q;
    }

    @Override
    public final int getBlurType() {
        return ((wq6) this.b).n;
    }

    @Override
    public final CharSequence getContentDescription() {
        switch (this.a) {
            case 9:
                return null;
            default:
                return " ";
        }
    }

    @Override
    public final float getContrastValue() {
        return b00.B(((wq6) this.b).d, 100.0f, 0.3f, 1.0f);
    }

    @Override
    public final float getEnhanceValue() {
        return ((wq6) this.b).a / 100.0f;
    }

    @Override
    public final float getExposureValue() {
        return ((wq6) this.b).c / 100.0f;
    }

    @Override
    public final float getFadeValue() {
        return ((wq6) this.b).g / 100.0f;
    }

    @Override
    public final float getGrainValue() {
        return (((wq6) this.b).m / 100.0f) * 0.04f;
    }

    @Override
    public final float getHighlightsValue() {
        return b00.z(((wq6) this.b).j, 0.75f, 100.0f, 100.0f);
    }

    @Override
    public final float getSaturationValue() {
        float f = ((wq6) this.b).f / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    @Override
    public final float getShadowsValue() {
        return b00.z(((wq6) this.b).k, 0.55f, 100.0f, 100.0f);
    }

    @Override
    public final float getSharpenValue() {
        return b00.B(((wq6) this.b).o, 100.0f, 0.6f, 0.11f);
    }

    @Override
    public final float getSoftenSkinValue() {
        return ((wq6) this.b).b / 100.0f;
    }

    @Override
    public final int getTintHighlightsColor() {
        return ((wq6) this.b).i;
    }

    @Override
    public final float getTintHighlightsIntensityValue() {
        if (((wq6) this.b).i == 0) {
            return 0.0f;
        }
        return 0.5f;
    }

    @Override
    public final int getTintShadowsColor() {
        return ((wq6) this.b).h;
    }

    @Override
    public final float getTintShadowsIntensityValue() {
        if (((wq6) this.b).h == 0) {
            return 0.0f;
        }
        return 0.5f;
    }

    @Override
    public final float getVignetteValue() {
        return ((wq6) this.b).l / 100.0f;
    }

    @Override
    public final float getWarmthValue() {
        return ((wq6) this.b).e / 100.0f;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        a77 messageObject;
        yf1 yf1Var = (yf1) this.b;
        HashSet hashSet = yf1Var.r0;
        if ((view instanceof fl1) && (messageObject = ((fl1) view).getMessageObject()) != null) {
            long j = messageObject.J0;
            if (j != -1) {
                if (hashSet.contains(Long.valueOf(j))) {
                    hashSet.remove(Long.valueOf(messageObject.J0));
                } else {
                    hashSet.add(Long.valueOf(messageObject.J0));
                }
                yf1Var.Z0(true);
                yf1Var.N0();
                yf1Var.F.f();
                return;
            }
        }
        yf1Var.L0(view, f, f2);
    }

    @Override
    public final int h0() {
        kj1 kj1Var = (kj1) this.b;
        return kj1Var.V0 + kj1Var.W0;
    }

    @Override
    public final boolean i() {
        return !((wq6) this.b).p.r();
    }

    @Override
    public final int i0() {
        byte b = this.a;
        return 0;
    }

    public v4 k(int i) {
        return null;
    }

    public v4 l(int i) {
        return null;
    }

    @Override
    public final void o(boolean z, float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                yk0.n1 = f;
                rqa rqaVar = ((yk0) obj).l1;
                rqaVar.L();
                rqaVar.M();
                return;
            default:
                ksb ksbVar = (ksb) ((dz0) obj);
                int i = (int) (xrb.q * 100.0f);
                int i2 = (int) (f * 100.0f);
                xrb.q = f;
                if (i != i2) {
                    ThemeActivity themeActivity = ksbVar.f.e;
                    ba9 ba9Var = (ba9) themeActivity.b.L(themeActivity.g0);
                    if (ba9Var != null) {
                        ((fpb) ba9Var.a).setText(xd6.a0("AutoNightBrightnessInfo", null, 2131753779, Integer.valueOf((int) (xrb.q * 100.0f))));
                    }
                    xrb.E(true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onDismiss() {
        rv0 rv0Var = (rv0) this.b;
        rv0Var.v("scan_qr_popup_closed", null);
        rv0Var.i0 = false;
    }

    public final c4b p() {
        Object objectVolatile = ex.a.getObjectVolatile((e4b) this.b, e4b.e);
        if (objectVolatile == zkd.a) {
            objectVolatile = null;
        }
        return (c4b) objectVolatile;
    }

    @Override
    public final Paint.FontMetricsInt p0() {
        return ((sb1) this.b).f.getEditText().getPaint().getFontMetricsInt();
    }

    @Override
    public final boolean q() {
        return false;
    }

    @Override
    public final boolean r(View view) {
        return false;
    }

    @Override
    public final void s(String str) {
        rv0 rv0Var = (rv0) this.b;
        try {
            rv0Var.Q = System.currentTimeMillis();
            rv0Var.v("qr_text_received", new JSONObject().put("data", str));
        } catch (JSONException e2) {
            ed4.g(e2, true);
        }
    }

    @Override
    public final void t(boolean z) {
        Runnable runnable = ((kj1) this.b).S0;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final Task then(Object obj) {
        afa afaVar = (afa) obj;
        vz6 vz6Var = (vz6) this.b;
        if (afaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings at app startup. Cannot send cached reports", null);
            return Tasks.forResult(null);
        }
        iz2 iz2Var = (iz2) vz6Var.c;
        dz2 dz2Var = iz2.r;
        iz2Var.h();
        iz2Var.m.h((s03) iz2Var.e.b, null);
        iz2Var.q.trySetResult(null);
        return Tasks.forResult(null);
    }

    @Override
    public final void w(wc6 wc6Var, long j, long j2, boolean z) {
        ((u63) this.b).x((n18) wc6Var, j, j2);
    }

    @Override
    public final void x() {
        switch (this.a) {
            case 9:
                ((yk0) this.b).l1.M();
                return;
            default:
                return;
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        c82 c82Var = (c82) this.b;
        c82Var.L(z, i, i2, 0L, false);
        z87 z87Var = c82Var.P;
        if (z87Var != null) {
            z87Var.g();
            c82Var.P = null;
        }
    }

    public final StringBuilder z() {
        y1 y1Var = (y1) this.b;
        if (y1Var instanceof f18) {
            StringBuilder sb = ((f18) y1Var).b.b;
            if (sb.length() != 0) {
                return sb;
            }
            return null;
        }
        return null;
    }

    private final void B() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void L0(qk7 qk7Var) {
    }

    @Override
    public void e(int i) {
    }

    @Override
    public final void e1(String str) {
    }

    @Override
    public void f(int i) {
    }

    @Override
    public final void B0(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override
    public final void m(View view, float f, float f2) {
    }

    @Override
    public final void v(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    public al6(Looper looper) {
        this.a = (byte) 0;
        Handler handler = new Handler(looper);
        Looper.getMainLooper();
        this.b = handler;
    }

    public al6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public al6(ie4 ie4Var) {
        this.a = (byte) 12;
        this.b = new File((File) ie4Var.c, "com.crashlytics.settings.json");
    }

    public al6(boolean z) {
        this.a = (byte) 5;
        this.b = new AtomicBoolean(z);
    }

    public al6(int i, int i2, int[] iArr) {
        this.a = (byte) 7;
        ot5[] ot5VarArr = new ot5[(iArr.length / 2) + 1];
        this.b = ot5VarArr;
        ot5 ot5Var = new ot5(i, i2);
        int i3 = 0;
        ot5VarArr[0] = ot5Var;
        while (i3 < iArr.length / 2) {
            int i4 = i3 + 1;
            int i5 = i3 << 1;
            ((ot5[]) this.b)[i4] = new ot5(iArr[i5], iArr[i5 + 1]);
            i3 = i4;
        }
    }

    public al6(EditText editText) {
        this.a = (byte) 27;
        this.b = new uh2(editText);
    }

    @Override
    public final void j(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
