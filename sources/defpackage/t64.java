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
public final class t64 implements rf9, soc, je6, aq5, sd1, wp5, kj9, sz7, yj4, q58, v22, eh9, g6d, e2c, o39 {
    public Object a;

    public t64(byte b) {
        switch (b) {
            case 10:
                this.a = new p68(10);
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
                this.a = new nv4(5, 1.0f, false, (byte) 0);
                return;
        }
    }

    public static oe6 j0(Looper looper, Object obj, String str) {
        z6f.i(obj, "Listener must not be null");
        z6f.i(looper, "Looper must not be null");
        return new oe6(looper, obj, str);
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
        gv8 gv8Var = (gv8) this.a;
        whb whbVar = gv8Var.d;
        if (whbVar != null) {
            whbVar.Z = f;
            whbVar.j = true;
            mpc mpcVar = gv8Var.e;
            if (mpcVar != null && mpcVar.U() != -9223372036854775807L) {
                gv8Var.m(f * ((float) gv8Var.e.U()));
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
        o98 o98Var = (o98) this.a;
        if (o98Var.getParentActivity() != null && (b32Var = o98Var.S0) != null) {
            if (i != 8) {
                if (i == 7) {
                    b32Var.W(true);
                } else {
                    b32Var.Y(i);
                    o98Var.J1(i);
                    return;
                }
            }
            HashMap<Object, Object> selectedPhotos = o98Var.S0.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = o98Var.S0.p1.getSelectedPhotosOrder();
            if (!selectedPhotos.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                    qu6 qu6Var = (qu6) selectedPhotos.get(selectedPhotosOrder.get(i4));
                    ?? obj = new Object();
                    String str = qu6Var.h;
                    if (str != null) {
                        obj.c = str;
                    } else {
                        obj.c = qu6Var.I;
                    }
                    arrayList.add(obj);
                    qu6Var.e();
                }
                o98Var.K1(arrayList);
            }
        }
    }

    @Override
    public final long D() {
        return ((vk8) this.a).getCaptionsVideoPosition();
    }

    @Override
    public final boolean E() {
        return true;
    }

    @Override
    public final void F(float f) {
        gv8 gv8Var = (gv8) this.a;
        whb whbVar = gv8Var.d;
        if (whbVar == null) {
            return;
        }
        whbVar.s0 = f;
        whbVar.j = true;
        gv8Var.y(true);
    }

    @Override
    public final void G(boolean z) {
        gv8 gv8Var = (gv8) this.a;
        if (gv8Var.i()) {
            gv8Var.F.getClass();
        }
        gv8Var.x(-4, z);
    }

    @Override
    public final void H(Canvas canvas, u5d u5dVar) {
        Paint paint = (Paint) this.a;
        paint.setAlpha(u5dVar.a);
        canvas.save();
        canvas.concat(u5dVar.c);
        canvas.drawBitmap(u5dVar.h, 0.0f, 0.0f, paint);
        canvas.restore();
    }

    @Override
    public final void I(float f, int i) {
        ArrayList arrayList;
        gv8 gv8Var = (gv8) this.a;
        whb whbVar = gv8Var.d;
        if (whbVar != null && (arrayList = whbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((whb) gv8Var.d.T.get(i)).P = f;
        }
    }

    @Override
    public final FrameLayout J() {
        return (vk8) this.a;
    }

    @Override
    public final long K() {
        return ((vk8) this.a).getCaptionsTrimEnd();
    }

    @Override
    public final void K1(float f) {
        rkb rkbVar = (rkb) this.a;
        nf8.e(rkbVar.g1).k(String.valueOf(e21.a.indexOf(rkbVar.p0.getCurrentBrush())), f);
        cqb cqbVar = rkbVar.b1;
        cqbVar.c = f;
        rkbVar.y0(cqbVar, null, false);
    }

    @Override
    public final void L(float f) {
        gv8 gv8Var = (gv8) this.a;
        whb whbVar = gv8Var.d;
        if (whbVar == null) {
            return;
        }
        whbVar.P = f;
        gv8Var.b();
    }

    @Override
    public final void M0() {
        bm.w1(((o98) this.a).fragmentView.findFocus());
    }

    @Override
    public final int N(int i) {
        return 0;
    }

    @Override
    public final void O(zj4 zj4Var, boolean z) {
        rs1 rs1Var = ((jt7) this.a).x;
        if (rs1Var != null) {
            rs1Var.E(zj4Var.a);
        }
    }

    @Override
    public final void P(long j) {
        gv8 gv8Var = (gv8) this.a;
        whb whbVar = gv8Var.d;
        if (whbVar == null) {
            return;
        }
        whbVar.r0 = j;
        whbVar.j = true;
        gv8Var.y(true);
    }

    @Override
    public final void Q(boolean z) {
        ky9 ky9Var;
        nlb nlbVar = ((clb) ((gv8) this.a)).D0;
        rkb rkbVar = nlbVar.w1;
        if (rkbVar != null) {
            ky9 ky9Var2 = null;
            if (!z) {
                if (rkbVar.getSelectedEntity() instanceof ky9) {
                    nlbVar.w1.x0(null, true);
                }
            } else if (!(rkbVar.getSelectedEntity() instanceof ky9)) {
                j58 j58Var = nlbVar.w1.s0;
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 < j58Var.getChildCount()) {
                        View childAt = j58Var.getChildAt(i2);
                        if (childAt instanceof ky9) {
                            ky9Var = (ky9) childAt;
                            break;
                        }
                        i2++;
                    } else {
                        ky9Var = null;
                        break;
                    }
                }
                if (ky9Var != null) {
                    rkb rkbVar2 = nlbVar.w1;
                    j58 j58Var2 = rkbVar2.s0;
                    while (true) {
                        if (i >= j58Var2.getChildCount()) {
                            break;
                        }
                        View childAt2 = j58Var2.getChildAt(i);
                        if (childAt2 instanceof ky9) {
                            ky9Var2 = (ky9) childAt2;
                            break;
                        }
                        i++;
                    }
                    rkbVar2.x0(ky9Var2, true);
                }
            }
        }
    }

