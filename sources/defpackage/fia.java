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
public final class fia {
    public final j23 a;
    public final m23 b;
    public final ya3 c;
    public final jj2 d;
    public final xs2 e;
    public final mr5 f;
    public final j37 g;

    public fia(j23 j23Var, m23 m23Var, ya3 ya3Var, jj2 jj2Var, xs2 xs2Var, mr5 mr5Var, j37 j37Var) {
        this.a = j23Var;
        this.b = m23Var;
        this.c = ya3Var;
        this.d = jj2Var;
        this.e = xs2Var;
        this.f = mr5Var;
        this.g = j37Var;
    }

    public static ba0 a(ba0 ba0Var, jj2 jj2Var, xs2 xs2Var, Map map) {
        Map unmodifiableMap;
        aa0 a = ba0Var.a();
        String b = ((nf4) jj2Var.c).b();
        if (b != null) {
            a.e = new oa0(b);
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "No log data to include with this event.", null);
        }
        boolean isEmpty = map.isEmpty();
        hl4 hl4Var = (hl4) xs2Var.d;
        if (isEmpty) {
            unmodifiableMap = ((l36) ((AtomicMarkableReference) hl4Var.b).getReference()).a();
        } else {
            HashMap hashMap = new HashMap(((l36) ((AtomicMarkableReference) hl4Var.b).getReference()).a());
            int i = 0;
            for (Map.Entry entry : map.entrySet()) {
                String b2 = l36.b(1024, (String) entry.getKey());
                if (hashMap.size() >= 64 && !hashMap.containsKey(b2)) {
                    i++;
                } else {
                    hashMap.put(b2, l36.b(1024, (String) entry.getValue()));
                }
            }
            if (i > 0) {
                Log.w("FirebaseCrashlytics", "Ignored " + i + " keys when adding event specific keys. Maximum allowable: 1024", null);
            }
            unmodifiableMap = DesugarCollections.unmodifiableMap(hashMap);
        }
        List f = f(unmodifiableMap);
        List f2 = f(((l36) ((AtomicMarkableReference) ((hl4) xs2Var.e).b).getReference()).a());
        if (!f.isEmpty() || !f2.isEmpty()) {
            ca0 a2 = ba0Var.c.a();
            a2.b = f;
            a2.c = f2;
            a.c = a2.a();
        }
        return a.a();
    }

    public static e23 b(ba0 ba0Var, xs2 xs2Var) {
        List g = ((kq7) xs2Var.f).g();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < g.size(); i++) {
            wu9 wu9Var = (wu9) g.get(i);
            wu9Var.getClass();
            ?? obj = new Object();
            sb0 sb0Var = (sb0) wu9Var;
            String str = sb0Var.e;
            if (str != null) {
                String str2 = sb0Var.b;
                if (str2 != null) {
                    obj.a = new ra0(str2, str);
                    String str3 = sb0Var.c;
                    if (str3 != null) {
                        obj.b = str3;
                        obj.c = sb0Var.d;
                        obj.d = sb0Var.f;
                        obj.e = (byte) (obj.e | 1);
                        arrayList.add(obj.a());
                    } else {
                        c9d.i("Null parameterKey");
                        return null;
                    }
                } else {
                    c9d.i("Null rolloutId");
                    return null;
                }
            } else {
                c9d.i("Null variantId");
                return null;
            }
        }
        if (arrayList.isEmpty()) {
            return ba0Var;
        }
        aa0 a = ba0Var.a();
        a.f = new sa0(arrayList);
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

    public static fia d(Context context, mr5 mr5Var, rg4 rg4Var, cs csVar, jj2 jj2Var, xs2 xs2Var, dq4 dq4Var, rd1 rd1Var, dq4 dq4Var2, a13 a13Var, j37 j37Var) {
        j23 j23Var = new j23(context, mr5Var, csVar, dq4Var, rd1Var);
        m23 m23Var = new m23(rg4Var, rd1Var, a13Var);
        k23 k23Var = ya3.b;
        udc.b(context);
        return new fia(j23Var, m23Var, new ya3(new xj9(udc.a().c(new z61(ya3.c, ya3.d)).a("FIREBASE_CRASHLYTICS_REPORT", new z54("json"), ya3.e), rd1Var.c(), dq4Var2)), jj2Var, xs2Var, mr5Var, j37Var);
    }

    public static List f(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str != null) {
                String str2 = (String) entry.getValue();
                if (str2 != null) {
                    arrayList.add(new p90(str, str2));
                } else {
                    c9d.i("Null value");
                    return null;
                }
            } else {
                c9d.i("Null key");
                return null;
            }
        }
        Collections.sort(arrayList, new bs7((byte) 28));
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public final ApplicationExitInfo e(String str, List list, Predicate predicate) {
        long lastModified = this.b.b.b(str, "start-time").lastModified();
        for (Object obj : list) {
            ApplicationExitInfo d = gx9.d(obj);
            if (d.getTimestamp() >= lastModified && predicate.test(d)) {
                return d;
            }
        }
        return null;
    }

    public final void g(Throwable th, Thread thread, String str, p74 p74Var, boolean z) {
        Boolean bool;
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it;
        boolean equals = str.equals("crash");
        long j = p74Var.b;
        j23 j23Var = this.a;
        Context context = j23Var.a;
        int i = context.getResources().getConfiguration().orientation;
        dq4 dq4Var = j23Var.d;
        Stack stack = new Stack();
        for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
            stack.push(th2);
        }
        t7d t7dVar = null;
        while (!stack.isEmpty()) {
            Throwable th3 = (Throwable) stack.pop();
            t7dVar = new t7d(th3.getLocalizedMessage(), th3.getClass().getName(), dq4Var.o(th3.getStackTrace()), t7dVar);
        }
        ?? obj = new Object();
        obj.b = str;
        obj.a = j;
        boolean z2 = true;
        obj.g = (byte) (obj.g | 1);
        x13 b = ow8.a.b(context);
        int i2 = ((la0) b).c;
        if (i2 > 0) {
            if (i2 == 100) {
                z2 = false;
            }
            bool = Boolean.valueOf(z2);
        } else {
            bool = null;
        }
        ArrayList a = ow8.a(context);
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) t7dVar.c;
        String name = thread.getName();
        if (name != null) {
            List d = j23.d(stackTraceElementArr, 4);
            if (d != null) {
                arrayList.add(new ia0(name, 4, d));
                if (z) {
                    Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = Thread.getAllStackTraces().entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry<Thread, StackTraceElement[]> next = it2.next();
                        Thread key = next.getKey();
                        if (!key.equals(thread)) {
                            StackTraceElement[] o = dq4Var.o(next.getValue());
                            String name2 = key.getName();
                            if (name2 != null) {
                                it = it2;
                                List d2 = j23.d(o, 0);
                                if (d2 != null) {
                                    arrayList.add(new ia0(name2, 0, d2));
                                } else {
                                    c9d.i("Null frames");
                                    return;
                                }
                            } else {
                                c9d.i("Null name");
                                return;
                            }
                        } else {
                            it = it2;
                        }
                        it2 = it;
                    }
                }
                List unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
                ga0 c = j23.c(t7dVar, 0);
                ha0 e = j23.e();
                List a2 = j23Var.a();
                if (a2 != null) {
                    obj.c = new da0(new ea0(unmodifiableList, c, null, null, e, a2), null, null, bool, b, a, i);
                    obj.d = j23Var.b(i);
                    ba0 a3 = obj.a();
                    Map map = p74Var.c;
                    jj2 jj2Var = this.d;
                    xs2 xs2Var = this.e;
                    e23 b2 = b(a(a3, jj2Var, xs2Var, map), xs2Var);
                    if (!z) {
                        ((o23) this.g.c).a(new nh7(this, b2, p74Var, equals, (byte) 16));
                        return;
                    } else {
                        this.b.e(b2, p74Var.a, equals);
                        return;
                    }
                }
                c9d.i("Null binaries");
                return;
            }
            c9d.i("Null frames");
            return;
        }
        c9d.i("Null name");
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
                k23 k23Var = m23.g;
                String f = m23.f(file);
                k23Var.getClass();
                arrayList.add(new l90(k23.j(f), file.getName(), file));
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
            l90 l90Var = (l90) obj;
            if (str == null || str.equals(l90Var.b)) {
                ya3 ya3Var = this.c;
                k90 k90Var = l90Var.a;
                if (k90Var.f == null || k90Var.g == null) {
                    xl4 b = this.f.b(true);
                    k90 k90Var2 = l90Var.a;
                    String str2 = b.a;
                    j90 a = k90Var2.a();
                    a.e = str2;
                    k90 a2 = a.a();
                    String str3 = b.b;
                    j90 a3 = a2.a();
                    a3.f = str3;
                    l90Var = new l90(a3.a(), l90Var.b, l90Var.c);
                }
                if (str != null) {
                    z = true;
                } else {
                    z = false;
                }
                xj9 xj9Var = ya3Var.a;
                synchronized (xj9Var.f) {
                    taskCompletionSource = new TaskCompletionSource();
                    if (z) {
                        ((AtomicInteger) xj9Var.i.b).getAndIncrement();
                        if (xj9Var.f.size() < xj9Var.e) {
                            yje yjeVar = yje.b;
                            yjeVar.g("Enqueueing report: " + l90Var.b);
                            yjeVar.g("Queue size: " + xj9Var.f.size());
                            xj9Var.g.execute(new f02(xj9Var, l90Var, taskCompletionSource, (byte) 1));
                            yjeVar.g("Closing task for report: " + l90Var.b);
                            taskCompletionSource.trySetResult(l90Var);
                        } else {
                            xj9Var.a();
                            String str4 = "Dropping report due to queue being full: " + l90Var.b;
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str4, null);
                            }
                            ((AtomicInteger) xj9Var.i.c).getAndIncrement();
                            taskCompletionSource.trySetResult(l90Var);
                        }
                    } else {
                        xj9Var.b(l90Var, taskCompletionSource);
                    }
                }
                arrayList2.add(taskCompletionSource.getTask().continueWith(executor, new gx9(this)));
            }
        }
        return Tasks.whenAll(arrayList2);
    }
}
