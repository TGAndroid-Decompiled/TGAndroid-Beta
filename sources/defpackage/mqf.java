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
public final class mqf implements mf9, OnSuccessListener {
    public static mqf e;
    public int a;
    public final Object b;
    public Object c;
    public Object d;

    public mqf(byte b) {
        switch (b) {
            case 3:
                gn gnVar = new gn(true, true, true);
                this.d = gnVar;
                Paint paint = new Paint(1);
                gnVar.w(gl.M(13.0f));
                gnVar.u(-1);
                gnVar.x(gl.o());
                paint.setColor(yn2.o(-16777216, 58));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                this.b = spannableStringBuilder;
                spannableStringBuilder.append((CharSequence) " ").setSpan(new rg3(gl.M(1.0f)), 0, 1, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                this.c = spannableStringBuilder2;
                spannableStringBuilder2.append((CharSequence) " ").setSpan(new rg3(gl.M(1.0f)), 0, 1, 0);
                return;
            default:
                this.b = new Object();
                this.c = null;
                this.d = null;
                this.a = 0;
                return;
        }
    }

    public static synchronized mqf t(Context context) {
        mqf mqfVar;
        synchronized (mqf.class) {
            mqfVar = e;
            if (mqfVar == null) {
                mqfVar = new mqf(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new ou7("MessengerIpcClient"))));
                e = mqfVar;
            }
        }
        return mqfVar;
    }

    public final mqf a(ida idaVar) {
        byte b;
        idaVar.getClass();
        rz5 rz5Var = (rz5) this.b;
        a9d b2 = w8f.b(rz5Var, idaVar);
        d7c d7cVar = (d7c) this.d;
        jp jpVar = (jp) d7cVar.c;
        int i = jpVar.b + 1;
        jpVar.b = i;
        Object[] objArr = (Object[]) jpVar.c;
        if (i == objArr.length) {
            int i2 = i << 1;
            jpVar.c = Arrays.copyOf(objArr, i2);
            jpVar.d = Arrays.copyOf((int[]) jpVar.d, i2);
        }
        ((Object[]) jpVar.c)[i] = idaVar;
        d7cVar.h(b2.a);
        String str = (String) d7cVar.f;
        int i3 = d7cVar.b;
        while (true) {
            int r = d7cVar.r(i3);
            b = 10;
            if (r != -1) {
                char charAt = str.charAt(r);
                if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                    d7cVar.b = r;
                    b = mvd.a(charAt);
                    break;
                }
                i3 = r + 1;
            } else {
                d7cVar.b = r;
                break;
            }
        }
        if (b != 4) {
            int ordinal = b2.ordinal();
            if (ordinal != 1 && ordinal != 2 && ordinal != 3) {
                if (((a9d) this.c) == b2) {
                    return this;
                }
                return new mqf(rz5Var, b2, d7cVar, idaVar);
            }
            return new mqf(rz5Var, b2, d7cVar, idaVar);
        }
        d7c.m(d7cVar, "Unexpected leading comma", 0, 6);
        throw null;
    }

    public final int b(ida idaVar) {
        Object obj;
        boolean z;
        rz5 rz5Var = (rz5) this.b;
        d7c d7cVar = (d7c) this.d;
        idaVar.getClass();
        a9d a9dVar = (a9d) this.c;
        int ordinal = a9dVar.ordinal();
        boolean z2 = false;
        int i = -1;
        if (ordinal != 0) {
            if (ordinal != 2) {
                boolean u = d7cVar.u();
                if (d7cVar.e()) {
                    int i2 = this.a;
                    if (i2 != -1 && !u) {
                        d7c.m(d7cVar, "Expected end of the array or comma", 0, 6);
                        throw null;
                    }
                    i = i2 + 1;
                    this.a = i;
                } else if (u) {
                    gwe.a(d7cVar, "array");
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
                        z2 = d7cVar.u();
                    }
                } else {
                    d7cVar.h(':');
                }
                if (d7cVar.e()) {
                    if (z) {
                        int i4 = this.a;
                        int i5 = d7cVar.b;
                        if (i4 == -1) {
                            if (z2) {
                                d7c.m(d7cVar, "Unexpected leading comma", i5, 4);
                                throw null;
                            }
                        } else if (!z2) {
                            d7c.m(d7cVar, "Expected comma after the key-value pair", i5, 4);
                            throw null;
                        }
                    }
                    i = this.a + 1;
                    this.a = i;
                } else if (z2) {
                    gwe.a(d7cVar, "object");
                    throw null;
                }
            }
        } else {
            boolean u2 = d7cVar.u();
            if (d7cVar.e()) {
                String g = d7cVar.g();
                d7cVar.h(':');
                idaVar.getClass();
                g.getClass();
                tkd.a(rz5Var, idaVar);
                int d = idaVar.d(g);
                if (d != -3) {
                    i = d;
                } else {
                    xl6 xl6Var = rz5Var.c;
                    u33 u33Var = new u33(idaVar, rz5Var, (byte) 2);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) xl6Var.b;
                    Map map = (Map) concurrentHashMap.get(idaVar);
                    pi5 pi5Var = tkd.a;
                    if (map != null) {
                        obj = map.get(pi5Var);
                    } else {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = u33Var.invoke();
                        Object obj2 = concurrentHashMap.get(idaVar);
                        if (obj2 == null) {
                            obj2 = new ConcurrentHashMap(2);
                            concurrentHashMap.put(idaVar, obj2);
                        }
                        ((Map) obj2).put(pi5Var, obj);
                    }
                    Integer num = (Integer) ((Map) obj).get(g);
                    if (num != null) {
                        i = num.intValue();
                    } else {
                        i = -3;
                    }
                }
                if (i == -3) {
                    String obj3 = ((String) d7cVar.f).subSequence(0, d7cVar.b).toString();
                    obj3.getClass();
                    d7cVar.l(obj3.lastIndexOf(g, obj3.length() - 1), "Encountered an unknown key '" + g + '\'', "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                    throw null;
                }
            } else if (u2) {
                gwe.a(d7cVar, "object");
                throw null;
            }
        }
        if (a9dVar != a9d.e) {
            jp jpVar = (jp) d7cVar.c;
            ((int[]) jpVar.d)[jpVar.b] = i;
        }
        return i;
    }

    public final int c() {
        d7c d7cVar = (d7c) this.d;
        long i = d7cVar.i();
        int i2 = (int) i;
        if (i == i2) {
            return i2;
        }
        d7c.m(d7cVar, "Failed to parse int for input '" + i + '\'', 0, 6);
        throw null;
    }

    @Override
    public final void d() {
        q();
    }

    @Override
    public final void e(nf9 nf9Var) {
        q();
    }

    public final int f(ida idaVar, int i) {
        idaVar.getClass();
        return c();
    }

    public final long g() {
        return ((d7c) this.d).i();
    }

    public final long h(ida idaVar, int i) {
        idaVar.getClass();
        return g();
    }

    public final boolean i() {
        boolean z;
        d7c d7cVar = (d7c) this.d;
        int r = d7cVar.r(d7cVar.t());
        String str = (String) d7cVar.f;
        int length = str.length() - r;
        if (length >= 4 && r != -1) {
            int i = 0;
            while (true) {
                if (i < 4) {
                    if ("null".charAt(i) != str.charAt(r + i)) {
                        break;
                    }
                    i++;
                } else if (length <= 4 || mvd.a(str.charAt(r + 4)) != 0) {
                    d7cVar.b = r + 4;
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

    public final Object j(ida idaVar, int i, i06 i06Var, Object obj) {
        idaVar.getClass();
        i06Var.getClass();
        if (!i06Var.d().c() && !i()) {
            return null;
        }
        return l(i06Var);
    }

    public final Object k(ida idaVar, int i, i06 i06Var, Object obj) {
        boolean z;
        jp jpVar = (jp) ((d7c) this.d).c;
        idaVar.getClass();
        i06Var.getClass();
        if (((a9d) this.c) == a9d.e && (i & 1) == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int i2 = jpVar.b;
            if (((int[]) jpVar.d)[i2] == -2) {
                ((Object[]) jpVar.c)[i2] = ck7.c;
            }
        }
        Object l = l(i06Var);
        if (z) {
            int[] iArr = (int[]) jpVar.d;
            int i3 = jpVar.b;
            if (iArr[i3] != -2) {
                int i4 = i3 + 1;
                jpVar.b = i4;
                Object[] objArr = (Object[]) jpVar.c;
                if (i4 == objArr.length) {
                    int i5 = i4 << 1;
                    jpVar.c = Arrays.copyOf(objArr, i5);
                    iArr = Arrays.copyOf((int[]) jpVar.d, i5);
                    jpVar.d = iArr;
                }
            }
            int i6 = jpVar.b;
            ((Object[]) jpVar.c)[i6] = l;
            iArr[i6] = -2;
        }
        return l;
    }

    public final Object l(i06 i06Var) {
        i06Var.getClass();
        try {
            return i06Var.c(this);
        } catch (tj7 e2) {
            String message = e2.getMessage();
            message.getClass();
            if (dib.f(0, 2, message, "at path") >= 0) {
                throw e2;
            }
            String message2 = e2.getMessage();
            String m = ((jp) ((d7c) this.d).c).m();
            throw new tj7(e2.a, message2 + " at path: " + m, e2);
        }
    }

    public final String m() {
        return ((d7c) this.d).j();
    }

    public final String n(ida idaVar, int i) {
        idaVar.getClass();
        return m();
    }

    public final void o(ida idaVar) {
        d7c d7cVar = (d7c) this.d;
        idaVar.getClass();
        if (!d7cVar.u()) {
            d7cVar.h(((a9d) this.c).b);
            jp jpVar = (jp) d7cVar.c;
            int i = jpVar.b;
            int[] iArr = (int[]) jpVar.d;
            if (iArr[i] == -2) {
                iArr[i] = -1;
                i--;
                jpVar.b = i;
            }
            if (i != -1) {
                jpVar.b = i - 1;
                return;
            }
            return;
        }
        gwe.a(d7cVar, "");
        throw null;
    }

    @Override
    public final void onSuccess(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mqf.onSuccess(java.lang.Object):void");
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
                u1f.p(z);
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
        Iterator it = ((nf9) this.d).iterator();
        while (it.hasNext()) {
            ca6 ca6Var = (ca6) it.next();
            fArr[((Integer) ca6Var.a).intValue()] = ca6Var.c();
        }
        ((vm1) this.c).run();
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
            u1f.p(z);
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
        int b = xyd.b(this.a, 1 << i, z);
        this.a = b;
        int numberOfLeadingZeros2 = 31 - Integer.numberOfLeadingZeros(b);
        if (numberOfLeadingZeros != numberOfLeadingZeros2) {
            ((nf9) this.d).h(Integer.valueOf(numberOfLeadingZeros2), z2);
        }
    }

    public final synchronized Task u(ilf ilfVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Queueing ".concat(ilfVar.toString()));
        }
        if (!((qhf) this.d).a(ilfVar)) {
            qhf qhfVar = new qhf(this);
            this.d = qhfVar;
            qhfVar.a(ilfVar);
        }
        return ilfVar.b.getTask();
    }

    public mqf(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.d = new qhf(this);
        this.a = 1;
        this.c = scheduledExecutorService;
        this.b = context.getApplicationContext();
    }

    public mqf(vm1 vm1Var) {
        this.b = new float[32];
        this.a = 1;
        this.d = new nf9(this, tn.a, 240L);
        this.c = vm1Var;
    }

    public mqf(rz5 rz5Var, a9d a9dVar, d7c d7cVar, ida idaVar) {
        idaVar.getClass();
        this.b = rz5Var;
        this.c = a9dVar;
        this.d = d7cVar;
        this.a = -1;
    }

    public mqf(mge mgeVar, String str, int i, SharedPreferences sharedPreferences) {
        this.b = mgeVar;
        this.c = str;
        this.a = i;
        this.d = sharedPreferences;
    }
}
