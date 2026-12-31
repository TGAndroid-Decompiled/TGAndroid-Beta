package defpackage;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import java.util.ArrayList;
public final class ata {
    public static final ou3 o = new ou3((byte) 1);
    public static final ou3 p = new ou3((byte) 2);
    public static final ou3 q = new ou3((byte) 3);
    public static final ou3 r = new ou3((byte) 4);
    public static final ou3 s = new ou3((byte) 5);
    public static final ou3 t = new ou3((byte) 6);
    public static final ou3 u = new ou3((byte) 7);
    public static final ou3 v = new ou3((byte) 0);
    public float a;
    public float b;
    public boolean c;
    public final Object d;
    public final bn4 e;
    public boolean f;
    public float g;
    public float h;
    public long i;
    public float j;
    public final ArrayList k;
    public final ArrayList l;
    public bta m;
    public float n;

    public ata(Object obj, bn4 bn4Var, int i) {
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
        this.e = bn4Var;
        if (bn4Var != s && bn4Var != t && bn4Var != u) {
            if (bn4Var == v) {
                this.j = 0.00390625f;
                return;
            } else if (bn4Var != q && bn4Var != r) {
                this.j = 1.0f;
                return;
            } else {
                this.j = 0.00390625f;
                return;
            }
        }
        this.j = 0.1f;
    }

    public final void a(pu3 pu3Var) {
        ArrayList arrayList = this.k;
        if (!arrayList.contains(pu3Var)) {
            arrayList.add(pu3Var);
        }
    }

    public final void b(qu3 qu3Var) {
        if (!this.f) {
            ArrayList arrayList = this.l;
            if (!arrayList.contains(qu3Var)) {
                arrayList.add(qu3Var);
                return;
            }
            return;
        }
        w7g.c("Error: Update listeners must be added beforethe animation.");
    }

    public final void c(float f) {
        if (this.f) {
            this.n = f;
            return;
        }
        bta btaVar = this.m;
        if (btaVar == null) {
            btaVar = new bta(f);
            this.m = btaVar;
        }
        btaVar.i = f;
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
        ThreadLocal threadLocal = dp.f;
        if (threadLocal.get() == null) {
            threadLocal.set(new dp());
        }
        dp dpVar = (dp) threadLocal.get();
        dpVar.a.remove(this);
        ArrayList arrayList2 = dpVar.b;
        int indexOf = arrayList2.indexOf(this);
        if (indexOf >= 0) {
            arrayList2.set(indexOf, null);
            dpVar.e = true;
        }
        this.i = 0L;
        this.c = false;
        while (true) {
            arrayList = this.k;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((pu3) arrayList.get(i)).a(this, z, this.b, this.a);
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
            qf6.j("Minimum visible change must be positive.");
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
                ((qu3) arrayList.get(i)).a(this, this.b, this.a);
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
        bta btaVar = this.m;
        if (btaVar != null) {
            double d = (float) btaVar.i;
            if (d <= this.g) {
                if (d >= this.h) {
                    double abs = Math.abs(this.j * 0.75f);
                    btaVar.d = abs;
                    btaVar.e = abs * 62.5d;
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        boolean z = this.f;
                        if (!z && !z) {
                            this.f = true;
                            if (!this.c) {
                                this.b = this.e.a(this.d);
                            }
                            float f = this.b;
                            if (f <= this.g && f >= this.h) {
                                ThreadLocal threadLocal = dp.f;
                                if (threadLocal.get() == null) {
                                    threadLocal.set(new dp());
                                }
                                dp dpVar = (dp) threadLocal.get();
                                ArrayList arrayList = dpVar.b;
                                if (arrayList.size() == 0) {
                                    f17 f17Var = dpVar.d;
                                    if (f17Var == null) {
                                        f17Var = new f17(dpVar.c);
                                        dpVar.d = f17Var;
                                    }
                                    ((Choreographer) f17Var.c).postFrameCallback((cp) f17Var.d);
                                }
                                if (!arrayList.contains(this)) {
                                    arrayList.add(this);
                                    return;
                                }
                                return;
                            }
                            qf6.j("Starting value need to be in between min value and max value");
                            return;
                        }
                        return;
                    }
                    throw new AndroidRuntimeException("Animations may only be started on the main thread");
                }
                w7g.c("Final position of the spring cannot be less than the min value.");
                return;
            }
            w7g.c("Final position of the spring cannot be greater than the max value.");
            return;
        }
        w7g.c("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
    }

    public ata(Object obj, bn4 bn4Var, float f) {
        this(obj, bn4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
        this.m = new bta(f);
    }

    public ata(dn4 dn4Var) {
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
        this.e = new ho(dn4Var, (byte) 1);
        this.j = 1.0f;
        this.m = null;
        this.n = Float.MAX_VALUE;
    }

    public ata(Object obj, bn4 bn4Var) {
        this(obj, bn4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
    }
}
