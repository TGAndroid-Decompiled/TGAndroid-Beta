package defpackage;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import java.util.ArrayList;
public final class fya {
    public static final av3 o = new av3((byte) 1);
    public static final av3 p = new av3((byte) 2);
    public static final av3 q = new av3((byte) 3);
    public static final av3 r = new av3((byte) 4);
    public static final av3 s = new av3((byte) 5);
    public static final av3 t = new av3((byte) 6);
    public static final av3 u = new av3((byte) 7);
    public static final av3 v = new av3((byte) 0);
    public float a;
    public float b;
    public boolean c;
    public final Object d;
    public final do4 e;
    public boolean f;
    public float g;
    public float h;
    public long i;
    public float j;
    public final ArrayList k;
    public final ArrayList l;
    public gya m;
    public float n;

    public fya(Object obj, do4 do4Var, int i) {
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
        this.e = do4Var;
        if (do4Var != s && do4Var != t && do4Var != u) {
            if (do4Var == v) {
                this.j = 0.00390625f;
                return;
            } else if (do4Var != q && do4Var != r) {
                this.j = 1.0f;
                return;
            } else {
                this.j = 0.00390625f;
                return;
            }
        }
        this.j = 0.1f;
    }

    public final void a(bv3 bv3Var) {
        ArrayList arrayList = this.k;
        if (!arrayList.contains(bv3Var)) {
            arrayList.add(bv3Var);
        }
    }

    public final void b(cv3 cv3Var) {
        if (!this.f) {
            ArrayList arrayList = this.l;
            if (!arrayList.contains(cv3Var)) {
                arrayList.add(cv3Var);
                return;
            }
            return;
        }
        ffc.f("Error: Update listeners must be added beforethe animation.");
    }

    public final void c(float f) {
        if (this.f) {
            this.n = f;
            return;
        }
        gya gyaVar = this.m;
        if (gyaVar == null) {
            gyaVar = new gya(f);
            this.m = gyaVar;
        }
        gyaVar.i = f;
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
        ThreadLocal threadLocal = oo.f;
        if (threadLocal.get() == null) {
            threadLocal.set(new oo());
        }
        oo ooVar = (oo) threadLocal.get();
        ooVar.a.remove(this);
        ArrayList arrayList2 = ooVar.b;
        int indexOf = arrayList2.indexOf(this);
        if (indexOf >= 0) {
            arrayList2.set(indexOf, null);
            ooVar.e = true;
        }
        this.i = 0L;
        this.c = false;
        while (true) {
            arrayList = this.k;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((bv3) arrayList.get(i)).a(this, z, this.b, this.a);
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
            jh6.j("Minimum visible change must be positive.");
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
                ((cv3) arrayList.get(i)).a(this, this.b, this.a);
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
        gya gyaVar = this.m;
        if (gyaVar != null) {
            double d = (float) gyaVar.i;
            if (d <= this.g) {
                if (d >= this.h) {
                    double abs = Math.abs(this.j * 0.75f);
                    gyaVar.d = abs;
                    gyaVar.e = abs * 62.5d;
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        boolean z = this.f;
                        if (!z && !z) {
                            this.f = true;
                            if (!this.c) {
                                this.b = this.e.a(this.d);
                            }
                            float f = this.b;
                            if (f <= this.g && f >= this.h) {
                                ThreadLocal threadLocal = oo.f;
                                if (threadLocal.get() == null) {
                                    threadLocal.set(new oo());
                                }
                                oo ooVar = (oo) threadLocal.get();
                                ArrayList arrayList = ooVar.b;
                                if (arrayList.size() == 0) {
                                    j37 j37Var = ooVar.d;
                                    if (j37Var == null) {
                                        j37Var = new j37(ooVar.c);
                                        ooVar.d = j37Var;
                                    }
                                    ((Choreographer) j37Var.c).postFrameCallback((no) j37Var.d);
                                }
                                if (!arrayList.contains(this)) {
                                    arrayList.add(this);
                                    return;
                                }
                                return;
                            }
                            jh6.j("Starting value need to be in between min value and max value");
                            return;
                        }
                        return;
                    }
                    throw new AndroidRuntimeException("Animations may only be started on the main thread");
                }
                ffc.f("Final position of the spring cannot be less than the min value.");
                return;
            }
            ffc.f("Final position of the spring cannot be greater than the max value.");
            return;
        }
        ffc.f("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
    }

    public fya(Object obj, do4 do4Var, float f) {
        this(obj, do4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
        this.m = new gya(f);
    }

    public fya(fo4 fo4Var) {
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
        this.e = new sn(fo4Var, (byte) 1);
        this.j = 1.0f;
        this.m = null;
        this.n = Float.MAX_VALUE;
    }

    public fya(Object obj, do4 do4Var) {
        this(obj, do4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
    }
}
