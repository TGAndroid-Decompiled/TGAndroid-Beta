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
public final class iz2 {
    public static final dz2 r = new dz2((byte) 1);
    public static final Charset s = Charset.forName("UTF-8");
    public final Context a;
    public final b73 b;
    public final uh2 c;
    public final hr2 d;
    public final wz6 e;
    public final bo5 f;
    public final ie4 g;
    public final dr h;
    public final uh2 i;
    public final kz2 j;
    public final sj k;
    public final ez2 l;
    public final yda m;
    public r03 n;
    public final TaskCompletionSource o = new TaskCompletionSource();
    public final TaskCompletionSource p = new TaskCompletionSource();
    public final TaskCompletionSource q = new TaskCompletionSource();

    public iz2(Context context, bo5 bo5Var, b73 b73Var, ie4 ie4Var, uh2 uh2Var, dr drVar, hr2 hr2Var, uh2 uh2Var2, yda ydaVar, kz2 kz2Var, sj sjVar, ez2 ez2Var, wz6 wz6Var) {
        new AtomicBoolean(false);
        this.a = context;
        this.f = bo5Var;
        this.b = b73Var;
        this.g = ie4Var;
        this.c = uh2Var;
        this.h = drVar;
        this.d = hr2Var;
        this.i = uh2Var2;
        this.j = kz2Var;
        this.k = sjVar;
        this.l = ez2Var;
        this.m = ydaVar;
        this.e = wz6Var;
    }

