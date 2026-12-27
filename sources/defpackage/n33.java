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
public final class n33 {
    public static final i33 r = new i33((byte) 1);
    public static final Charset s = Charset.forName("UTF-8");
    public final Context a;
    public final mb3 b;
    public final sa7 c;
    public final tl4 d;
    public final ta7 e;
    public final by5 f;
    public final tl4 g;
    public final ct h;
    public final sl2 i;
    public final q33 j;
    public final ll k;
    public final j33 l;
    public final tsa m;
    public x43 n;
    public final TaskCompletionSource o = new TaskCompletionSource();
    public final TaskCompletionSource p = new TaskCompletionSource();
    public final TaskCompletionSource q = new TaskCompletionSource();

    public n33(Context context, by5 by5Var, mb3 mb3Var, tl4 tl4Var, sa7 sa7Var, ct ctVar, tl4 tl4Var2, sl2 sl2Var, tsa tsaVar, q33 q33Var, ll llVar, j33 j33Var, ta7 ta7Var) {
        new AtomicBoolean(false);
        this.a = context;
        this.f = by5Var;
        this.b = mb3Var;
        this.g = tl4Var;
        this.c = sa7Var;
        this.h = ctVar;
        this.d = tl4Var2;
        this.i = sl2Var;
        this.j = q33Var;
        this.k = llVar;
        this.l = j33Var;
        this.m = tsaVar;
        this.e = ta7Var;
    }

