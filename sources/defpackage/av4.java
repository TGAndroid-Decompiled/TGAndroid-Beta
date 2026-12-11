package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.SurfaceTexture;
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
public final class av4 implements nd6, fp5, pd1, bp5, ii9, ty7, mj4, o48, v22, cg9, n4d, n0c, l29, h79, rnc {
    public Object a;

    public av4(byte b) {
        switch (b) {
            case 6:
                this.a = new o58(10);
                return;
            case 9:
                this.a = Collections.newSetFromMap(new WeakHashMap());
                return;
            case 14:
                this.a = new Bundle();
                return;
            case 23:
                this.a = new Paint(2);
                return;
            default:
                this.a = new zu4(5, 1.0f, false, (byte) 0);
                return;
        }
    }

    public static sd6 R(Looper looper, Object obj, String str) {
        f5f.i(obj, "Listener must not be null");
        f5f.i(looper, "Looper must not be null");
        return new sd6(looper, obj, str);
    }

    public static void X(String str, TreeMap treeMap) {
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
    public final boolean A() {
        return true;
    }

    @Override
    public final boolean A0(int i) {
        Object obj;
        vg8 vg8Var = (vg8) this.a;
        lt6 lt6Var = vg8Var.K;
        if (lt6Var != null) {
            obj = Integer.valueOf(((vt6) lt6Var.e.get(i)).C);
        } else {
            obj = ((zt6) vg8Var.f.get(i)).B;
        }
        return vg8Var.b.containsKey(obj);
    }

    @Override
    public final void B(long j, boolean z) {
        gu8 gu8Var = (gu8) this.a;
        if (!z) {
            gu8Var.m(j);
            return;
        }
        tnc tncVar = gu8Var.e;
        if (tncVar != null) {
            tncVar.p0(j, true);
        } else if (gu8Var.i()) {
            gu8Var.F.m(j, true);
        } else {
            tnc tncVar2 = gu8Var.E;
            if (tncVar2 != null) {
                tncVar2.p0(j, false);
            }
        }
    }

    @Override
    public final void B0(float f, int i) {
        ArrayList arrayList;
        gu8 gu8Var = (gu8) this.a;
        kgb kgbVar = gu8Var.d;
        if (kgbVar != null && (arrayList = kgbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((kgb) gu8Var.d.T.get(i)).P = f;
        }
    }

    @Override
    public final boolean C(int i) {
        if (((vg8) this.a).M.d(i) == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final long D() {
        return ((vj8) this.a).getCaptionsVideoPosition();
    }

    @Override
    public final void D0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        b32 b32Var;
        m88 m88Var = (m88) this.a;
        if (m88Var.getParentActivity() != null && (b32Var = m88Var.S0) != null) {
            if (i != 8) {
                if (i == 7) {
                    b32Var.W(true);
                } else {
                    b32Var.Y(i);
                    m88Var.J1(i);
                    return;
                }
            }
            HashMap<Object, Object> selectedPhotos = m88Var.S0.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = m88Var.S0.p1.getSelectedPhotosOrder();
            if (!selectedPhotos.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                    vt6 vt6Var = (vt6) selectedPhotos.get(selectedPhotosOrder.get(i4));
                    ?? obj = new Object();
                    String str = vt6Var.h;
                    if (str != null) {
                        obj.c = str;
                    } else {
                        obj.c = vt6Var.I;
                    }
                    arrayList.add(obj);
                    vt6Var.e();
                }
                m88Var.K1(arrayList);
            }
        }
    }

    @Override
    public final void E(Canvas canvas, b4d b4dVar) {
        Paint paint = (Paint) this.a;
        paint.setAlpha(b4dVar.a);
        canvas.save();
        canvas.concat(b4dVar.c);
        canvas.drawBitmap(b4dVar.h, 0.0f, 0.0f, paint);
        canvas.restore();
    }

    @Override
    public final boolean E0() {
        return false;
    }

    @Override
    public final void F(i79 i79Var) {
        r79 r79Var = (r79) this.a;
        FrameLayout frameLayout = r79Var.f;
        if (frameLayout != null) {
            frameLayout.removeView(i79Var);
        }
        if (r79Var.G == i79Var) {
            r79Var.G = null;
        }
        f89 f89Var = r79Var.d;
        if (f89Var != null) {
            f89Var.setScanHidden(false);
        }
    }

    @Override
    public final kbd F0(View view, kbd kbdVar) {
        dc7 dc7Var = (dc7) this.a;
        xv5 I0 = am.I0(kbdVar, false);
        dc7Var.d = I0;
        dc7Var.G.setPadding(I0.a, I0.b, I0.c, I0.d);
        dc7Var.F.requestLayout();
        return kbd.b;
    }

    @Override
    public final FrameLayout G() {
        return (vj8) this.a;
    }

    @Override
    public final void H() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override
    public final void H0(float f) {
        gu8 gu8Var = (gu8) this.a;
        kgb kgbVar = gu8Var.d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.P = f;
        gu8Var.b();
    }

    @Override
    public final void I(int i, int i2) {
        ((g05) this.a).r1.p(i + 1, i2);
    }

    @Override
    public final long J() {
        return ((vj8) this.a).getCaptionsTrimEnd();
    }

    @Override
    public final void J0(int i, int i2) {
        ((g05) this.a).r1.n(i + 1, i2, null);
    }

    @Override
    public final void K() {
        uj8 uj8Var = (uj8) this.a;
        uj8Var.b.a.j();
        uj8Var.x.setViewHidden(false);
        PhotoViewer photoViewer = uj8Var.L;
        Drawable[] drawableArr = PhotoViewer.f9;
        photoViewer.g2(true, true);
    }

    @Override
    public final void L() {
        ((uj8) this.a).x.setViewHidden(true);
    }

    @Override
    public final long M() {
        return ((vj8) this.a).getCaptionsTrimStart();
    }

    @Override
    public final void N(vd1 vd1Var) {
        ((vj8) this.a).U(vd1Var);
    }

    @Override
    public final void O(float f) {
        fjb fjbVar = (fjb) this.a;
        le8.e(fjbVar.f1).k(String.valueOf(e21.a.indexOf(fjbVar.o0.getCurrentBrush())), f);
        rob robVar = fjbVar.a1;
        robVar.c = f;
        fjbVar.y0(robVar, null, false);
    }

    @Override
    public final void O1(float f, int i) {
        ArrayList arrayList;
        gu8 gu8Var = (gu8) this.a;
        kgb kgbVar = gu8Var.d;
        if (kgbVar != null && (arrayList = kgbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((kgb) gu8Var.d.T.get(i)).W = f;
        }
    }

    public final void P(StringBuilder sb, Iterator it) {
        c26 c26Var = (c26) this.a;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(c26.c(entry.getKey()));
            sb.append("=");
            sb.append(c26.c(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) c26Var.b);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(c26.c(entry2.getKey()));
                sb.append("=");
                sb.append(c26.c(entry2.getValue()));
            }
        }
    }

    @Override
    public final void P1(float f) {
        kgb kgbVar = ((gu8) this.a).d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.a0 = f;
        kgbVar.j = true;
    }

    @Override
    public final void Q(long j) {
        a94 a94Var;
        PhotoViewer photoViewer = ((vj8) this.a).T1;
        tnc tncVar = photoViewer.G2;
        if (tncVar != null && (a94Var = tncVar.d) != null && a94Var.c0()) {
            photoViewer.G2.o0(j);
        }
    }

    @Override
    public final void S(p64 p64Var) {
        ((vj8) this.a).m0(p64Var);
    }

    @Override
    public final void S1() {
        ((gu8) this.a).p(null);
    }

    public final android.view.ViewGroup T(android.app.Activity r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.av4.T(android.app.Activity, int):android.view.ViewGroup");
    }

    @Override
    public final void U() {
        gu8 gu8Var = (gu8) this.a;
        gu8Var.s(null, null, true);
        bkb bkbVar = ((qjb) gu8Var).D0;
        qjb qjbVar = bkbVar.Y0;
        if (qjbVar != null) {
            qjbVar.s(null, null, true);
        }
        fjb fjbVar = bkbVar.w1;
        if (fjbVar != null) {
            fjbVar.h0();
        }
        rjb rjbVar = bkbVar.d1;
        if (rjbVar != null) {
            rjbVar.setHasRoundVideo(false);
        }
        kgb kgbVar = bkbVar.L1;
        if (kgbVar != null) {
            File file = kgbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                kgbVar = bkbVar.L1;
                kgbVar.o0 = null;
            }
            if (kgbVar.p0 != null) {
                try {
                    new File(bkbVar.L1.p0).delete();
                } catch (Exception unused2) {
                }
                bkbVar.L1.p0 = null;
            }
        }
    }

