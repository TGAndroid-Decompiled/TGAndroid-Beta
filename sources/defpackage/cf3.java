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
public final class cf3 implements p5a, e79, v08, ls4, s9, ojf, gq5, nq5, kff, s78, lc4, d79, ts6, v8a, kha, t18, bc1, i59, g74, ij8 {
    public final byte a;
    public Object b;

    public cf3(byte b) {
        this.a = b;
        switch (b) {
            case 13:
                this.b = new r88(10);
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
        wkb wkbVar = (wkb) this.b;
        wkbVar.x0(null, true);
        if (wkbVar.q0) {
            rlb rlbVar = wkbVar.k2;
            rlbVar.g1.f.l();
            rlbVar.l0(-1, false, true);
            wkbVar.q0 = false;
        }
        wkbVar.I0(false);
    }

    @Override
    public final void D(String str) {
        String c = f21.c(str);
        if (!TextUtils.isEmpty(c)) {
            mk7.w1(((qt7) this.b).a).e2().a(c, null, new ao0((byte) 19));
        } else {
            nm.h3(new ln6((byte) 8));
        }
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        ((ae6) this.b).c(f);
    }

    @Override
    public final void G0(java.lang.Object r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cf3.G0(java.lang.Object):void");
    }

    @Override
    public final void H1(ArrayList arrayList) {
        boolean z;
        e7a e7aVar = (e7a) this.b;
        for (int i = 0; i < arrayList.size(); i++) {
            e7aVar.N.add(((o5a) arrayList.get(i)).a);
        }
        el3 el3Var = e7aVar.Y;
        if (el3Var != null) {
            if (e7aVar.H0 > 0) {
                z = true;
            } else {
                z = false;
            }
            el3Var.e(z, false);
        }
        e7aVar.f();
    }

    @Override
    public final void I0(float f) {
        jm8 jm8Var = (jm8) this.b;
        fh8.e(jm8Var.u1).k(String.valueOf(o21.a.indexOf(jm8Var.A0.getCurrentBrush())), f);
        vqb vqbVar = jm8Var.p1;
        vqbVar.c = f;
        jm8Var.o0(vqbVar, null);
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
        ((d97) this.b).Q();
    }

    @Override
    public final void Q(Location location) {
        d97 d97Var = (d97) this.b;
        k2d k2dVar = d97Var.A0;
        if (k2dVar != null && k2dVar.bot_inline_geo) {
            d97Var.D0 = location;
            d97Var.T(true, k2dVar, d97Var.v0, "");
        }
    }

    @Override
    public final boolean T(String str, ub1 ub1Var) {
        return false;
    }

    @Override
    public final void V(float f, int i) {
        ((ae6) this.b).c(f);
    }

    @Override
    public final sp6 X0() {
        return null;
    }

    @Override
    public final void b(int i, boolean z) {
        x45 x45Var = (x45) this.b;
        if (x45Var.k2 == i) {
            return;
        }
        x45Var.n2 = true;
        x45Var.k2 = i;
        x45Var.c2.g();
        x45Var.S1.O(true);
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

    public final s17 e() {
        s17 s17Var = (s17) this.b;
        if (s17Var.a != null) {
            if (!Double.isNaN(s17Var.d) && s17Var.d < 0.0d) {
                ej6.j("startTime cannot be negative or NaN.");
                return null;
            } else if (!Double.isNaN(s17Var.e)) {
                if (!Double.isNaN(s17Var.f) && s17Var.f >= 0.0d) {
                    return s17Var;
                }
                ej6.j("preloadTime cannot be negative or Nan.");
                return null;
            } else {
                ej6.j("playbackDuration cannot be NaN.");
                return null;
            }
        }
        ej6.j("media cannot be null.");
        return null;
    }

    @Override
    public final int f0() {
        return 0;
    }

    @Override
    public final void g() {
        wh8 wh8Var = (wh8) this.b;
        int size = wh8Var.b.size();
        ub ubVar = wh8Var.W;
        if (size == 0) {
            ubVar.setPivotX(0.0f);
            wh8Var.W.setPivotY(0.0f);
            wh8Var.j0(false);
            return;
        }
        ubVar.invalidate();
        wh8Var.j0(true);
    }

    @Override
    public final Object mo6get() {
        switch (this.a) {
            case 4:
                String packageName = ((Context) ((t9) this.b).a).getPackageName();
                if (packageName == null) {
                    i3g.j("Cannot return null from a non-@Nullable @Provides method");
                    return null;
                }
                return packageName;
            default:
                return new zh6((Context) ((zd3) this.b).b);
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        StringBuilder sb = new StringBuilder();
        o83 o83Var = (o83) this.b;
        sb.append((Object) o83Var.a.getText());
        sb.append(" ");
        sb.append((Object) o83Var.b.getText());
        return sb.toString();
    }

    @Override
    public final void h(Editable editable) {
        wh8 wh8Var = (wh8) this.b;
        ay3 ay3Var = wh8Var.S;
        wh8Var.a = editable;
        ay3Var.setText(editable);
    }

    @Override
    public final o74 h0() {
        return ((wkb) this.b).n0;
    }

    @Override
    public final void k() {
        ((iz7) this.b).a();
    }

    @Override
    public final boolean l(int i) {
        return false;
    }

    @Override
    public final Object m(Object obj, Object obj2) {
        return ((hx4) this.b).apply(obj2);
    }

    @Override
    public final void n(int i, boolean z, boolean z2) {
        wh8 wh8Var = (wh8) this.b;
        wh8Var.removeSelfFromStack();
        if (!z) {
            wh8Var.i0(wh8Var.b, wh8Var.c, z2, i);
        }
    }

    @Override
    public final void o(boolean r9, float r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cf3.o(boolean, float):void");
    }

    public final float p(rm4 rm4Var, rm4 rm4Var2) {
        int i = (int) rm4Var.b;
        int i2 = (int) rm4Var2.b;
        float x = x((int) rm4Var.a, i, (int) rm4Var2.a, i2);
        float x2 = x((int) rm4Var2.a, i2, (int) rm4Var.a, i);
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
        e7a e7aVar = (e7a) this.b;
        e7aVar.H0--;
        e7aVar.i0 = i;
        if (e7aVar.j0 != i) {
            e7aVar.s.clear();
        }
        if (e7aVar.k0 != i) {
            e7aVar.M.clear();
        }
        e7aVar.R = true;
        el3 el3Var = e7aVar.Y;
        if (el3Var != null) {
            if (e7aVar.H0 > 0) {
                z = true;
            } else {
                z = false;
            }
            el3Var.e(z, true);
        }
        e7aVar.f();
        el3 el3Var2 = e7aVar.Y;
        if (el3Var2 != null) {
            el3Var2.c();
        }
    }

    @Override
    public final String q0() {
        return null;
    }

    @Override
    public final boolean q1(int i) {
        if (i == ((e7a) this.b).h0) {
            return true;
        }
        return false;
    }

    public final defpackage.sk r(float r27, float r28, int r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cf3.r(float, float, int, int):sk");
    }

    public final void s() {
        cr7 cr7Var = (cr7) this.b;
        cr7Var.q = true;
        if (cr7Var.i.isEmpty()) {
            xg3 xg3Var = cr7Var.n;
            xg3Var.getClass();
            xg3Var.k();
            return;
        }
        cr7Var.b();
    }

    @Override
    public final sp6 t0() {
        return null;
    }

    public final defpackage.on7 u(defpackage.td3 r17, defpackage.js5 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cf3.u(td3, js5, int):on7");
    }

    @Override
    public final void v(Object obj) {
        r9 r9Var = (r9) obj;
        cv4 cv4Var = (cv4) this.b;
        yu4 yu4Var = (yu4) cv4Var.F.pollLast();
        if (yu4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = yu4Var.a;
        int i = yu4Var.b;
        au4 n = cv4Var.c.n(str);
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
        cf3 cf3Var;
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
                    cf3Var = this;
                } else {
                    z2 = false;
                    cf3Var = this;
                    i13 = abs;
                }
                if (z2 == ((ol0) cf3Var.b).b(i11, i12)) {
                    if (i20 == 2) {
                        return lvh.b(i18, i19, i5, i6);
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
            return lvh.b(i17, i8, i5, i6);
        }
        return Float.NaN;
    }

    @Override
    public final b4g w1(View view, b4g b4gVar) {
        be7 be7Var = (be7) this.b;
        ex5 J0 = nm.J0(b4gVar, false);
        be7Var.d = J0;
        be7Var.J.setPadding(J0.a, J0.b, J0.c, J0.d);
        be7Var.I.requestLayout();
        return b4g.b;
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

    public final void z(ep5 ep5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list != null && (str = (String) list.get(0)) != null && str.length() != 0) {
            synchronized (((e0g) this.b).c) {
            }
            throw new f48(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), ep5Var);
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
    public final void y() {
    }

    @Override
    public final void z0() {
    }

    @Override
    public final void N0(yp7 yp7Var) {
    }

    @Override
    public final void Z(ArrayList arrayList) {
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void i(qz7 qz7Var) {
    }

    @Override
    public final float get() {
        jm8 jm8Var = (jm8) this.b;
        o21 currentBrush = jm8Var.A0.getCurrentBrush();
        int i = jm8Var.u1;
        if (currentBrush == null) {
            return fh8.e(i).i;
        }
        return fh8.e(i).f(String.valueOf(o21.a.indexOf(currentBrush)), currentBrush.c());
    }

    public cf3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public cf3(MediaInfo mediaInfo) {
        this.a = (byte) 22;
        s17 s17Var = new s17(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.b = s17Var;
        } else {
            ej6.j("media cannot be null.");
            throw null;
        }
    }

    public cf3(JSONObject jSONObject) {
        this.a = (byte) 22;
        this.b = new s17(jSONObject);
    }

    public cf3(byte b, boolean z) {
        this.a = b;
    }

    public cf3(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = (byte) 8;
        this.b = new GestureDetector(context, onGestureListener, null);
    }

    public cf3(TextView textView) {
        this.a = (byte) 3;
        this.b = new t24(textView);
    }

    public cf3(Context context, Uri uri) {
        this.a = (byte) 6;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public cf3(Context context, c57 c57Var) {
        this.a = (byte) 21;
        b57 b57Var = ((s47) c57Var.b).c;
        DesugarCollections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = new mw6(context, b57Var);
        } else {
            this.b = new mw6(context, b57Var);
        }
    }
}
