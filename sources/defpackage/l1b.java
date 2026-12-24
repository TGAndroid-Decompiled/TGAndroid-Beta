package defpackage;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import java.util.ArrayList;
public final class l1b {
    public static final qv3 o = new qv3((byte) 1);
    public static final qv3 p = new qv3((byte) 2);
    public static final qv3 q = new qv3((byte) 3);
    public static final qv3 r = new qv3((byte) 4);
    public static final qv3 s = new qv3((byte) 5);
    public static final qv3 t = new qv3((byte) 6);
    public static final qv3 u = new qv3((byte) 7);
    public static final qv3 v = new qv3((byte) 0);
    public float a;
    public float b;
    public boolean c;
    public final Object d;
    public final ro4 e;
    public boolean f;
    public float g;
    public float h;
    public long i;
    public float j;
    public final ArrayList k;
    public final ArrayList l;
    public m1b m;
    public float n;

    public l1b(Object obj, ro4 ro4Var, int i) {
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
        this.e = ro4Var;
        if (ro4Var != s && ro4Var != t && ro4Var != u) {
            if (ro4Var == v) {
                this.j = 0.00390625f;
                return;
            } else if (ro4Var != q && ro4Var != r) {
                this.j = 1.0f;
                return;
            } else {
                this.j = 0.00390625f;
                return;
            }
        }
        this.j = 0.1f;
    }

    public final void a(rv3 rv3Var) {
        ArrayList arrayList = this.k;
        if (!arrayList.contains(rv3Var)) {
            arrayList.add(rv3Var);
        }
    }

    public final void b(sv3 sv3Var) {
        if (!this.f) {
            ArrayList arrayList = this.l;
            if (!arrayList.contains(sv3Var)) {
                arrayList.add(sv3Var);
                return;
            }
            return;
        }
        gic.g("Error: Update listeners must be added beforethe animation.");
    }

    public final void c(float f) {
        if (this.f) {
            this.n = f;
            return;
        }
        m1b m1bVar = this.m;
        if (m1bVar == null) {
            m1bVar = new m1b(f);
            this.m = m1bVar;
        }
        m1bVar.i = f;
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
                ((rv3) arrayList.get(i)).a(this, z, this.b, this.a);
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
            vi6.i("Minimum visible change must be positive.");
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
                ((sv3) arrayList.get(i)).a(this, this.b, this.a);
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
        m1b m1bVar = this.m;
        if (m1bVar != null) {
            double d = (float) m1bVar.i;
            if (d <= this.g) {
                if (d >= this.h) {
                    double abs = Math.abs(this.j * 0.75f);
                    m1bVar.d = abs;
                    m1bVar.e = abs * 62.5d;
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
                                    b57 b57Var = poVar.d;
                                    if (b57Var == null) {
                                        b57Var = new b57(poVar.c);
                                        poVar.d = b57Var;
                                    }
                                    ((Choreographer) b57Var.c).postFrameCallback((oo) b57Var.d);
                                }
                                if (!arrayList.contains(this)) {
                                    arrayList.add(this);
                                    return;
                                }
                                return;
                            }
                            vi6.i("Starting value need to be in between min value and max value");
                            return;
                        }
                        return;
                    }
                    throw new AndroidRuntimeException("Animations may only be started on the main thread");
                }
                gic.g("Final position of the spring cannot be less than the min value.");
                return;
            }
            gic.g("Final position of the spring cannot be greater than the max value.");
            return;
        }
        gic.g("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
    }

    public l1b(Object obj, ro4 ro4Var, float f) {
        this(obj, ro4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
        this.m = new m1b(f);
    }

    public l1b(to4 to4Var) {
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
        this.e = new sn(to4Var, (byte) 1);
        this.j = 1.0f;
        this.m = null;
        this.n = Float.MAX_VALUE;
    }

    public l1b(Object obj, ro4 ro4Var) {
        this(obj, ro4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
    }
}
