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
public final class lja {
    public final t23 a;
    public final w23 b;
    public final kb3 c;
    public final vj2 d;
    public final it2 e;
    public final is5 f;
    public final v37 g;

    public lja(t23 t23Var, w23 w23Var, kb3 kb3Var, vj2 vj2Var, it2 it2Var, is5 is5Var, v37 v37Var) {
        this.a = t23Var;
        this.b = w23Var;
        this.c = kb3Var;
        this.d = vj2Var;
        this.e = it2Var;
        this.f = is5Var;
        this.g = v37Var;
    }

    public static ca0 a(ca0 ca0Var, vj2 vj2Var, it2 it2Var, Map map) {
        Map unmodifiableMap;
        ba0 a = ca0Var.a();
        String b = ((cg4) vj2Var.c).b();
        if (b != null) {
            a.e = new pa0(b);
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "No log data to include with this event.", null);
        }
        boolean isEmpty = map.isEmpty();
        vl4 vl4Var = (vl4) it2Var.d;
        if (isEmpty) {
            unmodifiableMap = ((h46) ((AtomicMarkableReference) vl4Var.b).getReference()).a();
        } else {
            HashMap hashMap = new HashMap(((h46) ((AtomicMarkableReference) vl4Var.b).getReference()).a());
            int i = 0;
            for (Map.Entry entry : map.entrySet()) {
                String b2 = h46.b(1024, (String) entry.getKey());
                if (hashMap.size() >= 64 && !hashMap.containsKey(b2)) {
                    i++;
                } else {
                    hashMap.put(b2, h46.b(1024, (String) entry.getValue()));
                }
            }
            if (i > 0) {
                Log.w("FirebaseCrashlytics", "Ignored " + i + " keys when adding event specific keys. Maximum allowable: 1024", null);
            }
            unmodifiableMap = DesugarCollections.unmodifiableMap(hashMap);
        }
        List f = f(unmodifiableMap);
        List f2 = f(((h46) ((AtomicMarkableReference) ((vl4) it2Var.e).b).getReference()).a());
        if (!f.isEmpty() || !f2.isEmpty()) {
            da0 a2 = ca0Var.c.a();
            a2.b = f;
            a2.c = f2;
            a.c = a2.a();
        }
        return a.a();
    }

    public static o23 b(ca0 ca0Var, it2 it2Var) {
        List g = ((wq7) it2Var.f).g();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < g.size(); i++) {
            xv9 xv9Var = (xv9) g.get(i);
            xv9Var.getClass();
            ?? obj = new Object();
            tb0 tb0Var = (tb0) xv9Var;
            String str = tb0Var.e;
            if (str != null) {
                String str2 = tb0Var.b;
                if (str2 != null) {
                    obj.a = new sa0(str2, str);
                    String str3 = tb0Var.c;
                    if (str3 != null) {
                        obj.b = str3;
                        obj.c = tb0Var.d;
                        obj.d = tb0Var.f;
                        obj.e = (byte) (obj.e | 1);
                        arrayList.add(obj.a());
                    } else {
                        xad.f("Null parameterKey");
                        return null;
                    }
                } else {
                    xad.f("Null rolloutId");
                    return null;
                }
            } else {
                xad.f("Null variantId");
                return null;
            }
        }
        if (arrayList.isEmpty()) {
            return ca0Var;
        }
        ba0 a = ca0Var.a();
        a.f = new ta0(arrayList);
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

    public static lja d(Context context, is5 is5Var, gh4 gh4Var, ds dsVar, vj2 vj2Var, it2 it2Var, qq4 qq4Var, ud1 ud1Var, qq4 qq4Var2, k13 k13Var, v37 v37Var) {
        t23 t23Var = new t23(context, is5Var, dsVar, qq4Var, ud1Var);
        w23 w23Var = new w23(gh4Var, ud1Var, k13Var);
        u23 u23Var = kb3.b;
        pfc.b(context);
        return new lja(t23Var, w23Var, new kb3(new sk9(pfc.a().c(new c71(kb3.c, kb3.d)).a("FIREBASE_CRASHLYTICS_REPORT", new n64("json"), kb3.e), ud1Var.c(), qq4Var2)), vj2Var, it2Var, is5Var, v37Var);
    }

    public static List f(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str != null) {
                String str2 = (String) entry.getValue();
                if (str2 != null) {
                    arrayList.add(new q90(str, str2));
                } else {
                    xad.f("Null value");
                    return null;
                }
            } else {
                xad.f("Null key");
                return null;
            }
        }
        Collections.sort(arrayList, new ns7((byte) 28));
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public final ApplicationExitInfo e(String str, List list, Predicate predicate) {
        long lastModified = this.b.b.b(str, "start-time").lastModified();
        for (Object obj : list) {
            ApplicationExitInfo c = gy9.c(obj);
            if (c.getTimestamp() >= lastModified && predicate.test(c)) {
                return c;
            }
        }
        return null;
    }

    public final void g(Throwable th, Thread thread, String str, e84 e84Var, boolean z) {
        Boolean bool;
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it;
        boolean equals = str.equals("crash");
        long j = e84Var.b;
        t23 t23Var = this.a;
        Context context = t23Var.a;
        int i = context.getResources().getConfiguration().orientation;
        qq4 qq4Var = t23Var.d;
        Stack stack = new Stack();
        for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
            stack.push(th2);
        }
        o9d o9dVar = null;
        while (!stack.isEmpty()) {
            Throwable th3 = (Throwable) stack.pop();
            o9dVar = new o9d(th3.getLocalizedMessage(), th3.getClass().getName(), qq4Var.k(th3.getStackTrace()), o9dVar);
        }
        ?? obj = new Object();
        obj.b = str;
        obj.a = j;
        boolean z2 = true;
        obj.g = (byte) (obj.g | 1);
        h23 b = hx8.a.b(context);
        int i2 = ((ma0) b).c;
        if (i2 > 0) {
            if (i2 == 100) {
                z2 = false;
            }
            bool = Boolean.valueOf(z2);
        } else {
            bool = null;
        }
        ArrayList a = hx8.a(context);
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) o9dVar.c;
        String name = thread.getName();
        if (name != null) {
            List d = t23.d(stackTraceElementArr, 4);
            if (d != null) {
                arrayList.add(new ja0(name, 4, d));
                if (z) {
                    Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = Thread.getAllStackTraces().entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry<Thread, StackTraceElement[]> next = it2.next();
                        Thread key = next.getKey();
                        if (!key.equals(thread)) {
                            StackTraceElement[] k = qq4Var.k(next.getValue());
                            String name2 = key.getName();
                            if (name2 != null) {
                                it = it2;
                                List d2 = t23.d(k, 0);
                                if (d2 != null) {
                                    arrayList.add(new ja0(name2, 0, d2));
                                } else {
                                    xad.f("Null frames");
                                    return;
                                }
                            } else {
                                xad.f("Null name");
                                return;
                            }
                        } else {
                            it = it2;
                        }
                        it2 = it;
                    }
                }
                List unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
                ha0 c = t23.c(o9dVar, 0);
                ia0 e = t23.e();
                List a2 = t23Var.a();
                if (a2 != null) {
                    obj.c = new ea0(new fa0(unmodifiableList, c, null, null, e, a2), null, null, bool, b, a, i);
                    obj.d = t23Var.b(i);
                    ca0 a3 = obj.a();
                    Map map = e84Var.c;
                    vj2 vj2Var = this.d;
                    it2 it2Var = this.e;
                    o23 b2 = b(a(a3, vj2Var, it2Var, map), it2Var);
                    if (!z) {
                        ((y23) this.g.c).a(new ni7(this, b2, e84Var, equals, (byte) 15));
                        return;
                    } else {
                        this.b.e(b2, e84Var.a, equals);
                        return;
                    }
                }
                xad.f("Null binaries");
                return;
            }
            xad.f("Null frames");
            return;
        }
        xad.f("Null name");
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
                u23 u23Var = w23.g;
                String f = w23.f(file);
                u23Var.getClass();
                arrayList.add(new m90(u23.j(f), file.getName(), file));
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
            m90 m90Var = (m90) obj;
            if (str == null || str.equals(m90Var.b)) {
                kb3 kb3Var = this.c;
                l90 l90Var = m90Var.a;
                if (l90Var.f == null || l90Var.g == null) {
                    nm4 b = this.f.b(true);
                    l90 l90Var2 = m90Var.a;
                    String str2 = b.a;
                    k90 a = l90Var2.a();
                    a.e = str2;
                    l90 a2 = a.a();
                    String str3 = b.b;
                    k90 a3 = a2.a();
                    a3.f = str3;
                    m90Var = new m90(a3.a(), m90Var.b, m90Var.c);
                }
                if (str != null) {
                    z = true;
                } else {
                    z = false;
                }
                sk9 sk9Var = kb3Var.a;
                synchronized (sk9Var.f) {
                    taskCompletionSource = new TaskCompletionSource();
                    if (z) {
                        ((AtomicInteger) sk9Var.i.b).getAndIncrement();
                        if (sk9Var.f.size() < sk9Var.e) {
                            ule uleVar = ule.b;
                            uleVar.h("Enqueueing report: " + m90Var.b);
                            uleVar.h("Queue size: " + sk9Var.f.size());
                            sk9Var.g.execute(new b02(sk9Var, m90Var, taskCompletionSource, (byte) 1));
                            uleVar.h("Closing task for report: " + m90Var.b);
                            taskCompletionSource.trySetResult(m90Var);
                        } else {
                            sk9Var.a();
                            String str4 = "Dropping report due to queue being full: " + m90Var.b;
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str4, null);
                            }
                            ((AtomicInteger) sk9Var.i.c).getAndIncrement();
                            taskCompletionSource.trySetResult(m90Var);
                        }
                    } else {
                        sk9Var.b(m90Var, taskCompletionSource);
                    }
                }
                arrayList2.add(taskCompletionSource.getTask().continueWith(executor, new jja(this, (byte) 0)));
            }
        }
        return Tasks.whenAll(arrayList2);
    }
}
