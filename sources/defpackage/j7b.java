package defpackage;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import java.util.ArrayList;
public final class j7b {
    public static final cy3 o = new cy3((byte) 1);
    public static final cy3 p = new cy3((byte) 2);
    public static final cy3 q = new cy3((byte) 3);
    public static final cy3 r = new cy3((byte) 4);
    public static final cy3 s = new cy3((byte) 5);
    public static final cy3 t = new cy3((byte) 6);
    public static final cy3 u = new cy3((byte) 7);
    public static final cy3 v = new cy3((byte) 0);
    public float a;
    public float b;
    public boolean c;
    public final Object d;
    public final ls4 e;
    public boolean f;
    public float g;
    public float h;
    public long i;
    public float j;
    public final ArrayList k;
    public final ArrayList l;
    public k7b m;
    public float n;

    public j7b(Object obj, ls4 ls4Var, int i) {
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
        this.e = ls4Var;
        if (ls4Var != s && ls4Var != t && ls4Var != u) {
            if (ls4Var == v) {
                this.j = 0.00390625f;
                return;
            } else if (ls4Var != q && ls4Var != r) {
                this.j = 1.0f;
                return;
            } else {
                this.j = 0.00390625f;
                return;
            }
        }
        this.j = 0.1f;
    }

    public final void a(dy3 dy3Var) {
        ArrayList arrayList = this.k;
        if (!arrayList.contains(dy3Var)) {
            arrayList.add(dy3Var);
        }
    }

    public final void b(ey3 ey3Var) {
        if (!this.f) {
            ArrayList arrayList = this.l;
            if (!arrayList.contains(ey3Var)) {
                arrayList.add(ey3Var);
                return;
            }
            return;
        }
        nhc.i("Error: Update listeners must be added beforethe animation.");
    }

    public final void c(float f) {
        if (this.f) {
            this.n = f;
            return;
        }
        k7b k7bVar = this.m;
        if (k7bVar == null) {
            k7bVar = new k7b(f);
            this.m = k7bVar;
        }
        k7bVar.i = f;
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
        ThreadLocal threadLocal = qo.f;
        if (threadLocal.get() == null) {
            threadLocal.set(new qo());
        }
        qo qoVar = (qo) threadLocal.get();
        qoVar.a.remove(this);
        ArrayList arrayList2 = qoVar.b;
        int indexOf = arrayList2.indexOf(this);
        if (indexOf >= 0) {
            arrayList2.set(indexOf, null);
            qoVar.e = true;
        }
        this.i = 0L;
        this.c = false;
        while (true) {
            arrayList = this.k;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((dy3) arrayList.get(i)).a(this, z, this.b, this.a);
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
            nn6.k("Minimum visible change must be positive.");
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
                ((ey3) arrayList.get(i)).a(this, this.b, this.a);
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
        k7b k7bVar = this.m;
        if (k7bVar != null) {
            double d = (float) k7bVar.i;
            if (d <= this.g) {
                if (d >= this.h) {
                    double abs = Math.abs(this.j * 0.75f);
                    k7bVar.d = abs;
                    k7bVar.e = abs * 62.5d;
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        boolean z = this.f;
                        if (!z && !z) {
                            this.f = true;
                            if (!this.c) {
                                this.b = this.e.a(this.d);
                            }
                            float f = this.b;
                            if (f <= this.g && f >= this.h) {
                                ThreadLocal threadLocal = qo.f;
                                if (threadLocal.get() == null) {
                                    threadLocal.set(new qo());
                                }
                                qo qoVar = (qo) threadLocal.get();
                                ArrayList arrayList = qoVar.b;
                                if (arrayList.size() == 0) {
                                    p97 p97Var = qoVar.d;
                                    if (p97Var == null) {
                                        p97Var = new p97(qoVar.c);
                                        qoVar.d = p97Var;
                                    }
                                    ((Choreographer) p97Var.c).postFrameCallback((po) p97Var.d);
                                }
                                if (!arrayList.contains(this)) {
                                    arrayList.add(this);
                                    return;
                                }
                                return;
                            }
                            nn6.k("Starting value need to be in between min value and max value");
                            return;
                        }
                        return;
                    }
                    throw new AndroidRuntimeException("Animations may only be started on the main thread");
                }
                nhc.i("Final position of the spring cannot be less than the min value.");
                return;
            }
            nhc.i("Final position of the spring cannot be greater than the max value.");
            return;
        }
        nhc.i("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
    }

    public j7b(Object obj, ls4 ls4Var, float f) {
        this(obj, ls4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
        this.m = new k7b(f);
    }

    public j7b(ns4 ns4Var) {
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
        this.e = new tn(ns4Var, (byte) 1);
        this.j = 1.0f;
        this.m = null;
        this.n = Float.MAX_VALUE;
    }

    public j7b(Object obj, ls4 ls4Var) {
        this(obj, ls4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
    }
}
