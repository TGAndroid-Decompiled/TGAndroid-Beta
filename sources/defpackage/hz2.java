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
public final class hz2 {
    public static final bz2 r = new bz2((byte) 1);
    public static final Charset s = Charset.forName("UTF-8");
    public final Context a;
    public final y63 b;
    public final th2 c;
    public final ce4 d;
    public final vy6 e;
    public final xm5 f;
    public final ce4 g;
    public final dr h;
    public final th2 i;
    public final jz2 j;
    public final rj k;
    public final cz2 l;
    public final sca m;
    public q03 n;
    public final TaskCompletionSource o = new TaskCompletionSource();
    public final TaskCompletionSource p = new TaskCompletionSource();
    public final TaskCompletionSource q = new TaskCompletionSource();

    public hz2(Context context, xm5 xm5Var, y63 y63Var, ce4 ce4Var, th2 th2Var, dr drVar, ce4 ce4Var2, th2 th2Var2, sca scaVar, jz2 jz2Var, rj rjVar, cz2 cz2Var, vy6 vy6Var) {
        new AtomicBoolean(false);
        this.a = context;
        this.f = xm5Var;
        this.b = y63Var;
        this.g = ce4Var;
        this.c = th2Var;
        this.h = drVar;
        this.d = ce4Var2;
        this.i = th2Var2;
        this.j = jz2Var;
        this.k = rjVar;
        this.l = cz2Var;
        this.m = scaVar;
        this.e = vy6Var;
    }

