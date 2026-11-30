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
public final class qt2 implements efc, wu3, zd3, cr2, Continuation, a99, OnSuccessListener, k8, lpa, e96, xt2, rd3, tk4, b99, ed, od7, fl8, zn3, it7, dsa {
    public final byte a;
    public final Object b;

    public qt2(tj tjVar, nb6 nb6Var, nu6 nu6Var, IOException iOException, boolean z) {
        this.a = (byte) 18;
        this.b = nu6Var;
    }

    @Override
    public final boolean C(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final i5d S(View view, i5d i5dVar) {
        nr3 nr3Var = (nr3) this.b;
        nr3Var.e = i5dVar;
        lr5 I0 = gl.I0(i5dVar, false);
        lr5 I02 = gl.I0(i5dVar, true);
        if (!nr3Var.f.equals(I0) || !nr3Var.h.equals(I02)) {
            gl.m = I0.b;
            gl.n = I0.d;
            nr3Var.f = I0;
            nr3Var.h = I02;
            nr3Var.requestLayout();
        }
        int childCount = nr3Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = nr3Var.getChildAt(i);
            if ((childAt instanceof ActionBarLayout) || childAt.getTag() == null) {
                zjc.b(childAt, i5dVar);
            }
        }
        nr3Var.invalidate();
        return i5d.b;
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
        ((wr3) obj).a((zj2) this.b);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        ((n30) this.b).run();
        return true;
    }

