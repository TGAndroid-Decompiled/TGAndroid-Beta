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
public final class t33 {
    public static final o33 r = new o33((byte) 1);
    public static final Charset s = Charset.forName("UTF-8");
    public final Context a;
    public final sb3 b;
    public final la7 c;
    public final yl4 d;
    public final ma7 e;
    public final gy5 f;
    public final yl4 g;
    public final et h;
    public final zl2 i;
    public final w33 j;
    public final nl k;
    public final p33 l;
    public final bsa m;
    public d53 n;
    public final TaskCompletionSource o = new TaskCompletionSource();
    public final TaskCompletionSource p = new TaskCompletionSource();
    public final TaskCompletionSource q = new TaskCompletionSource();

    public t33(Context context, gy5 gy5Var, sb3 sb3Var, yl4 yl4Var, la7 la7Var, et etVar, yl4 yl4Var2, zl2 zl2Var, bsa bsaVar, w33 w33Var, nl nlVar, p33 p33Var, ma7 ma7Var) {
        new AtomicBoolean(false);
        this.a = context;
        this.f = gy5Var;
        this.b = sb3Var;
        this.g = yl4Var;
        this.c = la7Var;
        this.h = etVar;
        this.d = yl4Var2;
        this.i = zl2Var;
        this.j = w33Var;
        this.k = nlVar;
        this.l = p33Var;
        this.m = bsaVar;
        this.e = ma7Var;
    }

