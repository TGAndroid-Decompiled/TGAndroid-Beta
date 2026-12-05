package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.media.Rating;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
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
public final class ap3 implements fp3, dqa, k39, s9, wn5, fd1, sn5, dh9, ux7, fj4, l38, q22, xe9, v3d {
    public static ap3 b;
    public static ap3 c;
    public Object a;

    public ap3(byte b2) {
        switch (b2) {
            case 2:
                this.a = new HashMap();
                return;
            case 7:
                this.a = new SparseArray();
                return;
            case 12:
                this.a = new l48(10);
                return;
            case 15:
                this.a = Collections.newSetFromMap(new WeakHashMap());
                return;
            case 20:
                this.a = new Bundle();
                return;
            case 29:
                this.a = new Paint(2);
                return;
            default:
                this.a = new lm6();
                return;
        }
    }

    public static void R(String str, TreeMap treeMap) {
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

    public static jc6 u(Looper looper, Object obj, String str) {
        n4f.i(obj, "Listener must not be null");
        n4f.i(looper, "Looper must not be null");
        return new jc6(looper, obj, str);
    }

    public static ap3 z(boolean z) {
        if (z) {
            ap3 ap3Var = c;
            if (ap3Var == null) {
                Point point = pl.q;
                ap3 ap3Var2 = new ap3("pip_round_", point.x, point.y);
                c = ap3Var2;
                return ap3Var2;
            }
            return ap3Var;
        }
        ap3 ap3Var3 = b;
        if (ap3Var3 == null) {
            Point point2 = pl.q;
            ap3 ap3Var4 = new ap3("pip_floating_", point2.x, point2.y);
            b = ap3Var4;
            return ap3Var4;
        }
        return ap3Var3;
    }

    @Override
    public final boolean A() {
        return true;
    }

    @Override
    public final tad A0(View view, tad tadVar) {
        eb7 eb7Var = (eb7) this.a;
        nu5 I0 = pl.I0(tadVar, false);
        eb7Var.d = I0;
        eb7Var.G.setPadding(I0.a, I0.b, I0.c, I0.d);
        eb7Var.F.requestLayout();
        return tad.b;
    }

    @Override
    public final long B() {
        return ((ri8) this.a).getCaptionsVideoPosition();
    }

    public final ws6 C(nw4 nw4Var) {
        SparseArray sparseArray = (SparseArray) this.a;
        gx4 gx4Var = (gx4) sparseArray.get(nw4Var.a);
        if (gx4Var == null) {
            int i = nw4Var.b;
            int i2 = nw4Var.a;
            long j = nw4Var.d;
            String str = nw4Var.e;
            gx4Var = new gx4(nw4Var, new ws6(i, i2, nw4Var.f, nw4Var.g, nw4Var.h, nw4Var.i, j, nw4Var.j, str, nw4Var.c));
            sparseArray.put(i2, gx4Var);
        }
        return gx4Var.b;
    }

    @Override
    public final void D(Canvas canvas, j3d j3dVar) {
        Paint paint = (Paint) this.a;
        paint.setAlpha(j3dVar.a);
        canvas.save();
        canvas.concat(j3dVar.c);
        canvas.drawBitmap(j3dVar.h, 0.0f, 0.0f, paint);
        canvas.restore();
    }

    public final SparseIntArray E(long j) {
        return (SparseIntArray) ((lm6) this.a).f(j);
    }

    @Override
    public final FrameLayout F() {
        return (ri8) this.a;
    }

    @Override
    public final long G() {
        return ((ri8) this.a).getCaptionsTrimEnd();
    }

    @Override
    public final long H() {
        return ((ri8) this.a).getCaptionsTrimStart();
    }

    public final nw4 I(ws6 ws6Var) {
        gx4 gx4Var = (gx4) ((SparseArray) this.a).get(ws6Var.C);
        if (gx4Var != null && gx4Var.b == ws6Var) {
            return gx4Var.a;
        }
        return null;
    }

    public final void J(h07 h07Var, mz6 mz6Var, ArrayList arrayList) {
        t35 t35Var = (t35) this.a;
        if (h07Var == t35Var.y && mz6Var != null) {
            q07 q07Var = t35Var.x.a;
            String d = mz6Var.d();
            r07 r07Var = new r07(q07Var, d, t35Var.b(q07Var, d), false);
            r07Var.i(mz6Var);
            if (t35Var.d != r07Var) {
                t35Var.h(t35Var, r07Var, t35Var.y, 3, t35Var.x, arrayList);
                t35Var.x = null;
                t35Var.y = null;
            }
        } else if (h07Var == t35Var.e) {
            if (mz6Var != null) {
                t35Var.n(t35Var.d, mz6Var);
            }
            t35Var.d.n(arrayList);
        }
    }

    @Override
    public final void K() {
        qi8 qi8Var = (qi8) this.a;
        qi8Var.b.a.k();
        qi8Var.x.setViewHidden(false);
        PhotoViewer photoViewer = qi8Var.L;
        Drawable[] drawableArr = PhotoViewer.e9;
        photoViewer.g2(true, true);
    }

    @Override
    public final void M(ld1 ld1Var) {
        ((ri8) this.a).c0(ld1Var);
    }

    @Override
    public final void N(float f) {
        fib fibVar = (fib) this.a;
        id8.e(fibVar.z1).k(String.valueOf(u11.a.indexOf(fibVar.I0.getCurrentBrush())), f);
        rnb rnbVar = fibVar.u1;
        rnbVar.c = f;
        fibVar.F0(rnbVar, null, false);
    }

    @Override
    public final void O(long j) {
        t84 t84Var;
        PhotoViewer photoViewer = ((ri8) this.a).n2;
        bnc bncVar = photoViewer.G2;
        if (bncVar != null && (t84Var = bncVar.d) != null && t84Var.c0()) {
            photoViewer.G2.o0(j);
        }
    }

    @Override
    public final void P(j64 j64Var) {
        ((ri8) this.a).u0(j64Var);
    }

    @Override
    public final void Q() {
        ((qi8) this.a).x.setViewHidden(true);
    }

    public final defpackage.lk7 S(defpackage.bd3 r17, defpackage.wp5 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap3.S(bd3, wp5, int):lk7");
    }

    public final void T(String str, Bitmap bitmap) {
        Integer num = (Integer) yx6.c.get(str);
        if (num != null && num.intValue() != 2) {
            zf6.i(wx6.o("The ", str, " key cannot be used to put a Bitmap"));
        } else {
            ((Bundle) this.a).putParcelable(str, bitmap);
        }
    }

    public final void U(long j, String str) {
        Integer num = (Integer) yx6.c.get(str);
        if (num != null && num.intValue() != 0) {
            zf6.i(wx6.o("The ", str, " key cannot be used to put a long"));
        } else {
            ((Bundle) this.a).putLong(str, j);
        }
    }

    public final void V(String str, n99 n99Var) {
        Rating rating;
        float f = n99Var.b;
        Integer num = (Integer) yx6.c.get(str);
        if (num != null && num.intValue() != 3) {
            zf6.i(wx6.o("The ", str, " key cannot be used to put a Rating"));
            return;
        }
        Bundle bundle = (Bundle) this.a;
        Rating rating2 = n99Var.c;
        if (rating2 == null) {
            boolean b2 = n99Var.b();
            int i = n99Var.a;
            if (b2) {
                boolean z = true;
                switch (i) {
                    case 1:
                        if (i != 1 || f != 1.0f) {
                            z = false;
                        }
                        rating2 = Rating.newHeartRating(z);
                        n99Var.c = rating2;
                        break;
                    case 2:
                        if (i != 2 || f != 1.0f) {
                            z = false;
                        }
                        rating2 = Rating.newThumbRating(z);
                        n99Var.c = rating2;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        rating2 = Rating.newStarRating(i, n99Var.a());
                        n99Var.c = rating2;
                        break;
                    case 6:
                        rating2 = Rating.newPercentageRating((i == 6 && n99Var.b()) ? -1.0f : -1.0f);
                        n99Var.c = rating2;
                        break;
                    default:
                        rating = null;
                        break;
                }
                bundle.putParcelable(str, rating);
            }
            rating2 = Rating.newUnratedRating(i);
            n99Var.c = rating2;
        }
        rating = rating2;
        bundle.putParcelable(str, rating);
    }

    public final void W(String str, String str2) {
        Integer num = (Integer) yx6.c.get(str);
        if (num != null && num.intValue() != 1) {
            zf6.i(wx6.o("The ", str, " key cannot be used to put a String"));
        } else {
            ((Bundle) this.a).putCharSequence(str, str2);
        }
    }

    public final void X(CharSequence charSequence, String str) {
        Integer num = (Integer) yx6.c.get(str);
        if (num != null && num.intValue() != 1) {
            zf6.i(wx6.o("The ", str, " key cannot be used to put a CharSequence"));
        } else {
            ((Bundle) this.a).putCharSequence(str, charSequence);
        }
    }

    public final void Y() {
        e59 e59Var = (e59) this.a;
        e59Var.getClass();
        try {
            gtd gtdVar = (gtd) e59Var.b;
            Parcel R = gtdVar.R();
            int i = rtd.a;
            R.writeInt(0);
            gtdVar.V(R, 2);
        } catch (RemoteException e) {
            b8d.j(e);
        }
    }

    public final void Z() {
        e59 e59Var = (e59) this.a;
        e59Var.getClass();
        try {
            gtd gtdVar = (gtd) e59Var.b;
            Parcel R = gtdVar.R();
            int i = rtd.a;
            R.writeInt(0);
            gtdVar.V(R, 3);
        } catch (RemoteException e) {
            b8d.j(e);
        }
    }

    public final void a0() {
        e59 e59Var = (e59) this.a;
        e59Var.getClass();
        try {
            gtd gtdVar = (gtd) e59Var.b;
            Parcel R = gtdVar.R();
            int i = rtd.a;
            R.writeInt(0);
            gtdVar.V(R, 1);
        } catch (RemoteException e) {
            b8d.j(e);
        }
    }

    @Override
    public final boolean b() {
        return !((lr7) this.a).N;
    }

    @Override
    public final void b0() {
        pl.v1(((k78) this.a).fragmentView.findFocus());
    }

    @Override
    public final void c(boolean z) {
        sf8 sf8Var = (sf8) this.a;
        sf8Var.X = z ? (byte) 1 : (byte) 0;
        if (z) {
            sf8.a0(sf8Var).getView().requestDisallowInterceptTouchEvent(true);
        }
        sf8Var.L.h1(true);
    }

    public final void c0(nx4 nx4Var, fx4 fx4Var) {
        boolean z;
        nw4 nw4Var;
        for (int size = ((SparseArray) this.a).size() - 1; size >= 0; size--) {
            gx4 gx4Var = (gx4) ((SparseArray) this.a).valueAt(size);
            nw4 nw4Var2 = gx4Var.a;
            nw4 c2 = nx4Var.c(nw4Var2.a, nw4Var2.c);
            if (c2 == null) {
                c2 = nx4Var.c(gx4Var.a.a, !nw4Var.c);
            }
            if (c2 == null) {
                if (!fx4Var.c(gx4Var.b)) {
                    ((SparseArray) this.a).removeAt(size);
                }
            } else if (c2 != gx4Var.a) {
                ws6 ws6Var = gx4Var.b;
                if (TextUtils.equals(ws6Var.I, c2.e) && ws6Var.H == c2.j && ws6Var.D == c2.d) {
                    z = false;
                } else {
                    z = true;
                }
                ws6Var.B = c2.b;
                ws6Var.D = c2.d;
                ws6Var.I = c2.e;
                ws6Var.J = c2.f;
                ws6Var.E = c2.g;
                ws6Var.F = c2.h;
                ws6Var.G = c2.i;
                ws6Var.H = c2.j;
                if (z) {
                    synchronized (ws6Var) {
                        ws6Var.V = false;
                        ws6Var.W = false;
                        ws6Var.m = 0L;
                        ws6Var.P = 0L;
                        ws6Var.b = c2.c;
                    }
                }
                gx4Var.a = c2;
            } else {
                continue;
            }
        }
    }

    public final void d(StringBuilder sb, Iterator it) {
        re3 re3Var = (re3) this.a;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(re3.h(entry.getKey()));
            sb.append("=");
            sb.append(re3.h(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) re3Var.b);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(re3.h(entry2.getKey()));
                sb.append("=");
                sb.append(re3.h(entry2.getValue()));
            }
        }
    }

    public final void d0(sm5 sm5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list != null && (str = (String) list.get(0)) != null && str.length() != 0) {
            synchronized (((x6d) this.a).c) {
            }
            throw new zz7(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), sm5Var);
        }
    }

    @Override
    public final void e() {
        ((lr7) this.a).v();
    }

    @Override
    public final boolean f(ij4 ij4Var) {
        return false;
    }

    @Override
    public final void g() {
        qi8 qi8Var = (qi8) this.a;
        qi8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new pd6(qi8Var, (byte) 2)).setInterpolator(j63.h);
    }

    @Override
    public final float get() {
        fib fibVar = (fib) this.a;
        u11 currentBrush = fibVar.I0.getCurrentBrush();
        int i = fibVar.z1;
        if (currentBrush == null) {
            return id8.e(i).i;
        }
        return id8.e(i).f(String.valueOf(u11.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override
    public final boolean h(int i) {
        if (((sf8) this.a).M.d(i) == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void h0(View view, boolean z) {
        if (z == ((sf8) this.a).Y && (view instanceof le8)) {
            le8 le8Var = (le8) view;
            le8Var.y.d(le8Var);
        }
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final void k(Object obj) {
        int i;
        Map map = (Map) obj;
        lt4 lt4Var = (lt4) this.a;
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
        ht4 ht4Var = (ht4) lt4Var.F.pollFirst();
        if (ht4Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
            return;
        }
        String str = ht4Var.a;
        if (lt4Var.c.q(str) == null) {
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    @Override
    public final int m(int i) {
        return 0;
    }

    @Override
    public final void n(boolean z) {
        ri8 ri8Var = (ri8) this.a;
        PhotoViewer photoViewer = ri8Var.n2;
        bnc bncVar = photoViewer.G2;
        if (bncVar != null) {
            if (z) {
                if (bncVar.c0()) {
                    ri8Var.m2 = true;
                    photoViewer.n();
                    photoViewer.G2.f0();
                }
            } else if (ri8Var.m2) {
                ri8Var.m2 = false;
                if (!photoViewer.H2 && !photoViewer.T0()) {
                    photoViewer.G2.g0();
                }
            }
        }
    }

    @Override
    public final void o(p1 p1Var) {
        p1Var.run();
    }

    @Override
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ((uh6) this.a).m(location);
    }

    @Override
    public final FrameLayout p() {
        return ((ri8) this.a).n2.f0;
    }

    @Override
    public final hvb q() {
        return ((ri8) this.a).K1;
    }

    @Override
    public final void r(gj4 gj4Var, boolean z) {
        is1 is1Var = ((lr7) this.a).x;
        if (is1Var != null) {
            is1Var.D(gj4Var.a);
        }
    }

    @Override
    public final boolean r0(int i) {
        Object obj;
        sf8 sf8Var = (sf8) this.a;
        ms6 ms6Var = sf8Var.K;
        if (ms6Var != null) {
            obj = Integer.valueOf(((ws6) ms6Var.e.get(i)).C);
        } else {
            obj = ((at6) sf8Var.f.get(i)).B;
        }
        return sf8Var.b.containsKey(obj);
    }

    @Override
    public final ld1 s() {
        return ((ri8) this.a).e0();
    }

    @Override
    public final void u0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        w22 w22Var;
        k78 k78Var = (k78) this.a;
        if (k78Var.getParentActivity() != null && (w22Var = k78Var.S0) != null) {
            if (i != 8) {
                if (i == 7) {
                    w22Var.W(true);
                } else {
                    w22Var.Y(i);
                    k78Var.I1(i);
                    return;
                }
            }
            HashMap<Object, Object> selectedPhotos = k78Var.S0.p1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = k78Var.S0.p1.getSelectedPhotosOrder();
            if (!selectedPhotos.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                    ws6 ws6Var = (ws6) selectedPhotos.get(selectedPhotosOrder.get(i4));
                    ?? obj = new Object();
                    String str = ws6Var.h;
                    if (str != null) {
                        obj.c = str;
                    } else {
                        obj.c = ws6Var.I;
                    }
                    arrayList.add(obj);
                    ws6Var.e();
                }
                k78Var.J1(arrayList);
            }
        }
    }

    @Override
    public final ld1 w() {
        x26 x26Var = ((ri8) this.a).T0;
        for (int i = 0; i < x26Var.getChildCount(); i++) {
            if (x26Var.getChildAt(i) instanceof ld1) {
                return (ld1) x26Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override
    public final boolean x() {
        return false;
    }

    public final android.view.ViewGroup y(android.app.Activity r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap3.y(android.app.Activity, int):android.view.ViewGroup");
    }

    @Override
    public final boolean z0() {
        return false;
    }

    @Override
    public final void L() {
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void e0(Object obj) {
    }

    @Override
    public final void j(int i) {
    }

    @Override
    public final void p0(TLRPC.User user) {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void v() {
    }

    @Override
    public final Object mo4get() {
        ml4 ml4Var = (ml4) ((ru5) this.a).a;
        ml4Var.getClass();
        pga pgaVar = pga.a;
        return pga.a(ml4Var);
    }

    @Override
    public final void l(int i, int i2) {
    }

    public ap3(Object obj) {
        this.a = obj;
    }

    public ap3(String str, int i, int i2) {
        this.a = a.b.getSharedPreferences(a10.h(i, i2, str, "_"), 0);
    }

    @Override
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
