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
public final class n27 extends a17 {
    public static final int B;
    public fl8 A;
    public final o17 g;
    public final bt h;
    public final bt i;
    public final v17 j;
    public final ls9 k;
    public final x70 l;
    public final d1 m;
    public final boolean n;
    public final ik o;
    public final n17 p;
    public final hk q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public x70 u;
    public byte v;
    public final Bundle w;
    public js5 x;
    public js5 y;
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

    public n27(defpackage.v17 r14, android.net.Uri r15, android.os.Handler r16, android.os.Bundle r17, defpackage.te9 r18, defpackage.te9 r19, defpackage.vea r20, defpackage.fl8 r21, android.os.Bundle r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n27.<init>(v17, android.net.Uri, android.os.Handler, android.os.Bundle, te9, te9, vea, fl8, android.os.Bundle):void");
    }

    public static cx6 e0(String str, Uri uri, String str2, Bundle bundle) {
        pw6 pw6Var = new pw6();
        if (str == null) {
            str = "";
        }
        pw6Var.a = str;
        no3 no3Var = new no3((byte) 17, false);
        no3Var.b = uri;
        no3Var.c = str2;
        no3Var.d = bundle;
        pw6Var.i = new yw6(no3Var);
        return pw6Var.a();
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
    public final void E(kw6 kw6Var) {
        if (kw6Var == null) {
            return;
        }
        g0(20, new e27(this, kw6Var, (byte) 1), ((d17) this.p.b).c(), true);
    }

    @Override
    public final void F() {
        g0(11, new z17(this, (byte) 4), ((d17) this.p.b).c(), true);
    }

    @Override
    public final void G(long j) {
        g0(5, new y17(this, j, (byte) 1), ((d17) this.p.b).c(), true);
    }

    @Override
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new m27() {
            @Override
            public final void a(u07 u07Var) {
                v17 v17Var = n27.this.j;
                v17Var.t();
                v17Var.t.e(f);
            }
        }, ((d17) this.p.b).c(), true);
    }

    @Override
    public final void K(e89 e89Var) {
        L(e89Var);
    }

    @Override
    public final void L(e89 e89Var) {
        c89 c = k66.c(e89Var);
        if (c == null) {
            bmd.f("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + e89Var);
            return;
        }
        h0(null, 40010, new z17(this, c), ((d17) this.p.b).c());
    }

    @Override
    public final void M(int i) {
        g0(15, new b27(this, i, (byte) 0), ((d17) this.p.b).c(), true);
    }

    @Override
    public final void P(int i) {
        g0(14, new b27(this, i, (byte) 1), ((d17) this.p.b).c(), true);
    }

    @Override
    public final void S() {
        v17 v17Var = this.j;
        v17Var.t();
        boolean m0 = v17Var.t.m0(9);
        n17 n17Var = this.p;
        if (m0) {
            g0(9, new z17(this, (byte) 10), ((d17) n17Var.b).c(), true);
        } else {
            g0(8, new z17(this, (byte) 11), ((d17) n17Var.b).c(), true);
        }
    }

    @Override
    public final void V() {
        v17 v17Var = this.j;
        v17Var.t();
        boolean m0 = v17Var.t.m0(7);
        n17 n17Var = this.p;
        if (m0) {
            g0(7, new z17(this, (byte) 2), ((d17) n17Var.b).c(), true);
        } else {
            g0(6, new z17(this, (byte) 3), ((d17) n17Var.b).c(), true);
        }
    }

    @Override
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new y17(this, j, (byte) 0), ((d17) this.p.b).c(), true);
    }

    @Override
    public final void b0() {
        g0(3, new z17(this, (byte) 8), ((d17) this.p.b).c(), true);
    }

    @Override
    public final void c(kw6 kw6Var) {
        if (kw6Var != null) {
            g0(20, new a27(this, kw6Var, -1), ((d17) this.p.b).c(), false);
        }
    }

    @Override
    public final void d(kw6 kw6Var, int i) {
        if (kw6Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new a27(this, kw6Var, i), ((d17) this.p.b).c(), false);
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
        h0(ueaVar, 0, new m27(ueaVar, bundle, resultReceiver) {
            public final Bundle b;
            public final ResultReceiver c;

            {
                this.b = bundle;
                this.c = resultReceiver;
            }

            @Override
            public final void a(u07 u07Var) {
                v17 v17Var = n27.this.j;
                if (this.b == null) {
                    Bundle bundle4 = Bundle.EMPTY;
                }
                xr5 m = v17Var.m(u07Var);
                ResultReceiver resultReceiver2 = this.c;
                if (resultReceiver2 != null) {
                    m.b(new mr6(m, resultReceiver2, (byte) 13), nq3.a);
                }
            }
        }, ((d17) this.p.b).c());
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
        f84 U = ul8Var.U();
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
            int i6 = k66.a;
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
                                of6.i(dn9.k(h, "Unrecognized State: "));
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
        fl8 a = k0f.a(this.A, ul8Var.q());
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
        if (!this.y.isEmpty() && ro2.b(2, this.x)) {
            j4 &= -17;
        }
        if (!this.y.isEmpty() && ro2.b(3, this.x)) {
            j4 &= -33;
        }
        if (!z) {
            j4 &= -257;
        }
        long j5 = j4;
        long j6 = -1;
        if (ul8Var.m0(17)) {
            int l0 = ul8Var.l0();
            int i8 = k66.a;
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
        cx6 S0 = ul8Var.S0();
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
            ro2 ro2Var = (ro2) this.x.get(i9);
            uea ueaVar = ro2Var.a;
            Bundle bundle2 = ro2Var.d;
            if (ueaVar != null) {
                Bundle bundle3 = ueaVar.c;
                String str3 = ueaVar.b;
                if (ro2Var.f && ueaVar.a == 0) {
                    vea veaVar = this.z;
                    if ((ueaVar != null && veaVar.a.contains(ueaVar)) || (((i5 = ro2Var.b) != -1 && a.a(i5)) || ro2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (!TextUtils.isEmpty(str3)) {
                            of6.i("You must specify a name to build a CustomAction");
                            return yk8Var;
                        }
                        of6.i("You must specify an action to build a CustomAction");
                        return yk8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = k66.a;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n27.g(java.lang.String, android.os.Bundle):void");
    }

    public final void g0(int i, m27 m27Var, o27 o27Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (o27Var == null) {
            bmd.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
            return;
        }
        m0(new dm3(this, o27Var, i, m27Var, z));
    }

    @Override
    public final void h() {
        g0(12, new z17(this, (byte) 5), ((d17) this.p.b).c(), true);
    }

    public final void h0(final uea ueaVar, final int i, final m27 m27Var, final o27 o27Var) {
        if (o27Var == null) {
            StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
            Object obj = ueaVar;
            if (ueaVar == null) {
                obj = Integer.valueOf(i);
            }
            sb.append(obj);
            bmd.b("MediaSessionLegacyStub", sb.toString());
            return;
        }
        m0(new Runnable() {
            @Override
            public final void run() {
                final n27 n27Var = n27.this;
                final uea ueaVar2 = ueaVar;
                final char c = i;
                final m27 m27Var2 = m27Var;
                n27Var.j0(o27Var, new m27() {
                    @Override
                    public final void a(u07 u07Var) {
                        m27 m27Var3 = m27Var2;
                        o17 o17Var = n27.this.g;
                        uea ueaVar3 = ueaVar2;
                        if (ueaVar3 != null) {
                            if (!o17Var.d0(u07Var, ueaVar3)) {
                                return;
                            }
                        } else if (!o17Var.c0(u07Var, c)) {
                            return;
                        }
                        try {
                            m27Var3.a(u07Var);
                        } catch (RemoteException e) {
                            bmd.g("MediaSessionLegacyStub", "Exception in " + u07Var, e);
                        }
                    }
                });
            }
        });
    }

    @Override
    public final boolean i(android.content.Intent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n27.i(android.content.Intent):boolean");
    }

    public final void j0(o27 o27Var, m27 m27Var) {
        if (this.j.i()) {
            return;
        }
        if (!((d17) this.p.b).a.isActive()) {
            bmd.f("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + o27Var.a.b);
            return;
        }
        u07 N = this.g.N(o27Var);
        if (N != null) {
            d1 d1Var = this.m;
            long j = this.t;
            d1Var.removeMessages(1001, N);
            d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, N), j);
            try {
                m27Var.a(N);
            } catch (RemoteException e) {
                bmd.g("MediaSessionLegacyStub", "Exception in " + N, e);
            }
        } else if (this.h.containsKey(o27Var)) {
            List list = (List) this.i.get(o27Var);
            list.getClass();
            list.add(m27Var);
        } else {
            k27 k27Var = new k27(o27Var);
            u07 u07Var = new u07(o27Var, 0, 0, this.k.G(o27Var), k27Var, Bundle.EMPTY);
            vb6 l = this.j.l(u07Var);
            Future future = (Future) this.h.put(o27Var, l);
            ArrayList arrayList = new ArrayList();
            arrayList.add(m27Var);
            this.i.put(o27Var, arrayList);
            l.b(new pv4(l, new no3(this, o27Var, k27Var, u07Var), (byte) 0), new fg2(this, (byte) 4));
        }
    }

    @Override
    public final void k() {
        g0(1, new z17(this, (byte) 12), ((d17) this.p.b).c(), true);
    }

    public final void k0(final cx6 cx6Var, final boolean z, final boolean z2) {
        g0(31, new m27() {
            @Override
            public final void a(u07 u07Var) {
                n27 n27Var = n27.this;
                tga o = n27Var.j.o(u07Var, js5.u(cx6Var), -1, -9223372036854775807L);
                ?? obj = new Object();
                obj.d = n27Var;
                obj.c = u07Var;
                obj.a = z;
                obj.b = z2;
                o.b(new pv4(o, (Object) obj, (byte) 0), new fg2(n27Var, (byte) 4));
            }
        }, ((d17) this.p.b).c(), false);
    }

    public final boolean l0() {
        v17 v17Var = this.j;
        v17Var.t();
        ul8 ul8Var = v17Var.t;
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
        g0(1, new z17(this, (byte) 6), ((d17) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        v17 v17Var = this.j;
        n17 n17Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((d17) n17Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", v17Var.b);
                intent.setComponent(componentName);
                ((d17) n17Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(v17Var.f, 0, intent, B));
            }
        }
        hk hkVar = this.q;
        if (hkVar != null) {
            v17Var.f.unregisterReceiver(hkVar);
        }
        ik ikVar = this.o;
        if (ikVar != null && !ikVar.f.getAndSet(true)) {
            ikVar.c.execute(new gk(ikVar, (byte) 0));
        }
        d17 d17Var = (d17) n17Var.b;
        MediaSession mediaSession = d17Var.a;
        d17Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                bmd.g("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        d17Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        ik ikVar;
        int i;
        js5 js5Var = this.y;
        vea veaVar = this.z;
        fl8 fl8Var = this.A;
        String str = ro2.h;
        ?? bs5Var = new bs5(4);
        for (int i2 = 0; i2 < js5Var.size(); i2++) {
            ro2 ro2Var = (ro2) js5Var.get(i2);
            uea ueaVar = ro2Var.a;
            if ((ueaVar != null && veaVar.a.contains(ueaVar)) || ((i = ro2Var.b) != -1 && fl8Var.a(i))) {
                bs5Var.c(ro2Var);
            } else {
                if (ro2Var.f) {
                    ro2Var = new ro2(ro2Var.a, ro2Var.b, ro2Var.c, new Bundle(ro2Var.d), false, ro2Var.e, ro2Var.g);
                }
                bs5Var.c(ro2Var);
            }
        }
        this.x = ro2.f(bs5Var.f());
        boolean z = this.n;
        Bundle bundle = this.w;
        boolean z2 = true;
        if (!z || ((ikVar = this.o) != null && ikVar.e.get())) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !ro2.b(2, this.x));
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !ro2.b(3, this.x));
            return;
        }
        bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.x.isEmpty() || ro2.b(2, this.x)) ? false : false);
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
        ((d17) this.p.b).a.setExtras(bundle);
    }

    @Override
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(ul8 ul8Var) {
        m0(new h27(this, ul8Var, (byte) 1));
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
        g0(2, new z17(this, (byte) 7), ((d17) this.p.b).c(), true);
    }

    @Override
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}