    public final void a(boolean r32, defpackage.jf1 r33, boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t33.a(boolean, jf1, boolean):void");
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
        String i3 = y50.i("Opening a new session with ID ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", i3, null);
        }
        Locale locale = Locale.US;
        gy5 gy5Var = this.f;
        et etVar = this.h;
        String str6 = gy5Var.c;
        String str7 = etVar.f;
        String str8 = etVar.g;
        String str9 = gy5Var.c().a;
        if (etVar.d != null) {
            i = 4;
        } else {
            i = 1;
        }
        jd0 jd0Var = new jd0(str6, str7, str8, str9, yw2.h(i), etVar.h);
        String str10 = Build.VERSION.RELEASE;
        String str11 = Build.VERSION.CODENAME;
        ld0 ld0Var = new ld0(zr2.i());
        Context context = this.a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        xr2 xr2Var = xr2.a;
        String str12 = Build.CPU_ABI;
        if (TextUtils.isEmpty(str12)) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Architecture#getValue()::Build.CPU_ABI returned null or empty", null);
            }
        } else {
            xr2 xr2Var2 = (xr2) xr2.b.get(str12.toLowerCase(locale));
            if (xr2Var2 != null) {
                xr2Var = xr2Var2;
            }
        }
        int ordinal = xr2Var.ordinal();
        String str13 = Build.MODEL;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long a = zr2.a(context);
        boolean h = zr2.h();
        int d = zr2.d();
        String str14 = Build.MANUFACTURER;
        String str15 = Build.PRODUCT;
        this.j.d(str, currentTimeMillis, new id0(jd0Var, ld0Var, new kd0(ordinal, availableProcessors, d, a, blockCount, h)));
        if (bool.booleanValue() && str != null) {
            yl4 yl4Var = this.d;
            synchronized (((String) yl4Var.a)) {
                yl4Var.a = str;
                str4 = str15;
                str5 = str13;
                str2 = str11;
                str3 = str14;
                i2 = 4;
                ((e53) ((ma7) yl4Var.c).c).a(new bab(yl4Var, str, ((ta6) ((AtomicMarkableReference) ((tq4) yl4Var.d).b).getReference()).a(), ((x87) yl4Var.f).i(), (byte) 24));
            }
        } else {
            str2 = str11;
            str3 = str14;
            str4 = str15;
            str5 = str13;
            i2 = 4;
        }
        zl2 zl2Var = this.i;
        ((sk4) zl2Var.c).b();
        zl2Var.c = zl2.f;
        if (str != null) {
            zl2Var.c = new kh9(((yl4) zl2Var.b).b(str, "userlog"));
        }
        this.l.b(str);
        bsa bsaVar = this.m;
        z43 z43Var = bsaVar.a;
        Charset charset = y43.a;
        ?? obj = new Object();
        obj.a = "20.1.1";
        et etVar2 = z43Var.c;
        String str16 = etVar2.a;
        if (str16 != null) {
            obj.b = str16;
            gy5 gy5Var2 = z43Var.b;
            String str17 = gy5Var2.c().a;
            if (str17 != null) {
                obj.d = str17;
                obj.e = gy5Var2.c().b;
                obj.f = gy5Var2.c().c;
                String str18 = etVar2.f;
                if (str18 != null) {
                    obj.h = str18;
                    String str19 = etVar2.g;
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
                            String str20 = z43.g;
                            if (str20 != null) {
                                obj2.a = str20;
                                String str21 = gy5Var2.c;
                                if (str21 != null) {
                                    la7 la7Var = etVar2.h;
                                    String str22 = gy5Var2.c().a;
                                    x53 x53Var = (x53) la7Var.c;
                                    if (x53Var == null) {
                                        x53Var = new x53(la7Var);
                                        la7Var.c = x53Var;
                                    }
                                    x53 x53Var2 = x53Var;
                                    String str23 = x53Var.b;
                                    if (x53Var2 == null) {
                                        x53Var2 = new x53(la7Var);
                                        la7Var.c = x53Var2;
                                    }
                                    obj2.g = new ib0(str21, str18, str19, str22, str23, x53Var2.c);
                                    ?? obj3 = new Object();
                                    obj3.a = 3;
                                    obj3.e = (byte) (obj3.e | 1);
                                    if (str10 != null) {
                                        obj3.b = str10;
                                        if (str2 != null) {
                                            obj3.c = str2;
                                            obj3.d = zr2.i();
                                            obj3.e = (byte) (obj3.e | 2);
                                            obj2.i = obj3.a();
                                            StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
                                            int i4 = 7;
                                            if (!TextUtils.isEmpty(str12) && (num = (Integer) z43.f.get(str12.toLowerCase(locale))) != null) {
                                                i4 = num.intValue();
                                            }
                                            int availableProcessors2 = Runtime.getRuntime().availableProcessors();
                                            long a2 = zr2.a(z43Var.a);
                                            long blockCount2 = statFs2.getBlockCount() * statFs2.getBlockSize();
                                            boolean h2 = zr2.h();
                                            int d2 = zr2.d();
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
                                                        wa0 a3 = obj.a();
                                                        yl4 yl4Var2 = bsaVar.b.b;
                                                        hb0 hb0Var = a3.k;
                                                        if (hb0Var == null) {
                                                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                                                Log.d("FirebaseCrashlytics", "Could not get session for report", null);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        String str26 = hb0Var.b;
                                                        try {
                                                            c53.g.getClass();
                                                            c53.g(yl4Var2.b(str26, "report"), a53.a.H0(a3));
                                                            File b2 = yl4Var2.b(str26, "start-time");
                                                            long j = hb0Var.d;
                                                            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(b2), c53.e);
                                                            outputStreamWriter.write("");
                                                            b2.setLastModified(j * 1000);
                                                            outputStreamWriter.close();
                                                            return;
                                                        } catch (IOException e) {
                                                            String i5 = y50.i("Could not persist report for session ", str26);
                                                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                                                Log.d("FirebaseCrashlytics", i5, e);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                    }
                                                    pod.j("Null modelClass");
                                                    return;
                                                }
                                                pod.j("Null manufacturer");
                                                return;
                                            }
                                            pod.j("Null model");
                                            return;
                                        }
                                        pod.j("Null buildVersion");
                                        return;
                                    }
                                    pod.j("Null version");
                                    return;
                                }
                                pod.j("Null identifier");
                                return;
                            }
                            pod.j("Null generator");
                            return;
                        }
                        pod.j("Null identifier");
                        return;
                    }
                    pod.j("Null displayVersion");
                    return;
                }
                pod.j("Null buildVersion");
                return;
            }
            pod.j("Null installationUuid");
            return;
        }
        pod.j("Null gmpAppId");
    }

    public final void c(String str) {
        ExecutorService executorService = ((e53) this.e.c).a;
        ProfilingManager profilingManager = (ProfilingManager) this.a.getSystemService(ProfilingManager.class);
        Object[] objArr = {new ProfilingTrigger.Builder(7).build(), new ProfilingTrigger.Builder(8).build()};
        ArrayList arrayList = new ArrayList(2);
        for (int i = 0; i < 2; i++) {
            Object obj = objArr[i];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        profilingManager.addProfilingTriggers(DesugarCollections.unmodifiableList(arrayList));
        profilingManager.registerForAllProfilingResults(executorService, new q33(this, str, (byte) 0));
    }

    public final boolean d(jf1 jf1Var) {
        boolean z;
        ma7.q();
        d53 d53Var = this.n;
        if (d53Var != null && d53Var.e.get()) {
            z = true;
        } else {
            z = false;
        }
        mqf mqfVar = mqf.d;
        if (z) {
            mqfVar.z4("Skipping session finalization because a crash has already occurred.", null);
            return false;
        }
        mqfVar.w4("Finalizing previously open sessions.");
        try {
            a(true, jf1Var, true);
            mqfVar.w4("Closed all previously open sessions.");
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
        int e = zr2.e(context, "com.google.firebase.crashlytics.version_control_info", "string");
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
        ClassLoader classLoader = t33.class.getClassLoader();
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
        for (File file : yl4.e(((File) this.g.c).listFiles(r))) {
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
                    call = Tasks.call(new ScheduledThreadPoolExecutor(1), new s33(this, parseLong));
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
                    ((tq4) this.d.e).E("com.crashlytics.version-control-info", f);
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
        yl4 yl4Var = this.m.b.b;
        if (yl4.e(((File) yl4Var.e).listFiles()).isEmpty() && yl4.e(((File) yl4Var.f).listFiles()).isEmpty() && yl4.e(((File) yl4Var.h).listFiles()).isEmpty()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No crash reports are available to be sent.", null);
            }
            taskCompletionSource.trySetResult(Boolean.FALSE);
            return;
        }
        mqf mqfVar = mqf.d;
        mqfVar.w4("Crash reports are available to be sent.");
        sb3 sb3Var = this.b;
        if (sb3Var.a()) {
            mqfVar.E1("Automatic data collection is enabled. Allowing upload.");
            taskCompletionSource.trySetResult(Boolean.FALSE);
            c = Tasks.forResult(Boolean.TRUE);
        } else {
            mqfVar.E1("Automatic data collection is disabled.");
            mqfVar.w4("Notifying that unsent reports are available.");
            taskCompletionSource.trySetResult(Boolean.TRUE);
            synchronized (sb3Var.c) {
                task2 = sb3Var.d.getTask();
            }
            Task onSuccessTask = task2.onSuccessTask(new twf((byte) 16));
            mqfVar.E1("Waiting for send/deleteUnsentReports to be called.");
            c = n46.c(onSuccessTask, this.p.getTask());
        }
        c.onSuccessTask((e53) this.e.b, new zl2(this, task, (byte) 17));
    }
}
