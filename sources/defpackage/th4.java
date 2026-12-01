package defpackage;

import android.content.ClipDescription;
import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.cast.MediaInfo;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.io.StringWriter;
import java.lang.reflect.Array;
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
public final class th4 implements gv7, k3a, qp4, r9, za6, bda, g54, ex4, xn6, h0a, rjb, ya1, sc1, via, o7, pd8, skc {
    public final byte a;
    public Object b;

    public th4(Context context, t07 t07Var) {
        this.a = (byte) 18;
        s07 s07Var = ((j07) t07Var.b).c;
        DesugarCollections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = new bs6(context, s07Var);
        } else {
            this.b = new bs6(context, s07Var);
        }
    }

    public static float[] P(ArrayList arrayList) {
        float f;
        int i;
        int i2;
        float f2;
        double d;
        double d2;
        double[] dArr;
        ArrayList arrayList2;
        float f3;
        float f4;
        int i3;
        float f5;
        int size = arrayList.size();
        int i4 = 0;
        int i5 = 0;
        while (true) {
            f = 255.0f;
            if (i5 >= size) {
                break;
            }
            PointF pointF = (PointF) arrayList.get(i5);
            pointF.x *= 255.0f;
            pointF.y *= 255.0f;
            i5++;
        }
        int size2 = arrayList.size();
        int i6 = 1;
        double d3 = 1.0d;
        if (size2 > 0 && size2 != 1) {
            char c = 2;
            double[][] dArr2 = (double[][]) Array.newInstance(Double.TYPE, size2, 3);
            double[] dArr3 = new double[size2];
            double[] dArr4 = dArr2[0];
            dArr4[1] = 1.0d;
            double d4 = 0.0d;
            dArr4[0] = 0.0d;
            dArr4[2] = 0.0d;
            int i7 = 1;
            while (true) {
                i3 = size2 - 1;
                if (i7 >= i3) {
                    break;
                }
                PointF pointF2 = (PointF) arrayList.get(i7 - 1);
                PointF pointF3 = (PointF) arrayList.get(i7);
                int i8 = i7 + 1;
                double d5 = d3;
                PointF pointF4 = (PointF) arrayList.get(i8);
                double[] dArr5 = dArr2[i7];
                char c2 = c;
                float f6 = pointF3.x;
                double d6 = d4;
                int i9 = i4;
                int i10 = i6;
                double d7 = f6 - pointF2.x;
                dArr5[i9] = d7 / 6.0d;
                float f7 = pointF4.x;
                float f8 = f;
                dArr5[i10] = (f7 - f5) / 3.0d;
                double d8 = f7 - f6;
                dArr5[c2] = d8 / 6.0d;
                float f9 = pointF4.y;
                float f10 = pointF3.y;
                dArr3[i7] = ((f9 - f10) / d8) - ((f10 - pointF2.y) / d7);
                i7 = i8;
                c = c2;
                d3 = d5;
                d4 = d6;
                i4 = i9;
                i6 = i10;
                f = f8;
            }
            i = i4;
            i2 = i6;
            f2 = f;
            d = d3;
            char c3 = c;
            double d9 = d4;
            d2 = 6.0d;
            dArr3[i] = d9;
            dArr3[i3] = d9;
            double[] dArr6 = dArr2[i3];
            dArr6[i2] = d;
            dArr6[i] = d9;
            dArr6[c3] = d9;
            for (int i11 = i2; i11 < size2; i11++) {
                double[] dArr7 = dArr2[i11];
                double d10 = dArr7[i];
                int i12 = i11 - 1;
                double[] dArr8 = dArr2[i12];
                double d11 = d10 / dArr8[i2];
                dArr7[i2] = dArr7[i2] - (dArr8[c3] * d11);
                dArr7[i] = d9;
                dArr3[i11] = dArr3[i11] - (d11 * dArr3[i12]);
            }
            for (int i13 = size2 - 2; i13 >= 0; i13--) {
                double[] dArr9 = dArr2[i13];
                double d12 = dArr9[c3];
                int i14 = i13 + 1;
                double[] dArr10 = dArr2[i14];
                double d13 = d12 / dArr10[i2];
                dArr9[i2] = dArr9[i2] - (dArr10[i] * d13);
                dArr9[c3] = d9;
                dArr3[i13] = dArr3[i13] - (d13 * dArr3[i14]);
            }
            dArr = new double[size2];
            for (int i15 = i; i15 < size2; i15++) {
                dArr[i15] = dArr3[i15] / dArr2[i15][i2];
            }
        } else {
            i = 0;
            i2 = 1;
            f2 = 255.0f;
            d = 1.0d;
            d2 = 6.0d;
            dArr = null;
        }
        int length = dArr.length;
        if (length < i2) {
            arrayList2 = null;
            f3 = 0.0f;
        } else {
            arrayList2 = new ArrayList(length + 1);
            int i16 = i;
            while (i16 < length - 1) {
                PointF pointF5 = (PointF) arrayList.get(i16);
                int i17 = i16 + 1;
                PointF pointF6 = (PointF) arrayList.get(i17);
                int i18 = (int) pointF5.x;
                while (true) {
                    float f11 = pointF6.x;
                    if (i18 < ((int) f11)) {
                        float f12 = i18;
                        PointF pointF7 = pointF5;
                        double d14 = f11 - pointF5.x;
                        double d15 = (f12 - f4) / d14;
                        double d16 = d - d15;
                        int i19 = length;
                        double[] dArr11 = dArr;
                        float f13 = (float) (((((((d15 * d15) * d15) - d15) * dArr11[i17]) + ((((d16 * d16) * d16) - d16) * dArr11[i16])) * ((d14 * d14) / d2)) + (pointF6.y * d15) + (pointF7.y * d16));
                        if (f13 > f2) {
                            f13 = f2;
                        } else if (f13 < 0.0f) {
                            f13 = 0.0f;
                        }
                        arrayList2.add(new PointF(f12, f13));
                        i18++;
                        dArr = dArr11;
                        pointF5 = pointF7;
                        length = i19;
                    }
                }
                i16 = i17;
            }
            f3 = 0.0f;
            arrayList2.add((PointF) m00.g(1, arrayList));
        }
        int i20 = i;
        float f14 = ((PointF) arrayList2.get(i20)).x;
        if (f14 > f3) {
            for (int i21 = (int) f14; i21 >= 0; i21--) {
                arrayList2.add(i20, new PointF(i21, f3));
            }
        }
        float f15 = ((PointF) m00.g(1, arrayList2)).x;
        if (f15 < f2) {
            for (int i22 = ((int) f15) + 1; i22 <= 255; i22++) {
                arrayList2.add(new PointF(i22, f2));
            }
        }
        float[] fArr = new float[arrayList2.size()];
        int size3 = arrayList2.size();
        while (i20 < size3) {
            PointF pointF8 = (PointF) arrayList2.get(i20);
            float sqrt = (float) Math.sqrt(Math.pow(pointF8.x - pointF8.y, 2.0d));
            if (pointF8.x > pointF8.y) {
                sqrt = -sqrt;
            }
            fArr[i20] = sqrt;
            i20++;
        }
        return fArr;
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
    public final void B(byte[] bArr, int i, int i2, qjb qjbVar, ru2 ru2Var) {
        boolean z;
        s53 a;
        boolean z2;
        j28 j28Var = (j28) this.b;
        j28Var.L(i2 + i, bArr);
        j28Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (j28Var.a() > 0) {
            if (j28Var.a() >= 8) {
                z = true;
            } else {
                z = false;
            }
            u1f.e("Incomplete Mp4Webvtt Top Level box header found.", z);
            int m = j28Var.m() - 8;
            if (j28Var.m() == 1987343459) {
                CharSequence charSequence = null;
                r53 r53Var = null;
                while (m > 0) {
                    if (m >= 8) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    u1f.e("Incomplete vtt cue box header found.", z2);
                    int m2 = j28Var.m();
                    int m3 = j28Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = j28Var.a;
                    int i4 = j28Var.b;
                    String str = ghc.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    j28Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        e5d e5dVar = new e5d();
                        f5d.e(str2, e5dVar);
                        r53Var = e5dVar.a();
                    } else if (m3 == 1885436268) {
                        charSequence = f5d.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (r53Var != null) {
                    r53Var.a = charSequence;
                    r53Var.b = null;
                    a = r53Var.a();
                } else {
                    Pattern pattern = f5d.a;
                    e5d e5dVar2 = new e5d();
                    e5dVar2.c = charSequence;
                    a = e5dVar2.a().a();
                }
                arrayList.add(a);
            } else {
                j28Var.O(m);
            }
        }
        ru2Var.accept(new v53(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override
    public final void C() {
        dr1 dr1Var = (dr1) this.b;
        View view = dr1Var.a;
        if (view != null) {
            view.setPressed(false);
            dr1Var.a.setSelected(false);
        }
        View view2 = dr1Var.n;
        if (view2 != null && !dr1Var.d) {
            view2.callOnClick();
            dr1Var.d = true;
        }
    }

    @Override
    public final void C0(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        ak4 ak4Var = (ak4) this.b;
        Handler handler = ak4Var.B0;
        lv3 lv3Var = ak4Var.C0;
        handler.removeCallbacks(lv3Var);
        TextView textView = ak4Var.H0;
        if (textView != null) {
            textView.setText(charSequence);
        }
        handler.postDelayed(lv3Var, 2000L);
    }

    @Override
    public final long D() {
        zcb zcbVar = ((vfb) this.b).b2;
        if (zcbVar == null) {
            return 0L;
        }
        return zcbVar.Z * ((float) zcbVar.h0);
    }

    @Override
    public final o54 E() {
        return ((qg8) this.b).I0;
    }

    @Override
    public final void F(yc1 yc1Var) {
        ((vfb) this.b).a0(yc1Var);
    }

    @Override
    public final boolean F1(int i) {
        return true;
    }

    @Override
    public final boolean G() {
        ((ua8) this.b).I0();
        return true;
    }

    @Override
    public final fl6 G0() {
        return null;
    }

    @Override
    public final void H(long j) {
        y74 y74Var;
        ggb ggbVar = ((vfb) this.b).W1;
        if (ggbVar != null) {
            lkc lkcVar = ggbVar.e;
            if (lkcVar != null && ((y74Var = lkcVar.d) == null || !y74Var.c0())) {
                return;
            }
            ggbVar.m(j);
        }
    }

    @Override
    public final boolean I(String str, ra1 ra1Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void J(int i, int i2) {
        ((yb9) this.b).p(i, i2);
    }

    @Override
    public final void K(o54 o54Var) {
        ((vfb) this.b).B0(o54Var);
    }

    @Override
    public final int L() {
        return 2;
    }

    public final String N(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            wz5 wz5Var = (wz5) this.b;
            c06 c06Var = new c06(stringWriter, wz5Var.a, wz5Var.b, wz5Var.c, wz5Var.d);
            c06Var.h(obj);
            c06Var.j();
            c06Var.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    public final ClipDescription O() {
        return ((ht5) this.b).getDescription();
    }

    public final void S() {
        vk5[] vk5VarArr;
        vk5[] vk5VarArr2;
        wj5 wj5Var = (wj5) this.b;
        int i = wj5Var.I - 1;
        wj5Var.I = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (vk5 vk5Var : wj5Var.K) {
            vk5Var.g();
            i2 += vk5Var.Z.a;
        }
        t6c[] t6cVarArr = new t6c[i2];
        int i3 = 0;
        for (vk5 vk5Var2 : wj5Var.K) {
            vk5Var2.g();
            int i4 = vk5Var2.Z.a;
            int i5 = 0;
            while (i5 < i4) {
                vk5Var2.g();
                t6cVarArr[i3] = vk5Var2.Z.a(i5);
                i5++;
                i3++;
            }
        }
        wj5Var.J = new u6c(t6cVarArr);
        wj5Var.H.a(wj5Var);
    }

    @Override
    public final String V() {
        byte b = this.a;
        return null;
    }

    public final boolean W(android.view.MotionEvent r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.th4.W(android.view.MotionEvent):boolean");
    }

    @Override
    public final void X(int i, int i2) {
        ((yb9) this.b).q(i, i2);
    }

    @Override
    public final void a2(ArrayList arrayList) {
        v47 v47Var = (v47) this.b;
        String str = v47Var.a0;
        if (str != null) {
            v47Var.U(str, v47Var.d0, v47Var.e0, v47Var.c0, v47Var.b0);
        }
    }

    @Override
    public final void b() {
        yd8 yd8Var = (yd8) this.b;
        yd8Var.a.b0();
        yd8Var.b.b0();
    }

    public final ix6 c() {
        ix6 ix6Var = (ix6) this.b;
        if (ix6Var.a != null) {
            if (!Double.isNaN(ix6Var.d) && ix6Var.d < 0.0d) {
                te6.j("startTime cannot be negative or NaN.");
                return null;
            } else if (!Double.isNaN(ix6Var.e)) {
                if (!Double.isNaN(ix6Var.f) && ix6Var.f >= 0.0d) {
                    return ix6Var;
                }
                te6.j("preloadTime cannot be negative or Nan.");
                return null;
            } else {
                te6.j("playbackDuration cannot be NaN.");
                return null;
            }
        }
        te6.j("media cannot be null.");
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
        return ((cu4) this.b).apply(obj2);
    }

    @Override
    public final fl6 e1() {
        return null;
    }

    @Override
    public final void f(boolean z) {
        ggb ggbVar = ((vfb) this.b).W1;
        if (ggbVar != null) {
            ggbVar.x(-8713, z);
        }
    }

    @Override
    public final void g(float f) {
        wg8 wg8Var;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        if (photoViewer.G2 == null && ((wg8Var = photoViewer.g0) == null || !wg8Var.y)) {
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
    public final void g0(int i, int i2) {
        ((yb9) this.b).n(i, i2, null);
    }

    @Override
    public final CharSequence getContentDescription() {
        switch (this.a) {
            case 2:
                in4 in4Var = (in4) this.b;
                float f = in4Var.b;
                return String.valueOf(Math.round((in4Var.a.getProgress() * (in4Var.c - f)) + f));
            default:
                StringBuilder sb = new StringBuilder();
                t73 t73Var = (t73) this.b;
                sb.append((Object) t73Var.a.getText());
                sb.append(" ");
                sb.append((Object) t73Var.b.getText());
                return sb.toString();
        }
    }

    @Override
    public final void h() {
        ((qg8) this.b).t0(null, true);
    }

    @Override
    public final void h2() {
        int i;
        int i2;
        qd8 qd8Var = (qd8) this.b;
        a8 a8Var = qd8Var.R;
        if (qd8Var.Z) {
            i = 2131745066;
        } else {
            i = 2131745065;
        }
        a8Var.setText(ue6.M0(i, null));
        a8 a8Var2 = qd8Var.R;
        if (qd8Var.Z) {
            i2 = 2131232227;
        } else {
            i2 = 2131232216;
        }
        a8Var2.setIcon(i2);
    }

    @Override
    public final void i(float f) {
        ig8 ig8Var;
        ig8 ig8Var2;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        wg8 wg8Var = photoViewer.g0;
        if (wg8Var != null && wg8Var.y && (ig8Var2 = photoViewer.s3) != null) {
            int i = photoViewer.q3.h - tkc.S;
            ig8Var2.O = wg8Var;
            if (ig8Var2.a0 != 0) {
                ig8Var2.a0 = 0L;
                ig8Var2.g0 = null;
                ig8Var2.f0 = null;
                ig8Var2.e0 = null;
                ig8Var2.b(-1);
            }
            if (i != 0) {
                ig8Var2.r = i;
                int i2 = ((int) (i * f)) / 5;
                if (ig8Var2.n != i2) {
                    ig8Var2.n = i2;
                }
            }
            String h0 = gl.h0((int) ((wg8Var.getVideoDuration() * f) / 1000), false, false);
            ig8Var2.E = h0;
            ig8Var2.F = (int) Math.ceil(ig8Var2.G.measureText(h0));
            ig8Var2.invalidate();
            if (ig8Var2.f != null) {
                Utilities.e.a(ig8Var2.f);
            }
            double videoDuration = (f * wg8Var.getVideoDuration()) / 1000.0d;
            ig8Var2.P = videoDuration;
            String b = wg8Var.b((int) videoDuration);
            if (b != null) {
                ig8Var2.R.e0(b, null, null, null, 0L);
            }
        } else if (photoViewer.G2 != null && (ig8Var = photoViewer.s3) != null) {
            ig8Var.e(photoViewer.S4, f, photoViewer.q3.h - tkc.S);
        }
        ((PhotoViewer) this.b).l2(true);
        ((PhotoViewer) this.b).R2();
    }

    @Override
    public final FrameLayout j() {
        return ((vfb) this.b).C1;
    }

    @Override
    public final int j0() {
        byte b = this.a;
        return 0;
    }

    @Override
    public final void k(Object obj) {
        q9 q9Var = (q9) obj;
        is4 is4Var = (is4) this.b;
        es4 es4Var = (es4) is4Var.F.pollFirst();
        if (es4Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = es4Var.a;
        int i = es4Var.b;
        fr4 n = is4Var.c.n(str);
        if (n == null) {
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
            return;
        }
        n.x(i, q9Var.a, q9Var.b);
    }

    @Override
    public final vsb l() {
        return ((vfb) this.b).w1;
    }

    @Override
    public final yc1 m() {
        vfb vfbVar = (vfb) this.b;
        vfbVar.f2 = true;
        return vfbVar.e0();
    }

    @Override
    public final void n(boolean r9, float r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.th4.n(boolean, float):void");
    }

    @Override
    public final void o(int i) {
        ((v47) this.b).f();
    }

    @Override
    public final void onDismiss() {
        byte b = this.a;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        dr1 dr1Var = (dr1) this.b;
        View view = dr1Var.a;
        if (view != null) {
            view.setPressed(true);
            dr1Var.a.setSelected(true);
            dr1Var.a.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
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
        dr1 dr1Var = (dr1) this.b;
        ov1 ov1Var = dr1Var.x;
        if (dr1Var.a != null) {
            ov1Var.i9 = pd0.b(ov1Var, dr1Var.w, ov1Var.l6, ov1Var.c(), ov1Var.Da);
            m8 m8Var = ov1Var.i9;
            if (m8Var != null) {
                dr1Var.b = m8Var;
                m8Var.setOnDismissListener(new x6(dr1Var, (byte) 3));
                ov1Var.A0.G0();
                ov1Var.C0.R = false;
                ImageView imageView = dr1Var.w;
                ov1Var.Mb(imageView);
                if (imageView != ov1Var.y1) {
                    z = true;
                } else {
                    z = false;
                }
                ov1Var.x6(false, z, 0.3f);
                ov1Var.F7(false);
                zs1 zs1Var = ov1Var.O3;
                if (zs1Var != null) {
                    zs1Var.d(1, true);
                }
                UndoView undoView = ov1Var.N3;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                as1 as1Var = ov1Var.a0;
                if (as1Var != null && as1Var.getEditField() != null) {
                    ov1Var.a0.getEditField().setAllowDrawCursor(false);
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
        dr1 dr1Var = (dr1) this.b;
        if (!dr1Var.e && (view = dr1Var.a) != null) {
            view.callOnClick();
            dr1Var.e = true;
            return true;
        }
        return false;
    }

    @Override
    public final yc1 p() {
        d18 d18Var = ((vfb) this.b).H0;
        for (int i = 0; i < d18Var.getChildCount(); i++) {
            if (d18Var.getChildAt(i) instanceof yc1) {
                return (yc1) d18Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override
    public final long q() {
        ggb ggbVar = ((vfb) this.b).W1;
        if (ggbVar != null) {
            return ggbVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override
    public final void r(int i, int i2) {
        ((yb9) this.b).j(i, i2);
    }

    @Override
    public final hjb s(int i, int i2, byte[] bArr) {
        return jm9.c(this, bArr, i2);
    }

    @Override
    public final FrameLayout t() {
        return (vfb) this.b;
    }

    @Override
    public final void u(String str) {
        ((yd8) this.b).l0(str);
    }

    @Override
    public final void u0(ql7 ql7Var) {
        switch (this.a) {
            case 22:
                return;
            default:
                h58 h58Var = (h58) this.b;
                if (!TextUtils.isEmpty(ql7Var.b)) {
                    h58Var.Z[0].setText(ql7Var.b);
                }
                if (!TextUtils.isEmpty(ql7Var.d)) {
                    h58Var.Z[1].setText(ql7Var.d);
                }
                if (!TextUtils.isEmpty(ql7Var.c)) {
                    h58Var.Z[2].setText(ql7Var.c);
                }
                int i = ql7Var.n;
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            h58Var.x = "female";
                            h58Var.Z[4].setText(ue6.M0(2131747288, null));
                        }
                    } else {
                        h58Var.x = "male";
                        h58Var.Z[4].setText(ue6.M0(2131747227, null));
                    }
                }
                if (!TextUtils.isEmpty(ql7Var.m)) {
                    String str = ql7Var.m;
                    h58Var.s = str;
                    String str2 = (String) h58Var.Z0.get(str);
                    if (str2 != null) {
                        h58Var.Z[5].setText(str2);
                    }
                }
                if (!TextUtils.isEmpty(ql7Var.l)) {
                    String str3 = ql7Var.l;
                    h58Var.w = str3;
                    String str4 = (String) h58Var.Z0.get(str3);
                    if (str4 != null) {
                        h58Var.Z[6].setText(str4);
                    }
                }
                int i2 = ql7Var.k;
                if (i2 > 0 && ql7Var.j > 0 && ql7Var.i > 0) {
                    h58Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i2), Integer.valueOf(ql7Var.j), Integer.valueOf(ql7Var.i)));
                    return;
                }
                return;
        }
    }

    @Override
    public final void v(String str) {
        switch (this.a) {
            case 22:
                String c = y01.c(str);
                if (!TextUtils.isEmpty(c)) {
                    fg7.s1(((dp7) this.b).a).a2().a(c, null, new mm0((byte) 19));
                    return;
                } else {
                    gl.d3(new wj6((byte) 6));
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
    public final long y() {
        zcb zcbVar = ((vfb) this.b).b2;
        if (zcbVar == null) {
            return 0L;
        }
        return zcbVar.a0 * ((float) zcbVar.h0);
    }

    @Override
    public final void z(cda cdaVar) {
        vk5 vk5Var = (vk5) cdaVar;
        wj5 wj5Var = (wj5) this.b;
        wj5Var.H.z(wj5Var);
    }

    private final void Q() {
    }

    private final void R() {
    }

    private final void T() {
    }

    private final void U() {
    }

    @Override
    public final void reset() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void z0() {
    }

    private final void M(String str) {
    }

    private final void e(ql7 ql7Var) {
    }

    public th4(MediaInfo mediaInfo) {
        this.a = (byte) 19;
        ix6 ix6Var = new ix6(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.b = ix6Var;
        } else {
            te6.j("media cannot be null.");
            throw null;
        }
    }

    public th4(JSONObject jSONObject) {
        this.a = (byte) 19;
        this.b = new ix6(jSONObject);
    }

    public th4(byte b) {
        this.a = b;
        switch (b) {
            case 21:
                this.b = new j28();
                return;
            default:
                return;
        }
    }

    public th4(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = (byte) 10;
        if (Build.VERSION.SDK_INT >= 25) {
            this.b = new gt5(uri, clipDescription, uri2);
        } else {
            this.b = new un3(uri, clipDescription, uri2, (byte) 12);
        }
    }

    public th4(Context context, Uri uri) {
        this.a = (byte) 3;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public th4(Context context, hx4 hx4Var) {
        this.a = (byte) 5;
        this.b = new gx4(context, hx4Var);
    }

    public th4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
