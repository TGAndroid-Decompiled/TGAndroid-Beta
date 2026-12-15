package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.media.Rating;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Editable;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import androidx.profileinstaller.ProfileInstallReceiver;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class v64 implements uf9, zoc, le6, cq5, sd1, yp5, nj9, vz7, ak4, t58, v22, hh9, q6d, m2c, r39 {
    public Object a;

    public v64(byte b) {
        switch (b) {
            case 10:
                this.a = new s68(10);
                return;
            case 13:
                this.a = Collections.newSetFromMap(new WeakHashMap());
                return;
            case 18:
                this.a = new Bundle();
                return;
            case 27:
                this.a = new Paint(2);
                return;
            default:
                this.a = new pv4(5, 1.0f, false, (byte) 0);
                return;
        }
    }

    public static qe6 j0(Looper looper, Object obj, String str) {
        j7f.i(obj, "Listener must not be null");
        j7f.i(looper, "Looper must not be null");
        return new qe6(looper, obj, str);
    }

    public static void o0(String str, TreeMap treeMap) {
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
    public final void A(p1 p1Var) {
        p1Var.run();
    }

    @Override
    public final void B(boolean z, float f) {
        jv8 jv8Var = (jv8) this.a;
        dib dibVar = jv8Var.d;
        if (dibVar != null) {
            dibVar.Z = f;
            dibVar.j = true;
            tpc tpcVar = jv8Var.e;
            if (tpcVar != null && tpcVar.U() != -9223372036854775807L) {
                jv8Var.m(f * ((float) jv8Var.e.U()));
            }
        }
    }

    @Override
    public final void C() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        b32 b32Var;
        r98 r98Var = (r98) this.a;
        if (r98Var.getParentActivity() != null && (b32Var = r98Var.S0) != null) {
            if (i != 8) {
                if (i == 7) {
                    b32Var.W(true);
                } else {
                    b32Var.Y(i);
                    r98Var.J1(i);
                    return;
                }
            }
            HashMap<Object, Object> selectedPhotos = r98Var.S0.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = r98Var.S0.p1.getSelectedPhotosOrder();
            if (!selectedPhotos.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                    tu6 tu6Var = (tu6) selectedPhotos.get(selectedPhotosOrder.get(i4));
                    ?? obj = new Object();
                    String str = tu6Var.h;
                    if (str != null) {
                        obj.c = str;
                    } else {
                        obj.c = tu6Var.I;
                    }
                    arrayList.add(obj);
                    tu6Var.e();
                }
                r98Var.K1(arrayList);
            }
        }
    }

    @Override
    public final long D() {
        return ((yk8) this.a).getCaptionsVideoPosition();
    }

    @Override
    public final boolean E() {
        return true;
    }

    @Override
    public final void F(float f) {
        jv8 jv8Var = (jv8) this.a;
        dib dibVar = jv8Var.d;
        if (dibVar == null) {
            return;
        }
        dibVar.s0 = f;
        dibVar.j = true;
        jv8Var.y(true);
    }

    @Override
    public final void G(boolean z) {
        jv8 jv8Var = (jv8) this.a;
        if (jv8Var.i()) {
            jv8Var.F.getClass();
        }
        jv8Var.x(-4, z);
    }

    @Override
    public final void H(Canvas canvas, e6d e6dVar) {
        Paint paint = (Paint) this.a;
        paint.setAlpha(e6dVar.a);
        canvas.save();
        canvas.concat(e6dVar.c);
        canvas.drawBitmap(e6dVar.h, 0.0f, 0.0f, paint);
        canvas.restore();
    }

    @Override
    public final void I(float f, int i) {
        ArrayList arrayList;
        jv8 jv8Var = (jv8) this.a;
        dib dibVar = jv8Var.d;
        if (dibVar != null && (arrayList = dibVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((dib) jv8Var.d.T.get(i)).P = f;
        }
    }

    @Override
    public final FrameLayout J() {
        return (yk8) this.a;
    }

    @Override
    public final long K() {
        return ((yk8) this.a).getCaptionsTrimEnd();
    }

    @Override
    public final void K1(float f) {
        ykb ykbVar = (ykb) this.a;
        qf8.e(ykbVar.g1).k(String.valueOf(e21.a.indexOf(ykbVar.p0.getCurrentBrush())), f);
        jqb jqbVar = ykbVar.b1;
        jqbVar.c = f;
        ykbVar.y0(jqbVar, null, false);
    }

    @Override
    public final void L(float f) {
        jv8 jv8Var = (jv8) this.a;
        dib dibVar = jv8Var.d;
        if (dibVar == null) {
            return;
        }
        dibVar.P = f;
        jv8Var.b();
    }

    @Override
    public final void M0() {
        bm.w1(((r98) this.a).fragmentView.findFocus());
    }

    @Override
    public final int N(int i) {
        return 0;
    }

    @Override
    public final void O(bk4 bk4Var, boolean z) {
        rs1 rs1Var = ((mt7) this.a).x;
        if (rs1Var != null) {
            rs1Var.E(bk4Var.a);
        }
    }

    @Override
    public final void P(long j) {
        jv8 jv8Var = (jv8) this.a;
        dib dibVar = jv8Var.d;
        if (dibVar == null) {
            return;
        }
        dibVar.r0 = j;
        dibVar.j = true;
        jv8Var.y(true);
    }

    @Override
    public final void Q(boolean z) {
        ny9 ny9Var;
        ulb ulbVar = ((jlb) ((jv8) this.a)).D0;
        ykb ykbVar = ulbVar.w1;
        if (ykbVar != null) {
            ny9 ny9Var2 = null;
            if (!z) {
                if (ykbVar.getSelectedEntity() instanceof ny9) {
                    ulbVar.w1.x0(null, true);
                }
            } else if (!(ykbVar.getSelectedEntity() instanceof ny9)) {
                m58 m58Var = ulbVar.w1.s0;
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 < m58Var.getChildCount()) {
                        View childAt = m58Var.getChildAt(i2);
                        if (childAt instanceof ny9) {
                            ny9Var = (ny9) childAt;
                            break;
                        }
                        i2++;
                    } else {
                        ny9Var = null;
                        break;
                    }
                }
                if (ny9Var != null) {
                    ykb ykbVar2 = ulbVar.w1;
                    m58 m58Var2 = ykbVar2.s0;
                    while (true) {
                        if (i >= m58Var2.getChildCount()) {
                            break;
                        }
                        View childAt2 = m58Var2.getChildAt(i);
                        if (childAt2 instanceof ny9) {
                            ny9Var2 = (ny9) childAt2;
                            break;
                        }
                        i++;
                    }
                    ykbVar2.x0(ny9Var2, true);
                }
            }
        }
    }

    @Override
    public final void R(float f, int i) {
        ArrayList arrayList;
        jv8 jv8Var = (jv8) this.a;
        dib dibVar = jv8Var.d;
        if (dibVar != null && (arrayList = dibVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((dib) jv8Var.d.T.get(i)).V = f;
        }
    }

    @Override
    public final void S(View view, boolean z) {
        if (z == ((zh8) this.a).Y && (view instanceof tg8)) {
            tg8 tg8Var = (tg8) view;
            tg8Var.y.d(tg8Var);
        }
    }

    @Override
    public final long T() {
        return ((yk8) this.a).getCaptionsTrimStart();
    }

    @Override
    public final void U(float f) {
        jv8 jv8Var = (jv8) this.a;
        dib dibVar = jv8Var.d;
        if (dibVar == null) {
            return;
        }
        dibVar.F = f;
        dibVar.j = true;
        jv8Var.w(true);
    }

    @Override
    public final boolean U1() {
        return false;
    }

    @Override
    public final boolean V() {
        return false;
    }

    @Override
    public final void W(yd1 yd1Var) {
        ((yk8) this.a).U(yd1Var);
    }

    @Override
    public final void X(float f) {
        jv8 jv8Var = (jv8) this.a;
        dib dibVar = jv8Var.d;
        if (dibVar == null) {
            return;
        }
        dibVar.E = f;
        dibVar.j = true;
        jv8Var.w(true);
    }

    @Override
    public final void Y() {
        xk8 xk8Var = (xk8) this.a;
        xk8Var.b.a.i();
        xk8Var.x.setViewHidden(false);
        PhotoViewer photoViewer = xk8Var.L;
        Drawable[] drawableArr = PhotoViewer.f9;
        photoViewer.g2(true, true);
    }

    @Override
    public final void Z(float f, int i) {
        ArrayList arrayList;
        jv8 jv8Var = (jv8) this.a;
        dib dibVar = jv8Var.d;
        if (dibVar != null && (arrayList = dibVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((dib) jv8Var.d.T.get(i)).W = f;
        }
    }

    @Override
    public final void a0(float f) {
        dib dibVar = ((jv8) this.a).d;
        if (dibVar == null) {
            return;
        }
        dibVar.a0 = f;
        dibVar.j = true;
    }

    @Override
    public final boolean b() {
        return !((mt7) this.a).N;
    }

    @Override
    public final void b0() {
        ((jv8) this.a).p(null);
    }

    @Override
    public final void c(int i) {
        wn2 wn2Var = ((jv8) this.a).F;
        if (wn2Var != null) {
            ArrayList arrayList = wn2Var.h;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                vn2 vn2Var = (vn2) obj;
                if (vn2Var.a == i) {
                    vn2Var.b.e(true, 1.0f);
                    wn2Var.invalidate();
                    return;
                }
            }
        }
    }

    @Override
    public final boolean c0(int i) {
        Object obj;
        zh8 zh8Var = (zh8) this.a;
        iu6 iu6Var = zh8Var.K;
        if (iu6Var != null) {
            obj = Integer.valueOf(((tu6) iu6Var.e.get(i)).C);
        } else {
            obj = ((xu6) zh8Var.f.get(i)).B;
        }
        return zh8Var.b.containsKey(obj);
    }

    @Override
    public final void d() {
        ((mt7) this.a).w();
    }

    @Override
    public final void d0(long j) {
        q94 q94Var;
        PhotoViewer photoViewer = ((yk8) this.a).U1;
        tpc tpcVar = photoViewer.G2;
        if (tpcVar != null && (q94Var = tpcVar.d) != null && q94Var.c0()) {
            photoViewer.G2.o0(j);
        }
    }

    @Override
    public final void e() {
        ((yk4) this.a).j0.finish();
    }

    @Override
    public final void e0(float f) {
        jv8 jv8Var = (jv8) this.a;
        dib dibVar = jv8Var.d;
        if (dibVar == null) {
            return;
        }
        dibVar.t0 = f;
        dibVar.j = true;
        jv8Var.y(true);
    }

    @Override
    public final void e2(int i, int i2) {
        ((y05) this.a).r1.n(i + 1, i2, null);
    }

    @Override
    public final boolean f(dk4 dk4Var) {
        return false;
    }

    @Override
    public final void f0(int i, long j) {
        ArrayList arrayList;
        jv8 jv8Var = (jv8) this.a;
        dib dibVar = jv8Var.d;
        if (dibVar != null && (arrayList = dibVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((dib) jv8Var.d.T.get(i)).X = j;
        }
    }

    @Override
    public final boolean mo4g(float f, float f2, int i, View view) {
        yk4 yk4Var = (yk4) this.a;
        if (view instanceof ioa) {
            yk4Var.f(((ioa) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof loa) {
            yk4Var.f(((loa) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof eoa) {
            yk4Var.f(((eoa) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof mz2) {
            yk4Var.f(((mz2) view).getMessageObject(), view, 0);
            return true;
        } else {
            if (view instanceof ki3) {
                if (!yk4Var.p0.u()) {
                    ki3 ki3Var = (ki3) view;
                    if (ki3Var.Z(f)) {
                        yk4Var.j0.w(ki3Var);
                        return true;
                    }
                }
                yk4Var.f(((ki3) view).getMessage(), view, 0);
            }
            return true;
        }
    }

    @Override
    public final void g0(g74 g74Var) {
        ((yk8) this.a).m0(g74Var);
    }

    @Override
    public final float get() {
        ykb ykbVar = (ykb) this.a;
        e21 currentBrush = ykbVar.p0.getCurrentBrush();
        int i = ykbVar.g1;
        if (currentBrush == null) {
            return qf8.e(i).i;
        }
        return qf8.e(i).f(String.valueOf(e21.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override
    public final void h(float f) {
        ((yk4) this.a).j0.h(f);
    }

    @Override
    public final void h0() {
        ((xk8) this.a).x.setViewHidden(true);
    }

    @Override
    public final void i(int i, Serializable serializable) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i != 6 && i != 7 && i != 8) {
            Log.d("ProfileInstaller", str);
        } else {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        }
        ((ProfileInstallReceiver) this.a).setResultCode(i);
    }

    public final void i0(StringBuilder sb, Iterator it) {
        a36 a36Var = (a36) this.a;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(a36.e(entry.getKey()));
            sb.append("=");
            sb.append(a36.e(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) a36Var.b);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(a36.e(entry2.getKey()));
                sb.append("=");
                sb.append(a36.e(entry2.getValue()));
            }
        }
    }

    @Override
    public final void invalidate() {
        ((tp4) this.a).o.invalidate();
    }

    @Override
    public final void j(float f) {
        jv8 jv8Var = (jv8) this.a;
        dib dibVar = jv8Var.d;
        if (dibVar == null) {
            return;
        }
        dibVar.u0 = f;
        dibVar.j = true;
        jv8Var.b();
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void k0(long j) {
        jv8 jv8Var = (jv8) this.a;
        dib dibVar = jv8Var.d;
        if (dibVar == null) {
            return;
        }
        dibVar.D = j;
        dibVar.j = true;
        jv8Var.w(true);
    }

    @Override
    public final void l(boolean z) {
        yk8 yk8Var = (yk8) this.a;
        PhotoViewer photoViewer = yk8Var.U1;
        tpc tpcVar = photoViewer.G2;
        if (tpcVar != null) {
            if (z) {
                if (tpcVar.c0()) {
                    yk8Var.T1 = true;
                    photoViewer.m();
                    photoViewer.G2.f0();
                }
            } else if (yk8Var.T1) {
                yk8Var.T1 = false;
                if (!photoViewer.H2 && !photoViewer.T0()) {
                    photoViewer.G2.g0();
                }
            }
        }
    }

    public final android.view.ViewGroup l0(android.app.Activity r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v64.l0(android.app.Activity, int):android.view.ViewGroup");
    }

    @Override
    public final void l1(int i, int i2) {
        ((y05) this.a).r1.q(i + 1, i2);
    }

    @Override
    public final void m(boolean z) {
        zh8 zh8Var = (zh8) this.a;
        zh8Var.X = z ? (byte) 1 : (byte) 0;
        if (z) {
            zh8.b0(zh8Var).getView().requestDisallowInterceptTouchEvent(true);
        }
        zh8Var.L.i1(true);
    }

    public final void m0() {
        ((ft4) this.a).d.R();
    }

    @Override
    public final void n(float f) {
        jv8 jv8Var = (jv8) this.a;
        dib dibVar = jv8Var.d;
        if (dibVar == null) {
            return;
        }
        dibVar.G = f;
        dibVar.j = true;
        jv8Var.b();
    }

    public final void n0(d27 d27Var, i17 i17Var, ArrayList arrayList) {
        v55 v55Var = (v55) this.a;
        if (d27Var == v55Var.y && i17Var != null) {
            l27 l27Var = v55Var.x.a;
            String d = i17Var.d();
            m27 m27Var = new m27(l27Var, d, v55Var.b(l27Var, d), false);
            m27Var.i(i17Var);
            if (v55Var.d != m27Var) {
                v55Var.h(v55Var, m27Var, v55Var.y, 3, v55Var.x, arrayList);
                v55Var.x = null;
                v55Var.y = null;
            }
        } else if (d27Var == v55Var.e) {
            if (i17Var != null) {
                v55Var.n(v55Var.d, i17Var);
            }
            v55Var.d.n(arrayList);
        }
    }

    @Override
    public final FrameLayout o() {
        return ((yk8) this.a).U1.f0;
    }

    @Override
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ((bk6) this.a).m(location);
    }

    @Override
    public final void p(long j, boolean z) {
        jv8 jv8Var = (jv8) this.a;
        if (!z) {
            jv8Var.m(j);
            return;
        }
        tpc tpcVar = jv8Var.e;
        if (tpcVar != null) {
            tpcVar.p0(j, true);
        } else if (jv8Var.i()) {
            jv8Var.F.m(j, true);
        } else {
            tpc tpcVar2 = jv8Var.E;
            if (tpcVar2 != null) {
                tpcVar2.p0(j, false);
            }
        }
    }

    public final defpackage.km7 p0(defpackage.yd3 r17, defpackage.ds5 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v64.p0(yd3, ds5, int):km7");
    }

    @Override
    public final yxb q() {
        return ((yk8) this.a).r1;
    }

    @Override
    public final void q0(int i, int i2) {
        ((y05) this.a).r1.p(i + 1, i2);
    }

    @Override
    public final yd1 r() {
        return ((yk8) this.a).W();
    }

    public final void r0(String str, Bitmap bitmap) {
        Integer num = (Integer) uz6.c.get(str);
        if (num != null && num.intValue() != 2) {
            gi6.j(io4.x("The ", str, " key cannot be used to put a Bitmap"));
        } else {
            ((Bundle) this.a).putParcelable(str, bitmap);
        }
    }

    @Override
    public final ndd r1(View view, ndd nddVar) {
        bd7 bd7Var = (bd7) this.a;
        uw5 I0 = bm.I0(nddVar, false);
        bd7Var.d = I0;
        bd7Var.G.setPadding(I0.a, I0.b, I0.c, I0.d);
        bd7Var.F.requestLayout();
        return ndd.b;
    }

    @Override
    public final void s() {
        xk8 xk8Var = (xk8) this.a;
        xk8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new sf6(xk8Var, (byte) 4)).setInterpolator(f73.h);
    }

    public final void s0(long j, String str) {
        Integer num = (Integer) uz6.c.get(str);
        if (num != null && num.intValue() != 0) {
            gi6.j(io4.x("The ", str, " key cannot be used to put a long"));
        } else {
            ((Bundle) this.a).putLong(str, j);
        }
    }

    @Override
    public final boolean t(int i) {
        if (((zh8) this.a).M.d(i) == 0) {
            return true;
        }
        return false;
    }

    public final void t0(String str, wb9 wb9Var) {
        Rating rating;
        float f = wb9Var.b;
        Integer num = (Integer) uz6.c.get(str);
        if (num != null && num.intValue() != 3) {
            gi6.j(io4.x("The ", str, " key cannot be used to put a Rating"));
            return;
        }
        Bundle bundle = (Bundle) this.a;
        Rating rating2 = wb9Var.c;
        if (rating2 == null) {
            boolean b = wb9Var.b();
            int i = wb9Var.a;
            if (b) {
                boolean z = true;
                switch (i) {
                    case 1:
                        if (i != 1 || f != 1.0f) {
                            z = false;
                        }
                        rating2 = Rating.newHeartRating(z);
                        wb9Var.c = rating2;
                        break;
                    case 2:
                        if (i != 2 || f != 1.0f) {
                            z = false;
                        }
                        rating2 = Rating.newThumbRating(z);
                        wb9Var.c = rating2;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        rating2 = Rating.newStarRating(i, wb9Var.a());
                        wb9Var.c = rating2;
                        break;
                    case 6:
                        rating2 = Rating.newPercentageRating((i == 6 && wb9Var.b()) ? -1.0f : -1.0f);
                        wb9Var.c = rating2;
                        break;
                    default:
                        rating = null;
                        break;
                }
                bundle.putParcelable(str, rating);
            }
            rating2 = Rating.newUnratedRating(i);
            wb9Var.c = rating2;
        }
        rating = rating2;
        bundle.putParcelable(str, rating);
    }

    public final void u0(String str, String str2) {
        Integer num = (Integer) uz6.c.get(str);
        if (num != null && num.intValue() != 1) {
            gi6.j(io4.x("The ", str, " key cannot be used to put a String"));
        } else {
            ((Bundle) this.a).putCharSequence(str, str2);
        }
    }

    public final void v0(CharSequence charSequence, String str) {
        Integer num = (Integer) uz6.c.get(str);
        if (num != null && num.intValue() != 1) {
            gi6.j(io4.x("The ", str, " key cannot be used to put a CharSequence"));
        } else {
            ((Bundle) this.a).putCharSequence(str, charSequence);
        }
    }

    public final void w0() {
        r89 r89Var = (r89) this.a;
        r89Var.getClass();
        try {
            yvd yvdVar = (yvd) r89Var.b;
            Parcel R = yvdVar.R();
            int i = jwd.a;
            R.writeInt(0);
            yvdVar.V(R, 2);
        } catch (RemoteException e) {
            xad.g(e);
        }
    }

    @Override
    public final yd1 x() {
        d56 d56Var = ((yk8) this.a).A0;
        for (int i = 0; i < d56Var.getChildCount(); i++) {
            if (d56Var.getChildAt(i) instanceof yd1) {
                return (yd1) d56Var.getChildAt(i);
            }
        }
        return null;
    }

    public final void x0() {
        r89 r89Var = (r89) this.a;
        r89Var.getClass();
        try {
            yvd yvdVar = (yvd) r89Var.b;
            Parcel R = yvdVar.R();
            int i = jwd.a;
            R.writeInt(0);
            yvdVar.V(R, 3);
        } catch (RemoteException e) {
            xad.g(e);
        }
    }

    @Override
    public final void y() {
        jv8 jv8Var = (jv8) this.a;
        jv8Var.s(null, null, true);
        ulb ulbVar = ((jlb) jv8Var).D0;
        jlb jlbVar = ulbVar.Y0;
        if (jlbVar != null) {
            jlbVar.s(null, null, true);
        }
        ykb ykbVar = ulbVar.w1;
        if (ykbVar != null) {
            ykbVar.h0();
        }
        klb klbVar = ulbVar.d1;
        if (klbVar != null) {
            klbVar.setHasRoundVideo(false);
        }
        dib dibVar = ulbVar.L1;
        if (dibVar != null) {
            File file = dibVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                dibVar = ulbVar.L1;
                dibVar.o0 = null;
            }
            if (dibVar.p0 != null) {
                try {
                    new File(ulbVar.L1.p0).delete();
                } catch (Exception unused2) {
                }
                ulbVar.L1.p0 = null;
            }
        }
    }

    public final void y0() {
        r89 r89Var = (r89) this.a;
        r89Var.getClass();
        try {
            yvd yvdVar = (yvd) r89Var.b;
            Parcel R = yvdVar.R();
            int i = jwd.a;
            R.writeInt(0);
            yvdVar.V(R, 1);
        } catch (RemoteException e) {
            xad.g(e);
        }
    }

    @Override
    public final void z(int i, int i2) {
        ((y05) this.a).r1.j(i + 1, i2 + 1);
    }

    public final void z0(yo5 yo5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list != null && (str = (String) list.get(0)) != null && str.length() != 0) {
            synchronized (((t9d) this.a).c) {
            }
            throw new f28(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), yo5Var);
        }
    }

    @Override
    public final void B0() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void T0(Object obj) {
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void i1(TLRPC.User user) {
    }

    @Override
    public final void v(int i) {
    }

    @Override
    public final void M(int i, int i2) {
    }

    public v64(Object obj) {
        this.a = obj;
    }

    @Override
    public final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
