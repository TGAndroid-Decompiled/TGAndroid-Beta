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
public final class dv2 implements oic, rw3, qf3, js2, Continuation, bc9, OnSuccessListener, k8, rsa, zb6, kv2, if3, qm4, cc9, md, lg7, ko8, pp3, lw7, jva {
    public final byte a;
    public final Object b;

    public dv2(bk bkVar, je6 je6Var, gx6 gx6Var, IOException iOException, boolean z) {
        this.a = (byte) 18;
        this.b = gx6Var;
    }

    @Override
    public final void J(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final Object X(rn2 rn2Var) {
        String str;
        String str2;
        String str3;
        o17 o17Var;
        String str4;
        int i;
        int i2;
        Throwable th;
        fl4 fl4Var;
        String str5;
        String str6;
        int i3;
        Task task;
        byte b;
        Task onSuccessTask;
        NetworkInfo activeNetworkInfo;
        uga b2;
        String replaceAll;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i4 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        cl4 cl4Var = (cl4) rn2Var.b(cl4.class);
        ll4 ll4Var = (ll4) rn2Var.b(ll4.class);
        yy7 o = rn2Var.o(w03.class);
        yy7 o2 = rn2Var.o(yj.class);
        yy7 o3 = rn2Var.o(yl4.class);
        ExecutorService executorService = (ExecutorService) rn2Var.j(crashlyticsRegistrar.c);
        cl4Var.a();
        Context context = cl4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        o17 o17Var2 = new o17((ExecutorService) rn2Var.j(crashlyticsRegistrar.a), (ExecutorService) rn2Var.j(crashlyticsRegistrar.b));
        ?? obj = new Object();
        String str7 = ((aa0) vt8.a.b(context)).a;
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
                replaceAll = yo2.k(str7);
            } else {
                replaceAll = str7.replaceAll("[^a-zA-Z0-9.]", "_");
            }
            sb.append(replaceAll);
            str2 = sb.toString();
        }
        File file = new File(filesDir, str2);
        zf4.c(file);
        obj.c = file;
        File file2 = new File(file, "open-sessions");
        zf4.c(file2);
        obj.d = file2;
        File file3 = new File(file, "reports");
        zf4.c(file3);
        obj.e = file3;
        File file4 = new File(file, "priority-reports");
        zf4.c(file4);
        obj.f = file4;
        File file5 = new File(file, "native-reports");
        zf4.c(file5);
        obj.h = file5;
        o83 o83Var = new o83(cl4Var);
        tp5 tp5Var = new tp5(context, packageName, ll4Var, o83Var);
        w03 w03Var = new w03(o);
        ak akVar = new ak(o2);
        q03 q03Var = new q03(o83Var, obj);
        hm4 hm4Var = hm4.a;
        vfa vfaVar = vfa.a;
        hm4 hm4Var2 = hm4.a;
        fm4 a = hm4.a(vfaVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + vfaVar + " already registered.");
        } else {
            a.b = q03Var;
            Log.d("FirebaseSessions", "Subscriber " + vfaVar + " registered.");
            a.a.countDown();
        }
        String str8 = str;
        zd1 zd1Var = new zd1(cl4Var, tp5Var, w03Var, o83Var, new zj(akVar), new zj(akVar), obj, q03Var, new yc9(o3, (byte) 1), o17Var2);
        o17 o17Var3 = (o17) zd1Var.n;
        cl4Var.a();
        String str9 = cl4Var.c.b;
        int e = yo2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (e == 0) {
            e = yo2.e(context, "com.crashlytics.android.build_id", "string");
        }
        if (e != 0) {
            str3 = context.getResources().getString(e);
        } else {
            str3 = null;
        }
        ArrayList arrayList = new ArrayList();
        int e2 = yo2.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int e3 = yo2.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int e4 = yo2.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (e2 != 0 && e3 != 0 && e4 != 0) {
            i = 0;
            String[] stringArray = context.getResources().getStringArray(e2);
            String[] stringArray2 = context.getResources().getStringArray(e3);
            String[] stringArray3 = context.getResources().getStringArray(e4);
            if (stringArray.length == stringArray3.length && stringArray2.length == stringArray3.length) {
                int i5 = 0;
                while (i5 < stringArray3.length) {
                    int i6 = i5;
                    arrayList.add(new b21(stringArray[i6], stringArray2[i6], stringArray3[i6]));
                    i5 = i6 + 1;
                    str9 = str9;
                    o17Var3 = o17Var3;
                }
                o17Var = o17Var3;
                str4 = str9;
            } else {
                o17Var = o17Var3;
                str4 = str9;
                String format = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable(str8, 3)) {
                    Log.d(str8, format, null);
                }
            }
            i2 = 3;
            th = null;
        } else {
            o17Var = o17Var3;
            str4 = str9;
            i = 0;
            i2 = 3;
            String format2 = String.format("Could not find resources: %d %d %d", Integer.valueOf(e2), Integer.valueOf(e3), Integer.valueOf(e4));
            th = null;
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, format2, null);
            }
        }
        String i7 = z00.i("Mapping file ID is: ", str3);
        if (Log.isLoggable(str8, i2)) {
            Log.d(str8, i7, th);
        }
        int size = arrayList.size();
        int i8 = i;
        while (i8 < size) {
            Object obj2 = arrayList.get(i8);
            i8++;
            b21 b21Var = (b21) obj2;
            String str10 = b21Var.a;
            String str11 = b21Var.b;
            String str12 = b21Var.c;
            int i9 = size;
            StringBuilder l = utb.l("Build id for ", str10, " on ", str11, ": ");
            l.append(str12);
            String sb2 = l.toString();
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, sb2, null);
            }
            size = i9;
        }
        String str13 = str4;
        try {
            pr a2 = pr.a(context, tp5Var, str13, str3, arrayList, new aj2(context));
            String str14 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str8, 2)) {
                Log.v(str8, str14, null);
            }
            new mpf((byte) 20);
            String str15 = a2.f;
            String str16 = a2.g;
            String d = tp5Var.d();
            raf rafVar = new raf((byte) 27);
            yt8 yt8Var = new yt8(rafVar, (byte) 15);
            if9 if9Var = new if9((zf4) obj);
            Locale locale = Locale.US;
            String y = jg4.y("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str13, "/settings");
            ?? obj3 = new Object();
            obj3.a = y;
            String str17 = Build.MANUFACTURER;
            String str18 = tp5.h;
            String p = jg4.p(str17.replaceAll(str18, ""), "/", Build.MODEL.replaceAll(str18, ""));
            String replaceAll2 = Build.VERSION.INCREMENTAL.replaceAll(str18, "");
            String replaceAll3 = Build.VERSION.RELEASE.replaceAll(str18, "");
            int e5 = yo2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (e5 == 0) {
                e5 = yo2.e(context, "com.crashlytics.android.build_id", "string");
            }
            if (e5 != 0) {
                str5 = context.getResources().getString(e5);
            } else {
                str5 = null;
            }
            String[] strArr = {str5, str13, str16, str15};
            ArrayList arrayList2 = new ArrayList();
            int i10 = 0;
            while (i10 < 4) {
                String str19 = strArr[i10];
                String[] strArr2 = strArr;
                if (str19 != null) {
                    arrayList2.add(str19.replace("-", "").toLowerCase(Locale.US));
                }
                i10++;
                strArr = strArr2;
            }
            Collections.sort(arrayList2);
            StringBuilder sb3 = new StringBuilder();
            int size2 = arrayList2.size();
            int i11 = 0;
            while (i11 < size2) {
                Object obj4 = arrayList2.get(i11);
                i11++;
                sb3.append((String) obj4);
                str15 = str15;
            }
            String str20 = str15;
            String sb4 = sb3.toString();
            if (sb4.length() > 0) {
                str6 = yo2.k(sb4);
            } else {
                str6 = null;
            }
            if (d != null) {
                i3 = 4;
            } else {
                i3 = 1;
            }
            gd1 gd1Var = new gd1(context, new oha(str13, p, replaceAll2, replaceAll3, tp5Var, str6, str16, str20, wt2.h(i3)), rafVar, yt8Var, if9Var, obj3, o83Var);
            AtomicReference atomicReference = (AtomicReference) gd1Var.h;
            AtomicReference atomicReference2 = (AtomicReference) gd1Var.g;
            if (((Context) gd1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((oha) gd1Var.c).f) && (b2 = gd1Var.b(1)) != null) {
                atomicReference2.set(b2);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b2);
                onSuccessTask = Tasks.forResult(null);
                b = 0;
            } else {
                uga b3 = gd1Var.b(3);
                if (b3 != null) {
                    atomicReference2.set(b3);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b3);
                }
                o83 o83Var2 = (o83) gd1Var.f;
                Task task2 = o83Var2.h.getTask();
                synchronized (o83Var2.c) {
                    task = o83Var2.d.getTask();
                }
                b = 0;
                onSuccessTask = pv5.c(task2, task).onSuccessTask((e23) o17Var2.b, new tp4(gd1Var, o17Var2, false, (byte) 27));
            }
            onSuccessTask.addOnFailureListener(executorService, new el4(b));
            zf4 zf4Var = (zf4) zd1Var.h;
            Context context2 = (Context) zd1Var.a;
            boolean c = yo2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", yo2.c(context2, "com.crashlytics.RequireBuildId", true));
            String str21 = a2.b;
            if (!c) {
                if (Log.isLoggable(str8, 2)) {
                    Log.v(str8, "Configured not to require a build ID.", null);
                }
            } else if (TextUtils.isEmpty(str21)) {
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
                knb.g("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                return null;
            }
            String str22 = new p61().a;
            try {
                zd1Var.e = new n17("crash_marker", zf4Var, false, (byte) 17);
                zd1Var.d = new n17("initialization_marker", zf4Var, false, (byte) 17);
                o17 o17Var4 = o17Var;
                ns2 ns2Var = new ns2(str22, zf4Var, o17Var4);
                aj2 aj2Var = new aj2(zf4Var);
                em4 em4Var = new em4(new ewa[]{new mpf((byte) 24)});
                ((yy7) ((yc9) zd1Var.m).b).a(new zf8((byte) 16));
                zd1Var.f = new u03((Context) zd1Var.a, (tp5) zd1Var.g, (o83) zd1Var.b, (zf4) zd1Var.h, (n17) zd1Var.e, a2, ns2Var, aj2Var, sfa.d((Context) zd1Var.a, (tp5) zd1Var.g, (zf4) zd1Var.h, a2, aj2Var, ns2Var, em4Var, gd1Var, (em4) zd1Var.c, (q03) zd1Var.k, (o17) zd1Var.n), (w03) zd1Var.l, (zj) zd1Var.j, (q03) zd1Var.k, (o17) zd1Var.n);
                n17 n17Var = (n17) zd1Var.d;
                boolean exists = new File((File) ((zf4) n17Var.c).c, (String) n17Var.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((e23) o17Var4.b).a.submit(new tk(zd1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                u03 u03Var = (u03) zd1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((e23) u03Var.e.b).a(new yw2(u03Var, str22, (byte) 4));
                d23 d23Var = new d23(new if9(u03Var, (byte) 21), gd1Var, defaultUncaughtExceptionHandler, u03Var.j);
                u03Var.n = d23Var;
                Thread.setDefaultUncaughtExceptionHandler(d23Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((u03) zd1Var.f).c(str22);
                }
                if (exists && (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0 || ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) != null && activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str8, 3)) {
                        Log.d(str8, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                    }
                    zd1Var.b(gd1Var);
                } else {
                    if (Log.isLoggable(str8, 3)) {
                        Log.d(str8, "Successfully configured exception handler.", null);
                    }
                    ((e23) o17Var4.b).a(new v03(zd1Var, gd1Var, (byte) 0));
                }
            } catch (Exception e6) {
                Log.e(str8, "Crashlytics was not started due to an exception during initialization", e6);
                zd1Var.f = null;
            }
            fl4Var = new fl4(zd1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str8, "Error retrieving app package info.", e7);
            fl4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n = op8.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, n, null);
            }
        }
        return fl4Var;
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
            DictationAsr.o();
        }
    }

    @Override
    public final void accept(Object obj) {
        ((nt3) obj).a((gl2) this.b);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        ((k40) this.b).run();
        return true;
    }

    @Override
    public final boolean c(int i, final View view) {
        TLRPC.Chat chat;
        String str;
        po2 po2Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        cy5 cy5Var;
        boolean z9;
        byte b;
        Drawable drawable;
        final gk3 gk3Var = (gk3) this.b;
        if (gk3Var.O == 0.0f && gk3Var.o0 == 0.0f) {
            final long j = ((mi3) view).F;
            rl3 rl3Var = gk3Var.P0;
            hw6.d0(rl3.j2(rl3Var)).P0(true);
            cy5 K = cy5.K(rl3Var, view);
            K.E.set(0, ol.M(8.0f), 0, 0);
            K.Z(xtb.c0(ol.M(12.0f), ol.M(12.0f), rl3Var.getThemedColor(xtb.d6)));
            K.d0(0.0f, ol.M(8.0f));
            rl3Var.M0 = K;
            if (mhc.C(j)) {
                vx0.APP_ERROR.a();
            } else {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                if (j == ygc.h(rl3.k2(rl3Var)).e()) {
                    if (!rl3Var.R3) {
                        gk3 gk3Var2 = rl3Var.F0;
                        if (gk3Var2 != null) {
                            gk3Var2.n();
                        }
                    } else {
                        cy5 cy5Var2 = rl3Var.M0;
                        String M0 = pf6.M0(2131754377, null);
                        int i3 = xtb.F8;
                        int i4 = xtb.E8;
                        cy5Var2.a(2131232391, null, M0, null, i3, i4, new ei3(gk3Var, (byte) 1));
                        rl3Var.M0.a(2131232392, null, pf6.M0(2131754108, null), null, i3, i4, new ei3(gk3Var, (byte) 2));
                        rl3Var.M0.a(2131232399, null, pf6.M0(2131745600, null), null, i3, i4, new ei3(gk3Var, (byte) 3));
                        b = 3;
                    }
                } else {
                    final TLRPC.User X1 = rl3Var.getMessagesController().X1(Long.valueOf(j));
                    TLRPC.Chat M02 = rl3Var.getMessagesController().M0(Long.valueOf(-j));
                    String p = fu7.p(j, 0L, false);
                    boolean d0 = NotificationsCustomSettingsActivity.d0(rl3.l2(rl3Var), j);
                    boolean L3 = zg7.s1(rl3.m2(rl3Var)).L3();
                    boolean p2 = ygc.h(rl3.n2(rl3Var)).p();
                    boolean K2 = zg7.s1(rl3.o2(rl3Var)).O1().K(j);
                    boolean G = zg7.s1(rl3.p2(rl3Var)).O1().G(j);
                    if (!L3 && j > 0 && !p2 && (drawable = gk3Var.getContext().getDrawable(2131232177)) != null) {
                        Drawable drawable2 = gk3Var.getContext().getDrawable(2131232389);
                        if (drawable2 != null) {
                            chat = M02;
                            vub.x(gk3Var, drawable2, xtb.F8, rl3Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                        } else {
                            chat = M02;
                        }
                        str = p;
                        drawable.setColorFilter(new PorterDuffColorFilter(lo2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        po2Var = new po2(drawable2, drawable);
                    } else {
                        chat = M02;
                        str = p;
                        po2Var = null;
                    }
                    int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    if (i5 < 0 && rl3Var.v3().i(j)) {
                        rl3Var.M0.a(2131232391, null, pf6.M0(2131754377, null), null, xtb.F8, xtb.E8, new Runnable() {
                            @Override
                            public final void run() {
                                int i6;
                                byte b2 = r4;
                                long j2 = j;
                                gk3 gk3Var3 = gk3Var;
                                switch (b2) {
                                    case 0:
                                        gk3Var3.P0.presentFragment(bw1.ga(j2));
                                        return;
                                    case 1:
                                        rl3 rl3Var2 = gk3Var3.P0;
                                        ol.e3(new gj3(rl3Var2, j, !rl3Var2.F3(), (byte) 0), 200L);
                                        return;
                                    case 2:
                                        rl3 rl3Var3 = gk3Var3.P0;
                                        ol.e3(new gj3(rl3Var3, j, !rl3Var3.F3(), (byte) 0), 200L);
                                        return;
                                    case 3:
                                        rl3 rl3Var4 = gk3Var3.P0;
                                        i6 = ((e) rl3Var4).currentAccount;
                                        hw6.d0(i6).R1(j2);
                                        rl3Var4.getMessagesController().O1().l0(j2, true, false);
                                        return;
                                    case 4:
                                        gk3Var3.P0.F0.j(j2);
                                        return;
                                    case 5:
                                        gk3Var3.P0.presentFragment(bw1.ga(j2));
                                        return;
                                    default:
                                        gk3Var3.P0.presentFragment(ProfileActivity.Q2(j2));
                                        return;
                                }
                            }
                        });
                    }
                    if (X1 != null && !X1.contact && hw6.d0(rl3.q2(rl3Var)).I(j)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    cy5 cy5Var3 = rl3Var.M0;
                    if (i5 > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    cy5Var3.l(2131232121, pf6.M0(2131745316, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b2 = r4;
                            long j2 = j;
                            gk3 gk3Var3 = gk3Var;
                            switch (b2) {
                                case 0:
                                    gk3Var3.P0.presentFragment(bw1.ga(j2));
                                    return;
                                case 1:
                                    rl3 rl3Var2 = gk3Var3.P0;
                                    ol.e3(new gj3(rl3Var2, j, !rl3Var2.F3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    rl3 rl3Var3 = gk3Var3.P0;
                                    ol.e3(new gj3(rl3Var3, j, !rl3Var3.F3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    rl3 rl3Var4 = gk3Var3.P0;
                                    i6 = ((e) rl3Var4).currentAccount;
                                    hw6.d0(i6).R1(j2);
                                    rl3Var4.getMessagesController().O1().l0(j2, true, false);
                                    return;
                                case 4:
                                    gk3Var3.P0.F0.j(j2);
                                    return;
                                case 5:
                                    gk3Var3.P0.presentFragment(bw1.ga(j2));
                                    return;
                                default:
                                    gk3Var3.P0.presentFragment(ProfileActivity.Q2(j2));
                                    return;
                            }
                        }
                    }, z2);
                    if (i5 > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    cy5Var3.l(2131232274, pf6.M0(2131747500, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b2 = r4;
                            long j2 = j;
                            gk3 gk3Var3 = gk3Var;
                            switch (b2) {
                                case 0:
                                    gk3Var3.P0.presentFragment(bw1.ga(j2));
                                    return;
                                case 1:
                                    rl3 rl3Var2 = gk3Var3.P0;
                                    ol.e3(new gj3(rl3Var2, j, !rl3Var2.F3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    rl3 rl3Var3 = gk3Var3.P0;
                                    ol.e3(new gj3(rl3Var3, j, !rl3Var3.F3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    rl3 rl3Var4 = gk3Var3.P0;
                                    i6 = ((e) rl3Var4).currentAccount;
                                    hw6.d0(i6).R1(j2);
                                    rl3Var4.getMessagesController().O1().l0(j2, true, false);
                                    return;
                                case 4:
                                    gk3Var3.P0.F0.j(j2);
                                    return;
                                case 5:
                                    gk3Var3.P0.presentFragment(bw1.ga(j2));
                                    return;
                                default:
                                    gk3Var3.P0.presentFragment(ProfileActivity.Q2(j2));
                                    return;
                            }
                        }
                    }, z3);
                    if (i5 < 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (ne2.V(chat)) {
                        i2 = 2131747525;
                    } else {
                        i2 = 2131747513;
                    }
                    cy5Var3.l(2131232096, pf6.M0(i2, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b2 = r4;
                            long j2 = j;
                            gk3 gk3Var3 = gk3Var;
                            switch (b2) {
                                case 0:
                                    gk3Var3.P0.presentFragment(bw1.ga(j2));
                                    return;
                                case 1:
                                    rl3 rl3Var2 = gk3Var3.P0;
                                    ol.e3(new gj3(rl3Var2, j, !rl3Var2.F3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    rl3 rl3Var3 = gk3Var3.P0;
                                    ol.e3(new gj3(rl3Var3, j, !rl3Var3.F3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    rl3 rl3Var4 = gk3Var3.P0;
                                    i6 = ((e) rl3Var4).currentAccount;
                                    hw6.d0(i6).R1(j2);
                                    rl3Var4.getMessagesController().O1().l0(j2, true, false);
                                    return;
                                case 4:
                                    gk3Var3.P0.F0.j(j2);
                                    return;
                                case 5:
                                    gk3Var3.P0.presentFragment(bw1.ga(j2));
                                    return;
                                default:
                                    gk3Var3.P0.presentFragment(ProfileActivity.Q2(j2));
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
                    cy5Var3.l(2131232264, pf6.M0(2131747577, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            int i7;
                            byte b2 = r6;
                            String str3 = "";
                            TLRPC.User user = X1;
                            String str4 = str2;
                            gk3 gk3Var3 = gk3Var;
                            switch (b2) {
                                case 0:
                                    rl3 rl3Var2 = gk3Var3.P0;
                                    i6 = ((e) rl3Var2).currentAccount;
                                    SharedPreferences.Editor edit = zg7.s1(i6).X3.edit();
                                    edit.putBoolean("stories_" + str4, false).apply();
                                    rl3Var2.getNotificationsController().c0(j, 0L, true);
                                    if (user != null) {
                                        str3 = user.first_name.trim();
                                    }
                                    int indexOf = str3.indexOf(" ");
                                    if (indexOf > 0) {
                                        str3 = str3.substring(0, indexOf);
                                    }
                                    b41.b0(rl3Var2).V(Arrays.asList(user), ol.T2(pf6.a0("NotificationsStoryMutedHint", null, 2131747576, str3)), null, null).j();
                                    return;
                                default:
                                    rl3 rl3Var3 = gk3Var3.P0;
                                    i7 = ((e) rl3Var3).currentAccount;
                                    SharedPreferences.Editor edit2 = zg7.s1(i7).X3.edit();
                                    edit2.putBoolean("stories_" + str4, true).apply();
                                    rl3Var3.getNotificationsController().c0(j, 0L, true);
                                    if (user != null) {
                                        str3 = user.first_name.trim();
                                    }
                                    int indexOf2 = str3.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        str3 = str3.substring(0, indexOf2);
                                    }
                                    b41.b0(rl3Var3).V(Arrays.asList(user), ol.T2(pf6.a0("NotificationsStoryUnmutedHint", null, 2131747573, str3)), null, null).j();
                                    return;
                            }
                        }
                    }, z5);
                    cy5Var3.H();
                    if (!d0 && i5 > 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    cy5Var3.l(2131232420, pf6.M0(2131747574, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            int i7;
                            byte b2 = r6;
                            String str3 = "";
                            TLRPC.User user = X1;
                            String str4 = str2;
                            gk3 gk3Var3 = gk3Var;
                            switch (b2) {
                                case 0:
                                    rl3 rl3Var2 = gk3Var3.P0;
                                    i6 = ((e) rl3Var2).currentAccount;
                                    SharedPreferences.Editor edit = zg7.s1(i6).X3.edit();
                                    edit.putBoolean("stories_" + str4, false).apply();
                                    rl3Var2.getNotificationsController().c0(j, 0L, true);
                                    if (user != null) {
                                        str3 = user.first_name.trim();
                                    }
                                    int indexOf = str3.indexOf(" ");
                                    if (indexOf > 0) {
                                        str3 = str3.substring(0, indexOf);
                                    }
                                    b41.b0(rl3Var2).V(Arrays.asList(user), ol.T2(pf6.a0("NotificationsStoryMutedHint", null, 2131747576, str3)), null, null).j();
                                    return;
                                default:
                                    rl3 rl3Var3 = gk3Var3.P0;
                                    i7 = ((e) rl3Var3).currentAccount;
                                    SharedPreferences.Editor edit2 = zg7.s1(i7).X3.edit();
                                    edit2.putBoolean("stories_" + str4, true).apply();
                                    rl3Var3.getNotificationsController().c0(j, 0L, true);
                                    if (user != null) {
                                        str3 = user.first_name.trim();
                                    }
                                    int indexOf2 = str3.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        str3 = str3.substring(0, indexOf2);
                                    }
                                    b41.b0(rl3Var3).V(Arrays.asList(user), ol.T2(pf6.a0("NotificationsStoryUnmutedHint", null, 2131747573, str3)), null, null).j();
                                    return;
                            }
                        }
                    }, z6);
                    cy5Var3.H();
                    if (!L3 && i5 > 0 && p2 && K2 && !G) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    cy5Var3.l(2131232401, pf6.M0(2131743200, null), new Runnable() {
                        @Override
                        public final void run() {
                            stb stbVar;
                            int i6;
                            stb stbVar2;
                            byte b2 = r3;
                            View view2 = view;
                            gk3 gk3Var3 = gk3Var;
                            switch (b2) {
                                case 0:
                                    rl3 rl3Var2 = gk3Var3.P0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = zg7.s1(ygc.t0).O1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i6 = ((e) rl3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i6).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof mi3) {
                                                rl3Var2.F0.i((mi3) view2, false);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    Context context = gk3Var3.getContext();
                                    stbVar = ((e) rl3Var2).resourceProvider;
                                    z7b z7bVar = new z7b(context, 0.0f, 1, stbVar);
                                    z7bVar.k1 = new fk3(gk3Var3, view2, (byte) 1);
                                    rl3Var2.showDialog(z7bVar);
                                    return;
                                default:
                                    Context context2 = gk3Var3.getContext();
                                    rl3 rl3Var3 = gk3Var3.P0;
                                    stbVar2 = ((e) rl3Var3).resourceProvider;
                                    z7b z7bVar2 = new z7b(context2, 0.0f, 1, stbVar2);
                                    z7bVar2.k1 = new fk3(gk3Var3, view2, (byte) 0);
                                    rl3Var3.showDialog(z7bVar2);
                                    return;
                            }
                        }
                    }, z7);
                    cy5Var3.H();
                    if (!L3 && i5 > 0 && !p2 && K2 && !G) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    String M03 = pf6.M0(2131743200, null);
                    Runnable runnable = new Runnable() {
                        @Override
                        public final void run() {
                            stb stbVar;
                            int i6;
                            stb stbVar2;
                            byte b2 = r3;
                            View view2 = view;
                            gk3 gk3Var3 = gk3Var;
                            switch (b2) {
                                case 0:
                                    rl3 rl3Var2 = gk3Var3.P0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = zg7.s1(ygc.t0).O1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i6 = ((e) rl3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i6).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof mi3) {
                                                rl3Var2.F0.i((mi3) view2, false);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    Context context = gk3Var3.getContext();
                                    stbVar = ((e) rl3Var2).resourceProvider;
                                    z7b z7bVar = new z7b(context, 0.0f, 1, stbVar);
                                    z7bVar.k1 = new fk3(gk3Var3, view2, (byte) 1);
                                    rl3Var2.showDialog(z7bVar);
                                    return;
                                default:
                                    Context context2 = gk3Var3.getContext();
                                    rl3 rl3Var3 = gk3Var3.P0;
                                    stbVar2 = ((e) rl3Var3).resourceProvider;
                                    z7b z7bVar2 = new z7b(context2, 0.0f, 1, stbVar2);
                                    z7bVar2.k1 = new fk3(gk3Var3, view2, (byte) 0);
                                    rl3Var3.showDialog(z7bVar2);
                                    return;
                            }
                        }
                    };
                    if (!z8) {
                        cy5Var = cy5Var3;
                    } else {
                        cy5Var3.a(2131232401, po2Var, M03, null, xtb.F8, xtb.E8, runnable);
                        cy5Var = cy5Var3;
                    }
                    cy5Var.H();
                    if (!z && !rl3Var.F3()) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z10 = true;
                    cy5Var.l(2131232059, pf6.M0(2131754138, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b2 = r4;
                            long j2 = j;
                            gk3 gk3Var3 = gk3Var;
                            switch (b2) {
                                case 0:
                                    gk3Var3.P0.presentFragment(bw1.ga(j2));
                                    return;
                                case 1:
                                    rl3 rl3Var2 = gk3Var3.P0;
                                    ol.e3(new gj3(rl3Var2, j, !rl3Var2.F3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    rl3 rl3Var3 = gk3Var3.P0;
                                    ol.e3(new gj3(rl3Var3, j, !rl3Var3.F3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    rl3 rl3Var4 = gk3Var3.P0;
                                    i6 = ((e) rl3Var4).currentAccount;
                                    hw6.d0(i6).R1(j2);
                                    rl3Var4.getMessagesController().O1().l0(j2, true, false);
                                    return;
                                case 4:
                                    gk3Var3.P0.F0.j(j2);
                                    return;
                                case 5:
                                    gk3Var3.P0.presentFragment(bw1.ga(j2));
                                    return;
                                default:
                                    gk3Var3.P0.presentFragment(ProfileActivity.Q2(j2));
                                    return;
                            }
                        }
                    }, z9);
                    cy5Var.H();
                    cy5Var.l(2131232417, pf6.M0(2131743555, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b2 = r4;
                            long j2 = j;
                            gk3 gk3Var3 = gk3Var;
                            switch (b2) {
                                case 0:
                                    gk3Var3.P0.presentFragment(bw1.ga(j2));
                                    return;
                                case 1:
                                    rl3 rl3Var2 = gk3Var3.P0;
                                    ol.e3(new gj3(rl3Var2, j, !rl3Var2.F3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    rl3 rl3Var3 = gk3Var3.P0;
                                    ol.e3(new gj3(rl3Var3, j, !rl3Var3.F3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    rl3 rl3Var4 = gk3Var3.P0;
                                    i6 = ((e) rl3Var4).currentAccount;
                                    hw6.d0(i6).R1(j2);
                                    rl3Var4.getMessagesController().O1().l0(j2, true, false);
                                    return;
                                case 4:
                                    gk3Var3.P0.F0.j(j2);
                                    return;
                                case 5:
                                    gk3Var3.P0.presentFragment(bw1.ga(j2));
                                    return;
                                default:
                                    gk3Var3.P0.presentFragment(ProfileActivity.Q2(j2));
                                    return;
                            }
                        }
                    }, (z || !rl3Var.F3()) ? false : false);
                    cy5Var.H();
                    b = 3;
                    cy5Var.l(2131232116, pf6.M0(2131744391, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b2 = r4;
                            long j2 = j;
                            gk3 gk3Var3 = gk3Var;
                            switch (b2) {
                                case 0:
                                    gk3Var3.P0.presentFragment(bw1.ga(j2));
                                    return;
                                case 1:
                                    rl3 rl3Var2 = gk3Var3.P0;
                                    ol.e3(new gj3(rl3Var2, j, !rl3Var2.F3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    rl3 rl3Var3 = gk3Var3.P0;
                                    ol.e3(new gj3(rl3Var3, j, !rl3Var3.F3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    rl3 rl3Var4 = gk3Var3.P0;
                                    i6 = ((e) rl3Var4).currentAccount;
                                    hw6.d0(i6).R1(j2);
                                    rl3Var4.getMessagesController().O1().l0(j2, true, false);
                                    return;
                                case 4:
                                    gk3Var3.P0.F0.j(j2);
                                    return;
                                case 5:
                                    gk3Var3.P0.presentFragment(bw1.ga(j2));
                                    return;
                                default:
                                    gk3Var3.P0.presentFragment(ProfileActivity.Q2(j2));
                                    return;
                            }
                        }
                    }, z);
                }
                cy5 cy5Var4 = rl3Var.M0;
                cy5Var4.i = b;
                cy5Var4.d0(ol.M(-8.0f), ol.M(-10.0f));
                cy5Var4.c0();
                return false;
            }
        }
        return false;
    }

    @Override
    public final void d(fva fvaVar, float f, float f2) {
        ((dw3) this.b).i(fvaVar, f, f2);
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
        yv2 yv2Var = (yv2) this.b;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = ((cec) obj).d;
        if (i == 1) {
            TLRPC.User X1 = yv2Var.getMessagesController().X1(Long.valueOf(yv2Var.I));
            if (X1 != null && yv2Var.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yv2Var.r, yv2Var.getParentActivity());
                String M0 = pf6.M0(2131751509, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = pf6.M0(2131754088, null);
                alertDialog$Builder.j(pf6.M0(2131751555, null), new e92(yv2Var, X1, (byte) 10));
                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            }
        } else if (i == 2) {
            boolean z = !yv2Var.Y;
            yv2Var.Y = z;
            ((uqb) view).setChecked(z);
        }
    }

    @Override
    public final boolean f0(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void g(float f) {
        blc blcVar = ((wkc) this.b).b;
        if (blcVar.f == f) {
            return;
        }
        blcVar.f = f;
        blcVar.c(false);
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        cec G;
        Object obj;
        long j;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 6:
                g33 g33Var = (g33) obj2;
                HashSet hashSet = g33Var.S1;
                if (!g33Var.T1 && (G = g33Var.U1.G(i - 1)) != null && (obj = G.H) != null) {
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
                    if (view instanceof p8a) {
                        ((p8a) view).c(hashSet.contains(Long.valueOf(j)), true);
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
    public final void i(f29 f29Var) {
        w03 w03Var = (w03) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        w03Var.b.set((w03) f29Var.get());
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 15:
                ((ck) obj).u((f84) obj2);
                return;
            case 16:
                ((ck) obj).onSeekStarted((bk) obj2);
                return;
            case 17:
                ((ck) obj).j((ob3) obj2);
                return;
            default:
                ((ck) obj).h((gx6) obj2);
                return;
        }
    }

    @Override
    public final void j(KeyEvent keyEvent) {
        m8 m8Var = (m8) ((f9) this.b).b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && m8Var != null && m8Var.isShowing()) {
            m8Var.d(true);
        }
    }

    @Override
    public final void k(int i) {
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((p30) this.b).e;
        ls3 ls3Var = (ls3) dataAutoDownloadActivity.c.get(i);
        if (ls3Var == dataAutoDownloadActivity.E) {
            dataAutoDownloadActivity.e = 0;
        } else if (ls3Var == dataAutoDownloadActivity.F) {
            dataAutoDownloadActivity.e = 1;
        } else if (ls3Var == dataAutoDownloadActivity.G) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i2 = dataAutoDownloadActivity.f;
        if (i2 == 0) {
            ms3.q(DataAutoDownloadActivity.i0(dataAutoDownloadActivity)).Q = dataAutoDownloadActivity.e;
        } else if (i2 == 1) {
            ms3.q(DataAutoDownloadActivity.j0(dataAutoDownloadActivity)).R = dataAutoDownloadActivity.e;
        } else {
            ms3.q(DataAutoDownloadActivity.k0(dataAutoDownloadActivity)).S = dataAutoDownloadActivity.e;
        }
        SharedPreferences.Editor edit = zg7.s1(DataAutoDownloadActivity.l0(dataAutoDownloadActivity)).Y3.edit();
        edit.putInt(dataAutoDownloadActivity.L, dataAutoDownloadActivity.e);
        edit.commit();
        ms3.q(DataAutoDownloadActivity.m0(dataAutoDownloadActivity)).g();
        for (int i3 = 0; i3 < 4; i3++) {
            pd9 L = dataAutoDownloadActivity.b.L(DataAutoDownloadActivity.b0(dataAutoDownloadActivity) + i3);
            if (L != null) {
                dataAutoDownloadActivity.a.t(L, DataAutoDownloadActivity.b0(dataAutoDownloadActivity) + i3);
            }
        }
        dataAutoDownloadActivity.J = true;
    }

    @Override
    public final te9 l(int i, r7c r7cVar, int[] iArr) {
        gf3 gf3Var = (gf3) this.b;
        gs5 p = js5.p();
        for (int i2 = 0; i2 < r7cVar.a; i2++) {
            p.c(new df3(i, r7cVar, i2, gf3Var, iArr[i2]));
        }
        return p.f();
    }

    @Override
    public final void n(pd pdVar, int i) {
        ((kg2) this.b).run();
    }

    @Override
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                ((j33) obj2).invoke(obj);
                return;
            case 8:
                ((k43) obj2).invoke(obj);
                return;
            case 9:
                ((k43) obj2).invoke(obj);
                return;
            case 10:
                ((k43) obj2).invoke(obj);
                return;
            default:
                ((b53) obj2).invoke(obj);
                return;
        }
    }

    @Override
    public final e9d p0(View view, e9d e9dVar) {
        et3 et3Var = (et3) this.b;
        et3Var.e = e9dVar;
        fu5 I0 = ol.I0(e9dVar, false);
        fu5 I02 = ol.I0(e9dVar, true);
        if (!et3Var.f.equals(I0) || !et3Var.h.equals(I02)) {
            ol.m = I0.b;
            ol.n = I0.d;
            et3Var.f = I0;
            et3Var.h = I02;
            et3Var.requestLayout();
        }
        int childCount = et3Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = et3Var.getChildAt(i);
            if ((childAt instanceof ActionBarLayout) || childAt.getTag() == null) {
                knc.b(childAt, e9dVar);
            }
        }
        et3Var.invalidate();
        return e9d.b;
    }

    @Override
    public final Object then(Task task) {
        return (Task) ((s03) this.b).call();
    }

    public dv2(bk bkVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public dv2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void p() {
    }

    private final void m(View view, float f, float f2) {
    }

    private final void o(View view, float f, float f2) {
    }
}
