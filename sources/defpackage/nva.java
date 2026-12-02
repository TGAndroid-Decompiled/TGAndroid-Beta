package defpackage;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import java.util.ArrayList;
public final class nva {
    public static final qu3 o = new qu3((byte) 1);
    public static final qu3 p = new qu3((byte) 2);
    public static final qu3 q = new qu3((byte) 3);
    public static final qu3 r = new qu3((byte) 4);
    public static final qu3 s = new qu3((byte) 5);
    public static final qu3 t = new qu3((byte) 6);
    public static final qu3 u = new qu3((byte) 7);
    public static final qu3 v = new qu3((byte) 0);
    public float a;
    public float b;
    public boolean c;
    public final Object d;
    public final nn4 e;
    public boolean f;
    public float g;
    public float h;
    public long i;
    public float j;
    public final ArrayList k;
    public final ArrayList l;
    public ova m;
    public float n;

    public nva(Object obj, nn4 nn4Var, int i) {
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
        this.e = nn4Var;
        if (nn4Var != s && nn4Var != t && nn4Var != u) {
            if (nn4Var == v) {
                this.j = 0.00390625f;
                return;
            } else if (nn4Var != q && nn4Var != r) {
                this.j = 1.0f;
                return;
            } else {
                this.j = 0.00390625f;
                return;
            }
        }
        this.j = 0.1f;
    }

    public final void a(ru3 ru3Var) {
        ArrayList arrayList = this.k;
        if (!arrayList.contains(ru3Var)) {
            arrayList.add(ru3Var);
        }
    }

    public final void b(su3 su3Var) {
        if (!this.f) {
            ArrayList arrayList = this.l;
            if (!arrayList.contains(su3Var)) {
                arrayList.add(su3Var);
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
        ThreadLocal threadLocal = ao.f;
        if (threadLocal.get() == null) {
            threadLocal.set(new ao());
        }
        ao aoVar = (ao) threadLocal.get();
        aoVar.a.remove(this);
        ArrayList arrayList2 = aoVar.b;
        int indexOf = arrayList2.indexOf(this);
        if (indexOf >= 0) {
            arrayList2.set(indexOf, null);
            aoVar.e = true;
        }
        this.i = 0L;
        this.c = false;
        while (true) {
            arrayList = this.k;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((ru3) arrayList.get(i)).a(this, z, this.b, this.a);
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
            of6.i("Minimum visible change must be positive.");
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
                ((su3) arrayList.get(i)).a(this, this.b, this.a);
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
                                ThreadLocal threadLocal = ao.f;
                                if (threadLocal.get() == null) {
                                    threadLocal.set(new ao());
                                }
                                ao aoVar = (ao) threadLocal.get();
                                ArrayList arrayList = aoVar.b;
                                if (arrayList.size() == 0) {
                                    o17 o17Var = aoVar.d;
                                    if (o17Var == null) {
                                        o17Var = new o17(aoVar.c);
                                        aoVar.d = o17Var;
                                    }
                                    ((Choreographer) o17Var.c).postFrameCallback((zn) o17Var.d);
                                }
                                if (!arrayList.contains(this)) {
                                    arrayList.add(this);
                                    return;
                                }
                                return;
                            }
                            of6.i("Starting value need to be in between min value and max value");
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

    public nva(Object obj, nn4 nn4Var, float f) {
        this(obj, nn4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
        this.m = new ova(f);
    }

    public nva(pn4 pn4Var) {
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
        this.e = new fn(pn4Var, (byte) 1);
        this.j = 1.0f;
        this.m = null;
        this.n = Float.MAX_VALUE;
    }

    public nva(Object obj, nn4 nn4Var) {
        this(obj, nn4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
    }
}
