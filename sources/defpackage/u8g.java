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
public final class u8g implements ns9, OnSuccessListener {
    public static u8g e;
    public int a;
    public Object b;
    public Object c;
    public Object d;

    public u8g(byte b) {
        switch (b) {
            case 5:
                jp jpVar = new jp(true, true, true);
                this.d = jpVar;
                Paint paint = new Paint(1);
                jpVar.w(cn.M(13.0f));
                jpVar.u(-1);
                jpVar.x(cn.o());
                paint.setColor(or2.p(-16777216, 58));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                this.b = spannableStringBuilder;
                spannableStringBuilder.append((CharSequence) " ").setSpan(new am3(cn.M(1.0f)), 0, 1, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                this.c = spannableStringBuilder2;
                spannableStringBuilder2.append((CharSequence) " ").setSpan(new am3(cn.M(1.0f)), 0, 1, 0);
                return;
            default:
                this.b = new Object();
                this.c = null;
                this.d = null;
                this.a = 0;
                return;
        }
    }

    public static synchronized u8g t(Context context) {
        u8g u8gVar;
        synchronized (u8g.class) {
            u8g u8gVar2 = e;
            u8gVar = u8gVar2;
            if (u8gVar2 == null) {
                ScheduledExecutorService unconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new k68("MessengerIpcClient")));
                ?? obj = new Object();
                obj.d = new yzf(obj);
                obj.a = 1;
                obj.c = unconfigurableScheduledExecutorService;
                obj.b = context.getApplicationContext();
                e = obj;
                u8gVar = obj;
            }
        }
        return u8gVar;
    }

    public final u8g a(fra fraVar) {
        byte b;
        fraVar.getClass();
        r96 r96Var = (r96) this.b;
        ord b2 = csf.b(r96Var, fraVar);
        dy6 dy6Var = (dy6) this.d;
        lr lrVar = (lr) dy6Var.c;
        int i = lrVar.b + 1;
        lrVar.b = i;
        Object[] objArr = (Object[]) lrVar.c;
        if (i == objArr.length) {
            int i2 = i << 1;
            lrVar.c = Arrays.copyOf(objArr, i2);
            lrVar.d = Arrays.copyOf((int[]) lrVar.d, i2);
        }
        ((Object[]) lrVar.c)[i] = fraVar;
        dy6Var.h(b2.a);
        String str = (String) dy6Var.f;
        int i3 = dy6Var.b;
        while (true) {
            int u = dy6Var.u(i3);
            b = 10;
            if (u != -1) {
                char charAt = str.charAt(u);
                if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                    dy6Var.b = u;
                    b = aee.a(charAt);
                    break;
                }
                i3 = u + 1;
            } else {
                dy6Var.b = u;
                break;
            }
        }
        if (b != 4) {
            int ordinal = b2.ordinal();
            if (ordinal != 1 && ordinal != 2 && ordinal != 3) {
                if (((ord) this.c) == b2) {
                    return this;
                }
                return new u8g(r96Var, b2, dy6Var, fraVar);
            }
            return new u8g(r96Var, b2, dy6Var, fraVar);
        }
        dy6.m(dy6Var, "Unexpected leading comma", 0, 6);
        throw null;
    }

    public final int b(fra fraVar) {
        Object obj;
        boolean z;
        r96 r96Var = (r96) this.b;
        dy6 dy6Var = (dy6) this.d;
        fraVar.getClass();
        ord ordVar = (ord) this.c;
        int ordinal = ordVar.ordinal();
        boolean z2 = false;
        int i = -1;
        if (ordinal != 0) {
            if (ordinal != 2) {
                boolean z3 = dy6Var.z();
                if (dy6Var.e()) {
                    int i2 = this.a;
                    if (i2 != -1 && !z3) {
                        dy6.m(dy6Var, "Expected end of the array or comma", 0, 6);
                        throw null;
                    }
                    i = i2 + 1;
                    this.a = i;
                } else if (z3) {
                    rff.a(dy6Var, "array");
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
                        z2 = dy6Var.z();
                    }
                } else {
                    dy6Var.h(':');
                }
                if (dy6Var.e()) {
                    if (z) {
                        int i4 = this.a;
                        int i5 = dy6Var.b;
                        if (i4 == -1) {
                            if (z2) {
                                dy6.m(dy6Var, "Unexpected leading comma", i5, 4);
                                throw null;
                            }
                        } else if (!z2) {
                            dy6.m(dy6Var, "Expected comma after the key-value pair", i5, 4);
                            throw null;
                        }
                    }
                    i = this.a + 1;
                    this.a = i;
                } else if (z2) {
                    rff.a(dy6Var, "object");
                    throw null;
                }
            }
        } else {
            boolean z4 = dy6Var.z();
            if (dy6Var.e()) {
                String g = dy6Var.g();
                dy6Var.h(':');
                fraVar.getClass();
                g.getClass();
                f3e.a(r96Var, fraVar);
                int d = fraVar.d(g);
                if (d != -3) {
                    i = d;
                } else {
                    fxd fxdVar = r96Var.c;
                    r73 r73Var = new r73(fraVar, r96Var, (byte) 2);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) fxdVar.b;
                    Map map = (Map) concurrentHashMap.get(fraVar);
                    o7g o7gVar = f3e.a;
                    if (map != null) {
                        obj = map.get(o7gVar);
                    } else {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = r73Var.invoke();
                        Object obj2 = concurrentHashMap.get(fraVar);
                        if (obj2 == null) {
                            obj2 = new ConcurrentHashMap(2);
                            concurrentHashMap.put(fraVar, obj2);
                        }
                        ((Map) obj2).put(o7gVar, obj);
                    }
                    Integer num = (Integer) ((Map) obj).get(g);
                    if (num != null) {
                        i = num.intValue();
                    } else {
                        i = -3;
                    }
                }
                if (i == -3) {
                    String obj3 = ((String) dy6Var.f).subSequence(0, dy6Var.b).toString();
                    obj3.getClass();
                    dy6Var.l(obj3.lastIndexOf(g, obj3.length() - 1), "Encountered an unknown key '" + g + '\'', "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                    throw null;
                }
            } else if (z4) {
                rff.a(dy6Var, "object");
                throw null;
            }
        }
        if (ordVar != ord.e) {
            lr lrVar = (lr) dy6Var.c;
            ((int[]) lrVar.d)[lrVar.b] = i;
        }
        return i;
    }

    @Override
    public final void c() {
        q();
    }

    public final int d() {
        dy6 dy6Var = (dy6) this.d;
        long i = dy6Var.i();
        int i2 = (int) i;
        if (i == i2) {
            return i2;
        }
        dy6.m(dy6Var, "Failed to parse int for input '" + i + '\'', 0, 6);
        throw null;
    }

    @Override
    public final void e(os9 os9Var) {
        q();
    }

    public final int f(fra fraVar, int i) {
        fraVar.getClass();
        return d();
    }

    public final long g() {
        return ((dy6) this.d).i();
    }

    public final long h(fra fraVar, int i) {
        fraVar.getClass();
        return g();
    }

    public final boolean i() {
        boolean z;
        dy6 dy6Var = (dy6) this.d;
        int u = dy6Var.u(dy6Var.y());
        String str = (String) dy6Var.f;
        int length = str.length() - u;
        if (length >= 4 && u != -1) {
            int i = 0;
            while (true) {
                if (i < 4) {
                    if ("null".charAt(i) != str.charAt(u + i)) {
                        break;
                    }
                    i++;
                } else if (length <= 4 || aee.a(str.charAt(u + 4)) != 0) {
                    dy6Var.b = u + 4;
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

    public final Object j(fra fraVar, int i, ia6 ia6Var, Object obj) {
        fraVar.getClass();
        ia6Var.getClass();
        if (!ia6Var.d().c() && !i()) {
            return null;
        }
        return l(ia6Var);
    }

    public final Object k(fra fraVar, int i, ia6 ia6Var, Object obj) {
        boolean z;
        lr lrVar = (lr) ((dy6) this.d).c;
        fraVar.getClass();
        ia6Var.getClass();
        if (((ord) this.c) == ord.e && (i & 1) == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int i2 = lrVar.b;
            if (((int[]) lrVar.d)[i2] == -2) {
                ((Object[]) lrVar.c)[i2] = sye.b;
            }
        }
        Object l = l(ia6Var);
        if (z) {
            int[] iArr = (int[]) lrVar.d;
            int i3 = lrVar.b;
            if (iArr[i3] != -2) {
                int i4 = i3 + 1;
                lrVar.b = i4;
                Object[] objArr = (Object[]) lrVar.c;
                if (i4 == objArr.length) {
                    int i5 = i4 << 1;
                    lrVar.c = Arrays.copyOf(objArr, i5);
                    iArr = Arrays.copyOf((int[]) lrVar.d, i5);
                    lrVar.d = iArr;
                }
            }
            int i6 = lrVar.b;
            ((Object[]) lrVar.c)[i6] = l;
            iArr[i6] = -2;
        }
        return l;
    }

    public final Object l(ia6 ia6Var) {
        ia6Var.getClass();
        try {
            return ia6Var.c(this);
        } catch (eu7 e2) {
            String message = e2.getMessage();
            message.getClass();
            if (dxb.f(0, 2, message, "at path") >= 0) {
                throw e2;
            }
            String message2 = e2.getMessage();
            String n = ((lr) ((dy6) this.d).c).n();
            throw new eu7(e2.a, message2 + " at path: " + n, e2);
        }
    }

    public final String m() {
        return ((dy6) this.d).j();
    }

    public final String n(fra fraVar, int i) {
        fraVar.getClass();
        return m();
    }

    public final void o(fra fraVar) {
        dy6 dy6Var = (dy6) this.d;
        fraVar.getClass();
        if (!dy6Var.z()) {
            dy6Var.h(((ord) this.c).b);
            lr lrVar = (lr) dy6Var.c;
            int i = lrVar.b;
            int[] iArr = (int[]) lrVar.d;
            if (iArr[i] == -2) {
                iArr[i] = -1;
                i--;
                lrVar.b = i;
            }
            if (i != -1) {
                lrVar.b = i - 1;
                return;
            }
            return;
        }
        rff.a(dy6Var, "");
        throw null;
    }

    @Override
    public final void onSuccess(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u8g.onSuccess(java.lang.Object):void");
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
                alf.q(z);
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
        Iterator it = ((os9) this.d).iterator();
        while (it.hasNext()) {
            ek6 ek6Var = (ek6) it.next();
            fArr[((Integer) ek6Var.a).intValue()] = ek6Var.c();
        }
        ((xo1) this.c).run();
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
            alf.q(z);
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
        int b = the.b(this.a, 1 << i, z);
        this.a = b;
        int numberOfLeadingZeros2 = 31 - Integer.numberOfLeadingZeros(b);
        if (numberOfLeadingZeros != numberOfLeadingZeros2) {
            ((os9) this.d).c(Integer.valueOf(numberOfLeadingZeros2), z2);
        }
    }

    public final synchronized Task u(q3g q3gVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Queueing ".concat(q3gVar.toString()));
        }
        if (!((yzf) this.d).a(q3gVar)) {
            yzf yzfVar = new yzf(this);
            this.d = yzfVar;
            yzfVar.a(q3gVar);
        }
        return q3gVar.b.getTask();
    }

    public u8g(r96 r96Var, ord ordVar, dy6 dy6Var, fra fraVar) {
        fraVar.getClass();
        this.b = r96Var;
        this.c = ordVar;
        this.d = dy6Var;
        this.a = -1;
    }

    public u8g(Context context) {
        this.b = context;
        this.a = -1;
    }
}
