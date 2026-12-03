package defpackage;

import android.content.ClipDescription;
import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Build;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.gms.cast.MediaInfo;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PhotoViewer;
public final class bo4 implements d4a, jq4, r9, sb6, tda, b64, yx4, qo6, a1a, nkb, kb1, ed1, oja, o7, ie8, slc, e2d, jlc {
    public final byte a;
    public final Object b;

    public bo4(Context context, m17 m17Var) {
        this.a = (byte) 16;
        l17 l17Var = ((c17) m17Var.b).c;
        DesugarCollections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = new us6(context, l17Var);
        } else {
            this.b = new us6(context, l17Var);
        }
    }

    @Override
    public final Cursor A(Uri uri, String[] strArr, String[] strArr2) {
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
    public final void B(int i, int i2) {
        ((rc9) this.b).p(i, i2);
    }

    @Override
    public final void C() {
        qr1 qr1Var = (qr1) this.b;
        View view = qr1Var.a;
        if (view != null) {
            view.setPressed(false);
            qr1Var.a.setSelected(false);
        }
        View view2 = qr1Var.n;
        if (view2 != null && !qr1Var.d) {
            view2.callOnClick();
            qr1Var.d = true;
        }
    }

    @Override
    public final boolean C1(int i) {
        return true;
    }

    @Override
    public final boolean D() {
        ((nb8) this.b).K0();
        return true;
    }

    @Override
    public final zl6 D0() {
        return null;
    }

    @Override
    public final void E(byte[] bArr, int i, int i2, mkb mkbVar, kv2 kv2Var) {
        boolean z;
        l63 a;
        boolean z2;
        c38 c38Var = (c38) this.b;
        c38Var.L(i2 + i, bArr);
        c38Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (c38Var.a() > 0) {
            if (c38Var.a() >= 8) {
                z = true;
            } else {
                z = false;
            }
            v2f.e("Incomplete Mp4Webvtt Top Level box header found.", z);
            int m = c38Var.m() - 8;
            if (c38Var.m() == 1987343459) {
                CharSequence charSequence = null;
                k63 k63Var = null;
                while (m > 0) {
                    if (m >= 8) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    v2f.e("Incomplete vtt cue box header found.", z2);
                    int m2 = c38Var.m();
                    int m3 = c38Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = c38Var.a;
                    int i4 = c38Var.b;
                    String str = gic.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    c38Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        g6d g6dVar = new g6d();
                        h6d.e(str2, g6dVar);
                        k63Var = g6dVar.a();
                    } else if (m3 == 1885436268) {
                        charSequence = h6d.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (k63Var != null) {
                    k63Var.a = charSequence;
                    k63Var.b = null;
                    a = k63Var.a();
                } else {
                    Pattern pattern = h6d.a;
                    g6d g6dVar2 = new g6d();
                    g6dVar2.c = charSequence;
                    a = g6dVar2.a().a();
                }
                arrayList.add(a);
            } else {
                c38Var.O(m);
            }
        }
        kv2Var.accept(new o63(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override
    public final void F(Canvas canvas, s1d s1dVar) {
        Paint paint = (Paint) this.b;
        paint.setColor(s1dVar.j);
        paint.setAlpha(s1dVar.a);
        canvas.drawRect(s1dVar.b, paint);
    }

    @Override
    public final long G() {
        vdb vdbVar = ((rgb) this.b).f2;
        if (vdbVar == null) {
            return 0L;
        }
        return vdbVar.Z * ((float) vdbVar.h0);
    }

    @Override
    public final void H(kd1 kd1Var) {
        ((rgb) this.b).c0(kd1Var);
    }

    @Override
    public final boolean I(String str, db1 db1Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final int K() {
        return 2;
    }

    @Override
    public final j64 L() {
        return ((jh8) this.b).M0;
    }

    @Override
    public final void M(long j) {
        t84 t84Var;
        chb chbVar = ((rgb) this.b).a2;
        if (chbVar != null) {
            llc llcVar = chbVar.e;
            if (llcVar != null && ((t84Var = llcVar.d) == null || !t84Var.c0())) {
                return;
            }
            chbVar.m(j);
        }
    }

    @Override
    public final void N(j64 j64Var) {
        ((rgb) this.b).D0(j64Var);
    }

    public final String P(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            q06 q06Var = (q06) this.b;
            w06 w06Var = new w06(stringWriter, q06Var.a, q06Var.b, q06Var.c, q06Var.d);
            w06Var.h(obj);
            w06Var.j();
            w06Var.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    public final ClipDescription Q() {
        return ((bu5) this.b).getDescription();
    }

    public final void T() {
        pl5[] pl5VarArr;
        pl5[] pl5VarArr2;
        qk5 qk5Var = (qk5) this.b;
        int i = qk5Var.I - 1;
        qk5Var.I = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (pl5 pl5Var : qk5Var.K) {
            pl5Var.g();
            i2 += pl5Var.Z.a;
        }
        q7c[] q7cVarArr = new q7c[i2];
        int i3 = 0;
        for (pl5 pl5Var2 : qk5Var.K) {
            pl5Var2.g();
            int i4 = pl5Var2.Z.a;
            int i5 = 0;
            while (i5 < i4) {
                pl5Var2.g();
                q7cVarArr[i3] = pl5Var2.Z.a(i5);
                i5++;
                i3++;
            }
        }
        qk5Var.J = new r7c(q7cVarArr);
        qk5Var.H.a(qk5Var);
    }

    @Override
    public final String V() {
        byte b = this.a;
        return null;
    }

    @Override
    public final void X(int i, int i2) {
        ((rc9) this.b).q(i, i2);
    }

    @Override
    public final void X1(ArrayList arrayList) {
        o57 o57Var = (o57) this.b;
        String str = o57Var.a0;
        if (str != null) {
            o57Var.U(str, o57Var.d0, o57Var.e0, o57Var.c0, o57Var.b0);
        }
    }

    public final boolean Y(android.view.MotionEvent r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bo4.Y(android.view.MotionEvent):boolean");
    }

    @Override
    public final void Z() {
        int i;
        int i2;
        je8 je8Var = (je8) this.b;
        a8 a8Var = je8Var.R;
        if (je8Var.Z) {
            i = 2131745061;
        } else {
            i = 2131745060;
        }
        a8Var.setText(of6.M0(i, null));
        a8 a8Var2 = je8Var.R;
        if (je8Var.Z) {
            i2 = 2131232227;
        } else {
            i2 = 2131232216;
        }
        a8Var2.setIcon(i2);
    }

    @Override
    public final zl6 a1() {
        return null;
    }

    @Override
    public final void b() {
        re8 re8Var = (re8) this.b;
        re8Var.a.c0();
        re8Var.b.c0();
    }

    public final ay6 c() {
        ay6 ay6Var = (ay6) this.b;
        if (ay6Var.a != null) {
            if (!Double.isNaN(ay6Var.d) && ay6Var.d < 0.0d) {
                nf6.i("startTime cannot be negative or NaN.");
                return null;
            } else if (!Double.isNaN(ay6Var.e)) {
                if (!Double.isNaN(ay6Var.f) && ay6Var.f >= 0.0d) {
                    return ay6Var;
                }
                nf6.i("preloadTime cannot be negative or Nan.");
                return null;
            } else {
                nf6.i("playbackDuration cannot be NaN.");
                return null;
            }
        }
        nf6.i("media cannot be null.");
        return null;
    }

    @Override
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != null) {
            if (contentProviderClient instanceof AutoCloseable) {
                contentProviderClient.close();
            } else if (contentProviderClient instanceof ExecutorService) {
                a3.h((ExecutorService) contentProviderClient);
            } else {
                contentProviderClient.release();
            }
        }
    }

    @Override
    public final Object d(Object obj, Object obj2) {
        return ((vu4) this.b).apply(obj2);
    }

    @Override
    public final void f(boolean z) {
        chb chbVar = ((rgb) this.b).a2;
        if (chbVar != null) {
            chbVar.x(-8713, z);
        }
    }

    @Override
    public final void g(float f) {
        ph8 ph8Var;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        if (photoViewer.G2 == null && ((ph8Var = photoViewer.g0) == null || !ph8Var.y)) {
            return;
        }
        if (!photoViewer.H8 && photoViewer.X7.getVisibility() == 0) {
            f = ((photoViewer.Y7.getRightProgress() - photoViewer.Y7.getLeftProgress()) * f) + photoViewer.Y7.getLeftProgress();
        }
        long z0 = photoViewer.z0();
        if (z0 == -9223372036854775807L) {
            photoViewer.a3 = f;
        } else {
            photoViewer.C1((int) (f * ((float) z0)));
        }
        photoViewer.l2(false);
        photoViewer.u3 = false;
    }

    @Override
    public final CharSequence getContentDescription() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                co4 co4Var = (co4) obj;
                float f = co4Var.b;
                return String.valueOf(Math.round((co4Var.a.getProgress() * (co4Var.c - f)) + f));
            default:
                StringBuilder sb = new StringBuilder();
                m83 m83Var = (m83) obj;
                sb.append((Object) m83Var.a.getText());
                sb.append(" ");
                sb.append((Object) m83Var.b.getText());
                return sb.toString();
        }
    }

    @Override
    public final void h(Object obj) {
        q9 q9Var = (q9) obj;
        bt4 bt4Var = (bt4) this.b;
        xs4 xs4Var = (xs4) bt4Var.F.pollFirst();
        if (xs4Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = xs4Var.a;
        int i = xs4Var.b;
        yr4 n = bt4Var.c.n(str);
        if (n == null) {
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
            return;
        }
        n.x(i, q9Var.a, q9Var.b);
    }

    @Override
    public final void i(float f) {
        bh8 bh8Var;
        bh8 bh8Var2;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        ph8 ph8Var = photoViewer.g0;
        if (ph8Var != null && ph8Var.y && (bh8Var2 = photoViewer.s3) != null) {
            int i = photoViewer.q3.h - tlc.S;
            bh8Var2.O = ph8Var;
            if (bh8Var2.a0 != 0) {
                bh8Var2.a0 = 0L;
                bh8Var2.g0 = null;
                bh8Var2.f0 = null;
                bh8Var2.e0 = null;
                bh8Var2.b(-1);
            }
            if (i != 0) {
                bh8Var2.r = i;
                int i2 = ((int) (i * f)) / 5;
                if (bh8Var2.n != i2) {
                    bh8Var2.n = i2;
                }
            }
            String h0 = ol.h0((int) ((ph8Var.getVideoDuration() * f) / 1000), false, false);
            bh8Var2.E = h0;
            bh8Var2.F = (int) Math.ceil(bh8Var2.G.measureText(h0));
            bh8Var2.invalidate();
            if (bh8Var2.f != null) {
                Utilities.e.a(bh8Var2.f);
            }
            double videoDuration = (f * ph8Var.getVideoDuration()) / 1000.0d;
            bh8Var2.P = videoDuration;
            String b = ph8Var.b((int) videoDuration);
            if (b != null) {
                bh8Var2.R.e0(b, null, null, null, 0L);
            }
        } else if (photoViewer.G2 != null && (bh8Var = photoViewer.s3) != null) {
            bh8Var.e(photoViewer.S4, f, photoViewer.q3.h - tlc.S);
        }
        ((PhotoViewer) this.b).l2(true);
        ((PhotoViewer) this.b).R2();
    }

    @Override
    public final int i0() {
        byte b = this.a;
        return 0;
    }

    @Override
    public final void j() {
        ((jh8) this.b).v0(null, true);
    }

    @Override
    public final FrameLayout k() {
        return ((rgb) this.b).G1;
    }

    @Override
    public final rtb l() {
        return ((rgb) this.b).A1;
    }

    @Override
    public final kd1 m() {
        rgb rgbVar = (rgb) this.b;
        rgbVar.j2 = true;
        return rgbVar.g0();
    }

    @Override
    public final void m0(int i, int i2) {
        ((rc9) this.b).n(i, i2, null);
    }

    @Override
    public final void n(boolean r9, float r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bo4.n(boolean, float):void");
    }

    @Override
    public final void o(int i) {
        ((o57) this.b).f();
    }

    @Override
    public final void onDismiss() {
        byte b = this.a;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        qr1 qr1Var = (qr1) this.b;
        View view = qr1Var.a;
        if (view != null) {
            view.setPressed(true);
            qr1Var.a.setSelected(true);
            qr1Var.a.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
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
        qr1 qr1Var = (qr1) this.b;
        bw1 bw1Var = qr1Var.x;
        if (qr1Var.a != null) {
            bw1Var.i9 = ce0.b(bw1Var, qr1Var.w, bw1Var.l6, bw1Var.c(), bw1Var.Da);
            m8 m8Var = bw1Var.i9;
            if (m8Var != null) {
                qr1Var.b = m8Var;
                m8Var.setOnDismissListener(new x6(qr1Var, (byte) 3));
                bw1Var.A0.G0();
                bw1Var.C0.R = false;
                ImageView imageView = qr1Var.w;
                bw1Var.Nb(imageView);
                if (imageView != bw1Var.y1) {
                    z = true;
                } else {
                    z = false;
                }
                bw1Var.y6(false, z, 0.3f);
                bw1Var.G7(false);
                mt1 mt1Var = bw1Var.O3;
                if (mt1Var != null) {
                    mt1Var.d(1, true);
                }
                UndoView undoView = bw1Var.N3;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                ns1 ns1Var = bw1Var.a0;
                if (ns1Var != null && ns1Var.getEditField() != null) {
                    bw1Var.a0.getEditField().setAllowDrawCursor(false);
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
        qr1 qr1Var = (qr1) this.b;
        if (!qr1Var.e && (view = qr1Var.a) != null) {
            view.callOnClick();
            qr1Var.e = true;
            return true;
        }
        return false;
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        sr8 sr8Var = (sr8) this.b;
        rr8 rr8Var = sr8Var.M;
        ol.r(rr8Var);
        llc llcVar = sr8Var.E;
        if (llcVar != null && llcVar.c0()) {
            ol.d3(rr8Var);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((sr8) this.b).h();
    }

    @Override
    public final kd1 p() {
        w18 w18Var = ((rgb) this.b).L0;
        for (int i = 0; i < w18Var.getChildCount(); i++) {
            if (w18Var.getChildAt(i) instanceof kd1) {
                return (kd1) w18Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override
    public final void q(int i, int i2) {
        ((rc9) this.b).j(i, i2);
    }

    @Override
    public final long r() {
        chb chbVar = ((rgb) this.b).a2;
        if (chbVar != null) {
            return chbVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override
    public final dkb s(int i, int i2, byte[] bArr) {
        return cn9.c(this, bArr, i2);
    }

    @Override
    public final void t(uda udaVar) {
        pl5 pl5Var = (pl5) udaVar;
        qk5 qk5Var = (qk5) this.b;
        qk5Var.H.t(qk5Var);
    }

    @Override
    public final void v(String str) {
        ((re8) this.b).m0(str);
    }

    @Override
    public final void v0(gm7 gm7Var) {
        switch (this.a) {
            case 20:
                return;
            default:
                a68 a68Var = (a68) this.b;
                if (!TextUtils.isEmpty(gm7Var.b)) {
                    a68Var.Z[0].setText(gm7Var.b);
                }
                if (!TextUtils.isEmpty(gm7Var.d)) {
                    a68Var.Z[1].setText(gm7Var.d);
                }
                if (!TextUtils.isEmpty(gm7Var.c)) {
                    a68Var.Z[2].setText(gm7Var.c);
                }
                int i = gm7Var.n;
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            a68Var.x = "female";
                            a68Var.Z[4].setText(of6.M0(2131747283, null));
                        }
                    } else {
                        a68Var.x = "male";
                        a68Var.Z[4].setText(of6.M0(2131747222, null));
                    }
                }
                if (!TextUtils.isEmpty(gm7Var.m)) {
                    String str = gm7Var.m;
                    a68Var.s = str;
                    String str2 = (String) a68Var.Z0.get(str);
                    if (str2 != null) {
                        a68Var.Z[5].setText(str2);
                    }
                }
                if (!TextUtils.isEmpty(gm7Var.l)) {
                    String str3 = gm7Var.l;
                    a68Var.w = str3;
                    String str4 = (String) a68Var.Z0.get(str3);
                    if (str4 != null) {
                        a68Var.Z[6].setText(str4);
                    }
                }
                int i2 = gm7Var.k;
                if (i2 > 0 && gm7Var.j > 0 && gm7Var.i > 0) {
                    a68Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i2), Integer.valueOf(gm7Var.j), Integer.valueOf(gm7Var.i)));
                    return;
                }
                return;
        }
    }

    @Override
    public final void w(String str) {
        switch (this.a) {
            case 20:
                String c = k11.c(str);
                if (!TextUtils.isEmpty(c)) {
                    yg7.s1(((tp7) this.b).a).a2().a(c, null, new ym0((byte) 19));
                    return;
                } else {
                    ol.d3(new qk6((byte) 6));
                    return;
                }
            default:
                return;
        }
    }

    @Override
    public final void x() {
        byte b = this.a;
    }

    @Override
    public final FrameLayout y() {
        return (rgb) this.b;
    }

    @Override
    public final long z() {
        vdb vdbVar = ((rgb) this.b).f2;
        if (vdbVar == null) {
            return 0L;
        }
        return vdbVar.a0 * ((float) vdbVar.h0);
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    private final void O(String str) {
    }

    private final void R() {
    }

    private final void S() {
    }

    private final void U() {
    }

    private final void W() {
    }

    private final void e(gm7 gm7Var) {
    }

    @Override
    public final void J() {
    }

    @Override
    public final void onRenderedFirstFrame(bk bkVar) {
    }

    @Override
    public final void onSeekFinished(bk bkVar) {
    }

    @Override
    public final void onSeekStarted(bk bkVar) {
    }

    @Override
    public final void reset() {
    }

    @Override
    public final void u() {
    }

    public bo4(MediaInfo mediaInfo) {
        this.a = (byte) 17;
        ay6 ay6Var = new ay6(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.b = ay6Var;
        } else {
            nf6.i("media cannot be null.");
            throw null;
        }
    }

    public bo4(JSONObject jSONObject) {
        this.a = (byte) 17;
        this.b = new ay6(jSONObject);
    }

    @Override
    public final void onError(llc llcVar, Exception exc) {
    }

    public bo4(byte b) {
        this.a = b;
        switch (b) {
            case 28:
                this.b = new Paint();
                return;
            default:
                this.b = new c38();
                return;
        }
    }

    public bo4(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = (byte) 8;
        if (Build.VERSION.SDK_INT >= 25) {
            this.b = new au5(uri, clipDescription, uri2);
        } else {
            this.b = new no3(uri, clipDescription, uri2, (byte) 12);
        }
    }

    public bo4(Context context, Uri uri) {
        this.a = (byte) 1;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public bo4(Context context, by4 by4Var) {
        this.a = (byte) 3;
        this.b = new ay4(context, by4Var);
    }

    public bo4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }
}
