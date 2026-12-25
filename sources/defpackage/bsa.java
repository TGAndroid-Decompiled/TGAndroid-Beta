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
public final class bsa {
    public final z43 a;
    public final c53 b;
    public final sd3 c;
    public final zl2 d;
    public final yl4 e;
    public final gy5 f;
    public final ma7 g;

    public bsa(z43 z43Var, c53 c53Var, sd3 sd3Var, zl2 zl2Var, yl4 yl4Var, gy5 gy5Var, ma7 ma7Var) {
        this.a = z43Var;
        this.b = c53Var;
        this.c = sd3Var;
        this.d = zl2Var;
        this.e = yl4Var;
        this.f = gy5Var;
        this.g = ma7Var;
    }

    public static nb0 a(nb0 nb0Var, zl2 zl2Var, yl4 yl4Var, Map map) {
        Map unmodifiableMap;
        mb0 a = nb0Var.a();
        String c = ((sk4) zl2Var.c).c();
        if (c != null) {
            a.f = new ac0(c);
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "No log data to include with this event.", null);
        }
        boolean isEmpty = map.isEmpty();
        tq4 tq4Var = (tq4) yl4Var.d;
        if (isEmpty) {
            unmodifiableMap = ((ta6) ((AtomicMarkableReference) tq4Var.b).getReference()).a();
        } else {
            HashMap hashMap = new HashMap(((ta6) ((AtomicMarkableReference) tq4Var.b).getReference()).a());
            int i = 0;
            for (Map.Entry entry : map.entrySet()) {
                String b = ta6.b(1024, (String) entry.getKey());
                if (hashMap.size() >= 64 && !hashMap.containsKey(b)) {
                    i++;
                } else {
                    hashMap.put(b, ta6.b(1024, (String) entry.getValue()));
                }
            }
            if (i > 0) {
                Log.w("FirebaseCrashlytics", "Ignored " + i + " keys when adding event specific keys. Maximum allowable: 1024", null);
            }
            unmodifiableMap = DesugarCollections.unmodifiableMap(hashMap);
        }
        List f = f(unmodifiableMap);
        List f2 = f(((ta6) ((AtomicMarkableReference) ((tq4) yl4Var.e).b).getReference()).a());
        if (!f.isEmpty() || !f2.isEmpty()) {
            ob0 a2 = nb0Var.c.a();
            a2.b = f;
            a2.c = f2;
            a.d = a2.a();
        }
        return a.a();
    }

    public static u43 b(nb0 nb0Var, yl4 yl4Var) {
        List i = ((x87) yl4Var.f).i();
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < i.size(); i2++) {
            l3a l3aVar = (l3a) i.get(i2);
            l3aVar.getClass();
            ?? obj = new Object();
            ed0 ed0Var = (ed0) l3aVar;
            String str = ed0Var.e;
            if (str != null) {
                String str2 = ed0Var.b;
                if (str2 != null) {
                    obj.a = new dc0(str2, str);
                    String str3 = ed0Var.c;
                    if (str3 != null) {
                        obj.b = str3;
                        obj.c = ed0Var.d;
                        obj.d = ed0Var.f;
                        obj.e = (byte) (obj.e | 1);
                        arrayList.add(obj.a());
                    } else {
                        pod.j("Null parameterKey");
                        return null;
                    }
                } else {
                    pod.j("Null rolloutId");
                    return null;
                }
            } else {
                pod.j("Null variantId");
                return null;
            }
        }
        if (arrayList.isEmpty()) {
            return nb0Var;
        }
        mb0 a = nb0Var.a();
        a.g = new ec0(arrayList);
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

    public static bsa d(Context context, gy5 gy5Var, yl4 yl4Var, et etVar, zl2 zl2Var, yl4 yl4Var2, at4 at4Var, jf1 jf1Var, yi4 yi4Var, p33 p33Var, ma7 ma7Var) {
        z43 z43Var = new z43(context, gy5Var, etVar, at4Var, jf1Var);
        c53 c53Var = new c53(yl4Var, jf1Var, p33Var);
        a53 a53Var = sd3.b;
        fpc.b(context);
        return new bsa(z43Var, c53Var, new sd3(new ks9(fpc.a().c(new r81(sd3.c, sd3.d)).a("FIREBASE_CRASHLYTICS_REPORT", new pa4("json"), sd3.e), jf1Var.c(), yi4Var)), zl2Var, yl4Var2, gy5Var, ma7Var);
    }

    public static List f(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str != null) {
                String str2 = (String) entry.getValue();
                if (str2 != null) {
                    arrayList.add(new bb0(str, str2));
                } else {
                    pod.j("Null value");
                    return null;
                }
            } else {
                pod.j("Null key");
                return null;
            }
        }
        Collections.sort(arrayList, new zea((byte) 3));
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public final ApplicationExitInfo e(String str, List list, Predicate predicate) {
        long lastModified = this.b.b.b(str, "start-time").lastModified();
        for (Object obj : list) {
            ApplicationExitInfo c = wfa.c(obj);
            if (c.getTimestamp() >= lastModified && predicate.test(c)) {
                return c;
            }
        }
        return null;
    }

    public final void g(Throwable th, Thread thread, String str, gc4 gc4Var, boolean z) {
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it;
        boolean equals = str.equals("crash");
        long j = gc4Var.b;
        z43 z43Var = this.a;
        Context context = z43Var.a;
        int i = context.getResources().getConfiguration().orientation;
        at4 at4Var = z43Var.d;
        Stack stack = new Stack();
        for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
            stack.push(th2);
        }
        Boolean bool = null;
        fld fldVar = null;
        while (!stack.isEmpty()) {
            Throwable th3 = (Throwable) stack.pop();
            fldVar = new fld(th3.getLocalizedMessage(), th3.getClass().getName(), at4Var.h(th3.getStackTrace()), fldVar, (byte) 18);
        }
        fld fldVar2 = fldVar;
        ?? obj = new Object();
        obj.c = str;
        obj.b = j;
        boolean z2 = true;
        obj.a = (byte) (obj.a | 1);
        n43 b = t49.a.b(context);
        int i2 = ((xb0) b).c;
        if (i2 > 0) {
            if (i2 == 100) {
                z2 = false;
            }
            bool = Boolean.valueOf(z2);
        }
        Boolean bool2 = bool;
        ArrayList a = t49.a(context);
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) fldVar2.d;
        String name = thread.getName();
        if (name != null) {
            List d = z43.d(stackTraceElementArr, 4);
            if (d != null) {
                arrayList.add(new ub0(name, 4, d));
                if (z) {
                    Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = Thread.getAllStackTraces().entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry<Thread, StackTraceElement[]> next = it2.next();
                        Thread key = next.getKey();
                        if (!key.equals(thread)) {
                            StackTraceElement[] h = at4Var.h(next.getValue());
                            String name2 = key.getName();
                            if (name2 != null) {
                                it = it2;
                                List d2 = z43.d(h, 0);
                                if (d2 != null) {
                                    arrayList.add(new ub0(name2, 0, d2));
                                } else {
                                    pod.j("Null frames");
                                    return;
                                }
                            } else {
                                pod.j("Null name");
                                return;
                            }
                        } else {
                            it = it2;
                        }
                        it2 = it;
                    }
                }
                List unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
                sb0 c = z43.c(fldVar2, 0);
                tb0 e = z43.e();
                List a2 = z43Var.a();
                if (a2 != null) {
                    obj.d = new pb0(new qb0(unmodifiableList, c, null, null, e, a2), null, null, bool2, b, a, i);
                    obj.e = z43Var.b(i);
                    nb0 a3 = obj.a();
                    Map map = gc4Var.c;
                    zl2 zl2Var = this.d;
                    yl4 yl4Var = this.e;
                    u43 b2 = b(a(a3, zl2Var, yl4Var, map), yl4Var);
                    if (!z) {
                        ((e53) this.g.c).a(new fp7(this, b2, gc4Var, equals, (byte) 15));
                        return;
                    } else {
                        this.b.e(b2, gc4Var.a, equals);
                        return;
                    }
                }
                pod.j("Null binaries");
                return;
            }
            pod.j("Null frames");
            return;
        }
        pod.j("Null name");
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
                a53 a53Var = c53.g;
                String f = c53.f(file);
                a53Var.getClass();
                arrayList.add(new xa0(a53.j(f), file.getName(), file));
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
            xa0 xa0Var = (xa0) obj;
            if (str == null || str.equals(xa0Var.b)) {
                sd3 sd3Var = this.c;
                wa0 wa0Var = xa0Var.a;
                if (wa0Var.f == null || wa0Var.g == null) {
                    kr4 b = this.f.b(true);
                    wa0 wa0Var2 = xa0Var.a;
                    String str2 = b.a;
                    va0 a = wa0Var2.a();
                    a.e = str2;
                    wa0 a2 = a.a();
                    String str3 = b.b;
                    va0 a3 = a2.a();
                    a3.f = str3;
                    xa0Var = new xa0(a3.a(), xa0Var.b, xa0Var.c);
                }
                if (str != null) {
                    z = true;
                } else {
                    z = false;
                }
                ks9 ks9Var = sd3Var.a;
                synchronized (ks9Var.f) {
                    taskCompletionSource = new TaskCompletionSource();
                    if (z) {
                        ((AtomicInteger) ks9Var.i.b).getAndIncrement();
                        if (ks9Var.f.size() < ks9Var.e) {
                            mqf mqfVar = mqf.d;
                            mqfVar.E1("Enqueueing report: " + xa0Var.b);
                            mqfVar.E1("Queue size: " + ks9Var.f.size());
                            ks9Var.g.execute(new v12(ks9Var, xa0Var, taskCompletionSource, (byte) 1));
                            mqfVar.E1("Closing task for report: " + xa0Var.b);
                            taskCompletionSource.trySetResult(xa0Var);
                        } else {
                            ks9Var.a();
                            String str4 = "Dropping report due to queue being full: " + xa0Var.b;
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str4, null);
                            }
                            ((AtomicInteger) ks9Var.i.c).getAndIncrement();
                            taskCompletionSource.trySetResult(xa0Var);
                        }
                    } else {
                        ks9Var.b(xa0Var, taskCompletionSource);
                    }
                }
                arrayList2.add(taskCompletionSource.getTask().continueWith(executor, new wfa(this, (byte) 5)));
            }
        }
        return Tasks.whenAll(arrayList2);
    }
}
