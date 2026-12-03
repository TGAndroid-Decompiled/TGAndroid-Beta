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
public final class dv2 implements nic, rw3, qf3, js2, Continuation, ac9, OnSuccessListener, k8, qsa, yb6, kv2, if3, pm4, bc9, md, kg7, jo8, pp3, kw7, iva {
    public final byte a;
    public final Object b;

    public dv2(bk bkVar, ie6 ie6Var, fx6 fx6Var, IOException iOException, boolean z) {
        this.a = (byte) 18;
        this.b = fx6Var;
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
        n17 n17Var;
        String str4;
        int i;
        int i2;
        Throwable th;
        el4 el4Var;
        String str5;
        String str6;
        int i3;
        Task task;
        byte b;
        Task onSuccessTask;
        NetworkInfo activeNetworkInfo;
        tga b2;
        String replaceAll;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i4 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        bl4 bl4Var = (bl4) rn2Var.b(bl4.class);
        kl4 kl4Var = (kl4) rn2Var.b(kl4.class);
        xy7 o = rn2Var.o(w03.class);
        xy7 o2 = rn2Var.o(yj.class);
        xy7 o3 = rn2Var.o(xl4.class);
        ExecutorService executorService = (ExecutorService) rn2Var.j(crashlyticsRegistrar.c);
        bl4Var.a();
        Context context = bl4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        n17 n17Var2 = new n17((ExecutorService) rn2Var.j(crashlyticsRegistrar.a), (ExecutorService) rn2Var.j(crashlyticsRegistrar.b));
        ?? obj = new Object();
        String str7 = ((aa0) ut8.a.b(context)).a;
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
        yf4.c(file);
        obj.c = file;
        File file2 = new File(file, "open-sessions");
        yf4.c(file2);
        obj.d = file2;
        File file3 = new File(file, "reports");
        yf4.c(file3);
        obj.e = file3;
        File file4 = new File(file, "priority-reports");
        yf4.c(file4);
        obj.f = file4;
        File file5 = new File(file, "native-reports");
        yf4.c(file5);
        obj.h = file5;
        o83 o83Var = new o83(bl4Var);
        sp5 sp5Var = new sp5(context, packageName, kl4Var, o83Var);
        w03 w03Var = new w03(o);
        ak akVar = new ak(o2);
        q03 q03Var = new q03(o83Var, obj);
        gm4 gm4Var = gm4.a;
        ufa ufaVar = ufa.a;
        gm4 gm4Var2 = gm4.a;
        em4 a = gm4.a(ufaVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + ufaVar + " already registered.");
        } else {
            a.b = q03Var;
            Log.d("FirebaseSessions", "Subscriber " + ufaVar + " registered.");
            a.a.countDown();
        }
        String str8 = str;
        zd1 zd1Var = new zd1(bl4Var, sp5Var, w03Var, o83Var, new zj(akVar), new zj(akVar), obj, q03Var, new xc9(o3, (byte) 1), n17Var2);
        n17 n17Var3 = (n17) zd1Var.n;
        bl4Var.a();
        String str9 = bl4Var.c.b;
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
                    n17Var3 = n17Var3;
                }
                n17Var = n17Var3;
                str4 = str9;
            } else {
                n17Var = n17Var3;
                str4 = str9;
                String format = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable(str8, 3)) {
                    Log.d(str8, format, null);
                }
            }
            i2 = 3;
            th = null;
        } else {
            n17Var = n17Var3;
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
            StringBuilder l = ttb.l("Build id for ", str10, " on ", str11, ": ");
            l.append(str12);
            String sb2 = l.toString();
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, sb2, null);
            }
            size = i9;
        }
        String str13 = str4;
        try {
            pr a2 = pr.a(context, sp5Var, str13, str3, arrayList, new aj2(context));
            String str14 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str8, 2)) {
                Log.v(str8, str14, null);
            }
            new lpf((byte) 20);
            String str15 = a2.f;
            String str16 = a2.g;
            String d = sp5Var.d();
            qaf qafVar = new qaf((byte) 27);
            xt8 xt8Var = new xt8(qafVar, (byte) 15);
            hf9 hf9Var = new hf9((yf4) obj);
            Locale locale = Locale.US;
            String y = ig4.y("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str13, "/settings");
            ?? obj3 = new Object();
            obj3.a = y;
            String str17 = Build.MANUFACTURER;
            String str18 = sp5.h;
            String p = ig4.p(str17.replaceAll(str18, ""), "/", Build.MODEL.replaceAll(str18, ""));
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
            gd1 gd1Var = new gd1(context, new nha(str13, p, replaceAll2, replaceAll3, sp5Var, str6, str16, str20, wt2.h(i3)), qafVar, xt8Var, hf9Var, obj3, o83Var);
            AtomicReference atomicReference = (AtomicReference) gd1Var.h;
            AtomicReference atomicReference2 = (AtomicReference) gd1Var.g;
            if (((Context) gd1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((nha) gd1Var.c).f) && (b2 = gd1Var.b(1)) != null) {
                atomicReference2.set(b2);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b2);
                onSuccessTask = Tasks.forResult(null);
                b = 0;
            } else {
                tga b3 = gd1Var.b(3);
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
                onSuccessTask = ov5.c(task2, task).onSuccessTask((e23) n17Var2.b, new sp4(gd1Var, n17Var2, false, (byte) 27));
            }
            onSuccessTask.addOnFailureListener(executorService, new dl4(b));
            yf4 yf4Var = (yf4) zd1Var.h;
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
                jnb.g("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                return null;
            }
            String str22 = new p61().a;
            try {
                zd1Var.e = new m17("crash_marker", yf4Var, false, (byte) 17);
                zd1Var.d = new m17("initialization_marker", yf4Var, false, (byte) 17);
                n17 n17Var4 = n17Var;
                ns2 ns2Var = new ns2(str22, yf4Var, n17Var4);
                aj2 aj2Var = new aj2(yf4Var);
                dm4 dm4Var = new dm4(new dwa[]{new lpf((byte) 24)});
                ((xy7) ((xc9) zd1Var.m).b).a(new yf8((byte) 16));
                zd1Var.f = new u03((Context) zd1Var.a, (sp5) zd1Var.g, (o83) zd1Var.b, (yf4) zd1Var.h, (m17) zd1Var.e, a2, ns2Var, aj2Var, rfa.d((Context) zd1Var.a, (sp5) zd1Var.g, (yf4) zd1Var.h, a2, aj2Var, ns2Var, dm4Var, gd1Var, (dm4) zd1Var.c, (q03) zd1Var.k, (n17) zd1Var.n), (w03) zd1Var.l, (zj) zd1Var.j, (q03) zd1Var.k, (n17) zd1Var.n);
                m17 m17Var = (m17) zd1Var.d;
                boolean exists = new File((File) ((yf4) m17Var.c).c, (String) m17Var.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((e23) n17Var4.b).a.submit(new tk(zd1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                u03 u03Var = (u03) zd1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((e23) u03Var.e.b).a(new yw2(u03Var, str22, (byte) 4));
                d23 d23Var = new d23(new hf9(u03Var, (byte) 21), gd1Var, defaultUncaughtExceptionHandler, u03Var.j);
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
                    ((e23) n17Var4.b).a(new v03(zd1Var, gd1Var, (byte) 0));
                }
            } catch (Exception e6) {
                Log.e(str8, "Crashlytics was not started due to an exception during initialization", e6);
                zd1Var.f = null;
            }
            el4Var = new el4(zd1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str8, "Error retrieving app package info.", e7);
            el4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n = np8.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, n, null);
            }
        }
        return el4Var;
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
        by5 by5Var;
        boolean z9;
        byte b;
        Drawable drawable;
        final gk3 gk3Var = (gk3) this.b;
        if (gk3Var.O == 0.0f && gk3Var.o0 == 0.0f) {
            final long j = ((mi3) view).F;
            rl3 rl3Var = gk3Var.P0;
            gw6.d0(rl3.j2(rl3Var)).P0(true);
            by5 K = by5.K(rl3Var, view);
            K.E.set(0, ol.M(8.0f), 0, 0);
            K.Z(wtb.c0(ol.M(12.0f), ol.M(12.0f), rl3Var.getThemedColor(wtb.d6)));
            K.d0(0.0f, ol.M(8.0f));
            rl3Var.M0 = K;
            if (lhc.C(j)) {
                vx0.APP_ERROR.a();
            } else {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                if (j == xgc.h(rl3.k2(rl3Var)).e()) {
                    if (!rl3Var.R3) {
                        gk3 gk3Var2 = rl3Var.F0;
                        if (gk3Var2 != null) {
                            gk3Var2.n();
                        }
                    } else {
                        by5 by5Var2 = rl3Var.M0;
                        String M0 = of6.M0(2131754377, null);
                        int i3 = wtb.F8;
                        int i4 = wtb.E8;
                        by5Var2.a(2131232391, null, M0, null, i3, i4, new ei3(gk3Var, (byte) 1));
                        rl3Var.M0.a(2131232392, null, of6.M0(2131754108, null), null, i3, i4, new ei3(gk3Var, (byte) 2));
                        rl3Var.M0.a(2131232399, null, of6.M0(2131745600, null), null, i3, i4, new ei3(gk3Var, (byte) 3));
                        b = 3;
                    }
                } else {
                    final TLRPC.User X1 = rl3Var.getMessagesController().X1(Long.valueOf(j));
                    TLRPC.Chat M02 = rl3Var.getMessagesController().M0(Long.valueOf(-j));
                    String p = eu7.p(j, 0L, false);
                    boolean d0 = NotificationsCustomSettingsActivity.d0(rl3.l2(rl3Var), j);
                    boolean L3 = yg7.s1(rl3.m2(rl3Var)).L3();
                    boolean p2 = xgc.h(rl3.n2(rl3Var)).p();
                    boolean K2 = yg7.s1(rl3.o2(rl3Var)).O1().K(j);
                    boolean G = yg7.s1(rl3.p2(rl3Var)).O1().G(j);
                    if (!L3 && j > 0 && !p2 && (drawable = gk3Var.getContext().getDrawable(2131232177)) != null) {
                        Drawable drawable2 = gk3Var.getContext().getDrawable(2131232389);
                        if (drawable2 != null) {
                            chat = M02;
                            uub.x(gk3Var, drawable2, wtb.F8, rl3Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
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
                        rl3Var.M0.a(2131232391, null, of6.M0(2131754377, null), null, wtb.F8, wtb.E8, new Runnable() {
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
                                        gw6.d0(i6).R1(j2);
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
                    if (X1 != null && !X1.contact && gw6.d0(rl3.q2(rl3Var)).I(j)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    by5 by5Var3 = rl3Var.M0;
                    if (i5 > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    by5Var3.l(2131232121, of6.M0(2131745316, null), new Runnable() {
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
                                    gw6.d0(i6).R1(j2);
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
                    by5Var3.l(2131232274, of6.M0(2131747500, null), new Runnable() {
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
                                    gw6.d0(i6).R1(j2);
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
                    by5Var3.l(2131232096, of6.M0(i2, null), new Runnable() {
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
                                    gw6.d0(i6).R1(j2);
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
                    by5Var3.l(2131232264, of6.M0(2131747577, null), new Runnable() {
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
                                    SharedPreferences.Editor edit = yg7.s1(i6).X3.edit();
                                    edit.putBoolean("stories_" + str4, false).apply();
                                    rl3Var2.getNotificationsController().c0(j, 0L, true);
                                    if (user != null) {
                                        str3 = user.first_name.trim();
                                    }
                                    int indexOf = str3.indexOf(" ");
                                    if (indexOf > 0) {
                                        str3 = str3.substring(0, indexOf);
                                    }
                                    b41.b0(rl3Var2).V(Arrays.asList(user), ol.T2(of6.a0("NotificationsStoryMutedHint", null, 2131747576, str3)), null, null).j();
                                    return;
                                default:
                                    rl3 rl3Var3 = gk3Var3.P0;
                                    i7 = ((e) rl3Var3).currentAccount;
                                    SharedPreferences.Editor edit2 = yg7.s1(i7).X3.edit();
                                    edit2.putBoolean("stories_" + str4, true).apply();
                                    rl3Var3.getNotificationsController().c0(j, 0L, true);
                                    if (user != null) {
                                        str3 = user.first_name.trim();
                                    }
                                    int indexOf2 = str3.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        str3 = str3.substring(0, indexOf2);
                                    }
                                    b41.b0(rl3Var3).V(Arrays.asList(user), ol.T2(of6.a0("NotificationsStoryUnmutedHint", null, 2131747573, str3)), null, null).j();
                                    return;
                            }
                        }
                    }, z5);
                    by5Var3.H();
                    if (!d0 && i5 > 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    by5Var3.l(2131232420, of6.M0(2131747574, null), new Runnable() {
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
                                    SharedPreferences.Editor edit = yg7.s1(i6).X3.edit();
                                    edit.putBoolean("stories_" + str4, false).apply();
                                    rl3Var2.getNotificationsController().c0(j, 0L, true);
                                    if (user != null) {
                                        str3 = user.first_name.trim();
                                    }
                                    int indexOf = str3.indexOf(" ");
                                    if (indexOf > 0) {
                                        str3 = str3.substring(0, indexOf);
                                    }
                                    b41.b0(rl3Var2).V(Arrays.asList(user), ol.T2(of6.a0("NotificationsStoryMutedHint", null, 2131747576, str3)), null, null).j();
                                    return;
                                default:
                                    rl3 rl3Var3 = gk3Var3.P0;
                                    i7 = ((e) rl3Var3).currentAccount;
                                    SharedPreferences.Editor edit2 = yg7.s1(i7).X3.edit();
                                    edit2.putBoolean("stories_" + str4, true).apply();
                                    rl3Var3.getNotificationsController().c0(j, 0L, true);
                                    if (user != null) {
                                        str3 = user.first_name.trim();
                                    }
                                    int indexOf2 = str3.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        str3 = str3.substring(0, indexOf2);
                                    }
                                    b41.b0(rl3Var3).V(Arrays.asList(user), ol.T2(of6.a0("NotificationsStoryUnmutedHint", null, 2131747573, str3)), null, null).j();
                                    return;
                            }
                        }
                    }, z6);
                    by5Var3.H();
                    if (!L3 && i5 > 0 && p2 && K2 && !G) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    by5Var3.l(2131232401, of6.M0(2131743200, null), new Runnable() {
                        @Override
                        public final void run() {
                            rtb rtbVar;
                            int i6;
                            rtb rtbVar2;
                            byte b2 = r3;
                            View view2 = view;
                            gk3 gk3Var3 = gk3Var;
                            switch (b2) {
                                case 0:
                                    rl3 rl3Var2 = gk3Var3.P0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = yg7.s1(xgc.t0).O1().B;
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
                                    rtbVar = ((e) rl3Var2).resourceProvider;
                                    y7b y7bVar = new y7b(context, 0.0f, 1, rtbVar);
                                    y7bVar.k1 = new fk3(gk3Var3, view2, (byte) 1);
                                    rl3Var2.showDialog(y7bVar);
                                    return;
                                default:
                                    Context context2 = gk3Var3.getContext();
                                    rl3 rl3Var3 = gk3Var3.P0;
                                    rtbVar2 = ((e) rl3Var3).resourceProvider;
                                    y7b y7bVar2 = new y7b(context2, 0.0f, 1, rtbVar2);
                                    y7bVar2.k1 = new fk3(gk3Var3, view2, (byte) 0);
                                    rl3Var3.showDialog(y7bVar2);
                                    return;
                            }
                        }
                    }, z7);
                    by5Var3.H();
                    if (!L3 && i5 > 0 && !p2 && K2 && !G) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    String M03 = of6.M0(2131743200, null);
                    Runnable runnable = new Runnable() {
                        @Override
                        public final void run() {
                            rtb rtbVar;
                            int i6;
                            rtb rtbVar2;
                            byte b2 = r3;
                            View view2 = view;
                            gk3 gk3Var3 = gk3Var;
                            switch (b2) {
                                case 0:
                                    rl3 rl3Var2 = gk3Var3.P0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = yg7.s1(xgc.t0).O1().B;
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
                                    rtbVar = ((e) rl3Var2).resourceProvider;
                                    y7b y7bVar = new y7b(context, 0.0f, 1, rtbVar);
                                    y7bVar.k1 = new fk3(gk3Var3, view2, (byte) 1);
                                    rl3Var2.showDialog(y7bVar);
                                    return;
                                default:
                                    Context context2 = gk3Var3.getContext();
                                    rl3 rl3Var3 = gk3Var3.P0;
                                    rtbVar2 = ((e) rl3Var3).resourceProvider;
                                    y7b y7bVar2 = new y7b(context2, 0.0f, 1, rtbVar2);
                                    y7bVar2.k1 = new fk3(gk3Var3, view2, (byte) 0);
                                    rl3Var3.showDialog(y7bVar2);
                                    return;
                            }
                        }
                    };
                    if (!z8) {
                        by5Var = by5Var3;
                    } else {
                        by5Var3.a(2131232401, po2Var, M03, null, wtb.F8, wtb.E8, runnable);
                        by5Var = by5Var3;
                    }
                    by5Var.H();
                    if (!z && !rl3Var.F3()) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z10 = true;
                    by5Var.l(2131232059, of6.M0(2131754138, null), new Runnable() {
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
                                    gw6.d0(i6).R1(j2);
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
                    by5Var.H();
                    by5Var.l(2131232417, of6.M0(2131743555, null), new Runnable() {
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
                                    gw6.d0(i6).R1(j2);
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
                    by5Var.H();
                    b = 3;
                    by5Var.l(2131232116, of6.M0(2131744391, null), new Runnable() {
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
                                    gw6.d0(i6).R1(j2);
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
                by5 by5Var4 = rl3Var.M0;
                by5Var4.i = b;
                by5Var4.d0(ol.M(-8.0f), ol.M(-10.0f));
                by5Var4.c0();
                return false;
            }
        }
        return false;
    }

    @Override
    public final void d(eva evaVar, float f, float f2) {
        ((dw3) this.b).i(evaVar, f, f2);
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
        int i = ((bec) obj).d;
        if (i == 1) {
            TLRPC.User X1 = yv2Var.getMessagesController().X1(Long.valueOf(yv2Var.I));
            if (X1 != null && yv2Var.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yv2Var.r, yv2Var.getParentActivity());
                String M0 = of6.M0(2131751509, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = of6.M0(2131754088, null);
                alertDialog$Builder.j(of6.M0(2131751555, null), new e92(yv2Var, X1, (byte) 10));
                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            }
        } else if (i == 2) {
            boolean z = !yv2Var.Y;
            yv2Var.Y = z;
            ((tqb) view).setChecked(z);
        }
    }

    @Override
    public final boolean f0(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void g(float f) {
        alc alcVar = ((vkc) this.b).b;
        if (alcVar.f == f) {
            return;
        }
        alcVar.f = f;
        alcVar.c(false);
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        bec G;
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
                    if (view instanceof o8a) {
                        ((o8a) view).c(hashSet.contains(Long.valueOf(j)), true);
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
    public final void i(e29 e29Var) {
        w03 w03Var = (w03) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        w03Var.b.set((w03) e29Var.get());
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
                ((ck) obj).h((fx6) obj2);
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
        SharedPreferences.Editor edit = yg7.s1(DataAutoDownloadActivity.l0(dataAutoDownloadActivity)).Y3.edit();
        edit.putInt(dataAutoDownloadActivity.L, dataAutoDownloadActivity.e);
        edit.commit();
        ms3.q(DataAutoDownloadActivity.m0(dataAutoDownloadActivity)).g();
        for (int i3 = 0; i3 < 4; i3++) {
            od9 L = dataAutoDownloadActivity.b.L(DataAutoDownloadActivity.b0(dataAutoDownloadActivity) + i3);
            if (L != null) {
                dataAutoDownloadActivity.a.t(L, DataAutoDownloadActivity.b0(dataAutoDownloadActivity) + i3);
            }
        }
        dataAutoDownloadActivity.J = true;
    }

    @Override
    public final se9 l(int i, q7c q7cVar, int[] iArr) {
        gf3 gf3Var = (gf3) this.b;
        fs5 p = is5.p();
        for (int i2 = 0; i2 < q7cVar.a; i2++) {
            p.c(new df3(i, q7cVar, i2, gf3Var, iArr[i2]));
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
    public final d9d p0(View view, d9d d9dVar) {
        et3 et3Var = (et3) this.b;
        et3Var.e = d9dVar;
        eu5 I0 = ol.I0(d9dVar, false);
        eu5 I02 = ol.I0(d9dVar, true);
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
                jnc.b(childAt, d9dVar);
            }
        }
        et3Var.invalidate();
        return d9d.b;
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