    @Override
    public final Object b0(jm2 jm2Var) {
        String str;
        String str2;
        String str3;
        vy6 vy6Var;
        String str4;
        int i;
        int i2;
        int i3;
        Throwable th;
        ij4 ij4Var;
        String str5;
        String str6;
        int i4;
        Task task;
        Task onSuccessTask;
        NetworkInfo activeNetworkInfo;
        uda b;
        String replaceAll;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i5 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        gj4 gj4Var = (gj4) jm2Var.a(gj4.class);
        oj4 oj4Var = (oj4) jm2Var.a(oj4.class);
        wv7 m = jm2Var.m(jz2.class);
        wv7 m2 = jm2Var.m(qj.class);
        wv7 m3 = jm2Var.m(bk4.class);
        ExecutorService executorService = (ExecutorService) jm2Var.g(crashlyticsRegistrar.c);
        gj4Var.a();
        Context context = gj4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        vy6 vy6Var2 = new vy6((ExecutorService) jm2Var.g(crashlyticsRegistrar.a), (ExecutorService) jm2Var.g(crashlyticsRegistrar.b));
        ?? obj = new Object();
        String str7 = ((d90) tq8.a.b(context)).a;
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
                replaceAll = sn2.k(str7);
            } else {
                replaceAll = str7.replaceAll("[^a-zA-Z0-9.]", "_");
            }
            sb.append(replaceAll);
            str2 = sb.toString();
        }
        File file = new File(filesDir, str2);
        ce4.c(file);
        obj.c = file;
        File file2 = new File(file, "open-sessions");
        ce4.c(file2);
        obj.d = file2;
        File file3 = new File(file, "reports");
        ce4.c(file3);
        obj.e = file3;
        File file4 = new File(file, "priority-reports");
        ce4.c(file4);
        obj.f = file4;
        File file5 = new File(file, "native-reports");
        ce4.c(file5);
        obj.g = file5;
        y63 y63Var = new y63(gj4Var);
        xm5 xm5Var = new xm5(context, packageName, oj4Var, y63Var);
        jz2 jz2Var = new jz2(m);
        sj sjVar = new sj(m2);
        cz2 cz2Var = new cz2(y63Var, obj);
        kk4 kk4Var = kk4.a;
        vca vcaVar = vca.a;
        kk4 kk4Var2 = kk4.a;
        ik4 a = kk4.a(vcaVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + vcaVar + " already registered.");
        } else {
            a.b = cz2Var;
            Log.d("FirebaseSessions", "Subscriber " + vcaVar + " registered.");
            a.a.countDown();
        }
        String str8 = str;
        bd1 bd1Var = new bd1(gj4Var, xm5Var, jz2Var, y63Var, new rj(sjVar), new rj(sjVar), obj, cz2Var, new us8(m3, (byte) 5), vy6Var2);
        vy6 vy6Var3 = (vy6) bd1Var.n;
        gj4Var.a();
        String str9 = gj4Var.c.b;
        int e = sn2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (e == 0) {
            e = sn2.e(context, "com.crashlytics.android.build_id", "string");
        }
        if (e != 0) {
            str3 = context.getResources().getString(e);
        } else {
            str3 = null;
        }
        ArrayList arrayList = new ArrayList();
        int e2 = sn2.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int e3 = sn2.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int e4 = sn2.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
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
                    vy6Var3 = vy6Var3;
                }
                vy6Var = vy6Var3;
                str4 = str9;
            } else {
                vy6Var = vy6Var3;
                str4 = str9;
                String format = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable(str8, 3)) {
                    Log.d(str8, format, null);
                }
            }
            i3 = 3;
            th = null;
        } else {
            vy6Var = vy6Var3;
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
            StringBuilder l = mqb.l("Build id for ", str10, " on ", str11, ": ");
            l.append(str12);
            String sb2 = l.toString();
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, sb2, null);
            }
            size = i10;
        }
        String str13 = str4;
        try {
            dr a2 = dr.a(context, xm5Var, str13, str3, arrayList, new uy6(context, (byte) 21));
            String str14 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str8, 2)) {
                Log.v(str8, str14, null);
            }
            new rlf((byte) 20);
            String str15 = a2.f;
            String str16 = a2.g;
            String d = xm5Var.d();
            w6f w6fVar = new w6f((byte) 27);
            gh9 gh9Var = new gh9(w6fVar, (byte) 8);
            wj6 wj6Var = new wj6((ce4) obj);
            Locale locale = Locale.US;
            String y = me4.y("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str13, "/settings");
            ?? obj3 = new Object();
            obj3.a = y;
            String str17 = Build.MANUFACTURER;
            String str18 = xm5.h;
            String p = me4.p(str17.replaceAll(str18, ""), "/", Build.MODEL.replaceAll(str18, ""));
            String replaceAll2 = Build.VERSION.INCREMENTAL.replaceAll(str18, "");
            String replaceAll3 = Build.VERSION.RELEASE.replaceAll(str18, "");
            int e5 = sn2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (e5 == 0) {
                e5 = sn2.e(context, "com.crashlytics.android.build_id", "string");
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
                str15 = str15;
            }
            String str20 = str15;
            String sb4 = sb3.toString();
            if (sb4.length() > 0) {
                str6 = sn2.k(sb4);
            } else {
                str6 = null;
            }
            if (d != null) {
                i4 = 4;
            } else {
                i4 = i2;
            }
            v09 v09Var = new v09(context, new oea(str13, p, replaceAll2, replaceAll3, xm5Var, str6, str16, str20, ks2.h(i4)), w6fVar, gh9Var, wj6Var, obj3, y63Var);
            AtomicReference atomicReference = (AtomicReference) v09Var.h;
            AtomicReference atomicReference2 = v09Var.a;
            if (((Context) v09Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((oea) v09Var.c).f) && (b = v09Var.b(i2)) != null) {
                atomicReference2.set(b);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b);
                onSuccessTask = Tasks.forResult(null);
            } else {
                uda b2 = v09Var.b(3);
                if (b2 != null) {
                    atomicReference2.set(b2);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b2);
                }
                y63 y63Var2 = (y63) v09Var.g;
                Task task2 = y63Var2.h.getTask();
                synchronized (y63Var2.c) {
                    task = y63Var2.d.getTask();
                }
                onSuccessTask = us5.c(task2, task).onSuccessTask((r03) vy6Var2.b, new rn4(v09Var, vy6Var2, false, (byte) 28));
            }
            onSuccessTask.addOnFailureListener(executorService, new bv3((byte) 28));
            ce4 ce4Var = (ce4) bd1Var.h;
            Context context2 = (Context) bd1Var.a;
            boolean c = sn2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", sn2.c(context2, "com.crashlytics.RequireBuildId", true));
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
                wtb.i("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                return null;
            }
            String str22 = new s51().a;
            try {
                bd1Var.e = new th2("crash_marker", ce4Var, (byte) 18);
                bd1Var.d = new th2("initialization_marker", ce4Var, (byte) 18);
                vy6 vy6Var4 = vy6Var;
                ce4 ce4Var2 = new ce4(str22, ce4Var, vy6Var4);
                th2 th2Var = new th2(ce4Var);
                vn4 vn4Var = new vn4(new ysa[]{new rlf((byte) 24)});
                ((wv7) ((us8) bd1Var.m).b).a(new q09((byte) 6));
                bd1Var.f = new hz2((Context) bd1Var.a, (xm5) bd1Var.g, (y63) bd1Var.b, (ce4) bd1Var.h, (th2) bd1Var.e, a2, ce4Var2, th2Var, sca.d((Context) bd1Var.a, (xm5) bd1Var.g, (ce4) bd1Var.h, a2, th2Var, ce4Var2, vn4Var, v09Var, (vn4) bd1Var.c, (cz2) bd1Var.k, (vy6) bd1Var.n), (jz2) bd1Var.l, (rj) bd1Var.j, (cz2) bd1Var.k, (vy6) bd1Var.n);
                th2 th2Var2 = (th2) bd1Var.d;
                boolean exists = new File((File) ((ce4) th2Var2.c).c, (String) th2Var2.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((r03) vy6Var4.b).a.submit(new lk(bd1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                hz2 hz2Var = (hz2) bd1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((r03) hz2Var.e.b).a(new kv2(hz2Var, str22, (byte) 5));
                q03 q03Var = new q03(new kp9(hz2Var, (byte) 22), v09Var, defaultUncaughtExceptionHandler, hz2Var.j);
                hz2Var.n = q03Var;
                Thread.setDefaultUncaughtExceptionHandler(q03Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((hz2) bd1Var.f).c(str22);
                }
                if (exists && (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0 || ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) != null && activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str8, 3)) {
                        Log.d(str8, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                    }
                    bd1Var.b(v09Var);
                } else {
                    if (Log.isLoggable(str8, 3)) {
                        Log.d(str8, "Successfully configured exception handler.", null);
                    }
                    ((r03) vy6Var4.b).a(new iz2(bd1Var, v09Var, (byte) 0));
                }
            } catch (Exception e6) {
                Log.e(str8, "Crashlytics was not started due to an exception during initialization", e6);
                bd1Var.f = null;
            }
            ij4Var = new ij4(bd1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str8, "Error retrieving app package info.", e7);
            ij4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n = km8.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, n, null);
            }
        }
        return ij4Var;
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
        tac G;
        Object obj;
        long j;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 6:
                s13 s13Var = (s13) obj2;
                HashSet hashSet = s13Var.W1;
                if (!s13Var.X1 && (G = s13Var.Y1.G(i - 1)) != null && (obj = G.H) != null) {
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
                    if (view instanceof p5a) {
                        ((p5a) view).c(hashSet.contains(Long.valueOf(j)), true);
                        return;
                    }
                    return;
                }
                return;
            default:
                ((DataAutoDownloadActivity) obj2).o0(f, i, view);
                return;
        }
    }

    @Override
    public final boolean e(int r37, final android.view.View r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qt2.e(int, android.view.View):boolean");
    }

    @Override
    public final rb9 f(int i, k4c k4cVar, int[] iArr) {
        pd3 pd3Var = (pd3) this.b;
        lp5 p = op5.p();
        for (int i2 = 0; i2 < k4cVar.a; i2++) {
            p.c(new md3(i, k4cVar, i2, pd3Var, iArr[i2]));
        }
        return p.f();
    }

    @Override
    public final void g(bz8 bz8Var) {
        jz2 jz2Var = (jz2) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        jz2Var.b.set((jz2) bz8Var.get());
    }

    @Override
    public final void h(float f) {
        qhc qhcVar = ((lhc) this.b).b;
        if (qhcVar.f == f) {
            return;
        }
        qhcVar.f = f;
        qhcVar.c(false);
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        lu2 lu2Var = (lu2) this.b;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = ((tac) obj).d;
        if (i == 1) {
            TLRPC.User X1 = lu2Var.getMessagesController().X1(Long.valueOf(lu2Var.I));
            if (X1 != null && lu2Var.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, lu2Var.r, lu2Var.getParentActivity());
                String M0 = sc6.M0(2131751509, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = sc6.M0(2131754088, null);
                alertDialog$Builder.j(sc6.M0(2131751555, null), new w72(lu2Var, X1, (byte) 10));
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            }
        } else if (i == 2) {
            boolean z = !lu2Var.Y;
            lu2Var.Y = z;
            ((lnb) view).setChecked(z);
        }
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 15:
                ((uj) obj).u((n64) obj2);
                return;
            case 16:
                ((uj) obj).onSeekStarted((tj) obj2);
                return;
            case 17:
                ((uj) obj).j((y93) obj2);
                return;
            default:
                ((uj) obj).i((nu6) obj2);
                return;
        }
    }

    @Override
    public final void k(zra zraVar, float f, float f2) {
        ((lu3) this.b).i(zraVar, f, f2);
    }

    @Override
    public final void l(int i) {
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((s20) this.b).e;
        uq3 uq3Var = (uq3) dataAutoDownloadActivity.c.get(i);
        if (uq3Var == dataAutoDownloadActivity.E) {
            dataAutoDownloadActivity.e = 0;
        } else if (uq3Var == dataAutoDownloadActivity.F) {
            dataAutoDownloadActivity.e = 1;
        } else if (uq3Var == dataAutoDownloadActivity.G) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i2 = dataAutoDownloadActivity.f;
        if (i2 == 0) {
            vq3.q(DataAutoDownloadActivity.g0(dataAutoDownloadActivity)).Q = dataAutoDownloadActivity.e;
        } else if (i2 == 1) {
            vq3.q(DataAutoDownloadActivity.h0(dataAutoDownloadActivity)).R = dataAutoDownloadActivity.e;
        } else {
            vq3.q(DataAutoDownloadActivity.i0(dataAutoDownloadActivity)).S = dataAutoDownloadActivity.e;
        }
        SharedPreferences.Editor edit = ce7.s1(DataAutoDownloadActivity.j0(dataAutoDownloadActivity)).Y3.edit();
        edit.putInt(dataAutoDownloadActivity.L, dataAutoDownloadActivity.e);
        edit.commit();
        vq3.q(DataAutoDownloadActivity.k0(dataAutoDownloadActivity)).g();
        for (int i3 = 0; i3 < 4; i3++) {
            na9 L = dataAutoDownloadActivity.b.L(DataAutoDownloadActivity.Z(dataAutoDownloadActivity) + i3);
            if (L != null) {
                dataAutoDownloadActivity.a.t(L, DataAutoDownloadActivity.Z(dataAutoDownloadActivity) + i3);
            }
        }
        dataAutoDownloadActivity.J = true;
    }

    @Override
    public final void m() {
        ContactsWidgetConfigActivity contactsWidgetConfigActivity = (ContactsWidgetConfigActivity) this.b;
        int i = ContactsWidgetConfigActivity.G;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", contactsWidgetConfigActivity.F);
        contactsWidgetConfigActivity.setResult(-1, intent);
        contactsWidgetConfigActivity.finish();
    }

    @Override
    public final void o(KeyEvent keyEvent) {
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
                ((v13) obj2).invoke(obj);
                return;
            case 8:
                ((v23) obj2).invoke(obj);
                return;
            case 9:
                ((v23) obj2).invoke(obj);
                return;
            case 10:
                ((v23) obj2).invoke(obj);
                return;
            default:
                ((l33) obj2).invoke(obj);
                return;
        }
    }

    @Override
    public final Object then(Task task) {
        return (Task) ((fz2) this.b).call();
    }

    @Override
    public final void u(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void w(hd hdVar, int i) {
        ((df2) this.b).run();
    }

    public qt2(tj tjVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public qt2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void n() {
    }

    private final void c(View view, float f, float f2) {
    }

    private final void j(View view, float f, float f2) {
    }
}
