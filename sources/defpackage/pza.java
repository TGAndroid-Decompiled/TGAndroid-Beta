package defpackage;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import java.util.ArrayList;
public final class pza {
    public static final pv3 o = new pv3((byte) 1);
    public static final pv3 p = new pv3((byte) 2);
    public static final pv3 q = new pv3((byte) 3);
    public static final pv3 r = new pv3((byte) 4);
    public static final pv3 s = new pv3((byte) 5);
    public static final pv3 t = new pv3((byte) 6);
    public static final pv3 u = new pv3((byte) 7);
    public static final pv3 v = new pv3((byte) 0);
    public float a;
    public float b;
    public boolean c;
    public final Object d;
    public final to4 e;
    public boolean f;
    public float g;
    public float h;
    public long i;
    public float j;
    public final ArrayList k;
    public final ArrayList l;
    public qza m;
    public float n;

    public pza(Object obj, to4 to4Var, int i) {
        this.a = 0.0f;
        this.b = Float.MAX_VALUE;
        this.c = false;
        this.f = false;
        this.g = Float.MAX_VALUE;
        this.h = -3.4028235E38f;
        this.i = 0L;
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.d = obj;
        this.e = to4Var;
        if (to4Var != s && to4Var != t && to4Var != u) {
            if (to4Var == v) {
                this.j = 0.00390625f;
                return;
            } else if (to4Var != q && to4Var != r) {
                this.j = 1.0f;
                return;
            } else {
                this.j = 0.00390625f;
                return;
            }
        }
        this.j = 0.1f;
    }

    public final void a(qv3 qv3Var) {
        ArrayList arrayList = this.k;
        if (!arrayList.contains(qv3Var)) {
            arrayList.add(qv3Var);
        }
    }

    public final void b(rv3 rv3Var) {
        if (!this.f) {
            ArrayList arrayList = this.l;
            if (!arrayList.contains(rv3Var)) {
                arrayList.add(rv3Var);
                return;
            }
            return;
        }
        rfc.g("Error: Update listeners must be added beforethe animation.");
    }

    public final void c(float f) {
        if (this.f) {
            this.n = f;
            return;
        }
        qza qzaVar = this.m;
        if (qzaVar == null) {
            qzaVar = new qza(f);
            this.m = qzaVar;
        }
        qzaVar.i = f;
        h();
    }

    public final void d() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            if (this.f) {
                e(true);
                return;
            }
            return;
        }
        throw new AndroidRuntimeException("Animations may only be canceled on the main thread");
    }

    public final void e(boolean z) {
        ArrayList arrayList;
        int i = 0;
        this.f = false;
        ThreadLocal threadLocal = po.f;
        if (threadLocal.get() == null) {
            threadLocal.set(new po());
        }
        po poVar = (po) threadLocal.get();
        poVar.a.remove(this);
        ArrayList arrayList2 = poVar.b;
        int indexOf = arrayList2.indexOf(this);
        if (indexOf >= 0) {
            arrayList2.set(indexOf, null);
            poVar.e = true;
        }
        this.i = 0L;
        this.c = false;
        while (true) {
            arrayList = this.k;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((qv3) arrayList.get(i)).a(this, z, this.b, this.a);
            }
            i++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public final void f(float f) {
        if (f > 0.0f) {
            this.j = f;
        } else {
            ji6.j("Minimum visible change must be positive.");
        }
    }

    public final void g(float f) {
        ArrayList arrayList;
        this.e.b(this.d, f);
        int i = 0;
        while (true) {
            arrayList = this.l;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((rv3) arrayList.get(i)).a(this, this.b, this.a);
            }
            i++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public final void h() {
        qza qzaVar = this.m;
        if (qzaVar != null) {
            double d = (float) qzaVar.i;
            if (d <= this.g) {
                if (d >= this.h) {
                    double abs = Math.abs(this.j * 0.75f);
                    qzaVar.d = abs;
                    qzaVar.e = abs * 62.5d;
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        boolean z = this.f;
                        if (!z && !z) {
                            this.f = true;
                            if (!this.c) {
                                this.b = this.e.a(this.d);
                            }
                            float f = this.b;
                            if (f <= this.g && f >= this.h) {
                                ThreadLocal threadLocal = po.f;
                                if (threadLocal.get() == null) {
                                    threadLocal.set(new po());
                                }
                                po poVar = (po) threadLocal.get();
                                ArrayList arrayList = poVar.b;
                                if (arrayList.size() == 0) {
                                    y37 y37Var = poVar.d;
                                    if (y37Var == null) {
                                        y37Var = new y37(poVar.c);
                                        poVar.d = y37Var;
                                    }
                                    ((Choreographer) y37Var.c).postFrameCallback((oo) y37Var.d);
                                }
                                if (!arrayList.contains(this)) {
                                    arrayList.add(this);
                                    return;
                                }
                                return;
                            }
                            ji6.j("Starting value need to be in between min value and max value");
                            return;
                        }
                        return;
                    }
                    throw new AndroidRuntimeException("Animations may only be started on the main thread");
                }
                rfc.g("Final position of the spring cannot be less than the min value.");
                return;
            }
            rfc.g("Final position of the spring cannot be greater than the max value.");
            return;
        }
        rfc.g("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
    }

    public pza(Object obj, to4 to4Var, float f) {
        this(obj, to4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
        this.m = new qza(f);
    }

    public pza(vo4 vo4Var) {
        this.a = 0.0f;
        this.b = Float.MAX_VALUE;
        this.c = false;
        this.f = false;
        this.g = Float.MAX_VALUE;
        this.h = -3.4028235E38f;
        this.i = 0L;
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.d = null;
        this.e = new sn(vo4Var, (byte) 1);
        this.j = 1.0f;
        this.m = null;
        this.n = Float.MAX_VALUE;
    }

    public pza(Object obj, to4 to4Var) {
        this(obj, to4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
    }
}
