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
public final class sb7 extends fa7 {
    public static final int B;
    public vw8 A;
    public final ta7 g;
    public final pu h;
    public final pu i;
    public final ab7 j;
    public final g4a k;
    public final s90 l;
    public final c1 m;
    public final boolean n;
    public final ul o;
    public final sa7 p;
    public final tl q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public s90 u;
    public byte v;
    public final Bundle w;
    public t06 x;
    public t06 y;
    public wra z;

    static {
        int i;
        if (Build.VERSION.SDK_INT >= 31) {
            i = 33554432;
        } else {
            i = 0;
        }
        B = i;
    }

    public sb7(defpackage.ab7 r14, android.net.Uri r15, android.os.Handler r16, android.os.Bundle r17, defpackage.tq9 r18, defpackage.tq9 r19, defpackage.wra r20, defpackage.vw8 r21, android.os.Bundle r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sb7.<init>(ab7, android.net.Uri, android.os.Handler, android.os.Bundle, tq9, tq9, wra, vw8, android.os.Bundle):void");
    }

    public static l67 e0(String str, Uri uri, String str2, Bundle bundle) {
        y57 y57Var = new y57();
        if (str == null) {
            str = "";
        }
        y57Var.b = str;
        t63 t63Var = new t63((byte) 22, false);
        t63Var.b = uri;
        t63Var.c = str2;
        t63Var.d = bundle;
        y57Var.m = new h67(t63Var);
        return y57Var.a();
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
    public final void E(t57 t57Var) {
        if (t57Var == null) {
            return;
        }
        g0(20, new jb7(this, t57Var, (byte) 1), ((ia7) this.p.b).c(), true);
    }

    @Override
    public final void F() {
        g0(11, new eb7(this, (byte) 4), ((ia7) this.p.b).c(), true);
    }

    @Override
    public final void G(long j) {
        g0(5, new db7(this, j, (byte) 1), ((ia7) this.p.b).c(), true);
    }

    @Override
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new rb7() {
            @Override
            public final void a(z97 z97Var) {
                ab7 ab7Var = sb7.this.j;
                ab7Var.t();
                ab7Var.t.e(f);
            }
        }, ((ia7) this.p.b).c(), true);
    }

    @Override
    public final void K(kk9 kk9Var) {
        L(kk9Var);
    }

    @Override
    public final void L(kk9 kk9Var) {
        ik9 c = kf6.c(kk9Var);
        if (c == null) {
            rmf.g("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + kk9Var);
            return;
        }
        h0(null, 40010, new eb7(this, c), ((ia7) this.p.b).c());
    }

    @Override
    public final void M(int i) {
        g0(15, new gb7(this, i, (byte) 0), ((ia7) this.p.b).c(), true);
    }

    @Override
    public final void P(int i) {
        g0(14, new gb7(this, i, (byte) 1), ((ia7) this.p.b).c(), true);
    }

    @Override
    public final void S() {
        ab7 ab7Var = this.j;
        ab7Var.t();
        boolean m0 = ab7Var.t.m0(9);
        sa7 sa7Var = this.p;
        if (m0) {
            g0(9, new eb7(this, (byte) 10), ((ia7) sa7Var.b).c(), true);
        } else {
            g0(8, new eb7(this, (byte) 11), ((ia7) sa7Var.b).c(), true);
        }
    }

    @Override
    public final void V() {
        ab7 ab7Var = this.j;
        ab7Var.t();
        boolean m0 = ab7Var.t.m0(7);
        sa7 sa7Var = this.p;
        if (m0) {
            g0(7, new eb7(this, (byte) 2), ((ia7) sa7Var.b).c(), true);
        } else {
            g0(6, new eb7(this, (byte) 3), ((ia7) sa7Var.b).c(), true);
        }
    }

    @Override
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new db7(this, j, (byte) 0), ((ia7) this.p.b).c(), true);
    }

    @Override
    public final void b0() {
        g0(3, new eb7(this, (byte) 8), ((ia7) this.p.b).c(), true);
    }

    @Override
    public final void c(t57 t57Var) {
        if (t57Var != null) {
            g0(20, new fb7(this, t57Var, -1), ((ia7) this.p.b).c(), false);
        }
    }

    @Override
    public final void d(t57 t57Var, int i) {
        if (t57Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new fb7(this, t57Var, i), ((ia7) this.p.b).c(), false);
            }
        }
    }

    @Override
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") && resultReceiver != null) {
            ysa ysaVar = this.j.j;
            ysaVar.getClass();
            Bundle bundle2 = new Bundle();
            zsa zsaVar = ysaVar.a;
            bundle2.putInt(ysa.b, 0);
            String str2 = ysa.c;
            Bundle bundle3 = new Bundle();
            bundle3.putInt(zsa.f, zsaVar.a);
            bundle3.putInt(zsa.g, 0);
            bundle3.putInt(zsa.h, 1011001300);
            bundle3.putString(zsa.i, zsaVar.b);
            bundle3.putString(zsa.j, "");
            bundle3.putBinder(zsa.l, zsaVar.c);
            bundle3.putParcelable(zsa.k, null);
            bundle3.putBundle(zsa.m, zsaVar.d);
            bundle3.putInt(zsa.n, 10);
            MediaSession.Token token = zsaVar.e;
            if (token != null) {
                bundle3.putParcelable(zsa.o, token);
            }
            bundle2.putBundle(str2, bundle3);
            resultReceiver.send(0, bundle2);
            return;
        }
        final vra vraVar = new vra(str, Bundle.EMPTY);
        h0(vraVar, 0, new rb7(vraVar, bundle, resultReceiver) {
            public final Bundle b;
            public final ResultReceiver c;

            {
                this.b = bundle;
                this.c = resultReceiver;
            }

            @Override
            public final void a(z97 z97Var) {
                ab7 ab7Var = sb7.this.j;
                if (this.b == null) {
                    Bundle bundle4 = Bundle.EMPTY;
                }
                i06 m = ab7Var.m(z97Var);
                ResultReceiver resultReceiver2 = this.c;
                if (resultReceiver2 != null) {
                    m.b(new dt6(m, resultReceiver2, (byte) 28), cv3.a);
                }
            }
        }, ((ia7) this.p.b).c());
    }

    public final nw8 f0(kx8 kx8Var) {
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
        cd4 U = kx8Var.U();
        if (kx8Var.m0(16) && !kx8Var.P0()) {
            z = true;
        } else {
            z = false;
        }
        if (U == null && !ghe.i0(kx8Var, this.s)) {
            z2 = false;
        } else {
            z2 = true;
        }
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = kf6.a;
            if (kx8Var.U() != null) {
                i = 7;
            } else {
                int h = kx8Var.h();
                if (h != 1) {
                    if (h != 2) {
                        if (h != 3) {
                            if (h == 4) {
                                i = 1;
                            } else {
                                po6.j(ayb.i(h, "Unrecognized State: "));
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
        vw8 a = l1h.a(this.A, kx8Var.q());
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
        nw8 nw8Var = obj;
        if (!this.y.isEmpty() && mr2.b(2, this.x)) {
            j4 &= -17;
        }
        if (!this.y.isEmpty() && mr2.b(3, this.x)) {
            j4 &= -33;
        }
        if (!z) {
            j4 &= -257;
        }
        long j5 = j4;
        long j6 = -1;
        if (kx8Var.m0(17)) {
            int l0 = kx8Var.l0();
            int i8 = kf6.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f2 = kx8Var.k().a;
        if (kx8Var.g() && z) {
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
        l67 S0 = kx8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            kx8Var.j();
            j6 = kx8Var.b0();
            j2 = j6;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            mr2 mr2Var = (mr2) this.x.get(i9);
            vra vraVar = mr2Var.a;
            Bundle bundle2 = mr2Var.d;
            if (vraVar != null) {
                Bundle bundle3 = vraVar.c;
                String str3 = vraVar.b;
                if (mr2Var.f && vraVar.a == 0) {
                    wra wraVar = this.z;
                    if ((vraVar != null && wraVar.a.contains(vraVar)) || (((i5 = mr2Var.b) != -1 && a.a(i5)) || mr2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (!TextUtils.isEmpty(str3)) {
                            po6.j("You must specify a name to build a CustomAction");
                            return nw8Var;
                        }
                        po6.j("You must specify an action to build a CustomAction");
                        return nw8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = kf6.a;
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
            str = nw8Var;
            i3 = 0;
        }
        return new nw8(i2, j2, j6, f, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    @Override
    public final void g(java.lang.String r7, android.os.Bundle r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sb7.g(java.lang.String, android.os.Bundle):void");
    }

    public final void g0(int i, rb7 rb7Var, tb7 tb7Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (tb7Var == null) {
            rmf.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
            return;
        }
        m0(new mq3(this, tb7Var, i, rb7Var, z));
    }

    @Override
    public final void h() {
        g0(12, new eb7(this, (byte) 5), ((ia7) this.p.b).c(), true);
    }

    public final void h0(final vra vraVar, final int i, final rb7 rb7Var, final tb7 tb7Var) {
        if (tb7Var == null) {
            StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
            Object obj = vraVar;
            if (vraVar == null) {
                obj = Integer.valueOf(i);
            }
            sb.append(obj);
            rmf.b("MediaSessionLegacyStub", sb.toString());
            return;
        }
        m0(new Runnable() {
            @Override
            public final void run() {
                final sb7 sb7Var = sb7.this;
                final vra vraVar2 = vraVar;
                final char c = i;
                final rb7 rb7Var2 = rb7Var;
                sb7Var.j0(tb7Var, new rb7() {
                    @Override
                    public final void a(z97 z97Var) {
                        rb7 rb7Var3 = rb7Var2;
                        ta7 ta7Var = sb7.this.g;
                        vra vraVar3 = vraVar2;
                        if (vraVar3 != null) {
                            if (!ta7Var.e0(z97Var, vraVar3)) {
                                return;
                            }
                        } else if (!ta7Var.d0(z97Var, c)) {
                            return;
                        }
                        try {
                            rb7Var3.a(z97Var);
                        } catch (RemoteException e) {
                            rmf.h("MediaSessionLegacyStub", "Exception in " + z97Var, e);
                        }
                    }
                });
            }
        });
    }

    @Override
    public final boolean i(android.content.Intent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sb7.i(android.content.Intent):boolean");
    }

    public final void j0(tb7 tb7Var, rb7 rb7Var) {
        if (this.j.i()) {
            return;
        }
        if (!((ia7) this.p.b).a.isActive()) {
            rmf.g("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + tb7Var.a.b);
            return;
        }
        z97 L = this.g.L(tb7Var);
        if (L != null) {
            c1 c1Var = this.m;
            long j = this.t;
            c1Var.removeMessages(1001, L);
            c1Var.sendMessageDelayed(c1Var.obtainMessage(1001, L), j);
            try {
                rb7Var.a(L);
            } catch (RemoteException e) {
                rmf.h("MediaSessionLegacyStub", "Exception in " + L, e);
            }
        } else if (this.h.containsKey(tb7Var)) {
            List list = (List) this.i.get(tb7Var);
            list.getClass();
            list.add(rb7Var);
        } else {
            pb7 pb7Var = new pb7(tb7Var);
            z97 z97Var = new z97(tb7Var, 0, 0, this.k.Q(tb7Var), pb7Var, Bundle.EMPTY);
            xk6 l = this.j.l(z97Var);
            Future future = (Future) this.h.put(tb7Var, l);
            ArrayList arrayList = new ArrayList();
            arrayList.add(rb7Var);
            this.i.put(tb7Var, arrayList);
            l.b(new z15(l, new t63(this, tb7Var, pb7Var, z97Var), (byte) 0), new ui2(this, (byte) 3));
        }
    }

    @Override
    public final void k() {
        g0(1, new eb7(this, (byte) 12), ((ia7) this.p.b).c(), true);
    }

    public final void k0(final l67 l67Var, final boolean z, final boolean z2) {
        g0(31, new rb7() {
            @Override
            public final void a(z97 z97Var) {
                sb7 sb7Var = sb7.this;
                wta o = sb7Var.j.o(z97Var, t06.u(l67Var), -1, -9223372036854775807L);
                x94 x94Var = new x94(sb7Var, z97Var, z, z2);
                o.b(new z15(o, x94Var, (byte) 0), new ui2(sb7Var, (byte) 3));
            }
        }, ((ia7) this.p.b).c(), false);
    }

    public final boolean l0() {
        ab7 ab7Var = this.j;
        ab7Var.t();
        kx8 kx8Var = ab7Var.t;
        if (this.A.a(17) && kx8Var.q().a(17)) {
            return true;
        }
        return false;
    }

    public final void m0(Runnable runnable) {
        ghe.c0(this.j.l, runnable);
    }

    @Override
    public final void n() {
        g0(1, new eb7(this, (byte) 6), ((ia7) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        ab7 ab7Var = this.j;
        sa7 sa7Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((ia7) sa7Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", ab7Var.b);
                intent.setComponent(componentName);
                ((ia7) sa7Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(ab7Var.f, 0, intent, B));
            }
        }
        tl tlVar = this.q;
        if (tlVar != null) {
            ab7Var.f.unregisterReceiver(tlVar);
        }
        ul ulVar = this.o;
        if (ulVar != null && !ulVar.f.getAndSet(true)) {
            ulVar.c.execute(new sl(ulVar, (byte) 0));
        }
        ia7 ia7Var = (ia7) sa7Var.b;
        MediaSession mediaSession = ia7Var.a;
        ia7Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                rmf.h("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        ia7Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        ul ulVar;
        int i;
        t06 t06Var = this.y;
        wra wraVar = this.z;
        vw8 vw8Var = this.A;
        String str = mr2.h;
        ?? m06Var = new m06(4);
        for (int i2 = 0; i2 < t06Var.size(); i2++) {
            mr2 mr2Var = (mr2) t06Var.get(i2);
            vra vraVar = mr2Var.a;
            if ((vraVar != null && wraVar.a.contains(vraVar)) || ((i = mr2Var.b) != -1 && vw8Var.a(i))) {
                m06Var.c(mr2Var);
            } else {
                if (mr2Var.f) {
                    mr2Var = new mr2(mr2Var.a, mr2Var.b, mr2Var.c, new Bundle(mr2Var.d), false, mr2Var.e, mr2Var.g);
                }
                m06Var.c(mr2Var);
            }
        }
        this.x = mr2.f(m06Var.g());
        boolean z = this.n;
        Bundle bundle = this.w;
        boolean z2 = true;
        if (!z || ((ulVar = this.o) != null && ulVar.e.get())) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !mr2.b(2, this.x));
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !mr2.b(3, this.x));
            return;
        }
        bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.x.isEmpty() || mr2.b(2, this.x)) ? false : false);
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
        ((ia7) this.p.b).a.setExtras(bundle);
    }

    @Override
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(kx8 kx8Var) {
        m0(new mb7(this, kx8Var, (byte) 1));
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
        g0(2, new eb7(this, (byte) 7), ((ia7) this.p.b).c(), true);
    }

    @Override
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}
