package defpackage;

import android.content.ClipDescription;
import android.content.Context;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PhotoViewer;
public final class hk4 implements zy8, r9, uk5, y86, uaa, i44, nv4, wl6, e1a, by9, ihb, ma1, hc1, nga, o7, ib8, iic, it7, zhc {
    public static hk4 c;
    public static hk4 d;
    public final byte a;
    public Object b;

    public hk4(Context context, uy6 uy6Var) {
        this.a = (byte) 16;
        ty6 ty6Var = ((ky6) uy6Var.b).c;
        DesugarCollections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = new bq6(context, ty6Var);
        } else {
            this.b = new bq6(context, ty6Var);
        }
    }

    public static hk4 Q(boolean z) {
        if (z) {
            hk4 hk4Var = d;
            if (hk4Var == null) {
                Point point = gl.q;
                hk4 hk4Var2 = new hk4("pip_round_", point.x, point.y);
                d = hk4Var2;
                return hk4Var2;
            }
            return hk4Var;
        }
        hk4 hk4Var3 = c;
        if (hk4Var3 == null) {
            Point point2 = gl.q;
            hk4 hk4Var4 = new hk4("pip_floating_", point2.x, point2.y);
            c = hk4Var4;
            return hk4Var4;
        }
        return hk4Var3;
    }

    @Override
    public final boolean B(String str, fa1 fa1Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void C(int i, int i2) {
        ((r99) this.b).p(i, i2);
    }

    @Override
    public final boolean C1(int i) {
        return true;
    }

    @Override
    public final FrameLayout D() {
        return (ndb) this.b;
    }

    @Override
    public final ej6 D0() {
        return null;
    }

    @Override
    public final boolean E() {
        ((m88) this.b).I0();
        return true;
    }

    @Override
    public final void F(String str) {
        ((rb8) this.b).k0(str);
    }

    @Override
    public final long G() {
        rab rabVar = ((ndb) this.b).V1;
        if (rabVar == null) {
            return 0L;
        }
        return rabVar.a0 * ((float) rabVar.h0);
    }

    @Override
    public final void H() {
        rq1 rq1Var = (rq1) this.b;
        View view = rq1Var.a;
        if (view != null) {
            view.setPressed(false);
            rq1Var.a.setSelected(false);
        }
        View view2 = rq1Var.n;
        if (view2 != null && !rq1Var.d) {
            view2.callOnClick();
            rq1Var.d = true;
        }
    }

    @Override
    public final String I() {
        byte b = this.a;
        return null;
    }

    @Override
    public final long J() {
        rab rabVar = ((ndb) this.b).V1;
        if (rabVar == null) {
            return 0L;
        }
        return rabVar.Z * ((float) rabVar.h0);
    }

    @Override
    public final void K(mc1 mc1Var) {
        ((ndb) this.b).a0(mc1Var);
    }

    @Override
    public final q44 L() {
        return ((he8) this.b).C0;
    }

    @Override
    public final void M(long j) {
        b74 b74Var;
        ydb ydbVar = ((ndb) this.b).Q1;
        if (ydbVar != null) {
            bic bicVar = ydbVar.e;
            if (bicVar != null && ((b74Var = bicVar.d) == null || !b74Var.c0())) {
                return;
            }
            ydbVar.m(j);
        }
    }

    public final String O(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            wx5 wx5Var = (wx5) this.b;
            cy5 cy5Var = new cy5(stringWriter, wx5Var.a, wx5Var.b, wx5Var.c, wx5Var.d);
            cy5Var.h(obj);
            cy5Var.j();
            cy5Var.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    @Override
    public final void P(q44 q44Var) {
        ((ndb) this.b).B0(q44Var);
    }

    public final ClipDescription R() {
        return ((hr5) this.b).getDescription();
    }

    @Override
    public final i5d S(View view, i5d i5dVar) {
        lk8 lk8Var = (lk8) this.b;
        lr5 g = i5dVar.a.g(519);
        lk8Var.r = g;
        lk8Var.d.setPadding(g.a, g.b, g.c, g.d);
        lk8Var.c.requestLayout();
        return i5d.b;
    }

    public final hk4 T(zk5 zk5Var) {
        r06 r06Var = (r06) this.b;
        LatLng latLng = new LatLng(zk5Var.a, zk5Var.b);
        r06Var.getClass();
        double d2 = r06Var.b;
        double d3 = latLng.a;
        r06Var.b = Math.min(d2, d3);
        r06Var.c = Math.max(r06Var.c, d3);
        boolean isNaN = Double.isNaN(r06Var.d);
        double d4 = latLng.b;
        if (isNaN) {
            r06Var.d = d4;
            r06Var.e = d4;
            return this;
        }
        double d5 = r06Var.d;
        double d6 = r06Var.e;
        if (d5 > d6 ? !(d5 <= d4 || d4 <= d6) : !(d5 <= d4 && d4 <= d6)) {
            if (((d5 - d4) + 360.0d) % 360.0d < ((d4 - d6) + 360.0d) % 360.0d) {
                r06Var.d = d4;
                return this;
            }
            r06Var.e = d4;
        }
        return this;
    }

    @Override
    public final void W() {
        int i;
        int i2;
        jb8 jb8Var = (jb8) this.b;
        a8 a8Var = jb8Var.R;
        if (jb8Var.Z) {
            i = 2131745066;
        } else {
            i = 2131745065;
        }
        a8Var.setText(sc6.M0(i, null));
        a8 a8Var2 = jb8Var.R;
        if (jb8Var.Z) {
            i2 = 2131232227;
        } else {
            i2 = 2131232216;
        }
        a8Var2.setIcon(i2);
    }

    @Override
    public final void X(int i, int i2) {
        ((r99) this.b).q(i, i2);
    }

    @Override
    public final void X1(ArrayList arrayList) {
        v27 v27Var = (v27) this.b;
        String str = v27Var.a0;
        if (str != null) {
            v27Var.U(str, v27Var.d0, v27Var.e0, v27Var.c0, v27Var.b0);
        }
    }

    public final void Y() {
        ui5[] ui5VarArr;
        ui5[] ui5VarArr2;
        vh5 vh5Var = (vh5) this.b;
        int i = vh5Var.I - 1;
        vh5Var.I = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (ui5 ui5Var : vh5Var.K) {
            ui5Var.g();
            i2 += ui5Var.Z.a;
        }
        k4c[] k4cVarArr = new k4c[i2];
        int i3 = 0;
        for (ui5 ui5Var2 : vh5Var.K) {
            ui5Var2.g();
            int i4 = ui5Var2.Z.a;
            int i5 = 0;
            while (i5 < i4) {
                ui5Var2.g();
                k4cVarArr[i3] = ui5Var2.Z.a(i5);
                i5++;
                i3++;
            }
        }
        vh5Var.J = new l4c(k4cVarArr);
        vh5Var.H.a(vh5Var);
    }

    @Override
    public final ej6 Z0() {
        return null;
    }

    @Override
    public final void b() {
        rb8 rb8Var = (rb8) this.b;
        rb8Var.a.a0();
        rb8Var.b.a0();
    }

    @Override
    public final Object c(Object obj, Object obj2) {
        return ((bt4) this.b).apply(obj2);
    }

    public final s15 d() {
        r06 r06Var = (r06) this.b;
        vye.j("no included points", !Double.isNaN(r06Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(r06Var.b, r06Var.d), new LatLng(r06Var.c, r06Var.e));
        ?? obj = new Object();
        obj.a = latLngBounds;
        return obj;
    }

    @Override
    public final void e() {
        ((he8) this.b).t0(null, true);
    }

    @Override
    public final void f(vaa vaaVar) {
        ui5 ui5Var = (ui5) vaaVar;
        vh5 vh5Var = (vh5) this.b;
        vh5Var.H.f(vh5Var);
    }

    @Override
    public final void g(float f) {
        ne8 ne8Var;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        if (photoViewer.G2 == null && ((ne8Var = photoViewer.g0) == null || !ne8Var.y)) {
            return;
        }
        if (!photoViewer.G8 && photoViewer.W7.getVisibility() == 0) {
            f = ((photoViewer.X7.getRightProgress() - photoViewer.X7.getLeftProgress()) * f) + photoViewer.X7.getLeftProgress();
        }
        long z0 = photoViewer.z0();
        if (z0 == -9223372036854775807L) {
            photoViewer.a3 = f;
        } else {
            photoViewer.C1((int) (f * ((float) z0)));
        }
        photoViewer.l2(false);
        photoViewer.u3 = false;
    }

    @Override
    public final Object mo24get() {
        gj4 gj4Var = (gj4) ((jj3) this.b).b;
        gj4Var.getClass();
        ica icaVar = ica.a;
        return ica.a(gj4Var);
    }

    @Override
    public final CharSequence getContentDescription() {
        StringBuilder sb = new StringBuilder();
        w63 w63Var = (w63) this.b;
        sb.append((Object) w63Var.a.getText());
        sb.append(" ");
        sb.append((Object) w63Var.b.getText());
        return sb.toString();
    }

    @Override
    public final void h(float f) {
        zd8 zd8Var;
        zd8 zd8Var2;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        ne8 ne8Var = photoViewer.g0;
        if (ne8Var != null && ne8Var.y && (zd8Var2 = photoViewer.s3) != null) {
            int i = photoViewer.q3.h - jic.S;
            zd8Var2.O = ne8Var;
            if (zd8Var2.a0 != 0) {
                zd8Var2.a0 = 0L;
                zd8Var2.g0 = null;
                zd8Var2.f0 = null;
                zd8Var2.e0 = null;
                zd8Var2.b(-1);
            }
            if (i != 0) {
                zd8Var2.r = i;
                int i2 = ((int) (i * f)) / 5;
                if (zd8Var2.n != i2) {
                    zd8Var2.n = i2;
                }
            }
            String h0 = gl.h0((int) ((ne8Var.getVideoDuration() * f) / 1000), false, false);
            zd8Var2.E = h0;
            zd8Var2.F = (int) Math.ceil(zd8Var2.G.measureText(h0));
            zd8Var2.invalidate();
            if (zd8Var2.f != null) {
                Utilities.e.a(zd8Var2.f);
            }
            double videoDuration = (f * ne8Var.getVideoDuration()) / 1000.0d;
            zd8Var2.P = videoDuration;
            String b = ne8Var.b((int) videoDuration);
            if (b != null) {
                zd8Var2.R.e0(b, null, null, null, 0L);
            }
        } else if (photoViewer.G2 != null && (zd8Var = photoViewer.s3) != null) {
            zd8Var.e(photoViewer.S4, f, photoViewer.q3.h - jic.S);
        }
        ((PhotoViewer) this.b).l2(true);
        ((PhotoViewer) this.b).R2();
    }

    @Override
    public final void i(boolean z) {
        ydb ydbVar = ((ndb) this.b).Q1;
        if (ydbVar != null) {
            ydbVar.x(-8713, z);
        }
    }

    @Override
    public final int i0() {
        return 0;
    }

    @Override
    public final ygb j(int i, int i2, byte[] bArr) {
        return ck9.c(this, bArr, i2);
    }

    @Override
    public final void k(Object obj) {
        int i;
        Map map = (Map) obj;
        hr4 hr4Var = (hr4) this.b;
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
        dr4 dr4Var = (dr4) hr4Var.F.pollFirst();
        if (dr4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
            return;
        }
        String str = dr4Var.a;
        if (hr4Var.c.p(str) == null) {
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    @Override
    public final void l(byte[] bArr, int i, int i2, hhb hhbVar, xt2 xt2Var) {
        boolean z;
        v43 a;
        boolean z2;
        b08 b08Var = (b08) this.b;
        b08Var.L(i2 + i, bArr);
        b08Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (b08Var.a() > 0) {
            if (b08Var.a() >= 8) {
                z = true;
            } else {
                z = false;
            }
            yye.e("Incomplete Mp4Webvtt Top Level box header found.", z);
            int m = b08Var.m() - 8;
            if (b08Var.m() == 1987343459) {
                CharSequence charSequence = null;
                u43 u43Var = null;
                while (m > 0) {
                    if (m >= 8) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    yye.e("Incomplete vtt cue box header found.", z2);
                    int m2 = b08Var.m();
                    int m3 = b08Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = b08Var.a;
                    int i4 = b08Var.b;
                    String str = xec.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    b08Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        n2d n2dVar = new n2d();
                        o2d.e(str2, n2dVar);
                        u43Var = n2dVar.a();
                    } else if (m3 == 1885436268) {
                        charSequence = o2d.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (u43Var != null) {
                    u43Var.a = charSequence;
                    u43Var.b = null;
                    a = u43Var.a();
                } else {
                    Pattern pattern = o2d.a;
                    n2d n2dVar2 = new n2d();
                    n2dVar2.c = charSequence;
                    a = n2dVar2.a().a();
                }
                arrayList.add(a);
            } else {
                b08Var.O(m);
            }
        }
        xt2Var.accept(new y43(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override
    public final FrameLayout m() {
        return ((ndb) this.b).w1;
    }

    @Override
    public final void n(int i, int i2) {
        ((r99) this.b).j(i, i2);
    }

    @Override
    public final void o(boolean r9, float r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hk4.o(boolean, float):void");
    }

    @Override
    public final void onDismiss() {
        byte b = this.a;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        rq1 rq1Var = (rq1) this.b;
        View view = rq1Var.a;
        if (view != null) {
            view.setPressed(true);
            rq1Var.a.setSelected(true);
            rq1Var.a.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        }
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
        boolean z;
        rq1 rq1Var = (rq1) this.b;
        cv1 cv1Var = rq1Var.x;
        if (rq1Var.a != null) {
            cv1Var.h9 = fd0.b(cv1Var, rq1Var.w, cv1Var.l6, cv1Var.c(), cv1Var.Ca);
            m8 m8Var = cv1Var.h9;
            if (m8Var != null) {
                rq1Var.b = m8Var;
                m8Var.setOnDismissListener(new x6(rq1Var, (byte) 3));
                cv1Var.A0.F0();
                cv1Var.C0.R = false;
                ImageView imageView = rq1Var.w;
                cv1Var.Mb(imageView);
                if (imageView != cv1Var.y1) {
                    z = true;
                } else {
                    z = false;
                }
                cv1Var.x6(false, z, 0.3f);
                cv1Var.G7(false);
                ns1 ns1Var = cv1Var.O3;
                if (ns1Var != null) {
                    ns1Var.d(1, true);
                }
                UndoView undoView = cv1Var.N3;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                pr1 pr1Var = cv1Var.a0;
                if (pr1Var != null && pr1Var.getEditField() != null) {
                    cv1Var.a0.getEditField().setAllowDrawCursor(false);
                }
            }
        }
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        View view;
        rq1 rq1Var = (rq1) this.b;
        if (!rq1Var.e && (view = rq1Var.a) != null) {
            view.callOnClick();
            rq1Var.e = true;
            return true;
        }
        return false;
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        ro8 ro8Var = (ro8) this.b;
        bic bicVar = ro8Var.y;
        if (bicVar == null) {
            return;
        }
        boolean c0 = bicVar.c0();
        qo8 qo8Var = ro8Var.N;
        if (c0) {
            gl.d3(qo8Var);
        } else {
            gl.r(qo8Var);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        zr9 zr9Var = ((ro8) this.b).x;
        if (zr9Var != null) {
            float f2 = i / i2;
            if (Math.abs(zr9Var.A0 - f2) >= 1.0E-4f) {
                zr9Var.A0 = f2;
                zr9Var.requestLayout();
            }
        }
    }

    @Override
    public final void p(int i) {
        ((v27) this.b).f();
    }

    @Override
    public final void p0(oj7 oj7Var) {
        switch (this.a) {
            case 20:
                return;
            default:
                z28 z28Var = (z28) this.b;
                if (!TextUtils.isEmpty(oj7Var.b)) {
                    z28Var.Z[0].setText(oj7Var.b);
                }
                if (!TextUtils.isEmpty(oj7Var.d)) {
                    z28Var.Z[1].setText(oj7Var.d);
                }
                if (!TextUtils.isEmpty(oj7Var.c)) {
                    z28Var.Z[2].setText(oj7Var.c);
                }
                int i = oj7Var.n;
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            z28Var.x = "female";
                            z28Var.Z[4].setText(sc6.M0(2131747288, null));
                        }
                    } else {
                        z28Var.x = "male";
                        z28Var.Z[4].setText(sc6.M0(2131747227, null));
                    }
                }
                if (!TextUtils.isEmpty(oj7Var.m)) {
                    String str = oj7Var.m;
                    z28Var.s = str;
                    String str2 = (String) z28Var.Z0.get(str);
                    if (str2 != null) {
                        z28Var.Z[5].setText(str2);
                    }
                }
                if (!TextUtils.isEmpty(oj7Var.l)) {
                    String str3 = oj7Var.l;
                    z28Var.w = str3;
                    String str4 = (String) z28Var.Z0.get(str3);
                    if (str4 != null) {
                        z28Var.Z[6].setText(str4);
                    }
                }
                int i2 = oj7Var.k;
                if (i2 > 0 && oj7Var.j > 0 && oj7Var.i > 0) {
                    z28Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i2), Integer.valueOf(oj7Var.j), Integer.valueOf(oj7Var.i)));
                    return;
                }
                return;
        }
    }

    @Override
    public final void q(String str) {
        switch (this.a) {
            case 20:
                String c2 = n01.c(str);
                if (!TextUtils.isEmpty(c2)) {
                    ce7.s1(((cn7) this.b).a).a2().a(c2, null, new bm0((byte) 19));
                    return;
                } else {
                    gl.d3(new uh6((byte) 6));
                    return;
                }
            default:
                return;
        }
    }

    @Override
    public final kqb r() {
        return ((ndb) this.b).q1;
    }

    @Override
    public final int s() {
        return 2;
    }

    @Override
    public final mc1 t() {
        ndb ndbVar = (ndb) this.b;
        ndbVar.Z1 = true;
        return ndbVar.e0();
    }

    public final iv6 v() {
        iv6 iv6Var = (iv6) this.b;
        if (iv6Var.a != null) {
            if (!Double.isNaN(iv6Var.d) && iv6Var.d < 0.0d) {
                kr5.i("startTime cannot be negative or NaN.");
                return null;
            } else if (!Double.isNaN(iv6Var.e)) {
                if (!Double.isNaN(iv6Var.f) && iv6Var.f >= 0.0d) {
                    return iv6Var;
                }
                kr5.i("preloadTime cannot be negative or Nan.");
                return null;
            } else {
                kr5.i("playbackDuration cannot be NaN.");
                return null;
            }
        }
        kr5.i("media cannot be null.");
        return null;
    }

    @Override
    public final mc1 w() {
        vy7 vy7Var = ((ndb) this.b).B0;
        for (int i = 0; i < vy7Var.getChildCount(); i++) {
            if (vy7Var.getChildAt(i) instanceof mc1) {
                return (mc1) vy7Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override
    public final void x0(int i, int i2) {
        ((r99) this.b).n(i, i2, null);
    }

    @Override
    public final long z() {
        ydb ydbVar = ((ndb) this.b).Q1;
        if (ydbVar != null) {
            return ydbVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    private final void U() {
    }

    private final void V() {
    }

    @Override
    public final void A() {
    }

    @Override
    public final void reset() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void x() {
    }

    private final void N(String str) {
    }

    private final void y(oj7 oj7Var) {
    }

    @Override
    public final void onRenderedFirstFrame(tj tjVar) {
    }

    @Override
    public final void onSeekFinished(tj tjVar) {
    }

    @Override
    public final void onSeekStarted(tj tjVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void onError(bic bicVar, Exception exc) {
    }

    public hk4(MediaInfo mediaInfo) {
        this.a = (byte) 17;
        iv6 iv6Var = new iv6(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.b = iv6Var;
        } else {
            kr5.i("media cannot be null.");
            throw null;
        }
    }

    public hk4(JSONObject jSONObject) {
        this.a = (byte) 17;
        this.b = new iv6(jSONObject);
    }

    public hk4(byte b) {
        this.a = b;
        switch (b) {
            case 19:
                this.b = new b08();
                return;
            default:
                return;
        }
    }

    public hk4(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = (byte) 3;
        this.b = new GestureDetector(context, onGestureListener, null);
    }

    public hk4(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = (byte) 8;
        if (Build.VERSION.SDK_INT >= 25) {
            this.b = new gr5(uri, clipDescription, uri2);
        } else {
            this.b = new zm3(uri, clipDescription, uri2, (byte) 11);
        }
    }

    public hk4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public hk4(String str, int i, int i2) {
        this.a = (byte) 1;
        this.b = a.b.getSharedPreferences(b00.h(i, i2, str, "_"), 0);
    }
}
