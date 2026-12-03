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
public final class prf implements fg9, OnSuccessListener {
    public static prf e;
    public int a;
    public final Object b;
    public Object c;
    public Object d;

    public prf(byte b) {
        switch (b) {
            case 3:
                tn tnVar = new tn(true, true, true);
                this.d = tnVar;
                Paint paint = new Paint(1);
                tnVar.w(ol.M(13.0f));
                tnVar.u(-1);
                tnVar.x(ol.o());
                paint.setColor(lo2.o(-16777216, 58));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                this.b = spannableStringBuilder;
                spannableStringBuilder.append((CharSequence) " ").setSpan(new kh3(ol.M(1.0f)), 0, 1, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                this.c = spannableStringBuilder2;
                spannableStringBuilder2.append((CharSequence) " ").setSpan(new kh3(ol.M(1.0f)), 0, 1, 0);
                return;
            default:
                this.b = new Object();
                this.c = null;
                this.d = null;
                this.a = 0;
                return;
        }
    }

    public static synchronized prf t(Context context) {
        prf prfVar;
        synchronized (prf.class) {
            prfVar = e;
            if (prfVar == null) {
                prfVar = new prf(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new hv7("MessengerIpcClient"))));
                e = prfVar;
            }
        }
        return prfVar;
    }

    public final prf a(aea aeaVar) {
        byte b;
        aeaVar.getClass();
        l06 l06Var = (l06) this.b;
        cad b2 = z9f.b(l06Var, aeaVar);
        a8c a8cVar = (a8c) this.d;
        wp wpVar = (wp) a8cVar.c;
        int i = wpVar.b + 1;
        wpVar.b = i;
        Object[] objArr = (Object[]) wpVar.c;
        if (i == objArr.length) {
            int i2 = i << 1;
            wpVar.c = Arrays.copyOf(objArr, i2);
            wpVar.d = Arrays.copyOf((int[]) wpVar.d, i2);
        }
        ((Object[]) wpVar.c)[i] = aeaVar;
        a8cVar.h(b2.a);
        String str = (String) a8cVar.f;
        int i3 = a8cVar.b;
        while (true) {
            int r = a8cVar.r(i3);
            b = 10;
            if (r != -1) {
                char charAt = str.charAt(r);
                if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                    a8cVar.b = r;
                    b = owd.a(charAt);
                    break;
                }
                i3 = r + 1;
            } else {
                a8cVar.b = r;
                break;
            }
        }
        if (b != 4) {
            int ordinal = b2.ordinal();
            if (ordinal != 1 && ordinal != 2 && ordinal != 3) {
                if (((cad) this.c) == b2) {
                    return this;
                }
                return new prf(l06Var, b2, a8cVar, aeaVar);
            }
            return new prf(l06Var, b2, a8cVar, aeaVar);
        }
        a8c.m(a8cVar, "Unexpected leading comma", 0, 6);
        throw null;
    }

    public final int b(aea aeaVar) {
        Object obj;
        boolean z;
        l06 l06Var = (l06) this.b;
        a8c a8cVar = (a8c) this.d;
        aeaVar.getClass();
        cad cadVar = (cad) this.c;
        int ordinal = cadVar.ordinal();
        boolean z2 = false;
        int i = -1;
        if (ordinal != 0) {
            if (ordinal != 2) {
                boolean u = a8cVar.u();
                if (a8cVar.e()) {
                    int i2 = this.a;
                    if (i2 != -1 && !u) {
                        a8c.m(a8cVar, "Expected end of the array or comma", 0, 6);
                        throw null;
                    }
                    i = i2 + 1;
                    this.a = i;
                } else if (u) {
                    hxe.a(a8cVar, "array");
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
                        z2 = a8cVar.u();
                    }
                } else {
                    a8cVar.h(':');
                }
                if (a8cVar.e()) {
                    if (z) {
                        int i4 = this.a;
                        int i5 = a8cVar.b;
                        if (i4 == -1) {
                            if (z2) {
                                a8c.m(a8cVar, "Unexpected leading comma", i5, 4);
                                throw null;
                            }
                        } else if (!z2) {
                            a8c.m(a8cVar, "Expected comma after the key-value pair", i5, 4);
                            throw null;
                        }
                    }
                    i = this.a + 1;
                    this.a = i;
                } else if (z2) {
                    hxe.a(a8cVar, "object");
                    throw null;
                }
            }
        } else {
            boolean u2 = a8cVar.u();
            if (a8cVar.e()) {
                String g = a8cVar.g();
                a8cVar.h(':');
                aeaVar.getClass();
                g.getClass();
                wld.a(l06Var, aeaVar);
                int d = aeaVar.d(g);
                if (d != -3) {
                    i = d;
                } else {
                    hf9 hf9Var = l06Var.c;
                    n43 n43Var = new n43(aeaVar, l06Var, (byte) 2);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) hf9Var.b;
                    Map map = (Map) concurrentHashMap.get(aeaVar);
                    jj5 jj5Var = wld.a;
                    if (map != null) {
                        obj = map.get(jj5Var);
                    } else {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = n43Var.invoke();
                        Object obj2 = concurrentHashMap.get(aeaVar);
                        if (obj2 == null) {
                            obj2 = new ConcurrentHashMap(2);
                            concurrentHashMap.put(aeaVar, obj2);
                        }
                        ((Map) obj2).put(jj5Var, obj);
                    }
                    Integer num = (Integer) ((Map) obj).get(g);
                    if (num != null) {
                        i = num.intValue();
                    } else {
                        i = -3;
                    }
                }
                if (i == -3) {
                    String obj3 = ((String) a8cVar.f).subSequence(0, a8cVar.b).toString();
                    obj3.getClass();
                    a8cVar.l(obj3.lastIndexOf(g, obj3.length() - 1), "Encountered an unknown key '" + g + '\'', "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                    throw null;
                }
            } else if (u2) {
                hxe.a(a8cVar, "object");
                throw null;
            }
        }
        if (cadVar != cad.e) {
            wp wpVar = (wp) a8cVar.c;
            ((int[]) wpVar.d)[wpVar.b] = i;
        }
        return i;
    }

    public final int c() {
        a8c a8cVar = (a8c) this.d;
        long i = a8cVar.i();
        int i2 = (int) i;
        if (i == i2) {
            return i2;
        }
        a8c.m(a8cVar, "Failed to parse int for input '" + i + '\'', 0, 6);
        throw null;
    }

    @Override
    public final void d() {
        q();
    }

    @Override
    public final void e(gg9 gg9Var) {
        q();
    }

    public final int f(aea aeaVar, int i) {
        aeaVar.getClass();
        return c();
    }

    public final long g() {
        return ((a8c) this.d).i();
    }

    public final long h(aea aeaVar, int i) {
        aeaVar.getClass();
        return g();
    }

    public final boolean i() {
        boolean z;
        a8c a8cVar = (a8c) this.d;
        int r = a8cVar.r(a8cVar.t());
        String str = (String) a8cVar.f;
        int length = str.length() - r;
        if (length >= 4 && r != -1) {
            int i = 0;
            while (true) {
                if (i < 4) {
                    if ("null".charAt(i) != str.charAt(r + i)) {
                        break;
                    }
                    i++;
                } else if (length <= 4 || owd.a(str.charAt(r + 4)) != 0) {
                    a8cVar.b = r + 4;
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

    public final Object j(aea aeaVar, int i, c16 c16Var, Object obj) {
        aeaVar.getClass();
        c16Var.getClass();
        if (!c16Var.d().c() && !i()) {
            return null;
        }
        return l(c16Var);
    }

    public final Object k(aea aeaVar, int i, c16 c16Var, Object obj) {
        boolean z;
        wp wpVar = (wp) ((a8c) this.d).c;
        aeaVar.getClass();
        c16Var.getClass();
        if (((cad) this.c) == cad.e && (i & 1) == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int i2 = wpVar.b;
            if (((int[]) wpVar.d)[i2] == -2) {
                ((Object[]) wpVar.c)[i2] = wk7.c;
            }
        }
        Object l = l(c16Var);
        if (z) {
            int[] iArr = (int[]) wpVar.d;
            int i3 = wpVar.b;
            if (iArr[i3] != -2) {
                int i4 = i3 + 1;
                wpVar.b = i4;
                Object[] objArr = (Object[]) wpVar.c;
                if (i4 == objArr.length) {
                    int i5 = i4 << 1;
                    wpVar.c = Arrays.copyOf(objArr, i5);
                    iArr = Arrays.copyOf((int[]) wpVar.d, i5);
                    wpVar.d = iArr;
                }
            }
            int i6 = wpVar.b;
            ((Object[]) wpVar.c)[i6] = l;
            iArr[i6] = -2;
        }
        return l;
    }

    public final Object l(c16 c16Var) {
        c16Var.getClass();
        try {
            return c16Var.c(this);
        } catch (nk7 e2) {
            String message = e2.getMessage();
            message.getClass();
            if (zib.f(0, 2, message, "at path") >= 0) {
                throw e2;
            }
            String message2 = e2.getMessage();
            String m = ((wp) ((a8c) this.d).c).m();
            throw new nk7(e2.a, message2 + " at path: " + m, e2);
        }
    }

    public final String m() {
        return ((a8c) this.d).j();
    }

    public final String n(aea aeaVar, int i) {
        aeaVar.getClass();
        return m();
    }

    public final void o(aea aeaVar) {
        a8c a8cVar = (a8c) this.d;
        aeaVar.getClass();
        if (!a8cVar.u()) {
            a8cVar.h(((cad) this.c).b);
            wp wpVar = (wp) a8cVar.c;
            int i = wpVar.b;
            int[] iArr = (int[]) wpVar.d;
            if (iArr[i] == -2) {
                iArr[i] = -1;
                i--;
                wpVar.b = i;
            }
            if (i != -1) {
                wpVar.b = i - 1;
                return;
            }
            return;
        }
        hxe.a(a8cVar, "");
        throw null;
    }

    @Override
    public final void onSuccess(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.prf.onSuccess(java.lang.Object):void");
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
                v2f.p(z);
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
        Iterator it = ((gg9) this.d).iterator();
        while (it.hasNext()) {
            va6 va6Var = (va6) it.next();
            fArr[((Integer) va6Var.a).intValue()] = va6Var.c();
        }
        ((in1) this.c).run();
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
            v2f.p(z);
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
        int b = a0e.b(this.a, 1 << i, z);
        this.a = b;
        int numberOfLeadingZeros2 = 31 - Integer.numberOfLeadingZeros(b);
        if (numberOfLeadingZeros != numberOfLeadingZeros2) {
            ((gg9) this.d).h(Integer.valueOf(numberOfLeadingZeros2), z2);
        }
    }

    public final synchronized Task u(lmf lmfVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Queueing ".concat(lmfVar.toString()));
        }
        if (!((tif) this.d).a(lmfVar)) {
            tif tifVar = new tif(this);
            this.d = tifVar;
            tifVar.a(lmfVar);
        }
        return lmfVar.b.getTask();
    }

    public prf(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.d = new tif(this);
        this.a = 1;
        this.c = scheduledExecutorService;
        this.b = context.getApplicationContext();
    }

    public prf(in1 in1Var) {
        this.b = new float[32];
        this.a = 1;
        this.d = new gg9(this, ho.a, 240L);
        this.c = in1Var;
    }

    public prf(l06 l06Var, cad cadVar, a8c a8cVar, aea aeaVar) {
        aeaVar.getClass();
        this.b = l06Var;
        this.c = cadVar;
        this.d = a8cVar;
        this.a = -1;
    }

    public prf(ohe oheVar, String str, int i, SharedPreferences sharedPreferences) {
        this.b = oheVar;
        this.c = str;
        this.a = i;
        this.d = sharedPreferences;
    }
}
