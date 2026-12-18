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
public final class na7 extends b97 {
    public static final int B;
    public nv8 A;
    public final p97 g;
    public final rt h;
    public final rt i;
    public final w97 j;
    public final y2a k;
    public final u80 l;
    public final c1 m;
    public final boolean n;
    public final wk o;
    public final o97 p;
    public final vk q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public u80 u;
    public byte v;
    public final Bundle w;
    public uz5 x;
    public uz5 y;
    public nqa z;

    static {
        int i;
        if (Build.VERSION.SDK_INT >= 31) {
            i = 33554432;
        } else {
            i = 0;
        }
        B = i;
    }

    public na7(defpackage.w97 r18, android.net.Uri r19, android.os.Handler r20, android.os.Bundle r21, defpackage.hp9 r22, defpackage.hp9 r23, defpackage.nqa r24, defpackage.nv8 r25, android.os.Bundle r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.na7.<init>(w97, android.net.Uri, android.os.Handler, android.os.Bundle, hp9, hp9, nqa, nv8, android.os.Bundle):void");
    }

    public static g57 e0(String str, Uri uri, String str2, Bundle bundle) {
        t47 t47Var = new t47();
        if (str == null) {
            str = "";
        }
        t47Var.b = str;
        re3 re3Var = new re3((byte) 21, false);
        re3Var.b = uri;
        re3Var.c = str2;
        re3Var.d = bundle;
        t47Var.m = new c57(re3Var);
        return t47Var.a();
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
    public final void E(o47 o47Var) {
        if (o47Var == null) {
            return;
        }
        g0(20, new fa7(this, o47Var, (byte) 1), ((e97) this.p.a).c(), true);
    }

    @Override
    public final void F() {
        g0(11, new aa7(this, (byte) 4), ((e97) this.p.a).c(), true);
    }

    @Override
    public final void G(long j) {
        g0(5, new z97(this, j, (byte) 1), ((e97) this.p.a).c(), true);
    }

    @Override
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new ma7() {
            @Override
            public final void a(v87 v87Var) {
                w97 w97Var = na7.this.j;
                w97Var.t();
                w97Var.t.e(f);
            }
        }, ((e97) this.p.a).c(), true);
    }

    @Override
    public final void K(vi9 vi9Var) {
        L(vi9Var);
    }

    @Override
    public final void L(vi9 vi9Var) {
        ti9 c = je6.c(vi9Var);
        if (c == null) {
            v0e.g("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + vi9Var);
            return;
        }
        h0(null, 40010, new aa7(this, c), ((e97) this.p.a).c());
    }

    @Override
    public final void M(int i) {
        g0(15, new ca7(this, i, (byte) 0), ((e97) this.p.a).c(), true);
    }

    @Override
    public final void P(int i) {
        g0(14, new ca7(this, i, (byte) 1), ((e97) this.p.a).c(), true);
    }

    @Override
    public final void S() {
        w97 w97Var = this.j;
        w97Var.t();
        boolean m0 = w97Var.t.m0(9);
        o97 o97Var = this.p;
        if (m0) {
            g0(9, new aa7(this, (byte) 10), ((e97) o97Var.a).c(), true);
        } else {
            g0(8, new aa7(this, (byte) 11), ((e97) o97Var.a).c(), true);
        }
    }

    @Override
    public final void V() {
        w97 w97Var = this.j;
        w97Var.t();
        boolean m0 = w97Var.t.m0(7);
        o97 o97Var = this.p;
        if (m0) {
            g0(7, new aa7(this, (byte) 2), ((e97) o97Var.a).c(), true);
        } else {
            g0(6, new aa7(this, (byte) 3), ((e97) o97Var.a).c(), true);
        }
    }

    @Override
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new z97(this, j, (byte) 0), ((e97) this.p.a).c(), true);
    }

    @Override
    public final void b0() {
        g0(3, new aa7(this, (byte) 8), ((e97) this.p.a).c(), true);
    }

    @Override
    public final void c(o47 o47Var) {
        if (o47Var != null) {
            g0(20, new ba7(this, o47Var, -1), ((e97) this.p.a).c(), false);
        }
    }

    @Override
    public final void d(o47 o47Var, int i) {
        if (o47Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new ba7(this, o47Var, i), ((e97) this.p.a).c(), false);
            }
        }
    }

    @Override
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") && resultReceiver != null) {
            pra praVar = this.j.j;
            praVar.getClass();
            Bundle bundle2 = new Bundle();
            qra qraVar = praVar.a;
            bundle2.putInt(pra.b, 0);
            String str2 = pra.c;
            Bundle bundle3 = new Bundle();
            bundle3.putInt(qra.f, qraVar.a);
            bundle3.putInt(qra.g, 0);
            bundle3.putInt(qra.h, 1011001300);
            bundle3.putString(qra.i, qraVar.b);
            bundle3.putString(qra.j, "");
            bundle3.putBinder(qra.l, qraVar.c);
            bundle3.putParcelable(qra.k, null);
            bundle3.putBundle(qra.m, qraVar.d);
            bundle3.putInt(qra.n, 10);
            MediaSession.Token token = qraVar.e;
            if (token != null) {
                bundle3.putParcelable(qra.o, token);
            }
            bundle2.putBundle(str2, bundle3);
            resultReceiver.send(0, bundle2);
            return;
        }
        final mqa mqaVar = new mqa(str, Bundle.EMPTY);
        h0(mqaVar, 0, new ma7(mqaVar, bundle, resultReceiver) {
            public final Bundle b;
            public final ResultReceiver c;

            {
                this.b = bundle;
                this.c = resultReceiver;
            }

            @Override
            public final void a(v87 v87Var) {
                w97 w97Var = na7.this.j;
                if (this.b == null) {
                    Bundle bundle4 = Bundle.EMPTY;
                }
                jz5 m = w97Var.m(v87Var);
                ResultReceiver resultReceiver2 = this.c;
                if (resultReceiver2 != null) {
                    m.b(new ps6(m, resultReceiver2, (byte) 26), bu3.a);
                }
            }
        }, ((e97) this.p.a).c());
    }

    public final fv8 f0(cw8 cw8Var) {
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
        dc4 U = cw8Var.U();
        if (cw8Var.m0(16) && !cw8Var.P0()) {
            z = true;
        } else {
            z = false;
        }
        if (U == null && !ovc.i0(cw8Var, this.s)) {
            z2 = false;
        } else {
            z2 = true;
        }
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = je6.a;
            if (cw8Var.U() != null) {
                i = 7;
            } else {
                int h = cw8Var.h();
                if (h != 1) {
                    if (h != 2) {
                        if (h != 3) {
                            if (h == 4) {
                                i = 1;
                            } else {
                                nn6.k(le9.l(h, "Unrecognized State: "));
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
        nv8 a = rff.a(this.A, cw8Var.q());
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
        fv8 fv8Var = obj;
        if (!this.y.isEmpty() && rq2.b(2, this.x)) {
            j4 &= -17;
        }
        if (!this.y.isEmpty() && rq2.b(3, this.x)) {
            j4 &= -33;
        }
        if (!z) {
            j4 &= -257;
        }
        long j5 = j4;
        long j6 = -1;
        if (cw8Var.m0(17)) {
            int l0 = cw8Var.l0();
            int i8 = je6.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f2 = cw8Var.j().a;
        if (cw8Var.g() && z) {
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
        g57 S0 = cw8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            cw8Var.k();
            j6 = cw8Var.b0();
            j2 = j6;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            rq2 rq2Var = (rq2) this.x.get(i9);
            mqa mqaVar = rq2Var.a;
            Bundle bundle2 = rq2Var.d;
            if (mqaVar != null) {
                Bundle bundle3 = mqaVar.c;
                String str3 = mqaVar.b;
                if (rq2Var.f && mqaVar.a == 0) {
                    nqa nqaVar = this.z;
                    if ((mqaVar != null && nqaVar.a.contains(mqaVar)) || (((i5 = rq2Var.b) != -1 && a.a(i5)) || rq2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (!TextUtils.isEmpty(str3)) {
                            nn6.k("You must specify a name to build a CustomAction");
                            return fv8Var;
                        }
                        nn6.k("You must specify an action to build a CustomAction");
                        return fv8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = je6.a;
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
            str = fv8Var;
            i3 = 0;
        }
        return new fv8(i2, j2, j6, f, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    @Override
    public final void g(java.lang.String r7, android.os.Bundle r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.na7.g(java.lang.String, android.os.Bundle):void");
    }

    public final void g0(int i, ma7 ma7Var, oa7 oa7Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (oa7Var == null) {
            v0e.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
            return;
        }
        m0(new np3(this, oa7Var, i, ma7Var, z));
    }

    @Override
    public final void h() {
        g0(12, new aa7(this, (byte) 5), ((e97) this.p.a).c(), true);
    }

    public final void h0(final mqa mqaVar, final int i, final ma7 ma7Var, final oa7 oa7Var) {
        if (oa7Var == null) {
            StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
            Object obj = mqaVar;
            if (mqaVar == null) {
                obj = Integer.valueOf(i);
            }
            sb.append(obj);
            v0e.b("MediaSessionLegacyStub", sb.toString());
            return;
        }
        m0(new Runnable() {
            @Override
            public final void run() {
                final na7 na7Var = na7.this;
                final mqa mqaVar2 = mqaVar;
                final char c = i;
                final ma7 ma7Var2 = ma7Var;
                na7Var.j0(oa7Var, new ma7() {
                    @Override
                    public final void a(v87 v87Var) {
                        ma7 ma7Var3 = ma7Var2;
                        p97 p97Var = na7.this.g;
                        mqa mqaVar3 = mqaVar2;
                        if (mqaVar3 != null) {
                            if (!p97Var.f0(v87Var, mqaVar3)) {
                                return;
                            }
                        } else if (!p97Var.e0(v87Var, c)) {
                            return;
                        }
                        try {
                            ma7Var3.a(v87Var);
                        } catch (RemoteException e) {
                            v0e.h("MediaSessionLegacyStub", "Exception in " + v87Var, e);
                        }
                    }
                });
            }
        });
    }

    @Override
    public final boolean i(android.content.Intent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.na7.i(android.content.Intent):boolean");
    }

    public final void j0(oa7 oa7Var, ma7 ma7Var) {
        if (this.j.i()) {
            return;
        }
        if (!((e97) this.p.a).a.isActive()) {
            v0e.g("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + oa7Var.a.b);
            return;
        }
        v87 Q = this.g.Q(oa7Var);
        if (Q != null) {
            c1 c1Var = this.m;
            long j = this.t;
            c1Var.removeMessages(1001, Q);
            c1Var.sendMessageDelayed(c1Var.obtainMessage(1001, Q), j);
            try {
                ma7Var.a(Q);
            } catch (RemoteException e) {
                v0e.h("MediaSessionLegacyStub", "Exception in " + Q, e);
            }
        } else if (this.h.containsKey(oa7Var)) {
            List list = (List) this.i.get(oa7Var);
            list.getClass();
            list.add(ma7Var);
        } else {
            la7 la7Var = new la7(oa7Var);
            v87 v87Var = new v87(oa7Var, 0, 0, this.k.X(oa7Var), la7Var, Bundle.EMPTY);
            uj6 l = this.j.l(v87Var);
            Future future = (Future) this.h.put(oa7Var, l);
            ArrayList arrayList = new ArrayList();
            arrayList.add(ma7Var);
            this.i.put(oa7Var, arrayList);
            l.b(new a15(l, new re3(this, oa7Var, la7Var, v87Var), (byte) 0), new zh2(this, (byte) 3));
        }
    }

    @Override
    public final void k() {
        g0(1, new aa7(this, (byte) 12), ((e97) this.p.a).c(), true);
    }

    public final void k0(final g57 g57Var, final boolean z, final boolean z2) {
        g0(31, new ma7() {
            @Override
            public final void a(v87 v87Var) {
                na7 na7Var = na7.this;
                msa o = na7Var.j.o(v87Var, uz5.u(g57Var), -1, -9223372036854775807L);
                w84 w84Var = new w84(na7Var, v87Var, z, z2);
                o.b(new a15(o, w84Var, (byte) 0), new zh2(na7Var, (byte) 3));
            }
        }, ((e97) this.p.a).c(), false);
    }

    public final boolean l0() {
        w97 w97Var = this.j;
        w97Var.t();
        cw8 cw8Var = w97Var.t;
        if (this.A.a(17) && cw8Var.q().a(17)) {
            return true;
        }
        return false;
    }

    public final void m0(Runnable runnable) {
        ovc.c0(this.j.l, runnable);
    }

    @Override
    public final void n() {
        g0(1, new aa7(this, (byte) 6), ((e97) this.p.a).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        w97 w97Var = this.j;
        o97 o97Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((e97) o97Var.a).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", w97Var.b);
                intent.setComponent(componentName);
                ((e97) o97Var.a).a.setMediaButtonReceiver(PendingIntent.getBroadcast(w97Var.f, 0, intent, B));
            }
        }
        vk vkVar = this.q;
        if (vkVar != null) {
            w97Var.f.unregisterReceiver(vkVar);
        }
        wk wkVar = this.o;
        if (wkVar != null && !wkVar.f.getAndSet(true)) {
            wkVar.c.execute(new uk(wkVar, (byte) 0));
        }
        e97 e97Var = (e97) o97Var.a;
        MediaSession mediaSession = e97Var.a;
        e97Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                v0e.h("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        e97Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        wk wkVar;
        int i;
        uz5 uz5Var = this.y;
        nqa nqaVar = this.z;
        nv8 nv8Var = this.A;
        String str = rq2.h;
        ?? nz5Var = new nz5(4);
        for (int i2 = 0; i2 < uz5Var.size(); i2++) {
            rq2 rq2Var = (rq2) uz5Var.get(i2);
            mqa mqaVar = rq2Var.a;
            if ((mqaVar != null && nqaVar.a.contains(mqaVar)) || ((i = rq2Var.b) != -1 && nv8Var.a(i))) {
                nz5Var.c(rq2Var);
            } else {
                if (rq2Var.f) {
                    rq2Var = new rq2(rq2Var.a, rq2Var.b, rq2Var.c, new Bundle(rq2Var.d), false, rq2Var.e, rq2Var.g);
                }
                nz5Var.c(rq2Var);
            }
        }
        this.x = rq2.f(nz5Var.g());
        boolean z = this.n;
        Bundle bundle = this.w;
        boolean z2 = true;
        if (!z || ((wkVar = this.o) != null && wkVar.e.get())) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !rq2.b(2, this.x));
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !rq2.b(3, this.x));
            return;
        }
        bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.x.isEmpty() || rq2.b(2, this.x)) ? false : false);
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
        ((e97) this.p.a).a.setExtras(bundle);
    }

    @Override
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(cw8 cw8Var) {
        m0(new ia7(this, cw8Var, (byte) 1));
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
        g0(2, new aa7(this, (byte) 7), ((e97) this.p.a).c(), true);
    }

    @Override
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}
