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
public final class etf implements lh9, OnSuccessListener {
    public static etf e;
    public int a;
    public final Object b;
    public Object c;
    public Object d;

    public etf(byte b) {
        switch (b) {
            case 3:
                un unVar = new un(true, true, true);
                this.d = unVar;
                Paint paint = new Paint(1);
                unVar.w(pl.M(13.0f));
                unVar.u(-1);
                unVar.x(pl.o());
                paint.setColor(mo2.o(-16777216, 58));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                this.b = spannableStringBuilder;
                spannableStringBuilder.append((CharSequence) " ").setSpan(new kh3(pl.M(1.0f)), 0, 1, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                this.c = spannableStringBuilder2;
                spannableStringBuilder2.append((CharSequence) " ").setSpan(new kh3(pl.M(1.0f)), 0, 1, 0);
                return;
            default:
                this.b = new Object();
                this.c = null;
                this.d = null;
                this.a = 0;
                return;
        }
    }

    public static synchronized etf t(Context context) {
        etf etfVar;
        synchronized (etf.class) {
            etfVar = e;
            if (etfVar == null) {
                etfVar = new etf(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new sw7("MessengerIpcClient"))));
                e = etfVar;
            }
        }
        return etfVar;
    }

    public final etf a(ifa ifaVar) {
        byte b;
        ifaVar.getClass();
        w06 w06Var = (w06) this.b;
        rbd b2 = tbf.b(w06Var, ifaVar);
        p9c p9cVar = (p9c) this.d;
        xp xpVar = (xp) p9cVar.c;
        int i = xpVar.b + 1;
        xpVar.b = i;
        Object[] objArr = (Object[]) xpVar.c;
        if (i == objArr.length) {
            int i2 = i << 1;
            xpVar.c = Arrays.copyOf(objArr, i2);
            xpVar.d = Arrays.copyOf((int[]) xpVar.d, i2);
        }
        ((Object[]) xpVar.c)[i] = ifaVar;
        p9cVar.h(b2.a);
        String str = (String) p9cVar.f;
        int i3 = p9cVar.b;
        while (true) {
            int r = p9cVar.r(i3);
            b = 10;
            if (r != -1) {
                char charAt = str.charAt(r);
                if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                    p9cVar.b = r;
                    b = eyd.a(charAt);
                    break;
                }
                i3 = r + 1;
            } else {
                p9cVar.b = r;
                break;
            }
        }
        if (b != 4) {
            int ordinal = b2.ordinal();
            if (ordinal != 1 && ordinal != 2 && ordinal != 3) {
                if (((rbd) this.c) == b2) {
                    return this;
                }
                return new etf(w06Var, b2, p9cVar, ifaVar);
            }
            return new etf(w06Var, b2, p9cVar, ifaVar);
        }
        p9c.m(p9cVar, "Unexpected leading comma", 0, 6);
        throw null;
    }

    public final int b(ifa ifaVar) {
        Object obj;
        boolean z;
        w06 w06Var = (w06) this.b;
        p9c p9cVar = (p9c) this.d;
        ifaVar.getClass();
        rbd rbdVar = (rbd) this.c;
        int ordinal = rbdVar.ordinal();
        boolean z2 = false;
        int i = -1;
        if (ordinal != 0) {
            if (ordinal != 2) {
                boolean u = p9cVar.u();
                if (p9cVar.e()) {
                    int i2 = this.a;
                    if (i2 != -1 && !u) {
                        p9c.m(p9cVar, "Expected end of the array or comma", 0, 6);
                        throw null;
                    }
                    i = i2 + 1;
                    this.a = i;
                } else if (u) {
                    yye.a(p9cVar, "array");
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
                        z2 = p9cVar.u();
                    }
                } else {
                    p9cVar.h(':');
                }
                if (p9cVar.e()) {
                    if (z) {
                        int i4 = this.a;
                        int i5 = p9cVar.b;
                        if (i4 == -1) {
                            if (z2) {
                                p9c.m(p9cVar, "Unexpected leading comma", i5, 4);
                                throw null;
                            }
                        } else if (!z2) {
                            p9c.m(p9cVar, "Expected comma after the key-value pair", i5, 4);
                            throw null;
                        }
                    }
                    i = this.a + 1;
                    this.a = i;
                } else if (z2) {
                    yye.a(p9cVar, "object");
                    throw null;
                }
            }
        } else {
            boolean u2 = p9cVar.u();
            if (p9cVar.e()) {
                String g = p9cVar.g();
                p9cVar.h(':');
                ifaVar.getClass();
                g.getClass();
                mnd.a(w06Var, ifaVar);
                int d = ifaVar.d(g);
                if (d != -3) {
                    i = d;
                } else {
                    ng9 ng9Var = w06Var.c;
                    o43 o43Var = new o43(ifaVar, w06Var, (byte) 2);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ng9Var.b;
                    Map map = (Map) concurrentHashMap.get(ifaVar);
                    tj5 tj5Var = mnd.a;
                    if (map != null) {
                        obj = map.get(tj5Var);
                    } else {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = o43Var.invoke();
                        Object obj2 = concurrentHashMap.get(ifaVar);
                        if (obj2 == null) {
                            obj2 = new ConcurrentHashMap(2);
                            concurrentHashMap.put(ifaVar, obj2);
                        }
                        ((Map) obj2).put(tj5Var, obj);
                    }
                    Integer num = (Integer) ((Map) obj).get(g);
                    if (num != null) {
                        i = num.intValue();
                    } else {
                        i = -3;
                    }
                }
                if (i == -3) {
                    String obj3 = ((String) p9cVar.f).subSequence(0, p9cVar.b).toString();
                    obj3.getClass();
                    p9cVar.l(obj3.lastIndexOf(g, obj3.length() - 1), "Encountered an unknown key '" + g + '\'', "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                    throw null;
                }
            } else if (u2) {
                yye.a(p9cVar, "object");
                throw null;
            }
        }
        if (rbdVar != rbd.e) {
            xp xpVar = (xp) p9cVar.c;
            ((int[]) xpVar.d)[xpVar.b] = i;
        }
        return i;
    }

    public final int c() {
        p9c p9cVar = (p9c) this.d;
        long i = p9cVar.i();
        int i2 = (int) i;
        if (i == i2) {
            return i2;
        }
        p9c.m(p9cVar, "Failed to parse int for input '" + i + '\'', 0, 6);
        throw null;
    }

    @Override
    public final void d() {
        q();
    }

    @Override
    public final void e(mh9 mh9Var) {
        q();
    }

    public final int f(ifa ifaVar, int i) {
        ifaVar.getClass();
        return c();
    }

    public final long g() {
        return ((p9c) this.d).i();
    }

    public final long h(ifa ifaVar, int i) {
        ifaVar.getClass();
        return g();
    }

    public final boolean i() {
        boolean z;
        p9c p9cVar = (p9c) this.d;
        int r = p9cVar.r(p9cVar.t());
        String str = (String) p9cVar.f;
        int length = str.length() - r;
        if (length >= 4 && r != -1) {
            int i = 0;
            while (true) {
                if (i < 4) {
                    if ("null".charAt(i) != str.charAt(r + i)) {
                        break;
                    }
                    i++;
                } else if (length <= 4 || eyd.a(str.charAt(r + 4)) != 0) {
                    p9cVar.b = r + 4;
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

    public final Object j(ifa ifaVar, int i, n16 n16Var, Object obj) {
        ifaVar.getClass();
        n16Var.getClass();
        if (!n16Var.d().c() && !i()) {
            return null;
        }
        return l(n16Var);
    }

    public final Object k(ifa ifaVar, int i, n16 n16Var, Object obj) {
        boolean z;
        xp xpVar = (xp) ((p9c) this.d).c;
        ifaVar.getClass();
        n16Var.getClass();
        if (((rbd) this.c) == rbd.e && (i & 1) == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int i2 = xpVar.b;
            if (((int[]) xpVar.d)[i2] == -2) {
                ((Object[]) xpVar.c)[i2] = il7.c;
            }
        }
        Object l = l(n16Var);
        if (z) {
            int[] iArr = (int[]) xpVar.d;
            int i3 = xpVar.b;
            if (iArr[i3] != -2) {
                int i4 = i3 + 1;
                xpVar.b = i4;
                Object[] objArr = (Object[]) xpVar.c;
                if (i4 == objArr.length) {
                    int i5 = i4 << 1;
                    xpVar.c = Arrays.copyOf(objArr, i5);
                    iArr = Arrays.copyOf((int[]) xpVar.d, i5);
                    xpVar.d = iArr;
                }
            }
            int i6 = xpVar.b;
            ((Object[]) xpVar.c)[i6] = l;
            iArr[i6] = -2;
        }
        return l;
    }

    public final Object l(n16 n16Var) {
        n16Var.getClass();
        try {
            return n16Var.c(this);
        } catch (zk7 e2) {
            String message = e2.getMessage();
            message.getClass();
            if (nkb.f(0, 2, message, "at path") >= 0) {
                throw e2;
            }
            String message2 = e2.getMessage();
            String m = ((xp) ((p9c) this.d).c).m();
            throw new zk7(e2.a, message2 + " at path: " + m, e2);
        }
    }

    public final String m() {
        return ((p9c) this.d).j();
    }

    public final String n(ifa ifaVar, int i) {
        ifaVar.getClass();
        return m();
    }

    public final void o(ifa ifaVar) {
        p9c p9cVar = (p9c) this.d;
        ifaVar.getClass();
        if (!p9cVar.u()) {
            p9cVar.h(((rbd) this.c).b);
            xp xpVar = (xp) p9cVar.c;
            int i = xpVar.b;
            int[] iArr = (int[]) xpVar.d;
            if (iArr[i] == -2) {
                iArr[i] = -1;
                i--;
                xpVar.b = i;
            }
            if (i != -1) {
                xpVar.b = i - 1;
                return;
            }
            return;
        }
        yye.a(p9cVar, "");
        throw null;
    }

    @Override
    public final void onSuccess(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.etf.onSuccess(java.lang.Object):void");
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
                q4f.p(z);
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
        Iterator it = ((mh9) this.d).iterator();
        while (it.hasNext()) {
            hb6 hb6Var = (hb6) it.next();
            fArr[((Integer) hb6Var.a).intValue()] = hb6Var.c();
        }
        ((hn1) this.c).run();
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
            q4f.p(z);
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
        int b = q1e.b(this.a, 1 << i, z);
        this.a = b;
        int numberOfLeadingZeros2 = 31 - Integer.numberOfLeadingZeros(b);
        if (numberOfLeadingZeros != numberOfLeadingZeros2) {
            ((mh9) this.d).h(Integer.valueOf(numberOfLeadingZeros2), z2);
        }
    }

    public final synchronized Task u(aof aofVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Queueing ".concat(aofVar.toString()));
        }
        if (!((ikf) this.d).a(aofVar)) {
            ikf ikfVar = new ikf(this);
            this.d = ikfVar;
            ikfVar.a(aofVar);
        }
        return aofVar.b.getTask();
    }

    public etf(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.d = new ikf(this);
        this.a = 1;
        this.c = scheduledExecutorService;
        this.b = context.getApplicationContext();
    }

    public etf(hn1 hn1Var) {
        this.b = new float[32];
        this.a = 1;
        this.d = new mh9(this, io.a, 240L);
        this.c = hn1Var;
    }

    public etf(w06 w06Var, rbd rbdVar, p9c p9cVar, ifa ifaVar) {
        ifaVar.getClass();
        this.b = w06Var;
        this.c = rbdVar;
        this.d = p9cVar;
        this.a = -1;
    }

    public etf(dje djeVar, String str, int i, SharedPreferences sharedPreferences) {
        this.b = djeVar;
        this.c = str;
        this.a = i;
        this.d = sharedPreferences;
    }
}
