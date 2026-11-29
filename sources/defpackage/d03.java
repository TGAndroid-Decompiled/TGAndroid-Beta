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
public final class d03 {
    public static final yz2 r = new yz2((byte) 1);
    public static final Charset s = Charset.forName("UTF-8");
    public final Context a;
    public final x73 b;
    public final nz6 c;
    public final je4 d;
    public final oz6 e;
    public final sn5 f;
    public final je4 g;
    public final ds h;
    public final si2 i;
    public final f03 j;
    public final sk k;
    public final zz2 l;
    public final yca m;
    public m13 n;
    public final TaskCompletionSource o = new TaskCompletionSource();
    public final TaskCompletionSource p = new TaskCompletionSource();
    public final TaskCompletionSource q = new TaskCompletionSource();

    public d03(Context context, sn5 sn5Var, x73 x73Var, je4 je4Var, nz6 nz6Var, ds dsVar, je4 je4Var2, si2 si2Var, yca ycaVar, f03 f03Var, sk skVar, zz2 zz2Var, oz6 oz6Var) {
        new AtomicBoolean(false);
        this.a = context;
        this.f = sn5Var;
        this.b = x73Var;
        this.g = je4Var;
        this.c = nz6Var;
        this.h = dsVar;
        this.d = je4Var2;
        this.i = si2Var;
        this.j = f03Var;
        this.k = skVar;
        this.l = zz2Var;
        this.m = ycaVar;
        this.e = oz6Var;
    }

