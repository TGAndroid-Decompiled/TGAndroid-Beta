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
public final class ev2 implements oic, sw3, rf3, ks2, Continuation, bc9, OnSuccessListener, k8, rsa, ac6, lv2, jf3, qm4, cc9, nd, mg7, ko8, qp3, lw7, jva {
    public final byte a;
    public final Object b;

    public ev2(ck ckVar, ke6 ke6Var, hx6 hx6Var, IOException iOException, boolean z) {
        this.a = (byte) 18;
        this.b = hx6Var;
    }

    @Override
    public final void J(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final Object X(sn2 sn2Var) {
        String str;
        String str2;
        String str3;
        p17 p17Var;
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
        cl4 cl4Var = (cl4) sn2Var.b(cl4.class);
        ll4 ll4Var = (ll4) sn2Var.b(ll4.class);
        yy7 o = sn2Var.o(x03.class);
        yy7 o2 = sn2Var.o(zj.class);
        yy7 o3 = sn2Var.o(yl4.class);
        ExecutorService executorService = (ExecutorService) sn2Var.j(crashlyticsRegistrar.c);
        cl4Var.a();
        Context context = cl4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        p17 p17Var2 = new p17((ExecutorService) sn2Var.j(crashlyticsRegistrar.a), (ExecutorService) sn2Var.j(crashlyticsRegistrar.b));
        ?? obj = new Object();
        String str7 = ((ba0) vt8.a.b(context)).a;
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
                replaceAll = zo2.k(str7);
            } else {
                replaceAll = str7.replaceAll("[^a-zA-Z0-9.]", "_");
            }
            sb.append(replaceAll);
            str2 = sb.toString();
        }
        File file = new File(filesDir, str2);
        ag4.c(file);
        obj.c = file;
        File file2 = new File(file, "open-sessions");
        ag4.c(file2);
        obj.d = file2;
        File file3 = new File(file, "reports");
        ag4.c(file3);
        obj.e = file3;
        File file4 = new File(file, "priority-reports");
        ag4.c(file4);
        obj.f = file4;
        File file5 = new File(file, "native-reports");
        ag4.c(file5);
        obj.h = file5;
        p83 p83Var = new p83(cl4Var);
        up5 up5Var = new up5(context, packageName, ll4Var, p83Var);
        x03 x03Var = new x03(o);
        bk bkVar = new bk(o2);
        r03 r03Var = new r03(p83Var, obj);
        hm4 hm4Var = hm4.a;
        vfa vfaVar = vfa.a;
        hm4 hm4Var2 = hm4.a;
        fm4 a = hm4.a(vfaVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + vfaVar + " already registered.");
        } else {
            a.b = r03Var;
            Log.d("FirebaseSessions", "Subscriber " + vfaVar + " registered.");
            a.a.countDown();
        }
        String str8 = str;
        ae1 ae1Var = new ae1(cl4Var, up5Var, x03Var, p83Var, new ak(bkVar), new ak(bkVar), obj, r03Var, new yc9(o3, (byte) 1), p17Var2);
        p17 p17Var3 = (p17) ae1Var.n;
        cl4Var.a();
        String str9 = cl4Var.c.b;
        int e = zo2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (e == 0) {
            e = zo2.e(context, "com.crashlytics.android.build_id", "string");
        }
        if (e != 0) {
            str3 = context.getResources().getString(e);
        } else {
            str3 = null;
        }
        ArrayList arrayList = new ArrayList();
        int e2 = zo2.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int e3 = zo2.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int e4 = zo2.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (e2 != 0 && e3 != 0 && e4 != 0) {
            i = 0;
            String[] stringArray = context.getResources().getStringArray(e2);
            String[] stringArray2 = context.getResources().getStringArray(e3);
            String[] stringArray3 = context.getResources().getStringArray(e4);
            if (stringArray.length == stringArray3.length && stringArray2.length == stringArray3.length) {
                int i5 = 0;
                while (i5 < stringArray3.length) {
                    int i6 = i5;
                    arrayList.add(new c21(stringArray[i6], stringArray2[i6], stringArray3[i6]));
                    i5 = i6 + 1;
                    str9 = str9;
                    p17Var3 = p17Var3;
                }
                p17Var = p17Var3;
                str4 = str9;
            } else {
                p17Var = p17Var3;
                str4 = str9;
                String format = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable(str8, 3)) {
                    Log.d(str8, format, null);
                }
            }
            i2 = 3;
            th = null;
        } else {
            p17Var = p17Var3;
            str4 = str9;
            i = 0;
            i2 = 3;
            String format2 = String.format("Could not find resources: %d %d %d", Integer.valueOf(e2), Integer.valueOf(e3), Integer.valueOf(e4));
            th = null;
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, format2, null);
            }
        }
        String i7 = a10.i("Mapping file ID is: ", str3);
        if (Log.isLoggable(str8, i2)) {
            Log.d(str8, i7, th);
        }
        int size = arrayList.size();
        int i8 = i;
        while (i8 < size) {
            Object obj2 = arrayList.get(i8);
            i8++;
            c21 c21Var = (c21) obj2;
            String str10 = c21Var.a;
            String str11 = c21Var.b;
            String str12 = c21Var.c;
            int i9 = size;
            StringBuilder l = zzb.l("Build id for ", str10, " on ", str11, ": ");
            l.append(str12);
            String sb2 = l.toString();
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, sb2, null);
            }
            size = i9;
        }
        String str13 = str4;
        try {
            qr a2 = qr.a(context, up5Var, str13, str3, arrayList, new bj2(context));
            String str14 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str8, 2)) {
                Log.v(str8, str14, null);
            }
            new lpf((byte) 20);
            String str15 = a2.f;
            String str16 = a2.g;
            String d = up5Var.d();
            qaf qafVar = new qaf((byte) 27);
            yt8 yt8Var = new yt8(qafVar, (byte) 15);
            if9 if9Var = new if9((ag4) obj);
            Locale locale = Locale.US;
            String x = en4.x("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str13, "/settings");
            ?? obj3 = new Object();
            obj3.a = x;
            String str17 = Build.MANUFACTURER;
            String str18 = up5.h;
            String p = en4.p(str17.replaceAll(str18, ""), "/", Build.MODEL.replaceAll(str18, ""));
            String replaceAll2 = Build.VERSION.INCREMENTAL.replaceAll(str18, "");
            String replaceAll3 = Build.VERSION.RELEASE.replaceAll(str18, "");
            int e5 = zo2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (e5 == 0) {
                e5 = zo2.e(context, "com.crashlytics.android.build_id", "string");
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
                str6 = zo2.k(sb4);
            } else {
                str6 = null;
            }
            if (d != null) {
                i3 = 4;
            } else {
                i3 = 1;
            }
            hd1 hd1Var = new hd1(context, new oha(str13, p, replaceAll2, replaceAll3, up5Var, str6, str16, str20, zt2.g(i3)), qafVar, yt8Var, if9Var, obj3, p83Var);
            AtomicReference atomicReference = (AtomicReference) hd1Var.h;
            AtomicReference atomicReference2 = (AtomicReference) hd1Var.g;
            if (((Context) hd1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((oha) hd1Var.c).f) && (b2 = hd1Var.b(1)) != null) {
                atomicReference2.set(b2);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b2);
                onSuccessTask = Tasks.forResult(null);
                b = 0;
            } else {
                uga b3 = hd1Var.b(3);
                if (b3 != null) {
                    atomicReference2.set(b3);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b3);
                }
                p83 p83Var2 = (p83) hd1Var.f;
                Task task2 = p83Var2.h.getTask();
                synchronized (p83Var2.c) {
                    task = p83Var2.d.getTask();
                }
                b = 0;
                onSuccessTask = qv5.c(task2, task).onSuccessTask((f23) p17Var2.b, new up4(hd1Var, p17Var2, false, (byte) 27));
            }
            onSuccessTask.addOnFailureListener(executorService, new el4(b));
            ag4 ag4Var = (ag4) ae1Var.h;
            Context context2 = (Context) ae1Var.a;
            boolean c = zo2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", zo2.c(context2, "com.crashlytics.RequireBuildId", true));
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
            String str22 = new q61().a;
            try {
                ae1Var.e = new o17("crash_marker", ag4Var, false, (byte) 17);
                ae1Var.d = new o17("initialization_marker", ag4Var, false, (byte) 17);
                p17 p17Var4 = p17Var;
                os2 os2Var = new os2(str22, ag4Var, p17Var4);
                bj2 bj2Var = new bj2(ag4Var);
                em4 em4Var = new em4(new ewa[]{new lpf((byte) 24)});
                ((yy7) ((yc9) ae1Var.m).b).a(new zf8((byte) 16));
                ae1Var.f = new v03((Context) ae1Var.a, (up5) ae1Var.g, (p83) ae1Var.b, (ag4) ae1Var.h, (o17) ae1Var.e, a2, os2Var, bj2Var, sfa.d((Context) ae1Var.a, (up5) ae1Var.g, (ag4) ae1Var.h, a2, bj2Var, os2Var, em4Var, hd1Var, (em4) ae1Var.c, (r03) ae1Var.k, (p17) ae1Var.n), (x03) ae1Var.l, (ak) ae1Var.j, (r03) ae1Var.k, (p17) ae1Var.n);
                o17 o17Var = (o17) ae1Var.d;
                boolean exists = new File((File) ((ag4) o17Var.c).c, (String) o17Var.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((f23) p17Var4.b).a.submit(new uk(ae1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                v03 v03Var = (v03) ae1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((f23) v03Var.e.b).a(new zw2(v03Var, str22, (byte) 4));
                e23 e23Var = new e23(new if9(v03Var, (byte) 21), hd1Var, defaultUncaughtExceptionHandler, v03Var.j);
                v03Var.n = e23Var;
                Thread.setDefaultUncaughtExceptionHandler(e23Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((v03) ae1Var.f).c(str22);
                }
                if (exists && (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0 || ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) != null && activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str8, 3)) {
                        Log.d(str8, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                    }
                    ae1Var.b(hd1Var);
                } else {
                    if (Log.isLoggable(str8, 3)) {
                        Log.d(str8, "Successfully configured exception handler.", null);
                    }
                    ((f23) p17Var4.b).a(new w03(ae1Var, hd1Var, (byte) 0));
                }
            } catch (Exception e6) {
                Log.e(str8, "Crashlytics was not started due to an exception during initialization", e6);
                ae1Var.f = null;
            }
            fl4Var = new fl4(ae1Var);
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
        ((ot3) obj).a((hl2) this.b);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        ((l40) this.b).run();
        return true;
    }

    @Override
    public final boolean c(int i, final View view) {
        TLRPC.Chat chat;
        String str;
        qo2 qo2Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        dy5 dy5Var;
        boolean z9;
        byte b;
        Drawable drawable;
        final hk3 hk3Var = (hk3) this.b;
        if (hk3Var.O == 0.0f && hk3Var.o0 == 0.0f) {
            final long j = ((ni3) view).F;
            sl3 sl3Var = hk3Var.P0;
            iw6.d0(sl3.j2(sl3Var)).P0(true);
            dy5 K = dy5.K(sl3Var, view);
            K.E.set(0, pl.M(8.0f), 0, 0);
            K.Z(wtb.c0(pl.M(12.0f), pl.M(12.0f), sl3Var.getThemedColor(wtb.d6)));
            K.d0(0.0f, pl.M(8.0f));
            sl3Var.M0 = K;
            if (mhc.C(j)) {
                wx0.APP_ERROR.a();
            } else {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                if (j == ygc.h(sl3.k2(sl3Var)).e()) {
                    if (!sl3Var.R3) {
                        hk3 hk3Var2 = sl3Var.F0;
                        if (hk3Var2 != null) {
                            hk3Var2.n();
                        }
                    } else {
                        dy5 dy5Var2 = sl3Var.M0;
                        String M0 = qf6.M0(2131754377, null);
                        int i3 = wtb.F8;
                        int i4 = wtb.E8;
                        dy5Var2.a(2131232391, null, M0, null, i3, i4, new fi3(hk3Var, (byte) 1));
                        sl3Var.M0.a(2131232392, null, qf6.M0(2131754108, null), null, i3, i4, new fi3(hk3Var, (byte) 2));
                        sl3Var.M0.a(2131232399, null, qf6.M0(2131745597, null), null, i3, i4, new fi3(hk3Var, (byte) 3));
                        b = 3;
                    }
                } else {
                    final TLRPC.User X1 = sl3Var.getMessagesController().X1(Long.valueOf(j));
                    TLRPC.Chat M02 = sl3Var.getMessagesController().M0(Long.valueOf(-j));
                    String p = fu7.p(j, 0L, false);
                    boolean d0 = NotificationsCustomSettingsActivity.d0(sl3.l2(sl3Var), j);
                    boolean N3 = ah7.s1(sl3.m2(sl3Var)).N3();
                    boolean p2 = ygc.h(sl3.n2(sl3Var)).p();
                    boolean K2 = ah7.s1(sl3.o2(sl3Var)).O1().K(j);
                    boolean G = ah7.s1(sl3.p2(sl3Var)).O1().G(j);
                    if (!N3 && j > 0 && !p2 && (drawable = hk3Var.getContext().getDrawable(2131232177)) != null) {
                        Drawable drawable2 = hk3Var.getContext().getDrawable(2131232389);
                        if (drawable2 != null) {
                            chat = M02;
                            uub.x(hk3Var, drawable2, wtb.F8, sl3Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                        } else {
                            chat = M02;
                        }
                        str = p;
                        drawable.setColorFilter(new PorterDuffColorFilter(mo2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        qo2Var = new qo2(drawable2, drawable);
                    } else {
                        chat = M02;
                        str = p;
                        qo2Var = null;
                    }
                    int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    if (i5 < 0 && sl3Var.v3().i(j)) {
                        sl3Var.M0.a(2131232391, null, qf6.M0(2131754377, null), null, wtb.F8, wtb.E8, new Runnable() {
                            @Override
                            public final void run() {
                                int i6;
                                byte b2 = r4;
                                long j2 = j;
                                hk3 hk3Var3 = hk3Var;
                                switch (b2) {
                                    case 0:
                                        hk3Var3.P0.presentFragment(cw1.ga(j2));
                                        return;
                                    case 1:
                                        sl3 sl3Var2 = hk3Var3.P0;
                                        pl.f3(new hj3(sl3Var2, j, !sl3Var2.F3(), (byte) 0), 200L);
                                        return;
                                    case 2:
                                        sl3 sl3Var3 = hk3Var3.P0;
                                        pl.f3(new hj3(sl3Var3, j, !sl3Var3.F3(), (byte) 0), 200L);
                                        return;
                                    case 3:
                                        sl3 sl3Var4 = hk3Var3.P0;
                                        i6 = ((e) sl3Var4).currentAccount;
                                        iw6.d0(i6).R1(j2);
                                        sl3Var4.getMessagesController().O1().l0(j2, true, false);
                                        return;
                                    case 4:
                                        hk3Var3.P0.F0.j(j2);
                                        return;
                                    case 5:
                                        hk3Var3.P0.presentFragment(cw1.ga(j2));
                                        return;
                                    default:
                                        hk3Var3.P0.presentFragment(ProfileActivity.Q2(j2));
                                        return;
                                }
                            }
                        });
                    }
                    if (X1 != null && !X1.contact && iw6.d0(sl3.q2(sl3Var)).I(j)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    dy5 dy5Var3 = sl3Var.M0;
                    if (i5 > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    dy5Var3.l(2131232121, qf6.M0(2131745313, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b2 = r4;
                            long j2 = j;
                            hk3 hk3Var3 = hk3Var;
                            switch (b2) {
                                case 0:
                                    hk3Var3.P0.presentFragment(cw1.ga(j2));
                                    return;
                                case 1:
                                    sl3 sl3Var2 = hk3Var3.P0;
                                    pl.f3(new hj3(sl3Var2, j, !sl3Var2.F3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    sl3 sl3Var3 = hk3Var3.P0;
                                    pl.f3(new hj3(sl3Var3, j, !sl3Var3.F3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    sl3 sl3Var4 = hk3Var3.P0;
                                    i6 = ((e) sl3Var4).currentAccount;
                                    iw6.d0(i6).R1(j2);
                                    sl3Var4.getMessagesController().O1().l0(j2, true, false);
                                    return;
                                case 4:
                                    hk3Var3.P0.F0.j(j2);
                                    return;
                                case 5:
                                    hk3Var3.P0.presentFragment(cw1.ga(j2));
                                    return;
                                default:
                                    hk3Var3.P0.presentFragment(ProfileActivity.Q2(j2));
                                    return;
                            }
                        }
                    }, z2);
                    if (i5 > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    dy5Var3.l(2131232274, qf6.M0(2131747500, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b2 = r4;
                            long j2 = j;
                            hk3 hk3Var3 = hk3Var;
                            switch (b2) {
                                case 0:
                                    hk3Var3.P0.presentFragment(cw1.ga(j2));
                                    return;
                                case 1:
                                    sl3 sl3Var2 = hk3Var3.P0;
                                    pl.f3(new hj3(sl3Var2, j, !sl3Var2.F3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    sl3 sl3Var3 = hk3Var3.P0;
                                    pl.f3(new hj3(sl3Var3, j, !sl3Var3.F3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    sl3 sl3Var4 = hk3Var3.P0;
                                    i6 = ((e) sl3Var4).currentAccount;
                                    iw6.d0(i6).R1(j2);
                                    sl3Var4.getMessagesController().O1().l0(j2, true, false);
                                    return;
                                case 4:
                                    hk3Var3.P0.F0.j(j2);
                                    return;
                                case 5:
                                    hk3Var3.P0.presentFragment(cw1.ga(j2));
                                    return;
                                default:
                                    hk3Var3.P0.presentFragment(ProfileActivity.Q2(j2));
                                    return;
                            }
                        }
                    }, z3);
                    if (i5 < 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (oe2.V(chat)) {
                        i2 = 2131747525;
                    } else {
                        i2 = 2131747513;
                    }
                    dy5Var3.l(2131232096, qf6.M0(i2, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b2 = r4;
                            long j2 = j;
                            hk3 hk3Var3 = hk3Var;
                            switch (b2) {
                                case 0:
                                    hk3Var3.P0.presentFragment(cw1.ga(j2));
                                    return;
                                case 1:
                                    sl3 sl3Var2 = hk3Var3.P0;
                                    pl.f3(new hj3(sl3Var2, j, !sl3Var2.F3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    sl3 sl3Var3 = hk3Var3.P0;
                                    pl.f3(new hj3(sl3Var3, j, !sl3Var3.F3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    sl3 sl3Var4 = hk3Var3.P0;
                                    i6 = ((e) sl3Var4).currentAccount;
                                    iw6.d0(i6).R1(j2);
                                    sl3Var4.getMessagesController().O1().l0(j2, true, false);
                                    return;
                                case 4:
                                    hk3Var3.P0.F0.j(j2);
                                    return;
                                case 5:
                                    hk3Var3.P0.presentFragment(cw1.ga(j2));
                                    return;
                                default:
                                    hk3Var3.P0.presentFragment(ProfileActivity.Q2(j2));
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
                    dy5Var3.l(2131232264, qf6.M0(2131747577, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            int i7;
                            byte b2 = r6;
                            String str3 = "";
                            TLRPC.User user = X1;
                            String str4 = str2;
                            hk3 hk3Var3 = hk3Var;
                            switch (b2) {
                                case 0:
                                    sl3 sl3Var2 = hk3Var3.P0;
                                    i6 = ((e) sl3Var2).currentAccount;
                                    SharedPreferences.Editor edit = ah7.s1(i6).Z3.edit();
                                    edit.putBoolean("stories_" + str4, false).apply();
                                    sl3Var2.getNotificationsController().c0(j, 0L, true);
                                    if (user != null) {
                                        str3 = user.first_name.trim();
                                    }
                                    int indexOf = str3.indexOf(" ");
                                    if (indexOf > 0) {
                                        str3 = str3.substring(0, indexOf);
                                    }
                                    c41.b0(sl3Var2).V(Arrays.asList(user), pl.U2(qf6.a0("NotificationsStoryMutedHint", null, 2131747576, str3)), null, null).j();
                                    return;
                                default:
                                    sl3 sl3Var3 = hk3Var3.P0;
                                    i7 = ((e) sl3Var3).currentAccount;
                                    SharedPreferences.Editor edit2 = ah7.s1(i7).Z3.edit();
                                    edit2.putBoolean("stories_" + str4, true).apply();
                                    sl3Var3.getNotificationsController().c0(j, 0L, true);
                                    if (user != null) {
                                        str3 = user.first_name.trim();
                                    }
                                    int indexOf2 = str3.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        str3 = str3.substring(0, indexOf2);
                                    }
                                    c41.b0(sl3Var3).V(Arrays.asList(user), pl.U2(qf6.a0("NotificationsStoryUnmutedHint", null, 2131747573, str3)), null, null).j();
                                    return;
                            }
                        }
                    }, z5);
                    dy5Var3.H();
                    if (!d0 && i5 > 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    dy5Var3.l(2131232420, qf6.M0(2131747574, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            int i7;
                            byte b2 = r6;
                            String str3 = "";
                            TLRPC.User user = X1;
                            String str4 = str2;
                            hk3 hk3Var3 = hk3Var;
                            switch (b2) {
                                case 0:
                                    sl3 sl3Var2 = hk3Var3.P0;
                                    i6 = ((e) sl3Var2).currentAccount;
                                    SharedPreferences.Editor edit = ah7.s1(i6).Z3.edit();
                                    edit.putBoolean("stories_" + str4, false).apply();
                                    sl3Var2.getNotificationsController().c0(j, 0L, true);
                                    if (user != null) {
                                        str3 = user.first_name.trim();
                                    }
                                    int indexOf = str3.indexOf(" ");
                                    if (indexOf > 0) {
                                        str3 = str3.substring(0, indexOf);
                                    }
                                    c41.b0(sl3Var2).V(Arrays.asList(user), pl.U2(qf6.a0("NotificationsStoryMutedHint", null, 2131747576, str3)), null, null).j();
                                    return;
                                default:
                                    sl3 sl3Var3 = hk3Var3.P0;
                                    i7 = ((e) sl3Var3).currentAccount;
                                    SharedPreferences.Editor edit2 = ah7.s1(i7).Z3.edit();
                                    edit2.putBoolean("stories_" + str4, true).apply();
                                    sl3Var3.getNotificationsController().c0(j, 0L, true);
                                    if (user != null) {
                                        str3 = user.first_name.trim();
                                    }
                                    int indexOf2 = str3.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        str3 = str3.substring(0, indexOf2);
                                    }
                                    c41.b0(sl3Var3).V(Arrays.asList(user), pl.U2(qf6.a0("NotificationsStoryUnmutedHint", null, 2131747573, str3)), null, null).j();
                                    return;
                            }
                        }
                    }, z6);
                    dy5Var3.H();
                    if (!N3 && i5 > 0 && p2 && K2 && !G) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    dy5Var3.l(2131232401, qf6.M0(2131743197, null), new Runnable() {
                        @Override
                        public final void run() {
                            stb stbVar;
                            int i6;
                            stb stbVar2;
                            byte b2 = r3;
                            View view2 = view;
                            hk3 hk3Var3 = hk3Var;
                            switch (b2) {
                                case 0:
                                    sl3 sl3Var2 = hk3Var3.P0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = ah7.s1(ygc.t0).O1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i6 = ((e) sl3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i6).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof ni3) {
                                                sl3Var2.F0.i((ni3) view2, false);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    Context context = hk3Var3.getContext();
                                    stbVar = ((e) sl3Var2).resourceProvider;
                                    z7b z7bVar = new z7b(context, 0.0f, 1, stbVar);
                                    z7bVar.k1 = new gk3(hk3Var3, view2, (byte) 1);
                                    sl3Var2.showDialog(z7bVar);
                                    return;
                                default:
                                    Context context2 = hk3Var3.getContext();
                                    sl3 sl3Var3 = hk3Var3.P0;
                                    stbVar2 = ((e) sl3Var3).resourceProvider;
                                    z7b z7bVar2 = new z7b(context2, 0.0f, 1, stbVar2);
                                    z7bVar2.k1 = new gk3(hk3Var3, view2, (byte) 0);
                                    sl3Var3.showDialog(z7bVar2);
                                    return;
                            }
                        }
                    }, z7);
                    dy5Var3.H();
                    if (!N3 && i5 > 0 && !p2 && K2 && !G) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    String M03 = qf6.M0(2131743197, null);
                    Runnable runnable = new Runnable() {
                        @Override
                        public final void run() {
                            stb stbVar;
                            int i6;
                            stb stbVar2;
                            byte b2 = r3;
                            View view2 = view;
                            hk3 hk3Var3 = hk3Var;
                            switch (b2) {
                                case 0:
                                    sl3 sl3Var2 = hk3Var3.P0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = ah7.s1(ygc.t0).O1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i6 = ((e) sl3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i6).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof ni3) {
                                                sl3Var2.F0.i((ni3) view2, false);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    Context context = hk3Var3.getContext();
                                    stbVar = ((e) sl3Var2).resourceProvider;
                                    z7b z7bVar = new z7b(context, 0.0f, 1, stbVar);
                                    z7bVar.k1 = new gk3(hk3Var3, view2, (byte) 1);
                                    sl3Var2.showDialog(z7bVar);
                                    return;
                                default:
                                    Context context2 = hk3Var3.getContext();
                                    sl3 sl3Var3 = hk3Var3.P0;
                                    stbVar2 = ((e) sl3Var3).resourceProvider;
                                    z7b z7bVar2 = new z7b(context2, 0.0f, 1, stbVar2);
                                    z7bVar2.k1 = new gk3(hk3Var3, view2, (byte) 0);
                                    sl3Var3.showDialog(z7bVar2);
                                    return;
                            }
                        }
                    };
                    if (!z8) {
                        dy5Var = dy5Var3;
                    } else {
                        dy5Var3.a(2131232401, qo2Var, M03, null, wtb.F8, wtb.E8, runnable);
                        dy5Var = dy5Var3;
                    }
                    dy5Var.H();
                    if (!z && !sl3Var.F3()) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z10 = true;
                    dy5Var.l(2131232059, qf6.M0(2131754138, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b2 = r4;
                            long j2 = j;
                            hk3 hk3Var3 = hk3Var;
                            switch (b2) {
                                case 0:
                                    hk3Var3.P0.presentFragment(cw1.ga(j2));
                                    return;
                                case 1:
                                    sl3 sl3Var2 = hk3Var3.P0;
                                    pl.f3(new hj3(sl3Var2, j, !sl3Var2.F3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    sl3 sl3Var3 = hk3Var3.P0;
                                    pl.f3(new hj3(sl3Var3, j, !sl3Var3.F3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    sl3 sl3Var4 = hk3Var3.P0;
                                    i6 = ((e) sl3Var4).currentAccount;
                                    iw6.d0(i6).R1(j2);
                                    sl3Var4.getMessagesController().O1().l0(j2, true, false);
                                    return;
                                case 4:
                                    hk3Var3.P0.F0.j(j2);
                                    return;
                                case 5:
                                    hk3Var3.P0.presentFragment(cw1.ga(j2));
                                    return;
                                default:
                                    hk3Var3.P0.presentFragment(ProfileActivity.Q2(j2));
                                    return;
                            }
                        }
                    }, z9);
                    dy5Var.H();
                    dy5Var.l(2131232417, qf6.M0(2131743552, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b2 = r4;
                            long j2 = j;
                            hk3 hk3Var3 = hk3Var;
                            switch (b2) {
                                case 0:
                                    hk3Var3.P0.presentFragment(cw1.ga(j2));
                                    return;
                                case 1:
                                    sl3 sl3Var2 = hk3Var3.P0;
                                    pl.f3(new hj3(sl3Var2, j, !sl3Var2.F3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    sl3 sl3Var3 = hk3Var3.P0;
                                    pl.f3(new hj3(sl3Var3, j, !sl3Var3.F3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    sl3 sl3Var4 = hk3Var3.P0;
                                    i6 = ((e) sl3Var4).currentAccount;
                                    iw6.d0(i6).R1(j2);
                                    sl3Var4.getMessagesController().O1().l0(j2, true, false);
                                    return;
                                case 4:
                                    hk3Var3.P0.F0.j(j2);
                                    return;
                                case 5:
                                    hk3Var3.P0.presentFragment(cw1.ga(j2));
                                    return;
                                default:
                                    hk3Var3.P0.presentFragment(ProfileActivity.Q2(j2));
                                    return;
                            }
                        }
                    }, (z || !sl3Var.F3()) ? false : false);
                    dy5Var.H();
                    b = 3;
                    dy5Var.l(2131232116, qf6.M0(2131744388, null), new Runnable() {
                        @Override
                        public final void run() {
                            int i6;
                            byte b2 = r4;
                            long j2 = j;
                            hk3 hk3Var3 = hk3Var;
                            switch (b2) {
                                case 0:
                                    hk3Var3.P0.presentFragment(cw1.ga(j2));
                                    return;
                                case 1:
                                    sl3 sl3Var2 = hk3Var3.P0;
                                    pl.f3(new hj3(sl3Var2, j, !sl3Var2.F3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    sl3 sl3Var3 = hk3Var3.P0;
                                    pl.f3(new hj3(sl3Var3, j, !sl3Var3.F3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    sl3 sl3Var4 = hk3Var3.P0;
                                    i6 = ((e) sl3Var4).currentAccount;
                                    iw6.d0(i6).R1(j2);
                                    sl3Var4.getMessagesController().O1().l0(j2, true, false);
                                    return;
                                case 4:
                                    hk3Var3.P0.F0.j(j2);
                                    return;
                                case 5:
                                    hk3Var3.P0.presentFragment(cw1.ga(j2));
                                    return;
                                default:
                                    hk3Var3.P0.presentFragment(ProfileActivity.Q2(j2));
                                    return;
                            }
                        }
                    }, z);
                }
                dy5 dy5Var4 = sl3Var.M0;
                dy5Var4.i = b;
                dy5Var4.d0(pl.M(-8.0f), pl.M(-10.0f));
                dy5Var4.c0();
                return false;
            }
        }
        return false;
    }

    @Override
    public final void d(fva fvaVar, float f, float f2) {
        ((ew3) this.b).i(fvaVar, f, f2);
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
        zv2 zv2Var = (zv2) this.b;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = ((cec) obj).d;
        if (i == 1) {
            TLRPC.User X1 = zv2Var.getMessagesController().X1(Long.valueOf(zv2Var.I));
            if (X1 != null && zv2Var.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zv2Var.r, zv2Var.getParentActivity());
                String M0 = qf6.M0(2131751509, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = qf6.M0(2131754088, null);
                alertDialog$Builder.j(qf6.M0(2131751555, null), new f92(zv2Var, X1, (byte) 10));
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            }
        } else if (i == 2) {
            boolean z = !zv2Var.Y;
            zv2Var.Y = z;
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
                h33 h33Var = (h33) obj2;
                HashSet hashSet = h33Var.S1;
                if (!h33Var.T1 && (G = h33Var.U1.G(i - 1)) != null && (obj = G.H) != null) {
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
        x03 x03Var = (x03) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        x03Var.b.set((x03) f29Var.get());
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 15:
                ((dk) obj).u((g84) obj2);
                return;
            case 16:
                ((dk) obj).onSeekStarted((ck) obj2);
                return;
            case 17:
                ((dk) obj).j((pb3) obj2);
                return;
            default:
                ((dk) obj).h((hx6) obj2);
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
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((q30) this.b).e;
        ms3 ms3Var = (ms3) dataAutoDownloadActivity.c.get(i);
        if (ms3Var == dataAutoDownloadActivity.E) {
            dataAutoDownloadActivity.e = 0;
        } else if (ms3Var == dataAutoDownloadActivity.F) {
            dataAutoDownloadActivity.e = 1;
        } else if (ms3Var == dataAutoDownloadActivity.G) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i2 = dataAutoDownloadActivity.f;
        if (i2 == 0) {
            ns3.q(DataAutoDownloadActivity.i0(dataAutoDownloadActivity)).Q = dataAutoDownloadActivity.e;
        } else if (i2 == 1) {
            ns3.q(DataAutoDownloadActivity.j0(dataAutoDownloadActivity)).R = dataAutoDownloadActivity.e;
        } else {
            ns3.q(DataAutoDownloadActivity.k0(dataAutoDownloadActivity)).S = dataAutoDownloadActivity.e;
        }
        SharedPreferences.Editor edit = ah7.s1(DataAutoDownloadActivity.l0(dataAutoDownloadActivity)).a4.edit();
        edit.putInt(dataAutoDownloadActivity.L, dataAutoDownloadActivity.e);
        edit.commit();
        ns3.q(DataAutoDownloadActivity.m0(dataAutoDownloadActivity)).g();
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
        hf3 hf3Var = (hf3) this.b;
        hs5 p = ks5.p();
        for (int i2 = 0; i2 < r7cVar.a; i2++) {
            p.c(new ef3(i, r7cVar, i2, hf3Var, iArr[i2]));
        }
        return p.f();
    }

    @Override
    public final void n(qd qdVar, int i) {
        ((lg2) this.b).run();
    }

    @Override
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                ((k33) obj2).invoke(obj);
                return;
            case 8:
                ((l43) obj2).invoke(obj);
                return;
            case 9:
                ((l43) obj2).invoke(obj);
                return;
            case 10:
                ((l43) obj2).invoke(obj);
                return;
            default:
                ((c53) obj2).invoke(obj);
                return;
        }
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        ft3 ft3Var = (ft3) this.b;
        ft3Var.e = d9dVar;
        gu5 I0 = pl.I0(d9dVar, false);
        gu5 I02 = pl.I0(d9dVar, true);
        if (!ft3Var.f.equals(I0) || !ft3Var.h.equals(I02)) {
            pl.m = I0.b;
            pl.n = I0.d;
            ft3Var.f = I0;
            ft3Var.h = I02;
            ft3Var.requestLayout();
        }
        int childCount = ft3Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ft3Var.getChildAt(i);
            if ((childAt instanceof ActionBarLayout) || childAt.getTag() == null) {
                knc.b(childAt, d9dVar);
            }
        }
        ft3Var.invalidate();
        return d9d.b;
    }

    @Override
    public final Object then(Task task) {
        return (Task) ((t03) this.b).call();
    }

    public ev2(ck ckVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public ev2(Object obj, byte b) {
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
