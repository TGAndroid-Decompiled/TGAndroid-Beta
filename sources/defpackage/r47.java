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
public final class r47 extends e37 {
    public static final int B;
    public qo8 A;
    public final s37 g;
    public final pt h;
    public final pt i;
    public final a47 j;
    public final vv9 k;
    public final j80 l;
    public final d1 m;
    public final boolean n;
    public final vk o;
    public final r37 p;
    public final uk q;
    public final ComponentName r;
    public final boolean s;
    public volatile int t;
    public j80 u;
    public byte v;
    public final Bundle w;
    public wu5 x;
    public wu5 y;
    public kia z;

    static {
        int i;
        if (Build.VERSION.SDK_INT >= 31) {
            i = 33554432;
        } else {
            i = 0;
        }
        B = i;
    }

    public r47(defpackage.a47 r14, android.net.Uri r15, android.os.Handler r16, android.os.Bundle r17, defpackage.fi9 r18, defpackage.fi9 r19, defpackage.kia r20, defpackage.qo8 r21, android.os.Bundle r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r47.<init>(a47, android.net.Uri, android.os.Handler, android.os.Bundle, fi9, fi9, kia, qo8, android.os.Bundle):void");
    }

    public static hz6 e0(String str, Uri uri, String str2, Bundle bundle) {
        uy6 uy6Var = new uy6();
        if (str == null) {
            str = "";
        }
        uy6Var.a = str;
        jp3 jp3Var = new jp3((byte) 17, false);
        jp3Var.b = uri;
        jp3Var.c = str2;
        jp3Var.d = bundle;
        uy6Var.i = new dz6(jp3Var);
        return uy6Var.a();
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
    public final void E(py6 py6Var) {
        if (py6Var == null) {
            return;
        }
        g0(20, new j47(this, py6Var, (byte) 1), ((h37) this.p.b).c(), true);
    }

    @Override
    public final void F() {
        g0(11, new e47(this, (byte) 4), ((h37) this.p.b).c(), true);
    }

    @Override
    public final void G(long j) {
        g0(5, new d47(this, j, (byte) 1), ((h37) this.p.b).c(), true);
    }

    @Override
    public final void J(final float f) {
        if (f <= 0.0f) {
            return;
        }
        g0(13, new q47() {
            @Override
            public final void a(x27 x27Var) {
                a47 a47Var = r47.this.j;
                a47Var.t();
                a47Var.t.c(f);
            }
        }, ((h37) this.p.b).c(), true);
    }

    @Override
    public final void K(tb9 tb9Var) {
        L(tb9Var);
    }

    @Override
    public final void L(tb9 tb9Var) {
        rb9 c = a96.c(tb9Var);
        if (c == null) {
            zpd.f("MediaSessionLegacyStub", "Ignoring invalid RatingCompat " + tb9Var);
            return;
        }
        h0(null, 40010, new e47(this, c), ((h37) this.p.b).c());
    }

    @Override
    public final void M(int i) {
        g0(15, new g47(this, i, (byte) 0), ((h37) this.p.b).c(), true);
    }

    @Override
    public final void P(int i) {
        g0(14, new g47(this, i, (byte) 1), ((h37) this.p.b).c(), true);
    }

    @Override
    public final void S() {
        a47 a47Var = this.j;
        a47Var.t();
        boolean m0 = a47Var.t.m0(9);
        r37 r37Var = this.p;
        if (m0) {
            g0(9, new e47(this, (byte) 10), ((h37) r37Var.b).c(), true);
        } else {
            g0(8, new e47(this, (byte) 11), ((h37) r37Var.b).c(), true);
        }
    }

    @Override
    public final void V() {
        a47 a47Var = this.j;
        a47Var.t();
        boolean m0 = a47Var.t.m0(7);
        r37 r37Var = this.p;
        if (m0) {
            g0(7, new e47(this, (byte) 2), ((h37) r37Var.b).c(), true);
        } else {
            g0(6, new e47(this, (byte) 3), ((h37) r37Var.b).c(), true);
        }
    }

    @Override
    public final void Y(long j) {
        if (j < 0) {
            return;
        }
        g0(10, new d47(this, j, (byte) 0), ((h37) this.p.b).c(), true);
    }

    @Override
    public final void b0() {
        g0(3, new e47(this, (byte) 8), ((h37) this.p.b).c(), true);
    }

    @Override
    public final void c(py6 py6Var) {
        if (py6Var != null) {
            g0(20, new f47(this, py6Var, -1), ((h37) this.p.b).c(), false);
        }
    }

    @Override
    public final void d(py6 py6Var, int i) {
        if (py6Var != null) {
            if (i == -1 || i >= 0) {
                g0(20, new f47(this, py6Var, i), ((h37) this.p.b).c(), false);
            }
        }
    }

    @Override
    public final void e(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") && resultReceiver != null) {
            nja njaVar = this.j.j;
            njaVar.getClass();
            Bundle bundle2 = new Bundle();
            oja ojaVar = njaVar.a;
            bundle2.putInt(nja.b, 0);
            String str2 = nja.c;
            Bundle bundle3 = new Bundle();
            bundle3.putInt(oja.f, ojaVar.a);
            bundle3.putInt(oja.g, 0);
            bundle3.putInt(oja.h, 1011001300);
            bundle3.putString(oja.i, ojaVar.b);
            bundle3.putString(oja.j, "");
            bundle3.putBinder(oja.l, ojaVar.c);
            bundle3.putParcelable(oja.k, null);
            bundle3.putBundle(oja.m, ojaVar.d);
            bundle3.putInt(oja.n, 10);
            MediaSession.Token token = ojaVar.e;
            if (token != null) {
                bundle3.putParcelable(oja.o, token);
            }
            bundle2.putBundle(str2, bundle3);
            resultReceiver.send(0, bundle2);
            return;
        }
        final jia jiaVar = new jia(str, Bundle.EMPTY);
        h0(jiaVar, 0, new q47(jiaVar, bundle, resultReceiver) {
            public final Bundle b;
            public final ResultReceiver c;

            {
                this.b = bundle;
                this.c = resultReceiver;
            }

            @Override
            public final void a(x27 x27Var) {
                a47 a47Var = r47.this.j;
                if (this.b == null) {
                    Bundle bundle4 = Bundle.EMPTY;
                }
                ku5 m = a47Var.m(x27Var);
                ResultReceiver resultReceiver2 = this.c;
                if (resultReceiver2 != null) {
                    m.b(new lo6(m, resultReceiver2, (byte) 17), jr3.a);
                }
            }
        }, ((h37) this.p.b).c());
    }

