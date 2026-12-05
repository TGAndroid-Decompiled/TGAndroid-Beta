package defpackage;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.View;
import android.view.Window;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.Objects;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.e;
public final class qt9 implements pj, h77, ow0, m5a, qra, rj7, r67, s1a, lu1, de8, mj1, ya9, SuccessContinuation, e8a, we6, jx7 {
    public static qt9 c;
    public static final rt9 d = new rt9(0, 0, 0, false, false);
    public static final Object e = new Object();
    public static volatile qt9 f;
    public final byte a;
    public Object b;

    public qt9(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.b = new LongSparseArray();
                return;
            case 27:
                this.b = new q7b(dgc.b);
                return;
            default:
                this.b = new aj2[xj.values().length];
                return;
        }
    }

    public static qt9 A(Context context) {
        qt9 qt9Var;
        synchronized (e) {
            if (f == null) {
                Context applicationContext = context.getApplicationContext();
                qt9 qt9Var2 = new qt9((byte) 1, false);
                nm4 nm4Var = new nm4((byte) 10, false);
                nm4Var.b = applicationContext;
                nm4Var.c = applicationContext.getContentResolver();
                qt9Var2.b = nm4Var;
                f = qt9Var2;
            }
            qt9Var = f;
        }
        return qt9Var;
    }

    public static j43 r(qt9 qt9Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return qt9Var.I();
        }
        if (obj instanceof sy4) {
            for (i43 i43Var : ((sy4) obj).a) {
                if (i43Var instanceof uy4) {
                    return qt9Var.I();
                }
            }
        }
        Context context = (Context) qt9Var.b;
        context.getClass();
        if (!context.getPackageManager().hasSystemFeature("android.software.leanback") && !context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            int i = Build.VERSION.SDK_INT;
            x43 x43Var = null;
            if (i >= 34) {
                x43 x43Var2 = new x43(context);
                if (x43Var2.isAvailableOnDevice()) {
                    x43Var = x43Var2;
                }
                if (x43Var == null) {
                    return qt9Var.I();
                }
                return x43Var;
            } else if (i > 33) {
                return null;
            } else {
                return qt9Var.I();
            }
        }
        return qt9Var.I();
    }

    public static synchronized qt9 z() {
        qt9 qt9Var;
        synchronized (qt9.class) {
            qt9Var = c;
            if (qt9Var == null) {
                qt9Var = new qt9((byte) 0, false);
                c = qt9Var;
            }
        }
        return qt9Var;
    }

    public final boolean B(z27 z27Var) {
        nm4 nm4Var = (nm4) this.b;
        c37 c37Var = z27Var.a;
        nm4Var.getClass();
        int i = c37Var.c;
        String str = c37Var.a;
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 != 23 || !str.equals("android.media.session.MediaController")) {
                ApplicationInfo applicationInfo = ((Context) nm4Var.b).getPackageManager().getApplicationInfo(str, 0);
                if (applicationInfo != null) {
                    if (i2 < 28) {
                        i = applicationInfo.uid;
                    }
                    if (i != 1000 && i != Process.myUid() && !nm4Var.s(c37Var, "android.permission.STATUS_BAR_SERVICE") && !nm4Var.s(c37Var, "android.permission.MEDIA_CONTENT_CONTROL")) {
                        String string = Settings.Secure.getString((ContentResolver) nm4Var.c, "enabled_notification_listeners");
                        if (string != null) {
                            for (String str2 : string.split(":")) {
                                ComponentName unflattenFromString = ComponentName.unflattenFromString(str2);
                                if (unflattenFromString != null && unflattenFromString.getPackageName().equals(str)) {
                                    return true;
                                }
                            }
                        }
                    } else {
                        return true;
                    }
                }
                return false;
            }
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            qnd.b("MediaSessionManager", "Package " + str + " doesn't exist");
            return false;
        }
    }

    public final void C(long j, long j2, long j3, Object obj) {
        LongSparseArray longSparseArray = (LongSparseArray) this.b;
        LongSparseArray longSparseArray2 = (LongSparseArray) longSparseArray.get(j);
        if (longSparseArray2 == null) {
            longSparseArray2 = new LongSparseArray();
            longSparseArray.put(j, longSparseArray2);
        }
        LongSparseArray longSparseArray3 = (LongSparseArray) longSparseArray2.get(j2);
        if (longSparseArray3 == null) {
            longSparseArray3 = new LongSparseArray();
            longSparseArray2.put(j2, longSparseArray3);
        }
        longSparseArray3.get(j3);
        longSparseArray3.put(j3, obj);
    }

    @Override
    public final void C0(Object obj) {
        p76 p76Var = (p76) obj;
        rh3 rh3Var = (rh3) this.b;
        if (p76Var != null && rh3Var.s0) {
            ol4.g(rh3Var, " did not return a View from onCreateView() or this was called before onCreateView().", "Fragment ");
        }
    }

    @Override
    public final void D(boolean z) {
        ((ovc) this.b).setEditPillHidden(z);
    }

    public final Object E(long j, long j2, long j3) {
        LongSparseArray longSparseArray;
        LongSparseArray longSparseArray2 = (LongSparseArray) ((LongSparseArray) this.b).get(j);
        if (longSparseArray2 == null || (longSparseArray = (LongSparseArray) longSparseArray2.get(j2)) == null) {
            return null;
        }
        Object obj = longSparseArray.get(j3);
        longSparseArray.remove(j3);
        return obj;
    }

    @Override
    public final void F(RectF rectF) {
        ((ovc) this.b).l(rectF);
    }

    @Override
    public final void G() {
        try {
            Intent intent = new Intent();
            intent.setType("video/*");
            intent.setAction("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.sizeLimit", 2097152000L);
            Intent intent2 = new Intent("android.intent.action.PICK");
            intent2.setType("image/*");
            Intent createChooser = Intent.createChooser(intent2, null);
            createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent});
            ((bw1) this.b).startActivityForResult(createChooser, 1);
        } catch (Exception e2) {
            ef4.g(e2, true);
        }
    }

    @Override
    public final View H() {
        return (ovc) this.b;
    }

    public final j43 I() {
        String string;
        Context context = (Context) this.b;
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 132);
        ArrayList arrayList = new ArrayList();
        ServiceInfo[] serviceInfoArr = packageInfo.services;
        if (serviceInfoArr != null) {
            for (ServiceInfo serviceInfo : serviceInfoArr) {
                Bundle bundle = serviceInfo.metaData;
                if (bundle != null && (string = bundle.getString("androidx.credentials.CREDENTIAL_PROVIDER_KEY")) != null) {
                    arrayList.add(string);
                }
            }
        }
        List<String> k = jn2.k(arrayList);
        if (k.isEmpty()) {
            return null;
        }
        j43 j43Var = null;
        for (String str : k) {
            try {
                Object newInstance = Class.forName(str).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                j43 j43Var2 = (j43) newInstance;
                if (!j43Var2.isAvailableOnDevice()) {
                    continue;
                } else if (j43Var != null) {
                    Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                    return null;
                } else {
                    j43Var = j43Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return j43Var;
    }

    public final void J(defpackage.o7b r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qt9.J(o7b):void");
    }

    @Override
    public final boolean L(o67 o67Var) {
        switch (this.a) {
            case 3:
                c9 c9Var = (c9) this.b;
                if (o67Var != c9Var.c) {
                    s67 s67Var = ((jlb) o67Var).A;
                    h77 h77Var = c9Var.e;
                    if (h77Var != null) {
                        return h77Var.L(o67Var);
                    }
                }
                return false;
            default:
                Window.Callback callback = ((op) this.b).f.getCallback();
                if (callback != null) {
                    callback.onMenuOpened(108, o67Var);
                    return true;
                }
                return true;
        }
    }

    @Override
    public final void S0(ze6 ze6Var, long j, long j2, int i) {
        q48 q48Var = (q48) ze6Var;
        h83 h83Var = (h83) this.b;
        te6 te6Var = new te6(q48Var.a, q48Var.b, j);
        if (i != 0) {
            h9b h9bVar = q48Var.d;
            te6Var.d = h9bVar.c;
            te6Var.e = h9bVar.d;
            te6Var.f = j2;
            te6Var.g = h9bVar.b;
        }
        h83Var.r.v(new ue6(te6Var), q48Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override
    public final float b0() {
        return a10.d(9.66f, dh0.h(((y71) this.b).Q), 0);
    }

    @Override
    public final void c(int i, boolean z) {
        uh1 uh1Var = ((sh1) this.b).f;
        uh1Var.E = i;
        uh1Var.d(true);
    }

    @Override
    public final void d(o67 o67Var, s67 s67Var) {
        ((ge1) this.b).f.removeCallbacksAndMessages(o67Var);
    }

    @Override
    public final xe6 d2(ze6 ze6Var, long j, long j2, IOException iOException, int i) {
        int size;
        int i2;
        xe6 xe6Var;
        ig6 ig6Var;
        q48 q48Var = (q48) ze6Var;
        h83 h83Var = (h83) this.b;
        te6 te6Var = new te6(q48Var.a, q48Var.b, j);
        h9b h9bVar = q48Var.d;
        te6Var.d = h9bVar.c;
        te6Var.e = h9bVar.d;
        te6Var.f = j2;
        te6Var.g = h9bVar.b;
        ue6 ue6Var = new ue6(te6Var);
        md mdVar = new md(iOException, i, (byte) 8);
        synchronized (h83Var.u) {
            size = h83Var.B.size();
            ps5 listIterator = h83Var.B.listIterator(0);
            i2 = 0;
            while (listIterator.hasNext()) {
                Long l = (Long) h83Var.A.get(((ig6) listIterator.next()).b);
                if (l != null && l.longValue() > j) {
                    i2++;
                }
            }
        }
        re6 re6Var = new re6(false, size, i2, 1, 0);
        h83Var.n.getClass();
        se6 u3 = fff.u3(re6Var, mdVar);
        if (u3 != null && u3.a == 1) {
            Uri uri = q48Var.b.a;
            synchronized (h83Var.u) {
                ps5 listIterator2 = h83Var.B.listIterator(0);
                while (true) {
                    if (listIterator2.hasNext()) {
                        ig6Var = (ig6) listIterator2.next();
                        if (uri.equals(ig6Var.a)) {
                            break;
                        }
                    } else {
                        ig6Var = null;
                        break;
                    }
                }
                if (ig6Var != null) {
                    h83Var.A.put(ig6Var.b, Long.valueOf(u3.b + j));
                }
            }
            if (ig6Var != null) {
                h83Var.I.postDelayed(h83Var.w, 0L);
                h83Var.r.t(ue6Var, q48Var.c, iOException, true);
                h83Var.n.getClass();
                return z17.y;
            }
        }
        h83Var.n.getClass();
        long w3 = fff.w3(mdVar);
        if (w3 == -9223372036854775807L) {
            xe6Var = z17.E;
        } else {
            xe6Var = new xe6(0, w3);
        }
        boolean a = xe6Var.a();
        h83Var.r.t(ue6Var, q48Var.c, iOException, !a);
        if (!a) {
            h83Var.n.getClass();
        }
        return xe6Var;
    }

    @Override
    public final void f(o67 o67Var, boolean z) {
        switch (this.a) {
            case 3:
                if (o67Var instanceof jlb) {
                    ((jlb) o67Var).z.k().c(false);
                }
                h77 h77Var = ((c9) this.b).e;
                if (h77Var != null) {
                    h77Var.f(o67Var, z);
                    return;
                }
                return;
            default:
                ((op) this.b).g(o67Var);
                return;
        }
    }

    @Override
    public final void f0(ze6 ze6Var, long j, long j2) {
        int size;
        long j3;
        q48 q48Var = (q48) ze6Var;
        h83 h83Var = (h83) this.b;
        te6 te6Var = new te6(q48Var.a, q48Var.b, j);
        h9b h9bVar = q48Var.d;
        te6Var.d = h9bVar.c;
        te6Var.e = h9bVar.d;
        te6Var.f = j2;
        te6Var.g = h9bVar.b;
        ue6 ue6Var = new ue6(te6Var);
        h83Var.n.getClass();
        h83Var.r.q(ue6Var, q48Var.c);
        y73 y73Var = (y73) q48Var.f;
        y73 y73Var2 = h83Var.J;
        if (y73Var2 == null) {
            size = 0;
        } else {
            size = y73Var2.l.size();
        }
        long j4 = y73Var.b(0).b;
        int i = 0;
        while (i < size && h83Var.J.b(i).b < j4) {
            i++;
        }
        if (y73Var.d) {
            if (size - i > y73Var.l.size()) {
                qnd.f("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j5 = h83Var.P;
                j3 = -9223372036854775807L;
                if (j5 != -9223372036854775807L && y73Var.h * 1000 <= j5) {
                    qnd.f("DashMediaSource", "Loaded stale dynamic manifest: " + y73Var.h + ", " + h83Var.P);
                } else {
                    h83Var.O = 0;
                }
            }
            int i2 = h83Var.O;
            h83Var.O = i2 + 1;
            if (i2 < h83Var.n.v3(q48Var.c)) {
                h83Var.I.postDelayed(h83Var.w, Math.min((h83Var.O - 1) * 1000, 5000));
                return;
            }
            h83Var.H = new IOException();
            return;
        }
        j3 = -9223372036854775807L;
        h83Var.J = y73Var;
        h83Var.K &= y73Var.d;
        h83Var.L = j - j2;
        h83Var.M = j;
        h83Var.Q += i;
        Uri uri = q48Var.b.a;
        synchronized (h83Var.u) {
            ps5 listIterator = h83Var.B.listIterator(0);
            while (true) {
                if (!listIterator.hasNext()) {
                    break;
                } else if (uri.equals(((ig6) listIterator.next()).a)) {
                    if (!y73Var.m.isEmpty()) {
                        h83Var.B = y73Var.m;
                    } else {
                        h83Var.B = rs5.u(new ig6(p4e.a(q48Var.d.c)));
                    }
                }
            }
        }
        y73 y73Var3 = h83Var.J;
        if (y73Var3.d && h83Var.N == j3) {
            w23 w23Var = y73Var3.i;
            if (w23Var != null) {
                String str = w23Var.b;
                if (!Objects.equals(str, "urn:mpeg:dash:utc:direct:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:direct:2012")) {
                    if (!Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
                        if (!Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
                            if (!Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
                                h83Var.y(new IOException("Unsupported UTC timing scheme"));
                                return;
                            } else {
                                h83Var.w();
                                return;
                            }
                        }
                        h83Var.A(w23Var, new arf((byte) 16));
                        return;
                    }
                    h83Var.A(w23Var, new Object());
                    return;
                }
                try {
                    h83Var.N = wjc.W(w23Var.c) - h83Var.M;
                    h83Var.z(true);
                    return;
                } catch (o48 e2) {
                    h83Var.y(e2);
                    return;
                }
            }
            h83Var.w();
            return;
        }
        h83Var.z(true);
    }

    @Override
    public final void g(boolean z) {
        k91 k91Var = (k91) this.b;
        k91Var.finishFragment();
        if (k91.h0(k91Var) != null && k91.i0(k91Var).getFragmentStack().size() >= 2) {
            e eVar = (e) k91.k0(k91Var).getFragmentStack().get(k91.j0(k91Var).getFragmentStack().size() - 2);
            if (eVar instanceof bw1) {
                ((bw1) eVar).k6(k91Var.Q, k91Var.R + 86400, z);
                return;
            }
            return;
        }
        bw1 bw1Var = k91Var.O;
        if (bw1Var != null) {
            bw1Var.k6(k91Var.Q, k91Var.R + 86400, z);
        }
    }

    @Override
    public final int g0() {
        return ((y71) this.b).R;
    }

    @Override
    public final CharSequence getContentDescription() {
        g30 g30Var = (g30) this.b;
        return ag6.a0("AccDescrPlayerDuration", null, 2131754801, ag6.G(g30Var.s2 / 60, "Minutes", new Object[0]) + ' ' + ag6.G(g30Var.s2 % 60, "Seconds", new Object[0]), ag6.G(g30Var.t2 / 60, "Minutes", new Object[0]) + ' ' + ag6.G(g30Var.t2 % 60, "Seconds", new Object[0]));
    }

    @Override
    public final void h(String str) {
        ((bw1) ((zn0) this.b).c).sa(str, false);
    }

    @Override
    public final int i0() {
        return 0;
    }

    @Override
    public final void j(View view, nb9 nb9Var, boolean z, boolean z2) {
        mf2 mf2Var = (mf2) this.b;
        mf2Var.a.wb(null, mf2Var.e, mf2Var.b, view, 0.0f, 0.0f, nb9Var, false, z, z2, false);
        pl.e3(new be2(this, (byte) 2));
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public final void n(boolean z, float f2) {
        if (z) {
            MediaController.z().k0(MediaController.z().v0, f2);
        }
        e97 e97Var = MediaController.z().v0;
        if (e97Var != null && e97Var.J3()) {
            ((g30) this.b).R0(e97Var, false);
        }
    }

    @Override
    public final void o(o67 o67Var, s67 s67Var) {
        ge1 ge1Var = (ge1) this.b;
        Handler handler = ge1Var.f;
        fe1 fe1Var = null;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = ge1Var.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                if (o67Var == ((fe1) arrayList.get(i)).b) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        if (i2 < arrayList.size()) {
            fe1Var = (fe1) arrayList.get(i2);
        }
        handler.postAtTime(new ee1(this, fe1Var, s67Var, o67Var), o67Var, SystemClock.uptimeMillis() + 200);
    }

    public final LongSparseArray p(long j, long j2) {
        LongSparseArray longSparseArray = (LongSparseArray) ((LongSparseArray) this.b).get(j);
        if (longSparseArray == null) {
            return null;
        }
        return (LongSparseArray) longSparseArray.get(j2);
    }

    @Override
    public final void t(boolean z) {
        dn0 dn0Var = ((y71) this.b).U;
        if (dn0Var != null && dn0Var.f != z) {
            dn0Var.a(z, true);
        }
    }

    @Override
    public final Task then(Object obj) {
        bia biaVar = (bia) obj;
        aj2 aj2Var = (aj2) this.b;
        if (biaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings at app startup. Cannot send cached reports", null);
            return Tasks.forResult(null);
        }
        u03 u03Var = (u03) aj2Var.c;
        p03 p03Var = u03.r;
        u03Var.h();
        u03Var.m.h((e23) u03Var.e.b, null);
        u03Var.q.trySetResult(null);
        return Tasks.forResult(null);
    }

    @Override
    public final boolean u() {
        return false;
    }

    @Override
    public final void v(ze6 ze6Var, long j, long j2, boolean z) {
        ((h83) this.b).x((q48) ze6Var, j, j2);
    }

    public final o7b w() {
        Object objectVolatile = rx.a.getObjectVolatile((q7b) this.b, q7b.e);
        if (objectVolatile == sod.a) {
            objectVolatile = null;
        }
        return (o7b) objectVolatile;
    }

    @Override
    public final boolean x0(int i, View view) {
        return false;
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        switch (this.a) {
            case 2:
                b1 b1Var = (b1) this.b;
                b1Var.h1(i, i2, z);
                b1Var.dismiss();
                return;
            case 8:
                pl.f3(new he(this, i, (byte) 6), 50L);
                return;
            default:
                j92 j92Var = (j92) this.b;
                j92Var.W(z, i, i2, 0L, false);
                eb7 eb7Var = j92Var.l0;
                if (eb7Var != null) {
                    eb7Var.g();
                    j92Var.l0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void e() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void a(float f2) {
    }

    @Override
    public final void i(ArrayList arrayList) {
    }

    @Override
    public final void l(int i) {
    }

    @Override
    public final void b(boolean z, boolean z2) {
    }

    public qt9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public qt9(dp5 dp5Var) {
        this.a = (byte) 9;
        n4f.h(dp5Var);
        this.b = dp5Var;
    }

    public qt9(Context context) {
        this.a = (byte) 24;
        context.getClass();
        this.b = context;
    }

    public qt9(byte b, boolean z) {
        this.a = b;
    }

    @Override
    public final void q(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
