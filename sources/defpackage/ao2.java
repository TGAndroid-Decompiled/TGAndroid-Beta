package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.CrashlyticsRegistrar;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.q;
import org.telegram.ui.ContactsWidgetConfigActivity;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
public final class ao2 implements m7, sbf, fy3, ch3, qs2, Continuation, rg9, OnSuccessListener, k8, wwa, af6, ov2, kef, qo4, sg9, re, yj7, d6, jt8, cr3 {
    public final byte a;
    public final Object b;

    public ao2(al alVar, ih6 ih6Var, y07 y07Var, IOException iOException, boolean z) {
        this.a = (byte) 19;
        this.b = y07Var;
    }

    @Override
    public final void a(long j, long j2) {
        long[] jArr = (long[]) this.b;
        ExecutorService executorService = DictationLid.a;
        long[] jArr2 = (long[]) DictationAsr.i.get("tinylid.bin");
        if (jArr2 != null) {
            jArr2[0] = j;
            if (j2 > 0) {
                jArr2[1] = j2;
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - jArr[0] > 100) {
            jArr[0] = elapsedRealtime;
            DictationAsr.v();
        }
    }

    @Override
    public final void accept(Object obj) {
        ((cv3) obj).a((lo7) this.b);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        ((p50) this.b).run();
        return true;
    }

    @Override
    public final void d(hef hefVar) {
        cr7 cr7Var = (cr7) ((cf3) this.b).b;
        cr7Var.e.execute(new fk7(cr7Var, hefVar, (byte) 17));
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        v6f G;
        Object obj;
        long j;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                f33 f33Var = (f33) obj2;
                HashSet hashSet = f33Var.V1;
                if (!f33Var.W1 && (G = f33Var.X1.G(i - 1)) != null && (obj = G.H) != null) {
                    if (obj instanceof k2d) {
                        j = ((k2d) obj).id;
                    } else if (obj instanceof bxb) {
                        j = ((bxb) obj).id;
                    } else {
                        return;
                    }
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                    } else {
                        hashSet.add(Long.valueOf(j));
                    }
                    if (view instanceof bda) {
                        ((bda) view).c(hashSet.contains(Long.valueOf(j)), true);
                        return;
                    }
                    return;
                }
                return;
            default:
                ((DataAutoDownloadActivity) obj2).y0(f, i, view);
                return;
        }
    }

    @Override
    public final boolean f(int r37, final android.view.View r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ao2.f(int, android.view.View):boolean");
    }

    @Override
    public final void g(f79 f79Var) {
        w03 w03Var = (w03) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        w03Var.b.set((w03) f79Var.get());
    }

    @Override
    public final void h(int i) {
        eo2 eo2Var = ((q) this.b).a;
        boolean z = true;
        if (i != 1 && i != 2) {
            if (i == 3) {
                eo2Var.b();
                return;
            }
            return;
        }
        if (i != 2) {
            z = false;
        }
        eo2Var.a(z);
    }

    @Override
    public final void i(float f) {
        wef wefVar = ((ref) this.b).b;
        if (wefVar.f == f) {
            return;
        }
        wefVar.f = f;
        wefVar.c(false);
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 16:
                ((bl) obj).s((o94) obj2);
                return;
            case 17:
                ((bl) obj).onSeekStarted((al) obj2);
                return;
            case 18:
                ((bl) obj).b((ub3) obj2);
                return;
            default:
                ((bl) obj).a((y07) obj2);
                return;
        }
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        cw2 cw2Var = (cw2) this.b;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = ((v6f) obj).d;
        if (i == 1) {
            k2d b2 = cw2Var.getMessagesController().b2(Long.valueOf(cw2Var.L));
            if (b2 != null && cw2Var.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cw2Var.r, cw2Var.getParentActivity());
                String M0 = fj6.M0(2131751475, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = fj6.M0(2131754056, null);
                alertDialog$Builder.j(fj6.M0(2131751521, null), new f92(cw2Var, b2, (byte) 10));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            }
        } else if (i == 2) {
            boolean z = !cw2Var.b0;
            cw2Var.b0 = z;
            ((tie) view).setChecked(z);
        }
    }

    @Override
    public final void k() {
        ContactsWidgetConfigActivity contactsWidgetConfigActivity = (ContactsWidgetConfigActivity) this.b;
        int i = ContactsWidgetConfigActivity.J;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", contactsWidgetConfigActivity.I);
        contactsWidgetConfigActivity.setResult(-1, intent);
        contactsWidgetConfigActivity.finish();
    }

    @Override
    public final void l(Canvas canvas, float f, Rect rect, Paint paint) {
        ((tm3) this.b).S(canvas, f, rect, paint);
    }

    @Override
    public final void m(int i) {
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((n82) this.b).e;
        au3 au3Var = (au3) dataAutoDownloadActivity.c.get(i);
        if (au3Var == dataAutoDownloadActivity.H) {
            dataAutoDownloadActivity.e = 0;
        } else if (au3Var == dataAutoDownloadActivity.I) {
            dataAutoDownloadActivity.e = 1;
        } else if (au3Var == dataAutoDownloadActivity.J) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i2 = dataAutoDownloadActivity.f;
        if (i2 == 0) {
            bu3.q(DataAutoDownloadActivity.q0(dataAutoDownloadActivity)).T = dataAutoDownloadActivity.e;
        } else if (i2 == 1) {
            bu3.q(DataAutoDownloadActivity.r0(dataAutoDownloadActivity)).U = dataAutoDownloadActivity.e;
        } else {
            bu3.q(DataAutoDownloadActivity.s0(dataAutoDownloadActivity)).V = dataAutoDownloadActivity.e;
        }
        SharedPreferences.Editor edit = mk7.w1(DataAutoDownloadActivity.t0(dataAutoDownloadActivity)).d4.edit();
        edit.putInt(dataAutoDownloadActivity.O, dataAutoDownloadActivity.e);
        edit.commit();
        bu3.q(DataAutoDownloadActivity.u0(dataAutoDownloadActivity)).g();
        for (int i3 = 0; i3 < 4; i3++) {
            ci9 N = dataAutoDownloadActivity.b.N(DataAutoDownloadActivity.j0(dataAutoDownloadActivity) + i3);
            if (N != null) {
                dataAutoDownloadActivity.a.t(N, DataAutoDownloadActivity.j0(dataAutoDownloadActivity) + i3);
            }
        }
        dataAutoDownloadActivity.M = true;
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        m8 m8Var = (m8) ((g9) this.b).b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && m8Var != null && m8Var.isShowing()) {
            m8Var.d(true);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                ((i33) obj2).invoke(obj);
                return;
            case 9:
                ((j43) obj2).invoke(obj);
                return;
            case 10:
                ((j43) obj2).invoke(obj);
                return;
            case 11:
                ((j43) obj2).invoke(obj);
                return;
            default:
                ((a53) obj2).invoke(obj);
                return;
        }
    }

    @Override
    public final Object q0(vn2 vn2Var) {
        String str;
        String str2;
        String str3;
        d57 d57Var;
        String str4;
        int i;
        int i2;
        int i3;
        Throwable th;
        hn4 hn4Var;
        String str5;
        String str6;
        int i4;
        Task task;
        Task onSuccessTask;
        NetworkInfo activeNetworkInfo;
        ila b;
        String replaceAll;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i5 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        en4 en4Var = (en4) vn2Var.b(en4.class);
        nn4 nn4Var = (nn4) vn2Var.b(nn4.class);
        m48 p = vn2Var.p(w03.class);
        m48 p2 = vn2Var.p(xk.class);
        m48 p3 = vn2Var.p(zn4.class);
        ExecutorService executorService = (ExecutorService) vn2Var.i(crashlyticsRegistrar.c);
        en4Var.a();
        Context context = en4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        d57 d57Var2 = new d57((ExecutorService) vn2Var.i(crashlyticsRegistrar.a), (ExecutorService) vn2Var.i(crashlyticsRegistrar.b));
        ?? obj = new Object();
        String str7 = ((fb0) qy8.a.b(context)).a;
        obj.a = str7;
        File filesDir = context.getFilesDir();
        obj.b = filesDir;
        if (str7.isEmpty()) {
            str = "FirebaseCrashlytics";
            str2 = ".com.google.firebase.crashlytics.files.v1";
        } else {
            StringBuilder sb = new StringBuilder(".crashlytics.v3");
            sb.append(File.separator);
            str = "FirebaseCrashlytics";
            if (str7.length() > 40) {
                replaceAll = fp2.k(str7);
            } else {
                replaceAll = str7.replaceAll("[^a-zA-Z0-9.]", "_");
            }
            sb.append(replaceAll);
            str2 = sb.toString();
        }
        File file = new File(filesDir, str2);
        bi4.c(file);
        obj.c = file;
        File file2 = new File(file, "open-sessions");
        bi4.c(file2);
        obj.d = file2;
        File file3 = new File(file, "reports");
        bi4.c(file3);
        obj.e = file3;
        File file4 = new File(file, "priority-reports");
        bi4.c(file4);
        obj.f = file4;
        File file5 = new File(file, "native-reports");
        bi4.c(file5);
        obj.h = file5;
        q83 q83Var = new q83(en4Var);
        os5 os5Var = new os5(context, packageName, nn4Var, q83Var);
        w03 w03Var = new w03(p);
        zk zkVar = new zk(p2);
        q03 q03Var = new q03(q83Var, obj);
        ho4 ho4Var = ho4.a;
        ika ikaVar = ika.a;
        ho4 ho4Var2 = ho4.a;
        fo4 a = ho4.a(ikaVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + ikaVar + " already registered.");
        } else {
            a.b = q03Var;
            Log.d("FirebaseSessions", "Subscriber " + ikaVar + " registered.");
            a.a.countDown();
        }
        String str8 = str;
        qe1 qe1Var = new qe1(en4Var, os5Var, w03Var, q83Var, new yk(zkVar), new yk(zkVar), obj, q03Var, new hj8(p3, (byte) 8), d57Var2);
        d57 d57Var3 = (d57) qe1Var.n;
        en4Var.a();
        String str9 = en4Var.c.b;
        int e = fp2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (e == 0) {
            e = fp2.e(context, "com.crashlytics.android.build_id", "string");
        }
        if (e != 0) {
            str3 = context.getResources().getString(e);
        } else {
            str3 = null;
        }
        ArrayList arrayList = new ArrayList();
        int e2 = fp2.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int e3 = fp2.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int e4 = fp2.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (e2 != 0 && e3 != 0 && e4 != 0) {
            i = 0;
            String[] stringArray = context.getResources().getStringArray(e2);
            String[] stringArray2 = context.getResources().getStringArray(e3);
            String[] stringArray3 = context.getResources().getStringArray(e4);
            i2 = 1;
            if (stringArray.length == stringArray3.length && stringArray2.length == stringArray3.length) {
                int i6 = 0;
                while (i6 < stringArray3.length) {
                    int i7 = i6;
                    arrayList.add(new x21(stringArray[i7], stringArray2[i7], stringArray3[i7]));
                    i6 = i7 + 1;
                    str9 = str9;
                    d57Var3 = d57Var3;
                }
                d57Var = d57Var3;
                str4 = str9;
            } else {
                d57Var = d57Var3;
                str4 = str9;
                String format = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable(str8, 3)) {
                    Log.d(str8, format, null);
                }
            }
            i3 = 3;
            th = null;
        } else {
            d57Var = d57Var3;
            str4 = str9;
            i = 0;
            i2 = 1;
            i3 = 3;
            String format2 = String.format("Could not find resources: %d %d %d", Integer.valueOf(e2), Integer.valueOf(e3), Integer.valueOf(e4));
            th = null;
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, format2, null);
            }
        }
        String i8 = h50.i("Mapping file ID is: ", str3);
        if (Log.isLoggable(str8, i3)) {
            Log.d(str8, i8, th);
        }
        int size = arrayList.size();
        int i9 = i;
        while (i9 < size) {
            Object obj2 = arrayList.get(i9);
            i9++;
            x21 x21Var = (x21) obj2;
            String str10 = x21Var.a;
            String str11 = x21Var.b;
            String str12 = x21Var.c;
            int i10 = size;
            StringBuilder n = mob.n("Build id for ", str10, " on ", str11, ": ");
            n.append(str12);
            String sb2 = n.toString();
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, sb2, null);
            }
            size = i10;
        }
        String str13 = str4;
        try {
            ps a2 = ps.a(context, os5Var, str13, str3, arrayList, new gj2(context, (byte) 28));
            String str14 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str8, 2)) {
                Log.v(str8, str14, null);
            }
            ll2 ll2Var = new ll2((byte) 22);
            String str15 = a2.f;
            String str16 = a2.g;
            String d = os5Var.d();
            jbi jbiVar = new jbi((byte) 28);
            v87 v87Var = new v87(jbiVar, (byte) 25);
            sw9 sw9Var = new sw9((bi4) obj);
            Locale locale = Locale.US;
            zd3 zd3Var = new zd3(zt6.o("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str13, "/settings"), ll2Var);
            String str17 = Build.MANUFACTURER;
            String str18 = os5.h;
            String r = sh4.r(str17.replaceAll(str18, ""), "/", Build.MODEL.replaceAll(str18, ""));
            String replaceAll2 = Build.VERSION.INCREMENTAL.replaceAll(str18, "");
            String replaceAll3 = Build.VERSION.RELEASE.replaceAll(str18, "");
            int e5 = fp2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (e5 == 0) {
                e5 = fp2.e(context, "com.crashlytics.android.build_id", "string");
            }
            if (e5 != 0) {
                str5 = context.getResources().getString(e5);
            } else {
                str5 = null;
            }
            String[] strArr = {str5, str13, str16, str15};
            ArrayList arrayList2 = new ArrayList();
            int i11 = 0;
            while (i11 < 4) {
                String str19 = strArr[i11];
                String[] strArr2 = strArr;
                if (str19 != null) {
                    arrayList2.add(str19.replace("-", "").toLowerCase(Locale.US));
                }
                i11++;
                strArr = strArr2;
            }
            Collections.sort(arrayList2);
            StringBuilder sb3 = new StringBuilder();
            int size2 = arrayList2.size();
            int i12 = 0;
            while (i12 < size2) {
                Object obj3 = arrayList2.get(i12);
                i12++;
                sb3.append((String) obj3);
                arrayList2 = arrayList2;
            }
            String sb4 = sb3.toString();
            if (sb4.length() > 0) {
                str6 = fp2.k(sb4);
            } else {
                str6 = null;
            }
            if (d != null) {
                i4 = 4;
            } else {
                i4 = i2;
            }
            w89 w89Var = new w89(context, new cma(str13, r, replaceAll2, replaceAll3, os5Var, str6, str16, str15, eu2.h(i4)), jbiVar, v87Var, sw9Var, zd3Var, q83Var);
            AtomicReference atomicReference = (AtomicReference) w89Var.h;
            AtomicReference atomicReference2 = w89Var.a;
            if (((Context) w89Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((cma) w89Var.c).f) && (b = w89Var.b(i2)) != null) {
                atomicReference2.set(b);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b);
                onSuccessTask = Tasks.forResult(null);
            } else {
                ila b2 = w89Var.b(3);
                if (b2 != null) {
                    atomicReference2.set(b2);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b2);
                }
                q83 q83Var2 = (q83) w89Var.g;
                Task task2 = q83Var2.h.getTask();
                synchronized (q83Var2.c) {
                    task = q83Var2.d.getTask();
                }
                onSuccessTask = wr6.c(task2, task).onSuccessTask((e23) d57Var2.b, new ul9(w89Var, d57Var2, (byte) 5));
            }
            onSuccessTask.addOnFailureListener(executorService, new gn4((byte) 4));
            bi4 bi4Var = (bi4) qe1Var.h;
            Context context2 = (Context) qe1Var.a;
            boolean c = fp2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", fp2.c(context2, "com.crashlytics.RequireBuildId", true));
            String str20 = a2.b;
            if (!c) {
                if (Log.isLoggable(str8, 2)) {
                    Log.v(str8, "Configured not to require a build ID.", null);
                }
            } else if (TextUtils.isEmpty(str20)) {
                Log.e(str8, ".");
                Log.e(str8, ".     |  | ");
                Log.e(str8, ".     |  |");
                Log.e(str8, ".     |  |");
                Log.e(str8, ".   \\ |  | /");
                Log.e(str8, ".    \\    /");
                Log.e(str8, ".     \\  /");
                Log.e(str8, ".      \\/");
                Log.e(str8, ".");
                Log.e(str8, "The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                Log.e(str8, ".");
                Log.e(str8, ".      /\\");
                Log.e(str8, ".     /  \\");
                Log.e(str8, ".    /    \\");
                Log.e(str8, ".   / |  | \\");
                Log.e(str8, ".     |  |");
                Log.e(str8, ".     |  |");
                Log.e(str8, ".     |  |");
                Log.e(str8, ".");
                rfe.b("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                return null;
            }
            String str21 = new l71().a;
            try {
                qe1Var.e = new gj2("crash_marker", bi4Var, (byte) 21);
                qe1Var.d = new gj2("initialization_marker", bi4Var, (byte) 21);
                d57 d57Var4 = d57Var;
                bi4 bi4Var2 = new bi4(str21, bi4Var, d57Var4);
                gj2 gj2Var = new gj2(bi4Var);
                kf4 kf4Var = new kf4(new j0b[]{new ll2((byte) 26)});
                ((m48) ((hj8) qe1Var.m).b).a(new s98((byte) 25));
                qe1Var.f = new u03((Context) qe1Var.a, (os5) qe1Var.g, (q83) qe1Var.b, (bi4) qe1Var.h, (gj2) qe1Var.e, a2, bi4Var2, gj2Var, fka.d((Context) qe1Var.a, (os5) qe1Var.g, (bi4) qe1Var.h, a2, gj2Var, bi4Var2, kf4Var, w89Var, (ey3) qe1Var.c, (q03) qe1Var.k, (d57) qe1Var.n), (w03) qe1Var.l, (yk) qe1Var.j, (q03) qe1Var.k, (d57) qe1Var.n);
                gj2 gj2Var2 = (gj2) qe1Var.d;
                boolean exists = new File((File) ((bi4) gj2Var2.c).c, (String) gj2Var2.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((e23) d57Var4.b).a.submit(new sl(qe1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                u03 u03Var = (u03) qe1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((e23) u03Var.e.b).a(new zw2(u03Var, str21, (byte) 5));
                d23 d23Var = new d23(new sw9(u03Var, (byte) 25), w89Var, defaultUncaughtExceptionHandler, u03Var.j);
                u03Var.n = d23Var;
                Thread.setDefaultUncaughtExceptionHandler(d23Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((u03) qe1Var.f).c(str21);
                }
                if (exists && (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0 || ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) != null && activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str8, 3)) {
                        Log.d(str8, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                    }
                    qe1Var.b(w89Var);
                } else {
                    if (Log.isLoggable(str8, 3)) {
                        Log.d(str8, "Successfully configured exception handler.", null);
                    }
                    ((e23) d57Var4.b).a(new v03(qe1Var, w89Var, (byte) 0));
                }
            } catch (Exception e6) {
                Log.e(str8, "Crashlytics was not started due to an exception during initialization", e6);
                qe1Var.f = null;
            }
            hn4Var = new hn4(qe1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str8, "Error retrieving app package info.", e7);
            hn4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n2 = nu8.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, n2, null);
            }
        }
        return hn4Var;
    }

    @Override
    public final void r(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final Object then(Task task) {
        return (Task) ((s03) this.b).call();
    }

    @Override
    public final void u(ze zeVar, int i) {
        ((og2) this.b).run();
    }

    @Override
    public final boolean z(View view) {
        byte b = this.a;
        return false;
    }

    public ao2(al alVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public ao2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void o() {
    }

    private final void c(View view, float f, float f2) {
    }

    private final void p(View view, float f, float f2) {
    }
}
