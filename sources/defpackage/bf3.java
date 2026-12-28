package defpackage;

import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.RemoteException;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.view.GestureDetector;
import android.view.View;
import android.widget.TextView;
import com.google.android.gms.cast.MediaInfo;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TreeMap;
import org.json.JSONObject;
public final class bf3 implements u3a, m59, pz7, ks4, s9, rff, eq5, lq5, obf, a68, kc4, l59, mr6, z6a, rfa, c08, ac1, q39, f74, qh8 {
    public final byte a;
    public Object b;

    public bf3(byte b) {
        this.a = b;
        switch (b) {
            case 13:
                this.b = new z68(10);
                return;
            case 18:
                this.b = new LinkedHashMap(0, 0.75f, true);
                return;
            default:
                this.b = new Object();
                return;
        }
    }

    public static void t(String str, TreeMap treeMap) {
        String[] split = str.split(":", 2);
        if (split.length < 2) {
            return;
        }
        String trim = split[0].trim();
        String trim2 = split[1].trim();
        List list = (List) treeMap.get(trim);
        if (list == null) {
            list = new ArrayList();
            treeMap.put(trim, list);
        }
        list.add(trim2);
    }

    @Override
    public final void A() {
        bjb bjbVar = (bjb) this.b;
        bjbVar.x0(null, true);
        if (bjbVar.q0) {
            xjb xjbVar = bjbVar.k2;
            xjbVar.g1.f.l();
            xjbVar.l0(-1, false, true);
            bjbVar.q0 = false;
        }
        bjbVar.I0(false);
    }

    @Override
    public final String B0() {
        return null;
    }

    @Override
    public final void D(String str) {
        String c = e21.c(str);
        if (!TextUtils.isEmpty(c)) {
            gj7.w1(((ls7) this.b).a).e2().a(c, null, new ao0((byte) 18));
        } else {
            nm.h3(new yt6((byte) 4));
        }
    }

    @Override
    public final void F1(ArrayList arrayList) {
        boolean z;
        i5a i5aVar = (i5a) this.b;
        for (int i = 0; i < arrayList.size(); i++) {
            i5aVar.N.add(((t3a) arrayList.get(i)).a);
        }
        dl3 dl3Var = i5aVar.Y;
        if (dl3Var != null) {
            if (i5aVar.H0 > 0) {
                z = true;
            } else {
                z = false;
            }
            dl3Var.e(z, false);
        }
        i5aVar.f();
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        ((wd6) this.b).c(f);
    }

    @Override
    public final void G0(java.lang.Object r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf3.G0(java.lang.Object):void");
    }

    @Override
    public final void K0(float f) {
        rk8 rk8Var = (rk8) this.b;
        nf8.e(rk8Var.u1).k(String.valueOf(n21.a.indexOf(rk8Var.A0.getCurrentBrush())), f);
        nob nobVar = rk8Var.p1;
        nobVar.c = f;
        rk8Var.o0(nobVar, null);
    }

    @Override
    public final xo6 L0() {
        return null;
    }

