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
public final class e13 {
    public static final z03 r = new z03((byte) 1);
    public static final Charset s = Charset.forName("UTF-8");
    public final Context a;
    public final y83 b;
    public final i37 c;
    public final xs2 d;
    public final j37 e;
    public final mr5 f;
    public final rg4 g;
    public final cs h;
    public final jj2 i;
    public final g13 j;
    public final mk k;
    public final a13 l;
    public final fia m;
    public n23 n;
    public final TaskCompletionSource o = new TaskCompletionSource();
    public final TaskCompletionSource p = new TaskCompletionSource();
    public final TaskCompletionSource q = new TaskCompletionSource();

    public e13(Context context, mr5 mr5Var, y83 y83Var, rg4 rg4Var, i37 i37Var, cs csVar, xs2 xs2Var, jj2 jj2Var, fia fiaVar, g13 g13Var, mk mkVar, a13 a13Var, j37 j37Var) {
        new AtomicBoolean(false);
        this.a = context;
        this.f = mr5Var;
        this.b = y83Var;
        this.g = rg4Var;
        this.c = i37Var;
        this.h = csVar;
        this.d = xs2Var;
        this.i = jj2Var;
        this.j = g13Var;
        this.k = mkVar;
        this.l = a13Var;
        this.m = fiaVar;
        this.e = j37Var;
    }

