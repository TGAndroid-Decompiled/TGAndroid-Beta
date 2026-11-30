package defpackage;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import java.util.ArrayList;
public final class hsa {
    public static final ys3 o = new ys3((byte) 1);
    public static final ys3 p = new ys3((byte) 2);
    public static final ys3 q = new ys3((byte) 3);
    public static final ys3 r = new ys3((byte) 4);
    public static final ys3 s = new ys3((byte) 5);
    public static final ys3 t = new ys3((byte) 6);
    public static final ys3 u = new ys3((byte) 7);
    public static final ys3 v = new ys3((byte) 0);
    public float a;
    public float b;
    public boolean c;
    public final Object d;
    public final rl4 e;
    public boolean f;
    public float g;
    public float h;
    public long i;
    public float j;
    public final ArrayList k;
    public final ArrayList l;
    public isa m;
    public float n;

    public hsa(Object obj, rl4 rl4Var, int i) {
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
        this.e = rl4Var;
        if (rl4Var != s && rl4Var != t && rl4Var != u) {
            if (rl4Var == v) {
                this.j = 0.00390625f;
                return;
            } else if (rl4Var != q && rl4Var != r) {
                this.j = 1.0f;
                return;
            } else {
                this.j = 0.00390625f;
                return;
            }
        }
        this.j = 0.1f;
    }

    public final void a(zs3 zs3Var) {
        ArrayList arrayList = this.k;
        if (!arrayList.contains(zs3Var)) {
            arrayList.add(zs3Var);
        }
    }

    public final void b(at3 at3Var) {
        if (!this.f) {
            ArrayList arrayList = this.l;
            if (!arrayList.contains(at3Var)) {
                arrayList.add(at3Var);
                return;
            }
            return;
        }
        n1d.c("Error: Update listeners must be added beforethe animation.");
    }

    public final void c(float f) {
        if (this.f) {
            this.n = f;
            return;
        }
        isa isaVar = this.m;
        if (isaVar == null) {
            isaVar = new isa(f);
            this.m = isaVar;
        }
        isaVar.i = f;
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
        ThreadLocal threadLocal = nn.f;
        if (threadLocal.get() == null) {
            threadLocal.set(new nn());
        }
        nn nnVar = (nn) threadLocal.get();
        nnVar.a.remove(this);
        ArrayList arrayList2 = nnVar.b;
        int indexOf = arrayList2.indexOf(this);
        if (indexOf >= 0) {
            arrayList2.set(indexOf, null);
            nnVar.e = true;
        }
        this.i = 0L;
        this.c = false;
        while (true) {
            arrayList = this.k;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((zs3) arrayList.get(i)).a(this, z, this.b, this.a);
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
            kr5.i("Minimum visible change must be positive.");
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
                ((at3) arrayList.get(i)).a(this, this.b, this.a);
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
        isa isaVar = this.m;
        if (isaVar != null) {
            double d = (float) isaVar.i;
            if (d <= this.g) {
                if (d >= this.h) {
                    double abs = Math.abs(this.j * 0.75f);
                    isaVar.d = abs;
                    isaVar.e = abs * 62.5d;
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        boolean z = this.f;
                        if (!z && !z) {
                            this.f = true;
                            if (!this.c) {
                                this.b = this.e.a(this.d);
                            }
                            float f = this.b;
                            if (f <= this.g && f >= this.h) {
                                ThreadLocal threadLocal = nn.f;
                                if (threadLocal.get() == null) {
                                    threadLocal.set(new nn());
                                }
                                nn nnVar = (nn) threadLocal.get();
                                ArrayList arrayList = nnVar.b;
                                if (arrayList.size() == 0) {
                                    vy6 vy6Var = nnVar.d;
                                    if (vy6Var == null) {
                                        vy6Var = new vy6(nnVar.c);
                                        nnVar.d = vy6Var;
                                    }
                                    ((Choreographer) vy6Var.c).postFrameCallback((mn) vy6Var.d);
                                }
                                if (!arrayList.contains(this)) {
                                    arrayList.add(this);
                                    return;
                                }
                                return;
                            }
                            kr5.i("Starting value need to be in between min value and max value");
                            return;
                        }
                        return;
                    }
                    throw new AndroidRuntimeException("Animations may only be started on the main thread");
                }
                n1d.c("Final position of the spring cannot be less than the min value.");
                return;
            }
            n1d.c("Final position of the spring cannot be greater than the max value.");
            return;
        }
        n1d.c("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
    }

    public hsa(Object obj, rl4 rl4Var, float f) {
        this(obj, rl4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
        this.m = new isa(f);
    }

    public hsa(tl4 tl4Var) {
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
        this.e = new sm(tl4Var, (byte) 1);
        this.j = 1.0f;
        this.m = null;
        this.n = Float.MAX_VALUE;
    }

    public hsa(Object obj, rl4 rl4Var) {
        this(obj, rl4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
    }
}
