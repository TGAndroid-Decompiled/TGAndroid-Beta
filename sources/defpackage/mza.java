package defpackage;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import java.util.ArrayList;
public final class mza {
    public static final ov3 o = new ov3((byte) 1);
    public static final ov3 p = new ov3((byte) 2);
    public static final ov3 q = new ov3((byte) 3);
    public static final ov3 r = new ov3((byte) 4);
    public static final ov3 s = new ov3((byte) 5);
    public static final ov3 t = new ov3((byte) 6);
    public static final ov3 u = new ov3((byte) 7);
    public static final ov3 v = new ov3((byte) 0);
    public float a;
    public float b;
    public boolean c;
    public final Object d;
    public final so4 e;
    public boolean f;
    public float g;
    public float h;
    public long i;
    public float j;
    public final ArrayList k;
    public final ArrayList l;
    public nza m;
    public float n;

    public mza(Object obj, so4 so4Var, int i) {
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
        this.e = so4Var;
        if (so4Var != s && so4Var != t && so4Var != u) {
            if (so4Var == v) {
                this.j = 0.00390625f;
                return;
            } else if (so4Var != q && so4Var != r) {
                this.j = 1.0f;
                return;
            } else {
                this.j = 0.00390625f;
                return;
            }
        }
        this.j = 0.1f;
    }

    public final void a(pv3 pv3Var) {
        ArrayList arrayList = this.k;
        if (!arrayList.contains(pv3Var)) {
            arrayList.add(pv3Var);
        }
    }

    public final void b(qv3 qv3Var) {
        if (!this.f) {
            ArrayList arrayList = this.l;
            if (!arrayList.contains(qv3Var)) {
                arrayList.add(qv3Var);
                return;
            }
            return;
        }
        nfc.g("Error: Update listeners must be added beforethe animation.");
    }

    public final void c(float f) {
        if (this.f) {
            this.n = f;
            return;
        }
        nza nzaVar = this.m;
        if (nzaVar == null) {
            nzaVar = new nza(f);
            this.m = nzaVar;
        }
        nzaVar.i = f;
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
                ((pv3) arrayList.get(i)).a(this, z, this.b, this.a);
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
            gi6.j("Minimum visible change must be positive.");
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
                ((qv3) arrayList.get(i)).a(this, this.b, this.a);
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
        nza nzaVar = this.m;
        if (nzaVar != null) {
            double d = (float) nzaVar.i;
            if (d <= this.g) {
                if (d >= this.h) {
                    double abs = Math.abs(this.j * 0.75f);
                    nzaVar.d = abs;
                    nzaVar.e = abs * 62.5d;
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
                                    v37 v37Var = poVar.d;
                                    if (v37Var == null) {
                                        v37Var = new v37(poVar.c);
                                        poVar.d = v37Var;
                                    }
                                    ((Choreographer) v37Var.c).postFrameCallback((oo) v37Var.d);
                                }
                                if (!arrayList.contains(this)) {
                                    arrayList.add(this);
                                    return;
                                }
                                return;
                            }
                            gi6.j("Starting value need to be in between min value and max value");
                            return;
                        }
                        return;
                    }
                    throw new AndroidRuntimeException("Animations may only be started on the main thread");
                }
                nfc.g("Final position of the spring cannot be less than the min value.");
                return;
            }
            nfc.g("Final position of the spring cannot be greater than the max value.");
            return;
        }
        nfc.g("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
    }

    public mza(Object obj, so4 so4Var, float f) {
        this(obj, so4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
        this.m = new nza(f);
    }

    public mza(uo4 uo4Var) {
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
        this.e = new sn(uo4Var, (byte) 1);
        this.j = 1.0f;
        this.m = null;
        this.n = Float.MAX_VALUE;
    }

    public mza(Object obj, so4 so4Var) {
        this(obj, so4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
    }
}
