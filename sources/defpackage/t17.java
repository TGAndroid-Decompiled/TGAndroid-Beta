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
public final class t17 extends g07 {
    public static final int B;
    public pk8 A;
    public final u07 g;
    public final os h;
    public final os i;
    public final b17 j;
    public final vr9 k;
    public final k70 l;
    public final d1 m;
    public final boolean n;
    public final ak o;
    public final t07 p;
    public final zj q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public k70 u;
    public byte v;
    public final Bundle w;
    public or5 x;
    public or5 y;
    public gea z;

    static {
        int i;
        if (Build.VERSION.SDK_INT >= 31) {
            i = 33554432;
        } else {
            i = 0;
        }
        B = i;
    }

    public t17(defpackage.b17 r14, android.net.Uri r15, android.os.Handler r16, android.os.Bundle r17, defpackage.de9 r18, defpackage.de9 r19, defpackage.gea r20, defpackage.pk8 r21, android.os.Bundle r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t17.<init>(b17, android.net.Uri, android.os.Handler, android.os.Bundle, de9, de9, gea, pk8, android.os.Bundle):void");
    }

    public static iw6 e0(String str, Uri uri, String str2, Bundle bundle) {
        vv6 vv6Var = new vv6();
        if (str == null) {
            str = "";
        }
        vv6Var.a = str;
        un3 un3Var = new un3((byte) 17, false);
        un3Var.b = uri;
        un3Var.c = str2;
        un3Var.d = bundle;
        vv6Var.i = new ew6(un3Var);
        return vv6Var.a();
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
    public final void E(qv6 qv6Var) {
        if (qv6Var == null) {
            return;
        }
        g0(20, new k17(this, qv6Var, (byte) 1), ((j07) this.p.b).c(), true);
    }

    @Override
    public final void F() {
        g0(11, new f17(this, (byte) 4), ((j07) this.p.b).c(), true);
    }

    @Override
    public final void G(long j) {
        g0(5, new e17(this, j, (byte) 1), ((j07) this.p.b).c(), true);
    }

    @Override
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new s17() {
            @Override
            public final void a(a07 a07Var) {
                b17 b17Var = t17.this.j;
                b17Var.t();
                b17Var.t.e(f);
            }
        }, ((j07) this.p.b).c(), true);
    }

    @Override
    public final void K(m79 m79Var) {
        L(m79Var);
    }

    @Override
    public final void L(m79 m79Var) {
        k79 c = p56.c(m79Var);
        if (c == null) {
            bld.f("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + m79Var);
            return;
        }
        h0(null, 40010, new f17(this, c), ((j07) this.p.b).c());
    }

    @Override
    public final void M(int i) {
        g0(15, new h17(this, i, (byte) 0), ((j07) this.p.b).c(), true);
    }

    @Override
    public final void P(int i) {
        g0(14, new h17(this, i, (byte) 1), ((j07) this.p.b).c(), true);
    }

    @Override
    public final void S() {
        b17 b17Var = this.j;
        b17Var.t();
        boolean m0 = b17Var.t.m0(9);
        t07 t07Var = this.p;
        if (m0) {
            g0(9, new f17(this, (byte) 10), ((j07) t07Var.b).c(), true);
        } else {
            g0(8, new f17(this, (byte) 11), ((j07) t07Var.b).c(), true);
        }
    }

    @Override
    public final void V() {
        b17 b17Var = this.j;
        b17Var.t();
        boolean m0 = b17Var.t.m0(7);
        t07 t07Var = this.p;
        if (m0) {
            g0(7, new f17(this, (byte) 2), ((j07) t07Var.b).c(), true);
        } else {
            g0(6, new f17(this, (byte) 3), ((j07) t07Var.b).c(), true);
        }
    }

    @Override
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new e17(this, j, (byte) 0), ((j07) this.p.b).c(), true);
    }

    @Override
    public final void b0() {
        g0(3, new f17(this, (byte) 8), ((j07) this.p.b).c(), true);
    }

    @Override
    public final void c(qv6 qv6Var) {
        if (qv6Var != null) {
            g0(20, new g17(this, qv6Var, -1), ((j07) this.p.b).c(), false);
        }
    }

    @Override
    public final void d(qv6 qv6Var, int i) {
        if (qv6Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new g17(this, qv6Var, i), ((j07) this.p.b).c(), false);
            }
        }
    }

    @Override
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") && resultReceiver != null) {
            ifa ifaVar = this.j.j;
            ifaVar.getClass();
            Bundle bundle2 = new Bundle();
            jfa jfaVar = ifaVar.a;
            bundle2.putInt(ifa.b, 0);
            String str2 = ifa.c;
            Bundle bundle3 = new Bundle();
            bundle3.putInt(jfa.f, jfaVar.a);
            bundle3.putInt(jfa.g, 0);
            bundle3.putInt(jfa.h, 1011001300);
            bundle3.putString(jfa.i, jfaVar.b);
            bundle3.putString(jfa.j, "");
            bundle3.putBinder(jfa.l, jfaVar.c);
            bundle3.putParcelable(jfa.k, null);
            bundle3.putBundle(jfa.m, jfaVar.d);
            bundle3.putInt(jfa.n, 10);
            MediaSession.Token token = jfaVar.e;
            if (token != null) {
                bundle3.putParcelable(jfa.o, token);
            }
            bundle2.putBundle(str2, bundle3);
            resultReceiver.send(0, bundle2);
            return;
        }
        final fea feaVar = new fea(str, Bundle.EMPTY);
        h0(feaVar, 0, new s17(feaVar, bundle, resultReceiver) {
            public final Bundle b;
            public final ResultReceiver c;

            {
                this.b = bundle;
                this.c = resultReceiver;
            }

            @Override
            public final void a(a07 a07Var) {
                b17 b17Var = t17.this.j;
                if (this.b == null) {
                    Bundle bundle4 = Bundle.EMPTY;
                }
                cr5 m = b17Var.m(a07Var);
                ResultReceiver resultReceiver2 = this.c;
                if (resultReceiver2 != null) {
                    m.b(new sq6(m, resultReceiver2, (byte) 13), sp3.a);
                }
            }
        }, ((j07) this.p.b).c());
    }

    public final ik8 f0(el8 el8Var) {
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
        k74 U = el8Var.U();
        if (el8Var.m0(16) && !el8Var.P0()) {
            z = true;
        } else {
            z = false;
        }
        if (U == null && !mhc.d0(el8Var, this.s)) {
            z2 = false;
        } else {
            z2 = true;
        }
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = p56.a;
            if (el8Var.U() != null) {
                i = 7;
            } else {
                int h = el8Var.h();
                if (h != 1) {
                    if (h != 2) {
                        if (h != 3) {
                            if (h == 4) {
                                i = 1;
                            } else {
                                te6.i(nm9.j(h, "Unrecognized State: "));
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
        pk8 a = mze.a(this.A, el8Var.q());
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
        ik8 ik8Var = obj;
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
        if (el8Var.m0(17)) {
            int l0 = el8Var.l0();
            int i8 = p56.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f2 = el8Var.i().a;
        if (el8Var.g() && z) {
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
        iw6 S0 = el8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            el8Var.k();
            j6 = el8Var.b0();
            j2 = j6;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            eo2 eo2Var = (eo2) this.x.get(i9);
            fea feaVar = eo2Var.a;
            Bundle bundle2 = eo2Var.d;
            if (feaVar != null) {
                Bundle bundle3 = feaVar.c;
                String str3 = feaVar.b;
                if (eo2Var.f && feaVar.a == 0) {
                    gea geaVar = this.z;
                    if ((feaVar != null && geaVar.a.contains(feaVar)) || (((i5 = eo2Var.b) != -1 && a.a(i5)) || eo2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (!TextUtils.isEmpty(str3)) {
                            te6.i("You must specify a name to build a CustomAction");
                            return ik8Var;
                        }
                        te6.i("You must specify an action to build a CustomAction");
                        return ik8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = p56.a;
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
            str = ik8Var;
            i3 = 0;
        }
        return new ik8(i2, j2, j6, f, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    @Override
    public final void g(java.lang.String r7, android.os.Bundle r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t17.g(java.lang.String, android.os.Bundle):void");
    }

    public final void g0(int i, s17 s17Var, u17 u17Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (u17Var == null) {
            bld.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
            return;
        }
        m0(new kl3(this, u17Var, i, s17Var, z));
    }

    @Override
    public final void h() {
        g0(12, new f17(this, (byte) 5), ((j07) this.p.b).c(), true);
    }

    public final void h0(final fea feaVar, final int i, final s17 s17Var, final u17 u17Var) {
        if (u17Var == null) {
            StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
            Object obj = feaVar;
            if (feaVar == null) {
                obj = Integer.valueOf(i);
            }
            sb.append(obj);
            bld.b("MediaSessionLegacyStub", sb.toString());
            return;
        }
        m0(new Runnable() {
            @Override
            public final void run() {
                final t17 t17Var = t17.this;
                final fea feaVar2 = feaVar;
                final char c = i;
                final s17 s17Var2 = s17Var;
                t17Var.j0(u17Var, new s17() {
                    @Override
                    public final void a(a07 a07Var) {
                        s17 s17Var3 = s17Var2;
                        u07 u07Var = t17.this.g;
                        fea feaVar3 = feaVar2;
                        if (feaVar3 != null) {
                            if (!u07Var.d0(a07Var, feaVar3)) {
                                return;
                            }
                        } else if (!u07Var.c0(a07Var, c)) {
                            return;
                        }
                        try {
                            s17Var3.a(a07Var);
                        } catch (RemoteException e) {
                            bld.g("MediaSessionLegacyStub", "Exception in " + a07Var, e);
                        }
                    }
                });
            }
        });
    }

    @Override
    public final boolean i(android.content.Intent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t17.i(android.content.Intent):boolean");
    }

    public final void j0(u17 u17Var, s17 s17Var) {
        if (this.j.i()) {
            return;
        }
        if (!((j07) this.p.b).a.isActive()) {
            bld.f("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + u17Var.a.b);
            return;
        }
        a07 O = this.g.O(u17Var);
        if (O != null) {
            d1 d1Var = this.m;
            long j = this.t;
            d1Var.removeMessages(1001, O);
            d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, O), j);
            try {
                s17Var.a(O);
            } catch (RemoteException e) {
                bld.g("MediaSessionLegacyStub", "Exception in " + O, e);
            }
        } else if (this.h.containsKey(u17Var)) {
            List list = (List) this.i.get(u17Var);
            list.getClass();
            list.add(s17Var);
        } else {
            q17 q17Var = new q17(u17Var);
            a07 a07Var = new a07(u17Var, 0, 0, this.k.B(u17Var), q17Var, Bundle.EMPTY);
            bb6 l = this.j.l(a07Var);
            Future future = (Future) this.h.put(u17Var, l);
            ArrayList arrayList = new ArrayList();
            arrayList.add(s17Var);
            this.i.put(u17Var, arrayList);
            l.b(new vu4(l, new un3(this, u17Var, q17Var, a07Var), (byte) 0), new sf2(this, (byte) 4));
        }
    }

    @Override
    public final void k() {
        g0(1, new f17(this, (byte) 12), ((j07) this.p.b).c(), true);
    }

    public final void k0(final iw6 iw6Var, final boolean z, final boolean z2) {
        g0(31, new s17() {
            @Override
            public final void a(a07 a07Var) {
                t17 t17Var = t17.this;
                ega o = t17Var.j.o(a07Var, or5.u(iw6Var), -1, -9223372036854775807L);
                ?? obj = new Object();
                obj.d = t17Var;
                obj.c = a07Var;
                obj.a = z;
                obj.b = z2;
                o.b(new vu4(o, (Object) obj, (byte) 0), new sf2(t17Var, (byte) 4));
            }
        }, ((j07) this.p.b).c(), false);
    }

    public final boolean l0() {
        b17 b17Var = this.j;
        b17Var.t();
        el8 el8Var = b17Var.t;
        if (this.A.a(17) && el8Var.q().a(17)) {
            return true;
        }
        return false;
    }

    public final void m0(Runnable runnable) {
        mhc.X(this.j.l, runnable);
    }

    @Override
    public final void n() {
        g0(1, new f17(this, (byte) 6), ((j07) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        b17 b17Var = this.j;
        t07 t07Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((j07) t07Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", b17Var.b);
                intent.setComponent(componentName);
                ((j07) t07Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(b17Var.f, 0, intent, B));
            }
        }
        zj zjVar = this.q;
        if (zjVar != null) {
            b17Var.f.unregisterReceiver(zjVar);
        }
        ak akVar = this.o;
        if (akVar != null && !akVar.f.getAndSet(true)) {
            akVar.c.execute(new yj(akVar, (byte) 0));
        }
        j07 j07Var = (j07) t07Var.b;
        MediaSession mediaSession = j07Var.a;
        j07Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                bld.g("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        j07Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        ak akVar;
        int i;
        or5 or5Var = this.y;
        gea geaVar = this.z;
        pk8 pk8Var = this.A;
        String str = eo2.h;
        ?? gr5Var = new gr5(4);
        for (int i2 = 0; i2 < or5Var.size(); i2++) {
            eo2 eo2Var = (eo2) or5Var.get(i2);
            fea feaVar = eo2Var.a;
            if ((feaVar != null && geaVar.a.contains(feaVar)) || ((i = eo2Var.b) != -1 && pk8Var.a(i))) {
                gr5Var.c(eo2Var);
            } else {
                if (eo2Var.f) {
                    eo2Var = new eo2(eo2Var.a, eo2Var.b, eo2Var.c, new Bundle(eo2Var.d), false, eo2Var.e, eo2Var.g);
                }
                gr5Var.c(eo2Var);
            }
        }
        this.x = eo2.f(gr5Var.f());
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
        ((j07) this.p.b).a.setExtras(bundle);
    }

    @Override
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(el8 el8Var) {
        m0(new n17(this, el8Var, (byte) 1));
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
        g0(2, new f17(this, (byte) 7), ((j07) this.p.b).c(), true);
    }

    @Override
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}
