package defpackage;

import android.content.Context;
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
public final class i6g implements vq9, OnSuccessListener {
    public static i6g e;
    public int a;
    public Object b;
    public Object c;
    public Object d;

    public i6g(byte b) {
        switch (b) {
            case 5:
                jo joVar = new jo(true, true, true);
                this.d = joVar;
                Paint paint = new Paint(1);
                joVar.w(cm.M(13.0f));
                joVar.u(-1);
                joVar.x(cm.o());
                paint.setColor(lq2.o(-16777216, 58));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                this.b = spannableStringBuilder;
                spannableStringBuilder.append((CharSequence) " ").setSpan(new wk3(cm.M(1.0f)), 0, 1, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                this.c = spannableStringBuilder2;
                spannableStringBuilder2.append((CharSequence) " ").setSpan(new wk3(cm.M(1.0f)), 0, 1, 0);
                return;
            default:
                this.b = new Object();
                this.c = null;
                this.d = null;
                this.a = 0;
                return;
        }
    }

    public static synchronized i6g t(Context context) {
        i6g i6gVar;
        synchronized (i6g.class) {
            i6g i6gVar2 = e;
            i6gVar = i6gVar2;
            if (i6gVar2 == null) {
                ScheduledExecutorService unconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new v48("MessengerIpcClient")));
                ?? obj = new Object();
                obj.d = new lxf(obj);
                obj.a = 1;
                obj.c = unconfigurableScheduledExecutorService;
                obj.b = context.getApplicationContext();
                e = obj;
                i6gVar = obj;
            }
        }
        return i6gVar;
    }

    public final i6g a(opa opaVar) {
        byte b;
        opaVar.getClass();
        j86 j86Var = (j86) this.b;
        zod b2 = ppf.b(j86Var, opaVar);
        sw6 sw6Var = (sw6) this.d;
        lq lqVar = (lq) sw6Var.c;
        int i = lqVar.b + 1;
        lqVar.b = i;
        Object[] objArr = (Object[]) lqVar.c;
        if (i == objArr.length) {
            int i2 = i << 1;
            lqVar.c = Arrays.copyOf(objArr, i2);
            lqVar.d = Arrays.copyOf((int[]) lqVar.d, i2);
        }
        ((Object[]) lqVar.c)[i] = opaVar;
        sw6Var.h(b2.a);
        String str = (String) sw6Var.f;
        int i3 = sw6Var.b;
        while (true) {
            int u = sw6Var.u(i3);
            b = 10;
            if (u != -1) {
                char charAt = str.charAt(u);
                if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                    sw6Var.b = u;
                    b = kbe.a(charAt);
                    break;
                }
                i3 = u + 1;
            } else {
                sw6Var.b = u;
                break;
            }
        }
        if (b != 4) {
            int ordinal = b2.ordinal();
            if (ordinal != 1 && ordinal != 2 && ordinal != 3) {
                if (((zod) this.c) == b2) {
                    return this;
                }
                return new i6g(j86Var, b2, sw6Var, opaVar);
            }
            return new i6g(j86Var, b2, sw6Var, opaVar);
        }
        sw6.m(sw6Var, "Unexpected leading comma", 0, 6);
        throw null;
    }

    public final int b(opa opaVar) {
        Object obj;
        boolean z;
        j86 j86Var = (j86) this.b;
        sw6 sw6Var = (sw6) this.d;
        opaVar.getClass();
        zod zodVar = (zod) this.c;
        int ordinal = zodVar.ordinal();
        boolean z2 = false;
        int i = -1;
        if (ordinal != 0) {
            if (ordinal != 2) {
                boolean z3 = sw6Var.z();
                if (sw6Var.e()) {
                    int i2 = this.a;
                    if (i2 != -1 && !z3) {
                        sw6.m(sw6Var, "Expected end of the array or comma", 0, 6);
                        throw null;
                    }
                    i = i2 + 1;
                    this.a = i;
                } else if (z3) {
                    edf.a(sw6Var, "array");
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
                        z2 = sw6Var.z();
                    }
                } else {
                    sw6Var.h(':');
                }
                if (sw6Var.e()) {
                    if (z) {
                        int i4 = this.a;
                        int i5 = sw6Var.b;
                        if (i4 == -1) {
                            if (z2) {
                                sw6.m(sw6Var, "Unexpected leading comma", i5, 4);
                                throw null;
                            }
                        } else if (!z2) {
                            sw6.m(sw6Var, "Expected comma after the key-value pair", i5, 4);
                            throw null;
                        }
                    }
                    i = this.a + 1;
                    this.a = i;
                } else if (z2) {
                    edf.a(sw6Var, "object");
                    throw null;
                }
            }
        } else {
            boolean z4 = sw6Var.z();
            if (sw6Var.e()) {
                String g = sw6Var.g();
                sw6Var.h(':');
                opaVar.getClass();
                g.getClass();
                r0e.a(j86Var, opaVar);
                int d = opaVar.d(g);
                if (d != -3) {
                    i = d;
                } else {
                    sud sudVar = j86Var.c;
                    n63 n63Var = new n63(opaVar, j86Var, (byte) 2);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) sudVar.b;
                    Map map = (Map) concurrentHashMap.get(opaVar);
                    c5g c5gVar = r0e.a;
                    if (map != null) {
                        obj = map.get(c5gVar);
                    } else {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = n63Var.invoke();
                        Object obj2 = concurrentHashMap.get(opaVar);
                        if (obj2 == null) {
                            obj2 = new ConcurrentHashMap(2);
                            concurrentHashMap.put(opaVar, obj2);
                        }
                        ((Map) obj2).put(c5gVar, obj);
                    }
                    Integer num = (Integer) ((Map) obj).get(g);
                    if (num != null) {
                        i = num.intValue();
                    } else {
                        i = -3;
                    }
                }
                if (i == -3) {
                    String obj3 = ((String) sw6Var.f).subSequence(0, sw6Var.b).toString();
                    obj3.getClass();
                    sw6Var.l(obj3.lastIndexOf(g, obj3.length() - 1), "Encountered an unknown key '" + g + '\'', "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                    throw null;
                }
            } else if (z4) {
                edf.a(sw6Var, "object");
                throw null;
            }
        }
        if (zodVar != zod.e) {
            lq lqVar = (lq) sw6Var.c;
            ((int[]) lqVar.d)[lqVar.b] = i;
        }
        return i;
    }

    @Override
    public final void c() {
        q();
    }

    public final int d() {
        sw6 sw6Var = (sw6) this.d;
        long i = sw6Var.i();
        int i2 = (int) i;
        if (i == i2) {
            return i2;
        }
        sw6.m(sw6Var, "Failed to parse int for input '" + i + '\'', 0, 6);
        throw null;
    }

    @Override
    public final void e(wq9 wq9Var) {
        q();
    }

    public final int f(opa opaVar, int i) {
        opaVar.getClass();
        return d();
    }

    public final long g() {
        return ((sw6) this.d).i();
    }

    public final long h(opa opaVar, int i) {
        opaVar.getClass();
        return g();
    }

    public final boolean i() {
        boolean z;
        sw6 sw6Var = (sw6) this.d;
        int u = sw6Var.u(sw6Var.y());
        String str = (String) sw6Var.f;
        int length = str.length() - u;
        if (length >= 4 && u != -1) {
            int i = 0;
            while (true) {
                if (i < 4) {
                    if ("null".charAt(i) != str.charAt(u + i)) {
                        break;
                    }
                    i++;
                } else if (length <= 4 || kbe.a(str.charAt(u + 4)) != 0) {
                    sw6Var.b = u + 4;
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

    public final Object j(opa opaVar, int i, a96 a96Var, Object obj) {
        opaVar.getClass();
        a96Var.getClass();
        if (!a96Var.d().c() && !i()) {
            return null;
        }
        return l(a96Var);
    }

    public final Object k(opa opaVar, int i, a96 a96Var, Object obj) {
        boolean z;
        lq lqVar = (lq) ((sw6) this.d).c;
        opaVar.getClass();
        a96Var.getClass();
        if (((zod) this.c) == zod.e && (i & 1) == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int i2 = lqVar.b;
            if (((int[]) lqVar.d)[i2] == -2) {
                ((Object[]) lqVar.c)[i2] = ewe.b;
            }
        }
        Object l = l(a96Var);
        if (z) {
            int[] iArr = (int[]) lqVar.d;
            int i3 = lqVar.b;
            if (iArr[i3] != -2) {
                int i4 = i3 + 1;
                lqVar.b = i4;
                Object[] objArr = (Object[]) lqVar.c;
                if (i4 == objArr.length) {
                    int i5 = i4 << 1;
                    lqVar.c = Arrays.copyOf(objArr, i5);
                    iArr = Arrays.copyOf((int[]) lqVar.d, i5);
                    lqVar.d = iArr;
                }
            }
            int i6 = lqVar.b;
            ((Object[]) lqVar.c)[i6] = l;
            iArr[i6] = -2;
        }
        return l;
    }

    public final Object l(a96 a96Var) {
        a96Var.getClass();
        try {
            return a96Var.c(this);
        } catch (ss7 e2) {
            String message = e2.getMessage();
            message.getClass();
            if (cvb.f(0, 2, message, "at path") >= 0) {
                throw e2;
            }
            String message2 = e2.getMessage();
            String n = ((lq) ((sw6) this.d).c).n();
            throw new ss7(e2.a, message2 + " at path: " + n, e2);
        }
    }

    public final String m() {
        return ((sw6) this.d).j();
    }

    public final String n(opa opaVar, int i) {
        opaVar.getClass();
        return m();
    }

    public final void o(opa opaVar) {
        sw6 sw6Var = (sw6) this.d;
        opaVar.getClass();
        if (!sw6Var.z()) {
            sw6Var.h(((zod) this.c).b);
            lq lqVar = (lq) sw6Var.c;
            int i = lqVar.b;
            int[] iArr = (int[]) lqVar.d;
            if (iArr[i] == -2) {
                iArr[i] = -1;
                i--;
                lqVar.b = i;
            }
            if (i != -1) {
                lqVar.b = i - 1;
                return;
            }
            return;
        }
        edf.a(sw6Var, "");
        throw null;
    }

    @Override
    public final void onSuccess(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i6g.onSuccess(java.lang.Object):void");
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
                nif.q(z);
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
        Iterator it = ((wq9) this.d).iterator();
        while (it.hasNext()) {
            vi6 vi6Var = (vi6) it.next();
            fArr[((Integer) vi6Var.a).intValue()] = vi6Var.c();
        }
        ((ko1) this.c).run();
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
            nif.q(z);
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
        int b = dfe.b(this.a, 1 << i, z);
        this.a = b;
        int numberOfLeadingZeros2 = 31 - Integer.numberOfLeadingZeros(b);
        if (numberOfLeadingZeros != numberOfLeadingZeros2) {
            ((wq9) this.d).f(Integer.valueOf(numberOfLeadingZeros2), z2);
        }
    }

    public final synchronized Task u(e1g e1gVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Queueing ".concat(e1gVar.toString()));
        }
        if (!((lxf) this.d).a(e1gVar)) {
            lxf lxfVar = new lxf(this);
            this.d = lxfVar;
            lxfVar.a(e1gVar);
        }
        return e1gVar.b.getTask();
    }

    public i6g(j86 j86Var, zod zodVar, sw6 sw6Var, opa opaVar) {
        opaVar.getClass();
        this.b = j86Var;
        this.c = zodVar;
        this.d = sw6Var;
        this.a = -1;
    }

    public i6g(Context context) {
        this.b = context;
        this.a = -1;
    }
}
