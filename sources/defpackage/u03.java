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
    public final q83 b;
    public final gj2 c;
    public final bi4 d;
    public final d57 e;
    public final os5 f;
    public final bi4 g;
    public final ps h;
    public final gj2 i;
    public final w03 j;
    public final yk k;
    public final q03 l;
    public final fka m;
    public d23 n;
    public final TaskCompletionSource o = new TaskCompletionSource();
    public final TaskCompletionSource p = new TaskCompletionSource();
    public final TaskCompletionSource q = new TaskCompletionSource();

    public u03(Context context, os5 os5Var, q83 q83Var, bi4 bi4Var, gj2 gj2Var, ps psVar, bi4 bi4Var2, gj2 gj2Var2, fka fkaVar, w03 w03Var, yk ykVar, q03 q03Var, d57 d57Var) {
        new AtomicBoolean(false);
        this.a = context;
        this.f = os5Var;
        this.b = q83Var;
        this.g = bi4Var;
        this.c = gj2Var;
        this.h = psVar;
        this.d = bi4Var2;
        this.i = gj2Var2;
        this.j = w03Var;
        this.k = ykVar;
        this.l = q03Var;
        this.m = fkaVar;
        this.e = d57Var;
    }

    public final void a(boolean r32, defpackage.w89 r33, boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u03.a(boolean, w89, boolean):void");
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
        String i3 = h50.i("Opening a new session with ID ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", i3, null);
        }
        Locale locale = Locale.US;
        os5 os5Var = this.f;
        ps psVar = this.h;
        String str6 = os5Var.c;
        String str7 = psVar.f;
        String str8 = psVar.g;
        String str9 = os5Var.c().a;
        if (psVar.d != null) {
            i = 4;
        } else {
            i = 1;
        }
        rc0 rc0Var = new rc0(str6, str7, str8, str9, eu2.h(i), psVar.h);
        String str10 = Build.VERSION.RELEASE;
        String str11 = Build.VERSION.CODENAME;
        tc0 tc0Var = new tc0(fp2.i());
        Context context = this.a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        dp2 dp2Var = dp2.a;
        String str12 = Build.CPU_ABI;
        if (TextUtils.isEmpty(str12)) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Architecture#getValue()::Build.CPU_ABI returned null or empty", null);
            }
        } else {
            dp2 dp2Var2 = (dp2) dp2.b.get(str12.toLowerCase(locale));
            if (dp2Var2 != null) {
                dp2Var = dp2Var2;
            }
        }
        int ordinal = dp2Var.ordinal();
        String str13 = Build.MODEL;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long a = fp2.a(context);
        boolean h = fp2.h();
        int d = fp2.d();
        String str14 = Build.MANUFACTURER;
        String str15 = Build.PRODUCT;
        this.j.d(str, currentTimeMillis, new qc0(rc0Var, tc0Var, new sc0(ordinal, availableProcessors, d, a, blockCount, h)));
        if (bool.booleanValue() && str != null) {
            bi4 bi4Var = this.d;
            synchronized (((String) bi4Var.a)) {
                bi4Var.a = str;
                str4 = str15;
                str5 = str13;
                str2 = str11;
                str3 = str14;
                i2 = 4;
                ((e23) ((d57) bi4Var.c).c).a(new p1b(bi4Var, str, ((s46) ((AtomicMarkableReference) ((tm4) bi4Var.d).c).getReference()).a(), ((lj2) bi4Var.f).a(), (byte) 24));
            }
        } else {
            str2 = str11;
            str3 = str14;
            str4 = str15;
            str5 = str13;
            i2 = 4;
        }
        gj2 gj2Var = this.i;
        ((vg4) gj2Var.c).a();
        gj2Var.c = gj2.f;
        if (str != null) {
            gj2Var.c = new ya9(((bi4) gj2Var.b).b(str, "userlog"));
        }
        this.l.b(str);
        fka fkaVar = this.m;
        z13 z13Var = fkaVar.a;
        Charset charset = y13.a;
        ?? obj = new Object();
        obj.a = "20.1.1";
        ps psVar2 = z13Var.c;
        String str16 = psVar2.a;
        if (str16 != null) {
            obj.b = str16;
            os5 os5Var2 = z13Var.b;
            String str17 = os5Var2.c().a;
            if (str17 != null) {
                obj.d = str17;
                obj.e = os5Var2.c().b;
                obj.f = os5Var2.c().c;
                String str18 = psVar2.f;
                if (str18 != null) {
                    obj.h = str18;
                    String str19 = psVar2.g;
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
                                String str21 = os5Var2.c;
                                if (str21 != null) {
                                    gj2 gj2Var2 = psVar2.h;
                                    String str22 = os5Var2.c().a;
                                    i5 i5Var = (i5) gj2Var2.c;
                                    if (i5Var == null) {
                                        i5Var = new i5(gj2Var2);
                                        gj2Var2.c = i5Var;
                                    }
                                    i5 i5Var2 = i5Var;
                                    String str23 = i5Var.b;
                                    if (i5Var2 == null) {
                                        i5Var2 = new i5(gj2Var2);
                                        gj2Var2.c = i5Var2;
                                    }
                                    obj2.g = new qa0(str21, str18, str19, str22, str23, i5Var2.c);
                                    ?? obj3 = new Object();
                                    obj3.a = 3;
                                    obj3.e = (byte) (obj3.e | 1);
                                    if (str10 != null) {
                                        obj3.b = str10;
                                        if (str2 != null) {
                                            obj3.c = str2;
                                            obj3.d = fp2.i();
                                            obj3.e = (byte) (obj3.e | 2);
                                            obj2.i = obj3.a();
                                            StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
                                            int i4 = 7;
                                            if (!TextUtils.isEmpty(str12) && (num = (Integer) z13.f.get(str12.toLowerCase(locale))) != null) {
                                                i4 = num.intValue();
                                            }
                                            int availableProcessors2 = Runtime.getRuntime().availableProcessors();
                                            long a2 = fp2.a(z13Var.a);
                                            long blockCount2 = statFs2.getBlockCount() * statFs2.getBlockSize();
                                            boolean h2 = fp2.h();
                                            int d2 = fp2.d();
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
                                                        ea0 a3 = obj.a();
                                                        bi4 bi4Var2 = fkaVar.b.b;
                                                        pa0 pa0Var = a3.k;
                                                        if (pa0Var == null) {
                                                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                                                Log.d("FirebaseCrashlytics", "Could not get session for report", null);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        String str26 = pa0Var.b;
                                                        try {
                                                            c23.g.getClass();
                                                            c23.g(bi4Var2.b(str26, "report"), a23.a.r0(a3));
                                                            File b2 = bi4Var2.b(str26, "start-time");
                                                            long j = pa0Var.d;
                                                            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(b2), c23.e);
                                                            outputStreamWriter.write("");
                                                            b2.setLastModified(j * 1000);
                                                            outputStreamWriter.close();
                                                            return;
                                                        } catch (IOException e) {
                                                            String i5 = h50.i("Could not persist report for session ", str26);
                                                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                                                Log.d("FirebaseCrashlytics", i5, e);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                    }
                                                    i3g.j("Null modelClass");
                                                    return;
                                                }
                                                i3g.j("Null manufacturer");
                                                return;
                                            }
                                            i3g.j("Null model");
                                            return;
                                        }
                                        i3g.j("Null buildVersion");
                                        return;
                                    }
                                    i3g.j("Null version");
                                    return;
                                }
                                i3g.j("Null identifier");
                                return;
                            }
                            i3g.j("Null generator");
                            return;
                        }
                        i3g.j("Null identifier");
                        return;
                    }
                    i3g.j("Null displayVersion");
                    return;
                }
                i3g.j("Null buildVersion");
                return;
            }
            i3g.j("Null installationUuid");
            return;
        }
        i3g.j("Null gmpAppId");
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

    public final boolean d(w89 w89Var) {
        boolean z;
        d57.w();
        d23 d23Var = this.n;
        if (d23Var != null && d23Var.e.get()) {
            z = true;
        } else {
            z = false;
        }
        d5i d5iVar = d5i.d;
        if (z) {
            d5iVar.k("Skipping session finalization because a crash has already occurred.", null);
            return false;
        }
        d5iVar.j("Finalizing previously open sessions.");
        try {
            a(true, w89Var, true);
            d5iVar.j("Closed all previously open sessions.");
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
        int e = fp2.e(context, "com.google.firebase.crashlytics.version_control_info", "string");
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
        for (File file : bi4.e(((File) this.g.c).listFiles(r))) {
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
                    ((tm4) this.d.e).N("com.crashlytics.version-control-info", f);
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
        bi4 bi4Var = this.m.b.b;
        if (bi4.e(((File) bi4Var.e).listFiles()).isEmpty() && bi4.e(((File) bi4Var.f).listFiles()).isEmpty() && bi4.e(((File) bi4Var.h).listFiles()).isEmpty()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No crash reports are available to be sent.", null);
            }
            taskCompletionSource.trySetResult(Boolean.FALSE);
            return;
        }
        d5i d5iVar = d5i.d;
        d5iVar.j("Crash reports are available to be sent.");
        q83 q83Var = this.b;
        if (q83Var.a()) {
            d5iVar.h("Automatic data collection is enabled. Allowing upload.");
            taskCompletionSource.trySetResult(Boolean.FALSE);
            c = Tasks.forResult(Boolean.TRUE);
        } else {
            d5iVar.h("Automatic data collection is disabled.");
            d5iVar.j("Notifying that unsent reports are available.");
            taskCompletionSource.trySetResult(Boolean.TRUE);
            synchronized (q83Var.c) {
                task2 = q83Var.d.getTask();
            }
            Task onSuccessTask = task2.onSuccessTask(new wki((byte) 16));
            d5iVar.h("Waiting for send/deleteUnsentReports to be called.");
            c = wr6.c(onSuccessTask, this.p.getTask());
        }
        c.onSuccessTask((e23) this.e.b, new c57(this, task, false, (byte) 19));
    }
}
