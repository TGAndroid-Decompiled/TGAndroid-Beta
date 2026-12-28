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
public final class s03 {
    public static final n03 r = new n03((byte) 1);
    public static final Charset s = Charset.forName("UTF-8");
    public final Context a;
    public final p83 b;
    public final fj2 c;
    public final ai4 d;
    public final w37 e;
    public final ms5 f;
    public final ai4 g;
    public final ps h;
    public final fj2 i;
    public final v03 j;
    public final yk k;
    public final o03 l;
    public final lia m;
    public c23 n;
    public final TaskCompletionSource o = new TaskCompletionSource();
    public final TaskCompletionSource p = new TaskCompletionSource();
    public final TaskCompletionSource q = new TaskCompletionSource();

    public s03(Context context, ms5 ms5Var, p83 p83Var, ai4 ai4Var, fj2 fj2Var, ps psVar, ai4 ai4Var2, fj2 fj2Var2, lia liaVar, v03 v03Var, yk ykVar, o03 o03Var, w37 w37Var) {
        new AtomicBoolean(false);
        this.a = context;
        this.f = ms5Var;
        this.b = p83Var;
        this.g = ai4Var;
        this.c = fj2Var;
        this.h = psVar;
        this.d = ai4Var2;
        this.i = fj2Var2;
        this.j = v03Var;
        this.k = ykVar;
        this.l = o03Var;
        this.m = liaVar;
        this.e = w37Var;
    }

