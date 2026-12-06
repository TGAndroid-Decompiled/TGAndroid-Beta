package defpackage;

import android.content.ClipDescription;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import com.google.android.gms.cast.MediaInfo;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class kt4 implements t9, jc6, mfa, oy4, ip6, w5a, t2a, jmb, qb1, z19, uk8, d63, yf8, nmc, c31, dm0, l35 {
    public final byte a;
    public final Object b;

    public kt4(Context context, e27 e27Var) {
        this.a = (byte) 14;
        d27 d27Var = ((u17) e27Var.b).c;
        DesugarCollections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = new mt6(context, d27Var);
        } else {
            this.b = new mt6(context, d27Var);
        }
    }

    @Override
    public final void A() {
        wr1 wr1Var = (wr1) this.b;
        View view = wr1Var.a;
        if (view != null) {
            view.setPressed(false);
            wr1Var.a.setSelected(false);
        }
        View view2 = wr1Var.n;
        if (view2 != null && !wr1Var.d) {
            view2.callOnClick();
            wr1Var.d = true;
        }
    }

    @Override
    public final void B(float f, float f2, float f3, float f4, Canvas canvas) {
        kz8 kz8Var = (kz8) this.b;
        RectF rectF = kz8Var.q;
        m35 m35Var = kz8Var.h;
        if (kz8Var.b == null) {
            return;
        }
        m35Var.b.set(kz8Var.f);
        rectF.set(f, f2, f3, f4);
        m35Var.a(0.0f, 0.0f, 1.0f, canvas, rectF);
    }

    @Override
    public final void C(String str) {
        String c = q11.c(str);
        if (!TextUtils.isEmpty(c)) {
            qh7.s1(((kq7) this.b).a).a2().a(c, null, new en0((byte) 19));
        } else {
            ul.e3(new hl6((byte) 6));
        }
    }

    @Override
    public final qm6 C0() {
        return null;
    }

    @Override
    public final void D(int i, int i2) {
        ((ie9) this.b).n(i, i2, null);
    }

    @Override
    public final int D0() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        rm0 rm0Var = profileActivity.a6;
        return qo2.f(profileActivity.m2(), 352321535, rm0Var.a(rm0Var.d));
    }

    @Override
    public final int D1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        rm0 rm0Var = profileActivity.a6;
        return svb.r1(profileActivity.m2(), rm0Var.a(rm0Var.b));
    }

    public final ClipDescription E() {
        return ((ru5) this.b).getDescription();
    }

    @Override
    public final float E0() {
        return -1.0f;
    }

    public final void F() {
        em5[] em5VarArr;
        em5[] em5VarArr2;
        fl5 fl5Var = (fl5) this.b;
        int i = fl5Var.I - 1;
        fl5Var.I = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (em5 em5Var : fl5Var.K) {
            em5Var.f();
            i2 += em5Var.Z.a;
        }
        l9c[] l9cVarArr = new l9c[i2];
        int i3 = 0;
        for (em5 em5Var2 : fl5Var.K) {
            em5Var2.f();
            int i4 = em5Var2.Z.a;
            int i5 = 0;
            while (i5 < i4) {
                em5Var2.f();
                l9cVarArr[i3] = em5Var2.Z.a(i5);
                i5++;
                i3++;
            }
        }
        fl5Var.J = new m9c(l9cVarArr);
        fl5Var.H.a(fl5Var);
    }

    @Override
    public final void F0() {
        ye8 ye8Var = ((ze8) this.b).a;
        if (ye8Var != null) {
            PhotoViewer photoViewer = ((kh8) ye8Var).a;
            if (photoViewer.d2 == 1) {
                photoViewer.H2 = true;
                photoViewer.B2();
            }
        }
    }

    public final boolean G(android.view.MotionEvent r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kt4.G(android.view.MotionEvent):boolean");
    }

    @Override
    public final float G0() {
        return -1.0f;
    }

    @Override
    public final boolean L(String str, jb1 jb1Var) {
        return false;
    }

    @Override
    public final int U() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        rm0 rm0Var = profileActivity.a6;
        return qo2.f(profileActivity.m2(), 553648127, rm0Var.a(rm0Var.c));
    }

    @Override
    public final qm6 V0() {
        return null;
    }

    @Override
    public final void W1(ArrayList arrayList) {
        g67 g67Var = (g67) this.b;
        String str = g67Var.a0;
        if (str != null) {
            g67Var.U(str, g67Var.d0, g67Var.e0, g67Var.c0, g67Var.b0);
        }
    }

    @Override
    public final void X() {
        ye8 ye8Var = ((ze8) this.b).a;
        if (ye8Var != null) {
            ((kh8) ye8Var).a.f0.invalidate();
        }
    }

    @Override
    public final int a2() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        rm0 rm0Var = profileActivity.a6;
        return svb.r1(profileActivity.m2(), rm0Var.a(rm0Var.e));
    }

    @Override
    public final void b(k97 k97Var) {
        ((ujb) ((dd8) this.b).q1).f(true);
    }

    @Override
    public final void c(d31 d31Var, n21 n21Var, ys0 ys0Var, o62 o62Var) {
        ((qk8) this.b).g(true, n21Var, ys0Var, o62Var);
    }

    @Override
    public final String c0() {
        return null;
    }

    public final sy6 d() {
        sy6 sy6Var = (sy6) this.b;
        if (sy6Var.a != null) {
            if (!Double.isNaN(sy6Var.d) && sy6Var.d < 0.0d) {
                eg6.i("startTime cannot be negative or NaN.");
                return null;
            } else if (!Double.isNaN(sy6Var.e)) {
                if (!Double.isNaN(sy6Var.f) && sy6Var.f >= 0.0d) {
                    return sy6Var;
                }
                eg6.i("preloadTime cannot be negative or Nan.");
                return null;
            } else {
                eg6.i("playbackDuration cannot be NaN.");
                return null;
            }
        }
        eg6.i("media cannot be null.");
        return null;
    }

    @Override
    public final void e() {
        hg8 hg8Var = (hg8) this.b;
        hg8Var.a.c0();
        hg8Var.b.c0();
    }

    @Override
    public final void f(int i, int i2) {
        ((ie9) this.b).j(i, i2);
    }

    @Override
    public final CharSequence getContentDescription() {
        StringBuilder sb = new StringBuilder();
        r83 r83Var = (r83) this.b;
        sb.append((Object) r83Var.a.getText());
        sb.append(" ");
        sb.append((Object) r83Var.b.getText());
        return sb.toString();
    }

    @Override
    public final void h() {
        ((cw7) this.b).a();
    }

    @Override
    public final int h0() {
        return 0;
    }

    @Override
    public final Object i(Object obj, Object obj2) {
        return ((kv4) this.b).apply(obj2);
    }

    @Override
    public final void invalidate() {
        ((PhotoViewer) this.b).f0.invalidate();
    }

    @Override
    public final void j(Object obj) {
        s9 s9Var = (s9) obj;
        pt4 pt4Var = (pt4) this.b;
        lt4 lt4Var = (lt4) pt4Var.F.pollFirst();
        if (lt4Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = lt4Var.a;
        int i = lt4Var.b;
        ks4 n = pt4Var.c.n(str);
        if (n == null) {
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
            return;
        }
        n.x(i, s9Var.a, s9Var.b);
    }

    @Override
    public final void j0(boolean z) {
        ((ze8) this.b).c.setAspectLock(z);
    }

    @Override
    public final TextureView k() {
        return null;
    }

    @Override
    public final void l(int i, int i2) {
        ((ie9) this.b).p(i, i2);
    }

    @Override
    public final void m(k97 k97Var) {
        ((ujb) ((dd8) this.b).q1).f(false);
    }

    @Override
    public final void n(boolean r9, float r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kt4.n(boolean, float):void");
    }

    @Override
    public final zlb o(int i, int i2, byte[] bArr) {
        return to9.c(this, bArr, i2);
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        wr1 wr1Var = (wr1) this.b;
        View view = wr1Var.a;
        if (view != null) {
            view.setPressed(true);
            wr1Var.a.setSelected(true);
            wr1Var.a.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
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
        wr1 wr1Var = (wr1) this.b;
        gw1 gw1Var = wr1Var.x;
        if (wr1Var.a != null) {
            gw1Var.i9 = ie0.b(gw1Var, wr1Var.w, gw1Var.l6, gw1Var.c(), gw1Var.Da);
            o8 o8Var = gw1Var.i9;
            if (o8Var != null) {
                wr1Var.b = o8Var;
                o8Var.setOnDismissListener(new z6(wr1Var, (byte) 3));
                gw1Var.A0.G0();
                gw1Var.C0.R = false;
                ImageView imageView = wr1Var.w;
                gw1Var.Ob(imageView);
                if (imageView != gw1Var.y1) {
                    z = true;
                } else {
                    z = false;
                }
                gw1Var.y6(false, z, 0.3f);
                gw1Var.G7(false);
                rt1 rt1Var = gw1Var.O3;
                if (rt1Var != null) {
                    rt1Var.d(1, true);
                }
                UndoView undoView = gw1Var.N3;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                ts1 ts1Var = gw1Var.a0;
                if (ts1Var != null && ts1Var.getEditField() != null) {
                    gw1Var.a0.getEditField().setAllowDrawCursor(false);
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
        wr1 wr1Var = (wr1) this.b;
        if (!wr1Var.e && (view = wr1Var.a) != null) {
            view.callOnClick();
            wr1Var.e = true;
            return true;
        }
        return false;
    }

    @Override
    public final void p(int i) {
        ((g67) this.b).f();
    }

    @Override
    public final void q(nfa nfaVar) {
        em5 em5Var = (em5) nfaVar;
        fl5 fl5Var = (fl5) this.b;
        fl5Var.H.q(fl5Var);
    }

    @Override
    public final float q1() {
        return 0.0f;
    }

    @Override
    public final void r(String str) {
        ((hg8) this.b).m0(str);
    }

    @Override
    public final int r1() {
        return 0;
    }

    @Override
    public final void s(byte[] bArr, int i, int i2, imb imbVar, ov2 ov2Var) {
        boolean z;
        p63 a;
        boolean z2;
        r48 r48Var = (r48) this.b;
        r48Var.L(i2 + i, bArr);
        r48Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (r48Var.a() > 0) {
            if (r48Var.a() >= 8) {
                z = true;
            } else {
                z = false;
            }
            u4f.e("Incomplete Mp4Webvtt Top Level box header found.", z);
            int m = r48Var.m() - 8;
            if (r48Var.m() == 1987343459) {
                CharSequence charSequence = null;
                o63 o63Var = null;
                while (m > 0) {
                    if (m >= 8) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    u4f.e("Incomplete vtt cue box header found.", z2);
                    int m2 = r48Var.m();
                    int m3 = r48Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = r48Var.a;
                    int i4 = r48Var.b;
                    String str = dkc.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    r48Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        d8d d8dVar = new d8d();
                        e8d.e(str2, d8dVar);
                        o63Var = d8dVar.a();
                    } else if (m3 == 1885436268) {
                        charSequence = e8d.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (o63Var != null) {
                    o63Var.a = charSequence;
                    o63Var.b = null;
                    a = o63Var.a();
                } else {
                    Pattern pattern = e8d.a;
                    d8d d8dVar2 = new d8d();
                    d8dVar2.c = charSequence;
                    a = d8dVar2.a().a();
                }
                arrayList.add(a);
            } else {
                r48Var.O(m);
            }
        }
        ov2Var.accept(new s63(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override
    public final int s0() {
        return 0;
    }

    @Override
    public final boolean s1(int i) {
        return true;
    }

    @Override
    public final void t(int i, int i2) {
        ((ie9) this.b).q(i, i2);
    }

    @Override
    public final int u() {
        return 2;
    }

    @Override
    public final void v(d31 d31Var, n21 n21Var, o21 o21Var, yw ywVar) {
        ((qk8) this.b).g(false, n21Var, o21Var, ywVar);
    }

    public final void w(Runnable runnable) {
        Runnable runnable2 = (Runnable) ((HashMap) this.b).remove(runnable);
        if (runnable2 != null) {
            ul.r(runnable2);
        }
    }

    public final void y() {
        HashMap hashMap = (HashMap) this.b;
        for (Map.Entry entry : hashMap.entrySet()) {
            ul.r((Runnable) entry.getValue());
        }
        hashMap.clear();
    }

    public final String z(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            g16 g16Var = (g16) this.b;
            m16 m16Var = new m16(stringWriter, g16Var.a, g16Var.b, g16Var.c, g16Var.d);
            m16Var.h(obj);
            m16Var.j();
            m16Var.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    @Override
    public final void z0(boolean z) {
        ye8 ye8Var = ((ze8) this.b).a;
        if (ye8Var != null) {
            ((kh8) ye8Var).b(z);
        }
    }

    @Override
    public final void g(kw7 kw7Var) {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void reset() {
    }

    @Override
    public final void w0(ym7 ym7Var) {
    }

    @Override
    public final void x() {
    }

    public kt4(MediaInfo mediaInfo) {
        this.a = (byte) 15;
        sy6 sy6Var = new sy6(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.b = sy6Var;
        } else {
            eg6.i("media cannot be null.");
            throw null;
        }
    }

    public kt4(JSONObject jSONObject) {
        this.a = (byte) 15;
        this.b = new sy6(jSONObject);
    }

    public kt4(byte b) {
        this.a = b;
        switch (b) {
            case 26:
                this.b = new HashMap();
                return;
            default:
                this.b = new r48();
                return;
        }
    }

    public kt4(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = (byte) 6;
        if (Build.VERSION.SDK_INT >= 25) {
            this.b = new qu5(uri, clipDescription, uri2);
        } else {
            this.b = new uo3(uri, clipDescription, uri2, (byte) 12);
        }
    }

    public kt4(Context context, ry4 ry4Var) {
        this.a = (byte) 1;
        this.b = new qy4(context, ry4Var);
    }

    public kt4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
