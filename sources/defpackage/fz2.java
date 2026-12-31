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
public final class fz2 {
    public static final az2 r = new az2((byte) 1);
    public static final Charset s = Charset.forName("UTF-8");
    public final Context a;
    public final b73 b;
    public final e17 c;
    public final xf4 d;
    public final f17 e;
    public final hp5 f;
    public final xf4 g;
    public final rs h;
    public final uh2 i;
    public final hz2 j;
    public final al k;
    public final bz2 l;
    public final xda m;
    public o03 n;
    public final TaskCompletionSource o = new TaskCompletionSource();
    public final TaskCompletionSource p = new TaskCompletionSource();
    public final TaskCompletionSource q = new TaskCompletionSource();

    public fz2(Context context, hp5 hp5Var, b73 b73Var, xf4 xf4Var, e17 e17Var, rs rsVar, xf4 xf4Var2, uh2 uh2Var, xda xdaVar, hz2 hz2Var, al alVar, bz2 bz2Var, f17 f17Var) {
        new AtomicBoolean(false);
        this.a = context;
        this.f = hp5Var;
        this.b = b73Var;
        this.g = xf4Var;
        this.c = e17Var;
        this.h = rsVar;
        this.d = xf4Var2;
        this.i = uh2Var;
        this.j = hz2Var;
        this.k = alVar;
        this.l = bz2Var;
        this.m = xdaVar;
        this.e = f17Var;
    }

