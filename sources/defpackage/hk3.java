package defpackage;

import android.content.ClipDescription;
import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.media.Rating;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.GestureDetector;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.EditText;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.PhotoViewer;
public final class hk3 implements xca, gfa, kn2, ie9, fo4, w68, jw4, u9, dpe, tv5, aw5, r90, ud8, rv5, yr9, s78, id1, mc9, va4 {
    public final byte a;
    public Object b;

    public hk3(byte b) {
        this.a = b;
        switch (b) {
            case 24:
                this.b = new Bundle();
                return;
            default:
                this.b = Collections.newSetFromMap(new WeakHashMap());
                return;
        }
    }

    public static al6 z(Looper looper, Object obj, String str) {
        g4h.i(obj, "Listener must not be null");
        g4h.i(looper, "Looper must not be null");
        return new al6(looper, obj, str);
    }

    public final ClipDescription A() {
        return ((o26) this.b).getDescription();
    }

    public final void B() {
        bx7 bx7Var = (bx7) this.b;
        bx7Var.q = true;
        if (bx7Var.i.isEmpty()) {
            rj3 rj3Var = bx7Var.n;
            rj3Var.getClass();
            rj3Var.k();
            return;
        }
        bx7Var.b();
    }

    @Override
    public final void B0() {
        at8 at8Var = (at8) this.b;
        at8Var.b.a.g();
        at8Var.x.setViewHidden(false);
        PhotoViewer photoViewer = at8Var.O;
        Drawable[] drawableArr = PhotoViewer.i9;
        photoViewer.h2(true, true);
    }

    @Override
    public final boolean C(String str, bd1 bd1Var) {
        return false;
    }

    @Override
    public final void D(vl3 vl3Var) {
        ((zp3) this.b).k5(vl3Var);
    }

    @Override
    public final w9f D1(View view, w9f w9fVar) {
        vj7 vj7Var = (vj7) this.b;
        t26 J0 = an.J0(w9fVar, false);
        vj7Var.d = J0;
        vj7Var.J.setPadding(J0.a, J0.b, J0.c, J0.d);
        vj7Var.I.requestLayout();
        return w9f.b;
    }

