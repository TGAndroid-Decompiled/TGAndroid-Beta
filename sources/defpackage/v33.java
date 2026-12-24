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
public final class v33 {
    public static final q33 r = new q33((byte) 1);
    public static final Charset s = Charset.forName("UTF-8");
    public final Context a;
    public final ub3 b;
    public final ab7 c;
    public final am4 d;
    public final bb7 e;
    public final ky5 f;
    public final am4 g;
    public final et h;
    public final bm2 i;
    public final y33 j;
    public final nl k;
    public final r33 l;
    public final bta m;
    public f53 n;
    public final TaskCompletionSource o = new TaskCompletionSource();
    public final TaskCompletionSource p = new TaskCompletionSource();
    public final TaskCompletionSource q = new TaskCompletionSource();

    public v33(Context context, ky5 ky5Var, ub3 ub3Var, am4 am4Var, ab7 ab7Var, et etVar, am4 am4Var2, bm2 bm2Var, bta btaVar, y33 y33Var, nl nlVar, r33 r33Var, bb7 bb7Var) {
        new AtomicBoolean(false);
        this.a = context;
        this.f = ky5Var;
        this.b = ub3Var;
        this.g = am4Var;
        this.c = ab7Var;
        this.h = etVar;
        this.d = am4Var2;
        this.i = bm2Var;
        this.j = y33Var;
        this.k = nlVar;
        this.l = r33Var;
        this.m = btaVar;
        this.e = bb7Var;
    }

