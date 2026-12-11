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
public final class vtf implements qi9, OnSuccessListener {
    public static vtf e;
    public int a;
    public final Object b;
    public Object c;
    public Object d;

    public vtf(byte b) {
        switch (b) {
            case 3:
                ho hoVar = new ho(true, true, true);
                this.d = hoVar;
                Paint paint = new Paint(1);
                hoVar.w(am.M(13.0f));
                hoVar.u(-1);
                hoVar.x(am.o());
                paint.setColor(vo2.o(-16777216, 58));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                this.b = spannableStringBuilder;
                spannableStringBuilder.append((CharSequence) " ").setSpan(new vh3(am.M(1.0f)), 0, 1, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                this.c = spannableStringBuilder2;
                spannableStringBuilder2.append((CharSequence) " ").setSpan(new vh3(am.M(1.0f)), 0, 1, 0);
                return;
            default:
                this.b = new Object();
                this.c = null;
                this.d = null;
                this.a = 0;
                return;
        }
    }

    public static synchronized vtf t(Context context) {
        vtf vtfVar;
        synchronized (vtf.class) {
            vtfVar = e;
            if (vtfVar == null) {
                vtfVar = new vtf(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new rx7("MessengerIpcClient"))));
                e = vtfVar;
            }
        }
        return vtfVar;
    }

    @Override
    public final void a() {
        q();
    }

    public final vtf b(gga ggaVar) {
        byte b;
        ggaVar.getClass();
        e26 e26Var = (e26) this.b;
        icd b2 = mcf.b(e26Var, ggaVar);
        jac jacVar = (jac) this.d;
        jq jqVar = (jq) jacVar.c;
        int i = jqVar.b + 1;
        jqVar.b = i;
        Object[] objArr = (Object[]) jqVar.c;
        if (i == objArr.length) {
            int i2 = i << 1;
            jqVar.c = Arrays.copyOf(objArr, i2);
            jqVar.d = Arrays.copyOf((int[]) jqVar.d, i2);
        }
        ((Object[]) jqVar.c)[i] = ggaVar;
        jacVar.h(b2.a);
        String str = (String) jacVar.f;
        int i3 = jacVar.b;
        while (true) {
            int r = jacVar.r(i3);
            b = 10;
            if (r != -1) {
                char charAt = str.charAt(r);
                if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                    jacVar.b = r;
                    b = vyd.a(charAt);
                    break;
                }
                i3 = r + 1;
            } else {
                jacVar.b = r;
                break;
            }
        }
        if (b != 4) {
            int ordinal = b2.ordinal();
            if (ordinal != 1 && ordinal != 2 && ordinal != 3) {
                if (((icd) this.c) == b2) {
                    return this;
                }
                return new vtf(e26Var, b2, jacVar, ggaVar);
            }
            return new vtf(e26Var, b2, jacVar, ggaVar);
        }
        jac.m(jacVar, "Unexpected leading comma", 0, 6);
        throw null;
    }

    public final int c(gga ggaVar) {
        Object obj;
        boolean z;
        e26 e26Var = (e26) this.b;
        jac jacVar = (jac) this.d;
        ggaVar.getClass();
        icd icdVar = (icd) this.c;
        int ordinal = icdVar.ordinal();
        boolean z2 = false;
        int i = -1;
        if (ordinal != 0) {
            if (ordinal != 2) {
                boolean u = jacVar.u();
                if (jacVar.e()) {
                    int i2 = this.a;
                    if (i2 != -1 && !u) {
                        jac.m(jacVar, "Expected end of the array or comma", 0, 6);
                        throw null;
                    }
                    i = i2 + 1;
                    this.a = i;
                } else if (u) {
                    pze.a(jacVar, "array");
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
                        z2 = jacVar.u();
                    }
                } else {
                    jacVar.h(':');
                }
                if (jacVar.e()) {
                    if (z) {
                        int i4 = this.a;
                        int i5 = jacVar.b;
                        if (i4 == -1) {
                            if (z2) {
                                jac.m(jacVar, "Unexpected leading comma", i5, 4);
                                throw null;
                            }
                        } else if (!z2) {
                            jac.m(jacVar, "Expected comma after the key-value pair", i5, 4);
                            throw null;
                        }
                    }
                    i = this.a + 1;
                    this.a = i;
                } else if (z2) {
                    pze.a(jacVar, "object");
                    throw null;
                }
            }
        } else {
            boolean u2 = jacVar.u();
            if (jacVar.e()) {
                String g = jacVar.g();
                jacVar.h(':');
                ggaVar.getClass();
                g.getClass();
                dod.a(e26Var, ggaVar);
                int d = ggaVar.d(g);
                if (d != -3) {
                    i = d;
                } else {
                    no6 no6Var = e26Var.c;
                    v43 v43Var = new v43(ggaVar, e26Var, (byte) 2);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) no6Var.a;
                    Map map = (Map) concurrentHashMap.get(ggaVar);
                    cl5 cl5Var = dod.a;
                    if (map != null) {
                        obj = map.get(cl5Var);
                    } else {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = v43Var.invoke();
                        Object obj2 = concurrentHashMap.get(ggaVar);
                        if (obj2 == null) {
                            obj2 = new ConcurrentHashMap(2);
                            concurrentHashMap.put(ggaVar, obj2);
                        }
                        ((Map) obj2).put(cl5Var, obj);
                    }
                    Integer num = (Integer) ((Map) obj).get(g);
                    if (num != null) {
                        i = num.intValue();
                    } else {
                        i = -3;
                    }
                }
                if (i == -3) {
                    String obj3 = ((String) jacVar.f).subSequence(0, jacVar.b).toString();
                    obj3.getClass();
                    jacVar.l(obj3.lastIndexOf(g, obj3.length() - 1), "Encountered an unknown key '" + g + '\'', "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                    throw null;
                }
            } else if (u2) {
                pze.a(jacVar, "object");
                throw null;
            }
        }
        if (icdVar != icd.e) {
            jq jqVar = (jq) jacVar.c;
            ((int[]) jqVar.d)[jqVar.b] = i;
        }
        return i;
    }

    public final int d() {
        jac jacVar = (jac) this.d;
        long i = jacVar.i();
        int i2 = (int) i;
        if (i == i2) {
            return i2;
        }
        jac.m(jacVar, "Failed to parse int for input '" + i + '\'', 0, 6);
        throw null;
    }

    public final int e(gga ggaVar, int i) {
        ggaVar.getClass();
        return d();
    }

    public final long f() {
        return ((jac) this.d).i();
    }

    public final long g(gga ggaVar, int i) {
        ggaVar.getClass();
        return f();
    }

    @Override
    public final void h(ri9 ri9Var) {
        q();
    }

    public final boolean i() {
        boolean z;
        jac jacVar = (jac) this.d;
        int r = jacVar.r(jacVar.t());
        String str = (String) jacVar.f;
        int length = str.length() - r;
        if (length >= 4 && r != -1) {
            int i = 0;
            while (true) {
                if (i < 4) {
                    if ("null".charAt(i) != str.charAt(r + i)) {
                        break;
                    }
                    i++;
                } else if (length <= 4 || vyd.a(str.charAt(r + 4)) != 0) {
                    jacVar.b = r + 4;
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

    public final Object j(gga ggaVar, int i, v26 v26Var, Object obj) {
        ggaVar.getClass();
        v26Var.getClass();
        if (!v26Var.d().c() && !i()) {
            return null;
        }
        return l(v26Var);
    }

    public final Object k(gga ggaVar, int i, v26 v26Var, Object obj) {
        boolean z;
        jq jqVar = (jq) ((jac) this.d).c;
        ggaVar.getClass();
        v26Var.getClass();
        if (((icd) this.c) == icd.e && (i & 1) == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int i2 = jqVar.b;
            if (((int[]) jqVar.d)[i2] == -2) {
                ((Object[]) jqVar.c)[i2] = hm7.c;
            }
        }
        Object l = l(v26Var);
        if (z) {
            int[] iArr = (int[]) jqVar.d;
            int i3 = jqVar.b;
            if (iArr[i3] != -2) {
                int i4 = i3 + 1;
                jqVar.b = i4;
                Object[] objArr = (Object[]) jqVar.c;
                if (i4 == objArr.length) {
                    int i5 = i4 << 1;
                    jqVar.c = Arrays.copyOf(objArr, i5);
                    iArr = Arrays.copyOf((int[]) jqVar.d, i5);
                    jqVar.d = iArr;
                }
            }
            int i6 = jqVar.b;
            ((Object[]) jqVar.c)[i6] = l;
            iArr[i6] = -2;
        }
        return l;
    }

    public final Object l(v26 v26Var) {
        v26Var.getClass();
        try {
            return v26Var.c(this);
        } catch (yl7 e2) {
            String message = e2.getMessage();
            message.getClass();
            if (mlb.f(0, 2, message, "at path") >= 0) {
                throw e2;
            }
            String message2 = e2.getMessage();
            String m = ((jq) ((jac) this.d).c).m();
            throw new yl7(e2.a, message2 + " at path: " + m, e2);
        }
    }

    public final String m() {
        return ((jac) this.d).j();
    }

    public final String n(gga ggaVar, int i) {
        ggaVar.getClass();
        return m();
    }

    public final void o(gga ggaVar) {
        jac jacVar = (jac) this.d;
        ggaVar.getClass();
        if (!jacVar.u()) {
            jacVar.h(((icd) this.c).b);
            jq jqVar = (jq) jacVar.c;
            int i = jqVar.b;
            int[] iArr = (int[]) jqVar.d;
            if (iArr[i] == -2) {
                iArr[i] = -1;
                i--;
                jqVar.b = i;
            }
            if (i != -1) {
                jqVar.b = i - 1;
                return;
            }
            return;
        }
        pze.a(jacVar, "");
        throw null;
    }

    @Override
    public final void onSuccess(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vtf.onSuccess(java.lang.Object):void");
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
                g5f.p(z);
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
        Iterator it = ((ri9) this.d).iterator();
        while (it.hasNext()) {
            qc6 qc6Var = (qc6) it.next();
            fArr[((Integer) qc6Var.a).intValue()] = qc6Var.c();
        }
        ((pn1) this.c).run();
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
            g5f.p(z);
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
        int b = h2e.b(this.a, 1 << i, z);
        this.a = b;
        int numberOfLeadingZeros2 = 31 - Integer.numberOfLeadingZeros(b);
        if (numberOfLeadingZeros != numberOfLeadingZeros2) {
            ((ri9) this.d).h(Integer.valueOf(numberOfLeadingZeros2), z2);
        }
    }

    public final synchronized Task u(rof rofVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Queueing ".concat(rofVar.toString()));
        }
        if (!((zkf) this.d).a(rofVar)) {
            zkf zkfVar = new zkf(this);
            this.d = zkfVar;
            zkfVar.a(rofVar);
        }
        return rofVar.b.getTask();
    }

    public vtf(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.d = new zkf(this);
        this.a = 1;
        this.c = scheduledExecutorService;
        this.b = context.getApplicationContext();
    }

    public vtf(pn1 pn1Var) {
        this.b = new float[32];
        this.a = 1;
        this.d = new ri9(this, uo.a, 240L);
        this.c = pn1Var;
    }

    public vtf(e26 e26Var, icd icdVar, jac jacVar, gga ggaVar) {
        ggaVar.getClass();
        this.b = e26Var;
        this.c = icdVar;
        this.d = jacVar;
        this.a = -1;
    }

    public vtf(uje ujeVar, String str, int i, SharedPreferences sharedPreferences) {
        this.b = ujeVar;
        this.c = str;
        this.a = i;
        this.d = sharedPreferences;
    }
}
