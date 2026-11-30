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
public final class v07 extends iz6 {
    public static final int B;
    public jj8 A;
    public final wz6 g;
    public final ps h;
    public final ps i;
    public final d07 j;
    public final rq9 k;
    public final a70 l;
    public final d1 m;
    public final boolean n;
    public final bk o;
    public final vz6 p;
    public final ak q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public a70 u;
    public byte v;
    public final Bundle w;
    public sq5 x;
    public sq5 y;
    public bda z;

    static {
        int i;
        if (Build.VERSION.SDK_INT >= 31) {
            i = 33554432;
        } else {
            i = 0;
        }
        B = i;
    }

    public v07(defpackage.d07 r14, android.net.Uri r15, android.os.Handler r16, android.os.Bundle r17, defpackage.yc9 r18, defpackage.yc9 r19, defpackage.bda r20, defpackage.jj8 r21, android.os.Bundle r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v07.<init>(d07, android.net.Uri, android.os.Handler, android.os.Bundle, yc9, yc9, bda, jj8, android.os.Bundle):void");
    }

    public static lv6 e0(String str, Uri uri, String str2, Bundle bundle) {
        yu6 yu6Var = new yu6();
        if (str == null) {
            str = "";
        }
        yu6Var.a = str;
        cn3 cn3Var = new cn3((byte) 17, false);
        cn3Var.b = uri;
        cn3Var.c = str2;
        cn3Var.d = bundle;
        yu6Var.i = new hv6(cn3Var);
        return yu6Var.a();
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
    public final void E(tu6 tu6Var) {
        if (tu6Var == null) {
            return;
        }
        g0(20, new m07(this, tu6Var, (byte) 1), ((lz6) this.p.b).c(), true);
    }

    @Override
    public final void F() {
        g0(11, new h07(this, (byte) 4), ((lz6) this.p.b).c(), true);
    }

    @Override
    public final void G(long j) {
        g0(5, new g07(this, j, (byte) 1), ((lz6) this.p.b).c(), true);
    }

    @Override
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new u07() {
            @Override
            public final void a(cz6 cz6Var) {
                d07 d07Var = v07.this.j;
                d07Var.t();
                d07Var.t.d(f);
            }
        }, ((lz6) this.p.b).c(), true);
    }

    @Override
    public final void K(i69 i69Var) {
        L(i69Var);
    }

    @Override
    public final void L(i69 i69Var) {
        g69 c = s46.c(i69Var);
        if (c == null) {
            xjd.f("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + i69Var);
            return;
        }
        h0(null, 40010, new h07(this, c), ((lz6) this.p.b).c());
    }

    @Override
    public final void M(int i) {
        g0(15, new j07(this, i, (byte) 0), ((lz6) this.p.b).c(), true);
    }

    @Override
    public final void P(int i) {
        g0(14, new j07(this, i, (byte) 1), ((lz6) this.p.b).c(), true);
    }

    @Override
    public final void S() {
        d07 d07Var = this.j;
        d07Var.t();
        boolean m0 = d07Var.t.m0(9);
        vz6 vz6Var = this.p;
        if (m0) {
            g0(9, new h07(this, (byte) 10), ((lz6) vz6Var.b).c(), true);
        } else {
            g0(8, new h07(this, (byte) 11), ((lz6) vz6Var.b).c(), true);
        }
    }

    @Override
    public final void V() {
        d07 d07Var = this.j;
        d07Var.t();
        boolean m0 = d07Var.t.m0(7);
        vz6 vz6Var = this.p;
        if (m0) {
            g0(7, new h07(this, (byte) 2), ((lz6) vz6Var.b).c(), true);
        } else {
            g0(6, new h07(this, (byte) 3), ((lz6) vz6Var.b).c(), true);
        }
    }

    @Override
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new g07(this, j, (byte) 0), ((lz6) this.p.b).c(), true);
    }

    @Override
    public final void b0() {
        g0(3, new h07(this, (byte) 8), ((lz6) this.p.b).c(), true);
    }

    @Override
    public final void c(tu6 tu6Var) {
        if (tu6Var != null) {
            g0(20, new i07(this, tu6Var, -1), ((lz6) this.p.b).c(), false);
        }
    }

    @Override
    public final void d(tu6 tu6Var, int i) {
        if (tu6Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new i07(this, tu6Var, i), ((lz6) this.p.b).c(), false);
            }
        }
    }

    @Override
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") && resultReceiver != null) {
            dea deaVar = this.j.j;
            deaVar.getClass();
            Bundle bundle2 = new Bundle();
            eea eeaVar = deaVar.a;
            bundle2.putInt(dea.b, 0);
            String str2 = dea.c;
            Bundle bundle3 = new Bundle();
            bundle3.putInt(eea.f, eeaVar.a);
            bundle3.putInt(eea.g, 0);
            bundle3.putInt(eea.h, 1011001300);
            bundle3.putString(eea.i, eeaVar.b);
            bundle3.putString(eea.j, "");
            bundle3.putBinder(eea.l, eeaVar.c);
            bundle3.putParcelable(eea.k, null);
            bundle3.putBundle(eea.m, eeaVar.d);
            bundle3.putInt(eea.n, 10);
            MediaSession.Token token = eeaVar.e;
            if (token != null) {
                bundle3.putParcelable(eea.o, token);
            }
            bundle2.putBundle(str2, bundle3);
            resultReceiver.send(0, bundle2);
            return;
        }
        final ada adaVar = new ada(str, Bundle.EMPTY);
        h0(adaVar, 0, new u07(adaVar, bundle, resultReceiver) {
            public final Bundle b;
            public final ResultReceiver c;

            {
                this.b = bundle;
                this.c = resultReceiver;
            }

            @Override
            public final void a(cz6 cz6Var) {
                d07 d07Var = v07.this.j;
                if (this.b == null) {
                    Bundle bundle4 = Bundle.EMPTY;
                }
                gq5 m = d07Var.m(cz6Var);
                ResultReceiver resultReceiver2 = this.c;
                if (resultReceiver2 != null) {
                    m.b(new vp6(m, resultReceiver2, (byte) 14), zo3.a);
                }
            }
        }, ((lz6) this.p.b).c());
    }

    public final cj8 f0(yj8 yj8Var) {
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
        p64 U = yj8Var.U();
        if (yj8Var.m0(16) && !yj8Var.P0()) {
            z = true;
        } else {
            z = false;
        }
        if (U == null && !egc.d0(yj8Var, this.s)) {
            z2 = false;
        } else {
            z2 = true;
        }
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = s46.a;
            if (yj8Var.U() != null) {
                i = 7;
            } else {
                int h = yj8Var.h();
                if (h != 1) {
                    if (h != 2) {
                        if (h != 3) {
                            if (h == 4) {
                                i = 1;
                            } else {
                                wd6.i(jl9.j(h, "Unrecognized State: "));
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
        jj8 a = iye.a(this.A, yj8Var.q());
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
        cj8 cj8Var = obj;
        if (!this.y.isEmpty() && ln2.b(2, this.x)) {
            j4 &= -17;
        }
        if (!this.y.isEmpty() && ln2.b(3, this.x)) {
            j4 &= -33;
        }
        if (!z) {
            j4 &= -257;
        }
        long j5 = j4;
        long j6 = -1;
        if (yj8Var.m0(17)) {
            int l0 = yj8Var.l0();
            int i8 = s46.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f2 = yj8Var.f().a;
        if (yj8Var.i() && z) {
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
        lv6 S0 = yj8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            yj8Var.k();
            j6 = yj8Var.b0();
            j2 = j6;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            ln2 ln2Var = (ln2) this.x.get(i9);
            ada adaVar = ln2Var.a;
            Bundle bundle2 = ln2Var.d;
            if (adaVar != null) {
                Bundle bundle3 = adaVar.c;
                String str3 = adaVar.b;
                if (ln2Var.f && adaVar.a == 0) {
                    bda bdaVar = this.z;
                    if ((adaVar != null && bdaVar.a.contains(adaVar)) || (((i5 = ln2Var.b) != -1 && a.a(i5)) || ln2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (!TextUtils.isEmpty(str3)) {
                            wd6.i("You must specify a name to build a CustomAction");
                            return cj8Var;
                        }
                        wd6.i("You must specify an action to build a CustomAction");
                        return cj8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = s46.a;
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
            str = cj8Var;
            i3 = 0;
        }
        return new cj8(i2, j2, j6, f, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    @Override
    public final void g(java.lang.String r7, android.os.Bundle r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v07.g(java.lang.String, android.os.Bundle):void");
    }

    public final void g0(int i, u07 u07Var, w07 w07Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (w07Var == null) {
            xjd.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
            return;
        }
        m0(new sk3(this, w07Var, i, u07Var, z));
    }

    @Override
    public final void h() {
        g0(12, new h07(this, (byte) 5), ((lz6) this.p.b).c(), true);
    }

    public final void h0(final ada adaVar, final int i, final u07 u07Var, final w07 w07Var) {
        if (w07Var == null) {
            StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
            Object obj = adaVar;
            if (adaVar == null) {
                obj = Integer.valueOf(i);
            }
            sb.append(obj);
            xjd.b("MediaSessionLegacyStub", sb.toString());
            return;
        }
        m0(new Runnable() {
            @Override
            public final void run() {
                final v07 v07Var = v07.this;
                final ada adaVar2 = adaVar;
                final char c = i;
                final u07 u07Var2 = u07Var;
                v07Var.j0(w07Var, new u07() {
                    @Override
                    public final void a(cz6 cz6Var) {
                        u07 u07Var3 = u07Var2;
                        wz6 wz6Var = v07.this.g;
                        ada adaVar3 = adaVar2;
                        if (adaVar3 != null) {
                            if (!wz6Var.a0(cz6Var, adaVar3)) {
                                return;
                            }
                        } else if (!wz6Var.Z(cz6Var, c)) {
                            return;
                        }
                        try {
                            u07Var3.a(cz6Var);
                        } catch (RemoteException e) {
                            xjd.g("MediaSessionLegacyStub", "Exception in " + cz6Var, e);
                        }
                    }
                });
            }
        });
    }

    @Override
    public final boolean i(android.content.Intent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v07.i(android.content.Intent):boolean");
    }

    public final void j0(w07 w07Var, u07 u07Var) {
        if (this.j.i()) {
            return;
        }
        if (!((lz6) this.p.b).a.isActive()) {
            xjd.f("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + w07Var.a.b);
            return;
        }
        cz6 M = this.g.M(w07Var);
        if (M != null) {
            d1 d1Var = this.m;
            long j = this.t;
            d1Var.removeMessages(1001, M);
            d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, M), j);
            try {
                u07Var.a(M);
            } catch (RemoteException e) {
                xjd.g("MediaSessionLegacyStub", "Exception in " + M, e);
            }
        } else if (this.h.containsKey(w07Var)) {
            List list = (List) this.i.get(w07Var);
            list.getClass();
            list.add(u07Var);
        } else {
            s07 s07Var = new s07(w07Var);
            cz6 cz6Var = new cz6(w07Var, 0, 0, this.k.H0(w07Var), s07Var, Bundle.EMPTY);
            da6 l = this.j.l(cz6Var);
            Future future = (Future) this.h.put(w07Var, l);
            ArrayList arrayList = new ArrayList();
            arrayList.add(u07Var);
            this.i.put(w07Var, arrayList);
            l.b(new zt4(l, new cn3(this, w07Var, s07Var, cz6Var), (byte) 0), new ze2(this, (byte) 4));
        }
    }

    @Override
    public final void k() {
        g0(1, new h07(this, (byte) 12), ((lz6) this.p.b).c(), true);
    }

    public final void k0(final lv6 lv6Var, final boolean z, final boolean z2) {
        g0(31, new u07() {
            @Override
            public final void a(cz6 cz6Var) {
                v07 v07Var = v07.this;
                zea o = v07Var.j.o(cz6Var, sq5.u(lv6Var), -1, -9223372036854775807L);
                ?? obj = new Object();
                obj.d = v07Var;
                obj.c = cz6Var;
                obj.a = z;
                obj.b = z2;
                o.b(new zt4(o, (Object) obj, (byte) 0), new ze2(v07Var, (byte) 4));
            }
        }, ((lz6) this.p.b).c(), false);
    }

    public final boolean l0() {
        d07 d07Var = this.j;
        d07Var.t();
        yj8 yj8Var = d07Var.t;
        if (this.A.a(17) && yj8Var.q().a(17)) {
            return true;
        }
        return false;
    }

    public final void m0(Runnable runnable) {
        egc.X(this.j.l, runnable);
    }

    @Override
    public final void n() {
        g0(1, new h07(this, (byte) 6), ((lz6) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        d07 d07Var = this.j;
        vz6 vz6Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((lz6) vz6Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", d07Var.b);
                intent.setComponent(componentName);
                ((lz6) vz6Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(d07Var.f, 0, intent, B));
            }
        }
        ak akVar = this.q;
        if (akVar != null) {
            d07Var.f.unregisterReceiver(akVar);
        }
        bk bkVar = this.o;
        if (bkVar != null && !bkVar.f.getAndSet(true)) {
            bkVar.c.execute(new zj(bkVar, (byte) 0));
        }
        lz6 lz6Var = (lz6) vz6Var.b;
        MediaSession mediaSession = lz6Var.a;
        lz6Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                xjd.g("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        lz6Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        bk bkVar;
        int i;
        sq5 sq5Var = this.y;
        bda bdaVar = this.z;
        jj8 jj8Var = this.A;
        String str = ln2.h;
        ?? kq5Var = new kq5(4);
        for (int i2 = 0; i2 < sq5Var.size(); i2++) {
            ln2 ln2Var = (ln2) sq5Var.get(i2);
            ada adaVar = ln2Var.a;
            if ((adaVar != null && bdaVar.a.contains(adaVar)) || ((i = ln2Var.b) != -1 && jj8Var.a(i))) {
                kq5Var.c(ln2Var);
            } else {
                if (ln2Var.f) {
                    ln2Var = new ln2(ln2Var.a, ln2Var.b, ln2Var.c, new Bundle(ln2Var.d), false, ln2Var.e, ln2Var.g);
                }
                kq5Var.c(ln2Var);
            }
        }
        this.x = ln2.f(kq5Var.f());
        boolean z = this.n;
        Bundle bundle = this.w;
        boolean z2 = true;
        if (!z || ((bkVar = this.o) != null && bkVar.e.get())) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !ln2.b(2, this.x));
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !ln2.b(3, this.x));
            return;
        }
        bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.x.isEmpty() || ln2.b(2, this.x)) ? false : false);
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
        ((lz6) this.p.b).a.setExtras(bundle);
    }

    @Override
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(yj8 yj8Var) {
        m0(new p07(this, yj8Var, (byte) 1));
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
        g0(2, new h07(this, (byte) 7), ((lz6) this.p.b).c(), true);
    }

    @Override
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}
