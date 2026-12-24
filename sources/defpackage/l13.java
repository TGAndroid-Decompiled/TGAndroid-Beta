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
public final class l13 {
    public static final g13 r = new g13((byte) 1);
    public static final Charset s = Charset.forName("UTF-8");
    public final Context a;
    public final f93 b;
    public final vj2 c;
    public final eh4 d;
    public final b57 e;
    public final ws5 f;
    public final eh4 g;
    public final ds h;
    public final vj2 i;
    public final o13 j;
    public final mk k;
    public final h13 l;
    public final lla m;
    public v23 n;
    public final TaskCompletionSource o = new TaskCompletionSource();
    public final TaskCompletionSource p = new TaskCompletionSource();
    public final TaskCompletionSource q = new TaskCompletionSource();

    public l13(Context context, ws5 ws5Var, f93 f93Var, eh4 eh4Var, vj2 vj2Var, ds dsVar, eh4 eh4Var2, vj2 vj2Var2, lla llaVar, o13 o13Var, mk mkVar, h13 h13Var, b57 b57Var) {
        new AtomicBoolean(false);
        this.a = context;
        this.f = ws5Var;
        this.b = f93Var;
        this.g = eh4Var;
        this.c = vj2Var;
        this.h = dsVar;
        this.d = eh4Var2;
        this.i = vj2Var2;
        this.j = o13Var;
        this.k = mkVar;
        this.l = h13Var;
        this.m = llaVar;
        this.e = b57Var;
    }

