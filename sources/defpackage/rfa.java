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
public final class rfa {
    public final z13 a;
    public final c23 b;
    public final oa3 c;
    public final aj2 d;
    public final ns2 e;
    public final sp5 f;
    public final n17 g;

    public rfa(z13 z13Var, c23 c23Var, oa3 oa3Var, aj2 aj2Var, ns2 ns2Var, sp5 sp5Var, n17 n17Var) {
        this.a = z13Var;
        this.b = c23Var;
        this.c = oa3Var;
        this.d = aj2Var;
        this.e = ns2Var;
        this.f = sp5Var;
        this.g = n17Var;
    }

    public static q90 a(q90 q90Var, aj2 aj2Var, ns2 ns2Var, Map map) {
        Map unmodifiableMap;
        p90 a = q90Var.a();
        String b = ((ve4) aj2Var.c).b();
        if (b != null) {
            a.e = new da0(b);
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "No log data to include with this event.", null);
        }
        boolean isEmpty = map.isEmpty();
        pk4 pk4Var = (pk4) ns2Var.d;
        if (isEmpty) {
            unmodifiableMap = ((q16) ((AtomicMarkableReference) pk4Var.b).getReference()).a();
        } else {
            HashMap hashMap = new HashMap(((q16) ((AtomicMarkableReference) pk4Var.b).getReference()).a());
            int i = 0;
            for (Map.Entry entry : map.entrySet()) {
                String b2 = q16.b(1024, (String) entry.getKey());
                if (hashMap.size() >= 64 && !hashMap.containsKey(b2)) {
                    i++;
                } else {
                    hashMap.put(b2, q16.b(1024, (String) entry.getValue()));
                }
            }
            if (i > 0) {
                Log.w("FirebaseCrashlytics", "Ignored " + i + " keys when adding event specific keys. Maximum allowable: 1024", null);
            }
            unmodifiableMap = DesugarCollections.unmodifiableMap(hashMap);
        }
        List f = f(unmodifiableMap);
        List f2 = f(((q16) ((AtomicMarkableReference) ((pk4) ns2Var.e).b).getReference()).a());
        if (!f.isEmpty() || !f2.isEmpty()) {
            r90 a2 = q90Var.c.a();
            a2.b = f;
            a2.c = f2;
            a.c = a2.a();
        }
        return a.a();
    }

    public static u13 b(q90 q90Var, ns2 ns2Var) {
        List g = ((fj2) ns2Var.f).g();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < g.size(); i++) {
            js9 js9Var = (js9) g.get(i);
            js9Var.getClass();
            ?? obj = new Object();
            hb0 hb0Var = (hb0) js9Var;
            String str = hb0Var.e;
            if (str != null) {
                String str2 = hb0Var.b;
                if (str2 != null) {
                    obj.a = new ga0(str2, str);
                    String str3 = hb0Var.c;
                    if (str3 != null) {
                        obj.b = str3;
                        obj.c = hb0Var.d;
                        obj.d = hb0Var.f;
                        obj.e = (byte) (obj.e | 1);
                        arrayList.add(obj.a());
                    } else {
                        g7d.j("Null parameterKey");
                        return null;
                    }
                } else {
                    g7d.j("Null rolloutId");
                    return null;
                }
            } else {
                g7d.j("Null variantId");
                return null;
            }
        }
        if (arrayList.isEmpty()) {
            return q90Var;
        }
        p90 a = q90Var.a();
        a.f = new ha0(arrayList);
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

    public static rfa d(Context context, sp5 sp5Var, yf4 yf4Var, pr prVar, aj2 aj2Var, ns2 ns2Var, dm4 dm4Var, gd1 gd1Var, dm4 dm4Var2, q03 q03Var, n17 n17Var) {
        z13 z13Var = new z13(context, sp5Var, prVar, dm4Var, gd1Var);
        c23 c23Var = new c23(yf4Var, gd1Var, q03Var);
        a23 a23Var = oa3.b;
        fbc.b(context);
        return new rfa(z13Var, c23Var, new oa3(new bh9(fbc.a().c(new o61(oa3.c, oa3.d)).a("FIREBASE_CRASHLYTICS_REPORT", new q54("json"), oa3.e), gd1Var.c(), dm4Var2)), aj2Var, ns2Var, sp5Var, n17Var);
    }

    public static List f(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str != null) {
                String str2 = (String) entry.getValue();
                if (str2 != null) {
                    arrayList.add(new e90(str, str2));
                } else {
                    g7d.j("Null value");
                    return null;
                }
            } else {
                g7d.j("Null key");
                return null;
            }
        }
        Collections.sort(arrayList, new oq7((byte) 25));
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public final ApplicationExitInfo e(String str, List list, Predicate predicate) {
        long lastModified = this.b.b.b(str, "start-time").lastModified();
        for (Object obj : list) {
            ApplicationExitInfo b = cx9.b(obj);
            if (b.getTimestamp() >= lastModified && predicate.test(b)) {
                return b;
            }
        }
        return null;
    }

    public final void g(Throwable th, Thread thread, String str, h74 h74Var, boolean z) {
        Boolean bool;
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it;
        boolean equals = str.equals("crash");
        long j = h74Var.b;
        z13 z13Var = this.a;
        Context context = z13Var.a;
        int i = context.getResources().getConfiguration().orientation;
        dm4 dm4Var = z13Var.d;
        Stack stack = new Stack();
        for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
            stack.push(th2);
        }
        gea geaVar = null;
        while (!stack.isEmpty()) {
            Throwable th3 = (Throwable) stack.pop();
            geaVar = new gea(th3.getLocalizedMessage(), th3.getClass().getName(), dm4Var.o(th3.getStackTrace()), geaVar);
        }
        ?? obj = new Object();
        obj.b = str;
        obj.a = j;
        boolean z2 = true;
        obj.g = (byte) (obj.g | 1);
        n13 b = ut8.a.b(context);
        int i2 = ((aa0) b).c;
        if (i2 > 0) {
            if (i2 == 100) {
                z2 = false;
            }
            bool = Boolean.valueOf(z2);
        } else {
            bool = null;
        }
        ArrayList a = ut8.a(context);
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) geaVar.c;
        String name = thread.getName();
        if (name != null) {
            List d = z13.d(stackTraceElementArr, 4);
            if (d != null) {
                arrayList.add(new x90(name, 4, d));
                if (z) {
                    Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = Thread.getAllStackTraces().entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry<Thread, StackTraceElement[]> next = it2.next();
                        Thread key = next.getKey();
                        if (!key.equals(thread)) {
                            StackTraceElement[] o = dm4Var.o(next.getValue());
                            String name2 = key.getName();
                            if (name2 != null) {
                                it = it2;
                                List d2 = z13.d(o, 0);
                                if (d2 != null) {
                                    arrayList.add(new x90(name2, 0, d2));
                                } else {
                                    g7d.j("Null frames");
                                    return;
                                }
                            } else {
                                g7d.j("Null name");
                                return;
                            }
                        } else {
                            it = it2;
                        }
                        it2 = it;
                    }
                }
                List unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
                v90 c = z13.c(geaVar, 0);
                w90 e = z13.e();
                List a2 = z13Var.a();
                if (a2 != null) {
                    obj.c = new s90(new t90(unmodifiableList, c, null, null, e, a2), null, null, bool, b, a, i);
                    obj.d = z13Var.b(i);
                    q90 a3 = obj.a();
                    Map map = h74Var.c;
                    aj2 aj2Var = this.d;
                    ns2 ns2Var = this.e;
                    u13 b2 = b(a(a3, aj2Var, ns2Var, map), ns2Var);
                    if (!z) {
                        ((e23) this.g.c).a(new pf7(this, b2, h74Var, equals, (byte) 14));
                        return;
                    } else {
                        this.b.e(b2, h74Var.a, equals);
                        return;
                    }
                }
                g7d.j("Null binaries");
                return;
            }
            g7d.j("Null frames");
            return;
        }
        g7d.j("Null name");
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
                a23 a23Var = c23.g;
                String f = c23.f(file);
                a23Var.getClass();
                arrayList.add(new a90(a23.j(f), file.getName(), file));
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
            a90 a90Var = (a90) obj;
            if (str == null || str.equals(a90Var.b)) {
                oa3 oa3Var = this.c;
                z80 z80Var = a90Var.a;
                if (z80Var.f == null || z80Var.g == null) {
                    gl4 b = this.f.b(true);
                    z80 z80Var2 = a90Var.a;
                    String str2 = b.a;
                    y80 a = z80Var2.a();
                    a.e = str2;
                    z80 a2 = a.a();
                    String str3 = b.b;
                    y80 a3 = a2.a();
                    a3.f = str3;
                    a90Var = new a90(a3.a(), a90Var.b, a90Var.c);
                }
                if (str != null) {
                    z = true;
                } else {
                    z = false;
                }
                bh9 bh9Var = oa3Var.a;
                synchronized (bh9Var.f) {
                    taskCompletionSource = new TaskCompletionSource();
                    if (z) {
                        ((AtomicInteger) bh9Var.i.b).getAndIncrement();
                        if (bh9Var.f.size() < bh9Var.e) {
                            khe kheVar = khe.b;
                            kheVar.h("Enqueueing report: " + a90Var.b);
                            kheVar.h("Queue size: " + bh9Var.f.size());
                            bh9Var.g.execute(new wz1(bh9Var, a90Var, taskCompletionSource, (byte) 1));
                            kheVar.h("Closing task for report: " + a90Var.b);
                            taskCompletionSource.trySetResult(a90Var);
                        } else {
                            bh9Var.a();
                            String str4 = "Dropping report due to queue being full: " + a90Var.b;
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str4, null);
                            }
                            ((AtomicInteger) bh9Var.i.c).getAndIncrement();
                            taskCompletionSource.trySetResult(a90Var);
                        }
                    } else {
                        bh9Var.b(a90Var, taskCompletionSource);
                    }
                }
                arrayList2.add(taskCompletionSource.getTask().continueWith(executor, new cx9(this)));
            }
        }
        return Tasks.whenAll(arrayList2);
    }
}
