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
public final class ac7 extends na7 {
    public static final int B;
    public ax8 A;
    public final bb7 g;
    public final ru h;
    public final ru i;
    public final ib7 j;
    public final n4a k;
    public final u90 l;
    public final c1 m;
    public final boolean n;
    public final wl o;
    public final ab7 p;
    public final vl q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public u90 u;
    public byte v;
    public final Bundle w;
    public b16 x;
    public b16 y;
    public esa z;

    static {
        int i;
        if (Build.VERSION.SDK_INT >= 31) {
            i = 33554432;
        } else {
            i = 0;
        }
        B = i;
    }

    public ac7(defpackage.ib7 r14, android.net.Uri r15, android.os.Handler r16, android.os.Bundle r17, defpackage.zq9 r18, defpackage.zq9 r19, defpackage.esa r20, defpackage.ax8 r21, android.os.Bundle r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ac7.<init>(ib7, android.net.Uri, android.os.Handler, android.os.Bundle, zq9, zq9, esa, ax8, android.os.Bundle):void");
    }

    public static s67 e0(String str, Uri uri, String str2, Bundle bundle) {
        f67 f67Var = new f67();
        if (str == null) {
            str = "";
        }
        f67Var.b = str;
        b73 b73Var = new b73((byte) 22, false);
        b73Var.b = uri;
        b73Var.c = str2;
        b73Var.d = bundle;
        f67Var.m = new o67(b73Var);
        return f67Var.a();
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
    public final void E(a67 a67Var) {
        if (a67Var == null) {
            return;
        }
        g0(20, new rb7(this, a67Var, (byte) 1), ((qa7) this.p.b).c(), true);
    }

    @Override
    public final void F() {
        g0(11, new mb7(this, (byte) 4), ((qa7) this.p.b).c(), true);
    }

    @Override
    public final void G(long j) {
        g0(5, new lb7(this, j, (byte) 1), ((qa7) this.p.b).c(), true);
    }

    @Override
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new zb7() {
            @Override
            public final void a(ha7 ha7Var) {
                ib7 ib7Var = ac7.this.j;
                ib7Var.t();
                ib7Var.t.e(f);
            }
        }, ((qa7) this.p.b).c(), true);
    }

    @Override
    public final void K(qk9 qk9Var) {
        L(qk9Var);
    }

    @Override
    public final void L(qk9 qk9Var) {
        ok9 c = sf6.c(qk9Var);
        if (c == null) {
            j3e.g("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + qk9Var);
            return;
        }
        h0(null, 40010, new mb7(this, c), ((qa7) this.p.b).c());
    }

    @Override
    public final void M(int i) {
        g0(15, new ob7(this, i, (byte) 0), ((qa7) this.p.b).c(), true);
    }

    @Override
    public final void P(int i) {
        g0(14, new ob7(this, i, (byte) 1), ((qa7) this.p.b).c(), true);
    }

    @Override
    public final void S() {
        ib7 ib7Var = this.j;
        ib7Var.t();
        boolean m0 = ib7Var.t.m0(9);
        ab7 ab7Var = this.p;
        if (m0) {
            g0(9, new mb7(this, (byte) 10), ((qa7) ab7Var.b).c(), true);
        } else {
            g0(8, new mb7(this, (byte) 11), ((qa7) ab7Var.b).c(), true);
        }
    }

    @Override
    public final void V() {
        ib7 ib7Var = this.j;
        ib7Var.t();
        boolean m0 = ib7Var.t.m0(7);
        ab7 ab7Var = this.p;
        if (m0) {
            g0(7, new mb7(this, (byte) 2), ((qa7) ab7Var.b).c(), true);
        } else {
            g0(6, new mb7(this, (byte) 3), ((qa7) ab7Var.b).c(), true);
        }
    }

    @Override
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new lb7(this, j, (byte) 0), ((qa7) this.p.b).c(), true);
    }

    @Override
    public final void b0() {
        g0(3, new mb7(this, (byte) 8), ((qa7) this.p.b).c(), true);
    }

    @Override
    public final void c(a67 a67Var) {
        if (a67Var != null) {
            g0(20, new nb7(this, a67Var, -1), ((qa7) this.p.b).c(), false);
        }
    }

    @Override
    public final void d(a67 a67Var, int i) {
        if (a67Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new nb7(this, a67Var, i), ((qa7) this.p.b).c(), false);
            }
        }
    }

    @Override
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") && resultReceiver != null) {
            gta gtaVar = this.j.j;
            gtaVar.getClass();
            Bundle bundle2 = new Bundle();
            hta htaVar = gtaVar.a;
            bundle2.putInt(gta.b, 0);
            String str2 = gta.c;
            Bundle bundle3 = new Bundle();
            bundle3.putInt(hta.f, htaVar.a);
            bundle3.putInt(hta.g, 0);
            bundle3.putInt(hta.h, 1011001300);
            bundle3.putString(hta.i, htaVar.b);
            bundle3.putString(hta.j, "");
            bundle3.putBinder(hta.l, htaVar.c);
            bundle3.putParcelable(hta.k, null);
            bundle3.putBundle(hta.m, htaVar.d);
            bundle3.putInt(hta.n, 10);
            MediaSession.Token token = htaVar.e;
            if (token != null) {
                bundle3.putParcelable(hta.o, token);
            }
            bundle2.putBundle(str2, bundle3);
            resultReceiver.send(0, bundle2);
            return;
        }
        final dsa dsaVar = new dsa(str, Bundle.EMPTY);
        h0(dsaVar, 0, new zb7(dsaVar, bundle, resultReceiver) {
            public final Bundle b;
            public final ResultReceiver c;

            {
                this.b = bundle;
                this.c = resultReceiver;
            }

            @Override
            public final void a(ha7 ha7Var) {
                ib7 ib7Var = ac7.this.j;
                if (this.b == null) {
                    Bundle bundle4 = Bundle.EMPTY;
                }
                q06 m = ib7Var.m(ha7Var);
                ResultReceiver resultReceiver2 = this.c;
                if (resultReceiver2 != null) {
                    m.b(new kt6(m, resultReceiver2, (byte) 28), iv3.a);
                }
            }
        }, ((qa7) this.p.b).c());
    }

    public final sw8 f0(px8 px8Var) {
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
        jd4 U = px8Var.U();
        if (px8Var.m0(16) && !px8Var.P0()) {
            z = true;
        } else {
            z = false;
        }
        if (U == null && !ayc.i0(px8Var, this.s)) {
            z2 = false;
        } else {
            z2 = true;
        }
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = sf6.a;
            if (px8Var.U() != null) {
                i = 7;
            } else {
                int h = px8Var.h();
                if (h != 1) {
                    if (h != 2) {
                        if (h != 3) {
                            if (h == 4) {
                                i = 1;
                            } else {
                                wo6.j(dg9.m(h, "Unrecognized State: "));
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
        ax8 a = eif.a(this.A, px8Var.q());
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
        sw8 sw8Var = obj;
        if (!this.y.isEmpty() && ur2.b(2, this.x)) {
            j4 &= -17;
        }
        if (!this.y.isEmpty() && ur2.b(3, this.x)) {
            j4 &= -33;
        }
        if (!z) {
            j4 &= -257;
        }
        long j5 = j4;
        long j6 = -1;
        if (px8Var.m0(17)) {
            int l0 = px8Var.l0();
            int i8 = sf6.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f2 = px8Var.j().a;
        if (px8Var.g() && z) {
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
        s67 S0 = px8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            px8Var.k();
            j6 = px8Var.b0();
            j2 = j6;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            ur2 ur2Var = (ur2) this.x.get(i9);
            dsa dsaVar = ur2Var.a;
            Bundle bundle2 = ur2Var.d;
            if (dsaVar != null) {
                Bundle bundle3 = dsaVar.c;
                String str3 = dsaVar.b;
                if (ur2Var.f && dsaVar.a == 0) {
                    esa esaVar = this.z;
                    if ((dsaVar != null && esaVar.a.contains(dsaVar)) || (((i5 = ur2Var.b) != -1 && a.a(i5)) || ur2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (!TextUtils.isEmpty(str3)) {
                            wo6.j("You must specify a name to build a CustomAction");
                            return sw8Var;
                        }
                        wo6.j("You must specify an action to build a CustomAction");
                        return sw8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = sf6.a;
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
            str = sw8Var;
            i3 = 0;
        }
        return new sw8(i2, j2, j6, f, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    @Override
    public final void g(java.lang.String r7, android.os.Bundle r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ac7.g(java.lang.String, android.os.Bundle):void");
    }

    public final void g0(int i, zb7 zb7Var, bc7 bc7Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (bc7Var == null) {
            j3e.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
            return;
        }
        m0(new tq3(this, bc7Var, i, zb7Var, z));
    }

    @Override
    public final void h() {
        g0(12, new mb7(this, (byte) 5), ((qa7) this.p.b).c(), true);
    }

    public final void h0(final dsa dsaVar, final int i, final zb7 zb7Var, final bc7 bc7Var) {
        if (bc7Var == null) {
            StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
            Object obj = dsaVar;
            if (dsaVar == null) {
                obj = Integer.valueOf(i);
            }
            sb.append(obj);
            j3e.b("MediaSessionLegacyStub", sb.toString());
            return;
        }
        m0(new Runnable() {
            @Override
            public final void run() {
                final ac7 ac7Var = ac7.this;
                final dsa dsaVar2 = dsaVar;
                final char c = i;
                final zb7 zb7Var2 = zb7Var;
                ac7Var.j0(bc7Var, new zb7() {
                    @Override
                    public final void a(ha7 ha7Var) {
                        zb7 zb7Var3 = zb7Var2;
                        bb7 bb7Var = ac7.this.g;
                        dsa dsaVar3 = dsaVar2;
                        if (dsaVar3 != null) {
                            if (!bb7Var.g0(ha7Var, dsaVar3)) {
                                return;
                            }
                        } else if (!bb7Var.f0(ha7Var, c)) {
                            return;
                        }
                        try {
                            zb7Var3.a(ha7Var);
                        } catch (RemoteException e) {
                            j3e.h("MediaSessionLegacyStub", "Exception in " + ha7Var, e);
                        }
                    }
                });
            }
        });
    }

    @Override
    public final boolean i(android.content.Intent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ac7.i(android.content.Intent):boolean");
    }

    public final void j0(bc7 bc7Var, zb7 zb7Var) {
        if (this.j.i()) {
            return;
        }
        if (!((qa7) this.p.b).a.isActive()) {
            j3e.g("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + bc7Var.a.b);
            return;
        }
        ha7 R = this.g.R(bc7Var);
        if (R != null) {
            c1 c1Var = this.m;
            long j = this.t;
            c1Var.removeMessages(1001, R);
            c1Var.sendMessageDelayed(c1Var.obtainMessage(1001, R), j);
            try {
                zb7Var.a(R);
            } catch (RemoteException e) {
                j3e.h("MediaSessionLegacyStub", "Exception in " + R, e);
            }
        } else if (this.h.containsKey(bc7Var)) {
            List list = (List) this.i.get(bc7Var);
            list.getClass();
            list.add(zb7Var);
        } else {
            xb7 xb7Var = new xb7(bc7Var);
            ha7 ha7Var = new ha7(bc7Var, 0, 0, this.k.X(bc7Var), xb7Var, Bundle.EMPTY);
            dl6 l = this.j.l(ha7Var);
            Future future = (Future) this.h.put(bc7Var, l);
            ArrayList arrayList = new ArrayList();
            arrayList.add(zb7Var);
            this.i.put(bc7Var, arrayList);
            l.b(new f25(l, new b73(this, bc7Var, xb7Var, ha7Var), (byte) 0), new dj2(this, (byte) 3));
        }
    }

    @Override
    public final void k() {
        g0(1, new mb7(this, (byte) 12), ((qa7) this.p.b).c(), true);
    }

    public final void k0(final s67 s67Var, final boolean z, final boolean z2) {
        g0(31, new zb7() {
            @Override
            public final void a(ha7 ha7Var) {
                ac7 ac7Var = ac7.this;
                dua o = ac7Var.j.o(ha7Var, b16.u(s67Var), -1, -9223372036854775807L);
                da4 da4Var = new da4(ac7Var, ha7Var, z, z2);
                o.b(new f25(o, da4Var, (byte) 0), new dj2(ac7Var, (byte) 3));
            }
        }, ((qa7) this.p.b).c(), false);
    }

    public final boolean l0() {
        ib7 ib7Var = this.j;
        ib7Var.t();
        px8 px8Var = ib7Var.t;
        if (this.A.a(17) && px8Var.q().a(17)) {
            return true;
        }
        return false;
    }

    public final void m0(Runnable runnable) {
        ayc.c0(this.j.l, runnable);
    }

    @Override
    public final void n() {
        g0(1, new mb7(this, (byte) 6), ((qa7) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        ib7 ib7Var = this.j;
        ab7 ab7Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((qa7) ab7Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", ib7Var.b);
                intent.setComponent(componentName);
                ((qa7) ab7Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(ib7Var.f, 0, intent, B));
            }
        }
        vl vlVar = this.q;
        if (vlVar != null) {
            ib7Var.f.unregisterReceiver(vlVar);
        }
        wl wlVar = this.o;
        if (wlVar != null && !wlVar.f.getAndSet(true)) {
            wlVar.c.execute(new ul(wlVar, (byte) 0));
        }
        qa7 qa7Var = (qa7) ab7Var.b;
        MediaSession mediaSession = qa7Var.a;
        qa7Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                j3e.h("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        qa7Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        wl wlVar;
        int i;
        b16 b16Var = this.y;
        esa esaVar = this.z;
        ax8 ax8Var = this.A;
        String str = ur2.h;
        ?? u06Var = new u06(4);
        for (int i2 = 0; i2 < b16Var.size(); i2++) {
            ur2 ur2Var = (ur2) b16Var.get(i2);
            dsa dsaVar = ur2Var.a;
            if ((dsaVar != null && esaVar.a.contains(dsaVar)) || ((i = ur2Var.b) != -1 && ax8Var.a(i))) {
                u06Var.c(ur2Var);
            } else {
                if (ur2Var.f) {
                    ur2Var = new ur2(ur2Var.a, ur2Var.b, ur2Var.c, new Bundle(ur2Var.d), false, ur2Var.e, ur2Var.g);
                }
                u06Var.c(ur2Var);
            }
        }
        this.x = ur2.f(u06Var.g());
        boolean z = this.n;
        Bundle bundle = this.w;
        boolean z2 = true;
        if (!z || ((wlVar = this.o) != null && wlVar.e.get())) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !ur2.b(2, this.x));
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !ur2.b(3, this.x));
            return;
        }
        bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.x.isEmpty() || ur2.b(2, this.x)) ? false : false);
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
        ((qa7) this.p.b).a.setExtras(bundle);
    }

    @Override
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(px8 px8Var) {
        m0(new ub7(this, px8Var, (byte) 1));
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
        g0(2, new mb7(this, (byte) 7), ((qa7) this.p.b).c(), true);
    }

    @Override
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}
