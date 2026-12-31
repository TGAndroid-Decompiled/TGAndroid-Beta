package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import android.view.TextureView;
import android.view.View;
import androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.k;
import org.telegram.ui.l;
public final class dig implements mb1, gb6, dw2, jj8, ia6, lna, t81, khb, ac2, jj1, ab5, ka4, b99, mp2, p23, j43, s50 {
    public static dig b;
    public static final jx4 c = new jx4((byte) 1);
    public static final yri d = new yri((byte) 1);
    public final Object a;

    public dig(byte b2) {
        iti itiVar;
        n77 n77Var;
        switch (b2) {
            case 2:
                try {
                    itiVar = (iti) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    itiVar = d;
                }
                fti ftiVar = new fti(yri.b, itiVar);
                Charset charset = jsi.a;
                this.a = ftiVar;
                return;
            case 28:
                this.a = new Object();
                return;
            default:
                q19 q19Var = q19.c;
                try {
                    n77Var = (n77) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused2) {
                    n77Var = c;
                }
                n77[] n77VarArr = {jx4.b, n77Var};
                ?? obj = new Object();
                obj.a = n77VarArr;
                Charset charset2 = gv5.a;
                this.a = obj;
                return;
        }
    }

    public static synchronized dig r2(Context context) {
        dig t2;
        synchronized (dig.class) {
            t2 = t2(context.getApplicationContext());
        }
        return t2;
    }

    public static synchronized dig t2(Context context) {
        dig digVar;
        synchronized (dig.class) {
            digVar = b;
            if (digVar == null) {
                digVar = new dig(context);
                b = digVar;
            }
        }
        return digVar;
    }

