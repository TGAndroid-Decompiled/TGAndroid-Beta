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
public final class bsh implements hs9, OnSuccessListener {
    public static bsh e;
    public int a;
    public Object b;
    public Object c;
    public Object d;

    public bsh(byte b) {
        switch (b) {
            case 5:
                hp hpVar = new hp(true, true, true);
                this.d = hpVar;
                Paint paint = new Paint(1);
                hpVar.w(an.M(13.0f));
                hpVar.u(-1);
                hpVar.x(an.o());
                paint.setColor(gr2.p(-16777216, 58));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                this.b = spannableStringBuilder;
                spannableStringBuilder.append((CharSequence) " ").setSpan(new tl3(an.M(1.0f)), 0, 1, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                this.c = spannableStringBuilder2;
                spannableStringBuilder2.append((CharSequence) " ").setSpan(new tl3(an.M(1.0f)), 0, 1, 0);
                return;
            default:
                this.b = new Object();
                this.c = null;
                this.d = null;
                this.a = 0;
                return;
        }
    }

    public static synchronized bsh t(Context context) {
        bsh bshVar;
        synchronized (bsh.class) {
            bsh bshVar2 = e;
            bshVar = bshVar2;
            if (bshVar2 == null) {
                ScheduledExecutorService unconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new f68("MessengerIpcClient")));
                ?? obj = new Object();
                obj.d = new ejh(obj);
                obj.a = 1;
                obj.c = unconfigurableScheduledExecutorService;
                obj.b = context.getApplicationContext();
                e = obj;
                bshVar = obj;
            }
        }
        return bshVar;
    }

    @Override
    public final void a() {
        q();
    }

    public final bsh b(xqa xqaVar) {
        byte b;
        xqaVar.getClass();
        j96 j96Var = (j96) this.b;
        taf b2 = obh.b(j96Var, xqaVar);
        wx6 wx6Var = (wx6) this.d;
        jr jrVar = (jr) wx6Var.c;
        int i = jrVar.b + 1;
        jrVar.b = i;
        Object[] objArr = (Object[]) jrVar.c;
        if (i == objArr.length) {
            int i2 = i << 1;
            jrVar.c = Arrays.copyOf(objArr, i2);
            jrVar.d = Arrays.copyOf((int[]) jrVar.d, i2);
        }
        ((Object[]) jrVar.c)[i] = xqaVar;
        wx6Var.h(b2.a);
        String str = (String) wx6Var.f;
        int i3 = wx6Var.b;
        while (true) {
            int u = wx6Var.u(i3);
            b = 10;
            if (u != -1) {
                char charAt = str.charAt(u);
                if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                    wx6Var.b = u;
                    b = mxf.a(charAt);
                    break;
                }
                i3 = u + 1;
            } else {
                wx6Var.b = u;
                break;
            }
        }
        if (b != 4) {
            int ordinal = b2.ordinal();
            if (ordinal != 1 && ordinal != 2 && ordinal != 3) {
                if (((taf) this.c) == b2) {
                    return this;
                }
                return new bsh(j96Var, b2, wx6Var, xqaVar);
            }
            return new bsh(j96Var, b2, wx6Var, xqaVar);
        }
        wx6.m(wx6Var, "Unexpected leading comma", 0, 6);
        throw null;
    }

    public final int c(xqa xqaVar) {
        Object obj;
        boolean z;
        j96 j96Var = (j96) this.b;
        wx6 wx6Var = (wx6) this.d;
        xqaVar.getClass();
        taf tafVar = (taf) this.c;
        int ordinal = tafVar.ordinal();
        boolean z2 = false;
        int i = -1;
        if (ordinal != 0) {
            if (ordinal != 2) {
                boolean z3 = wx6Var.z();
                if (wx6Var.e()) {
                    int i2 = this.a;
                    if (i2 != -1 && !z3) {
                        wx6.m(wx6Var, "Expected end of the array or comma", 0, 6);
                        throw null;
                    }
                    i = i2 + 1;
                    this.a = i;
                } else if (z3) {
                    ezg.a(wx6Var, "array");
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
                        z2 = wx6Var.z();
                    }
                } else {
                    wx6Var.h(':');
                }
                if (wx6Var.e()) {
                    if (z) {
                        int i4 = this.a;
                        int i5 = wx6Var.b;
                        if (i4 == -1) {
                            if (z2) {
                                wx6.m(wx6Var, "Unexpected leading comma", i5, 4);
                                throw null;
                            }
                        } else if (!z2) {
                            wx6.m(wx6Var, "Expected comma after the key-value pair", i5, 4);
                            throw null;
                        }
                    }
                    i = this.a + 1;
                    this.a = i;
                } else if (z2) {
                    ezg.a(wx6Var, "object");
                    throw null;
                }
            }
        } else {
            boolean z4 = wx6Var.z();
            if (wx6Var.e()) {
                String g = wx6Var.g();
                wx6Var.h(':');
                xqaVar.getClass();
                g.getClass();
                qmf.a(j96Var, xqaVar);
                int d = xqaVar.d(g);
                if (d != -3) {
                    i = d;
                } else {
                    bl3 bl3Var = j96Var.c;
                    i73 i73Var = new i73(xqaVar, j96Var, (byte) 2);
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) bl3Var.b;
                    Map map = (Map) concurrentHashMap.get(xqaVar);
                    vqh vqhVar = qmf.a;
                    if (map != null) {
                        obj = map.get(vqhVar);
                    } else {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = null;
                    }
                    if (obj == null) {
                        obj = i73Var.invoke();
                        Object obj2 = concurrentHashMap.get(xqaVar);
                        if (obj2 == null) {
                            obj2 = new ConcurrentHashMap(2);
                            concurrentHashMap.put(xqaVar, obj2);
                        }
                        ((Map) obj2).put(vqhVar, obj);
                    }
                    Integer num = (Integer) ((Map) obj).get(g);
                    if (num != null) {
                        i = num.intValue();
                    } else {
                        i = -3;
                    }
                }
                if (i == -3) {
                    String obj3 = ((String) wx6Var.f).subSequence(0, wx6Var.b).toString();
                    obj3.getClass();
                    wx6Var.l(obj3.lastIndexOf(g, obj3.length() - 1), "Encountered an unknown key '" + g + '\'', "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                    throw null;
                }
            } else if (z4) {
                ezg.a(wx6Var, "object");
                throw null;
            }
        }
        if (tafVar != taf.e) {
            jr jrVar = (jr) wx6Var.c;
            ((int[]) jrVar.d)[jrVar.b] = i;
        }
        return i;
    }

    public final int d() {
        wx6 wx6Var = (wx6) this.d;
        long i = wx6Var.i();
        int i2 = (int) i;
        if (i == i2) {
            return i2;
        }
        wx6.m(wx6Var, "Failed to parse int for input '" + i + '\'', 0, 6);
        throw null;
    }

    public final int e(xqa xqaVar, int i) {
        xqaVar.getClass();
        return d();
    }

    public final long f() {
        return ((wx6) this.d).i();
    }

    @Override
    public final void g(is9 is9Var) {
        q();
    }

    public final long h(xqa xqaVar, int i) {
        xqaVar.getClass();
        return f();
    }

    public final boolean i() {
        boolean z;
        wx6 wx6Var = (wx6) this.d;
        int u = wx6Var.u(wx6Var.y());
        String str = (String) wx6Var.f;
        int length = str.length() - u;
        if (length >= 4 && u != -1) {
            int i = 0;
            while (true) {
                if (i < 4) {
                    if ("null".charAt(i) != str.charAt(u + i)) {
                        break;
                    }
                    i++;
                } else if (length <= 4 || mxf.a(str.charAt(u + 4)) != 0) {
                    wx6Var.b = u + 4;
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

    public final Object j(xqa xqaVar, int i, aa6 aa6Var, Object obj) {
        xqaVar.getClass();
        aa6Var.getClass();
        if (!aa6Var.d().c() && !i()) {
            return null;
        }
        return l(aa6Var);
    }

    public final Object k(xqa xqaVar, int i, aa6 aa6Var, Object obj) {
        boolean z;
        jr jrVar = (jr) ((wx6) this.d).c;
        xqaVar.getClass();
        aa6Var.getClass();
        if (((taf) this.c) == taf.e && (i & 1) == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int i2 = jrVar.b;
            if (((int[]) jrVar.d)[i2] == -2) {
                ((Object[]) jrVar.c)[i2] = yhg.b;
            }
        }
        Object l = l(aa6Var);
        if (z) {
            int[] iArr = (int[]) jrVar.d;
            int i3 = jrVar.b;
            if (iArr[i3] != -2) {
                int i4 = i3 + 1;
                jrVar.b = i4;
                Object[] objArr = (Object[]) jrVar.c;
                if (i4 == objArr.length) {
                    int i5 = i4 << 1;
                    jrVar.c = Arrays.copyOf(objArr, i5);
                    iArr = Arrays.copyOf((int[]) jrVar.d, i5);
                    jrVar.d = iArr;
                }
            }
            int i6 = jrVar.b;
            ((Object[]) jrVar.c)[i6] = l;
            iArr[i6] = -2;
        }
        return l;
    }

    public final Object l(aa6 aa6Var) {
        aa6Var.getClass();
        try {
            return aa6Var.c(this);
        } catch (au7 e2) {
            String message = e2.getMessage();
            message.getClass();
            if (wwb.f(0, 2, message, "at path") >= 0) {
                throw e2;
            }
            String message2 = e2.getMessage();
            String n = ((jr) ((wx6) this.d).c).n();
            throw new au7(e2.a, message2 + " at path: " + n, e2);
        }
    }

    public final String m() {
        return ((wx6) this.d).j();
    }

    public final String n(xqa xqaVar, int i) {
        xqaVar.getClass();
        return m();
    }

    public final void o(xqa xqaVar) {
        wx6 wx6Var = (wx6) this.d;
        xqaVar.getClass();
        if (!wx6Var.z()) {
            wx6Var.h(((taf) this.c).b);
            jr jrVar = (jr) wx6Var.c;
            int i = jrVar.b;
            int[] iArr = (int[]) jrVar.d;
            if (iArr[i] == -2) {
                iArr[i] = -1;
                i--;
                jrVar.b = i;
            }
            if (i != -1) {
                jrVar.b = i - 1;
                return;
            }
            return;
        }
        ezg.a(wx6Var, "");
        throw null;
    }

    @Override
    public final void onSuccess(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bsh.onSuccess(java.lang.Object):void");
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
                i4h.q(z);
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
        Iterator it = ((is9) this.d).iterator();
        while (it.hasNext()) {
            yj6 yj6Var = (yj6) it.next();
            fArr[((Integer) yj6Var.a).intValue()] = yj6Var.c();
        }
        ((ro1) this.c).run();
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
            i4h.q(z);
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
        int b = e1g.b(this.a, 1 << i, z);
        this.a = b;
        int numberOfLeadingZeros2 = 31 - Integer.numberOfLeadingZeros(b);
        if (numberOfLeadingZeros != numberOfLeadingZeros2) {
            ((is9) this.d).c(Integer.valueOf(numberOfLeadingZeros2), z2);
        }
    }

    public final synchronized Task u(wmh wmhVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Queueing ".concat(wmhVar.toString()));
        }
        if (!((ejh) this.d).a(wmhVar)) {
            ejh ejhVar = new ejh(this);
            this.d = ejhVar;
            ejhVar.a(wmhVar);
        }
        return wmhVar.b.getTask();
    }

    public bsh(j96 j96Var, taf tafVar, wx6 wx6Var, xqa xqaVar) {
        xqaVar.getClass();
        this.b = j96Var;
        this.c = tafVar;
        this.d = wx6Var;
        this.a = -1;
    }

    public bsh(Context context) {
        this.b = context;
        this.a = -1;
    }
}
