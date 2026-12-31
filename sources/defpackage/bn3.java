package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.location.Location;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import com.google.android.gms.cast.MediaInfo;
import j$.util.DesugarCollections;
import java.io.EOFException;
import java.io.IOException;
import java.io.StringWriter;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class bn3 implements rz9, w19, ei4, vla, v19, u9, v86, qka, i38, dba, lx7, mb1, c09, sha {
    public final byte a;
    public Object b;

    public bn3(byte b) {
        this.a = b;
        switch (b) {
            case 12:
                return;
            case 16:
                this.b = Collections.newSetFromMap(new WeakHashMap());
                return;
            case 18:
                this.b = new LinkedHashMap(0, 0.75f, true);
                return;
            default:
                this.b = new SparseArray();
                return;
        }
    }

    public static lb6 j(Looper looper, Object obj, String str) {
        z6i.i(obj, "Listener must not be null");
        z6i.i(looper, "Looper must not be null");
        return new lb6(looper, obj, str);
    }

    @Override
    public final void B() {
        ((d57) this.b).Q();
    }

    @Override
    public final void C(String str) {
        String c = j4h.c(str);
        if (!TextUtils.isEmpty(c)) {
            gg7.w1(((kp7) this.b).a).e2().A(c, null, new un0((byte) 19));
        } else {
            pm.h3(new uj6((byte) 8));
        }
    }

    public final void D(long j) {
        long j2 = 0;
        while (j2 < j) {
            long skip = ((q61) this.b).skip(j - j2);
            if (skip > 0) {
                j2 += skip;
            } else {
                throw new EOFException();
            }
        }
    }

    public final void E(yw4 yw4Var, qw4 qw4Var) {
        boolean z;
        zv4 zv4Var;
        for (int size = ((SparseArray) this.b).size() - 1; size >= 0; size--) {
            rw4 rw4Var = (rw4) ((SparseArray) this.b).valueAt(size);
            zv4 zv4Var2 = rw4Var.a;
            zv4 c = yw4Var.c(zv4Var2.a, zv4Var2.c);
            if (c == null) {
                c = yw4Var.c(rw4Var.a.a, !zv4Var.c);
            }
            if (c == null) {
                if (!qw4Var.d(rw4Var.b)) {
                    ((SparseArray) this.b).removeAt(size);
                }
            } else if (c != rw4Var.a) {
                ds6 ds6Var = rw4Var.b;
                if (TextUtils.equals(ds6Var.I, c.e) && ds6Var.H == c.j && ds6Var.D == c.d) {
                    z = false;
                } else {
                    z = true;
                }
                ds6Var.B = c.b;
                ds6Var.D = c.d;
                ds6Var.I = c.e;
                ds6Var.J = c.f;
                ds6Var.E = c.g;
                ds6Var.F = c.h;
                ds6Var.G = c.i;
                ds6Var.H = c.j;
                if (z) {
                    synchronized (ds6Var) {
                        ds6Var.V = false;
                        ds6Var.W = false;
                        ds6Var.m = 0L;
                        ds6Var.P = 0L;
                        ds6Var.b = c.c;
                    }
                }
                rw4Var.a = c;
            } else {
                continue;
            }
        }
    }

    @Override
    public final boolean I() {
        ((xb8) this.b).C0();
        return true;
    }

    @Override
    public final String O0() {
        return null;
    }

    @Override
    public final void T() {
        byte b = this.a;
    }

    @Override
    public final bm6 V() {
        switch (this.a) {
            case 0:
                return null;
            default:
                return ((fh5) this.b).x.X1;
        }
    }

    @Override
    public final qbg V0(View view, qbg qbgVar) {
        w97 w97Var = (w97) this.b;
        ut5 J0 = pm.J0(qbgVar, false);
        w97Var.d = J0;
        w97Var.J.setPadding(J0.a, J0.b, J0.c, J0.d);
        w97Var.I.requestLayout();
        return qbg.b;
    }

    @Override
    public final void Z(Location location) {
        d57 d57Var = (d57) this.b;
        s8d s8dVar = d57Var.A0;
        if (s8dVar != null && s8dVar.bot_inline_geo) {
            d57Var.D0 = location;
            d57Var.T(true, s8dVar, d57Var.v0, "");
        }
    }

    @Override
    public final void a() {
        qw5 qw5Var = ((lw5) this.b).c;
        e eVar = qw5Var.N1;
        if (eVar instanceof zn6) {
            zn6 zn6Var = (zn6) eVar;
            kxb kxbVar = qw5Var.k1;
            i96 i96Var = new i96(1, zn6Var.n);
            i96Var.W = zn6Var.w0;
            i96Var.k0(kxbVar);
            zn6Var.presentFragment(i96Var);
        } else {
            i96 i96Var2 = new i96(1, qw5Var.Z1);
            i96Var2.k0(qw5Var.k1);
            i96Var2.W = new ej4(this, (byte) 10);
            qw5Var.N1.presentFragment(i96Var2);
        }
        qw5Var.dismiss();
    }

    @Override
    public final boolean a0(String str, fb1 fb1Var) {
        return false;
    }

    @Override
    public final ByteBuffer b() {
        fs6 fs6Var = (fs6) this.b;
        fs6Var.p.c();
        return (ByteBuffer) fs6Var.p.f;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final boolean e() {
        return !((fs6) this.b).p.r();
    }

    @Override
    public final rb9 f() {
        switch (this.a) {
            case 17:
                return ((vg6) this.b).U;
            default:
                return null;
        }
    }

    @Override
    public final iqb g() {
        byte b = this.a;
        return null;
    }

    @Override
    public final void g0() {
        int Y;
        boolean z;
        switch (this.a) {
            case 17:
                vg6 vg6Var = (vg6) this.b;
                og6 og6Var = vg6Var.U0;
                if (og6Var == null) {
                    Y = 0;
                } else {
                    Y = og6Var.Y(8);
                }
                vg6Var.V0.setText(rf6.G(Y, "LocationStories", new Object[0]));
                ng6 ng6Var = vg6Var.T;
                if (Y > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (ng6Var.d0 != z) {
                    ng6Var.d0 = z;
                    ng6Var.f();
                    vg6Var.U.C0(0, pm.M(200.0f), null);
                    return;
                }
                return;
            default:
                ((jq6) this.b).m0();
                return;
        }
    }

    @Override
    public final Object mo4get() {
        switch (this.a) {
            case 2:
                String packageName = ((Context) ((xt5) this.b).a).getPackageName();
                if (packageName == null) {
                    scg.i("Cannot return null from a non-@Nullable @Provides method");
                    return null;
                }
                return packageName;
            default:
                rk4 rk4Var = (rk4) ((v9) this.b).a;
                rk4Var.getClass();
                nda ndaVar = nda.a;
                return nda.a(rk4Var);
        }
    }

    @Override
    public final float getBlurAngle() {
        return ((fs6) this.b).t;
    }

    @Override
    public final float getBlurExcludeBlurSize() {
        return ((fs6) this.b).s;
    }

    @Override
    public final PointF getBlurExcludePoint() {
        return ((fs6) this.b).r;
    }

    @Override
    public final float getBlurExcludeSize() {
        return ((fs6) this.b).q;
    }

    @Override
    public final int getBlurType() {
        return ((fs6) this.b).n;
    }

    @Override
    public final float getContrastValue() {
        return c50.B(((fs6) this.b).d, 100.0f, 0.3f, 1.0f);
    }

    @Override
    public final float getEnhanceValue() {
        return ((fs6) this.b).a / 100.0f;
    }

    @Override
    public final float getExposureValue() {
        return ((fs6) this.b).c / 100.0f;
    }

    @Override
    public final float getFadeValue() {
        return ((fs6) this.b).g / 100.0f;
    }

    @Override
    public final float getGrainValue() {
        return (((fs6) this.b).m / 100.0f) * 0.04f;
    }

    @Override
    public final float getHighlightsValue() {
        return c50.A(((fs6) this.b).j, 0.75f, 100.0f, 100.0f);
    }

    @Override
    public final float getSaturationValue() {
        float f = ((fs6) this.b).f / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    @Override
    public final float getShadowsValue() {
        return c50.A(((fs6) this.b).k, 0.55f, 100.0f, 100.0f);
    }

    @Override
    public final float getSharpenValue() {
        return c50.B(((fs6) this.b).o, 100.0f, 0.6f, 0.11f);
    }

    @Override
    public final float getSoftenSkinValue() {
        return ((fs6) this.b).b / 100.0f;
    }

    @Override
    public final int getTintHighlightsColor() {
        return ((fs6) this.b).i;
    }

    @Override
    public final float getTintHighlightsIntensityValue() {
        if (((fs6) this.b).i == 0) {
            return 0.0f;
        }
        return 0.5f;
    }

    @Override
    public final int getTintShadowsColor() {
        return ((fs6) this.b).h;
    }

    @Override
    public final float getTintShadowsIntensityValue() {
        if (((fs6) this.b).h == 0) {
            return 0.0f;
        }
        return 0.5f;
    }

    @Override
    public final float getVignetteValue() {
        return ((fs6) this.b).l / 100.0f;
    }

    @Override
    public final float getWarmthValue() {
        return ((fs6) this.b).e / 100.0f;
    }

    public final vx6 h() {
        vx6 vx6Var = (vx6) this.b;
        if (vx6Var.a != null) {
            if (!Double.isNaN(vx6Var.d) && vx6Var.d < 0.0d) {
                qf6.j("startTime cannot be negative or NaN.");
                return null;
            } else if (!Double.isNaN(vx6Var.e)) {
                if (!Double.isNaN(vx6Var.f) && vx6Var.f >= 0.0d) {
                    return vx6Var;
                }
                qf6.j("preloadTime cannot be negative or Nan.");
                return null;
            } else {
                qf6.j("playbackDuration cannot be NaN.");
                return null;
            }
        }
        qf6.j("media cannot be null.");
        return null;
    }

    @Override
    public final boolean h0() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void i() {
        qw5 qw5Var = ((lw5) this.b).c;
        e eVar = qw5Var.N1;
        if (eVar instanceof zn6) {
            ((zn6) eVar).q0(qw5Var.k1);
        } else {
            ?? tLMethod = new TLMethod();
            tLMethod.link = qw5Var.k1.link;
            tLMethod.revoked = true;
            tLMethod.peer = gg7.w1(qw5Var.a).n1(-qw5Var.Z1);
            ConnectionsManager.getInstance(qw5Var.a).sendRequest(tLMethod, new kw5(this, (byte) 0));
        }
        qw5Var.dismiss();
    }

    @Override
    public final void k() {
        ((av7) this.b).a();
    }

    @Override
    public final boolean k1(int i) {
        switch (this.a) {
            case 0:
                if (i == ((e1a) this.b).h0) {
                    return true;
                }
                return false;
            default:
                return true;
        }
    }

    public final String m(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            h06 h06Var = (h06) this.b;
            n06 n06Var = new n06(stringWriter, h06Var.a, h06Var.b, h06Var.c, h06Var.d);
            n06Var.h(obj);
            n06Var.j();
            n06Var.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    @Override
    public final boolean n(ksb ksbVar, boolean z, boolean z2, View view) {
        byte b = this.a;
        return false;
    }

    public final ds6 o(zv4 zv4Var) {
        SparseArray sparseArray = (SparseArray) this.b;
        rw4 rw4Var = (rw4) sparseArray.get(zv4Var.a);
        if (rw4Var == null) {
            int i = zv4Var.b;
            int i2 = zv4Var.a;
            long j = zv4Var.d;
            String str = zv4Var.e;
            rw4Var = new rw4(zv4Var, new ds6(i, i2, zv4Var.f, zv4Var.g, zv4Var.h, zv4Var.i, j, zv4Var.j, str, zv4Var.c));
            sparseArray.put(i2, rw4Var);
        }
        return rw4Var.b;
    }

    @Override
    public final bm6 o0() {
        byte b = this.a;
        return null;
    }

    public final zv4 p(ds6 ds6Var) {
        rw4 rw4Var = (rw4) ((SparseArray) this.b).get(ds6Var.C);
        if (rw4Var != null && rw4Var.b == ds6Var) {
            return rw4Var.a;
        }
        return null;
    }

    @Override
    public final void p1(ArrayList arrayList) {
        boolean z;
        switch (this.a) {
            case 0:
                e1a e1aVar = (e1a) this.b;
                for (int i = 0; i < arrayList.size(); i++) {
                    e1aVar.N.add(((qz9) arrayList.get(i)).a);
                }
                nj3 nj3Var = e1aVar.Y;
                if (nj3Var != null) {
                    if (e1aVar.H0 > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    nj3Var.d(z, false);
                }
                e1aVar.f();
                return;
            default:
                return;
        }
    }

    public final void q() {
        xm7 xm7Var = (xm7) this.b;
        xm7Var.q = true;
        if (xm7Var.i.isEmpty()) {
            gf3 gf3Var = xm7Var.n;
            gf3Var.getClass();
            gf3Var.k();
            return;
        }
        xm7Var.b();
    }

    @Override
    public final void r(int i) {
        boolean z = true;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                e1a e1aVar = (e1a) this.b;
                e1aVar.H0--;
                e1aVar.i0 = i;
                if (e1aVar.j0 != i) {
                    e1aVar.s.clear();
                }
                if (e1aVar.k0 != i) {
                    e1aVar.M.clear();
                }
                e1aVar.R = true;
                nj3 nj3Var = e1aVar.Y;
                if (nj3Var != null) {
                    if (e1aVar.H0 > 0) {
                        z2 = true;
                    }
                    nj3Var.d(z2, true);
                }
                e1aVar.f();
                nj3 nj3Var2 = e1aVar.Y;
                if (nj3Var2 != null) {
                    nj3Var2.c();
                    return;
                }
                return;
            default:
                fh5 fh5Var = (fh5) this.b;
                gh5 gh5Var = fh5Var.x;
                if (i >= 0 && i == fh5Var.n && !fh5Var.h) {
                    int i2 = fh5Var.f - 1;
                    if (gh5Var.s1.getVisibility() != 0) {
                        z = false;
                    }
                    fh5Var.f();
                    if (fh5Var.f > i2) {
                        gh5Var.E0(i2);
                    }
                    if (!fh5Var.d.e() && gh5Var.m1.Z0()) {
                        gh5Var.s1.e(false, z);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void s() {
        qw5 qw5Var = ((lw5) this.b).c;
        e eVar = qw5Var.N1;
        if (eVar instanceof zn6) {
            ((zn6) eVar).l0(qw5Var.k1);
        } else {
            ?? tLMethod = new TLMethod();
            tLMethod.link = qw5Var.k1.link;
            tLMethod.peer = gg7.w1(qw5Var.a).n1(-qw5Var.Z1);
            ConnectionsManager.getInstance(qw5Var.a).sendRequest(tLMethod, new kw5(this, (byte) 1));
        }
        qw5Var.dismiss();
    }

    public final byte u() {
        int read = ((q61) this.b).read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    @Override
    public final void v(Object obj) {
        int i;
        Map map = (Map) obj;
        os4 os4Var = (os4) this.b;
        String[] strArr = (String[]) map.keySet().toArray(new String[0]);
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (((Boolean) arrayList.get(i2)).booleanValue()) {
                i = 0;
            } else {
                i = -1;
            }
            iArr[i2] = i;
        }
        ks4 ks4Var = (ks4) os4Var.F.pollFirst();
        if (ks4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
            return;
        }
        String str = ks4Var.a;
        if (os4Var.c.s(str) == null) {
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    public final int w() {
        return ((u() & 255) << 24) | ((u() & 255) << 16) | ((u() & 255) << 8) | (u() & 255);
    }

    @Override
    public final boolean x() {
        byte b = this.a;
        return true;
    }

    @Override
    public final void x1(float f) {
        nh8 nh8Var = (nh8) this.b;
        jc8.e(nh8Var.a).k("-1", f);
        nh8Var.e.setBrushSize(f);
    }

    public final int y() {
        return ((u() & Byte.MAX_VALUE) << 21) | ((u() & Byte.MAX_VALUE) << 14) | ((u() & Byte.MAX_VALUE) << 7) | (u() & Byte.MAX_VALUE);
    }

    private final void A() {
    }

    private final void z() {
    }

    @Override
    public final void F() {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void onDismiss() {
    }

    private final void t(ArrayList arrayList) {
    }

    @Override
    public final void D1(sl7 sl7Var) {
    }

    @Override
    public final void d(iv7 iv7Var) {
    }

    @Override
    public final float get() {
        nh8 nh8Var = (nh8) this.b;
        c21 currentBrush = nh8Var.e.getCurrentBrush();
        int i = nh8Var.a;
        if (currentBrush == null) {
            return jc8.e(i).i;
        }
        return jc8.e(i).f("-1", currentBrush.c());
    }

    public bn3(MediaInfo mediaInfo) {
        this.a = (byte) 22;
        vx6 vx6Var = new vx6(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.b = vx6Var;
        } else {
            qf6.j("media cannot be null.");
            throw null;
        }
    }

    public bn3(JSONObject jSONObject) {
        this.a = (byte) 22;
        this.b = new vx6(jSONObject);
    }

    public bn3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public bn3(TextView textView) {
        this.a = (byte) 1;
        this.b = new z04(textView);
    }

    public bn3(Context context, e17 e17Var) {
        this.a = (byte) 21;
        d17 d17Var = ((u07) e17Var.b).c;
        DesugarCollections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = new os6(context, d17Var);
        } else {
            this.b = new os6(context, d17Var);
        }
    }
}
