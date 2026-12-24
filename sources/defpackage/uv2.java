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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ContactsWidgetConfigActivity;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
public final class uv2 implements aqc, rx3, jg3, ct2, Continuation, qh9, OnSuccessListener, m8, qya, gf6, cw2, bg3, sn4, rh9, vd, bk7, e6, rt8, qq3, l18 {
    public final byte a;
    public final Object b;

    public uv2(ok okVar, qh6 qh6Var, t07 t07Var, IOException iOException, boolean z) {
        this.a = (byte) 18;
        this.b = t07Var;
    }

    @Override
    public final Object K(ko2 ko2Var) {
        String str;
        String str2;
        String str3;
        b57 b57Var;
        String str4;
        int i;
        int i2;
        int i3;
        Throwable th;
        fm4 fm4Var;
        String str5;
        String str6;
        int i4;
        Task task;
        Task onSuccessTask;
        NetworkInfo activeNetworkInfo;
        nma b;
        String replaceAll;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i5 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        dm4 dm4Var = (dm4) ko2Var.b(dm4.class);
        lm4 lm4Var = (lm4) ko2Var.b(lm4.class);
        d48 o = ko2Var.o(o13.class);
        d48 o2 = ko2Var.o(lk.class);
        d48 o3 = ko2Var.o(ym4.class);
        ExecutorService executorService = (ExecutorService) ko2Var.j(crashlyticsRegistrar.c);
        dm4Var.a();
        Context context = dm4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        b57 b57Var2 = new b57((ExecutorService) ko2Var.j(crashlyticsRegistrar.a), (ExecutorService) ko2Var.j(crashlyticsRegistrar.b));
        ?? obj = new Object();
        String str7 = ((ma0) az8.a.b(context)).a;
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
                replaceAll = sp2.k(str7);
            } else {
                replaceAll = str7.replaceAll("[^a-zA-Z0-9.]", "_");
            }
            sb.append(replaceAll);
            str2 = sb.toString();
        }
        File file = new File(filesDir, str2);
        eh4.c(file);
        obj.c = file;
        File file2 = new File(file, "open-sessions");
        eh4.c(file2);
        obj.d = file2;
        File file3 = new File(file, "reports");
        eh4.c(file3);
        obj.e = file3;
        File file4 = new File(file, "priority-reports");
        eh4.c(file4);
        obj.f = file4;
        File file5 = new File(file, "native-reports");
        eh4.c(file5);
        obj.h = file5;
        f93 f93Var = new f93(dm4Var);
        ws5 ws5Var = new ws5(context, packageName, lm4Var, f93Var);
        o13 o13Var = new o13(o);
        nk nkVar = new nk(o2);
        h13 h13Var = new h13(f93Var, obj);
        in4 in4Var = in4.a;
        ola olaVar = ola.a;
        in4 in4Var2 = in4.a;
        gn4 a = in4.a(olaVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + olaVar + " already registered.");
        } else {
            a.b = h13Var;
            Log.d("FirebaseSessions", "Subscriber " + olaVar + " registered.");
            a.a.countDown();
        }
        String str8 = str;
        je1 je1Var = new je1(dm4Var, ws5Var, o13Var, f93Var, new mk(nkVar), new mk(nkVar), obj, h13Var, new k59(o3, (byte) 4), b57Var2);
        b57 b57Var3 = (b57) je1Var.n;
        dm4Var.a();
        String str9 = dm4Var.c.b;
        int e = sp2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (e == 0) {
            e = sp2.e(context, "com.crashlytics.android.build_id", "string");
        }
        if (e != 0) {
            str3 = context.getResources().getString(e);
        } else {
            str3 = null;
        }
        ArrayList arrayList = new ArrayList();
        int e2 = sp2.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int e3 = sp2.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int e4 = sp2.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (e2 != 0 && e3 != 0 && e4 != 0) {
            i = 2;
            String[] stringArray = context.getResources().getStringArray(e2);
            String[] stringArray2 = context.getResources().getStringArray(e3);
            String[] stringArray3 = context.getResources().getStringArray(e4);
            i2 = 1;
            if (stringArray.length == stringArray3.length && stringArray2.length == stringArray3.length) {
                int i6 = 0;
                while (i6 < stringArray3.length) {
                    int i7 = i6;
                    arrayList.add(new j21(stringArray[i7], stringArray2[i7], stringArray3[i7]));
                    i6 = i7 + 1;
                    str9 = str9;
                    b57Var3 = b57Var3;
                }
                b57Var = b57Var3;
                str4 = str9;
            } else {
                b57Var = b57Var3;
                str4 = str9;
                String format = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable(str8, 3)) {
                    Log.d(str8, format, null);
                }
            }
            i3 = 3;
            th = null;
        } else {
            b57Var = b57Var3;
            str4 = str9;
            i = 2;
            i2 = 1;
            i3 = 3;
            String format2 = String.format("Could not find resources: %d %d %d", Integer.valueOf(e2), Integer.valueOf(e3), Integer.valueOf(e4));
            th = null;
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, format2, null);
            }
        }
        String j = o40.j("Mapping file ID is: ", str3);
        if (Log.isLoggable(str8, i3)) {
            Log.d(str8, j, th);
        }
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj2 = arrayList.get(i8);
            i8++;
            j21 j21Var = (j21) obj2;
            String str10 = j21Var.a;
            String str11 = j21Var.b;
            String str12 = j21Var.c;
            int i9 = size;
            StringBuilder l = m0c.l("Build id for ", str10, " on ", str11, ": ");
            l.append(str12);
            String sb2 = l.toString();
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, sb2, null);
            }
            size = i9;
        }
        int i10 = i;
        String str13 = str4;
        try {
            ds a2 = ds.a(context, ws5Var, str13, str3, arrayList, new a57((byte) 21, (Object) context, false));
            String str14 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str8, i10)) {
                Log.v(str8, str14, null);
            }
            gxf gxfVar = new gxf((byte) 20);
            String str15 = a2.f;
            String str16 = a2.g;
            String d = ws5Var.d();
            lif lifVar = new lif((byte) 27);
            hm8 hm8Var = new hm8(lifVar, (byte) 17);
            cq6 cq6Var = new cq6((eh4) obj);
            Locale locale = Locale.US;
            kf3 kf3Var = new kf3(ho4.x("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str13, "/settings"), gxfVar);
            String str17 = Build.MANUFACTURER;
            String str18 = ws5.h;
            String p = ho4.p(str17.replaceAll(str18, ""), "/", Build.MODEL.replaceAll(str18, ""));
            String replaceAll2 = Build.VERSION.INCREMENTAL.replaceAll(str18, "");
            String replaceAll3 = Build.VERSION.RELEASE.replaceAll(str18, "");
            int e5 = sp2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (e5 == 0) {
                e5 = sp2.e(context, "com.crashlytics.android.build_id", "string");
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
                str6 = sp2.k(sb4);
            } else {
                str6 = null;
            }
            if (d != null) {
                i4 = 4;
            } else {
                i4 = i2;
            }
            rd1 rd1Var = new rd1(context, new jna(str13, p, replaceAll2, replaceAll3, ws5Var, str6, str16, str15, xu2.e(i4)), lifVar, hm8Var, cq6Var, kf3Var, f93Var);
            AtomicReference atomicReference = (AtomicReference) rd1Var.h;
            AtomicReference atomicReference2 = (AtomicReference) rd1Var.g;
            if (((Context) rd1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((jna) rd1Var.c).f) && (b = rd1Var.b(i2)) != null) {
                atomicReference2.set(b);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b);
                onSuccessTask = Tasks.forResult(null);
            } else {
                nma b2 = rd1Var.b(3);
                if (b2 != null) {
                    atomicReference2.set(b2);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b2);
                }
                f93 f93Var2 = (f93) rd1Var.f;
                Task task2 = f93Var2.h.getTask();
                synchronized (f93Var2.c) {
                    task = f93Var2.d.getTask();
                }
                onSuccessTask = ry5.c(task2, task).onSuccessTask((w23) b57Var2.b, new xq4(rd1Var, b57Var2, false, (byte) 27));
            }
            onSuccessTask.addOnFailureListener(executorService, new xu3((byte) 29));
            eh4 eh4Var = (eh4) je1Var.h;
            Context context2 = (Context) je1Var.a;
            boolean c = sp2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", sp2.c(context2, "com.crashlytics.RequireBuildId", true));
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
                cub.b("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                return null;
            }
            String str21 = new a71().a;
            try {
                je1Var.e = new vj2("crash_marker", eh4Var, (byte) 18);
                je1Var.d = new vj2("initialization_marker", eh4Var, (byte) 18);
                b57 b57Var4 = b57Var;
                eh4 eh4Var2 = new eh4(str21, eh4Var, b57Var4);
                vj2 vj2Var = new vj2(eh4Var);
                fn4 fn4Var = new fn4(new c2b[]{new gxf((byte) 24)});
                ((d48) ((k59) je1Var.m).b).a(new ze8((byte) 21));
                je1Var.f = new l13((Context) je1Var.a, (ws5) je1Var.g, (f93) je1Var.b, (eh4) je1Var.h, (vj2) je1Var.e, a2, eh4Var2, vj2Var, lla.d((Context) je1Var.a, (ws5) je1Var.g, (eh4) je1Var.h, a2, vj2Var, eh4Var2, fn4Var, rd1Var, (fn4) je1Var.c, (h13) je1Var.k, (b57) je1Var.n), (o13) je1Var.l, (mk) je1Var.j, (h13) je1Var.k, (b57) je1Var.n);
                vj2 vj2Var2 = (vj2) je1Var.d;
                boolean exists = new File((File) ((eh4) vj2Var2.c).c, (String) vj2Var2.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((w23) b57Var4.b).a.submit(new gl(je1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                l13 l13Var = (l13) je1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((w23) l13Var.e.b).a(new qy2(l13Var, str21, (byte) 3));
                v23 v23Var = new v23(new vx9(l13Var, (byte) 26), rd1Var, defaultUncaughtExceptionHandler, l13Var.j);
                l13Var.n = v23Var;
                Thread.setDefaultUncaughtExceptionHandler(v23Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((l13) je1Var.f).c(str21);
                }
                if (exists && (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0 || ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) != null && activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str8, 3)) {
                        Log.d(str8, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                    }
                    je1Var.b(rd1Var);
                } else {
                    if (Log.isLoggable(str8, 3)) {
                        Log.d(str8, "Successfully configured exception handler.", null);
                    }
                    ((w23) b57Var4.b).a(new m13(je1Var, rd1Var, (byte) 0));
                }
            } catch (Exception e6) {
                Log.e(str8, "Crashlytics was not started due to an exception during initialization", e6);
                je1Var.f = null;
            }
            fm4Var = new fm4(je1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str8, "Error retrieving app package info.", e7);
            fm4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n = vu8.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, n, null);
            }
        }
        return fm4Var;
    }

    @Override
    public final bhd N1(View view, bhd bhdVar) {
        gu3 gu3Var = (gu3) this.b;
        gu3Var.e = bhdVar;
        hx5 J0 = bm.J0(bhdVar, false);
        hx5 J02 = bm.J0(bhdVar, true);
        if (!gu3Var.f.equals(J0) || !gu3Var.h.equals(J02)) {
            bm.m = J0.b;
            bm.n = J0.d;
            gu3Var.f = J0;
            gu3Var.h = J02;
            gu3Var.requestLayout();
        }
        int childCount = gu3Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = gu3Var.getChildAt(i);
            if ((childAt instanceof ActionBarLayout) || childAt.getTag() == null) {
                cvc.b(childAt, bhdVar);
            }
        }
        gu3Var.invalidate();
        return bhd.b;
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
        ((nu3) obj).a((bm2) this.b);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        ((w40) this.b).run();
        return true;
    }

    @Override
    public final void c(Canvas canvas, float f, Rect rect, Paint paint) {
        ((hm3) this.b).S(canvas, f, rect, paint);
    }

    @Override
    public final void d() {
        ContactsWidgetConfigActivity contactsWidgetConfigActivity = (ContactsWidgetConfigActivity) this.b;
        int i = ContactsWidgetConfigActivity.G;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", contactsWidgetConfigActivity.F);
        contactsWidgetConfigActivity.setResult(-1, intent);
        contactsWidgetConfigActivity.finish();
    }

    @Override
    public final boolean e(int r37, final android.view.View r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uv2.e(int, android.view.View):boolean");
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        ykc G;
        Object obj;
        long j;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 6:
                y33 y33Var = (y33) obj2;
                HashSet hashSet = y33Var.S1;
                if (!y33Var.T1 && (G = y33Var.U1.G(i - 1)) != null && (obj = G.H) != null) {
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
                    if (view instanceof aea) {
                        ((aea) view).c(hashSet.contains(Long.valueOf(j)), true);
                        return;
                    }
                    return;
                }
                return;
            default:
                ((DataAutoDownloadActivity) obj2).r0(f, i, view);
                return;
        }
    }

    @Override
    public final void g(x79 x79Var) {
        o13 o13Var = (o13) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        o13Var.b.set((o13) x79Var.get());
    }

    @Override
    public final void h(float f) {
        rsc rscVar = ((msc) this.b).b;
        if (rscVar.f == f) {
            return;
        }
        rscVar.f = f;
        rscVar.c(false);
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 15:
                ((pk) obj).u((a94) obj2);
                return;
            case 16:
                ((pk) obj).onSeekStarted((ok) obj2);
                return;
            case 17:
                ((pk) obj).j((fc3) obj2);
                return;
            default:
                ((pk) obj).a((t07) obj2);
                return;
        }
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        qw2 qw2Var = (qw2) this.b;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = ((ykc) obj).d;
        if (i == 1) {
            TLRPC.User Z1 = qw2Var.getMessagesController().Z1(Long.valueOf(qw2Var.I));
            if (Z1 != null && qw2Var.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qw2Var.r, qw2Var.getParentActivity());
                String M0 = wi6.M0(2131751508, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = wi6.M0(2131754088, null);
                alertDialog$Builder.j(wi6.M0(2131751554, null), new g92(qw2Var, Z1, (byte) 10));
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            }
        } else if (i == 2) {
            boolean z = !qw2Var.Y;
            qw2Var.Y = z;
            ((kxb) view).setChecked(z);
        }
    }

    @Override
    public final gk9 k(int i, sec secVar, int[] iArr) {
        zf3 zf3Var = (zf3) this.b;
        iv5 p = lv5.p();
        for (int i2 = 0; i2 < secVar.a; i2++) {
            p.c(new wf3(i, secVar, i2, zf3Var, iArr[i2]));
        }
        return p.f();
    }

    @Override
    public final void l(int i) {
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((o82) this.b).e;
        nt3 nt3Var = (nt3) dataAutoDownloadActivity.c.get(i);
        if (nt3Var == dataAutoDownloadActivity.E) {
            dataAutoDownloadActivity.e = 0;
        } else if (nt3Var == dataAutoDownloadActivity.F) {
            dataAutoDownloadActivity.e = 1;
        } else if (nt3Var == dataAutoDownloadActivity.G) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i2 = dataAutoDownloadActivity.f;
        if (i2 == 0) {
            ot3.q(DataAutoDownloadActivity.i0(dataAutoDownloadActivity)).Q = dataAutoDownloadActivity.e;
        } else if (i2 == 1) {
            ot3.q(DataAutoDownloadActivity.j0(dataAutoDownloadActivity)).R = dataAutoDownloadActivity.e;
        } else {
            ot3.q(DataAutoDownloadActivity.k0(dataAutoDownloadActivity)).S = dataAutoDownloadActivity.e;
        }
        SharedPreferences.Editor edit = pk7.u1(DataAutoDownloadActivity.l0(dataAutoDownloadActivity)).a4.edit();
        edit.putInt(dataAutoDownloadActivity.L, dataAutoDownloadActivity.e);
        edit.commit();
        ot3.q(DataAutoDownloadActivity.m0(dataAutoDownloadActivity)).g();
        for (int i3 = 0; i3 < 4; i3++) {
            cj9 N = dataAutoDownloadActivity.b.N(DataAutoDownloadActivity.b0(dataAutoDownloadActivity) + i3);
            if (N != null) {
                dataAutoDownloadActivity.a.t(N, DataAutoDownloadActivity.b0(dataAutoDownloadActivity) + i3);
            }
        }
        dataAutoDownloadActivity.J = true;
    }

    @Override
    public final void m(KeyEvent keyEvent) {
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
            case 7:
                ((b43) obj2).invoke(obj);
                return;
            case 8:
                ((c53) obj2).invoke(obj);
                return;
            case 9:
                ((c53) obj2).invoke(obj);
                return;
            case 10:
                ((c53) obj2).invoke(obj);
                return;
            default:
                ((s53) obj2).invoke(obj);
                return;
        }
    }

    @Override
    public final void s(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final Object then(Task task) {
        return (Task) ((j13) this.b).call();
    }

    @Override
    public final void u(de deVar, int i) {
        ((bh2) this.b).run();
    }

    @Override
    public final boolean v(View view) {
        byte b = this.a;
        return false;
    }

    public uv2(ok okVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public uv2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void p() {
    }

    private final void i(View view, float f, float f2) {
    }

    private final void n(View view, float f, float f2) {
    }
}
