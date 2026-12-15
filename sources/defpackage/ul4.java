package defpackage;

import android.content.ClipDescription;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.GestureDetector;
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
public final class ul4 implements fz7, mr4, u9, je6, eha, ez4, ir6, o7a, l4a, mob, yb1, a49, rm8, v63, vh8, soc, h31 {
    public final byte a;
    public final Object b;

    public ul4(Context context, r37 r37Var) {
        this.a = (byte) 18;
        q37 q37Var = ((h37) r37Var.b).c;
        DesugarCollections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = new av6(context, q37Var);
        } else {
            this.b = new av6(context, q37Var);
        }
    }

    @Override
    public final void A2(java.lang.Object r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul4.A2(java.lang.Object):void");
    }

    @Override
    public final void B() {
        xr1 xr1Var = (xr1) this.b;
        View view = xr1Var.a;
        if (view != null) {
            view.setPressed(false);
            xr1Var.a.setSelected(false);
        }
        View view2 = xr1Var.n;
        if (view2 != null && !xr1Var.d) {
            view2.callOnClick();
            xr1Var.d = true;
        }
    }

    public final void C(HashMap hashMap) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : hashMap.entrySet()) {
            if (sb.length() > 0) {
                sb.append(',');
            }
            sb.append(entry.getKey());
            sb.append(':');
            sb.append(entry.getValue());
        }
        ((SharedPreferences) this.b).edit().putString("market_search_collections", sb.toString()).apply();
    }

    @Override
    public final void I(String str) {
        String c = v11.c(str);
        if (!TextUtils.isEmpty(c)) {
            ij7.s1(((bs7) this.b).a).a2().a(c, null, new jn0((byte) 18));
        } else {
            bm.f3(new in6((byte) 6));
        }
    }

    @Override
    public final void O0() {
        wg8 wg8Var = ((xg8) this.b).a;
        if (wg8Var != null) {
            ((hj8) wg8Var).a.f0.invalidate();
        }
    }

    @Override
    public final ro6 S0() {
        return null;
    }

    @Override
    public final boolean T1(int i) {
        return true;
    }

    @Override
    public final void c(fha fhaVar) {
        co5 co5Var = (co5) fhaVar;
        dn5 dn5Var = (dn5) this.b;
        dn5Var.H.c(dn5Var);
    }

    @Override
    public final String c1() {
        return null;
    }

    @Override
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }

    @Override
    public final void d() {
        ei8 ei8Var = (ei8) this.b;
        ei8Var.a.d0();
        ei8Var.b.d0();
    }

    @Override
    public final Object e(Object obj, Object obj2) {
        return ((aw4) this.b).apply(obj2);
    }

    @Override
    public final void e2(int i, int i2) {
        ((fg9) this.b).n(i, i2, null);
    }

    @Override
    public final void f() {
        ((rx7) this.b).a();
    }

    @Override
    public final void g(Object obj) {
        t9 t9Var = (t9) obj;
        fu4 fu4Var = (fu4) this.b;
        bu4 bu4Var = (bu4) fu4Var.F.pollLast();
        if (bu4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = bu4Var.a;
        int i = bu4Var.b;
        bt4 y = fu4Var.c.y(str);
        if (y == null) {
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
            return;
        }
        y.x(i, t9Var.a, t9Var.b);
    }

    @Override
    public final void g2(boolean z) {
        wg8 wg8Var = ((xg8) this.b).a;
        if (wg8Var != null) {
            ((hj8) wg8Var).b(z);
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        StringBuilder sb = new StringBuilder();
        i93 i93Var = (i93) this.b;
        sb.append((Object) i93Var.a.getText());
        sb.append(" ");
        sb.append((Object) i93Var.b.getText());
        return sb.toString();
    }

    @Override
    public final void h(xa7 xa7Var) {
        ((xlb) ((bf8) this.b).r1).f(true);
    }

    @Override
    public final boolean h0(String str, rb1 rb1Var) {
        return false;
    }

    @Override
    public final cob i(int i, int i2, byte[] bArr) {
        return ms9.c(this, bArr, i2);
    }

    @Override
    public final void invalidate() {
        ((PhotoViewer) this.b).f0.invalidate();
    }

    @Override
    public final void j(i31 i31Var, s21 s21Var, ct0 ct0Var, p62 p62Var) {
        ((nm8) this.b).g(true, s21Var, ct0Var, p62Var);
    }

    @Override
    public final void k(boolean r9, float r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul4.k(boolean, float):void");
    }

    @Override
    public final void l(byte[] bArr, int i, int i2, lob lobVar, ew2 ew2Var) {
        boolean z;
        h73 a;
        boolean z2;
        p68 p68Var = (p68) this.b;
        p68Var.L(i2 + i, bArr);
        p68Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (p68Var.a() > 0) {
            if (p68Var.a() >= 8) {
                z = true;
            } else {
                z = false;
            }
            a7f.e("Incomplete Mp4Webvtt Top Level box header found.", z);
            int m = p68Var.m() - 8;
            if (p68Var.m() == 1987343459) {
                CharSequence charSequence = null;
                g73 g73Var = null;
                while (m > 0) {
                    if (m >= 8) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    a7f.e("Incomplete vtt cue box header found.", z2);
                    int m2 = p68Var.m();
                    int m3 = p68Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = p68Var.a;
                    int i4 = p68Var.b;
                    String str = gmc.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    p68Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        jad jadVar = new jad();
                        kad.e(str2, jadVar);
                        g73Var = jadVar.a();
                    } else if (m3 == 1885436268) {
                        charSequence = kad.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (g73Var != null) {
                    g73Var.a = charSequence;
                    g73Var.b = null;
                    a = g73Var.a();
                } else {
                    Pattern pattern = kad.a;
                    jad jadVar2 = new jad();
                    jadVar2.c = charSequence;
                    a = jadVar2.a().a();
                }
                arrayList.add(a);
            } else {
                p68Var.O(m);
            }
        }
        ew2Var.accept(new k73(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override
    public final void l1(int i, int i2) {
        ((fg9) this.b).q(i, i2);
    }

    @Override
    public final void l2(ArrayList arrayList) {
        t77 t77Var = (t77) this.b;
        String str = t77Var.a0;
        if (str != null) {
            t77Var.U(str, t77Var.d0, t77Var.e0, t77Var.c0, t77Var.b0);
        }
    }

    public final g07 m() {
        g07 g07Var = (g07) this.b;
        if (g07Var.a != null) {
            if (!Double.isNaN(g07Var.d) && g07Var.d < 0.0d) {
                ei6.j("startTime cannot be negative or NaN.");
                return null;
            } else if (!Double.isNaN(g07Var.e)) {
                if (!Double.isNaN(g07Var.f) && g07Var.f >= 0.0d) {
                    return g07Var;
                }
                ei6.j("preloadTime cannot be negative or Nan.");
                return null;
            } else {
                ei6.j("playbackDuration cannot be NaN.");
                return null;
            }
        }
        ei6.j("media cannot be null.");
        return null;
    }

    @Override
    public final TextureView m0() {
        return null;
    }

    @Override
    public final void n(String str) {
        ((ei8) this.b).n0(str);
    }

    @Override
    public final void o(i31 i31Var, s21 s21Var, t21 t21Var, dx dxVar) {
        ((nm8) this.b).g(false, s21Var, t21Var, dxVar);
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        xr1 xr1Var = (xr1) this.b;
        View view = xr1Var.a;
        if (view != null) {
            view.setPressed(true);
            xr1Var.a.setSelected(true);
            xr1Var.a.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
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
        xr1 xr1Var = (xr1) this.b;
        gw1 gw1Var = xr1Var.x;
        if (xr1Var.a != null) {
            gw1Var.i9 = oe0.b(gw1Var, xr1Var.w, gw1Var.l6, gw1Var.c(), gw1Var.Ga);
            o8 o8Var = gw1Var.i9;
            if (o8Var != null) {
                xr1Var.b = o8Var;
                o8Var.setOnDismissListener(new z6(xr1Var, (byte) 3));
                gw1Var.A0.H0();
                gw1Var.C0.R = false;
                ImageView imageView = xr1Var.w;
                gw1Var.Lb(imageView);
                if (imageView != gw1Var.y1) {
                    z = true;
                } else {
                    z = false;
                }
                gw1Var.x6(false, z, 0.3f);
                gw1Var.D7(false);
                st1 st1Var = gw1Var.O3;
                if (st1Var != null) {
                    st1Var.d(1, true);
                }
                UndoView undoView = gw1Var.N3;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                ws1 ws1Var = gw1Var.a0;
                if (ws1Var != null && ws1Var.getEditField() != null) {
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
        xr1 xr1Var = (xr1) this.b;
        if (!xr1Var.e && (view = xr1Var.a) != null) {
            view.callOnClick();
            xr1Var.e = true;
            return true;
        }
        return false;
    }

    @Override
    public final int p() {
        return 2;
    }

    @Override
    public final int p0() {
        return 0;
    }

    public final void q(long j) {
        HashMap r = r();
        Integer num = (Integer) r.get(Long.valueOf(j));
        Long valueOf = Long.valueOf(j);
        int i = 1;
        if (num != null) {
            i = 1 + num.intValue();
        }
        r.put(valueOf, Integer.valueOf(i));
        C(r);
    }

    @Override
    public final void q0(int i, int i2) {
        ((fg9) this.b).p(i, i2);
    }

    @Override
    public final void q1(boolean z) {
        ((xg8) this.b).c.setAspectLock(z);
    }

    public final HashMap r() {
        String[] split;
        HashMap hashMap = new HashMap();
        String string = ((SharedPreferences) this.b).getString("market_search_collections", "");
        if (!TextUtils.isEmpty(string)) {
            for (String str : string.split(",")) {
                int indexOf = str.indexOf(58);
                if (indexOf > 0) {
                    try {
                        hashMap.put(Long.valueOf(Long.parseLong(str.substring(0, indexOf))), Integer.valueOf(Integer.parseInt(str.substring(indexOf + 1))));
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
        return hashMap;
    }

    @Override
    public final void r2() {
        wg8 wg8Var = ((xg8) this.b).a;
        if (wg8Var != null) {
            PhotoViewer photoViewer = ((hj8) wg8Var).a;
            if (photoViewer.d2 == 1) {
                photoViewer.H2 = true;
                photoViewer.B2();
            }
        }
    }

    @Override
    public final void s(int i) {
        ((t77) this.b).f();
    }

    @Override
    public final Cursor t(Uri uri, String[] strArr, String[] strArr2) {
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

    public final String u(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            f36 f36Var = (f36) this.b;
            l36 l36Var = new l36(stringWriter, f36Var.a, f36Var.b, f36Var.c, f36Var.d);
            l36Var.h(obj);
            l36Var.j();
            l36Var.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    @Override
    public final ro6 u1() {
        return null;
    }

    public final ClipDescription v() {
        return ((pw5) this.b).getDescription();
    }

    public final void w() {
        co5[] co5VarArr;
        co5[] co5VarArr2;
        dn5 dn5Var = (dn5) this.b;
        int i = dn5Var.I - 1;
        dn5Var.I = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (co5 co5Var : dn5Var.K) {
            co5Var.b();
            i2 += co5Var.Z.a;
        }
        sbc[] sbcVarArr = new sbc[i2];
        int i3 = 0;
        for (co5 co5Var2 : dn5Var.K) {
            co5Var2.b();
            int i4 = co5Var2.Z.a;
            int i5 = 0;
            while (i5 < i4) {
                co5Var2.b();
                sbcVarArr[i3] = co5Var2.Z.a(i5);
                i5++;
                i3++;
            }
        }
        dn5Var.J = new tbc(sbcVarArr);
        dn5Var.H.a(dn5Var);
    }

    @Override
    public final void w0(xa7 xa7Var) {
        ((xlb) ((bf8) this.b).r1).f(false);
    }

    public final ArrayList x() {
        String[] split;
        ArrayList arrayList = new ArrayList();
        String string = ((SharedPreferences) this.b).getString("market_search_recent", "");
        if (!TextUtils.isEmpty(string)) {
            for (String str : string.split("\n")) {
                if (!TextUtils.isEmpty(str)) {
                    arrayList.add(str);
                }
            }
        }
        return arrayList;
    }

    public final void y(String str) {
        ArrayList x = x();
        boolean z = false;
        for (int size = x.size() - 1; size >= 0; size--) {
            if (((String) x.get(size)).equalsIgnoreCase(str)) {
                x.remove(size);
                z = true;
            }
        }
        if (z) {
            ((SharedPreferences) this.b).edit().putString("market_search_recent", TextUtils.join("\n", x)).apply();
        }
    }

    @Override
    public final void z(int i, int i2) {
        ((fg9) this.b).j(i, i2);
    }

    @Override
    public final void A() {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void reset() {
    }

    @Override
    public final void P1(oo7 oo7Var) {
    }

    @Override
    public final void b(zx7 zx7Var) {
    }

    public ul4(byte b) {
        this.a = b;
        switch (b) {
            case 21:
                this.b = new p68();
                return;
            default:
                this.b = new ArrayList();
                return;
        }
    }

    public ul4(MediaInfo mediaInfo) {
        this.a = (byte) 19;
        g07 g07Var = new g07(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.b = g07Var;
        } else {
            ei6.j("media cannot be null.");
            throw null;
        }
    }

    public ul4(JSONObject jSONObject) {
        this.a = (byte) 19;
        this.b = new g07(jSONObject);
    }

    public ul4(int i) {
        this.a = (byte) 5;
        this.b = ij7.s1(i).a4;
    }

    public ul4(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = (byte) 4;
        this.b = new GestureDetector(context, onGestureListener, null);
    }

    public ul4(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = (byte) 10;
        if (Build.VERSION.SDK_INT >= 25) {
            this.b = new ow5(uri, clipDescription, uri2);
        } else {
            this.b = new jp3(uri, clipDescription, uri2, (byte) 12);
        }
    }

    public ul4(Context context, Uri uri) {
        this.a = (byte) 2;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public ul4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
