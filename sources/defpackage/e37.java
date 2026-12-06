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
public final class e37 extends r17 {
    public static final int B;
    public tm8 A;
    public final f27 g;
    public final ht h;
    public final ht i;
    public final m27 j;
    public final bu9 k;
    public final d80 l;
    public final d1 m;
    public final boolean n;
    public final pk o;
    public final e27 p;
    public final ok q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public d80 u;
    public byte v;
    public final Bundle w;
    public ys5 x;
    public ys5 y;
    public nga z;

    static {
        int i;
        if (Build.VERSION.SDK_INT >= 31) {
            i = 33554432;
        } else {
            i = 0;
        }
        B = i;
    }

    public e37(defpackage.m27 r14, android.net.Uri r15, android.os.Handler r16, android.os.Bundle r17, defpackage.ig9 r18, defpackage.ig9 r19, defpackage.nga r20, defpackage.tm8 r21, android.os.Bundle r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e37.<init>(m27, android.net.Uri, android.os.Handler, android.os.Bundle, ig9, ig9, nga, tm8, android.os.Bundle):void");
    }

    public static tx6 e0(String str, Uri uri, String str2, Bundle bundle) {
        gx6 gx6Var = new gx6();
        if (str == null) {
            str = "";
        }
        gx6Var.a = str;
        uo3 uo3Var = new uo3((byte) 17, false);
        uo3Var.b = uri;
        uo3Var.c = str2;
        uo3Var.d = bundle;
        gx6Var.i = new px6(uo3Var);
        return gx6Var.a();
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
    public final void E(bx6 bx6Var) {
        if (bx6Var == null) {
            return;
        }
        g0(20, new v27(this, bx6Var, (byte) 1), ((u17) this.p.b).c(), true);
    }

    @Override
    public final void F() {
        g0(11, new q27(this, (byte) 4), ((u17) this.p.b).c(), true);
    }

    @Override
    public final void G(long j) {
        g0(5, new p27(this, j, (byte) 1), ((u17) this.p.b).c(), true);
    }

    @Override
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new d37() {
            @Override
            public final void a(l17 l17Var) {
                m27 m27Var = e37.this.j;
                m27Var.t();
                m27Var.t.d(f);
            }
        }, ((u17) this.p.b).c(), true);
    }

    @Override
    public final void K(w99 w99Var) {
        L(w99Var);
    }

    @Override
    public final void L(w99 w99Var) {
        u99 c = z66.c(w99Var);
        if (c == null) {
            vnd.f("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + w99Var);
            return;
        }
        h0(null, 40010, new q27(this, c), ((u17) this.p.b).c());
    }

    @Override
    public final void M(int i) {
        g0(15, new s27(this, i, (byte) 0), ((u17) this.p.b).c(), true);
    }

    @Override
    public final void P(int i) {
        g0(14, new s27(this, i, (byte) 1), ((u17) this.p.b).c(), true);
    }

    @Override
    public final void S() {
        m27 m27Var = this.j;
        m27Var.t();
        boolean m0 = m27Var.t.m0(9);
        e27 e27Var = this.p;
        if (m0) {
            g0(9, new q27(this, (byte) 10), ((u17) e27Var.b).c(), true);
        } else {
            g0(8, new q27(this, (byte) 11), ((u17) e27Var.b).c(), true);
        }
    }

    @Override
    public final void V() {
        m27 m27Var = this.j;
        m27Var.t();
        boolean m0 = m27Var.t.m0(7);
        e27 e27Var = this.p;
        if (m0) {
            g0(7, new q27(this, (byte) 2), ((u17) e27Var.b).c(), true);
        } else {
            g0(6, new q27(this, (byte) 3), ((u17) e27Var.b).c(), true);
        }
    }

    @Override
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new p27(this, j, (byte) 0), ((u17) this.p.b).c(), true);
    }

    @Override
    public final void b0() {
        g0(3, new q27(this, (byte) 8), ((u17) this.p.b).c(), true);
    }

    @Override
    public final void c(bx6 bx6Var) {
        if (bx6Var != null) {
            g0(20, new r27(this, bx6Var, -1), ((u17) this.p.b).c(), false);
        }
    }

    @Override
    public final void d(bx6 bx6Var, int i) {
        if (bx6Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new r27(this, bx6Var, i), ((u17) this.p.b).c(), false);
            }
        }
    }

    @Override
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") && resultReceiver != null) {
            pha phaVar = this.j.j;
            phaVar.getClass();
            Bundle bundle2 = new Bundle();
            qha qhaVar = phaVar.a;
            bundle2.putInt(pha.b, 0);
            String str2 = pha.c;
            Bundle bundle3 = new Bundle();
            bundle3.putInt(qha.f, qhaVar.a);
            bundle3.putInt(qha.g, 0);
            bundle3.putInt(qha.h, 1011001300);
            bundle3.putString(qha.i, qhaVar.b);
            bundle3.putString(qha.j, "");
            bundle3.putBinder(qha.l, qhaVar.c);
            bundle3.putParcelable(qha.k, null);
            bundle3.putBundle(qha.m, qhaVar.d);
            bundle3.putInt(qha.n, 10);
            MediaSession.Token token = qhaVar.e;
            if (token != null) {
                bundle3.putParcelable(qha.o, token);
            }
            bundle2.putBundle(str2, bundle3);
            resultReceiver.send(0, bundle2);
            return;
        }
        final mga mgaVar = new mga(str, Bundle.EMPTY);
        h0(mgaVar, 0, new d37(mgaVar, bundle, resultReceiver) {
            public final Bundle b;
            public final ResultReceiver c;

            {
                this.b = bundle;
                this.c = resultReceiver;
            }

            @Override
            public final void a(l17 l17Var) {
                m27 m27Var = e37.this.j;
                if (this.b == null) {
                    Bundle bundle4 = Bundle.EMPTY;
                }
                ms5 m = m27Var.m(l17Var);
                ResultReceiver resultReceiver2 = this.c;
                if (resultReceiver2 != null) {
                    m.b(new qq6(m, resultReceiver2, (byte) 15), tq3.a);
                }
            }
        }, ((u17) this.p.b).c());
    }

    public final mm8 f0(in8 in8Var) {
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
        j84 U = in8Var.U();
        if (in8Var.m0(16) && !in8Var.P0()) {
            z = true;
        } else {
            z = false;
        }
        if (U == null && !dkc.d0(in8Var, this.s)) {
            z2 = false;
        } else {
            z2 = true;
        }
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = z66.a;
            if (in8Var.U() != null) {
                i = 7;
            } else {
                int h = in8Var.h();
                if (h != 1) {
                    if (h != 2) {
                        if (h != 3) {
                            if (h == 4) {
                                i = 1;
                            } else {
                                eg6.i(to9.k(h, "Unrecognized State: "));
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
        tm8 a = e2f.a(this.A, in8Var.q());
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
        mm8 mm8Var = obj;
        if (!this.y.isEmpty() && wo2.b(2, this.x)) {
            j4 &= -17;
        }
        if (!this.y.isEmpty() && wo2.b(3, this.x)) {
            j4 &= -33;
        }
        if (!z) {
            j4 &= -257;
        }
        long j5 = j4;
        long j6 = -1;
        if (in8Var.m0(17)) {
            int l0 = in8Var.l0();
            int i8 = z66.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f2 = in8Var.j().a;
        if (in8Var.g() && z) {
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
        tx6 S0 = in8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            in8Var.k();
            j6 = in8Var.b0();
            j2 = j6;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            wo2 wo2Var = (wo2) this.x.get(i9);
            mga mgaVar = wo2Var.a;
            Bundle bundle2 = wo2Var.d;
            if (mgaVar != null) {
                Bundle bundle3 = mgaVar.c;
                String str3 = mgaVar.b;
                if (wo2Var.f && mgaVar.a == 0) {
                    nga ngaVar = this.z;
                    if ((mgaVar != null && ngaVar.a.contains(mgaVar)) || (((i5 = wo2Var.b) != -1 && a.a(i5)) || wo2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (!TextUtils.isEmpty(str3)) {
                            eg6.i("You must specify a name to build a CustomAction");
                            return mm8Var;
                        }
                        eg6.i("You must specify an action to build a CustomAction");
                        return mm8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = z66.a;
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
            str = mm8Var;
            i3 = 0;
        }
        return new mm8(i2, j2, j6, f, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    @Override
    public final void g(java.lang.String r7, android.os.Bundle r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e37.g(java.lang.String, android.os.Bundle):void");
    }

    public final void g0(int i, d37 d37Var, f37 f37Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (f37Var == null) {
            vnd.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
            return;
        }
        m0(new jm3(this, f37Var, i, d37Var, z));
    }

    @Override
    public final void h() {
        g0(12, new q27(this, (byte) 5), ((u17) this.p.b).c(), true);
    }

    public final void h0(final mga mgaVar, final int i, final d37 d37Var, final f37 f37Var) {
        if (f37Var == null) {
            StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
            Object obj = mgaVar;
            if (mgaVar == null) {
                obj = Integer.valueOf(i);
            }
            sb.append(obj);
            vnd.b("MediaSessionLegacyStub", sb.toString());
            return;
        }
        m0(new Runnable() {
            @Override
            public final void run() {
                final e37 e37Var = e37.this;
                final mga mgaVar2 = mgaVar;
                final char c = i;
                final d37 d37Var2 = d37Var;
                e37Var.j0(f37Var, new d37() {
                    @Override
                    public final void a(l17 l17Var) {
                        d37 d37Var3 = d37Var2;
                        f27 f27Var = e37.this.g;
                        mga mgaVar3 = mgaVar2;
                        if (mgaVar3 != null) {
                            if (!f27Var.c0(l17Var, mgaVar3)) {
                                return;
                            }
                        } else if (!f27Var.b0(l17Var, c)) {
                            return;
                        }
                        try {
                            d37Var3.a(l17Var);
                        } catch (RemoteException e) {
                            vnd.g("MediaSessionLegacyStub", "Exception in " + l17Var, e);
                        }
                    }
                });
            }
        });
    }

    @Override
    public final boolean i(android.content.Intent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e37.i(android.content.Intent):boolean");
    }

    public final void j0(f37 f37Var, d37 d37Var) {
        if (this.j.i()) {
            return;
        }
        if (!((u17) this.p.b).a.isActive()) {
            vnd.f("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + f37Var.a.b);
            return;
        }
        l17 N = this.g.N(f37Var);
        if (N != null) {
            d1 d1Var = this.m;
            long j = this.t;
            d1Var.removeMessages(1001, N);
            d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, N), j);
            try {
                d37Var.a(N);
            } catch (RemoteException e) {
                vnd.g("MediaSessionLegacyStub", "Exception in " + N, e);
            }
        } else if (this.h.containsKey(f37Var)) {
            List list = (List) this.i.get(f37Var);
            list.getClass();
            list.add(d37Var);
        } else {
            b37 b37Var = new b37(f37Var);
            l17 l17Var = new l17(f37Var, 0, 0, this.k.v(f37Var), b37Var, Bundle.EMPTY);
            lc6 l = this.j.l(l17Var);
            Future future = (Future) this.h.put(f37Var, l);
            ArrayList arrayList = new ArrayList();
            arrayList.add(d37Var);
            this.i.put(f37Var, arrayList);
            l.b(new dw4(l, new uo3(this, f37Var, b37Var, l17Var), (byte) 0), new kg2(this, (byte) 4));
        }
    }

    @Override
    public final void k() {
        g0(1, new q27(this, (byte) 12), ((u17) this.p.b).c(), true);
    }

    public final void k0(final tx6 tx6Var, final boolean z, final boolean z2) {
        g0(31, new d37() {
            @Override
            public final void a(l17 l17Var) {
                e37 e37Var = e37.this;
                lia o = e37Var.j.o(l17Var, ys5.u(tx6Var), -1, -9223372036854775807L);
                ?? obj = new Object();
                obj.d = e37Var;
                obj.c = l17Var;
                obj.a = z;
                obj.b = z2;
                o.b(new dw4(o, (Object) obj, (byte) 0), new kg2(e37Var, (byte) 4));
            }
        }, ((u17) this.p.b).c(), false);
    }

    public final boolean l0() {
        m27 m27Var = this.j;
        m27Var.t();
        in8 in8Var = m27Var.t;
        if (this.A.a(17) && in8Var.q().a(17)) {
            return true;
        }
        return false;
    }

    public final void m0(Runnable runnable) {
        dkc.X(this.j.l, runnable);
    }

    @Override
    public final void n() {
        g0(1, new q27(this, (byte) 6), ((u17) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        m27 m27Var = this.j;
        e27 e27Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((u17) e27Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", m27Var.b);
                intent.setComponent(componentName);
                ((u17) e27Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(m27Var.f, 0, intent, B));
            }
        }
        ok okVar = this.q;
        if (okVar != null) {
            m27Var.f.unregisterReceiver(okVar);
        }
        pk pkVar = this.o;
        if (pkVar != null && !pkVar.f.getAndSet(true)) {
            pkVar.c.execute(new nk(pkVar, (byte) 0));
        }
        u17 u17Var = (u17) e27Var.b;
        MediaSession mediaSession = u17Var.a;
        u17Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                vnd.g("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        u17Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        pk pkVar;
        int i;
        ys5 ys5Var = this.y;
        nga ngaVar = this.z;
        tm8 tm8Var = this.A;
        String str = wo2.h;
        ?? qs5Var = new qs5(4);
        for (int i2 = 0; i2 < ys5Var.size(); i2++) {
            wo2 wo2Var = (wo2) ys5Var.get(i2);
            mga mgaVar = wo2Var.a;
            if ((mgaVar != null && ngaVar.a.contains(mgaVar)) || ((i = wo2Var.b) != -1 && tm8Var.a(i))) {
                qs5Var.c(wo2Var);
            } else {
                if (wo2Var.f) {
                    wo2Var = new wo2(wo2Var.a, wo2Var.b, wo2Var.c, new Bundle(wo2Var.d), false, wo2Var.e, wo2Var.g);
                }
                qs5Var.c(wo2Var);
            }
        }
        this.x = wo2.f(qs5Var.f());
        boolean z = this.n;
        Bundle bundle = this.w;
        boolean z2 = true;
        if (!z || ((pkVar = this.o) != null && pkVar.e.get())) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !wo2.b(2, this.x));
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !wo2.b(3, this.x));
            return;
        }
        bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.x.isEmpty() || wo2.b(2, this.x)) ? false : false);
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
        ((u17) this.p.b).a.setExtras(bundle);
    }

    @Override
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(in8 in8Var) {
        m0(new y27(this, in8Var, (byte) 1));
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
        g0(2, new q27(this, (byte) 7), ((u17) this.p.b).c(), true);
    }

    @Override
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}
