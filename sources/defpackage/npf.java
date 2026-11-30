package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.util.Log;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
public final class npf implements le9, OnSuccessListener {
    public static npf e;
    public int a;
    public final Object b;
    public Object c;
    public Object d;

    public npf(byte b) {
        switch (b) {
            case 3:
                hn hnVar = new hn(true, true, true);
                this.d = hnVar;
                Paint paint = new Paint(1);
                hnVar.w(hl.M(13.0f));
                hnVar.u(-1);
                hnVar.x(hl.o());
                paint.setColor(fn2.o(-16777216, 58));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                this.b = spannableStringBuilder;
                spannableStringBuilder.append((CharSequence) " ").setSpan(new yf3(hl.M(1.0f)), 0, 1, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                this.c = spannableStringBuilder2;
                spannableStringBuilder2.append((CharSequence) " ").setSpan(new yf3(hl.M(1.0f)), 0, 1, 0);
                return;
            default:
                this.b = new Object();
                this.c = null;
                this.d = null;
                this.a = 0;
                return;
        }
    }

    public static synchronized npf t(Context context) {
        npf npfVar;
        synchronized (npf.class) {
            npfVar = e;
            if (npfVar == null) {
                npfVar = new npf(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new nt7("MessengerIpcClient"))));
                e = npfVar;
            }
        }
        return npfVar;
    }

    public final npf a(hca hcaVar) {
        byte b;
        hcaVar.getClass();
        uy5 uy5Var = (uy5) this.b;
        a8d b2 = w7f.b(uy5Var, hcaVar);
        b6c b6cVar = (b6c) this.d;
        kp kpVar = (kp) b6cVar.c;
        int i = kpVar.b + 1;
        kpVar.b = i;
        Object[] objArr = (Object[]) kpVar.c;
        if (i == objArr.length) {
            int i2 = i << 1;
            kpVar.c = Arrays.copyOf(objArr, i2);
            kpVar.d = Arrays.copyOf((int[]) kpVar.d, i2);
        }
        ((Object[]) kpVar.c)[i] = hcaVar;
        b6cVar.h(b2.a);
        String str = (String) b6cVar.f;
        int i3 = b6cVar.b;
        while (true) {
            int r = b6cVar.r(i3);
            b = 10;
            if (r != -1) {
                char charAt = str.charAt(r);
                if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                    b6cVar.b = r;
                    b = lud.a(charAt);
                    break;
                }
                i3 = r + 1;
            } else {
                b6cVar.b = r;
                break;
            }
        }
        if (b != 4) {
            int ordinal = b2.ordinal();
            if (ordinal != 1 && ordinal != 2 && ordinal != 3) {
                if (((a8d) this.c) == b2) {
                    return this;
                }
                return new npf(uy5Var, b2, b6cVar, hcaVar);
            }
            return new npf(uy5Var, b2, b6cVar, hcaVar);
        }
        b6c.m(b6cVar, "Unexpected leading comma", 0, 6);
        throw null;
    }

    public final int b(hca hcaVar) {
        Object obj;
        boolean z;
        uy5 uy5Var = (uy5) this.b;
        b6c b6cVar = (b6c) this.d;
        hcaVar.getClass();
        a8d a8dVar = (a8d) this.c;
        int ordinal = a8dVar.ordinal();
        boolean z2 = false;
        int i = -1;
        if (ordinal != 0) {
            if (ordinal != 2) {
                boolean u = b6cVar.u();
                if (b6cVar.e()) {
                    int i2 = this.a;
                    if (i2 != -1 && !u) {
                        b6c.m(b6cVar, "Expected end of the array or comma", 0, 6);
                        throw null;
                    }
                    i = i2 + 1;
                    this.a = i;
                } else if (u) {
                    cve.a(b6cVar, "array");
                    throw null;
                }
            } else {
                int i3 = this.a;
                if (i3 % 2 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (i3 != -1) {
                        z2 = b6cVar.u();
                    }
                } else {
                    b6cVar.h(':');
                }
                if (b6cVar.e()) {
                    if (z) {
                        int i4 = this.a;
                        int i5 = b6cVar.b;
                        if (i4 == -1) {
                            if (z2) {
                                b6c.m(b6cVar, "Unexpected leading comma", i5, 4);
                                throw null;
                            }
                        } else if (!z2) {
                            b6c.m(b6cVar, "Expected comma after the key-value pair", i5, 4);
                            throw null;
                        }
                    }
                    i = this.a + 1;
                    this.a = i;
                } else if (z2) {
                    cve.a(b6cVar, "object");
                    throw null;
                }
            }
        } else {
            boolean u2 = b6cVar.u();
            if (b6cVar.e()) {
                String g = b6cVar.g();
                b6cVar.h(':');
                hcaVar.getClass();
                g.getClass();
                tjd.a(uy5Var, hcaVar);
                int d = hcaVar.d(g);
                if (d != -3) {
                    i = d;
                } else {
                    rq9 rq9Var = uy5Var.c;
                    a33 a33Var = new a33(hcaVar, uy5Var, (byte) 2);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) rq9Var.b;
                    Map map = (Map) concurrentHashMap.get(hcaVar);
                    sh5 sh5Var = tjd.a;
                    if (map != null) {
                        obj = map.get(sh5Var);
                    } else {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = a33Var.invoke();
                        Object obj2 = concurrentHashMap.get(hcaVar);
                        if (obj2 == null) {
                            obj2 = new ConcurrentHashMap(2);
                            concurrentHashMap.put(hcaVar, obj2);
                        }
                        ((Map) obj2).put(sh5Var, obj);
                    }
                    Integer num = (Integer) ((Map) obj).get(g);
                    if (num != null) {
                        i = num.intValue();
                    } else {
                        i = -3;
                    }
                }
                if (i == -3) {
                    String obj3 = ((String) b6cVar.f).subSequence(0, b6cVar.b).toString();
                    obj3.getClass();
                    b6cVar.l(obj3.lastIndexOf(g, obj3.length() - 1), "Encountered an unknown key '" + g + '\'', "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                    throw null;
                }
            } else if (u2) {
                cve.a(b6cVar, "object");
                throw null;
            }
        }
        if (a8dVar != a8d.e) {
            kp kpVar = (kp) b6cVar.c;
            ((int[]) kpVar.d)[kpVar.b] = i;
        }
        return i;
    }

    @Override
    public final void c() {
        q();
    }

    public final int d() {
        b6c b6cVar = (b6c) this.d;
        long i = b6cVar.i();
        int i2 = (int) i;
        if (i == i2) {
            return i2;
        }
        b6c.m(b6cVar, "Failed to parse int for input '" + i + '\'', 0, 6);
        throw null;
    }

    @Override
    public final void e(me9 me9Var) {
        q();
    }

    public final int f(hca hcaVar, int i) {
        hcaVar.getClass();
        return d();
    }

    public final long g() {
        return ((b6c) this.d).i();
    }

    public final long h(hca hcaVar, int i) {
        hcaVar.getClass();
        return g();
    }

    public final boolean i() {
        boolean z;
        b6c b6cVar = (b6c) this.d;
        int r = b6cVar.r(b6cVar.t());
        String str = (String) b6cVar.f;
        int length = str.length() - r;
        if (length >= 4 && r != -1) {
            int i = 0;
            while (true) {
                if (i < 4) {
                    if ("null".charAt(i) != str.charAt(r + i)) {
                        break;
                    }
                    i++;
                } else if (length <= 4 || lud.a(str.charAt(r + 4)) != 0) {
                    b6cVar.b = r + 4;
                    z = true;
                }
            }
        }
        z = false;
        if (!z) {
            return true;
        }
        return false;
    }

    public final Object j(hca hcaVar, int i, lz5 lz5Var, Object obj) {
        hcaVar.getClass();
        lz5Var.getClass();
        if (!lz5Var.d().c() && !i()) {
            return null;
        }
        return l(lz5Var);
    }

    public final Object k(hca hcaVar, int i, lz5 lz5Var, Object obj) {
        boolean z;
        kp kpVar = (kp) ((b6c) this.d).c;
        hcaVar.getClass();
        lz5Var.getClass();
        if (((a8d) this.c) == a8d.e && (i & 1) == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int i2 = kpVar.b;
            if (((int[]) kpVar.d)[i2] == -2) {
                ((Object[]) kpVar.c)[i2] = cj7.c;
            }
        }
        Object l = l(lz5Var);
        if (z) {
            int[] iArr = (int[]) kpVar.d;
            int i3 = kpVar.b;
            if (iArr[i3] != -2) {
                int i4 = i3 + 1;
                kpVar.b = i4;
                Object[] objArr = (Object[]) kpVar.c;
                if (i4 == objArr.length) {
                    int i5 = i4 << 1;
                    kpVar.c = Arrays.copyOf(objArr, i5);
                    iArr = Arrays.copyOf((int[]) kpVar.d, i5);
                    kpVar.d = iArr;
                }
            }
            int i6 = kpVar.b;
            ((Object[]) kpVar.c)[i6] = l;
            iArr[i6] = -2;
        }
        return l;
    }

    public final Object l(lz5 lz5Var) {
        lz5Var.getClass();
        try {
            return lz5Var.c(this);
        } catch (ti7 e2) {
            String message = e2.getMessage();
            message.getClass();
            if (bhb.f(0, 2, message, "at path") >= 0) {
                throw e2;
            }
            String message2 = e2.getMessage();
            String m = ((kp) ((b6c) this.d).c).m();
            throw new ti7(e2.a, message2 + " at path: " + m, e2);
        }
    }

    public final String m() {
        return ((b6c) this.d).j();
    }

    public final String n(hca hcaVar, int i) {
        hcaVar.getClass();
        return m();
    }

    public final void o(hca hcaVar) {
        b6c b6cVar = (b6c) this.d;
        hcaVar.getClass();
        if (!b6cVar.u()) {
            b6cVar.h(((a8d) this.c).b);
            kp kpVar = (kp) b6cVar.c;
            int i = kpVar.b;
            int[] iArr = (int[]) kpVar.d;
            if (iArr[i] == -2) {
                iArr[i] = -1;
                i--;
                kpVar.b = i;
            }
            if (i != -1) {
                kpVar.b = i - 1;
                return;
            }
            return;
        }
        cve.a(b6cVar, "");
        throw null;
    }

    @Override
    public final void onSuccess(java.lang.Object r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.npf.onSuccess(java.lang.Object):void");
    }

    public final Looper p() {
        Looper looper;
        boolean z;
        synchronized (this.b) {
            looper = (Looper) this.c;
            if (looper == null) {
                if (this.a == 0 && ((HandlerThread) this.d) == null) {
                    z = true;
                } else {
                    z = false;
                }
                u0f.p(z);
                HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
                this.d = handlerThread;
                handlerThread.start();
                looper = ((HandlerThread) this.d).getLooper();
                this.c = looper;
            }
            this.a++;
        }
        return looper;
    }

    public final void q() {
        float[] fArr = (float[]) this.b;
        Arrays.fill(fArr, 0.0f);
        Iterator it = ((me9) this.d).iterator();
        while (it.hasNext()) {
            e96 e96Var = (e96) it.next();
            fArr[((Integer) e96Var.a).intValue()] = e96Var.c();
        }
        ((jm1) this.c).run();
    }

    public final void r() {
        boolean z;
        HandlerThread handlerThread;
        synchronized (this.b) {
            if (this.a > 0) {
                z = true;
            } else {
                z = false;
            }
            u0f.p(z);
            int i = this.a - 1;
            this.a = i;
            if (i == 0 && (handlerThread = (HandlerThread) this.d) != null) {
                handlerThread.quit();
                this.d = null;
                this.c = null;
            }
        }
    }

    public final void s(int i, boolean z, boolean z2) {
        int numberOfLeadingZeros = 31 - Integer.numberOfLeadingZeros(this.a);
        int b = uxd.b(this.a, 1 << i, z);
        this.a = b;
        int numberOfLeadingZeros2 = 31 - Integer.numberOfLeadingZeros(b);
        if (numberOfLeadingZeros != numberOfLeadingZeros2) {
            ((me9) this.d).h(Integer.valueOf(numberOfLeadingZeros2), z2);
        }
    }

    public final synchronized Task u(jkf jkfVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Queueing ".concat(jkfVar.toString()));
        }
        if (!((rgf) this.d).a(jkfVar)) {
            rgf rgfVar = new rgf(this);
            this.d = rgfVar;
            rgfVar.a(jkfVar);
        }
        return jkfVar.b.getTask();
    }

    public npf(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.d = new rgf(this);
        this.a = 1;
        this.c = scheduledExecutorService;
        this.b = context.getApplicationContext();
    }

    public npf(jm1 jm1Var) {
        this.b = new float[32];
        this.a = 1;
        this.d = new me9(this, un.a, 240L);
        this.c = jm1Var;
    }

    public npf(uy5 uy5Var, a8d a8dVar, b6c b6cVar, hca hcaVar) {
        hcaVar.getClass();
        this.b = uy5Var;
        this.c = a8dVar;
        this.d = b6cVar;
        this.a = -1;
    }

    public npf(mfe mfeVar, String str, int i, SharedPreferences sharedPreferences) {
        this.b = mfeVar;
        this.c = str;
        this.a = i;
        this.d = sharedPreferences;
    }
}
