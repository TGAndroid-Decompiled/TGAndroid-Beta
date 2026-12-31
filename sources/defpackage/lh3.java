package defpackage;

import android.content.ClipDescription;
import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.GestureDetector;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class lh3 implements ow7, zo3, sj8, xp4, u9, srf, an5, hn5, kre, u2a, ym5, bf9, s50, rz9, gd1, mb1 {
    public final byte a;
    public Object b;

    public lh3(byte b) {
        this.a = b;
        switch (b) {
            case 16:
                this.b = vr5.p();
                return;
            default:
                this.b = new h48(10);
                return;
        }
    }

    public static void C0(String str, TreeMap treeMap) {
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
    public final md1 A() {
        c38 c38Var = ((sdb) this.b).v0;
        for (int i = 0; i < c38Var.getChildCount(); i++) {
            if (c38Var.getChildAt(i) instanceof md1) {
                return (md1) c38Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override
    public final void A0(ojh ojhVar) {
        e17 e17Var = ((pq6) this.b).e1;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new j50(e17Var, ojhVar, (byte) 1));
        }
    }

    @Override
    public final boolean B(boolean z, float f, d3a d3aVar) {
        return false;
    }

    public final ClipDescription B0() {
        return ((qt5) this.b).getDescription();
    }

    @Override
    public final void B1() {
        nh8 nh8Var = (nh8) this.b;
        nh8Var.b.a.p();
        nh8Var.x.setViewHidden(false);
        PhotoViewer photoViewer = nh8Var.O;
        Drawable[] drawableArr = PhotoViewer.m9;
        photoViewer.h2(true, true);
    }

    @Override
    public final void C1() {
        ((nh8) this.b).x.setViewHidden(true);
    }

    @Override
    public final boolean D() {
        return false;
    }

    @Override
    public final void D1(sl7 sl7Var) {
        x68 x68Var = (x68) this.b;
        if (!TextUtils.isEmpty(sl7Var.b)) {
            x68Var.c0[0].setText(sl7Var.b);
        }
        if (!TextUtils.isEmpty(sl7Var.d)) {
            x68Var.c0[1].setText(sl7Var.d);
        }
        if (!TextUtils.isEmpty(sl7Var.c)) {
            x68Var.c0[2].setText(sl7Var.c);
        }
        int i = sl7Var.n;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    x68Var.x = "female";
                    x68Var.c0[4].setText(rf6.M0(2131747101, null));
                }
            } else {
                x68Var.x = "male";
                x68Var.c0[4].setText(rf6.M0(2131747040, null));
            }
        }
        if (!TextUtils.isEmpty(sl7Var.m)) {
            String str = sl7Var.m;
            x68Var.s = str;
            String str2 = (String) x68Var.c1.get(str);
            if (str2 != null) {
                x68Var.c0[5].setText(str2);
            }
        }
        if (!TextUtils.isEmpty(sl7Var.l)) {
            String str3 = sl7Var.l;
            x68Var.w = str3;
            String str4 = (String) x68Var.c1.get(str3);
            if (str4 != null) {
                x68Var.c0[6].setText(str4);
            }
        }
        int i2 = sl7Var.k;
        if (i2 > 0 && sl7Var.j > 0 && sl7Var.i > 0) {
            x68Var.c0[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i2), Integer.valueOf(sl7Var.j), Integer.valueOf(sl7Var.i)));
        }
    }

    @Override
    public final void E() {
        ((pq6) this.b).q1 = true;
    }

    public final defpackage.ij7 E0(defpackage.ec3 r17, defpackage.cp5 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lh3.E0(ec3, cp5, int):ij7");
    }

    public final void F0(am5 am5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list != null && (str = (String) list.get(0)) != null && str.length() != 0) {
            synchronized (((x7g) this.b).c) {
            }
            throw new vz7(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), am5Var);
        }
    }

    @Override
    public final long G() {
        deb debVar = ((sdb) this.b).M1;
        if (debVar != null) {
            return debVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override
    public final void H(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final void H0() {
        ((pq6) this.b).u();
    }

    @Override
    public final void I() {
        i84 i84Var = ((pq6) this.b).b0;
        if (i84Var != null) {
            i84Var.a.m0 = true;
        }
    }

    @Override
    public final View J(LaunchActivity launchActivity) {
        return null;
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final View O() {
        return ((px3) this.b).M1;
    }

    @Override
    public final String O0() {
        return null;
    }

    @Override
    public final boolean P() {
        return false;
    }

    @Override
    public final boolean Q(int i) {
        return false;
    }

    @Override
    public final int S() {
        return 0;
    }

    @Override
    public final FrameLayout T() {
        return (sdb) this.b;
    }

    @Override
    public final bm6 V() {
        return null;
    }

    @Override
    public final void V0(Exception exc) {
        log.e("MediaCodecAudioRenderer", "Audio sink error", exc);
        e17 e17Var = ((pq6) this.b).e1;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new g50(e17Var, exc, (byte) 1));
        }
    }

    @Override
    public final void V1() {
        i84 i84Var = ((pq6) this.b).b0;
        if (i84Var != null) {
            i84Var.a();
        }
    }

    @Override
    public final long W() {
        bbb bbbVar = ((sdb) this.b).R1;
        if (bbbVar == null) {
            return 0L;
        }
        return bbbVar.a0 * ((float) bbbVar.h0);
    }

    @Override
    public final int X() {
        return ((px3) this.b).N1;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final boolean a0(String str, fb1 fb1Var) {
        return false;
    }

    @Override
    public final void b(int i, boolean z) {
        d25 d25Var = (d25) this.b;
        if (d25Var.k2 == i) {
            return;
        }
        d25Var.n2 = true;
        d25Var.k2 = i;
        d25Var.c2.g();
        d25Var.S1.O(true);
    }

    @Override
    public final Cursor b0(Uri uri, String[] strArr, String[] strArr2) {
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
    public final boolean c() {
        return true;
    }

    @Override
    public final boolean c0() {
        return false;
    }

    @Override
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }

    @Override
    public final void d(int i) {
        hm6 hm6Var;
        pq6 pq6Var = (pq6) this.b;
        if (Build.VERSION.SDK_INT >= 35 && (hm6Var = pq6Var.g1) != null) {
            hm6Var.d(i);
        }
        e17 e17Var = pq6Var.e1;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new ze(e17Var, i, (byte) 5));
        }
    }

    @Override
    public final nl8 d0() {
        return null;
    }

    @Override
    public final void e() {
        n7g n7gVar = ((px3) this.b).l1;
        if (n7gVar != null && n7gVar.x) {
            n7gVar.a.f0();
            n7gVar.n();
            n7gVar.j0.d(true, true);
        }
    }

    @Override
    public final boolean e0() {
        return false;
    }

    @Override
    public final void f0() {
        px3 px3Var = (px3) this.b;
        px3Var.L1 = null;
        px3Var.z0();
    }

    @Override
    public final void f2(long j, int i, long j2) {
        e17 e17Var = ((pq6) this.b).e1;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new i50(e17Var, i, j, j2, (byte) 0));
        }
    }

    @Override
    public final boolean g() {
        return false;
    }

    @Override
    public final boolean g0() {
        return true;
    }

    @Override
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    @Override
    public final void h(boolean z) {
        e17 e17Var = ((pq6) this.b).e1;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new yhf(e17Var, z, (byte) 3));
        }
    }

    @Override
    public final int h0() {
        return 0;
    }

    @Override
    public final void j(long j) {
        pq6 pq6Var = (pq6) this.b;
        pq6Var.r1 = true;
        e17 e17Var = pq6Var.e1;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new uu(e17Var, j, (byte) 2));
        }
    }

    @Override
    public final long j0() {
        bbb bbbVar = ((sdb) this.b).R1;
        if (bbbVar == null) {
            return 0L;
        }
        return bbbVar.Z * ((float) bbbVar.h0);
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final void k0() {
        ((px3) this.b).A0();
    }

    @Override
    public final boolean k1(int i) {
        return true;
    }

    @Override
    public final void l0(md1 md1Var) {
        ((sdb) this.b).U(md1Var);
    }

    @Override
    public final void l1() {
        ((pq6) this.b).o1 = true;
    }

    @Override
    public final int m() {
        return 0;
    }

    @Override
    public final int m0() {
        return ((px3) this.b).O1;
    }

    @Override
    public final void n(boolean z, float f) {
        String a0;
        yb6 yb6Var = (yb6) this.b;
        ac6 ac6Var = yb6Var.H;
        int round = Math.round(f * 100.0f);
        if (round != a3i.c()) {
            a3i.g = o3i.b(round, 0, 100);
            a3i.k();
            a3i.d(false);
            ac6Var.k0();
            ArrayList arrayList = ac6Var.s;
            if (arrayList.isEmpty()) {
                ac6Var.j0();
            } else if (arrayList.size() >= 2) {
                if (a3i.c() <= 0) {
                    a0 = rf6.M0(2131748507, null);
                } else if (a3i.c() >= 100) {
                    a0 = rf6.M0(2131748506, null);
                } else {
                    a0 = rf6.a0(null, null, 2131748508, String.format("%d%%", Integer.valueOf(a3i.c())));
                }
                arrayList.set(1, new ub6(2, 0, 0, 0, a0));
                ac6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    yb6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override
    public final void o(boolean z) {
        deb debVar = ((sdb) this.b).M1;
        if (debVar != null) {
            debVar.x(-8713, z);
        }
    }

    @Override
    public final bm6 o0() {
        return null;
    }

    @Override
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ((ih6) this.b).m(location);
    }

    @Override
    public final ts9 p0() {
        return null;
    }

    @Override
    public final void p1(ArrayList arrayList) {
        d57 d57Var = (d57) this.b;
        String str = d57Var.d0;
        if (str != null) {
            d57Var.U(str, d57Var.g0, d57Var.h0, d57Var.f0, d57Var.e0);
        }
    }

    @Override
    public final float q0() {
        return 0.0f;
    }

    @Override
    public final void r(int i) {
        ((d57) this.b).f();
    }

    @Override
    public final FrameLayout s() {
        return ((sdb) this.b).s1;
    }

    @Override
    public final void s0(long j) {
        e84 e84Var;
        deb debVar = ((sdb) this.b).M1;
        if (debVar != null) {
            bof bofVar = debVar.e;
            if (bofVar != null && ((e84Var = bofVar.d) == null || !e84Var.c0())) {
                return;
            }
            debVar.m(j);
        }
    }

    @Override
    public final boolean t() {
        return false;
    }

    public final String toString() {
        switch (this.a) {
            case 15:
                ufb ufbVar = ufb.e;
                StringBuffer stringBuffer = new StringBuffer("execution(");
                stringBuffer.append(((la) this.b).m());
                stringBuffer.append(")");
                return stringBuffer.toString();
            case 24:
                return "ProviderMetadata{ componentName=" + ((ComponentName) this.b).flattenToShortString() + " }";
            default:
                return super.toString();
        }
    }

    @Override
    public final wue u() {
        return ((sdb) this.b).m1;
    }

    @Override
    public final boolean u0() {
        return false;
    }

    @Override
    public final void v(Object obj) {
        t9 t9Var = (t9) obj;
        os4 os4Var = (os4) this.b;
        ks4 ks4Var = (ks4) os4Var.F.pollLast();
        if (ks4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = ks4Var.a;
        int i = ks4Var.b;
        mr4 s = os4Var.c.s(str);
        if (s == null) {
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
            return;
        }
        s.x(i, t9Var.a, t9Var.b);
    }

    @Override
    public final void v0(p54 p54Var) {
        ((sdb) this.b).v0(p54Var);
    }

    @Override
    public final md1 w() {
        sdb sdbVar = (sdb) this.b;
        sdbVar.V1 = true;
        return sdbVar.Y();
    }

    @Override
    public final boolean w0() {
        return true;
    }

    @Override
    public final boolean x() {
        px3 px3Var = (px3) this.b;
        if (px3Var.M1 == px3Var.k1 && px3Var.w1 && "inapp".equals((String) gg7.w1(px3Var.a).r4.a1.g)) {
            return false;
        }
        return true;
    }

    @Override
    public final void x0(java.lang.Object r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lh3.x0(java.lang.Object):void");
    }

    @Override
    public final boolean y0() {
        return false;
    }

    @Override
    public final void z() {
        nh8 nh8Var = (nh8) this.b;
        nh8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new c76(nh8Var, (byte) 7)).setInterpolator(t43.h);
    }

    @Override
    public final void z1(ojh ojhVar) {
        e17 e17Var = ((pq6) this.b).e1;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new j50(e17Var, ojhVar, (byte) 0));
        }
    }

    @Override
    public final void D0() {
    }

    @Override
    public final void F() {
    }

    @Override
    public final void L() {
    }

    @Override
    public final void U() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void y() {
    }

    public lh3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void C(String str) {
    }

    @Override
    public final void K(View view) {
    }

    @Override
    public final void N(View view) {
    }

    @Override
    public final void R(wj8 wj8Var) {
    }

    @Override
    public final void Y(float f) {
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void f(long j) {
    }

    @Override
    public final void i0(View view) {
    }

    @Override
    public final void l(View view) {
    }

    @Override
    public final void n0(ArrayList arrayList) {
    }

    @Override
    public final void z0(int i) {
    }

    public lh3(byte b, boolean z) {
        this.a = b;
    }

    public lh3(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = (byte) 7;
        this.b = new GestureDetector(context, onGestureListener, null);
    }

    public lh3(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = (byte) 13;
        if (Build.VERSION.SDK_INT >= 25) {
            this.b = new pt5(uri, clipDescription, uri2);
        } else {
            this.b = new oh2(uri, clipDescription, uri2, (byte) 24);
        }
    }

    public lh3(Context context, Uri uri) {
        this.a = (byte) 5;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    @Override
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
    }

    @Override
    public final void r0(int i, ArrayList arrayList) {
    }

    @Override
    public final void t0(Canvas canvas, int i, int i2) {
    }
}
