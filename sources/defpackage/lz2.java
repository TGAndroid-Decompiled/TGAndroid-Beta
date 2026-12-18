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
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ContactsWidgetConfigActivity;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
public final class lz2 implements d04, aj3, ju2, Continuation, qm9, OnSuccessListener, m8, n4b, yj6, kx2, nyc, nr4, rm9, wd, qo7, e6, sy8, bt3, i68, f7b {
    public final byte a;
    public final Object b;

    public lz2(pk pkVar, im6 im6Var, k57 k57Var, IOException iOException, boolean z) {
        this.a = (byte) 16;
        this.b = k57Var;
    }

    @Override
    public final boolean J(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final cod J0(View view, cod codVar) {
        tw3 tw3Var = (tw3) this.b;
        tw3Var.e = codVar;
        u16 I0 = cm.I0(codVar, false);
        u16 I02 = cm.I0(codVar, true);
        if (!tw3Var.f.equals(I0) || !tw3Var.h.equals(I02)) {
            cm.m = I0.b;
            cm.n = I0.d;
            tw3Var.f = I0;
            tw3Var.h = I02;
            tw3Var.requestLayout();
        }
        int childCount = tw3Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = tw3Var.getChildAt(i);
            if ((childAt instanceof ActionBarLayout) || childAt.getTag() == null) {
                c2d.b(childAt, codVar);
            }
        }
        tw3Var.invalidate();
        return cod.b;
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
            DictationAsr.p();
        }
    }

    @Override
    public final void accept(Object obj) {
        ((ax3) obj).a((c5g) this.b);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        ((g50) this.b).run();
        return true;
    }

    @Override
    public final void c(kyc kycVar) {
        uv7 uv7Var = (uv7) ((kn4) this.b).a;
        uv7Var.e.execute(new dq7(uv7Var, kycVar, (byte) 13));
    }

    @Override
    public final boolean d(int r37, final android.view.View r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lz2.d(int, android.view.View):boolean");
    }

    @Override
    public final void e() {
        ContactsWidgetConfigActivity contactsWidgetConfigActivity = (ContactsWidgetConfigActivity) this.b;
        int i = ContactsWidgetConfigActivity.J;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", contactsWidgetConfigActivity.I);
        contactsWidgetConfigActivity.setResult(-1, intent);
        contactsWidgetConfigActivity.finish();
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        zqc G;
        Object obj;
        long j;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                g53 g53Var = (g53) obj2;
                HashSet hashSet = g53Var.V1;
                if (!g53Var.W1 && (G = g53Var.X1.G(i - 1)) != null && (obj = G.H) != null) {
                    if (obj instanceof TLRPC.User) {
                        j = ((TLRPC.User) obj).id;
                    } else if (obj instanceof TLRPC.Chat) {
                        j = ((TLRPC.Chat) obj).id;
                    } else {
                        return;
                    }
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                    } else {
                        hashSet.add(Long.valueOf(j));
                    }
                    if (view instanceof yja) {
                        ((yja) view).c(hashSet.contains(Long.valueOf(j)), true);
                        return;
                    }
                    return;
                }
                return;
            default:
                ((DataAutoDownloadActivity) obj2).x0(f, i, view);
                return;
        }
    }

    @Override
    public final void g(vc9 vc9Var) {
        v23 v23Var = (v23) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        v23Var.b.set((v23) vc9Var.get());
    }

    @Override
    public final void h(float f) {
        zyc zycVar = ((uyc) this.b).b;
        if (zycVar.f == f) {
            return;
        }
        zycVar.f = f;
        zycVar.c(false);
    }

    @Override
    public final void i(Canvas canvas, float f, Rect rect, Paint paint) {
        ((uo3) this.b).S(canvas, f, rect, paint);
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 13:
                ((qk) obj).t((dc4) obj2);
                return;
            case 14:
                ((qk) obj).onSeekStarted((pk) obj2);
                return;
            case 15:
                ((qk) obj).i((ud3) obj2);
                return;
            default:
                ((qk) obj).a((k57) obj2);
                return;
        }
    }

    @Override
    public final void m(b7b b7bVar, float f, float f2) {
        ((pz3) this.b).i(b7bVar, f, f2);
    }

    @Override
    public final void n(int i) {
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((w92) this.b).e;
        aw3 aw3Var = (aw3) dataAutoDownloadActivity.c.get(i);
        if (aw3Var == dataAutoDownloadActivity.H) {
            dataAutoDownloadActivity.e = 0;
        } else if (aw3Var == dataAutoDownloadActivity.I) {
            dataAutoDownloadActivity.e = 1;
        } else if (aw3Var == dataAutoDownloadActivity.J) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i2 = dataAutoDownloadActivity.f;
        if (i2 == 0) {
            bw3.q(DataAutoDownloadActivity.p0(dataAutoDownloadActivity)).T = dataAutoDownloadActivity.e;
        } else if (i2 == 1) {
            bw3.q(DataAutoDownloadActivity.q0(dataAutoDownloadActivity)).U = dataAutoDownloadActivity.e;
        } else {
            bw3.q(DataAutoDownloadActivity.r0(dataAutoDownloadActivity)).V = dataAutoDownloadActivity.e;
        }
        SharedPreferences.Editor edit = ep7.s1(DataAutoDownloadActivity.s0(dataAutoDownloadActivity)).d4.edit();
        edit.putInt(dataAutoDownloadActivity.O, dataAutoDownloadActivity.e);
        edit.commit();
        bw3.q(DataAutoDownloadActivity.t0(dataAutoDownloadActivity)).g();
        for (int i3 = 0; i3 < 4; i3++) {
            co9 N = dataAutoDownloadActivity.b.N(DataAutoDownloadActivity.i0(dataAutoDownloadActivity) + i3);
            if (N != null) {
                dataAutoDownloadActivity.a.t(N, DataAutoDownloadActivity.i0(dataAutoDownloadActivity) + i3);
            }
        }
        dataAutoDownloadActivity.M = true;
    }

    @Override
    public final void o(KeyEvent keyEvent) {
        o8 o8Var = (o8) ((i9) this.b).b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && o8Var != null && o8Var.isShowing()) {
            o8Var.d(true);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 5:
                ((j53) obj2).invoke(obj);
                return;
            case 6:
                ((k63) obj2).invoke(obj);
                return;
            case 7:
                ((k63) obj2).invoke(obj);
                return;
            case 8:
                ((k63) obj2).invoke(obj);
                return;
            default:
                ((a73) obj2).invoke(obj);
                return;
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                ((ei2) obj).run();
                return;
            default:
                ((vz3) obj).a.d.p();
                return;
        }
    }

    @Override
    public final Object then(Task task) {
        return (Task) ((r23) this.b).call();
    }

    @Override
    public final Object x(pp2 pp2Var) {
        String str;
        String str2;
        String str3;
        p97 p97Var;
        String str4;
        int i;
        int i2;
        int i3;
        Throwable th;
        dq4 dq4Var;
        String str5;
        String str6;
        int i4;
        Task task;
        Task onSuccessTask;
        NetworkInfo activeNetworkInfo;
        nsa b;
        String replaceAll;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i5 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        aq4 aq4Var = (aq4) pp2Var.b(aq4.class);
        jq4 jq4Var = (jq4) pp2Var.b(jq4.class);
        b98 o = pp2Var.o(v23.class);
        b98 o2 = pp2Var.o(mk.class);
        b98 o3 = pp2Var.o(vq4.class);
        ExecutorService executorService = (ExecutorService) pp2Var.i(crashlyticsRegistrar.c);
        aq4Var.a();
        Context context = aq4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        p97 p97Var2 = new p97((ExecutorService) pp2Var.i(crashlyticsRegistrar.a), (ExecutorService) pp2Var.i(crashlyticsRegistrar.b));
        ?? obj = new Object();
        String str7 = ((xa0) d49.a.b(context)).a;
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
                replaceAll = yq2.k(str7);
            } else {
                replaceAll = str7.replaceAll("[^a-zA-Z0-9.]", "_");
            }
            sb.append(replaceAll);
            str2 = sb.toString();
        }
        File file = new File(filesDir, str2);
        wk4.c(file);
        obj.c = file;
        File file2 = new File(file, "open-sessions");
        wk4.c(file2);
        obj.d = file2;
        File file3 = new File(file, "reports");
        wk4.c(file3);
        obj.e = file3;
        File file4 = new File(file, "priority-reports");
        wk4.c(file4);
        obj.f = file4;
        File file5 = new File(file, "native-reports");
        wk4.c(file5);
        obj.h = file5;
        qa3 qa3Var = new qa3(aq4Var);
        dx5 dx5Var = new dx5(context, packageName, jq4Var, qa3Var);
        v23 v23Var = new v23(o);
        ok okVar = new ok(o2);
        p23 p23Var = new p23(qa3Var, obj);
        er4 er4Var = er4.a;
        nra nraVar = nra.a;
        er4 er4Var2 = er4.a;
        cr4 a = er4.a(nraVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + nraVar + " already registered.");
        } else {
            a.b = p23Var;
            Log.d("FirebaseSessions", "Subscriber " + nraVar + " registered.");
            a.a.countDown();
        }
        String str8 = str;
        ef1 ef1Var = new ef1(aq4Var, dx5Var, v23Var, qa3Var, new nk(okVar), new nk(okVar), obj, p23Var, new pf9(o3, (byte) 3), p97Var2);
        p97 p97Var3 = (p97) ef1Var.n;
        aq4Var.a();
        String str9 = aq4Var.c.b;
        int e = yq2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (e == 0) {
            e = yq2.e(context, "com.crashlytics.android.build_id", "string");
        }
        if (e != 0) {
            str3 = context.getResources().getString(e);
        } else {
            str3 = null;
        }
        ArrayList arrayList = new ArrayList();
        int e2 = yq2.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int e3 = yq2.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int e4 = yq2.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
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
                    arrayList.add(new e31(stringArray[i7], stringArray2[i7], stringArray3[i7]));
                    i6 = i7 + 1;
                    str9 = str9;
                    p97Var3 = p97Var3;
                }
                p97Var = p97Var3;
                str4 = str9;
            } else {
                p97Var = p97Var3;
                str4 = str9;
                String format = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable(str8, 3)) {
                    Log.d(str8, format, null);
                }
            }
            i3 = 3;
            th = null;
        } else {
            p97Var = p97Var3;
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
        String i8 = y40.i("Mapping file ID is: ", str3);
        if (Log.isLoggable(str8, i3)) {
            Log.d(str8, i8, th);
        }
        int size = arrayList.size();
        int i9 = i;
        while (i9 < size) {
            Object obj2 = arrayList.get(i9);
            i9++;
            e31 e31Var = (e31) obj2;
            String str10 = e31Var.a;
            String str11 = e31Var.b;
            String str12 = e31Var.c;
            int i10 = size;
            StringBuilder j = cyb.j("Build id for ", str10, " on ", str11, ": ");
            j.append(str12);
            String sb2 = j.toString();
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, sb2, null);
            }
            size = i10;
        }
        String str13 = str4;
        try {
            es a2 = es.a(context, dx5Var, str13, str3, arrayList, new yk2(context, (byte) 25));
            String str14 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str8, 2)) {
                Log.v(str8, str14, null);
            }
            pvf pvfVar = new pvf((byte) 21);
            String str15 = a2.f;
            String str16 = a2.g;
            String d = dx5Var.d();
            ?? obj3 = new Object();
            it8 it8Var = new it8(obj3, (byte) 16);
            uu6 uu6Var = new uu6((wk4) obj);
            Locale locale = Locale.US;
            ha5 ha5Var = new ha5(ny6.m("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str13, "/settings"), pvfVar);
            String str17 = Build.MANUFACTURER;
            String str18 = dx5.h;
            String r = nk4.r(str17.replaceAll(str18, ""), "/", Build.MODEL.replaceAll(str18, ""));
            String replaceAll2 = Build.VERSION.INCREMENTAL.replaceAll(str18, "");
            String replaceAll3 = Build.VERSION.RELEASE.replaceAll(str18, "");
            int e5 = yq2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (e5 == 0) {
                e5 = yq2.e(context, "com.crashlytics.android.build_id", "string");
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
                Object obj4 = arrayList2.get(i12);
                i12++;
                sb3.append((String) obj4);
                arrayList2 = arrayList2;
            }
            String sb4 = sb3.toString();
            if (sb4.length() > 0) {
                str6 = yq2.k(sb4);
            } else {
                str6 = null;
            }
            if (d != null) {
                i4 = 4;
            } else {
                i4 = i2;
            }
            le1 le1Var = new le1(context, new ita(str13, r, replaceAll2, replaceAll3, dx5Var, str6, str16, str15, xv2.h(i4)), obj3, it8Var, uu6Var, ha5Var, qa3Var);
            AtomicReference atomicReference = (AtomicReference) le1Var.h;
            AtomicReference atomicReference2 = (AtomicReference) le1Var.g;
            if (((Context) le1Var.a).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((ita) le1Var.b).f) && (b = le1Var.b(i2)) != null) {
                atomicReference2.set(b);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b);
                onSuccessTask = Tasks.forResult(null);
            } else {
                nsa b2 = le1Var.b(3);
                if (b2 != null) {
                    atomicReference2.set(b2);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b2);
                }
                qa3 qa3Var2 = (qa3) le1Var.f;
                Task task2 = qa3Var2.h.getTask();
                synchronized (qa3Var2.c) {
                    task = qa3Var2.d.getTask();
                }
                onSuccessTask = j36.c(task2, task).onSuccessTask((d43) p97Var2.b, new iga(le1Var, p97Var2, false, (byte) 2));
            }
            onSuccessTask.addOnFailureListener(executorService, new cq4((byte) 4));
            wk4 wk4Var = (wk4) ef1Var.h;
            Context context2 = (Context) ef1Var.a;
            boolean c = yq2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", yq2.c(context2, "com.crashlytics.RequireBuildId", true));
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
                wzb.b("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                return null;
            }
            String str21 = new u71().a;
            try {
                ef1Var.e = new yk2("crash_marker", wk4Var, (byte) 18);
                ef1Var.d = new yk2("initialization_marker", wk4Var, (byte) 18);
                p97 p97Var4 = p97Var;
                nu2 nu2Var = new nu2(str21, wk4Var, p97Var4);
                yk2 yk2Var = new yk2(wk4Var);
                lu4 lu4Var = new lu4(new a8b[]{new pvf((byte) 25)});
                ((b98) ((pf9) ef1Var.m).b).a(new ce8((byte) 26));
                ef1Var.f = new t23((Context) ef1Var.a, (dx5) ef1Var.g, (qa3) ef1Var.b, (wk4) ef1Var.h, (yk2) ef1Var.e, a2, nu2Var, yk2Var, kra.d((Context) ef1Var.a, (dx5) ef1Var.g, (wk4) ef1Var.h, a2, yk2Var, nu2Var, lu4Var, le1Var, (bb4) ef1Var.c, (p23) ef1Var.k, (p97) ef1Var.n), (v23) ef1Var.l, (nk) ef1Var.j, (p23) ef1Var.k, (p97) ef1Var.n);
                yk2 yk2Var2 = (yk2) ef1Var.d;
                boolean exists = new File((File) ((wk4) yk2Var2.c).c, (String) yk2Var2.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((d43) p97Var4.b).a.submit(new hl(ef1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                t23 t23Var = (t23) ef1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((d43) t23Var.e.b).a(new xy2(t23Var, str21, (byte) 4));
                c43 c43Var = new c43(new y2a(t23Var, (byte) 25), le1Var, defaultUncaughtExceptionHandler, t23Var.j);
                t23Var.n = c43Var;
                Thread.setDefaultUncaughtExceptionHandler(c43Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((t23) ef1Var.f).c(str21);
                }
                if (exists && (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0 || ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) != null && activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str8, 3)) {
                        Log.d(str8, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                    }
                    ef1Var.b(le1Var);
                } else {
                    if (Log.isLoggable(str8, 3)) {
                        Log.d(str8, "Successfully configured exception handler.", null);
                    }
                    ((d43) p97Var4.b).a(new u23(ef1Var, le1Var, (byte) 0));
                }
            } catch (Exception e6) {
                Log.e(str8, "Crashlytics was not started due to an exception during initialization", e6);
                ef1Var.f = null;
            }
            dq4Var = new dq4(ef1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str8, "Error retrieving app package info.", e7);
            dq4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n = wz8.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, n, null);
            }
        }
        return dq4Var;
    }

    @Override
    public final void y(View view, float f, float f2) {
        byte b = this.a;
    }

    public lz2(pk pkVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public lz2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void q() {
    }

    private final void j(View view, float f, float f2) {
    }

    private final void k(View view, float f, float f2) {
    }
}
