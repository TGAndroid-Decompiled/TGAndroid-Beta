package defpackage;

import android.content.Context;
import android.content.Intent;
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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ContactsWidgetConfigActivity;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
public final class hu2 implements lgc, av3, ce3, dr2, Continuation, ga9, OnSuccessListener, k8, tqa, ha6, xt2, ud3, yk4, ha9, fd, qe7, pm8, co3, qu7, lta {
    public final byte a;
    public final Object b;

    public hu2(uj ujVar, rc6 rc6Var, pv6 pv6Var, IOException iOException, boolean z) {
        this.a = (byte) 17;
        this.b = pv6Var;
    }

    @Override
    public final a7d O(View view, a7d a7dVar) {
        qr3 qr3Var = (qr3) this.b;
        qr3Var.e = a7dVar;
        os5 I0 = hl.I0(a7dVar, false);
        os5 I02 = hl.I0(a7dVar, true);
        if (!qr3Var.f.equals(I0) || !qr3Var.h.equals(I02)) {
            hl.m = I0.b;
            hl.n = I0.d;
            qr3Var.f = I0;
            qr3Var.h = I02;
            qr3Var.requestLayout();
        }
        int childCount = qr3Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = qr3Var.getChildAt(i);
            if ((childAt instanceof ActionBarLayout) || childAt.getTag() == null) {
                hlc.b(childAt, a7dVar);
            }
        }
        qr3Var.invalidate();
        return a7d.b;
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
        ((zr3) obj).a((ak2) this.b);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        ((n30) this.b).run();
        return true;
    }

    @Override
    public final Object b0(km2 km2Var) {
        String str;
        String str2;
        String str3;
        wz6 wz6Var;
        String str4;
        int i;
        int i2;
        int i3;
        Throwable th;
        pj4 pj4Var;
        String str5;
        String str6;
        int i4;
        Task task;
        byte b;
        Task onSuccessTask;
        NetworkInfo activeNetworkInfo;
        afa b2;
        String replaceAll;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i5 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        mj4 mj4Var = (mj4) km2Var.a(mj4.class);
        vj4 vj4Var = (vj4) km2Var.a(vj4.class);
        dx7 l = km2Var.l(kz2.class);
        dx7 l2 = km2Var.l(rj.class);
        dx7 l3 = km2Var.l(hk4.class);
        ExecutorService executorService = (ExecutorService) km2Var.h(crashlyticsRegistrar.c);
        mj4Var.a();
        Context context = mj4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        wz6 wz6Var2 = new wz6((ExecutorService) km2Var.h(crashlyticsRegistrar.a), (ExecutorService) km2Var.h(crashlyticsRegistrar.b));
        ?? obj = new Object();
        String str7 = ((d90) bs8.a.b(context)).a;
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
                replaceAll = tn2.k(str7);
            } else {
                replaceAll = str7.replaceAll("[^a-zA-Z0-9.]", "_");
            }
            sb.append(replaceAll);
            str2 = sb.toString();
        }
        File file = new File(filesDir, str2);
        ie4.c(file);
        obj.c = file;
        File file2 = new File(file, "open-sessions");
        ie4.c(file2);
        obj.d = file2;
        File file3 = new File(file, "reports");
        ie4.c(file3);
        obj.e = file3;
        File file4 = new File(file, "priority-reports");
        ie4.c(file4);
        obj.f = file4;
        File file5 = new File(file, "native-reports");
        ie4.c(file5);
        obj.h = file5;
        b73 b73Var = new b73(mj4Var);
        bo5 bo5Var = new bo5(context, packageName, vj4Var, b73Var);
        kz2 kz2Var = new kz2(l);
        tj tjVar = new tj(l2);
        ez2 ez2Var = new ez2(b73Var, obj);
        pk4 pk4Var = pk4.a;
        bea beaVar = bea.a;
        pk4 pk4Var2 = pk4.a;
        nk4 a = pk4.a(beaVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + beaVar + " already registered.");
        } else {
            a.b = ez2Var;
            Log.d("FirebaseSessions", "Subscriber " + beaVar + " registered.");
            a.a.countDown();
        }
        String str8 = str;
        bd1 bd1Var = new bd1(mj4Var, bo5Var, kz2Var, b73Var, new sj(tjVar), new sj(tjVar), obj, ez2Var, new du8(l3, (byte) 5), wz6Var2);
        wz6 wz6Var3 = (wz6) bd1Var.n;
        mj4Var.a();
        String str9 = mj4Var.c.b;
        int e = tn2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (e == 0) {
            e = tn2.e(context, "com.crashlytics.android.build_id", "string");
        }
        if (e != 0) {
            str3 = context.getResources().getString(e);
        } else {
            str3 = null;
        }
        ArrayList arrayList = new ArrayList();
        int e2 = tn2.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int e3 = tn2.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int e4 = tn2.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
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
                    arrayList.add(new e11(stringArray[i7], stringArray2[i7], stringArray3[i7]));
                    i6 = i7 + 1;
                    str9 = str9;
                    wz6Var3 = wz6Var3;
                }
                wz6Var = wz6Var3;
                str4 = str9;
            } else {
                wz6Var = wz6Var3;
                str4 = str9;
                String format = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable(str8, 3)) {
                    Log.d(str8, format, null);
                }
            }
            i3 = 3;
            th = null;
        } else {
            wz6Var = wz6Var3;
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
        String i8 = b00.i("Mapping file ID is: ", str3);
        if (Log.isLoggable(str8, i3)) {
            Log.d(str8, i8, th);
        }
        int size = arrayList.size();
        int i9 = i;
        while (i9 < size) {
            Object obj2 = arrayList.get(i9);
            i9++;
            e11 e11Var = (e11) obj2;
            String str10 = e11Var.a;
            String str11 = e11Var.b;
            String str12 = e11Var.c;
            int i10 = size;
            StringBuilder m = irb.m("Build id for ", str10, " on ", str11, ": ");
            m.append(str12);
            String sb2 = m.toString();
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, sb2, null);
            }
            size = i10;
        }
        String str13 = str4;
        try {
            dr a2 = dr.a(context, bo5Var, str13, str3, arrayList, new vz6(context, (byte) 21));
            String str14 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str8, 2)) {
                Log.v(str8, str14, null);
            }
            jnf jnfVar = new jnf((byte) 20);
            String str15 = a2.f;
            String str16 = a2.g;
            String d = bo5Var.d();
            o8f o8fVar = new o8f((byte) 27);
            es8 es8Var = new es8(o8fVar, (byte) 15);
            al6 al6Var = new al6((ie4) obj);
            Locale locale = Locale.US;
            ed3 ed3Var = new ed3(uv6.o("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str13, "/settings"), jnfVar);
            String str17 = Build.MANUFACTURER;
            String str18 = bo5.h;
            String q = se4.q(str17.replaceAll(str18, ""), "/", Build.MODEL.replaceAll(str18, ""));
            String replaceAll2 = Build.VERSION.INCREMENTAL.replaceAll(str18, "");
            String replaceAll3 = Build.VERSION.RELEASE.replaceAll(str18, "");
            int e5 = tn2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (e5 == 0) {
                e5 = tn2.e(context, "com.crashlytics.android.build_id", "string");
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
                str6 = tn2.k(sb4);
            } else {
                str6 = null;
            }
            if (d != null) {
                i4 = 4;
            } else {
                i4 = i2;
            }
            jc1 jc1Var = new jc1(context, new ufa(str13, q, replaceAll2, replaceAll3, bo5Var, str6, str16, str15, ls2.h(i4)), o8fVar, es8Var, al6Var, ed3Var, b73Var);
            AtomicReference atomicReference = (AtomicReference) jc1Var.h;
            AtomicReference atomicReference2 = (AtomicReference) jc1Var.g;
            if (((Context) jc1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((ufa) jc1Var.c).f) && (b2 = jc1Var.b(i2)) != null) {
                atomicReference2.set(b2);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b2);
                onSuccessTask = Tasks.forResult(null);
                b = 0;
            } else {
                afa b3 = jc1Var.b(3);
                if (b3 != null) {
                    atomicReference2.set(b3);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b3);
                }
                b73 b73Var2 = (b73) jc1Var.f;
                Task task2 = b73Var2.h.getTask();
                synchronized (b73Var2.c) {
                    task = b73Var2.d.getTask();
                }
                b = 0;
                onSuccessTask = xt5.c(task2, task).onSuccessTask((s03) wz6Var2.b, new wn4(jc1Var, wz6Var2, false, (byte) 28));
            }
            onSuccessTask.addOnFailureListener(executorService, new oj4(b));
            ie4 ie4Var = (ie4) bd1Var.h;
            Context context2 = (Context) bd1Var.a;
            boolean c = tn2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", tn2.c(context2, "com.crashlytics.RequireBuildId", true));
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
                llb.g("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                return null;
            }
            String str21 = new s51().a;
            try {
                bd1Var.e = new uh2("crash_marker", ie4Var, (byte) 18);
                bd1Var.d = new uh2("initialization_marker", ie4Var, (byte) 18);
                wz6 wz6Var4 = wz6Var;
                hr2 hr2Var = new hr2(str21, ie4Var, wz6Var4);
                uh2 uh2Var = new uh2(ie4Var);
                ao4 ao4Var = new ao4(new gua[]{new jnf((byte) 24)});
                ((dx7) ((du8) bd1Var.m).b).a(new vd8((byte) 17));
                bd1Var.f = new iz2((Context) bd1Var.a, (bo5) bd1Var.g, (b73) bd1Var.b, (ie4) bd1Var.h, (uh2) bd1Var.e, a2, hr2Var, uh2Var, yda.d((Context) bd1Var.a, (bo5) bd1Var.g, (ie4) bd1Var.h, a2, uh2Var, hr2Var, ao4Var, jc1Var, (ao4) bd1Var.c, (ez2) bd1Var.k, (wz6) bd1Var.n), (kz2) bd1Var.l, (sj) bd1Var.j, (ez2) bd1Var.k, (wz6) bd1Var.n);
                uh2 uh2Var2 = (uh2) bd1Var.d;
                boolean exists = new File((File) ((ie4) uh2Var2.c).c, (String) uh2Var2.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((s03) wz6Var4.b).a.submit(new mk(bd1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                iz2 iz2Var = (iz2) bd1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((s03) iz2Var.e.b).a(new mv2(iz2Var, str21, (byte) 5));
                r03 r03Var = new r03(new rq9(iz2Var, (byte) 23), jc1Var, defaultUncaughtExceptionHandler, iz2Var.j);
                iz2Var.n = r03Var;
                Thread.setDefaultUncaughtExceptionHandler(r03Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((iz2) bd1Var.f).c(str21);
                }
                if (exists && (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0 || ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) != null && activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str8, 3)) {
                        Log.d(str8, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                    }
                    bd1Var.b(jc1Var);
                } else {
                    if (Log.isLoggable(str8, 3)) {
                        Log.d(str8, "Successfully configured exception handler.", null);
                    }
                    ((s03) wz6Var4.b).a(new jz2(bd1Var, jc1Var, (byte) 0));
                }
            } catch (Exception e6) {
                Log.e(str8, "Crashlytics was not started due to an exception during initialization", e6);
                bd1Var.f = null;
            }
            pj4Var = new pj4(bd1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str8, "Error retrieving app package info.", e7);
            pj4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n = tn8.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, n, null);
            }
        }
        return pj4Var;
    }

    @Override
    public final boolean d(int r37, final android.view.View r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hu2.d(int, android.view.View):boolean");
    }

    @Override
    public final void e(hta htaVar, float f, float f2) {
        ((pu3) this.b).i(htaVar, f, f2);
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        mu2 mu2Var = (mu2) this.b;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = ((acc) obj).d;
        if (i == 1) {
            TLRPC.User X1 = mu2Var.getMessagesController().X1(Long.valueOf(mu2Var.I));
            if (X1 != null && mu2Var.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, mu2Var.r, mu2Var.getParentActivity());
                String M0 = xd6.M0(2131751509, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                idVar.U = xd6.M0(2131754088, null);
                alertDialog$Builder.j(xd6.M0(2131751555, null), new x72(mu2Var, X1, (byte) 10));
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            }
        } else if (i == 2) {
            boolean z = !mu2Var.Y;
            mu2Var.Y = z;
            ((tob) view).setChecked(z);
        }
    }

    @Override
    public final void g() {
        ContactsWidgetConfigActivity contactsWidgetConfigActivity = (ContactsWidgetConfigActivity) this.b;
        int i = ContactsWidgetConfigActivity.G;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", contactsWidgetConfigActivity.F);
        contactsWidgetConfigActivity.setResult(-1, intent);
        contactsWidgetConfigActivity.finish();
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        acc G;
        Object obj;
        long j;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 5:
                t13 t13Var = (t13) obj2;
                HashSet hashSet = t13Var.W1;
                if (!t13Var.X1 && (G = t13Var.Y1.G(i - 1)) != null && (obj = G.H) != null) {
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
                    if (view instanceof w6a) {
                        ((w6a) view).c(hashSet.contains(Long.valueOf(j)), true);
                        return;
                    }
                    return;
                }
                return;
            default:
                ((DataAutoDownloadActivity) obj2).p0(f, i, view);
                return;
        }
    }

    @Override
    public final void i(k09 k09Var) {
        kz2 kz2Var = (kz2) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        kz2Var.b.set((kz2) k09Var.get());
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 14:
                ((vj) obj).u((p64) obj2);
                return;
            case 15:
                ((vj) obj).onSeekStarted((uj) obj2);
                return;
            case 16:
                ((vj) obj).j((ba3) obj2);
                return;
            default:
                ((vj) obj).i((pv6) obj2);
                return;
        }
    }

    @Override
    public final void j(float f) {
        yic yicVar = ((tic) this.b).b;
        if (yicVar.f == f) {
            return;
        }
        yicVar.f = f;
        yicVar.c(false);
    }

    @Override
    public final yc9 k(int i, r5c r5cVar, int[] iArr) {
        sd3 sd3Var = (sd3) this.b;
        pq5 p = sq5.p();
        for (int i2 = 0; i2 < r5cVar.a; i2++) {
            p.c(new pd3(i, r5cVar, i2, sd3Var, iArr[i2]));
        }
        return p.f();
    }

    @Override
    public final void l(int i) {
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((s20) this.b).e;
        xq3 xq3Var = (xq3) dataAutoDownloadActivity.c.get(i);
        if (xq3Var == dataAutoDownloadActivity.E) {
            dataAutoDownloadActivity.e = 0;
        } else if (xq3Var == dataAutoDownloadActivity.F) {
            dataAutoDownloadActivity.e = 1;
        } else if (xq3Var == dataAutoDownloadActivity.G) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i2 = dataAutoDownloadActivity.f;
        if (i2 == 0) {
            yq3.q(DataAutoDownloadActivity.h0(dataAutoDownloadActivity)).Q = dataAutoDownloadActivity.e;
        } else if (i2 == 1) {
            yq3.q(DataAutoDownloadActivity.i0(dataAutoDownloadActivity)).R = dataAutoDownloadActivity.e;
        } else {
            yq3.q(DataAutoDownloadActivity.j0(dataAutoDownloadActivity)).S = dataAutoDownloadActivity.e;
        }
        SharedPreferences.Editor edit = ef7.s1(DataAutoDownloadActivity.k0(dataAutoDownloadActivity)).Y3.edit();
        edit.putInt(dataAutoDownloadActivity.L, dataAutoDownloadActivity.e);
        edit.commit();
        yq3.q(DataAutoDownloadActivity.l0(dataAutoDownloadActivity)).g();
        for (int i3 = 0; i3 < 4; i3++) {
            ub9 L = dataAutoDownloadActivity.b.L(DataAutoDownloadActivity.a0(dataAutoDownloadActivity) + i3);
            if (L != null) {
                dataAutoDownloadActivity.a.t(L, DataAutoDownloadActivity.a0(dataAutoDownloadActivity) + i3);
            }
        }
        dataAutoDownloadActivity.J = true;
    }

    @Override
    public final void m(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 6:
                ((w13) obj2).invoke(obj);
                return;
            case 7:
                ((x23) obj2).invoke(obj);
                return;
            case 8:
                ((x23) obj2).invoke(obj);
                return;
            case 9:
                ((x23) obj2).invoke(obj);
                return;
            default:
                ((n33) obj2).invoke(obj);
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
    public final boolean r(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final Object then(Task task) {
        return (Task) ((gz2) this.b).call();
    }

    @Override
    public final void u(id idVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 22:
                ((ef2) obj).run();
                return;
            default:
                ((tu3) obj).a.d.p();
                return;
        }
    }

    public hu2(uj ujVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public hu2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void o() {
    }

    private final void c(View view, float f, float f2) {
    }

    private final void n(View view, float f, float f2) {
    }
}
