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
public final class nti implements kf9, OnSuccessListener {
    public static nti e;
    public int a;
    public Object b;
    public Object c;
    public Object d;

    public nti(byte b) {
        switch (b) {
            case 5:
                wo woVar = new wo(true, true, true);
                this.d = woVar;
                Paint paint = new Paint(1);
                woVar.w(pm.M(13.0f));
                woVar.u(-1);
                woVar.x(pm.o());
                paint.setColor(en2.p(-16777216, 58));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                this.b = spannableStringBuilder;
                spannableStringBuilder.append((CharSequence) " ").setSpan(new fh3(pm.M(1.0f)), 0, 1, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                this.c = spannableStringBuilder2;
                spannableStringBuilder2.append((CharSequence) " ").setSpan(new fh3(pm.M(1.0f)), 0, 1, 0);
                return;
            default:
                this.b = new Object();
                this.c = null;
                this.d = null;
                this.a = 0;
                return;
        }
    }

    public static synchronized nti t(Context context) {
        nti ntiVar;
        synchronized (nti.class) {
            nti ntiVar2 = e;
            ntiVar = ntiVar2;
            if (ntiVar2 == null) {
                ScheduledExecutorService unconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new yv7("MessengerIpcClient")));
                ?? obj = new Object();
                obj.d = new ski(obj);
                obj.a = 1;
                obj.c = unconfigurableScheduledExecutorService;
                obj.b = context.getApplicationContext();
                e = obj;
                ntiVar = obj;
            }
        }
        return ntiVar;
    }

    @Override
    public final void a() {
        q();
    }

    public final nti b(hca hcaVar) {
        byte b;
        hcaVar.getClass();
        c06 c06Var = (c06) this.b;
        ncg b2 = dfi.b(c06Var, hcaVar);
        mo6 mo6Var = (mo6) this.d;
        yq yqVar = (yq) mo6Var.c;
        int i = yqVar.b + 1;
        yqVar.b = i;
        Object[] objArr = (Object[]) yqVar.c;
        if (i == objArr.length) {
            int i2 = i << 1;
            yqVar.c = Arrays.copyOf(objArr, i2);
            yqVar.d = Arrays.copyOf((int[]) yqVar.d, i2);
        }
        ((Object[]) yqVar.c)[i] = hcaVar;
        mo6Var.i(b2.a);
        String str = (String) mo6Var.f;
        int i3 = mo6Var.b;
        while (true) {
            int y = mo6Var.y(i3);
            b = 10;
            if (y != -1) {
                char charAt = str.charAt(y);
                if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                    mo6Var.b = y;
                    b = fzg.a(charAt);
                    break;
                }
                i3 = y + 1;
            } else {
                mo6Var.b = y;
                break;
            }
        }
        if (b != 4) {
            int ordinal = b2.ordinal();
            if (ordinal != 1 && ordinal != 2 && ordinal != 3) {
                if (((ncg) this.c) == b2) {
                    return this;
                }
                return new nti(c06Var, b2, mo6Var, hcaVar);
            }
            return new nti(c06Var, b2, mo6Var, hcaVar);
        }
        mo6.o(mo6Var, "Unexpected leading comma", 0, 6);
        throw null;
    }

    public final int c(hca hcaVar) {
        Object obj;
        boolean z;
        c06 c06Var = (c06) this.b;
        mo6 mo6Var = (mo6) this.d;
        hcaVar.getClass();
        ncg ncgVar = (ncg) this.c;
        int ordinal = ncgVar.ordinal();
        boolean z2 = false;
        int i = -1;
        if (ordinal != 0) {
            if (ordinal != 2) {
                boolean F = mo6Var.F();
                if (mo6Var.d()) {
                    int i2 = this.a;
                    if (i2 != -1 && !F) {
                        mo6.o(mo6Var, "Expected end of the array or comma", 0, 6);
                        throw null;
                    }
                    i = i2 + 1;
                    this.a = i;
                } else if (F) {
                    v1i.a(mo6Var, "array");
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
                        z2 = mo6Var.F();
                    }
                } else {
                    mo6Var.i(':');
                }
                if (mo6Var.d()) {
                    if (z) {
                        int i4 = this.a;
                        int i5 = mo6Var.b;
                        if (i4 == -1) {
                            if (z2) {
                                mo6.o(mo6Var, "Unexpected leading comma", i5, 4);
                                throw null;
                            }
                        } else if (!z2) {
                            mo6.o(mo6Var, "Expected comma after the key-value pair", i5, 4);
                            throw null;
                        }
                    }
                    i = this.a + 1;
                    this.a = i;
                } else if (z2) {
                    v1i.a(mo6Var, "object");
                    throw null;
                }
            }
        } else {
            boolean F2 = mo6Var.F();
            if (mo6Var.d()) {
                String h = mo6Var.h();
                mo6Var.i(':');
                hcaVar.getClass();
                h.getClass();
                iog.a(c06Var, hcaVar);
                int d = hcaVar.d(h);
                if (d != -3) {
                    i = d;
                } else {
                    tm6 tm6Var = c06Var.c;
                    x23 x23Var = new x23(hcaVar, c06Var, (byte) 2);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) tm6Var.b;
                    Map map = (Map) concurrentHashMap.get(hcaVar);
                    bj5 bj5Var = iog.a;
                    if (map != null) {
                        obj = map.get(bj5Var);
                    } else {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = x23Var.invoke();
                        Object obj2 = concurrentHashMap.get(hcaVar);
                        if (obj2 == null) {
                            obj2 = new ConcurrentHashMap(2);
                            concurrentHashMap.put(hcaVar, obj2);
                        }
                        ((Map) obj2).put(bj5Var, obj);
                    }
                    Integer num = (Integer) ((Map) obj).get(h);
                    if (num != null) {
                        i = num.intValue();
                    } else {
                        i = -3;
                    }
                }
                if (i == -3) {
                    String obj3 = ((String) mo6Var.f).subSequence(0, mo6Var.b).toString();
                    obj3.getClass();
                    mo6Var.n(obj3.lastIndexOf(h, obj3.length() - 1), "Encountered an unknown key '" + h + '\'', "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                    throw null;
                }
            } else if (F2) {
                v1i.a(mo6Var, "object");
                throw null;
            }
        }
        if (ncgVar != ncg.e) {
            yq yqVar = (yq) mo6Var.c;
            ((int[]) yqVar.d)[yqVar.b] = i;
        }
        return i;
    }

    public final int d() {
        mo6 mo6Var = (mo6) this.d;
        long j = mo6Var.j();
        int i = (int) j;
        if (j == i) {
            return i;
        }
        mo6.o(mo6Var, "Failed to parse int for input '" + j + '\'', 0, 6);
        throw null;
    }

    public final int e(hca hcaVar, int i) {
        hcaVar.getClass();
        return d();
    }

    public final long f() {
        return ((mo6) this.d).j();
    }

    @Override
    public final void g(lf9 lf9Var) {
        q();
    }

    public final long h(hca hcaVar, int i) {
        hcaVar.getClass();
        return f();
    }

    public final boolean i() {
        boolean z;
        mo6 mo6Var = (mo6) this.d;
        int y = mo6Var.y(mo6Var.D());
        String str = (String) mo6Var.f;
        int length = str.length() - y;
        if (length >= 4 && y != -1) {
            int i = 0;
            while (true) {
                if (i < 4) {
                    if ("null".charAt(i) != str.charAt(y + i)) {
                        break;
                    }
                    i++;
                } else if (length <= 4 || fzg.a(str.charAt(y + 4)) != 0) {
                    mo6Var.b = y + 4;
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

    public final Object j(hca hcaVar, int i, t06 t06Var, Object obj) {
        hcaVar.getClass();
        t06Var.getClass();
        if (!t06Var.d().c() && !i()) {
            return null;
        }
        return l(t06Var);
    }

    public final Object k(hca hcaVar, int i, t06 t06Var, Object obj) {
        boolean z;
        yq yqVar = (yq) ((mo6) this.d).c;
        hcaVar.getClass();
        t06Var.getClass();
        if (((ncg) this.c) == ncg.e && (i & 1) == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int i2 = yqVar.b;
            if (((int[]) yqVar.d)[i2] == -2) {
                ((Object[]) yqVar.c)[i2] = ojh.c;
            }
        }
        Object l = l(t06Var);
        if (z) {
            int[] iArr = (int[]) yqVar.d;
            int i3 = yqVar.b;
            if (iArr[i3] != -2) {
                int i4 = i3 + 1;
                yqVar.b = i4;
                Object[] objArr = (Object[]) yqVar.c;
                if (i4 == objArr.length) {
                    int i5 = i4 << 1;
                    yqVar.c = Arrays.copyOf(objArr, i5);
                    iArr = Arrays.copyOf((int[]) yqVar.d, i5);
                    yqVar.d = iArr;
                }
            }
            int i6 = yqVar.b;
            ((Object[]) yqVar.c)[i6] = l;
            iArr[i6] = -2;
        }
        return l;
    }

    public final Object l(t06 t06Var) {
        t06Var.getClass();
        try {
            return t06Var.c(this);
        } catch (wj7 e2) {
            String message = e2.getMessage();
            message.getClass();
            if (zfb.f(0, 2, message, "at path") >= 0) {
                throw e2;
            }
            String message2 = e2.getMessage();
            String n = ((yq) ((mo6) this.d).c).n();
            throw new wj7(e2.a, message2 + " at path: " + n, e2);
        }
    }

    public final String m() {
        return ((mo6) this.d).k();
    }

    public final String n(hca hcaVar, int i) {
        hcaVar.getClass();
        return m();
    }

    public final void o(hca hcaVar) {
        mo6 mo6Var = (mo6) this.d;
        hcaVar.getClass();
        if (!mo6Var.F()) {
            mo6Var.i(((ncg) this.c).b);
            yq yqVar = (yq) mo6Var.c;
            int i = yqVar.b;
            int[] iArr = (int[]) yqVar.d;
            if (iArr[i] == -2) {
                iArr[i] = -1;
                i--;
                yqVar.b = i;
            }
            if (i != -1) {
                yqVar.b = i - 1;
                return;
            }
            return;
        }
        v1i.a(mo6Var, "");
        throw null;
    }

    @Override
    public final void onSuccess(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nti.onSuccess(java.lang.Object):void");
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
                a7i.q(z);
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
        Iterator it = ((lf9) this.d).iterator();
        while (it.hasNext()) {
            ja6 ja6Var = (ja6) it.next();
            fArr[((Integer) ja6Var.a).intValue()] = ja6Var.c();
        }
        ((om1) this.c).run();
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
            a7i.q(z);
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
        int b = o3h.b(this.a, 1 << i, z);
        this.a = b;
        int numberOfLeadingZeros2 = 31 - Integer.numberOfLeadingZeros(b);
        if (numberOfLeadingZeros != numberOfLeadingZeros2) {
            ((lf9) this.d).c(Integer.valueOf(numberOfLeadingZeros2), z2);
        }
    }

    public final synchronized Task u(joi joiVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Queueing ".concat(joiVar.toString()));
        }
        if (!((ski) this.d).a(joiVar)) {
            ski skiVar = new ski(this);
            this.d = skiVar;
            skiVar.a(joiVar);
        }
        return joiVar.b.getTask();
    }

    public nti(c06 c06Var, ncg ncgVar, mo6 mo6Var, hca hcaVar) {
        hcaVar.getClass();
        this.b = c06Var;
        this.c = ncgVar;
        this.d = mo6Var;
        this.a = -1;
    }

    public nti(Context context) {
        this.b = context;
        this.a = -1;
    }
}
