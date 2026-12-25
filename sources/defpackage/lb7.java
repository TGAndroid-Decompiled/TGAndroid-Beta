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
public final class lb7 extends y97 {
    public static final int B;
    public aw8 A;
    public final ma7 g;
    public final ru h;
    public final ru i;
    public final ta7 j;
    public final m3a k;
    public final u90 l;
    public final c1 m;
    public final boolean n;
    public final wl o;
    public final la7 p;
    public final vl q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public u90 u;
    public byte v;
    public final Bundle w;
    public x06 x;
    public x06 y;
    public era z;

    static {
        int i;
        if (Build.VERSION.SDK_INT >= 31) {
            i = 33554432;
        } else {
            i = 0;
        }
        B = i;
    }

    public lb7(defpackage.ta7 r14, android.net.Uri r15, android.os.Handler r16, android.os.Bundle r17, defpackage.zp9 r18, defpackage.zp9 r19, defpackage.era r20, defpackage.aw8 r21, android.os.Bundle r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lb7.<init>(ta7, android.net.Uri, android.os.Handler, android.os.Bundle, zp9, zp9, era, aw8, android.os.Bundle):void");
    }

    public static d67 e0(String str, Uri uri, String str2, Bundle bundle) {
        q57 q57Var = new q57();
        if (str == null) {
            str = "";
        }
        q57Var.b = str;
        z63 z63Var = new z63((byte) 22, false);
        z63Var.b = uri;
        z63Var.c = str2;
        z63Var.d = bundle;
        q57Var.m = new z57(z63Var);
        return q57Var.a();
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
    public final void E(l57 l57Var) {
        if (l57Var == null) {
            return;
        }
        g0(20, new cb7(this, l57Var, (byte) 1), ((ba7) this.p.b).c(), true);
    }

    @Override
    public final void F() {
        g0(11, new xa7(this, (byte) 4), ((ba7) this.p.b).c(), true);
    }

    @Override
    public final void G(long j) {
        g0(5, new wa7(this, j, (byte) 1), ((ba7) this.p.b).c(), true);
    }

    @Override
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new kb7() {
            @Override
            public final void a(s97 s97Var) {
                ta7 ta7Var = lb7.this.j;
                ta7Var.t();
                ta7Var.t.e(f);
            }
        }, ((ba7) this.p.b).c(), true);
    }

    @Override
    public final void K(pj9 pj9Var) {
        L(pj9Var);
    }

    @Override
    public final void L(pj9 pj9Var) {
        nj9 c = pf6.c(pj9Var);
        if (c == null) {
            b2e.g("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + pj9Var);
            return;
        }
        h0(null, 40010, new xa7(this, c), ((ba7) this.p.b).c());
    }

    @Override
    public final void M(int i) {
        g0(15, new za7(this, i, (byte) 0), ((ba7) this.p.b).c(), true);
    }

    @Override
    public final void P(int i) {
        g0(14, new za7(this, i, (byte) 1), ((ba7) this.p.b).c(), true);
    }

    @Override
    public final void S() {
        ta7 ta7Var = this.j;
        ta7Var.t();
        boolean m0 = ta7Var.t.m0(9);
        la7 la7Var = this.p;
        if (m0) {
            g0(9, new xa7(this, (byte) 10), ((ba7) la7Var.b).c(), true);
        } else {
            g0(8, new xa7(this, (byte) 11), ((ba7) la7Var.b).c(), true);
        }
    }

    @Override
    public final void V() {
        ta7 ta7Var = this.j;
        ta7Var.t();
        boolean m0 = ta7Var.t.m0(7);
        la7 la7Var = this.p;
        if (m0) {
            g0(7, new xa7(this, (byte) 2), ((ba7) la7Var.b).c(), true);
        } else {
            g0(6, new xa7(this, (byte) 3), ((ba7) la7Var.b).c(), true);
        }
    }

    @Override
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new wa7(this, j, (byte) 0), ((ba7) this.p.b).c(), true);
    }

    @Override
    public final void b0() {
        g0(3, new xa7(this, (byte) 8), ((ba7) this.p.b).c(), true);
    }

    @Override
    public final void c(l57 l57Var) {
        if (l57Var != null) {
            g0(20, new ya7(this, l57Var, -1), ((ba7) this.p.b).c(), false);
        }
    }

    @Override
    public final void d(l57 l57Var, int i) {
        if (l57Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new ya7(this, l57Var, i), ((ba7) this.p.b).c(), false);
            }
        }
    }

    @Override
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") && resultReceiver != null) {
            gsa gsaVar = this.j.j;
            gsaVar.getClass();
            Bundle bundle2 = new Bundle();
            hsa hsaVar = gsaVar.a;
            bundle2.putInt(gsa.b, 0);
            String str2 = gsa.c;
            Bundle bundle3 = new Bundle();
            bundle3.putInt(hsa.f, hsaVar.a);
            bundle3.putInt(hsa.g, 0);
            bundle3.putInt(hsa.h, 1011001300);
            bundle3.putString(hsa.i, hsaVar.b);
            bundle3.putString(hsa.j, "");
            bundle3.putBinder(hsa.l, hsaVar.c);
            bundle3.putParcelable(hsa.k, null);
            bundle3.putBundle(hsa.m, hsaVar.d);
            bundle3.putInt(hsa.n, 10);
            MediaSession.Token token = hsaVar.e;
            if (token != null) {
                bundle3.putParcelable(hsa.o, token);
            }
            bundle2.putBundle(str2, bundle3);
            resultReceiver.send(0, bundle2);
            return;
        }
        final dra draVar = new dra(str, Bundle.EMPTY);
        h0(draVar, 0, new kb7(draVar, bundle, resultReceiver) {
            public final Bundle b;
            public final ResultReceiver c;

            {
                this.b = bundle;
                this.c = resultReceiver;
            }

            @Override
            public final void a(s97 s97Var) {
                ta7 ta7Var = lb7.this.j;
                if (this.b == null) {
                    Bundle bundle4 = Bundle.EMPTY;
                }
                m06 m = ta7Var.m(s97Var);
                ResultReceiver resultReceiver2 = this.c;
                if (resultReceiver2 != null) {
                    m.b(new ht6(m, resultReceiver2, (byte) 27), gv3.a);
                }
            }
        }, ((ba7) this.p.b).c());
    }

    public final sv8 f0(pw8 pw8Var) {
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
        hd4 U = pw8Var.U();
        if (pw8Var.m0(16) && !pw8Var.P0()) {
            z = true;
        } else {
            z = false;
        }
        if (U == null && !swc.i0(pw8Var, this.s)) {
            z2 = false;
        } else {
            z2 = true;
        }
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = pf6.a;
            if (pw8Var.U() != null) {
                i = 7;
            } else {
                int h = pw8Var.h();
                if (h != 1) {
                    if (h != 2) {
                        if (h != 3) {
                            if (h == 4) {
                                i = 1;
                            } else {
                                to6.k(bxb.i(h, "Unrecognized State: "));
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
        aw8 a = wgf.a(this.A, pw8Var.q());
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
        sv8 sv8Var = obj;
        if (!this.y.isEmpty() && sr2.b(2, this.x)) {
            j4 &= -17;
        }
        if (!this.y.isEmpty() && sr2.b(3, this.x)) {
            j4 &= -33;
        }
        if (!z) {
            j4 &= -257;
        }
        long j5 = j4;
        long j6 = -1;
        if (pw8Var.m0(17)) {
            int l0 = pw8Var.l0();
            int i8 = pf6.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f2 = pw8Var.j().a;
        if (pw8Var.g() && z) {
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
        d67 S0 = pw8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            pw8Var.k();
            j6 = pw8Var.b0();
            j2 = j6;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            sr2 sr2Var = (sr2) this.x.get(i9);
            dra draVar = sr2Var.a;
            Bundle bundle2 = sr2Var.d;
            if (draVar != null) {
                Bundle bundle3 = draVar.c;
                String str3 = draVar.b;
                if (sr2Var.f && draVar.a == 0) {
                    era eraVar = this.z;
                    if ((draVar != null && eraVar.a.contains(draVar)) || (((i5 = sr2Var.b) != -1 && a.a(i5)) || sr2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (!TextUtils.isEmpty(str3)) {
                            to6.k("You must specify a name to build a CustomAction");
                            return sv8Var;
                        }
                        to6.k("You must specify an action to build a CustomAction");
                        return sv8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = pf6.a;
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
            str = sv8Var;
            i3 = 0;
        }
        return new sv8(i2, j2, j6, f, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    @Override
    public final void g(java.lang.String r7, android.os.Bundle r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lb7.g(java.lang.String, android.os.Bundle):void");
    }

    public final void g0(int i, kb7 kb7Var, mb7 mb7Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (mb7Var == null) {
            b2e.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
            return;
        }
        m0(new rq3(this, mb7Var, i, kb7Var, z));
    }

    @Override
    public final void h() {
        g0(12, new xa7(this, (byte) 5), ((ba7) this.p.b).c(), true);
    }

    public final void h0(final dra draVar, final int i, final kb7 kb7Var, final mb7 mb7Var) {
        if (mb7Var == null) {
            StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
            Object obj = draVar;
            if (draVar == null) {
                obj = Integer.valueOf(i);
            }
            sb.append(obj);
            b2e.b("MediaSessionLegacyStub", sb.toString());
            return;
        }
        m0(new Runnable() {
            @Override
            public final void run() {
                final lb7 lb7Var = lb7.this;
                final dra draVar2 = draVar;
                final char c = i;
                final kb7 kb7Var2 = kb7Var;
                lb7Var.j0(mb7Var, new kb7() {
                    @Override
                    public final void a(s97 s97Var) {
                        kb7 kb7Var3 = kb7Var2;
                        ma7 ma7Var = lb7.this.g;
                        dra draVar3 = draVar2;
                        if (draVar3 != null) {
                            if (!ma7Var.h0(s97Var, draVar3)) {
                                return;
                            }
                        } else if (!ma7Var.f0(s97Var, c)) {
                            return;
                        }
                        try {
                            kb7Var3.a(s97Var);
                        } catch (RemoteException e) {
                            b2e.h("MediaSessionLegacyStub", "Exception in " + s97Var, e);
                        }
                    }
                });
            }
        });
    }

    @Override
    public final boolean i(android.content.Intent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lb7.i(android.content.Intent):boolean");
    }

    public final void j0(mb7 mb7Var, kb7 kb7Var) {
        if (this.j.i()) {
            return;
        }
        if (!((ba7) this.p.b).a.isActive()) {
            b2e.g("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + mb7Var.a.b);
            return;
        }
        s97 R = this.g.R(mb7Var);
        if (R != null) {
            c1 c1Var = this.m;
            long j = this.t;
            c1Var.removeMessages(1001, R);
            c1Var.sendMessageDelayed(c1Var.obtainMessage(1001, R), j);
            try {
                kb7Var.a(R);
            } catch (RemoteException e) {
                b2e.h("MediaSessionLegacyStub", "Exception in " + R, e);
            }
        } else if (this.h.containsKey(mb7Var)) {
            List list = (List) this.i.get(mb7Var);
            list.getClass();
            list.add(kb7Var);
        } else {
            ib7 ib7Var = new ib7(mb7Var);
            s97 s97Var = new s97(mb7Var, 0, 0, this.k.X(mb7Var), ib7Var, Bundle.EMPTY);
            bl6 l = this.j.l(s97Var);
            Future future = (Future) this.h.put(mb7Var, l);
            ArrayList arrayList = new ArrayList();
            arrayList.add(kb7Var);
            this.i.put(mb7Var, arrayList);
            l.b(new d25(l, new z63(this, mb7Var, ib7Var, s97Var), (byte) 0), new bj2(this, (byte) 3));
        }
    }

    @Override
    public final void k() {
        g0(1, new xa7(this, (byte) 12), ((ba7) this.p.b).c(), true);
    }

    public final void k0(final d67 d67Var, final boolean z, final boolean z2) {
        g0(31, new kb7() {
            @Override
            public final void a(s97 s97Var) {
                lb7 lb7Var = lb7.this;
                dta o = lb7Var.j.o(s97Var, x06.u(d67Var), -1, -9223372036854775807L);
                ba4 ba4Var = new ba4(lb7Var, s97Var, z, z2);
                o.b(new d25(o, ba4Var, (byte) 0), new bj2(lb7Var, (byte) 3));
            }
        }, ((ba7) this.p.b).c(), false);
    }

    public final boolean l0() {
        ta7 ta7Var = this.j;
        ta7Var.t();
        pw8 pw8Var = ta7Var.t;
        if (this.A.a(17) && pw8Var.q().a(17)) {
            return true;
        }
        return false;
    }

    public final void m0(Runnable runnable) {
        swc.c0(this.j.l, runnable);
    }

    @Override
    public final void n() {
        g0(1, new xa7(this, (byte) 6), ((ba7) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        ta7 ta7Var = this.j;
        la7 la7Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((ba7) la7Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", ta7Var.b);
                intent.setComponent(componentName);
                ((ba7) la7Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(ta7Var.f, 0, intent, B));
            }
        }
        vl vlVar = this.q;
        if (vlVar != null) {
            ta7Var.f.unregisterReceiver(vlVar);
        }
        wl wlVar = this.o;
        if (wlVar != null && !wlVar.f.getAndSet(true)) {
            wlVar.c.execute(new ul(wlVar, (byte) 0));
        }
        ba7 ba7Var = (ba7) la7Var.b;
        MediaSession mediaSession = ba7Var.a;
        ba7Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                b2e.h("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        ba7Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        wl wlVar;
        int i;
        x06 x06Var = this.y;
        era eraVar = this.z;
        aw8 aw8Var = this.A;
        String str = sr2.h;
        ?? q06Var = new q06(4);
        for (int i2 = 0; i2 < x06Var.size(); i2++) {
            sr2 sr2Var = (sr2) x06Var.get(i2);
            dra draVar = sr2Var.a;
            if ((draVar != null && eraVar.a.contains(draVar)) || ((i = sr2Var.b) != -1 && aw8Var.a(i))) {
                q06Var.c(sr2Var);
            } else {
                if (sr2Var.f) {
                    sr2Var = new sr2(sr2Var.a, sr2Var.b, sr2Var.c, new Bundle(sr2Var.d), false, sr2Var.e, sr2Var.g);
                }
                q06Var.c(sr2Var);
            }
        }
        this.x = sr2.f(q06Var.g());
        boolean z = this.n;
        Bundle bundle = this.w;
        boolean z2 = true;
        if (!z || ((wlVar = this.o) != null && wlVar.e.get())) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !sr2.b(2, this.x));
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !sr2.b(3, this.x));
            return;
        }
        bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.x.isEmpty() || sr2.b(2, this.x)) ? false : false);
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
        ((ba7) this.p.b).a.setExtras(bundle);
    }

    @Override
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(pw8 pw8Var) {
        m0(new fb7(this, pw8Var, (byte) 1));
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
        g0(2, new xa7(this, (byte) 7), ((ba7) this.p.b).c(), true);
    }

    @Override
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}
