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
public final class u03 {
    public static final p03 r = new p03((byte) 1);
    public static final Charset s = Charset.forName("UTF-8");
    public final Context a;
    public final o83 b;
    public final y17 c;
    public final os2 d;
    public final z17 e;
    public final bq5 f;
    public final jg4 g;
    public final qr h;
    public final aj2 i;
    public final w03 j;
    public final ak k;
    public final q03 l;
    public final zga m;
    public d23 n;
    public final TaskCompletionSource o = new TaskCompletionSource();
    public final TaskCompletionSource p = new TaskCompletionSource();
    public final TaskCompletionSource q = new TaskCompletionSource();

    public u03(Context context, bq5 bq5Var, o83 o83Var, jg4 jg4Var, y17 y17Var, qr qrVar, os2 os2Var, aj2 aj2Var, zga zgaVar, w03 w03Var, ak akVar, q03 q03Var, z17 z17Var) {
        new AtomicBoolean(false);
        this.a = context;
        this.f = bq5Var;
        this.b = o83Var;
        this.g = jg4Var;
        this.c = y17Var;
        this.h = qrVar;
        this.d = os2Var;
        this.i = aj2Var;
        this.j = w03Var;
        this.k = akVar;
        this.l = q03Var;
        this.m = zgaVar;
        this.e = z17Var;
    }