    public final jo8 f0(fp8 fp8Var) {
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
        a94 U = fp8Var.U();
        if (fp8Var.m0(16) && !fp8Var.P0()) {
            z = true;
        } else {
            z = false;
        }
        if (U == null && !gmc.d0(fp8Var, this.s)) {
            z2 = false;
        } else {
            z2 = true;
        }
        Object obj = null;
        if (U != null) {
            i2 = 7;
        } else {
            int i6 = a96.a;
            if (fp8Var.U() != null) {
                i = 7;
            } else {
                int h = fp8Var.h();
                if (h != 1) {
                    if (h != 2) {
                        if (h != 3) {
                            if (h == 4) {
                                i = 1;
                            } else {
                                ei6.j(ms9.j(h, "Unrecognized State: "));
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
        qo8 a = m4f.a(this.A, fp8Var.q());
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
        jo8 jo8Var = obj;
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
        if (fp8Var.m0(17)) {
            int l0 = fp8Var.l0();
            int i8 = a96.a;
            j = l0 == -1 ? -1L : l0;
        } else {
            j = -1;
        }
        float f2 = fp8Var.e().a;
        if (fp8Var.k() && z) {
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
        hz6 S0 = fp8Var.S0();
        if (S0 != null) {
            String str2 = S0.a;
            if (!"".equals(str2)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str2);
            }
        }
        if (z) {
            fp8Var.n();
            j6 = fp8Var.b0();
            j2 = j6;
        } else {
            j2 = -1;
        }
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < this.x.size(); i9++) {
            np2 np2Var = (np2) this.x.get(i9);
            jia jiaVar = np2Var.a;
            Bundle bundle2 = np2Var.d;
            if (jiaVar != null) {
                Bundle bundle3 = jiaVar.c;
                String str3 = jiaVar.b;
                if (np2Var.f && jiaVar.a == 0) {
                    kia kiaVar = this.z;
                    if ((jiaVar != null && kiaVar.a.contains(jiaVar)) || (((i5 = np2Var.b) != -1 && a.a(i5)) || np2.i(str3))) {
                        if (!bundle2.isEmpty()) {
                            bundle3 = new Bundle(bundle3);
                        }
                        if (!bundle2.isEmpty()) {
                            bundle3.putAll(bundle2);
                        }
                        if (!TextUtils.isEmpty(str3)) {
                            ei6.j("You must specify a name to build a CustomAction");
                            return jo8Var;
                        }
                        ei6.j("You must specify an action to build a CustomAction");
                        return jo8Var;
                    }
                }
            }
        }
        if (U != null) {
            int i10 = a96.a;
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
            str = jo8Var;
            i3 = 0;
        }
        return new jo8(i2, j2, j6, f, j5, i3, str, elapsedRealtime, arrayList, j, bundle);
    }

    @Override
    public final void g(java.lang.String r7, android.os.Bundle r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r47.g(java.lang.String, android.os.Bundle):void");
    }

    public final void g0(int i, q47 q47Var, s47 s47Var, boolean z) {
        if (this.j.i()) {
            return;
        }
        if (s47Var == null) {
            zpd.b("MediaSessionLegacyStub", "RemoteUserInfo is null, ignoring command=" + i);
            return;
        }
        m0(new zm3(this, s47Var, i, q47Var, z));
    }

    @Override
    public final void h() {
        g0(12, new e47(this, (byte) 5), ((h37) this.p.b).c(), true);
    }

    public final void h0(final jia jiaVar, final int i, final q47 q47Var, final s47 s47Var) {
        if (s47Var == null) {
            StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
            Object obj = jiaVar;
            if (jiaVar == null) {
                obj = Integer.valueOf(i);
            }
            sb.append(obj);
            zpd.b("MediaSessionLegacyStub", sb.toString());
            return;
        }
        m0(new Runnable() {
            @Override
            public final void run() {
                final r47 r47Var = r47.this;
                final jia jiaVar2 = jiaVar;
                final char c = i;
                final q47 q47Var2 = q47Var;
                r47Var.j0(s47Var, new q47() {
                    @Override
                    public final void a(x27 x27Var) {
                        q47 q47Var3 = q47Var2;
                        s37 s37Var = r47.this.g;
                        jia jiaVar3 = jiaVar2;
                        if (jiaVar3 != null) {
                            if (!s37Var.b0(x27Var, jiaVar3)) {
                                return;
                            }
                        } else if (!s37Var.a0(x27Var, c)) {
                            return;
                        }
                        try {
                            q47Var3.a(x27Var);
                        } catch (RemoteException e) {
                            zpd.g("MediaSessionLegacyStub", "Exception in " + x27Var, e);
                        }
                    }
                });
            }
        });
    }

    @Override
    public final boolean i(android.content.Intent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r47.i(android.content.Intent):boolean");
    }

    public final void j0(s47 s47Var, q47 q47Var) {
        if (this.j.i()) {
            return;
        }
        if (!((h37) this.p.b).a.isActive()) {
            zpd.f("MediaSessionLegacyStub", "Ignore incoming command before initialization. pid=" + s47Var.a.b);
            return;
        }
        x27 M = this.g.M(s47Var);
        if (M != null) {
            d1 d1Var = this.m;
            long j = this.t;
            d1Var.removeMessages(1001, M);
            d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, M), j);
            try {
                q47Var.a(M);
            } catch (RemoteException e) {
                zpd.g("MediaSessionLegacyStub", "Exception in " + M, e);
            }
        } else if (this.h.containsKey(s47Var)) {
            List list = (List) this.i.get(s47Var);
            list.getClass();
            list.add(q47Var);
        } else {
            p47 p47Var = new p47(s47Var);
            x27 x27Var = new x27(s47Var, 0, 0, this.k.E(s47Var), p47Var, Bundle.EMPTY);
            le6 l = this.j.l(x27Var);
            Future future = (Future) this.h.put(s47Var, l);
            ArrayList arrayList = new ArrayList();
            arrayList.add(q47Var);
            this.i.put(s47Var, arrayList);
            l.b(new tw4(l, new jp3(this, s47Var, p47Var, x27Var), (byte) 0), new wg2(this, (byte) 4));
        }
    }

    @Override
    public final void k() {
        g0(1, new e47(this, (byte) 12), ((h37) this.p.b).c(), true);
    }

    public final void k0(final hz6 hz6Var, final boolean z, final boolean z2) {
        g0(31, new q47() {
            @Override
            public final void a(x27 x27Var) {
                r47 r47Var = r47.this;
                jka o = r47Var.j.o(x27Var, wu5.u(hz6Var), -1, -9223372036854775807L);
                ?? obj = new Object();
                obj.d = r47Var;
                obj.c = x27Var;
                obj.a = z;
                obj.b = z2;
                o.b(new tw4(o, (Object) obj, (byte) 0), new wg2(r47Var, (byte) 4));
            }
        }, ((h37) this.p.b).c(), false);
    }

    public final boolean l0() {
        a47 a47Var = this.j;
        a47Var.t();
        fp8 fp8Var = a47Var.t;
        if (this.A.a(17) && fp8Var.q().a(17)) {
            return true;
        }
        return false;
    }

    public final void m0(Runnable runnable) {
        gmc.X(this.j.l, runnable);
    }

    @Override
    public final void n() {
        g0(1, new e47(this, (byte) 6), ((h37) this.p.b).c(), false);
    }

    public final void n0() {
        int i = Build.VERSION.SDK_INT;
        a47 a47Var = this.j;
        r37 r37Var = this.p;
        if (i < 31) {
            ComponentName componentName = this.r;
            if (componentName == null) {
                ((h37) r37Var.b).a.setMediaButtonReceiver(null);
            } else {
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", a47Var.b);
                intent.setComponent(componentName);
                ((h37) r37Var.b).a.setMediaButtonReceiver(PendingIntent.getBroadcast(a47Var.f, 0, intent, B));
            }
        }
        uk ukVar = this.q;
        if (ukVar != null) {
            a47Var.f.unregisterReceiver(ukVar);
        }
        vk vkVar = this.o;
        if (vkVar != null && !vkVar.f.getAndSet(true)) {
            vkVar.c.execute(new tk(vkVar, (byte) 0));
        }
        h37 h37Var = (h37) r37Var.b;
        MediaSession mediaSession = h37Var.a;
        h37Var.f.kill();
        if (i == 27) {
            try {
                Field declaredField = mediaSession.getClass().getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                Handler handler = (Handler) declaredField.get(mediaSession);
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e) {
                zpd.g("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e);
            }
        }
        mediaSession.setCallback(null);
        h37Var.b.a.clear();
        mediaSession.release();
        ((WeakReference) this.g.d).clear();
    }

    public final void o0() {
        vk vkVar;
        int i;
        wu5 wu5Var = this.y;
        kia kiaVar = this.z;
        qo8 qo8Var = this.A;
        String str = np2.h;
        ?? ou5Var = new ou5(4);
        for (int i2 = 0; i2 < wu5Var.size(); i2++) {
            np2 np2Var = (np2) wu5Var.get(i2);
            jia jiaVar = np2Var.a;
            if ((jiaVar != null && kiaVar.a.contains(jiaVar)) || ((i = np2Var.b) != -1 && qo8Var.a(i))) {
                ou5Var.c(np2Var);
            } else {
                if (np2Var.f) {
                    np2Var = new np2(np2Var.a, np2Var.b, np2Var.c, new Bundle(np2Var.d), false, np2Var.e, np2Var.g);
                }
                ou5Var.c(np2Var);
            }
        }
        this.x = np2.f(ou5Var.f());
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
        ((h37) this.p.b).a.setExtras(bundle);
    }

    @Override
    public final void q(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, true);
    }

    public final void q0(fp8 fp8Var) {
        m0(new m47(this, fp8Var, (byte) 1));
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
        g0(2, new e47(this, (byte) 7), ((h37) this.p.b).c(), true);
    }

    @Override
    public final void x(String str, Bundle bundle) {
        k0(e0(str, null, null, bundle), true, false);
    }
}
