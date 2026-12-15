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
public final class ow2 implements anc, qx3, mg3, et2, Continuation, vf9, OnSuccessListener, m8, rwa, ue6, ew2, eg3, vn4, wf9, vd, zi7, e6, bs8, nq3, yz7, kza {
    public final byte a;
    public final Object b;

    public ow2(ok okVar, eh6 eh6Var, rz6 rz6Var, IOException iOException, boolean z) {
        this.a = (byte) 17;
        this.b = rz6Var;
    }

    @Override
    public final Object H(mo2 mo2Var) {
        String str;
        String str2;
        String str3;
        y37 y37Var;
        String str4;
        int i;
        int i2;
        int i3;
        Throwable th;
        mm4 mm4Var;
        String str5;
        String str6;
        int i4;
        Task task;
        byte b;
        Task onSuccessTask;
        NetworkInfo activeNetworkInfo;
        qka b2;
        String replaceAll;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i5 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        jm4 jm4Var = (jm4) mo2Var.a(jm4.class);
        sm4 sm4Var = (sm4) mo2Var.a(sm4.class);
        r28 o = mo2Var.o(q13.class);
        r28 o2 = mo2Var.o(lk.class);
        r28 o3 = mo2Var.o(en4.class);
        ExecutorService executorService = (ExecutorService) mo2Var.l(crashlyticsRegistrar.c);
        jm4Var.a();
        Context context = jm4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        y37 y37Var2 = new y37((ExecutorService) mo2Var.l(crashlyticsRegistrar.a), (ExecutorService) mo2Var.l(crashlyticsRegistrar.b));
        ?? obj = new Object();
        String str7 = ((ma0) kx8.a.b(context)).a;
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
                replaceAll = up2.k(str7);
            } else {
                replaceAll = str7.replaceAll("[^a-zA-Z0-9.]", "_");
            }
            sb.append(replaceAll);
            str2 = sb.toString();
        }
        File file = new File(filesDir, str2);
        hh4.c(file);
        obj.c = file;
        File file2 = new File(file, "open-sessions");
        hh4.c(file2);
        obj.d = file2;
        File file3 = new File(file, "reports");
        hh4.c(file3);
        obj.e = file3;
        File file4 = new File(file, "priority-reports");
        hh4.c(file4);
        obj.f = file4;
        File file5 = new File(file, "native-reports");
        hh4.c(file5);
        obj.h = file5;
        k93 k93Var = new k93(jm4Var);
        ls5 ls5Var = new ls5(context, packageName, sm4Var, k93Var);
        q13 q13Var = new q13(o);
        nk nkVar = new nk(o2);
        k13 k13Var = new k13(k93Var, obj);
        mn4 mn4Var = mn4.a;
        rja rjaVar = rja.a;
        mn4 mn4Var2 = mn4.a;
        kn4 a = mn4.a(rjaVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + rjaVar + " already registered.");
        } else {
            a.b = k13Var;
            Log.d("FirebaseSessions", "Subscriber " + rjaVar + " registered.");
            a.a.countDown();
        }
        String str8 = str;
        ne1 ne1Var = new ne1(jm4Var, ls5Var, q13Var, k93Var, new mk(nkVar), new mk(nkVar), obj, k13Var, new u89(o3, (byte) 3), y37Var2);
        y37 y37Var3 = (y37) ne1Var.n;
        jm4Var.a();
        String str9 = jm4Var.c.b;
        int e = up2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (e == 0) {
            e = up2.e(context, "com.crashlytics.android.build_id", "string");
        }
        if (e != 0) {
            str3 = context.getResources().getString(e);
        } else {
            str3 = null;
        }
        ArrayList arrayList = new ArrayList();
        int e2 = up2.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int e3 = up2.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int e4 = up2.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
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
                    y37Var3 = y37Var3;
                }
                y37Var = y37Var3;
                str4 = str9;
            } else {
                y37Var = y37Var3;
                str4 = str9;
                String format = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable(str8, 3)) {
                    Log.d(str8, format, null);
                }
            }
            i3 = 3;
            th = null;
        } else {
            y37Var = y37Var3;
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
        String j = o40.j("Mapping file ID is: ", str3);
        if (Log.isLoggable(str8, i3)) {
            Log.d(str8, j, th);
        }
        int size = arrayList.size();
        int i8 = i;
        while (i8 < size) {
            Object obj2 = arrayList.get(i8);
            i8++;
            m21 m21Var = (m21) obj2;
            String str10 = m21Var.a;
            String str11 = m21Var.b;
            String str12 = m21Var.c;
            int i9 = size;
            StringBuilder l = n4c.l("Build id for ", str10, " on ", str11, ": ");
            l.append(str12);
            String sb2 = l.toString();
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, sb2, null);
            }
            size = i9;
        }
        String str13 = str4;
        try {
            ds a2 = ds.a(context, ls5Var, str13, str3, arrayList, new vj2(context));
            String str14 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str8, 2)) {
                Log.v(str8, str14, null);
            }
            ytf ytfVar = new ytf((byte) 20);
            String str15 = a2.f;
            String str16 = a2.g;
            String d = ls5Var.d();
            cff cffVar = new cff((byte) 27);
            lv8 lv8Var = new lv8(cffVar, (byte) 14);
            ?? obj3 = new Object();
            obj3.a = new File((File) obj.c, "com.crashlytics.settings.json");
            Locale locale = Locale.US;
            pv2 pv2Var = new pv2(jo4.x("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str13, "/settings"), ytfVar);
            String str17 = Build.MANUFACTURER;
            String str18 = ls5.h;
            String p = jo4.p(str17.replaceAll(str18, ""), "/", Build.MODEL.replaceAll(str18, ""));
            String replaceAll2 = Build.VERSION.INCREMENTAL.replaceAll(str18, "");
            String replaceAll3 = Build.VERSION.RELEASE.replaceAll(str18, "");
            int e5 = up2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (e5 == 0) {
                e5 = up2.e(context, "com.crashlytics.android.build_id", "string");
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
                arrayList2 = arrayList2;
            }
            String sb4 = sb3.toString();
            if (sb4.length() > 0) {
                str6 = up2.k(sb4);
            } else {
                str6 = null;
            }
            if (d != null) {
                i4 = 4;
            } else {
                i4 = i2;
            }
            ud1 ud1Var = new ud1(context, new kla(str13, p, replaceAll2, replaceAll3, ls5Var, str6, str16, str15, zu2.e(i4)), cffVar, lv8Var, obj3, pv2Var, k93Var);
            AtomicReference atomicReference = (AtomicReference) ud1Var.h;
            AtomicReference atomicReference2 = (AtomicReference) ud1Var.g;
            if (((Context) ud1Var.a).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((kla) ud1Var.b).f) && (b2 = ud1Var.b(i2)) != null) {
                atomicReference2.set(b2);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b2);
                onSuccessTask = Tasks.forResult(null);
                b = 0;
            } else {
                qka b3 = ud1Var.b(3);
                if (b3 != null) {
                    atomicReference2.set(b3);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b3);
                }
                k93 k93Var2 = (k93) ud1Var.f;
                Task task2 = k93Var2.h.getTask();
                synchronized (k93Var2.c) {
                    task = k93Var2.d.getTask();
                }
                b = 0;
                onSuccessTask = gy5.c(task2, task).onSuccessTask((y23) y37Var2.b, new rq4(ud1Var, y37Var2, false, (byte) 25));
            }
            onSuccessTask.addOnFailureListener(executorService, new lm4(b));
            hh4 hh4Var = (hh4) ne1Var.h;
            Context context2 = (Context) ne1Var.a;
            boolean c = up2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", up2.c(context2, "com.crashlytics.RequireBuildId", true));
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
                vrb.b("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                return null;
            }
            String str21 = new d71().a;
            try {
                ne1Var.e = new x37("crash_marker", hh4Var, false, (byte) 16);
                ne1Var.d = new x37("initialization_marker", hh4Var, false, (byte) 16);
                y37 y37Var4 = y37Var;
                it2 it2Var = new it2(str21, hh4Var, y37Var4);
                vj2 vj2Var = new vj2(hh4Var);
                rq4 rq4Var = new rq4(new g0b[]{new ytf((byte) 24)});
                ((r28) ((u89) ne1Var.m).b).a(new ld8((byte) 21));
                ne1Var.f = new o13((Context) ne1Var.a, (ls5) ne1Var.g, (k93) ne1Var.b, (hh4) ne1Var.h, (x37) ne1Var.e, a2, it2Var, vj2Var, oja.d((Context) ne1Var.a, (ls5) ne1Var.g, (hh4) ne1Var.h, a2, vj2Var, it2Var, rq4Var, ud1Var, (rq4) ne1Var.c, (k13) ne1Var.k, (y37) ne1Var.n), (q13) ne1Var.l, (mk) ne1Var.j, (k13) ne1Var.k, (y37) ne1Var.n);
                x37 x37Var = (x37) ne1Var.d;
                boolean exists = new File((File) ((hh4) x37Var.c).c, (String) x37Var.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((y23) y37Var4.b).a.submit(new gl(ne1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                o13 o13Var = (o13) ne1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((y23) o13Var.e.b).a(new ty2(o13Var, str21, (byte) 3));
                x23 x23Var = new x23(new ekd(o13Var), ud1Var, defaultUncaughtExceptionHandler, o13Var.j);
                o13Var.n = x23Var;
                Thread.setDefaultUncaughtExceptionHandler(x23Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((o13) ne1Var.f).c(str21);
                }
                if (exists && (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0 || ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) != null && activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str8, 3)) {
                        Log.d(str8, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                    }
                    ne1Var.b(ud1Var);
                } else {
                    if (Log.isLoggable(str8, 3)) {
                        Log.d(str8, "Successfully configured exception handler.", null);
                    }
                    ((y23) y37Var4.b).a(new p13(ne1Var, ud1Var, (byte) 0));
                }
            } catch (Exception e6) {
                Log.e(str8, "Crashlytics was not started due to an exception during initialization", e6);
                ne1Var.f = null;
            }
            mm4Var = new mm4(ne1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str8, "Error retrieving app package info.", e7);
            mm4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n = ft8.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, n, null);
            }
        }
        return mm4Var;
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
        ((mu3) obj).a((bm2) this.b);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        ((w40) this.b).run();
        return true;
    }

    @Override
    public final boolean c(int r37, final android.view.View r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ow2.c(int, android.view.View):boolean");
    }

    @Override
    public final void d(d69 d69Var) {
        q13 q13Var = (q13) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        q13Var.b.set((q13) d69Var.get());
    }

    @Override
    public final void e(fza fzaVar, float f, float f2) {
        ((cx3) this.b).i(fzaVar, f, f2);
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
    public final void g(float f, float f2, int i, View view) {
        kic G;
        Object obj;
        long j;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 5:
                c43 c43Var = (c43) obj2;
                HashSet hashSet = c43Var.S1;
                if (!c43Var.T1 && (G = c43Var.U1.G(i - 1)) != null && (obj = G.H) != null) {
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
                    if (view instanceof fca) {
                        ((fca) view).c(hashSet.contains(Long.valueOf(j)), true);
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
    public final void h(float f) {
        mpc mpcVar = ((hpc) this.b).b;
        if (mpcVar.f == f) {
            return;
        }
        mpcVar.f = f;
        mpcVar.c(false);
    }

    @Override
    public final void i(Canvas canvas, float f, Rect rect, Paint paint) {
        ((hm3) this.b).S(canvas, f, rect, paint);
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 14:
                ((pk) obj).u((d94) obj2);
                return;
            case 15:
                ((pk) obj).onSeekStarted((ok) obj2);
                return;
            case 16:
                ((pk) obj).i((kc3) obj2);
                return;
            default:
                ((pk) obj).a((rz6) obj2);
                return;
        }
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        tw2 tw2Var = (tw2) this.b;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = ((kic) obj).d;
        if (i == 1) {
            TLRPC.User X1 = tw2Var.getMessagesController().X1(Long.valueOf(tw2Var.I));
            if (X1 != null && tw2Var.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tw2Var.r, tw2Var.getParentActivity());
                String M0 = ki6.M0(2131751511, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = ki6.M0(2131754088, null);
                alertDialog$Builder.j(ki6.M0(2131751557, null), new l92(tw2Var, X1, (byte) 10));
                alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            }
        } else if (i == 2) {
            boolean z = !tw2Var.Y;
            tw2Var.Y = z;
            ((evb) view).setChecked(z);
        }
    }

    @Override
    public final void k(int i) {
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((t82) this.b).e;
        kt3 kt3Var = (kt3) dataAutoDownloadActivity.c.get(i);
        if (kt3Var == dataAutoDownloadActivity.E) {
            dataAutoDownloadActivity.e = 0;
        } else if (kt3Var == dataAutoDownloadActivity.F) {
            dataAutoDownloadActivity.e = 1;
        } else if (kt3Var == dataAutoDownloadActivity.G) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i2 = dataAutoDownloadActivity.f;
        if (i2 == 0) {
            lt3.q(DataAutoDownloadActivity.j0(dataAutoDownloadActivity)).Q = dataAutoDownloadActivity.e;
        } else if (i2 == 1) {
            lt3.q(DataAutoDownloadActivity.k0(dataAutoDownloadActivity)).R = dataAutoDownloadActivity.e;
        } else {
            lt3.q(DataAutoDownloadActivity.l0(dataAutoDownloadActivity)).S = dataAutoDownloadActivity.e;
        }
        SharedPreferences.Editor edit = oj7.s1(DataAutoDownloadActivity.m0(dataAutoDownloadActivity)).a4.edit();
        edit.putInt(dataAutoDownloadActivity.L, dataAutoDownloadActivity.e);
        edit.commit();
        lt3.q(DataAutoDownloadActivity.n0(dataAutoDownloadActivity)).g();
        for (int i3 = 0; i3 < 4; i3++) {
            hh9 M = dataAutoDownloadActivity.b.M(DataAutoDownloadActivity.c0(dataAutoDownloadActivity) + i3);
            if (M != null) {
                dataAutoDownloadActivity.a.t(M, DataAutoDownloadActivity.c0(dataAutoDownloadActivity) + i3);
            }
        }
        dataAutoDownloadActivity.J = true;
    }

    @Override
    public final void l(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        o8 o8Var = (o8) ((i9) this.b).b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && o8Var != null && o8Var.isShowing()) {
            o8Var.d(true);
        }
    }

    @Override
    public final void o(de deVar, int i) {
        ((bh2) this.b).run();
    }

    @Override
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 6:
                ((f43) obj2).invoke(obj);
                return;
            case 7:
                ((g53) obj2).invoke(obj);
                return;
            case 8:
                ((g53) obj2).invoke(obj);
                return;
            case 9:
                ((g53) obj2).invoke(obj);
                return;
            default:
                ((x53) obj2).invoke(obj);
                return;
        }
    }

    @Override
    public final li9 q(int i, dcc dccVar, int[] iArr) {
        cg3 cg3Var = (cg3) this.b;
        yu5 p = bv5.p();
        for (int i2 = 0; i2 < dccVar.a; i2++) {
            p.c(new zf3(i, dccVar, i2, cg3Var, iArr[i2]));
        }
        return p.f();
    }

    @Override
    public final rdd r1(View view, rdd rddVar) {
        du3 du3Var = (du3) this.b;
        du3Var.e = rddVar;
        xw5 I0 = bm.I0(rddVar, false);
        xw5 I02 = bm.I0(rddVar, true);
        if (!du3Var.f.equals(I0) || !du3Var.h.equals(I02)) {
            bm.m = I0.b;
            bm.n = I0.d;
            du3Var.f = I0;
            du3Var.h = I02;
            du3Var.requestLayout();
        }
        int childCount = du3Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = du3Var.getChildAt(i);
            if ((childAt instanceof ActionBarLayout) || childAt.getTag() == null) {
                vrc.b(childAt, rddVar);
            }
        }
        du3Var.invalidate();
        return rdd.b;
    }

    @Override
    public final Object then(Task task) {
        return (Task) ((m13) this.b).call();
    }

    @Override
    public final boolean z(View view) {
        byte b = this.a;
        return false;
    }

    public ow2(ok okVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public ow2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void p() {
    }

    private final void m(View view, float f, float f2) {
    }

    private final void r(View view, float f, float f2) {
    }
}
