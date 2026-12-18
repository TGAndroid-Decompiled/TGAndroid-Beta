package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.ProfilingManager;
import android.os.ProfilingResult;
import android.os.ProfilingTrigger;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Locale;
import java.util.NavigableSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicMarkableReference;
public final class t23 {
    public static final o23 r = new o23((byte) 1);
    public static final Charset s = Charset.forName("UTF-8");
    public final Context a;
    public final qa3 b;
    public final yk2 c;
    public final nu2 d;
    public final p97 e;
    public final dx5 f;
    public final wk4 g;
    public final es h;
    public final yk2 i;
    public final v23 j;
    public final nk k;
    public final p23 l;
    public final kra m;
    public c43 n;
    public final TaskCompletionSource o = new TaskCompletionSource();
    public final TaskCompletionSource p = new TaskCompletionSource();
    public final TaskCompletionSource q = new TaskCompletionSource();

    public t23(Context context, dx5 dx5Var, qa3 qa3Var, wk4 wk4Var, yk2 yk2Var, es esVar, nu2 nu2Var, yk2 yk2Var2, kra kraVar, v23 v23Var, nk nkVar, p23 p23Var, p97 p97Var) {
        new AtomicBoolean(false);
        this.a = context;
        this.f = dx5Var;
        this.b = qa3Var;
        this.g = wk4Var;
        this.c = yk2Var;
        this.h = esVar;
        this.d = nu2Var;
        this.i = yk2Var2;
        this.j = v23Var;
        this.k = nkVar;
        this.l = p23Var;
        this.m = kraVar;
        this.e = p97Var;
    }

    public final void a(boolean r32, defpackage.le1 r33, boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t23.a(boolean, le1, boolean):void");
    }