    public final void a(boolean r32, defpackage.rd1 r33, boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e13.a(boolean, rd1, boolean):void");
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
        String i3 = k10.i("Opening a new session with ID ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", i3, null);
        }
        Locale locale = Locale.US;
        mr5 mr5Var = this.f;
        cs csVar = this.h;
        String str6 = mr5Var.c;
        String str7 = csVar.f;
        String str8 = csVar.g;
        String str9 = mr5Var.c().a;
        if (csVar.d != null) {
            i = 4;
        } else {
            i = 1;
        }
        xb0 xb0Var = new xb0(str6, str7, str8, str9, lu2.f(i), csVar.h);
        String str10 = Build.VERSION.RELEASE;
        String str11 = Build.VERSION.CODENAME;
        zb0 zb0Var = new zb0(ip2.i());
        Context context = this.a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        gp2 gp2Var = gp2.a;
        String str12 = Build.CPU_ABI;
        if (TextUtils.isEmpty(str12)) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Architecture#getValue()::Build.CPU_ABI returned null or empty", null);
            }
        } else {
            gp2 gp2Var2 = (gp2) gp2.b.get(str12.toLowerCase(locale));
            if (gp2Var2 != null) {
                gp2Var = gp2Var2;
            }
        }
        int ordinal = gp2Var.ordinal();
        String str13 = Build.MODEL;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long a = ip2.a(context);
        boolean h = ip2.h();
        int d = ip2.d();
        String str14 = Build.MANUFACTURER;
        String str15 = Build.PRODUCT;
        this.j.d(str, currentTimeMillis, new wb0(xb0Var, zb0Var, new yb0(ordinal, availableProcessors, d, a, blockCount, h)));
        if (bool.booleanValue() && str != null) {
            xs2 xs2Var = this.d;
            synchronized (((String) xs2Var.c)) {
                xs2Var.c = str;
                str4 = str15;
                str5 = str13;
                str2 = str11;
                str3 = str14;
                i2 = 4;
                ((o23) ((j37) xs2Var.b).c).a(new x0b(xs2Var, str, ((l36) ((AtomicMarkableReference) ((hl4) xs2Var.d).b).getReference()).a(), ((kq7) xs2Var.f).g(), (byte) 22));
            }
        } else {
            str2 = str11;
            str3 = str14;
            str4 = str15;
            str5 = str13;
            i2 = 4;
        }
        jj2 jj2Var = this.i;
        ((nf4) jj2Var.c).a();
        jj2Var.c = jj2.f;
        if (str != null) {
            jj2Var.c = new x89(((rg4) jj2Var.b).b(str, "userlog"));
        }
        this.l.b(str);
        fia fiaVar = this.m;
        j23 j23Var = fiaVar.a;
        Charset charset = i23.a;
        ?? obj = new Object();
        obj.a = "20.1.1";
        cs csVar2 = j23Var.c;
        String str16 = csVar2.a;
        if (str16 != null) {
            obj.b = str16;
            mr5 mr5Var2 = j23Var.b;
            String str17 = mr5Var2.c().a;
            if (str17 != null) {
                obj.d = str17;
                obj.e = mr5Var2.c().b;
                obj.f = mr5Var2.c().c;
                String str18 = csVar2.f;
                if (str18 != null) {
                    obj.h = str18;
                    String str19 = csVar2.g;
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
                            String str20 = j23.g;
                            if (str20 != null) {
                                obj2.a = str20;
                                String str21 = mr5Var2.c;
                                if (str21 != null) {
                                    jj2 jj2Var2 = csVar2.h;
                                    String str22 = mr5Var2.c().a;
                                    j5 j5Var = (j5) jj2Var2.c;
                                    if (j5Var == null) {
                                        j5Var = new j5(jj2Var2);
                                        jj2Var2.c = j5Var;
                                    }
                                    j5 j5Var2 = j5Var;
                                    String str23 = j5Var.b;
                                    if (j5Var2 == null) {
                                        j5Var2 = new j5(jj2Var2);
                                        jj2Var2.c = j5Var2;
                                    }
                                    obj2.g = new w90(str21, str18, str19, str22, str23, j5Var2.c);
                                    ?? obj3 = new Object();
                                    obj3.a = 3;
                                    obj3.e = (byte) (obj3.e | 1);
                                    if (str10 != null) {
                                        obj3.b = str10;
                                        if (str2 != null) {
                                            obj3.c = str2;
                                            obj3.d = ip2.i();
                                            obj3.e = (byte) (obj3.e | 2);
                                            obj2.i = obj3.a();
                                            StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
                                            int i4 = 7;
                                            if (!TextUtils.isEmpty(str12) && (num = (Integer) j23.f.get(str12.toLowerCase(locale))) != null) {
                                                i4 = num.intValue();
                                            }
                                            int availableProcessors2 = Runtime.getRuntime().availableProcessors();
                                            long a2 = ip2.a(j23Var.a);
                                            long blockCount2 = statFs2.getBlockCount() * statFs2.getBlockSize();
                                            boolean h2 = ip2.h();
                                            int d2 = ip2.d();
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
                                                        k90 a3 = obj.a();
                                                        rg4 rg4Var = fiaVar.b.b;
                                                        v90 v90Var = a3.k;
                                                        if (v90Var == null) {
                                                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                                                Log.d("FirebaseCrashlytics", "Could not get session for report", null);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        String str26 = v90Var.b;
                                                        try {
                                                            m23.g.getClass();
                                                            m23.g(rg4Var.b(str26, "report"), k23.a.v(a3));
                                                            File b2 = rg4Var.b(str26, "start-time");
                                                            long j = v90Var.d;
                                                            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(b2), m23.e);
                                                            outputStreamWriter.write("");
                                                            b2.setLastModified(j * 1000);
                                                            outputStreamWriter.close();
                                                            return;
                                                        } catch (IOException e) {
                                                            String i5 = k10.i("Could not persist report for session ", str26);
                                                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                                                Log.d("FirebaseCrashlytics", i5, e);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                    }
                                                    c9d.i("Null modelClass");
                                                    return;
                                                }
                                                c9d.i("Null manufacturer");
                                                return;
                                            }
                                            c9d.i("Null model");
                                            return;
                                        }
                                        c9d.i("Null buildVersion");
                                        return;
                                    }
                                    c9d.i("Null version");
                                    return;
                                }
                                c9d.i("Null identifier");
                                return;
                            }
                            c9d.i("Null generator");
                            return;
                        }
                        c9d.i("Null identifier");
                        return;
                    }
                    c9d.i("Null displayVersion");
                    return;
                }
                c9d.i("Null buildVersion");
                return;
            }
            c9d.i("Null installationUuid");
            return;
        }
        c9d.i("Null gmpAppId");
    }

    public final void c(String str) {
        ExecutorService executorService = ((o23) this.e.c).a;
        ProfilingManager profilingManager = (ProfilingManager) this.a.getSystemService(ProfilingManager.class);
        Object[] objArr = {new ProfilingTrigger.Builder(7).build(), new ProfilingTrigger.Builder(8).build()};
        ArrayList arrayList = new ArrayList(2);
        for (int i = 0; i < 2; i++) {
            Object obj = objArr[i];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        profilingManager.addProfilingTriggers(DesugarCollections.unmodifiableList(arrayList));
        profilingManager.registerForAllProfilingResults(executorService, new b13(this, str, (byte) 0));
    }

    public final boolean d(rd1 rd1Var) {
        boolean z;
        j37.x();
        n23 n23Var = this.n;
        if (n23Var != null && n23Var.e.get()) {
            z = true;
        } else {
            z = false;
        }
        yje yjeVar = yje.b;
        if (z) {
            yjeVar.m("Skipping session finalization because a crash has already occurred.", null);
            return false;
        }
        yjeVar.k("Finalizing previously open sessions.");
        try {
            a(true, rd1Var, true);
            yjeVar.k("Closed all previously open sessions.");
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
        int e = ip2.e(context, "com.google.firebase.crashlytics.version_control_info", "string");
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
        ClassLoader classLoader = e13.class.getClassLoader();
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
        for (File file : rg4.g(((File) this.g.c).listFiles(r))) {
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
                    call = Tasks.call(new ScheduledThreadPoolExecutor(1), new d13(this, parseLong));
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
                    ((hl4) this.d.e).H("com.crashlytics.version-control-info", f);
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
        rg4 rg4Var = this.m.b.b;
        if (rg4.g(((File) rg4Var.e).listFiles()).isEmpty() && rg4.g(((File) rg4Var.f).listFiles()).isEmpty() && rg4.g(((File) rg4Var.h).listFiles()).isEmpty()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No crash reports are available to be sent.", null);
            }
            taskCompletionSource.trySetResult(Boolean.FALSE);
            return;
        }
        yje yjeVar = yje.b;
        yjeVar.k("Crash reports are available to be sent.");
        y83 y83Var = this.b;
        if (y83Var.a()) {
            yjeVar.g("Automatic data collection is enabled. Allowing upload.");
            taskCompletionSource.trySetResult(Boolean.FALSE);
            c = Tasks.forResult(Boolean.TRUE);
        } else {
            yjeVar.g("Automatic data collection is disabled.");
            yjeVar.k("Notifying that unsent reports are available.");
            taskCompletionSource.trySetResult(Boolean.TRUE);
            synchronized (y83Var.c) {
                task2 = y83Var.d.getTask();
            }
            Task onSuccessTask = task2.onSuccessTask(new um7((byte) 16));
            yjeVar.g("Waiting for send/deleteUnsentReports to be called.");
            c = hx5.c(onSuccessTask, this.p.getTask());
        }
        c.onSuccessTask((o23) this.e.b, new jj2(this, task, false, (byte) 17));
    }
}
