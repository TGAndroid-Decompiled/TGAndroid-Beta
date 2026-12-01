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
public final class b03 {
    public static final wz2 r = new wz2((byte) 1);
    public static final Charset s = Charset.forName("UTF-8");
    public final Context a;
    public final v73 b;
    public final t07 c;
    public final as2 d;
    public final u07 e;
    public final yo5 f;
    public final df4 g;
    public final cr h;
    public final ni2 i;
    public final d03 j;
    public final rj k;
    public final xz2 l;
    public final zea m;
    public k13 n;
    public final TaskCompletionSource o = new TaskCompletionSource();
    public final TaskCompletionSource p = new TaskCompletionSource();
    public final TaskCompletionSource q = new TaskCompletionSource();

    public b03(Context context, yo5 yo5Var, v73 v73Var, df4 df4Var, t07 t07Var, cr crVar, as2 as2Var, ni2 ni2Var, zea zeaVar, d03 d03Var, rj rjVar, xz2 xz2Var, u07 u07Var) {
        new AtomicBoolean(false);
        this.a = context;
        this.f = yo5Var;
        this.b = v73Var;
        this.g = df4Var;
        this.c = t07Var;
        this.h = crVar;
        this.d = as2Var;
        this.i = ni2Var;
        this.j = d03Var;
        this.k = rjVar;
        this.l = xz2Var;
        this.m = zeaVar;
        this.e = u07Var;
    }