    public final void a(boolean r32, defpackage.ff1 r33, boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n33.a(boolean, ff1, boolean):void");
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
        String i3 = w50.i("Opening a new session with ID ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", i3, null);
        }
        Locale locale = Locale.US;
        by5 by5Var = this.f;
        ct ctVar = this.h;
        String str6 = by5Var.c;
        String str7 = ctVar.f;
        String str8 = ctVar.g;
        String str9 = by5Var.c().a;
        if (ctVar.d != null) {
            i = 4;
        } else {
            i = 1;
        }
        hd0 hd0Var = new hd0(str6, str7, str8, str9, sw2.h(i), ctVar.h);
        String str10 = Build.VERSION.RELEASE;
        String str11 = Build.VERSION.CODENAME;
        jd0 jd0Var = new jd0(tr2.i());
        Context context = this.a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        rr2 rr2Var = rr2.a;
        String str12 = Build.CPU_ABI;
        if (TextUtils.isEmpty(str12)) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Architecture#getValue()::Build.CPU_ABI returned null or empty", null);
            }
        } else {
            rr2 rr2Var2 = (rr2) rr2.b.get(str12.toLowerCase(locale));
            if (rr2Var2 != null) {
                rr2Var = rr2Var2;
            }
        }
        int ordinal = rr2Var.ordinal();
        String str13 = Build.MODEL;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long a = tr2.a(context);
        boolean h = tr2.h();
        int d = tr2.d();
        String str14 = Build.MANUFACTURER;
        String str15 = Build.PRODUCT;
        this.j.d(str, currentTimeMillis, new gd0(hd0Var, jd0Var, new id0(ordinal, availableProcessors, d, a, blockCount, h)));
        if (bool.booleanValue() && str != null) {
            tl4 tl4Var = this.d;
            synchronized (((String) tl4Var.a)) {
                tl4Var.a = str;
                str4 = str15;
                str5 = str13;
                str2 = str11;
                str3 = str14;
                i2 = 4;
                ((y43) ((ta7) tl4Var.c).c).a(new nbb(tl4Var, str, ((oa6) ((AtomicMarkableReference) ((mq4) tl4Var.d).b).getReference()).a(), ((ys4) tl4Var.f).i(), (byte) 23));
            }
        } else {
            str2 = str11;
            str3 = str14;
            str4 = str15;
            str5 = str13;
            i2 = 4;
        }
        sl2 sl2Var = this.i;
        ((nk4) sl2Var.c).b();
        sl2Var.c = sl2.f;
        if (str != null) {
            sl2Var.c = new ei9(((tl4) sl2Var.b).b(str, "userlog"));
        }
        this.l.b(str);
        tsa tsaVar = this.m;
        t43 t43Var = tsaVar.a;
        Charset charset = s43.a;
        ?? obj = new Object();
        obj.a = "20.1.1";
        ct ctVar2 = t43Var.c;
        String str16 = ctVar2.a;
        if (str16 != null) {
            obj.b = str16;
            by5 by5Var2 = t43Var.b;
            String str17 = by5Var2.c().a;
            if (str17 != null) {
                obj.d = str17;
                obj.e = by5Var2.c().b;
                obj.f = by5Var2.c().c;
                String str18 = ctVar2.f;
                if (str18 != null) {
                    obj.h = str18;
                    String str19 = ctVar2.g;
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
                            String str20 = t43.g;
                            if (str20 != null) {
                                obj2.a = str20;
                                String str21 = by5Var2.c;
                                if (str21 != null) {
                                    sa7 sa7Var = ctVar2.h;
                                    String str22 = by5Var2.c().a;
                                    r53 r53Var = (r53) sa7Var.c;
                                    if (r53Var == null) {
                                        r53Var = new r53(sa7Var);
                                        sa7Var.c = r53Var;
                                    }
                                    r53 r53Var2 = r53Var;
                                    String str23 = r53Var.b;
                                    if (r53Var2 == null) {
                                        r53Var2 = new r53(sa7Var);
                                        sa7Var.c = r53Var2;
                                    }
                                    obj2.g = new gb0(str21, str18, str19, str22, str23, r53Var2.c);
                                    ?? obj3 = new Object();
                                    obj3.a = 3;
                                    obj3.e = (byte) (obj3.e | 1);
                                    if (str10 != null) {
                                        obj3.b = str10;
                                        if (str2 != null) {
                                            obj3.c = str2;
                                            obj3.d = tr2.i();
                                            obj3.e = (byte) (obj3.e | 2);
                                            obj2.i = obj3.a();
                                            StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
                                            int i4 = 7;
                                            if (!TextUtils.isEmpty(str12) && (num = (Integer) t43.f.get(str12.toLowerCase(locale))) != null) {
                                                i4 = num.intValue();
                                            }
                                            int availableProcessors2 = Runtime.getRuntime().availableProcessors();
                                            long a2 = tr2.a(t43Var.a);
                                            long blockCount2 = statFs2.getBlockCount() * statFs2.getBlockSize();
                                            boolean h2 = tr2.h();
                                            int d2 = tr2.d();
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
                                                        ua0 a3 = obj.a();
                                                        tl4 tl4Var2 = tsaVar.b.b;
                                                        fb0 fb0Var = a3.k;
                                                        if (fb0Var == null) {
                                                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                                                Log.d("FirebaseCrashlytics", "Could not get session for report", null);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        String str26 = fb0Var.b;
                                                        try {
                                                            w43.g.getClass();
                                                            w43.g(tl4Var2.b(str26, "report"), u43.a.m(a3));
                                                            File b2 = tl4Var2.b(str26, "start-time");
                                                            long j = fb0Var.d;
                                                            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(b2), w43.e);
                                                            outputStreamWriter.write("");
                                                            b2.setLastModified(j * 1000);
                                                            outputStreamWriter.close();
                                                            return;
                                                        } catch (IOException e) {
                                                            String i5 = w50.i("Could not persist report for session ", str26);
                                                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                                                Log.d("FirebaseCrashlytics", i5, e);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                    }
                                                    yaf.i("Null modelClass");
                                                    return;
                                                }
                                                yaf.i("Null manufacturer");
                                                return;
                                            }
                                            yaf.i("Null model");
                                            return;
                                        }
                                        yaf.i("Null buildVersion");
                                        return;
                                    }
                                    yaf.i("Null version");
                                    return;
                                }
                                yaf.i("Null identifier");
                                return;
                            }
                            yaf.i("Null generator");
                            return;
                        }
                        yaf.i("Null identifier");
                        return;
                    }
                    yaf.i("Null displayVersion");
                    return;
                }
                yaf.i("Null buildVersion");
                return;
            }
            yaf.i("Null installationUuid");
            return;
        }
        yaf.i("Null gmpAppId");
    }

    public final void c(String str) {
        ExecutorService executorService = ((y43) this.e.c).a;
        ProfilingManager profilingManager = (ProfilingManager) this.a.getSystemService(ProfilingManager.class);
        Object[] objArr = {new ProfilingTrigger.Builder(7).build(), new ProfilingTrigger.Builder(8).build()};
        ArrayList arrayList = new ArrayList(2);
        for (int i = 0; i < 2; i++) {
            Object obj = objArr[i];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        profilingManager.addProfilingTriggers(DesugarCollections.unmodifiableList(arrayList));
        profilingManager.registerForAllProfilingResults(executorService, new k33(this, str, (byte) 0));
    }

    public final boolean d(ff1 ff1Var) {
        boolean z;
        ta7.t();
        x43 x43Var = this.n;
        if (x43Var != null && x43Var.e.get()) {
            z = true;
        } else {
            z = false;
        }
        bbh bbhVar = bbh.d;
        if (z) {
            bbhVar.z4("Skipping session finalization because a crash has already occurred.", null);
            return false;
        }
        bbhVar.w4("Finalizing previously open sessions.");
        try {
            a(true, ff1Var, true);
            bbhVar.w4("Closed all previously open sessions.");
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
        int e = tr2.e(context, "com.google.firebase.crashlytics.version_control_info", "string");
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
        ClassLoader classLoader = n33.class.getClassLoader();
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
        for (File file : tl4.e(((File) this.g.c).listFiles(r))) {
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
                    call = Tasks.call(new ScheduledThreadPoolExecutor(1), new m33(this, parseLong));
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
                    ((mq4) this.d.e).F("com.crashlytics.version-control-info", f);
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
        tl4 tl4Var = this.m.b.b;
        if (tl4.e(((File) tl4Var.e).listFiles()).isEmpty() && tl4.e(((File) tl4Var.f).listFiles()).isEmpty() && tl4.e(((File) tl4Var.h).listFiles()).isEmpty()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No crash reports are available to be sent.", null);
            }
            taskCompletionSource.trySetResult(Boolean.FALSE);
            return;
        }
        bbh bbhVar = bbh.d;
        bbhVar.w4("Crash reports are available to be sent.");
        mb3 mb3Var = this.b;
        if (mb3Var.a()) {
            bbhVar.D1("Automatic data collection is enabled. Allowing upload.");
            taskCompletionSource.trySetResult(Boolean.FALSE);
            c = Tasks.forResult(Boolean.TRUE);
        } else {
            bbhVar.D1("Automatic data collection is disabled.");
            bbhVar.w4("Notifying that unsent reports are available.");
            taskCompletionSource.trySetResult(Boolean.TRUE);
            synchronized (mb3Var.c) {
                task2 = mb3Var.d.getTask();
            }
            Task onSuccessTask = task2.onSuccessTask(new ihh((byte) 16));
            bbhVar.D1("Waiting for send/deleteUnsentReports to be called.");
            c = nx6.c(onSuccessTask, this.p.getTask());
        }
        c.onSuccessTask((y43) this.e.b, new sl2(this, task, (byte) 17));
    }
}