    public final void V(g17 g17Var, l07 l07Var, ArrayList arrayList) {
        e55 e55Var = (e55) this.a;
        if (g17Var == e55Var.y && l07Var != null) {
            o17 o17Var = e55Var.x.a;
            String d = l07Var.d();
            p17 p17Var = new p17(o17Var, d, e55Var.b(o17Var, d), false);
            p17Var.i(l07Var);
            if (e55Var.d != p17Var) {
                e55Var.h(e55Var, p17Var, e55Var.y, 3, e55Var.x, arrayList);
                e55Var.x = null;
                e55Var.y = null;
            }
        } else if (g17Var == e55Var.e) {
            if (l07Var != null) {
                e55Var.n(e55Var.d, l07Var);
            }
            e55Var.d.n(arrayList);
        }
    }

    @Override
    public final void W(boolean z, float f) {
        gu8 gu8Var = (gu8) this.a;
        kgb kgbVar = gu8Var.d;
        if (kgbVar != null) {
            kgbVar.Z = f;
            kgbVar.j = true;
            tnc tncVar = gu8Var.e;
            if (tncVar != null && tncVar.U() != -9223372036854775807L) {
                gu8Var.m(f * ((float) gu8Var.e.U()));
            }
        }
    }

    public final defpackage.kl7 Y(defpackage.kd3 r17, defpackage.gr5 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.av4.Y(kd3, gr5, int):kl7");
    }