    public final void a(boolean r32, defpackage.uc1 r33, boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b03.a(boolean, uc1, boolean):void");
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
        String i3 = m00.i("Opening a new session with ID ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", i3, null);
        }
        Locale locale = Locale.US;
        yo5 yo5Var = this.f;
        cr crVar = this.h;
        String str6 = yo5Var.c;
        String str7 = crVar.f;
        String str8 = crVar.g;
        String str9 = yo5Var.c().a;
        if (crVar.d != null) {
            i = 4;
        } else {
            i = 1;
        }
        za0 za0Var = new za0(str6, str7, str8, str9, et2.h(i), crVar.h);
        String str10 = Build.VERSION.RELEASE;
        String str11 = Build.VERSION.CODENAME;
        bb0 bb0Var = new bb0(lo2.i());
        Context context = this.a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        jo2 jo2Var = jo2.a;
        String str12 = Build.CPU_ABI;
        if (TextUtils.isEmpty(str12)) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Architecture#getValue()::Build.CPU_ABI returned null or empty", null);
            }
        } else {
            jo2 jo2Var2 = (jo2) jo2.b.get(str12.toLowerCase(locale));
            if (jo2Var2 != null) {
                jo2Var = jo2Var2;
            }
        }
        int ordinal = jo2Var.ordinal();
        String str13 = Build.MODEL;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long a = lo2.a(context);
        boolean h = lo2.h();
        int d = lo2.d();
        String str14 = Build.MANUFACTURER;
        String str15 = Build.PRODUCT;
        this.j.d(str, currentTimeMillis, new ya0(za0Var, bb0Var, new ab0(ordinal, availableProcessors, d, a, blockCount, h)));
        if (bool.booleanValue() && str != null) {
            as2 as2Var = this.d;
            synchronized (((String) as2Var.c)) {
                as2Var.c = str;
                str4 = str15;
                str5 = str13;
                str2 = str11;
                str3 = str14;
                i2 = 4;
                ((l13) ((u07) as2Var.b).c).a(new dxa(as2Var, str, ((w06) ((AtomicMarkableReference) ((wj4) as2Var.d).b).getReference()).a(), ((hm4) as2Var.f).g(), (byte) 22));
            }
        } else {
            str2 = str11;
            str3 = str14;
            str4 = str15;
            str5 = str13;
            i2 = 4;
        }
        ni2 ni2Var = this.i;
        ((ae4) ni2Var.c).a();
        ni2Var.c = ni2.f;
        if (str != null) {
            ni2Var.c = new d59(((df4) ni2Var.b).b(str, "userlog"));
        }
        this.l.b(str);
        zea zeaVar = this.m;
        g13 g13Var = zeaVar.a;
        Charset charset = f13.a;
        ?? obj = new Object();
        obj.a = "20.1.1";
        cr crVar2 = g13Var.c;
        String str16 = crVar2.a;
        if (str16 != null) {
            obj.b = str16;
            yo5 yo5Var2 = g13Var.b;
            String str17 = yo5Var2.c().a;
            if (str17 != null) {
                obj.d = str17;
                obj.e = yo5Var2.c().b;
                obj.f = yo5Var2.c().c;
                String str18 = crVar2.f;
                if (str18 != null) {
                    obj.h = str18;
                    String str19 = crVar2.g;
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
                            String str20 = g13.g;
                            if (str20 != null) {
                                obj2.a = str20;
                                String str21 = yo5Var2.c;
                                if (str21 != null) {
                                    ni2 ni2Var2 = crVar2.h;
                                    String str22 = yo5Var2.c().a;
                                    j5 j5Var = (j5) ni2Var2.c;
                                    if (j5Var == null) {
                                        j5Var = new j5(ni2Var2);
                                        ni2Var2.c = j5Var;
                                    }
                                    j5 j5Var2 = j5Var;
                                    String str23 = j5Var.a;
                                    if (j5Var2 == null) {
                                        j5Var2 = new j5(ni2Var2);
                                        ni2Var2.c = j5Var2;
                                    }
                                    obj2.g = new y80(str21, str18, str19, str22, str23, j5Var2.b);
                                    ?? obj3 = new Object();
                                    obj3.a = 3;
                                    obj3.e = (byte) (obj3.e | 1);
                                    if (str10 != null) {
                                        obj3.b = str10;
                                        if (str2 != null) {
                                            obj3.c = str2;
                                            obj3.d = lo2.i();
                                            obj3.e = (byte) (obj3.e | 2);
                                            obj2.i = obj3.a();
                                            StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
                                            int i4 = 7;
                                            if (!TextUtils.isEmpty(str12) && (num = (Integer) g13.f.get(str12.toLowerCase(locale))) != null) {
                                                i4 = num.intValue();
                                            }
                                            int availableProcessors2 = Runtime.getRuntime().availableProcessors();
                                            long a2 = lo2.a(g13Var.a);
                                            long blockCount2 = statFs2.getBlockCount() * statFs2.getBlockSize();
                                            boolean h2 = lo2.h();
                                            int d2 = lo2.d();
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
                                                        m80 a3 = obj.a();
                                                        df4 df4Var = zeaVar.b.b;
                                                        x80 x80Var = a3.k;
                                                        if (x80Var == null) {
                                                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                                                Log.d("FirebaseCrashlytics", "Could not get session for report", null);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        String str26 = x80Var.b;
                                                        try {
                                                            j13.g.getClass();
                                                            j13.g(df4Var.b(str26, "report"), h13.a.N(a3));
                                                            File b2 = df4Var.b(str26, "start-time");
                                                            long j = x80Var.d;
                                                            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(b2), j13.e);
                                                            outputStreamWriter.write("");
                                                            b2.setLastModified(j * 1000);
                                                            outputStreamWriter.close();
                                                            return;
                                                        } catch (IOException e) {
                                                            String i5 = m00.i("Could not persist report for session ", str26);
                                                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                                                Log.d("FirebaseCrashlytics", i5, e);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                    }
                                                    p5d.j("Null modelClass");
                                                    return;
                                                }
                                                p5d.j("Null manufacturer");
                                                return;
                                            }
                                            p5d.j("Null model");
                                            return;
                                        }
                                        p5d.j("Null buildVersion");
                                        return;
                                    }
                                    p5d.j("Null version");
                                    return;
                                }
                                p5d.j("Null identifier");
                                return;
                            }
                            p5d.j("Null generator");
                            return;
                        }
                        p5d.j("Null identifier");
                        return;
                    }
                    p5d.j("Null displayVersion");
                    return;
                }
                p5d.j("Null buildVersion");
                return;
            }
            p5d.j("Null installationUuid");
            return;
        }
        p5d.j("Null gmpAppId");
    }

    public final void c(String str) {
        ExecutorService executorService = ((l13) this.e.c).a;
        ProfilingManager profilingManager = (ProfilingManager) this.a.getSystemService(ProfilingManager.class);
        Object[] objArr = {new ProfilingTrigger.Builder(7).build(), new ProfilingTrigger.Builder(8).build()};
        ArrayList arrayList = new ArrayList(2);
        for (int i = 0; i < 2; i++) {
            Object obj = objArr[i];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        profilingManager.addProfilingTriggers(DesugarCollections.unmodifiableList(arrayList));
        profilingManager.registerForAllProfilingResults(executorService, new yz2(this, str, (byte) 0));
    }

    public final boolean d(uc1 uc1Var) {
        boolean z;
        u07.y();
        k13 k13Var = this.n;
        if (k13Var != null && k13Var.e.get()) {
            z = true;
        } else {
            z = false;
        }
        jge jgeVar = jge.b;
        if (z) {
            jgeVar.l("Skipping session finalization because a crash has already occurred.", null);
            return false;
        }
        jgeVar.k("Finalizing previously open sessions.");
        try {
            a(true, uc1Var, true);
            jgeVar.k("Closed all previously open sessions.");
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
        int e = lo2.e(context, "com.google.firebase.crashlytics.version_control_info", "string");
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
        ClassLoader classLoader = b03.class.getClassLoader();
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
        for (File file : df4.g(((File) this.g.c).listFiles(r))) {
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
                    call = Tasks.call(new ScheduledThreadPoolExecutor(1), new a03(this, parseLong));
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
                    ((wj4) this.d.e).H("com.crashlytics.version-control-info", f);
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
        df4 df4Var = this.m.b.b;
        if (df4.g(((File) df4Var.e).listFiles()).isEmpty() && df4.g(((File) df4Var.f).listFiles()).isEmpty() && df4.g(((File) df4Var.h).listFiles()).isEmpty()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No crash reports are available to be sent.", null);
            }
            taskCompletionSource.trySetResult(Boolean.FALSE);
            return;
        }
        jge jgeVar = jge.b;
        jgeVar.k("Crash reports are available to be sent.");
        v73 v73Var = this.b;
        if (v73Var.a()) {
            jgeVar.g("Automatic data collection is enabled. Allowing upload.");
            taskCompletionSource.trySetResult(Boolean.FALSE);
            c = Tasks.forResult(Boolean.TRUE);
        } else {
            jgeVar.g("Automatic data collection is disabled.");
            jgeVar.k("Notifying that unsent reports are available.");
            taskCompletionSource.trySetResult(Boolean.TRUE);
            synchronized (v73Var.c) {
                task2 = v73Var.d.getTask();
            }
            Task onSuccessTask = task2.onSuccessTask(new ck7((byte) 16));
            jgeVar.g("Waiting for send/deleteUnsentReports to be called.");
            c = uu5.c(onSuccessTask, this.p.getTask());
        }
        c.onSuccessTask((l13) this.e.b, new ni2(this, task, false, (byte) 18));
    }
}
