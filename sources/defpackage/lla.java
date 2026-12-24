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
public final class lla {
    public final r23 a;
    public final u23 b;
    public final fb3 c;
    public final vj2 d;
    public final eh4 e;
    public final ws5 f;
    public final b57 g;

    public lla(r23 r23Var, u23 u23Var, fb3 fb3Var, vj2 vj2Var, eh4 eh4Var, ws5 ws5Var, b57 b57Var) {
        this.a = r23Var;
        this.b = u23Var;
        this.c = fb3Var;
        this.d = vj2Var;
        this.e = eh4Var;
        this.f = ws5Var;
        this.g = b57Var;
    }

    public static ca0 a(ca0 ca0Var, vj2 vj2Var, eh4 eh4Var, Map map) {
        Map unmodifiableMap;
        ba0 a = ca0Var.a();
        String b = ((ag4) vj2Var.c).b();
        if (b != null) {
            a.e = new pa0(b);
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "No log data to include with this event.", null);
        }
        boolean isEmpty = map.isEmpty();
        sl4 sl4Var = (sl4) eh4Var.d;
        if (isEmpty) {
            unmodifiableMap = ((v46) ((AtomicMarkableReference) sl4Var.b).getReference()).a();
        } else {
            HashMap hashMap = new HashMap(((v46) ((AtomicMarkableReference) sl4Var.b).getReference()).a());
            int i = 0;
            for (Map.Entry entry : map.entrySet()) {
                String b2 = v46.b(1024, (String) entry.getKey());
                if (hashMap.size() >= 64 && !hashMap.containsKey(b2)) {
                    i++;
                } else {
                    hashMap.put(b2, v46.b(1024, (String) entry.getValue()));
                }
            }
            if (i > 0) {
                Log.w("FirebaseCrashlytics", "Ignored " + i + " keys when adding event specific keys. Maximum allowable: 1024", null);
            }
            unmodifiableMap = DesugarCollections.unmodifiableMap(hashMap);
        }
        List f = f(unmodifiableMap);
        List f2 = f(((v46) ((AtomicMarkableReference) ((sl4) eh4Var.e).b).getReference()).a());
        if (!f.isEmpty() || !f2.isEmpty()) {
            da0 a2 = ca0Var.c.a();
            a2.b = f;
            a2.c = f2;
            a.c = a2.a();
        }
        return a.a();
    }

    public static m23 b(ca0 ca0Var, eh4 eh4Var) {
        List g = ((wl9) eh4Var.f).g();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < g.size(); i++) {
            ux9 ux9Var = (ux9) g.get(i);
            ux9Var.getClass();
            ?? obj = new Object();
            tb0 tb0Var = (tb0) ux9Var;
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
                        hed.f("Null parameterKey");
                        return null;
                    }
                } else {
                    hed.f("Null rolloutId");
                    return null;
                }
            } else {
                hed.f("Null variantId");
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

    public static lla d(Context context, ws5 ws5Var, eh4 eh4Var, ds dsVar, vj2 vj2Var, eh4 eh4Var2, fn4 fn4Var, rd1 rd1Var, fn4 fn4Var2, h13 h13Var, b57 b57Var) {
        r23 r23Var = new r23(context, ws5Var, dsVar, fn4Var, rd1Var);
        u23 u23Var = new u23(eh4Var, rd1Var, h13Var);
        s23 s23Var = fb3.b;
        iic.b(context);
        return new lla(r23Var, u23Var, new fb3(new qm9(iic.a().c(new z61(fb3.c, fb3.d)).a("FIREBASE_CRASHLYTICS_REPORT", new m64("json"), fb3.e), rd1Var.c(), fn4Var2)), vj2Var, eh4Var2, ws5Var, b57Var);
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
                    hed.f("Null value");
                    return null;
                }
            } else {
                hed.f("Null key");
                return null;
            }
        }
        Collections.sort(arrayList, new jla((byte) 0));
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public final ApplicationExitInfo e(String str, List list, Predicate predicate) {
        long lastModified = this.b.b.b(str, "start-time").lastModified();
        for (Object obj : list) {
            ApplicationExitInfo c = d0a.c(obj);
            if (c.getTimestamp() >= lastModified && predicate.test(c)) {
                return c;
            }
        }
        return null;
    }

    public final void g(Throwable th, Thread thread, String str, c84 c84Var, boolean z) {
        Boolean bool;
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it;
        boolean equals = str.equals("crash");
        long j = c84Var.b;
        r23 r23Var = this.a;
        Context context = r23Var.a;
        int i = context.getResources().getConfiguration().orientation;
        fn4 fn4Var = r23Var.d;
        Stack stack = new Stack();
        for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
            stack.push(th2);
        }
        xcd xcdVar = null;
        while (!stack.isEmpty()) {
            Throwable th3 = (Throwable) stack.pop();
            xcdVar = new xcd(th3.getLocalizedMessage(), th3.getClass().getName(), fn4Var.l(th3.getStackTrace()), xcdVar);
        }
        ?? obj = new Object();
        obj.b = str;
        obj.a = j;
        boolean z2 = true;
        obj.g = (byte) (obj.g | 1);
        f23 b = az8.a.b(context);
        int i2 = ((ma0) b).c;
        if (i2 > 0) {
            if (i2 == 100) {
                z2 = false;
            }
            bool = Boolean.valueOf(z2);
        } else {
            bool = null;
        }
        ArrayList a = az8.a(context);
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) xcdVar.c;
        String name = thread.getName();
        if (name != null) {
            List d = r23.d(stackTraceElementArr, 4);
            if (d != null) {
                arrayList.add(new ja0(name, 4, d));
                if (z) {
                    Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = Thread.getAllStackTraces().entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry<Thread, StackTraceElement[]> next = it2.next();
                        Thread key = next.getKey();
                        if (!key.equals(thread)) {
                            StackTraceElement[] l = fn4Var.l(next.getValue());
                            String name2 = key.getName();
                            if (name2 != null) {
                                it = it2;
                                List d2 = r23.d(l, 0);
                                if (d2 != null) {
                                    arrayList.add(new ja0(name2, 0, d2));
                                } else {
                                    hed.f("Null frames");
                                    return;
                                }
                            } else {
                                hed.f("Null name");
                                return;
                            }
                        } else {
                            it = it2;
                        }
                        it2 = it;
                    }
                }
                List unmodifiableList = DesugarCollections.unmodifiableList(arrayList);
                ha0 c = r23.c(xcdVar, 0);
                ia0 e = r23.e();
                List a2 = r23Var.a();
                if (a2 != null) {
                    obj.c = new ea0(new fa0(unmodifiableList, c, null, null, e, a2), null, null, bool, b, a, i);
                    obj.d = r23Var.b(i);
                    ca0 a3 = obj.a();
                    Map map = c84Var.c;
                    vj2 vj2Var = this.d;
                    eh4 eh4Var = this.e;
                    m23 b2 = b(a(a3, vj2Var, eh4Var, map), eh4Var);
                    if (!z) {
                        ((w23) this.g.c).a(new sj7(this, b2, c84Var, equals, (byte) 15));
                        return;
                    } else {
                        this.b.e(b2, c84Var.a, equals);
                        return;
                    }
                }
                hed.f("Null binaries");
                return;
            }
            hed.f("Null frames");
            return;
        }
        hed.f("Null name");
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
                s23 s23Var = u23.g;
                String f = u23.f(file);
                s23Var.getClass();
                arrayList.add(new m90(s23.j(f), file.getName(), file));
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
                fb3 fb3Var = this.c;
                l90 l90Var = m90Var.a;
                if (l90Var.f == null || l90Var.g == null) {
                    hm4 b = this.f.b(true);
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
                qm9 qm9Var = fb3Var.a;
                synchronized (qm9Var.f) {
                    taskCompletionSource = new TaskCompletionSource();
                    if (z) {
                        ((AtomicInteger) qm9Var.i.b).getAndIncrement();
                        if (qm9Var.f.size() < qm9Var.e) {
                            gpe gpeVar = gpe.b;
                            gpeVar.h("Enqueueing report: " + m90Var.b);
                            gpeVar.h("Queue size: " + qm9Var.f.size());
                            qm9Var.g.execute(new uz1(qm9Var, m90Var, taskCompletionSource, (byte) 1));
                            gpeVar.h("Closing task for report: " + m90Var.b);
                            taskCompletionSource.trySetResult(m90Var);
                        } else {
                            qm9Var.a();
                            String str4 = "Dropping report due to queue being full: " + m90Var.b;
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str4, null);
                            }
                            ((AtomicInteger) qm9Var.i.c).getAndIncrement();
                            taskCompletionSource.trySetResult(m90Var);
                        }
                    } else {
                        qm9Var.b(m90Var, taskCompletionSource);
                    }
                }
                arrayList2.add(taskCompletionSource.getTask().continueWith(executor, new ila(this, (byte) 0)));
            }
        }
        return Tasks.whenAll(arrayList2);
    }
}