    @Override
    public final void A0(ojh ojhVar) {
        e17 e17Var = ((FfmpegAudioRenderer) this.a).N;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new j50(e17Var, ojhVar, (byte) 1));
        }
    }

    @Override
    public final boolean B0(long j) {
        return false;
    }

    @Override
    public final void B1() {
        h81 h81Var = (h81) this.a;
        l81 l81Var = h81Var.h0;
        if (l81Var != null && l81Var.j.size() > 0) {
            h81Var.h0.d();
            s71 s71Var = h81Var.Q;
            if (s71Var != null) {
                s71Var.f(false);
                h81Var.Q.e();
            }
        }
    }

    @Override
    public final void C(String str) {
        x8 x8Var = (x8) this.a;
        x8Var.finishFragment(false);
        sv3 sv3Var = x8Var.y;
        LaunchActivity launchActivity = (LaunchActivity) sv3Var.b;
        String str2 = LaunchActivity.I1;
        bf bfVar = new bf(3, null, launchActivity);
        bfVar.m0 = false;
        bfVar.show();
        byte[] decode = Base64.decode(str.substring(17), 8);
        ?? tLMethod = new TLMethod();
        tLMethod.token = decode;
        ConnectionsManager.getInstance(launchActivity.S).sendRequest(tLMethod, new sy3(bfVar, (x8) sv3Var.c, (byte) 14));
    }

    @Override
    public final boolean C0() {
        return false;
    }

    @Override
    public final void C1(int i, int i2) {
        ((vb9) this.a).n(i, i2, null);
    }

    @Override
    public final void D0() {
        boolean z;
        ro2 ro2Var = (ro2) this.a;
        zn0 zn0Var = ro2Var.a;
        np2 np2Var = ro2Var.w;
        if (np2Var.n && np2Var.l == 0) {
            z = true;
        } else {
            z = false;
        }
        zn0Var.a(z, true);
        ro2Var.d.j3.O(true);
    }

    @Override
    public final void E() {
        ((FfmpegAudioRenderer) this.a).k0 = true;
    }

    @Override
    public final long F(int i) {
        boolean z;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        a7i.f(z);
        return 0L;
    }

    @Override
    public final boolean F1(pn pnVar) {
        return false;
    }

    @Override
    public final void G0(float f, int i) {
        f92 f92Var = (f92) this.a;
        f92Var.c.setLayerType(0, null);
        if (f == 0.0f && !f92Var.S) {
            f92Var.c.setVisibility(4);
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                f92Var.I.setFocusableInTouchMode(false);
            }
        }
        ws7.e().k(ws7.m1, 512);
    }

    @Override
    public final void G1(db5 db5Var) {
        int i;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a;
        o12 o12Var = chatAttachAlertPhotoLayout.f1;
        c62 c62Var = chatAttachAlertPhotoLayout.V;
        c62Var.b();
        boolean z = c62Var.e;
        boolean z2 = false;
        if (z && chatAttachAlertPhotoLayout.j1) {
            i = pm.M(56.0f);
        } else {
            i = 0;
        }
        boolean z3 = chatAttachAlertPhotoLayout.E1;
        int max = Math.max(0, c62Var.s - c62Var.r);
        if (z && !chatAttachAlertPhotoLayout.j1) {
            z2 = true;
        }
        int paddingBottom = chatAttachAlertPhotoLayout.T.getPaddingBottom();
        db5Var.j = z2;
        db5Var.k = z3;
        db5Var.l = max;
        db5Var.m = i;
        db5Var.n = paddingBottom;
        int i2 = db5Var.a;
        while (i2 <= db5Var.b) {
            o12Var.b(chatAttachAlertPhotoLayout.g1, pm.M(2.0f), i2, chatAttachAlertPhotoLayout.s0(i2));
            int i3 = o12Var.c;
            int i4 = o12Var.b;
            int i5 = o12Var.d;
            int i6 = o12Var.a;
            int i7 = i2;
            db5Var.p(i7, i3, i3, i4, i5, vp1.i(i6, 1, i4, i3 * i6), chatAttachAlertPhotoLayout.x0(i2, i3, chatAttachAlertPhotoLayout.h1));
            i2 = i7 + 1;
        }
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final void H0() {
        ((FfmpegAudioRenderer) this.a).u();
    }

    @Override
    public final boolean H1(hc2 hc2Var, s8d s8dVar) {
        return false;
    }

    @Override
    public final float I0() {
        return c50.d(9.66f, xh0.h(gu0.e0((gu0) this.a).b), 0);
    }

    @Override
    public final void J0(int i, int i2) {
        ((vb9) this.a).q(i, i2);
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final void K0(boolean z) {
        ((ywf) this.a).setLanguagePillHidden(z);
    }

    @Override
    public final void L(long j) {
        ((ro2) this.a).presentFragment(wu1.ra(j));
    }

    @Override
    public final mj8 L1() {
        return null;
    }

    @Override
    public final int M() {
        return 0;
    }

    @Override
    public final boolean N1(long j) {
        return false;
    }

    @Override
    public final int O(hc2 hc2Var) {
        return 0;
    }

    @Override
    public final String O0() {
        return null;
    }

    @Override
    public final boolean O1() {
        return false;
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        ((f92) this.a).q0(f);
    }

    @Override
    public final boolean Q0(hc2 hc2Var, p1d p1dVar) {
        return false;
    }

    @Override
    public final fv1 R() {
        return null;
    }

    @Override
    public final boolean R1(z77 z77Var) {
        return true;
    }

    @Override
    public final String S0(hc2 hc2Var) {
        return null;
    }

    @Override
    public final void T() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ((ChatAttachAlertPhotoLayout) this.a).T0();
    }

    @Override
    public final boolean U(hc2 hc2Var, toc tocVar) {
        return false;
    }

    @Override
    public final boolean U1(hc2 hc2Var) {
        return false;
    }

    @Override
    public final TextureView V() {
        return null;
    }

    @Override
    public final void V0(Exception exc) {
        log.e("DecoderAudioRenderer", "Audio sink error", exc);
        e17 e17Var = ((FfmpegAudioRenderer) this.a).N;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new g50(e17Var, exc, (byte) 1));
        }
    }

    @Override
    public final float W1() {
        int topScrollOffset;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a;
        topScrollOffset = chatAttachAlertPhotoLayout.getTopScrollOffset();
        return topScrollOffset + chatAttachAlertPhotoLayout.d1.c.m;
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final CharacterStyle Y(hc2 hc2Var) {
        return null;
    }

    @Override
    public final List Z(long j) {
        if (j >= 0) {
            return (List) this.a;
        }
        return Collections.EMPTY_LIST;
    }

    @Override
    public final boolean a0(String str, fb1 fb1Var) {
        return false;
    }

    @Override
    public final int b(View view) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        return ((ChatAttachAlertPhotoLayout) this.a).b1(view);
    }

    @Override
    public final boolean b0() {
        return false;
    }

    @Override
    public final int b1() {
        return gu0.f0((gu0) this.a).d;
    }

    @Override
    public final View b2() {
        return (ywf) this.a;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final void c1() {
        int i;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a;
        n52 n52Var = chatAttachAlertPhotoLayout.T;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        s12 s12Var = chatAttachAlertPhotoLayout.d;
        if (!s12Var.m() && !s12Var.o()) {
            i = 3;
        } else {
            i = 4;
        }
        chatAttachAlertPhotoLayout.c1 = i;
        ya9 fastScroll = n52Var.getFastScroll();
        if (fastScroll.getAlpha() > 0.0f) {
            chatAttachAlertPhotoLayout.f0(0.0f);
            chatAttachAlertPhotoLayout.J1.addListener(new w5(this, fastScroll, (byte) 16));
        } else {
            fastScroll.setIsVisible(false);
        }
        chatAttachAlertPhotoLayout.g0();
        int childCount = n52Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = n52Var.getChildAt(i2);
            if (childAt instanceof id8) {
                childAt.setClipToOutline(false);
            }
        }
        n52Var.invalidate();
        chatAttachAlertPhotoLayout.o();
    }

    @Override
    public final void clear() {
        ((h81) this.a).p0();
    }

    @Override
    public final void close() {
        ((ro2) this.a).finishFragment();
    }

    @Override
    public final void d(int i) {
        e17 e17Var = ((FfmpegAudioRenderer) this.a).N;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new ze(e17Var, i, (byte) 5));
        }
    }

    @Override
    public final boolean d2(int i) {
        return false;
    }

    @Override
    public final int e(long j) {
        if (j < 0) {
            return 0;
        }
        return -1;
    }

    @Override
    public final int e2() {
        return ((ChatAttachAlertPhotoLayout) this.a).a1;
    }

    @Override
    public final void f(Object obj) {
        e13 e13Var = (e13) obj;
        e13Var.getClass();
        xb1 xb1Var = (xb1) this.a;
        if (xb1Var.r() instanceof es7) {
            xb1Var.resumeWith(new oi9(e13Var));
        }
    }

    @Override
    public final void f1() {
        ((ChatAttachAlertPhotoLayout) this.a).T.P0(true);
    }

    @Override
    public final void f2(long j, int i, long j2) {
        e17 e17Var = ((FfmpegAudioRenderer) this.a).N;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new i50(e17Var, i, j, j2, (byte) 0));
        }
    }

    @Override
    public final boolean g() {
        int topScrollOffset;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a;
        rc9 N = chatAttachAlertPhotoLayout.T.N(0);
        if (N != null) {
            int top = N.a.getTop();
            topScrollOffset = chatAttachAlertPhotoLayout.getTopScrollOffset();
            if (top > topScrollOffset) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void g0(int i, int i2) {
        ((vb9) this.a).p(i, i2);
    }

    @Override
    public final boolean g1(hc2 hc2Var, p1d p1dVar, boolean z) {
        return false;
    }

    @Override
    public final boolean g2(hc2 hc2Var, z77 z77Var) {
        return false;
    }

    @Override
    public final void h(boolean z) {
        e17 e17Var = ((FfmpegAudioRenderer) this.a).N;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new yhf(e17Var, z, (byte) 3));
        }
    }

    @Override
    public final boolean h1() {
        return false;
    }

    @Override
    public final void h2(int i, boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a;
        s12 s12Var = chatAttachAlertPhotoLayout.d;
        c62 c62Var = chatAttachAlertPhotoLayout.V;
        n52 n52Var = chatAttachAlertPhotoLayout.T;
        if (z) {
            int i2 = i - chatAttachAlertPhotoLayout.c1;
            SharedPreferences.Editor edit = gg7.g1().edit();
            if (i2 == 0) {
                edit.remove("attachGridColumnsChange");
            } else {
                edit.putInt("attachGridColumnsChange", i2);
            }
            edit.apply();
        }
        int childCount = n52Var.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = n52Var.getChildAt(i3);
            if ((childAt instanceof id8) && (childAt.getTag() instanceof Integer)) {
                c62Var.L((id8) childAt, ((Integer) childAt.getTag()).intValue());
            }
        }
        if (c62Var.b() > 30 && s12Var.V0) {
            chatAttachAlertPhotoLayout.f0(1.0f);
        }
        chatAttachAlertPhotoLayout.W0();
        chatAttachAlertPhotoLayout.l0();
        s12Var.q1(chatAttachAlertPhotoLayout, 0);
        chatAttachAlertPhotoLayout.h0();
        n52Var.invalidate();
        chatAttachAlertPhotoLayout.o();
        chatAttachAlertPhotoLayout.T0();
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final boolean i1(z77 z77Var) {
        return vp1.a(z77Var);
    }

    @Override
    public final void j(long j) {
        FfmpegAudioRenderer ffmpegAudioRenderer = (FfmpegAudioRenderer) this.a;
        ffmpegAudioRenderer.l0 = true;
        e17 e17Var = ffmpegAudioRenderer.N;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new uu(e17Var, j, (byte) 2));
        }
    }

    @Override
    public final boolean j0(hc2 hc2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean j1(hc2 hc2Var, int i) {
        return false;
    }

    @Override
    public final bte j2() {
        return null;
    }

    @Override
    public final void k1() {
        ((fe0) this.a).a.invalidate();
    }

    @Override
    public final void l(a81 a81Var, k81 k81Var, boolean z) {
        HashSet hashSet;
        int i;
        h81 h81Var = (h81) this.a;
        if (a81Var != null) {
            if (h81Var.h0.j.size() <= 0 && !z) {
                if (h81Var.K > 0 && h81Var.getParentActivity() != null) {
                    a81Var.getClass();
                    l81 l81Var = new l81(true);
                    SparseArray sparseArray = a81Var.d;
                    Object obj = sparseArray.get(0);
                    ArrayList arrayList = l81Var.d;
                    if (obj != null) {
                        arrayList.addAll(((b81) sparseArray.get(0)).b);
                    }
                    if (sparseArray.get(1) != null) {
                        arrayList.addAll(((b81) sparseArray.get(1)).b);
                    }
                    Object obj2 = sparseArray.get(2);
                    ArrayList arrayList2 = l81Var.e;
                    if (obj2 != null) {
                        arrayList2.addAll(((b81) sparseArray.get(2)).b);
                    }
                    Object obj3 = sparseArray.get(3);
                    ArrayList arrayList3 = l81Var.f;
                    if (obj3 != null) {
                        arrayList3.addAll(((b81) sparseArray.get(3)).b);
                    }
                    Object obj4 = sparseArray.get(4);
                    ArrayList arrayList4 = l81Var.g;
                    if (obj4 != null) {
                        arrayList4.addAll(((b81) sparseArray.get(4)).b);
                    }
                    int i2 = 0;
                    while (true) {
                        int size = arrayList.size();
                        hashSet = l81Var.j;
                        if (i2 >= size) {
                            break;
                        }
                        hashSet.add((k81) arrayList.get(i2));
                        if (((k81) arrayList.get(i2)).d == 0) {
                            l81Var.r += ((k81) arrayList.get(i2)).c;
                            i = i2;
                        } else {
                            i = i2;
                            l81Var.s += ((k81) arrayList.get(i)).c;
                        }
                        i2 = i + 1;
                    }
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        hashSet.add((k81) arrayList2.get(i3));
                        l81Var.t += ((k81) arrayList2.get(i3)).c;
                    }
                    for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                        hashSet.add((k81) arrayList3.get(i4));
                        l81Var.u += ((k81) arrayList3.get(i4)).c;
                    }
                    for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                        hashSet.add((k81) arrayList4.get(i5));
                        l81Var.v += ((k81) arrayList4.get(i5)).c;
                    }
                    l81Var.m = true;
                    l81Var.n = true;
                    l81Var.o = true;
                    l81Var.p = true;
                    l81Var.q = true;
                    Collections.sort(arrayList, new wa((byte) 14));
                    Collections.sort(arrayList2, new wa((byte) 14));
                    Collections.sort(arrayList3, new wa((byte) 14));
                    Collections.sort(arrayList4, new wa((byte) 14));
                    Collections.sort(l81Var.h, new wa((byte) 14));
                    xg3 xg3Var = new xg3(h81Var, a81Var, l81Var, new e17(h81Var, a81Var, false, (byte) 11));
                    h81Var.d0 = xg3Var;
                    h81Var.showDialog(xg3Var);
                    return;
                }
                return;
            }
            l81 l81Var2 = h81Var.h0;
            HashSet hashSet2 = l81Var2.j;
            HashSet hashSet3 = l81Var2.l;
            long j = a81Var.a;
            SparseArray sparseArray2 = a81Var.d;
            if (!hashSet3.contains(Long.valueOf(j))) {
                for (int i6 = 0; i6 < sparseArray2.size(); i6++) {
                    ArrayList arrayList5 = ((b81) sparseArray2.valueAt(i6)).b;
                    int size2 = arrayList5.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj5 = arrayList5.get(i7);
                        i7++;
                        k81 k81Var2 = (k81) obj5;
                        if (hashSet2.add(k81Var2)) {
                            l81Var2.k += k81Var2.c;
                        }
                    }
                }
            } else {
                for (int i8 = 0; i8 < sparseArray2.size(); i8++) {
                    ArrayList arrayList6 = ((b81) sparseArray2.valueAt(i8)).b;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj6 = arrayList6.get(i9);
                        i9++;
                        k81 k81Var3 = (k81) obj6;
                        if (hashSet2.remove(k81Var3)) {
                            l81Var2.k -= k81Var3.c;
                        }
                    }
                }
            }
            l81Var2.c();
            h81Var.Q.e();
            h81Var.E0();
        } else if (k81Var != null) {
            h81Var.h0.i(k81Var);
            h81Var.Q.e();
            h81Var.E0();
        }
    }

    @Override
    public final void l0() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        chatAttachAlertPhotoLayout.W0();
        chatAttachAlertPhotoLayout.o();
    }

    @Override
    public final void l1() {
        ((FfmpegAudioRenderer) this.a).e0 = true;
    }

    public final float l2(ek4 ek4Var, ek4 ek4Var2) {
        int i = (int) ek4Var.b;
        int i2 = (int) ek4Var2.b;
        float q2 = q2((int) ek4Var.a, i, (int) ek4Var2.a, i2);
        float q22 = q2((int) ek4Var2.a, i2, (int) ek4Var.a, i);
        if (Float.isNaN(q2)) {
            return q22 / 7.0f;
        }
        if (Float.isNaN(q22)) {
            return q2 / 7.0f;
        }
        return (q2 + q22) / 14.0f;
    }

    @Override
    public final void m() {
        a.t();
        boolean z = n21.a;
        a.q();
        j4h.u(((tg1) this.a).n.getParentActivity(), n21.g);
    }

    public final defpackage.uk m2(float r27, float r28, int r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dig.m2(float, float, int, int):uk");
    }

    @Override
    public final Object n(int i) {
        if (i >= 0) {
            ArrayList arrayList = ChatAttachAlertPhotoLayout.U1;
            int size = arrayList.size();
            if (i < size) {
                return arrayList.get(i);
            }
            int i2 = i - size;
            wv4 wv4Var = ((ChatAttachAlertPhotoLayout) this.a).o1;
            if (wv4Var != null) {
                zv4[] zv4VarArr = wv4Var.e;
                if (i2 < zv4VarArr.length) {
                    return zv4VarArr[i2];
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void n0(float f, float f2, int i, int i2) {
        int i3;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a;
        c62 c62Var = chatAttachAlertPhotoLayout.V;
        c62Var.b();
        int i4 = chatAttachAlertPhotoLayout.a1;
        boolean z = c62Var.f;
        chatAttachAlertPhotoLayout.a1 = i;
        c62Var.b();
        boolean z2 = c62Var.f;
        o12 o12Var = chatAttachAlertPhotoLayout.b1;
        o12Var.b(chatAttachAlertPhotoLayout.g1, pm.M(2.0f), i, chatAttachAlertPhotoLayout.s0(i));
        chatAttachAlertPhotoLayout.Z0 = o12Var.c;
        o22 o22Var = chatAttachAlertPhotoLayout.U;
        o22Var.x1(i);
        int i5 = o12Var.d;
        int i6 = o12Var.e;
        n52 n52Var = chatAttachAlertPhotoLayout.T;
        if (n52Var.getPaddingLeft() != i5 || n52Var.getPaddingRight() != i6) {
            n52Var.setPadding(i5, n52Var.getPaddingTop(), i6, n52Var.getPaddingBottom());
        }
        if (i4 != i) {
            if (z) {
                if (z2) {
                    c62Var.j(i4, i);
                } else {
                    c62Var.s(i4);
                }
            } else if (z2) {
                c62Var.i(i);
            }
        }
        int x0 = chatAttachAlertPhotoLayout.x0(i, chatAttachAlertPhotoLayout.Z0, chatAttachAlertPhotoLayout.h1);
        if (x0 != chatAttachAlertPhotoLayout.b0) {
            chatAttachAlertPhotoLayout.b0 = x0;
            c62Var.g(c62Var.b() - 1);
        }
        boolean z3 = c62Var.e;
        if (i2 >= 0) {
            i3 = (z3 ? 1 : 0) + (chatAttachAlertPhotoLayout.E1 ? 1 : 0) + i2;
        } else if (i2 <= -3) {
            i3 = (z3 ? 1 : 0) + ((-3) - i2);
        } else {
            f2 = f - chatAttachAlertPhotoLayout.d1.c.m;
            i3 = 0;
        }
        if (i3 > 0 && z2 && i3 >= i) {
            i3++;
        }
        o22Var.g1(i3, Math.round(f2) - n52Var.getPaddingTop());
    }

    public final void n2(long j) {
        boolean z;
        dc3 dc3Var = (dc3) this.a;
        c94 c94Var = dc3Var.o;
        if (j < 0 && j != -9223372036854775807L) {
            z = false;
        } else {
            z = true;
        }
        a7i.f(z);
        c94Var.b = j;
        v9f v9fVar = dc3Var.q;
        v9fVar.getClass();
        v9fVar.e();
        v9fVar.i.d(null, 4, 0, 0).b();
    }

    @Override
    public final void o0(View view, p99 p99Var, boolean z, boolean z2) {
        ie2 ie2Var = (ie2) this.a;
        ie2Var.a.Hb(null, ie2Var.e, ie2Var.b, view, 0.0f, 0.0f, p99Var, false, z, z2, false);
        pm.h3(new p92(this, (byte) 4));
    }

    public final void o2(n39 n39Var, Thread thread, Throwable th) {
        fz2 fz2Var = (fz2) this.a;
        synchronized (fz2Var) {
            String str = "Handling uncaught exception \"" + th + "\" from thread " + thread.getName();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
            brh.a();
            try {
                try {
                    dkf.a(((p03) fz2Var.e.b).b(new dz2(fz2Var, System.currentTimeMillis(), th, thread, n39Var)));
                } catch (TimeoutException unused) {
                    Log.e("FirebaseCrashlytics", "Cannot send reports. Timed out while fetching settings.", null);
                }
            } catch (Exception e) {
                Log.e("FirebaseCrashlytics", "Error handling uncaught exception", e);
            }
        }
    }

    @Override
    public final void onResult(Object obj) {
        m13 m13Var = (m13) obj;
        m13Var.getClass();
        xb1 xb1Var = (xb1) this.a;
        if (xb1Var.r() instanceof es7) {
            xb1Var.resumeWith(m13Var);
        }
    }

    @Override
    public final void p(z77 z77Var) {
        k kVar = ((l) this.a).y0[0];
        if (kVar != null) {
            kVar.b.P0(true);
        }
    }

    @Override
    public final boolean p0() {
        return true;
    }

    public final float p2(int i, int i2, int i3, int i4) {
        boolean z;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z2;
        dig digVar;
        int i13;
        boolean z3 = true;
        if (Math.abs(i4 - i2) > Math.abs(i3 - i)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i6 = i;
            i5 = i2;
            i8 = i3;
            i7 = i4;
        } else {
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
        }
        int abs = Math.abs(i7 - i5);
        int abs2 = Math.abs(i8 - i6);
        int i14 = 2;
        int i15 = (-abs) / 2;
        int i16 = -1;
        if (i5 < i7) {
            i9 = 1;
        } else {
            i9 = -1;
        }
        if (i6 < i8) {
            i16 = 1;
        }
        int i17 = i7 + i9;
        int i18 = i5;
        int i19 = i6;
        int i20 = 0;
        while (true) {
            if (i18 != i17) {
                if (z) {
                    i12 = i18;
                    i11 = i19;
                } else {
                    i11 = i18;
                    i12 = i19;
                }
                boolean z4 = z;
                if (i20 == z3) {
                    z2 = z3;
                    i13 = abs;
                    digVar = this;
                } else {
                    z2 = false;
                    digVar = this;
                    i13 = abs;
                }
                if (z2 == ((il0) digVar.a).b(i11, i12)) {
                    if (i20 == 2) {
                        return n3i.b(i18, i19, i5, i6);
                    }
                    i20++;
                }
                i15 += abs2;
                if (i15 > 0) {
                    if (i19 == i8) {
                        i10 = 2;
                        break;
                    }
                    i19 += i16;
                    i15 -= i13;
                }
                i18 += i9;
                abs = i13;
                z = z4;
                z3 = true;
                i14 = 2;
            } else {
                i10 = i14;
                break;
            }
        }
        if (i20 == i10) {
            return n3i.b(i17, i8, i5, i6);
        }
        return Float.NaN;
    }

    @Override
    public final boolean q0(hc2 hc2Var, wjc wjcVar) {
        return false;
    }

    public final float q2(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        il0 il0Var = (il0) this.a;
        float p2 = p2(i, i2, i3, i4);
        int i5 = i - (i3 - i);
        int i6 = 0;
        if (i5 < 0) {
            f = i / (i - i5);
            i5 = 0;
        } else {
            int i7 = il0Var.a;
            if (i5 >= i7) {
                int i8 = i7 - 1;
                f = ((i7 - 1) - i) / (i5 - i);
                i5 = i8;
            } else {
                f = 1.0f;
            }
        }
        float f3 = i2;
        int i9 = (int) (f3 - ((i4 - i2) * f));
        if (i9 < 0) {
            f2 = f3 / (i2 - i9);
        } else {
            int i10 = il0Var.b;
            if (i9 >= i10) {
                f2 = ((i10 - 1) - i2) / (i9 - i2);
                i6 = i10 - 1;
            } else {
                i6 = i9;
                f2 = 1.0f;
            }
        }
        return (p2(i, i2, (int) (((i5 - i) * f2) + i), i6) + p2) - 1.0f;
    }

    @Override
    public final boolean r() {
        return false;
    }

    @Override
    public final void s1(hc2 hc2Var, tcd tcdVar, String str, boolean z) {
        j4h.u(hc2Var.getContext(), str);
    }

    public final synchronized void s2() {
        q7b q7bVar = (q7b) this.a;
        ReentrantLock reentrantLock = q7bVar.a;
        reentrantLock.lock();
        q7bVar.b.edit().clear().apply();
        reentrantLock.unlock();
    }

    @Override
    public final boolean t0(float f) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a;
        n52 n52Var = chatAttachAlertPhotoLayout.T;
        if (chatAttachAlertPhotoLayout.K0 && !chatAttachAlertPhotoLayout.k1 && chatAttachAlertPhotoLayout.o1 != null && chatAttachAlertPhotoLayout.g1 > 0 && !chatAttachAlertPhotoLayout.q0 && !chatAttachAlertPhotoLayout.s0 && !chatAttachAlertPhotoLayout.f0) {
            s12 s12Var = chatAttachAlertPhotoLayout.d;
            if (!s12Var.Q && s12Var.K1 == chatAttachAlertPhotoLayout && s12Var.L1 == null && n52Var.getTranslationY() == 0.0f && !n52Var.getFastScroll().n && !n52Var.getFastScroll().p0 && !PhotoViewer.q0().W0()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean t1(hc2 hc2Var, iqb iqbVar) {
        return false;
    }

    @Override
    public final String u(long j) {
        return null;
    }

    @Override
    public final boolean v(float f) {
        return false;
    }

    @Override
    public final void v1(RectF rectF) {
        rectF.set(((ywf) this.a).W);
    }

    @Override
    public final boolean w0(hc2 hc2Var) {
        return false;
    }

    @Override
    public final void x(boolean z) {
        zn0 zn0Var = ((gu0) this.a).s;
        if (zn0Var != null) {
            zn0Var.a(z, true);
        }
    }

    @Override
    public final int x0() {
        return 0;
    }

    @Override
    public final int x1(Object obj) {
        if (obj instanceof zv4) {
            wv4 wv4Var = ((ChatAttachAlertPhotoLayout) this.a).o1;
            if (wv4Var != null) {
                zv4 zv4Var = (zv4) obj;
                zv4[] zv4VarArr = wv4Var.e;
                for (int i = 0; i < zv4VarArr.length; i++) {
                    zv4 zv4Var2 = zv4VarArr[i];
                    if (zv4Var2 == zv4Var || zv4Var2.d(zv4Var)) {
                        return ChatAttachAlertPhotoLayout.U1.size() + i;
                    }
                }
                return Integer.MIN_VALUE;
            }
            return Integer.MIN_VALUE;
        }
        int indexOf = ChatAttachAlertPhotoLayout.U1.indexOf(obj);
        if (indexOf >= 0) {
            return indexOf;
        }
        return Integer.MIN_VALUE;
    }

    @Override
    public final int y0() {
        return 1;
    }

    @Override
    public final boolean y1() {
        return false;
    }

    @Override
    public final void z(int i, int i2) {
        ((vb9) this.a).j(i, i2);
    }

    @Override
    public final void z0() {
        ((z33) this.a).e.invalidate();
    }

    @Override
    public final void z1(ojh ojhVar) {
        e17 e17Var = ((FfmpegAudioRenderer) this.a).N;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new j50(e17Var, ojhVar, (byte) 0));
        }
    }

    @Override
    public final void E1() {
    }

    @Override
    public final void I() {
    }

    @Override
    public final void V1() {
    }

    @Override
    public final void W0() {
    }

    @Override
    public final void Y1() {
    }

    @Override
    public final void Z1() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void dismiss() {
    }

    @Override
    public final void i2() {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void p1() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void s0() {
    }

    @Override
    public final void y() {
    }

    @Override
    public final void A(hc2 hc2Var) {
    }

    @Override
    public final void D(hc2 hc2Var) {
    }

    @Override
    public final void D1(sl7 sl7Var) {
    }

    @Override
    public final void F0(hc2 hc2Var) {
    }

    @Override
    public final void J1(hc2 hc2Var) {
    }

    @Override
    public final void K1(hc2 hc2Var) {
    }

    @Override
    public final void N(hc2 hc2Var) {
    }

    @Override
    public final void N0(hc2 hc2Var) {
    }

    @Override
    public final void P(hc2 hc2Var) {
    }

    @Override
    public final void P1(hc2 hc2Var) {
    }

    @Override
    public final void S(z77 z77Var) {
    }

    @Override
    public final void S1(boolean z) {
    }

    @Override
    public final void T0(boolean z) {
    }

    @Override
    public final void U0(hc2 hc2Var) {
    }

    @Override
    public final void W(int i) {
    }

    @Override
    public final void X0(hc2 hc2Var) {
    }

    @Override
    public final void Y0(hc2 hc2Var) {
    }

    @Override
    public final void Z0(hc2 hc2Var) {
    }

    @Override
    public final void a2(hc2 hc2Var) {
    }

    @Override
    public final void d0(z77 z77Var) {
    }

    @Override
    public final void e0(String str) {
    }

    @Override
    public final void e1(hc2 hc2Var) {
    }

    @Override
    public final void h0(z77 z77Var) {
    }

    @Override
    public final void i0(hc2 hc2Var) {
    }

    @Override
    public final void k(boolean z) {
    }

    @Override
    public final void k2(hc2 hc2Var) {
    }

    @Override
    public final void n1(w77 w77Var) {
    }

    @Override
    public final void q(hc2 hc2Var) {
    }

    @Override
    public final void w1(hc2 hc2Var) {
    }

    @Override
    public final void A1(hc2 hc2Var, wr0 wr0Var) {
    }

    @Override
    public final void E0(hc2 hc2Var, boolean z) {
    }

    @Override
    public final void L0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void M1(String str, String str2) {
    }

    @Override
    public final void T1(hc2 hc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void f0(hc2 hc2Var, int i) {
    }

    @Override
    public final void k0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void m1(hc2 hc2Var, boolean z) {
    }

    @Override
    public final void q1(hc2 hc2Var, int i) {
    }

    @Override
    public final void t(hc2 hc2Var, gfc gfcVar) {
    }

    @Override
    public final void u0(hc2 hc2Var, xw7 xw7Var) {
    }

    @Override
    public final void v0(hc2 hc2Var, long j) {
    }

    @Override
    public final void B(hc2 hc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void I1(hc2 hc2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void J(hc2 hc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void P0(hc2 hc2Var, float f, float f2) {
    }

    @Override
    public final void X1(hc2 hc2Var, float f, float f2) {
    }

    @Override
    public final void c2(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void d1(hc2 hc2Var, float f, float f2) {
    }

    @Override
    public final void m0(hc2 hc2Var, int i, int i2) {
    }

    @Override
    public final void r1(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void w(hc2 hc2Var, float f, float f2) {
    }

    public dig(jo5 jo5Var) {
        z6i.h(jo5Var);
        this.a = jo5Var;
    }

    public dig(Context context) {
        String e;
        q7b a = q7b.a(context);
        this.a = a;
        a.b();
        String e2 = a.e("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(e2) || (e = a.e(q7b.f("googleSignInOptions", e2))) == null) {
            return;
        }
        try {
            GoogleSignInOptions.b(e);
        } catch (JSONException unused) {
        }
    }

    public dig(boolean z) {
        this.a = new AtomicBoolean(z);
    }

    public dig(Object obj) {
        this.a = obj;
    }

    @Override
    public final void M0(hc2 hc2Var, toc tocVar, mfc mfcVar, int i) {
    }

    @Override
    public final void Q1(hc2 hc2Var, s8d s8dVar, float f, float f2) {
    }

    @Override
    public final void R0(hc2 hc2Var, s8d s8dVar, TLRPC.Document document, String str) {
    }

    @Override
    public final void r0(hc2 hc2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void G(hc2 hc2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void a1(hc2 hc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void o(hc2 hc2Var, rqc rqcVar, boolean z, float f, float f2) {
    }

    @Override
    public final void c0(hc2 hc2Var, iqb iqbVar, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void o1(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }

    @Override
    public final void u1(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