    public final void b(String str, Boolean bool) {
        int i;
        String str2;
        String str3;
        String str4;
        String str5;
        int i2;
        Integer num;
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        String i3 = y40.i("Opening a new session with ID ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", i3, null);
        }
        Locale locale = Locale.US;
        dx5 dx5Var = this.f;
        es esVar = this.h;
        String str6 = dx5Var.c;
        String str7 = esVar.f;
        String str8 = esVar.g;
        String str9 = dx5Var.c().a;
        if (esVar.d != null) {
            i = 4;
        } else {
            i = 1;
        }
        jc0 jc0Var = new jc0(str6, str7, str8, str9, xv2.h(i), esVar.h);
        String str10 = Build.VERSION.RELEASE;
        String str11 = Build.VERSION.CODENAME;
        lc0 lc0Var = new lc0(yq2.i());
        Context context = this.a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        wq2 wq2Var = wq2.a;
        String str12 = Build.CPU_ABI;
        if (TextUtils.isEmpty(str12)) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Architecture#getValue()::Build.CPU_ABI returned null or empty", null);
            }
        } else {
            wq2 wq2Var2 = (wq2) wq2.b.get(str12.toLowerCase(locale));
            if (wq2Var2 != null) {
                wq2Var = wq2Var2;
            }
        }
        int ordinal = wq2Var.ordinal();
        String str13 = Build.MODEL;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long a = yq2.a(context);
        boolean h = yq2.h();
        int d = yq2.d();
        String str14 = Build.MANUFACTURER;
        String str15 = Build.PRODUCT;
        this.j.d(str, currentTimeMillis, new ic0(jc0Var, lc0Var, new kc0(ordinal, availableProcessors, d, a, blockCount, h)));
        if (bool.booleanValue() && str != null) {
            nu2 nu2Var = this.d;
            synchronized (((String) nu2Var.c)) {
                nu2Var.c = str;
                str4 = str15;
                str5 = str13;
                str2 = str11;
                str3 = str14;
                i2 = 4;
                ((d43) ((p97) nu2Var.b).c).a(new r9b(nu2Var, str, ((o96) ((AtomicMarkableReference) ((pp4) nu2Var.d).b).getReference()).a(), ((l49) nu2Var.f).g(), (byte) 23));
            }
        } else {
            str2 = str11;
            str3 = str14;
            str4 = str15;
            str5 = str13;
            i2 = 4;
        }
        yk2 yk2Var = this.i;
        ((qj4) yk2Var.c).b();
        yk2Var.c = yk2.f;
        if (str != null) {
            yk2Var.c = new qg9(((wk4) yk2Var.b).b(str, "userlog"));
        }
        this.l.b(str);
        kra kraVar = this.m;
        y33 y33Var = kraVar.a;
        Charset charset = x33.a;
        ?? obj = new Object();
        obj.a = "20.1.1";
        es esVar2 = y33Var.c;
        String str16 = esVar2.a;
        if (str16 != null) {
            obj.b = str16;
            dx5 dx5Var2 = y33Var.b;
            String str17 = dx5Var2.c().a;
            if (str17 != null) {
                obj.d = str17;
                obj.e = dx5Var2.c().b;
                obj.f = dx5Var2.c().c;
                String str18 = esVar2.f;
                if (str18 != null) {
                    obj.h = str18;
                    String str19 = esVar2.g;
                    if (str19 != null) {
                        obj.i = str19;
                        obj.c = i2;
                        obj.m = (byte) (obj.m | 1);
                        ?? obj2 = new Object();
                        obj2.f = false;
                        obj2.d = currentTimeMillis;
                        obj2.m = (byte) (((byte) (obj2.m | 2)) | 1);
                        if (str != null) {
                            obj2.b = str;
                            String str20 = y33.g;
                            if (str20 != null) {
                                obj2.a = str20;
                                String str21 = dx5Var2.c;
                                if (str21 != null) {
                                    yk2 yk2Var2 = esVar2.h;
                                    String str22 = dx5Var2.c().a;
                                    j5 j5Var = (j5) yk2Var2.c;
                                    if (j5Var == null) {
                                        j5Var = new j5(yk2Var2);
                                        yk2Var2.c = j5Var;
                                    }
                                    j5 j5Var2 = j5Var;
                                    String str23 = j5Var.a;
                                    if (j5Var2 == null) {
                                        j5Var2 = new j5(yk2Var2);
                                        yk2Var2.c = j5Var2;
                                    }
                                    obj2.g = new ia0(str21, str18, str19, str22, str23, j5Var2.b);
                                    ?? obj3 = new Object();
                                    obj3.a = 3;
                                    obj3.e = (byte) (obj3.e | 1);
                                    if (str10 != null) {
                                        obj3.b = str10;
                                        if (str2 != null) {
                                            obj3.c = str2;
                                            obj3.d = yq2.i();
                                            obj3.e = (byte) (obj3.e | 2);
                                            obj2.i = obj3.a();
                                            StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
                                            int i4 = 7;
                                            if (!TextUtils.isEmpty(str12) && (num = (Integer) y33.f.get(str12.toLowerCase(locale))) != null) {
                                                i4 = num.intValue();
                                            }
                                            int availableProcessors2 = Runtime.getRuntime().availableProcessors();
                                            long a2 = yq2.a(y33Var.a);
                                            long blockCount2 = statFs2.getBlockCount() * statFs2.getBlockSize();
                                            boolean h2 = yq2.h();
                                            int d2 = yq2.d();
                                            ?? obj4 = new Object();
                                            obj4.a = i4;
                                            byte b = (byte) (obj4.j | 1);
                                            obj4.j = b;
                                            if (str5 != null) {
                                                obj4.b = str5;
                                                obj4.c = availableProcessors2;
                                                obj4.d = a2;
                                                obj4.e = blockCount2;
                                                obj4.f = h2;
                                                obj4.g = d2;
                                                obj4.j = (byte) (((byte) (((byte) (((byte) (((byte) (b | 2)) | 4)) | 8)) | 16)) | 32);
                                                String str24 = str3;
                                                if (str24 != null) {
                                                    obj4.h = str24;
                                                    String str25 = str4;
                                                    if (str25 != null) {
                                                        obj4.i = str25;
                                                        obj2.j = obj4.a();
                                                        obj2.l = 3;
                                                        obj2.m = (byte) (obj2.m | 4);
                                                        obj.j = obj2.a();
                                                        w90 a3 = obj.a();
                                                        wk4 wk4Var = kraVar.b.b;
                                                        ha0 ha0Var = a3.k;
                                                        if (ha0Var == null) {
                                                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                                                Log.d("FirebaseCrashlytics", "Could not get session for report", null);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        String str26 = ha0Var.b;
                                                        try {
                                                            b43.g.getClass();
                                                            b43.g(wk4Var.b(str26, "report"), z33.a.B0(a3));
                                                            File b2 = wk4Var.b(str26, "start-time");
                                                            long j = ha0Var.d;
                                                            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(b2), b43.e);
                                                            outputStreamWriter.write("");
                                                            b2.setLastModified(j * 1000);
                                                            outputStreamWriter.close();
                                                            return;
                                                        } catch (IOException e) {
                                                            String i5 = y40.i("Could not persist report for session ", str26);
                                                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                                                Log.d("FirebaseCrashlytics", i5, e);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                    }
                                                    ild.c("Null modelClass");
                                                    return;
                                                }
                                                ild.c("Null manufacturer");
                                                return;
                                            }
                                            ild.c("Null model");
                                            return;
                                        }
                                        ild.c("Null buildVersion");
                                        return;
                                    }
                                    ild.c("Null version");
                                    return;
                                }
                                ild.c("Null identifier");
                                return;
                            }
                            ild.c("Null generator");
                            return;
                        }
                        ild.c("Null identifier");
                        return;
                    }
                    ild.c("Null displayVersion");
                    return;
                }
                ild.c("Null buildVersion");
                return;
            }
            ild.c("Null installationUuid");
            return;
        }
        ild.c("Null gmpAppId");
    }

    public final void c(String str) {
        ExecutorService executorService = ((d43) this.e.c).a;
        ProfilingManager profilingManager = (ProfilingManager) this.a.getSystemService(ProfilingManager.class);
        Object[] objArr = {new ProfilingTrigger.Builder(7).build(), new ProfilingTrigger.Builder(8).build()};
        ArrayList arrayList = new ArrayList(2);
        for (int i = 0; i < 2; i++) {
            Object obj = objArr[i];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        profilingManager.addProfilingTriggers(DesugarCollections.unmodifiableList(arrayList));
        profilingManager.registerForAllProfilingResults(executorService, new q23(this, str, (byte) 0));
    }

    public final boolean d(le1 le1Var) {
        boolean z;
        p97.s();
        c43 c43Var = this.n;
        if (c43Var != null && c43Var.e.get()) {
            z = true;
        } else {
            z = false;
        }
        ipf ipfVar = ipf.d;
        if (z) {
            ipfVar.z4("Skipping session finalization because a crash has already occurred.", null);
            return false;
        }
        ipfVar.w4("Finalizing previously open sessions.");
        try {
            a(true, le1Var, true);
            ipfVar.w4("Closed all previously open sessions.");
            return true;
        } catch (Exception e) {
            Log.e("FirebaseCrashlytics", "Unable to finalize previously open sessions.", e);
            return false;
        }
    }

    public final String e() {
        NavigableSet d = this.m.b.d();
        if (!d.isEmpty()) {
            return (String) d.first();
        }
        return null;
    }

    public final String f() {
        String string;
        InputStream resourceAsStream;
        Context context = this.a;
        int e = yq2.e(context, "com.google.firebase.crashlytics.version_control_info", "string");
        if (e == 0) {
            string = null;
        } else {
            string = context.getResources().getString(e);
        }
        if (string != null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Read version control info from string resource", null);
            }
            return Base64.encodeToString(string.getBytes(s), 0);
        }
        ClassLoader classLoader = t23.class.getClassLoader();
        if (classLoader == null) {
            Log.w("FirebaseCrashlytics", "Couldn't get Class Loader", null);
            resourceAsStream = null;
        } else {
            resourceAsStream = classLoader.getResourceAsStream("META-INF/version-control-info.textproto");
        }
        if (resourceAsStream != null) {
            try {
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "Read version control info from file", null);
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = resourceAsStream.read(bArr);
                    if (read != -1) {
                        byteArrayOutputStream.write(bArr, 0, read);
                    } else {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        String encodeToString = Base64.encodeToString(byteArray, 0);
                        resourceAsStream.close();
                        return encodeToString;
                    }
                }
            } catch (Throwable th) {
                try {
                    resourceAsStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } else {
            if (resourceAsStream != null) {
                resourceAsStream.close();
            }
            Log.i("FirebaseCrashlytics", "No version control information found", null);
            return null;
        }
    }

    public final void g(String str, ProfilingResult profilingResult) {
        String str2;
        int triggerType = profilingResult.getTriggerType();
        if (triggerType == 8) {
            str2 = "trigger-type-anomaly";
        } else if (triggerType == 7) {
            str2 = "trigger-type-oom";
        } else {
            str2 = "trigger-type-unknown";
        }
        try {
            if (!this.g.b(str, str2).createNewFile()) {
                String str3 = "Trigger file " + str2 + " exists for session: " + str;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", str3, null);
                }
            }
        } catch (IOException unused) {
            Log.e("FirebaseCrashlytics", "Unable to touch trigger file ".concat(str2), null);
        }
    }

    public final Task h() {
        Task call;
        ArrayList arrayList = new ArrayList();
        for (File file : wk4.g(((File) this.g.c).listFiles(r))) {
            try {
                long parseLong = Long.parseLong(file.getName().substring(3));
                try {
                    Class.forName("com.google.firebase.crash.FirebaseCrash");
                    Log.w("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, FirebaseCrash exists", null);
                    call = Tasks.forResult(null);
                } catch (ClassNotFoundException unused) {
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", "Logging app exception event to Firebase Analytics", null);
                    }
                    call = Tasks.call(new ScheduledThreadPoolExecutor(1), new s23(this, parseLong));
                }
                arrayList.add(call);
            } catch (NumberFormatException unused2) {
                Log.w("FirebaseCrashlytics", "Could not parse app exception timestamp from file " + file.getName(), null);
            }
            file.delete();
        }
        return Tasks.whenAll(arrayList);
    }

    public final void i() {
        boolean z;
        try {
            String f = f();
            if (f != null) {
                try {
                    ((pp4) this.d.e).E("com.crashlytics.version-control-info", f);
                } catch (IllegalArgumentException e) {
                    Context context = this.a;
                    if (context != null) {
                        if ((context.getApplicationInfo().flags & 2) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            throw e;
                        }
                    }
                    Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
                }
                Log.i("FirebaseCrashlytics", "Saved version control info", null);
            }
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Unable to save version control info", e2);
        }
    }

    public final void j(Task task) {
        Task task2;
        Task c;
        TaskCompletionSource taskCompletionSource = this.o;
        wk4 wk4Var = this.m.b.b;
        if (wk4.g(((File) wk4Var.e).listFiles()).isEmpty() && wk4.g(((File) wk4Var.f).listFiles()).isEmpty() && wk4.g(((File) wk4Var.h).listFiles()).isEmpty()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No crash reports are available to be sent.", null);
            }
            taskCompletionSource.trySetResult(Boolean.FALSE);
            return;
        }
        ipf ipfVar = ipf.d;
        ipfVar.w4("Crash reports are available to be sent.");
        qa3 qa3Var = this.b;
        if (qa3Var.a()) {
            ipfVar.F1("Automatic data collection is enabled. Allowing upload.");
            taskCompletionSource.trySetResult(Boolean.FALSE);
            c = Tasks.forResult(Boolean.TRUE);
        } else {
            ipfVar.F1("Automatic data collection is disabled.");
            ipfVar.w4("Notifying that unsent reports are available.");
            taskCompletionSource.trySetResult(Boolean.TRUE);
            synchronized (qa3Var.c) {
                task2 = qa3Var.d.getTask();
            }
            Task onSuccessTask = task2.onSuccessTask(new pvf((byte) 16));
            ipfVar.F1("Waiting for send/deleteUnsentReports to be called.");
            c = j36.c(onSuccessTask, this.p.getTask());
        }
        c.onSuccessTask((d43) this.e.b, new o97(this, task));
    }
}
