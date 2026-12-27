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
public final class tsa {
    public final t43 a;
    public final w43 b;
    public final md3 c;
    public final sl2 d;
    public final tl4 e;
    public final by5 f;
    public final ta7 g;

    public tsa(t43 t43Var, w43 w43Var, md3 md3Var, sl2 sl2Var, tl4 tl4Var, by5 by5Var, ta7 ta7Var) {
        this.a = t43Var;
        this.b = w43Var;
        this.c = md3Var;
        this.d = sl2Var;
        this.e = tl4Var;
        this.f = by5Var;
        this.g = ta7Var;
    }

    public static lb0 a(lb0 lb0Var, sl2 sl2Var, tl4 tl4Var, Map map) {
        Map unmodifiableMap;
        kb0 a = lb0Var.a();
        String c = ((nk4) sl2Var.c).c();
        if (c != null) {
            a.f = new yb0(c);
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "No log data to include with this event.", null);
        }
        boolean isEmpty = map.isEmpty();
        mq4 mq4Var = (mq4) tl4Var.d;
        if (isEmpty) {
            unmodifiableMap = ((oa6) ((AtomicMarkableReference) mq4Var.b).getReference()).a();
        } else {
            HashMap hashMap = new HashMap(((oa6) ((AtomicMarkableReference) mq4Var.b).getReference()).a());
            int i = 0;
            for (Map.Entry entry : map.entrySet()) {
                String b = oa6.b(1024, (String) entry.getKey());
                if (hashMap.size() >= 64 && !hashMap.containsKey(b)) {
                    i++;
                } else {
                    hashMap.put(b, oa6.b(1024, (String) entry.getValue()));
                }
            }
            if (i > 0) {
                Log.w("FirebaseCrashlytics", "Ignored " + i + " keys when adding event specific keys. Maximum allowable: 1024", null);
            }
            unmodifiableMap = DesugarCollections.unmodifiableMap(hashMap);
        }
        List f = f(unmodifiableMap);
        List f2 = f(((oa6) ((AtomicMarkableReference) ((mq4) tl4Var.e).b).getReference()).a());
        if (!f.isEmpty() || !f2.isEmpty()) {
            mb0 a2 = lb0Var.c.a();
            a2.b = f;
            a2.c = f2;
            a.d = a2.a();
        }
        return a.a();
    }

    public static o43 b(lb0 lb0Var, tl4 tl4Var) {
        List i = ((ys4) tl4Var.f).i();
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < i.size(); i2++) {
            f4a f4aVar = (f4a) i.get(i2);
            f4aVar.getClass();
            ?? obj = new Object();
            cd0 cd0Var = (cd0) f4aVar;
            String str = cd0Var.e;
            if (str != null) {
                String str2 = cd0Var.b;
                if (str2 != null) {
                    obj.a = new bc0(str2, str);
                    String str3 = cd0Var.c;
                    if (str3 != null) {
                        obj.b = str3;
                        obj.c = cd0Var.d;
                        obj.d = cd0Var.f;
                        obj.e = (byte) (obj.e | 1);
                        arrayList.add(obj.a());
                    } else {
                        yaf.i("Null parameterKey");
                        return null;
                    }
                } else {
                    yaf.i("Null rolloutId");
                    return null;
                }
            } else {
                yaf.i("Null variantId");
                return null;
            }
        }
        if (arrayList.isEmpty()) {
            return lb0Var;
        }
        kb0 a = lb0Var.a();
        a.g = new cc0(arrayList);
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

    public static tsa d(Context context, by5 by5Var, tl4 tl4Var, ct ctVar, sl2 sl2Var, tl4 tl4Var2, us4 us4Var, ff1 ff1Var, ti4 ti4Var, j33 j33Var, ta7 ta7Var) {
        t43 t43Var = new t43(context, by5Var, ctVar, us4Var, ff1Var);
        w43 w43Var = new w43(tl4Var, ff1Var, j33Var);
        u43 u43Var = md3.b;
        s9e.b(context);
        return new tsa(t43Var, w43Var, new md3(new dt9(s9e.a().c(new n81(md3.c, md3.d)).a("FIREBASE_CRASHLYTICS_REPORT", new la4("json"), md3.e), ff1Var.c(), ti4Var)), sl2Var, tl4Var2, by5Var, ta7Var);
    }

    public static List f(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str != null) {
                String str2 = (String) entry.getValue();
                if (str2 != null) {
                    arrayList.add(new za0(str, str2));
                } else {
                    yaf.i("Null value");
                    return null;
                }
            } else {
                yaf.i("Null key");
                return null;
            }
        }
        Collections.sort(arrayList, new rfa((byte) 3));
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public final ApplicationExitInfo e(String str, List list, Predicate predicate) {
        long lastModified = this.b.b.b(str, "start-time").lastModified();
        for (Object obj : list) {
            ApplicationExitInfo a = oga.a(obj);
            if (a.getTimestamp() >= lastModified && predicate.test(a)) {
                return a;
            }
        }
        return null;
    }

    public final void g(Throwable th, Thread thread, String str, bc4 bc4Var, boolean z) {
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it;
        boolean equals = str.equals("crash");
        long j = bc4Var.b;
        t43 t43Var = this.a;
        Context context = t43Var.a;
        int i = context.getResources().getConfiguration().orientation;
        us4 us4Var = t43Var.d;
        Stack stack = new Stack();
        for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
            stack.push(th2);
        }
        Boolean bool = null;
        ira iraVar = null;
        while (!stack.isEmpty()) {
            Throwable th3 = (Throwable) stack.pop();
            iraVar = new ira(th3.getLocalizedMessage(), th3.getClass().getName(), us4Var.o(th3.getStackTrace()), iraVar, false, (byte) 19);
        }
        ira iraVar2 = iraVar;
        ?? obj = new Object();
        obj.c = str;
        obj.b = j;
        boolean z2 = true;
        obj.a = (byte) (obj.a | 1);
        h43 b = n59.a.b(context);
        int i2 = ((vb0) b).c;
        if (i2 > 0) {
            if (i2 == 100) {
                z2 = false;
            }
            bool = Boolean.valueOf(z2);
        }
        Boolean bool2 = bool;
        ArrayList a = n59.a(context);
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) iraVar2.d;
        String name = thread.getName();
        if (name != null) {
            List d = t43.d(stackTraceElementArr, 4);
            if (d != null) {
                arrayList.add(new sb0(name, 4, d));
                if (z) {
                    Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = Thread.getAllStackTraces().entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry<Thread, StackTraceElement[]> next = it2.next();
                        Thread key = next.getKey();
                        if (!key.equals(thread)) {
                            StackTraceElement[] o = us4Var.o(next.getValue());
                            String name2 = key.getName();
                            if (name2 != null) {
                                it = it2;
                                List d2 = t43.d(o, 0);
                                if (d2 != null) {
                                    arrayList.add(new sb0(name2, 0, d2));
                                } else {
                                    yaf.i("Null frames");
                                    return;
                                }
                            } else {
                                yaf.i("Null name");
                                return;
                            }
                        } else {
                            it = it2;
                        }
                        it2 = it;
                    }
                }
                List unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
                qb0 c = t43.c(iraVar2, 0);
                rb0 e = t43.e();
                List a2 = t43Var.a();
                if (a2 != null) {
                    obj.d = new nb0(new ob0(unmodifiableList, c, null, null, e, a2), null, null, bool2, b, a, i);
                    obj.e = t43Var.b(i);
                    lb0 a3 = obj.a();
                    Map map = bc4Var.c;
                    sl2 sl2Var = this.d;
                    tl4 tl4Var = this.e;
                    o43 b2 = b(a(a3, sl2Var, tl4Var, map), tl4Var);
                    if (!z) {
                        ((y43) this.g.c).a(new np7(this, b2, bc4Var, equals, (byte) 15));
                        return;
                    } else {
                        this.b.e(b2, bc4Var.a, equals);
                        return;
                    }
                }
                yaf.i("Null binaries");
                return;
            }
            yaf.i("Null frames");
            return;
        }
        yaf.i("Null name");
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
                u43 u43Var = w43.g;
                String f = w43.f(file);
                u43Var.getClass();
                arrayList.add(new va0(u43.j(f), file.getName(), file));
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
            va0 va0Var = (va0) obj;
            if (str == null || str.equals(va0Var.b)) {
                md3 md3Var = this.c;
                ua0 ua0Var = va0Var.a;
                if (ua0Var.f == null || ua0Var.g == null) {
                    dr4 b = this.f.b(true);
                    ua0 ua0Var2 = va0Var.a;
                    String str2 = b.a;
                    ta0 a = ua0Var2.a();
                    a.e = str2;
                    ua0 a2 = a.a();
                    String str3 = b.b;
                    ta0 a3 = a2.a();
                    a3.f = str3;
                    va0Var = new va0(a3.a(), va0Var.b, va0Var.c);
                }
                if (str != null) {
                    z = true;
                } else {
                    z = false;
                }
                dt9 dt9Var = md3Var.a;
                synchronized (dt9Var.f) {
                    taskCompletionSource = new TaskCompletionSource();
                    if (z) {
                        ((AtomicInteger) dt9Var.i.b).getAndIncrement();
                        if (dt9Var.f.size() < dt9Var.e) {
                            bbh bbhVar = bbh.d;
                            bbhVar.D1("Enqueueing report: " + va0Var.b);
                            bbhVar.D1("Queue size: " + dt9Var.f.size());
                            dt9Var.g.execute(new q12(dt9Var, va0Var, taskCompletionSource, (byte) 1));
                            bbhVar.D1("Closing task for report: " + va0Var.b);
                            taskCompletionSource.trySetResult(va0Var);
                        } else {
                            dt9Var.a();
                            String str4 = "Dropping report due to queue being full: " + va0Var.b;
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str4, null);
                            }
                            ((AtomicInteger) dt9Var.i.c).getAndIncrement();
                            taskCompletionSource.trySetResult(va0Var);
                        }
                    } else {
                        dt9Var.b(va0Var, taskCompletionSource);
                    }
                }
                arrayList2.add(taskCompletionSource.getTask().continueWith(executor, new oga(this, (byte) 5)));
            }
        }
        return Tasks.whenAll(arrayList2);
    }
}
