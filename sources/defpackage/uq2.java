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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.q;
import org.telegram.ui.ContactsWidgetConfigActivity;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
public final class uq2 implements o7, axc, i14, dk3, kv2, Continuation, jn9, OnSuccessListener, m8, l5b, fl6, ly2, mzc, rs4, kn9, we, op7, e6, gz8, gu3 {
    public final byte a;
    public final Object b;

    public uq2(pl plVar, on6 on6Var, h67 h67Var, IOException iOException, boolean z) {
        this.a = (byte) 19;
        this.b = h67Var;
    }

    @Override
    public final boolean G(View view) {
        byte b = this.a;
        return false;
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
        ((gy3) obj).a((f6g) this.b);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        ((g60) this.b).run();
        return true;
    }

    @Override
    public final void c(jzc jzcVar) {
        rw7 rw7Var = (rw7) ((mo4) this.b).b;
        rw7Var.e.execute(new wq7(rw7Var, jzcVar, (byte) 14));
    }

    @Override
    public final boolean d(int r37, final android.view.View r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uq2.d(int, android.view.View):boolean");
    }

    @Override
    public final void e() {
        ContactsWidgetConfigActivity contactsWidgetConfigActivity = (ContactsWidgetConfigActivity) this.b;
        int i = ContactsWidgetConfigActivity.J;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", contactsWidgetConfigActivity.I);
        contactsWidgetConfigActivity.setResult(-1, intent);
        contactsWidgetConfigActivity.finish();
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        yrc G;
        Object obj;
        long j;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                h63 h63Var = (h63) obj2;
                HashSet hashSet = h63Var.V1;
                if (!h63Var.W1 && (G = h63Var.X1.G(i - 1)) != null && (obj = G.H) != null) {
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
                    if (view instanceof qka) {
                        ((qka) view).c(hashSet.contains(Long.valueOf(j)), true);
                        return;
                    }
                    return;
                }
                return;
            default:
                ((DataAutoDownloadActivity) obj2).y0(f, i, view);
                return;
        }
    }

    @Override
    public final void g(float f) {
        yzc yzcVar = ((tzc) this.b).b;
        if (yzcVar.f == f) {
            return;
        }
        yzcVar.f = f;
        yzcVar.c(false);
    }

    @Override
    public final void h(int i) {
        yq2 yq2Var = ((q) this.b).a;
        boolean z = true;
        if (i != 1 && i != 2) {
            if (i == 3) {
                yq2Var.b();
                return;
            }
            return;
        }
        if (i != 2) {
            z = false;
        }
        yq2Var.a(z);
    }

    @Override
    public final void i(Canvas canvas, float f, Rect rect, Paint paint) {
        ((xp3) this.b).S(canvas, f, rect, paint);
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 16:
                ((ql) obj).o((hd4) obj2);
                return;
            case 17:
                ((ql) obj).onSeekStarted((pl) obj2);
                return;
            case 18:
                ((ql) obj).i((we3) obj2);
                return;
            default:
                ((ql) obj).a((h67) obj2);
                return;
        }
    }

    @Override
    public final void j(int i) {
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((ra2) this.b).e;
        fx3 fx3Var = (fx3) dataAutoDownloadActivity.c.get(i);
        if (fx3Var == dataAutoDownloadActivity.H) {
            dataAutoDownloadActivity.e = 0;
        } else if (fx3Var == dataAutoDownloadActivity.I) {
            dataAutoDownloadActivity.e = 1;
        } else if (fx3Var == dataAutoDownloadActivity.J) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i2 = dataAutoDownloadActivity.f;
        if (i2 == 0) {
            gx3.q(DataAutoDownloadActivity.p0(dataAutoDownloadActivity)).T = dataAutoDownloadActivity.e;
        } else if (i2 == 1) {
            gx3.q(DataAutoDownloadActivity.q0(dataAutoDownloadActivity)).U = dataAutoDownloadActivity.e;
        } else {
            gx3.q(DataAutoDownloadActivity.r0(dataAutoDownloadActivity)).V = dataAutoDownloadActivity.e;
        }
        SharedPreferences.Editor edit = cq7.w1(DataAutoDownloadActivity.s0(dataAutoDownloadActivity)).d4.edit();
        edit.putInt(dataAutoDownloadActivity.O, dataAutoDownloadActivity.e);
        edit.commit();
        gx3.q(DataAutoDownloadActivity.t0(dataAutoDownloadActivity)).g();
        for (int i3 = 0; i3 < 4; i3++) {
            vo9 N = dataAutoDownloadActivity.b.N(DataAutoDownloadActivity.i0(dataAutoDownloadActivity) + i3);
            if (N != null) {
                dataAutoDownloadActivity.a.t(N, DataAutoDownloadActivity.i0(dataAutoDownloadActivity) + i3);
            }
        }
        dataAutoDownloadActivity.M = true;
    }

    @Override
    public final void k(od9 od9Var) {
        w33 w33Var = (w33) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        w33Var.b.set((w33) od9Var.get());
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        zy2 zy2Var = (zy2) this.b;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = ((yrc) obj).d;
        if (i == 1) {
            TLRPC.User b2 = zy2Var.getMessagesController().b2(Long.valueOf(zy2Var.L));
            if (b2 != null && zy2Var.getParentActivity() != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zy2Var.r, zy2Var.getParentActivity());
                String M0 = uo6.M0(2131751475, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = uo6.M0(2131754056, null);
                alertDialog$Builder.j(uo6.M0(2131751521, null), new jb2(zy2Var, b2, (byte) 10));
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
            }
        } else if (i == 2) {
            boolean z = !zy2Var.b0;
            zy2Var.b0 = z;
            ((a4c) view).setChecked(z);
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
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
            case 8:
                ((k63) obj2).invoke(obj);
                return;
            case 9:
                ((m73) obj2).invoke(obj);
                return;
            case 10:
                ((m73) obj2).invoke(obj);
                return;
            case 11:
                ((m73) obj2).invoke(obj);
                return;
            default:
                ((c83) obj2).invoke(obj);
                return;
        }
    }

    @Override
    public final Object then(Task task) {
        return (Task) ((r33) this.b).call();
    }

    @Override
    public final Object w(pq2 pq2Var) {
        String str;
        String str2;
        String str3;
        ma7 ma7Var;
        String str4;
        int i;
        int i2;
        int i3;
        Throwable th;
        ir4 ir4Var;
        String str5;
        String str6;
        int i4;
        Task task;
        Task onSuccessTask;
        NetworkInfo activeNetworkInfo;
        eta b;
        String replaceAll;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i5 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        fr4 fr4Var = (fr4) pq2Var.a(fr4.class);
        or4 or4Var = (or4) pq2Var.a(or4.class);
        t98 l = pq2Var.l(w33.class);
        t98 l2 = pq2Var.l(ml.class);
        t98 l3 = pq2Var.l(as4.class);
        ExecutorService executorService = (ExecutorService) pq2Var.g(crashlyticsRegistrar.c);
        fr4Var.a();
        Context context = fr4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        ma7 ma7Var2 = new ma7((ExecutorService) pq2Var.g(crashlyticsRegistrar.a), (ExecutorService) pq2Var.g(crashlyticsRegistrar.b));
        ?? obj = new Object();
        String str7 = ((xb0) t49.a.b(context)).a;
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
                replaceAll = zr2.k(str7);
            } else {
                replaceAll = str7.replaceAll("[^a-zA-Z0-9.]", "_");
            }
            sb.append(replaceAll);
            str2 = sb.toString();
        }
        File file = new File(filesDir, str2);
        yl4.c(file);
        obj.c = file;
        File file2 = new File(file, "open-sessions");
        yl4.c(file2);
        obj.d = file2;
        File file3 = new File(file, "reports");
        yl4.c(file3);
        obj.e = file3;
        File file4 = new File(file, "priority-reports");
        yl4.c(file4);
        obj.f = file4;
        File file5 = new File(file, "native-reports");
        yl4.c(file5);
        obj.h = file5;
        sb3 sb3Var = new sb3(fr4Var);
        gy5 gy5Var = new gy5(context, packageName, or4Var, sb3Var);
        w33 w33Var = new w33(l);
        ol olVar = new ol(l2);
        p33 p33Var = new p33(sb3Var, obj);
        is4 is4Var = is4.a;
        esa esaVar = esa.a;
        is4 is4Var2 = is4.a;
        gs4 a = is4.a(esaVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + esaVar + " already registered.");
        } else {
            a.b = p33Var;
            Log.d("FirebaseSessions", "Subscriber " + esaVar + " registered.");
            a.a.countDown();
        }
        String str8 = str;
        cg1 cg1Var = new cg1(fr4Var, gy5Var, w33Var, sb3Var, new nl(olVar), new nl(olVar), obj, p33Var, new ap8(l3, (byte) 11), ma7Var2);
        ma7 ma7Var3 = (ma7) cg1Var.n;
        fr4Var.a();
        String str9 = fr4Var.c.b;
        int e = zr2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (e == 0) {
            e = zr2.e(context, "com.crashlytics.android.build_id", "string");
        }
        if (e != 0) {
            str3 = context.getResources().getString(e);
        } else {
            str3 = null;
        }
        ArrayList arrayList = new ArrayList();
        int e2 = zr2.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int e3 = zr2.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int e4 = zr2.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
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
                    arrayList.add(new c41(stringArray[i7], stringArray2[i7], stringArray3[i7]));
                    i6 = i7 + 1;
                    str9 = str9;
                    ma7Var3 = ma7Var3;
                }
                ma7Var = ma7Var3;
                str4 = str9;
            } else {
                ma7Var = ma7Var3;
                str4 = str9;
                String format = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable(str8, 3)) {
                    Log.d(str8, format, null);
                }
            }
            i3 = 3;
            th = null;
        } else {
            ma7Var = ma7Var3;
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
        String i8 = y50.i("Mapping file ID is: ", str3);
        if (Log.isLoggable(str8, i3)) {
            Log.d(str8, i8, th);
        }
        int size = arrayList.size();
        int i9 = i;
        while (i9 < size) {
            Object obj2 = arrayList.get(i9);
            i9++;
            c41 c41Var = (c41) obj2;
            String str10 = c41Var.a;
            String str11 = c41Var.b;
            String str12 = c41Var.c;
            int i10 = size;
            StringBuilder m = bxb.m("Build id for ", str10, " on ", str11, ": ");
            m.append(str12);
            String sb2 = m.toString();
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, sb2, null);
            }
            size = i10;
        }
        String str13 = str4;
        try {
            et a2 = et.a(context, gy5Var, str13, str3, arrayList, new la7(context, (byte) 24));
            String str14 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str8, 2)) {
                Log.v(str8, str14, null);
            }
            twf twfVar = new twf((byte) 21);
            String str15 = a2.f;
            String str16 = a2.g;
            String d = gy5Var.d();
            ?? obj3 = new Object();
            dv8 dv8Var = new dv8(obj3, (byte) 17);
            bw6 bw6Var = new bw6((yl4) obj);
            Locale locale = Locale.US;
            mi3 mi3Var = new mi3(jz6.n("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str13, "/settings"), twfVar);
            String str17 = Build.MANUFACTURER;
            String str18 = gy5.h;
            String r = pl4.r(str17.replaceAll(str18, ""), "/", Build.MODEL.replaceAll(str18, ""));
            String replaceAll2 = Build.VERSION.INCREMENTAL.replaceAll(str18, "");
            String replaceAll3 = Build.VERSION.RELEASE.replaceAll(str18, "");
            int e5 = zr2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (e5 == 0) {
                e5 = zr2.e(context, "com.crashlytics.android.build_id", "string");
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
                arrayList2 = arrayList2;
            }
            String sb4 = sb3.toString();
            if (sb4.length() > 0) {
                str6 = zr2.k(sb4);
            } else {
                str6 = null;
            }
            if (d != null) {
                i4 = 4;
            } else {
                i4 = i2;
            }
            jf1 jf1Var = new jf1(context, new zta(str13, r, replaceAll2, replaceAll3, gy5Var, str6, str16, str15, yw2.h(i4)), obj3, dv8Var, bw6Var, mi3Var, sb3Var);
            AtomicReference atomicReference = (AtomicReference) jf1Var.h;
            AtomicReference atomicReference2 = (AtomicReference) jf1Var.g;
            if (((Context) jf1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((zta) jf1Var.c).f) && (b = jf1Var.b(i2)) != null) {
                atomicReference2.set(b);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b);
                onSuccessTask = Tasks.forResult(null);
            } else {
                eta b2 = jf1Var.b(3);
                if (b2 != null) {
                    atomicReference2.set(b2);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b2);
                }
                sb3 sb3Var2 = (sb3) jf1Var.f;
                Task task2 = sb3Var2.h.getTask();
                synchronized (sb3Var2.c) {
                    task = sb3Var2.d.getTask();
                }
                onSuccessTask = n46.c(task2, task).onSuccessTask((e53) ma7Var2.b, new yi4(jf1Var, ma7Var2, false, (byte) 29));
            }
            onSuccessTask.addOnFailureListener(executorService, new hr4((byte) 5));
            yl4 yl4Var = (yl4) cg1Var.h;
            Context context2 = (Context) cg1Var.a;
            boolean c = zr2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", zr2.c(context2, "com.crashlytics.RequireBuildId", true));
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
                qac.g("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                return null;
            }
            String str21 = new s81().a;
            try {
                cg1Var.e = new la7("crash_marker", yl4Var, (byte) 17);
                cg1Var.d = new la7("initialization_marker", yl4Var, (byte) 17);
                ma7 ma7Var4 = ma7Var;
                yl4 yl4Var2 = new yl4(str21, yl4Var, ma7Var4);
                zl2 zl2Var = new zl2(yl4Var);
                at4 at4Var = new at4(new y8b[]{new twf((byte) 25)});
                ((t98) ((ap8) cg1Var.m).b).a(new qe8((byte) 26));
                cg1Var.f = new t33((Context) cg1Var.a, (gy5) cg1Var.g, (sb3) cg1Var.b, (yl4) cg1Var.h, (la7) cg1Var.e, a2, yl4Var2, zl2Var, bsa.d((Context) cg1Var.a, (gy5) cg1Var.g, (yl4) cg1Var.h, a2, zl2Var, yl4Var2, at4Var, jf1Var, (yi4) cg1Var.c, (p33) cg1Var.k, (ma7) cg1Var.n), (w33) cg1Var.l, (nl) cg1Var.j, (p33) cg1Var.k, (ma7) cg1Var.n);
                la7 la7Var = (la7) cg1Var.d;
                boolean exists = new File((File) ((yl4) la7Var.c).c, (String) la7Var.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((e53) ma7Var4.b).a.submit(new hm(cg1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                t33 t33Var = (t33) cg1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((e53) t33Var.e.b).a(new yz2(t33Var, str21, (byte) 5));
                d53 d53Var = new d53(new m3a(t33Var, (byte) 25), jf1Var, defaultUncaughtExceptionHandler, t33Var.j);
                t33Var.n = d53Var;
                Thread.setDefaultUncaughtExceptionHandler(d53Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((t33) cg1Var.f).c(str21);
                }
                if (exists && (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0 || ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) != null && activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str8, 3)) {
                        Log.d(str8, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                    }
                    cg1Var.b(jf1Var);
                } else {
                    if (Log.isLoggable(str8, 3)) {
                        Log.d(str8, "Successfully configured exception handler.", null);
                    }
                    ((e53) ma7Var4.b).a(new u33(cg1Var, jf1Var, (byte) 0));
                }
            } catch (Exception e6) {
                Log.e(str8, "Crashlytics was not started due to an exception during initialization", e6);
                cg1Var.f = null;
            }
            ir4Var = new ir4(cg1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str8, "Error retrieving app package info.", e7);
            ir4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n = k09.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str8, 3)) {
                Log.d(str8, n, null);
            }
        }
        return ir4Var;
    }

    @Override
    public final void x(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final void y(ef efVar, int i) {
        ((gj2) this.b).run();
    }

    public uq2(pl plVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public uq2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void o() {
    }

    private final void l(View view, float f, float f2) {
    }

    private final void p(View view, float f, float f2) {
    }
}
