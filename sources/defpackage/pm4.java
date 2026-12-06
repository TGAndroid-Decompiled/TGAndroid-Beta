package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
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
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class pm4 implements t39, t9, co5, kd1, yn5, oh9, by7, ij4, s38, v22, hf9, c4d, yzb, n19, l69, gnc {
    public static pm4 b;
    public static pm4 c;
    public Object a;

    public pm4(byte b2) {
        switch (b2) {
            case 10:
                this.a = Collections.newSetFromMap(new WeakHashMap());
                return;
            case 15:
                this.a = new Bundle();
                return;
            case 24:
                this.a = new Paint(2);
                return;
            default:
                this.a = new r48(10);
                return;
        }
    }

    public static oc6 R(Looper looper, Object obj, String str) {
        r4f.i(obj, "Listener must not be null");
        r4f.i(looper, "Looper must not be null");
        return new oc6(looper, obj, str);
    }

    public static pm4 V(boolean z) {
        if (z) {
            pm4 pm4Var = c;
            if (pm4Var == null) {
                Point point = ul.q;
                pm4 pm4Var2 = new pm4("pip_round_", point.x, point.y);
                c = pm4Var2;
                return pm4Var2;
            }
            return pm4Var;
        }
        pm4 pm4Var3 = b;
        if (pm4Var3 == null) {
            Point point2 = ul.q;
            pm4 pm4Var4 = new pm4("pip_floating_", point2.x, point2.y);
            b = pm4Var4;
            return pm4Var4;
        }
        return pm4Var3;
    }

    public static void Y(String str, TreeMap treeMap) {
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
    public final int A(int i) {
        return 0;
    }

    @Override
    public final void A0(float f, int i) {
        ArrayList arrayList;
        jt8 jt8Var = (jt8) this.a;
        ufb ufbVar = jt8Var.d;
        if (ufbVar != null && (arrayList = ufbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((ufb) jt8Var.d.T.get(i)).P = f;
        }
    }

    @Override
    public final void B(Canvas canvas, q3d q3dVar) {
        Paint paint = (Paint) this.a;
        paint.setAlpha(q3dVar.a);
        canvas.save();
        canvas.concat(q3dVar.c);
        canvas.drawBitmap(q3dVar.h, 0.0f, 0.0f, paint);
        canvas.restore();
    }

    @Override
    public final boolean B0(int i) {
        Object obj;
        zf8 zf8Var = (zf8) this.a;
        ss6 ss6Var = zf8Var.K;
        if (ss6Var != null) {
            obj = Integer.valueOf(((ct6) ss6Var.e.get(i)).C);
        } else {
            obj = ((gt6) zf8Var.f.get(i)).B;
        }
        return zf8Var.b.containsKey(obj);
    }

    @Override
    public final void C(long j, boolean z) {
        jt8 jt8Var = (jt8) this.a;
        if (!z) {
            jt8Var.m(j);
            return;
        }
        inc incVar = jt8Var.e;
        if (incVar != null) {
            incVar.p0(j, true);
        } else if (jt8Var.i()) {
            jt8Var.F.m(j, true);
        } else {
            inc incVar2 = jt8Var.E;
            if (incVar2 != null) {
                incVar2.p0(j, false);
            }
        }
    }

    @Override
    public final void C0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        b32 b32Var;
        r78 r78Var = (r78) this.a;
        if (r78Var.getParentActivity() != null && (b32Var = r78Var.S0) != null) {
            if (i != 8) {
                if (i == 7) {
                    b32Var.W(true);
                } else {
                    b32Var.Y(i);
                    r78Var.I1(i);
                    return;
                }
            }
            HashMap<Object, Object> selectedPhotos = r78Var.S0.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = r78Var.S0.p1.getSelectedPhotosOrder();
            if (!selectedPhotos.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                    ct6 ct6Var = (ct6) selectedPhotos.get(selectedPhotosOrder.get(i4));
                    ?? obj = new Object();
                    String str = ct6Var.h;
                    if (str != null) {
                        obj.c = str;
                    } else {
                        obj.c = ct6Var.I;
                    }
                    arrayList.add(obj);
                    ct6Var.e();
                }
                r78Var.J1(arrayList);
            }
        }
    }

    @Override
    public final boolean D(int i) {
        if (((zf8) this.a).M.d(i) == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void D1(float f) {
        jt8 jt8Var = (jt8) this.a;
        ufb ufbVar = jt8Var.d;
        if (ufbVar == null) {
            return;
        }
        ufbVar.E = f;
        ufbVar.j = true;
        jt8Var.w(true);
    }

    @Override
    public final void E(jj4 jj4Var, boolean z) {
        os1 os1Var = ((rr7) this.a).x;
        if (os1Var != null) {
            os1Var.E(jj4Var.a);
        }
    }

    @Override
    public final FrameLayout F() {
        return (zi8) this.a;
    }

    @Override
    public final long G() {
        return ((zi8) this.a).getCaptionsTrimEnd();
    }

    @Override
    public final void G0(float f) {
        jt8 jt8Var = (jt8) this.a;
        ufb ufbVar = jt8Var.d;
        if (ufbVar == null) {
            return;
        }
        ufbVar.P = f;
        jt8Var.b();
    }

    @Override
    public final void H(m69 m69Var) {
        u69 u69Var = (u69) this.a;
        FrameLayout frameLayout = u69Var.f;
        if (frameLayout != null) {
            frameLayout.removeView(m69Var);
        }
        if (u69Var.G == m69Var) {
            u69Var.G = null;
        }
        i79 i79Var = u69Var.d;
        if (i79Var != null) {
            i79Var.setScanHidden(false);
        }
    }

    @Override
    public final void I() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override
    public final boolean I0() {
        return false;
    }

    @Override
    public final void J() {
        yi8 yi8Var = (yi8) this.a;
        yi8Var.b.a.j();
        yi8Var.x.setViewHidden(false);
        PhotoViewer photoViewer = yi8Var.L;
        Drawable[] drawableArr = PhotoViewer.e9;
        photoViewer.g2(true, true);
    }

    @Override
    public final void K() {
        ((yi8) this.a).x.setViewHidden(true);
    }

    public final void L(StringBuilder sb, Iterator it) {
        xe3 xe3Var = (xe3) this.a;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(xe3.g(entry.getKey()));
            sb.append("=");
            sb.append(xe3.g(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) xe3Var.b);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(xe3.g(entry2.getKey()));
                sb.append("=");
                sb.append(xe3.g(entry2.getValue()));
            }
        }
    }

    @Override
    public final long M() {
        return ((zi8) this.a).getCaptionsTrimStart();
    }

    @Override
    public final void N(qd1 qd1Var) {
        ((zi8) this.a).U(qd1Var);
    }

    @Override
    public final void N1(float f, int i) {
        ArrayList arrayList;
        jt8 jt8Var = (jt8) this.a;
        ufb ufbVar = jt8Var.d;
        if (ufbVar != null && (arrayList = ufbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((ufb) jt8Var.d.T.get(i)).W = f;
        }
    }

    @Override
    public final void O(float f) {
        oib oibVar = (oib) this.a;
        pd8.e(oibVar.f1).k(String.valueOf(z11.a.indexOf(oibVar.o0.getCurrentBrush())), f);
        znb znbVar = oibVar.a1;
        znbVar.c = f;
        oibVar.y0(znbVar, null, false);
    }

    @Override
    public final void O1(float f) {
        ufb ufbVar = ((jt8) this.a).d;
        if (ufbVar == null) {
            return;
        }
        ufbVar.a0 = f;
        ufbVar.j = true;
    }

    @Override
    public final void P(long j) {
        x84 x84Var;
        PhotoViewer photoViewer = ((zi8) this.a).T1;
        inc incVar = photoViewer.G2;
        if (incVar != null && (x84Var = incVar.d) != null && x84Var.c0()) {
            photoViewer.G2.o0(j);
        }
    }

    @Override
    public final void R1() {
        ((jt8) this.a).p(null);
    }

    @Override
    public final void S(n64 n64Var) {
        ((zi8) this.a).m0(n64Var);
    }

    public final android.view.ViewGroup T(android.app.Activity r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pm4.T(android.app.Activity, int):android.view.ViewGroup");
    }

    @Override
    public final void U() {
        jt8 jt8Var = (jt8) this.a;
        jt8Var.s(null, null, true);
        kjb kjbVar = ((zib) jt8Var).D0;
        zib zibVar = kjbVar.Y0;
        if (zibVar != null) {
            zibVar.s(null, null, true);
        }
        oib oibVar = kjbVar.w1;
        if (oibVar != null) {
            oibVar.h0();
        }
        ajb ajbVar = kjbVar.d1;
        if (ajbVar != null) {
            ajbVar.setHasRoundVideo(false);
        }
        ufb ufbVar = kjbVar.L1;
        if (ufbVar != null) {
            File file = ufbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                ufbVar = kjbVar.L1;
                ufbVar.o0 = null;
            }
            if (ufbVar.p0 != null) {
                try {
                    new File(kjbVar.L1.p0).delete();
                } catch (Exception unused2) {
                }
                kjbVar.L1.p0 = null;
            }
        }
    }

    @Override
    public final void W(boolean z, float f) {
        jt8 jt8Var = (jt8) this.a;
        ufb ufbVar = jt8Var.d;
        if (ufbVar != null) {
            ufbVar.Z = f;
            ufbVar.j = true;
            inc incVar = jt8Var.e;
            if (incVar != null && incVar.U() != -9223372036854775807L) {
                jt8Var.m(f * ((float) jt8Var.e.U()));
            }
        }
    }

    public final void X(n07 n07Var, sz6 sz6Var, ArrayList arrayList) {
        z35 z35Var = (z35) this.a;
        if (n07Var == z35Var.y && sz6Var != null) {
            w07 w07Var = z35Var.x.a;
            String d = sz6Var.d();
            x07 x07Var = new x07(w07Var, d, z35Var.b(w07Var, d), false);
            x07Var.i(sz6Var);
            if (z35Var.d != x07Var) {
                z35Var.h(z35Var, x07Var, z35Var.y, 3, z35Var.x, arrayList);
                z35Var.x = null;
                z35Var.y = null;
            }
        } else if (n07Var == z35Var.e) {
            if (sz6Var != null) {
                z35Var.n(z35Var.d, sz6Var);
            }
            z35Var.d.n(arrayList);
        }
    }

    @Override
    public final void Y0(long j) {
        jt8 jt8Var = (jt8) this.a;
        ufb ufbVar = jt8Var.d;
        if (ufbVar == null) {
            return;
        }
        ufbVar.r0 = j;
        ufbVar.j = true;
        jt8Var.y(true);
    }

    @Override
    public final void Y1(float f) {
        jt8 jt8Var = (jt8) this.a;
        ufb ufbVar = jt8Var.d;
        if (ufbVar == null) {
            return;
        }
        ufbVar.t0 = f;
        ufbVar.j = true;
        jt8Var.y(true);
    }

    public final defpackage.rk7 Z(defpackage.hd3 r17, defpackage.dq5 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pm4.Z(hd3, dq5, int):rk7");
    }

    public final void a0(String str, Bitmap bitmap) {
        Integer num = (Integer) dy6.c.get(str);
        if (num != null && num.intValue() != 2) {
            eg6.i(xg4.y("The ", str, " key cannot be used to put a Bitmap"));
        } else {
            ((Bundle) this.a).putParcelable(str, bitmap);
        }
    }

    @Override
    public final void a2(int i, long j) {
        ArrayList arrayList;
        jt8 jt8Var = (jt8) this.a;
        ufb ufbVar = jt8Var.d;
        if (ufbVar != null && (arrayList = ufbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((ufb) jt8Var.d.T.get(i)).X = j;
        }
    }

    @Override
    public final boolean b() {
        return !((rr7) this.a).N;
    }

    public final void b0(long j, String str) {
        Integer num = (Integer) dy6.c.get(str);
        if (num != null && num.intValue() != 0) {
            eg6.i(xg4.y("The ", str, " key cannot be used to put a long"));
        } else {
            ((Bundle) this.a).putLong(str, j);
        }
    }

    @Override
    public final void b1(boolean z) {
        rw9 rw9Var;
        kjb kjbVar = ((zib) ((jt8) this.a)).D0;
        oib oibVar = kjbVar.w1;
        if (oibVar != null) {
            rw9 rw9Var2 = null;
            if (!z) {
                if (oibVar.getSelectedEntity() instanceof rw9) {
                    kjbVar.w1.x0(null, true);
                }
            } else if (!(oibVar.getSelectedEntity() instanceof rw9)) {
                l38 l38Var = kjbVar.w1.r0;
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 < l38Var.getChildCount()) {
                        View childAt = l38Var.getChildAt(i2);
                        if (childAt instanceof rw9) {
                            rw9Var = (rw9) childAt;
                            break;
                        }
                        i2++;
                    } else {
                        rw9Var = null;
                        break;
                    }
                }
                if (rw9Var != null) {
                    oib oibVar2 = kjbVar.w1;
                    l38 l38Var2 = oibVar2.r0;
                    while (true) {
                        if (i >= l38Var2.getChildCount()) {
                            break;
                        }
                        View childAt2 = l38Var2.getChildAt(i);
                        if (childAt2 instanceof rw9) {
                            rw9Var2 = (rw9) childAt2;
                            break;
                        }
                        i++;
                    }
                    oibVar2.x0(rw9Var2, true);
                }
            }
        }
    }

    @Override
    public final void c(String str) {
        u69 u69Var = (u69) this.a;
        if (u69Var.getParentActivity() != null) {
            q11.u(u69Var.getParentActivity(), str);
        }
    }

    public final void c0(String str, w99 w99Var) {
        Rating rating;
        float f = w99Var.b;
        Integer num = (Integer) dy6.c.get(str);
        if (num != null && num.intValue() != 3) {
            eg6.i(xg4.y("The ", str, " key cannot be used to put a Rating"));
            return;
        }
        Bundle bundle = (Bundle) this.a;
        Rating rating2 = w99Var.c;
        if (rating2 == null) {
            boolean b2 = w99Var.b();
            int i = w99Var.a;
            if (b2) {
                boolean z = true;
                switch (i) {
                    case 1:
                        if (i != 1 || f != 1.0f) {
                            z = false;
                        }
                        rating2 = Rating.newHeartRating(z);
                        w99Var.c = rating2;
                        break;
                    case 2:
                        if (i != 2 || f != 1.0f) {
                            z = false;
                        }
                        rating2 = Rating.newThumbRating(z);
                        w99Var.c = rating2;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        rating2 = Rating.newStarRating(i, w99Var.a());
                        w99Var.c = rating2;
                        break;
                    case 6:
                        rating2 = Rating.newPercentageRating((i == 6 && w99Var.b()) ? -1.0f : -1.0f);
                        w99Var.c = rating2;
                        break;
                    default:
                        rating = null;
                        break;
                }
                bundle.putParcelable(str, rating);
            }
            rating2 = Rating.newUnratedRating(i);
            w99Var.c = rating2;
        }
        rating = rating2;
        bundle.putParcelable(str, rating);
    }

    @Override
    public final void d() {
        ((rr7) this.a).w();
    }

    public final void d0(String str, String str2) {
        Integer num = (Integer) dy6.c.get(str);
        if (num != null && num.intValue() != 1) {
            eg6.i(xg4.y("The ", str, " key cannot be used to put a String"));
        } else {
            ((Bundle) this.a).putCharSequence(str, str2);
        }
    }

    @Override
    public final void e(int i) {
        fn2 fn2Var = ((jt8) this.a).F;
        if (fn2Var != null) {
            ArrayList arrayList = fn2Var.h;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                en2 en2Var = (en2) obj;
                if (en2Var.a == i) {
                    en2Var.b.e(true, 1.0f);
                    fn2Var.invalidate();
                    return;
                }
            }
        }
    }

    @Override
    public final void e0() {
        ul.v1(((r78) this.a).fragmentView.findFocus());
    }

    @Override
    public final boolean f(lj4 lj4Var) {
        return false;
    }

    public final void f0(CharSequence charSequence, String str) {
        Integer num = (Integer) dy6.c.get(str);
        if (num != null && num.intValue() != 1) {
            eg6.i(xg4.y("The ", str, " key cannot be used to put a CharSequence"));
        } else {
            ((Bundle) this.a).putCharSequence(str, charSequence);
        }
    }

    @Override
    public final void f2(long j) {
        jt8 jt8Var = (jt8) this.a;
        ufb ufbVar = jt8Var.d;
        if (ufbVar == null) {
            return;
        }
        ufbVar.D = j;
        ufbVar.j = true;
        jt8Var.w(true);
    }

    @Override
    public final boolean g() {
        return false;
    }

    public final void g0() {
        n59 n59Var = (n59) this.a;
        n59Var.getClass();
        try {
            ltd ltdVar = (ltd) n59Var.b;
            Parcel R = ltdVar.R();
            int i = wtd.a;
            R.writeInt(0);
            ltdVar.V(R, 2);
        } catch (RemoteException e) {
            i8d.j(e);
        }
    }

    @Override
    public final float get() {
        oib oibVar = (oib) this.a;
        z11 currentBrush = oibVar.o0.getCurrentBrush();
        int i = oibVar.f1;
        if (currentBrush == null) {
            return pd8.e(i).i;
        }
        return pd8.e(i).f(String.valueOf(z11.a.indexOf(currentBrush)), currentBrush.c());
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
    public final void h1(float f, int i) {
        ArrayList arrayList;
        jt8 jt8Var = (jt8) this.a;
        ufb ufbVar = jt8Var.d;
        if (ufbVar != null && (arrayList = ufbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((ufb) jt8Var.d.T.get(i)).V = f;
        }
    }

    @Override
    public final void i(boolean z) {
        zi8 zi8Var = (zi8) this.a;
        PhotoViewer photoViewer = zi8Var.T1;
        inc incVar = photoViewer.G2;
        if (incVar != null) {
            if (z) {
                if (incVar.c0()) {
                    zi8Var.S1 = true;
                    photoViewer.m();
                    photoViewer.G2.f0();
                }
            } else if (zi8Var.S1) {
                zi8Var.S1 = false;
                if (!photoViewer.H2 && !photoViewer.T0()) {
                    photoViewer.G2.g0();
                }
            }
        }
    }

    public final void i0() {
        n59 n59Var = (n59) this.a;
        n59Var.getClass();
        try {
            ltd ltdVar = (ltd) n59Var.b;
            Parcel R = ltdVar.R();
            int i = wtd.a;
            R.writeInt(0);
            ltdVar.V(R, 3);
        } catch (RemoteException e) {
            i8d.j(e);
        }
    }

    @Override
    public final void j(Object obj) {
        int i;
        Map map = (Map) obj;
        pt4 pt4Var = (pt4) this.a;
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
        lt4 lt4Var = (lt4) pt4Var.F.pollFirst();
        if (lt4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
            return;
        }
        String str = lt4Var.a;
        if (pt4Var.c.n(str) == null) {
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    public final void j0() {
        n59 n59Var = (n59) this.a;
        n59Var.getClass();
        try {
            ltd ltdVar = (ltd) n59Var.b;
            Parcel R = ltdVar.R();
            int i = wtd.a;
            R.writeInt(0);
            ltdVar.V(R, 1);
        } catch (RemoteException e) {
            i8d.j(e);
        }
    }

    @Override
    public final FrameLayout k() {
        return ((zi8) this.a).T1.f0;
    }

    public final void k0(ym5 ym5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list != null && (str = (String) list.get(0)) != null && str.length() != 0) {
            synchronized (((e7d) this.a).c) {
            }
            throw new g08(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), ym5Var);
        }
    }

    @Override
    public final void k1(float f) {
        jt8 jt8Var = (jt8) this.a;
        ufb ufbVar = jt8Var.d;
        if (ufbVar == null) {
            return;
        }
        ufbVar.F = f;
        ufbVar.j = true;
        jt8Var.w(true);
    }

    @Override
    public final nvb l() {
        return ((zi8) this.a).q1;
    }

    @Override
    public final void l0(float f) {
        jt8 jt8Var = (jt8) this.a;
        ufb ufbVar = jt8Var.d;
        if (ufbVar == null) {
            return;
        }
        ufbVar.s0 = f;
        ufbVar.j = true;
        jt8Var.y(true);
    }

    @Override
    public final void m() {
        yi8 yi8Var = (yi8) this.a;
        yi8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new ud6(yi8Var, (byte) 2)).setInterpolator(n63.h);
    }

    @Override
    public final void n(p1 p1Var) {
        p1Var.run();
    }

    @Override
    public final qd1 o() {
        return ((zi8) this.a).W();
    }

    @Override
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ((zh6) this.a).m(location);
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        wc9 wc9Var = (wc9) this.a;
        if (z && wc9Var.n.S() >= 0) {
            wc9Var.x = true;
        }
        gm8 gm8Var = wc9Var.f;
        u79 u79Var = wc9Var.y;
        gm8Var.a(z, true);
        ul.r(u79Var);
        if (z) {
            ul.f3(u79Var, 16L);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void r(boolean z) {
        zf8 zf8Var = (zf8) this.a;
        zf8Var.X = z ? (byte) 1 : (byte) 0;
        if (z) {
            zf8.a0(zf8Var).getView().requestDisallowInterceptTouchEvent(true);
        }
        zf8Var.L.i1(true);
    }

    @Override
    public final void s(float f) {
        jt8 jt8Var = (jt8) this.a;
        ufb ufbVar = jt8Var.d;
        if (ufbVar == null) {
            return;
        }
        ufbVar.u0 = f;
        ufbVar.j = true;
        jt8Var.b();
    }

    @Override
    public final void s0(View view, boolean z) {
        if (z == ((zf8) this.a).Y && (view instanceof se8)) {
            se8 se8Var = (se8) view;
            se8Var.y.c(se8Var);
        }
    }

    @Override
    public final qd1 u() {
        c36 c36Var = ((zi8) this.a).z0;
        for (int i = 0; i < c36Var.getChildCount(); i++) {
            if (c36Var.getChildAt(i) instanceof qd1) {
                return (qd1) c36Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override
    public final void u0(boolean z) {
        jt8 jt8Var = (jt8) this.a;
        if (jt8Var.i()) {
            jt8Var.F.getClass();
        }
        jt8Var.x(-4, z);
    }

    @Override
    public final boolean v() {
        return true;
    }

    @Override
    public final zad w0(View view, zad zadVar) {
        kb7 kb7Var = (kb7) this.a;
        uu5 I0 = ul.I0(zadVar, false);
        kb7Var.d = I0;
        kb7Var.G.setPadding(I0.a, I0.b, I0.c, I0.d);
        kb7Var.F.requestLayout();
        return zad.b;
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final void y(float f) {
        jt8 jt8Var = (jt8) this.a;
        ufb ufbVar = jt8Var.d;
        if (ufbVar == null) {
            return;
        }
        ufbVar.G = f;
        ufbVar.j = true;
        jt8Var.b();
    }

    @Override
    public final long z() {
        return ((zi8) this.a).getCaptionsVideoPosition();
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void h0(Object obj) {
    }

    @Override
    public final void onRenderedFirstFrame(ik ikVar) {
    }

    @Override
    public final void onSeekFinished(ik ikVar) {
    }

    @Override
    public final void onSeekStarted(ik ikVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void q(int i) {
    }

    @Override
    public final void y0(TLRPC.User user) {
    }

    @Override
    public final void onError(inc incVar, Exception exc) {
    }

    @Override
    public final void w(int i, int i2) {
    }

    @Override
    public final Object mo0get() {
        ol4 ol4Var = (ol4) ((u9) this.a).a;
        ol4Var.getClass();
        aha ahaVar = aha.a;
        return aha.a(ol4Var);
    }

    public pm4(Object obj) {
        this.a = obj;
    }

    public pm4(String str, int i, int i2) {
        this.a = a.b.getSharedPreferences(f10.h(i, i2, str, "_"), 0);
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override
    public final void o0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