    public final void a(boolean r32, defpackage.n39 r33, boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fz2.a(boolean, n39, boolean):void");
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
        String i3 = c50.i("Opening a new session with ID ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", i3, null);
        }
        Locale locale = Locale.US;
        hp5 hp5Var = this.f;
        rs rsVar = this.h;
        String str6 = hp5Var.c;
        String str7 = rsVar.f;
        String str8 = rsVar.g;
        String str9 = hp5Var.c().a;
        if (rsVar.d != null) {
            i = 4;
        } else {
            i = 1;
        }
        mc0 mc0Var = new mc0(str6, str7, str8, str9, os2.h(i), rsVar.h);
        String str10 = Build.VERSION.RELEASE;
        String str11 = Build.VERSION.CODENAME;
        oc0 oc0Var = new oc0(rn2.i());
        Context context = this.a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        pn2 pn2Var = pn2.a;
        String str12 = Build.CPU_ABI;
        if (TextUtils.isEmpty(str12)) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Architecture#getValue()::Build.CPU_ABI returned null or empty", null);
            }
        } else {
            pn2 pn2Var2 = (pn2) pn2.b.get(str12.toLowerCase(locale));
            if (pn2Var2 != null) {
                pn2Var = pn2Var2;
            }
        }
        int ordinal = pn2Var.ordinal();
        String str13 = Build.MODEL;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long a = rn2.a(context);
        boolean h = rn2.h();
        int d = rn2.d();
        String str14 = Build.MANUFACTURER;
        String str15 = Build.PRODUCT;
        this.j.d(str, currentTimeMillis, new lc0(mc0Var, oc0Var, new nc0(ordinal, availableProcessors, d, a, blockCount, h)));
        if (bool.booleanValue() && str != null) {
            xf4 xf4Var = this.d;
            synchronized (((String) xf4Var.a)) {
                xf4Var.a = str;
                str4 = str15;
                str5 = str13;
                str2 = str11;
                str3 = str14;
                i2 = 4;
                ((p03) ((f17) xf4Var.c).c).a(new cva((Object) xf4Var, str, (Object) ((h16) ((AtomicMarkableReference) ((gk4) xf4Var.d).c).getReference()).a(), (Object) ((zh2) xf4Var.f).a(), (byte) 24));
            }
        } else {
            str2 = str11;
            str3 = str14;
            str4 = str15;
            str5 = str13;
            i2 = 4;
        }
        uh2 uh2Var = this.i;
        ((re4) uh2Var.c).b();
        uh2Var.c = uh2.f;
        if (str != null) {
            uh2Var.c = new r59(((xf4) uh2Var.b).b(str, "userlog"));
        }
        this.l.b(str);
        xda xdaVar = this.m;
        k03 k03Var = xdaVar.a;
        Charset charset = j03.a;
        ?? obj = new Object();
        obj.a = "20.1.1";
        rs rsVar2 = k03Var.c;
        String str16 = rsVar2.a;
        if (str16 != null) {
            obj.b = str16;
            hp5 hp5Var2 = k03Var.b;
            String str17 = hp5Var2.c().a;
            if (str17 != null) {
                obj.d = str17;
                obj.e = hp5Var2.c().b;
                obj.f = hp5Var2.c().c;
                String str18 = rsVar2.f;
                if (str18 != null) {
                    obj.h = str18;
                    String str19 = rsVar2.g;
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
                            String str20 = k03.g;
                            if (str20 != null) {
                                obj2.a = str20;
                                String str21 = hp5Var2.c;
                                if (str21 != null) {
                                    e17 e17Var = rsVar2.h;
                                    String str22 = hp5Var2.c().a;
                                    i13 i13Var = (i13) e17Var.c;
                                    if (i13Var == null) {
                                        i13Var = new i13(e17Var);
                                        e17Var.c = i13Var;
                                    }
                                    i13 i13Var2 = i13Var;
                                    String str23 = i13Var.b;
                                    if (i13Var2 == null) {
                                        i13Var2 = new i13(e17Var);
                                        e17Var.c = i13Var2;
                                    }
                                    obj2.g = new la0(str21, str18, str19, str22, str23, i13Var2.c);
                                    ?? obj3 = new Object();
                                    obj3.a = 3;
                                    obj3.e = (byte) (obj3.e | 1);
                                    if (str10 != null) {
                                        obj3.b = str10;
                                        if (str2 != null) {
                                            obj3.c = str2;
                                            obj3.d = rn2.i();
                                            obj3.e = (byte) (obj3.e | 2);
                                            obj2.i = obj3.a();
                                            StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
                                            int i4 = 7;
                                            if (!TextUtils.isEmpty(str12) && (num = (Integer) k03.f.get(str12.toLowerCase(locale))) != null) {
                                                i4 = num.intValue();
                                            }
                                            int availableProcessors2 = Runtime.getRuntime().availableProcessors();
                                            long a2 = rn2.a(k03Var.a);
                                            long blockCount2 = statFs2.getBlockCount() * statFs2.getBlockSize();
                                            boolean h2 = rn2.h();
                                            int d2 = rn2.d();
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
                                                        z90 a3 = obj.a();
                                                        xf4 xf4Var2 = xdaVar.b.b;
                                                        ka0 ka0Var = a3.k;
                                                        if (ka0Var == null) {
                                                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                                                Log.d("FirebaseCrashlytics", "Could not get session for report", null);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        String str26 = ka0Var.b;
                                                        try {
                                                            n03.g.getClass();
                                                            n03.g(xf4Var2.b(str26, "report"), l03.a.m(a3));
                                                            File b2 = xf4Var2.b(str26, "start-time");
                                                            long j = ka0Var.d;
                                                            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(b2), n03.e);
                                                            outputStreamWriter.write("");
                                                            b2.setLastModified(j * 1000);
                                                            outputStreamWriter.close();
                                                            return;
                                                        } catch (IOException e) {
                                                            String i5 = c50.i("Could not persist report for session ", str26);
                                                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                                                Log.d("FirebaseCrashlytics", i5, e);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                    }
                                                    scg.i("Null modelClass");
                                                    return;
                                                }
                                                scg.i("Null manufacturer");
                                                return;
                                            }
                                            scg.i("Null model");
                                            return;
                                        }
                                        scg.i("Null buildVersion");
                                        return;
                                    }
                                    scg.i("Null version");
                                    return;
                                }
                                scg.i("Null identifier");
                                return;
                            }
                            scg.i("Null generator");
                            return;
                        }
                        scg.i("Null identifier");
                        return;
                    }
                    scg.i("Null displayVersion");
                    return;
                }
                scg.i("Null buildVersion");
                return;
            }
            scg.i("Null installationUuid");
            return;
        }
        scg.i("Null gmpAppId");
    }

    public final void c(String str) {
        ExecutorService executorService = ((p03) this.e.c).a;
        ProfilingManager profilingManager = (ProfilingManager) this.a.getSystemService(ProfilingManager.class);
        Object[] objArr = {new ProfilingTrigger.Builder(7).build(), new ProfilingTrigger.Builder(8).build()};
        ArrayList arrayList = new ArrayList(2);
        for (int i = 0; i < 2; i++) {
            Object obj = objArr[i];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        profilingManager.addProfilingTriggers(DesugarCollections.unmodifiableList(arrayList));
        profilingManager.registerForAllProfilingResults(executorService, new cz2(this, str, (byte) 0));
    }

    public final boolean d(n39 n39Var) {
        boolean z;
        f17.r();
        o03 o03Var = this.n;
        if (o03Var != null && o03Var.e.get()) {
            z = true;
        } else {
            z = false;
        }
        qci qciVar = qci.d;
        if (z) {
            qciVar.j("Skipping session finalization because a crash has already occurred.", null);
            return false;
        }
        qciVar.h("Finalizing previously open sessions.");
        try {
            a(true, n39Var, true);
            qciVar.h("Closed all previously open sessions.");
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
        int e = rn2.e(context, "com.google.firebase.crashlytics.version_control_info", "string");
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
        ClassLoader classLoader = fz2.class.getClassLoader();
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
        for (File file : xf4.e(((File) this.g.c).listFiles(r))) {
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
                    call = Tasks.call(new ScheduledThreadPoolExecutor(1), new ez2(this, parseLong));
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
                    ((gk4) this.d.e).V("com.crashlytics.version-control-info", f);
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
        xf4 xf4Var = this.m.b.b;
        if (xf4.e(((File) xf4Var.e).listFiles()).isEmpty() && xf4.e(((File) xf4Var.f).listFiles()).isEmpty() && xf4.e(((File) xf4Var.h).listFiles()).isEmpty()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No crash reports are available to be sent.", null);
            }
            taskCompletionSource.trySetResult(Boolean.FALSE);
            return;
        }
        qci qciVar = qci.d;
        qciVar.h("Crash reports are available to be sent.");
        b73 b73Var = this.b;
        if (b73Var.a()) {
            qciVar.g("Automatic data collection is enabled. Allowing upload.");
            taskCompletionSource.trySetResult(Boolean.FALSE);
            c = Tasks.forResult(Boolean.TRUE);
        } else {
            qciVar.g("Automatic data collection is disabled.");
            qciVar.h("Notifying that unsent reports are available.");
            taskCompletionSource.trySetResult(Boolean.TRUE);
            synchronized (b73Var.c) {
                task2 = b73Var.d.getTask();
            }
            Task onSuccessTask = task2.onSuccessTask(new hsi((byte) 16));
            qciVar.g("Waiting for send/deleteUnsentReports to be called.");
            c = do6.c(onSuccessTask, this.p.getTask());
        }
        c.onSuccessTask((p03) this.e.b, new uh2(this, task, (byte) 22));
    }
}
