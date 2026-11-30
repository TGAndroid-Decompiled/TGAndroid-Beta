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
public final class uz6 extends hy6 {
    public static final int B;
    public bi8 A;
    public final vy6 g;
    public final ps h;
    public final ps i;
    public final cz6 j;
    public final kp9 k;
    public final a70 l;
    public final d1 m;
    public final boolean n;
    public final ak o;
    public final uy6 p;
    public final zj q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public a70 u;
    public byte v;
    public final Bundle w;
    public op5 x;
    public op5 y;
    public vba z;

    static {
        int i;
        if (Build.VERSION.SDK_INT >= 31) {
            i = 33554432;
        } else {
            i = 0;
        }
        B = i;
    }

    public uz6(defpackage.cz6 r14, android.net.Uri r15, android.os.Handler r16, android.os.Bundle r17, defpackage.rb9 r18, defpackage.rb9 r19, defpackage.vba r20, defpackage.bi8 r21, android.os.Bundle r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uz6.<init>(cz6, android.net.Uri, android.os.Handler, android.os.Bundle, rb9, rb9, vba, bi8, android.os.Bundle):void");
    }

    public static ju6 e0(String str, Uri uri, String str2, Bundle bundle) {
        wt6 wt6Var = new wt6();
        if (str == null) {
            str = "";
        }
        wt6Var.a = str;
        zm3 zm3Var = new zm3((byte) 16, false);
        zm3Var.b = uri;
        zm3Var.c = str2;
        zm3Var.d = bundle;
        wt6Var.i = new fu6(zm3Var);
        return wt6Var.a();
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
    public final void E(rt6 rt6Var) {
        if (rt6Var == null) {
            return;
        }
        g0(20, new lz6(this, rt6Var, (byte) 1), ((ky6) this.p.b).c(), true);
    }

    @Override
    public final void F() {
        g0(11, new gz6(this, (byte) 4), ((ky6) this.p.b).c(), true);
    }

    @Override
    public final void G(long j) {
        g0(5, new fz6(this, j, (byte) 1), ((ky6) this.p.b).c(), true);
    }

    @Override
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new tz6() {
            @Override
            public final void a(by6 by6Var) {
                cz6 cz6Var = uz6.this.j;
                cz6Var.t();
                cz6Var.t.d(f);
            }
        }, ((ky6) this.p.b).c(), true);
    }

    @Override
    public final void K(c59 c59Var) {
        L(c59Var);
    }

    @Override
    public final void L(c59 c59Var) {
        a59 c = p36.c(c59Var);
        if (c == null) {
            bid.f("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + c59Var);
            return;
        }
        h0(null, 40010, new gz6(this, c), ((ky6) this.p.b).c());
    }

    @Override
    public final void M(int i) {
        g0(15, new iz6(this, i, (byte) 0), ((ky6) this.p.b).c(), true);
    }

    @Override
    public final void P(int i) {
        g0(14, new iz6(this, i, (byte) 1), ((ky6) this.p.b).c(), true);
    }

    @Override
    public final void S() {
        cz6 cz6Var = this.j;
        cz6Var.t();
        boolean m0 = cz6Var.t.m0(9);
        uy6 uy6Var = this.p;
        if (m0) {
            g0(9, new gz6(this, (byte) 10), ((ky6) uy6Var.b).c(), true);
        } else {
            g0(8, new gz6(this, (byte) 11), ((ky6) uy6Var.b).c(), true);
        }
    }

    @Override
    public final void V() {
        cz6 cz6Var = this.j;
        cz6Var.t();
        boolean m0 = cz6Var.t.m0(7);
        uy6 uy6Var = this.p;
        if (m0) {
            g0(7, new gz6(this, (byte) 2), ((ky6) uy6Var.b).c(), true);
        } else {
            g0(6, new gz6(this, (byte) 3), ((ky6) uy6Var.b).c(), true);
        }
    }

    @Override
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new fz6(this, j, (byte) 0), ((ky6) this.p.b).c(), true);
    }

    @Override
    public final void b0() {
        g0(3, new gz6(this, (byte) 8), ((ky6) this.p.b).c(), true);
    }

    @Override
    public final void c(rt6 rt6Var) {
        if (rt6Var != null) {
            g0(20, new hz6(this, rt6Var, -1), ((ky6) this.p.b).c(), false);
        }
    }

    @Override
    public final void d(rt6 rt6Var, int i) {
        if (rt6Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new hz6(this, rt6Var, i), ((ky6) this.p.b).c(), false);
            }
        }
    }

    @Override
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") && resultReceiver != null) {
            xca xcaVar = this.j.j;
            xcaVar.getClass();
            Bundle bundle2 = new Bundle();
            yca ycaVar = xcaVar.a;
            bundle2.putInt(xca.b, 0);
            String str2 = xca.c;
            Bundle bundle3 = new Bundle();
            bundle3.putInt(yca.f, ycaVar.a);
            bundle3.putInt(yca.g, 0);
            bundle3.putInt(yca.h, 1011001300);
            bundle3.putString(yca.i, ycaVar.b);
            bundle3.putString(yca.j, "");
            bundle3.putBinder(yca.l, ycaVar.c);
            bundle3.putParcelable(yca.k, null);
            bundle3.putBundle(yca.m, ycaVar.d);
            bundle3.putInt(yca.n, 10);
            MediaSession.Token token = ycaVar.e;
            if (token != null) {
                bundle3.putParcelable(yca.o, token);
            }
            bundle2.putBundle(str2, bundle3);
            resultReceiver.send(0, bundle2);
            return;
        }
        final uba ubaVar = new uba(str, Bundle.EMPTY);
        h0(ubaVar, 0, new tz6(ubaVar, bundle, resultReceiver) {
            public final Bundle b;
            public final ResultReceiver c;

            {
                this.b = bundle;
                this.c = resultReceiver;
            }

            @Override
            public final void a(by6 by6Var) {
                cz6 cz6Var = uz6.this.j;
                if (this.b == null) {
                    Bundle bundle4 = Bundle.EMPTY;
                }
                cp5 m = cz6Var.m(by6Var);
                ResultReceiver resultReceiver2 = this.c;
                if (resultReceiver2 != null) {
                    m.b(new ro6(m, resultReceiver2, (byte) 13), wo3.a);
                }
            }
        }, ((ky6) this.p.b).c());
    }

    public final uh8 f0(qi8 qi8Var) {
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
        n64 U = qi8Var.U();
        if (qi8Var.m0(16) && !qi8Var.P0()) {
            z = true;
        } else {
            z = false;
        }
        if (U == null && !xec.d0(qi8Var, this.s)) {
            z2 = false;
        } else {
            z2 = true;
        }
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = p36.a;
            if (qi8Var.U() != null) {
                i = 7;
            } else {
                int h = qi8Var.h();
                if (h != 1) {
                    if (h != 2) {
                        if (h != 3) {
                            if (h == 4) {
                                i = 1;
                            } else {
                                kr5.i(ck9.k(h, "Unrecognized State: "));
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
        bi8 a = lwe.a(this.A, qi8Var.q());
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
        uh8 uh8Var = obj;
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
        if (qi8Var.m0(17)) {
            int l0 = qi8Var.l0();
            int i8 = p36.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f2 = qi8Var.f().a;
        if (qi8Var.i() && z) {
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
        ju6 S0 = qi8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            qi8Var.k();
            j6 = qi8Var.b0();
            j2 = j6;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            kn2 kn2Var = (kn2) this.x.get(i9);
            uba ubaVar = kn2Var.a;
            Bundle bundle2 = kn2Var.d;
            if (ubaVar != null) {
                Bundle bundle3 = ubaVar.c;
                String str3 = ubaVar.b;
                if (kn2Var.f && ubaVar.a == 0) {
                    vba vbaVar = this.z;
                    if ((ubaVar != null && vbaVar.a.contains(ubaVar)) || (((i5 = kn2Var.b) != -1 && a.a(i5)) || kn2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (!TextUtils.isEmpty(str3)) {
                            kr5.i("You must specify a name to build a CustomAction");
                            return uh8Var;
                        }
                        kr5.i("You must specify an action to build a CustomAction");
                        return uh8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = p36.a;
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
            str = uh8Var;
            i3 = 0;
        }
        return new uh8(i2, j2, j6, f, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    @Override
    public final void g(java.lang.String r7, android.os.Bundle r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uz6.g(java.lang.String, android.os.Bundle):void");
    }

    public final void g0(int i, tz6 tz6Var, vz6 vz6Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (vz6Var == null) {
            bid.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
            return;
        }
        m0(new qk3(this, vz6Var, i, tz6Var, z));
    }

    @Override
    public final void h() {
        g0(12, new gz6(this, (byte) 5), ((ky6) this.p.b).c(), true);
    }

    public final void h0(final uba ubaVar, final int i, final tz6 tz6Var, final vz6 vz6Var) {
        if (vz6Var == null) {
            StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
            Object obj = ubaVar;
            if (ubaVar == null) {
                obj = Integer.valueOf(i);
            }
            sb.append(obj);
            bid.b("MediaSessionLegacyStub", sb.toString());
            return;
        }
        m0(new Runnable() {
            @Override
            public final void run() {
                final uz6 uz6Var = uz6.this;
                final uba ubaVar2 = ubaVar;
                final char c = i;
                final tz6 tz6Var2 = tz6Var;
                uz6Var.j0(vz6Var, new tz6() {
                    @Override
                    public final void a(by6 by6Var) {
                        tz6 tz6Var3 = tz6Var2;
                        vy6 vy6Var = uz6.this.g;
                        uba ubaVar3 = ubaVar2;
                        if (ubaVar3 != null) {
                            if (!vy6Var.c0(by6Var, ubaVar3)) {
                                return;
                            }
                        } else if (!vy6Var.b0(by6Var, c)) {
                            return;
                        }
                        try {
                            tz6Var3.a(by6Var);
                        } catch (RemoteException e) {
                            bid.g("MediaSessionLegacyStub", "Exception in " + by6Var, e);
                        }
                    }
                });
            }
        });
    }

    @Override
    public final boolean i(android.content.Intent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uz6.i(android.content.Intent):boolean");
    }

    public final void j0(vz6 vz6Var, tz6 tz6Var) {
        if (this.j.i()) {
            return;
        }
        if (!((ky6) this.p.b).a.isActive()) {
            bid.f("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + vz6Var.a.b);
            return;
        }
        by6 M = this.g.M(vz6Var);
        if (M != null) {
            d1 d1Var = this.m;
            long j = this.t;
            d1Var.removeMessages(1001, M);
            d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, M), j);
            try {
                tz6Var.a(M);
            } catch (RemoteException e) {
                bid.g("MediaSessionLegacyStub", "Exception in " + M, e);
            }
        } else if (this.h.containsKey(vz6Var)) {
            List list = (List) this.i.get(vz6Var);
            list.getClass();
            list.add(tz6Var);
        } else {
            rz6 rz6Var = new rz6(vz6Var);
            by6 by6Var = new by6(vz6Var, 0, 0, this.k.K0(vz6Var), rz6Var, Bundle.EMPTY);
            a96 l = this.j.l(by6Var);
            Future future = (Future) this.h.put(vz6Var, l);
            ArrayList arrayList = new ArrayList();
            arrayList.add(tz6Var);
            this.i.put(vz6Var, arrayList);
            l.b(new ut4(l, new zm3(this, vz6Var, rz6Var, by6Var), (byte) 0), new ye2(this, (byte) 4));
        }
    }

    @Override
    public final void k() {
        g0(1, new gz6(this, (byte) 12), ((ky6) this.p.b).c(), true);
    }

    public final void k0(final ju6 ju6Var, final boolean z, final boolean z2) {
        g0(31, new tz6() {
            @Override
            public final void a(by6 by6Var) {
                uz6 uz6Var = uz6.this;
                tda o = uz6Var.j.o(by6Var, op5.u(ju6Var), -1, -9223372036854775807L);
                ?? obj = new Object();
                obj.d = uz6Var;
                obj.c = by6Var;
                obj.a = z;
                obj.b = z2;
                o.b(new ut4(o, (Object) obj, (byte) 0), new ye2(uz6Var, (byte) 4));
            }
        }, ((ky6) this.p.b).c(), false);
    }

    public final boolean l0() {
        cz6 cz6Var = this.j;
        cz6Var.t();
        qi8 qi8Var = cz6Var.t;
        if (this.A.a(17) && qi8Var.q().a(17)) {
            return true;
        }
        return false;
    }

    public final void m0(Runnable runnable) {
        xec.X(this.j.l, runnable);
    }

    @Override
    public final void n() {
        g0(1, new gz6(this, (byte) 6), ((ky6) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        cz6 cz6Var = this.j;
        uy6 uy6Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((ky6) uy6Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", cz6Var.b);
                intent.setComponent(componentName);
                ((ky6) uy6Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(cz6Var.f, 0, intent, B));
            }
        }
        zj zjVar = this.q;
        if (zjVar != null) {
            cz6Var.f.unregisterReceiver(zjVar);
        }
        ak akVar = this.o;
        if (akVar != null && !akVar.f.getAndSet(true)) {
            akVar.c.execute(new yj(akVar, (byte) 0));
        }
        ky6 ky6Var = (ky6) uy6Var.b;
        MediaSession mediaSession = ky6Var.a;
        ky6Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                bid.g("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        ky6Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        ak akVar;
        int i;
        op5 op5Var = this.y;
        vba vbaVar = this.z;
        bi8 bi8Var = this.A;
        String str = kn2.h;
        ?? gp5Var = new gp5(4);
        for (int i2 = 0; i2 < op5Var.size(); i2++) {
            kn2 kn2Var = (kn2) op5Var.get(i2);
            uba ubaVar = kn2Var.a;
            if ((ubaVar != null && vbaVar.a.contains(ubaVar)) || ((i = kn2Var.b) != -1 && bi8Var.a(i))) {
                gp5Var.c(kn2Var);
            } else {
                if (kn2Var.f) {
                    kn2Var = new kn2(kn2Var.a, kn2Var.b, kn2Var.c, new Bundle(kn2Var.d), false, kn2Var.e, kn2Var.g);
                }
                gp5Var.c(kn2Var);
            }
        }
        this.x = kn2.f(gp5Var.f());
        boolean z = this.n;
        Bundle bundle = this.w;
        boolean z2 = true;
        if (!z || ((akVar = this.o) != null && akVar.e.get())) {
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
        ((ky6) this.p.b).a.setExtras(bundle);
    }

    @Override
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(qi8 qi8Var) {
        m0(new oz6(this, qi8Var, (byte) 1));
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
        g0(2, new gz6(this, (byte) 7), ((ky6) this.p.b).c(), true);
    }

    @Override
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}
