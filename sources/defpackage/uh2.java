package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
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
import org.telegram.ui.Components.p;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
public final class uh2 implements m7, pfc, af3, zr2, Continuation, j99, OnSuccessListener, k8, tpa, z96, tu2, re3, bl4, k99, fe, ke7, pl8, wo3 {
    public final byte a;
    public final Object b;

    public uh2(uk ukVar, ic6 ic6Var, hv6 hv6Var, IOException iOException, boolean z) {
        this.a = (byte) 20;
        this.b = hv6Var;
    }

    @Override
    public final void a(long j, long j2) {
        long[] jArr = (long[]) this.b;
        ExecutorService executorService = DictationLid.a;
        long[] jArr2 = (long[]) DictationAsr.h.get("tinylid.bin");
        if (jArr2 != null) {
            jArr2[0] = j;
            if (j2 > 0) {
                jArr2[1] = j2;
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - jArr[0] > 100) {
            jArr[0] = elapsedRealtime;
            DictationAsr.o();
        }
    }

    @Override
    public final void accept(Object obj) {
        ((us3) obj).a((yk2) this.b);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        ((n40) this.b).run();
        return true;
    }

    @Override
    public final Object b0(hn2 hn2Var) {
        String str;
        String str2;
        String str3;
        oz6 oz6Var;
        String str4;
        int i;
        int i2;
        int i3;
        Throwable th;
        rj4 rj4Var;
        String str5;
        String str6;
        int i4;
        Task task;
        byte b;
        Task onSuccessTask;
        NetworkInfo activeNetworkInfo;
        aea b2;
        String replaceAll;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i5 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        oj4 oj4Var = (oj4) hn2Var.a(oj4.class);
        xj4 xj4Var = (xj4) hn2Var.a(xj4.class);
        fw7 l = hn2Var.l(f03.class);
        fw7 l2 = hn2Var.l(rk.class);
        fw7 l3 = hn2Var.l(jk4.class);
        ExecutorService executorService = (ExecutorService) hn2Var.g(crashlyticsRegistrar.c);
        oj4Var.a();
        Context context = oj4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        oz6 oz6Var2 = new oz6((ExecutorService) hn2Var.g(crashlyticsRegistrar.a), (ExecutorService) hn2Var.g(crashlyticsRegistrar.b));
        ?? obj = new Object();
        String str7 = ((da0) ar8.a.b(context)).a;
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
                replaceAll = po2.k(str7);
            } else {
                replaceAll = str7.replaceAll("[^a-zA-Z0-9.]", "_");
            }
            sb.append(replaceAll);
            str2 = sb.toString();
        }
        File file = new File(filesDir, str2);
        je4.c(file);
        obj.c = file;
        File file2 = new File(file, "open-sessions");
        je4.c(file2);
        obj.d = file2;
        File file3 = new File(file, "reports");
        je4.c(file3);
        obj.e = file3;
        File file4 = new File(file, "priority-reports");
        je4.c(file4);
        obj.f = file4;
        File file5 = new File(file, "native-reports");
        je4.c(file5);
        obj.g = file5;
        x73 x73Var = new x73(oj4Var);
        sn5 sn5Var = new sn5(context, packageName, xj4Var, x73Var);
        f03 f03Var = new f03(l);
        tk tkVar = new tk(l2);
        zz2 zz2Var = new zz2(x73Var, obj);
        sk4 sk4Var = sk4.a;
        bda bdaVar = bda.a;
        sk4 sk4Var2 = sk4.a;
        qk4 a = sk4.a(bdaVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + bdaVar + " already registered.");
        } else {
            a.b = zz2Var;
            Log.d("FirebaseSessions", "Subscriber " + bdaVar + " registered.");
            a.a.countDown();
        }
        String str8 = str;
        ae1 ae1Var = new ae1(oj4Var, sn5Var, f03Var, x73Var, new sk(tkVar), new sk(tkVar), obj, zz2Var, new et8(l3, (byte) 5), oz6Var2);
        oz6 oz6Var3 = (oz6) ae1Var.n;
        oj4Var.a();
        String str9 = oj4Var.c.b;
        int e = po2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (e == 0) {
            e = po2.e(context, "com.crashlytics.android.build_id", "string");
        }
        if (e != 0) {
            str3 = context.getResources().getString(e);
        } else {
            str3 = null;
        }
        ArrayList arrayList = new ArrayList();
        int e2 = po2.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int e3 = po2.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int e4 = po2.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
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
                    arrayList.add(new d21(stringArray[i7], stringArray2[i7], stringArray3[i7]));
                    i6 = i7 + 1;
                    str9 = str9;
                    oz6Var3 = oz6Var3;
                }
                oz6Var = oz6Var3;
                str4 = str9;
            } else {
                oz6Var = oz6Var3;
                str4 = str9;
                String format = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable(str8, 3)) {
                    Log.d(str8, format, null);
                }
            }
            i3 = 3;
            th = null;
        } else {
            oz6Var = oz6Var3;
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
        String i8 = b10.i("Mapping file ID is: ", str3);
        if (Log.isLoggable(str8, i3)) {
            Log.d(str8, i8, th);
        }
        int size = arrayList.size();
        int i9 = i;
        while (i9 < size) {
            Object obj2 = arrayList.get(i9);
            i9++;
            d21 d21Var = (d21) obj2;
            String str10 = d21Var.a;
            String str11 = d21Var.b;
            String str12 = d21Var.c;
            int i10 = size;
            StringBuilder l4 = yqb.l("Build id for ", str10, " on ", str11, ": ");
            l4.append(str12);
            String sb2 = l4.toString();
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, sb2, null);
            }
            size = i10;
        }
        String str13 = str4;
        try {
            ds a2 = ds.a(context, sn5Var, str13, str3, arrayList, new si2(context));
            String str14 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str8, 2)) {
                Log.v(str8, str14, null);
            }
            dmf dmfVar = new dmf((byte) 20);
            String str15 = a2.f;
            String str16 = a2.g;
            String d = sn5Var.d();
            i7f i7fVar = new i7f((byte) 27);
            dr8 dr8Var = new dr8(i7fVar, (byte) 15);
            rk6 rk6Var = new rk6((je4) obj);
            Locale locale = Locale.US;
            ae3 ae3Var = new ae3(te4.y("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str13, "/settings"), dmfVar);
            String str17 = Build.MANUFACTURER;
            String str18 = sn5.h;
            String p = te4.p(str17.replaceAll(str18, ""), "/", Build.MODEL.replaceAll(str18, ""));
            String replaceAll2 = Build.VERSION.INCREMENTAL.replaceAll(str18, "");
            String replaceAll3 = Build.VERSION.RELEASE.replaceAll(str18, "");
            int e5 = po2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (e5 == 0) {
                e5 = po2.e(context, "com.crashlytics.android.build_id", "string");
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
                str6 = po2.k(sb4);
            } else {
                str6 = null;
            }
            if (d != null) {
                i4 = 4;
            } else {
                i4 = i2;
            }
            d19 d19Var = new d19(context, new uea(str13, p, replaceAll2, replaceAll3, sn5Var, str6, str16, str15, ht2.h(i4)), i7fVar, dr8Var, rk6Var, ae3Var, x73Var);
            AtomicReference atomicReference = (AtomicReference) d19Var.h;
            AtomicReference atomicReference2 = d19Var.a;
            if (((Context) d19Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((uea) d19Var.c).f) && (b2 = d19Var.b(i2)) != null) {
                atomicReference2.set(b2);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b2);
                onSuccessTask = Tasks.forResult(null);
                b = 0;
            } else {
                aea b3 = d19Var.b(3);
                if (b3 != null) {
                    atomicReference2.set(b3);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b3);
                }
                x73 x73Var2 = (x73) d19Var.g;
                Task task2 = x73Var2.h.getTask();
                synchronized (x73Var2.c) {
                    task = x73Var2.d.getTask();
                }
                b = 0;
                onSuccessTask = pt5.c(task2, task).onSuccessTask((n13) oz6Var2.b, new do4(d19Var, oz6Var2, false, (byte) 27));
            }
            onSuccessTask.addOnFailureListener(executorService, new qj4(b));
            je4 je4Var = (je4) ae1Var.h;
            Context context2 = (Context) ae1Var.a;
            boolean c = po2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", po2.c(context2, "com.crashlytics.RequireBuildId", true));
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
                okb.g("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                return null;
            }
            String str21 = new r61().a;
            try {
                ae1Var.e = new nz6("crash_marker", je4Var, (byte) 17);
                ae1Var.d = new nz6("initialization_marker", je4Var, (byte) 17);
                oz6 oz6Var4 = oz6Var;
                je4 je4Var2 = new je4(str21, je4Var, oz6Var4);
                si2 si2Var = new si2(je4Var);
                pk4 pk4Var = new pk4(new hta[]{new dmf((byte) 24)});
                ((fw7) ((et8) ae1Var.m).b).a(new vr8((byte) 12));
                ae1Var.f = new d03((Context) ae1Var.a, (sn5) ae1Var.g, (x73) ae1Var.b, (je4) ae1Var.h, (nz6) ae1Var.e, a2, je4Var2, si2Var, yca.d((Context) ae1Var.a, (sn5) ae1Var.g, (je4) ae1Var.h, a2, si2Var, je4Var2, pk4Var, d19Var, (pk4) ae1Var.c, (zz2) ae1Var.k, (oz6) ae1Var.n), (f03) ae1Var.l, (sk) ae1Var.j, (zz2) ae1Var.k, (oz6) ae1Var.n);
                nz6 nz6Var = (nz6) ae1Var.d;
                boolean exists = new File((File) ((je4) nz6Var.c).c, (String) nz6Var.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((n13) oz6Var4.b).a.submit(new ml(ae1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                d03 d03Var = (d03) ae1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((n13) d03Var.e.b).a(new hw2(d03Var, str21, (byte) 6));
                m13 m13Var = new m13(new tp9(d03Var, (byte) 23), d19Var, defaultUncaughtExceptionHandler, d03Var.j);
                d03Var.n = m13Var;
                Thread.setDefaultUncaughtExceptionHandler(m13Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((d03) ae1Var.f).c(str21);
                }
                if (exists && (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0 || ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) != null && activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str8, 3)) {
                        Log.d(str8, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                    }
                    ae1Var.b(d19Var);
                } else {
                    if (Log.isLoggable(str8, 3)) {
                        Log.d(str8, "Successfully configured exception handler.", null);
                    }
                    ((n13) oz6Var4.b).a(new e03(ae1Var, d19Var, (byte) 0));
                }
            } catch (Exception e6) {
                Log.e(str8, "Crashlytics was not started due to an exception during initialization", e6);
                ae1Var.f = null;
            }
            rj4Var = new rj4(ae1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str8, "Error retrieving app package info.", e7);
            rj4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n = um8.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, n, null);
            }
        }
        return rj4Var;
    }

    @Override
    public final boolean d(int r37, final android.view.View r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uh2.d(int, android.view.View):boolean");
    }

    @Override
    public final bc9 f(int i, u4c u4cVar, int[] iArr) {
        pe3 pe3Var = (pe3) this.b;
        hq5 p = kq5.p();
        for (int i2 = 0; i2 < u4cVar.a; i2++) {
            p.c(new me3(i, u4cVar, i2, pe3Var, iArr[i2]));
        }
        return p.f();
    }

    @Override
    public final void g(kz8 kz8Var) {
        f03 f03Var = (f03) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        f03Var.b.set((f03) kz8Var.get());
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        ebc G;
        Object obj;
        long j;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                p23 p23Var = (p23) obj2;
                HashSet hashSet = p23Var.W1;
                if (!p23Var.X1 && (G = p23Var.Y1.G(i - 1)) != null && (obj = G.H) != null) {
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
                    if (view instanceof w5a) {
                        ((w5a) view).c(hashSet.contains(Long.valueOf(j)), true);
                        return;
                    }
                    return;
                }
                return;
            default:
                ((DataAutoDownloadActivity) obj2).q0(f, i, view);
                return;
        }
    }

    @Override
    public final void i(float f) {
        bic bicVar = ((whc) this.b).b;
        if (bicVar.f == f) {
            return;
        }
        bicVar.f = f;
        bicVar.c(false);
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 17:
                ((vk) obj).s((i74) obj2);
                return;
            case 18:
                ((vk) obj).onSeekStarted((uk) obj2);
                return;
            case 19:
                ((vk) obj).j((xa3) obj2);
                return;
            default:
                ((vk) obj).i((hv6) obj2);
                return;
        }
    }

    @Override
    public final void j(int i) {
        on2 on2Var = ((p) this.b).a;
        boolean z = true;
        if (i != 1 && i != 2) {
            if (i == 3) {
                on2Var.b();
                return;
            }
            return;
        }
        if (i != 2) {
            z = false;
        }
        on2Var.a(z);
    }

    @Override
    public final void l(int i) {
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((s30) this.b).e;
        rr3 rr3Var = (rr3) dataAutoDownloadActivity.c.get(i);
        if (rr3Var == dataAutoDownloadActivity.E) {
            dataAutoDownloadActivity.e = 0;
        } else if (rr3Var == dataAutoDownloadActivity.F) {
            dataAutoDownloadActivity.e = 1;
        } else if (rr3Var == dataAutoDownloadActivity.G) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i2 = dataAutoDownloadActivity.f;
        if (i2 == 0) {
            sr3.q(DataAutoDownloadActivity.i0(dataAutoDownloadActivity)).Q = dataAutoDownloadActivity.e;
        } else if (i2 == 1) {
            sr3.q(DataAutoDownloadActivity.j0(dataAutoDownloadActivity)).R = dataAutoDownloadActivity.e;
        } else {
            sr3.q(DataAutoDownloadActivity.k0(dataAutoDownloadActivity)).S = dataAutoDownloadActivity.e;
        }
        SharedPreferences.Editor edit = ye7.t1(DataAutoDownloadActivity.l0(dataAutoDownloadActivity)).Y3.edit();
        edit.putInt(dataAutoDownloadActivity.L, dataAutoDownloadActivity.e);
        edit.commit();
        sr3.q(DataAutoDownloadActivity.m0(dataAutoDownloadActivity)).g();
        for (int i3 = 0; i3 < 4; i3++) {
            xa9 L = dataAutoDownloadActivity.b.L(DataAutoDownloadActivity.b0(dataAutoDownloadActivity) + i3);
            if (L != null) {
                dataAutoDownloadActivity.a.t(L, DataAutoDownloadActivity.b0(dataAutoDownloadActivity) + i3);
            }
        }
        dataAutoDownloadActivity.J = true;
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        hv2 hv2Var = (hv2) this.b;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = ((ebc) obj).d;
        if (i == 1) {
            TLRPC.User Y1 = hv2Var.getMessagesController().Y1(Long.valueOf(hv2Var.I));
            if (Y1 != null && hv2Var.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hv2Var.r, hv2Var.getParentActivity());
                String M0 = nd6.M0(2131751485, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = nd6.M0(2131754064, null);
                alertDialog$Builder.j(nd6.M0(2131751531, null), new t82(hv2Var, Y1, (byte) 10));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            }
        } else if (i == 2) {
            boolean z = !hv2Var.Y;
            hv2Var.Y = z;
            ((xnb) view).setChecked(z);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 9:
                ((s23) obj2).invoke(obj);
                return;
            case 10:
                ((t33) obj2).invoke(obj);
                return;
            case 11:
                ((t33) obj2).invoke(obj);
                return;
            case 12:
                ((t33) obj2).invoke(obj);
                return;
            default:
                ((j43) obj2).invoke(obj);
                return;
        }
    }

    @Override
    public final void q(KeyEvent keyEvent) {
        m8 m8Var = (m8) ((f9) this.b).b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && m8Var != null && m8Var.isShowing()) {
            m8Var.d(true);
        }
    }

    @Override
    public final void r(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final Object then(Task task) {
        return (Task) ((b03) this.b).call();
    }

    @Override
    public final boolean u(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void v(ie ieVar, int i) {
        ((ag2) this.b).run();
    }

    public uh2(uk ukVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public uh2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void n() {
    }

    private final void c(View view, float f, float f2) {
    }

    private final void e(View view, float f, float f2) {
    }
}
