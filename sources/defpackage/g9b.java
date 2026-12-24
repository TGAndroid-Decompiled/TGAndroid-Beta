package defpackage;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import java.util.ArrayList;
public final class g9b {
    public static final kz3 o = new kz3((byte) 1);
    public static final kz3 p = new kz3((byte) 2);
    public static final kz3 q = new kz3((byte) 3);
    public static final kz3 r = new kz3((byte) 4);
    public static final kz3 s = new kz3((byte) 5);
    public static final kz3 t = new kz3((byte) 6);
    public static final kz3 u = new kz3((byte) 7);
    public static final kz3 v = new kz3((byte) 0);
    public float a;
    public float b;
    public boolean c;
    public final Object d;
    public final rt4 e;
    public boolean f;
    public float g;
    public float h;
    public long i;
    public float j;
    public final ArrayList k;
    public final ArrayList l;
    public h9b m;
    public float n;

    public g9b(Object obj, rt4 rt4Var, int i) {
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
        this.e = rt4Var;
        if (rt4Var != s && rt4Var != t && rt4Var != u) {
            if (rt4Var == v) {
                this.j = 0.00390625f;
                return;
            } else if (rt4Var != q && rt4Var != r) {
                this.j = 1.0f;
                return;
            } else {
                this.j = 0.00390625f;
                return;
            }
        }
        this.j = 0.1f;
    }

    public final void a(lz3 lz3Var) {
        ArrayList arrayList = this.k;
        if (!arrayList.contains(lz3Var)) {
            arrayList.add(lz3Var);
        }
    }

    public final void b(mz3 mz3Var) {
        if (!this.f) {
            ArrayList arrayList = this.l;
            if (!arrayList.contains(mz3Var)) {
                arrayList.add(mz3Var);
                return;
            }
            return;
        }
        yid.d("Error: Update listeners must be added beforethe animation.");
    }

    public final void c(float f) {
        if (this.f) {
            this.n = f;
            return;
        }
        h9b h9bVar = this.m;
        if (h9bVar == null) {
            h9bVar = new h9b(f);
            this.m = h9bVar;
        }
        h9bVar.i = f;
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
        ThreadLocal threadLocal = qp.f;
        if (threadLocal.get() == null) {
            threadLocal.set(new qp());
        }
        qp qpVar = (qp) threadLocal.get();
        qpVar.a.remove(this);
        ArrayList arrayList2 = qpVar.b;
        int indexOf = arrayList2.indexOf(this);
        if (indexOf >= 0) {
            arrayList2.set(indexOf, null);
            qpVar.e = true;
        }
        this.i = 0L;
        this.c = false;
        while (true) {
            arrayList = this.k;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((lz3) arrayList.get(i)).a(this, z, this.b, this.a);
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
            wo6.j("Minimum visible change must be positive.");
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
                ((mz3) arrayList.get(i)).a(this, this.b, this.a);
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
        h9b h9bVar = this.m;
        if (h9bVar != null) {
            double d = (float) h9bVar.i;
            if (d <= this.g) {
                if (d >= this.h) {
                    double abs = Math.abs(this.j * 0.75f);
                    h9bVar.d = abs;
                    h9bVar.e = abs * 62.5d;
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        boolean z = this.f;
                        if (!z && !z) {
                            this.f = true;
                            if (!this.c) {
                                this.b = this.e.a(this.d);
                            }
                            float f = this.b;
                            if (f <= this.g && f >= this.h) {
                                ThreadLocal threadLocal = qp.f;
                                if (threadLocal.get() == null) {
                                    threadLocal.set(new qp());
                                }
                                qp qpVar = (qp) threadLocal.get();
                                ArrayList arrayList = qpVar.b;
                                if (arrayList.size() == 0) {
                                    bb7 bb7Var = qpVar.d;
                                    if (bb7Var == null) {
                                        bb7Var = new bb7(qpVar.c);
                                        qpVar.d = bb7Var;
                                    }
                                    ((Choreographer) bb7Var.c).postFrameCallback((pp) bb7Var.d);
                                }
                                if (!arrayList.contains(this)) {
                                    arrayList.add(this);
                                    return;
                                }
                                return;
                            }
                            wo6.j("Starting value need to be in between min value and max value");
                            return;
                        }
                        return;
                    }
                    throw new AndroidRuntimeException("Animations may only be started on the main thread");
                }
                yid.d("Final position of the spring cannot be less than the min value.");
                return;
            }
            yid.d("Final position of the spring cannot be greater than the max value.");
            return;
        }
        yid.d("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
    }

    public g9b(Object obj, rt4 rt4Var, float f) {
        this(obj, rt4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
        this.m = new h9b(f);
    }

    public g9b(tt4 tt4Var) {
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
        this.e = new uo(tt4Var, (byte) 1);
        this.j = 1.0f;
        this.m = null;
        this.n = Float.MAX_VALUE;
    }

    public g9b(Object obj, rt4 rt4Var) {
        this(obj, rt4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
    }
}
