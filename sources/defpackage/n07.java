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
public final class n07 extends az6 {
    public static final int B;
    public ki8 A;
    public final oz6 g;
    public final qt h;
    public final qt i;
    public final vz6 j;
    public final tp9 k;
    public final a80 l;
    public final d1 m;
    public final boolean n;
    public final bl o;
    public final nz6 p;
    public final al q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public a80 u;
    public byte v;
    public final Bundle w;
    public kq5 x;
    public kq5 y;
    public bca z;

    static {
        int i;
        if (Build.VERSION.SDK_INT >= 31) {
            i = 33554432;
        } else {
            i = 0;
        }
        B = i;
    }

    public n07(defpackage.vz6 r14, android.net.Uri r15, android.os.Handler r16, android.os.Bundle r17, defpackage.bc9 r18, defpackage.bc9 r19, defpackage.bca r20, defpackage.ki8 r21, android.os.Bundle r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n07.<init>(vz6, android.net.Uri, android.os.Handler, android.os.Bundle, bc9, bc9, bca, ki8, android.os.Bundle):void");
    }

    public static dv6 e0(String str, Uri uri, String str2, Bundle bundle) {
        qu6 qu6Var = new qu6();
        if (str == null) {
            str = "";
        }
        qu6Var.a = str;
        wn3 wn3Var = new wn3((byte) 17, false);
        wn3Var.b = uri;
        wn3Var.c = str2;
        wn3Var.d = bundle;
        qu6Var.i = new zu6(wn3Var);
        return qu6Var.a();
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
    public final void E(lu6 lu6Var) {
        if (lu6Var == null) {
            return;
        }
        g0(20, new e07(this, lu6Var, (byte) 1), ((dz6) this.p.b).c(), true);
    }

    @Override
    public final void F() {
        g0(11, new zz6(this, (byte) 4), ((dz6) this.p.b).c(), true);
    }

    @Override
    public final void G(long j) {
        g0(5, new yz6(this, j, (byte) 1), ((dz6) this.p.b).c(), true);
    }

    @Override
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new m07() {
            @Override
            public final void a(uy6 uy6Var) {
                vz6 vz6Var = n07.this.j;
                vz6Var.t();
                vz6Var.t.d(f);
            }
        }, ((dz6) this.p.b).c(), true);
    }

    @Override
    public final void K(j59 j59Var) {
        L(j59Var);
    }

    @Override
    public final void L(j59 j59Var) {
        h59 c = k46.c(j59Var);
        if (c == null) {
            rid.f("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + j59Var);
            return;
        }
        h0(null, 40010, new zz6(this, c), ((dz6) this.p.b).c());
    }

    @Override
    public final void M(int i) {
        g0(15, new b07(this, i, (byte) 0), ((dz6) this.p.b).c(), true);
    }

    @Override
    public final void P(int i) {
        g0(14, new b07(this, i, (byte) 1), ((dz6) this.p.b).c(), true);
    }

    @Override
    public final void S() {
        vz6 vz6Var = this.j;
        vz6Var.t();
        boolean m0 = vz6Var.t.m0(9);
        nz6 nz6Var = this.p;
        if (m0) {
            g0(9, new zz6(this, (byte) 10), ((dz6) nz6Var.b).c(), true);
        } else {
            g0(8, new zz6(this, (byte) 11), ((dz6) nz6Var.b).c(), true);
        }
    }

    @Override
    public final void V() {
        vz6 vz6Var = this.j;
        vz6Var.t();
        boolean m0 = vz6Var.t.m0(7);
        nz6 nz6Var = this.p;
        if (m0) {
            g0(7, new zz6(this, (byte) 2), ((dz6) nz6Var.b).c(), true);
        } else {
            g0(6, new zz6(this, (byte) 3), ((dz6) nz6Var.b).c(), true);
        }
    }

    @Override
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new yz6(this, j, (byte) 0), ((dz6) this.p.b).c(), true);
    }

    @Override
    public final void b0() {
        g0(3, new zz6(this, (byte) 8), ((dz6) this.p.b).c(), true);
    }

    @Override
    public final void c(lu6 lu6Var) {
        if (lu6Var != null) {
            g0(20, new a07(this, lu6Var, -1), ((dz6) this.p.b).c(), false);
        }
    }

    @Override
    public final void d(lu6 lu6Var, int i) {
        if (lu6Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new a07(this, lu6Var, i), ((dz6) this.p.b).c(), false);
            }
        }
    }

    @Override
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") && resultReceiver != null) {
            dda ddaVar = this.j.j;
            ddaVar.getClass();
            Bundle bundle2 = new Bundle();
            eda edaVar = ddaVar.a;
            bundle2.putInt(dda.b, 0);
            String str2 = dda.c;
            Bundle bundle3 = new Bundle();
            bundle3.putInt(eda.f, edaVar.a);
            bundle3.putInt(eda.g, 0);
            bundle3.putInt(eda.h, 1011001300);
            bundle3.putString(eda.i, edaVar.b);
            bundle3.putString(eda.j, "");
            bundle3.putBinder(eda.l, edaVar.c);
            bundle3.putParcelable(eda.k, null);
            bundle3.putBundle(eda.m, edaVar.d);
            bundle3.putInt(eda.n, 10);
            MediaSession.Token token = edaVar.e;
            if (token != null) {
                bundle3.putParcelable(eda.o, token);
            }
            bundle2.putBundle(str2, bundle3);
            resultReceiver.send(0, bundle2);
            return;
        }
        final aca acaVar = new aca(str, Bundle.EMPTY);
        h0(acaVar, 0, new m07(acaVar, bundle, resultReceiver) {
            public final Bundle b;
            public final ResultReceiver c;

            {
                this.b = bundle;
                this.c = resultReceiver;
            }

            @Override
            public final void a(uy6 uy6Var) {
                vz6 vz6Var = n07.this.j;
                if (this.b == null) {
                    Bundle bundle4 = Bundle.EMPTY;
                }
                yp5 m = vz6Var.m(uy6Var);
                ResultReceiver resultReceiver2 = this.c;
                if (resultReceiver2 != null) {
                    m.b(new mp6(m, resultReceiver2, (byte) 14), tp3.a);
                }
            }
        }, ((dz6) this.p.b).c());
    }

    public final di8 f0(zi8 zi8Var) {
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
        i74 U = zi8Var.U();
        if (zi8Var.m0(16) && !zi8Var.P0()) {
            z = true;
        } else {
            z = false;
        }
        if (U == null && !ifc.d0(zi8Var, this.s)) {
            z2 = false;
        } else {
            z2 = true;
        }
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = k46.a;
            if (zi8Var.U() != null) {
                i = 7;
            } else {
                int h = zi8Var.h();
                if (h != 1) {
                    if (h != 2) {
                        if (h != 3) {
                            if (h == 4) {
                                i = 1;
                            } else {
                                no5.i(mk9.k(h, "Unrecognized State: "));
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
        ki8 a = axe.a(this.A, zi8Var.q());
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
        di8 di8Var = obj;
        if (!this.y.isEmpty() && io2.b(2, this.x)) {
            j4 &= -17;
        }
        if (!this.y.isEmpty() && io2.b(3, this.x)) {
            j4 &= -33;
        }
        if (!z) {
            j4 &= -257;
        }
        long j5 = j4;
        long j6 = -1;
        if (zi8Var.m0(17)) {
            int l0 = zi8Var.l0();
            int i8 = k46.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f2 = zi8Var.f().a;
        if (zi8Var.i() && z) {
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
        dv6 S0 = zi8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            zi8Var.k();
            j6 = zi8Var.b0();
            j2 = j6;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            io2 io2Var = (io2) this.x.get(i9);
            aca acaVar = io2Var.a;
            Bundle bundle2 = io2Var.d;
            if (acaVar != null) {
                Bundle bundle3 = acaVar.c;
                String str3 = acaVar.b;
                if (io2Var.f && acaVar.a == 0) {
                    bca bcaVar = this.z;
                    if ((acaVar != null && bcaVar.a.contains(acaVar)) || (((i5 = io2Var.b) != -1 && a.a(i5)) || io2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (!TextUtils.isEmpty(str3)) {
                            no5.i("You must specify a name to build a CustomAction");
                            return di8Var;
                        }
                        no5.i("You must specify an action to build a CustomAction");
                        return di8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = k46.a;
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
            str = di8Var;
            i3 = 0;
        }
        return new di8(i2, j2, j6, f, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    @Override
    public final void g(java.lang.String r7, android.os.Bundle r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n07.g(java.lang.String, android.os.Bundle):void");
    }

    public final void g0(int i, m07 m07Var, o07 o07Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (o07Var == null) {
            rid.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
            return;
        }
        m0(new nl3(this, o07Var, i, m07Var, z));
    }

    @Override
    public final void h() {
        g0(12, new zz6(this, (byte) 5), ((dz6) this.p.b).c(), true);
    }

    public final void h0(final aca acaVar, final int i, final m07 m07Var, final o07 o07Var) {
        if (o07Var == null) {
            StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
            Object obj = acaVar;
            if (acaVar == null) {
                obj = Integer.valueOf(i);
            }
            sb.append(obj);
            rid.b("MediaSessionLegacyStub", sb.toString());
            return;
        }
        m0(new Runnable() {
            @Override
            public final void run() {
                final n07 n07Var = n07.this;
                final aca acaVar2 = acaVar;
                final char c = i;
                final m07 m07Var2 = m07Var;
                n07Var.j0(o07Var, new m07() {
                    @Override
                    public final void a(uy6 uy6Var) {
                        m07 m07Var3 = m07Var2;
                        oz6 oz6Var = n07.this.g;
                        aca acaVar3 = acaVar2;
                        if (acaVar3 != null) {
                            if (!oz6Var.a0(uy6Var, acaVar3)) {
                                return;
                            }
                        } else if (!oz6Var.Z(uy6Var, c)) {
                            return;
                        }
                        try {
                            m07Var3.a(uy6Var);
                        } catch (RemoteException e) {
                            rid.g("MediaSessionLegacyStub", "Exception in " + uy6Var, e);
                        }
                    }
                });
            }
        });
    }

    @Override
    public final boolean i(android.content.Intent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n07.i(android.content.Intent):boolean");
    }

    public final void j0(o07 o07Var, m07 m07Var) {
        if (this.j.i()) {
            return;
        }
        if (!((dz6) this.p.b).a.isActive()) {
            rid.f("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + o07Var.a.b);
            return;
        }
        uy6 M = this.g.M(o07Var);
        if (M != null) {
            d1 d1Var = this.m;
            long j = this.t;
            d1Var.removeMessages(1001, M);
            d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, M), j);
            try {
                m07Var.a(M);
            } catch (RemoteException e) {
                rid.g("MediaSessionLegacyStub", "Exception in " + M, e);
            }
        } else if (this.h.containsKey(o07Var)) {
            List list = (List) this.i.get(o07Var);
            list.getClass();
            list.add(m07Var);
        } else {
            k07 k07Var = new k07(o07Var);
            uy6 uy6Var = new uy6(o07Var, 0, 0, this.k.H0(o07Var), k07Var, Bundle.EMPTY);
            v96 l = this.j.l(uy6Var);
            Future future = (Future) this.h.put(o07Var, l);
            ArrayList arrayList = new ArrayList();
            arrayList.add(m07Var);
            this.i.put(o07Var, arrayList);
            l.b(new zt4(l, new wn3(this, o07Var, k07Var, uy6Var), (byte) 0), new vf2(this, (byte) 4));
        }
    }

    @Override
    public final void k() {
        g0(1, new zz6(this, (byte) 12), ((dz6) this.p.b).c(), true);
    }

    public final void k0(final dv6 dv6Var, final boolean z, final boolean z2) {
        g0(31, new m07() {
            @Override
            public final void a(uy6 uy6Var) {
                n07 n07Var = n07.this;
                zda o = n07Var.j.o(uy6Var, kq5.u(dv6Var), -1, -9223372036854775807L);
                ?? obj = new Object();
                obj.d = n07Var;
                obj.c = uy6Var;
                obj.a = z;
                obj.b = z2;
                o.b(new zt4(o, (Object) obj, (byte) 0), new vf2(n07Var, (byte) 4));
            }
        }, ((dz6) this.p.b).c(), false);
    }

    public final boolean l0() {
        vz6 vz6Var = this.j;
        vz6Var.t();
        zi8 zi8Var = vz6Var.t;
        if (this.A.a(17) && zi8Var.q().a(17)) {
            return true;
        }
        return false;
    }

    public final void m0(Runnable runnable) {
        ifc.X(this.j.l, runnable);
    }

    @Override
    public final void n() {
        g0(1, new zz6(this, (byte) 6), ((dz6) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        vz6 vz6Var = this.j;
        nz6 nz6Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((dz6) nz6Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", vz6Var.b);
                intent.setComponent(componentName);
                ((dz6) nz6Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(vz6Var.f, 0, intent, B));
            }
        }
        al alVar = this.q;
        if (alVar != null) {
            vz6Var.f.unregisterReceiver(alVar);
        }
        bl blVar = this.o;
        if (blVar != null && !blVar.f.getAndSet(true)) {
            blVar.c.execute(new zk(blVar, (byte) 0));
        }
        dz6 dz6Var = (dz6) nz6Var.b;
        MediaSession mediaSession = dz6Var.a;
        dz6Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                rid.g("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        dz6Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        bl blVar;
        int i;
        kq5 kq5Var = this.y;
        bca bcaVar = this.z;
        ki8 ki8Var = this.A;
        String str = io2.h;
        ?? cq5Var = new cq5(4);
        for (int i2 = 0; i2 < kq5Var.size(); i2++) {
            io2 io2Var = (io2) kq5Var.get(i2);
            aca acaVar = io2Var.a;
            if ((acaVar != null && bcaVar.a.contains(acaVar)) || ((i = io2Var.b) != -1 && ki8Var.a(i))) {
                cq5Var.c(io2Var);
            } else {
                if (io2Var.f) {
                    io2Var = new io2(io2Var.a, io2Var.b, io2Var.c, new Bundle(io2Var.d), false, io2Var.e, io2Var.g);
                }
                cq5Var.c(io2Var);
            }
        }
        this.x = io2.f(cq5Var.f());
        boolean z = this.n;
        Bundle bundle = this.w;
        boolean z2 = true;
        if (!z || ((blVar = this.o) != null && blVar.e.get())) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !io2.b(2, this.x));
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !io2.b(3, this.x));
            return;
        }
        bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.x.isEmpty() || io2.b(2, this.x)) ? false : false);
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
        ((dz6) this.p.b).a.setExtras(bundle);
    }

    @Override
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(zi8 zi8Var) {
        m0(new h07(this, zi8Var, (byte) 1));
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
        g0(2, new zz6(this, (byte) 7), ((dz6) this.p.b).c(), true);
    }

    @Override
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}
