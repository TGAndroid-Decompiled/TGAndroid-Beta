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
public final class awf implements wj9, OnSuccessListener {
    public static awf e;
    public int a;
    public final Object b;
    public Object c;
    public Object d;

    public awf(byte b) {
        switch (b) {
            case 3:
                io ioVar = new io(true, true, true);
                this.d = ioVar;
                Paint paint = new Paint(1);
                ioVar.w(bm.M(13.0f));
                ioVar.u(-1);
                ioVar.x(bm.o());
                paint.setColor(hp2.o(-16777216, 58));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                this.b = spannableStringBuilder;
                spannableStringBuilder.append((CharSequence) " ").setSpan(new ii3(bm.M(1.0f)), 0, 1, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                this.c = spannableStringBuilder2;
                spannableStringBuilder2.append((CharSequence) " ").setSpan(new ii3(bm.M(1.0f)), 0, 1, 0);
                return;
            default:
                this.b = new Object();
                this.c = null;
                this.d = null;
                this.a = 0;
                return;
        }
    }

    public static synchronized awf t(Context context) {
        awf awfVar;
        synchronized (awf.class) {
            awfVar = e;
            if (awfVar == null) {
                awfVar = new awf(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new sy7("MessengerIpcClient"))));
                e = awfVar;
            }
        }
        return awfVar;
    }

    public final awf a(pha phaVar) {
        byte b;
        phaVar.getClass();
        d36 d36Var = (d36) this.b;
        med b2 = ref.b(d36Var, phaVar);
        lcc lccVar = (lcc) this.d;
        kq kqVar = (kq) lccVar.c;
        int i = kqVar.b + 1;
        kqVar.b = i;
        Object[] objArr = (Object[]) kqVar.c;
        if (i == objArr.length) {
            int i2 = i << 1;
            kqVar.c = Arrays.copyOf(objArr, i2);
            kqVar.d = Arrays.copyOf((int[]) kqVar.d, i2);
        }
        ((Object[]) kqVar.c)[i] = phaVar;
        lccVar.h(b2.a);
        String str = (String) lccVar.f;
        int i3 = lccVar.b;
        while (true) {
            int r = lccVar.r(i3);
            b = 10;
            if (r != -1) {
                char charAt = str.charAt(r);
                if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                    lccVar.b = r;
                    b = z0e.a(charAt);
                    break;
                }
                i3 = r + 1;
            } else {
                lccVar.b = r;
                break;
            }
        }
        if (b != 4) {
            int ordinal = b2.ordinal();
            if (ordinal != 1 && ordinal != 2 && ordinal != 3) {
                if (((med) this.c) == b2) {
                    return this;
                }
                return new awf(d36Var, b2, lccVar, phaVar);
            }
            return new awf(d36Var, b2, lccVar, phaVar);
        }
        lcc.m(lccVar, "Unexpected leading comma", 0, 6);
        throw null;
    }

    public final int b(pha phaVar) {
        Object obj;
        boolean z;
        d36 d36Var = (d36) this.b;
        lcc lccVar = (lcc) this.d;
        phaVar.getClass();
        med medVar = (med) this.c;
        int ordinal = medVar.ordinal();
        boolean z2 = false;
        int i = -1;
        if (ordinal != 0) {
            if (ordinal != 2) {
                boolean u = lccVar.u();
                if (lccVar.e()) {
                    int i2 = this.a;
                    if (i2 != -1 && !u) {
                        lcc.m(lccVar, "Expected end of the array or comma", 0, 6);
                        throw null;
                    }
                    i = i2 + 1;
                    this.a = i;
                } else if (u) {
                    y1f.a(lccVar, "array");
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
                        z2 = lccVar.u();
                    }
                } else {
                    lccVar.h(':');
                }
                if (lccVar.e()) {
                    if (z) {
                        int i4 = this.a;
                        int i5 = lccVar.b;
                        if (i4 == -1) {
                            if (z2) {
                                lcc.m(lccVar, "Unexpected leading comma", i5, 4);
                                throw null;
                            }
                        } else if (!z2) {
                            lcc.m(lccVar, "Expected comma after the key-value pair", i5, 4);
                            throw null;
                        }
                    }
                    i = this.a + 1;
                    this.a = i;
                } else if (z2) {
                    y1f.a(lccVar, "object");
                    throw null;
                }
            }
        } else {
            boolean u2 = lccVar.u();
            if (lccVar.e()) {
                String g = lccVar.g();
                lccVar.h(':');
                phaVar.getClass();
                g.getClass();
                hqd.a(d36Var, phaVar);
                int d = phaVar.d(g);
                if (d != -3) {
                    i = d;
                } else {
                    ckd ckdVar = d36Var.c;
                    j53 j53Var = new j53(phaVar, d36Var, (byte) 2);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ckdVar.a;
                    Map map = (Map) concurrentHashMap.get(phaVar);
                    am5 am5Var = hqd.a;
                    if (map != null) {
                        obj = map.get(am5Var);
                    } else {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = j53Var.invoke();
                        Object obj2 = concurrentHashMap.get(phaVar);
                        if (obj2 == null) {
                            obj2 = new ConcurrentHashMap(2);
                            concurrentHashMap.put(phaVar, obj2);
                        }
                        ((Map) obj2).put(am5Var, obj);
                    }
                    Integer num = (Integer) ((Map) obj).get(g);
                    if (num != null) {
                        i = num.intValue();
                    } else {
                        i = -3;
                    }
                }
                if (i == -3) {
                    String obj3 = ((String) lccVar.f).subSequence(0, lccVar.b).toString();
                    obj3.getClass();
                    lccVar.l(obj3.lastIndexOf(g, obj3.length() - 1), "Encountered an unknown key '" + g + '\'', "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                    throw null;
                }
            } else if (u2) {
                y1f.a(lccVar, "object");
                throw null;
            }
        }
        if (medVar != med.e) {
            kq kqVar = (kq) lccVar.c;
            ((int[]) kqVar.d)[kqVar.b] = i;
        }
        return i;
    }

    public final int c() {
        lcc lccVar = (lcc) this.d;
        long i = lccVar.i();
        int i2 = (int) i;
        if (i == i2) {
            return i2;
        }
        lcc.m(lccVar, "Failed to parse int for input '" + i + '\'', 0, 6);
        throw null;
    }

    @Override
    public final void d(xj9 xj9Var) {
        q();
    }

    @Override
    public final void e() {
        q();
    }

    public final int f(pha phaVar, int i) {
        phaVar.getClass();
        return c();
    }

    public final long g() {
        return ((lcc) this.d).i();
    }

    public final long h(pha phaVar, int i) {
        phaVar.getClass();
        return g();
    }

    public final boolean i() {
        boolean z;
        lcc lccVar = (lcc) this.d;
        int r = lccVar.r(lccVar.t());
        String str = (String) lccVar.f;
        int length = str.length() - r;
        if (length >= 4 && r != -1) {
            int i = 0;
            while (true) {
                if (i < 4) {
                    if ("null".charAt(i) != str.charAt(r + i)) {
                        break;
                    }
                    i++;
                } else if (length <= 4 || z0e.a(str.charAt(r + 4)) != 0) {
                    lccVar.b = r + 4;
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

    public final Object j(pha phaVar, int i, u36 u36Var, Object obj) {
        phaVar.getClass();
        u36Var.getClass();
        if (!u36Var.d().c() && !i()) {
            return null;
        }
        return l(u36Var);
    }

    public final Object k(pha phaVar, int i, u36 u36Var, Object obj) {
        boolean z;
        kq kqVar = (kq) ((lcc) this.d).c;
        phaVar.getClass();
        u36Var.getClass();
        if (((med) this.c) == med.e && (i & 1) == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int i2 = kqVar.b;
            if (((int[]) kqVar.d)[i2] == -2) {
                ((Object[]) kqVar.c)[i2] = in7.c;
            }
        }
        Object l = l(u36Var);
        if (z) {
            int[] iArr = (int[]) kqVar.d;
            int i3 = kqVar.b;
            if (iArr[i3] != -2) {
                int i4 = i3 + 1;
                kqVar.b = i4;
                Object[] objArr = (Object[]) kqVar.c;
                if (i4 == objArr.length) {
                    int i5 = i4 << 1;
                    kqVar.c = Arrays.copyOf(objArr, i5);
                    iArr = Arrays.copyOf((int[]) kqVar.d, i5);
                    kqVar.d = iArr;
                }
            }
            int i6 = kqVar.b;
            ((Object[]) kqVar.c)[i6] = l;
            iArr[i6] = -2;
        }
        return l;
    }

    public final Object l(u36 u36Var) {
        u36Var.getClass();
        try {
            return u36Var.c(this);
        } catch (zm7 e2) {
            String message = e2.getMessage();
            message.getClass();
            if (inb.f(0, 2, message, "at path") >= 0) {
                throw e2;
            }
            String message2 = e2.getMessage();
            String m = ((kq) ((lcc) this.d).c).m();
            throw new zm7(e2.a, message2 + " at path: " + m, e2);
        }
    }

    public final String m() {
        return ((lcc) this.d).j();
    }

    public final String n(pha phaVar, int i) {
        phaVar.getClass();
        return m();
    }

    public final void o(pha phaVar) {
        lcc lccVar = (lcc) this.d;
        phaVar.getClass();
        if (!lccVar.u()) {
            lccVar.h(((med) this.c).b);
            kq kqVar = (kq) lccVar.c;
            int i = kqVar.b;
            int[] iArr = (int[]) kqVar.d;
            if (iArr[i] == -2) {
                iArr[i] = -1;
                i--;
                kqVar.b = i;
            }
            if (i != -1) {
                kqVar.b = i - 1;
                return;
            }
            return;
        }
        y1f.a(lccVar, "");
        throw null;
    }

    @Override
    public final void onSuccess(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.awf.onSuccess(java.lang.Object):void");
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
                m7f.p(z);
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
        Iterator it = ((xj9) this.d).iterator();
        while (it.hasNext()) {
            pd6 pd6Var = (pd6) it.next();
            fArr[((Integer) pd6Var.a).intValue()] = pd6Var.c();
        }
        ((on1) this.c).run();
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
            m7f.p(z);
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
        int b = l4e.b(this.a, 1 << i, z);
        this.a = b;
        int numberOfLeadingZeros2 = 31 - Integer.numberOfLeadingZeros(b);
        if (numberOfLeadingZeros != numberOfLeadingZeros2) {
            ((xj9) this.d).h(Integer.valueOf(numberOfLeadingZeros2), z2);
        }
    }

    public final synchronized Task u(wqf wqfVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Queueing ".concat(wqfVar.toString()));
        }
        if (!((dnf) this.d).a(wqfVar)) {
            dnf dnfVar = new dnf(this);
            this.d = dnfVar;
            dnfVar.a(wqfVar);
        }
        return wqfVar.b.getTask();
    }

    public awf(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.d = new dnf(this);
        this.a = 1;
        this.c = scheduledExecutorService;
        this.b = context.getApplicationContext();
    }

    public awf(on1 on1Var) {
        this.b = new float[32];
        this.a = 1;
        this.d = new xj9(this, vo.a, 240L);
        this.c = on1Var;
    }

    public awf(d36 d36Var, med medVar, lcc lccVar, pha phaVar) {
        phaVar.getClass();
        this.b = d36Var;
        this.c = medVar;
        this.d = lccVar;
        this.a = -1;
    }

    public awf(zle zleVar, String str, int i, SharedPreferences sharedPreferences) {
        this.b = zleVar;
        this.c = str;
        this.a = i;
        this.d = sharedPreferences;
    }
}
