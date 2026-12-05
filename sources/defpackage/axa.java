package defpackage;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import java.util.ArrayList;
public final class axa {
    public static final su3 o = new su3((byte) 1);
    public static final su3 p = new su3((byte) 2);
    public static final su3 q = new su3((byte) 3);
    public static final su3 r = new su3((byte) 4);
    public static final su3 s = new su3((byte) 5);
    public static final su3 t = new su3((byte) 6);
    public static final su3 u = new su3((byte) 7);
    public static final su3 v = new su3((byte) 0);
    public float a;
    public float b;
    public boolean c;
    public final Object d;
    public final xn4 e;
    public boolean f;
    public float g;
    public float h;
    public long i;
    public float j;
    public final ArrayList k;
    public final ArrayList l;
    public bxa m;
    public float n;

    public axa(Object obj, xn4 xn4Var, int i) {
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
        this.e = xn4Var;
        if (xn4Var != s && xn4Var != t && xn4Var != u) {
            if (xn4Var == v) {
                this.j = 0.00390625f;
                return;
            } else if (xn4Var != q && xn4Var != r) {
                this.j = 1.0f;
                return;
            } else {
                this.j = 0.00390625f;
                return;
            }
        }
        this.j = 0.1f;
    }

    public final void a(tu3 tu3Var) {
        ArrayList arrayList = this.k;
        if (!arrayList.contains(tu3Var)) {
            arrayList.add(tu3Var);
        }
    }

    public final void b(uu3 uu3Var) {
        if (!this.f) {
            ArrayList arrayList = this.l;
            if (!arrayList.contains(uu3Var)) {
                arrayList.add(uu3Var);
                return;
            }
            return;
        }
        ucc.f("Error: Update listeners must be added beforethe animation.");
    }

    public final void c(float f) {
        if (this.f) {
            this.n = f;
            return;
        }
        bxa bxaVar = this.m;
        if (bxaVar == null) {
            bxaVar = new bxa(f);
            this.m = bxaVar;
        }
        bxaVar.i = f;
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
        ThreadLocal threadLocal = bo.f;
        if (threadLocal.get() == null) {
            threadLocal.set(new bo());
        }
        bo boVar = (bo) threadLocal.get();
        boVar.a.remove(this);
        ArrayList arrayList2 = boVar.b;
        int indexOf = arrayList2.indexOf(this);
        if (indexOf >= 0) {
            arrayList2.set(indexOf, null);
            boVar.e = true;
        }
        this.i = 0L;
        this.c = false;
        while (true) {
            arrayList = this.k;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((tu3) arrayList.get(i)).a(this, z, this.b, this.a);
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
            zf6.i("Minimum visible change must be positive.");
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
                ((uu3) arrayList.get(i)).a(this, this.b, this.a);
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
        bxa bxaVar = this.m;
        if (bxaVar != null) {
            double d = (float) bxaVar.i;
            if (d <= this.g) {
                if (d >= this.h) {
                    double abs = Math.abs(this.j * 0.75f);
                    bxaVar.d = abs;
                    bxaVar.e = abs * 62.5d;
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        boolean z = this.f;
                        if (!z && !z) {
                            this.f = true;
                            if (!this.c) {
                                this.b = this.e.a(this.d);
                            }
                            float f = this.b;
                            if (f <= this.g && f >= this.h) {
                                ThreadLocal threadLocal = bo.f;
                                if (threadLocal.get() == null) {
                                    threadLocal.set(new bo());
                                }
                                bo boVar = (bo) threadLocal.get();
                                ArrayList arrayList = boVar.b;
                                if (arrayList.size() == 0) {
                                    z17 z17Var = boVar.d;
                                    if (z17Var == null) {
                                        z17Var = new z17(boVar.c);
                                        boVar.d = z17Var;
                                    }
                                    ((Choreographer) z17Var.c).postFrameCallback((ao) z17Var.d);
                                }
                                if (!arrayList.contains(this)) {
                                    arrayList.add(this);
                                    return;
                                }
                                return;
                            }
                            zf6.i("Starting value need to be in between min value and max value");
                            return;
                        }
                        return;
                    }
                    throw new AndroidRuntimeException("Animations may only be started on the main thread");
                }
                ucc.f("Final position of the spring cannot be less than the min value.");
                return;
            }
            ucc.f("Final position of the spring cannot be greater than the max value.");
            return;
        }
        ucc.f("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
    }

    public axa(Object obj, xn4 xn4Var, float f) {
        this(obj, xn4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
        this.m = new bxa(f);
    }

    public axa(zn4 zn4Var) {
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
        this.e = new gn(zn4Var, (byte) 1);
        this.j = 1.0f;
        this.m = null;
        this.n = Float.MAX_VALUE;
    }

    public axa(Object obj, xn4 xn4Var) {
        this(obj, xn4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
    }
}