    @Override
    public final void F() {
        at8 at8Var = (at8) this.b;
        at8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new lg6(at8Var, (byte) 7)).setInterpolator(d93.h);
    }

    @Override
    public final boolean G(float f, float f2) {
        return ((sp3) this.b).i0.isInPreviewMode();
    }

    @Override
    public final boolean I(View view, float f, float f2) {
        return false;
    }

    public final void L(String str, Bitmap bitmap) {
        Integer num = (Integer) u67.c.get(str);
        if (num != null && num.intValue() != 2) {
            po6.j(qz6.n("The ", str, " key cannot be used to put a Bitmap"));
        } else {
            ((Bundle) this.b).putParcelable(str, bitmap);
        }
    }

    @Override
    public final void L0() {
        ((at8) this.b).x.setViewHidden(true);
    }

    public final void M(long j, String str) {
        Integer num = (Integer) u67.c.get(str);
        if (num != null && num.intValue() != 0) {
            po6.j(qz6.n("The ", str, " key cannot be used to put a long"));
        } else {
            ((Bundle) this.b).putLong(str, j);
        }
    }

    public final void N(String str, kk9 kk9Var) {
        Rating rating;
        float f = kk9Var.b;
        Integer num = (Integer) u67.c.get(str);
        if (num != null && num.intValue() != 3) {
            po6.j(qz6.n("The ", str, " key cannot be used to put a Rating"));
            return;
        }
        Bundle bundle = (Bundle) this.b;
        Rating rating2 = kk9Var.c;
        if (rating2 == null) {
            boolean b = kk9Var.b();
            int i = kk9Var.a;
            if (b) {
                boolean z = true;
                switch (i) {
                    case 1:
                        if (i != 1 || f != 1.0f) {
                            z = false;
                        }
                        rating2 = Rating.newHeartRating(z);
                        kk9Var.c = rating2;
                        break;
                    case 2:
                        if (i != 2 || f != 1.0f) {
                            z = false;
                        }
                        rating2 = Rating.newThumbRating(z);
                        kk9Var.c = rating2;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        rating2 = Rating.newStarRating(i, kk9Var.a());
                        kk9Var.c = rating2;
                        break;
                    case 6:
                        rating2 = Rating.newPercentageRating((i == 6 && kk9Var.b()) ? -1.0f : -1.0f);
                        kk9Var.c = rating2;
                        break;
                    default:
                        rating = null;
                        break;
                }
                bundle.putParcelable(str, rating);
            }
            rating2 = Rating.newUnratedRating(i);
            kk9Var.c = rating2;
        }
        rating = rating2;
        bundle.putParcelable(str, rating);
    }

    @Override
    public final void N1(float f) {
        bt8 bt8Var = (bt8) this.b;
        rn8.e(bt8Var.u1).k(String.valueOf(p31.a.indexOf(bt8Var.A0.getCurrentBrush())), f);
        l0c l0cVar = bt8Var.p1;
        l0cVar.c = f;
        bt8Var.p0(l0cVar, null);
    }

    public final void O(String str, String str2) {
        Integer num = (Integer) u67.c.get(str);
        if (num != null && num.intValue() != 1) {
            po6.j(qz6.n("The ", str, " key cannot be used to put a String"));
        } else {
            ((Bundle) this.b).putCharSequence(str, str2);
        }
    }

    public final void P(CharSequence charSequence, String str) {
        Integer num = (Integer) u67.c.get(str);
        if (num != null && num.intValue() != 1) {
            po6.j(qz6.n("The ", str, " key cannot be used to put a CharSequence"));
        } else {
            ((Bundle) this.b).putCharSequence(str, charSequence);
        }
    }

    @Override
    public final boolean Q() {
        return false;
    }

    public final byte R() {
        int read = ((f81) this.b).read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    @Override
    public final boolean S(int i) {
        return false;
    }

    @Override
    public final boolean T() {
        return true;
    }

    public final int U() {
        return ((R() & 255) << 24) | ((R() & 255) << 16) | ((R() & 255) << 8) | (R() & 255);
    }

    public final int V() {
        return ((R() & Byte.MAX_VALUE) << 21) | ((R() & Byte.MAX_VALUE) << 14) | ((R() & Byte.MAX_VALUE) << 7) | (R() & Byte.MAX_VALUE);
    }

    @Override
    public final void V0(java.lang.Object r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hk3.V0(java.lang.Object):void");
    }

    public final void W(long j) {
        long j2 = 0;
        while (j2 < j) {
            long skip = ((f81) this.b).skip(j - j2);
            if (skip > 0) {
                j2 += skip;
            } else {
                throw new EOFException();
            }
        }
    }

    @Override
    public final String Y() {
        return null;
    }

    @Override
    public final void a(float f) {
        switch (this.a) {
            case 1:
                im3 im3Var = (im3) this.b;
                hm3[] hm3VarArr = im3Var.f;
                int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i != 0 || hm3VarArr[1].getVisibility() == 0) {
                    if (im3Var.r) {
                        hm3 hm3Var = hm3VarArr[0];
                        hm3Var.setTranslationX((-f) * hm3Var.getMeasuredWidth());
                        hm3VarArr[1].setTranslationX(hm3VarArr[0].getMeasuredWidth() - (f * hm3VarArr[0].getMeasuredWidth()));
                    } else {
                        hm3 hm3Var2 = hm3VarArr[0];
                        hm3Var2.setTranslationX(hm3Var2.getMeasuredWidth() * f);
                        hm3VarArr[1].setTranslationX((f * hm3VarArr[0].getMeasuredWidth()) - hm3VarArr[0].getMeasuredWidth());
                    }
                    if (i == 0) {
                        hm3 hm3Var3 = hm3VarArr[0];
                        hm3VarArr[0] = hm3VarArr[1];
                        hm3VarArr[1] = hm3Var3;
                        hm3Var3.setVisibility(8);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean b() {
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
    public final void d(int i, boolean z) {
        boolean z2;
        switch (this.a) {
            case 1:
                im3 im3Var = (im3) this.b;
                hm3[] hm3VarArr = im3Var.f;
                if (hm3VarArr[0].f != i) {
                    if (i == im3Var.e.getFirstTabId()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    im3Var.x = z2;
                    hm3 hm3Var = hm3VarArr[1];
                    hm3Var.f = i;
                    hm3Var.setVisibility(0);
                    im3Var.z0(true);
                    im3Var.r = z;
                    return;
                }
                return;
            default:
                x85 x85Var = (x85) this.b;
                if (x85Var.k2 != i) {
                    x85Var.n2 = true;
                    x85Var.k2 = i;
                    x85Var.c2.g();
                    x85Var.S1.O(true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void dismiss() {
        ((ap5) this.b).closeOpenMenuOverlay(true);
    }

    @Override
    public final void e() {
        qub qubVar = (qub) this.b;
        qubVar.x0(null, true);
        if (qubVar.q0) {
            lvb lvbVar = qubVar.k2;
            lvbVar.g1.f.l();
            lvbVar.l0(-1, false, true);
            qubVar.q0 = false;
        }
        qubVar.I0(false);
    }

    @Override
    public final void finish() {
        Point point = an.q;
        if (point.x > point.y) {
            ((zp3) this.b).finishPreviewFragment();
        }
    }

    @Override
    public final float get() {
        bt8 bt8Var = (bt8) this.b;
        p31 currentBrush = bt8Var.A0.getCurrentBrush();
        int i = bt8Var.u1;
        if (currentBrush == null) {
            return rn8.e(i).i;
        }
        return rn8.e(i).f(String.valueOf(p31.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override
    public final float getBlurAngle() {
        return ((v17) this.b).t;
    }

    @Override
    public final float getBlurExcludeBlurSize() {
        return ((v17) this.b).s;
    }

    @Override
    public final PointF getBlurExcludePoint() {
        return ((v17) this.b).r;
    }

    @Override
    public final float getBlurExcludeSize() {
        return ((v17) this.b).q;
    }

    @Override
    public final int getBlurType() {
        return ((v17) this.b).n;
    }

    @Override
    public final float getContrastValue() {
        return w50.B(((v17) this.b).d, 100.0f, 0.3f, 1.0f);
    }

    @Override
    public final float getEnhanceValue() {
        return ((v17) this.b).a / 100.0f;
    }

    @Override
    public final float getExposureValue() {
        return ((v17) this.b).c / 100.0f;
    }

    @Override
    public final float getFadeValue() {
        return ((v17) this.b).g / 100.0f;
    }

    @Override
    public final float getGrainValue() {
        return (((v17) this.b).m / 100.0f) * 0.04f;
    }

    @Override
    public final float getHighlightsValue() {
        return w50.A(((v17) this.b).j, 0.75f, 100.0f, 100.0f);
    }

    @Override
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override
    public final float getSaturationValue() {
        float f = ((v17) this.b).f / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    @Override
    public final float getShadowsValue() {
        return w50.A(((v17) this.b).k, 0.55f, 100.0f, 100.0f);
    }

    @Override
    public final float getSharpenValue() {
        return w50.B(((v17) this.b).o, 100.0f, 0.6f, 0.11f);
    }

    @Override
    public final float getSoftenSkinValue() {
        return ((v17) this.b).b / 100.0f;
    }

    @Override
    public final int getTintHighlightsColor() {
        return ((v17) this.b).i;
    }

    @Override
    public final float getTintHighlightsIntensityValue() {
        if (((v17) this.b).i == 0) {
            return 0.0f;
        }
        return 0.5f;
    }

    @Override
    public final int getTintShadowsColor() {
        return ((v17) this.b).h;
    }

    @Override
    public final float getTintShadowsIntensityValue() {
        if (((v17) this.b).h == 0) {
            return 0.0f;
        }
        return 0.5f;
    }

    @Override
    public final float getVignetteValue() {
        return ((v17) this.b).l / 100.0f;
    }

    @Override
    public final float getWarmthValue() {
        return ((v17) this.b).e / 100.0f;
    }

    @Override
    public final void j(Object obj) {
        t9 t9Var = (t9) obj;
        bz4 bz4Var = (bz4) this.b;
        xy4 xy4Var = (xy4) bz4Var.F.pollLast();
        if (xy4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = xy4Var.a;
        int i = xy4Var.b;
        yx4 q = bz4Var.c.q(str);
        if (q == null) {
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
            return;
        }
        q.x(i, t9Var.a, t9Var.b);
    }

    @Override
    public final void l(float f) {
        Point point = an.q;
        if (point.x > point.y) {
            ((zp3) this.b).movePreviewFragment(f);
        }
    }

    @Override
    public final void m() {
        ((h58) this.b).a();
    }

    @Override
    public final ByteBuffer n() {
        v17 v17Var = (v17) this.b;
        v17Var.p.c();
        return (ByteBuffer) v17Var.p.f;
    }

    @Override
    public final void o(int i, int i2) {
        ap5 ap5Var = (ap5) this.b;
        ap5Var.Y = i;
        an.a4(ap5Var.b);
    }

    @Override
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ((lq6) this.b).m(location);
    }

    @Override
    public final void p(float f, float f2) {
        ((ActionBarLayout) zp3.q1(((sp3) this.b).i0)).p();
    }

    @Override
    public final boolean p1(int i, View view) {
        return false;
    }

    @Override
    public final boolean q() {
        return true;
    }

    @Override
    public final Cursor s(Uri uri, String[] strArr, String[] strArr2) {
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
    public final void t(String str) {
        String c = g31.c(str);
        if (!TextUtils.isEmpty(c)) {
            kq7.w1(((rz7) this.b).a).e2().a(c, null, new wo0((byte) 18));
        } else {
            an.h3(new w07((byte) 4));
        }
    }

    @Override
    public final db4 v() {
        return ((qub) this.b).n0;
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final boolean y() {
        return !((v17) this.b).p.r();
    }

    @Override
    public final void H() {
    }

    @Override
    public final void J() {
    }

    @Override
    public final void T1() {
    }

    @Override
    public final void f() {
    }

    @Override
    public final void k() {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void w() {
    }

    private final void E(float f) {
    }

    @Override
    public final void C0(xv7 xv7Var) {
    }

    @Override
    public final void X0(ArrayList arrayList) {
    }

    @Override
    public final void i(q58 q58Var) {
    }

    public hk3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public hk3(byte b, boolean z) {
        this.a = b;
    }

    public hk3(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = (byte) 10;
        this.b = new GestureDetector(context, onGestureListener, null);
    }

    public hk3(EditText editText) {
        this.a = (byte) 4;
        this.b = new sa7(editText);
    }

    public hk3(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = (byte) 16;
        if (Build.VERSION.SDK_INT >= 25) {
            this.b = new n26(uri, clipDescription, uri2);
        } else {
            this.b = new t63(uri, clipDescription, uri2, (byte) 17);
        }
    }

    @Override
    public final void g(float f, float f2) {
    }

    public hk3(Context context, Uri uri) {
        this.a = (byte) 8;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    @Override
    public final Object mo11get() {
        return new tb4((ke9) ((zo4) this.b).b);
    }

    @Override
    public final void K(View view, float f, float f2) {
    }

    @Override
    public final void c(View view, float f, float f2) {
    }

    @Override
    public final void h(View view, float f, float f2) {
    }
}
