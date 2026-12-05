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
public final class dv2 implements dkc, tw3, qf3, ks2, Continuation, id9, OnSuccessListener, l8, dua, kc6, kv2, if3, zm4, jd9, nd, wg7, sp8, qp3, ux7, wwa {
    public final byte a;
    public final Object b;

    public dv2(ck ckVar, ue6 ue6Var, rx6 rx6Var, IOException iOException, boolean z) {
        this.a = (byte) 18;
        this.b = rx6Var;
    }

    @Override
    public final tad A0(View view, tad tadVar) {
        gt3 gt3Var = (gt3) this.b;
        gt3Var.e = tadVar;
        nu5 I0 = pl.I0(tadVar, false);
        nu5 I02 = pl.I0(tadVar, true);
        if (!gt3Var.f.equals(I0) || !gt3Var.h.equals(I02)) {
            pl.m = I0.b;
            pl.n = I0.d;
            gt3Var.f = I0;
            gt3Var.h = I02;
            gt3Var.requestLayout();
        }
        int childCount = gt3Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = gt3Var.getChildAt(i);
            if ((childAt instanceof ActionBarLayout) || childAt.getTag() == null) {
                zoc.b(childAt, tadVar);
            }
        }
        gt3Var.invalidate();
        return tad.b;
    }

    @Override
    public final void H(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final Object X(rn2 rn2Var) {
        String str;
        String str2;
        String str3;
        z17 z17Var;
        String str4;
        int i;
        int i2;
        int i3;
        Throwable th;
        pl4 pl4Var;
        String str5;
        String str6;
        int i4;
        Task task;
        byte b;
        Task onSuccessTask;
        NetworkInfo activeNetworkInfo;
        bia b2;
        String replaceAll;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i5 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        ml4 ml4Var = (ml4) rn2Var.a(ml4.class);
        vl4 vl4Var = (vl4) rn2Var.a(vl4.class);
        g08 l = rn2Var.l(w03.class);
        g08 l2 = rn2Var.l(zj.class);
        g08 l3 = rn2Var.l(hm4.class);
        ExecutorService executorService = (ExecutorService) rn2Var.f(crashlyticsRegistrar.c);
        ml4Var.a();
        Context context = ml4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        z17 z17Var2 = new z17((ExecutorService) rn2Var.f(crashlyticsRegistrar.a), (ExecutorService) rn2Var.f(crashlyticsRegistrar.b));
        ?? obj = new Object();
        String str7 = ((ba0) ev8.a.b(context)).a;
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
        jg4.c(file);
        obj.c = file;
        File file2 = new File(file, "open-sessions");
        jg4.c(file2);
        obj.d = file2;
        File file3 = new File(file, "reports");
        jg4.c(file3);
        obj.e = file3;
        File file4 = new File(file, "priority-reports");
        jg4.c(file4);
        obj.f = file4;
        File file5 = new File(file, "native-reports");
        jg4.c(file5);
        obj.h = file5;
        o83 o83Var = new o83(ml4Var);
        bq5 bq5Var = new bq5(context, packageName, vl4Var, o83Var);
        w03 w03Var = new w03(l);
        bk bkVar = new bk(l2);
        q03 q03Var = new q03(o83Var, obj);
        qm4 qm4Var = qm4.a;
        cha chaVar = cha.a;
        qm4 qm4Var2 = qm4.a;
        om4 a = qm4.a(chaVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + chaVar + " already registered.");
        } else {
            a.b = q03Var;
            Log.d("FirebaseSessions", "Subscriber " + chaVar + " registered.");
            a.a.countDown();
        }
        String str8 = str;
        ae1 ae1Var = new ae1(ml4Var, bq5Var, w03Var, o83Var, new ak(bkVar), new ak(bkVar), obj, q03Var, new mc9(l3, (byte) 2), z17Var2);
        z17 z17Var3 = (z17) ae1Var.n;
        ml4Var.a();
        String str9 = ml4Var.c.b;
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
            i2 = 1;
            if (stringArray.length == stringArray3.length && stringArray2.length == stringArray3.length) {
                int i6 = 0;
                while (i6 < stringArray3.length) {
                    int i7 = i6;
                    arrayList.add(new c21(stringArray[i7], stringArray2[i7], stringArray3[i7]));
                    i6 = i7 + 1;
                    str9 = str9;
                    z17Var3 = z17Var3;
                }
                z17Var = z17Var3;
                str4 = str9;
            } else {
                z17Var = z17Var3;
                str4 = str9;
                String format = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable(str8, 3)) {
                    Log.d(str8, format, null);
                }
            }
            i3 = 3;
            th = null;
        } else {
            z17Var = z17Var3;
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
        String i8 = a10.i("Mapping file ID is: ", str3);
        if (Log.isLoggable(str8, i3)) {
            Log.d(str8, i8, th);
        }
        int size = arrayList.size();
        int i9 = i;
        while (i9 < size) {
            Object obj2 = arrayList.get(i9);
            i9++;
            c21 c21Var = (c21) obj2;
            String str10 = c21Var.a;
            String str11 = c21Var.b;
            String str12 = c21Var.c;
            int i10 = size;
            StringBuilder m = wub.m("Build id for ", str10, " on ", str11, ": ");
            m.append(str12);
            String sb2 = m.toString();
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, sb2, null);
            }
            size = i10;
        }
        String str13 = str4;
        try {
            qr a2 = qr.a(context, bq5Var, str13, str3, arrayList, new aj2(context));
            String str14 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str8, 2)) {
                Log.v(str8, str14, null);
            }
            arf arfVar = new arf((byte) 20);
            String str15 = a2.f;
            String str16 = a2.g;
            String d = bq5Var.d();
            fcf fcfVar = new fcf((byte) 27);
            vp8 vp8Var = new vp8(fcfVar, (byte) 16);
            ng9 ng9Var = new ng9((jg4) obj);
            Locale locale = Locale.US;
            re3 re3Var = new re3(wx6.o("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str13, "/settings"), arfVar);
            String str17 = Build.MANUFACTURER;
            String str18 = bq5.h;
            String q = tg4.q(str17.replaceAll(str18, ""), "/", Build.MODEL.replaceAll(str18, ""));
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
                str6 = zo2.k(sb4);
            } else {
                str6 = null;
            }
            if (d != null) {
                i4 = 4;
            } else {
                i4 = i2;
            }
            hd1 hd1Var = new hd1(context, new via(str13, q, replaceAll2, replaceAll3, bq5Var, str6, str16, str15, zt2.g(i4)), fcfVar, vp8Var, ng9Var, re3Var, o83Var);
            AtomicReference atomicReference = (AtomicReference) hd1Var.h;
            AtomicReference atomicReference2 = (AtomicReference) hd1Var.g;
            if (((Context) hd1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((via) hd1Var.c).f) && (b2 = hd1Var.b(i2)) != null) {
                atomicReference2.set(b2);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b2);
                onSuccessTask = Tasks.forResult(null);
                b = 0;
            } else {
                bia b3 = hd1Var.b(3);
                if (b3 != null) {
                    atomicReference2.set(b3);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b3);
                }
                o83 o83Var2 = (o83) hd1Var.f;
                Task task2 = o83Var2.h.getTask();
                synchronized (o83Var2.c) {
                    task = o83Var2.d.getTask();
                }
                b = 0;
                onSuccessTask = yv5.c(task2, task).onSuccessTask((e23) z17Var2.b, new cq4(hd1Var, z17Var2, false, (byte) 27));
            }
            onSuccessTask.addOnFailureListener(executorService, new ol4(b));
            jg4 jg4Var = (jg4) ae1Var.h;
            Context context2 = (Context) ae1Var.a;
            boolean c = zo2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", zo2.c(context2, "com.crashlytics.RequireBuildId", true));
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
                xob.c("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                return null;
            }
            String str21 = new q61().a;
            try {
                ae1Var.e = new y17("crash_marker", jg4Var, false, (byte) 17);
                ae1Var.d = new y17("initialization_marker", jg4Var, false, (byte) 17);
                z17 z17Var4 = z17Var;
                os2 os2Var = new os2(str21, jg4Var, z17Var4);
                aj2 aj2Var = new aj2(jg4Var);
                nm4 nm4Var = new nm4(new rxa[]{new arf((byte) 24)});
                ((g08) ((mc9) ae1Var.m).b).a(new ab8((byte) 21));
                ae1Var.f = new u03((Context) ae1Var.a, (bq5) ae1Var.g, (o83) ae1Var.b, (jg4) ae1Var.h, (y17) ae1Var.e, a2, os2Var, aj2Var, zga.d((Context) ae1Var.a, (bq5) ae1Var.g, (jg4) ae1Var.h, a2, aj2Var, os2Var, nm4Var, hd1Var, (nm4) ae1Var.c, (q03) ae1Var.k, (z17) ae1Var.n), (w03) ae1Var.l, (ak) ae1Var.j, (q03) ae1Var.k, (z17) ae1Var.n);
                y17 y17Var = (y17) ae1Var.d;
                boolean exists = new File((File) ((jg4) y17Var.c).c, (String) y17Var.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((e23) z17Var4.b).a.submit(new uk(ae1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                u03 u03Var = (u03) ae1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((e23) u03Var.e.b).a(new yw2(u03Var, str21, (byte) 4));
                d23 d23Var = new d23(new ng9(u03Var, (byte) 22), hd1Var, defaultUncaughtExceptionHandler, u03Var.j);
                u03Var.n = d23Var;
                Thread.setDefaultUncaughtExceptionHandler(d23Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((u03) ae1Var.f).c(str21);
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
                    ((e23) z17Var4.b).a(new v03(ae1Var, hd1Var, (byte) 0));
                }
            } catch (Exception e6) {
                Log.e(str8, "Crashlytics was not started due to an exception during initialization", e6);
                ae1Var.f = null;
            }
            pl4Var = new pl4(ae1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str8, "Error retrieving app package info.", e7);
            pl4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n = xq8.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, n, null);
            }
        }
        return pl4Var;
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
        ((pt3) obj).a((gl2) this.b);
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
        ny5 ny5Var;
        boolean z9;
        byte b;
        Drawable drawable;
        final gk3 gk3Var = (gk3) this.b;
        if (gk3Var.O == 0.0f && gk3Var.o0 == 0.0f) {
            final long j = ((mi3) view).F;
            rl3 rl3Var = gk3Var.P0;
            sw6.d0(rl3.j2(rl3Var)).P0(true);
            ny5 K = ny5.K(rl3Var, view);
            K.F.set(0, pl.M(8.0f), 0, 0);
            K.Z(lvb.c0(pl.M(12.0f), pl.M(12.0f), rl3Var.getThemedColor(lvb.d6)));
            K.d0(0.0f, pl.M(8.0f));
            rl3Var.M0 = K;
            if (bjc.C(j)) {
                wx0.APP_ERROR.a();
            } else {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                if (j == nic.h(rl3.k2(rl3Var)).e()) {
                    if (!rl3Var.R3) {
                        gk3 gk3Var2 = rl3Var.F0;
                        if (gk3Var2 != null) {
                            gk3Var2.n();
                        }
                    } else {
                        ny5 ny5Var2 = rl3Var.M0;
                        String M0 = ag6.M0(2131754377, null);
                        int i3 = lvb.F8;
                        int i4 = lvb.E8;
                        ny5Var2.a(2131232391, null, M0, null, i3, i4, new ei3(gk3Var, (byte) 1));
                        rl3Var.M0.a(2131232392, null, ag6.M0(2131754108, null), null, i3, i4, new ei3(gk3Var, (byte) 2));
                        rl3Var.M0.a(2131232399, null, ag6.M0(2131745557, null), null, i3, i4, new ei3(gk3Var, (byte) 3));
                        b = 3;
                    }
                } else {
                    final TLRPC.User X1 = rl3Var.getMessagesController().X1(Long.valueOf(j));
                    TLRPC.Chat M02 = rl3Var.getMessagesController().M0(Long.valueOf(-j));
                    String p = qv7.p(j, 0L, false);
                    boolean d0 = NotificationsCustomSettingsActivity.d0(rl3.l2(rl3Var), j);
                    boolean N3 = kh7.s1(rl3.m2(rl3Var)).N3();
                    boolean p2 = nic.h(rl3.n2(rl3Var)).p();
                    boolean K2 = kh7.s1(rl3.o2(rl3Var)).O1().K(j);
                    boolean G = kh7.s1(rl3.p2(rl3Var)).O1().G(j);
                    if (!N3 && j > 0 && !p2 && (drawable = gk3Var.getContext().getDrawable(2131232177)) != null) {
                        Drawable drawable2 = gk3Var.getContext().getDrawable(2131232389);
                        if (drawable2 != null) {
                            chat = M02;
                            jwb.x(gk3Var, drawable2, lvb.F8, rl3Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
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
                    if (i5 < 0 && rl3Var.v3().i(j)) {
                        rl3Var.M0.a(2131232391, null, ag6.M0(2131754377, null), null, lvb.F8, lvb.E8, new Runnable() {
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
                                        pl.f3(new gj3(rl3Var2, j, !rl3Var2.F3(), (byte) 0), 200L);
                                        return;
                                    case 2:
                                        rl3 rl3Var3 = gk3Var3.P0;
                                        pl.f3(new gj3(rl3Var3, j, !rl3Var3.F3(), (byte) 0), 200L);
                                        return;
                                    case 3:
                                        rl3 rl3Var4 = gk3Var3.P0;
                                        i6 = ((e) rl3Var4).currentAccount;
                                        sw6.d0(i6).R1(j2);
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
                    if (X1 != null && !X1.contact && sw6.d0(rl3.q2(rl3Var)).I(j)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ny5 ny5Var3 = rl3Var.M0;
                    if (i5 > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ny5Var3.l(2131232121, ag6.M0(2131745273, null), new Runnable() {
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
                                    pl.f3(new gj3(rl3Var2, j, !rl3Var2.F3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    rl3 rl3Var3 = gk3Var3.P0;
                                    pl.f3(new gj3(rl3Var3, j, !rl3Var3.F3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    rl3 rl3Var4 = gk3Var3.P0;
                                    i6 = ((e) rl3Var4).currentAccount;
                                    sw6.d0(i6).R1(j2);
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
                    ny5Var3.l(2131232274, ag6.M0(2131747460, null), new Runnable() {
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
                                    pl.f3(new gj3(rl3Var2, j, !rl3Var2.F3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    rl3 rl3Var3 = gk3Var3.P0;
                                    pl.f3(new gj3(rl3Var3, j, !rl3Var3.F3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    rl3 rl3Var4 = gk3Var3.P0;
                                    i6 = ((e) rl3Var4).currentAccount;
                                    sw6.d0(i6).R1(j2);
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
                        i2 = 2131747485;
                    } else {
                        i2 = 2131747473;
                    }
                    ny5Var3.l(2131232096, ag6.M0(i2, null), new Runnable() {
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
                                    pl.f3(new gj3(rl3Var2, j, !rl3Var2.F3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    rl3 rl3Var3 = gk3Var3.P0;
                                    pl.f3(new gj3(rl3Var3, j, !rl3Var3.F3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    rl3 rl3Var4 = gk3Var3.P0;
                                    i6 = ((e) rl3Var4).currentAccount;
                                    sw6.d0(i6).R1(j2);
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
                    ny5Var3.l(2131232264, ag6.M0(2131747537, null), new Runnable() {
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
                                    SharedPreferences.Editor edit = kh7.s1(i6).Z3.edit();
                                    edit.putBoolean("stories_" + str4, false).apply();
                                    rl3Var2.getNotificationsController().c0(j, 0L, true);
                                    if (user != null) {
                                        str3 = user.first_name.trim();
                                    }
                                    int indexOf = str3.indexOf(" ");
                                    if (indexOf > 0) {
                                        str3 = str3.substring(0, indexOf);
                                    }
                                    c41.b0(rl3Var2).V(Arrays.asList(user), pl.U2(ag6.a0("NotificationsStoryMutedHint", null, 2131747536, str3)), null, null).j();
                                    return;
                                default:
                                    rl3 rl3Var3 = gk3Var3.P0;
                                    i7 = ((e) rl3Var3).currentAccount;
                                    SharedPreferences.Editor edit2 = kh7.s1(i7).Z3.edit();
                                    edit2.putBoolean("stories_" + str4, true).apply();
                                    rl3Var3.getNotificationsController().c0(j, 0L, true);
                                    if (user != null) {
                                        str3 = user.first_name.trim();
                                    }
                                    int indexOf2 = str3.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        str3 = str3.substring(0, indexOf2);
                                    }
                                    c41.b0(rl3Var3).V(Arrays.asList(user), pl.U2(ag6.a0("NotificationsStoryUnmutedHint", null, 2131747533, str3)), null, null).j();
                                    return;
                            }
                        }
                    }, z5);
                    ny5Var3.H();
                    if (!d0 && i5 > 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    ny5Var3.l(2131232420, ag6.M0(2131747534, null), new Runnable() {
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
                                    SharedPreferences.Editor edit = kh7.s1(i6).Z3.edit();
                                    edit.putBoolean("stories_" + str4, false).apply();
                                    rl3Var2.getNotificationsController().c0(j, 0L, true);
                                    if (user != null) {
                                        str3 = user.first_name.trim();
                                    }
                                    int indexOf = str3.indexOf(" ");
                                    if (indexOf > 0) {
                                        str3 = str3.substring(0, indexOf);
                                    }
                                    c41.b0(rl3Var2).V(Arrays.asList(user), pl.U2(ag6.a0("NotificationsStoryMutedHint", null, 2131747536, str3)), null, null).j();
                                    return;
                                default:
                                    rl3 rl3Var3 = gk3Var3.P0;
                                    i7 = ((e) rl3Var3).currentAccount;
                                    SharedPreferences.Editor edit2 = kh7.s1(i7).Z3.edit();
                                    edit2.putBoolean("stories_" + str4, true).apply();
                                    rl3Var3.getNotificationsController().c0(j, 0L, true);
                                    if (user != null) {
                                        str3 = user.first_name.trim();
                                    }
                                    int indexOf2 = str3.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        str3 = str3.substring(0, indexOf2);
                                    }
                                    c41.b0(rl3Var3).V(Arrays.asList(user), pl.U2(ag6.a0("NotificationsStoryUnmutedHint", null, 2131747533, str3)), null, null).j();
                                    return;
                            }
                        }
                    }, z6);
                    ny5Var3.H();
                    if (!N3 && i5 > 0 && p2 && K2 && !G) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    ny5Var3.l(2131232401, ag6.M0(2131743155, null), new Runnable() {
                        @Override
                        public final void run() {
                            hvb hvbVar;
                            int i6;
                            hvb hvbVar2;
                            byte b2 = r3;
                            View view2 = view;
                            gk3 gk3Var3 = gk3Var;
                            switch (b2) {
                                case 0:
                                    rl3 rl3Var2 = gk3Var3.P0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = kh7.s1(nic.t0).O1().B;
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
                                    hvbVar = ((e) rl3Var2).resourceProvider;
                                    m9b m9bVar = new m9b(context, 0.0f, 1, hvbVar);
                                    m9bVar.k1 = new fk3(gk3Var3, view2, (byte) 1);
                                    rl3Var2.showDialog(m9bVar);
                                    return;
                                default:
                                    Context context2 = gk3Var3.getContext();
                                    rl3 rl3Var3 = gk3Var3.P0;
                                    hvbVar2 = ((e) rl3Var3).resourceProvider;
                                    m9b m9bVar2 = new m9b(context2, 0.0f, 1, hvbVar2);
                                    m9bVar2.k1 = new fk3(gk3Var3, view2, (byte) 0);
                                    rl3Var3.showDialog(m9bVar2);
                                    return;
                            }
                        }
                    }, z7);
                    ny5Var3.H();
                    if (!N3 && i5 > 0 && !p2 && K2 && !G) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    String M03 = ag6.M0(2131743155, null);
                    Runnable runnable = new Runnable() {
                        @Override
                        public final void run() {
                            hvb hvbVar;
                            int i6;
                            hvb hvbVar2;
                            byte b2 = r3;
                            View view2 = view;
                            gk3 gk3Var3 = gk3Var;
                            switch (b2) {
                                case 0:
                                    rl3 rl3Var2 = gk3Var3.P0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = kh7.s1(nic.t0).O1().B;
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
                                    hvbVar = ((e) rl3Var2).resourceProvider;
                                    m9b m9bVar = new m9b(context, 0.0f, 1, hvbVar);
                                    m9bVar.k1 = new fk3(gk3Var3, view2, (byte) 1);
                                    rl3Var2.showDialog(m9bVar);
                                    return;
                                default:
                                    Context context2 = gk3Var3.getContext();
                                    rl3 rl3Var3 = gk3Var3.P0;
                                    hvbVar2 = ((e) rl3Var3).resourceProvider;
                                    m9b m9bVar2 = new m9b(context2, 0.0f, 1, hvbVar2);
                                    m9bVar2.k1 = new fk3(gk3Var3, view2, (byte) 0);
                                    rl3Var3.showDialog(m9bVar2);
                                    return;
                            }
                        }
                    };
                    if (!z8) {
                        ny5Var = ny5Var3;
                    } else {
                        ny5Var3.a(2131232401, qo2Var, M03, null, lvb.F8, lvb.E8, runnable);
                        ny5Var = ny5Var3;
                    }
                    ny5Var.H();
                    if (!z && !rl3Var.F3()) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z10 = true;
                    ny5Var.l(2131232059, ag6.M0(2131754138, null), new Runnable() {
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
                                    pl.f3(new gj3(rl3Var2, j, !rl3Var2.F3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    rl3 rl3Var3 = gk3Var3.P0;
                                    pl.f3(new gj3(rl3Var3, j, !rl3Var3.F3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    rl3 rl3Var4 = gk3Var3.P0;
                                    i6 = ((e) rl3Var4).currentAccount;
                                    sw6.d0(i6).R1(j2);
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
                    ny5Var.H();
                    ny5Var.l(2131232417, ag6.M0(2131743510, null), new Runnable() {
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
                                    pl.f3(new gj3(rl3Var2, j, !rl3Var2.F3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    rl3 rl3Var3 = gk3Var3.P0;
                                    pl.f3(new gj3(rl3Var3, j, !rl3Var3.F3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    rl3 rl3Var4 = gk3Var3.P0;
                                    i6 = ((e) rl3Var4).currentAccount;
                                    sw6.d0(i6).R1(j2);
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
                    ny5Var.H();
                    b = 3;
                    ny5Var.l(2131232116, ag6.M0(2131744346, null), new Runnable() {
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
                                    pl.f3(new gj3(rl3Var2, j, !rl3Var2.F3(), (byte) 0), 200L);
                                    return;
                                case 2:
                                    rl3 rl3Var3 = gk3Var3.P0;
                                    pl.f3(new gj3(rl3Var3, j, !rl3Var3.F3(), (byte) 0), 200L);
                                    return;
                                case 3:
                                    rl3 rl3Var4 = gk3Var3.P0;
                                    i6 = ((e) rl3Var4).currentAccount;
                                    sw6.d0(i6).R1(j2);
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
                ny5 ny5Var4 = rl3Var.M0;
                ny5Var4.i = b;
                ny5Var4.d0(pl.M(-8.0f), pl.M(-10.0f));
                ny5Var4.c0();
                return false;
            }
        }
        return false;
    }

    @Override
    public final void d(swa swaVar, float f, float f2) {
        ((fw3) this.b).i(swaVar, f, f2);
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
    public final boolean e0(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        rfc G;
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
                    if (view instanceof w9a) {
                        ((w9a) view).c(hashSet.contains(Long.valueOf(j)), true);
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
    public final void g(float f) {
        pmc pmcVar = ((kmc) this.b).b;
        if (pmcVar.f == f) {
            return;
        }
        pmcVar.f = f;
        pmcVar.c(false);
    }

    @Override
    public final void h(m39 m39Var) {
        w03 w03Var = (w03) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        w03Var.b.set((w03) m39Var.get());
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 15:
                ((dk) obj).u((f84) obj2);
                return;
            case 16:
                ((dk) obj).onSeekStarted((ck) obj2);
                return;
            case 17:
                ((dk) obj).j((ob3) obj2);
                return;
            default:
                ((dk) obj).a((rx6) obj2);
                return;
        }
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        yv2 yv2Var = (yv2) this.b;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = ((rfc) obj).d;
        if (i == 1) {
            TLRPC.User X1 = yv2Var.getMessagesController().X1(Long.valueOf(yv2Var.I));
            if (X1 != null && yv2Var.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yv2Var.r, yv2Var.getParentActivity());
                String M0 = ag6.M0(2131751509, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = ag6.M0(2131754088, null);
                alertDialog$Builder.j(ag6.M0(2131751555, null), new e92(yv2Var, X1, (byte) 10));
                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            }
        } else if (i == 2) {
            boolean z = !yv2Var.Y;
            yv2Var.Y = z;
            ((hsb) view).setChecked(z);
        }
    }

    @Override
    public final yf9 k(int i, f9c f9cVar, int[] iArr) {
        gf3 gf3Var = (gf3) this.b;
        os5 p = rs5.p();
        for (int i2 = 0; i2 < f9cVar.a; i2++) {
            p.c(new df3(i, f9cVar, i2, gf3Var, iArr[i2]));
        }
        return p.f();
    }

    @Override
    public final void l(int i) {
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((q30) this.b).e;
        ns3 ns3Var = (ns3) dataAutoDownloadActivity.c.get(i);
        if (ns3Var == dataAutoDownloadActivity.E) {
            dataAutoDownloadActivity.e = 0;
        } else if (ns3Var == dataAutoDownloadActivity.F) {
            dataAutoDownloadActivity.e = 1;
        } else if (ns3Var == dataAutoDownloadActivity.G) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i2 = dataAutoDownloadActivity.f;
        if (i2 == 0) {
            os3.q(DataAutoDownloadActivity.i0(dataAutoDownloadActivity)).Q = dataAutoDownloadActivity.e;
        } else if (i2 == 1) {
            os3.q(DataAutoDownloadActivity.j0(dataAutoDownloadActivity)).R = dataAutoDownloadActivity.e;
        } else {
            os3.q(DataAutoDownloadActivity.k0(dataAutoDownloadActivity)).S = dataAutoDownloadActivity.e;
        }
        SharedPreferences.Editor edit = kh7.s1(DataAutoDownloadActivity.l0(dataAutoDownloadActivity)).a4.edit();
        edit.putInt(dataAutoDownloadActivity.L, dataAutoDownloadActivity.e);
        edit.commit();
        os3.q(DataAutoDownloadActivity.m0(dataAutoDownloadActivity)).g();
        for (int i3 = 0; i3 < 4; i3++) {
            ue9 L = dataAutoDownloadActivity.b.L(DataAutoDownloadActivity.b0(dataAutoDownloadActivity) + i3);
            if (L != null) {
                dataAutoDownloadActivity.a.t(L, DataAutoDownloadActivity.b0(dataAutoDownloadActivity) + i3);
            }
        }
        dataAutoDownloadActivity.J = true;
    }

    @Override
    public final void m(KeyEvent keyEvent) {
        n8 n8Var = (n8) ((g9) this.b).b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && n8Var != null && n8Var.isShowing()) {
            n8Var.d(true);
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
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
                ((l43) obj2).invoke(obj);
                return;
            case 9:
                ((l43) obj2).invoke(obj);
                return;
            case 10:
                ((l43) obj2).invoke(obj);
                return;
            default:
                ((b53) obj2).invoke(obj);
                return;
        }
    }

    @Override
    public final Object then(Task task) {
        return (Task) ((s03) this.b).call();
    }

    public dv2(ck ckVar, Object obj, byte b) {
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

    private final void i(View view, float f, float f2) {
    }

    private final void o(View view, float f, float f2) {
    }
}
