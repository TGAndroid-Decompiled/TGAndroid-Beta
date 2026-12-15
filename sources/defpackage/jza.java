package defpackage;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import java.util.ArrayList;
public final class jza {
    public static final mv3 o = new mv3((byte) 1);
    public static final mv3 p = new mv3((byte) 2);
    public static final mv3 q = new mv3((byte) 3);
    public static final mv3 r = new mv3((byte) 4);
    public static final mv3 s = new mv3((byte) 5);
    public static final mv3 t = new mv3((byte) 6);
    public static final mv3 u = new mv3((byte) 7);
    public static final mv3 v = new mv3((byte) 0);
    public float a;
    public float b;
    public boolean c;
    public final Object d;
    public final qo4 e;
    public boolean f;
    public float g;
    public float h;
    public long i;
    public float j;
    public final ArrayList k;
    public final ArrayList l;
    public kza m;
    public float n;

    public jza(Object obj, qo4 qo4Var, int i) {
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
        this.e = qo4Var;
        if (qo4Var != s && qo4Var != t && qo4Var != u) {
            if (qo4Var == v) {
                this.j = 0.00390625f;
                return;
            } else if (qo4Var != q && qo4Var != r) {
                this.j = 1.0f;
                return;
            } else {
                this.j = 0.00390625f;
                return;
            }
        }
        this.j = 0.1f;
    }

    public final void a(nv3 nv3Var) {
        ArrayList arrayList = this.k;
        if (!arrayList.contains(nv3Var)) {
            arrayList.add(nv3Var);
        }
    }

    public final void b(ov3 ov3Var) {
        if (!this.f) {
            ArrayList arrayList = this.l;
            if (!arrayList.contains(ov3Var)) {
                arrayList.add(ov3Var);
                return;
            }
            return;
        }
        gfc.g("Error: Update listeners must be added beforethe animation.");
    }

    public final void c(float f) {
        if (this.f) {
            this.n = f;
            return;
        }
        kza kzaVar = this.m;
        if (kzaVar == null) {
            kzaVar = new kza(f);
            this.m = kzaVar;
        }
        kzaVar.i = f;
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
                ((nv3) arrayList.get(i)).a(this, z, this.b, this.a);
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
            ei6.j("Minimum visible change must be positive.");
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
                ((ov3) arrayList.get(i)).a(this, this.b, this.a);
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
        kza kzaVar = this.m;
        if (kzaVar != null) {
            double d = (float) kzaVar.i;
            if (d <= this.g) {
                if (d >= this.h) {
                    double abs = Math.abs(this.j * 0.75f);
                    kzaVar.d = abs;
                    kzaVar.e = abs * 62.5d;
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
                                    s37 s37Var = poVar.d;
                                    if (s37Var == null) {
                                        s37Var = new s37(poVar.c);
                                        poVar.d = s37Var;
                                    }
                                    ((Choreographer) s37Var.c).postFrameCallback((oo) s37Var.d);
                                }
                                if (!arrayList.contains(this)) {
                                    arrayList.add(this);
                                    return;
                                }
                                return;
                            }
                            ei6.j("Starting value need to be in between min value and max value");
                            return;
                        }
                        return;
                    }
                    throw new AndroidRuntimeException("Animations may only be started on the main thread");
                }
                gfc.g("Final position of the spring cannot be less than the min value.");
                return;
            }
            gfc.g("Final position of the spring cannot be greater than the max value.");
            return;
        }
        gfc.g("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
    }

    public jza(Object obj, qo4 qo4Var, float f) {
        this(obj, qo4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
        this.m = new kza(f);
    }

    public jza(so4 so4Var) {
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
        this.e = new sn(so4Var, (byte) 1);
        this.j = 1.0f;
        this.m = null;
        this.n = Float.MAX_VALUE;
    }

    public jza(Object obj, qo4 qo4Var) {
        this(obj, qo4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
    }
}
