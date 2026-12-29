package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.m;
public final class c90 implements lw0, iw6, zx4, i47 {
    public long a;
    public Object b;
    public Object c;
    public Object d;
    public final Object e;

    public c90(android.content.Context r23, defpackage.lt8 r24, final defpackage.b90 r25, boolean r26, int r27, defpackage.ule r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c90.<init>(android.content.Context, lt8, b90, boolean, int, ule):void");
    }

    public final void A(int i, sq8 sq8Var) {
        c17 c17Var;
        byte b;
        d67 d67Var = (d67) this.e;
        E(sq8Var.T0());
        if (sq8Var.m0(18)) {
            c17Var = sq8Var.g0();
        } else {
            c17Var = c17.M;
        }
        B(c17Var);
        sq8Var.U0();
        G();
        D(sq8Var.F0());
        C(sq8Var.x0());
        sq8Var.H();
        w();
        if (sq8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (d67Var.v != b) {
            d67Var.v = b;
            ((s47) d67Var.p.b).a.setFlags(b | 3);
        }
        y(sq8Var.S0());
    }

    public final void B(c17 c17Var) {
        d67 d67Var = (d67) this.e;
        c57 c57Var = d67Var.p;
        CharSequence queueTitle = ((mw6) ((cf3) c57Var.c).b).a.getQueueTitle();
        CharSequence charSequence = c17Var.a;
        if (!TextUtils.equals(queueTitle, charSequence)) {
            if (!d67Var.l0()) {
                charSequence = null;
            }
            ((s47) c57Var.b).a.setQueueTitle(charSequence);
        }
    }

    public final void C(int i) {
        c57 c57Var = ((d67) this.e).p;
        int i2 = m96.a;
        byte b = 0;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    tgg.g("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
                } else {
                    b = 2;
                }
            } else {
                b = 1;
            }
        }
        s47 s47Var = (s47) c57Var.b;
        if (s47Var.j != b) {
            s47Var.j = b;
            synchronized (s47Var.d) {
                int beginBroadcast = s47Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = s47Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((yq5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            tgg.e("MediaSessionCompat", "Dead object in setRepeatMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void D(boolean z) {
        c57 c57Var = ((d67) this.e).p;
        int i = m96.a;
        s47 s47Var = (s47) c57Var.b;
        if (s47Var.k != z) {
            s47Var.k = z ? 1 : 0;
            synchronized (s47Var.d) {
                int beginBroadcast = s47Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = s47Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((yq5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            tgg.e("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void E(dqe dqeVar) {
        I(dqeVar);
        G();
    }

    public final void F(int i) {
        if (System.currentTimeMillis() - this.a < 200) {
            nm.h3(new xe(this, i, (byte) 8));
            return;
        }
        a8 a8Var = (a8) this.c;
        if (i == 0) {
            a8Var.setVisibility(8);
        } else {
            a8Var.setVisibility(0);
        }
    }

    @Override
    public final qt0 F0() {
        return null;
    }

    public final void G() {
        String str;
        Uri uri;
        long j;
        Uri uri2;
        c17 c17Var;
        Uri uri3;
        d67 d67Var = (d67) this.e;
        l57 l57Var = d67Var.j;
        l57Var.t();
        sq8 sq8Var = l57Var.t;
        u07 S0 = sq8Var.S0();
        c17 U0 = sq8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!sq8Var.m0(16) || !sq8Var.P0()) && sq8Var.m0(16)) {
            j2 = sq8Var.getDuration();
        }
        if (S0 != null) {
            str = S0.a;
        } else {
            str = "";
        }
        String str2 = str;
        Bitmap bitmap = null;
        if (S0 != null && (uri3 = S0.f.a) != null) {
            uri = uri3;
        } else {
            uri = null;
        }
        if (Objects.equals((c17) this.b, U0) && Objects.equals((String) this.c, str2) && Objects.equals((Uri) this.d, uri) && this.a == j2) {
            return;
        }
        this.c = str2;
        this.d = uri;
        this.b = U0;
        this.a = j2;
        we6 Z = l57Var.m.Z(U0);
        if (Z != null) {
            d67Var.u = null;
            if (Z.isDone()) {
                try {
                    bitmap = (Bitmap) uph.a(Z);
                } catch (CancellationException | ExecutionException e) {
                    tgg.g("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
                }
            } else {
                j = j2;
                uri2 = uri;
                c17Var = U0;
                c90 c90Var = new c90(this, c17Var, str2, uri2, j);
                str2 = str2;
                d67Var.u = c90Var;
                Handler handler = l57Var.l;
                Objects.requireNonNull(handler);
                Z.b(new ay4(Z, c90Var, (byte) 0), new k60(handler, (byte) 1));
                d67Var.p.I(m96.b(c17Var, str2, uri2, j, bitmap));
            }
        }
        j = j2;
        uri2 = uri;
        c17Var = U0;
        d67Var.p.I(m96.b(c17Var, str2, uri2, j, bitmap));
    }

    @Override
    public final void H() {
        y0();
    }

    public final void I(dqe dqeVar) {
        d67 d67Var = (d67) this.e;
        l57 l57Var = d67Var.j;
        if (d67Var.l0() && !dqeVar.p()) {
            int i = m96.a;
            ArrayList arrayList = new ArrayList();
            cqe cqeVar = new cqe();
            for (int i2 = 0; i2 < dqeVar.o(); i2++) {
                arrayList.add(dqeVar.m(i2, cqeVar, 0L).b);
            }
            ArrayList arrayList2 = new ArrayList();
            f57 f57Var = new f57(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 1);
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                byte[] bArr = ((u07) arrayList.get(i3)).d.k;
                if (bArr == null) {
                    arrayList2.add(null);
                    f57Var.run();
                } else {
                    we6 D0 = l57Var.m.D0(bArr);
                    arrayList2.add(D0);
                    Handler handler = l57Var.l;
                    Objects.requireNonNull(handler);
                    D0.b(f57Var, new k60(handler, (byte) 1));
                }
            }
            return;
        }
        d67Var.p.K(null);
    }

    @Override
    public final void N(boolean z) {
        ((q32) this.c).setNeedCloseConfirmation(z);
    }

    @Override
    public final void Q(int i) {
        ((q32) this.c).setCustomBackground(i);
    }

    @Override
    public final void a(int i, hja hjaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = hjaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        c57 c57Var = ((d67) this.e).p;
        String str = hjaVar.b;
        c57Var.getClass();
        if (!TextUtils.isEmpty(str)) {
            ((s47) c57Var.b).a.sendSessionEvent(str, bundle);
        } else {
            ej6.j("event cannot be null or empty");
        }
    }

    @Override
    public final void f(int i, dq8 dq8Var) {
        byte b;
        d67 d67Var = (d67) this.e;
        l57 l57Var = d67Var.j;
        l57Var.t();
        sq8 sq8Var = l57Var.t;
        if (sq8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (d67Var.v != b) {
            d67Var.v = b;
            ((s47) d67Var.p.b).a.setFlags(b | 3);
        }
        d67Var.q0(sq8Var);
    }

    @Override
    public final void h(Throwable th) {
        if (this != ((d67) ((c90) this.e).e).u) {
            return;
        }
        tgg.g("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    @Override
    public final void h0(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        int i3;
        float f;
        float f2;
        float f3;
        w22 w22Var = (w22) this.e;
        RadialProgressView radialProgressView = w22Var.J2;
        vo voVar = w22Var.L2;
        k22 k22Var = w22Var.K1;
        q32 q32Var = (q32) this.c;
        if (k22Var == q32Var) {
            if (q32Var.f0 || ((String) this.d) != null) {
                voVar.setClickable(z2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (j != 0) {
                    spannableStringBuilder.append((CharSequence) "* ");
                    spannableStringBuilder.append((CharSequence) str);
                    spannableStringBuilder.setSpan(new nn(j, 1.4f, voVar.getPaint().getFontMetricsInt()), 0, 1, 33);
                    voVar.setText(spannableStringBuilder);
                } else {
                    voVar.setText(str);
                }
                voVar.setTextColor(i2);
                voVar.setEmojiColor(i2);
                boolean z5 = hx0.U0;
                if (so2.h(i) >= 0.30000001192092896d) {
                    i3 = 301989888;
                } else {
                    i3 = 385875967;
                }
                voVar.setBackground(yle.e0(i, i3));
                float f4 = 0.0f;
                float f5 = 1.0f;
                if (w22Var.K2 != z) {
                    w22Var.K2 = z;
                    ValueAnimator valueAnimator = (ValueAnimator) this.b;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (z) {
                        f3 = 0.0f;
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                        f3 = 1.0f;
                    }
                    ValueAnimator duration = ValueAnimator.ofFloat(f3, f2).setDuration(250L);
                    this.b = duration;
                    duration.addUpdateListener(new jt1(this, (byte) 3));
                    ((ValueAnimator) this.b).addListener(new o12(this, z, (byte) 0));
                    ((ValueAnimator) this.b).start();
                }
                radialProgressView.setProgressColor(i2);
                if (w22Var.I2 != z3) {
                    radialProgressView.animate().cancel();
                    if (z3) {
                        radialProgressView.setAlpha(0.0f);
                        radialProgressView.setVisibility(0);
                    }
                    ViewPropertyAnimator animate = radialProgressView.animate();
                    if (z3) {
                        f4 = 1.0f;
                    }
                    ViewPropertyAnimator alpha = animate.alpha(f4);
                    if (z3) {
                        f = 1.0f;
                    } else {
                        f = 0.1f;
                    }
                    ViewPropertyAnimator scaleX = alpha.scaleX(f);
                    if (!z3) {
                        f5 = 0.1f;
                    }
                    scaleX.scaleY(f5).setDuration(250L).setListener(new o12(this, z3, (byte) 1)).start();
                }
            }
        }
    }

    @Override
    public final void j() {
        y0();
    }

    @Override
    public final void j0() {
        k22 k22Var = ((w22) this.e).K1;
        q32 q32Var = (q32) this.c;
        if (k22Var == q32Var && !q32Var.a0.c) {
            q32Var.W();
        }
    }

    @Override
    public final void k(c7c c7cVar, String str, TLObject tLObject) {
        q32 q32Var = (q32) this.c;
        w22 w22Var = (w22) this.e;
        int i = w22Var.Q2;
        e eVar = w22Var.n1;
        m mVar = null;
        if (tLObject instanceof vhd) {
            ze zeVar = new ze(3, null, w22Var.getContext());
            zeVar.r(150L);
            h7b.v(i, false).X(null, c7cVar, (vhd) tLObject, new ce(zeVar, (byte) 5), new ox1(q32Var, str, (byte) 4));
            nm.x1(q32Var);
            return;
        }
        if (tLObject instanceof shd) {
            shd shdVar = (shd) tLObject;
            mk7.w1(i).o4(shdVar.users, false);
            mVar = new m(shdVar, null, str, eVar);
        } else if (tLObject instanceof whd) {
            mVar = new m((whd) tLObject);
        }
        if (mVar != null) {
            q32Var.W();
            nm.x1(q32Var);
            x48 x48Var = new x48(eVar.getParentActivity());
            x48Var.show();
            mVar.d1 = new ag(x48Var, q32Var, str, (byte) 21);
            mVar.c1 = w22Var.a;
            x48Var.c(mVar);
        }
    }

    @Override
    public final void k0(boolean z) {
        int i;
        a8 a8Var = ((q32) this.c).c0;
        if (a8Var != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            a8Var.setVisibility(i);
        }
    }

    @Override
    public final void l0(int i, int i2, boolean z) {
        int i3;
        w22 w22Var = (w22) this.e;
        ule uleVar = w22Var.a;
        q32 q32Var = (q32) this.c;
        if (z) {
            i = -1;
        }
        q32Var.setCustomActionBarColorKey(i);
        if (w22Var.K1 != q32Var && w22Var.L1 != q32Var) {
            q32Var.setCustomActionBarBackground(i2);
            q32Var.setCustomActionBarColorsOverride(z);
            return;
        }
        int i4 = w22Var.M4.b;
        ix0 ix0Var = new ix0();
        int i5 = 0;
        if (w22Var.e1) {
            i3 = i4;
        } else {
            i3 = 0;
        }
        ix0Var.m((SparseIntArray) ix0Var.b, i3, uleVar);
        w22Var.e1 = z;
        if (z) {
            i5 = i2;
        }
        ix0Var.m((SparseIntArray) ix0Var.c, i5, uleVar);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
        duration.setInterpolator(i63.f);
        duration.addUpdateListener(new n12(this, i4, i2, q32Var, z, ix0Var));
        duration.start();
    }

    @Override
    public final void o(int i, dka dkaVar, boolean z, boolean z2, int i2) {
        d67 d67Var = (d67) this.e;
        l57 l57Var = d67Var.j;
        l57Var.t();
        d67Var.q0(l57Var.t);
    }

    @Override
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        d67 d67Var = (d67) ((c90) this.e).e;
        if (this != d67Var.u) {
            return;
        }
        d67Var.p.I(m96.b((c17) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        l57 l57Var = d67Var.j;
        lbf.c0(l57Var.o, new e57(l57Var, (byte) 0));
    }

    public final boolean q() {
        return ((ydf) this.b).W;
    }

    public final void r(long j, float f) {
        if (!((ydf) this.b).W) {
            if (j < 0) {
                j = ((File) this.c).length();
            }
            long j2 = j;
            if (!((ydf) this.b).Y && this.a == j2) {
                return;
            }
            this.a = j2;
            MediaController mediaController = (MediaController) this.e;
            gw6 gw6Var = (gw6) this.d;
            File file = (File) this.c;
            ConcurrentHashMap concurrentHashMap = MediaController.N1;
            ydf ydfVar = gw6Var.b;
            boolean z = ydfVar.X;
            if (z) {
                ydfVar.X = false;
            }
            nm.h3(new kv6(mediaController, false, false, gw6Var, file, f, 0L, z, j2));
        }
    }

    public final void t() {
        ((b90) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    @Override
    public final void u(k2d k2dVar, String str, ArrayList arrayList) {
        w22 w22Var = (w22) this.e;
        if (arrayList.isEmpty()) {
            e eVar = w22Var.n1;
            if (eVar instanceof yv1) {
                ts1 ts1Var = ((yv1) eVar).e0;
                ts1Var.setFieldText("@" + faf.p(k2dVar) + " " + str);
            }
            w22Var.W(true);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("dialogsType", 14);
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("allowGroups", arrayList.contains("groups"));
        bundle.putBoolean("allowLegacyGroups", arrayList.contains("groups"));
        bundle.putBoolean("allowMegagroups", arrayList.contains("groups"));
        bundle.putBoolean("allowUsers", arrayList.contains("users"));
        bundle.putBoolean("allowChannels", arrayList.contains("channels"));
        bundle.putBoolean("allowBots", arrayList.contains("bots"));
        an3 an3Var = new an3(bundle);
        x48 x48Var = new x48(w22Var.getContext());
        an3Var.H2 = new yu((Object) this, (Object) k2dVar, (Object) x48Var, str, (byte) 5);
        x48Var.show();
        x48Var.c(an3Var);
    }

    @Override
    public final String v(boolean z, boolean z2) {
        return "UNSUPPORTED";
    }

    public final void w() {
        n10 n10Var;
        d67 d67Var = (d67) this.e;
        l57 l57Var = d67Var.j;
        l57Var.t();
        sq8 sq8Var = l57Var.t;
        sq8Var.H().getClass();
        c57 c57Var = d67Var.p;
        if (sq8Var.m0(21)) {
            n10Var = sq8Var.F();
        } else {
            n10Var = n10.i;
        }
        ((s47) c57Var.b).a.setPlaybackToLocal(n10Var.b());
    }

    @Override
    public final void w0(boolean z) {
        ((q32) this.c).setAllowSwipes(z);
    }

    @Override
    public final boolean x() {
        int i = ((w22) this.e).Q2;
        zz6 e0 = zz6.e0(i);
        long j = this.a;
        if (!e0.m(j) && !mk7.w1(i).Y3.contains(Long.valueOf(j))) {
            return false;
        }
        return true;
    }

    public final void y(u07 u07Var) {
        G();
        d67 d67Var = (d67) this.e;
        c57 c57Var = d67Var.p;
        if (u07Var == null) {
            ((s47) c57Var.b).a.setRatingType(0);
        } else {
            ((s47) c57Var.b).a.setRatingType(m96.e(u07Var.d.i));
        }
        l57 l57Var = d67Var.j;
        l57Var.t();
        d67Var.q0(l57Var.t);
    }

    @Override
    public final void y0() {
        w22 w22Var = (w22) this.e;
        if (w22Var.K1 != ((q32) this.c)) {
            return;
        }
        w22Var.u(false, false);
        w22Var.dismiss();
        nm.i3(new sd((byte) 10), 150L);
    }

    @Override
    public final void z(boolean z) {
        int i;
        ImageView backButton = ((w22) this.e).j2.getBackButton();
        int i2 = 2131231278;
        if (z) {
            i = 2131231249;
        } else {
            i = 2131231278;
        }
        nm.Q3(backButton, i);
        q32 q32Var = (q32) this.c;
        if (z) {
            i2 = 0;
        }
        q32Var.setHeaderBackIcon(i2);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void Z(boolean z) {
    }

    @Override
    public final void b(int i) {
    }

    @Override
    public final void i0(int i) {
    }

    @Override
    public final void m(TLRPC.Document document) {
    }

    @Override
    public final void p(String str) {
    }

    @Override
    public final void s(ArrayList arrayList) {
    }

    @Override
    public final void u0(boolean z) {
    }

    @Override
    public final void v0(int i) {
    }

    @Override
    public final void X(int i, boolean z) {
    }

    @Override
    public final void d(int i, t96 t96Var) {
    }

    @Override
    public final void i(int i, gka gkaVar) {
    }

    @Override
    public final void c(int i, int i2, int i3) {
    }

    @Override
    public final void n(int i, oq8 oq8Var, dq8 dq8Var, boolean z, boolean z2) {
    }

    public c90(long j, g6c g6cVar, b6c b6cVar, byte[] bArr, byte[] bArr2) {
        this.a = j;
        this.b = g6cVar;
        this.c = b6cVar;
        this.d = bArr;
        this.e = bArr2;
    }

    public c90(w22 w22Var, q32 q32Var, String str, long j) {
        this.e = w22Var;
        this.c = q32Var;
        this.d = str;
        this.a = j;
    }

    public c90(d67 d67Var) {
        this.e = d67Var;
        this.b = c17.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public c90(c90 c90Var, c17 c17Var, String str, Uri uri, long j) {
        this.e = c90Var;
        this.b = c17Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public c90(MediaController mediaController, ydf ydfVar, File file, gw6 gw6Var) {
        this.e = mediaController;
        this.b = ydfVar;
        this.c = file;
        this.d = gw6Var;
        this.a = 0L;
    }

    @Override
    public final void P(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
    }
}
