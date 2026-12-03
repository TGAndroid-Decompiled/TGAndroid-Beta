package defpackage;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;
public final class o27 extends b17 {
    public static final int B;
    public fl8 A;
    public final p17 g;
    public final ct h;
    public final ct i;
    public final w17 j;
    public final ls9 k;
    public final y70 l;
    public final d1 m;
    public final boolean n;
    public final jk o;
    public final o17 p;
    public final ik q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public y70 u;
    public byte v;
    public final Bundle w;
    public ks5 x;
    public ks5 y;
    public vea z;

    static {
        int i;
        if (Build.VERSION.SDK_INT >= 31) {
            i = 33554432;
        } else {
            i = 0;
        }
        B = i;
    }

    public o27(defpackage.w17 r14, android.net.Uri r15, android.os.Handler r16, android.os.Bundle r17, defpackage.te9 r18, defpackage.te9 r19, defpackage.vea r20, defpackage.fl8 r21, android.os.Bundle r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o27.<init>(w17, android.net.Uri, android.os.Handler, android.os.Bundle, te9, te9, vea, fl8, android.os.Bundle):void");
    }

    public static dx6 e0(String str, Uri uri, String str2, Bundle bundle) {
        qw6 qw6Var = new qw6();
        if (str == null) {
            str = "";
        }
        qw6Var.a = str;
        oo3 oo3Var = new oo3((byte) 17, false);
        oo3Var.b = uri;
        oo3Var.c = str2;
        oo3Var.d = bundle;
        qw6Var.i = new zw6(oo3Var);
        return qw6Var.a();
    }

    public static ComponentName i0(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent(str);
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
        if (queryIntentServices != null && !queryIntentServices.isEmpty()) {
            ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
            return new ComponentName(serviceInfo.packageName, serviceInfo.name);
        }
        return null;
    }

