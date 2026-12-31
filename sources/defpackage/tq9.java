package defpackage;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Point;
import android.os.Build;
import android.os.Process;
import android.provider.Settings;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.view.View;
import android.view.Window;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.k;
import org.telegram.ui.l;
public final class tq9 implements qk, i67, aw0, ow7, cz9, mb1, u2a, j57, ot1, pg5, m12, gj4, SuccessContinuation, to4 {
    public static tq9 c;
    public static final uq9 d = new uq9(0, 0, 0, false, false);
    public static final Object e = new Object();
    public static volatile tq9 f;
    public final byte a;
    public Object b;

    public tq9(int i, int i2, int[] iArr) {
        this.a = (byte) 9;
        cv5[] cv5VarArr = new cv5[(iArr.length / 2) + 1];
        this.b = cv5VarArr;
        cv5 cv5Var = new cv5(i, i2);
        int i3 = 0;
        cv5VarArr[0] = cv5Var;
        while (i3 < iArr.length / 2) {
            int i4 = i3 + 1;
            int i5 = i3 << 1;
            ((cv5[]) this.b)[i4] = new cv5(iArr[i5], iArr[i5 + 1]);
            i3 = i4;
        }
    }

    public static synchronized tq9 g0() {
        tq9 tq9Var;
        synchronized (tq9.class) {
            tq9Var = c;
            if (tq9Var == null) {
                tq9Var = new tq9((byte) 0, false);
                c = tq9Var;
            }
        }
        return tq9Var;
    }

    public static tq9 i0(Context context) {
        tq9 tq9Var;
        synchronized (e) {
            if (f == null) {
                Context applicationContext = context.getApplicationContext();
                tq9 tq9Var2 = new tq9((byte) 1, false);
                oj3 oj3Var = new oj3((byte) 19, false);
                oj3Var.b = applicationContext;
                oj3Var.c = applicationContext.getContentResolver();
                tq9Var2.b = oj3Var;
                f = tq9Var2;
            }
            tq9Var = f;
        }
        return tq9Var;
    }

    public static tq9 m0(int i) {
        boolean z;
        Point point = pm.q;
        int i2 = (int) (point.x * 0.5f);
        int i3 = (int) (point.y * 0.5f);
        if (i2 == i3) {
            return new tq9(i2, i3, new int[0]);
        }
        if (i == 3) {
            return new tq9(i2, i3, new int[]{i3, i2});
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
            return new tq9(i2, i3, new int[0]);
        }
        return new tq9(i3, i2, new int[0]);
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        a1 a1Var = (a1) this.b;
        a1Var.i1(i, i2, z);
        a1Var.dismiss();
    }

    @Override
    public final void C(String str) {
        ww0 ww0Var = (ww0) this.b;
        try {
            ww0Var.T = System.currentTimeMillis();
            ww0Var.v("qr_text_received", new JSONObject().put("data", str));
        } catch (JSONException e2) {
            qe4.g(e2, true);
        }
    }

    @Override
    public final Paint.FontMetricsInt G() {
        switch (this.a) {
            case 15:
                return ((qc1) this.b).f.getEditText().getPaint().getFontMetricsInt();
            default:
                return ((s12) this.b).Q1.getEditText().getPaint().getFontMetricsInt();
        }
    }

    @Override
    public final boolean G1() {
        System.currentTimeMillis();
        return true;
    }

    @Override
    public final void H(z77 z77Var) {
        fp2 fp2Var = (fp2) this.b;
        fp2Var.s1.presentFragment(l1a.L(fp2Var.a, z77Var));
        fp2Var.dismiss();
    }

    @Override
    public final void I0(Object obj) {
        qe2 qe2Var = new qe2(obj, null, true, (byte) 3);
        we2 we2Var = (we2) this.b;
        qe2Var.a2 = we2Var.X1;
        qe2Var.p1(we2Var.t1.a());
        qe2Var.N1 = new se2(this, (byte) 1);
        we2Var.M0(qe2Var);
    }

    @Override
    public final void J(int i, boolean z) {
        ((k) this.b).g(i, z);
    }

    @Override
    public final void L(TLRPC.TL_document tL_document, String str, Object obj) {
        byte b = this.a;
    }

    @Override
    public final String O0() {
        return ((ww0) this.b).m0;
    }

