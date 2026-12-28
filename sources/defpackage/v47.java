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
    public lo8 A;
    public final bl2 g;
    public final bu h;
    public final bu i;
    public final d47 j;
    public final yu9 k;
    public final c90 l;
    public final c1 m;
    public final boolean n;
    public final hl o;
    public final v37 p;
    public final gl q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public c90 u;
    public byte v;
    public final Bundle w;
    public dv5 x;
    public dv5 y;
    public oha z;

    static {
        int i;
        if (Build.VERSION.SDK_INT >= 31) {
            i = 33554432;
        } else {
            i = 0;
        }
        B = i;
    }

    public v47(defpackage.d47 r14, android.net.Uri r15, android.os.Handler r16, android.os.Bundle r17, defpackage.oh9 r18, defpackage.oh9 r19, defpackage.oha r20, defpackage.lo8 r21, android.os.Bundle r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v47.<init>(d47, android.net.Uri, android.os.Handler, android.os.Bundle, oh9, oh9, oha, lo8, android.os.Bundle):void");
    }

    public static nz6 e0(String str, Uri uri, String str2, Bundle bundle) {
        az6 az6Var = new az6();
        if (str == null) {
            str = "";
        }
        az6Var.b = str;
        bl2 bl2Var = new bl2((byte) 26, false);
        bl2Var.b = uri;
        bl2Var.c = str2;
        bl2Var.d = bundle;
        az6Var.m = new jz6(bl2Var);
        return az6Var.a();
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
    public final void E(vy6 vy6Var) {
        if (vy6Var == null) {
            return;
        }
        g0(20, new m47(this, vy6Var, (byte) 1), ((l37) this.p.b).c(), true);
    }

    @Override
    public final void F() {
        g0(11, new h47(this, (byte) 4), ((l37) this.p.b).c(), true);
    }

    @Override
    public final void G(long j) {
        g0(5, new g47(this, j, (byte) 1), ((l37) this.p.b).c(), true);
    }

    @Override
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new u47() {
            @Override
            public final void a(c37 c37Var) {
                d47 d47Var = v47.this.j;
                d47Var.t();
                d47Var.t.e(f);
            }
        }, ((l37) this.p.b).c(), true);
    }

    @Override
    public final void K(jb9 jb9Var) {
        L(jb9Var);
    }

    @Override
    public final void L(jb9 jb9Var) {
        hb9 c = i96.c(jb9Var);
        if (c == null) {
            cdg.g("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + jb9Var);
            return;
        }
        h0(null, 40010, new h47(this, c), ((l37) this.p.b).c());
    }

    @Override
    public final void M(int i) {
        g0(15, new j47(this, i, (byte) 0), ((l37) this.p.b).c(), true);
    }

    @Override
    public final void P(int i) {
        g0(14, new j47(this, i, (byte) 1), ((l37) this.p.b).c(), true);
    }

    @Override
    public final void S() {
        d47 d47Var = this.j;
        d47Var.t();
        boolean m0 = d47Var.t.m0(9);
        v37 v37Var = this.p;
        if (m0) {
            g0(9, new h47(this, (byte) 10), ((l37) v37Var.b).c(), true);
        } else {
            g0(8, new h47(this, (byte) 11), ((l37) v37Var.b).c(), true);
        }
    }

    @Override
    public final void V() {
        d47 d47Var = this.j;
        d47Var.t();
        boolean m0 = d47Var.t.m0(7);
        v37 v37Var = this.p;
        if (m0) {
            g0(7, new h47(this, (byte) 2), ((l37) v37Var.b).c(), true);
        } else {
            g0(6, new h47(this, (byte) 3), ((l37) v37Var.b).c(), true);
        }
    }

    @Override
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new g47(this, j, (byte) 0), ((l37) this.p.b).c(), true);
    }

    @Override
    public final void b0() {
        g0(3, new h47(this, (byte) 8), ((l37) this.p.b).c(), true);
    }

    @Override
    public final void c(vy6 vy6Var) {
        if (vy6Var != null) {
            g0(20, new i47(this, vy6Var, -1), ((l37) this.p.b).c(), false);
        }
    }

    @Override
    public final void d(vy6 vy6Var, int i) {
        if (vy6Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new i47(this, vy6Var, i), ((l37) this.p.b).c(), false);
            }
        }
    }

    @Override
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") && resultReceiver != null) {
            qia qiaVar = this.j.j;
            qiaVar.getClass();
            Bundle bundle2 = new Bundle();
            ria riaVar = qiaVar.a;
            bundle2.putInt(qia.b, 0);
            String str2 = qia.c;
            Bundle bundle3 = new Bundle();
            bundle3.putInt(ria.f, riaVar.a);
            bundle3.putInt(ria.g, 0);
            bundle3.putInt(ria.h, 1011001300);
            bundle3.putString(ria.i, riaVar.b);
            bundle3.putString(ria.j, "");
            bundle3.putBinder(ria.l, riaVar.c);
            bundle3.putParcelable(ria.k, null);
            bundle3.putBundle(ria.m, riaVar.d);
            bundle3.putInt(ria.n, 10);
            MediaSession.Token token = riaVar.e;
            if (token != null) {
                bundle3.putParcelable(ria.o, token);
            }
            bundle2.putBundle(str2, bundle3);
            resultReceiver.send(0, bundle2);
            return;
        }
        final nha nhaVar = new nha(str, Bundle.EMPTY);
        h0(nhaVar, 0, new u47(nhaVar, bundle, resultReceiver) {
            public final Bundle b;
            public final ResultReceiver c;

            {
                this.b = bundle;
                this.c = resultReceiver;
            }

            @Override
            public final void a(c37 c37Var) {
                d47 d47Var = v47.this.j;
                if (this.b == null) {
                    Bundle bundle4 = Bundle.EMPTY;
                }
                su5 m = d47Var.m(c37Var);
                ResultReceiver resultReceiver2 = this.c;
                if (resultReceiver2 != null) {
                    m.b(new vm6(m, resultReceiver2, (byte) 27), bs3.a);
                }
            }
        }, ((l37) this.p.b).c());
    }

    public final do8 f0(ap8 ap8Var) {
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
        n94 U = ap8Var.U();
        if (ap8Var.m0(16) && !ap8Var.P0()) {
            z = true;
        } else {
            z = false;
        }
        if (U == null && !t7f.i0(ap8Var, this.s)) {
            z2 = false;
        } else {
            z2 = true;
        }
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = i96.a;
            if (ap8Var.U() != null) {
                i = 7;
            } else {
                int h = ap8Var.h();
                if (h != 1) {
                    if (h != 2) {
                        if (h != 3) {
                            if (h == 4) {
                                i = 1;
                            } else {
                                ji6.l(emb.j(h, "Unrecognized State: "));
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
        lo8 a = dsh.a(this.A, ap8Var.q());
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
        do8 do8Var = obj;
        if (!this.y.isEmpty() && xo2.b(2, this.x)) {
            j4 &= -17;
        }
        if (!this.y.isEmpty() && xo2.b(3, this.x)) {
            j4 &= -33;
        }
        if (!z) {
            j4 &= -257;
        }
        long j5 = j4;
        long j6 = -1;
        if (ap8Var.m0(17)) {
            int l0 = ap8Var.l0();
            int i8 = i96.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f2 = ap8Var.j().a;
        if (ap8Var.g() && z) {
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
        nz6 S0 = ap8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            ap8Var.k();
            j6 = ap8Var.b0();
            j2 = j6;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            xo2 xo2Var = (xo2) this.x.get(i9);
            nha nhaVar = xo2Var.a;
            Bundle bundle2 = xo2Var.d;
            if (nhaVar != null) {
                Bundle bundle3 = nhaVar.c;
                String str3 = nhaVar.b;
                if (xo2Var.f && nhaVar.a == 0) {
                    oha ohaVar = this.z;
                    if ((nhaVar != null && ohaVar.a.contains(nhaVar)) || (((i5 = xo2Var.b) != -1 && a.a(i5)) || xo2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (!TextUtils.isEmpty(str3)) {
                            ji6.l("You must specify a name to build a CustomAction");
                            return do8Var;
                        }
                        ji6.l("You must specify an action to build a CustomAction");
                        return do8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = i96.a;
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
            str = do8Var;
            i3 = 0;
        }
        return new do8(i2, j2, j6, f, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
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
            cdg.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
            return;
        }
        m0(new mn3(this, w47Var, i, u47Var, z));
    }

    @Override
    public final void h() {
        g0(12, new h47(this, (byte) 5), ((l37) this.p.b).c(), true);
    }

    public final void h0(final nha nhaVar, final int i, final u47 u47Var, final w47 w47Var) {
        if (w47Var == null) {
            StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
            Object obj = nhaVar;
            if (nhaVar == null) {
                obj = Integer.valueOf(i);
            }
            sb.append(obj);
            cdg.b("MediaSessionLegacyStub", sb.toString());
            return;
        }
        m0(new Runnable() {
            @Override
            public final void run() {
                final v47 v47Var = v47.this;
                final nha nhaVar2 = nhaVar;
                final char c = i;
                final u47 u47Var2 = u47Var;
                v47Var.j0(w47Var, new u47() {
                    @Override
                    public final void a(c37 c37Var) {
                        u47 u47Var3 = u47Var2;
                        bl2 bl2Var = v47.this.g;
                        nha nhaVar3 = nhaVar2;
                        if (nhaVar3 != null) {
                            if (!bl2Var.E(c37Var, nhaVar3)) {
                                return;
                            }
                        } else if (!bl2Var.D(c37Var, c)) {
                            return;
                        }
                        try {
                            u47Var3.a(c37Var);
                        } catch (RemoteException e) {
                            cdg.h("MediaSessionLegacyStub", "Exception in " + c37Var, e);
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
            cdg.g("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + w47Var.a.b);
            return;
        }
        c37 u = this.g.u(w47Var);
        if (u != null) {
            c1 c1Var = this.m;
            long j = this.t;
            c1Var.removeMessages(1001, u);
            c1Var.sendMessageDelayed(c1Var.obtainMessage(1001, u), j);
            try {
                u47Var.a(u);
            } catch (RemoteException e) {
                cdg.h("MediaSessionLegacyStub", "Exception in " + u, e);
            }
        } else if (this.h.containsKey(w47Var)) {
            List list = (List) this.i.get(w47Var);
            list.getClass();
            list.add(u47Var);
        } else {
            s47 s47Var = new s47(w47Var);
            c37 c37Var = new c37(w47Var, 0, 0, this.k.L0(w47Var), s47Var, Bundle.EMPTY);
            se6 l = this.j.l(c37Var);
            Future future = (Future) this.h.put(w47Var, l);
            ArrayList arrayList = new ArrayList();
            arrayList.add(u47Var);
            this.i.put(w47Var, arrayList);
            l.b(new zx4(l, new bl2(this, w47Var, s47Var, c37Var), (byte) 0), new ig2(this, (byte) 3));
        }
    }

    @Override
    public final void k() {
        g0(1, new h47(this, (byte) 12), ((l37) this.p.b).c(), true);
    }

    public final void k0(final nz6 nz6Var, final boolean z, final boolean z2) {
        g0(31, new u47() {
            @Override
            public final void a(c37 c37Var) {
                v47 v47Var = v47.this;
                mja o = v47Var.j.o(c37Var, dv5.u(nz6Var), -1, -9223372036854775807L);
                h64 h64Var = new h64(v47Var, c37Var, z, z2);
                o.b(new zx4(o, h64Var, (byte) 0), new ig2(v47Var, (byte) 3));
            }
        }, ((l37) this.p.b).c(), false);
    }

    public final boolean l0() {
        d47 d47Var = this.j;
        d47Var.t();
        ap8 ap8Var = d47Var.t;
        if (this.A.a(17) && ap8Var.q().a(17)) {
            return true;
        }
        return false;
    }

    public final void m0(Runnable runnable) {
        t7f.c0(this.j.l, runnable);
    }

    @Override
    public final void n() {
        g0(1, new h47(this, (byte) 6), ((l37) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        d47 d47Var = this.j;
        v37 v37Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((l37) v37Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", d47Var.b);
                intent.setComponent(componentName);
                ((l37) v37Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(d47Var.f, 0, intent, B));
            }
        }
        gl glVar = this.q;
        if (glVar != null) {
            d47Var.f.unregisterReceiver(glVar);
        }
        hl hlVar = this.o;
        if (hlVar != null && !hlVar.f.getAndSet(true)) {
            hlVar.c.execute(new fl(hlVar, (byte) 0));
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
                cdg.h("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        l37Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        hl hlVar;
        int i;
        dv5 dv5Var = this.y;
        oha ohaVar = this.z;
        lo8 lo8Var = this.A;
        String str = xo2.h;
        ?? wu5Var = new wu5(4);
        for (int i2 = 0; i2 < dv5Var.size(); i2++) {
            xo2 xo2Var = (xo2) dv5Var.get(i2);
            nha nhaVar = xo2Var.a;
            if ((nhaVar != null && ohaVar.a.contains(nhaVar)) || ((i = xo2Var.b) != -1 && lo8Var.a(i))) {
                wu5Var.c(xo2Var);
            } else {
                if (xo2Var.f) {
                    xo2Var = new xo2(xo2Var.a, xo2Var.b, xo2Var.c, new Bundle(xo2Var.d), false, xo2Var.e, xo2Var.g);
                }
                wu5Var.c(xo2Var);
            }
        }
        this.x = xo2.f(wu5Var.g());
        boolean z = this.n;
        Bundle bundle = this.w;
        boolean z2 = true;
        if (!z || ((hlVar = this.o) != null && hlVar.e.get())) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !xo2.b(2, this.x));
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !xo2.b(3, this.x));
            return;
        }
        bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.x.isEmpty() || xo2.b(2, this.x)) ? false : false);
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

    public final void q0(ap8 ap8Var) {
        m0(new p47(this, ap8Var, (byte) 1));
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
        g0(2, new h47(this, (byte) 7), ((l37) this.p.b).c(), true);
    }

    @Override
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}