    public final void a(boolean r32, defpackage.jc1 r33, boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iz2.a(boolean, jc1, boolean):void");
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
        String i3 = b00.i("Opening a new session with ID ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", i3, null);
        }
        Locale locale = Locale.US;
        bo5 bo5Var = this.f;
        dr drVar = this.h;
        String str6 = bo5Var.c;
        String str7 = drVar.f;
        String str8 = drVar.g;
        String str9 = bo5Var.c().a;
        if (drVar.d != null) {
            i = 4;
        } else {
            i = 1;
        }
        pa0 pa0Var = new pa0(str6, str7, str8, str9, ls2.h(i), drVar.h);
        String str10 = Build.VERSION.RELEASE;
        String str11 = Build.VERSION.CODENAME;
        ra0 ra0Var = new ra0(tn2.i());
        Context context = this.a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        rn2 rn2Var = rn2.a;
        String str12 = Build.CPU_ABI;
        if (TextUtils.isEmpty(str12)) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Architecture#getValue()::Build.CPU_ABI returned null or empty", null);
            }
        } else {
            rn2 rn2Var2 = (rn2) rn2.b.get(str12.toLowerCase(locale));
            if (rn2Var2 != null) {
                rn2Var = rn2Var2;
            }
        }
        int ordinal = rn2Var.ordinal();
        String str13 = Build.MODEL;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long a = tn2.a(context);
        boolean h = tn2.h();
        int d = tn2.d();
        String str14 = Build.MANUFACTURER;
        String str15 = Build.PRODUCT;
        this.j.d(str, currentTimeMillis, new oa0(pa0Var, ra0Var, new qa0(ordinal, availableProcessors, d, a, blockCount, h)));
        if (bool.booleanValue() && str != null) {
            hr2 hr2Var = this.d;
            synchronized (((String) hr2Var.c)) {
                hr2Var.c = str;
                str4 = str15;
                str5 = str13;
                str2 = str11;
                str3 = str14;
                i2 = 4;
                ((s03) ((wz6) hr2Var.b).c).a(new cwa(hr2Var, str, ((zz5) ((AtomicMarkableReference) ((zi4) hr2Var.d).b).getReference()).a(), ((oe9) hr2Var.f).g(), (byte) 22));
            }
        } else {
            str2 = str11;
            str3 = str14;
            str4 = str15;
            str5 = str13;
            i2 = 4;
        }
        uh2 uh2Var = this.i;
        ((fd4) uh2Var.c).a();
        uh2Var.c = uh2.f;
        if (str != null) {
            uh2Var.c = new e49(((ie4) uh2Var.b).b(str, "userlog"));
        }
        this.l.b(str);
        yda ydaVar = this.m;
        n03 n03Var = ydaVar.a;
        Charset charset = m03.a;
        ?? obj = new Object();
        obj.a = "20.1.1";
        dr drVar2 = n03Var.c;
        String str16 = drVar2.a;
        if (str16 != null) {
            obj.b = str16;
            bo5 bo5Var2 = n03Var.b;
            String str17 = bo5Var2.c().a;
            if (str17 != null) {
                obj.d = str17;
                obj.e = bo5Var2.c().b;
                obj.f = bo5Var2.c().c;
                String str18 = drVar2.f;
                if (str18 != null) {
                    obj.h = str18;
                    String str19 = drVar2.g;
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
                            String str20 = n03.g;
                            if (str20 != null) {
                                obj2.a = str20;
                                String str21 = bo5Var2.c;
                                if (str21 != null) {
                                    vz6 vz6Var = drVar2.h;
                                    String str22 = bo5Var2.c().a;
                                    if3 if3Var = (if3) vz6Var.c;
                                    if (if3Var == null) {
                                        if3Var = new if3(vz6Var);
                                        vz6Var.c = if3Var;
                                    }
                                    if3 if3Var2 = if3Var;
                                    String str23 = if3Var.a;
                                    if (if3Var2 == null) {
                                        if3Var2 = new if3(vz6Var);
                                        vz6Var.c = if3Var2;
                                    }
                                    obj2.g = new o80(str21, str18, str19, str22, str23, if3Var2.b);
                                    ?? obj3 = new Object();
                                    obj3.a = 3;
                                    obj3.e = (byte) (obj3.e | 1);
                                    if (str10 != null) {
                                        obj3.b = str10;
                                        if (str2 != null) {
                                            obj3.c = str2;
                                            obj3.d = tn2.i();
                                            obj3.e = (byte) (obj3.e | 2);
                                            obj2.i = obj3.a();
                                            StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
                                            int i4 = 7;
                                            if (!TextUtils.isEmpty(str12) && (num = (Integer) n03.f.get(str12.toLowerCase(locale))) != null) {
                                                i4 = num.intValue();
                                            }
                                            int availableProcessors2 = Runtime.getRuntime().availableProcessors();
                                            long a2 = tn2.a(n03Var.a);
                                            long blockCount2 = statFs2.getBlockCount() * statFs2.getBlockSize();
                                            boolean h2 = tn2.h();
                                            int d2 = tn2.d();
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
                                                        c80 a3 = obj.a();
                                                        ie4 ie4Var = ydaVar.b.b;
                                                        n80 n80Var = a3.k;
                                                        if (n80Var == null) {
                                                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                                                Log.d("FirebaseCrashlytics", "Could not get session for report", null);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        String str26 = n80Var.b;
                                                        try {
                                                            q03.g.getClass();
                                                            q03.g(ie4Var.b(str26, "report"), o03.a.R(a3));
                                                            File b2 = ie4Var.b(str26, "start-time");
                                                            long j = n80Var.d;
                                                            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(b2), q03.e);
                                                            outputStreamWriter.write("");
                                                            b2.setLastModified(j * 1000);
                                                            outputStreamWriter.close();
                                                            return;
                                                        } catch (IOException e) {
                                                            String i5 = b00.i("Could not persist report for session ", str26);
                                                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                                                Log.d("FirebaseCrashlytics", i5, e);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                    }
                                                    p4d.j("Null modelClass");
                                                    return;
                                                }
                                                p4d.j("Null manufacturer");
                                                return;
                                            }
                                            p4d.j("Null model");
                                            return;
                                        }
                                        p4d.j("Null buildVersion");
                                        return;
                                    }
                                    p4d.j("Null version");
                                    return;
                                }
                                p4d.j("Null identifier");
                                return;
                            }
                            p4d.j("Null generator");
                            return;
                        }
                        p4d.j("Null identifier");
                        return;
                    }
                    p4d.j("Null displayVersion");
                    return;
                }
                p4d.j("Null buildVersion");
                return;
            }
            p4d.j("Null installationUuid");
            return;
        }
        p4d.j("Null gmpAppId");
    }

    public final void c(String str) {
        ExecutorService executorService = ((s03) this.e.c).a;
        ProfilingManager profilingManager = (ProfilingManager) this.a.getSystemService(ProfilingManager.class);
        Object[] objArr = {new ProfilingTrigger.Builder(7).build(), new ProfilingTrigger.Builder(8).build()};
        ArrayList arrayList = new ArrayList(2);
        for (int i = 0; i < 2; i++) {
            Object obj = objArr[i];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        profilingManager.addProfilingTriggers(DesugarCollections.unmodifiableList(arrayList));
        profilingManager.registerForAllProfilingResults(executorService, new fz2(this, str, (byte) 0));
    }

    public final boolean d(jc1 jc1Var) {
        boolean z;
        wz6.w();
        r03 r03Var = this.n;
        if (r03Var != null && r03Var.e.get()) {
            z = true;
        } else {
            z = false;
        }
        jfe jfeVar = jfe.b;
        if (z) {
            jfeVar.l("Skipping session finalization because a crash has already occurred.", null);
            return false;
        }
        jfeVar.k("Finalizing previously open sessions.");
        try {
            a(true, jc1Var, true);
            jfeVar.k("Closed all previously open sessions.");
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
        int e = tn2.e(context, "com.google.firebase.crashlytics.version_control_info", "string");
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
        ClassLoader classLoader = iz2.class.getClassLoader();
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
        for (File file : ie4.g(((File) this.g.c).listFiles(r))) {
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
                    call = Tasks.call(new ScheduledThreadPoolExecutor(1), new hz2(this, parseLong));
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
                    ((zi4) this.d.e).H("com.crashlytics.version-control-info", f);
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
        ie4 ie4Var = this.m.b.b;
        if (ie4.g(((File) ie4Var.e).listFiles()).isEmpty() && ie4.g(((File) ie4Var.f).listFiles()).isEmpty() && ie4.g(((File) ie4Var.h).listFiles()).isEmpty()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No crash reports are available to be sent.", null);
            }
            taskCompletionSource.trySetResult(Boolean.FALSE);
            return;
        }
        jfe jfeVar = jfe.b;
        jfeVar.k("Crash reports are available to be sent.");
        b73 b73Var = this.b;
        if (b73Var.a()) {
            jfeVar.g("Automatic data collection is enabled. Allowing upload.");
            taskCompletionSource.trySetResult(Boolean.FALSE);
            c = Tasks.forResult(Boolean.TRUE);
        } else {
            jfeVar.g("Automatic data collection is disabled.");
            jfeVar.k("Notifying that unsent reports are available.");
            taskCompletionSource.trySetResult(Boolean.TRUE);
            synchronized (b73Var.c) {
                task2 = b73Var.d.getTask();
            }
            Task onSuccessTask = task2.onSuccessTask(new cj7((byte) 16));
            jfeVar.g("Waiting for send/deleteUnsentReports to be called.");
            c = xt5.c(onSuccessTask, this.p.getTask());
        }
        c.onSuccessTask((s03) this.e.b, new vz6(this, task, (byte) 16));
    }
}
