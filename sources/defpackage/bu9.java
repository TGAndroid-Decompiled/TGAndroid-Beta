package defpackage;

import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.os.RemoteException;
import android.provider.Settings;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.Window;
import android.widget.TextView;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class bu9 implements vj, n77, tw0, w5a, dsa, p81, byb, sj1, n67, wa4, t2a, d63, hf6, d2a, m4a, wk2, qx7, vq4 {
    public static bu9 c;
    public static final cu9 d = new cu9(0, 0, 0, false, false);
    public static final Object e = new Object();
    public static volatile bu9 f;
    public final byte a;
    public Object b;

    public bu9(byte b) {
        this.a = b;
        switch (b) {
            case 20:
                this.b = new he9(jy4.l, (byte) 1);
                return;
            default:
                this.b = new fj2[dk.values().length];
                return;
        }
    }

    public static synchronized bu9 m() {
        bu9 bu9Var;
        synchronized (bu9.class) {
            bu9Var = c;
            if (bu9Var == null) {
                bu9Var = new bu9((byte) 0, false);
                c = bu9Var;
            }
        }
        return bu9Var;
    }

    public static bu9 t(Context context) {
        bu9 bu9Var;
        synchronized (e) {
            if (f == null) {
                Context applicationContext = context.getApplicationContext();
                bu9 bu9Var2 = new bu9((byte) 1, false);
                xp4 xp4Var = new xp4((byte) 9);
                xp4Var.b = applicationContext;
                xp4Var.c = applicationContext.getContentResolver();
                bu9Var2.b = xp4Var;
                f = bu9Var2;
            }
            bu9Var = f;
        }
        return bu9Var;
    }

    @Override
    public final void A(RectF rectF) {
        rectF.set(((vvc) this.b).T);
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        switch (this.a) {
            case 2:
                b1 b1Var = (b1) this.b;
                b1Var.h1(i, i2, z);
                b1Var.dismiss();
                return;
            default:
                ul.f3(new ne(this, i, (byte) 6), 50L);
                return;
        }
    }

    @Override
    public final qm6 C0() {
        return null;
    }

    public final void E(int i, Object obj, h1a h1aVar) {
        sm2 sm2Var = (sm2) this.b;
        sm2Var.A(i, 3);
        h1aVar.g((p3) obj, sm2Var.a);
        sm2Var.A(i, 4);
    }

    @Override
    public final void G0(int i, int i2, CharSequence charSequence, boolean z) {
        b32 b32Var = (b32) this.b;
        if (b32Var.j0() == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(b32Var.j0().getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                yx3.l(spannableStringBuilder, b32Var.j0().getEditText().getPaint().getFontMetricsInt(), false);
            }
            b32Var.j0().setText(spannableStringBuilder);
            b32Var.j0().setSelection(i + charSequence.length());
        } catch (Exception e2) {
            if4.g(e2, true);
        }
    }

    @Override
    public final View H() {
        return (vvc) this.b;
    }

    @Override
    public final void I(float f2, float f3) {
        ((ActionBarLayout) xl3.i1(((ql3) this.b).e0)).p();
    }

    @Override
    public final boolean I0(u67 u67Var) {
        switch (this.a) {
            case 3:
                d9 d9Var = (d9) this.b;
                if (u67Var != d9Var.c) {
                    y67 y67Var = ((rlb) u67Var).A;
                    n77 n77Var = d9Var.e;
                    if (n77Var != null) {
                        return n77Var.I0(u67Var);
                    }
                }
                return false;
            default:
                Window.Callback callback = ((tp) this.b).f.getCallback();
                if (callback != null) {
                    callback.onMenuOpened(108, u67Var);
                    return true;
                }
                return true;
        }
    }

    @Override
    public final void J(float f2, int i) {
        ma2 ma2Var = (ma2) this.b;
        ma2Var.c.setLayerType(0, null);
        if (f2 == 0.0f && !ma2Var.P) {
            ma2Var.c.setVisibility(4);
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                ma2Var.F.setFocusableInTouchMode(false);
            }
        }
        yt7.e().k(yt7.m1, 512);
    }

    @Override
    public final boolean Q0(float f2, float f3) {
        return ((ql3) this.b).e0.isInPreviewMode();
    }

    @Override
    public final boolean T0(View view, float f2, float f3) {
        return false;
    }

    @Override
    public final boolean U(int i, View view) {
        return false;
    }

    @Override
    public final qm6 V0() {
        return null;
    }

    @Override
    public final void W(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        gl4 gl4Var = (gl4) this.b;
        Handler handler = gl4Var.B0;
        lw3 lw3Var = gl4Var.C0;
        handler.removeCallbacks(lw3Var);
        TextView textView = gl4Var.H0;
        if (textView != null) {
            textView.setText(charSequence);
        }
        handler.postDelayed(lw3Var, 2000L);
    }

    @Override
    public final void X() {
        ((o53) this.b).d.invalidate();
    }

    @Override
    public final boolean X1() {
        return false;
    }

    @Override
    public final void a(float f2) {
        fi3 fi3Var = (fi3) this.b;
        ei3[] ei3VarArr = fi3Var.f;
        int i = (f2 > 1.0f ? 1 : (f2 == 1.0f ? 0 : -1));
        if (i != 0 || ei3VarArr[1].getVisibility() == 0) {
            if (fi3Var.r) {
                ei3 ei3Var = ei3VarArr[0];
                ei3Var.setTranslationX((-f2) * ei3Var.getMeasuredWidth());
                ei3VarArr[1].setTranslationX(ei3VarArr[0].getMeasuredWidth() - (f2 * ei3VarArr[0].getMeasuredWidth()));
            } else {
                ei3 ei3Var2 = ei3VarArr[0];
                ei3Var2.setTranslationX(ei3Var2.getMeasuredWidth() * f2);
                ei3VarArr[1].setTranslationX((f2 * ei3VarArr[0].getMeasuredWidth()) - ei3VarArr[0].getMeasuredWidth());
            }
            if (i == 0) {
                ei3 ei3Var3 = ei3VarArr[0];
                ei3VarArr[0] = ei3VarArr[1];
                ei3VarArr[1] = ei3Var3;
                ei3Var3.setVisibility(8);
            }
        }
    }

    @Override
    public final boolean b() {
        dj1 dj1Var = (dj1) this.b;
        if (dj1.n0(dj1Var) != null) {
            return dj1.o0(dj1Var).b();
        }
        return svb.I.o();
    }

    @Override
    public final void c(int i, boolean z) {
        boolean z2;
        fi3 fi3Var = (fi3) this.b;
        ei3[] ei3VarArr = fi3Var.f;
        if (ei3VarArr[0].f == i) {
            return;
        }
        if (i == fi3Var.e.getFirstTabId()) {
            z2 = true;
        } else {
            z2 = false;
        }
        fi3Var.x = z2;
        ei3 ei3Var = ei3VarArr[1];
        ei3Var.f = i;
        ei3Var.setVisibility(0);
        fi3Var.r0(true);
        fi3Var.r = z;
    }

    @Override
    public final void clear() {
        ((d81) this.b).i0();
    }

    @Override
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != null) {
            if (contentProviderClient instanceof AutoCloseable) {
                contentProviderClient.close();
            } else if (contentProviderClient instanceof ExecutorService) {
                a3.h((ExecutorService) contentProviderClient);
            } else {
                contentProviderClient.release();
            }
        }
    }

    @Override
    public final boolean d0() {
        return true;
    }

    @Override
    public final void e(u67 u67Var, boolean z) {
        switch (this.a) {
            case 3:
                if (u67Var instanceof rlb) {
                    ((rlb) u67Var).z.k().c(false);
                }
                n77 n77Var = ((d9) this.b).e;
                if (n77Var != null) {
                    n77Var.e(u67Var, z);
                    return;
                }
                return;
            default:
                ((tp) this.b).g(u67Var);
                return;
        }
    }

    @Override
    public final void f() {
        m83 m83Var = (m83) this.b;
        m83Var.F.f();
        IOException iOException = m83Var.H;
        if (iOException == null) {
            return;
        }
        throw iOException;
    }

    @Override
    public final void finish() {
        Point point = ul.q;
        if (point.x > point.y) {
            ((xl3) this.b).finishPreviewFragment();
        }
    }

    @Override
    public final void g(x71 x71Var, g81 g81Var, boolean z) {
        HashSet hashSet;
        int i;
        d81 d81Var = (d81) this.b;
        if (x71Var != null) {
            if (d81Var.e0.j.size() <= 0 && !z) {
                if (d81Var.H > 0 && d81Var.getParentActivity() != null) {
                    x71Var.getClass();
                    h81 h81Var = new h81(true);
                    SparseArray sparseArray = x71Var.d;
                    Object obj = sparseArray.get(0);
                    ArrayList arrayList = h81Var.d;
                    if (obj != null) {
                        arrayList.addAll(((y71) sparseArray.get(0)).b);
                    }
                    if (sparseArray.get(1) != null) {
                        arrayList.addAll(((y71) sparseArray.get(1)).b);
                    }
                    Object obj2 = sparseArray.get(2);
                    ArrayList arrayList2 = h81Var.e;
                    if (obj2 != null) {
                        arrayList2.addAll(((y71) sparseArray.get(2)).b);
                    }
                    Object obj3 = sparseArray.get(3);
                    ArrayList arrayList3 = h81Var.f;
                    if (obj3 != null) {
                        arrayList3.addAll(((y71) sparseArray.get(3)).b);
                    }
                    Object obj4 = sparseArray.get(4);
                    ArrayList arrayList4 = h81Var.g;
                    if (obj4 != null) {
                        arrayList4.addAll(((y71) sparseArray.get(4)).b);
                    }
                    int i2 = 0;
                    while (true) {
                        int size = arrayList.size();
                        hashSet = h81Var.j;
                        if (i2 >= size) {
                            break;
                        }
                        hashSet.add((g81) arrayList.get(i2));
                        if (((g81) arrayList.get(i2)).d == 0) {
                            h81Var.r += ((g81) arrayList.get(i2)).c;
                            i = i2;
                        } else {
                            i = i2;
                            h81Var.s += ((g81) arrayList.get(i)).c;
                        }
                        i2 = i + 1;
                    }
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        hashSet.add((g81) arrayList2.get(i3));
                        h81Var.t += ((g81) arrayList2.get(i3)).c;
                    }
                    for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                        hashSet.add((g81) arrayList3.get(i4));
                        h81Var.u += ((g81) arrayList3.get(i4)).c;
                    }
                    for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                        hashSet.add((g81) arrayList4.get(i5));
                        h81Var.v += ((g81) arrayList4.get(i5)).c;
                    }
                    h81Var.m = true;
                    h81Var.n = true;
                    h81Var.o = true;
                    h81Var.p = true;
                    h81Var.q = true;
                    Collections.sort(arrayList, new va((byte) 14));
                    Collections.sort(arrayList2, new va((byte) 14));
                    Collections.sort(arrayList3, new va((byte) 14));
                    Collections.sort(arrayList4, new va((byte) 14));
                    Collections.sort(h81Var.h, new va((byte) 14));
                    hh3 hh3Var = new hh3(d81Var, x71Var, h81Var, new e27(d81Var, x71Var, (byte) 10));
                    d81Var.a0 = hh3Var;
                    d81Var.showDialog(hh3Var);
                    return;
                }
                return;
            }
            h81 h81Var2 = d81Var.e0;
            HashSet hashSet2 = h81Var2.j;
            HashSet hashSet3 = h81Var2.l;
            long j = x71Var.a;
            SparseArray sparseArray2 = x71Var.d;
            if (!hashSet3.contains(Long.valueOf(j))) {
                for (int i6 = 0; i6 < sparseArray2.size(); i6++) {
                    ArrayList arrayList5 = ((y71) sparseArray2.valueAt(i6)).b;
                    int size2 = arrayList5.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj5 = arrayList5.get(i7);
                        i7++;
                        g81 g81Var2 = (g81) obj5;
                        if (hashSet2.add(g81Var2)) {
                            h81Var2.k += g81Var2.c;
                        }
                    }
                }
            } else {
                for (int i8 = 0; i8 < sparseArray2.size(); i8++) {
                    ArrayList arrayList6 = ((y71) sparseArray2.valueAt(i8)).b;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj6 = arrayList6.get(i9);
                        i9++;
                        g81 g81Var3 = (g81) obj6;
                        if (hashSet2.remove(g81Var3)) {
                            h81Var2.k -= g81Var3.c;
                        }
                    }
                }
            }
            h81Var2.c();
            d81Var.N.e();
            d81Var.x0();
        } else if (g81Var != null) {
            d81Var.e0.i(g81Var);
            d81Var.N.e();
            d81Var.x0();
        }
    }

    @Override
    public final Paint.FontMetricsInt g0() {
        return ((b32) this.b).N1.getEditText().getPaint().getFontMetricsInt();
    }

    @Override
    public final CharSequence getContentDescription() {
        switch (this.a) {
            case 7:
                l30 l30Var = (l30) this.b;
                return fg6.a0("AccDescrPlayerDuration", null, 2131754801, fg6.G(l30Var.s2 / 60, "Minutes", new Object[0]) + ' ' + fg6.G(l30Var.s2 % 60, "Seconds", new Object[0]), fg6.G(l30Var.t2 / 60, "Minutes", new Object[0]) + ' ' + fg6.G(l30Var.t2 % 60, "Seconds", new Object[0]));
            default:
                no4 no4Var = (no4) this.b;
                float f2 = no4Var.b;
                return String.valueOf(Math.round((no4Var.a.getProgress() * (no4Var.c - f2)) + f2));
        }
    }

    @Override
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final int h0() {
        byte b = this.a;
        return 0;
    }

    @Override
    public final void j(boolean z) {
        dj1 dj1Var = (dj1) this.b;
        if (dj1.p0(dj1Var) instanceof cj1) {
            dj1 dj1Var2 = ((cj1) dj1.q0(dj1Var)).a;
            dj1Var2.K = !dj1Var2.K;
            dj1Var2.k1();
            dj1Var2.g1(false);
        }
        dj1Var.b1(b(), false);
        dj1Var.g1(false);
    }

    public final defpackage.zb3 k(defpackage.dl4 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bu9.k(dl4):zb3");
    }

    @Override
    public final float l0() {
        return f10.d(9.66f, hh0.h(eu0.Z((eu0) this.b).b), 0);
    }

    @Override
    public final void n(boolean z, float f2) {
        switch (this.a) {
            case 7:
                if (z) {
                    MediaController.z().k0(MediaController.z().v0, f2);
                }
                k97 k97Var = MediaController.z().v0;
                if (k97Var != null && k97Var.J3()) {
                    ((l30) this.b).R0(k97Var, false);
                    return;
                }
                return;
            default:
                no4 no4Var = (no4) this.b;
                float f3 = no4Var.b;
                float A = xg4.A(no4Var.c, f3, f2, f3);
                no4Var.d = A;
                if (z) {
                    ko koVar = no4Var.e;
                    koVar.getClass();
                    koVar.b(null, A);
                }
                no4Var.invalidate();
                return;
        }
    }

    @Override
    public final void o(float f2) {
        Point point = ul.q;
        if (point.x > point.y) {
            ((xl3) this.b).movePreviewFragment(f2);
        }
    }

    @Override
    public final void p(int i) {
        ul.e3(new ge2(this, (byte) 5));
    }

    @Override
    public final int p0() {
        return eu0.a0((eu0) this.b).d;
    }

    @Override
    public final void q(int i, float f2, float f3, xa4 xa4Var) {
        ((ma2) this.b).j0(f2);
    }

    @Override
    public final void s() {
        d81 d81Var = (d81) this.b;
        h81 h81Var = d81Var.e0;
        if (h81Var != null && h81Var.j.size() > 0) {
            d81Var.e0.d();
            p71 p71Var = d81Var.N;
            if (p71Var != null) {
                p71Var.f(false);
                d81Var.N.e();
            }
        }
    }

    @Override
    public final boolean s1(int i) {
        return true;
    }

    @Override
    public final void u(boolean z) {
        ((vvc) this.b).setLanguagePillHidden(z);
    }

    public final boolean v(f37 f37Var) {
        xp4 xp4Var = (xp4) this.b;
        i37 i37Var = f37Var.a;
        xp4Var.getClass();
        int i = i37Var.c;
        String str = i37Var.a;
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 != 23 || !str.equals("android.media.session.MediaController")) {
                ApplicationInfo applicationInfo = ((Context) xp4Var.b).getPackageManager().getApplicationInfo(str, 0);
                if (applicationInfo != null) {
                    if (i2 < 28) {
                        i = applicationInfo.uid;
                    }
                    if (i != 1000 && i != Process.myUid() && !xp4Var.y(i37Var, "android.permission.STATUS_BAR_SERVICE") && !xp4Var.y(i37Var, "android.permission.MEDIA_CONTENT_CONTROL")) {
                        String string = Settings.Secure.getString((ContentResolver) xp4Var.c, "enabled_notification_listeners");
                        if (string != null) {
                            for (String str2 : string.split(":")) {
                                ComponentName unflattenFromString = ComponentName.unflattenFromString(str2);
                                if (unflattenFromString != null && unflattenFromString.getPackageName().equals(str)) {
                                    return true;
                                }
                            }
                        }
                    } else {
                        return true;
                    }
                }
                return false;
            }
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            vnd.b("MediaSessionManager", "Package " + str + " doesn't exist");
            return false;
        }
    }

    @Override
    public final void w(sh3 sh3Var) {
        ((xl3) this.b).c5(sh3Var);
    }

    @Override
    public final void x() {
        byte b = this.a;
    }

    @Override
    public final void y(boolean z) {
        in0 in0Var = ((eu0) this.b).s;
        if (in0Var != null) {
            in0Var.a(z, true);
        }
    }

    @Override
    public final Cursor z(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient == null) {
            return null;
        }
        try {
            return contentProviderClient.query(uri, strArr, "query = ?", strArr2, null, null);
        } catch (RemoteException e2) {
            Log.w("FontsProvider", "Unable to query the content provider", e2);
            return null;
        }
    }

    private final void C() {
    }

    private final void D() {
    }

    @Override
    public final void F0() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void dismiss() {
    }

    @Override
    public final void o0() {
    }

    @Override
    public final void w0() {
    }

    @Override
    public final void M0(String str) {
    }

    @Override
    public final void W1(ArrayList arrayList) {
    }

    @Override
    public final void j0(boolean z) {
    }

    @Override
    public final void z0(boolean z) {
    }

    public bu9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public bu9(sm2 sm2Var) {
        this.a = (byte) 17;
        Charset charset = yv5.a;
        this.b = sm2Var;
        sm2Var.a = this;
    }

    public bu9(TextView textView) {
        this.a = (byte) 26;
        this.b = new h14(textView);
    }

    public bu9(byte b, boolean z) {
        this.a = b;
    }

    @Override
    public final void l(float f2, float f3) {
    }

    public bu9(Context context, Uri uri) {
        this.a = (byte) 29;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    @Override
    public final void G(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    @Override
    public final void i(View view, float f2, float f3) {
    }

    @Override
    public final void r(View view, float f2, float f3) {
    }

    @Override
    public final void u0(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override
    public final void z1(View view, float f2, float f3) {
    }
}
