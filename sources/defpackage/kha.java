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
public final class kha {
    public final e23 a;
    public final h23 b;
    public final ta3 c;
    public final fj2 d;
    public final ss2 e;
    public final iq5 f;
    public final f27 g;

    public kha(e23 e23Var, h23 h23Var, ta3 ta3Var, fj2 fj2Var, ss2 ss2Var, iq5 iq5Var, f27 f27Var) {
        this.a = e23Var;
        this.b = h23Var;
        this.c = ta3Var;
        this.d = fj2Var;
        this.e = ss2Var;
        this.f = iq5Var;
        this.g = f27Var;
    }

    public static w90 a(w90 w90Var, fj2 fj2Var, ss2 ss2Var, Map map) {
        Map unmodifiableMap;
        v90 a = w90Var.a();
        String b = ((jf4) fj2Var.c).b();
        if (b != null) {
            a.e = new ja0(b);
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "No log data to include with this event.", null);
        }
        boolean isEmpty = map.isEmpty();
        dl4 dl4Var = (dl4) ss2Var.d;
        if (isEmpty) {
            unmodifiableMap = ((g26) ((AtomicMarkableReference) dl4Var.b).getReference()).a();
        } else {
            HashMap hashMap = new HashMap(((g26) ((AtomicMarkableReference) dl4Var.b).getReference()).a());
            int i = 0;
            for (Map.Entry entry : map.entrySet()) {
                String b2 = g26.b(1024, (String) entry.getKey());
                if (hashMap.size() >= 64 && !hashMap.containsKey(b2)) {
                    i++;
                } else {
                    hashMap.put(b2, g26.b(1024, (String) entry.getValue()));
                }
            }
            if (i > 0) {
                Log.w("FirebaseCrashlytics", "Ignored " + i + " keys when adding event specific keys. Maximum allowable: 1024", null);
            }
            unmodifiableMap = DesugarCollections.unmodifiableMap(hashMap);
        }
        List f = f(unmodifiableMap);
        List f2 = f(((g26) ((AtomicMarkableReference) ((dl4) ss2Var.e).b).getReference()).a());
        if (!f.isEmpty() || !f2.isEmpty()) {
            x90 a2 = w90Var.c.a();
            a2.b = f;
            a2.c = f2;
            a.c = a2.a();
        }
        return a.a();
    }

    public static z13 b(w90 w90Var, ss2 ss2Var) {
        List g = ((kj2) ss2Var.f).g();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < g.size(); i++) {
            au9 au9Var = (au9) g.get(i);
            au9Var.getClass();
            ?? obj = new Object();
            nb0 nb0Var = (nb0) au9Var;
            String str = nb0Var.e;
            if (str != null) {
                String str2 = nb0Var.b;
                if (str2 != null) {
                    obj.a = new ma0(str2, str);
                    String str3 = nb0Var.c;
                    if (str3 != null) {
                        obj.b = str3;
                        obj.c = nb0Var.d;
                        obj.d = nb0Var.f;
                        obj.e = (byte) (obj.e | 1);
                        arrayList.add(obj.a());
                    } else {
                        i8d.i("Null parameterKey");
                        return null;
                    }
                } else {
                    i8d.i("Null rolloutId");
                    return null;
                }
            } else {
                i8d.i("Null variantId");
                return null;
            }
        }
        if (arrayList.isEmpty()) {
            return w90Var;
        }
        v90 a = w90Var.a();
        a.f = new na0(arrayList);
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

    public static kha d(Context context, iq5 iq5Var, ng4 ng4Var, vr vrVar, fj2 fj2Var, ss2 ss2Var, xp4 xp4Var, md1 md1Var, xp4 xp4Var2, v03 v03Var, f27 f27Var) {
        e23 e23Var = new e23(context, iq5Var, vrVar, xp4Var, md1Var);
        h23 h23Var = new h23(ng4Var, md1Var, v03Var);
        f23 f23Var = ta3.b;
        adc.b(context);
        return new kha(e23Var, h23Var, new ta3(new ti9(adc.a().c(new u61(ta3.c, ta3.d)).a("FIREBASE_CRASHLYTICS_REPORT", new v54("json"), ta3.e), md1Var.c(), xp4Var2)), fj2Var, ss2Var, iq5Var, f27Var);
    }

    public static List f(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str != null) {
                String str2 = (String) entry.getValue();
                if (str2 != null) {
                    arrayList.add(new k90(str, str2));
                } else {
                    i8d.i("Null value");
                    return null;
                }
            } else {
                i8d.i("Null key");
                return null;
            }
        }
        Collections.sort(arrayList, new ir7((byte) 26));
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public final ApplicationExitInfo e(String str, List list, Predicate predicate) {
        long lastModified = this.b.b.b(str, "start-time").lastModified();
        for (Object obj : list) {
            ApplicationExitInfo b = kw9.b(obj);
            if (b.getTimestamp() >= lastModified && predicate.test(b)) {
                return b;
            }
        }
        return null;
    }

    public final void g(Throwable th, Thread thread, String str, l74 l74Var, boolean z) {
        Boolean bool;
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it;
        boolean equals = str.equals("crash");
        long j = l74Var.b;
        e23 e23Var = this.a;
        Context context = e23Var.a;
        int i = context.getResources().getConfiguration().orientation;
        xp4 xp4Var = e23Var.d;
        Stack stack = new Stack();
        for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
            stack.push(th2);
        }
        zfa zfaVar = null;
        while (!stack.isEmpty()) {
            Throwable th3 = (Throwable) stack.pop();
            zfaVar = new zfa(th3.getLocalizedMessage(), th3.getClass().getName(), xp4Var.o(th3.getStackTrace()), zfaVar);
        }
        ?? obj = new Object();
        obj.b = str;
        obj.a = j;
        boolean z2 = true;
        obj.g = (byte) (obj.g | 1);
        s13 b = jv8.a.b(context);
        int i2 = ((ga0) b).c;
        if (i2 > 0) {
            if (i2 == 100) {
                z2 = false;
            }
            bool = Boolean.valueOf(z2);
        } else {
            bool = null;
        }
        ArrayList a = jv8.a(context);
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) zfaVar.c;
        String name = thread.getName();
        if (name != null) {
            List d = e23.d(stackTraceElementArr, 4);
            if (d != null) {
                arrayList.add(new da0(name, 4, d));
                if (z) {
                    Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = Thread.getAllStackTraces().entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry<Thread, StackTraceElement[]> next = it2.next();
                        Thread key = next.getKey();
                        if (!key.equals(thread)) {
                            StackTraceElement[] o = xp4Var.o(next.getValue());
                            String name2 = key.getName();
                            if (name2 != null) {
                                it = it2;
                                List d2 = e23.d(o, 0);
                                if (d2 != null) {
                                    arrayList.add(new da0(name2, 0, d2));
                                } else {
                                    i8d.i("Null frames");
                                    return;
                                }
                            } else {
                                i8d.i("Null name");
                                return;
                            }
                        } else {
                            it = it2;
                        }
                        it2 = it;
                    }
                }
                List unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
                ba0 c = e23.c(zfaVar, 0);
                ca0 e = e23.e();
                List a2 = e23Var.a();
                if (a2 != null) {
                    obj.c = new y90(new z90(unmodifiableList, c, null, null, e, a2), null, null, bool, b, a, i);
                    obj.d = e23Var.b(i);
                    w90 a3 = obj.a();
                    Map map = l74Var.c;
                    fj2 fj2Var = this.d;
                    ss2 ss2Var = this.e;
                    z13 b2 = b(a(a3, fj2Var, ss2Var, map), ss2Var);
                    if (!z) {
                        ((j23) this.g.c).a(new hg7(this, b2, l74Var, equals, (byte) 16));
                        return;
                    } else {
                        this.b.e(b2, l74Var.a, equals);
                        return;
                    }
                }
                i8d.i("Null binaries");
                return;
            }
            i8d.i("Null frames");
            return;
        }
        i8d.i("Null name");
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
                f23 f23Var = h23.g;
                String f = h23.f(file);
                f23Var.getClass();
                arrayList.add(new g90(f23.j(f), file.getName(), file));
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
            g90 g90Var = (g90) obj;
            if (str == null || str.equals(g90Var.b)) {
                ta3 ta3Var = this.c;
                f90 f90Var = g90Var.a;
                if (f90Var.f == null || f90Var.g == null) {
                    tl4 b = this.f.b(true);
                    f90 f90Var2 = g90Var.a;
                    String str2 = b.a;
                    e90 a = f90Var2.a();
                    a.e = str2;
                    f90 a2 = a.a();
                    String str3 = b.b;
                    e90 a3 = a2.a();
                    a3.f = str3;
                    g90Var = new g90(a3.a(), g90Var.b, g90Var.c);
                }
                if (str != null) {
                    z = true;
                } else {
                    z = false;
                }
                ti9 ti9Var = ta3Var.a;
                synchronized (ti9Var.f) {
                    taskCompletionSource = new TaskCompletionSource();
                    if (z) {
                        ((AtomicInteger) ti9Var.i.b).getAndIncrement();
                        if (ti9Var.f.size() < ti9Var.e) {
                            fje fjeVar = fje.b;
                            fjeVar.g("Enqueueing report: " + g90Var.b);
                            fjeVar.g("Queue size: " + ti9Var.f.size());
                            ti9Var.g.execute(new b02(ti9Var, g90Var, taskCompletionSource, (byte) 1));
                            fjeVar.g("Closing task for report: " + g90Var.b);
                            taskCompletionSource.trySetResult(g90Var);
                        } else {
                            ti9Var.a();
                            String str4 = "Dropping report due to queue being full: " + g90Var.b;
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str4, null);
                            }
                            ((AtomicInteger) ti9Var.i.c).getAndIncrement();
                            taskCompletionSource.trySetResult(g90Var);
                        }
                    } else {
                        ti9Var.b(g90Var, taskCompletionSource);
                    }
                }
                arrayList2.add(taskCompletionSource.getTask().continueWith(executor, new kw9(this)));
            }
        }
        return Tasks.whenAll(arrayList2);
    }
}
