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
public final class l7g implements nr9, OnSuccessListener {
    public static l7g e;
    public int a;
    public Object b;
    public Object c;
    public Object d;

    public l7g(byte b) {
        switch (b) {
            case 5:
                jp jpVar = new jp(true, true, true);
                this.d = jpVar;
                Paint paint = new Paint(1);
                jpVar.w(cn.M(13.0f));
                jpVar.u(-1);
                jpVar.x(cn.o());
                paint.setColor(mr2.p(-16777216, 58));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                this.b = spannableStringBuilder;
                spannableStringBuilder.append((CharSequence) " ").setSpan(new yl3(cn.M(1.0f)), 0, 1, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                this.c = spannableStringBuilder2;
                spannableStringBuilder2.append((CharSequence) " ").setSpan(new yl3(cn.M(1.0f)), 0, 1, 0);
                return;
            default:
                this.b = new Object();
                this.c = null;
                this.d = null;
                this.a = 0;
                return;
        }
    }

    public static synchronized l7g t(Context context) {
        l7g l7gVar;
        synchronized (l7g.class) {
            l7g l7gVar2 = e;
            l7gVar = l7gVar2;
            if (l7gVar2 == null) {
                ScheduledExecutorService unconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new w58("MessengerIpcClient")));
                ?? obj = new Object();
                obj.d = new pyf(obj);
                obj.a = 1;
                obj.c = unconfigurableScheduledExecutorService;
                obj.b = context.getApplicationContext();
                e = obj;
                l7gVar = obj;
            }
        }
        return l7gVar;
    }

    public final l7g a(fqa fqaVar) {
        byte b;
        fqaVar.getClass();
        o96 o96Var = (o96) this.b;
        fqd b2 = vqf.b(o96Var, fqaVar);
        rlc rlcVar = (rlc) this.d;
        lr lrVar = (lr) rlcVar.c;
        int i = lrVar.b + 1;
        lrVar.b = i;
        Object[] objArr = (Object[]) lrVar.c;
        if (i == objArr.length) {
            int i2 = i << 1;
            lrVar.c = Arrays.copyOf(objArr, i2);
            lrVar.d = Arrays.copyOf((int[]) lrVar.d, i2);
        }
        ((Object[]) lrVar.c)[i] = fqaVar;
        rlcVar.h(b2.a);
        String str = (String) rlcVar.f;
        int i3 = rlcVar.b;
        while (true) {
            int r = rlcVar.r(i3);
            b = 10;
            if (r != -1) {
                char charAt = str.charAt(r);
                if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                    rlcVar.b = r;
                    b = wce.a(charAt);
                    break;
                }
                i3 = r + 1;
            } else {
                rlcVar.b = r;
                break;
            }
        }
        if (b != 4) {
            int ordinal = b2.ordinal();
            if (ordinal != 1 && ordinal != 2 && ordinal != 3) {
                if (((fqd) this.c) == b2) {
                    return this;
                }
                return new l7g(o96Var, b2, rlcVar, fqaVar);
            }
            return new l7g(o96Var, b2, rlcVar, fqaVar);
        }
        rlc.m(rlcVar, "Unexpected leading comma", 0, 6);
        throw null;
    }

    public final int b(fqa fqaVar) {
        Object obj;
        boolean z;
        o96 o96Var = (o96) this.b;
        rlc rlcVar = (rlc) this.d;
        fqaVar.getClass();
        fqd fqdVar = (fqd) this.c;
        int ordinal = fqdVar.ordinal();
        boolean z2 = false;
        int i = -1;
        if (ordinal != 0) {
            if (ordinal != 2) {
                boolean w = rlcVar.w();
                if (rlcVar.e()) {
                    int i2 = this.a;
                    if (i2 != -1 && !w) {
                        rlc.m(rlcVar, "Expected end of the array or comma", 0, 6);
                        throw null;
                    }
                    i = i2 + 1;
                    this.a = i;
                } else if (w) {
                    pef.a(rlcVar, "array");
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
                        z2 = rlcVar.w();
                    }
                } else {
                    rlcVar.h(':');
                }
                if (rlcVar.e()) {
                    if (z) {
                        int i4 = this.a;
                        int i5 = rlcVar.b;
                        if (i4 == -1) {
                            if (z2) {
                                rlc.m(rlcVar, "Unexpected leading comma", i5, 4);
                                throw null;
                            }
                        } else if (!z2) {
                            rlc.m(rlcVar, "Expected comma after the key-value pair", i5, 4);
                            throw null;
                        }
                    }
                    i = this.a + 1;
                    this.a = i;
                } else if (z2) {
                    pef.a(rlcVar, "object");
                    throw null;
                }
            }
        } else {
            boolean w2 = rlcVar.w();
            if (rlcVar.e()) {
                String g = rlcVar.g();
                rlcVar.h(':');
                fqaVar.getClass();
                g.getClass();
                a2e.a(o96Var, fqaVar);
                int d = fqaVar.d(g);
                if (d != -3) {
                    i = d;
                } else {
                    wvd wvdVar = o96Var.c;
                    p73 p73Var = new p73(fqaVar, o96Var, (byte) 2);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) wvdVar.b;
                    Map map = (Map) concurrentHashMap.get(fqaVar);
                    f6g f6gVar = a2e.a;
                    if (map != null) {
                        obj = map.get(f6gVar);
                    } else {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = p73Var.invoke();
                        Object obj2 = concurrentHashMap.get(fqaVar);
                        if (obj2 == null) {
                            obj2 = new ConcurrentHashMap(2);
                            concurrentHashMap.put(fqaVar, obj2);
                        }
                        ((Map) obj2).put(f6gVar, obj);
                    }
                    Integer num = (Integer) ((Map) obj).get(g);
                    if (num != null) {
                        i = num.intValue();
                    } else {
                        i = -3;
                    }
                }
                if (i == -3) {
                    String obj3 = ((String) rlcVar.f).subSequence(0, rlcVar.b).toString();
                    obj3.getClass();
                    rlcVar.l(obj3.lastIndexOf(g, obj3.length() - 1), "Encountered an unknown key '" + g + '\'', "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                    throw null;
                }
            } else if (w2) {
                pef.a(rlcVar, "object");
                throw null;
            }
        }
        if (fqdVar != fqd.e) {
            lr lrVar = (lr) rlcVar.c;
            ((int[]) lrVar.d)[lrVar.b] = i;
        }
        return i;
    }

    @Override
    public final void c() {
        q();
    }

    public final int d() {
        rlc rlcVar = (rlc) this.d;
        long i = rlcVar.i();
        int i2 = (int) i;
        if (i == i2) {
            return i2;
        }
        rlc.m(rlcVar, "Failed to parse int for input '" + i + '\'', 0, 6);
        throw null;
    }

    @Override
    public final void e(or9 or9Var) {
        q();
    }

    public final int f(fqa fqaVar, int i) {
        fqaVar.getClass();
        return d();
    }

    public final long g() {
        return ((rlc) this.d).i();
    }

    public final long h(fqa fqaVar, int i) {
        fqaVar.getClass();
        return g();
    }

    public final boolean i() {
        boolean z;
        rlc rlcVar = (rlc) this.d;
        int r = rlcVar.r(rlcVar.v());
        String str = (String) rlcVar.f;
        int length = str.length() - r;
        if (length >= 4 && r != -1) {
            int i = 0;
            while (true) {
                if (i < 4) {
                    if ("null".charAt(i) != str.charAt(r + i)) {
                        break;
                    }
                    i++;
                } else if (length <= 4 || wce.a(str.charAt(r + 4)) != 0) {
                    rlcVar.b = r + 4;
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

    public final Object j(fqa fqaVar, int i, fa6 fa6Var, Object obj) {
        fqaVar.getClass();
        fa6Var.getClass();
        if (!fa6Var.d().c() && !i()) {
            return null;
        }
        return l(fa6Var);
    }

    public final Object k(fqa fqaVar, int i, fa6 fa6Var, Object obj) {
        boolean z;
        lr lrVar = (lr) ((rlc) this.d).c;
        fqaVar.getClass();
        fa6Var.getClass();
        if (((fqd) this.c) == fqd.e && (i & 1) == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int i2 = lrVar.b;
            if (((int[]) lrVar.d)[i2] == -2) {
                ((Object[]) lrVar.c)[i2] = jxe.b;
            }
        }
        Object l = l(fa6Var);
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

    public final Object l(fa6 fa6Var) {
        fa6Var.getClass();
        try {
            return fa6Var.c(this);
        } catch (qt7 e2) {
            String message = e2.getMessage();
            message.getClass();
            if (fwb.f(0, 2, message, "at path") >= 0) {
                throw e2;
            }
            String message2 = e2.getMessage();
            String n = ((lr) ((rlc) this.d).c).n();
            throw new qt7(e2.a, message2 + " at path: " + n, e2);
        }
    }

    public final String m() {
        return ((rlc) this.d).j();
    }

    public final String n(fqa fqaVar, int i) {
        fqaVar.getClass();
        return m();
    }

    public final void o(fqa fqaVar) {
        rlc rlcVar = (rlc) this.d;
        fqaVar.getClass();
        if (!rlcVar.w()) {
            rlcVar.h(((fqd) this.c).b);
            lr lrVar = (lr) rlcVar.c;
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
        pef.a(rlcVar, "");
        throw null;
    }

    @Override
    public final void onSuccess(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l7g.onSuccess(java.lang.Object):void");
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
                tjf.q(z);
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
        Iterator it = ((or9) this.d).iterator();
        while (it.hasNext()) {
            ck6 ck6Var = (ck6) it.next();
            fArr[((Integer) ck6Var.a).intValue()] = ck6Var.c();
        }
        ((vo1) this.c).run();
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
            tjf.q(z);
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
        int b = pge.b(this.a, 1 << i, z);
        this.a = b;
        int numberOfLeadingZeros2 = 31 - Integer.numberOfLeadingZeros(b);
        if (numberOfLeadingZeros != numberOfLeadingZeros2) {
            ((or9) this.d).c(Integer.valueOf(numberOfLeadingZeros2), z2);
        }
    }

    public final synchronized Task u(h2g h2gVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Queueing ".concat(h2gVar.toString()));
        }
        if (!((pyf) this.d).a(h2gVar)) {
            pyf pyfVar = new pyf(this);
            this.d = pyfVar;
            pyfVar.a(h2gVar);
        }
        return h2gVar.b.getTask();
    }

    public l7g(o96 o96Var, fqd fqdVar, rlc rlcVar, fqa fqaVar) {
        fqaVar.getClass();
        this.b = o96Var;
        this.c = fqdVar;
        this.d = rlcVar;
        this.a = -1;
    }

    public l7g(Context context) {
        this.b = context;
        this.a = -1;
    }
}
