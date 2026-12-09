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
public final class nv2 implements elc, bx3, ag3, ts2, Continuation, we9, OnSuccessListener, m8, jva, ud6, uv2, sf3, fn4, xe9, vd, ji7, e6, fr8, yp3, gz7 {
    public final byte a;
    public final Object b;

    public nv2(ok okVar, eg6 eg6Var, cz6 cz6Var, IOException iOException, boolean z) {
        this.a = (byte) 18;
        this.b = cz6Var;
    }

    @Override
    public final void Q(View view, float f, float f2) {
        byte b = this.a;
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
        ((xt3) obj).a((pl2) this.b);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        ((v40) this.b).run();
        return true;
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        sgc G;
        Object obj;
        long j;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 6:
                r33 r33Var = (r33) obj2;
                HashSet hashSet = r33Var.S1;
                if (!r33Var.T1 && (G = r33Var.U1.G(i - 1)) != null && (obj = G.H) != null) {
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
                    if (view instanceof cba) {
                        ((cba) view).c(hashSet.contains(Long.valueOf(j)), true);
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
    public final boolean d(int r37, final android.view.View r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nv2.d(int, android.view.View):boolean");
    }

    @Override
    public final void e(g59 g59Var) {
        g13 g13Var = (g13) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        g13Var.b.set((g13) g59Var.get());
    }

    @Override
    public final Object e0(ao2 ao2Var) {
        String str;
        String str2;
        String str3;
        j37 j37Var;
        String str4;
        int i;
        int i2;
        int i3;
        Throwable th;
        vl4 vl4Var;
        String str5;
        String str6;
        int i4;
        Task task;
        byte b;
        Task onSuccessTask;
        NetworkInfo activeNetworkInfo;
        hja b2;
        String replaceAll;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i5 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        sl4 sl4Var = (sl4) ao2Var.a(sl4.class);
        bm4 bm4Var = (bm4) ao2Var.a(bm4.class);
        s18 l = ao2Var.l(g13.class);
        s18 l2 = ao2Var.l(lk.class);
        s18 l3 = ao2Var.l(nm4.class);
        ExecutorService executorService = (ExecutorService) ao2Var.f(crashlyticsRegistrar.c);
        sl4Var.a();
        Context context = sl4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        j37 j37Var2 = new j37((ExecutorService) ao2Var.f(crashlyticsRegistrar.a), (ExecutorService) ao2Var.f(crashlyticsRegistrar.b));
        ?? obj = new Object();
        String str7 = ((la0) ow8.a.b(context)).a;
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
                replaceAll = ip2.k(str7);
            } else {
                replaceAll = str7.replaceAll("[^a-zA-Z0-9.]", "_");
            }
            sb.append(replaceAll);
            str2 = sb.toString();
        }
        File file = new File(filesDir, str2);
        rg4.c(file);
        obj.c = file;
        File file2 = new File(file, "open-sessions");
        rg4.c(file2);
        obj.d = file2;
        File file3 = new File(file, "reports");
        rg4.c(file3);
        obj.e = file3;
        File file4 = new File(file, "priority-reports");
        rg4.c(file4);
        obj.f = file4;
        File file5 = new File(file, "native-reports");
        rg4.c(file5);
        obj.h = file5;
        y83 y83Var = new y83(sl4Var);
        mr5 mr5Var = new mr5(context, packageName, bm4Var, y83Var);
        g13 g13Var = new g13(l);
        nk nkVar = new nk(l2);
        a13 a13Var = new a13(y83Var, obj);
        wm4 wm4Var = wm4.a;
        iia iiaVar = iia.a;
        wm4 wm4Var2 = wm4.a;
        um4 a = wm4.a(iiaVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + iiaVar + " already registered.");
        } else {
            a.b = a13Var;
            Log.d("FirebaseSessions", "Subscriber " + iiaVar + " registered.");
            a.a.countDown();
        }
        String str8 = str;
        ke1 ke1Var = new ke1(sl4Var, mr5Var, g13Var, y83Var, new mk(nkVar), new mk(nkVar), obj, a13Var, new cv4(l3), j37Var2);
        j37 j37Var3 = (j37) ke1Var.n;
        sl4Var.a();
        String str9 = sl4Var.c.b;
        int e = ip2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (e == 0) {
            e = ip2.e(context, "com.crashlytics.android.build_id", "string");
        }
        if (e != 0) {
            str3 = context.getResources().getString(e);
        } else {
            str3 = null;
        }
        ArrayList arrayList = new ArrayList();
        int e2 = ip2.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int e3 = ip2.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int e4 = ip2.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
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
                    arrayList.add(new m21(stringArray[i7], stringArray2[i7], stringArray3[i7]));
                    i6 = i7 + 1;
                    str9 = str9;
                    j37Var3 = j37Var3;
                }
                j37Var = j37Var3;
                str4 = str9;
            } else {
                j37Var = j37Var3;
                str4 = str9;
                String format = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable(str8, 3)) {
                    Log.d(str8, format, null);
                }
            }
            i3 = 3;
            th = null;
        } else {
            j37Var = j37Var3;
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
        String i8 = k10.i("Mapping file ID is: ", str3);
        if (Log.isLoggable(str8, i3)) {
            Log.d(str8, i8, th);
        }
        int size = arrayList.size();
        int i9 = i;
        while (i9 < size) {
            Object obj2 = arrayList.get(i9);
            i9++;
            m21 m21Var = (m21) obj2;
            String str10 = m21Var.a;
            String str11 = m21Var.b;
            String str12 = m21Var.c;
            int i10 = size;
            StringBuilder l4 = kwb.l("Build id for ", str10, " on ", str11, ": ");
            l4.append(str12);
            String sb2 = l4.toString();
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, sb2, null);
            }
            size = i10;
        }
        String str13 = str4;
        try {
            cs a2 = cs.a(context, mr5Var, str13, str3, arrayList, new jj2(context));
            String str14 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str8, 2)) {
                Log.v(str8, str14, null);
            }
            zrf zrfVar = new zrf((byte) 20);
            String str15 = a2.f;
            String str16 = a2.g;
            String d = mr5Var.d();
            edf edfVar = new edf((byte) 27);
            sm9 sm9Var = new sm9(edfVar, (byte) 8);
            a55 a55Var = new a55((rg4) obj);
            Locale locale = Locale.US;
            cf3 cf3Var = new cf3(bh4.y("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str13, "/settings"), zrfVar);
            String str17 = Build.MANUFACTURER;
            String str18 = mr5.h;
            String p = bh4.p(str17.replaceAll(str18, ""), "/", Build.MODEL.replaceAll(str18, ""));
            String replaceAll2 = Build.VERSION.INCREMENTAL.replaceAll(str18, "");
            String replaceAll3 = Build.VERSION.RELEASE.replaceAll(str18, "");
            int e5 = ip2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (e5 == 0) {
                e5 = ip2.e(context, "com.crashlytics.android.build_id", "string");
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
                str6 = ip2.k(sb4);
            } else {
                str6 = null;
            }
            if (d != null) {
                i4 = 4;
            } else {
                i4 = i2;
            }
            rd1 rd1Var = new rd1(context, new bka(str13, p, replaceAll2, replaceAll3, mr5Var, str6, str16, str15, lu2.f(i4)), edfVar, sm9Var, a55Var, cf3Var, y83Var);
            AtomicReference atomicReference = (AtomicReference) rd1Var.h;
            AtomicReference atomicReference2 = (AtomicReference) rd1Var.g;
            if (((Context) rd1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((bka) rd1Var.c).f) && (b2 = rd1Var.b(i2)) != null) {
                atomicReference2.set(b2);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b2);
                onSuccessTask = Tasks.forResult(null);
                b = 0;
            } else {
                hja b3 = rd1Var.b(3);
                if (b3 != null) {
                    atomicReference2.set(b3);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b3);
                }
                y83 y83Var2 = (y83) rd1Var.f;
                Task task2 = y83Var2.h.getTask();
                synchronized (y83Var2.c) {
                    task = y83Var2.d.getTask();
                }
                b = 0;
                onSuccessTask = hx5.c(task2, task).onSuccessTask((o23) j37Var2.b, new dq4(rd1Var, j37Var2, false, (byte) 25));
            }
            onSuccessTask.addOnFailureListener(executorService, new ul4(b));
            rg4 rg4Var = (rg4) ke1Var.h;
            Context context2 = (Context) ke1Var.a;
            boolean c = ip2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", ip2.c(context2, "com.crashlytics.RequireBuildId", true));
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
                bqb.d("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                return null;
            }
            String str21 = new a71().a;
            try {
                ke1Var.e = new i37("crash_marker", rg4Var, false, (byte) 16);
                ke1Var.d = new i37("initialization_marker", rg4Var, false, (byte) 16);
                j37 j37Var4 = j37Var;
                xs2 xs2Var = new xs2(str21, rg4Var, j37Var4);
                jj2 jj2Var = new jj2(rg4Var);
                dq4 dq4Var = new dq4(new wya[]{new zrf((byte) 24)});
                ((s18) ((cv4) ke1Var.m).a).a(new mc8((byte) 20));
                ke1Var.f = new e13((Context) ke1Var.a, (mr5) ke1Var.g, (y83) ke1Var.b, (rg4) ke1Var.h, (i37) ke1Var.e, a2, xs2Var, jj2Var, fia.d((Context) ke1Var.a, (mr5) ke1Var.g, (rg4) ke1Var.h, a2, jj2Var, xs2Var, dq4Var, rd1Var, (dq4) ke1Var.c, (a13) ke1Var.k, (j37) ke1Var.n), (g13) ke1Var.l, (mk) ke1Var.j, (a13) ke1Var.k, (j37) ke1Var.n);
                i37 i37Var = (i37) ke1Var.d;
                boolean exists = new File((File) ((rg4) i37Var.c).c, (String) i37Var.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((o23) j37Var4.b).a.submit(new gl(ke1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                e13 e13Var = (e13) ke1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((o23) e13Var.e.b).a(new ix2(e13Var, str21, (byte) 5));
                n23 n23Var = new n23(new a55(e13Var, (byte) 19), rd1Var, defaultUncaughtExceptionHandler, e13Var.j);
                e13Var.n = n23Var;
                Thread.setDefaultUncaughtExceptionHandler(n23Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((e13) ke1Var.f).c(str21);
                }
                if (exists && (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0 || ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) != null && activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str8, 3)) {
                        Log.d(str8, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                    }
                    ke1Var.b(rd1Var);
                } else {
                    if (Log.isLoggable(str8, 3)) {
                        Log.d(str8, "Successfully configured exception handler.", null);
                    }
                    ((o23) j37Var4.b).a(new f13(ke1Var, rd1Var, (byte) 0));
                }
            } catch (Exception e6) {
                Log.e(str8, "Crashlytics was not started due to an exception during initialization", e6);
                ke1Var.f = null;
            }
            vl4Var = new vl4(ke1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str8, "Error retrieving app package info.", e7);
            vl4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n = js8.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, n, null);
            }
        }
        return vl4Var;
    }

    @Override
    public final void f() {
        ContactsWidgetConfigActivity contactsWidgetConfigActivity = (ContactsWidgetConfigActivity) this.b;
        int i = ContactsWidgetConfigActivity.G;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", contactsWidgetConfigActivity.F);
        contactsWidgetConfigActivity.setResult(-1, intent);
        contactsWidgetConfigActivity.finish();
    }

    @Override
    public final sbd f0(View view, sbd sbdVar) {
        ot3 ot3Var = (ot3) this.b;
        ot3Var.e = sbdVar;
        yv5 I0 = bm.I0(sbdVar, false);
        yv5 I02 = bm.I0(sbdVar, true);
        if (!ot3Var.f.equals(I0) || !ot3Var.h.equals(I02)) {
            bm.m = I0.b;
            bm.n = I0.d;
            ot3Var.f = I0;
            ot3Var.h = I02;
            ot3Var.requestLayout();
        }
        int childCount = ot3Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ot3Var.getChildAt(i);
            if ((childAt instanceof ActionBarLayout) || childAt.getTag() == null) {
                aqc.b(childAt, sbdVar);
            }
        }
        ot3Var.invalidate();
        return sbd.b;
    }

    @Override
    public final void g(float f) {
        snc sncVar = ((nnc) this.b).b;
        if (sncVar.f == f) {
            return;
        }
        sncVar.f = f;
        sncVar.c(false);
    }

    @Override
    public final void h(KeyEvent keyEvent) {
        o8 o8Var = (o8) ((h9) this.b).b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && o8Var != null && o8Var.isShowing()) {
            o8Var.d(true);
        }
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        iw2 iw2Var = (iw2) this.b;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = ((sgc) obj).d;
        if (i == 1) {
            TLRPC.User X1 = iw2Var.getMessagesController().X1(Long.valueOf(iw2Var.I));
            if (X1 != null && iw2Var.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iw2Var.r, iw2Var.getParentActivity());
                String M0 = kh6.M0(2131751510, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = kh6.M0(2131754088, null);
                alertDialog$Builder.j(kh6.M0(2131751556, null), new n92(iw2Var, X1, (byte) 10));
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            }
        } else if (i == 2) {
            boolean z = !iw2Var.Y;
            iw2Var.Y = z;
            ((ktb) view).setChecked(z);
        }
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 15:
                ((pk) obj).u((n84) obj2);
                return;
            case 16:
                ((pk) obj).onSeekStarted((ok) obj2);
                return;
            case 17:
                ((pk) obj).j((yb3) obj2);
                return;
            default:
                ((pk) obj).a((cz6) obj2);
                return;
        }
    }

    @Override
    public final mh9 j(int i, fac facVar, int[] iArr) {
        qf3 qf3Var = (qf3) this.b;
        zt5 p = cu5.p();
        for (int i2 = 0; i2 < facVar.a; i2++) {
            p.c(new nf3(i, facVar, i2, qf3Var, iArr[i2]));
        }
        return p.f();
    }

    @Override
    public final void k(int i) {
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((a40) this.b).e;
        vs3 vs3Var = (vs3) dataAutoDownloadActivity.c.get(i);
        if (vs3Var == dataAutoDownloadActivity.E) {
            dataAutoDownloadActivity.e = 0;
        } else if (vs3Var == dataAutoDownloadActivity.F) {
            dataAutoDownloadActivity.e = 1;
        } else if (vs3Var == dataAutoDownloadActivity.G) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i2 = dataAutoDownloadActivity.f;
        if (i2 == 0) {
            ws3.q(DataAutoDownloadActivity.i0(dataAutoDownloadActivity)).Q = dataAutoDownloadActivity.e;
        } else if (i2 == 1) {
            ws3.q(DataAutoDownloadActivity.j0(dataAutoDownloadActivity)).R = dataAutoDownloadActivity.e;
        } else {
            ws3.q(DataAutoDownloadActivity.k0(dataAutoDownloadActivity)).S = dataAutoDownloadActivity.e;
        }
        SharedPreferences.Editor edit = xi7.s1(DataAutoDownloadActivity.l0(dataAutoDownloadActivity)).a4.edit();
        edit.putInt(dataAutoDownloadActivity.L, dataAutoDownloadActivity.e);
        edit.commit();
        ws3.q(DataAutoDownloadActivity.m0(dataAutoDownloadActivity)).g();
        for (int i3 = 0; i3 < 4; i3++) {
            ig9 L = dataAutoDownloadActivity.b.L(DataAutoDownloadActivity.b0(dataAutoDownloadActivity) + i3);
            if (L != null) {
                dataAutoDownloadActivity.a.t(L, DataAutoDownloadActivity.b0(dataAutoDownloadActivity) + i3);
            }
        }
        dataAutoDownloadActivity.J = true;
    }

    @Override
    public final void l(Canvas canvas, float f, Rect rect, Paint paint) {
        ((ul3) this.b).S(canvas, f, rect, paint);
    }

    @Override
    public final void m(de deVar, int i) {
        ((tg2) this.b).run();
    }

    @Override
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                ((u33) obj2).invoke(obj);
                return;
            case 8:
                ((u43) obj2).invoke(obj);
                return;
            case 9:
                ((u43) obj2).invoke(obj);
                return;
            case 10:
                ((u43) obj2).invoke(obj);
                return;
            default:
                ((l53) obj2).invoke(obj);
                return;
        }
    }

    @Override
    public final boolean p0(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final Object then(Task task) {
        return (Task) ((c13) this.b).call();
    }

    public nv2(ok okVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public nv2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void n() {
    }

    private final void o(View view, float f, float f2) {
    }

    private final void p(View view, float f, float f2) {
    }
}