    @Override
    public final Cursor O(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient == null) {
            return null;
        }
        try {
            return contentProviderClient.query(uri, strArr, "query = ?", strArr2, null, null);
        } catch (RemoteException e) {
            Log.w("FontsProvider", "Unable to query the content provider", e);
            return null;
        }
    }

    @Override
    public final void P() {
        ((x77) this.b).Q();
    }

    @Override
    public final void Q(Location location) {
        x77 x77Var = (x77) this.b;
        qzc qzcVar = x77Var.A0;
        if (qzcVar != null && qzcVar.bot_inline_geo) {
            x77Var.D0 = location;
            x77Var.T(true, qzcVar, x77Var.v0, "");
        }
    }

    @Override
    public final boolean U(String str, tb1 tb1Var) {
        return false;
    }

    @Override
    public final void a0(float f, int i) {
        ((wd6) this.b).c(f);
    }

    @Override
    public final void b(int i, boolean z) {
        w45 w45Var = (w45) this.b;
        if (w45Var.k2 == i) {
            return;
        }
        w45Var.n2 = true;
        w45Var.k2 = i;
        w45Var.c2.g();
        w45Var.S1.O(true);
    }

    @Override
    public final boolean c() {
        return true;
    }

    @Override
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final Object e(Object obj, Object obj2) {
        return ((gx4) this.b).apply(obj2);
    }

    @Override
    public final n74 f0() {
        return ((bjb) this.b).n0;
    }

    @Override
    public final void g() {
        eg8 eg8Var = (eg8) this.b;
        int size = eg8Var.b.size();
        ub ubVar = eg8Var.W;
        if (size == 0) {
            ubVar.setPivotX(0.0f);
            eg8Var.W.setPivotY(0.0f);
            eg8Var.j0(false);
            return;
        }
        ubVar.invalidate();
        eg8Var.j0(true);
    }

    @Override
    public final int g0() {
        return 0;
    }

    @Override
    public final Object mo6get() {
        switch (this.a) {
            case 4:
                String packageName = ((Context) ((t9) this.b).a).getPackageName();
                if (packageName == null) {
                    i1g.h("Cannot return null from a non-@Nullable @Provides method");
                    return null;
                }
                return packageName;
            default:
                return new vh6((Context) ((yd3) this.b).b);
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        StringBuilder sb = new StringBuilder();
        n83 n83Var = (n83) this.b;
        sb.append((Object) n83Var.a.getText());
        sb.append(" ");
        sb.append((Object) n83Var.b.getText());
        return sb.toString();
    }

    @Override
    public final void h(Editable editable) {
        eg8 eg8Var = (eg8) this.b;
        zx3 zx3Var = eg8Var.S;
        eg8Var.a = editable;
        zx3Var.setText(editable);
    }

    @Override
    public final void k() {
        ((cy7) this.b).a();
    }

    @Override
    public final boolean l(int i) {
        return false;
    }

    @Override
    public final boolean l1(int i) {
        if (i == ((i5a) this.b).h0) {
            return true;
        }
        return false;
    }

    @Override
    public final void m(int i, boolean z, boolean z2) {
        eg8 eg8Var = (eg8) this.b;
        eg8Var.removeSelfFromStack();
        if (!z) {
            eg8Var.i0(eg8Var.b, eg8Var.c, z2, i);
        }
    }

    public final l07 n() {
        l07 l07Var = (l07) this.b;
        if (l07Var.a != null) {
            if (!Double.isNaN(l07Var.d) && l07Var.d < 0.0d) {
                ji6.l("startTime cannot be negative or NaN.");
                return null;
            } else if (!Double.isNaN(l07Var.e)) {
                if (!Double.isNaN(l07Var.f) && l07Var.f >= 0.0d) {
                    return l07Var;
                }
                ji6.l("preloadTime cannot be negative or Nan.");
                return null;
            } else {
                ji6.l("playbackDuration cannot be NaN.");
                return null;
            }
        }
        ji6.l("media cannot be null.");
        return null;
    }

    @Override
    public final void o(boolean r9, float r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf3.o(boolean, float):void");
    }

    public final float p(qm4 qm4Var, qm4 qm4Var2) {
        int i = (int) qm4Var.b;
        int i2 = (int) qm4Var2.b;
        float x = x((int) qm4Var.a, i, (int) qm4Var2.a, i2);
        float x2 = x((int) qm4Var2.a, i2, (int) qm4Var.a, i);
        if (Float.isNaN(x)) {
            return x2 / 7.0f;
        }
        if (Float.isNaN(x2)) {
            return x / 7.0f;
        }
        return (x + x2) / 14.0f;
    }

    @Override
    public final void q(int i) {
        boolean z;
        i5a i5aVar = (i5a) this.b;
        i5aVar.H0--;
        i5aVar.i0 = i;
        if (i5aVar.j0 != i) {
            i5aVar.s.clear();
        }
        if (i5aVar.k0 != i) {
            i5aVar.M.clear();
        }
        i5aVar.R = true;
        dl3 dl3Var = i5aVar.Y;
        if (dl3Var != null) {
            if (i5aVar.H0 > 0) {
                z = true;
            } else {
                z = false;
            }
            dl3Var.e(z, true);
        }
        i5aVar.f();
        dl3 dl3Var2 = i5aVar.Y;
        if (dl3Var2 != null) {
            dl3Var2.c();
        }
    }

    @Override
    public final g0g q1(View view, g0g g0gVar) {
        vc7 vc7Var = (vc7) this.b;
        dx5 J0 = nm.J0(g0gVar, false);
        vc7Var.d = J0;
        vc7Var.J.setPadding(J0.a, J0.b, J0.c, J0.d);
        vc7Var.I.requestLayout();
        return g0g.b;
    }

    public final defpackage.sk r(float r27, float r28, int r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf3.r(float, float, int, int):sk");
    }

    @Override
    public final xo6 r0() {
        return null;
    }

    public final void s() {
        xp7 xp7Var = (xp7) this.b;
        xp7Var.q = true;
        if (xp7Var.i.isEmpty()) {
            wg3 wg3Var = xp7Var.n;
            wg3Var.getClass();
            wg3Var.k();
            return;
        }
        xp7Var.b();
    }

    public final defpackage.jm7 u(defpackage.sd3 r17, defpackage.hs5 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf3.u(sd3, hs5, int):jm7");
    }

    @Override
    public final void v(Object obj) {
        r9 r9Var = (r9) obj;
        bv4 bv4Var = (bv4) this.b;
        xu4 xu4Var = (xu4) bv4Var.F.pollLast();
        if (xu4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = xu4Var.a;
        int i = xu4Var.b;
        zt4 n = bv4Var.c.n(str);
        if (n == null) {
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
            return;
        }
        n.x(i, r9Var.a, r9Var.b);
    }

    public final float w(int i, int i2, int i3, int i4) {
        boolean z;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z2;
        bf3 bf3Var;
        int i13;
        boolean z3 = true;
        if (Math.abs(i4 - i2) > Math.abs(i3 - i)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i6 = i;
            i5 = i2;
            i8 = i3;
            i7 = i4;
        } else {
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
        }
        int abs = Math.abs(i7 - i5);
        int abs2 = Math.abs(i8 - i6);
        int i14 = 2;
        int i15 = (-abs) / 2;
        int i16 = -1;
        if (i5 < i7) {
            i9 = 1;
        } else {
            i9 = -1;
        }
        if (i6 < i8) {
            i16 = 1;
        }
        int i17 = i7 + i9;
        int i18 = i5;
        int i19 = i6;
        int i20 = 0;
        while (true) {
            if (i18 != i17) {
                if (z) {
                    i12 = i18;
                    i11 = i19;
                } else {
                    i11 = i18;
                    i12 = i19;
                }
                boolean z4 = z;
                if (i20 == z3) {
                    z2 = z3;
                    i13 = abs;
                    bf3Var = this;
                } else {
                    z2 = false;
                    bf3Var = this;
                    i13 = abs;
                }
                if (z2 == ((ol0) bf3Var.b).b(i11, i12)) {
                    if (i20 == 2) {
                        return srh.b(i18, i19, i5, i6);
                    }
                    i20++;
                }
                i15 += abs2;
                if (i15 > 0) {
                    if (i19 == i8) {
                        i10 = 2;
                        break;
                    }
                    i19 += i16;
                    i15 -= i13;
                }
                i18 += i9;
                abs = i13;
                z = z4;
                z3 = true;
                i14 = 2;
            } else {
                i10 = i14;
                break;
            }
        }
        if (i20 == i10) {
            return srh.b(i17, i8, i5, i6);
        }
        return Float.NaN;
    }

    public final float x(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        ol0 ol0Var = (ol0) this.b;
        float w = w(i, i2, i3, i4);
        int i5 = i - (i3 - i);
        int i6 = 0;
        if (i5 < 0) {
            f = i / (i - i5);
            i5 = 0;
        } else {
            int i7 = ol0Var.a;
            if (i5 >= i7) {
                int i8 = i7 - 1;
                f = ((i7 - 1) - i) / (i5 - i);
                i5 = i8;
            } else {
                f = 1.0f;
            }
        }
        float f3 = i2;
        int i9 = (int) (f3 - ((i4 - i2) * f));
        if (i9 < 0) {
            f2 = f3 / (i2 - i9);
        } else {
            int i10 = ol0Var.b;
            if (i9 >= i10) {
                f2 = ((i10 - 1) - i2) / (i9 - i2);
                i6 = i10 - 1;
            } else {
                i6 = i9;
                f2 = 1.0f;
            }
        }
        return (w(i, i2, (int) (((i5 - i) * f2) + i), i6) + w) - 1.0f;
    }

    public final void z(cp5 cp5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list != null && (str = (String) list.get(0)) != null && str.length() != 0) {
            synchronized (((jwf) this.b).c) {
            }
            throw new n28(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), cp5Var);
        }
    }

    @Override
    public final void f() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void u0() {
    }

    @Override
    public final void y() {
    }

    @Override
    public final void N0(to7 to7Var) {
    }

    @Override
    public final void W(ArrayList arrayList) {
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void i(ky7 ky7Var) {
    }

    @Override
    public final float get() {
        rk8 rk8Var = (rk8) this.b;
        n21 currentBrush = rk8Var.A0.getCurrentBrush();
        int i = rk8Var.u1;
        if (currentBrush == null) {
            return nf8.e(i).i;
        }
        return nf8.e(i).f(String.valueOf(n21.a.indexOf(currentBrush)), currentBrush.c());
    }

    public bf3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public bf3(MediaInfo mediaInfo) {
        this.a = (byte) 22;
        l07 l07Var = new l07(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.b = l07Var;
        } else {
            ji6.l("media cannot be null.");
            throw null;
        }
    }

    public bf3(JSONObject jSONObject) {
        this.a = (byte) 22;
        this.b = new l07(jSONObject);
    }

    public bf3(byte b, boolean z) {
        this.a = b;
    }

    public bf3(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = (byte) 8;
        this.b = new GestureDetector(context, onGestureListener, null);
    }

    public bf3(TextView textView) {
        this.a = (byte) 3;
        this.b = new s24(textView);
    }

    public bf3(Context context, Uri uri) {
        this.a = (byte) 6;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public bf3(Context context, v37 v37Var) {
        this.a = (byte) 21;
        u37 u37Var = ((l37) v37Var.b).c;
        DesugarCollections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = new gv6(context, u37Var);
        } else {
            this.b = new gv6(context, u37Var);
        }
    }
}