    @Override
    public final boolean O1(int i, View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final boolean R() {
        return false;
    }

    @Override
    public final void S(pmb pmbVar, boolean z, int i) {
        byte b = this.a;
    }

    @Override
    public final void X(int i, int i2, CharSequence charSequence, boolean z) {
        switch (this.a) {
            case 15:
                lc1 lc1Var = ((qc1) this.b).f;
                if (lc1Var != null) {
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(lc1Var.getText());
                        spannableStringBuilder.replace(i, i2 + i, charSequence);
                        if (z) {
                            wx3.l(spannableStringBuilder, lc1Var.getEditText().getPaint().getFontMetricsInt(), false);
                        }
                        lc1Var.setText(spannableStringBuilder);
                        lc1Var.setSelection(i + charSequence.length());
                        return;
                    } catch (Exception e2) {
                        qe4.g(e2, true);
                        return;
                    }
                }
                return;
            default:
                s12 s12Var = (s12) this.b;
                if (s12Var.i0() != null) {
                    try {
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(s12Var.i0().getText());
                        spannableStringBuilder2.replace(i, i2 + i, charSequence);
                        if (z) {
                            wx3.l(spannableStringBuilder2, s12Var.i0().getEditText().getPaint().getFontMetricsInt(), false);
                        }
                        s12Var.i0().setText(spannableStringBuilder2);
                        s12Var.i0().setSelection(i + charSequence.length());
                        return;
                    } catch (Exception e3) {
                        qe4.g(e3, true);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void Y() {
        k kVar = (k) this.b;
        l lVar = kVar.P;
        if (lVar.y0[0] == kVar) {
            lVar.D();
        }
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void a(float f2) {
        byte b = this.a;
    }

    @Override
    public final boolean a0(String str, fb1 fb1Var) {
        return false;
    }

    @Override
    public final void b(int i, boolean z) {
        switch (this.a) {
            case 11:
                zp0 zp0Var = (zp0) ((i93) this.b).e;
                zp0Var.h0 = i;
                zp0Var.R0(true);
                return;
            default:
                sh1 sh1Var = ((qh1) this.b).f;
                sh1Var.H = i;
                sh1Var.d(true);
                return;
        }
    }

    @Override
    public final ft0 b0() {
        return null;
    }

    @Override
    public final void c0(String str) {
        byte b = this.a;
    }

    @Override
    public final void d(p57 p57Var, boolean z) {
        switch (this.a) {
            case 3:
                if (p57Var instanceof chb) {
                    ((chb) p57Var).z.k().c(false);
                }
                i67 i67Var = ((e9) this.b).e;
                if (i67Var != null) {
                    i67Var.d(p57Var, z);
                    return;
                }
                return;
            default:
                ((pq) this.b).h(p57Var);
                return;
        }
    }

    public final void d0(bi2 bi2Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.b;
        long[] jArr = bi2Var.e;
        if (jArr.length > 0 && !linkedHashMap.containsKey(Long.valueOf(jArr[0]))) {
            linkedHashMap.put(Long.valueOf(bi2Var.e[0]), bi2Var);
        }
    }

    @Override
    public final void e() {
        wx wxVar = ((k) this.b).P.O;
        if (wxVar != null) {
            wxVar.a(true);
        }
    }

    @Override
    public final void f() {
        byte b = this.a;
    }

    @Override
    public final boolean g(bj4 bj4Var) {
        return false;
    }

    @Override
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override
    public final void h(qg5 qg5Var, long j) {
        wa2 wa2Var = (wa2) this.b;
        wa2Var.k0(wa2Var.getMessagesController().O0(Long.valueOf(j)), qg5Var);
    }

    @Override
    public final int h0() {
        return 0;
    }

    public final boolean j0(h27 h27Var) {
        oj3 oj3Var = (oj3) this.b;
        k27 k27Var = h27Var.a;
        oj3Var.getClass();
        int i = k27Var.c;
        String str = k27Var.a;
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 != 23 || !str.equals("android.media.session.MediaController")) {
                ApplicationInfo applicationInfo = ((Context) oj3Var.b).getPackageManager().getApplicationInfo(str, 0);
                if (applicationInfo != null) {
                    if (i2 < 28) {
                        i = applicationInfo.uid;
                    }
                    if (i != 1000 && i != Process.myUid() && !oj3Var.n(k27Var, "android.permission.STATUS_BAR_SERVICE") && !oj3Var.n(k27Var, "android.permission.MEDIA_CONTENT_CONTROL")) {
                        String string = Settings.Secure.getString((ContentResolver) oj3Var.c, "enabled_notification_listeners");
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
            log.b("MediaSessionManager", "Package " + str + " doesn't exist");
            return false;
        }
    }

    public final bi2 k0() {
        boolean z;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (bi2 bi2Var : ((LinkedHashMap) this.b).values()) {
            arrayList.add(bi2Var.b);
            arrayList2.add(bi2Var.c);
            arrayList3.add(bi2Var.d);
            arrayList4.add(bi2Var.e);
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
        a7i.d(j, "the total number of elements (%s) in the arrays must fit in an int", z);
        int[] iArr3 = new int[i];
        int i2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, i2, iArr4.length);
            i2 += iArr4.length;
        }
        return new bi2(iArr3, g3i.a((long[][]) arrayList2.toArray(new long[arrayList2.size()])), g3i.a((long[][]) arrayList3.toArray(new long[arrayList3.size()])), g3i.a((long[][]) arrayList4.toArray(new long[arrayList4.size()])));
    }

    @Override
    public final boolean l0(p57 p57Var) {
        switch (this.a) {
            case 3:
                e9 e9Var = (e9) this.b;
                if (p57Var != e9Var.c) {
                    t57 t57Var = ((chb) p57Var).A;
                    i67 i67Var = e9Var.e;
                    if (i67Var != null) {
                        return i67Var.l0(p57Var);
                    }
                }
                return false;
            default:
                Window.Callback callback = ((pq) this.b).f.getCallback();
                if (callback != null) {
                    callback.onMenuOpened(108, p57Var);
                    return true;
                }
                return true;
        }
    }

    @Override
    public final void l1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        we2 we2Var = (we2) this.b;
        try {
            HashMap<Object, Object> selectedPhotos = we2Var.Q1.s1.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                ds6 ds6Var = (ds6) selectedPhotos.values().iterator().next();
                String str = ds6Var.h;
                if (str == null) {
                    str = ds6Var.I;
                }
                if (str != null) {
                    File B = le4.B(4);
                    File file = new File(B, Utilities.b.nextInt() + ".jpg");
                    Point f1 = pm.f1();
                    Bitmap H = sq5.H(str, null, (float) f1.x, (float) f1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                    qe2 qe2Var = new qe2(new h5g(file, file, ""), H, false, (byte) 2);
                    qe2Var.a2 = we2Var.X1;
                    qe2Var.q1(false, false, 0.2f);
                    qe2Var.p1(we2Var.t1.a());
                    qe2Var.N1 = new se2(this, (byte) 0);
                    we2Var.M0(qe2Var);
                }
            }
        } catch (Throwable th) {
            qe4.g(th, true);
        }
    }

    @Override
    public final void n(boolean z, float f2) {
        mve mveVar = (mve) ((j01) this.b);
        int i = (int) (ave.q * 100.0f);
        int i2 = (int) (f2 * 100.0f);
        ave.q = f2;
        if (i != i2) {
            ThemeActivity themeActivity = mveVar.f.e;
            bb9 bb9Var = (bb9) themeActivity.b.N(themeActivity.j0);
            if (bb9Var != null) {
                ((hse) bb9Var.a).setText(rf6.a0("AutoNightBrightnessInfo", null, 2131753748, Integer.valueOf((int) (ave.q * 100.0f))));
            }
            ave.B(true);
        }
    }

    @Override
    public final Object o(uo4 uo4Var, hx2 hx2Var) {
        Object o = ((oj3) this.b).o(new l83(uo4Var, (byte) 0), hx2Var);
        if (o == dy2.a) {
            return o;
        }
        return fgf.a;
    }

    @Override
    public final void onDismiss() {
        ww0 ww0Var = (ww0) this.b;
        ww0Var.v("scan_qr_popup_closed", null);
        ww0Var.l0 = false;
    }

    @Override
    public final String s(boolean z, boolean z2) {
        return "UNSUPPORTED";
    }

    @Override
    public final Task then(Object obj) {
        xea xeaVar = (xea) obj;
        fz2 fz2Var = ((dz2) this.b).e;
        if (xeaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
            return Tasks.forResult(null);
        }
        az2 az2Var = fz2.r;
        return Tasks.whenAll(fz2Var.h(), fz2Var.m.h((p03) fz2Var.e.b, null));
    }

    @Override
    public final boolean u() {
        return false;
    }

    public final JSONObject u0() {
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
                        jSONObject = new JSONObject(rn2.l(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e2) {
                        e = e2;
                        Log.e("FirebaseCrashlytics", "Failed to fetch cached settings", e);
                        rn2.b(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    rn2.b(fileInputStream2, "Error while closing settings cache file.");
                    throw th;
                }
            } else {
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Settings file does not exist.", null);
                }
                jSONObject = null;
            }
            rn2.b(fileInputStream2, "Error while closing settings cache file.");
            return jSONObject;
        } catch (Exception e3) {
            e = e3;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            rn2.b(fileInputStream2, "Error while closing settings cache file.");
            throw th;
        }
    }

    @Override
    public final void w(String str) {
        ((wu1) ((to0) this.b).c).Da(str, false);
    }

    @Override
    public final void x(o1 o1Var) {
        o1Var.run();
    }

    @Override
    public final void x0(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        tk0 tk0Var = (tk0) this.b;
        if (charSequence != null) {
            if (tk0Var.S()) {
                tk0Var.X(charSequence);
            }
            el0 el0Var = tk0Var.p0;
            hn7 hn7Var = el0Var.q;
            if (hn7Var == null) {
                hn7Var = new hn7();
                el0Var.q = hn7Var;
            }
            el0.f(hn7Var, null);
        }
    }

    @Override
    public final void z() {
        k kVar = (k) this.b;
        l lVar = kVar.P;
        wx wxVar = lVar.O;
        if (wxVar != null) {
            if (!wxVar.h) {
                wxVar.h = true;
                wxVar.release();
                wxVar.O.p();
            }
        } else if (lVar.y0[0] == kVar) {
            lVar.D();
        }
    }

    private final void q0() {
    }

    private final void r0() {
    }

    @Override
    public final void A0() {
    }

    @Override
    public final void O() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void k() {
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void y() {
    }

    private final void e0(String str) {
    }

    private final void f0(String str) {
    }

    private final void o0(float f2) {
    }

    private final void p0(float f2) {
    }

    @Override
    public final void D(boolean z) {
    }

    @Override
    public final void D1(sl7 sl7Var) {
    }

    @Override
    public final void F(int i) {
    }

    @Override
    public final void I(int i) {
    }

    @Override
    public final void K(boolean z) {
    }

    @Override
    public final void N(int i) {
    }

    @Override
    public final void P(boolean z) {
    }

    @Override
    public final void T(boolean z) {
    }

    @Override
    public final void U(int i) {
    }

    @Override
    public final void V(s8d s8dVar) {
    }

    @Override
    public final void W(boolean z) {
    }

    @Override
    public final void l(TLRPC.Document document) {
    }

    @Override
    public final void p(String str) {
    }

    @Override
    public final void q(ArrayList arrayList) {
    }

    @Override
    public final void v(boolean z) {
    }

    @Override
    public final void t(boolean z, boolean z2) {
    }

    public tq9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public tq9(xf4 xf4Var) {
        this.a = (byte) 14;
        this.b = new File((File) xf4Var.c, "com.crashlytics.settings.json");
    }

    public tq9(byte b, boolean z) {
        this.a = b;
    }

    public tq9(dz2 dz2Var, String str) {
        this.a = (byte) 25;
        this.b = dz2Var;
    }

    public tq9(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.b = new AtomicInteger(0);
                return;
            case 23:
                this.b = new LinkedHashMap();
                return;
            default:
                this.b = new e17[xk.values().length];
                return;
        }
    }

    private final void s0(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    private final void t0(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    private final void v0(pmb pmbVar, boolean z, int i) {
    }

    private final void w0(pmb pmbVar, boolean z, int i) {
    }

    @Override
    public final void Q(int i, int i2, boolean z) {
    }

    @Override
    public final void i(g2c g2cVar, String str, TLObject tLObject) {
    }

    @Override
    public final void m(z77 z77Var, View view, int i) {
    }

    @Override
    public final void r(s8d s8dVar, String str, ArrayList arrayList) {
    }

    @Override
    public final void E(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
    }

    @Override
    public final void K0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void M(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
    }
}
