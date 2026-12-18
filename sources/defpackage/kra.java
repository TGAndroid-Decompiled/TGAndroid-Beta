package defpackage;

import android.app.ApplicationExitInfo;
import android.content.Context;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.function.Predicate;
public final class kra {
    public final y33 a;
    public final b43 b;
    public final qc3 c;
    public final yk2 d;
    public final nu2 e;
    public final dx5 f;
    public final p97 g;

    public kra(y33 y33Var, b43 b43Var, qc3 qc3Var, yk2 yk2Var, nu2 nu2Var, dx5 dx5Var, p97 p97Var) {
        this.a = y33Var;
        this.b = b43Var;
        this.c = qc3Var;
        this.d = yk2Var;
        this.e = nu2Var;
        this.f = dx5Var;
        this.g = p97Var;
    }

    public static na0 a(na0 na0Var, yk2 yk2Var, nu2 nu2Var, Map map) {
        Map unmodifiableMap;
        ma0 a = na0Var.a();
        String c = ((qj4) yk2Var.c).c();
        if (c != null) {
            a.f = new ab0(c);
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "No log data to include with this event.", null);
        }
        boolean isEmpty = map.isEmpty();
        pp4 pp4Var = (pp4) nu2Var.d;
        if (isEmpty) {
            unmodifiableMap = ((o96) ((AtomicMarkableReference) pp4Var.b).getReference()).a();
        } else {
            HashMap hashMap = new HashMap(((o96) ((AtomicMarkableReference) pp4Var.b).getReference()).a());
            int i = 0;
            for (Map.Entry entry : map.entrySet()) {
                String b = o96.b(1024, (String) entry.getKey());
                if (hashMap.size() >= 64 && !hashMap.containsKey(b)) {
                    i++;
                } else {
                    hashMap.put(b, o96.b(1024, (String) entry.getValue()));
                }
            }
            if (i > 0) {
                Log.w("FirebaseCrashlytics", "Ignored " + i + " keys when adding event specific keys. Maximum allowable: 1024", null);
            }
            unmodifiableMap = DesugarCollections.unmodifiableMap(hashMap);
        }
        List f = f(unmodifiableMap);
        List f2 = f(((o96) ((AtomicMarkableReference) ((pp4) nu2Var.e).b).getReference()).a());
        if (!f.isEmpty() || !f2.isEmpty()) {
            oa0 a2 = na0Var.c.a();
            a2.b = f;
            a2.c = f2;
            a.d = a2.a();
        }
        return a.a();
    }

    public static t33 b(na0 na0Var, nu2 nu2Var) {
        List g = ((l49) nu2Var.f).g();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < g.size(); i++) {
            x2a x2aVar = (x2a) g.get(i);
            x2aVar.getClass();
            ?? obj = new Object();
            ec0 ec0Var = (ec0) x2aVar;
            String str = ec0Var.e;
            if (str != null) {
                String str2 = ec0Var.b;
                if (str2 != null) {
                    obj.a = new db0(str2, str);
                    String str3 = ec0Var.c;
                    if (str3 != null) {
                        obj.b = str3;
                        obj.c = ec0Var.d;
                        obj.d = ec0Var.f;
                        obj.e = (byte) (obj.e | 1);
                        arrayList.add(obj.a());
                    } else {
                        ild.c("Null parameterKey");
                        return null;
                    }
                } else {
                    ild.c("Null rolloutId");
                    return null;
                }
            } else {
                ild.c("Null variantId");
                return null;
            }
        }
        if (arrayList.isEmpty()) {
            return na0Var;
        }
        ma0 a = na0Var.a();
        a.g = new eb0(arrayList);
        return a.a();
    }

    public static String c(InputStream inputStream) {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[8192];
            while (true) {
                int read = bufferedInputStream.read(bArr);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    String byteArrayOutputStream2 = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
                    byteArrayOutputStream.close();
                    bufferedInputStream.close();
                    return byteArrayOutputStream2;
                }
            }
        } catch (Throwable th) {
            try {
                bufferedInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static kra d(Context context, dx5 dx5Var, wk4 wk4Var, es esVar, yk2 yk2Var, nu2 nu2Var, lu4 lu4Var, le1 le1Var, bb4 bb4Var, p23 p23Var, p97 p97Var) {
        y33 y33Var = new y33(context, dx5Var, esVar, lu4Var, le1Var);
        b43 b43Var = new b43(wk4Var, le1Var, p23Var);
        z33 z33Var = qc3.b;
        ioc.b(context);
        return new kra(y33Var, b43Var, new qc3(new sr9(ioc.a().c(new t71(qc3.c, qc3.d)).a("FIREBASE_CRASHLYTICS_REPORT", new k94("json"), qc3.e), le1Var.c(), bb4Var)), yk2Var, nu2Var, dx5Var, p97Var);
    }

    public static List f(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str != null) {
                String str2 = (String) entry.getValue();
                if (str2 != null) {
                    arrayList.add(new ba0(str, str2));
                } else {
                    ild.c("Null value");
                    return null;
                }
            } else {
                ild.c("Null key");
                return null;
            }
        }
        Collections.sort(arrayList, new lfa((byte) 1));
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public final ApplicationExitInfo e(String str, List list, Predicate predicate) {
        long lastModified = this.b.b.b(str, "start-time").lastModified();
        for (Object obj : list) {
            ApplicationExitInfo a = ffa.a(obj);
            if (a.getTimestamp() >= lastModified && predicate.test(a)) {
                return a;
            }
        }
        return null;
    }

    public final void g(Throwable th, Thread thread, String str, cb4 cb4Var, boolean z) {
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it;
        boolean equals = str.equals("crash");
        long j = cb4Var.b;
        y33 y33Var = this.a;
        Context context = y33Var.a;
        int i = context.getResources().getConfiguration().orientation;
        lu4 lu4Var = y33Var.d;
        Stack stack = new Stack();
        for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
            stack.push(th2);
        }
        Boolean bool = null;
        zjd zjdVar = null;
        while (!stack.isEmpty()) {
            Throwable th3 = (Throwable) stack.pop();
            zjdVar = new zjd(th3.getLocalizedMessage(), th3.getClass().getName(), lu4Var.g(th3.getStackTrace()), zjdVar, (byte) 18);
        }
        zjd zjdVar2 = zjdVar;
        ?? obj = new Object();
        obj.c = str;
        obj.b = j;
        boolean z2 = true;
        obj.a = (byte) (obj.a | 1);
        m33 b = d49.a.b(context);
        int i2 = ((xa0) b).c;
        if (i2 > 0) {
            if (i2 == 100) {
                z2 = false;
            }
            bool = Boolean.valueOf(z2);
        }
        Boolean bool2 = bool;
        ArrayList a = d49.a(context);
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) zjdVar2.d;
        String name = thread.getName();
        if (name != null) {
            List d = y33.d(stackTraceElementArr, 4);
            if (d != null) {
                arrayList.add(new ua0(name, 4, d));
                if (z) {
                    Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = Thread.getAllStackTraces().entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry<Thread, StackTraceElement[]> next = it2.next();
                        Thread key = next.getKey();
                        if (!key.equals(thread)) {
                            StackTraceElement[] g = lu4Var.g(next.getValue());
                            String name2 = key.getName();
                            if (name2 != null) {
                                it = it2;
                                List d2 = y33.d(g, 0);
                                if (d2 != null) {
                                    arrayList.add(new ua0(name2, 0, d2));
                                } else {
                                    ild.c("Null frames");
                                    return;
                                }
                            } else {
                                ild.c("Null name");
                                return;
                            }
                        } else {
                            it = it2;
                        }
                        it2 = it;
                    }
                }
                List unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
                sa0 c = y33.c(zjdVar2, 0);
                ta0 e = y33.e();
                List a2 = y33Var.a();
                if (a2 != null) {
                    obj.d = new pa0(new qa0(unmodifiableList, c, null, null, e, a2), null, null, bool2, b, a, i);
                    obj.e = y33Var.b(i);
                    na0 a3 = obj.a();
                    Map map = cb4Var.c;
                    yk2 yk2Var = this.d;
                    nu2 nu2Var = this.e;
                    t33 b2 = b(a(a3, yk2Var, nu2Var, map), nu2Var);
                    if (!z) {
                        ((d43) this.g.c).a(new ho7(this, b2, cb4Var, equals, (byte) 15));
                        return;
                    } else {
                        this.b.e(b2, cb4Var.a, equals);
                        return;
                    }
                }
                ild.c("Null binaries");
                return;
            }
            ild.c("Null frames");
            return;
        }
        ild.c("Null name");
    }

    public final Task h(Executor executor, String str) {
        boolean z;
        TaskCompletionSource taskCompletionSource;
        ArrayList c = this.b.c();
        ArrayList arrayList = new ArrayList();
        int size = c.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            File file = (File) c.get(i);
            try {
                z33 z33Var = b43.g;
                String f = b43.f(file);
                z33Var.getClass();
                arrayList.add(new x90(z33.j(f), file.getName(), file));
            } catch (IOException e) {
                Log.w("FirebaseCrashlytics", "Could not load report file " + file + "; deleting", e);
                file.delete();
            }
            i = i2;
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj = arrayList.get(i3);
            i3++;
            x90 x90Var = (x90) obj;
            if (str == null || str.equals(x90Var.b)) {
                qc3 qc3Var = this.c;
                w90 w90Var = x90Var.a;
                if (w90Var.f == null || w90Var.g == null) {
                    fq4 b = this.f.b(true);
                    w90 w90Var2 = x90Var.a;
                    String str2 = b.a;
                    v90 a = w90Var2.a();
                    a.e = str2;
                    w90 a2 = a.a();
                    String str3 = b.b;
                    v90 a3 = a2.a();
                    a3.f = str3;
                    x90Var = new x90(a3.a(), x90Var.b, x90Var.c);
                }
                if (str != null) {
                    z = true;
                } else {
                    z = false;
                }
                sr9 sr9Var = qc3Var.a;
                synchronized (sr9Var.f) {
                    taskCompletionSource = new TaskCompletionSource();
                    if (z) {
                        ((AtomicInteger) sr9Var.i.b).getAndIncrement();
                        if (sr9Var.f.size() < sr9Var.e) {
                            ipf ipfVar = ipf.d;
                            ipfVar.F1("Enqueueing report: " + x90Var.b);
                            ipfVar.F1("Queue size: " + sr9Var.f.size());
                            sr9Var.g.execute(new z02(sr9Var, x90Var, taskCompletionSource, (byte) 1));
                            ipfVar.F1("Closing task for report: " + x90Var.b);
                            taskCompletionSource.trySetResult(x90Var);
                        } else {
                            sr9Var.a();
                            String str4 = "Dropping report due to queue being full: " + x90Var.b;
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str4, null);
                            }
                            ((AtomicInteger) sr9Var.i.c).getAndIncrement();
                            taskCompletionSource.trySetResult(x90Var);
                        }
                    } else {
                        sr9Var.b(x90Var, taskCompletionSource);
                    }
                }
                arrayList2.add(taskCompletionSource.getTask().continueWith(executor, new ffa(this, (byte) 5)));
            }
        }
        return Tasks.whenAll(arrayList2);
    }
}
