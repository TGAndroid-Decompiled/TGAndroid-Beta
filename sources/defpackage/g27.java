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
public final class g27 extends r07 {
    public static final int B;
    public jl8 A;
    public final oh2 g;
    public final cu h;
    public final cu i;
    public final n17 j;
    public final tq9 k;
    public final x80 l;
    public final c1 m;
    public final boolean n;
    public final jl o;
    public final e17 p;
    public final il q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public x80 u;
    public byte v;
    public final Bundle w;
    public vr5 x;
    public vr5 y;
    public ada z;

    static {
        int i;
        if (Build.VERSION.SDK_INT >= 31) {
            i = 33554432;
        } else {
            i = 0;
        }
        B = i;
    }

    public g27(defpackage.n17 r14, android.net.Uri r15, android.os.Handler r16, android.os.Bundle r17, defpackage.wd9 r18, defpackage.wd9 r19, defpackage.ada r20, defpackage.jl8 r21, android.os.Bundle r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g27.<init>(n17, android.net.Uri, android.os.Handler, android.os.Bundle, wd9, wd9, ada, jl8, android.os.Bundle):void");
    }

    public static ww6 e0(String str, Uri uri, String str2, Bundle bundle) {
        kw6 kw6Var = new kw6();
        if (str == null) {
            str = "";
        }
        kw6Var.b = str;
        oh2 oh2Var = new oh2((byte) 29, false);
        oh2Var.b = uri;
        oh2Var.c = str2;
        oh2Var.d = bundle;
        kw6Var.m = new tw6(oh2Var);
        return kw6Var.a();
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
    public final void E(fw6 fw6Var) {
        if (fw6Var == null) {
            return;
        }
        g0(20, new w17(this, fw6Var, (byte) 1), ((u07) this.p.b).c(), true);
    }

    @Override
    public final void F() {
        g0(11, new r17(this, (byte) 4), ((u07) this.p.b).c(), true);
    }

    @Override
    public final void G(long j) {
        g0(5, new q17(this, j, (byte) 1), ((u07) this.p.b).c(), true);
    }

    @Override
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new f27() {
            @Override
            public final void a(l07 l07Var) {
                n17 n17Var = g27.this.j;
                n17Var.t();
                n17Var.t.c(f);
            }
        }, ((u07) this.p.b).c(), true);
    }

    @Override
    public final void K(u79 u79Var) {
        L(u79Var);
    }

    @Override
    public final void L(u79 u79Var) {
        s79 c = b66.c(u79Var);
        if (c == null) {
            log.g("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + u79Var);
            return;
        }
        h0(null, 40010, new r17(this, c), ((u07) this.p.b).c());
    }

    @Override
    public final void M(int i) {
        g0(15, new t17(this, i, (byte) 0), ((u07) this.p.b).c(), true);
    }

    @Override
    public final void P(int i) {
        g0(14, new t17(this, i, (byte) 1), ((u07) this.p.b).c(), true);
    }

    @Override
    public final void S() {
        n17 n17Var = this.j;
        n17Var.t();
        boolean m0 = n17Var.t.m0(9);
        e17 e17Var = this.p;
        if (m0) {
            g0(9, new r17(this, (byte) 10), ((u07) e17Var.b).c(), true);
        } else {
            g0(8, new r17(this, (byte) 11), ((u07) e17Var.b).c(), true);
        }
    }

    @Override
    public final void V() {
        n17 n17Var = this.j;
        n17Var.t();
        boolean m0 = n17Var.t.m0(7);
        e17 e17Var = this.p;
        if (m0) {
            g0(7, new r17(this, (byte) 2), ((u07) e17Var.b).c(), true);
        } else {
            g0(6, new r17(this, (byte) 3), ((u07) e17Var.b).c(), true);
        }
    }

    @Override
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new q17(this, j, (byte) 0), ((u07) this.p.b).c(), true);
    }

    @Override
    public final void b0() {
        g0(3, new r17(this, (byte) 8), ((u07) this.p.b).c(), true);
    }

    @Override
    public final void c(fw6 fw6Var) {
        if (fw6Var != null) {
            g0(20, new s17(this, fw6Var, -1), ((u07) this.p.b).c(), false);
        }
    }

    @Override
    public final void d(fw6 fw6Var, int i) {
        if (fw6Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new s17(this, fw6Var, i), ((u07) this.p.b).c(), false);
            }
        }
    }

    @Override
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") && resultReceiver != null) {
            cea ceaVar = this.j.j;
            ceaVar.getClass();
            Bundle bundle2 = new Bundle();
            dea deaVar = ceaVar.a;
            bundle2.putInt(cea.b, 0);
            String str2 = cea.c;
            Bundle bundle3 = new Bundle();
            bundle3.putInt(dea.f, deaVar.a);
            bundle3.putInt(dea.g, 0);
            bundle3.putInt(dea.h, 1011001300);
            bundle3.putString(dea.i, deaVar.b);
            bundle3.putString(dea.j, "");
            bundle3.putBinder(dea.l, deaVar.c);
            bundle3.putParcelable(dea.k, null);
            bundle3.putBundle(dea.m, deaVar.d);
            bundle3.putInt(dea.n, 10);
            MediaSession.Token token = deaVar.e;
            if (token != null) {
                bundle3.putParcelable(dea.o, token);
            }
            bundle2.putBundle(str2, bundle3);
            resultReceiver.send(0, bundle2);
            return;
        }
        final zca zcaVar = new zca(str, Bundle.EMPTY);
        h0(zcaVar, 0, new f27(zcaVar, bundle, resultReceiver) {
            public final Bundle b;
            public final ResultReceiver c;

            {
                this.b = bundle;
                this.c = resultReceiver;
            }

            @Override
            public final void a(l07 l07Var) {
                n17 n17Var = g27.this.j;
                if (this.b == null) {
                    Bundle bundle4 = Bundle.EMPTY;
                }
                lr5 m = n17Var.m(l07Var);
                ResultReceiver resultReceiver2 = this.c;
                if (resultReceiver2 != null) {
                    m.b(new a27(m, resultReceiver2, (byte) 0), mq3.a);
                }
            }
        }, ((u07) this.p.b).c());
    }

    public final bl8 f0(yl8 yl8Var) {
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
        n74 U = yl8Var.U();
        if (yl8Var.m0(16) && !yl8Var.P0()) {
            z = true;
        } else {
            z = false;
        }
        if (U == null && !pjf.i0(yl8Var, this.s)) {
            z2 = false;
        } else {
            z2 = true;
        }
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = b66.a;
            if (yl8Var.U() != null) {
                i = 7;
            } else {
                int h = yl8Var.h();
                if (h != 1) {
                    if (h != 2) {
                        if (h != 3) {
                            if (h == 4) {
                                i = 1;
                            } else {
                                qf6.j(loa.k(h, "Unrecognized State: "));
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
        jl8 a = z3i.a(this.A, yl8Var.q());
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
        bl8 bl8Var = obj;
        if (!this.y.isEmpty() && kn2.b(2, this.x)) {
            j4 &= -17;
        }
        if (!this.y.isEmpty() && kn2.b(3, this.x)) {
            j4 &= -33;
        }
        if (!z) {
            j4 &= -257;
        }
        long j5 = j4;
        long j6 = -1;
        if (yl8Var.m0(17)) {
            int l0 = yl8Var.l0();
            int i8 = b66.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f2 = yl8Var.j().a;
        if (yl8Var.g() && z) {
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
        ww6 S0 = yl8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            yl8Var.k();
            j6 = yl8Var.b0();
            j2 = j6;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            kn2 kn2Var = (kn2) this.x.get(i9);
            zca zcaVar = kn2Var.a;
            Bundle bundle2 = kn2Var.d;
            if (zcaVar != null) {
                Bundle bundle3 = zcaVar.c;
                String str3 = zcaVar.b;
                if (kn2Var.f && zcaVar.a == 0) {
                    ada adaVar = this.z;
                    if ((zcaVar != null && adaVar.a.contains(zcaVar)) || (((i5 = kn2Var.b) != -1 && a.a(i5)) || kn2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (!TextUtils.isEmpty(str3)) {
                            qf6.j("You must specify a name to build a CustomAction");
                            return bl8Var;
                        }
                        qf6.j("You must specify an action to build a CustomAction");
                        return bl8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = b66.a;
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
            str = bl8Var;
            i3 = 0;
        }
        return new bl8(i2, j2, j6, f, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    @Override
    public final void g(java.lang.String r7, android.os.Bundle r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g27.g(java.lang.String, android.os.Bundle):void");
    }

    public final void g0(int i, f27 f27Var, h27 h27Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (h27Var == null) {
            log.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
            return;
        }
        m0(new wl3(this, h27Var, i, f27Var, z));
    }

    @Override
    public final void h() {
        g0(12, new r17(this, (byte) 5), ((u07) this.p.b).c(), true);
    }

    public final void h0(final zca zcaVar, final int i, final f27 f27Var, final h27 h27Var) {
        if (h27Var == null) {
            StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
            Object obj = zcaVar;
            if (zcaVar == null) {
                obj = Integer.valueOf(i);
            }
            sb.append(obj);
            log.b("MediaSessionLegacyStub", sb.toString());
            return;
        }
        m0(new Runnable() {
            @Override
            public final void run() {
                final g27 g27Var = g27.this;
                final zca zcaVar2 = zcaVar;
                final char c = i;
                final f27 f27Var2 = f27Var;
                g27Var.j0(h27Var, new f27() {
                    @Override
                    public final void a(l07 l07Var) {
                        f27 f27Var3 = f27Var2;
                        oh2 oh2Var = g27.this.g;
                        zca zcaVar3 = zcaVar2;
                        if (zcaVar3 != null) {
                            if (!oh2Var.E(l07Var, zcaVar3)) {
                                return;
                            }
                        } else if (!oh2Var.D(l07Var, c)) {
                            return;
                        }
                        try {
                            f27Var3.a(l07Var);
                        } catch (RemoteException e) {
                            log.h("MediaSessionLegacyStub", "Exception in " + l07Var, e);
                        }
                    }
                });
            }
        });
    }

    @Override
    public final boolean i(android.content.Intent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g27.i(android.content.Intent):boolean");
    }

    public final void j0(h27 h27Var, f27 f27Var) {
        if (this.j.i()) {
            return;
        }
        if (!((u07) this.p.b).a.isActive()) {
            log.g("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + h27Var.a.b);
            return;
        }
        l07 u = this.g.u(h27Var);
        if (u != null) {
            c1 c1Var = this.m;
            long j = this.t;
            c1Var.removeMessages(1001, u);
            c1Var.sendMessageDelayed(c1Var.obtainMessage(1001, u), j);
            try {
                f27Var.a(u);
            } catch (RemoteException e) {
                log.h("MediaSessionLegacyStub", "Exception in " + u, e);
            }
        } else if (this.h.containsKey(h27Var)) {
            List list = (List) this.i.get(h27Var);
            list.getClass();
            list.add(f27Var);
        } else {
            e27 e27Var = new e27(h27Var);
            l07 l07Var = new l07(h27Var, 0, 0, this.k.j0(h27Var), e27Var, Bundle.EMPTY);
            ib6 l = this.j.l(l07Var);
            Future future = (Future) this.h.put(h27Var, l);
            ArrayList arrayList = new ArrayList();
            arrayList.add(f27Var);
            this.i.put(h27Var, arrayList);
            l.b(new kv4(l, new c27(this, h27Var, e27Var, l07Var), (byte) 0), new xe2(this, (byte) 3));
        }
    }

    @Override
    public final void k() {
        g0(1, new r17(this, (byte) 12), ((u07) this.p.b).c(), true);
    }

    public final void k0(final ww6 ww6Var, final boolean z, final boolean z2) {
        g0(31, new f27() {
            @Override
            public final void a(l07 l07Var) {
                g27 g27Var = g27.this;
                wea o = g27Var.j.o(l07Var, vr5.u(ww6Var), -1, -9223372036854775807L);
                k44 k44Var = new k44(g27Var, l07Var, z, z2);
                o.b(new kv4(o, k44Var, (byte) 0), new xe2(g27Var, (byte) 3));
            }
        }, ((u07) this.p.b).c(), false);
    }

    public final boolean l0() {
        n17 n17Var = this.j;
        n17Var.t();
        yl8 yl8Var = n17Var.t;
        if (this.A.a(17) && yl8Var.q().a(17)) {
            return true;
        }
        return false;
    }

    public final void m0(Runnable runnable) {
        pjf.c0(this.j.l, runnable);
    }

    @Override
    public final void n() {
        g0(1, new r17(this, (byte) 6), ((u07) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        n17 n17Var = this.j;
        e17 e17Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((u07) e17Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", n17Var.b);
                intent.setComponent(componentName);
                ((u07) e17Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(n17Var.f, 0, intent, B));
            }
        }
        il ilVar = this.q;
        if (ilVar != null) {
            n17Var.f.unregisterReceiver(ilVar);
        }
        jl jlVar = this.o;
        if (jlVar != null && !jlVar.f.getAndSet(true)) {
            jlVar.c.execute(new hl(jlVar, (byte) 0));
        }
        u07 u07Var = (u07) e17Var.b;
        MediaSession mediaSession = u07Var.a;
        u07Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                log.h("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        u07Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        jl jlVar;
        int i;
        vr5 vr5Var = this.y;
        ada adaVar = this.z;
        jl8 jl8Var = this.A;
        String str = kn2.h;
        ?? pr5Var = new pr5(4);
        for (int i2 = 0; i2 < vr5Var.size(); i2++) {
            kn2 kn2Var = (kn2) vr5Var.get(i2);
            zca zcaVar = kn2Var.a;
            if ((zcaVar != null && adaVar.a.contains(zcaVar)) || ((i = kn2Var.b) != -1 && jl8Var.a(i))) {
                pr5Var.c(kn2Var);
            } else {
                if (kn2Var.f) {
                    kn2Var = new kn2(kn2Var.a, kn2Var.b, kn2Var.c, new Bundle(kn2Var.d), false, kn2Var.e, kn2Var.g);
                }
                pr5Var.c(kn2Var);
            }
        }
        this.x = kn2.f(pr5Var.g());
        boolean z = this.n;
        Bundle bundle = this.w;
        boolean z2 = true;
        if (!z || ((jlVar = this.o) != null && jlVar.e.get())) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !kn2.b(2, this.x));
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !kn2.b(3, this.x));
            return;
        }
        bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.x.isEmpty() || kn2.b(2, this.x)) ? false : false);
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
        ((u07) this.p.b).a.setExtras(bundle);
    }

    @Override
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(yl8 yl8Var) {
        m0(new z17(this, yl8Var, (byte) 1));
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
        g0(2, new r17(this, (byte) 7), ((u07) this.p.b).c(), true);
    }

    @Override
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}
