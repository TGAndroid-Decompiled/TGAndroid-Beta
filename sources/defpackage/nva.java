package defpackage;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import java.util.ArrayList;
public final class nva {
    public static final ru3 o = new ru3((byte) 1);
    public static final ru3 p = new ru3((byte) 2);
    public static final ru3 q = new ru3((byte) 3);
    public static final ru3 r = new ru3((byte) 4);
    public static final ru3 s = new ru3((byte) 5);
    public static final ru3 t = new ru3((byte) 6);
    public static final ru3 u = new ru3((byte) 7);
    public static final ru3 v = new ru3((byte) 0);
    public float a;
    public float b;
    public boolean c;
    public final Object d;
    public final on4 e;
    public boolean f;
    public float g;
    public float h;
    public long i;
    public float j;
    public final ArrayList k;
    public final ArrayList l;
    public ova m;
    public float n;

    public nva(Object obj, on4 on4Var, int i) {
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
        this.e = on4Var;
        if (on4Var != s && on4Var != t && on4Var != u) {
            if (on4Var == v) {
                this.j = 0.00390625f;
                return;
            } else if (on4Var != q && on4Var != r) {
                this.j = 1.0f;
                return;
            } else {
                this.j = 0.00390625f;
                return;
            }
        }
        this.j = 0.1f;
    }

    public final void a(su3 su3Var) {
        ArrayList arrayList = this.k;
        if (!arrayList.contains(su3Var)) {
            arrayList.add(su3Var);
        }
    }

    public final void b(tu3 tu3Var) {
        if (!this.f) {
            ArrayList arrayList = this.l;
            if (!arrayList.contains(tu3Var)) {
                arrayList.add(tu3Var);
                return;
            }
            return;
        }
        rkc.e("Error: Update listeners must be added beforethe animation.");
    }

    public final void c(float f) {
        if (this.f) {
            this.n = f;
            return;
        }
        ova ovaVar = this.m;
        if (ovaVar == null) {
            ovaVar = new ova(f);
            this.m = ovaVar;
        }
        ovaVar.i = f;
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
                ((su3) arrayList.get(i)).a(this, z, this.b, this.a);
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
            pf6.i("Minimum visible change must be positive.");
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
                ((tu3) arrayList.get(i)).a(this, this.b, this.a);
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
        ova ovaVar = this.m;
        if (ovaVar != null) {
            double d = (float) ovaVar.i;
            if (d <= this.g) {
                if (d >= this.h) {
                    double abs = Math.abs(this.j * 0.75f);
                    ovaVar.d = abs;
                    ovaVar.e = abs * 62.5d;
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
                                    p17 p17Var = boVar.d;
                                    if (p17Var == null) {
                                        p17Var = new p17(boVar.c);
                                        boVar.d = p17Var;
                                    }
                                    ((Choreographer) p17Var.c).postFrameCallback((ao) p17Var.d);
                                }
                                if (!arrayList.contains(this)) {
                                    arrayList.add(this);
                                    return;
                                }
                                return;
                            }
                            pf6.i("Starting value need to be in between min value and max value");
                            return;
                        }
                        return;
                    }
                    throw new AndroidRuntimeException("Animations may only be started on the main thread");
                }
                rkc.e("Final position of the spring cannot be less than the min value.");
                return;
            }
            rkc.e("Final position of the spring cannot be greater than the max value.");
            return;
        }
        rkc.e("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
    }

    public nva(Object obj, on4 on4Var, float f) {
        this(obj, on4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
        this.m = new ova(f);
    }

    public nva(qn4 qn4Var) {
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
        this.e = new gn(qn4Var, (byte) 1);
        this.j = 1.0f;
        this.m = null;
        this.n = Float.MAX_VALUE;
    }

    public nva(Object obj, on4 on4Var) {
        this(obj, on4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
    }
}
