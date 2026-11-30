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
public final class sca {
    public final m03 a;
    public final p03 b;
    public final y83 c;
    public final th2 d;
    public final ce4 e;
    public final xm5 f;
    public final vy6 g;

    public sca(m03 m03Var, p03 p03Var, y83 y83Var, th2 th2Var, ce4 ce4Var, xm5 xm5Var, vy6 vy6Var) {
        this.a = m03Var;
        this.b = p03Var;
        this.c = y83Var;
        this.d = th2Var;
        this.e = ce4Var;
        this.f = xm5Var;
        this.g = vy6Var;
    }

    public static t80 a(t80 t80Var, th2 th2Var, ce4 ce4Var, Map map) {
        Map unmodifiableMap;
        s80 a = t80Var.a();
        String b = ((zc4) th2Var.c).b();
        if (b != null) {
            a.e = new g90(b);
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "No log data to include with this event.", null);
        }
        boolean isEmpty = map.isEmpty();
        si4 si4Var = (si4) ce4Var.d;
        if (isEmpty) {
            unmodifiableMap = ((wy5) ((AtomicMarkableReference) si4Var.b).getReference()).a();
        } else {
            HashMap hashMap = new HashMap(((wy5) ((AtomicMarkableReference) si4Var.b).getReference()).a());
            int i = 0;
            for (Map.Entry entry : map.entrySet()) {
                String b2 = wy5.b(1024, (String) entry.getKey());
                if (hashMap.size() >= 64 && !hashMap.containsKey(b2)) {
                    i++;
                } else {
                    hashMap.put(b2, wy5.b(1024, (String) entry.getValue()));
                }
            }
            if (i > 0) {
                Log.w("FirebaseCrashlytics", "Ignored " + i + " keys when adding event specific keys. Maximum allowable: 1024", null);
            }
            unmodifiableMap = DesugarCollections.unmodifiableMap(hashMap);
        }
        List f = f(unmodifiableMap);
        List f2 = f(((wy5) ((AtomicMarkableReference) ((si4) ce4Var.e).b).getReference()).a());
        if (!f.isEmpty() || !f2.isEmpty()) {
            u80 a2 = t80Var.c.a();
            a2.b = f;
            a2.c = f2;
            a.c = a2.a();
        }
        return a.a();
    }

    public static h03 b(t80 t80Var, ce4 ce4Var) {
        List g = ((yh2) ce4Var.f).g();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < g.size(); i++) {
            jp9 jp9Var = (jp9) g.get(i);
            jp9Var.getClass();
            ?? obj = new Object();
            ka0 ka0Var = (ka0) jp9Var;
            String str = ka0Var.e;
            if (str != null) {
                String str2 = ka0Var.b;
                if (str2 != null) {
                    obj.a = new j90(str2, str);
                    String str3 = ka0Var.c;
                    if (str3 != null) {
                        obj.b = str3;
                        obj.c = ka0Var.d;
                        obj.d = ka0Var.f;
                        obj.e = (byte) (obj.e | 1);
                        arrayList.add(obj.a());
                    } else {
                        m6d.h("Null parameterKey");
                        return null;
                    }
                } else {
                    m6d.h("Null rolloutId");
                    return null;
                }
            } else {
                m6d.h("Null variantId");
                return null;
            }
        }
        if (arrayList.isEmpty()) {
            return t80Var;
        }
        s80 a = t80Var.a();
        a.f = new k90(arrayList);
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

    public static sca d(Context context, xm5 xm5Var, ce4 ce4Var, dr drVar, th2 th2Var, ce4 ce4Var2, vn4 vn4Var, v09 v09Var, vn4 vn4Var2, cz2 cz2Var, vy6 vy6Var) {
        m03 m03Var = new m03(context, xm5Var, drVar, vn4Var, v09Var);
        p03 p03Var = new p03(ce4Var, v09Var, cz2Var);
        n03 n03Var = y83.b;
        y7c.b(context);
        return new sca(m03Var, p03Var, new y83(new be9(y7c.a().c(new r51(y83.c, y83.d)).a("FIREBASE_CRASHLYTICS_REPORT", new w34("json"), y83.e), v09Var.c(), vn4Var2)), th2Var, ce4Var2, xm5Var, vy6Var);
    }

    public static List f(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str != null) {
                String str2 = (String) entry.getValue();
                if (str2 != null) {
                    arrayList.add(new h80(str, str2));
                } else {
                    m6d.h("Null value");
                    return null;
                }
            } else {
                m6d.h("Null key");
                return null;
            }
        }
        Collections.sort(arrayList, new sn7((byte) 25));
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public final ApplicationExitInfo e(String str, List list, Predicate predicate) {
        long lastModified = this.b.b.b(str, "start-time").lastModified();
        for (Object obj : list) {
            ApplicationExitInfo a = eu9.a(obj);
            if (a.getTimestamp() >= lastModified && predicate.test(a)) {
                return a;
            }
        }
        return null;
    }

    public final void g(Throwable th, Thread thread, String str, p54 p54Var, boolean z) {
        Boolean bool;
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it;
        boolean equals = str.equals("crash");
        long j = p54Var.b;
        m03 m03Var = this.a;
        Context context = m03Var.a;
        int i = context.getResources().getConfiguration().orientation;
        vn4 vn4Var = m03Var.d;
        Stack stack = new Stack();
        for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
            stack.push(th2);
        }
        hba hbaVar = null;
        while (!stack.isEmpty()) {
            Throwable th3 = (Throwable) stack.pop();
            hbaVar = new hba(th3.getLocalizedMessage(), th3.getClass().getName(), vn4Var.p(th3.getStackTrace()), hbaVar);
        }
        ?? obj = new Object();
        obj.b = str;
        obj.a = j;
        boolean z2 = true;
        obj.g = (byte) (obj.g | 1);
        a03 b = tq8.a.b(context);
        int i2 = ((d90) b).c;
        if (i2 > 0) {
            if (i2 == 100) {
                z2 = false;
            }
            bool = Boolean.valueOf(z2);
        } else {
            bool = null;
        }
        ArrayList a = tq8.a(context);
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) hbaVar.c;
        String name = thread.getName();
        if (name != null) {
            List d = m03.d(stackTraceElementArr, 4);
            if (d != null) {
                arrayList.add(new a90(name, 4, d));
                if (z) {
                    Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = Thread.getAllStackTraces().entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry<Thread, StackTraceElement[]> next = it2.next();
                        Thread key = next.getKey();
                        if (!key.equals(thread)) {
                            StackTraceElement[] p = vn4Var.p(next.getValue());
                            String name2 = key.getName();
                            if (name2 != null) {
                                it = it2;
                                List d2 = m03.d(p, 0);
                                if (d2 != null) {
                                    arrayList.add(new a90(name2, 0, d2));
                                } else {
                                    m6d.h("Null frames");
                                    return;
                                }
                            } else {
                                m6d.h("Null name");
                                return;
                            }
                        } else {
                            it = it2;
                        }
                        it2 = it;
                    }
                }
                List unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
                y80 c = m03.c(hbaVar, 0);
                z80 e = m03.e();
                List a2 = m03Var.a();
                if (a2 != null) {
                    obj.c = new v80(new w80(unmodifiableList, c, null, null, e, a2), null, null, bool, b, a, i);
                    obj.d = m03Var.b(i);
                    t80 a3 = obj.a();
                    Map map = p54Var.c;
                    th2 th2Var = this.d;
                    ce4 ce4Var = this.e;
                    h03 b2 = b(a(a3, th2Var, ce4Var, map), ce4Var);
                    if (!z) {
                        ((r03) this.g.c).a(new tc7(this, b2, p54Var, equals, (byte) 14));
                        return;
                    } else {
                        this.b.e(b2, p54Var.a, equals);
                        return;
                    }
                }
                m6d.h("Null binaries");
                return;
            }
            m6d.h("Null frames");
            return;
        }
        m6d.h("Null name");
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
                n03 n03Var = p03.g;
                String f = p03.f(file);
                n03Var.getClass();
                arrayList.add(new d80(n03.j(f), file.getName(), file));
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
            d80 d80Var = (d80) obj;
            if (str == null || str.equals(d80Var.b)) {
                y83 y83Var = this.c;
                c80 c80Var = d80Var.a;
                if (c80Var.f == null || c80Var.g == null) {
                    kj4 b = this.f.b(true);
                    c80 c80Var2 = d80Var.a;
                    String str2 = b.a;
                    b80 a = c80Var2.a();
                    a.e = str2;
                    c80 a2 = a.a();
                    String str3 = b.b;
                    b80 a3 = a2.a();
                    a3.f = str3;
                    d80Var = new d80(a3.a(), d80Var.b, d80Var.c);
                }
                if (str != null) {
                    z = true;
                } else {
                    z = false;
                }
                be9 be9Var = y83Var.a;
                synchronized (be9Var.f) {
                    taskCompletionSource = new TaskCompletionSource();
                    if (z) {
                        ((AtomicInteger) be9Var.i.b).getAndIncrement();
                        if (be9Var.f.size() < be9Var.e) {
                            pde pdeVar = pde.b;
                            pdeVar.f("Enqueueing report: " + d80Var.b);
                            pdeVar.f("Queue size: " + be9Var.f.size());
                            be9Var.g.execute(new xy1(be9Var, d80Var, taskCompletionSource, (byte) 1));
                            pdeVar.f("Closing task for report: " + d80Var.b);
                            taskCompletionSource.trySetResult(d80Var);
                        } else {
                            be9Var.a();
                            String str4 = "Dropping report due to queue being full: " + d80Var.b;
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str4, null);
                            }
                            ((AtomicInteger) be9Var.i.c).getAndIncrement();
                            taskCompletionSource.trySetResult(d80Var);
                        }
                    } else {
                        be9Var.b(d80Var, taskCompletionSource);
                    }
                }
                arrayList2.add(taskCompletionSource.getTask().continueWith(executor, new eu9(this, (byte) 13)));
            }
        }
        return Tasks.whenAll(arrayList2);
    }
}