    public final void a(boolean r32, defpackage.wd1 r33, boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s03.a(boolean, wd1, boolean):void");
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
        ms5 ms5Var = this.f;
        ps psVar = this.h;
        String str6 = ms5Var.c;
        String str7 = psVar.f;
        String str8 = psVar.g;
        String str9 = ms5Var.c().a;
        if (psVar.d != null) {
            i = 4;
        } else {
            i = 1;
        }
        rc0 rc0Var = new rc0(str6, str7, str8, str9, du2.h(i), psVar.h);
        String str10 = Build.VERSION.RELEASE;
        String str11 = Build.VERSION.CODENAME;
        tc0 tc0Var = new tc0(ep2.i());
        Context context = this.a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        cp2 cp2Var = cp2.a;
        String str12 = Build.CPU_ABI;
        if (TextUtils.isEmpty(str12)) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Architecture#getValue()::Build.CPU_ABI returned null or empty", null);
            }
        } else {
            cp2 cp2Var2 = (cp2) cp2.b.get(str12.toLowerCase(locale));
            if (cp2Var2 != null) {
                cp2Var = cp2Var2;
            }
        }
        int ordinal = cp2Var.ordinal();
        String str13 = Build.MODEL;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long a = ep2.a(context);
        boolean h = ep2.h();
        int d = ep2.d();
        String str14 = Build.MANUFACTURER;
        String str15 = Build.PRODUCT;
        this.j.d(str, currentTimeMillis, new qc0(rc0Var, tc0Var, new sc0(ordinal, availableProcessors, d, a, blockCount, h)));
        if (bool.booleanValue() && str != null) {
            ai4 ai4Var = this.d;
            synchronized (((String) ai4Var.a)) {
                ai4Var.a = str;
                str4 = str15;
                str5 = str13;
                str2 = str11;
                str3 = str14;
                i2 = 4;
                ((d23) ((w37) ai4Var.c).c).a(new k0b(ai4Var, str, ((r46) ((AtomicMarkableReference) ((sm4) ai4Var.d).c).getReference()).a(), ((kj2) ai4Var.f).a(), (byte) 23));
            }
        } else {
            str2 = str11;
            str3 = str14;
            str4 = str15;
            str5 = str13;
            i2 = 4;
        }
        fj2 fj2Var = this.i;
        ((ug4) fj2Var.c).a();
        fj2Var.c = fj2.f;
        if (str != null) {
            fj2Var.c = new f99(((ai4) fj2Var.b).b(str, "userlog"));
        }
        this.l.b(str);
        lia liaVar = this.m;
        y13 y13Var = liaVar.a;
        Charset charset = x13.a;
        ?? obj = new Object();
        obj.a = "20.1.1";
        ps psVar2 = y13Var.c;
        String str16 = psVar2.a;
        if (str16 != null) {
            obj.b = str16;
            ms5 ms5Var2 = y13Var.b;
            String str17 = ms5Var2.c().a;
            if (str17 != null) {
                obj.d = str17;
                obj.e = ms5Var2.c().b;
                obj.f = ms5Var2.c().c;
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
                            String str20 = y13.g;
                            if (str20 != null) {
                                obj2.a = str20;
                                String str21 = ms5Var2.c;
                                if (str21 != null) {
                                    fj2 fj2Var2 = psVar2.h;
                                    String str22 = ms5Var2.c().a;
                                    i5 i5Var = (i5) fj2Var2.c;
                                    if (i5Var == null) {
                                        i5Var = new i5(fj2Var2);
                                        fj2Var2.c = i5Var;
                                    }
                                    i5 i5Var2 = i5Var;
                                    String str23 = i5Var.b;
                                    if (i5Var2 == null) {
                                        i5Var2 = new i5(fj2Var2);
                                        fj2Var2.c = i5Var2;
                                    }
                                    obj2.g = new qa0(str21, str18, str19, str22, str23, i5Var2.c);
                                    ?? obj3 = new Object();
                                    obj3.a = 3;
                                    obj3.e = (byte) (obj3.e | 1);
                                    if (str10 != null) {
                                        obj3.b = str10;
                                        if (str2 != null) {
                                            obj3.c = str2;
                                            obj3.d = ep2.i();
                                            obj3.e = (byte) (obj3.e | 2);
                                            obj2.i = obj3.a();
                                            StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
                                            int i4 = 7;
                                            if (!TextUtils.isEmpty(str12) && (num = (Integer) y13.f.get(str12.toLowerCase(locale))) != null) {
                                                i4 = num.intValue();
                                            }
                                            int availableProcessors2 = Runtime.getRuntime().availableProcessors();
                                            long a2 = ep2.a(y13Var.a);
                                            long blockCount2 = statFs2.getBlockCount() * statFs2.getBlockSize();
                                            boolean h2 = ep2.h();
                                            int d2 = ep2.d();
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
                                                        ai4 ai4Var2 = liaVar.b.b;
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
                                                            b23.g.getClass();
                                                            b23.g(ai4Var2.b(str26, "report"), z13.a.t0(a3));
                                                            File b2 = ai4Var2.b(str26, "start-time");
                                                            long j = pa0Var.d;
                                                            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(b2), b23.e);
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
                                                    i1g.h("Null modelClass");
                                                    return;
                                                }
                                                i1g.h("Null manufacturer");
                                                return;
                                            }
                                            i1g.h("Null model");
                                            return;
                                        }
                                        i1g.h("Null buildVersion");
                                        return;
                                    }
                                    i1g.h("Null version");
                                    return;
                                }
                                i1g.h("Null identifier");
                                return;
                            }
                            i1g.h("Null generator");
                            return;
                        }
                        i1g.h("Null identifier");
                        return;
                    }
                    i1g.h("Null displayVersion");
                    return;
                }
                i1g.h("Null buildVersion");
                return;
            }
            i1g.h("Null installationUuid");
            return;
        }
        i1g.h("Null gmpAppId");
    }

    public final void c(String str) {
        ExecutorService executorService = ((d23) this.e.c).a;
        ProfilingManager profilingManager = (ProfilingManager) this.a.getSystemService(ProfilingManager.class);
        Object[] objArr = {new ProfilingTrigger.Builder(7).build(), new ProfilingTrigger.Builder(8).build()};
        ArrayList arrayList = new ArrayList(2);
        for (int i = 0; i < 2; i++) {
            Object obj = objArr[i];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        profilingManager.addProfilingTriggers(DesugarCollections.unmodifiableList(arrayList));
        profilingManager.registerForAllProfilingResults(executorService, new p03(this, str, (byte) 0));
    }

    public final boolean d(wd1 wd1Var) {
        boolean z;
        w37.w();
        c23 c23Var = this.n;
        if (c23Var != null && c23Var.e.get()) {
            z = true;
        } else {
            z = false;
        }
        k1i k1iVar = k1i.d;
        if (z) {
            k1iVar.k("Skipping session finalization because a crash has already occurred.", null);
            return false;
        }
        k1iVar.j("Finalizing previously open sessions.");
        try {
            a(true, wd1Var, true);
            k1iVar.j("Closed all previously open sessions.");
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
        int e = ep2.e(context, "com.google.firebase.crashlytics.version_control_info", "string");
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
        ClassLoader classLoader = s03.class.getClassLoader();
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
        for (File file : ai4.e(((File) this.g.c).listFiles(r))) {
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
                    call = Tasks.call(new ScheduledThreadPoolExecutor(1), new r03(this, parseLong));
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
                    ((sm4) this.d.e).N("com.crashlytics.version-control-info", f);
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
        Task b;
        TaskCompletionSource taskCompletionSource = this.o;
        ai4 ai4Var = this.m.b.b;
        if (ai4.e(((File) ai4Var.e).listFiles()).isEmpty() && ai4.e(((File) ai4Var.f).listFiles()).isEmpty() && ai4.e(((File) ai4Var.h).listFiles()).isEmpty()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No crash reports are available to be sent.", null);
            }
            taskCompletionSource.trySetResult(Boolean.FALSE);
            return;
        }
        k1i k1iVar = k1i.d;
        k1iVar.j("Crash reports are available to be sent.");
        p83 p83Var = this.b;
        if (p83Var.a()) {
            k1iVar.h("Automatic data collection is enabled. Allowing upload.");
            taskCompletionSource.trySetResult(Boolean.FALSE);
            b = Tasks.forResult(Boolean.TRUE);
        } else {
            k1iVar.h("Automatic data collection is disabled.");
            k1iVar.j("Notifying that unsent reports are available.");
            taskCompletionSource.trySetResult(Boolean.TRUE);
            synchronized (p83Var.c) {
                task2 = p83Var.d.getTask();
            }
            Task onSuccessTask = task2.onSuccessTask(new chi((byte) 16));
            k1iVar.h("Waiting for send/deleteUnsentReports to be called.");
            b = or6.b(onSuccessTask, this.p.getTask());
        }
        b.onSuccessTask((d23) this.e.b, new v37(this, task, false, (byte) 19));
    }
}
