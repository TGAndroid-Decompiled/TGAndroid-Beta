package defpackage;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import java.util.ArrayList;
public final class pta {
    public static final ct3 o = new ct3((byte) 1);
    public static final ct3 p = new ct3((byte) 2);
    public static final ct3 q = new ct3((byte) 3);
    public static final ct3 r = new ct3((byte) 4);
    public static final ct3 s = new ct3((byte) 5);
    public static final ct3 t = new ct3((byte) 6);
    public static final ct3 u = new ct3((byte) 7);
    public static final ct3 v = new ct3((byte) 0);
    public float a;
    public float b;
    public boolean c;
    public final Object d;
    public final wl4 e;
    public boolean f;
    public float g;
    public float h;
    public long i;
    public float j;
    public final ArrayList k;
    public final ArrayList l;
    public qta m;
    public float n;

    public pta(Object obj, wl4 wl4Var, int i) {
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
        this.e = wl4Var;
        if (wl4Var != s && wl4Var != t && wl4Var != u) {
            if (wl4Var == v) {
                this.j = 0.00390625f;
                return;
            } else if (wl4Var != q && wl4Var != r) {
                this.j = 1.0f;
                return;
            } else {
                this.j = 0.00390625f;
                return;
            }
        }
        this.j = 0.1f;
    }

    public final void a(dt3 dt3Var) {
        ArrayList arrayList = this.k;
        if (!arrayList.contains(dt3Var)) {
            arrayList.add(dt3Var);
        }
    }

    public final void b(et3 et3Var) {
        if (!this.f) {
            ArrayList arrayList = this.l;
            if (!arrayList.contains(et3Var)) {
                arrayList.add(et3Var);
                return;
            }
            return;
        }
        fhc.f("Error: Update listeners must be added beforethe animation.");
    }

    public final void c(float f) {
        if (this.f) {
            this.n = f;
            return;
        }
        qta qtaVar = this.m;
        if (qtaVar == null) {
            qtaVar = new qta(f);
            this.m = qtaVar;
        }
        qtaVar.i = f;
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
        ThreadLocal threadLocal = on.f;
        if (threadLocal.get() == null) {
            threadLocal.set(new on());
        }
        on onVar = (on) threadLocal.get();
        onVar.a.remove(this);
        ArrayList arrayList2 = onVar.b;
        int indexOf = arrayList2.indexOf(this);
        if (indexOf >= 0) {
            arrayList2.set(indexOf, null);
            onVar.e = true;
        }
        this.i = 0L;
        this.c = false;
        while (true) {
            arrayList = this.k;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((dt3) arrayList.get(i)).a(this, z, this.b, this.a);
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
            wd6.i("Minimum visible change must be positive.");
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
                ((et3) arrayList.get(i)).a(this, this.b, this.a);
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
        qta qtaVar = this.m;
        if (qtaVar != null) {
            double d = (float) qtaVar.i;
            if (d <= this.g) {
                if (d >= this.h) {
                    double abs = Math.abs(this.j * 0.75f);
                    qtaVar.d = abs;
                    qtaVar.e = abs * 62.5d;
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        boolean z = this.f;
                        if (!z && !z) {
                            this.f = true;
                            if (!this.c) {
                                this.b = this.e.a(this.d);
                            }
                            float f = this.b;
                            if (f <= this.g && f >= this.h) {
                                ThreadLocal threadLocal = on.f;
                                if (threadLocal.get() == null) {
                                    threadLocal.set(new on());
                                }
                                on onVar = (on) threadLocal.get();
                                ArrayList arrayList = onVar.b;
                                if (arrayList.size() == 0) {
                                    wz6 wz6Var = onVar.d;
                                    if (wz6Var == null) {
                                        wz6Var = new wz6(onVar.c);
                                        onVar.d = wz6Var;
                                    }
                                    ((Choreographer) wz6Var.c).postFrameCallback((nn) wz6Var.d);
                                }
                                if (!arrayList.contains(this)) {
                                    arrayList.add(this);
                                    return;
                                }
                                return;
                            }
                            wd6.i("Starting value need to be in between min value and max value");
                            return;
                        }
                        return;
                    }
                    throw new AndroidRuntimeException("Animations may only be started on the main thread");
                }
                fhc.f("Final position of the spring cannot be less than the min value.");
                return;
            }
            fhc.f("Final position of the spring cannot be greater than the max value.");
            return;
        }
        fhc.f("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
    }

    public pta(Object obj, wl4 wl4Var, float f) {
        this(obj, wl4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
        this.m = new qta(f);
    }

    public pta(yl4 yl4Var) {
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
        this.e = new tm(yl4Var, (byte) 1);
        this.j = 1.0f;
        this.m = null;
        this.n = Float.MAX_VALUE;
    }

    public pta(Object obj, wl4 wl4Var) {
        this(obj, wl4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
    }
}