    @Override
    public final void R(float f, int i) {
        ArrayList arrayList;
        gv8 gv8Var = (gv8) this.a;
        whb whbVar = gv8Var.d;
        if (whbVar != null && (arrayList = whbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((whb) gv8Var.d.T.get(i)).V = f;
        }
    }

    @Override
    public final void S(View view, boolean z) {
        if (z == ((wh8) this.a).Y && (view instanceof qg8)) {
            qg8 qg8Var = (qg8) view;
            qg8Var.y.d(qg8Var);
        }
    }

    @Override
    public final long T() {
        return ((vk8) this.a).getCaptionsTrimStart();
    }

    @Override
    public final void U(float f) {
        gv8 gv8Var = (gv8) this.a;
        whb whbVar = gv8Var.d;
        if (whbVar == null) {
            return;
        }
        whbVar.F = f;
        whbVar.j = true;
        gv8Var.w(true);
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
        ((vk8) this.a).U(yd1Var);
    }

    @Override
    public final void X(float f) {
        gv8 gv8Var = (gv8) this.a;
        whb whbVar = gv8Var.d;
        if (whbVar == null) {
            return;
        }
        whbVar.E = f;
        whbVar.j = true;
        gv8Var.w(true);
    }

    @Override
    public final void Y() {
        uk8 uk8Var = (uk8) this.a;
        uk8Var.b.a.i();
        uk8Var.x.setViewHidden(false);
        PhotoViewer photoViewer = uk8Var.L;
        Drawable[] drawableArr = PhotoViewer.f9;
        photoViewer.g2(true, true);
    }

    @Override
    public final void Z(float f, int i) {
        ArrayList arrayList;
        gv8 gv8Var = (gv8) this.a;
        whb whbVar = gv8Var.d;
        if (whbVar != null && (arrayList = whbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((whb) gv8Var.d.T.get(i)).W = f;
        }
    }

    @Override
    public final void a0(float f) {
        whb whbVar = ((gv8) this.a).d;
        if (whbVar == null) {
            return;
        }
        whbVar.a0 = f;
        whbVar.j = true;
    }

    @Override
    public final boolean b() {
        return !((jt7) this.a).N;
    }

    @Override
    public final void b0() {
        ((gv8) this.a).p(null);
    }

    @Override
    public final void c(int i) {
        wn2 wn2Var = ((gv8) this.a).F;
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
        wh8 wh8Var = (wh8) this.a;
        gu6 gu6Var = wh8Var.K;
        if (gu6Var != null) {
            obj = Integer.valueOf(((qu6) gu6Var.e.get(i)).C);
        } else {
            obj = ((uu6) wh8Var.f.get(i)).B;
        }
        return wh8Var.b.containsKey(obj);
    }

    @Override
    public final void d() {
        ((jt7) this.a).v();
    }

    @Override
    public final void d0(long j) {
        o94 o94Var;
        PhotoViewer photoViewer = ((vk8) this.a).U1;
        mpc mpcVar = photoViewer.G2;
        if (mpcVar != null && (o94Var = mpcVar.d) != null && o94Var.c0()) {
            photoViewer.G2.o0(j);
        }
    }

    @Override
    public final void e() {
        ((wk4) this.a).j0.finish();
    }

    @Override
    public final void e0(float f) {
        gv8 gv8Var = (gv8) this.a;
        whb whbVar = gv8Var.d;
        if (whbVar == null) {
            return;
        }
        whbVar.t0 = f;
        whbVar.j = true;
        gv8Var.y(true);
    }

    @Override
    public final void e2(int i, int i2) {
        ((w05) this.a).r1.n(i + 1, i2, null);
    }

    @Override
    public final boolean f(bk4 bk4Var) {
        return false;
    }

    @Override
    public final void f0(int i, long j) {
        ArrayList arrayList;
        gv8 gv8Var = (gv8) this.a;
        whb whbVar = gv8Var.d;
        if (whbVar != null && (arrayList = whbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((whb) gv8Var.d.T.get(i)).X = j;
        }
    }

    @Override
    public final boolean mo23g(float f, float f2, int i, View view) {
        wk4 wk4Var = (wk4) this.a;
        if (view instanceof foa) {
            wk4Var.f(((foa) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof ioa) {
            wk4Var.f(((ioa) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof boa) {
            wk4Var.f(((boa) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof mz2) {
            wk4Var.f(((mz2) view).getMessageObject(), view, 0);
            return true;
        } else {
            if (view instanceof ji3) {
                if (!wk4Var.p0.u()) {
                    ji3 ji3Var = (ji3) view;
                    if (ji3Var.Z(f)) {
                        wk4Var.j0.y(ji3Var);
                        return true;
                    }
                }
                wk4Var.f(((ji3) view).getMessage(), view, 0);
            }
            return true;
        }
    }

    @Override
    public final void g0(e74 e74Var) {
        ((vk8) this.a).m0(e74Var);
    }

    @Override
    public final float get() {
        rkb rkbVar = (rkb) this.a;
        e21 currentBrush = rkbVar.p0.getCurrentBrush();
        int i = rkbVar.g1;
        if (currentBrush == null) {
            return nf8.e(i).i;
        }
        return nf8.e(i).f(String.valueOf(e21.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override
    public final void h(float f) {
        ((wk4) this.a).j0.h(f);
    }

    @Override
    public final void h0() {
        ((uk8) this.a).x.setViewHidden(true);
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
        y26 y26Var = (y26) this.a;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(y26.e(entry.getKey()));
            sb.append("=");
            sb.append(y26.e(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) y26Var.b);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(y26.e(entry2.getKey()));
                sb.append("=");
                sb.append(y26.e(entry2.getValue()));
            }
        }
    }

    @Override
    public final void invalidate() {
        ((rp4) this.a).o.invalidate();
    }

    @Override
    public final void j(float f) {
        gv8 gv8Var = (gv8) this.a;
        whb whbVar = gv8Var.d;
        if (whbVar == null) {
            return;
        }
        whbVar.u0 = f;
        whbVar.j = true;
        gv8Var.b();
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void k0(long j) {
        gv8 gv8Var = (gv8) this.a;
        whb whbVar = gv8Var.d;
        if (whbVar == null) {
            return;
        }
        whbVar.D = j;
        whbVar.j = true;
        gv8Var.w(true);
    }

    @Override
    public final void l(boolean z) {
        vk8 vk8Var = (vk8) this.a;
        PhotoViewer photoViewer = vk8Var.U1;
        mpc mpcVar = photoViewer.G2;
        if (mpcVar != null) {
            if (z) {
                if (mpcVar.c0()) {
                    vk8Var.T1 = true;
                    photoViewer.m();
                    photoViewer.G2.f0();
                }
            } else if (vk8Var.T1) {
                vk8Var.T1 = false;
                if (!photoViewer.H2 && !photoViewer.T0()) {
                    photoViewer.G2.g0();
                }
            }
        }
    }

    public final android.view.ViewGroup l0(android.app.Activity r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t64.l0(android.app.Activity, int):android.view.ViewGroup");
    }

    @Override
    public final void l1(int i, int i2) {
        ((w05) this.a).r1.q(i + 1, i2);
    }

    @Override
    public final void m(boolean z) {
        wh8 wh8Var = (wh8) this.a;
        wh8Var.X = z ? (byte) 1 : (byte) 0;
        if (z) {
            wh8.b0(wh8Var).getView().requestDisallowInterceptTouchEvent(true);
        }
        wh8Var.L.i1(true);
    }

    public final void m0() {
        ((dt4) this.a).d.R();
    }

    @Override
    public final void n(float f) {
        gv8 gv8Var = (gv8) this.a;
        whb whbVar = gv8Var.d;
        if (whbVar == null) {
            return;
        }
        whbVar.G = f;
        whbVar.j = true;
        gv8Var.b();
    }

    public final void n0(a27 a27Var, f17 f17Var, ArrayList arrayList) {
        t55 t55Var = (t55) this.a;
        if (a27Var == t55Var.y && f17Var != null) {
            i27 i27Var = t55Var.x.a;
            String d = f17Var.d();
            j27 j27Var = new j27(i27Var, d, t55Var.b(i27Var, d), false);
            j27Var.i(f17Var);
            if (t55Var.d != j27Var) {
                t55Var.h(t55Var, j27Var, t55Var.y, 3, t55Var.x, arrayList);
                t55Var.x = null;
                t55Var.y = null;
            }
        } else if (a27Var == t55Var.e) {
            if (f17Var != null) {
                t55Var.n(t55Var.d, f17Var);
            }
            t55Var.d.n(arrayList);
        }
    }

    @Override
    public final FrameLayout o() {
        return ((vk8) this.a).U1.f0;
    }

    @Override
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ((zj6) this.a).m(location);
    }

    @Override
    public final void p(long j, boolean z) {
        gv8 gv8Var = (gv8) this.a;
        if (!z) {
            gv8Var.m(j);
            return;
        }
        mpc mpcVar = gv8Var.e;
        if (mpcVar != null) {
            mpcVar.p0(j, true);
        } else if (gv8Var.i()) {
            gv8Var.F.m(j, true);
        } else {
            mpc mpcVar2 = gv8Var.E;
            if (mpcVar2 != null) {
                mpcVar2.p0(j, false);
            }
        }
    }

    public final defpackage.hm7 p0(defpackage.yd3 r17, defpackage.bs5 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t64.p0(yd3, bs5, int):hm7");
    }

    @Override
    public final rxb q() {
        return ((vk8) this.a).r1;
    }

    @Override
    public final void q0(int i, int i2) {
        ((w05) this.a).r1.p(i + 1, i2);
    }

    @Override
    public final yd1 r() {
        return ((vk8) this.a).W();
    }

    public final void r0(String str, Bitmap bitmap) {
        Integer num = (Integer) rz6.c.get(str);
        if (num != null && num.intValue() != 2) {
            ei6.j(go4.x("The ", str, " key cannot be used to put a Bitmap"));
        } else {
            ((Bundle) this.a).putParcelable(str, bitmap);
        }
    }

    @Override
    public final edd r1(View view, edd eddVar) {
        yc7 yc7Var = (yc7) this.a;
        sw5 I0 = bm.I0(eddVar, false);
        yc7Var.d = I0;
        yc7Var.G.setPadding(I0.a, I0.b, I0.c, I0.d);
        yc7Var.F.requestLayout();
        return edd.b;
    }

    @Override
    public final void s() {
        uk8 uk8Var = (uk8) this.a;
        uk8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new qf6(uk8Var, (byte) 4)).setInterpolator(f73.h);
    }

    public final void s0(long j, String str) {
        Integer num = (Integer) rz6.c.get(str);
        if (num != null && num.intValue() != 0) {
            ei6.j(go4.x("The ", str, " key cannot be used to put a long"));
        } else {
            ((Bundle) this.a).putLong(str, j);
        }
    }

    @Override
    public final boolean t(int i) {
        if (((wh8) this.a).M.d(i) == 0) {
            return true;
        }
        return false;
    }

    public final void t0(String str, tb9 tb9Var) {
        Rating rating;
        float f = tb9Var.b;
        Integer num = (Integer) rz6.c.get(str);
        if (num != null && num.intValue() != 3) {
            ei6.j(go4.x("The ", str, " key cannot be used to put a Rating"));
            return;
        }
        Bundle bundle = (Bundle) this.a;
        Rating rating2 = tb9Var.c;
        if (rating2 == null) {
            boolean b = tb9Var.b();
            int i = tb9Var.a;
            if (b) {
                boolean z = true;
                switch (i) {
                    case 1:
                        if (i != 1 || f != 1.0f) {
                            z = false;
                        }
                        rating2 = Rating.newHeartRating(z);
                        tb9Var.c = rating2;
                        break;
                    case 2:
                        if (i != 2 || f != 1.0f) {
                            z = false;
                        }
                        rating2 = Rating.newThumbRating(z);
                        tb9Var.c = rating2;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        rating2 = Rating.newStarRating(i, tb9Var.a());
                        tb9Var.c = rating2;
                        break;
                    case 6:
                        rating2 = Rating.newPercentageRating((i == 6 && tb9Var.b()) ? -1.0f : -1.0f);
                        tb9Var.c = rating2;
                        break;
                    default:
                        rating = null;
                        break;
                }
                bundle.putParcelable(str, rating);
            }
            rating2 = Rating.newUnratedRating(i);
            tb9Var.c = rating2;
        }
        rating = rating2;
        bundle.putParcelable(str, rating);
    }

    public final void u0(String str, String str2) {
        Integer num = (Integer) rz6.c.get(str);
        if (num != null && num.intValue() != 1) {
            ei6.j(go4.x("The ", str, " key cannot be used to put a String"));
        } else {
            ((Bundle) this.a).putCharSequence(str, str2);
        }
    }

    public final void v0(CharSequence charSequence, String str) {
        Integer num = (Integer) rz6.c.get(str);
        if (num != null && num.intValue() != 1) {
            ei6.j(go4.x("The ", str, " key cannot be used to put a CharSequence"));
        } else {
            ((Bundle) this.a).putCharSequence(str, charSequence);
        }
    }

    public final void w0() {
        o89 o89Var = (o89) this.a;
        o89Var.getClass();
        try {
            ovd ovdVar = (ovd) o89Var.b;
            Parcel R = ovdVar.R();
            int i = zvd.a;
            R.writeInt(0);
            ovdVar.V(R, 2);
        } catch (RemoteException e) {
            oad.g(e);
        }
    }

    @Override
    public final yd1 x() {
        b56 b56Var = ((vk8) this.a).A0;
        for (int i = 0; i < b56Var.getChildCount(); i++) {
            if (b56Var.getChildAt(i) instanceof yd1) {
                return (yd1) b56Var.getChildAt(i);
            }
        }
        return null;
    }

    public final void x0() {
        o89 o89Var = (o89) this.a;
        o89Var.getClass();
        try {
            ovd ovdVar = (ovd) o89Var.b;
            Parcel R = ovdVar.R();
            int i = zvd.a;
            R.writeInt(0);
            ovdVar.V(R, 3);
        } catch (RemoteException e) {
            oad.g(e);
        }
    }

    @Override
    public final void y() {
        gv8 gv8Var = (gv8) this.a;
        gv8Var.s(null, null, true);
        nlb nlbVar = ((clb) gv8Var).D0;
        clb clbVar = nlbVar.Y0;
        if (clbVar != null) {
            clbVar.s(null, null, true);
        }
        rkb rkbVar = nlbVar.w1;
        if (rkbVar != null) {
            rkbVar.h0();
        }
        dlb dlbVar = nlbVar.d1;
        if (dlbVar != null) {
            dlbVar.setHasRoundVideo(false);
        }
        whb whbVar = nlbVar.L1;
        if (whbVar != null) {
            File file = whbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                whbVar = nlbVar.L1;
                whbVar.o0 = null;
            }
            if (whbVar.p0 != null) {
                try {
                    new File(nlbVar.L1.p0).delete();
                } catch (Exception unused2) {
                }
                nlbVar.L1.p0 = null;
            }
        }
    }

    public final void y0() {
        o89 o89Var = (o89) this.a;
        o89Var.getClass();
        try {
            ovd ovdVar = (ovd) o89Var.b;
            Parcel R = ovdVar.R();
            int i = zvd.a;
            R.writeInt(0);
            ovdVar.V(R, 1);
        } catch (RemoteException e) {
            oad.g(e);
        }
    }

    @Override
    public final void z(int i, int i2) {
        ((w05) this.a).r1.j(i + 1, i2 + 1);
    }

    public final void z0(wo5 wo5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list != null && (str = (String) list.get(0)) != null && str.length() != 0) {
            synchronized (((k9d) this.a).c) {
            }
            throw new c28(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), wo5Var);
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

    public t64(Object obj) {
        this.a = obj;
    }

    @Override
    public final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
