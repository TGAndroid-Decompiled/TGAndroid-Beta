package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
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
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ContactsWidgetConfigActivity;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.ProfileActivity;
public final class ku2 implements thc, xv3, xe3, wr2, Continuation, jb9, OnSuccessListener, k8, yra, fb6, ru2, pe3, vl4, kb9, ed, rf7, vn8, vo3, vv7, qua {
    public final byte a;
    public final Object b;

    public ku2(tj tjVar, od6 od6Var, mw6 mw6Var, IOException iOException, boolean z) {
        this.a = (byte) 18;
        this.b = mw6Var;
    }

    @Override
    public final void H(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final Object X(dn2 dn2Var) {
        String str;
        String str2;
        String str3;
        u07 u07Var;
        String str4;
        int i;
        int i2;
        int i3;
        Throwable th;
        lk4 lk4Var;
        String str5;
        String str6;
        int i4;
        Task task;
        byte b;
        Task onSuccessTask;
        NetworkInfo activeNetworkInfo;
        fga b2;
        String replaceAll;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i5 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        ik4 ik4Var = (ik4) dn2Var.a(ik4.class);
        rk4 rk4Var = (rk4) dn2Var.a(rk4.class);
        iy7 k = dn2Var.k(d03.class);
        iy7 k2 = dn2Var.k(qj.class);
        iy7 k3 = dn2Var.k(dl4.class);
        ExecutorService executorService = (ExecutorService) dn2Var.f(crashlyticsRegistrar.c);
        ik4Var.a();
        Context context = ik4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        u07 u07Var2 = new u07((ExecutorService) dn2Var.f(crashlyticsRegistrar.a), (ExecutorService) dn2Var.f(crashlyticsRegistrar.b));
        ?? obj = new Object();
        String str7 = ((n90) gt8.a.b(context)).a;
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
                replaceAll = lo2.k(str7);
            } else {
                replaceAll = str7.replaceAll("[^a-zA-Z0-9.]", "_");
            }
            sb.append(replaceAll);
            str2 = sb.toString();
        }
        File file = new File(filesDir, str2);
        df4.c(file);
        obj.c = file;
        File file2 = new File(file, "open-sessions");
        df4.c(file2);
        obj.d = file2;
        File file3 = new File(file, "reports");
        df4.c(file3);
        obj.e = file3;
        File file4 = new File(file, "priority-reports");
        df4.c(file4);
        obj.f = file4;
        File file5 = new File(file, "native-reports");
        df4.c(file5);
        obj.h = file5;
        v73 v73Var = new v73(ik4Var);
        yo5 yo5Var = new yo5(context, packageName, rk4Var, v73Var);
        d03 d03Var = new d03(k);
        sj sjVar = new sj(k2);
        xz2 xz2Var = new xz2(v73Var, obj);
        ml4 ml4Var = ml4.a;
        gfa gfaVar = gfa.a;
        ml4 ml4Var2 = ml4.a;
        kl4 a = ml4.a(gfaVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + gfaVar + " already registered.");
        } else {
            a.b = xz2Var;
            Log.d("FirebaseSessions", "Subscriber " + gfaVar + " registered.");
            a.a.countDown();
        }
        String str8 = str;
        nd1 nd1Var = new nd1(ik4Var, yo5Var, d03Var, v73Var, new rj(sjVar), new rj(sjVar), obj, xz2Var, new xm8(k3, (byte) 7), u07Var2);
        u07 u07Var3 = (u07) nd1Var.n;
        ik4Var.a();
        String str9 = ik4Var.c.b;
        int e = lo2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (e == 0) {
            e = lo2.e(context, "com.crashlytics.android.build_id", "string");
        }
        if (e != 0) {
            str3 = context.getResources().getString(e);
        } else {
            str3 = null;
        }
        ArrayList arrayList = new ArrayList();
        int e2 = lo2.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int e3 = lo2.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int e4 = lo2.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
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
                    arrayList.add(new p11(stringArray[i7], stringArray2[i7], stringArray3[i7]));
                    i6 = i7 + 1;
                    str9 = str9;
                    u07Var3 = u07Var3;
                }
                u07Var = u07Var3;
                str4 = str9;
            } else {
                u07Var = u07Var3;
                str4 = str9;
                String format = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable(str8, 3)) {
                    Log.d(str8, format, null);
                }
            }
            i3 = 3;
            th = null;
        } else {
            u07Var = u07Var3;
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
        String i8 = m00.i("Mapping file ID is: ", str3);
        if (Log.isLoggable(str8, i3)) {
            Log.d(str8, i8, th);
        }
        int size = arrayList.size();
        int i9 = i;
        while (i9 < size) {
            Object obj2 = arrayList.get(i9);
            i9++;
            p11 p11Var = (p11) obj2;
            String str10 = p11Var.a;
            String str11 = p11Var.b;
            String str12 = p11Var.c;
            int i10 = size;
            StringBuilder m = psb.m("Build id for ", str10, " on ", str11, ": ");
            m.append(str12);
            String sb2 = m.toString();
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, sb2, null);
            }
            size = i10;
        }
        String str13 = str4;
        try {
            cr a2 = cr.a(context, yo5Var, str13, str3, arrayList, new ni2(context));
            String str14 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str8, 2)) {
                Log.v(str8, str14, null);
            }
            mof mofVar = new mof((byte) 20);
            String str15 = a2.f;
            String str16 = a2.g;
            String d = yo5Var.d();
            r9f r9fVar = new r9f((byte) 27);
            jc9 jc9Var = new jc9(r9fVar, (byte) 10);
            xl6 xl6Var = new xl6((df4) obj);
            Locale locale = Locale.US;
            yd3 yd3Var = new yd3(rw6.o("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str13, "/settings"), mofVar);
            String str17 = Build.MANUFACTURER;
            String str18 = yo5.h;
            String q = nf4.q(str17.replaceAll(str18, ""), "/", Build.MODEL.replaceAll(str18, ""));
            String replaceAll2 = Build.VERSION.INCREMENTAL.replaceAll(str18, "");
            String replaceAll3 = Build.VERSION.RELEASE.replaceAll(str18, "");
            int e5 = lo2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (e5 == 0) {
                e5 = lo2.e(context, "com.crashlytics.android.build_id", "string");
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
                str6 = lo2.k(sb4);
            } else {
                str6 = null;
            }
            if (d != null) {
                i4 = 4;
            } else {
                i4 = i2;
            }
            uc1 uc1Var = new uc1(context, new zga(str13, q, replaceAll2, replaceAll3, yo5Var, str6, str16, str15, et2.h(i4)), r9fVar, jc9Var, xl6Var, yd3Var, v73Var);
            AtomicReference atomicReference = (AtomicReference) uc1Var.h;
            AtomicReference atomicReference2 = (AtomicReference) uc1Var.g;
            if (((Context) uc1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((zga) uc1Var.c).f) && (b2 = uc1Var.b(i2)) != null) {
                atomicReference2.set(b2);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b2);
                onSuccessTask = Tasks.forResult(null);
                b = 0;
            } else {
                fga b3 = uc1Var.b(3);
                if (b3 != null) {
                    atomicReference2.set(b3);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b3);
                }
                v73 v73Var2 = (v73) uc1Var.f;
                Task task2 = v73Var2.h.getTask();
                synchronized (v73Var2.c) {
                    task = v73Var2.d.getTask();
                }
                b = 0;
                onSuccessTask = uu5.c(task2, task).onSuccessTask((l13) u07Var2.b, new zo4(uc1Var, u07Var2, false, (byte) 27));
            }
            onSuccessTask.addOnFailureListener(executorService, new kk4(b));
            df4 df4Var = (df4) nd1Var.h;
            Context context2 = (Context) nd1Var.a;
            boolean c = lo2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", lo2.c(context2, "com.crashlytics.RequireBuildId", true));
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
                rmb.g("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                return null;
            }
            String str21 = new d61().a;
            try {
                nd1Var.e = new t07("crash_marker", df4Var, false, (byte) 17);
                nd1Var.d = new t07("initialization_marker", df4Var, false, (byte) 17);
                u07 u07Var4 = u07Var;
                as2 as2Var = new as2(str21, df4Var, u07Var4);
                ni2 ni2Var = new ni2(df4Var);
                jl4 jl4Var = new jl4(new lva[]{new mof((byte) 24)});
                ((iy7) ((xm8) nd1Var.m).b).a(new af8((byte) 17));
                nd1Var.f = new b03((Context) nd1Var.a, (yo5) nd1Var.g, (v73) nd1Var.b, (df4) nd1Var.h, (t07) nd1Var.e, a2, as2Var, ni2Var, dfa.d((Context) nd1Var.a, (yo5) nd1Var.g, (df4) nd1Var.h, a2, ni2Var, as2Var, jl4Var, uc1Var, (jl4) nd1Var.c, (xz2) nd1Var.k, (u07) nd1Var.n), (d03) nd1Var.l, (rj) nd1Var.j, (xz2) nd1Var.k, (u07) nd1Var.n);
                t07 t07Var = (t07) nd1Var.d;
                boolean exists = new File((File) ((df4) t07Var.c).c, (String) t07Var.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((l13) u07Var4.b).a.submit(new lk(nd1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                b03 b03Var = (b03) nd1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((l13) b03Var.e.b).a(new fw2(b03Var, str21, (byte) 4));
                k13 k13Var = new k13(new xl6(b03Var, (byte) 21), uc1Var, defaultUncaughtExceptionHandler, b03Var.j);
                b03Var.n = k13Var;
                Thread.setDefaultUncaughtExceptionHandler(k13Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((b03) nd1Var.f).c(str21);
                }
                if (exists && (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0 || ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) != null && activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str8, 3)) {
                        Log.d(str8, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                    }
                    nd1Var.b(uc1Var);
                } else {
                    if (Log.isLoggable(str8, 3)) {
                        Log.d(str8, "Successfully configured exception handler.", null);
                    }
                    ((l13) u07Var4.b).a(new c03(nd1Var, uc1Var, (byte) 0));
                }
            } catch (Exception e6) {
                Log.e(str8, "Crashlytics was not started due to an exception during initialization", e6);
                nd1Var.f = null;
            }
            lk4Var = new lk4(nd1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str8, "Error retrieving app package info.", e7);
            lk4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n = zo8.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, n, null);
            }
        }
        return lk4Var;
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
        ((ts3) obj).a((tk2) this.b);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        ((x30) this.b).run();
        return true;
    }

    @Override
    public final boolean c(int i, final View view) {
        TLRPC.Chat chat;
        String str;
        co2 co2Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        hx5 hx5Var;
        boolean z9;
        byte b;
        Drawable drawable;
        final nj3 nj3Var = (nj3) this.b;
        if (nj3Var.O == 0.0f && nj3Var.o0 == 0.0f) {
            final long j = ((th3) view).F;
            yk3 yk3Var = nj3Var.P0;
            nv6.d0(yk3.j2(yk3Var)).P0(true);
            hx5 K = hx5.K(yk3Var, view);
            K.E.set(0, gl.M(8.0f), 0, 0);
            K.Z(etb.c0(gl.M(12.0f), gl.M(12.0f), yk3Var.getThemedColor(etb.d6)));
            K.d0(0.0f, gl.M(8.0f));
            yk3Var.M0 = K;
            if (rgc.C(j)) {
                jx0.APP_ERROR.a();
            } else {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                if (j == dgc.h(yk3.k2(yk3Var)).e()) {
                    if (!yk3Var.R3) {
                        nj3 nj3Var2 = yk3Var.F0;
                        if (nj3Var2 != null) {
                            nj3Var2.n();
                        }
                    } else {
                        hx5 hx5Var2 = yk3Var.M0;
                        String M0 = ue6.M0(2131754377, null);
                        int i3 = etb.F8;
                        int i4 = etb.E8;
                        hx5Var2.a(2131232391, null, M0, null, i3, i4, new lh3(nj3Var, (byte) 1));
                        yk3Var.M0.a(2131232392, null, ue6.M0(2131754108, null), null, i3, i4, new lh3(nj3Var, (byte) 2));
                        yk3Var.M0.a(2131232399, null, ue6.M0(2131745603, null), null, i3, i4, new lh3(nj3Var, (byte) 3));
                        b = 3;
                    }
                } else {
                    final TLRPC.User X1 = yk3Var.getMessagesController().X1(Long.valueOf(j));
                    TLRPC.Chat M02 = yk3Var.getMessagesController().M0(Long.valueOf(-j));
                    String p = pt7.p(j, 0L, false);
                    boolean d0 = NotificationsCustomSettingsActivity.d0(yk3.l2(yk3Var), j);
                    boolean M3 = fg7.s1(yk3.m2(yk3Var)).M3();
                    boolean p2 = dgc.h(yk3.n2(yk3Var)).p();
                    boolean K2 = fg7.s1(yk3.o2(yk3Var)).O1().K(j);
                    boolean G = fg7.s1(yk3.p2(yk3Var)).O1().G(j);
                    if (!M3 && j > 0 && !p2 && (drawable = nj3Var.getContext().getDrawable(2131232177)) != null) {
                        Drawable drawable2 = nj3Var.getContext().getDrawable(2131232389);
                        if (drawable2 != null) {
                            chat = M02;
                            cub.x(nj3Var, drawable2, etb.F8, yk3Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                        } else {
                            chat = M02;
                        }
                        str = p;
                        drawable.setColorFilter(new PorterDuffColorFilter(yn2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        co2Var = new co2(drawable2, drawable);
                    } else {
                        chat = M02;
                        str = p;
                        co2Var = null;
                    }
                    int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    if (i5 < 0 && yk3Var.v3().i(j)) {
                        yk3Var.M0.a(2131232391, null, ue6.M0(2131754377, null), null, etb.F8, etb.E8, new Runnable() {
                            @Override
                            public final void run() {
                                int i6;
                                byte b2 = r4;
                                long j2 = j;
                                nj3 nj3Var3 = nj3Var;
                                switch (b2) {
                                    case 0:
                                        nj3Var3.P0.presentFragment(ov1.ga(j2));
                                        return;
                                    case 1:
                                        yk3 yk3Var2 = nj3Var3.P0;
                                        gl.e3(new ni3(yk3Var2, j, !yk3Var2.F3(), (byte) 0), 200L);
                                        return;
                                    case 2:
                                        yk3 yk3Var3 = nj3Var3.P0;
                                        gl.e3(new ni3(yk3Var3, j, !yk3Var3.F3(), (byte) 0), 200L);
                                        return;
                                    case 3:
                                        yk3 yk3Var4 = nj3Var3.P0;
                                        i6 = ((e) yk3Var4).currentAccount;
                                        nv6.d0(i6).R1(j2);
                                        yk3Var4.getMessagesController().O1().l0(j2, true, false);
                                        return;
                                    case 4:
                                        nj3Var3.P0.F0.j(j2);
                                        return;
                                    case 5:
                                        nj3Var3.P0.presentFragment(ov1.ga(j2));
                                        return;
                                    default:
                                        nj3Var3.P0.presentFragment(ProfileActivity.Q2(j2));
                                        return;
                                }
                            }
                        });
                    }
                    if (X1 != null && !X1.contact && nv6.d0(yk3.q2(yk3Var)).I(j)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    hx5 hx5Var3 = yk3Var.M0;
                    if (i5 > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    hx5Var3.l(2131232121, ue6.M0(2131745319, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b2 = r4;
                            long j2 = j;
                            nj3 nj3Var3 = nj3Var;
                            switch (b2) {
                                case 0:
                                    nj3Var3.P0.presentFragment(ov1.ga(j2));
                                    return;
                                case 1:
                                    yk3 yk3Var2 = nj3Var3.P0;
                                    gl.e3(new ni3(yk3Var2, j, !yk3Var2.F3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    yk3 yk3Var3 = nj3Var3.P0;
                                    gl.e3(new ni3(yk3Var3, j, !yk3Var3.F3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    yk3 yk3Var4 = nj3Var3.P0;
                                    i6 = ((e) yk3Var4).currentAccount;
                                    nv6.d0(i6).R1(j2);
                                    yk3Var4.getMessagesController().O1().l0(j2, true, false);
                                    return;
                                case 4:
                                    nj3Var3.P0.F0.j(j2);
                                    return;
                                case 5:
                                    nj3Var3.P0.presentFragment(ov1.ga(j2));
                                    return;
                                default:
                                    nj3Var3.P0.presentFragment(ProfileActivity.Q2(j2));
                                    return;
                            }
                        }
                    }, z2);
                    if (i5 > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    hx5Var3.l(2131232274, ue6.M0(2131747503, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b2 = r4;
                            long j2 = j;
                            nj3 nj3Var3 = nj3Var;
                            switch (b2) {
                                case 0:
                                    nj3Var3.P0.presentFragment(ov1.ga(j2));
                                    return;
                                case 1:
                                    yk3 yk3Var2 = nj3Var3.P0;
                                    gl.e3(new ni3(yk3Var2, j, !yk3Var2.F3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    yk3 yk3Var3 = nj3Var3.P0;
                                    gl.e3(new ni3(yk3Var3, j, !yk3Var3.F3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    yk3 yk3Var4 = nj3Var3.P0;
                                    i6 = ((e) yk3Var4).currentAccount;
                                    nv6.d0(i6).R1(j2);
                                    yk3Var4.getMessagesController().O1().l0(j2, true, false);
                                    return;
                                case 4:
                                    nj3Var3.P0.F0.j(j2);
                                    return;
                                case 5:
                                    nj3Var3.P0.presentFragment(ov1.ga(j2));
                                    return;
                                default:
                                    nj3Var3.P0.presentFragment(ProfileActivity.Q2(j2));
                                    return;
                            }
                        }
                    }, z3);
                    if (i5 < 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (ae2.V(chat)) {
                        i2 = 2131747528;
                    } else {
                        i2 = 2131747516;
                    }
                    hx5Var3.l(2131232096, ue6.M0(i2, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b2 = r4;
                            long j2 = j;
                            nj3 nj3Var3 = nj3Var;
                            switch (b2) {
                                case 0:
                                    nj3Var3.P0.presentFragment(ov1.ga(j2));
                                    return;
                                case 1:
                                    yk3 yk3Var2 = nj3Var3.P0;
                                    gl.e3(new ni3(yk3Var2, j, !yk3Var2.F3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    yk3 yk3Var3 = nj3Var3.P0;
                                    gl.e3(new ni3(yk3Var3, j, !yk3Var3.F3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    yk3 yk3Var4 = nj3Var3.P0;
                                    i6 = ((e) yk3Var4).currentAccount;
                                    nv6.d0(i6).R1(j2);
                                    yk3Var4.getMessagesController().O1().l0(j2, true, false);
                                    return;
                                case 4:
                                    nj3Var3.P0.F0.j(j2);
                                    return;
                                case 5:
                                    nj3Var3.P0.presentFragment(ov1.ga(j2));
                                    return;
                                default:
                                    nj3Var3.P0.presentFragment(ProfileActivity.Q2(j2));
                                    return;
                            }
                        }
                    }, z4);
                    if (d0 && i5 > 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    final String str2 = str;
                    hx5Var3.l(2131232264, ue6.M0(2131747580, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            int i7;
                            byte b2 = r6;
                            String str3 = "";
                            TLRPC.User user = X1;
                            String str4 = str2;
                            nj3 nj3Var3 = nj3Var;
                            switch (b2) {
                                case 0:
                                    yk3 yk3Var2 = nj3Var3.P0;
                                    i6 = ((e) yk3Var2).currentAccount;
                                    SharedPreferences.Editor edit = fg7.s1(i6).X3.edit();
                                    edit.putBoolean("stories_" + str4, false).apply();
                                    yk3Var2.getNotificationsController().c0(j, 0L, true);
                                    if (user != null) {
                                        str3 = user.first_name.trim();
                                    }
                                    int indexOf = str3.indexOf(" ");
                                    if (indexOf > 0) {
                                        str3 = str3.substring(0, indexOf);
                                    }
                                    p31.b0(yk3Var2).V(Arrays.asList(user), gl.T2(ue6.a0("NotificationsStoryMutedHint", null, 2131747579, str3)), null, null).j();
                                    return;
                                default:
                                    yk3 yk3Var3 = nj3Var3.P0;
                                    i7 = ((e) yk3Var3).currentAccount;
                                    SharedPreferences.Editor edit2 = fg7.s1(i7).X3.edit();
                                    edit2.putBoolean("stories_" + str4, true).apply();
                                    yk3Var3.getNotificationsController().c0(j, 0L, true);
                                    if (user != null) {
                                        str3 = user.first_name.trim();
                                    }
                                    int indexOf2 = str3.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        str3 = str3.substring(0, indexOf2);
                                    }
                                    p31.b0(yk3Var3).V(Arrays.asList(user), gl.T2(ue6.a0("NotificationsStoryUnmutedHint", null, 2131747576, str3)), null, null).j();
                                    return;
                            }
                        }
                    }, z5);
                    hx5Var3.H();
                    if (!d0 && i5 > 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    hx5Var3.l(2131232420, ue6.M0(2131747577, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            int i7;
                            byte b2 = r6;
                            String str3 = "";
                            TLRPC.User user = X1;
                            String str4 = str2;
                            nj3 nj3Var3 = nj3Var;
                            switch (b2) {
                                case 0:
                                    yk3 yk3Var2 = nj3Var3.P0;
                                    i6 = ((e) yk3Var2).currentAccount;
                                    SharedPreferences.Editor edit = fg7.s1(i6).X3.edit();
                                    edit.putBoolean("stories_" + str4, false).apply();
                                    yk3Var2.getNotificationsController().c0(j, 0L, true);
                                    if (user != null) {
                                        str3 = user.first_name.trim();
                                    }
                                    int indexOf = str3.indexOf(" ");
                                    if (indexOf > 0) {
                                        str3 = str3.substring(0, indexOf);
                                    }
                                    p31.b0(yk3Var2).V(Arrays.asList(user), gl.T2(ue6.a0("NotificationsStoryMutedHint", null, 2131747579, str3)), null, null).j();
                                    return;
                                default:
                                    yk3 yk3Var3 = nj3Var3.P0;
                                    i7 = ((e) yk3Var3).currentAccount;
                                    SharedPreferences.Editor edit2 = fg7.s1(i7).X3.edit();
                                    edit2.putBoolean("stories_" + str4, true).apply();
                                    yk3Var3.getNotificationsController().c0(j, 0L, true);
                                    if (user != null) {
                                        str3 = user.first_name.trim();
                                    }
                                    int indexOf2 = str3.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        str3 = str3.substring(0, indexOf2);
                                    }
                                    p31.b0(yk3Var3).V(Arrays.asList(user), gl.T2(ue6.a0("NotificationsStoryUnmutedHint", null, 2131747576, str3)), null, null).j();
                                    return;
                            }
                        }
                    }, z6);
                    hx5Var3.H();
                    if (!M3 && i5 > 0 && p2 && K2 && !G) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    hx5Var3.l(2131232401, ue6.M0(2131743204, null), new Runnable() {
                        @Override
                        public final void run() {
                            atb atbVar;
                            int i6;
                            atb atbVar2;
                            byte b2 = r3;
                            View view2 = view;
                            nj3 nj3Var3 = nj3Var;
                            switch (b2) {
                                case 0:
                                    yk3 yk3Var2 = nj3Var3.P0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = fg7.s1(dgc.t0).O1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i6 = ((e) yk3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i6).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof th3) {
                                                yk3Var2.F0.i((th3) view2, false);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    Context context = nj3Var3.getContext();
                                    atbVar = ((e) yk3Var2).resourceProvider;
                                    g7b g7bVar = new g7b(context, 0.0f, 1, atbVar);
                                    g7bVar.k1 = new mj3(nj3Var3, view2, (byte) 1);
                                    yk3Var2.showDialog(g7bVar);
                                    return;
                                default:
                                    Context context2 = nj3Var3.getContext();
                                    yk3 yk3Var3 = nj3Var3.P0;
                                    atbVar2 = ((e) yk3Var3).resourceProvider;
                                    g7b g7bVar2 = new g7b(context2, 0.0f, 1, atbVar2);
                                    g7bVar2.k1 = new mj3(nj3Var3, view2, (byte) 0);
                                    yk3Var3.showDialog(g7bVar2);
                                    return;
                            }
                        }
                    }, z7);
                    hx5Var3.H();
                    if (!M3 && i5 > 0 && !p2 && K2 && !G) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    String M03 = ue6.M0(2131743204, null);
                    Runnable runnable = new Runnable() {
                        @Override
                        public final void run() {
                            atb atbVar;
                            int i6;
                            atb atbVar2;
                            byte b2 = r3;
                            View view2 = view;
                            nj3 nj3Var3 = nj3Var;
                            switch (b2) {
                                case 0:
                                    yk3 yk3Var2 = nj3Var3.P0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = fg7.s1(dgc.t0).O1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i6 = ((e) yk3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i6).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof th3) {
                                                yk3Var2.F0.i((th3) view2, false);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    Context context = nj3Var3.getContext();
                                    atbVar = ((e) yk3Var2).resourceProvider;
                                    g7b g7bVar = new g7b(context, 0.0f, 1, atbVar);
                                    g7bVar.k1 = new mj3(nj3Var3, view2, (byte) 1);
                                    yk3Var2.showDialog(g7bVar);
                                    return;
                                default:
                                    Context context2 = nj3Var3.getContext();
                                    yk3 yk3Var3 = nj3Var3.P0;
                                    atbVar2 = ((e) yk3Var3).resourceProvider;
                                    g7b g7bVar2 = new g7b(context2, 0.0f, 1, atbVar2);
                                    g7bVar2.k1 = new mj3(nj3Var3, view2, (byte) 0);
                                    yk3Var3.showDialog(g7bVar2);
                                    return;
                            }
                        }
                    };
                    if (!z8) {
                        hx5Var = hx5Var3;
                    } else {
                        hx5Var3.a(2131232401, co2Var, M03, null, etb.F8, etb.E8, runnable);
                        hx5Var = hx5Var3;
                    }
                    hx5Var.H();
                    if (!z && !yk3Var.F3()) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z10 = true;
                    hx5Var.l(2131232059, ue6.M0(2131754138, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b2 = r4;
                            long j2 = j;
                            nj3 nj3Var3 = nj3Var;
                            switch (b2) {
                                case 0:
                                    nj3Var3.P0.presentFragment(ov1.ga(j2));
                                    return;
                                case 1:
                                    yk3 yk3Var2 = nj3Var3.P0;
                                    gl.e3(new ni3(yk3Var2, j, !yk3Var2.F3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    yk3 yk3Var3 = nj3Var3.P0;
                                    gl.e3(new ni3(yk3Var3, j, !yk3Var3.F3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    yk3 yk3Var4 = nj3Var3.P0;
                                    i6 = ((e) yk3Var4).currentAccount;
                                    nv6.d0(i6).R1(j2);
                                    yk3Var4.getMessagesController().O1().l0(j2, true, false);
                                    return;
                                case 4:
                                    nj3Var3.P0.F0.j(j2);
                                    return;
                                case 5:
                                    nj3Var3.P0.presentFragment(ov1.ga(j2));
                                    return;
                                default:
                                    nj3Var3.P0.presentFragment(ProfileActivity.Q2(j2));
                                    return;
                            }
                        }
                    }, z9);
                    hx5Var.H();
                    hx5Var.l(2131232417, ue6.M0(2131743559, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b2 = r4;
                            long j2 = j;
                            nj3 nj3Var3 = nj3Var;
                            switch (b2) {
                                case 0:
                                    nj3Var3.P0.presentFragment(ov1.ga(j2));
                                    return;
                                case 1:
                                    yk3 yk3Var2 = nj3Var3.P0;
                                    gl.e3(new ni3(yk3Var2, j, !yk3Var2.F3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    yk3 yk3Var3 = nj3Var3.P0;
                                    gl.e3(new ni3(yk3Var3, j, !yk3Var3.F3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    yk3 yk3Var4 = nj3Var3.P0;
                                    i6 = ((e) yk3Var4).currentAccount;
                                    nv6.d0(i6).R1(j2);
                                    yk3Var4.getMessagesController().O1().l0(j2, true, false);
                                    return;
                                case 4:
                                    nj3Var3.P0.F0.j(j2);
                                    return;
                                case 5:
                                    nj3Var3.P0.presentFragment(ov1.ga(j2));
                                    return;
                                default:
                                    nj3Var3.P0.presentFragment(ProfileActivity.Q2(j2));
                                    return;
                            }
                        }
                    }, (z || !yk3Var.F3()) ? false : false);
                    hx5Var.H();
                    b = 3;
                    hx5Var.l(2131232116, ue6.M0(2131744395, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b2 = r4;
                            long j2 = j;
                            nj3 nj3Var3 = nj3Var;
                            switch (b2) {
                                case 0:
                                    nj3Var3.P0.presentFragment(ov1.ga(j2));
                                    return;
                                case 1:
                                    yk3 yk3Var2 = nj3Var3.P0;
                                    gl.e3(new ni3(yk3Var2, j, !yk3Var2.F3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    yk3 yk3Var3 = nj3Var3.P0;
                                    gl.e3(new ni3(yk3Var3, j, !yk3Var3.F3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    yk3 yk3Var4 = nj3Var3.P0;
                                    i6 = ((e) yk3Var4).currentAccount;
                                    nv6.d0(i6).R1(j2);
                                    yk3Var4.getMessagesController().O1().l0(j2, true, false);
                                    return;
                                case 4:
                                    nj3Var3.P0.F0.j(j2);
                                    return;
                                case 5:
                                    nj3Var3.P0.presentFragment(ov1.ga(j2));
                                    return;
                                default:
                                    nj3Var3.P0.presentFragment(ProfileActivity.Q2(j2));
                                    return;
                            }
                        }
                    }, z);
                }
                hx5 hx5Var4 = yk3Var.M0;
                hx5Var4.i = b;
                hx5Var4.d0(gl.M(-8.0f), gl.M(-10.0f));
                hx5Var4.c0();
                return false;
            }
        }
        return false;
    }

    @Override
    public final void d(mua muaVar, float f, float f2) {
        ((jv3) this.b).i(muaVar, f, f2);
    }

    @Override
    public final void e() {
        ContactsWidgetConfigActivity contactsWidgetConfigActivity = (ContactsWidgetConfigActivity) this.b;
        int i = ContactsWidgetConfigActivity.G;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", contactsWidgetConfigActivity.F);
        contactsWidgetConfigActivity.setResult(-1, intent);
        contactsWidgetConfigActivity.finish();
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        fv2 fv2Var = (fv2) this.b;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = ((hdc) obj).d;
        if (i == 1) {
            TLRPC.User X1 = fv2Var.getMessagesController().X1(Long.valueOf(fv2Var.I));
            if (X1 != null && fv2Var.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, fv2Var.r, fv2Var.getParentActivity());
                String M0 = ue6.M0(2131751509, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ue6.M0(2131754088, null);
                alertDialog$Builder.j(ue6.M0(2131751555, null), new r82(fv2Var, X1, (byte) 10));
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            }
        } else if (i == 2) {
            boolean z = !fv2Var.Y;
            fv2Var.Y = z;
            ((bqb) view).setChecked(z);
        }
    }

    @Override
    public final boolean f0(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void g(float f) {
        gkc gkcVar = ((bkc) this.b).b;
        if (gkcVar.f == f) {
            return;
        }
        gkcVar.f = f;
        gkcVar.c(false);
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        hdc G;
        Object obj;
        long j;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 6:
                n23 n23Var = (n23) obj2;
                HashSet hashSet = n23Var.S1;
                if (!n23Var.T1 && (G = n23Var.U1.G(i - 1)) != null && (obj = G.H) != null) {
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
                    if (view instanceof a8a) {
                        ((a8a) view).c(hashSet.contains(Long.valueOf(j)), true);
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
    public final void i(o19 o19Var) {
        d03 d03Var = (d03) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        d03Var.b.set((d03) o19Var.get());
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 15:
                ((uj) obj).u((k74) obj2);
                return;
            case 16:
                ((uj) obj).onSeekStarted((tj) obj2);
                return;
            case 17:
                ((uj) obj).j((va3) obj2);
                return;
            default:
                ((uj) obj).h((mw6) obj2);
                return;
        }
    }

    @Override
    public final de9 k(int i, y6c y6cVar, int[] iArr) {
        ne3 ne3Var = (ne3) this.b;
        lr5 p = or5.p();
        for (int i2 = 0; i2 < y6cVar.a; i2++) {
            p.c(new ke3(i, y6cVar, i2, ne3Var, iArr[i2]));
        }
        return p.f();
    }

    @Override
    public final void l(int i) {
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((c30) this.b).e;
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
        SharedPreferences.Editor edit = fg7.s1(DataAutoDownloadActivity.l0(dataAutoDownloadActivity)).Y3.edit();
        edit.putInt(dataAutoDownloadActivity.L, dataAutoDownloadActivity.e);
        edit.commit();
        sr3.q(DataAutoDownloadActivity.m0(dataAutoDownloadActivity)).g();
        for (int i3 = 0; i3 < 4; i3++) {
            zc9 L = dataAutoDownloadActivity.b.L(DataAutoDownloadActivity.b0(dataAutoDownloadActivity) + i3);
            if (L != null) {
                dataAutoDownloadActivity.a.t(L, DataAutoDownloadActivity.b0(dataAutoDownloadActivity) + i3);
            }
        }
        dataAutoDownloadActivity.J = true;
    }

    @Override
    public final void m(KeyEvent keyEvent) {
        m8 m8Var = (m8) ((f9) this.b).b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && m8Var != null && m8Var.isShowing()) {
            m8Var.d(true);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                ((q23) obj2).invoke(obj);
                return;
            case 8:
                ((r33) obj2).invoke(obj);
                return;
            case 9:
                ((r33) obj2).invoke(obj);
                return;
            case 10:
                ((r33) obj2).invoke(obj);
                return;
            default:
                ((i43) obj2).invoke(obj);
                return;
        }
    }

    @Override
    public final f8d q0(View view, f8d f8dVar) {
        ks3 ks3Var = (ks3) this.b;
        ks3Var.e = f8dVar;
        kt5 I0 = gl.I0(f8dVar, false);
        kt5 I02 = gl.I0(f8dVar, true);
        if (!ks3Var.f.equals(I0) || !ks3Var.h.equals(I02)) {
            gl.m = I0.b;
            gl.n = I0.d;
            ks3Var.f = I0;
            ks3Var.h = I02;
            ks3Var.requestLayout();
        }
        int childCount = ks3Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ks3Var.getChildAt(i);
            if ((childAt instanceof ActionBarLayout) || childAt.getTag() == null) {
                pmc.b(childAt, f8dVar);
            }
        }
        ks3Var.invalidate();
        return f8d.b;
    }

    @Override
    public final void r(hd hdVar, int i) {
        ((xf2) this.b).run();
    }

    @Override
    public final Object then(Task task) {
        return (Task) ((zz2) this.b).call();
    }

    public ku2(tj tjVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public ku2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void n() {
    }

    private final void j(View view, float f, float f2) {
    }

    private final void o(View view, float f, float f2) {
    }
}
