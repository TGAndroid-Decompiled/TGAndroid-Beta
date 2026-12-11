package defpackage;

import android.content.ClipDescription;
import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Build;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import com.google.android.gms.cast.MediaInfo;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.io.StringWriter;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.ui.Components.UndoView;
public final class dd3 implements iy7, t49, ej4, zq4, t9, nd6, zfa, qy4, oq6, k6a, f3a, bnb, vb1, y29, rl8 {
    public final byte a;
    public final Object b;

    public dd3(Context context, w27 w27Var) {
        this.a = (byte) 22;
        v27 v27Var = ((m27) w27Var.b).c;
        DesugarCollections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = new fu6(context, v27Var);
        } else {
            this.b = new fu6(context, v27Var);
        }
    }

    @Override
    public final void A(String str) {
        String c = v11.c(str);
        if (!TextUtils.isEmpty(c)) {
            li7.s1(((fr7) this.b).a).a2().a(c, null, new jn0((byte) 18));
        } else {
            am.f3(new km6((byte) 7));
        }
    }

    @Override
    public final boolean A1(int i) {
        return true;
    }

    @Override
    public final void B(ca7 ca7Var) {
        ((lkb) ((zd8) this.b).q1).f(false);
    }

    @Override
    public final void C() {
        zr1 zr1Var = (zr1) this.b;
        View view = zr1Var.a;
        if (view != null) {
            view.setPressed(false);
            zr1Var.a.setSelected(false);
        }
        View view2 = zr1Var.n;
        if (view2 != null && !zr1Var.d) {
            view2.callOnClick();
            zr1Var.d = true;
        }
    }

    @Override
    public final vn6 D0() {
        return null;
    }

    @Override
    public final Cursor H(Uri uri, String[] strArr, String[] strArr2) {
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
    public final void I(int i, int i2) {
        ((df9) this.b).p(i, i2);
    }

    @Override
    public final void J0(int i, int i2) {
        ((df9) this.b).n(i, i2, null);
    }

    @Override
    public final boolean K(String str, ob1 ob1Var) {
        return false;
    }

    @Override
    public final void W(java.lang.Object r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd3.W(java.lang.Object):void");
    }

    @Override
    public final vn6 W0() {
        return null;
    }

    @Override
    public final void X1(ArrayList arrayList) {
        y67 y67Var = (y67) this.b;
        String str = y67Var.a0;
        if (str != null) {
            y67Var.U(str, y67Var.d0, y67Var.e0, y67Var.c0, y67Var.b0);
        }
    }

    @Override
    public final Object c(Object obj, Object obj2) {
        return ((nv4) this.b).apply(obj2);
    }

    @Override
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }

    @Override
    public final ByteBuffer d() {
        xt6 xt6Var = (xt6) this.b;
        xt6Var.p.c();
        return (ByteBuffer) xt6Var.p.f;
    }

    @Override
    public final String d0() {
        return null;
    }

    @Override
    public final void e() {
        ((uw7) this.b).a();
    }

    @Override
    public final void e0(int i, int i2) {
        ((df9) this.b).q(i, i2);
    }

    @Override
    public final void f(aga agaVar) {
        hn5 hn5Var = (hn5) agaVar;
        im5 im5Var = (im5) this.b;
        im5Var.H.f(im5Var);
    }

    @Override
    public final boolean g() {
        return false;
    }

    @Override
    public final Object mo8get() {
        return new g74((v49) ((u9) this.b).a);
    }

    @Override
    public final float getBlurAngle() {
        return ((xt6) this.b).t;
    }

    @Override
    public final float getBlurExcludeBlurSize() {
        return ((xt6) this.b).s;
    }

    @Override
    public final PointF getBlurExcludePoint() {
        return ((xt6) this.b).r;
    }

    @Override
    public final float getBlurExcludeSize() {
        return ((xt6) this.b).q;
    }

    @Override
    public final int getBlurType() {
        return ((xt6) this.b).n;
    }

    @Override
    public final CharSequence getContentDescription() {
        StringBuilder sb = new StringBuilder();
        u83 u83Var = (u83) this.b;
        sb.append((Object) u83Var.a.getText());
        sb.append(" ");
        sb.append((Object) u83Var.b.getText());
        return sb.toString();
    }

    @Override
    public final float getContrastValue() {
        return j10.B(((xt6) this.b).d, 100.0f, 0.3f, 1.0f);
    }

    @Override
    public final float getEnhanceValue() {
        return ((xt6) this.b).a / 100.0f;
    }

    @Override
    public final float getExposureValue() {
        return ((xt6) this.b).c / 100.0f;
    }

    @Override
    public final float getFadeValue() {
        return ((xt6) this.b).g / 100.0f;
    }

    @Override
    public final float getGrainValue() {
        return (((xt6) this.b).m / 100.0f) * 0.04f;
    }

    @Override
    public final float getHighlightsValue() {
        return j10.z(((xt6) this.b).j, 0.75f, 100.0f, 100.0f);
    }

    @Override
    public final float getSaturationValue() {
        float f = ((xt6) this.b).f / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    @Override
    public final float getShadowsValue() {
        return j10.z(((xt6) this.b).k, 0.55f, 100.0f, 100.0f);
    }

    @Override
    public final float getSharpenValue() {
        return j10.B(((xt6) this.b).o, 100.0f, 0.6f, 0.11f);
    }

    @Override
    public final float getSoftenSkinValue() {
        return ((xt6) this.b).b / 100.0f;
    }

    @Override
    public final int getTintHighlightsColor() {
        return ((xt6) this.b).i;
    }

    @Override
    public final float getTintHighlightsIntensityValue() {
        if (((xt6) this.b).i == 0) {
            return 0.0f;
        }
        return 0.5f;
    }

    @Override
    public final int getTintShadowsColor() {
        return ((xt6) this.b).h;
    }

    @Override
    public final float getTintShadowsIntensityValue() {
        if (((xt6) this.b).h == 0) {
            return 0.0f;
        }
        return 0.5f;
    }

    @Override
    public final float getVignetteValue() {
        return ((xt6) this.b).l / 100.0f;
    }

    @Override
    public final float getWarmthValue() {
        return ((xt6) this.b).e / 100.0f;
    }

    public final lz6 h() {
        lz6 lz6Var = (lz6) this.b;
        if (lz6Var.a != null) {
            if (!Double.isNaN(lz6Var.d) && lz6Var.d < 0.0d) {
                ih6.i("startTime cannot be negative or NaN.");
                return null;
            } else if (!Double.isNaN(lz6Var.e)) {
                if (!Double.isNaN(lz6Var.f) && lz6Var.f >= 0.0d) {
                    return lz6Var;
                }
                ih6.i("preloadTime cannot be negative or Nan.");
                return null;
            } else {
                ih6.i("playbackDuration cannot be NaN.");
                return null;
            }
        }
        ih6.i("media cannot be null.");
        return null;
    }

    @Override
    public final int h0() {
        return 0;
    }

    @Override
    public final rmb i(int i, int i2, byte[] bArr) {
        return gp9.c(this, bArr, i2);
    }

    @Override
    public final boolean j() {
        return !((xt6) this.b).p.r();
    }

    public final String k(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            j26 j26Var = (j26) this.b;
            p26 p26Var = new p26(stringWriter, j26Var.a, j26Var.b, j26Var.c, j26Var.d);
            p26Var.h(obj);
            p26Var.j();
            p26Var.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    @Override
    public final void l(ca7 ca7Var) {
        ((lkb) ((zd8) this.b).q1).f(true);
    }

    @Override
    public final void m(boolean r9, float r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd3.m(boolean, float):void");
    }

    @Override
    public final void n(Object obj) {
        s9 s9Var = (s9) obj;
        st4 st4Var = (st4) this.b;
        ot4 ot4Var = (ot4) st4Var.F.pollLast();
        if (ot4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = ot4Var.a;
        int i = ot4Var.b;
        os4 w = st4Var.c.w(str);
        if (w == null) {
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
            return;
        }
        w.x(i, s9Var.a, s9Var.b);
    }

    @Override
    public final void o(int i) {
        ((y67) this.b).f();
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        zr1 zr1Var = (zr1) this.b;
        View view = zr1Var.a;
        if (view != null) {
            view.setPressed(true);
            zr1Var.a.setSelected(true);
            zr1Var.a.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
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
        zr1 zr1Var = (zr1) this.b;
        hw1 hw1Var = zr1Var.x;
        if (zr1Var.a != null) {
            hw1Var.i9 = ne0.b(hw1Var, zr1Var.w, hw1Var.l6, hw1Var.c(), hw1Var.Ha);
            o8 o8Var = hw1Var.i9;
            if (o8Var != null) {
                zr1Var.b = o8Var;
                o8Var.setOnDismissListener(new z6(zr1Var, (byte) 3));
                hw1Var.A0.G0();
                hw1Var.C0.R = false;
                ImageView imageView = zr1Var.w;
                hw1Var.Pb(imageView);
                if (imageView != hw1Var.y1) {
                    z = true;
                } else {
                    z = false;
                }
                hw1Var.z6(false, z, 0.3f);
                hw1Var.H7(false);
                st1 st1Var = hw1Var.O3;
                if (st1Var != null) {
                    st1Var.d(1, true);
                }
                UndoView undoView = hw1Var.N3;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                ws1 ws1Var = hw1Var.a0;
                if (ws1Var != null && ws1Var.getEditField() != null) {
                    hw1Var.a0.getEditField().setAllowDrawCursor(false);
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
        zr1 zr1Var = (zr1) this.b;
        if (!zr1Var.e && (view = zr1Var.a) != null) {
            view.callOnClick();
            zr1Var.e = true;
            return true;
        }
        return false;
    }

    @Override
    public final void p(int i, int i2) {
        ((df9) this.b).j(i, i2);
    }

    public final ClipDescription q() {
        return ((uv5) this.b).getDescription();
    }

    @Override
    public final void r(byte[] bArr, int i, int i2, anb anbVar, sv2 sv2Var) {
        boolean z;
        t63 a;
        boolean z2;
        o58 o58Var = (o58) this.b;
        o58Var.L(i2 + i, bArr);
        o58Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (o58Var.a() > 0) {
            if (o58Var.a() >= 8) {
                z = true;
            } else {
                z = false;
            }
            g5f.e("Incomplete Mp4Webvtt Top Level box header found.", z);
            int m = o58Var.m() - 8;
            if (o58Var.m() == 1987343459) {
                CharSequence charSequence = null;
                s63 s63Var = null;
                while (m > 0) {
                    if (m >= 8) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    g5f.e("Incomplete vtt cue box header found.", z2);
                    int m2 = o58Var.m();
                    int m3 = o58Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = o58Var.a;
                    int i4 = o58Var.b;
                    String str = nkc.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    o58Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        o8d o8dVar = new o8d();
                        p8d.e(str2, o8dVar);
                        s63Var = o8dVar.a();
                    } else if (m3 == 1885436268) {
                        charSequence = p8d.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (s63Var != null) {
                    s63Var.a = charSequence;
                    s63Var.b = null;
                    a = s63Var.a();
                } else {
                    Pattern pattern = p8d.a;
                    o8d o8dVar2 = new o8d();
                    o8dVar2.c = charSequence;
                    a = o8dVar2.a().a();
                }
                arrayList.add(a);
            } else {
                o58Var.O(m);
            }
        }
        sv2Var.accept(new w63(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override
    public final int s() {
        return 2;
    }

    public final StringBuilder t() {
        y1 y1Var = (y1) this.b;
        if (y1Var instanceof l58) {
            StringBuilder sb = ((l58) y1Var).b.b;
            if (sb.length() != 0) {
                return sb;
            }
            return null;
        }
        return null;
    }

    public final void u() {
        hn5[] hn5VarArr;
        hn5[] hn5VarArr2;
        im5 im5Var = (im5) this.b;
        int i = im5Var.I - 1;
        im5Var.I = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (hn5 hn5Var : im5Var.K) {
            hn5Var.f();
            i2 += hn5Var.Z.a;
        }
        z9c[] z9cVarArr = new z9c[i2];
        int i3 = 0;
        for (hn5 hn5Var2 : im5Var.K) {
            hn5Var2.f();
            int i4 = hn5Var2.Z.a;
            int i5 = 0;
            while (i5 < i4) {
                hn5Var2.f();
                z9cVarArr[i3] = hn5Var2.Z.a(i5);
                i5++;
                i3++;
            }
        }
        im5Var.J = new aac(z9cVarArr);
        im5Var.H.a(im5Var);
    }

    @Override
    public final TextureView v() {
        return null;
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void reset() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void b(cx7 cx7Var) {
    }

    @Override
    public final void w0(rn7 rn7Var) {
    }

    public dd3(MediaInfo mediaInfo) {
        this.a = (byte) 23;
        lz6 lz6Var = new lz6(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.b = lz6Var;
        } else {
            ih6.i("media cannot be null.");
            throw null;
        }
    }

    public dd3(JSONObject jSONObject) {
        this.a = (byte) 23;
        this.b = new lz6(jSONObject);
    }

    public dd3() {
        this.a = (byte) 25;
        this.b = new o58();
    }

    public dd3(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = (byte) 9;
        this.b = new GestureDetector(context, onGestureListener, null);
    }

    public dd3(EditText editText) {
        this.a = (byte) 3;
        this.b = new w27(editText, (byte) 23);
    }

    public dd3(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = (byte) 14;
        if (Build.VERSION.SDK_INT >= 25) {
            this.b = new tv5(uri, clipDescription, uri2);
        } else {
            this.b = new wo3(uri, clipDescription, uri2, (byte) 12);
        }
    }

    public dd3(Context context, Uri uri) {
        this.a = (byte) 7;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public dd3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
