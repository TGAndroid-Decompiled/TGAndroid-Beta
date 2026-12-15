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
public final class u47 extends h37 {
    public static final int B;
    public to8 A;
    public final v37 g;
    public final pt h;
    public final pt i;
    public final d47 j;
    public final yv9 k;
    public final j80 l;
    public final d1 m;
    public final boolean n;
    public final vk o;
    public final u37 p;
    public final uk q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public j80 u;
    public byte v;
    public final Bundle w;
    public yu5 x;
    public yu5 y;
    public nia z;

    static {
        int i;
        if (Build.VERSION.SDK_INT >= 31) {
            i = 33554432;
        } else {
            i = 0;
        }
        B = i;
    }

    public u47(defpackage.d47 r14, android.net.Uri r15, android.os.Handler r16, android.os.Bundle r17, defpackage.ii9 r18, defpackage.ii9 r19, defpackage.nia r20, defpackage.to8 r21, android.os.Bundle r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u47.<init>(d47, android.net.Uri, android.os.Handler, android.os.Bundle, ii9, ii9, nia, to8, android.os.Bundle):void");
    }

    public static kz6 e0(String str, Uri uri, String str2, Bundle bundle) {
        xy6 xy6Var = new xy6();
        if (str == null) {
            str = "";
        }
        xy6Var.a = str;
        lp3 lp3Var = new lp3((byte) 17, false);
        lp3Var.b = uri;
        lp3Var.c = str2;
        lp3Var.d = bundle;
        xy6Var.i = new gz6(lp3Var);
        return xy6Var.a();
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
    public final void E(sy6 sy6Var) {
        if (sy6Var == null) {
            return;
        }
        g0(20, new m47(this, sy6Var, (byte) 1), ((k37) this.p.b).c(), true);
    }

    @Override
    public final void F() {
        g0(11, new h47(this, (byte) 4), ((k37) this.p.b).c(), true);
    }

    @Override
    public final void G(long j) {
        g0(5, new g47(this, j, (byte) 1), ((k37) this.p.b).c(), true);
    }

    @Override
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new t47() {
            @Override
            public final void a(a37 a37Var) {
                d47 d47Var = u47.this.j;
                d47Var.t();
                d47Var.t.c(f);
            }
        }, ((k37) this.p.b).c(), true);
    }

    @Override
    public final void K(wb9 wb9Var) {
        L(wb9Var);
    }

    @Override
    public final void L(wb9 wb9Var) {
        ub9 c = c96.c(wb9Var);
        if (c == null) {
            jqd.f("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + wb9Var);
            return;
        }
        h0(null, 40010, new h47(this, c), ((k37) this.p.b).c());
    }

    @Override
    public final void M(int i) {
        g0(15, new j47(this, i, (byte) 0), ((k37) this.p.b).c(), true);
    }

    @Override
    public final void P(int i) {
        g0(14, new j47(this, i, (byte) 1), ((k37) this.p.b).c(), true);
    }

    @Override
    public final void S() {
        d47 d47Var = this.j;
        d47Var.t();
        boolean m0 = d47Var.t.m0(9);
        u37 u37Var = this.p;
        if (m0) {
            g0(9, new h47(this, (byte) 10), ((k37) u37Var.b).c(), true);
        } else {
            g0(8, new h47(this, (byte) 11), ((k37) u37Var.b).c(), true);
        }
    }

    @Override
    public final void V() {
        d47 d47Var = this.j;
        d47Var.t();
        boolean m0 = d47Var.t.m0(7);
        u37 u37Var = this.p;
        if (m0) {
            g0(7, new h47(this, (byte) 2), ((k37) u37Var.b).c(), true);
        } else {
            g0(6, new h47(this, (byte) 3), ((k37) u37Var.b).c(), true);
        }
    }

    @Override
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new g47(this, j, (byte) 0), ((k37) this.p.b).c(), true);
    }

    @Override
    public final void b0() {
        g0(3, new h47(this, (byte) 8), ((k37) this.p.b).c(), true);
    }

    @Override
    public final void c(sy6 sy6Var) {
        if (sy6Var != null) {
            g0(20, new i47(this, sy6Var, -1), ((k37) this.p.b).c(), false);
        }
    }

    @Override
    public final void d(sy6 sy6Var, int i) {
        if (sy6Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new i47(this, sy6Var, i), ((k37) this.p.b).c(), false);
            }
        }
    }

    @Override
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") && resultReceiver != null) {
            qja qjaVar = this.j.j;
            qjaVar.getClass();
            Bundle bundle2 = new Bundle();
            rja rjaVar = qjaVar.a;
            bundle2.putInt(qja.b, 0);
            String str2 = qja.c;
            Bundle bundle3 = new Bundle();
            bundle3.putInt(rja.f, rjaVar.a);
            bundle3.putInt(rja.g, 0);
            bundle3.putInt(rja.h, 1011001300);
            bundle3.putString(rja.i, rjaVar.b);
            bundle3.putString(rja.j, "");
            bundle3.putBinder(rja.l, rjaVar.c);
            bundle3.putParcelable(rja.k, null);
            bundle3.putBundle(rja.m, rjaVar.d);
            bundle3.putInt(rja.n, 10);
            MediaSession.Token token = rjaVar.e;
            if (token != null) {
                bundle3.putParcelable(rja.o, token);
            }
            bundle2.putBundle(str2, bundle3);
            resultReceiver.send(0, bundle2);
            return;
        }
        final mia miaVar = new mia(str, Bundle.EMPTY);
        h0(miaVar, 0, new t47(miaVar, bundle, resultReceiver) {
            public final Bundle b;
            public final ResultReceiver c;

            {
                this.b = bundle;
                this.c = resultReceiver;
            }

            @Override
            public final void a(a37 a37Var) {
                d47 d47Var = u47.this.j;
                if (this.b == null) {
                    Bundle bundle4 = Bundle.EMPTY;
                }
                mu5 m = d47Var.m(a37Var);
                ResultReceiver resultReceiver2 = this.c;
                if (resultReceiver2 != null) {
                    m.b(new no6(m, resultReceiver2, (byte) 17), lr3.a);
                }
            }
        }, ((k37) this.p.b).c());
    }

    public final mo8 f0(ip8 ip8Var) {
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
        c94 U = ip8Var.U();
        if (ip8Var.m0(16) && !ip8Var.P0()) {
            z = true;
        } else {
            z = false;
        }
        if (U == null && !nmc.d0(ip8Var, this.s)) {
            z2 = false;
        } else {
            z2 = true;
        }
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = c96.a;
            if (ip8Var.U() != null) {
                i = 7;
            } else {
                int h = ip8Var.h();
                if (h != 1) {
                    if (h != 2) {
                        if (h != 3) {
                            if (h == 4) {
                                i = 1;
                            } else {
                                gi6.j(ps9.j(h, "Unrecognized State: "));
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
        to8 a = w4f.a(this.A, ip8Var.q());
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
        mo8 mo8Var = obj;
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
        if (ip8Var.m0(17)) {
            int l0 = ip8Var.l0();
            int i8 = c96.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f2 = ip8Var.e().a;
        if (ip8Var.k() && z) {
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
        kz6 S0 = ip8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            ip8Var.n();
            j6 = ip8Var.b0();
            j2 = j6;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            np2 np2Var = (np2) this.x.get(i9);
            mia miaVar = np2Var.a;
            Bundle bundle2 = np2Var.d;
            if (miaVar != null) {
                Bundle bundle3 = miaVar.c;
                String str3 = miaVar.b;
                if (np2Var.f && miaVar.a == 0) {
                    nia niaVar = this.z;
                    if ((miaVar != null && niaVar.a.contains(miaVar)) || (((i5 = np2Var.b) != -1 && a.a(i5)) || np2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (!TextUtils.isEmpty(str3)) {
                            gi6.j("You must specify a name to build a CustomAction");
                            return mo8Var;
                        }
                        gi6.j("You must specify an action to build a CustomAction");
                        return mo8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = c96.a;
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
            str = mo8Var;
            i3 = 0;
        }
        return new mo8(i2, j2, j6, f, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    @Override
    public final void g(java.lang.String r7, android.os.Bundle r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u47.g(java.lang.String, android.os.Bundle):void");
    }

    public final void g0(int i, t47 t47Var, v47 v47Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (v47Var == null) {
            jqd.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
            return;
        }
        m0(new zm3(this, v47Var, i, t47Var, z));
    }

    @Override
    public final void h() {
        g0(12, new h47(this, (byte) 5), ((k37) this.p.b).c(), true);
    }

    public final void h0(final mia miaVar, final int i, final t47 t47Var, final v47 v47Var) {
        if (v47Var == null) {
            StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
            Object obj = miaVar;
            if (miaVar == null) {
                obj = Integer.valueOf(i);
            }
            sb.append(obj);
            jqd.b("MediaSessionLegacyStub", sb.toString());
            return;
        }
        m0(new Runnable() {
            @Override
            public final void run() {
                final u47 u47Var = u47.this;
                final mia miaVar2 = miaVar;
                final char c = i;
                final t47 t47Var2 = t47Var;
                u47Var.j0(v47Var, new t47() {
                    @Override
                    public final void a(a37 a37Var) {
                        t47 t47Var3 = t47Var2;
                        v37 v37Var = u47.this.g;
                        mia miaVar3 = miaVar2;
                        if (miaVar3 != null) {
                            if (!v37Var.b0(a37Var, miaVar3)) {
                                return;
                            }
                        } else if (!v37Var.a0(a37Var, c)) {
                            return;
                        }
                        try {
                            t47Var3.a(a37Var);
                        } catch (RemoteException e) {
                            jqd.g("MediaSessionLegacyStub", "Exception in " + a37Var, e);
                        }
                    }
                });
            }
        });
    }

    @Override
    public final boolean i(android.content.Intent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u47.i(android.content.Intent):boolean");
    }

    public final void j0(v47 v47Var, t47 t47Var) {
        if (this.j.i()) {
            return;
        }
        if (!((k37) this.p.b).a.isActive()) {
            jqd.f("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + v47Var.a.b);
            return;
        }
        a37 M = this.g.M(v47Var);
        if (M != null) {
            d1 d1Var = this.m;
            long j = this.t;
            d1Var.removeMessages(1001, M);
            d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, M), j);
            try {
                t47Var.a(M);
            } catch (RemoteException e) {
                jqd.g("MediaSessionLegacyStub", "Exception in " + M, e);
            }
        } else if (this.h.containsKey(v47Var)) {
            List list = (List) this.i.get(v47Var);
            list.getClass();
            list.add(t47Var);
        } else {
            s47 s47Var = new s47(v47Var);
            a37 a37Var = new a37(v47Var, 0, 0, this.k.F(v47Var), s47Var, Bundle.EMPTY);
            ne6 l = this.j.l(a37Var);
            Future future = (Future) this.h.put(v47Var, l);
            ArrayList arrayList = new ArrayList();
            arrayList.add(t47Var);
            this.i.put(v47Var, arrayList);
            l.b(new vw4(l, new lp3(this, v47Var, s47Var, a37Var), (byte) 0), new wg2(this, (byte) 4));
        }
    }

    @Override
    public final void k() {
        g0(1, new h47(this, (byte) 12), ((k37) this.p.b).c(), true);
    }

    public final void k0(final kz6 kz6Var, final boolean z, final boolean z2) {
        g0(31, new t47() {
            @Override
            public final void a(a37 a37Var) {
                u47 u47Var = u47.this;
                mka o = u47Var.j.o(a37Var, yu5.u(kz6Var), -1, -9223372036854775807L);
                ?? obj = new Object();
                obj.d = u47Var;
                obj.c = a37Var;
                obj.a = z;
                obj.b = z2;
                o.b(new vw4(o, (Object) obj, (byte) 0), new wg2(u47Var, (byte) 4));
            }
        }, ((k37) this.p.b).c(), false);
    }

    public final boolean l0() {
        d47 d47Var = this.j;
        d47Var.t();
        ip8 ip8Var = d47Var.t;
        if (this.A.a(17) && ip8Var.q().a(17)) {
            return true;
        }
        return false;
    }

    public final void m0(Runnable runnable) {
        nmc.X(this.j.l, runnable);
    }

    @Override
    public final void n() {
        g0(1, new h47(this, (byte) 6), ((k37) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        d47 d47Var = this.j;
        u37 u37Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((k37) u37Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", d47Var.b);
                intent.setComponent(componentName);
                ((k37) u37Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(d47Var.f, 0, intent, B));
            }
        }
        uk ukVar = this.q;
        if (ukVar != null) {
            d47Var.f.unregisterReceiver(ukVar);
        }
        vk vkVar = this.o;
        if (vkVar != null && !vkVar.f.getAndSet(true)) {
            vkVar.c.execute(new tk(vkVar, (byte) 0));
        }
        k37 k37Var = (k37) u37Var.b;
        MediaSession mediaSession = k37Var.a;
        k37Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                jqd.g("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        k37Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        vk vkVar;
        int i;
        yu5 yu5Var = this.y;
        nia niaVar = this.z;
        to8 to8Var = this.A;
        String str = np2.h;
        ?? qu5Var = new qu5(4);
        for (int i2 = 0; i2 < yu5Var.size(); i2++) {
            np2 np2Var = (np2) yu5Var.get(i2);
            mia miaVar = np2Var.a;
            if ((miaVar != null && niaVar.a.contains(miaVar)) || ((i = np2Var.b) != -1 && to8Var.a(i))) {
                qu5Var.c(np2Var);
            } else {
                if (np2Var.f) {
                    np2Var = new np2(np2Var.a, np2Var.b, np2Var.c, new Bundle(np2Var.d), false, np2Var.e, np2Var.g);
                }
                qu5Var.c(np2Var);
            }
        }
        this.x = np2.f(qu5Var.f());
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
        ((k37) this.p.b).a.setExtras(bundle);
    }

    @Override
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(ip8 ip8Var) {
        m0(new p47(this, ip8Var, (byte) 1));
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
        g0(2, new h47(this, (byte) 7), ((k37) this.p.b).c(), true);
    }

    @Override
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}
