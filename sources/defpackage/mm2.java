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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.q;
import org.telegram.ui.ContactsWidgetConfigActivity;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
public final class mm2 implements o7, wjf, ow3, lf3, ar2, Continuation, gb9, OnSuccessListener, m8, eqa, mb6, zt2, nmf, dm4, hb9, te, sf7, f6, lo8, mp3 {
    public final byte a;
    public final Object b;

    public mm2(cl clVar, ud6 ud6Var, ax6 ax6Var, IOException iOException, boolean z) {
        this.a = (byte) 19;
        this.b = ax6Var;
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
        ((mt3) obj).a((ojh) this.b);
    }

    @Override
    public final void b(Canvas canvas, float f, Rect rect, Paint paint) {
        ((cl3) this.b).S(canvas, f, rect, paint);
    }

    @Override
    public final void d(kmf kmfVar) {
        xm7 xm7Var = (xm7) ((bn3) this.b).b;
        xm7Var.e.execute(new zf7(xm7Var, kmfVar, (byte) 17));
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        aff G;
        Object obj;
        long j;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                r13 r13Var = (r13) obj2;
                HashSet hashSet = r13Var.V1;
                if (!r13Var.W1 && (G = r13Var.X1.G(i - 1)) != null && (obj = G.H) != null) {
                    if (obj instanceof s8d) {
                        j = ((s8d) obj).id;
                    } else if (obj instanceof iqb) {
                        j = ((iqb) obj).id;
                    } else {
                        return;
                    }
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                    } else {
                        hashSet.add(Long.valueOf(j));
                    }
                    if (view instanceof b7a) {
                        ((b7a) view).c(hashSet.contains(Long.valueOf(j)), true);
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
    public final boolean f(int r37, final android.view.View r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mm2.f(int, android.view.View):boolean");
    }

    @Override
    public final void g(x19 x19Var) {
        hz2 hz2Var = (hz2) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        hz2Var.b.set((hz2) x19Var.get());
    }

    @Override
    public final void h(float f) {
        zmf zmfVar = ((umf) this.b).b;
        if (zmfVar.f == f) {
            return;
        }
        zmfVar.f = f;
        zmfVar.c(false);
    }

    @Override
    public final boolean i(jxb jxbVar) {
        ((k50) this.b).run();
        return true;
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 16:
                ((dl) obj).s((n74) obj2);
                return;
            case 17:
                ((dl) obj).onSeekStarted((cl) obj2);
                return;
            case 18:
                ((dl) obj).b((fa3) obj2);
                return;
            default:
                ((dl) obj).a((ax6) obj2);
                return;
        }
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        nu2 nu2Var = (nu2) this.b;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = ((aff) obj).d;
        if (i == 1) {
            s8d b2 = nu2Var.getMessagesController().b2(Long.valueOf(nu2Var.L));
            if (b2 != null && nu2Var.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nu2Var.r, nu2Var.getParentActivity());
                String M0 = rf6.M0(2131751475, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = rf6.M0(2131754056, null);
                alertDialog$Builder.j(rf6.M0(2131751521, null), new y72(nu2Var, b2, (byte) 10));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            }
        } else if (i == 2) {
            boolean z = !nu2Var.b0;
            nu2Var.b0 = z;
            ((vre) view).setChecked(z);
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
    public final void l(int i) {
        qm2 qm2Var = ((q) this.b).a;
        boolean z = true;
        if (i != 1 && i != 2) {
            if (i == 3) {
                qm2Var.g();
                return;
            }
            return;
        }
        if (i != 2) {
            z = false;
        }
        qm2Var.f(z);
    }

    @Override
    public final void m(int i) {
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((st) this.b).e;
        ks3 ks3Var = (ks3) dataAutoDownloadActivity.c.get(i);
        if (ks3Var == dataAutoDownloadActivity.H) {
            dataAutoDownloadActivity.e = 0;
        } else if (ks3Var == dataAutoDownloadActivity.I) {
            dataAutoDownloadActivity.e = 1;
        } else if (ks3Var == dataAutoDownloadActivity.J) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i2 = dataAutoDownloadActivity.f;
        if (i2 == 0) {
            ls3.q(DataAutoDownloadActivity.p0(dataAutoDownloadActivity)).T = dataAutoDownloadActivity.e;
        } else if (i2 == 1) {
            ls3.q(DataAutoDownloadActivity.q0(dataAutoDownloadActivity)).U = dataAutoDownloadActivity.e;
        } else {
            ls3.q(DataAutoDownloadActivity.r0(dataAutoDownloadActivity)).V = dataAutoDownloadActivity.e;
        }
        SharedPreferences.Editor edit = gg7.w1(DataAutoDownloadActivity.s0(dataAutoDownloadActivity)).d4.edit();
        edit.putInt(dataAutoDownloadActivity.O, dataAutoDownloadActivity.e);
        edit.commit();
        ls3.q(DataAutoDownloadActivity.t0(dataAutoDownloadActivity)).g();
        for (int i3 = 0; i3 < 4; i3++) {
            rc9 N = dataAutoDownloadActivity.b.N(DataAutoDownloadActivity.i0(dataAutoDownloadActivity) + i3);
            if (N != null) {
                dataAutoDownloadActivity.a.t(N, DataAutoDownloadActivity.i0(dataAutoDownloadActivity) + i3);
            }
        }
        dataAutoDownloadActivity.M = true;
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        o8 o8Var = (o8) ((i9) this.b).b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && o8Var != null && o8Var.isShowing()) {
            o8Var.d(true);
        }
    }

    @Override
    public final void o(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                ((u13) obj2).invoke(obj);
                return;
            case 9:
                ((u23) obj2).invoke(obj);
                return;
            case 10:
                ((u23) obj2).invoke(obj);
                return;
            case 11:
                ((u23) obj2).invoke(obj);
                return;
            default:
                ((l33) obj2).invoke(obj);
                return;
        }
    }

    @Override
    public final Object p0(hm2 hm2Var) {
        String str;
        String str2;
        String str3;
        f17 f17Var;
        String str4;
        int i;
        int i2;
        int i3;
        Throwable th;
        uk4 uk4Var;
        String str5;
        String str6;
        int i4;
        Task task;
        Task onSuccessTask;
        NetworkInfo activeNetworkInfo;
        xea b;
        String replaceAll;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i5 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        rk4 rk4Var = (rk4) hm2Var.b(rk4.class);
        al4 al4Var = (al4) hm2Var.b(al4.class);
        c08 s = hm2Var.s(hz2.class);
        c08 s2 = hm2Var.s(zk.class);
        c08 s3 = hm2Var.s(ml4.class);
        ExecutorService executorService = (ExecutorService) hm2Var.l(crashlyticsRegistrar.c);
        rk4Var.a();
        Context context = rk4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        f17 f17Var2 = new f17((ExecutorService) hm2Var.l(crashlyticsRegistrar.a), (ExecutorService) hm2Var.l(crashlyticsRegistrar.b));
        ?? obj = new Object();
        String str7 = ((ab0) qt8.a.b(context)).a;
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
                replaceAll = rn2.k(str7);
            } else {
                replaceAll = str7.replaceAll("[^a-zA-Z0-9.]", "_");
            }
            sb.append(replaceAll);
            str2 = sb.toString();
        }
        File file = new File(filesDir, str2);
        xf4.c(file);
        obj.c = file;
        File file2 = new File(file, "open-sessions");
        xf4.c(file2);
        obj.d = file2;
        File file3 = new File(file, "reports");
        xf4.c(file3);
        obj.e = file3;
        File file4 = new File(file, "priority-reports");
        xf4.c(file4);
        obj.f = file4;
        File file5 = new File(file, "native-reports");
        xf4.c(file5);
        obj.h = file5;
        b73 b73Var = new b73(rk4Var);
        hp5 hp5Var = new hp5(context, packageName, al4Var, b73Var);
        hz2 hz2Var = new hz2(s);
        bl blVar = new bl(s2);
        bz2 bz2Var = new bz2(b73Var, obj);
        ul4 ul4Var = ul4.a;
        aea aeaVar = aea.a;
        ul4 ul4Var2 = ul4.a;
        sl4 a = ul4.a(aeaVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + aeaVar + " already registered.");
        } else {
            a.b = bz2Var;
            Log.d("FirebaseSessions", "Subscriber " + aeaVar + " registered.");
            a.a.countDown();
        }
        String str8 = str;
        be1 be1Var = new be1(rk4Var, hp5Var, hz2Var, b73Var, new al(blVar), new al(blVar), obj, bz2Var, new je8(s3, (byte) 9), f17Var2);
        f17 f17Var3 = (f17) be1Var.n;
        rk4Var.a();
        String str9 = rk4Var.c.b;
        int e = rn2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (e == 0) {
            e = rn2.e(context, "com.crashlytics.android.build_id", "string");
        }
        if (e != 0) {
            str3 = context.getResources().getString(e);
        } else {
            str3 = null;
        }
        ArrayList arrayList = new ArrayList();
        int e2 = rn2.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int e3 = rn2.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int e4 = rn2.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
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
                    arrayList.add(new l21(stringArray[i7], stringArray2[i7], stringArray3[i7]));
                    i6 = i7 + 1;
                    str9 = str9;
                    f17Var3 = f17Var3;
                }
                f17Var = f17Var3;
                str4 = str9;
            } else {
                f17Var = f17Var3;
                str4 = str9;
                String format = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable(str8, 3)) {
                    Log.d(str8, format, null);
                }
            }
            i3 = 3;
            th = null;
        } else {
            f17Var = f17Var3;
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
        String i8 = c50.i("Mapping file ID is: ", str3);
        if (Log.isLoggable(str8, i3)) {
            Log.d(str8, i8, th);
        }
        int size = arrayList.size();
        int i9 = i;
        while (i9 < size) {
            Object obj2 = arrayList.get(i9);
            i9++;
            l21 l21Var = (l21) obj2;
            String str10 = l21Var.a;
            String str11 = l21Var.b;
            String str12 = l21Var.c;
            int i10 = size;
            StringBuilder o = loa.o("Build id for ", str10, " on ", str11, ": ");
            o.append(str12);
            String sb2 = o.toString();
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, sb2, null);
            }
            size = i10;
        }
        String str13 = str4;
        try {
            rs a2 = rs.a(context, hp5Var, str13, str3, arrayList, new e17(context, (byte) 29));
            String str14 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str8, 2)) {
                Log.v(str8, str14, null);
            }
            bj5 bj5Var = new bj5((byte) 22);
            String str15 = a2.f;
            String str16 = a2.g;
            String d = hp5Var.d();
            hsi hsiVar = new hsi((byte) 28);
            fx6 fx6Var = new fx6(hsiVar, (byte) 28);
            tq9 tq9Var = new tq9((xf4) obj);
            Locale locale = Locale.US;
            ud3 ud3Var = new ud3(zo6.o("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str13, "/settings"), bj5Var);
            String str17 = Build.MANUFACTURER;
            String str18 = hp5.h;
            String s4 = of4.s(str17.replaceAll(str18, ""), "/", Build.MODEL.replaceAll(str18, ""));
            String replaceAll2 = Build.VERSION.INCREMENTAL.replaceAll(str18, "");
            String replaceAll3 = Build.VERSION.RELEASE.replaceAll(str18, "");
            int e5 = rn2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (e5 == 0) {
                e5 = rn2.e(context, "com.crashlytics.android.build_id", "string");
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
                str6 = rn2.k(sb4);
            } else {
                str6 = null;
            }
            if (d != null) {
                i4 = 4;
            } else {
                i4 = i2;
            }
            n39 n39Var = new n39(context, new rfa(str13, s4, replaceAll2, replaceAll3, hp5Var, str6, str16, str15, os2.h(i4)), hsiVar, fx6Var, tq9Var, ud3Var, b73Var);
            AtomicReference atomicReference = (AtomicReference) n39Var.h;
            AtomicReference atomicReference2 = n39Var.a;
            if (((Context) n39Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((rfa) n39Var.c).f) && (b = n39Var.b(i2)) != null) {
                atomicReference2.set(b);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b);
                onSuccessTask = Tasks.forResult(null);
            } else {
                xea b2 = n39Var.b(3);
                if (b2 != null) {
                    atomicReference2.set(b2);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b2);
                }
                b73 b73Var2 = (b73) n39Var.g;
                Task task2 = b73Var2.h.getTask();
                synchronized (b73Var2.c) {
                    task = b73Var2.d.getTask();
                }
                onSuccessTask = do6.c(task2, task).onSuccessTask((p03) f17Var2.b, new xc9(n39Var, f17Var2, false, (byte) 8));
            }
            onSuccessTask.addOnFailureListener(executorService, new tk4((byte) 4));
            xf4 xf4Var = (xf4) be1Var.h;
            Context context2 = (Context) be1Var.a;
            boolean c = rn2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", rn2.c(context2, "com.crashlytics.RequireBuildId", true));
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
                une.b("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                return null;
            }
            String str21 = new z61().a;
            try {
                be1Var.e = new e17("crash_marker", xf4Var, (byte) 22);
                be1Var.d = new e17("initialization_marker", xf4Var, (byte) 22);
                f17 f17Var4 = f17Var;
                xf4 xf4Var2 = new xf4(str21, xf4Var, f17Var4);
                uh2 uh2Var = new uh2(xf4Var);
                nw3 nw3Var = new nw3(new rta[]{new bj5((byte) 26)});
                ((c08) ((je8) be1Var.m).b).a(new h58((byte) 25));
                be1Var.f = new fz2((Context) be1Var.a, (hp5) be1Var.g, (b73) be1Var.b, (xf4) be1Var.h, (e17) be1Var.e, a2, xf4Var2, uh2Var, xda.d((Context) be1Var.a, (hp5) be1Var.g, (xf4) be1Var.h, a2, uh2Var, xf4Var2, nw3Var, n39Var, (oj3) be1Var.c, (bz2) be1Var.k, (f17) be1Var.n), (hz2) be1Var.l, (al) be1Var.j, (bz2) be1Var.k, (f17) be1Var.n);
                e17 e17Var = (e17) be1Var.d;
                boolean exists = new File((File) ((xf4) e17Var.c).c, (String) e17Var.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((p03) f17Var4.b).a.submit(new ul(be1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                fz2 fz2Var = (fz2) be1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((p03) fz2Var.e.b).a(new kv2(fz2Var, str21, (byte) 5));
                o03 o03Var = new o03(new dig(fz2Var), n39Var, defaultUncaughtExceptionHandler, fz2Var.j);
                fz2Var.n = o03Var;
                Thread.setDefaultUncaughtExceptionHandler(o03Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((fz2) be1Var.f).c(str21);
                }
                if (exists && (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0 || ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) != null && activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str8, 3)) {
                        Log.d(str8, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                    }
                    be1Var.b(n39Var);
                } else {
                    if (Log.isLoggable(str8, 3)) {
                        Log.d(str8, "Successfully configured exception handler.", null);
                    }
                    ((p03) f17Var4.b).a(new gz2(be1Var, n39Var, (byte) 0));
                }
            } catch (Exception e6) {
                Log.e(str8, "Crashlytics was not started due to an exception during initialization", e6);
                be1Var.f = null;
            }
            uk4Var = new uk4(be1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str8, "Error retrieving app package info.", e7);
            uk4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n = qp8.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, n, null);
            }
        }
        return uk4Var;
    }

    @Override
    public final void q(bf bfVar, int i) {
        ((bf2) this.b).run();
    }

    @Override
    public final Object then(Task task) {
        return (Task) ((dz2) this.b).call();
    }

    @Override
    public final boolean u(View view) {
        byte b = this.a;
        return false;
    }

    public mm2(cl clVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public mm2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void p() {
    }

    private final void c(View view, float f, float f2) {
    }

    private final void r(View view, float f, float f2) {
    }
}
