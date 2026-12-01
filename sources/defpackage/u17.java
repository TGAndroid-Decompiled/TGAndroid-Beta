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
public final class u17 extends h07 {
    public static final int B;
    public nk8 A;
    public final v07 g;
    public final os h;
    public final os i;
    public final c17 j;
    public final tr9 k;
    public final k70 l;
    public final d1 m;
    public final boolean n;
    public final ak o;
    public final u07 p;
    public final zj q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public k70 u;
    public byte v;
    public final Bundle w;
    public pr5 x;
    public pr5 y;
    public fea z;

    static {
        int i;
        if (Build.VERSION.SDK_INT >= 31) {
            i = 33554432;
        } else {
            i = 0;
        }
        B = i;
    }

    public u17(defpackage.c17 r14, android.net.Uri r15, android.os.Handler r16, android.os.Bundle r17, defpackage.ce9 r18, defpackage.ce9 r19, defpackage.fea r20, defpackage.nk8 r21, android.os.Bundle r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u17.<init>(c17, android.net.Uri, android.os.Handler, android.os.Bundle, ce9, ce9, fea, nk8, android.os.Bundle):void");
    }

    public static jw6 e0(String str, Uri uri, String str2, Bundle bundle) {
        wv6 wv6Var = new wv6();
        if (str == null) {
            str = "";
        }
        wv6Var.a = str;
        vn3 vn3Var = new vn3((byte) 17, false);
        vn3Var.b = uri;
        vn3Var.c = str2;
        vn3Var.d = bundle;
        wv6Var.i = new fw6(vn3Var);
        return wv6Var.a();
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
    public final void E(rv6 rv6Var) {
        if (rv6Var == null) {
            return;
        }
        g0(20, new l17(this, rv6Var, (byte) 1), ((k07) this.p.b).c(), true);
    }

    @Override
    public final void F() {
        g0(11, new g17(this, (byte) 4), ((k07) this.p.b).c(), true);
    }

    @Override
    public final void G(long j) {
        g0(5, new f17(this, j, (byte) 1), ((k07) this.p.b).c(), true);
    }

    @Override
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new t17() {
            @Override
            public final void a(b07 b07Var) {
                c17 c17Var = u17.this.j;
                c17Var.t();
                c17Var.t.e(f);
            }
        }, ((k07) this.p.b).c(), true);
    }

    @Override
    public final void K(k79 k79Var) {
        L(k79Var);
    }

    @Override
    public final void L(k79 k79Var) {
        i79 c = q56.c(k79Var);
        if (c == null) {
            ald.f("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + k79Var);
            return;
        }
        h0(null, 40010, new g17(this, c), ((k07) this.p.b).c());
    }

    @Override
    public final void M(int i) {
        g0(15, new i17(this, i, (byte) 0), ((k07) this.p.b).c(), true);
    }

    @Override
    public final void P(int i) {
        g0(14, new i17(this, i, (byte) 1), ((k07) this.p.b).c(), true);
    }

    @Override
    public final void S() {
        c17 c17Var = this.j;
        c17Var.t();
        boolean m0 = c17Var.t.m0(9);
        u07 u07Var = this.p;
        if (m0) {
            g0(9, new g17(this, (byte) 10), ((k07) u07Var.b).c(), true);
        } else {
            g0(8, new g17(this, (byte) 11), ((k07) u07Var.b).c(), true);
        }
    }

    @Override
    public final void V() {
        c17 c17Var = this.j;
        c17Var.t();
        boolean m0 = c17Var.t.m0(7);
        u07 u07Var = this.p;
        if (m0) {
            g0(7, new g17(this, (byte) 2), ((k07) u07Var.b).c(), true);
        } else {
            g0(6, new g17(this, (byte) 3), ((k07) u07Var.b).c(), true);
        }
    }

    @Override
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new f17(this, j, (byte) 0), ((k07) this.p.b).c(), true);
    }

    @Override
    public final void b0() {
        g0(3, new g17(this, (byte) 8), ((k07) this.p.b).c(), true);
    }

    @Override
    public final void c(rv6 rv6Var) {
        if (rv6Var != null) {
            g0(20, new h17(this, rv6Var, -1), ((k07) this.p.b).c(), false);
        }
    }

    @Override
    public final void d(rv6 rv6Var, int i) {
        if (rv6Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new h17(this, rv6Var, i), ((k07) this.p.b).c(), false);
            }
        }
    }

    @Override
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") && resultReceiver != null) {
            hfa hfaVar = this.j.j;
            hfaVar.getClass();
            Bundle bundle2 = new Bundle();
            ifa ifaVar = hfaVar.a;
            bundle2.putInt(hfa.b, 0);
            String str2 = hfa.c;
            Bundle bundle3 = new Bundle();
            bundle3.putInt(ifa.f, ifaVar.a);
            bundle3.putInt(ifa.g, 0);
            bundle3.putInt(ifa.h, 1011001300);
            bundle3.putString(ifa.i, ifaVar.b);
            bundle3.putString(ifa.j, "");
            bundle3.putBinder(ifa.l, ifaVar.c);
            bundle3.putParcelable(ifa.k, null);
            bundle3.putBundle(ifa.m, ifaVar.d);
            bundle3.putInt(ifa.n, 10);
            MediaSession.Token token = ifaVar.e;
            if (token != null) {
                bundle3.putParcelable(ifa.o, token);
            }
            bundle2.putBundle(str2, bundle3);
            resultReceiver.send(0, bundle2);
            return;
        }
        final eea eeaVar = new eea(str, Bundle.EMPTY);
        h0(eeaVar, 0, new t17(eeaVar, bundle, resultReceiver) {
            public final Bundle b;
            public final ResultReceiver c;

            {
                this.b = bundle;
                this.c = resultReceiver;
            }

            @Override
            public final void a(b07 b07Var) {
                c17 c17Var = u17.this.j;
                if (this.b == null) {
                    Bundle bundle4 = Bundle.EMPTY;
                }
                dr5 m = c17Var.m(b07Var);
                ResultReceiver resultReceiver2 = this.c;
                if (resultReceiver2 != null) {
                    m.b(new tq6(m, resultReceiver2, (byte) 13), tp3.a);
                }
            }
        }, ((k07) this.p.b).c());
    }

    public final gk8 f0(cl8 cl8Var) {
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
        l74 U = cl8Var.U();
        if (cl8Var.m0(16) && !cl8Var.P0()) {
            z = true;
        } else {
            z = false;
        }
        if (U == null && !jhc.d0(cl8Var, this.s)) {
            z2 = false;
        } else {
            z2 = true;
        }
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = q56.a;
            if (cl8Var.U() != null) {
                i = 7;
            } else {
                int h = cl8Var.h();
                if (h != 1) {
                    if (h != 2) {
                        if (h != 3) {
                            if (h == 4) {
                                i = 1;
                            } else {
                                ue6.j(mm9.j(h, "Unrecognized State: "));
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
        nk8 a = lze.a(this.A, cl8Var.q());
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
        gk8 gk8Var = obj;
        if (!this.y.isEmpty() && eo2.b(2, this.x)) {
            j4 &= -17;
        }
        if (!this.y.isEmpty() && eo2.b(3, this.x)) {
            j4 &= -33;
        }
        if (!z) {
            j4 &= -257;
        }
        long j5 = j4;
        long j6 = -1;
        if (cl8Var.m0(17)) {
            int l0 = cl8Var.l0();
            int i8 = q56.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f2 = cl8Var.i().a;
        if (cl8Var.g() && z) {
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
        jw6 S0 = cl8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            cl8Var.k();
            j6 = cl8Var.b0();
            j2 = j6;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            eo2 eo2Var = (eo2) this.x.get(i9);
            eea eeaVar = eo2Var.a;
            Bundle bundle2 = eo2Var.d;
            if (eeaVar != null) {
                Bundle bundle3 = eeaVar.c;
                String str3 = eeaVar.b;
                if (eo2Var.f && eeaVar.a == 0) {
                    fea feaVar = this.z;
                    if ((eeaVar != null && feaVar.a.contains(eeaVar)) || (((i5 = eo2Var.b) != -1 && a.a(i5)) || eo2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (!TextUtils.isEmpty(str3)) {
                            ue6.j("You must specify a name to build a CustomAction");
                            return gk8Var;
                        }
                        ue6.j("You must specify an action to build a CustomAction");
                        return gk8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = q56.a;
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
            str = gk8Var;
            i3 = 0;
        }
        return new gk8(i2, j2, j6, f, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    @Override
    public final void g(java.lang.String r7, android.os.Bundle r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u17.g(java.lang.String, android.os.Bundle):void");
    }

    public final void g0(int i, t17 t17Var, v17 v17Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (v17Var == null) {
            ald.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
            return;
        }
        m0(new kl3(this, v17Var, i, t17Var, z));
    }

    @Override
    public final void h() {
        g0(12, new g17(this, (byte) 5), ((k07) this.p.b).c(), true);
    }

    public final void h0(final eea eeaVar, final int i, final t17 t17Var, final v17 v17Var) {
        if (v17Var == null) {
            StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
            Object obj = eeaVar;
            if (eeaVar == null) {
                obj = Integer.valueOf(i);
            }
            sb.append(obj);
            ald.b("MediaSessionLegacyStub", sb.toString());
            return;
        }
        m0(new Runnable() {
            @Override
            public final void run() {
                final u17 u17Var = u17.this;
                final eea eeaVar2 = eeaVar;
                final char c = i;
                final t17 t17Var2 = t17Var;
                u17Var.j0(v17Var, new t17() {
                    @Override
                    public final void a(b07 b07Var) {
                        t17 t17Var3 = t17Var2;
                        v07 v07Var = u17.this.g;
                        eea eeaVar3 = eeaVar2;
                        if (eeaVar3 != null) {
                            if (!v07Var.d0(b07Var, eeaVar3)) {
                                return;
                            }
                        } else if (!v07Var.c0(b07Var, c)) {
                            return;
                        }
                        try {
                            t17Var3.a(b07Var);
                        } catch (RemoteException e) {
                            ald.g("MediaSessionLegacyStub", "Exception in " + b07Var, e);
                        }
                    }
                });
            }
        });
    }

    @Override
    public final boolean i(android.content.Intent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u17.i(android.content.Intent):boolean");
    }

    public final void j0(v17 v17Var, t17 t17Var) {
        if (this.j.i()) {
            return;
        }
        if (!((k07) this.p.b).a.isActive()) {
            ald.f("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + v17Var.a.b);
            return;
        }
        b07 O = this.g.O(v17Var);
        if (O != null) {
            d1 d1Var = this.m;
            long j = this.t;
            d1Var.removeMessages(1001, O);
            d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, O), j);
            try {
                t17Var.a(O);
            } catch (RemoteException e) {
                ald.g("MediaSessionLegacyStub", "Exception in " + O, e);
            }
        } else if (this.h.containsKey(v17Var)) {
            List list = (List) this.i.get(v17Var);
            list.getClass();
            list.add(t17Var);
        } else {
            r17 r17Var = new r17(v17Var);
            b07 b07Var = new b07(v17Var, 0, 0, this.k.B(v17Var), r17Var, Bundle.EMPTY);
            bb6 l = this.j.l(b07Var);
            Future future = (Future) this.h.put(v17Var, l);
            ArrayList arrayList = new ArrayList();
            arrayList.add(t17Var);
            this.i.put(v17Var, arrayList);
            l.b(new wu4(l, new vn3(this, v17Var, r17Var, b07Var), (byte) 0), new sf2(this, (byte) 4));
        }
    }

    @Override
    public final void k() {
        g0(1, new g17(this, (byte) 12), ((k07) this.p.b).c(), true);
    }

    public final void k0(final jw6 jw6Var, final boolean z, final boolean z2) {
        g0(31, new t17() {
            @Override
            public final void a(b07 b07Var) {
                u17 u17Var = u17.this;
                dga o = u17Var.j.o(b07Var, pr5.u(jw6Var), -1, -9223372036854775807L);
                ?? obj = new Object();
                obj.d = u17Var;
                obj.c = b07Var;
                obj.a = z;
                obj.b = z2;
                o.b(new wu4(o, (Object) obj, (byte) 0), new sf2(u17Var, (byte) 4));
            }
        }, ((k07) this.p.b).c(), false);
    }

    public final boolean l0() {
        c17 c17Var = this.j;
        c17Var.t();
        cl8 cl8Var = c17Var.t;
        if (this.A.a(17) && cl8Var.q().a(17)) {
            return true;
        }
        return false;
    }

    public final void m0(Runnable runnable) {
        jhc.X(this.j.l, runnable);
    }

    @Override
    public final void n() {
        g0(1, new g17(this, (byte) 6), ((k07) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        c17 c17Var = this.j;
        u07 u07Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((k07) u07Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", c17Var.b);
                intent.setComponent(componentName);
                ((k07) u07Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(c17Var.f, 0, intent, B));
            }
        }
        zj zjVar = this.q;
        if (zjVar != null) {
            c17Var.f.unregisterReceiver(zjVar);
        }
        ak akVar = this.o;
        if (akVar != null && !akVar.f.getAndSet(true)) {
            akVar.c.execute(new yj(akVar, (byte) 0));
        }
        k07 k07Var = (k07) u07Var.b;
        MediaSession mediaSession = k07Var.a;
        k07Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                ald.g("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        k07Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        ak akVar;
        int i;
        pr5 pr5Var = this.y;
        fea feaVar = this.z;
        nk8 nk8Var = this.A;
        String str = eo2.h;
        ?? hr5Var = new hr5(4);
        for (int i2 = 0; i2 < pr5Var.size(); i2++) {
            eo2 eo2Var = (eo2) pr5Var.get(i2);
            eea eeaVar = eo2Var.a;
            if ((eeaVar != null && feaVar.a.contains(eeaVar)) || ((i = eo2Var.b) != -1 && nk8Var.a(i))) {
                hr5Var.c(eo2Var);
            } else {
                if (eo2Var.f) {
                    eo2Var = new eo2(eo2Var.a, eo2Var.b, eo2Var.c, new Bundle(eo2Var.d), false, eo2Var.e, eo2Var.g);
                }
                hr5Var.c(eo2Var);
            }
        }
        this.x = eo2.f(hr5Var.f());
        boolean z = this.n;
        Bundle bundle = this.w;
        boolean z2 = true;
        if (!z || ((akVar = this.o) != null && akVar.e.get())) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !eo2.b(2, this.x));
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !eo2.b(3, this.x));
            return;
        }
        bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.x.isEmpty() || eo2.b(2, this.x)) ? false : false);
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
        ((k07) this.p.b).a.setExtras(bundle);
    }

    @Override
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(cl8 cl8Var) {
        m0(new o17(this, cl8Var, (byte) 1));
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
        g0(2, new g17(this, (byte) 7), ((k07) this.p.b).c(), true);
    }

    @Override
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}