    public final void Z(String str, Bitmap bitmap) {
        Integer num = (Integer) wy6.c.get(str);
        if (num != null && num.intValue() != 2) {
            ih6.i(ah4.y("The ", str, " key cannot be used to put a Bitmap"));
        } else {
            ((Bundle) this.a).putParcelable(str, bitmap);
        }
    }

    @Override
    public final void Z0(long j) {
        gu8 gu8Var = (gu8) this.a;
        kgb kgbVar = gu8Var.d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.r0 = j;
        kgbVar.j = true;
        gu8Var.y(true);
    }

    @Override
    public final void Z1(float f) {
        gu8 gu8Var = (gu8) this.a;
        kgb kgbVar = gu8Var.d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.t0 = f;
        kgbVar.j = true;
        gu8Var.y(true);
    }

    @Override
    public final boolean b() {
        return !((ms7) this.a).N;
    }

    public final void b0(long j, String str) {
        Integer num = (Integer) wy6.c.get(str);
        if (num != null && num.intValue() != 0) {
            ih6.i(ah4.y("The ", str, " key cannot be used to put a long"));
        } else {
            ((Bundle) this.a).putLong(str, j);
        }
    }

    @Override
    public final void b2(int i, long j) {
        ArrayList arrayList;
        gu8 gu8Var = (gu8) this.a;
        kgb kgbVar = gu8Var.d;
        if (kgbVar != null && (arrayList = kgbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((kgb) gu8Var.d.T.get(i)).X = j;
        }
    }

    @Override
    public final void c(String str) {
        r79 r79Var = (r79) this.a;
        if (r79Var.getParentActivity() != null) {
            v11.u(r79Var.getParentActivity(), str);
        }
    }

    public final void c0(String str, sa9 sa9Var) {
        Rating rating;
        float f = sa9Var.b;
        Integer num = (Integer) wy6.c.get(str);
        if (num != null && num.intValue() != 3) {
            ih6.i(ah4.y("The ", str, " key cannot be used to put a Rating"));
            return;
        }
        Bundle bundle = (Bundle) this.a;
        Rating rating2 = sa9Var.c;
        if (rating2 == null) {
            boolean b = sa9Var.b();
            int i = sa9Var.a;
            if (b) {
                boolean z = true;
                switch (i) {
                    case 1:
                        if (i != 1 || f != 1.0f) {
                            z = false;
                        }
                        rating2 = Rating.newHeartRating(z);
                        sa9Var.c = rating2;
                        break;
                    case 2:
                        if (i != 2 || f != 1.0f) {
                            z = false;
                        }
                        rating2 = Rating.newThumbRating(z);
                        sa9Var.c = rating2;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        rating2 = Rating.newStarRating(i, sa9Var.a());
                        sa9Var.c = rating2;
                        break;
                    case 6:
                        rating2 = Rating.newPercentageRating((i == 6 && sa9Var.b()) ? -1.0f : -1.0f);
                        sa9Var.c = rating2;
                        break;
                    default:
                        rating = null;
                        break;
                }
                bundle.putParcelable(str, rating);
            }
            rating2 = Rating.newUnratedRating(i);
            sa9Var.c = rating2;
        }
        rating = rating2;
        bundle.putParcelable(str, rating);
    }

    @Override
    public final void c1(boolean z) {
        ex9 ex9Var;
        bkb bkbVar = ((qjb) ((gu8) this.a)).D0;
        fjb fjbVar = bkbVar.w1;
        if (fjbVar != null) {
            ex9 ex9Var2 = null;
            if (!z) {
                if (fjbVar.getSelectedEntity() instanceof ex9) {
                    bkbVar.w1.x0(null, true);
                }
            } else if (!(fjbVar.getSelectedEntity() instanceof ex9)) {
                g48 g48Var = bkbVar.w1.r0;
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 < g48Var.getChildCount()) {
                        View childAt = g48Var.getChildAt(i2);
                        if (childAt instanceof ex9) {
                            ex9Var = (ex9) childAt;
                            break;
                        }
                        i2++;
                    } else {
                        ex9Var = null;
                        break;
                    }
                }
                if (ex9Var != null) {
                    fjb fjbVar2 = bkbVar.w1;
                    g48 g48Var2 = fjbVar2.r0;
                    while (true) {
                        if (i >= g48Var2.getChildCount()) {
                            break;
                        }
                        View childAt2 = g48Var2.getChildAt(i);
                        if (childAt2 instanceof ex9) {
                            ex9Var2 = (ex9) childAt2;
                            break;
                        }
                        i++;
                    }
                    fjbVar2.x0(ex9Var2, true);
                }
            }
        }
    }

    @Override
    public final void d() {
        ((ms7) this.a).w();
    }

    public final void d0(String str, String str2) {
        Integer num = (Integer) wy6.c.get(str);
        if (num != null && num.intValue() != 1) {
            ih6.i(ah4.y("The ", str, " key cannot be used to put a String"));
        } else {
            ((Bundle) this.a).putCharSequence(str, str2);
        }
    }

    @Override
    public final void e(int i) {
        kn2 kn2Var = ((gu8) this.a).F;
        if (kn2Var != null) {
            ArrayList arrayList = kn2Var.h;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                jn2 jn2Var = (jn2) obj;
                if (jn2Var.a == i) {
                    jn2Var.b.e(true, 1.0f);
                    kn2Var.invalidate();
                    return;
                }
            }
        }
    }

    @Override
    public final void e0(int i, int i2) {
        ((g05) this.a).r1.q(i + 1, i2);
    }

    @Override
    public final boolean f(pj4 pj4Var) {
        return false;
    }

    public final void f0(CharSequence charSequence, String str) {
        Integer num = (Integer) wy6.c.get(str);
        if (num != null && num.intValue() != 1) {
            ih6.i(ah4.y("The ", str, " key cannot be used to put a CharSequence"));
        } else {
            ((Bundle) this.a).putCharSequence(str, charSequence);
        }
    }

    @Override
    public final boolean g() {
        return false;
    }

    public final void g0() {
        tf8 tf8Var = (tf8) this.a;
        tf8Var.getClass();
        try {
            xtd xtdVar = (xtd) tf8Var.b;
            Parcel R = xtdVar.R();
            int i = iud.a;
            R.writeInt(0);
            xtdVar.V(R, 2);
        } catch (RemoteException e) {
            t8d.j(e);
        }
    }

    @Override
    public final void g2(long j) {
        gu8 gu8Var = (gu8) this.a;
        kgb kgbVar = gu8Var.d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.D = j;
        kgbVar.j = true;
        gu8Var.w(true);
    }

    @Override
    public final float get() {
        fjb fjbVar = (fjb) this.a;
        e21 currentBrush = fjbVar.o0.getCurrentBrush();
        int i = fjbVar.f1;
        if (currentBrush == null) {
            return le8.e(i).i;
        }
        return le8.e(i).f(String.valueOf(e21.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override
    public final void h(int i, Serializable serializable) {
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

    @Override
    public final void h0() {
        am.w1(((m88) this.a).fragmentView.findFocus());
    }

    public final void i0() {
        tf8 tf8Var = (tf8) this.a;
        tf8Var.getClass();
        try {
            xtd xtdVar = (xtd) tf8Var.b;
            Parcel R = xtdVar.R();
            int i = iud.a;
            R.writeInt(0);
            xtdVar.V(R, 3);
        } catch (RemoteException e) {
            t8d.j(e);
        }
    }

    @Override
    public final void i1(float f, int i) {
        ArrayList arrayList;
        gu8 gu8Var = (gu8) this.a;
        kgb kgbVar = gu8Var.d;
        if (kgbVar != null && (arrayList = kgbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((kgb) gu8Var.d.T.get(i)).V = f;
        }
    }

    public final void j0() {
        tf8 tf8Var = (tf8) this.a;
        tf8Var.getClass();
        try {
            xtd xtdVar = (xtd) tf8Var.b;
            Parcel R = xtdVar.R();
            int i = iud.a;
            R.writeInt(0);
            xtdVar.V(R, 1);
        } catch (RemoteException e) {
            t8d.j(e);
        }
    }

    @Override
    public final void k(boolean z) {
        vj8 vj8Var = (vj8) this.a;
        PhotoViewer photoViewer = vj8Var.T1;
        tnc tncVar = photoViewer.G2;
        if (tncVar != null) {
            if (z) {
                if (tncVar.c0()) {
                    vj8Var.S1 = true;
                    photoViewer.m();
                    photoViewer.G2.f0();
                }
            } else if (vj8Var.S1) {
                vj8Var.S1 = false;
                if (!photoViewer.H2 && !photoViewer.T0()) {
                    photoViewer.G2.g0();
                }
            }
        }
    }

    public final void k0(bo5 bo5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list != null && (str = (String) list.get(0)) != null && str.length() != 0) {
            synchronized (((p7d) this.a).c) {
            }
            throw new a18(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), bo5Var);
        }
    }

    @Override
    public final FrameLayout l() {
        return ((vj8) this.a).T1.f0;
    }

    @Override
    public final void l0(float f) {
        gu8 gu8Var = (gu8) this.a;
        kgb kgbVar = gu8Var.d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.s0 = f;
        kgbVar.j = true;
        gu8Var.y(true);
    }

    @Override
    public final void l1(float f) {
        gu8 gu8Var = (gu8) this.a;
        kgb kgbVar = gu8Var.d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.F = f;
        kgbVar.j = true;
        gu8Var.w(true);
    }

    @Override
    public final void m(p1 p1Var) {
        p1Var.run();
    }

    @Override
    public final int n(int i) {
        return 0;
    }

    @Override
    public final ewb o() {
        return ((vj8) this.a).q1;
    }

    @Override
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ((dj6) this.a).m(location);
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        sd9 sd9Var = (sd9) this.a;
        if (z && sd9Var.n.S() >= 0) {
            sd9Var.x = true;
        }
        dn8 dn8Var = sd9Var.f;
        b59 b59Var = sd9Var.y;
        dn8Var.a(z, true);
        am.r(b59Var);
        if (z) {
            am.g3(b59Var, 16L);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void p(int i, int i2) {
        ((g05) this.a).r1.j(i + 1, i2 + 1);
    }

    @Override
    public final void q(boolean z) {
        vg8 vg8Var = (vg8) this.a;
        vg8Var.X = z ? (byte) 1 : (byte) 0;
        if (z) {
            vg8.b0(vg8Var).getView().requestDisallowInterceptTouchEvent(true);
        }
        vg8Var.L.i1(true);
    }

    @Override
    public final vd1 r() {
        return ((vj8) this.a).W();
    }

    @Override
    public final void r0(View view, boolean z) {
        if (z == ((vg8) this.a).Y && (view instanceof of8)) {
            of8 of8Var = (of8) view;
            of8Var.y.c(of8Var);
        }
    }

    @Override
    public final void s(float f) {
        gu8 gu8Var = (gu8) this.a;
        kgb kgbVar = gu8Var.d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.u0 = f;
        kgbVar.j = true;
        gu8Var.b();
    }

    @Override
    public final void s1(float f) {
        gu8 gu8Var = (gu8) this.a;
        kgb kgbVar = gu8Var.d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.E = f;
        kgbVar.j = true;
        gu8Var.w(true);
    }

    @Override
    public final void t() {
        uj8 uj8Var = (uj8) this.a;
        uj8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new ue6(uj8Var, (byte) 4)).setInterpolator(r63.h);
    }

    @Override
    public final void t0(boolean z) {
        gu8 gu8Var = (gu8) this.a;
        if (gu8Var.i()) {
            gu8Var.F.getClass();
        }
        gu8Var.x(-4, z);
    }

    @Override
    public final boolean w() {
        return false;
    }

    @Override
    public final void x(float f) {
        gu8 gu8Var = (gu8) this.a;
        kgb kgbVar = gu8Var.d;
        if (kgbVar == null) {
            return;
        }
        kgbVar.G = f;
        kgbVar.j = true;
        gu8Var.b();
    }

    @Override
    public final void y(nj4 nj4Var, boolean z) {
        rs1 rs1Var = ((ms7) this.a).x;
        if (rs1Var != null) {
            rs1Var.C(nj4Var.a);
        }
    }

    @Override
    public final vd1 z() {
        f46 f46Var = ((vj8) this.a).z0;
        for (int i = 0; i < f46Var.getChildCount(); i++) {
            if (f46Var.getChildAt(i) instanceof vd1) {
                return (vd1) f46Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void a0() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void v() {
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void i(int i) {
    }

    @Override
    public final void o0(Object obj) {
    }

    @Override
    public final void onRenderedFirstFrame(nk nkVar) {
    }

    @Override
    public final void onSeekFinished(nk nkVar) {
    }

    @Override
    public final void onSeekStarted(nk nkVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void z0(TLRPC.User user) {
    }

    @Override
    public final void j(int i, int i2) {
    }

    @Override
    public final void onError(tnc tncVar, Exception exc) {
    }

    public av4(Object obj) {
        this.a = obj;
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
