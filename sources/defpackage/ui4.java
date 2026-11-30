package defpackage;

import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.RemoteException;
import android.text.Editable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class ui4 implements xs7, po4, r9, xk5, z60, b94, cz7, u30, xg4, q12, qa9, bl0, yeb, ljc {
    public final byte a;
    public Object b;

    public ui4(byte b) {
        this.a = b;
        switch (b) {
            case 11:
                this.b = new LinkedHashMap(0, 0.75f, true);
                return;
            default:
                this.b = op5.p();
                return;
        }
    }

    @Override
    public final int A() {
        y99 y99Var = (y99) this.b;
        return y99Var.m - y99Var.D();
    }

    @Override
    public final View B(int i) {
        return ((y99) this.b).q(i);
    }

    @Override
    public final float B0() {
        return -1.0f;
    }

    @Override
    public final int C(View view) {
        return y99.x(view) + ((ViewGroup.MarginLayoutParams) ((z99) view.getLayoutParams())).rightMargin;
    }

    @Override
    public final void C0(long j, int i, long j2) {
        th2 th2Var = ((pn6) this.b).b1;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new l30(th2Var, i, j, j2, (byte) 0));
        }
    }

    @Override
    public final void D() {
        f74 f74Var = ((pn6) this.b).Y;
        if (f74Var != null) {
            f74Var.a.j0 = true;
        }
    }

    @Override
    public final float D0() {
        return -1.0f;
    }

    public final boolean E(android.view.MotionEvent r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ui4.E(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean E0() {
        return false;
    }

    @Override
    public final Cursor F(Uri uri, String[] strArr, String[] strArr2) {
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
    public final void G(float f) {
        switch (this.a) {
            case 12:
                ge8 ge8Var = (ge8) this.b;
                y88.e(ge8Var.a).k("-1", f);
                ge8Var.e.setBrushSize(f);
                return;
            default:
                ndb ndbVar = (ndb) this.b;
                y88.e(ndbVar.p1).k(String.valueOf(w01.a.indexOf(ndbVar.y0.getCurrentBrush())), f);
                yib yibVar = ndbVar.k1;
                yibVar.c = f;
                ndbVar.D0(yibVar, null, false);
                return;
        }
    }

    @Override
    public final void H(int i, int i2) {
        vd5 vd5Var = (vd5) this.b;
        vd5Var.X = i;
        gl.W3(vd5Var.b);
    }

    public final void I(na9 na9Var, u29 u29Var, u29 u29Var2) {
        int i;
        int i2;
        boolean z;
        na9 U;
        int i3;
        RecyclerView recyclerView = (RecyclerView) this.b;
        recyclerView.b.l(na9Var);
        recyclerView.h(na9Var);
        na9Var.q(false);
        ooa ooaVar = (ooa) recyclerView.d0;
        ooaVar.getClass();
        int i4 = u29Var.b;
        int i5 = u29Var.c;
        View view = na9Var.a;
        if (u29Var2 == null) {
            i2 = view.getLeft();
            i = view.getTop();
        } else {
            int i6 = u29Var2.b;
            i = u29Var2.c;
            i2 = i6;
        }
        if (!na9Var.j() && (i4 != i2 || i5 != i)) {
            view.layout(i2, i, view.getWidth() + i2, view.getHeight() + i);
            z = ooaVar.r(na9Var, u29Var, i4, i5, i2, i);
        } else {
            int i7 = na9Var.h;
            int i8 = -1;
            if (i7 != -1) {
                for (int i9 = 0; i9 < recyclerView.getChildCount(); i9++) {
                    View childAt = recyclerView.getChildAt(i9);
                    if (childAt != null && (U = recyclerView.U(childAt)) != null && !U.j() && (i3 = U.h) >= 0 && i3 < i7 && i3 > i8) {
                        i8 = i3;
                    }
                }
            }
            na9Var.i = (na9Var.h - i8) + (i8 * 1000);
            ooaVar.s(na9Var, u29Var);
            z = true;
        }
        if (z) {
            recyclerView.p0();
        }
    }

    public final byte J() {
        int read = ((j51) this.b).read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    public final int K() {
        return ((J() & 255) << 24) | ((J() & 255) << 16) | ((J() & 255) << 8) | (J() & 255);
    }

    public final int L() {
        return ((J() & Byte.MAX_VALUE) << 21) | ((J() & Byte.MAX_VALUE) << 14) | ((J() & Byte.MAX_VALUE) << 7) | (J() & Byte.MAX_VALUE);
    }

    @Override
    public final void M(og5 og5Var) {
        th2 th2Var = ((pn6) this.b).b1;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new m30(th2Var, og5Var, (byte) 1));
        }
    }

    public final void O(long j) {
        long j2 = 0;
        while (j2 < j) {
            long skip = ((j51) this.b).skip(j - j2);
            if (skip > 0) {
                j2 += skip;
            } else {
                throw new EOFException();
            }
        }
    }

    @Override
    public final void O0(vq0 vq0Var) {
        vq0Var.run();
    }

    public final void P(na9 na9Var) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        y99 y99Var = recyclerView.y;
        View view = na9Var.a;
        wh2 wh2Var = recyclerView.b;
        vy6 vy6Var = y99Var.a;
        r29 r29Var = (r29) vy6Var.b;
        int indexOfChild = ((RecyclerView) r29Var.b).indexOfChild(view);
        if (indexOfChild >= 0) {
            if (((hh2) vy6Var.c).y(indexOfChild)) {
                vy6Var.A0(view);
            }
            r29Var.N(indexOfChild);
        }
        wh2Var.h(view);
    }

    @Override
    public final int Q1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        ol0 ol0Var = profileActivity.M5;
        return pqb.p1(profileActivity.e2(), ol0Var.a(ol0Var.e));
    }

    @Override
    public final void S0(java.lang.Object r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ui4.S0(java.lang.Object):void");
    }

    @Override
    public final void V() {
        gl.u1(((z28) this.b).fragmentView.findFocus());
    }

    @Override
    public final int X() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        ol0 ol0Var = profileActivity.M5;
        return en2.f(profileActivity.e2(), 553648127, ol0Var.a(ol0Var.c));
    }

    @Override
    public final void Z() {
        ((pn6) this.b).u();
    }

    @Override
    public final boolean b() {
        return !((zn7) this.b).M;
    }

    @Override
    public final int c(View view) {
        return y99.w(view) - ((ViewGroup.MarginLayoutParams) ((z99) view.getLayoutParams())).leftMargin;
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
        kj6 kj6Var;
        pn6 pn6Var = (pn6) this.b;
        if (Build.VERSION.SDK_INT >= 35 && (kj6Var = pn6Var.d1) != null) {
            kj6Var.d(i);
        }
        th2 th2Var = pn6Var.b1;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new yd(th2Var, i, (byte) 4));
        }
    }

    @Override
    public final void dismiss() {
        ((vd5) this.b).x.d(true);
    }

    @Override
    public final void e() {
        ((zn7) this.b).v();
    }

    @Override
    public final boolean g(ah4 ah4Var) {
        return false;
    }

    @Override
    public final float get() {
        switch (this.a) {
            case 12:
                ge8 ge8Var = (ge8) this.b;
                w01 currentBrush = ge8Var.e.getCurrentBrush();
                int i = ge8Var.a;
                if (currentBrush == null) {
                    return y88.e(i).i;
                }
                return y88.e(i).f("-1", currentBrush.c());
            default:
                ndb ndbVar = (ndb) this.b;
                w01 currentBrush2 = ndbVar.y0.getCurrentBrush();
                int i2 = ndbVar.p1;
                if (currentBrush2 == null) {
                    return y88.e(i2).i;
                }
                return y88.e(i2).f(String.valueOf(w01.a.indexOf(currentBrush2)), currentBrush2.c());
        }
    }

    @Override
    public final void h(boolean z) {
        th2 th2Var = ((pn6) this.b).b1;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new odc((byte) 3, th2Var, z));
        }
    }

    @Override
    public final void h0(Exception exc) {
        bid.d("MediaCodecAudioRenderer", "Audio sink error", exc);
        th2 th2Var = ((pn6) this.b).b1;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new j30(th2Var, exc, (byte) 1));
        }
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final boolean j(long j, int i, int i2, int i3, zeb zebVar) {
        ImageReceiver imageReceiver;
        ox8 ox8Var;
        ox8 ox8Var2;
        ox8 ox8Var3;
        ox8 ox8Var4;
        zebVar.b = null;
        zebVar.c = null;
        qs8 qs8Var = (qs8) this.b;
        ns8 ns8Var = qs8Var.h;
        ArrayList arrayList = qs8Var.x;
        if (qs8Var.O < 0.2f) {
            zebVar.b = ns8Var.getImageReceiver();
            zebVar.c = null;
            zebVar.a = ns8Var;
            zebVar.h = 0.0f;
            zebVar.i = gl.q.y;
            zebVar.g = (View) qs8Var.getParent();
            zebVar.d = qs8Var.E;
            zebVar.n = true;
            return true;
        }
        int i4 = 0;
        while (true) {
            if (i4 < arrayList.size()) {
                ox8 ox8Var5 = (ox8) arrayList.get(i4);
                if (ox8Var5.e >= 1.0f && ox8Var5.a == i2) {
                    int i5 = i4 - 1;
                    if (i5 >= 0) {
                        ox8Var3 = (ox8) arrayList.get(i5);
                    } else {
                        ox8Var3 = null;
                    }
                    int i6 = i4 - 2;
                    if (i6 >= 0) {
                        ox8Var4 = (ox8) arrayList.get(i6);
                    } else {
                        ox8Var4 = null;
                    }
                    ox8 d = ProfileStoriesView.d(ox8Var3, ox8Var4, ox8Var5);
                    imageReceiver = ox8Var5.b;
                    ox8Var2 = d;
                    ox8Var = ox8Var5;
                } else {
                    i4++;
                }
            } else {
                imageReceiver = null;
                ox8Var = null;
                ox8Var2 = null;
                break;
            }
        }
        if (imageReceiver == null) {
            return false;
        }
        zebVar.c = imageReceiver;
        zebVar.b = null;
        zebVar.a = qs8Var;
        zebVar.h = 0.0f;
        zebVar.i = gl.q.y;
        zebVar.g = (View) qs8Var.getParent();
        if (ox8Var != null && ox8Var2 != null) {
            zebVar.f = new wg(this, new RectF(ox8Var.m), ox8Var, new RectF(ox8Var2.m), ox8Var2);
            return true;
        }
        zebVar.f = null;
        return true;
    }

    @Override
    public final void k(Object obj) {
        q9 q9Var = (q9) obj;
        hr4 hr4Var = (hr4) this.b;
        dr4 dr4Var = (dr4) hr4Var.F.pollLast();
        if (dr4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = dr4Var.a;
        int i = dr4Var.b;
        eq4 p = hr4Var.c.p(str);
        if (p == null) {
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
            return;
        }
        p.x(i, q9Var.a, q9Var.b);
    }

    @Override
    public final void l0() {
        ((pn6) this.b).l1 = true;
    }

    @Override
    public final int m() {
        return ((y99) this.b).C();
    }

    @Override
    public final int m0() {
        return 0;
    }

    @Override
    public final float m1() {
        return 0.0f;
    }

    @Override
    public final void n(long j) {
        pn6 pn6Var = (pn6) this.b;
        pn6Var.o1 = true;
        th2 th2Var = pn6Var.b1;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new jt(th2Var, j, (byte) 2));
        }
    }

    @Override
    public final void n0(View view, boolean z) {
        if (z == ((jb8) this.b).Y && (view instanceof ba8)) {
            ba8 ba8Var = (ba8) view;
            ba8Var.y.c(ba8Var);
        }
    }

    @Override
    public final boolean o() {
        return false;
    }

    @Override
    public final int o1() {
        return 0;
    }

    @Override
    public final int q(int i) {
        return 0;
    }

    @Override
    public final void r(boolean z) {
        jb8 jb8Var = (jb8) this.b;
        jb8Var.X = z ? (byte) 1 : (byte) 0;
        if (z) {
            jb8.Y(jb8Var).getView().requestDisallowInterceptTouchEvent(true);
        }
        jb8Var.L.h1(true);
    }

    @Override
    public final void s(yg4 yg4Var, boolean z) {
        kr1 kr1Var = ((zn7) this.b).w;
        if (kr1Var != null) {
            kr1Var.F(yg4Var.a);
        }
    }

    @Override
    public final boolean s0(int i) {
        Object obj;
        jb8 jb8Var = (jb8) this.b;
        hp6 hp6Var = jb8Var.K;
        if (hp6Var != null) {
            obj = Integer.valueOf(((rp6) hp6Var.e.get(i)).C);
        } else {
            obj = ((vp6) jb8Var.f.get(i)).B;
        }
        return jb8Var.b.containsKey(obj);
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
        ((e86) this.b).h(f);
    }

    public final String toString() {
        switch (this.a) {
            case 8:
                pfb pfbVar = pfb.e;
                StringBuffer stringBuffer = new StringBuffer("execution(");
                stringBuffer.append(((ha) this.b).m());
                stringBuffer.append(")");
                return stringBuffer.toString();
            case 15:
                return "ProviderMetadata{ componentName=" + ((ComponentName) this.b).flattenToShortString() + " }";
            default:
                return super.toString();
        }
    }

    @Override
    public final void u(og5 og5Var) {
        th2 th2Var = ((pn6) this.b).b1;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new m30(th2Var, og5Var, (byte) 0));
        }
    }

    public final void v() {
        vc9 vc9Var = ((xc9) this.b).d;
        if (vc9Var != null) {
            uc9 uc9Var = vc9Var.s;
            if (uc9Var != null) {
                vc9Var.cancelRunnable(uc9Var);
                vc9Var.s = null;
            }
            uc9 uc9Var2 = new uc9(vc9Var, (byte) 2);
            vc9Var.s = uc9Var2;
            vc9Var.postRunnable(uc9Var2, 1L);
        }
    }

    @Override
    public final void v0(float f, int i) {
        ((e86) this.b).h(f);
    }

    @Override
    public final boolean w(int i) {
        if (((jb8) this.b).M.d(i) == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void w0() {
        f74 f74Var = ((pn6) this.b).Y;
        if (f74Var != null) {
            f74Var.a();
        }
    }

    @Override
    public final void x(long j, int i, v78 v78Var) {
        int i2 = ProfileStoriesView.t0;
        ((qs8) this.b).f(true, false);
        v78Var.run();
    }

    @Override
    public final int x0() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        ol0 ol0Var = profileActivity.M5;
        return en2.f(profileActivity.e2(), 352321535, ol0Var.a(ol0Var.d));
    }

    @Override
    public final int x1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        ol0 ol0Var = profileActivity.M5;
        return pqb.p1(profileActivity.e2(), ol0Var.a(ol0Var.b));
    }

    public final android.view.ViewGroup y(android.app.Activity r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ui4.y(android.app.Activity, int):android.view.ViewGroup");
    }

    @Override
    public final void z() {
        ((pn6) this.b).n1 = true;
    }

    @Override
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        s12 s12Var;
        z28 z28Var = (z28) this.b;
        if (z28Var.getParentActivity() != null && (s12Var = z28Var.S0) != null) {
            if (i != 8) {
                if (i == 7) {
                    s12Var.a(true);
                } else {
                    s12Var.I(i);
                    z28Var.H1(i);
                    return;
                }
            }
            HashMap<Object, Object> selectedPhotos = z28Var.S0.d2.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = z28Var.S0.d2.getSelectedPhotosOrder();
            if (!selectedPhotos.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
                    rp6 rp6Var = (rp6) selectedPhotos.get(selectedPhotosOrder.get(i4));
                    ?? obj = new Object();
                    String str = rp6Var.h;
                    if (str != null) {
                        obj.c = str;
                    } else {
                        obj.c = rp6Var.I;
                    }
                    arrayList.add(obj);
                    rp6Var.e();
                }
                z28Var.I1(arrayList);
            }
        }
    }

    @Override
    public final void N() {
    }

    @Override
    public final void R() {
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void e0(Object obj) {
    }

    @Override
    public final void f(boolean z) {
    }

    @Override
    public final void i0(TLRPC.User user) {
    }

    @Override
    public final void l(int i) {
    }

    public ui4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public ui4(byte b, boolean z) {
        this.a = b;
    }

    public ui4(Context context, Uri uri) {
        this.a = (byte) 1;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public ui4(Context context, qv4 qv4Var) {
        this.a = (byte) 3;
        this.b = new pv4(context, qv4Var);
    }

    @Override
    public final void p(int i, int i2) {
    }

    @Override
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
