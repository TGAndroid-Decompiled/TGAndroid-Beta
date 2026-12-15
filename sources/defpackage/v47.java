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
public final class v47 extends i37 {
    public static final int B;
    public uo8 A;
    public final w37 g;
    public final pt h;
    public final pt i;
    public final e47 j;
    public final zv9 k;
    public final j80 l;
    public final d1 m;
    public final boolean n;
    public final vk o;
    public final v37 p;
    public final uk q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public j80 u;
    public byte v;
    public final Bundle w;
    public zu5 x;
    public zu5 y;
    public oia z;

    static {
        int i;
        if (Build.VERSION.SDK_INT >= 31) {
            i = 33554432;
        } else {
            i = 0;
        }
        B = i;
    }

    public v47(defpackage.e47 r14, android.net.Uri r15, android.os.Handler r16, android.os.Bundle r17, defpackage.ji9 r18, defpackage.ji9 r19, defpackage.oia r20, defpackage.uo8 r21, android.os.Bundle r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v47.<init>(e47, android.net.Uri, android.os.Handler, android.os.Bundle, ji9, ji9, oia, uo8, android.os.Bundle):void");
    }

    public static lz6 e0(String str, Uri uri, String str2, Bundle bundle) {
        yy6 yy6Var = new yy6();
        if (str == null) {
            str = "";
        }
        yy6Var.a = str;
        lp3 lp3Var = new lp3((byte) 17, false);
        lp3Var.b = uri;
        lp3Var.c = str2;
        lp3Var.d = bundle;
        yy6Var.i = new hz6(lp3Var);
        return yy6Var.a();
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
    public final void E(ty6 ty6Var) {
        if (ty6Var == null) {
            return;
        }
        g0(20, new n47(this, ty6Var, (byte) 1), ((l37) this.p.b).c(), true);
    }

    @Override
    public final void F() {
        g0(11, new i47(this, (byte) 4), ((l37) this.p.b).c(), true);
    }

    @Override
    public final void G(long j) {
        g0(5, new h47(this, j, (byte) 1), ((l37) this.p.b).c(), true);
    }

    @Override
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new u47() {
            @Override
            public final void a(b37 b37Var) {
                e47 e47Var = v47.this.j;
                e47Var.t();
                e47Var.t.c(f);
            }
        }, ((l37) this.p.b).c(), true);
    }

    @Override
    public final void K(xb9 xb9Var) {
        L(xb9Var);
    }

    @Override
    public final void L(xb9 xb9Var) {
        vb9 c = d96.c(xb9Var);
        if (c == null) {
            lqd.f("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + xb9Var);
            return;
        }
        h0(null, 40010, new i47(this, c), ((l37) this.p.b).c());
    }

    @Override
    public final void M(int i) {
        g0(15, new k47(this, i, (byte) 0), ((l37) this.p.b).c(), true);
    }

    @Override
    public final void P(int i) {
        g0(14, new k47(this, i, (byte) 1), ((l37) this.p.b).c(), true);
    }

    @Override
    public final void S() {
        e47 e47Var = this.j;
        e47Var.t();
        boolean m0 = e47Var.t.m0(9);
        v37 v37Var = this.p;
        if (m0) {
            g0(9, new i47(this, (byte) 10), ((l37) v37Var.b).c(), true);
        } else {
            g0(8, new i47(this, (byte) 11), ((l37) v37Var.b).c(), true);
        }
    }

    @Override
    public final void V() {
        e47 e47Var = this.j;
        e47Var.t();
        boolean m0 = e47Var.t.m0(7);
        v37 v37Var = this.p;
        if (m0) {
            g0(7, new i47(this, (byte) 2), ((l37) v37Var.b).c(), true);
        } else {
            g0(6, new i47(this, (byte) 3), ((l37) v37Var.b).c(), true);
        }
    }

    @Override
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new h47(this, j, (byte) 0), ((l37) this.p.b).c(), true);
    }

    @Override
    public final void b0() {
        g0(3, new i47(this, (byte) 8), ((l37) this.p.b).c(), true);
    }

    @Override
    public final void c(ty6 ty6Var) {
        if (ty6Var != null) {
            g0(20, new j47(this, ty6Var, -1), ((l37) this.p.b).c(), false);
        }
    }

    @Override
    public final void d(ty6 ty6Var, int i) {
        if (ty6Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new j47(this, ty6Var, i), ((l37) this.p.b).c(), false);
            }
        }
    }

    @Override
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") && resultReceiver != null) {
            rja rjaVar = this.j.j;
            rjaVar.getClass();
            Bundle bundle2 = new Bundle();
            sja sjaVar = rjaVar.a;
            bundle2.putInt(rja.b, 0);
            String str2 = rja.c;
            Bundle bundle3 = new Bundle();
            bundle3.putInt(sja.f, sjaVar.a);
            bundle3.putInt(sja.g, 0);
            bundle3.putInt(sja.h, 1011001300);
            bundle3.putString(sja.i, sjaVar.b);
            bundle3.putString(sja.j, "");
            bundle3.putBinder(sja.l, sjaVar.c);
            bundle3.putParcelable(sja.k, null);
            bundle3.putBundle(sja.m, sjaVar.d);
            bundle3.putInt(sja.n, 10);
            MediaSession.Token token = sjaVar.e;
            if (token != null) {
                bundle3.putParcelable(sja.o, token);
            }
            bundle2.putBundle(str2, bundle3);
            resultReceiver.send(0, bundle2);
            return;
        }
        final nia niaVar = new nia(str, Bundle.EMPTY);
        h0(niaVar, 0, new u47(niaVar, bundle, resultReceiver) {
            public final Bundle b;
            public final ResultReceiver c;

            {
                this.b = bundle;
                this.c = resultReceiver;
            }

            @Override
            public final void a(b37 b37Var) {
                e47 e47Var = v47.this.j;
                if (this.b == null) {
                    Bundle bundle4 = Bundle.EMPTY;
                }
                nu5 m = e47Var.m(b37Var);
                ResultReceiver resultReceiver2 = this.c;
                if (resultReceiver2 != null) {
                    m.b(new oo6(m, resultReceiver2, (byte) 17), mr3.a);
                }
            }
        }, ((l37) this.p.b).c());
    }

    public final no8 f0(jp8 jp8Var) {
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
        d94 U = jp8Var.U();
        if (jp8Var.m0(16) && !jp8Var.P0()) {
            z = true;
        } else {
            z = false;
        }
        if (U == null && !pmc.d0(jp8Var, this.s)) {
            z2 = false;
        } else {
            z2 = true;
        }
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = d96.a;
            if (jp8Var.U() != null) {
                i = 7;
            } else {
                int h = jp8Var.h();
                if (h != 1) {
                    if (h != 2) {
                        if (h != 3) {
                            if (h == 4) {
                                i = 1;
                            } else {
                                hi6.j(qs9.j(h, "Unrecognized State: "));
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
        uo8 a = y4f.a(this.A, jp8Var.q());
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
        no8 no8Var = obj;
        if (!this.y.isEmpty() && np2.b(2, this.x)) {
            j4 &= -17;
        }
        if (!this.y.isEmpty() && np2.b(3, this.x)) {
            j4 &= -33;
        }
        if (!z) {
            j4 &= -257;
        }
        long j5 = j4;
        long j6 = -1;
        if (jp8Var.m0(17)) {
            int l0 = jp8Var.l0();
            int i8 = d96.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f2 = jp8Var.e().a;
        if (jp8Var.k() && z) {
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
        lz6 S0 = jp8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            jp8Var.n();
            j6 = jp8Var.b0();
            j2 = j6;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            np2 np2Var = (np2) this.x.get(i9);
            nia niaVar = np2Var.a;
            Bundle bundle2 = np2Var.d;
            if (niaVar != null) {
                Bundle bundle3 = niaVar.c;
                String str3 = niaVar.b;
                if (np2Var.f && niaVar.a == 0) {
                    oia oiaVar = this.z;
                    if ((niaVar != null && oiaVar.a.contains(niaVar)) || (((i5 = np2Var.b) != -1 && a.a(i5)) || np2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (!TextUtils.isEmpty(str3)) {
                            hi6.j("You must specify a name to build a CustomAction");
                            return no8Var;
                        }
                        hi6.j("You must specify an action to build a CustomAction");
                        return no8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = d96.a;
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
            str = no8Var;
            i3 = 0;
        }
        return new no8(i2, j2, j6, f, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    @Override
    public final void g(java.lang.String r7, android.os.Bundle r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v47.g(java.lang.String, android.os.Bundle):void");
    }

    public final void g0(int i, u47 u47Var, w47 w47Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (w47Var == null) {
            lqd.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
            return;
        }
        m0(new zm3(this, w47Var, i, u47Var, z));
    }

    @Override
    public final void h() {
        g0(12, new i47(this, (byte) 5), ((l37) this.p.b).c(), true);
    }

    public final void h0(final nia niaVar, final int i, final u47 u47Var, final w47 w47Var) {
        if (w47Var == null) {
            StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
            Object obj = niaVar;
            if (niaVar == null) {
                obj = Integer.valueOf(i);
            }
            sb.append(obj);
            lqd.b("MediaSessionLegacyStub", sb.toString());
            return;
        }
        m0(new Runnable() {
            @Override
            public final void run() {
                final v47 v47Var = v47.this;
                final nia niaVar2 = niaVar;
                final char c = i;
                final u47 u47Var2 = u47Var;
                v47Var.j0(w47Var, new u47() {
                    @Override
                    public final void a(b37 b37Var) {
                        u47 u47Var3 = u47Var2;
                        w37 w37Var = v47.this.g;
                        nia niaVar3 = niaVar2;
                        if (niaVar3 != null) {
                            if (!w37Var.b0(b37Var, niaVar3)) {
                                return;
                            }
                        } else if (!w37Var.a0(b37Var, c)) {
                            return;
                        }
                        try {
                            u47Var3.a(b37Var);
                        } catch (RemoteException e) {
                            lqd.g("MediaSessionLegacyStub", "Exception in " + b37Var, e);
                        }
                    }
                });
            }
        });
    }

    @Override
    public final boolean i(android.content.Intent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v47.i(android.content.Intent):boolean");
    }

    public final void j0(w47 w47Var, u47 u47Var) {
        if (this.j.i()) {
            return;
        }
        if (!((l37) this.p.b).a.isActive()) {
            lqd.f("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + w47Var.a.b);
            return;
        }
        b37 M = this.g.M(w47Var);
        if (M != null) {
            d1 d1Var = this.m;
            long j = this.t;
            d1Var.removeMessages(1001, M);
            d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, M), j);
            try {
                u47Var.a(M);
            } catch (RemoteException e) {
                lqd.g("MediaSessionLegacyStub", "Exception in " + M, e);
            }
        } else if (this.h.containsKey(w47Var)) {
            List list = (List) this.i.get(w47Var);
            list.getClass();
            list.add(u47Var);
        } else {
            t47 t47Var = new t47(w47Var);
            b37 b37Var = new b37(w47Var, 0, 0, this.k.F(w47Var), t47Var, Bundle.EMPTY);
            oe6 l = this.j.l(b37Var);
            Future future = (Future) this.h.put(w47Var, l);
            ArrayList arrayList = new ArrayList();
            arrayList.add(u47Var);
            this.i.put(w47Var, arrayList);
            l.b(new ww4(l, new lp3(this, w47Var, t47Var, b37Var), (byte) 0), new wg2(this, (byte) 4));
        }
    }

    @Override
    public final void k() {
        g0(1, new i47(this, (byte) 12), ((l37) this.p.b).c(), true);
    }

    public final void k0(final lz6 lz6Var, final boolean z, final boolean z2) {
        g0(31, new u47() {
            @Override
            public final void a(b37 b37Var) {
                v47 v47Var = v47.this;
                nka o = v47Var.j.o(b37Var, zu5.u(lz6Var), -1, -9223372036854775807L);
                ?? obj = new Object();
                obj.d = v47Var;
                obj.c = b37Var;
                obj.a = z;
                obj.b = z2;
                o.b(new ww4(o, (Object) obj, (byte) 0), new wg2(v47Var, (byte) 4));
            }
        }, ((l37) this.p.b).c(), false);
    }

    public final boolean l0() {
        e47 e47Var = this.j;
        e47Var.t();
        jp8 jp8Var = e47Var.t;
        if (this.A.a(17) && jp8Var.q().a(17)) {
            return true;
        }
        return false;
    }

    public final void m0(Runnable runnable) {
        pmc.X(this.j.l, runnable);
    }

    @Override
    public final void n() {
        g0(1, new i47(this, (byte) 6), ((l37) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        e47 e47Var = this.j;
        v37 v37Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((l37) v37Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", e47Var.b);
                intent.setComponent(componentName);
                ((l37) v37Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(e47Var.f, 0, intent, B));
            }
        }
        uk ukVar = this.q;
        if (ukVar != null) {
            e47Var.f.unregisterReceiver(ukVar);
        }
        vk vkVar = this.o;
        if (vkVar != null && !vkVar.f.getAndSet(true)) {
            vkVar.c.execute(new tk(vkVar, (byte) 0));
        }
        l37 l37Var = (l37) v37Var.b;
        MediaSession mediaSession = l37Var.a;
        l37Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                lqd.g("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        l37Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        vk vkVar;
        int i;
        zu5 zu5Var = this.y;
        oia oiaVar = this.z;
        uo8 uo8Var = this.A;
        String str = np2.h;
        ?? ru5Var = new ru5(4);
        for (int i2 = 0; i2 < zu5Var.size(); i2++) {
            np2 np2Var = (np2) zu5Var.get(i2);
            nia niaVar = np2Var.a;
            if ((niaVar != null && oiaVar.a.contains(niaVar)) || ((i = np2Var.b) != -1 && uo8Var.a(i))) {
                ru5Var.c(np2Var);
            } else {
                if (np2Var.f) {
                    np2Var = new np2(np2Var.a, np2Var.b, np2Var.c, new Bundle(np2Var.d), false, np2Var.e, np2Var.g);
                }
                ru5Var.c(np2Var);
            }
        }
        this.x = np2.f(ru5Var.f());
        boolean z = this.n;
        Bundle bundle = this.w;
        boolean z2 = true;
        if (!z || ((vkVar = this.o) != null && vkVar.e.get())) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !np2.b(2, this.x));
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !np2.b(3, this.x));
            return;
        }
        bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.x.isEmpty() || np2.b(2, this.x)) ? false : false);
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
        ((l37) this.p.b).a.setExtras(bundle);
    }

    @Override
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(jp8 jp8Var) {
        m0(new q47(this, jp8Var, (byte) 1));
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
        g0(2, new i47(this, (byte) 7), ((l37) this.p.b).c(), true);
    }

    @Override
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}