    public final void a(boolean r32, defpackage.rd1 r33, boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l13.a(boolean, rd1, boolean):void");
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
        String j = o40.j("Opening a new session with ID ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", j, null);
        }
        Locale locale = Locale.US;
        ws5 ws5Var = this.f;
        ds dsVar = this.h;
        String str6 = ws5Var.c;
        String str7 = dsVar.f;
        String str8 = dsVar.g;
        String str9 = ws5Var.c().a;
        if (dsVar.d != null) {
            i = 4;
        } else {
            i = 1;
        }
        yb0 yb0Var = new yb0(str6, str7, str8, str9, xu2.e(i), dsVar.h);
        String str10 = Build.VERSION.RELEASE;
        String str11 = Build.VERSION.CODENAME;
        ac0 ac0Var = new ac0(sp2.i());
        Context context = this.a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        qp2 qp2Var = qp2.a;
        String str12 = Build.CPU_ABI;
        if (TextUtils.isEmpty(str12)) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Architecture#getValue()::Build.CPU_ABI returned null or empty", null);
            }
        } else {
            qp2 qp2Var2 = (qp2) qp2.b.get(str12.toLowerCase(locale));
            if (qp2Var2 != null) {
                qp2Var = qp2Var2;
            }
        }
        int ordinal = qp2Var.ordinal();
        String str13 = Build.MODEL;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long a = sp2.a(context);
        boolean h = sp2.h();
        int d = sp2.d();
        String str14 = Build.MANUFACTURER;
        String str15 = Build.PRODUCT;
        this.j.d(str, currentTimeMillis, new xb0(yb0Var, ac0Var, new zb0(ordinal, availableProcessors, d, a, blockCount, h)));
        if (bool.booleanValue() && str != null) {
            eh4 eh4Var = this.d;
            synchronized (((String) eh4Var.a)) {
                eh4Var.a = str;
                str4 = str15;
                str5 = str13;
                str2 = str11;
                str3 = str14;
                i2 = 4;
                ((w23) ((b57) eh4Var.c).c).a(new x3b(eh4Var, str, ((v46) ((AtomicMarkableReference) ((sl4) eh4Var.d).b).getReference()).a(), ((wl9) eh4Var.f).g(), (byte) 23));
            }
        } else {
            str2 = str11;
            str3 = str14;
            str4 = str15;
            str5 = str13;
            i2 = 4;
        }
        vj2 vj2Var = this.i;
        ((ag4) vj2Var.c).a();
        vj2Var.c = vj2.f;
        if (str != null) {
            vj2Var.c = new qb9(((eh4) vj2Var.b).b(str, "userlog"));
        }
        this.l.b(str);
        lla llaVar = this.m;
        r23 r23Var = llaVar.a;
        Charset charset = q23.a;
        ?? obj = new Object();
        obj.a = "20.1.1";
        ds dsVar2 = r23Var.c;
        String str16 = dsVar2.a;
        if (str16 != null) {
            obj.b = str16;
            ws5 ws5Var2 = r23Var.b;
            String str17 = ws5Var2.c().a;
            if (str17 != null) {
                obj.d = str17;
                obj.e = ws5Var2.c().b;
                obj.f = ws5Var2.c().c;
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
                            String str20 = r23.g;
                            if (str20 != null) {
                                obj2.a = str20;
                                String str21 = ws5Var2.c;
                                if (str21 != null) {
                                    a57 a57Var = dsVar2.h;
                                    String str22 = ws5Var2.c().a;
                                    oh3 oh3Var = (oh3) a57Var.c;
                                    if (oh3Var == null) {
                                        oh3Var = new oh3(a57Var);
                                        a57Var.c = oh3Var;
                                    }
                                    oh3 oh3Var2 = oh3Var;
                                    String str23 = oh3Var.b;
                                    if (oh3Var2 == null) {
                                        oh3Var2 = new oh3(a57Var);
                                        a57Var.c = oh3Var2;
                                    }
                                    obj2.g = new x90(str21, str18, str19, str22, str23, oh3Var2.c);
                                    ?? obj3 = new Object();
                                    obj3.a = 3;
                                    obj3.e = (byte) (obj3.e | 1);
                                    if (str10 != null) {
                                        obj3.b = str10;
                                        if (str2 != null) {
                                            obj3.c = str2;
                                            obj3.d = sp2.i();
                                            obj3.e = (byte) (obj3.e | 2);
                                            obj2.i = obj3.a();
                                            StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
                                            int i3 = 7;
                                            if (!TextUtils.isEmpty(str12) && (num = (Integer) r23.f.get(str12.toLowerCase(locale))) != null) {
                                                i3 = num.intValue();
                                            }
                                            int availableProcessors2 = Runtime.getRuntime().availableProcessors();
                                            long a2 = sp2.a(r23Var.a);
                                            long blockCount2 = statFs2.getBlockCount() * statFs2.getBlockSize();
                                            boolean h2 = sp2.h();
                                            int d2 = sp2.d();
                                            ?? obj4 = new Object();
                                            obj4.a = i3;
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
                                                        l90 a3 = obj.a();
                                                        eh4 eh4Var2 = llaVar.b.b;
                                                        w90 w90Var = a3.k;
                                                        if (w90Var == null) {
                                                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                                                Log.d("FirebaseCrashlytics", "Could not get session for report", null);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        String str26 = w90Var.b;
                                                        try {
                                                            u23.g.getClass();
                                                            u23.g(eh4Var2.b(str26, "report"), s23.a.t(a3));
                                                            File b2 = eh4Var2.b(str26, "start-time");
                                                            long j2 = w90Var.d;
                                                            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(b2), u23.e);
                                                            outputStreamWriter.write("");
                                                            b2.setLastModified(j2 * 1000);
                                                            outputStreamWriter.close();
                                                            return;
                                                        } catch (IOException e) {
                                                            String j3 = o40.j("Could not persist report for session ", str26);
                                                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                                                Log.d("FirebaseCrashlytics", j3, e);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                    }
                                                    hed.e("Null modelClass");
                                                    return;
                                                }
                                                hed.e("Null manufacturer");
                                                return;
                                            }
                                            hed.e("Null model");
                                            return;
                                        }
                                        hed.e("Null buildVersion");
                                        return;
                                    }
                                    hed.e("Null version");
                                    return;
                                }
                                hed.e("Null identifier");
                                return;
                            }
                            hed.e("Null generator");
                            return;
                        }
                        hed.e("Null identifier");
                        return;
                    }
                    hed.e("Null displayVersion");
                    return;
                }
                hed.e("Null buildVersion");
                return;
            }
            hed.e("Null installationUuid");
            return;
        }
        hed.e("Null gmpAppId");
    }

    public final void c(String str) {
        ExecutorService executorService = ((w23) this.e.c).a;
        ProfilingManager profilingManager = (ProfilingManager) this.a.getSystemService(ProfilingManager.class);
        Object[] objArr = {new ProfilingTrigger.Builder(7).build(), new ProfilingTrigger.Builder(8).build()};
        ArrayList arrayList = new ArrayList(2);
        for (int i = 0; i < 2; i++) {
            Object obj = objArr[i];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        profilingManager.addProfilingTriggers(DesugarCollections.unmodifiableList(arrayList));
        profilingManager.registerForAllProfilingResults(executorService, new i13(this, str, (byte) 0));
    }

    public final boolean d(rd1 rd1Var) {
        boolean z;
        b57.u();
        v23 v23Var = this.n;
        if (v23Var != null && v23Var.e.get()) {
            z = true;
        } else {
            z = false;
        }
        gpe gpeVar = gpe.b;
        if (z) {
            gpeVar.m("Skipping session finalization because a crash has already occurred.", null);
            return false;
        }
        gpeVar.l("Finalizing previously open sessions.");
        try {
            a(true, rd1Var, true);
            gpeVar.l("Closed all previously open sessions.");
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
        int e = sp2.e(context, "com.google.firebase.crashlytics.version_control_info", "string");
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
        ClassLoader classLoader = l13.class.getClassLoader();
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
        for (File file : eh4.e(((File) this.g.c).listFiles(r))) {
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
                    call = Tasks.call(new ScheduledThreadPoolExecutor(1), new k13(this, parseLong));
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
                    ((sl4) this.d.e).G("com.crashlytics.version-control-info", f);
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
        eh4 eh4Var = this.m.b.b;
        if (eh4.e(((File) eh4Var.e).listFiles()).isEmpty() && eh4.e(((File) eh4Var.f).listFiles()).isEmpty() && eh4.e(((File) eh4Var.h).listFiles()).isEmpty()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No crash reports are available to be sent.", null);
            }
            taskCompletionSource.trySetResult(Boolean.FALSE);
            return;
        }
        gpe gpeVar = gpe.b;
        gpeVar.l("Crash reports are available to be sent.");
        f93 f93Var = this.b;
        if (f93Var.a()) {
            gpeVar.h("Automatic data collection is enabled. Allowing upload.");
            taskCompletionSource.trySetResult(Boolean.FALSE);
            c = Tasks.forResult(Boolean.TRUE);
        } else {
            gpeVar.h("Automatic data collection is disabled.");
            gpeVar.l("Notifying that unsent reports are available.");
            taskCompletionSource.trySetResult(Boolean.TRUE);
            synchronized (f93Var.c) {
                task2 = f93Var.d.getTask();
            }
            Task onSuccessTask = task2.onSuccessTask(new mo7((byte) 16));
            gpeVar.h("Waiting for send/deleteUnsentReports to be called.");
            c = ry5.c(onSuccessTask, this.p.getTask());
        }
        c.onSuccessTask((w23) this.e.b, new a57(this, task, (byte) 16));
    }
}
