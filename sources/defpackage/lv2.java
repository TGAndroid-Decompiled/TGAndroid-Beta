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
public final class lv2 implements vkc, zw3, zf3, ss2, Continuation, ne9, OnSuccessListener, m8, dva, td6, sv2, rf3, en4, oe9, ud, wh7, e6, vq8, xp3, ty7 {
    public final byte a;
    public final Object b;

    public lv2(nk nkVar, dg6 dg6Var, qy6 qy6Var, IOException iOException, boolean z) {
        this.a = (byte) 18;
        this.b = qy6Var;
    }

    @Override
    public final kbd F0(View view, kbd kbdVar) {
        mt3 mt3Var = (mt3) this.b;
        mt3Var.e = kbdVar;
        xv5 I0 = am.I0(kbdVar, false);
        xv5 I02 = am.I0(kbdVar, true);
        if (!mt3Var.f.equals(I0) || !mt3Var.h.equals(I02)) {
            am.m = I0.b;
            am.n = I0.d;
            mt3Var.f = I0;
            mt3Var.h = I02;
            mt3Var.requestLayout();
        }
        int childCount = mt3Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = mt3Var.getChildAt(i);
            if ((childAt instanceof ActionBarLayout) || childAt.getTag() == null) {
                qpc.b(childAt, kbdVar);
            }
        }
        mt3Var.invalidate();
        return kbd.b;
    }

    @Override
    public final void O(View view, float f, float f2) {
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
        ((vt3) obj).a((pl2) this.b);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        ((v40) this.b).run();
        return true;
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        ggc G;
        Object obj;
        long j;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 6:
                p33 p33Var = (p33) obj2;
                HashSet hashSet = p33Var.S1;
                if (!p33Var.T1 && (G = p33Var.U1.G(i - 1)) != null && (obj = G.H) != null) {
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
                    if (view instanceof vaa) {
                        ((vaa) view).c(hashSet.contains(Long.valueOf(j)), true);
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
    public final boolean d(int r37, final android.view.View r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lv2.d(int, android.view.View):boolean");
    }

    @Override
    public final Object d0(ao2 ao2Var) {
        String str;
        String str2;
        String str3;
        x27 x27Var;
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
        aja b2;
        String replaceAll;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i5 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        sl4 sl4Var = (sl4) ao2Var.a(sl4.class);
        bm4 bm4Var = (bm4) ao2Var.a(bm4.class);
        h18 l = ao2Var.l(e13.class);
        h18 l2 = ao2Var.l(kk.class);
        h18 l3 = ao2Var.l(nm4.class);
        ExecutorService executorService = (ExecutorService) ao2Var.f(crashlyticsRegistrar.c);
        sl4Var.a();
        Context context = sl4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        x27 x27Var2 = new x27((ExecutorService) ao2Var.f(crashlyticsRegistrar.a), (ExecutorService) ao2Var.f(crashlyticsRegistrar.b));
        ?? obj = new Object();
        String str7 = ((la0) fw8.a.b(context)).a;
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
        qg4.c(file);
        obj.c = file;
        File file2 = new File(file, "open-sessions");
        qg4.c(file2);
        obj.d = file2;
        File file3 = new File(file, "reports");
        qg4.c(file3);
        obj.e = file3;
        File file4 = new File(file, "priority-reports");
        qg4.c(file4);
        obj.f = file4;
        File file5 = new File(file, "native-reports");
        qg4.c(file5);
        obj.h = file5;
        w83 w83Var = new w83(sl4Var);
        lr5 lr5Var = new lr5(context, packageName, bm4Var, w83Var);
        e13 e13Var = new e13(l);
        mk mkVar = new mk(l2);
        x03 x03Var = new x03(w83Var, obj);
        vm4 vm4Var = vm4.a;
        aia aiaVar = aia.a;
        vm4 vm4Var2 = vm4.a;
        tm4 a = vm4.a(aiaVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + aiaVar + " already registered.");
        } else {
            a.b = x03Var;
            Log.d("FirebaseSessions", "Subscriber " + aiaVar + " registered.");
            a.a.countDown();
        }
        String str8 = str;
        je1 je1Var = new je1(sl4Var, lr5Var, e13Var, w83Var, new lk(mkVar), new lk(mkVar), obj, x03Var, new av4(l3), x27Var2);
        x27 x27Var3 = (x27) je1Var.n;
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
                    x27Var3 = x27Var3;
                }
                x27Var = x27Var3;
                str4 = str9;
            } else {
                x27Var = x27Var3;
                str4 = str9;
                String format = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable(str8, 3)) {
                    Log.d(str8, format, null);
                }
            }
            i3 = 3;
            th = null;
        } else {
            x27Var = x27Var3;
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
        String i8 = j10.i("Mapping file ID is: ", str3);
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
            StringBuilder l4 = gwb.l("Build id for ", str10, " on ", str11, ": ");
            l4.append(str12);
            String sb2 = l4.toString();
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, sb2, null);
            }
            size = i10;
        }
        String str13 = str4;
        try {
            cs a2 = cs.a(context, lr5Var, str13, str3, arrayList, new jj2(context));
            String str14 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str8, 2)) {
                Log.v(str8, str14, null);
            }
            rrf rrfVar = new rrf((byte) 20);
            String str15 = a2.f;
            String str16 = a2.g;
            String d = lr5Var.d();
            wcf wcfVar = new wcf((byte) 27);
            q79 q79Var = new q79(wcfVar, (byte) 12);
            no6 no6Var = new no6((qg4) obj);
            Locale locale = Locale.US;
            af3 af3Var = new af3(ah4.y("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str13, "/settings"), rrfVar);
            String str17 = Build.MANUFACTURER;
            String str18 = lr5.h;
            String p = ah4.p(str17.replaceAll(str18, ""), "/", Build.MODEL.replaceAll(str18, ""));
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
            rd1 rd1Var = new rd1(context, new uja(str13, p, replaceAll2, replaceAll3, lr5Var, str6, str16, str15, ku2.f(i4)), wcfVar, q79Var, no6Var, af3Var, w83Var);
            AtomicReference atomicReference = (AtomicReference) rd1Var.h;
            AtomicReference atomicReference2 = (AtomicReference) rd1Var.g;
            if (((Context) rd1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((uja) rd1Var.c).f) && (b2 = rd1Var.b(i2)) != null) {
                atomicReference2.set(b2);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b2);
                onSuccessTask = Tasks.forResult(null);
                b = 0;
            } else {
                aja b3 = rd1Var.b(3);
                if (b3 != null) {
                    atomicReference2.set(b3);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b3);
                }
                w83 w83Var2 = (w83) rd1Var.f;
                Task task2 = w83Var2.h.getTask();
                synchronized (w83Var2.c) {
                    task = w83Var2.d.getTask();
                }
                b = 0;
                onSuccessTask = fx5.c(task2, task).onSuccessTask((m23) x27Var2.b, new bq4(rd1Var, x27Var2, false, (byte) 25));
            }
            onSuccessTask.addOnFailureListener(executorService, new ul4(b));
            qg4 qg4Var = (qg4) je1Var.h;
            Context context2 = (Context) je1Var.a;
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
                xpb.d("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                return null;
            }
            String str21 = new a71().a;
            try {
                je1Var.e = new w27("crash_marker", qg4Var, false, (byte) 16);
                je1Var.d = new w27("initialization_marker", qg4Var, false, (byte) 16);
                x27 x27Var4 = x27Var;
                ws2 ws2Var = new ws2(str21, qg4Var, x27Var4);
                jj2 jj2Var = new jj2(qg4Var);
                bq4 bq4Var = new bq4(new qya[]{new rrf((byte) 24)});
                ((h18) ((av4) je1Var.m).a).a(new dc8((byte) 20));
                je1Var.f = new b13((Context) je1Var.a, (lr5) je1Var.g, (w83) je1Var.b, (qg4) je1Var.h, (w27) je1Var.e, a2, ws2Var, jj2Var, xha.d((Context) je1Var.a, (lr5) je1Var.g, (qg4) je1Var.h, a2, jj2Var, ws2Var, bq4Var, rd1Var, (bq4) je1Var.c, (x03) je1Var.k, (x27) je1Var.n), (e13) je1Var.l, (lk) je1Var.j, (x03) je1Var.k, (x27) je1Var.n);
                w27 w27Var = (w27) je1Var.d;
                boolean exists = new File((File) ((qg4) w27Var.c).c, (String) w27Var.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((m23) x27Var4.b).a.submit(new fl(je1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                b13 b13Var = (b13) je1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((m23) b13Var.e.b).a(new gx2(b13Var, str21, (byte) 5));
                l23 l23Var = new l23(new no6(b13Var), rd1Var, defaultUncaughtExceptionHandler, b13Var.j);
                b13Var.n = l23Var;
                Thread.setDefaultUncaughtExceptionHandler(l23Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((b13) je1Var.f).c(str21);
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
                    ((m23) x27Var4.b).a(new c13(je1Var, rd1Var, (byte) 0));
                }
            } catch (Exception e6) {
                Log.e(str8, "Crashlytics was not started due to an exception during initialization", e6);
                je1Var.f = null;
            }
            vl4Var = new vl4(je1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str8, "Error retrieving app package info.", e7);
            vl4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n = zr8.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, n, null);
            }
        }
        return vl4Var;
    }

    @Override
    public final void e(v49 v49Var) {
        e13 e13Var = (e13) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        e13Var.b.set((e13) v49Var.get());
    }

    @Override
    public final dh9 f(int i, z9c z9cVar, int[] iArr) {
        pf3 pf3Var = (pf3) this.b;
        yt5 p = bu5.p();
        for (int i2 = 0; i2 < z9cVar.a; i2++) {
            p.c(new mf3(i, z9cVar, i2, pf3Var, iArr[i2]));
        }
        return p.f();
    }

    @Override
    public final void g(float f) {
        hnc hncVar = ((cnc) this.b).b;
        if (hncVar.f == f) {
            return;
        }
        hncVar.f = f;
        hncVar.c(false);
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
        gw2 gw2Var = (gw2) this.b;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = ((ggc) obj).d;
        if (i == 1) {
            TLRPC.User X1 = gw2Var.getMessagesController().X1(Long.valueOf(gw2Var.I));
            if (X1 != null && gw2Var.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gw2Var.r, gw2Var.getParentActivity());
                String M0 = jh6.M0(2131751511, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                ceVar.U = jh6.M0(2131754088, null);
                alertDialog$Builder.j(jh6.M0(2131751557, null), new l92(gw2Var, X1, (byte) 10));
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            }
        } else if (i == 2) {
            boolean z = !gw2Var.Y;
            gw2Var.Y = z;
            ((ftb) view).setChecked(z);
        }
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 15:
                ((ok) obj).u((m84) obj2);
                return;
            case 16:
                ((ok) obj).onSeekStarted((nk) obj2);
                return;
            case 17:
                ((ok) obj).j((wb3) obj2);
                return;
            default:
                ((ok) obj).a((qy6) obj2);
                return;
        }
    }

    @Override
    public final void j(Canvas canvas, float f, Rect rect, Paint paint) {
        ((tl3) this.b).S(canvas, f, rect, paint);
    }

    @Override
    public final void k(int i) {
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((t82) this.b).e;
        ts3 ts3Var = (ts3) dataAutoDownloadActivity.c.get(i);
        if (ts3Var == dataAutoDownloadActivity.E) {
            dataAutoDownloadActivity.e = 0;
        } else if (ts3Var == dataAutoDownloadActivity.F) {
            dataAutoDownloadActivity.e = 1;
        } else if (ts3Var == dataAutoDownloadActivity.G) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i2 = dataAutoDownloadActivity.f;
        if (i2 == 0) {
            us3.q(DataAutoDownloadActivity.j0(dataAutoDownloadActivity)).Q = dataAutoDownloadActivity.e;
        } else if (i2 == 1) {
            us3.q(DataAutoDownloadActivity.k0(dataAutoDownloadActivity)).R = dataAutoDownloadActivity.e;
        } else {
            us3.q(DataAutoDownloadActivity.l0(dataAutoDownloadActivity)).S = dataAutoDownloadActivity.e;
        }
        SharedPreferences.Editor edit = li7.s1(DataAutoDownloadActivity.m0(dataAutoDownloadActivity)).a4.edit();
        edit.putInt(dataAutoDownloadActivity.L, dataAutoDownloadActivity.e);
        edit.commit();
        us3.q(DataAutoDownloadActivity.n0(dataAutoDownloadActivity)).g();
        for (int i3 = 0; i3 < 4; i3++) {
            zf9 L = dataAutoDownloadActivity.b.L(DataAutoDownloadActivity.c0(dataAutoDownloadActivity) + i3);
            if (L != null) {
                dataAutoDownloadActivity.a.t(L, DataAutoDownloadActivity.c0(dataAutoDownloadActivity) + i3);
            }
        }
        dataAutoDownloadActivity.J = true;
    }

    @Override
    public final void l() {
        ContactsWidgetConfigActivity contactsWidgetConfigActivity = (ContactsWidgetConfigActivity) this.b;
        int i = ContactsWidgetConfigActivity.G;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", contactsWidgetConfigActivity.F);
        contactsWidgetConfigActivity.setResult(-1, intent);
        contactsWidgetConfigActivity.finish();
    }

    @Override
    public final boolean o0(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                ((s33) obj2).invoke(obj);
                return;
            case 8:
                ((s43) obj2).invoke(obj);
                return;
            case 9:
                ((s43) obj2).invoke(obj);
                return;
            case 10:
                ((s43) obj2).invoke(obj);
                return;
            default:
                ((j53) obj2).invoke(obj);
                return;
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
        ((sg2) this.b).run();
    }

    @Override
    public final Object then(Task task) {
        return (Task) ((z03) this.b).call();
    }

    public lv2(nk nkVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public lv2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void n() {
    }

    private final void m(View view, float f, float f2) {
    }

    private final void o(View view, float f, float f2) {
    }
}
