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
public final class lia {
    public final y13 a;
    public final b23 b;
    public final pa3 c;
    public final fj2 d;
    public final ai4 e;
    public final ms5 f;
    public final w37 g;

    public lia(y13 y13Var, b23 b23Var, pa3 pa3Var, fj2 fj2Var, ai4 ai4Var, ms5 ms5Var, w37 w37Var) {
        this.a = y13Var;
        this.b = b23Var;
        this.c = pa3Var;
        this.d = fj2Var;
        this.e = ai4Var;
        this.f = ms5Var;
        this.g = w37Var;
    }

    public static va0 a(va0 va0Var, fj2 fj2Var, ai4 ai4Var, Map map) {
        Map unmodifiableMap;
        ua0 a = va0Var.a();
        String b = ((ug4) fj2Var.c).b();
        if (b != null) {
            a.f = new ib0(b);
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "No log data to include with this event.", null);
        }
        boolean isEmpty = map.isEmpty();
        sm4 sm4Var = (sm4) ai4Var.d;
        if (isEmpty) {
            unmodifiableMap = ((r46) ((AtomicMarkableReference) sm4Var.c).getReference()).a();
        } else {
            HashMap hashMap = new HashMap(((r46) ((AtomicMarkableReference) sm4Var.c).getReference()).a());
            int i = 0;
            for (Map.Entry entry : map.entrySet()) {
                String b2 = r46.b(1024, (String) entry.getKey());
                if (hashMap.size() >= 64 && !hashMap.containsKey(b2)) {
                    i++;
                } else {
                    hashMap.put(b2, r46.b(1024, (String) entry.getValue()));
                }
            }
            if (i > 0) {
                Log.w("FirebaseCrashlytics", "Ignored " + i + " keys when adding event specific keys. Maximum allowable: 1024", null);
            }
            unmodifiableMap = DesugarCollections.unmodifiableMap(hashMap);
        }
        List f = f(unmodifiableMap);
        List f2 = f(((r46) ((AtomicMarkableReference) ((sm4) ai4Var.e).c).getReference()).a());
        if (!f.isEmpty() || !f2.isEmpty()) {
            wa0 a2 = va0Var.c.a();
            a2.b = f;
            a2.c = f2;
            a.d = a2.a();
        }
        return a.a();
    }

    public static t13 b(va0 va0Var, ai4 ai4Var) {
        List a = ((kj2) ai4Var.f).a();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < a.size(); i++) {
            xu9 xu9Var = (xu9) a.get(i);
            xu9Var.getClass();
            ?? obj = new Object();
            mc0 mc0Var = (mc0) xu9Var;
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
                        i1g.h("Null parameterKey");
                        return null;
                    }
                } else {
                    i1g.h("Null rolloutId");
                    return null;
                }
            } else {
                i1g.h("Null variantId");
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

    public static lia d(Context context, ms5 ms5Var, ai4 ai4Var, ps psVar, fj2 fj2Var, ai4 ai4Var2, jf4 jf4Var, wd1 wd1Var, dy3 dy3Var, o03 o03Var, w37 w37Var) {
        y13 y13Var = new y13(context, ms5Var, psVar, jf4Var, wd1Var);
        b23 b23Var = new b23(ai4Var, wd1Var, o03Var);
        z13 z13Var = pa3.b;
        p0f.b(context);
        return new lia(y13Var, b23Var, new pa3(new yj9(p0f.a().c(new j71(pa3.c, pa3.d)).a("FIREBASE_CRASHLYTICS_REPORT", new v64("json"), pa3.e), wd1Var.c(), dy3Var)), fj2Var, ai4Var2, ms5Var, w37Var);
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
                    i1g.h("Null value");
                    return null;
                }
            } else {
                i1g.h("Null key");
                return null;
            }
        }
        Collections.sort(arrayList, new v5a((byte) 4));
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public final ApplicationExitInfo e(String str, List list, Predicate predicate) {
        long lastModified = this.b.b.b(str, "start-time").lastModified();
        for (Object obj : list) {
            ApplicationExitInfo a = t6a.a(obj);
            if (a.getTimestamp() >= lastModified && predicate.test(a)) {
                return a;
            }
        }
        return null;
    }

    public final void g(Throwable th, Thread thread, String str, m84 m84Var, boolean z) {
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it;
        boolean equals = str.equals("crash");
        long j = m84Var.b;
        y13 y13Var = this.a;
        Context context = y13Var.a;
        int i = context.getResources().getConfiguration().orientation;
        jf4 jf4Var = y13Var.d;
        Stack stack = new Stack();
        for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
            stack.push(th2);
        }
        Boolean bool = null;
        fha fhaVar = null;
        while (!stack.isEmpty()) {
            Throwable th3 = (Throwable) stack.pop();
            fhaVar = new fha(th3.getLocalizedMessage(), th3.getClass().getName(), jf4Var.D(th3.getStackTrace()), fhaVar, (byte) 20);
        }
        fha fhaVar2 = fhaVar;
        ?? obj = new Object();
        obj.c = str;
        obj.b = j;
        boolean z2 = true;
        obj.a = (byte) (obj.a | 1);
        m13 b = zw8.a.b(context);
        int i2 = ((fb0) b).c;
        if (i2 > 0) {
            if (i2 == 100) {
                z2 = false;
            }
            bool = Boolean.valueOf(z2);
        }
        Boolean bool2 = bool;
        ArrayList a = zw8.a(context);
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) fhaVar2.d;
        String name = thread.getName();
        if (name != null) {
            List d = y13.d(stackTraceElementArr, 4);
            if (d != null) {
                arrayList.add(new cb0(name, 4, d));
                if (z) {
                    Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = Thread.getAllStackTraces().entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry<Thread, StackTraceElement[]> next = it2.next();
                        Thread key = next.getKey();
                        if (!key.equals(thread)) {
                            StackTraceElement[] D = jf4Var.D(next.getValue());
                            String name2 = key.getName();
                            if (name2 != null) {
                                it = it2;
                                List d2 = y13.d(D, 0);
                                if (d2 != null) {
                                    arrayList.add(new cb0(name2, 0, d2));
                                } else {
                                    i1g.h("Null frames");
                                    return;
                                }
                            } else {
                                i1g.h("Null name");
                                return;
                            }
                        } else {
                            it = it2;
                        }
                        it2 = it;
                    }
                }
                List unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
                ab0 c = y13.c(fhaVar2, 0);
                bb0 e = y13.e();
                List a2 = y13Var.a();
                if (a2 != null) {
                    obj.d = new xa0(new ya0(unmodifiableList, c, null, null, e, a2), null, null, bool2, b, a, i);
                    obj.e = y13Var.b(i);
                    va0 a3 = obj.a();
                    Map map = m84Var.c;
                    fj2 fj2Var = this.d;
                    ai4 ai4Var = this.e;
                    t13 b2 = b(a(a3, fj2Var, ai4Var, map), ai4Var);
                    if (!z) {
                        ((d23) this.g.c).a(new ki7(this, b2, m84Var, equals, (byte) 15));
                        return;
                    } else {
                        this.b.e(b2, m84Var.a, equals);
                        return;
                    }
                }
                i1g.h("Null binaries");
                return;
            }
            i1g.h("Null frames");
            return;
        }
        i1g.h("Null name");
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
                z13 z13Var = b23.g;
                String f = b23.f(file);
                z13Var.getClass();
                arrayList.add(new fa0(z13.j(f), file.getName(), file));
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
                pa3 pa3Var = this.c;
                ea0 ea0Var = fa0Var.a;
                if (ea0Var.f == null || ea0Var.g == null) {
                    in4 b = this.f.b(true);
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
                yj9 yj9Var = pa3Var.a;
                synchronized (yj9Var.f) {
                    taskCompletionSource = new TaskCompletionSource();
                    if (z) {
                        ((AtomicInteger) yj9Var.i.b).getAndIncrement();
                        if (yj9Var.f.size() < yj9Var.e) {
                            k1i k1iVar = k1i.d;
                            k1iVar.h("Enqueueing report: " + fa0Var.b);
                            k1iVar.h("Queue size: " + yj9Var.f.size());
                            yj9Var.g.execute(new vz1(yj9Var, fa0Var, taskCompletionSource, (byte) 1));
                            k1iVar.h("Closing task for report: " + fa0Var.b);
                            taskCompletionSource.trySetResult(fa0Var);
                        } else {
                            yj9Var.a();
                            String str4 = "Dropping report due to queue being full: " + fa0Var.b;
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str4, null);
                            }
                            ((AtomicInteger) yj9Var.i.c).getAndIncrement();
                            taskCompletionSource.trySetResult(fa0Var);
                        }
                    } else {
                        yj9Var.b(fa0Var, taskCompletionSource);
                    }
                }
                arrayList2.add(taskCompletionSource.getTask().continueWith(executor, new t6a(this, (byte) 5)));
            }
        }
        return Tasks.whenAll(arrayList2);
    }
}
