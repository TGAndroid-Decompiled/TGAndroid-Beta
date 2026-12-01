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
public final class pqf implements pf9, OnSuccessListener {
    public static pqf e;
    public int a;
    public final Object b;
    public Object c;
    public Object d;

    public pqf(byte b) {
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

    public static synchronized pqf t(Context context) {
        pqf pqfVar;
        synchronized (pqf.class) {
            pqfVar = e;
            if (pqfVar == null) {
                pqfVar = new pqf(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new ru7("MessengerIpcClient"))));
                e = pqfVar;
            }
        }
        return pqfVar;
    }

    public final pqf a(lda ldaVar) {
        byte b;
        ldaVar.getClass();
        sz5 sz5Var = (sz5) this.b;
        d9d b2 = z8f.b(sz5Var, ldaVar);
        g7c g7cVar = (g7c) this.d;
        jp jpVar = (jp) g7cVar.c;
        int i = jpVar.b + 1;
        jpVar.b = i;
        Object[] objArr = (Object[]) jpVar.c;
        if (i == objArr.length) {
            int i2 = i << 1;
            jpVar.c = Arrays.copyOf(objArr, i2);
            jpVar.d = Arrays.copyOf((int[]) jpVar.d, i2);
        }
        ((Object[]) jpVar.c)[i] = ldaVar;
        g7cVar.h(b2.a);
        String str = (String) g7cVar.f;
        int i3 = g7cVar.b;
        while (true) {
            int r = g7cVar.r(i3);
            b = 10;
            if (r != -1) {
                char charAt = str.charAt(r);
                if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                    g7cVar.b = r;
                    b = pvd.a(charAt);
                    break;
                }
                i3 = r + 1;
            } else {
                g7cVar.b = r;
                break;
            }
        }
        if (b != 4) {
            int ordinal = b2.ordinal();
            if (ordinal != 1 && ordinal != 2 && ordinal != 3) {
                if (((d9d) this.c) == b2) {
                    return this;
                }
                return new pqf(sz5Var, b2, g7cVar, ldaVar);
            }
            return new pqf(sz5Var, b2, g7cVar, ldaVar);
        }
        g7c.m(g7cVar, "Unexpected leading comma", 0, 6);
        throw null;
    }

    public final int b(lda ldaVar) {
        Object obj;
        boolean z;
        sz5 sz5Var = (sz5) this.b;
        g7c g7cVar = (g7c) this.d;
        ldaVar.getClass();
        d9d d9dVar = (d9d) this.c;
        int ordinal = d9dVar.ordinal();
        boolean z2 = false;
        int i = -1;
        if (ordinal != 0) {
            if (ordinal != 2) {
                boolean u = g7cVar.u();
                if (g7cVar.e()) {
                    int i2 = this.a;
                    if (i2 != -1 && !u) {
                        g7c.m(g7cVar, "Expected end of the array or comma", 0, 6);
                        throw null;
                    }
                    i = i2 + 1;
                    this.a = i;
                } else if (u) {
                    jwe.a(g7cVar, "array");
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
                        z2 = g7cVar.u();
                    }
                } else {
                    g7cVar.h(':');
                }
                if (g7cVar.e()) {
                    if (z) {
                        int i4 = this.a;
                        int i5 = g7cVar.b;
                        if (i4 == -1) {
                            if (z2) {
                                g7c.m(g7cVar, "Unexpected leading comma", i5, 4);
                                throw null;
                            }
                        } else if (!z2) {
                            g7c.m(g7cVar, "Expected comma after the key-value pair", i5, 4);
                            throw null;
                        }
                    }
                    i = this.a + 1;
                    this.a = i;
                } else if (z2) {
                    jwe.a(g7cVar, "object");
                    throw null;
                }
            }
        } else {
            boolean u2 = g7cVar.u();
            if (g7cVar.e()) {
                String g = g7cVar.g();
                g7cVar.h(':');
                ldaVar.getClass();
                g.getClass();
                wkd.a(sz5Var, ldaVar);
                int d = ldaVar.d(g);
                if (d != -3) {
                    i = d;
                } else {
                    yl6 yl6Var = sz5Var.c;
                    u33 u33Var = new u33(ldaVar, sz5Var, (byte) 2);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) yl6Var.b;
                    Map map = (Map) concurrentHashMap.get(ldaVar);
                    qi5 qi5Var = wkd.a;
                    if (map != null) {
                        obj = map.get(qi5Var);
                    } else {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = u33Var.invoke();
                        Object obj2 = concurrentHashMap.get(ldaVar);
                        if (obj2 == null) {
                            obj2 = new ConcurrentHashMap(2);
                            concurrentHashMap.put(ldaVar, obj2);
                        }
                        ((Map) obj2).put(qi5Var, obj);
                    }
                    Integer num = (Integer) ((Map) obj).get(g);
                    if (num != null) {
                        i = num.intValue();
                    } else {
                        i = -3;
                    }
                }
                if (i == -3) {
                    String obj3 = ((String) g7cVar.f).subSequence(0, g7cVar.b).toString();
                    obj3.getClass();
                    g7cVar.l(obj3.lastIndexOf(g, obj3.length() - 1), "Encountered an unknown key '" + g + '\'', "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                    throw null;
                }
            } else if (u2) {
                jwe.a(g7cVar, "object");
                throw null;
            }
        }
        if (d9dVar != d9d.e) {
            jp jpVar = (jp) g7cVar.c;
            ((int[]) jpVar.d)[jpVar.b] = i;
        }
        return i;
    }

    public final int c() {
        g7c g7cVar = (g7c) this.d;
        long i = g7cVar.i();
        int i2 = (int) i;
        if (i == i2) {
            return i2;
        }
        g7c.m(g7cVar, "Failed to parse int for input '" + i + '\'', 0, 6);
        throw null;
    }

    @Override
    public final void d() {
        q();
    }

    @Override
    public final void e(qf9 qf9Var) {
        q();
    }

    public final int f(lda ldaVar, int i) {
        ldaVar.getClass();
        return c();
    }

    public final long g() {
        return ((g7c) this.d).i();
    }

    public final long h(lda ldaVar, int i) {
        ldaVar.getClass();
        return g();
    }

    public final boolean i() {
        boolean z;
        g7c g7cVar = (g7c) this.d;
        int r = g7cVar.r(g7cVar.t());
        String str = (String) g7cVar.f;
        int length = str.length() - r;
        if (length >= 4 && r != -1) {
            int i = 0;
            while (true) {
                if (i < 4) {
                    if ("null".charAt(i) != str.charAt(r + i)) {
                        break;
                    }
                    i++;
                } else if (length <= 4 || pvd.a(str.charAt(r + 4)) != 0) {
                    g7cVar.b = r + 4;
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

    public final Object j(lda ldaVar, int i, j06 j06Var, Object obj) {
        ldaVar.getClass();
        j06Var.getClass();
        if (!j06Var.d().c() && !i()) {
            return null;
        }
        return l(j06Var);
    }

    public final Object k(lda ldaVar, int i, j06 j06Var, Object obj) {
        boolean z;
        jp jpVar = (jp) ((g7c) this.d).c;
        ldaVar.getClass();
        j06Var.getClass();
        if (((d9d) this.c) == d9d.e && (i & 1) == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int i2 = jpVar.b;
            if (((int[]) jpVar.d)[i2] == -2) {
                ((Object[]) jpVar.c)[i2] = dk7.c;
            }
        }
        Object l = l(j06Var);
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

    public final Object l(j06 j06Var) {
        j06Var.getClass();
        try {
            return j06Var.c(this);
        } catch (uj7 e2) {
            String message = e2.getMessage();
            message.getClass();
            if (gib.f(0, 2, message, "at path") >= 0) {
                throw e2;
            }
            String message2 = e2.getMessage();
            String m = ((jp) ((g7c) this.d).c).m();
            throw new uj7(e2.a, message2 + " at path: " + m, e2);
        }
    }

    public final String m() {
        return ((g7c) this.d).j();
    }

    public final String n(lda ldaVar, int i) {
        ldaVar.getClass();
        return m();
    }

    public final void o(lda ldaVar) {
        g7c g7cVar = (g7c) this.d;
        ldaVar.getClass();
        if (!g7cVar.u()) {
            g7cVar.h(((d9d) this.c).b);
            jp jpVar = (jp) g7cVar.c;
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
        jwe.a(g7cVar, "");
        throw null;
    }

    @Override
    public final void onSuccess(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pqf.onSuccess(java.lang.Object):void");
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
                x1f.p(z);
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
        Iterator it = ((qf9) this.d).iterator();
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
            x1f.p(z);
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
        int b = azd.b(this.a, 1 << i, z);
        this.a = b;
        int numberOfLeadingZeros2 = 31 - Integer.numberOfLeadingZeros(b);
        if (numberOfLeadingZeros != numberOfLeadingZeros2) {
            ((qf9) this.d).h(Integer.valueOf(numberOfLeadingZeros2), z2);
        }
    }

    public final synchronized Task u(llf llfVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Queueing ".concat(llfVar.toString()));
        }
        if (!((thf) this.d).a(llfVar)) {
            thf thfVar = new thf(this);
            this.d = thfVar;
            thfVar.a(llfVar);
        }
        return llfVar.b.getTask();
    }

    public pqf(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.d = new thf(this);
        this.a = 1;
        this.c = scheduledExecutorService;
        this.b = context.getApplicationContext();
    }

    public pqf(vm1 vm1Var) {
        this.b = new float[32];
        this.a = 1;
        this.d = new qf9(this, tn.a, 240L);
        this.c = vm1Var;
    }

    public pqf(sz5 sz5Var, d9d d9dVar, g7c g7cVar, lda ldaVar) {
        ldaVar.getClass();
        this.b = sz5Var;
        this.c = d9dVar;
        this.d = g7cVar;
        this.a = -1;
    }

    public pqf(pge pgeVar, String str, int i, SharedPreferences sharedPreferences) {
        this.b = pgeVar;
        this.c = str;
        this.a = i;
        this.d = sharedPreferences;
    }
}
