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
public final class kzf implements tl9, OnSuccessListener {
    public static kzf e;
    public int a;
    public final Object b;
    public Object c;
    public Object d;

    public kzf(byte b) {
        switch (b) {
            case 3:
                io ioVar = new io(true, true, true);
                this.d = ioVar;
                Paint paint = new Paint(1);
                ioVar.w(bm.M(13.0f));
                ioVar.u(-1);
                ioVar.x(bm.o());
                paint.setColor(fp2.p(-16777216, 58));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                this.b = spannableStringBuilder;
                spannableStringBuilder.append((CharSequence) " ").setSpan(new gi3(bm.M(1.0f)), 0, 1, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                this.c = spannableStringBuilder2;
                spannableStringBuilder2.append((CharSequence) " ").setSpan(new gi3(bm.M(1.0f)), 0, 1, 0);
                return;
            default:
                this.b = new Object();
                this.c = null;
                this.d = null;
                this.a = 0;
                return;
        }
    }

    public static synchronized kzf t(Context context) {
        kzf kzfVar;
        synchronized (kzf.class) {
            kzfVar = e;
            if (kzfVar == null) {
                kzfVar = new kzf(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new xz7("MessengerIpcClient"))));
                e = kzfVar;
            }
        }
        return kzfVar;
    }

    @Override
    public final void a() {
        q();
    }

    public final kzf b(nja njaVar) {
        byte b;
        njaVar.getClass();
        q36 q36Var = (q36) this.b;
        yhd b2 = yhf.b(q36Var, njaVar);
        bs6 bs6Var = (bs6) this.d;
        kq kqVar = (kq) bs6Var.c;
        int i = kqVar.b + 1;
        kqVar.b = i;
        Object[] objArr = (Object[]) kqVar.c;
        if (i == objArr.length) {
            int i2 = i << 1;
            kqVar.c = Arrays.copyOf(objArr, i2);
            kqVar.d = Arrays.copyOf((int[]) kqVar.d, i2);
        }
        ((Object[]) kqVar.c)[i] = njaVar;
        bs6Var.h(b2.a);
        String str = (String) bs6Var.f;
        int i3 = bs6Var.b;
        while (true) {
            int u = bs6Var.u(i3);
            b = 10;
            if (u != -1) {
                char charAt = str.charAt(u);
                if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                    bs6Var.b = u;
                    b = f4e.a(charAt);
                    break;
                }
                i3 = u + 1;
            } else {
                bs6Var.b = u;
                break;
            }
        }
        if (b != 4) {
            int ordinal = b2.ordinal();
            if (ordinal != 1 && ordinal != 2 && ordinal != 3) {
                if (((yhd) this.c) == b2) {
                    return this;
                }
                return new kzf(q36Var, b2, bs6Var, njaVar);
            }
            return new kzf(q36Var, b2, bs6Var, njaVar);
        }
        bs6.m(bs6Var, "Unexpected leading comma", 0, 6);
        throw null;
    }

    public final int c(nja njaVar) {
        Object obj;
        boolean z;
        q36 q36Var = (q36) this.b;
        bs6 bs6Var = (bs6) this.d;
        njaVar.getClass();
        yhd yhdVar = (yhd) this.c;
        int ordinal = yhdVar.ordinal();
        boolean z2 = false;
        int i = -1;
        if (ordinal != 0) {
            if (ordinal != 2) {
                boolean x = bs6Var.x();
                if (bs6Var.e()) {
                    int i2 = this.a;
                    if (i2 != -1 && !x) {
                        bs6.m(bs6Var, "Expected end of the array or comma", 0, 6);
                        throw null;
                    }
                    i = i2 + 1;
                    this.a = i;
                } else if (x) {
                    c5f.a(bs6Var, "array");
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
                        z2 = bs6Var.x();
                    }
                } else {
                    bs6Var.h(':');
                }
                if (bs6Var.e()) {
                    if (z) {
                        int i4 = this.a;
                        int i5 = bs6Var.b;
                        if (i4 == -1) {
                            if (z2) {
                                bs6.m(bs6Var, "Unexpected leading comma", i5, 4);
                                throw null;
                            }
                        } else if (!z2) {
                            bs6.m(bs6Var, "Expected comma after the key-value pair", i5, 4);
                            throw null;
                        }
                    }
                    i = this.a + 1;
                    this.a = i;
                } else if (z2) {
                    c5f.a(bs6Var, "object");
                    throw null;
                }
            }
        } else {
            boolean x2 = bs6Var.x();
            if (bs6Var.e()) {
                String g = bs6Var.g();
                bs6Var.h(':');
                njaVar.getClass();
                g.getClass();
                qtd.a(q36Var, njaVar);
                int d = njaVar.d(g);
                if (d != -3) {
                    i = d;
                } else {
                    zd3 zd3Var = q36Var.c;
                    f53 f53Var = new f53(njaVar, q36Var, (byte) 2);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) zd3Var.a;
                    Map map = (Map) concurrentHashMap.get(njaVar);
                    nm5 nm5Var = qtd.a;
                    if (map != null) {
                        obj = map.get(nm5Var);
                    } else {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = f53Var.invoke();
                        Object obj2 = concurrentHashMap.get(njaVar);
                        if (obj2 == null) {
                            obj2 = new ConcurrentHashMap(2);
                            concurrentHashMap.put(njaVar, obj2);
                        }
                        ((Map) obj2).put(nm5Var, obj);
                    }
                    Integer num = (Integer) ((Map) obj).get(g);
                    if (num != null) {
                        i = num.intValue();
                    } else {
                        i = -3;
                    }
                }
                if (i == -3) {
                    String obj3 = ((String) bs6Var.f).subSequence(0, bs6Var.b).toString();
                    obj3.getClass();
                    bs6Var.l(obj3.lastIndexOf(g, obj3.length() - 1), "Encountered an unknown key '" + g + '\'', "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                    throw null;
                }
            } else if (x2) {
                c5f.a(bs6Var, "object");
                throw null;
            }
        }
        if (yhdVar != yhd.e) {
            kq kqVar = (kq) bs6Var.c;
            ((int[]) kqVar.d)[kqVar.b] = i;
        }
        return i;
    }

    @Override
    public final void d(ul9 ul9Var) {
        q();
    }

    public final int e() {
        bs6 bs6Var = (bs6) this.d;
        long i = bs6Var.i();
        int i2 = (int) i;
        if (i == i2) {
            return i2;
        }
        bs6.m(bs6Var, "Failed to parse int for input '" + i + '\'', 0, 6);
        throw null;
    }

    public final int f(nja njaVar, int i) {
        njaVar.getClass();
        return e();
    }

    public final long g() {
        return ((bs6) this.d).i();
    }

    public final long h(nja njaVar, int i) {
        njaVar.getClass();
        return g();
    }

    public final boolean i() {
        boolean z;
        bs6 bs6Var = (bs6) this.d;
        int u = bs6Var.u(bs6Var.w());
        String str = (String) bs6Var.f;
        int length = str.length() - u;
        if (length >= 4 && u != -1) {
            int i = 0;
            while (true) {
                if (i < 4) {
                    if ("null".charAt(i) != str.charAt(u + i)) {
                        break;
                    }
                    i++;
                } else if (length <= 4 || f4e.a(str.charAt(u + 4)) != 0) {
                    bs6Var.b = u + 4;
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

    public final Object j(nja njaVar, int i, h46 h46Var, Object obj) {
        njaVar.getClass();
        h46Var.getClass();
        if (!h46Var.d().c() && !i()) {
            return null;
        }
        return l(h46Var);
    }

    public final Object k(nja njaVar, int i, h46 h46Var, Object obj) {
        boolean z;
        kq kqVar = (kq) ((bs6) this.d).c;
        njaVar.getClass();
        h46Var.getClass();
        if (((yhd) this.c) == yhd.e && (i & 1) == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int i2 = kqVar.b;
            if (((int[]) kqVar.d)[i2] == -2) {
                ((Object[]) kqVar.c)[i2] = mo7.c;
            }
        }
        Object l = l(h46Var);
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

    public final Object l(h46 h46Var) {
        h46Var.getClass();
        try {
            return h46Var.c(this);
        } catch (do7 e2) {
            String message = e2.getMessage();
            message.getClass();
            if (jpb.f(0, 2, message, "at path") >= 0) {
                throw e2;
            }
            String message2 = e2.getMessage();
            String n = ((kq) ((bs6) this.d).c).n();
            throw new do7(e2.a, message2 + " at path: " + n, e2);
        }
    }

    public final String m() {
        return ((bs6) this.d).j();
    }

    public final String n(nja njaVar, int i) {
        njaVar.getClass();
        return m();
    }

    public final void o(nja njaVar) {
        bs6 bs6Var = (bs6) this.d;
        njaVar.getClass();
        if (!bs6Var.x()) {
            bs6Var.h(((yhd) this.c).b);
            kq kqVar = (kq) bs6Var.c;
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
        c5f.a(bs6Var, "");
        throw null;
    }

    @Override
    public final void onSuccess(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kzf.onSuccess(java.lang.Object):void");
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
                uaf.p(z);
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
        Iterator it = ((ul9) this.d).iterator();
        while (it.hasNext()) {
            de6 de6Var = (de6) it.next();
            fArr[((Integer) de6Var.a).intValue()] = de6Var.c();
        }
        ((an1) this.c).run();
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
            uaf.p(z);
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
        int b = q7e.b(this.a, 1 << i, z);
        this.a = b;
        int numberOfLeadingZeros2 = 31 - Integer.numberOfLeadingZeros(b);
        if (numberOfLeadingZeros != numberOfLeadingZeros2) {
            ((ul9) this.d).c(Integer.valueOf(numberOfLeadingZeros2), z2);
        }
    }

    public final synchronized Task u(guf gufVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Queueing ".concat(gufVar.toString()));
        }
        if (!((nqf) this.d).a(gufVar)) {
            nqf nqfVar = new nqf(this);
            this.d = nqfVar;
            nqfVar.a(gufVar);
        }
        return gufVar.b.getTask();
    }

    public kzf(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.d = new nqf(this);
        this.a = 1;
        this.c = scheduledExecutorService;
        this.b = context.getApplicationContext();
    }

    public kzf(an1 an1Var) {
        this.b = new float[32];
        this.a = 1;
        this.d = new ul9(this, vo.a, 240L);
        this.c = an1Var;
    }

    public kzf(q36 q36Var, yhd yhdVar, bs6 bs6Var, nja njaVar) {
        njaVar.getClass();
        this.b = q36Var;
        this.c = yhdVar;
        this.d = bs6Var;
        this.a = -1;
    }

    public kzf(jpe jpeVar, String str, int i, SharedPreferences sharedPreferences) {
        this.b = jpeVar;
        this.c = str;
        this.a = i;
        this.d = sharedPreferences;
    }
}
