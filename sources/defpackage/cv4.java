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
public final class cv4 implements od6, gp5, pd1, cp5, ri9, gz7, mj4, a58, z22, lg9, x4d, s0c, w29, r79, boc {
    public Object a;

    public cv4(byte b) {
        switch (b) {
            case 6:
                this.a = new z58(10);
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
                this.a = new bv4(5, 1.0f, false, (byte) 0);
                return;
        }
    }

    public static td6 Z(Looper looper, Object obj, String str) {
        o5f.i(obj, "Listener must not be null");
        o5f.i(looper, "Looper must not be null");
        return new td6(looper, obj, str);
    }

    public static void d0(String str, TreeMap treeMap) {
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
    public final long A() {
        return ((ek8) this.a).getCaptionsVideoPosition();
    }

    @Override
    public final boolean A0(int i) {
        Object obj;
        eh8 eh8Var = (eh8) this.a;
        xt6 xt6Var = eh8Var.K;
        if (xt6Var != null) {
            obj = Integer.valueOf(((hu6) xt6Var.e.get(i)).C);
        } else {
            obj = ((lu6) eh8Var.f.get(i)).B;
        }
        return eh8Var.b.containsKey(obj);
    }

    @Override
    public final void B(long j, boolean z) {
        pu8 pu8Var = (pu8) this.a;
        if (!z) {
            pu8Var.m(j);
            return;
        }
        doc docVar = pu8Var.e;
        if (docVar != null) {
            docVar.p0(j, true);
        } else if (pu8Var.i()) {
            pu8Var.F.m(j, true);
        } else {
            doc docVar2 = pu8Var.E;
            if (docVar2 != null) {
                docVar2.p0(j, false);
            }
        }
    }

    @Override
    public final void C() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override
    public final void C0(float f, int i) {
        ArrayList arrayList;
        pu8 pu8Var = (pu8) this.a;
        pgb pgbVar = pu8Var.d;
        if (pgbVar != null && (arrayList = pgbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((pgb) pu8Var.d.T.get(i)).P = f;
        }
    }

    @Override
    public final boolean D(int i) {
        if (((eh8) this.a).M.d(i) == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int E(int i) {
        return 0;
    }

    @Override
    public final void F(int i, int i2) {
        ((g05) this.a).q1.q(i + 1, i2);
    }

    @Override
    public final void F1(float f) {
        pu8 pu8Var = (pu8) this.a;
        pgb pgbVar = pu8Var.d;
        if (pgbVar == null) {
            return;
        }
        pgbVar.E = f;
        pgbVar.j = true;
        pu8Var.w(true);
    }

    @Override
    public final void G(Canvas canvas, l4d l4dVar) {
        Paint paint = (Paint) this.a;
        paint.setAlpha(l4dVar.a);
        canvas.save();
        canvas.concat(l4dVar.c);
        canvas.drawBitmap(l4dVar.h, 0.0f, 0.0f, paint);
        canvas.restore();
    }

    @Override
    public final void I() {
        bm.w1(((w88) this.a).fragmentView.findFocus());
    }

    @Override
    public final void I0(float f) {
        pu8 pu8Var = (pu8) this.a;
        pgb pgbVar = pu8Var.d;
        if (pgbVar == null) {
            return;
        }
        pgbVar.P = f;
        pu8Var.b();
    }

    @Override
    public final FrameLayout J() {
        return (ek8) this.a;
    }

    @Override
    public final void L(nj4 nj4Var, boolean z) {
        ts1 ts1Var = ((zs7) this.a).x;
        if (ts1Var != null) {
            ts1Var.E(nj4Var.a);
        }
    }

    @Override
    public final long M() {
        return ((ek8) this.a).getCaptionsTrimEnd();
    }

    @Override
    public final void N(s79 s79Var) {
        a89 a89Var = (a89) this.a;
        FrameLayout frameLayout = a89Var.f;
        if (frameLayout != null) {
            frameLayout.removeView(s79Var);
        }
        if (a89Var.G == s79Var) {
            a89Var.G = null;
        }
        o89 o89Var = a89Var.d;
        if (o89Var != null) {
            o89Var.setScanHidden(false);
        }
    }

    @Override
    public final long O() {
        return ((ek8) this.a).getCaptionsTrimStart();
    }

    @Override
    public final void P(vd1 vd1Var) {
        ((ek8) this.a).U(vd1Var);
    }

    @Override
    public final void P1(float f, int i) {
        ArrayList arrayList;
        pu8 pu8Var = (pu8) this.a;
        pgb pgbVar = pu8Var.d;
        if (pgbVar != null && (arrayList = pgbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((pgb) pu8Var.d.T.get(i)).W = f;
        }
    }

    @Override
    public final void Q(float f) {
        kjb kjbVar = (kjb) this.a;
        ue8.e(kjbVar.f1).k(String.valueOf(e21.a.indexOf(kjbVar.o0.getCurrentBrush())), f);
        vob vobVar = kjbVar.a1;
        vobVar.c = f;
        kjbVar.y0(vobVar, null, false);
    }

    @Override
    public final void Q1(float f) {
        pgb pgbVar = ((pu8) this.a).d;
        if (pgbVar == null) {
            return;
        }
        pgbVar.a0 = f;
        pgbVar.j = true;
    }

    @Override
    public final void R() {
        dk8 dk8Var = (dk8) this.a;
        dk8Var.b.a.h();
        dk8Var.x.setViewHidden(false);
        PhotoViewer photoViewer = dk8Var.L;
        Drawable[] drawableArr = PhotoViewer.f9;
        photoViewer.g2(true, true);
    }

    @Override
    public final void S(int i, int i2) {
        ((g05) this.a).q1.n(i + 1, i2, null);
    }

    @Override
    public final void T(long j) {
        b94 b94Var;
        PhotoViewer photoViewer = ((ek8) this.a).T1;
        doc docVar = photoViewer.G2;
        if (docVar != null && (b94Var = docVar.d) != null && b94Var.c0()) {
            photoViewer.G2.o0(j);
        }
    }

    @Override
    public final void T1() {
        ((pu8) this.a).p(null);
    }

    @Override
    public final void U() {
        pu8 pu8Var = (pu8) this.a;
        pu8Var.s(null, null, true);
        gkb gkbVar = ((vjb) pu8Var).D0;
        vjb vjbVar = gkbVar.Y0;
        if (vjbVar != null) {
            vjbVar.s(null, null, true);
        }
        kjb kjbVar = gkbVar.w1;
        if (kjbVar != null) {
            kjbVar.h0();
        }
        wjb wjbVar = gkbVar.d1;
        if (wjbVar != null) {
            wjbVar.setHasRoundVideo(false);
        }
        pgb pgbVar = gkbVar.L1;
        if (pgbVar != null) {
            File file = pgbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                pgbVar = gkbVar.L1;
                pgbVar.o0 = null;
            }
            if (pgbVar.p0 != null) {
                try {
                    new File(gkbVar.L1.p0).delete();
                } catch (Exception unused2) {
                }
                gkbVar.L1.p0 = null;
            }
        }
    }

    @Override
    public final void V(r64 r64Var) {
        ((ek8) this.a).m0(r64Var);
    }

    @Override
    public final void W(boolean z, float f) {
        pu8 pu8Var = (pu8) this.a;
        pgb pgbVar = pu8Var.d;
        if (pgbVar != null) {
            pgbVar.Z = f;
            pgbVar.j = true;
            doc docVar = pu8Var.e;
            if (docVar != null && docVar.U() != -9223372036854775807L) {
                pu8Var.m(f * ((float) pu8Var.e.U()));
            }
        }
    }

    @Override
    public final void X() {
        ((dk8) this.a).x.setViewHidden(true);
    }

    public final void Y(StringBuilder sb, Iterator it) {
        e26 e26Var = (e26) this.a;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(e26.c(entry.getKey()));
            sb.append("=");
            sb.append(e26.c(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) e26Var.b);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(e26.c(entry2.getKey()));
                sb.append("=");
                sb.append(e26.c(entry2.getValue()));
            }
        }
    }

    @Override
    public final void a2(float f) {
        pu8 pu8Var = (pu8) this.a;
        pgb pgbVar = pu8Var.d;
        if (pgbVar == null) {
            return;
        }
        pgbVar.t0 = f;
        pgbVar.j = true;
        pu8Var.y(true);
    }

    @Override
    public final boolean b() {
        return !((zs7) this.a).N;
    }

    public final android.view.ViewGroup b0(android.app.Activity r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv4.b0(android.app.Activity, int):android.view.ViewGroup");
    }

    @Override
    public final void b1(long j) {
        pu8 pu8Var = (pu8) this.a;
        pgb pgbVar = pu8Var.d;
        if (pgbVar == null) {
            return;
        }
        pgbVar.r0 = j;
        pgbVar.j = true;
        pu8Var.y(true);
    }

    @Override
    public final void c(int i, int i2) {
        ((g05) this.a).q1.j(i + 1, i2 + 1);
    }

    public final void c0(s17 s17Var, x07 x07Var, ArrayList arrayList) {
        e55 e55Var = (e55) this.a;
        if (s17Var == e55Var.y && x07Var != null) {
            a27 a27Var = e55Var.x.a;
            String d = x07Var.d();
            b27 b27Var = new b27(a27Var, d, e55Var.b(a27Var, d), false);
            b27Var.i(x07Var);
            if (e55Var.d != b27Var) {
                e55Var.h(e55Var, b27Var, e55Var.y, 3, e55Var.x, arrayList);
                e55Var.x = null;
                e55Var.y = null;
            }
        } else if (s17Var == e55Var.e) {
            if (x07Var != null) {
                e55Var.n(e55Var.d, x07Var);
            }
            e55Var.d.n(arrayList);
        }
    }

    @Override
    public final void c2(int i, long j) {
        ArrayList arrayList;
        pu8 pu8Var = (pu8) this.a;
        pgb pgbVar = pu8Var.d;
        if (pgbVar != null && (arrayList = pgbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((pgb) pu8Var.d.T.get(i)).X = j;
        }
    }

    @Override
    public final void d() {
        ((zs7) this.a).w();
    }

    @Override
    public final void e(int i) {
        kn2 kn2Var = ((pu8) this.a).F;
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

    public final defpackage.xl7 e0(defpackage.md3 r17, defpackage.hr5 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv4.e0(md3, hr5, int):xl7");
    }

    @Override
    public final boolean f(pj4 pj4Var) {
        return false;
    }

    @Override
    public final sbd f0(View view, sbd sbdVar) {
        pc7 pc7Var = (pc7) this.a;
        yv5 I0 = bm.I0(sbdVar, false);
        pc7Var.d = I0;
        pc7Var.G.setPadding(I0.a, I0.b, I0.c, I0.d);
        pc7Var.F.requestLayout();
        return sbd.b;
    }

    @Override
    public final void f1(boolean z) {
        nx9 nx9Var;
        gkb gkbVar = ((vjb) ((pu8) this.a)).D0;
        kjb kjbVar = gkbVar.w1;
        if (kjbVar != null) {
            nx9 nx9Var2 = null;
            if (!z) {
                if (kjbVar.getSelectedEntity() instanceof nx9) {
                    gkbVar.w1.x0(null, true);
                }
            } else if (!(kjbVar.getSelectedEntity() instanceof nx9)) {
                s48 s48Var = gkbVar.w1.r0;
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 < s48Var.getChildCount()) {
                        View childAt = s48Var.getChildAt(i2);
                        if (childAt instanceof nx9) {
                            nx9Var = (nx9) childAt;
                            break;
                        }
                        i2++;
                    } else {
                        nx9Var = null;
                        break;
                    }
                }
                if (nx9Var != null) {
                    kjb kjbVar2 = gkbVar.w1;
                    s48 s48Var2 = kjbVar2.r0;
                    while (true) {
                        if (i >= s48Var2.getChildCount()) {
                            break;
                        }
                        View childAt2 = s48Var2.getChildAt(i);
                        if (childAt2 instanceof nx9) {
                            nx9Var2 = (nx9) childAt2;
                            break;
                        }
                        i++;
                    }
                    kjbVar2.x0(nx9Var2, true);
                }
            }
        }
    }

    @Override
    public final boolean g() {
        return false;
    }

    public final void g0(String str, Bitmap bitmap) {
        Integer num = (Integer) iz6.c.get(str);
        if (num != null && num.intValue() != 2) {
            jh6.j(bh4.y("The ", str, " key cannot be used to put a Bitmap"));
        } else {
            ((Bundle) this.a).putParcelable(str, bitmap);
        }
    }

    @Override
    public final float get() {
        kjb kjbVar = (kjb) this.a;
        e21 currentBrush = kjbVar.o0.getCurrentBrush();
        int i = kjbVar.f1;
        if (currentBrush == null) {
            return ue8.e(i).i;
        }
        return ue8.e(i).f(String.valueOf(e21.a.indexOf(currentBrush)), currentBrush.c());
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

    public final void h0(long j, String str) {
        Integer num = (Integer) iz6.c.get(str);
        if (num != null && num.intValue() != 0) {
            jh6.j(bh4.y("The ", str, " key cannot be used to put a long"));
        } else {
            ((Bundle) this.a).putLong(str, j);
        }
    }

    @Override
    public final void h2(long j) {
        pu8 pu8Var = (pu8) this.a;
        pgb pgbVar = pu8Var.d;
        if (pgbVar == null) {
            return;
        }
        pgbVar.D = j;
        pgbVar.j = true;
        pu8Var.w(true);
    }

    @Override
    public final void j(boolean z) {
        ek8 ek8Var = (ek8) this.a;
        PhotoViewer photoViewer = ek8Var.T1;
        doc docVar = photoViewer.G2;
        if (docVar != null) {
            if (z) {
                if (docVar.c0()) {
                    ek8Var.S1 = true;
                    photoViewer.n();
                    photoViewer.G2.f0();
                }
            } else if (ek8Var.S1) {
                ek8Var.S1 = false;
                if (!photoViewer.H2 && !photoViewer.T0()) {
                    photoViewer.G2.g0();
                }
            }
        }
    }

    public final void j0(String str, bb9 bb9Var) {
        Rating rating;
        float f = bb9Var.b;
        Integer num = (Integer) iz6.c.get(str);
        if (num != null && num.intValue() != 3) {
            jh6.j(bh4.y("The ", str, " key cannot be used to put a Rating"));
            return;
        }
        Bundle bundle = (Bundle) this.a;
        Rating rating2 = bb9Var.c;
        if (rating2 == null) {
            boolean b = bb9Var.b();
            int i = bb9Var.a;
            if (b) {
                boolean z = true;
                switch (i) {
                    case 1:
                        if (i != 1 || f != 1.0f) {
                            z = false;
                        }
                        rating2 = Rating.newHeartRating(z);
                        bb9Var.c = rating2;
                        break;
                    case 2:
                        if (i != 2 || f != 1.0f) {
                            z = false;
                        }
                        rating2 = Rating.newThumbRating(z);
                        bb9Var.c = rating2;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        rating2 = Rating.newStarRating(i, bb9Var.a());
                        bb9Var.c = rating2;
                        break;
                    case 6:
                        rating2 = Rating.newPercentageRating((i == 6 && bb9Var.b()) ? -1.0f : -1.0f);
                        bb9Var.c = rating2;
                        break;
                    default:
                        rating = null;
                        break;
                }
                bundle.putParcelable(str, rating);
            }
            rating2 = Rating.newUnratedRating(i);
            bb9Var.c = rating2;
        }
        rating = rating2;
        bundle.putParcelable(str, rating);
    }

    @Override
    public final FrameLayout k() {
        return ((ek8) this.a).T1.f0;
    }

    public final void k0(String str, String str2) {
        Integer num = (Integer) iz6.c.get(str);
        if (num != null && num.intValue() != 1) {
            jh6.j(bh4.y("The ", str, " key cannot be used to put a String"));
        } else {
            ((Bundle) this.a).putCharSequence(str, str2);
        }
    }

    @Override
    public final void l(p1 p1Var) {
        p1Var.run();
    }

    public final void l0(CharSequence charSequence, String str) {
        Integer num = (Integer) iz6.c.get(str);
        if (num != null && num.intValue() != 1) {
            jh6.j(bh4.y("The ", str, " key cannot be used to put a CharSequence"));
        } else {
            ((Bundle) this.a).putCharSequence(str, charSequence);
        }
    }

    @Override
    public final void m() {
        dk8 dk8Var = (dk8) this.a;
        dk8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new oe6(dk8Var, (byte) 6)).setInterpolator(t63.h);
    }

    @Override
    public final void m0(float f) {
        pu8 pu8Var = (pu8) this.a;
        pgb pgbVar = pu8Var.d;
        if (pgbVar == null) {
            return;
        }
        pgbVar.s0 = f;
        pgbVar.j = true;
        pu8Var.y(true);
    }

    @Override
    public final void n(String str) {
        a89 a89Var = (a89) this.a;
        if (a89Var.getParentActivity() != null) {
            v11.u(a89Var.getParentActivity(), str);
        }
    }

    public final void n0() {
        wl8 wl8Var = (wl8) this.a;
        wl8Var.getClass();
        try {
            dud dudVar = (dud) wl8Var.b;
            Parcel R = dudVar.R();
            int i = oud.a;
            R.writeInt(0);
            dudVar.V(R, 2);
        } catch (RemoteException e) {
            c9d.j(e);
        }
    }

    @Override
    public final iwb o() {
        return ((ek8) this.a).q1;
    }

    public final void o0() {
        wl8 wl8Var = (wl8) this.a;
        wl8Var.getClass();
        try {
            dud dudVar = (dud) wl8Var.b;
            Parcel R = dudVar.R();
            int i = oud.a;
            R.writeInt(0);
            dudVar.V(R, 3);
        } catch (RemoteException e) {
            c9d.j(e);
        }
    }

    @Override
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ((ej6) this.a).m(location);
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        be9 be9Var = (be9) this.a;
        if (z && be9Var.n.S() >= 0) {
            be9Var.x = true;
        }
        nn8 nn8Var = be9Var.f;
        o39 o39Var = be9Var.y;
        nn8Var.a(z, true);
        bm.r(o39Var);
        if (z) {
            bm.g3(o39Var, 16L);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final vd1 p() {
        return ((ek8) this.a).W();
    }

    public final void p0() {
        wl8 wl8Var = (wl8) this.a;
        wl8Var.getClass();
        try {
            dud dudVar = (dud) wl8Var.b;
            Parcel R = dudVar.R();
            int i = oud.a;
            R.writeInt(0);
            dudVar.V(R, 1);
        } catch (RemoteException e) {
            c9d.j(e);
        }
    }

    @Override
    public final void q(int i, int i2) {
        ((g05) this.a).q1.p(i + 1, i2);
    }

    public final void q0(co5 co5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list != null && (str = (String) list.get(0)) != null && str.length() != 0) {
            synchronized (((y7d) this.a).c) {
            }
            throw new l18(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), co5Var);
        }
    }

    @Override
    public final void q1(float f, int i) {
        ArrayList arrayList;
        pu8 pu8Var = (pu8) this.a;
        pgb pgbVar = pu8Var.d;
        if (pgbVar != null && (arrayList = pgbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((pgb) pu8Var.d.T.get(i)).V = f;
        }
    }

    @Override
    public final void r(boolean z) {
        eh8 eh8Var = (eh8) this.a;
        eh8Var.X = z ? (byte) 1 : (byte) 0;
        if (z) {
            eh8.a0(eh8Var).getView().requestDisallowInterceptTouchEvent(true);
        }
        eh8Var.L.i1(true);
    }

    @Override
    public final void r1(float f) {
        pu8 pu8Var = (pu8) this.a;
        pgb pgbVar = pu8Var.d;
        if (pgbVar == null) {
            return;
        }
        pgbVar.F = f;
        pgbVar.j = true;
        pu8Var.w(true);
    }

    @Override
    public final void s(float f) {
        pu8 pu8Var = (pu8) this.a;
        pgb pgbVar = pu8Var.d;
        if (pgbVar == null) {
            return;
        }
        pgbVar.u0 = f;
        pgbVar.j = true;
        pu8Var.b();
    }

    @Override
    public final void s0(View view, boolean z) {
        if (z == ((eh8) this.a).Y && (view instanceof xf8)) {
            xf8 xf8Var = (xf8) view;
            xf8Var.y.c(xf8Var);
        }
    }

    @Override
    public final vd1 v() {
        h46 h46Var = ((ek8) this.a).z0;
        for (int i = 0; i < h46Var.getChildCount(); i++) {
            if (h46Var.getChildAt(i) instanceof vd1) {
                return (vd1) h46Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override
    public final void v0(boolean z) {
        pu8 pu8Var = (pu8) this.a;
        if (pu8Var.i()) {
            pu8Var.F.getClass();
        }
        pu8Var.x(-4, z);
    }

    @Override
    public final boolean w() {
        return false;
    }

    @Override
    public final void x(float f) {
        pu8 pu8Var = (pu8) this.a;
        pgb pgbVar = pu8Var.d;
        if (pgbVar == null) {
            return;
        }
        pgbVar.G = f;
        pgbVar.j = true;
        pu8Var.b();
    }

    @Override
    public final void x0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        f32 f32Var;
        w88 w88Var = (w88) this.a;
        if (w88Var.getParentActivity() != null && (f32Var = w88Var.S0) != null) {
            if (i != 8) {
                if (i == 7) {
                    f32Var.W(true);
                } else {
                    f32Var.Y(i);
                    w88Var.I1(i);
                    return;
                }
            }
            HashMap<Object, Object> selectedPhotos = w88Var.S0.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = w88Var.S0.p1.getSelectedPhotosOrder();
            if (!selectedPhotos.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                    hu6 hu6Var = (hu6) selectedPhotos.get(selectedPhotosOrder.get(i4));
                    ?? obj = new Object();
                    String str = hu6Var.h;
                    if (str != null) {
                        obj.c = str;
                    } else {
                        obj.c = hu6Var.I;
                    }
                    arrayList.add(obj);
                    hu6Var.e();
                }
                w88Var.J1(arrayList);
            }
        }
    }

    @Override
    public final boolean y() {
        return true;
    }

    @Override
    public final boolean z0() {
        return false;
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void H() {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void K(Object obj) {
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void i(int i) {
    }

    @Override
    public final void i0(TLRPC.User user) {
    }

    @Override
    public final void onRenderedFirstFrame(ok okVar) {
    }

    @Override
    public final void onSeekFinished(ok okVar) {
    }

    @Override
    public final void onSeekStarted(ok okVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void onError(doc docVar, Exception exc) {
    }

    @Override
    public final void z(int i, int i2) {
    }

    public cv4(Object obj) {
        this.a = obj;
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override
    public final void a0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