    public final void a(boolean r32, defpackage.lf1 r33, boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v33.a(boolean, lf1, boolean):void");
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
        ky5 ky5Var = this.f;
        et etVar = this.h;
        String str6 = ky5Var.c;
        String str7 = etVar.f;
        String str8 = etVar.g;
        String str9 = ky5Var.c().a;
        if (etVar.d != null) {
            i = 4;
        } else {
            i = 1;
        }
        jd0 jd0Var = new jd0(str6, str7, str8, str9, ax2.h(i), etVar.h);
        String str10 = Build.VERSION.RELEASE;
        String str11 = Build.VERSION.CODENAME;
        ld0 ld0Var = new ld0(bs2.i());
        Context context = this.a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        zr2 zr2Var = zr2.a;
        String str12 = Build.CPU_ABI;
        if (TextUtils.isEmpty(str12)) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Architecture#getValue()::Build.CPU_ABI returned null or empty", null);
            }
        } else {
            zr2 zr2Var2 = (zr2) zr2.b.get(str12.toLowerCase(locale));
            if (zr2Var2 != null) {
                zr2Var = zr2Var2;
            }
        }
        int ordinal = zr2Var.ordinal();
        String str13 = Build.MODEL;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long a = bs2.a(context);
        boolean h = bs2.h();
        int d = bs2.d();
        String str14 = Build.MANUFACTURER;
        String str15 = Build.PRODUCT;
        this.j.d(str, currentTimeMillis, new id0(jd0Var, ld0Var, new kd0(ordinal, availableProcessors, d, a, blockCount, h)));
        if (bool.booleanValue() && str != null) {
            am4 am4Var = this.d;
            synchronized (((String) am4Var.a)) {
                am4Var.a = str;
                str4 = str15;
                str5 = str13;
                str2 = str11;
                str3 = str14;
                i2 = 4;
                ((g53) ((bb7) am4Var.c).c).a(new bbb(am4Var, str, ((wa6) ((AtomicMarkableReference) ((vq4) am4Var.d).b).getReference()).a(), ((m97) am4Var.f).i(), (byte) 24));
            }
        } else {
            str2 = str11;
            str3 = str14;
            str4 = str15;
            str5 = str13;
            i2 = 4;
        }
        bm2 bm2Var = this.i;
        ((uk4) bm2Var.c).b();
        bm2Var.c = bm2.f;
        if (str != null) {
            bm2Var.c = new ki9(((am4) bm2Var.b).b(str, "userlog"));
        }
        this.l.b(str);
        bta btaVar = this.m;
        b53 b53Var = btaVar.a;
        Charset charset = a53.a;
        ?? obj = new Object();
        obj.a = "20.1.1";
        et etVar2 = b53Var.c;
        String str16 = etVar2.a;
        if (str16 != null) {
            obj.b = str16;
            ky5 ky5Var2 = b53Var.b;
            String str17 = ky5Var2.c().a;
            if (str17 != null) {
                obj.d = str17;
                obj.e = ky5Var2.c().b;
                obj.f = ky5Var2.c().c;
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
                            String str20 = b53.g;
                            if (str20 != null) {
                                obj2.a = str20;
                                String str21 = ky5Var2.c;
                                if (str21 != null) {
                                    ab7 ab7Var = etVar2.h;
                                    String str22 = ky5Var2.c().a;
                                    z53 z53Var = (z53) ab7Var.c;
                                    if (z53Var == null) {
                                        z53Var = new z53(ab7Var);
                                        ab7Var.c = z53Var;
                                    }
                                    z53 z53Var2 = z53Var;
                                    String str23 = z53Var.b;
                                    if (z53Var2 == null) {
                                        z53Var2 = new z53(ab7Var);
                                        ab7Var.c = z53Var2;
                                    }
                                    obj2.g = new ib0(str21, str18, str19, str22, str23, z53Var2.c);
                                    ?? obj3 = new Object();
                                    obj3.a = 3;
                                    obj3.e = (byte) (obj3.e | 1);
                                    if (str10 != null) {
                                        obj3.b = str10;
                                        if (str2 != null) {
                                            obj3.c = str2;
                                            obj3.d = bs2.i();
                                            obj3.e = (byte) (obj3.e | 2);
                                            obj2.i = obj3.a();
                                            StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
                                            int i4 = 7;
                                            if (!TextUtils.isEmpty(str12) && (num = (Integer) b53.f.get(str12.toLowerCase(locale))) != null) {
                                                i4 = num.intValue();
                                            }
                                            int availableProcessors2 = Runtime.getRuntime().availableProcessors();
                                            long a2 = bs2.a(b53Var.a);
                                            long blockCount2 = statFs2.getBlockCount() * statFs2.getBlockSize();
                                            boolean h2 = bs2.h();
                                            int d2 = bs2.d();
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
                                                        am4 am4Var2 = btaVar.b.b;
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
                                                            e53.g.getClass();
                                                            e53.g(am4Var2.b(str26, "report"), c53.a.H0(a3));
                                                            File b2 = am4Var2.b(str26, "start-time");
                                                            long j = hb0Var.d;
                                                            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(b2), e53.e);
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
                                                    uod.j("Null modelClass");
                                                    return;
                                                }
                                                uod.j("Null manufacturer");
                                                return;
                                            }
                                            uod.j("Null model");
                                            return;
                                        }
                                        uod.j("Null buildVersion");
                                        return;
                                    }
                                    uod.j("Null version");
                                    return;
                                }
                                uod.j("Null identifier");
                                return;
                            }
                            uod.j("Null generator");
                            return;
                        }
                        uod.j("Null identifier");
                        return;
                    }
                    uod.j("Null displayVersion");
                    return;
                }
                uod.j("Null buildVersion");
                return;
            }
            uod.j("Null installationUuid");
            return;
        }
        uod.j("Null gmpAppId");
    }

    public final void c(String str) {
        ExecutorService executorService = ((g53) this.e.c).a;
        ProfilingManager profilingManager = (ProfilingManager) this.a.getSystemService(ProfilingManager.class);
        Object[] objArr = {new ProfilingTrigger.Builder(7).build(), new ProfilingTrigger.Builder(8).build()};
        ArrayList arrayList = new ArrayList(2);
        for (int i = 0; i < 2; i++) {
            Object obj = objArr[i];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        profilingManager.addProfilingTriggers(DesugarCollections.unmodifiableList(arrayList));
        profilingManager.registerForAllProfilingResults(executorService, new s33(this, str, (byte) 0));
    }

    public final boolean d(lf1 lf1Var) {
        boolean z;
        bb7.q();
        f53 f53Var = this.n;
        if (f53Var != null && f53Var.e.get()) {
            z = true;
        } else {
            z = false;
        }
        vrf vrfVar = vrf.d;
        if (z) {
            vrfVar.z4("Skipping session finalization because a crash has already occurred.", null);
            return false;
        }
        vrfVar.w4("Finalizing previously open sessions.");
        try {
            a(true, lf1Var, true);
            vrfVar.w4("Closed all previously open sessions.");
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
        int e = bs2.e(context, "com.google.firebase.crashlytics.version_control_info", "string");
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
        ClassLoader classLoader = v33.class.getClassLoader();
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
        for (File file : am4.e(((File) this.g.c).listFiles(r))) {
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
                    call = Tasks.call(new ScheduledThreadPoolExecutor(1), new u33(this, parseLong));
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
                    ((vq4) this.d.e).E("com.crashlytics.version-control-info", f);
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
        am4 am4Var = this.m.b.b;
        if (am4.e(((File) am4Var.e).listFiles()).isEmpty() && am4.e(((File) am4Var.f).listFiles()).isEmpty() && am4.e(((File) am4Var.h).listFiles()).isEmpty()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No crash reports are available to be sent.", null);
            }
            taskCompletionSource.trySetResult(Boolean.FALSE);
            return;
        }
        vrf vrfVar = vrf.d;
        vrfVar.w4("Crash reports are available to be sent.");
        ub3 ub3Var = this.b;
        if (ub3Var.a()) {
            vrfVar.F1("Automatic data collection is enabled. Allowing upload.");
            taskCompletionSource.trySetResult(Boolean.FALSE);
            c = Tasks.forResult(Boolean.TRUE);
        } else {
            vrfVar.F1("Automatic data collection is disabled.");
            vrfVar.w4("Notifying that unsent reports are available.");
            taskCompletionSource.trySetResult(Boolean.TRUE);
            synchronized (ub3Var.c) {
                task2 = ub3Var.d.getTask();
            }
            Task onSuccessTask = task2.onSuccessTask(new cyf((byte) 16));
            vrfVar.F1("Waiting for send/deleteUnsentReports to be called.");
            c = q46.c(onSuccessTask, this.p.getTask());
        }
        c.onSuccessTask((g53) this.e.b, new bm2(this, task, (byte) 17));
    }
}