    public final void a(boolean r32, defpackage.hd1 r33, boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u03.a(boolean, hd1, boolean):void");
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
        String i3 = a10.i("Opening a new session with ID ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", i3, null);
        }
        Locale locale = Locale.US;
        bq5 bq5Var = this.f;
        qr qrVar = this.h;
        String str6 = bq5Var.c;
        String str7 = qrVar.f;
        String str8 = qrVar.g;
        String str9 = bq5Var.c().a;
        if (qrVar.d != null) {
            i = 4;
        } else {
            i = 1;
        }
        nb0 nb0Var = new nb0(str6, str7, str8, str9, zt2.g(i), qrVar.h);
        String str10 = Build.VERSION.RELEASE;
        String str11 = Build.VERSION.CODENAME;
        pb0 pb0Var = new pb0(zo2.i());
        Context context = this.a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        xo2 xo2Var = xo2.a;
        String str12 = Build.CPU_ABI;
        if (TextUtils.isEmpty(str12)) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Architecture#getValue()::Build.CPU_ABI returned null or empty", null);
            }
        } else {
            xo2 xo2Var2 = (xo2) xo2.b.get(str12.toLowerCase(locale));
            if (xo2Var2 != null) {
                xo2Var = xo2Var2;
            }
        }
        int ordinal = xo2Var.ordinal();
        String str13 = Build.MODEL;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long a = zo2.a(context);
        boolean h = zo2.h();
        int d = zo2.d();
        String str14 = Build.MANUFACTURER;
        String str15 = Build.PRODUCT;
        this.j.d(str, currentTimeMillis, new mb0(nb0Var, pb0Var, new ob0(ordinal, availableProcessors, d, a, blockCount, h)));
        if (bool.booleanValue() && str != null) {
            os2 os2Var = this.d;
            synchronized (((String) os2Var.c)) {
                os2Var.c = str;
                str4 = str15;
                str5 = str13;
                str2 = str11;
                str3 = str14;
                i2 = 4;
                ((e23) ((z17) os2Var.b).c).a(new qza(os2Var, str, ((b26) ((AtomicMarkableReference) ((bl4) os2Var.d).b).getReference()).a(), ((k07) os2Var.f).i(), (byte) 22));
            }
        } else {
            str2 = str11;
            str3 = str14;
            str4 = str15;
            str5 = str13;
            i2 = 4;
        }
        aj2 aj2Var = this.i;
        ((ff4) aj2Var.c).a();
        aj2Var.c = aj2.f;
        if (str != null) {
            aj2Var.c = new i79(((jg4) aj2Var.b).b(str, "userlog"));
        }
        this.l.b(str);
        zga zgaVar = this.m;
        z13 z13Var = zgaVar.a;
        Charset charset = y13.a;
        ?? obj = new Object();
        obj.a = "20.1.1";
        qr qrVar2 = z13Var.c;
        String str16 = qrVar2.a;
        if (str16 != null) {
            obj.b = str16;
            bq5 bq5Var2 = z13Var.b;
            String str17 = bq5Var2.c().a;
            if (str17 != null) {
                obj.d = str17;
                obj.e = bq5Var2.c().b;
                obj.f = bq5Var2.c().c;
                String str18 = qrVar2.f;
                if (str18 != null) {
                    obj.h = str18;
                    String str19 = qrVar2.g;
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
                            String str20 = z13.g;
                            if (str20 != null) {
                                obj2.a = str20;
                                String str21 = bq5Var2.c;
                                if (str21 != null) {
                                    aj2 aj2Var2 = qrVar2.h;
                                    String str22 = bq5Var2.c().a;
                                    j5 j5Var = (j5) aj2Var2.c;
                                    if (j5Var == null) {
                                        j5Var = new j5(aj2Var2);
                                        aj2Var2.c = j5Var;
                                    }
                                    j5 j5Var2 = j5Var;
                                    String str23 = j5Var.a;
                                    if (j5Var2 == null) {
                                        j5Var2 = new j5(aj2Var2);
                                        aj2Var2.c = j5Var2;
                                    }
                                    obj2.g = new m90(str21, str18, str19, str22, str23, j5Var2.b);
                                    ?? obj3 = new Object();
                                    obj3.a = 3;
                                    obj3.e = (byte) (obj3.e | 1);
                                    if (str10 != null) {
                                        obj3.b = str10;
                                        if (str2 != null) {
                                            obj3.c = str2;
                                            obj3.d = zo2.i();
                                            obj3.e = (byte) (obj3.e | 2);
                                            obj2.i = obj3.a();
                                            StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
                                            int i4 = 7;
                                            if (!TextUtils.isEmpty(str12) && (num = (Integer) z13.f.get(str12.toLowerCase(locale))) != null) {
                                                i4 = num.intValue();
                                            }
                                            int availableProcessors2 = Runtime.getRuntime().availableProcessors();
                                            long a2 = zo2.a(z13Var.a);
                                            long blockCount2 = statFs2.getBlockCount() * statFs2.getBlockSize();
                                            boolean h2 = zo2.h();
                                            int d2 = zo2.d();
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
                                                        a90 a3 = obj.a();
                                                        jg4 jg4Var = zgaVar.b.b;
                                                        l90 l90Var = a3.k;
                                                        if (l90Var == null) {
                                                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                                                Log.d("FirebaseCrashlytics", "Could not get session for report", null);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        String str26 = l90Var.b;
                                                        try {
                                                            c23.g.getClass();
                                                            c23.g(jg4Var.b(str26, "report"), a23.a.i(a3));
                                                            File b2 = jg4Var.b(str26, "start-time");
                                                            long j = l90Var.d;
                                                            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(b2), c23.e);
                                                            outputStreamWriter.write("");
                                                            b2.setLastModified(j * 1000);
                                                            outputStreamWriter.close();
                                                            return;
                                                        } catch (IOException e) {
                                                            String i5 = a10.i("Could not persist report for session ", str26);
                                                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                                                Log.d("FirebaseCrashlytics", i5, e);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                    }
                                                    b8d.i("Null modelClass");
                                                    return;
                                                }
                                                b8d.i("Null manufacturer");
                                                return;
                                            }
                                            b8d.i("Null model");
                                            return;
                                        }
                                        b8d.i("Null buildVersion");
                                        return;
                                    }
                                    b8d.i("Null version");
                                    return;
                                }
                                b8d.i("Null identifier");
                                return;
                            }
                            b8d.i("Null generator");
                            return;
                        }
                        b8d.i("Null identifier");
                        return;
                    }
                    b8d.i("Null displayVersion");
                    return;
                }
                b8d.i("Null buildVersion");
                return;
            }
            b8d.i("Null installationUuid");
            return;
        }
        b8d.i("Null gmpAppId");
    }

    public final void c(String str) {
        ExecutorService executorService = ((e23) this.e.c).a;
        ProfilingManager profilingManager = (ProfilingManager) this.a.getSystemService(ProfilingManager.class);
        Object[] objArr = {new ProfilingTrigger.Builder(7).build(), new ProfilingTrigger.Builder(8).build()};
        ArrayList arrayList = new ArrayList(2);
        for (int i = 0; i < 2; i++) {
            Object obj = objArr[i];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        profilingManager.addProfilingTriggers(DesugarCollections.unmodifiableList(arrayList));
        profilingManager.registerForAllProfilingResults(executorService, new r03(this, str, (byte) 0));
    }

    public final boolean d(hd1 hd1Var) {
        boolean z;
        z17.y();
        d23 d23Var = this.n;
        if (d23Var != null && d23Var.e.get()) {
            z = true;
        } else {
            z = false;
        }
        aje ajeVar = aje.b;
        if (z) {
            ajeVar.l("Skipping session finalization because a crash has already occurred.", null);
            return false;
        }
        ajeVar.k("Finalizing previously open sessions.");
        try {
            a(true, hd1Var, true);
            ajeVar.k("Closed all previously open sessions.");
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
        int e = zo2.e(context, "com.google.firebase.crashlytics.version_control_info", "string");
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
        ClassLoader classLoader = u03.class.getClassLoader();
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
        for (File file : jg4.g(((File) this.g.c).listFiles(r))) {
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
                    call = Tasks.call(new ScheduledThreadPoolExecutor(1), new t03(this, parseLong));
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
                    ((bl4) this.d.e).H("com.crashlytics.version-control-info", f);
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
        jg4 jg4Var = this.m.b.b;
        if (jg4.g(((File) jg4Var.e).listFiles()).isEmpty() && jg4.g(((File) jg4Var.f).listFiles()).isEmpty() && jg4.g(((File) jg4Var.h).listFiles()).isEmpty()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No crash reports are available to be sent.", null);
            }
            taskCompletionSource.trySetResult(Boolean.FALSE);
            return;
        }
        aje ajeVar = aje.b;
        ajeVar.k("Crash reports are available to be sent.");
        o83 o83Var = this.b;
        if (o83Var.a()) {
            ajeVar.h("Automatic data collection is enabled. Allowing upload.");
            taskCompletionSource.trySetResult(Boolean.FALSE);
            c = Tasks.forResult(Boolean.TRUE);
        } else {
            ajeVar.h("Automatic data collection is disabled.");
            ajeVar.k("Notifying that unsent reports are available.");
            taskCompletionSource.trySetResult(Boolean.TRUE);
            synchronized (o83Var.c) {
                task2 = o83Var.d.getTask();
            }
            Task onSuccessTask = task2.onSuccessTask(new il7((byte) 16));
            ajeVar.h("Waiting for send/deleteUnsentReports to be called.");
            c = yv5.c(onSuccessTask, this.p.getTask());
        }
        c.onSuccessTask((e23) this.e.b, new aj2(this, task, false, (byte) 18));
    }
}
