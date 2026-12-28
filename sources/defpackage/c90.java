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
public final class c90 implements kw0, cv6, yx4, b37 {
    public long a;
    public Object b;
    public Object c;
    public Object d;
    public final Object e;

    public c90(android.content.Context r23, defpackage.tr8 r24, final defpackage.b90 r25, boolean r26, int r27, defpackage.wie r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c90.<init>(android.content.Context, tr8, b90, boolean, int, wie):void");
    }

    public final void A(int i, ap8 ap8Var) {
        vz6 vz6Var;
        byte b;
        v47 v47Var = (v47) this.e;
        E(ap8Var.T0());
        if (ap8Var.m0(18)) {
            vz6Var = ap8Var.g0();
        } else {
            vz6Var = vz6.M;
        }
        B(vz6Var);
        ap8Var.U0();
        G();
        D(ap8Var.F0());
        C(ap8Var.x0());
        ap8Var.H();
        w();
        if (ap8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (v47Var.v != b) {
            v47Var.v = b;
            ((l37) v47Var.p.b).a.setFlags(b | 3);
        }
        y(ap8Var.S0());
    }

    public final void B(vz6 vz6Var) {
        v47 v47Var = (v47) this.e;
        v37 v37Var = v47Var.p;
        CharSequence queueTitle = ((gv6) ((bf3) v37Var.c).b).a.getQueueTitle();
        CharSequence charSequence = vz6Var.a;
        if (!TextUtils.equals(queueTitle, charSequence)) {
            if (!v47Var.l0()) {
                charSequence = null;
            }
            ((l37) v37Var.b).a.setQueueTitle(charSequence);
        }
    }

    public final void C(int i) {
        v37 v37Var = ((v47) this.e).p;
        int i2 = i96.a;
        byte b = 0;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    cdg.g("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
                } else {
                    b = 2;
                }
            } else {
                b = 1;
            }
        }
        l37 l37Var = (l37) v37Var.b;
        if (l37Var.j != b) {
            l37Var.j = b;
            synchronized (l37Var.d) {
                int beginBroadcast = l37Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = l37Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((wq5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            cdg.e("MediaSessionCompat", "Dead object in setRepeatMode.", e);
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
        v37 v37Var = ((v47) this.e).p;
        int i = i96.a;
        l37 l37Var = (l37) v37Var.b;
        if (l37Var.k != z) {
            l37Var.k = z ? 1 : 0;
            synchronized (l37Var.d) {
                int beginBroadcast = l37Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = l37Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((wq5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            cdg.e("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void E(cne cneVar) {
        I(cneVar);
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
        vz6 vz6Var;
        Uri uri3;
        v47 v47Var = (v47) this.e;
        d47 d47Var = v47Var.j;
        d47Var.t();
        ap8 ap8Var = d47Var.t;
        nz6 S0 = ap8Var.S0();
        vz6 U0 = ap8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!ap8Var.m0(16) || !ap8Var.P0()) && ap8Var.m0(16)) {
            j2 = ap8Var.getDuration();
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
        if (Objects.equals((vz6) this.b, U0) && Objects.equals((String) this.c, str2) && Objects.equals((Uri) this.d, uri) && this.a == j2) {
            return;
        }
        this.c = str2;
        this.d = uri;
        this.b = U0;
        this.a = j2;
        se6 W = d47Var.m.W(U0);
        if (W != null) {
            v47Var.u = null;
            if (W.isDone()) {
                try {
                    bitmap = (Bitmap) bmh.a(W);
                } catch (CancellationException | ExecutionException e) {
                    cdg.g("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
                }
            } else {
                j = j2;
                uri2 = uri;
                vz6Var = U0;
                c90 c90Var = new c90(this, vz6Var, str2, uri2, j);
                str2 = str2;
                v47Var.u = c90Var;
                Handler handler = d47Var.l;
                Objects.requireNonNull(handler);
                W.b(new zx4(W, c90Var, (byte) 0), new k60(handler, (byte) 1));
                v47Var.p.I(i96.b(vz6Var, str2, uri2, j, bitmap));
            }
        }
        j = j2;
        uri2 = uri;
        vz6Var = U0;
        v47Var.p.I(i96.b(vz6Var, str2, uri2, j, bitmap));
    }

    @Override
    public final void H() {
        x0();
    }

    public final void I(cne cneVar) {
        v47 v47Var = (v47) this.e;
        d47 d47Var = v47Var.j;
        if (v47Var.l0() && !cneVar.p()) {
            int i = i96.a;
            ArrayList arrayList = new ArrayList();
            bne bneVar = new bne();
            for (int i2 = 0; i2 < cneVar.o(); i2++) {
                arrayList.add(cneVar.m(i2, bneVar, 0L).b);
            }
            ArrayList arrayList2 = new ArrayList();
            t47 t47Var = new t47(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 0);
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                byte[] bArr = ((nz6) arrayList.get(i3)).d.k;
                if (bArr == null) {
                    arrayList2.add(null);
                    t47Var.run();
                } else {
                    se6 p0 = d47Var.m.p0(bArr);
                    arrayList2.add(p0);
                    Handler handler = d47Var.l;
                    Objects.requireNonNull(handler);
                    p0.b(t47Var, new k60(handler, (byte) 1));
                }
            }
            return;
        }
        v47Var.p.K(null);
    }

    @Override
    public final void N(boolean z) {
        ((p32) this.c).setNeedCloseConfirmation(z);
    }

    @Override
    public final void Q(int i) {
        ((p32) this.c).setCustomBackground(i);
    }

    @Override
    public final void a(int i, nha nhaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = nhaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        v37 v37Var = ((v47) this.e).p;
        String str = nhaVar.b;
        v37Var.getClass();
        if (!TextUtils.isEmpty(str)) {
            ((l37) v37Var.b).a.sendSessionEvent(str, bundle);
        } else {
            ji6.l("event cannot be null or empty");
        }
    }

    @Override
    public final void f(int i, lo8 lo8Var) {
        byte b;
        v47 v47Var = (v47) this.e;
        d47 d47Var = v47Var.j;
        d47Var.t();
        ap8 ap8Var = d47Var.t;
        if (ap8Var.m0(20)) {
            b = 4;
        } else {
            b = 0;
        }
        if (v47Var.v != b) {
            v47Var.v = b;
            ((l37) v47Var.p.b).a.setFlags(b | 3);
        }
        v47Var.q0(ap8Var);
    }

    @Override
    public final void h(Throwable th) {
        if (this != ((v47) ((c90) this.e).e).u) {
            return;
        }
        cdg.g("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    @Override
    public final void h0(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        int i3;
        float f;
        float f2;
        float f3;
        v22 v22Var = (v22) this.e;
        RadialProgressView radialProgressView = v22Var.J2;
        vo voVar = v22Var.L2;
        j22 j22Var = v22Var.K1;
        p32 p32Var = (p32) this.c;
        if (j22Var == p32Var) {
            if (p32Var.f0 || ((String) this.d) != null) {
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
                if (ro2.h(i) >= 0.30000001192092896d) {
                    i3 = 301989888;
                } else {
                    i3 = 385875967;
                }
                voVar.setBackground(aje.e0(i, i3));
                float f4 = 0.0f;
                float f5 = 1.0f;
                if (v22Var.K2 != z) {
                    v22Var.K2 = z;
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
                    duration.addUpdateListener(new ht1(this, (byte) 3));
                    ((ValueAnimator) this.b).addListener(new n12(this, z, (byte) 0));
                    ((ValueAnimator) this.b).start();
                }
                radialProgressView.setProgressColor(i2);
                if (v22Var.I2 != z3) {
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
                    scaleX.scaleY(f5).setDuration(250L).setListener(new n12(this, z3, (byte) 1)).start();
                }
            }
        }
    }

    @Override
    public final void j() {
        x0();
    }

    @Override
    public final void j0() {
        j22 j22Var = ((v22) this.e).K1;
        p32 p32Var = (p32) this.c;
        if (j22Var == p32Var && !p32Var.a0.c) {
            p32Var.V();
        }
    }

    @Override
    public final void k(l4c l4cVar, String str, TLObject tLObject) {
        p32 p32Var = (p32) this.c;
        v22 v22Var = (v22) this.e;
        int i = v22Var.Q2;
        e eVar = v22Var.n1;
        m mVar = null;
        if (tLObject instanceof bfd) {
            ze zeVar = new ze(3, null, v22Var.getContext());
            zeVar.r(150L);
            o5b.v(i, false).X(null, l4cVar, (bfd) tLObject, new ce(zeVar, (byte) 5), new av1(p32Var, str, (byte) 5));
            nm.x1(p32Var);
            return;
        }
        if (tLObject instanceof yed) {
            yed yedVar = (yed) tLObject;
            gj7.w1(i).q4(yedVar.users, false);
            mVar = new m(yedVar, null, str, eVar);
        } else if (tLObject instanceof cfd) {
            mVar = new m((cfd) tLObject);
        }
        if (mVar != null) {
            p32Var.V();
            nm.x1(p32Var);
            g38 g38Var = new g38(eVar.getParentActivity());
            g38Var.show();
            mVar.d1 = new ag(g38Var, p32Var, str, (byte) 21);
            mVar.c1 = v22Var.a;
            g38Var.c(mVar);
        }
    }

    @Override
    public final void k0(boolean z) {
        int i;
        a8 a8Var = ((p32) this.c).c0;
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
    public final void m0(int i, int i2, boolean z) {
        int i3;
        v22 v22Var = (v22) this.e;
        wie wieVar = v22Var.a;
        p32 p32Var = (p32) this.c;
        if (z) {
            i = -1;
        }
        p32Var.setCustomActionBarColorKey(i);
        if (v22Var.K1 != p32Var && v22Var.L1 != p32Var) {
            p32Var.setCustomActionBarBackground(i2);
            p32Var.setCustomActionBarColorsOverride(z);
            return;
        }
        int i4 = v22Var.M4.b;
        ix0 ix0Var = new ix0();
        int i5 = 0;
        if (v22Var.e1) {
            i3 = i4;
        } else {
            i3 = 0;
        }
        ix0Var.m((SparseIntArray) ix0Var.b, i3, wieVar);
        v22Var.e1 = z;
        if (z) {
            i5 = i2;
        }
        ix0Var.m((SparseIntArray) ix0Var.c, i5, wieVar);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
        duration.setInterpolator(h63.f);
        duration.addUpdateListener(new m12(this, i4, i2, p32Var, z, ix0Var));
        duration.start();
    }

    @Override
    public final void o(int i, jia jiaVar, boolean z, boolean z2, int i2) {
        v47 v47Var = (v47) this.e;
        d47 d47Var = v47Var.j;
        d47Var.t();
        v47Var.q0(d47Var.t);
    }

    @Override
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        v47 v47Var = (v47) ((c90) this.e).e;
        if (this != v47Var.u) {
            return;
        }
        v47Var.p.I(i96.b((vz6) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        d47 d47Var = v47Var.j;
        t7f.c0(d47Var.o, new x37(d47Var, (byte) 0));
    }

    public final boolean q() {
        return ((daf) this.b).W;
    }

    public final void r(long j, float f) {
        if (!((daf) this.b).W) {
            if (j < 0) {
                j = ((File) this.c).length();
            }
            long j2 = j;
            if (!((daf) this.b).Y && this.a == j2) {
                return;
            }
            this.a = j2;
            MediaController mediaController = (MediaController) this.e;
            zu6 zu6Var = (zu6) this.d;
            File file = (File) this.c;
            ConcurrentHashMap concurrentHashMap = MediaController.N1;
            daf dafVar = zu6Var.b;
            boolean z = dafVar.X;
            if (z) {
                dafVar.X = false;
            }
            nm.h3(new eu6(mediaController, false, false, zu6Var, file, f, 0L, z, j2));
        }
    }

    public final void t() {
        ((b90) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    @Override
    public final void u(qzc qzcVar, String str, ArrayList arrayList) {
        v22 v22Var = (v22) this.e;
        if (arrayList.isEmpty()) {
            e eVar = v22Var.n1;
            if (eVar instanceof yv1) {
                rs1 rs1Var = ((yv1) eVar).e0;
                rs1Var.setFieldText("@" + n6f.p(qzcVar) + " " + str);
            }
            v22Var.V(true);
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
        zm3 zm3Var = new zm3(bundle);
        g38 g38Var = new g38(v22Var.getContext());
        zm3Var.H2 = new yu((Object) this, (Object) qzcVar, (Object) g38Var, str, (byte) 5);
        g38Var.show();
        g38Var.c(zm3Var);
    }

    @Override
    public final String v(boolean z, boolean z2) {
        return "UNSUPPORTED";
    }

    @Override
    public final void v0(boolean z) {
        ((p32) this.c).setAllowSwipes(z);
    }

    public final void w() {
        n10 n10Var;
        v47 v47Var = (v47) this.e;
        d47 d47Var = v47Var.j;
        d47Var.t();
        ap8 ap8Var = d47Var.t;
        ap8Var.H().getClass();
        v37 v37Var = v47Var.p;
        if (ap8Var.m0(21)) {
            n10Var = ap8Var.F();
        } else {
            n10Var = n10.i;
        }
        ((l37) v37Var.b).a.setPlaybackToLocal(n10Var.b());
    }

    @Override
    public final boolean x() {
        int i = ((v22) this.e).Q2;
        sy6 e0 = sy6.e0(i);
        long j = this.a;
        if (!e0.m(j) && !gj7.w1(i).Y3.contains(Long.valueOf(j))) {
            return false;
        }
        return true;
    }

    @Override
    public final void x0() {
        v22 v22Var = (v22) this.e;
        if (v22Var.K1 != ((p32) this.c)) {
            return;
        }
        v22Var.u(false, false);
        v22Var.dismiss();
        nm.i3(new sd((byte) 10), 150L);
    }

    public final void y(nz6 nz6Var) {
        G();
        v47 v47Var = (v47) this.e;
        v37 v37Var = v47Var.p;
        if (nz6Var == null) {
            ((l37) v37Var.b).a.setRatingType(0);
        } else {
            ((l37) v37Var.b).a.setRatingType(i96.e(nz6Var.d.i));
        }
        d47 d47Var = v47Var.j;
        d47Var.t();
        v47Var.q0(d47Var.t);
    }

    @Override
    public final void z(boolean z) {
        int i;
        ImageView backButton = ((v22) this.e).j2.getBackButton();
        int i2 = 2131231278;
        if (z) {
            i = 2131231249;
        } else {
            i = 2131231278;
        }
        nm.Q3(backButton, i);
        p32 p32Var = (p32) this.c;
        if (z) {
            i2 = 0;
        }
        p32Var.setHeaderBackIcon(i2);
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
    public final void Y(boolean z) {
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
    public final void p0(boolean z) {
    }

    @Override
    public final void s(ArrayList arrayList) {
    }

    @Override
    public final void u0(int i) {
    }

    @Override
    public final void W(int i, boolean z) {
    }

    @Override
    public final void d(int i, p96 p96Var) {
    }

    @Override
    public final void i(int i, mia miaVar) {
    }

    @Override
    public final void c(int i, int i2, int i3) {
    }

    @Override
    public final void n(int i, wo8 wo8Var, lo8 lo8Var, boolean z, boolean z2) {
    }

    public c90(long j, p3c p3cVar, k3c k3cVar, byte[] bArr, byte[] bArr2) {
        this.a = j;
        this.b = p3cVar;
        this.c = k3cVar;
        this.d = bArr;
        this.e = bArr2;
    }

    public c90(v22 v22Var, p32 p32Var, String str, long j) {
        this.e = v22Var;
        this.c = p32Var;
        this.d = str;
        this.a = j;
    }

    public c90(v47 v47Var) {
        this.e = v47Var;
        this.b = vz6.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public c90(c90 c90Var, vz6 vz6Var, String str, Uri uri, long j) {
        this.e = c90Var;
        this.b = vz6Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public c90(MediaController mediaController, daf dafVar, File file, zu6 zu6Var) {
        this.e = mediaController;
        this.b = dafVar;
        this.c = file;
        this.d = zu6Var;
        this.a = 0L;
    }

    @Override
    public final void P(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
    }
}
