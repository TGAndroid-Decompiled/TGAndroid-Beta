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
public final class fka {
    public final z13 a;
    public final c23 b;
    public final qa3 c;
    public final gj2 d;
    public final bi4 e;
    public final os5 f;
    public final d57 g;

    public fka(z13 z13Var, c23 c23Var, qa3 qa3Var, gj2 gj2Var, bi4 bi4Var, os5 os5Var, d57 d57Var) {
        this.a = z13Var;
        this.b = c23Var;
        this.c = qa3Var;
        this.d = gj2Var;
        this.e = bi4Var;
        this.f = os5Var;
        this.g = d57Var;
    }

    public static va0 a(va0 va0Var, gj2 gj2Var, bi4 bi4Var, Map map) {
        Map unmodifiableMap;
        ua0 a = va0Var.a();
        String b = ((vg4) gj2Var.c).b();
        if (b != null) {
            a.f = new ib0(b);
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "No log data to include with this event.", null);
        }
        boolean isEmpty = map.isEmpty();
        tm4 tm4Var = (tm4) bi4Var.d;
        if (isEmpty) {
            unmodifiableMap = ((s46) ((AtomicMarkableReference) tm4Var.c).getReference()).a();
        } else {
            HashMap hashMap = new HashMap(((s46) ((AtomicMarkableReference) tm4Var.c).getReference()).a());
            int i = 0;
            for (Map.Entry entry : map.entrySet()) {
                String b2 = s46.b(1024, (String) entry.getKey());
                if (hashMap.size() >= 64 && !hashMap.containsKey(b2)) {
                    i++;
                } else {
                    hashMap.put(b2, s46.b(1024, (String) entry.getValue()));
                }
            }
            if (i > 0) {
                Log.w("FirebaseCrashlytics", "Ignored " + i + " keys when adding event specific keys. Maximum allowable: 1024", null);
            }
            unmodifiableMap = DesugarCollections.unmodifiableMap(hashMap);
        }
        List f = f(unmodifiableMap);
        List f2 = f(((s46) ((AtomicMarkableReference) ((tm4) bi4Var.e).c).getReference()).a());
        if (!f.isEmpty() || !f2.isEmpty()) {
            wa0 a2 = va0Var.c.a();
            a2.b = f;
            a2.c = f2;
            a.d = a2.a();
        }
        return a.a();
    }

    public static u13 b(va0 va0Var, bi4 bi4Var) {
        List a = ((lj2) bi4Var.f).a();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < a.size(); i++) {
            rw9 rw9Var = (rw9) a.get(i);
            rw9Var.getClass();
            ?? obj = new Object();
            mc0 mc0Var = (mc0) rw9Var;
            String str = mc0Var.e;
            if (str != null) {
                String str2 = mc0Var.b;
                if (str2 != null) {
                    obj.a = new lb0(str2, str);
                    String str3 = mc0Var.c;
                    if (str3 != null) {
                        obj.b = str3;
                        obj.c = mc0Var.d;
                        obj.d = mc0Var.f;
                        obj.e = (byte) (obj.e | 1);
                        arrayList.add(obj.a());
                    } else {
                        i3g.j("Null parameterKey");
                        return null;
                    }
                } else {
                    i3g.j("Null rolloutId");
                    return null;
                }
            } else {
                i3g.j("Null variantId");
                return null;
            }
        }
        if (arrayList.isEmpty()) {
            return va0Var;
        }
        ua0 a2 = va0Var.a();
        a2.g = new mb0(arrayList);
        return a2.a();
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

    public static fka d(Context context, os5 os5Var, bi4 bi4Var, ps psVar, gj2 gj2Var, bi4 bi4Var2, kf4 kf4Var, w89 w89Var, ey3 ey3Var, q03 q03Var, d57 d57Var) {
        z13 z13Var = new z13(context, os5Var, psVar, kf4Var, w89Var);
        c23 c23Var = new c23(bi4Var, w89Var, q03Var);
        a23 a23Var = qa3.b;
        h4f.b(context);
        return new fka(z13Var, c23Var, new qa3(new ql9(h4f.a().c(new k71(qa3.c, qa3.d)).a("FIREBASE_CRASHLYTICS_REPORT", new w64("json"), qa3.e), w89Var.c(), ey3Var)), gj2Var, bi4Var2, os5Var, d57Var);
    }

    public static List f(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str != null) {
                String str2 = (String) entry.getValue();
                if (str2 != null) {
                    arrayList.add(new ja0(str, str2));
                } else {
                    i3g.j("Null value");
                    return null;
                }
            } else {
                i3g.j("Null key");
                return null;
            }
        }
        Collections.sort(arrayList, new k3a((byte) 7));
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public final ApplicationExitInfo e(String str, List list, Predicate predicate) {
        long lastModified = this.b.b.b(str, "start-time").lastModified();
        for (Object obj : list) {
            ApplicationExitInfo d = xha.d(obj);
            if (d.getTimestamp() >= lastModified && predicate.test(d)) {
                return d;
            }
        }
        return null;
    }

    public final void g(Throwable th, Thread thread, String str, n84 n84Var, boolean z) {
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it;
        boolean equals = str.equals("crash");
        long j = n84Var.b;
        z13 z13Var = this.a;
        Context context = z13Var.a;
        int i = context.getResources().getConfiguration().orientation;
        kf4 kf4Var = z13Var.d;
        Stack stack = new Stack();
        for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
            stack.push(th2);
        }
        Boolean bool = null;
        zia ziaVar = null;
        while (!stack.isEmpty()) {
            Throwable th3 = (Throwable) stack.pop();
            ziaVar = new zia(th3.getLocalizedMessage(), th3.getClass().getName(), kf4Var.D(th3.getStackTrace()), ziaVar, (byte) 20);
        }
        zia ziaVar2 = ziaVar;
        ?? obj = new Object();
        obj.c = str;
        obj.b = j;
        boolean z2 = true;
        obj.a = (byte) (obj.a | 1);
        n13 b = qy8.a.b(context);
        int i2 = ((fb0) b).c;
        if (i2 > 0) {
            if (i2 == 100) {
                z2 = false;
            }
            bool = Boolean.valueOf(z2);
        }
        Boolean bool2 = bool;
        ArrayList a = qy8.a(context);
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) ziaVar2.d;
        String name = thread.getName();
        if (name != null) {
            List d = z13.d(stackTraceElementArr, 4);
            if (d != null) {
                arrayList.add(new cb0(name, 4, d));
                if (z) {
                    Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = Thread.getAllStackTraces().entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry<Thread, StackTraceElement[]> next = it2.next();
                        Thread key = next.getKey();
                        if (!key.equals(thread)) {
                            StackTraceElement[] D = kf4Var.D(next.getValue());
                            String name2 = key.getName();
                            if (name2 != null) {
                                it = it2;
                                List d2 = z13.d(D, 0);
                                if (d2 != null) {
                                    arrayList.add(new cb0(name2, 0, d2));
                                } else {
                                    i3g.j("Null frames");
                                    return;
                                }
                            } else {
                                i3g.j("Null name");
                                return;
                            }
                        } else {
                            it = it2;
                        }
                        it2 = it;
                    }
                }
                List unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
                ab0 c = z13.c(ziaVar2, 0);
                bb0 e = z13.e();
                List a2 = z13Var.a();
                if (a2 != null) {
                    obj.d = new xa0(new ya0(unmodifiableList, c, null, null, e, a2), null, null, bool2, b, a, i);
                    obj.e = z13Var.b(i);
                    va0 a3 = obj.a();
                    Map map = n84Var.c;
                    gj2 gj2Var = this.d;
                    bi4 bi4Var = this.e;
                    u13 b2 = b(a(a3, gj2Var, bi4Var, map), bi4Var);
                    if (!z) {
                        ((e23) this.g.c).a(new pj7(this, b2, n84Var, equals, (byte) 15));
                        return;
                    } else {
                        this.b.e(b2, n84Var.a, equals);
                        return;
                    }
                }
                i3g.j("Null binaries");
                return;
            }
            i3g.j("Null frames");
            return;
        }
        i3g.j("Null name");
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
                arrayList.add(new fa0(a23.j(f), file.getName(), file));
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
            fa0 fa0Var = (fa0) obj;
            if (str == null || str.equals(fa0Var.b)) {
                qa3 qa3Var = this.c;
                ea0 ea0Var = fa0Var.a;
                if (ea0Var.f == null || ea0Var.g == null) {
                    jn4 b = this.f.b(true);
                    ea0 ea0Var2 = fa0Var.a;
                    String str2 = b.a;
                    da0 a = ea0Var2.a();
                    a.e = str2;
                    ea0 a2 = a.a();
                    String str3 = b.b;
                    da0 a3 = a2.a();
                    a3.f = str3;
                    fa0Var = new fa0(a3.a(), fa0Var.b, fa0Var.c);
                }
                if (str != null) {
                    z = true;
                } else {
                    z = false;
                }
                ql9 ql9Var = qa3Var.a;
                synchronized (ql9Var.f) {
                    taskCompletionSource = new TaskCompletionSource();
                    if (z) {
                        ((AtomicInteger) ql9Var.i.b).getAndIncrement();
                        if (ql9Var.f.size() < ql9Var.e) {
                            d5i d5iVar = d5i.d;
                            d5iVar.h("Enqueueing report: " + fa0Var.b);
                            d5iVar.h("Queue size: " + ql9Var.f.size());
                            ql9Var.g.execute(new wz1(ql9Var, fa0Var, taskCompletionSource, (byte) 1));
                            d5iVar.h("Closing task for report: " + fa0Var.b);
                            taskCompletionSource.trySetResult(fa0Var);
                        } else {
                            ql9Var.a();
                            String str4 = "Dropping report due to queue being full: " + fa0Var.b;
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str4, null);
                            }
                            ((AtomicInteger) ql9Var.i.c).getAndIncrement();
                            taskCompletionSource.trySetResult(fa0Var);
                        }
                    } else {
                        ql9Var.b(fa0Var, taskCompletionSource);
                    }
                }
                arrayList2.add(taskCompletionSource.getTask().continueWith(executor, new xha(this, (byte) 4)));
            }
        }
        return Tasks.whenAll(arrayList2);
    }
}
