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
public final class iii implements dj9, OnSuccessListener {
    public static iii e;
    public int a;
    public Object b;
    public Object c;
    public Object d;

    public iii(byte b) {
        switch (b) {
            case 5:
                uo uoVar = new uo(true, true, true);
                this.d = uoVar;
                Paint paint = new Paint(1);
                uoVar.w(nm.M(13.0f));
                uoVar.u(-1);
                uoVar.x(nm.o());
                paint.setColor(ro2.p(-16777216, 58));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                this.b = spannableStringBuilder;
                spannableStringBuilder.append((CharSequence) " ").setSpan(new vi3(nm.M(1.0f)), 0, 1, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                this.c = spannableStringBuilder2;
                spannableStringBuilder2.append((CharSequence) " ").setSpan(new vi3(nm.M(1.0f)), 0, 1, 0);
                return;
            default:
                this.b = new Object();
                this.c = null;
                this.d = null;
                this.a = 0;
                return;
        }
    }

    public static synchronized iii t(Context context) {
        iii iiiVar;
        synchronized (iii.class) {
            iii iiiVar2 = e;
            iiiVar = iiiVar2;
            if (iiiVar2 == null) {
                ScheduledExecutorService unconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new zy7("MessengerIpcClient")));
                ?? obj = new Object();
                obj.d = new m9i(obj);
                obj.a = 1;
                obj.c = unconfigurableScheduledExecutorService;
                obj.b = context.getApplicationContext();
                e = obj;
                iiiVar = obj;
            }
        }
        return iiiVar;
    }

    public final iii a(uga ugaVar) {
        byte b;
        ugaVar.getClass();
        m36 m36Var = (m36) this.b;
        d1g b2 = u2i.b(m36Var, ugaVar);
        gxe gxeVar = (gxe) this.d;
        wq wqVar = (wq) gxeVar.c;
        int i = wqVar.b + 1;
        wqVar.b = i;
        Object[] objArr = (Object[]) wqVar.c;
        if (i == objArr.length) {
            int i2 = i << 1;
            wqVar.c = Arrays.copyOf(objArr, i2);
            wqVar.d = Arrays.copyOf((int[]) wqVar.d, i2);
        }
        ((Object[]) wqVar.c)[i] = ugaVar;
        gxeVar.i(b2.a);
        String str = (String) gxeVar.f;
        int i3 = gxeVar.b;
        while (true) {
            int s = gxeVar.s(i3);
            b = 10;
            if (s != -1) {
                char charAt = str.charAt(s);
                if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                    gxeVar.b = s;
                    b = xng.a(charAt);
                    break;
                }
                i3 = s + 1;
            } else {
                gxeVar.b = s;
                break;
            }
        }
        if (b != 4) {
            int ordinal = b2.ordinal();
            if (ordinal != 1 && ordinal != 2 && ordinal != 3) {
                if (((d1g) this.c) == b2) {
                    return this;
                }
                return new iii(m36Var, b2, gxeVar, ugaVar);
            }
            return new iii(m36Var, b2, gxeVar, ugaVar);
        }
        gxe.n(gxeVar, "Unexpected leading comma", 0, 6);
        throw null;
    }

    @Override
    public final void b() {
        q();
    }

    public final int c(uga ugaVar) {
        Object obj;
        boolean z;
        m36 m36Var = (m36) this.b;
        gxe gxeVar = (gxe) this.d;
        ugaVar.getClass();
        d1g d1gVar = (d1g) this.c;
        int ordinal = d1gVar.ordinal();
        boolean z2 = false;
        int i = -1;
        if (ordinal != 0) {
            if (ordinal != 2) {
                boolean x = gxeVar.x();
                if (gxeVar.c()) {
                    int i2 = this.a;
                    if (i2 != -1 && !x) {
                        gxe.n(gxeVar, "Expected end of the array or comma", 0, 6);
                        throw null;
                    }
                    i = i2 + 1;
                    this.a = i;
                } else if (x) {
                    uph.a(gxeVar, "array");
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
                        z2 = gxeVar.x();
                    }
                } else {
                    gxeVar.i(':');
                }
                if (gxeVar.c()) {
                    if (z) {
                        int i4 = this.a;
                        int i5 = gxeVar.b;
                        if (i4 == -1) {
                            if (z2) {
                                gxe.n(gxeVar, "Unexpected leading comma", i5, 4);
                                throw null;
                            }
                        } else if (!z2) {
                            gxe.n(gxeVar, "Expected comma after the key-value pair", i5, 4);
                            throw null;
                        }
                    }
                    i = this.a + 1;
                    this.a = i;
                } else if (z2) {
                    uph.a(gxeVar, "object");
                    throw null;
                }
            }
        } else {
            boolean x2 = gxeVar.x();
            if (gxeVar.c()) {
                String h = gxeVar.h();
                gxeVar.i(':');
                ugaVar.getClass();
                h.getClass();
                zcg.a(m36Var, ugaVar);
                int d = ugaVar.d(h);
                if (d != -3) {
                    i = d;
                } else {
                    u6g u6gVar = m36Var.c;
                    l43 l43Var = new l43(ugaVar, m36Var, (byte) 2);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) u6gVar.a;
                    Map map = (Map) concurrentHashMap.get(ugaVar);
                    dm5 dm5Var = zcg.a;
                    if (map != null) {
                        obj = map.get(dm5Var);
                    } else {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = l43Var.invoke();
                        Object obj2 = concurrentHashMap.get(ugaVar);
                        if (obj2 == null) {
                            obj2 = new ConcurrentHashMap(2);
                            concurrentHashMap.put(ugaVar, obj2);
                        }
                        ((Map) obj2).put(dm5Var, obj);
                    }
                    Integer num = (Integer) ((Map) obj).get(h);
                    if (num != null) {
                        i = num.intValue();
                    } else {
                        i = -3;
                    }
                }
                if (i == -3) {
                    String obj3 = ((String) gxeVar.f).subSequence(0, gxeVar.b).toString();
                    obj3.getClass();
                    gxeVar.m(obj3.lastIndexOf(h, obj3.length() - 1), "Encountered an unknown key '" + h + '\'', "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                    throw null;
                }
            } else if (x2) {
                uph.a(gxeVar, "object");
                throw null;
            }
        }
        if (d1gVar != d1g.e) {
            wq wqVar = (wq) gxeVar.c;
            ((int[]) wqVar.d)[wqVar.b] = i;
        }
        return i;
    }

    public final int d() {
        gxe gxeVar = (gxe) this.d;
        long j = gxeVar.j();
        int i = (int) j;
        if (j == i) {
            return i;
        }
        gxe.n(gxeVar, "Failed to parse int for input '" + j + '\'', 0, 6);
        throw null;
    }

    public final int e(uga ugaVar, int i) {
        ugaVar.getClass();
        return d();
    }

    public final long f() {
        return ((gxe) this.d).j();
    }

    @Override
    public final void g(ej9 ej9Var) {
        q();
    }

    public final long h(uga ugaVar, int i) {
        ugaVar.getClass();
        return f();
    }

    public final boolean i() {
        boolean z;
        gxe gxeVar = (gxe) this.d;
        int s = gxeVar.s(gxeVar.w());
        String str = (String) gxeVar.f;
        int length = str.length() - s;
        if (length >= 4 && s != -1) {
            int i = 0;
            while (true) {
                if (i < 4) {
                    if ("null".charAt(i) != str.charAt(s + i)) {
                        break;
                    }
                    i++;
                } else if (length <= 4 || xng.a(str.charAt(s + 4)) != 0) {
                    gxeVar.b = s + 4;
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

    public final Object j(uga ugaVar, int i, d46 d46Var, Object obj) {
        ugaVar.getClass();
        d46Var.getClass();
        if (!d46Var.d().c() && !i()) {
            return null;
        }
        return l(d46Var);
    }

    public final Object k(uga ugaVar, int i, d46 d46Var, Object obj) {
        boolean z;
        wq wqVar = (wq) ((gxe) this.d).c;
        ugaVar.getClass();
        d46Var.getClass();
        if (((d1g) this.c) == d1g.e && (i & 1) == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int i2 = wqVar.b;
            if (((int[]) wqVar.d)[i2] == -2) {
                ((Object[]) wqVar.c)[i2] = g8h.b;
            }
        }
        Object l = l(d46Var);
        if (z) {
            int[] iArr = (int[]) wqVar.d;
            int i3 = wqVar.b;
            if (iArr[i3] != -2) {
                int i4 = i3 + 1;
                wqVar.b = i4;
                Object[] objArr = (Object[]) wqVar.c;
                if (i4 == objArr.length) {
                    int i5 = i4 << 1;
                    wqVar.c = Arrays.copyOf(objArr, i5);
                    iArr = Arrays.copyOf((int[]) wqVar.d, i5);
                    wqVar.d = iArr;
                }
            }
            int i6 = wqVar.b;
            ((Object[]) wqVar.c)[i6] = l;
            iArr[i6] = -2;
        }
        return l;
    }

    public final Object l(d46 d46Var) {
        d46Var.getClass();
        try {
            return d46Var.c(this);
        } catch (xm7 e2) {
            String message = e2.getMessage();
            message.getClass();
            if (ilb.f(0, 2, message, "at path") >= 0) {
                throw e2;
            }
            String message2 = e2.getMessage();
            String m = ((wq) ((gxe) this.d).c).m();
            throw new xm7(e2.a, message2 + " at path: " + m, e2);
        }
    }

    public final String m() {
        return ((gxe) this.d).k();
    }

    public final String n(uga ugaVar, int i) {
        ugaVar.getClass();
        return m();
    }

    public final void o(uga ugaVar) {
        gxe gxeVar = (gxe) this.d;
        ugaVar.getClass();
        if (!gxeVar.x()) {
            gxeVar.i(((d1g) this.c).b);
            wq wqVar = (wq) gxeVar.c;
            int i = wqVar.b;
            int[] iArr = (int[]) wqVar.d;
            if (iArr[i] == -2) {
                iArr[i] = -1;
                i--;
                wqVar.b = i;
            }
            if (i != -1) {
                wqVar.b = i - 1;
                return;
            }
            return;
        }
        uph.a(gxeVar, "");
        throw null;
    }

    @Override
    public final void onSuccess(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iii.onSuccess(java.lang.Object):void");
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
                evh.q(z);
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
        Iterator it = ((ej9) this.d).iterator();
        while (it.hasNext()) {
            td6 td6Var = (td6) it.next();
            fArr[((Integer) td6Var.a).intValue()] = td6Var.c();
        }
        ((gn1) this.c).run();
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
            evh.q(z);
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
        int b = esg.b(this.a, 1 << i, z);
        this.a = b;
        int numberOfLeadingZeros2 = 31 - Integer.numberOfLeadingZeros(b);
        if (numberOfLeadingZeros != numberOfLeadingZeros2) {
            ((ej9) this.d).c(Integer.valueOf(numberOfLeadingZeros2), z2);
        }
    }

    public final synchronized Task u(edi ediVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Queueing ".concat(ediVar.toString()));
        }
        if (!((m9i) this.d).a(ediVar)) {
            m9i m9iVar = new m9i(this);
            this.d = m9iVar;
            m9iVar.a(ediVar);
        }
        return ediVar.b.getTask();
    }

    public iii(m36 m36Var, d1g d1gVar, gxe gxeVar, uga ugaVar) {
        ugaVar.getClass();
        this.b = m36Var;
        this.c = d1gVar;
        this.d = gxeVar;
        this.a = -1;
    }

    public iii(Context context) {
        this.b = context;
        this.a = -1;
    }
}