    @Override
    public final void A(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, false);
    }

    @Override
    public final void D(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, false);
    }

    @Override
    public final void E(lw6 lw6Var) {
        if (lw6Var == null) {
            return;
        }
        g0(20, new f27(this, lw6Var, (byte) 1), ((e17) this.p.b).c(), true);
    }

    @Override
    public final void F() {
        g0(11, new a27(this, (byte) 4), ((e17) this.p.b).c(), true);
    }

    @Override
    public final void G(long j) {
        g0(5, new z17(this, j, (byte) 1), ((e17) this.p.b).c(), true);
    }

    @Override
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new n27() {
            @Override
            public final void a(u07 u07Var) {
                w17 w17Var = o27.this.j;
                w17Var.t();
                w17Var.t.e(f);
            }
        }, ((e17) this.p.b).c(), true);
    }

    @Override
    public final void K(e89 e89Var) {
        L(e89Var);
    }

    @Override
    public final void L(e89 e89Var) {
        c89 c = l66.c(e89Var);
        if (c == null) {
            amd.f("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + e89Var);
            return;
        }
        h0(null, 40010, new a27(this, c), ((e17) this.p.b).c());
    }

    @Override
    public final void M(int i) {
        g0(15, new c27(this, i, (byte) 0), ((e17) this.p.b).c(), true);
    }

    @Override
    public final void P(int i) {
        g0(14, new c27(this, i, (byte) 1), ((e17) this.p.b).c(), true);
    }

    @Override
    public final void S() {
        w17 w17Var = this.j;
        w17Var.t();
        boolean m0 = w17Var.t.m0(9);
        o17 o17Var = this.p;
        if (m0) {
            g0(9, new a27(this, (byte) 10), ((e17) o17Var.b).c(), true);
        } else {
            g0(8, new a27(this, (byte) 11), ((e17) o17Var.b).c(), true);
        }
    }

    @Override
    public final void V() {
        w17 w17Var = this.j;
        w17Var.t();
        boolean m0 = w17Var.t.m0(7);
        o17 o17Var = this.p;
        if (m0) {
            g0(7, new a27(this, (byte) 2), ((e17) o17Var.b).c(), true);
        } else {
            g0(6, new a27(this, (byte) 3), ((e17) o17Var.b).c(), true);
        }
    }

    @Override
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new z17(this, j, (byte) 0), ((e17) this.p.b).c(), true);
    }

    @Override
    public final void b0() {
        g0(3, new a27(this, (byte) 8), ((e17) this.p.b).c(), true);
    }

    @Override
    public final void c(lw6 lw6Var) {
        if (lw6Var != null) {
            g0(20, new b27(this, lw6Var, -1), ((e17) this.p.b).c(), false);
        }
    }

    @Override
    public final void d(lw6 lw6Var, int i) {
        if (lw6Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new b27(this, lw6Var, i), ((e17) this.p.b).c(), false);
            }
        }
    }

    @Override
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") && resultReceiver != null) {
            xfa xfaVar = this.j.j;
            xfaVar.getClass();
            Bundle bundle2 = new Bundle();
            yfa yfaVar = xfaVar.a;
            bundle2.putInt(xfa.b, 0);
            String str2 = xfa.c;
            Bundle bundle3 = new Bundle();
            bundle3.putInt(yfa.f, yfaVar.a);
            bundle3.putInt(yfa.g, 0);
            bundle3.putInt(yfa.h, 1011001300);
            bundle3.putString(yfa.i, yfaVar.b);
            bundle3.putString(yfa.j, "");
            bundle3.putBinder(yfa.l, yfaVar.c);
            bundle3.putParcelable(yfa.k, null);
            bundle3.putBundle(yfa.m, yfaVar.d);
            bundle3.putInt(yfa.n, 10);
            MediaSession.Token token = yfaVar.e;
            if (token != null) {
                bundle3.putParcelable(yfa.o, token);
            }
            bundle2.putBundle(str2, bundle3);
            resultReceiver.send(0, bundle2);
            return;
        }
        final uea ueaVar = new uea(str, Bundle.EMPTY);
        h0(ueaVar, 0, new n27(ueaVar, bundle, resultReceiver) {
            public final Bundle b;
            public final ResultReceiver c;

            {
                this.b = bundle;
                this.c = resultReceiver;
            }

            @Override
            public final void a(u07 u07Var) {
                w17 w17Var = o27.this.j;
                if (this.b == null) {
                    Bundle bundle4 = Bundle.EMPTY;
                }
                yr5 m = w17Var.m(u07Var);
                ResultReceiver resultReceiver2 = this.c;
                if (resultReceiver2 != null) {
                    m.b(new nr6(m, resultReceiver2, (byte) 13), oq3.a);
                }
            }
        }, ((e17) this.p.b).c());
    }

    public final yk8 f0(ul8 ul8Var) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        long j;
        float f;
        Bundle bundle;
        long j2;
        String str;
        int i3;
        int i4;
        int i5;
        long j3;
        g84 U = ul8Var.U();
        if (ul8Var.m0(16) && !ul8Var.P0()) {
            z = true;
        } else {
            z = false;
        }
        if (U == null && !hic.d0(ul8Var, this.s)) {
            z2 = false;
        } else {
            z2 = true;
        }
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = l66.a;
            if (ul8Var.U() != null) {
                i = 7;
            } else {
                int h = ul8Var.h();
                if (h != 1) {
                    if (h != 2) {
                        if (h != 3) {
                            if (h == 4) {
                                i = 1;
                            } else {
                                pf6.i(ep9.j(h, "Unrecognized State: "));
                                return null;
                            }
                        } else {
                            if (!z2) {
                                i = 3;
                            }
                            i = 2;
                        }
                    } else {
                        if (!z2) {
                            i = 6;
                        }
                        i = 2;
                    }
                } else {
                    i = 0;
                }
            }
            i2 = i;
        }
        fl8 a = j0f.a(this.A, ul8Var.q());
        long j4 = 128;
        int i7 = 0;
        while (i7 < a.a.a.size()) {
            int a2 = a.a.a(i7);
            Object obj2 = obj;
            if (a2 != 1) {
                if (a2 != 2) {
                    if (a2 != 3) {
                        if (a2 != 31) {
                            switch (a2) {
                                case 5:
                                    j3 = 256;
                                    continue;
                                case 6:
                                case 7:
                                    j3 = 16;
                                    continue;
                                case 8:
                                case 9:
                                    j3 = 32;
                                    continue;
                                case 10:
                                    j3 = 4096;
                                    continue;
                                case 11:
                                    j3 = 8;
                                    continue;
                                case 12:
                                    j3 = 64;
                                    continue;
                                case 13:
                                    j3 = 4194304;
                                    continue;
                                case 14:
                                    j3 = 2621440;
                                    continue;
                                case 15:
                                    j3 = 262144;
                                    continue;
                                default:
                                    j3 = 0;
                                    continue;
                            }
                        } else {
                            j3 = 240640;
                        }
                    } else {
                        j3 = 1;
                    }
                } else {
                    j3 = 16384;
                }
            } else if (z2) {
                j3 = 516;
            } else {
                j3 = 514;
            }
            j4 |= j3;
            i7++;
            obj = obj2;
        }
        yk8 yk8Var = obj;
        if (!this.y.isEmpty() && so2.b(2, this.x)) {
            j4 &= -17;
        }
        if (!this.y.isEmpty() && so2.b(3, this.x)) {
            j4 &= -33;
        }
        if (!z) {
            j4 &= -257;
        }
        long j5 = j4;
        long j6 = -1;
        if (ul8Var.m0(17)) {
            int l0 = ul8Var.l0();
            int i8 = l66.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f2 = ul8Var.i().a;
        if (ul8Var.g() && z) {
            f = f2;
        } else {
            f = 0.0f;
        }
        if (U != null) {
            bundle = new Bundle(U.c);
        } else {
            bundle = new Bundle();
        }
        bundle.putAll(this.w);
        bundle.putFloat("EXO_SPEED", f2);
        dx6 S0 = ul8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            ul8Var.k();
            j6 = ul8Var.b0();
            j2 = j6;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            so2 so2Var = (so2) this.x.get(i9);
            uea ueaVar = so2Var.a;
            Bundle bundle2 = so2Var.d;
            if (ueaVar != null) {
                Bundle bundle3 = ueaVar.c;
                String str3 = ueaVar.b;
                if (so2Var.f && ueaVar.a == 0) {
                    vea veaVar = this.z;
                    if ((ueaVar != null && veaVar.a.contains(ueaVar)) || (((i5 = so2Var.b) != -1 && a.a(i5)) || so2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (!TextUtils.isEmpty(str3)) {
                            pf6.i("You must specify a name to build a CustomAction");
                            return yk8Var;
                        }
                        pf6.i("You must specify an action to build a CustomAction");
                        return yk8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = l66.a;
            int i11 = U.a;
            if (i11 != -110) {
                if (i11 != -109) {
                    if (i11 != -6) {
                        if (i11 != -2) {
                            if (i11 != 1) {
                                switch (i11) {
                                    case -107:
                                        i4 = 9;
                                        break;
                                    case -106:
                                        i4 = 7;
                                        break;
                                    case -105:
                                        i4 = 6;
                                        break;
                                    case -104:
                                        i4 = 5;
                                        break;
                                    case -103:
                                        i4 = 4;
                                        break;
                                    case -102:
                                        i4 = 3;
                                        break;
                                    default:
                                        i4 = 0;
                                        break;
                                }
                            } else {
                                i4 = 10;
                            }
                        } else {
                            i4 = 1;
                        }
                    } else {
                        i4 = 2;
                    }
                } else {
                    i4 = 11;
                }
            } else {
                i4 = 8;
            }
            i3 = i4;
            str = U.getMessage();
        } else {
            str = yk8Var;
            i3 = 0;
        }
        return new yk8(i2, j2, j6, f, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    @Override
    public final void g(java.lang.String r7, android.os.Bundle r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o27.g(java.lang.String, android.os.Bundle):void");
    }

    public final void g0(int i, n27 n27Var, p27 p27Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (p27Var == null) {
            amd.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
            return;
        }
        m0(new em3(this, p27Var, i, n27Var, z));
    }

    @Override
    public final void h() {
        g0(12, new a27(this, (byte) 5), ((e17) this.p.b).c(), true);
    }

    public final void h0(final uea ueaVar, final int i, final n27 n27Var, final p27 p27Var) {
        if (p27Var == null) {
            StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
            Object obj = ueaVar;
            if (ueaVar == null) {
                obj = Integer.valueOf(i);
            }
            sb.append(obj);
            amd.b("MediaSessionLegacyStub", sb.toString());
            return;
        }
        m0(new Runnable() {
            @Override
            public final void run() {
                final o27 o27Var = o27.this;
                final uea ueaVar2 = ueaVar;
                final char c = i;
                final n27 n27Var2 = n27Var;
                o27Var.j0(p27Var, new n27() {
                    @Override
                    public final void a(u07 u07Var) {
                        n27 n27Var3 = n27Var2;
                        p17 p17Var = o27.this.g;
                        uea ueaVar3 = ueaVar2;
                        if (ueaVar3 != null) {
                            if (!p17Var.d0(u07Var, ueaVar3)) {
                                return;
                            }
                        } else if (!p17Var.c0(u07Var, c)) {
                            return;
                        }
                        try {
                            n27Var3.a(u07Var);
                        } catch (RemoteException e) {
                            amd.g("MediaSessionLegacyStub", "Exception in " + u07Var, e);
                        }
                    }
                });
            }
        });
    }

    @Override
    public final boolean i(android.content.Intent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o27.i(android.content.Intent):boolean");
    }

    public final void j0(p27 p27Var, n27 n27Var) {
        if (this.j.i()) {
            return;
        }
        if (!((e17) this.p.b).a.isActive()) {
            amd.f("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + p27Var.a.b);
            return;
        }
        u07 N = this.g.N(p27Var);
        if (N != null) {
            d1 d1Var = this.m;
            long j = this.t;
            d1Var.removeMessages(1001, N);
            d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, N), j);
            try {
                n27Var.a(N);
            } catch (RemoteException e) {
                amd.g("MediaSessionLegacyStub", "Exception in " + N, e);
            }
        } else if (this.h.containsKey(p27Var)) {
            List list = (List) this.i.get(p27Var);
            list.getClass();
            list.add(n27Var);
        } else {
            l27 l27Var = new l27(p27Var);
            u07 u07Var = new u07(p27Var, 0, 0, this.k.G(p27Var), l27Var, Bundle.EMPTY);
            wb6 l = this.j.l(u07Var);
            Future future = (Future) this.h.put(p27Var, l);
            ArrayList arrayList = new ArrayList();
            arrayList.add(n27Var);
            this.i.put(p27Var, arrayList);
            l.b(new qv4(l, new oo3(this, p27Var, l27Var, u07Var), (byte) 0), new gg2(this, (byte) 4));
        }
    }

    @Override
    public final void k() {
        g0(1, new a27(this, (byte) 12), ((e17) this.p.b).c(), true);
    }

    public final void k0(final dx6 dx6Var, final boolean z, final boolean z2) {
        g0(31, new n27() {
            @Override
            public final void a(u07 u07Var) {
                o27 o27Var = o27.this;
                tga o = o27Var.j.o(u07Var, ks5.u(dx6Var), -1, -9223372036854775807L);
                ?? obj = new Object();
                obj.d = o27Var;
                obj.c = u07Var;
                obj.a = z;
                obj.b = z2;
                o.b(new qv4(o, (Object) obj, (byte) 0), new gg2(o27Var, (byte) 4));
            }
        }, ((e17) this.p.b).c(), false);
    }

    public final boolean l0() {
        w17 w17Var = this.j;
        w17Var.t();
        ul8 ul8Var = w17Var.t;
        if (this.A.a(17) && ul8Var.q().a(17)) {
            return true;
        }
        return false;
    }

    public final void m0(Runnable runnable) {
        hic.X(this.j.l, runnable);
    }

    @Override
    public final void n() {
        g0(1, new a27(this, (byte) 6), ((e17) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        w17 w17Var = this.j;
        o17 o17Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((e17) o17Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", w17Var.b);
                intent.setComponent(componentName);
                ((e17) o17Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(w17Var.f, 0, intent, B));
            }
        }
        ik ikVar = this.q;
        if (ikVar != null) {
            w17Var.f.unregisterReceiver(ikVar);
        }
        jk jkVar = this.o;
        if (jkVar != null && !jkVar.f.getAndSet(true)) {
            jkVar.c.execute(new hk(jkVar, (byte) 0));
        }
        e17 e17Var = (e17) o17Var.b;
        MediaSession mediaSession = e17Var.a;
        e17Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                amd.g("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        e17Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        jk jkVar;
        int i;
        ks5 ks5Var = this.y;
        vea veaVar = this.z;
        fl8 fl8Var = this.A;
        String str = so2.h;
        ?? cs5Var = new cs5(4);
        for (int i2 = 0; i2 < ks5Var.size(); i2++) {
            so2 so2Var = (so2) ks5Var.get(i2);
            uea ueaVar = so2Var.a;
            if ((ueaVar != null && veaVar.a.contains(ueaVar)) || ((i = so2Var.b) != -1 && fl8Var.a(i))) {
                cs5Var.c(so2Var);
            } else {
                if (so2Var.f) {
                    so2Var = new so2(so2Var.a, so2Var.b, so2Var.c, new Bundle(so2Var.d), false, so2Var.e, so2Var.g);
                }
                cs5Var.c(so2Var);
            }
        }
        this.x = so2.f(cs5Var.f());
        boolean z = this.n;
        Bundle bundle = this.w;
        boolean z2 = true;
        if (!z || ((jkVar = this.o) != null && jkVar.e.get())) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !so2.b(2, this.x));
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !so2.b(3, this.x));
            return;
        }
        bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.x.isEmpty() || so2.b(2, this.x)) ? false : false);
        bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false);
    }

    public final void p0() {
        Bundle bundle = this.w;
        boolean z = bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", false);
        boolean z2 = bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false);
        o0();
        if (bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", false) == z && bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false) == z2) {
            return;
        }
        ((e17) this.p.b).a.setExtras(bundle);
    }

    @Override
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(ul8 ul8Var) {
        m0(new i27(this, ul8Var, (byte) 1));
    }

    @Override
    public final void u(String str, Bundle bundle) {
        k0(e0(null, null, str, bundle), true, true);
    }

    @Override
    public final void v(Uri uri, Bundle bundle) {
        k0(e0(null, uri, null, bundle), true, true);
    }

    @Override
    public final void w() {
        g0(2, new a27(this, (byte) 7), ((e17) this.p.b).c(), true);
    }

    @Override
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}
