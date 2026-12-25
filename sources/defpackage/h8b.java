package defpackage;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import java.util.ArrayList;
public final class h8b {
    public static final iz3 o = new iz3((byte) 1);
    public static final iz3 p = new iz3((byte) 2);
    public static final iz3 q = new iz3((byte) 3);
    public static final iz3 r = new iz3((byte) 4);
    public static final iz3 s = new iz3((byte) 5);
    public static final iz3 t = new iz3((byte) 6);
    public static final iz3 u = new iz3((byte) 7);
    public static final iz3 v = new iz3((byte) 0);
    public float a;
    public float b;
    public boolean c;
    public final Object d;
    public final pt4 e;
    public boolean f;
    public float g;
    public float h;
    public long i;
    public float j;
    public final ArrayList k;
    public final ArrayList l;
    public i8b m;
    public float n;

    public h8b(Object obj, pt4 pt4Var, int i) {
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
        this.e = pt4Var;
        if (pt4Var != s && pt4Var != t && pt4Var != u) {
            if (pt4Var == v) {
                this.j = 0.00390625f;
                return;
            } else if (pt4Var != q && pt4Var != r) {
                this.j = 1.0f;
                return;
            } else {
                this.j = 0.00390625f;
                return;
            }
        }
        this.j = 0.1f;
    }

    public final void a(jz3 jz3Var) {
        ArrayList arrayList = this.k;
        if (!arrayList.contains(jz3Var)) {
            arrayList.add(jz3Var);
        }
    }

    public final void b(kz3 kz3Var) {
        if (!this.f) {
            ArrayList arrayList = this.l;
            if (!arrayList.contains(kz3Var)) {
                arrayList.add(kz3Var);
                return;
            }
            return;
        }
        bid.c("Error: Update listeners must be added beforethe animation.");
    }

    public final void c(float f) {
        if (this.f) {
            this.n = f;
            return;
        }
        i8b i8bVar = this.m;
        if (i8bVar == null) {
            i8bVar = new i8b(f);
            this.m = i8bVar;
        }
        i8bVar.i = f;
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
                ((jz3) arrayList.get(i)).a(this, z, this.b, this.a);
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
            to6.k("Minimum visible change must be positive.");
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
                ((kz3) arrayList.get(i)).a(this, this.b, this.a);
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
        i8b i8bVar = this.m;
        if (i8bVar != null) {
            double d = (float) i8bVar.i;
            if (d <= this.g) {
                if (d >= this.h) {
                    double abs = Math.abs(this.j * 0.75f);
                    i8bVar.d = abs;
                    i8bVar.e = abs * 62.5d;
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
                                    ma7 ma7Var = qpVar.d;
                                    if (ma7Var == null) {
                                        ma7Var = new ma7(qpVar.c);
                                        qpVar.d = ma7Var;
                                    }
                                    ((Choreographer) ma7Var.c).postFrameCallback((pp) ma7Var.d);
                                }
                                if (!arrayList.contains(this)) {
                                    arrayList.add(this);
                                    return;
                                }
                                return;
                            }
                            to6.k("Starting value need to be in between min value and max value");
                            return;
                        }
                        return;
                    }
                    throw new AndroidRuntimeException("Animations may only be started on the main thread");
                }
                bid.c("Final position of the spring cannot be less than the min value.");
                return;
            }
            bid.c("Final position of the spring cannot be greater than the max value.");
            return;
        }
        bid.c("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
    }

    public h8b(Object obj, pt4 pt4Var, float f) {
        this(obj, pt4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
        this.m = new i8b(f);
    }

    public h8b(rt4 rt4Var) {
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
        this.e = new uo(rt4Var, (byte) 1);
        this.j = 1.0f;
        this.m = null;
        this.n = Float.MAX_VALUE;
    }

    public h8b(Object obj, pt4 pt4Var) {
        this(obj, pt4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
    }
}
