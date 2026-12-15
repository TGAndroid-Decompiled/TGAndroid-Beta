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
public final class ovf implements sj9, OnSuccessListener {
    public static ovf e;
    public int a;
    public final Object b;
    public Object c;
    public Object d;

    public ovf(byte b) {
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
                spannableStringBuilder.append((CharSequence) " ").setSpan(new hi3(bm.M(1.0f)), 0, 1, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                this.c = spannableStringBuilder2;
                spannableStringBuilder2.append((CharSequence) " ").setSpan(new hi3(bm.M(1.0f)), 0, 1, 0);
                return;
            default:
                this.b = new Object();
                this.c = null;
                this.d = null;
                this.a = 0;
                return;
        }
    }

    public static synchronized ovf t(Context context) {
        ovf ovfVar;
        synchronized (ovf.class) {
            ovfVar = e;
            if (ovfVar == null) {
                ovfVar = new ovf(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new oy7("MessengerIpcClient"))));
                e = ovfVar;
            }
        }
        return ovfVar;
    }

    public final ovf a(lha lhaVar) {
        byte b;
        lhaVar.getClass();
        a36 a36Var = (a36) this.b;
        bed b2 = fef.b(a36Var, lhaVar);
        ccc cccVar = (ccc) this.d;
        kq kqVar = (kq) cccVar.c;
        int i = kqVar.b + 1;
        kqVar.b = i;
        Object[] objArr = (Object[]) kqVar.c;
        if (i == objArr.length) {
            int i2 = i << 1;
            kqVar.c = Arrays.copyOf(objArr, i2);
            kqVar.d = Arrays.copyOf((int[]) kqVar.d, i2);
        }
        ((Object[]) kqVar.c)[i] = lhaVar;
        cccVar.h(b2.a);
        String str = (String) cccVar.f;
        int i3 = cccVar.b;
        while (true) {
            int r = cccVar.r(i3);
            b = 10;
            if (r != -1) {
                char charAt = str.charAt(r);
                if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                    cccVar.b = r;
                    b = n0e.a(charAt);
                    break;
                }
                i3 = r + 1;
            } else {
                cccVar.b = r;
                break;
            }
        }
        if (b != 4) {
            int ordinal = b2.ordinal();
            if (ordinal != 1 && ordinal != 2 && ordinal != 3) {
                if (((bed) this.c) == b2) {
                    return this;
                }
                return new ovf(a36Var, b2, cccVar, lhaVar);
            }
            return new ovf(a36Var, b2, cccVar, lhaVar);
        }
        ccc.m(cccVar, "Unexpected leading comma", 0, 6);
        throw null;
    }

    public final int b(lha lhaVar) {
        Object obj;
        boolean z;
        a36 a36Var = (a36) this.b;
        ccc cccVar = (ccc) this.d;
        lhaVar.getClass();
        bed bedVar = (bed) this.c;
        int ordinal = bedVar.ordinal();
        boolean z2 = false;
        int i = -1;
        if (ordinal != 0) {
            if (ordinal != 2) {
                boolean u = cccVar.u();
                if (cccVar.e()) {
                    int i2 = this.a;
                    if (i2 != -1 && !u) {
                        ccc.m(cccVar, "Expected end of the array or comma", 0, 6);
                        throw null;
                    }
                    i = i2 + 1;
                    this.a = i;
                } else if (u) {
                    m1f.a(cccVar, "array");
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
                        z2 = cccVar.u();
                    }
                } else {
                    cccVar.h(':');
                }
                if (cccVar.e()) {
                    if (z) {
                        int i4 = this.a;
                        int i5 = cccVar.b;
                        if (i4 == -1) {
                            if (z2) {
                                ccc.m(cccVar, "Unexpected leading comma", i5, 4);
                                throw null;
                            }
                        } else if (!z2) {
                            ccc.m(cccVar, "Expected comma after the key-value pair", i5, 4);
                            throw null;
                        }
                    }
                    i = this.a + 1;
                    this.a = i;
                } else if (z2) {
                    m1f.a(cccVar, "object");
                    throw null;
                }
            }
        } else {
            boolean u2 = cccVar.u();
            if (cccVar.e()) {
                String g = cccVar.g();
                cccVar.h(':');
                lhaVar.getClass();
                g.getClass();
                vpd.a(a36Var, lhaVar);
                int d = lhaVar.d(g);
                if (d != -3) {
                    i = d;
                } else {
                    rjd rjdVar = a36Var.c;
                    j53 j53Var = new j53(lhaVar, a36Var, (byte) 2);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) rjdVar.a;
                    Map map = (Map) concurrentHashMap.get(lhaVar);
                    xl5 xl5Var = vpd.a;
                    if (map != null) {
                        obj = map.get(xl5Var);
                    } else {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = j53Var.invoke();
                        Object obj2 = concurrentHashMap.get(lhaVar);
                        if (obj2 == null) {
                            obj2 = new ConcurrentHashMap(2);
                            concurrentHashMap.put(lhaVar, obj2);
                        }
                        ((Map) obj2).put(xl5Var, obj);
                    }
                    Integer num = (Integer) ((Map) obj).get(g);
                    if (num != null) {
                        i = num.intValue();
                    } else {
                        i = -3;
                    }
                }
                if (i == -3) {
                    String obj3 = ((String) cccVar.f).subSequence(0, cccVar.b).toString();
                    obj3.getClass();
                    cccVar.l(obj3.lastIndexOf(g, obj3.length() - 1), "Encountered an unknown key '" + g + '\'', "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                    throw null;
                }
            } else if (u2) {
                m1f.a(cccVar, "object");
                throw null;
            }
        }
        if (bedVar != bed.e) {
            kq kqVar = (kq) cccVar.c;
            ((int[]) kqVar.d)[kqVar.b] = i;
        }
        return i;
    }

    public final int c() {
        ccc cccVar = (ccc) this.d;
        long i = cccVar.i();
        int i2 = (int) i;
        if (i == i2) {
            return i2;
        }
        ccc.m(cccVar, "Failed to parse int for input '" + i + '\'', 0, 6);
        throw null;
    }

    @Override
    public final void d(tj9 tj9Var) {
        q();
    }

    @Override
    public final void e() {
        q();
    }

    public final int f(lha lhaVar, int i) {
        lhaVar.getClass();
        return c();
    }

    public final long g() {
        return ((ccc) this.d).i();
    }

    public final long h(lha lhaVar, int i) {
        lhaVar.getClass();
        return g();
    }

    public final boolean i() {
        boolean z;
        ccc cccVar = (ccc) this.d;
        int r = cccVar.r(cccVar.t());
        String str = (String) cccVar.f;
        int length = str.length() - r;
        if (length >= 4 && r != -1) {
            int i = 0;
            while (true) {
                if (i < 4) {
                    if ("null".charAt(i) != str.charAt(r + i)) {
                        break;
                    }
                    i++;
                } else if (length <= 4 || n0e.a(str.charAt(r + 4)) != 0) {
                    cccVar.b = r + 4;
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

    public final Object j(lha lhaVar, int i, r36 r36Var, Object obj) {
        lhaVar.getClass();
        r36Var.getClass();
        if (!r36Var.d().c() && !i()) {
            return null;
        }
        return l(r36Var);
    }

    public final Object k(lha lhaVar, int i, r36 r36Var, Object obj) {
        boolean z;
        kq kqVar = (kq) ((ccc) this.d).c;
        lhaVar.getClass();
        r36Var.getClass();
        if (((bed) this.c) == bed.e && (i & 1) == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int i2 = kqVar.b;
            if (((int[]) kqVar.d)[i2] == -2) {
                ((Object[]) kqVar.c)[i2] = en7.c;
            }
        }
        Object l = l(r36Var);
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

    public final Object l(r36 r36Var) {
        r36Var.getClass();
        try {
            return r36Var.c(this);
        } catch (vm7 e2) {
            String message = e2.getMessage();
            message.getClass();
            if (ymb.f(0, 2, message, "at path") >= 0) {
                throw e2;
            }
            String message2 = e2.getMessage();
            String m = ((kq) ((ccc) this.d).c).m();
            throw new vm7(e2.a, message2 + " at path: " + m, e2);
        }
    }

    public final String m() {
        return ((ccc) this.d).j();
    }

    public final String n(lha lhaVar, int i) {
        lhaVar.getClass();
        return m();
    }

    public final void o(lha lhaVar) {
        ccc cccVar = (ccc) this.d;
        lhaVar.getClass();
        if (!cccVar.u()) {
            cccVar.h(((bed) this.c).b);
            kq kqVar = (kq) cccVar.c;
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
        m1f.a(cccVar, "");
        throw null;
    }

    @Override
    public final void onSuccess(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ovf.onSuccess(java.lang.Object):void");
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
                a7f.p(z);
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
        Iterator it = ((tj9) this.d).iterator();
        while (it.hasNext()) {
            md6 md6Var = (md6) it.next();
            fArr[((Integer) md6Var.a).intValue()] = md6Var.c();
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
            a7f.p(z);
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
        int b = z3e.b(this.a, 1 << i, z);
        this.a = b;
        int numberOfLeadingZeros2 = 31 - Integer.numberOfLeadingZeros(b);
        if (numberOfLeadingZeros != numberOfLeadingZeros2) {
            ((tj9) this.d).h(Integer.valueOf(numberOfLeadingZeros2), z2);
        }
    }

    public final synchronized Task u(kqf kqfVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Queueing ".concat(kqfVar.toString()));
        }
        if (!((rmf) this.d).a(kqfVar)) {
            rmf rmfVar = new rmf(this);
            this.d = rmfVar;
            rmfVar.a(kqfVar);
        }
        return kqfVar.b.getTask();
    }

    public ovf(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.d = new rmf(this);
        this.a = 1;
        this.c = scheduledExecutorService;
        this.b = context.getApplicationContext();
    }

    public ovf(on1 on1Var) {
        this.b = new float[32];
        this.a = 1;
        this.d = new tj9(this, vo.a, 240L);
        this.c = on1Var;
    }

    public ovf(a36 a36Var, bed bedVar, ccc cccVar, lha lhaVar) {
        lhaVar.getClass();
        this.b = a36Var;
        this.c = bedVar;
        this.d = cccVar;
        this.a = -1;
    }

    public ovf(nle nleVar, String str, int i, SharedPreferences sharedPreferences) {
        this.b = nleVar;
        this.c = str;
        this.a = i;
        this.d = sharedPreferences;
    }
}
