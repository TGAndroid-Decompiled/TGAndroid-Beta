package defpackage;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import java.util.ArrayList;
public final class sza {
    public static final ew3 o = new ew3((byte) 1);
    public static final ew3 p = new ew3((byte) 2);
    public static final ew3 q = new ew3((byte) 3);
    public static final ew3 r = new ew3((byte) 4);
    public static final ew3 s = new ew3((byte) 5);
    public static final ew3 t = new ew3((byte) 6);
    public static final ew3 u = new ew3((byte) 7);
    public static final ew3 v = new ew3((byte) 0);
    public float a;
    public float b;
    public boolean c;
    public final Object d;
    public final np4 e;
    public boolean f;
    public float g;
    public float h;
    public long i;
    public float j;
    public final ArrayList k;
    public final ArrayList l;
    public tza m;
    public float n;

    public sza(Object obj, np4 np4Var, int i) {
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
        this.e = np4Var;
        if (np4Var != s && np4Var != t && np4Var != u) {
            if (np4Var == v) {
                this.j = 0.00390625f;
                return;
            } else if (np4Var != q && np4Var != r) {
                this.j = 1.0f;
                return;
            } else {
                this.j = 0.00390625f;
                return;
            }
        }
        this.j = 0.1f;
    }

    public final void a(fw3 fw3Var) {
        ArrayList arrayList = this.k;
        if (!arrayList.contains(fw3Var)) {
            arrayList.add(fw3Var);
        }
    }

    public final void b(gw3 gw3Var) {
        if (!this.f) {
            ArrayList arrayList = this.l;
            if (!arrayList.contains(gw3Var)) {
                arrayList.add(gw3Var);
                return;
            }
            return;
        }
        xwf.c("Error: Update listeners must be added beforethe animation.");
    }

    public final void c(float f) {
        if (this.f) {
            this.n = f;
            return;
        }
        tza tzaVar = this.m;
        if (tzaVar == null) {
            tzaVar = new tza(f);
            this.m = tzaVar;
        }
        tzaVar.i = f;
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
        ThreadLocal threadLocal = bp.f;
        if (threadLocal.get() == null) {
            threadLocal.set(new bp());
        }
        bp bpVar = (bp) threadLocal.get();
        bpVar.a.remove(this);
        ArrayList arrayList2 = bpVar.b;
        int indexOf = arrayList2.indexOf(this);
        if (indexOf >= 0) {
            arrayList2.set(indexOf, null);
            bpVar.e = true;
        }
        this.i = 0L;
        this.c = false;
        while (true) {
            arrayList = this.k;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((fw3) arrayList.get(i)).a(this, z, this.b, this.a);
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
            ej6.j("Minimum visible change must be positive.");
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
                ((gw3) arrayList.get(i)).a(this, this.b, this.a);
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
        tza tzaVar = this.m;
        if (tzaVar != null) {
            double d = (float) tzaVar.i;
            if (d <= this.g) {
                if (d >= this.h) {
                    double abs = Math.abs(this.j * 0.75f);
                    tzaVar.d = abs;
                    tzaVar.e = abs * 62.5d;
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        boolean z = this.f;
                        if (!z && !z) {
                            this.f = true;
                            if (!this.c) {
                                this.b = this.e.a(this.d);
                            }
                            float f = this.b;
                            if (f <= this.g && f >= this.h) {
                                ThreadLocal threadLocal = bp.f;
                                if (threadLocal.get() == null) {
                                    threadLocal.set(new bp());
                                }
                                bp bpVar = (bp) threadLocal.get();
                                ArrayList arrayList = bpVar.b;
                                if (arrayList.size() == 0) {
                                    d57 d57Var = bpVar.d;
                                    if (d57Var == null) {
                                        d57Var = new d57(bpVar.c);
                                        bpVar.d = d57Var;
                                    }
                                    ((Choreographer) d57Var.c).postFrameCallback((ap) d57Var.d);
                                }
                                if (!arrayList.contains(this)) {
                                    arrayList.add(this);
                                    return;
                                }
                                return;
                            }
                            ej6.j("Starting value need to be in between min value and max value");
                            return;
                        }
                        return;
                    }
                    throw new AndroidRuntimeException("Animations may only be started on the main thread");
                }
                xwf.c("Final position of the spring cannot be less than the min value.");
                return;
            }
            xwf.c("Final position of the spring cannot be greater than the max value.");
            return;
        }
        xwf.c("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
    }

    public sza(Object obj, np4 np4Var, float f) {
        this(obj, np4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
        this.m = new tza(f);
    }

    public sza(pp4 pp4Var) {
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
        this.e = new fo(pp4Var, (byte) 1);
        this.j = 1.0f;
        this.m = null;
        this.n = Float.MAX_VALUE;
    }

    public sza(Object obj, np4 np4Var) {
        this(obj, np4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
    }
}