    public final void a(boolean r32, defpackage.v09 r33, boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hz2.a(boolean, v09, boolean):void");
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
        xm5 xm5Var = this.f;
        dr drVar = this.h;
        String str6 = xm5Var.c;
        String str7 = drVar.f;
        String str8 = drVar.g;
        String str9 = xm5Var.c().a;
        if (drVar.d != null) {
            i = 4;
        } else {
            i = 1;
        }
        pa0 pa0Var = new pa0(str6, str7, str8, str9, ks2.h(i), drVar.h);
        String str10 = Build.VERSION.RELEASE;
        String str11 = Build.VERSION.CODENAME;
        ra0 ra0Var = new ra0(sn2.i());
        Context context = this.a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        qn2 qn2Var = qn2.a;
        String str12 = Build.CPU_ABI;
        if (TextUtils.isEmpty(str12)) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Architecture#getValue()::Build.CPU_ABI returned null or empty", null);
            }
        } else {
            qn2 qn2Var2 = (qn2) qn2.b.get(str12.toLowerCase(locale));
            if (qn2Var2 != null) {
                qn2Var = qn2Var2;
            }
        }
        int ordinal = qn2Var.ordinal();
        String str13 = Build.MODEL;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long a = sn2.a(context);
        boolean h = sn2.h();
        int d = sn2.d();
        String str14 = Build.MANUFACTURER;
        String str15 = Build.PRODUCT;
        this.j.d(str, currentTimeMillis, new oa0(pa0Var, ra0Var, new qa0(ordinal, availableProcessors, d, a, blockCount, h)));
        if (bool.booleanValue() && str != null) {
            ce4 ce4Var = this.d;
            synchronized (((String) ce4Var.a)) {
                ce4Var.a = str;
                str4 = str15;
                str5 = str13;
                str2 = str11;
                str3 = str14;
                i2 = 4;
                ((r03) ((vy6) ce4Var.c).c).a(new uua(ce4Var, str, ((wy5) ((AtomicMarkableReference) ((si4) ce4Var.d).b).getReference()).a(), ((yh2) ce4Var.f).g(), (byte) 22));
            }
        } else {
            str2 = str11;
            str3 = str14;
            str4 = str15;
            str5 = str13;
            i2 = 4;
        }
        th2 th2Var = this.i;
        ((zc4) th2Var.c).a();
        th2Var.c = th2.f;
        if (str != null) {
            th2Var.c = new y29(((ce4) th2Var.b).b(str, "userlog"));
        }
        this.l.b(str);
        sca scaVar = this.m;
        m03 m03Var = scaVar.a;
        Charset charset = l03.a;
        ?? obj = new Object();
        obj.a = "20.1.1";
        dr drVar2 = m03Var.c;
        String str16 = drVar2.a;
        if (str16 != null) {
            obj.b = str16;
            xm5 xm5Var2 = m03Var.b;
            String str17 = xm5Var2.c().a;
            if (str17 != null) {
                obj.d = str17;
                obj.e = xm5Var2.c().b;
                obj.f = xm5Var2.c().c;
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
                            String str20 = m03.g;
                            if (str20 != null) {
                                obj2.a = str20;
                                String str21 = xm5Var2.c;
                                if (str21 != null) {
                                    uy6 uy6Var = drVar2.h;
                                    String str22 = xm5Var2.c().a;
                                    ff3 ff3Var = (ff3) uy6Var.c;
                                    if (ff3Var == null) {
                                        ff3Var = new ff3(uy6Var);
                                        uy6Var.c = ff3Var;
                                    }
                                    ff3 ff3Var2 = ff3Var;
                                    String str23 = ff3Var.a;
                                    if (ff3Var2 == null) {
                                        ff3Var2 = new ff3(uy6Var);
                                        uy6Var.c = ff3Var2;
                                    }
                                    obj2.g = new o80(str21, str18, str19, str22, str23, ff3Var2.b);
                                    ?? obj3 = new Object();
                                    obj3.a = 3;
                                    obj3.e = (byte) (obj3.e | 1);
                                    if (str10 != null) {
                                        obj3.b = str10;
                                        if (str2 != null) {
                                            obj3.c = str2;
                                            obj3.d = sn2.i();
                                            obj3.e = (byte) (obj3.e | 2);
                                            obj2.i = obj3.a();
                                            StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
                                            int i4 = 7;
                                            if (!TextUtils.isEmpty(str12) && (num = (Integer) m03.f.get(str12.toLowerCase(locale))) != null) {
                                                i4 = num.intValue();
                                            }
                                            int availableProcessors2 = Runtime.getRuntime().availableProcessors();
                                            long a2 = sn2.a(m03Var.a);
                                            long blockCount2 = statFs2.getBlockCount() * statFs2.getBlockSize();
                                            boolean h2 = sn2.h();
                                            int d2 = sn2.d();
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
                                                        ce4 ce4Var2 = scaVar.b.b;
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
                                                            p03.g.getClass();
                                                            p03.g(ce4Var2.b(str26, "report"), n03.a.O(a3));
                                                            File b2 = ce4Var2.b(str26, "start-time");
                                                            long j = n80Var.d;
                                                            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(b2), p03.e);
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
                                                    m6d.h("Null modelClass");
                                                    return;
                                                }
                                                m6d.h("Null manufacturer");
                                                return;
                                            }
                                            m6d.h("Null model");
                                            return;
                                        }
                                        m6d.h("Null buildVersion");
                                        return;
                                    }
                                    m6d.h("Null version");
                                    return;
                                }
                                m6d.h("Null identifier");
                                return;
                            }
                            m6d.h("Null generator");
                            return;
                        }
                        m6d.h("Null identifier");
                        return;
                    }
                    m6d.h("Null displayVersion");
                    return;
                }
                m6d.h("Null buildVersion");
                return;
            }
            m6d.h("Null installationUuid");
            return;
        }
        m6d.h("Null gmpAppId");
    }

    public final void c(String str) {
        ExecutorService executorService = ((r03) this.e.c).a;
        ProfilingManager profilingManager = (ProfilingManager) this.a.getSystemService(ProfilingManager.class);
        Object[] objArr = {new ProfilingTrigger.Builder(7).build(), new ProfilingTrigger.Builder(8).build()};
        ArrayList arrayList = new ArrayList(2);
        for (int i = 0; i < 2; i++) {
            Object obj = objArr[i];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        profilingManager.addProfilingTriggers(DesugarCollections.unmodifiableList(arrayList));
        profilingManager.registerForAllProfilingResults(executorService, new ez2(this, str, (byte) 0));
    }

    public final boolean d(v09 v09Var) {
        boolean z;
        vy6.v();
        q03 q03Var = this.n;
        if (q03Var != null && q03Var.e.get()) {
            z = true;
        } else {
            z = false;
        }
        pde pdeVar = pde.b;
        if (z) {
            pdeVar.l("Skipping session finalization because a crash has already occurred.", null);
            return false;
        }
        pdeVar.k("Finalizing previously open sessions.");
        try {
            a(true, v09Var, true);
            pdeVar.k("Closed all previously open sessions.");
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
        int e = sn2.e(context, "com.google.firebase.crashlytics.version_control_info", "string");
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
        ClassLoader classLoader = hz2.class.getClassLoader();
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
        for (File file : ce4.e(((File) this.g.c).listFiles(r))) {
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
                    call = Tasks.call(new ScheduledThreadPoolExecutor(1), new gz2(this, parseLong));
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
                    ((si4) this.d.e).H("com.crashlytics.version-control-info", f);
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
        ce4 ce4Var = this.m.b.b;
        if (ce4.e(((File) ce4Var.e).listFiles()).isEmpty() && ce4.e(((File) ce4Var.f).listFiles()).isEmpty() && ce4.e(((File) ce4Var.g).listFiles()).isEmpty()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No crash reports are available to be sent.", null);
            }
            taskCompletionSource.trySetResult(Boolean.FALSE);
            return;
        }
        pde pdeVar = pde.b;
        pdeVar.k("Crash reports are available to be sent.");
        y63 y63Var = this.b;
        if (y63Var.a()) {
            pdeVar.f("Automatic data collection is enabled. Allowing upload.");
            taskCompletionSource.trySetResult(Boolean.FALSE);
            c = Tasks.forResult(Boolean.TRUE);
        } else {
            pdeVar.f("Automatic data collection is disabled.");
            pdeVar.k("Notifying that unsent reports are available.");
            taskCompletionSource.trySetResult(Boolean.TRUE);
            synchronized (y63Var.c) {
                task2 = y63Var.d.getTask();
            }
            Task onSuccessTask = task2.onSuccessTask(new zh7((byte) 16));
            pdeVar.f("Waiting for send/deleteUnsentReports to be called.");
            c = us5.c(onSuccessTask, this.p.getTask());
        }
        c.onSuccessTask((r03) this.e.b, new uy6(this, task, (byte) 16));
    }
}