    public final void a(boolean r32, defpackage.d19 r33, boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d03.a(boolean, d19, boolean):void");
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
        String i3 = b10.i("Opening a new session with ID ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", i3, null);
        }
        Locale locale = Locale.US;
        sn5 sn5Var = this.f;
        ds dsVar = this.h;
        String str6 = sn5Var.c;
        String str7 = dsVar.f;
        String str8 = dsVar.g;
        String str9 = sn5Var.c().a;
        if (dsVar.d != null) {
            i = 4;
        } else {
            i = 1;
        }
        pb0 pb0Var = new pb0(str6, str7, str8, str9, ht2.h(i), dsVar.h);
        String str10 = Build.VERSION.RELEASE;
        String str11 = Build.VERSION.CODENAME;
        rb0 rb0Var = new rb0(po2.i());
        Context context = this.a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        no2 no2Var = no2.a;
        String str12 = Build.CPU_ABI;
        if (TextUtils.isEmpty(str12)) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Architecture#getValue()::Build.CPU_ABI returned null or empty", null);
            }
        } else {
            no2 no2Var2 = (no2) no2.b.get(str12.toLowerCase(locale));
            if (no2Var2 != null) {
                no2Var = no2Var2;
            }
        }
        int ordinal = no2Var.ordinal();
        String str13 = Build.MODEL;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long a = po2.a(context);
        boolean h = po2.h();
        int d = po2.d();
        String str14 = Build.MANUFACTURER;
        String str15 = Build.PRODUCT;
        this.j.d(str, currentTimeMillis, new ob0(pb0Var, rb0Var, new qb0(ordinal, availableProcessors, d, a, blockCount, h)));
        if (bool.booleanValue() && str != null) {
            je4 je4Var = this.d;
            synchronized (((String) je4Var.a)) {
                je4Var.a = str;
                str4 = str15;
                str5 = str13;
                str2 = str11;
                str3 = str14;
                i2 = 4;
                ((n13) ((oz6) je4Var.c).c).a(new gwa(je4Var, str, ((rz5) ((AtomicMarkableReference) ((bj4) je4Var.d).b).getReference()).a(), ((rd9) je4Var.f).g(), (byte) 21));
            }
        } else {
            str2 = str11;
            str3 = str14;
            str4 = str15;
            str5 = str13;
            i2 = 4;
        }
        si2 si2Var = this.i;
        ((gd4) si2Var.c).a();
        si2Var.c = si2.f;
        if (str != null) {
            si2Var.c = new f39(((je4) si2Var.b).b(str, "userlog"));
        }
        this.l.b(str);
        yca ycaVar = this.m;
        i13 i13Var = ycaVar.a;
        Charset charset = h13.a;
        ?? obj = new Object();
        obj.a = "20.1.1";
        ds dsVar2 = i13Var.c;
        String str16 = dsVar2.a;
        if (str16 != null) {
            obj.b = str16;
            sn5 sn5Var2 = i13Var.b;
            String str17 = sn5Var2.c().a;
            if (str17 != null) {
                obj.d = str17;
                obj.e = sn5Var2.c().b;
                obj.f = sn5Var2.c().c;
                String str18 = dsVar2.f;
                if (str18 != null) {
                    obj.h = str18;
                    String str19 = dsVar2.g;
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
                            String str20 = i13.g;
                            if (str20 != null) {
                                obj2.a = str20;
                                String str21 = sn5Var2.c;
                                if (str21 != null) {
                                    si2 si2Var2 = dsVar2.h;
                                    String str22 = sn5Var2.c().a;
                                    j5 j5Var = (j5) si2Var2.c;
                                    if (j5Var == null) {
                                        j5Var = new j5(si2Var2);
                                        si2Var2.c = j5Var;
                                    }
                                    j5 j5Var2 = j5Var;
                                    String str23 = j5Var.a;
                                    if (j5Var2 == null) {
                                        j5Var2 = new j5(si2Var2);
                                        si2Var2.c = j5Var2;
                                    }
                                    obj2.g = new o90(str21, str18, str19, str22, str23, j5Var2.b);
                                    ?? obj3 = new Object();
                                    obj3.a = 3;
                                    obj3.e = (byte) (obj3.e | 1);
                                    if (str10 != null) {
                                        obj3.b = str10;
                                        if (str2 != null) {
                                            obj3.c = str2;
                                            obj3.d = po2.i();
                                            obj3.e = (byte) (obj3.e | 2);
                                            obj2.i = obj3.a();
                                            StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
                                            int i4 = 7;
                                            if (!TextUtils.isEmpty(str12) && (num = (Integer) i13.f.get(str12.toLowerCase(locale))) != null) {
                                                i4 = num.intValue();
                                            }
                                            int availableProcessors2 = Runtime.getRuntime().availableProcessors();
                                            long a2 = po2.a(i13Var.a);
                                            long blockCount2 = statFs2.getBlockCount() * statFs2.getBlockSize();
                                            boolean h2 = po2.h();
                                            int d2 = po2.d();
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
                                                        c90 a3 = obj.a();
                                                        je4 je4Var2 = ycaVar.b.b;
                                                        n90 n90Var = a3.k;
                                                        if (n90Var == null) {
                                                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                                                Log.d("FirebaseCrashlytics", "Could not get session for report", null);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        String str26 = n90Var.b;
                                                        try {
                                                            l13.g.getClass();
                                                            l13.g(je4Var2.b(str26, "report"), j13.a.P(a3));
                                                            File b2 = je4Var2.b(str26, "start-time");
                                                            long j = n90Var.d;
                                                            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(b2), l13.e);
                                                            outputStreamWriter.write("");
                                                            b2.setLastModified(j * 1000);
                                                            outputStreamWriter.close();
                                                            return;
                                                        } catch (IOException e) {
                                                            String i5 = b10.i("Could not persist report for session ", str26);
                                                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                                                Log.d("FirebaseCrashlytics", i5, e);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                    }
                                                    w3d.j("Null modelClass");
                                                    return;
                                                }
                                                w3d.j("Null manufacturer");
                                                return;
                                            }
                                            w3d.j("Null model");
                                            return;
                                        }
                                        w3d.j("Null buildVersion");
                                        return;
                                    }
                                    w3d.j("Null version");
                                    return;
                                }
                                w3d.j("Null identifier");
                                return;
                            }
                            w3d.j("Null generator");
                            return;
                        }
                        w3d.j("Null identifier");
                        return;
                    }
                    w3d.j("Null displayVersion");
                    return;
                }
                w3d.j("Null buildVersion");
                return;
            }
            w3d.j("Null installationUuid");
            return;
        }
        w3d.j("Null gmpAppId");
    }

    public final void c(String str) {
        ExecutorService executorService = ((n13) this.e.c).a;
        ProfilingManager profilingManager = (ProfilingManager) this.a.getSystemService(ProfilingManager.class);
        Object[] objArr = {new ProfilingTrigger.Builder(7).build(), new ProfilingTrigger.Builder(8).build()};
        ArrayList arrayList = new ArrayList(2);
        for (int i = 0; i < 2; i++) {
            Object obj = objArr[i];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        profilingManager.addProfilingTriggers(DesugarCollections.unmodifiableList(arrayList));
        profilingManager.registerForAllProfilingResults(executorService, new a03(this, str, (byte) 0));
    }

    public final boolean d(d19 d19Var) {
        boolean z;
        oz6.w();
        m13 m13Var = this.n;
        if (m13Var != null && m13Var.e.get()) {
            z = true;
        } else {
            z = false;
        }
        dee deeVar = dee.b;
        if (z) {
            deeVar.l("Skipping session finalization because a crash has already occurred.", null);
            return false;
        }
        deeVar.k("Finalizing previously open sessions.");
        try {
            a(true, d19Var, true);
            deeVar.k("Closed all previously open sessions.");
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
        int e = po2.e(context, "com.google.firebase.crashlytics.version_control_info", "string");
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
        ClassLoader classLoader = d03.class.getClassLoader();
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
        for (File file : je4.e(((File) this.g.c).listFiles(r))) {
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
                    call = Tasks.call(new ScheduledThreadPoolExecutor(1), new c03(this, parseLong));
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
                    ((bj4) this.d.e).H("com.crashlytics.version-control-info", f);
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
        je4 je4Var = this.m.b.b;
        if (je4.e(((File) je4Var.e).listFiles()).isEmpty() && je4.e(((File) je4Var.f).listFiles()).isEmpty() && je4.e(((File) je4Var.g).listFiles()).isEmpty()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No crash reports are available to be sent.", null);
            }
            taskCompletionSource.trySetResult(Boolean.FALSE);
            return;
        }
        dee deeVar = dee.b;
        deeVar.k("Crash reports are available to be sent.");
        x73 x73Var = this.b;
        if (x73Var.a()) {
            deeVar.h("Automatic data collection is enabled. Allowing upload.");
            taskCompletionSource.trySetResult(Boolean.FALSE);
            c = Tasks.forResult(Boolean.TRUE);
        } else {
            deeVar.h("Automatic data collection is disabled.");
            deeVar.k("Notifying that unsent reports are available.");
            taskCompletionSource.trySetResult(Boolean.TRUE);
            synchronized (x73Var.c) {
                task2 = x73Var.d.getTask();
            }
            Task onSuccessTask = task2.onSuccessTask(new vi7((byte) 16));
            deeVar.h("Waiting for send/deleteUnsentReports to be called.");
            c = pt5.c(onSuccessTask, this.p.getTask());
        }
        c.onSuccessTask((n13) this.e.b, new si2(this, task, false, (byte) 18));
    }
}
