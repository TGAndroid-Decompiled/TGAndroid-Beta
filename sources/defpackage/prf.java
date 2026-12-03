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
public final class prf implements gg9, OnSuccessListener {
    public static prf e;
    public int a;
    public final Object b;
    public Object c;
    public Object d;

    public prf(byte b) {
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
                spannableStringBuilder.append((CharSequence) " ").setSpan(new lh3(pl.M(1.0f)), 0, 1, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                this.c = spannableStringBuilder2;
                spannableStringBuilder2.append((CharSequence) " ").setSpan(new lh3(pl.M(1.0f)), 0, 1, 0);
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
                prfVar = new prf(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new iv7("MessengerIpcClient"))));
                e = prfVar;
            }
        }
        return prfVar;
    }

    public final prf a(bea beaVar) {
        byte b;
        beaVar.getClass();
        n06 n06Var = (n06) this.b;
        cad b2 = z9f.b(n06Var, beaVar);
        b8c b8cVar = (b8c) this.d;
        xp xpVar = (xp) b8cVar.c;
        int i = xpVar.b + 1;
        xpVar.b = i;
        Object[] objArr = (Object[]) xpVar.c;
        if (i == objArr.length) {
            int i2 = i << 1;
            xpVar.c = Arrays.copyOf(objArr, i2);
            xpVar.d = Arrays.copyOf((int[]) xpVar.d, i2);
        }
        ((Object[]) xpVar.c)[i] = beaVar;
        b8cVar.h(b2.a);
        String str = (String) b8cVar.f;
        int i3 = b8cVar.b;
        while (true) {
            int r = b8cVar.r(i3);
            b = 10;
            if (r != -1) {
                char charAt = str.charAt(r);
                if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                    b8cVar.b = r;
                    b = owd.a(charAt);
                    break;
                }
                i3 = r + 1;
            } else {
                b8cVar.b = r;
                break;
            }
        }
        if (b != 4) {
            int ordinal = b2.ordinal();
            if (ordinal != 1 && ordinal != 2 && ordinal != 3) {
                if (((cad) this.c) == b2) {
                    return this;
                }
                return new prf(n06Var, b2, b8cVar, beaVar);
            }
            return new prf(n06Var, b2, b8cVar, beaVar);
        }
        b8c.m(b8cVar, "Unexpected leading comma", 0, 6);
        throw null;
    }

    public final int b(bea beaVar) {
        Object obj;
        boolean z;
        n06 n06Var = (n06) this.b;
        b8c b8cVar = (b8c) this.d;
        beaVar.getClass();
        cad cadVar = (cad) this.c;
        int ordinal = cadVar.ordinal();
        boolean z2 = false;
        int i = -1;
        if (ordinal != 0) {
            if (ordinal != 2) {
                boolean u = b8cVar.u();
                if (b8cVar.e()) {
                    int i2 = this.a;
                    if (i2 != -1 && !u) {
                        b8c.m(b8cVar, "Expected end of the array or comma", 0, 6);
                        throw null;
                    }
                    i = i2 + 1;
                    this.a = i;
                } else if (u) {
                    hxe.a(b8cVar, "array");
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
                        z2 = b8cVar.u();
                    }
                } else {
                    b8cVar.h(':');
                }
                if (b8cVar.e()) {
                    if (z) {
                        int i4 = this.a;
                        int i5 = b8cVar.b;
                        if (i4 == -1) {
                            if (z2) {
                                b8c.m(b8cVar, "Unexpected leading comma", i5, 4);
                                throw null;
                            }
                        } else if (!z2) {
                            b8c.m(b8cVar, "Expected comma after the key-value pair", i5, 4);
                            throw null;
                        }
                    }
                    i = this.a + 1;
                    this.a = i;
                } else if (z2) {
                    hxe.a(b8cVar, "object");
                    throw null;
                }
            }
        } else {
            boolean u2 = b8cVar.u();
            if (b8cVar.e()) {
                String g = b8cVar.g();
                b8cVar.h(':');
                beaVar.getClass();
                g.getClass();
                wld.a(n06Var, beaVar);
                int d = beaVar.d(g);
                if (d != -3) {
                    i = d;
                } else {
                    if9 if9Var = n06Var.c;
                    o43 o43Var = new o43(beaVar, n06Var, (byte) 2);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) if9Var.b;
                    Map map = (Map) concurrentHashMap.get(beaVar);
                    lj5 lj5Var = wld.a;
                    if (map != null) {
                        obj = map.get(lj5Var);
                    } else {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = o43Var.invoke();
                        Object obj2 = concurrentHashMap.get(beaVar);
                        if (obj2 == null) {
                            obj2 = new ConcurrentHashMap(2);
                            concurrentHashMap.put(beaVar, obj2);
                        }
                        ((Map) obj2).put(lj5Var, obj);
                    }
                    Integer num = (Integer) ((Map) obj).get(g);
                    if (num != null) {
                        i = num.intValue();
                    } else {
                        i = -3;
                    }
                }
                if (i == -3) {
                    String obj3 = ((String) b8cVar.f).subSequence(0, b8cVar.b).toString();
                    obj3.getClass();
                    b8cVar.l(obj3.lastIndexOf(g, obj3.length() - 1), "Encountered an unknown key '" + g + '\'', "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                    throw null;
                }
            } else if (u2) {
                hxe.a(b8cVar, "object");
                throw null;
            }
        }
        if (cadVar != cad.e) {
            xp xpVar = (xp) b8cVar.c;
            ((int[]) xpVar.d)[xpVar.b] = i;
        }
        return i;
    }

    public final int c() {
        b8c b8cVar = (b8c) this.d;
        long i = b8cVar.i();
        int i2 = (int) i;
        if (i == i2) {
            return i2;
        }
        b8c.m(b8cVar, "Failed to parse int for input '" + i + '\'', 0, 6);
        throw null;
    }

    @Override
    public final void d() {
        q();
    }

    @Override
    public final void e(hg9 hg9Var) {
        q();
    }

    public final int f(bea beaVar, int i) {
        beaVar.getClass();
        return c();
    }

    public final long g() {
        return ((b8c) this.d).i();
    }

    public final long h(bea beaVar, int i) {
        beaVar.getClass();
        return g();
    }

    public final boolean i() {
        boolean z;
        b8c b8cVar = (b8c) this.d;
        int r = b8cVar.r(b8cVar.t());
        String str = (String) b8cVar.f;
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
                    b8cVar.b = r + 4;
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

    public final Object j(bea beaVar, int i, e16 e16Var, Object obj) {
        beaVar.getClass();
        e16Var.getClass();
        if (!e16Var.d().c() && !i()) {
            return null;
        }
        return l(e16Var);
    }

    public final Object k(bea beaVar, int i, e16 e16Var, Object obj) {
        boolean z;
        xp xpVar = (xp) ((b8c) this.d).c;
        beaVar.getClass();
        e16Var.getClass();
        if (((cad) this.c) == cad.e && (i & 1) == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int i2 = xpVar.b;
            if (((int[]) xpVar.d)[i2] == -2) {
                ((Object[]) xpVar.c)[i2] = xk7.c;
            }
        }
        Object l = l(e16Var);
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

    public final Object l(e16 e16Var) {
        e16Var.getClass();
        try {
            return e16Var.c(this);
        } catch (ok7 e2) {
            String message = e2.getMessage();
            message.getClass();
            if (ajb.f(0, 2, message, "at path") >= 0) {
                throw e2;
            }
            String message2 = e2.getMessage();
            String m = ((xp) ((b8c) this.d).c).m();
            throw new ok7(e2.a, message2 + " at path: " + m, e2);
        }
    }

    public final String m() {
        return ((b8c) this.d).j();
    }

    public final String n(bea beaVar, int i) {
        beaVar.getClass();
        return m();
    }

    public final void o(bea beaVar) {
        b8c b8cVar = (b8c) this.d;
        beaVar.getClass();
        if (!b8cVar.u()) {
            b8cVar.h(((cad) this.c).b);
            xp xpVar = (xp) b8cVar.c;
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
        hxe.a(b8cVar, "");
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
        Iterator it = ((hg9) this.d).iterator();
        while (it.hasNext()) {
            xa6 xa6Var = (xa6) it.next();
            fArr[((Integer) xa6Var.a).intValue()] = xa6Var.c();
        }
        ((jn1) this.c).run();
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
            ((hg9) this.d).h(Integer.valueOf(numberOfLeadingZeros2), z2);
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

    public prf(jn1 jn1Var) {
        this.b = new float[32];
        this.a = 1;
        this.d = new hg9(this, io.a, 240L);
        this.c = jn1Var;
    }

    public prf(n06 n06Var, cad cadVar, b8c b8cVar, bea beaVar) {
        beaVar.getClass();
        this.b = n06Var;
        this.c = cadVar;
        this.d = b8cVar;
        this.a = -1;
    }

    public prf(ohe oheVar, String str, int i, SharedPreferences sharedPreferences) {
        this.b = oheVar;
        this.c = str;
        this.a = i;
        this.d = sharedPreferences;
    }
}
