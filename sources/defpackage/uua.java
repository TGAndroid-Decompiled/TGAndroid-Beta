package defpackage;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import java.util.ArrayList;
public final class uua {
    public static final wt3 o = new wt3((byte) 1);
    public static final wt3 p = new wt3((byte) 2);
    public static final wt3 q = new wt3((byte) 3);
    public static final wt3 r = new wt3((byte) 4);
    public static final wt3 s = new wt3((byte) 5);
    public static final wt3 t = new wt3((byte) 6);
    public static final wt3 u = new wt3((byte) 7);
    public static final wt3 v = new wt3((byte) 0);
    public float a;
    public float b;
    public boolean c;
    public final Object d;
    public final tm4 e;
    public boolean f;
    public float g;
    public float h;
    public long i;
    public float j;
    public final ArrayList k;
    public final ArrayList l;
    public vua m;
    public float n;

    public uua(Object obj, tm4 tm4Var, int i) {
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
        this.e = tm4Var;
        if (tm4Var != s && tm4Var != t && tm4Var != u) {
            if (tm4Var == v) {
                this.j = 0.00390625f;
                return;
            } else if (tm4Var != q && tm4Var != r) {
                this.j = 1.0f;
                return;
            } else {
                this.j = 0.00390625f;
                return;
            }
        }
        this.j = 0.1f;
    }

    public final void a(xt3 xt3Var) {
        ArrayList arrayList = this.k;
        if (!arrayList.contains(xt3Var)) {
            arrayList.add(xt3Var);
        }
    }

    public final void b(yt3 yt3Var) {
        if (!this.f) {
            ArrayList arrayList = this.l;
            if (!arrayList.contains(yt3Var)) {
                arrayList.add(yt3Var);
                return;
            }
            return;
        }
        nic.f("Error: Update listeners must be added beforethe animation.");
    }

    public final void c(float f) {
        if (this.f) {
            this.n = f;
            return;
        }
        vua vuaVar = this.m;
        if (vuaVar == null) {
            vuaVar = new vua(f);
            this.m = vuaVar;
        }
        vuaVar.i = f;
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
                ((xt3) arrayList.get(i)).a(this, z, this.b, this.a);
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
            te6.i("Minimum visible change must be positive.");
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
                ((yt3) arrayList.get(i)).a(this, this.b, this.a);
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
        vua vuaVar = this.m;
        if (vuaVar != null) {
            double d = (float) vuaVar.i;
            if (d <= this.g) {
                if (d >= this.h) {
                    double abs = Math.abs(this.j * 0.75f);
                    vuaVar.d = abs;
                    vuaVar.e = abs * 62.5d;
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
                                    u07 u07Var = nnVar.d;
                                    if (u07Var == null) {
                                        u07Var = new u07(nnVar.c);
                                        nnVar.d = u07Var;
                                    }
                                    ((Choreographer) u07Var.c).postFrameCallback((mn) u07Var.d);
                                }
                                if (!arrayList.contains(this)) {
                                    arrayList.add(this);
                                    return;
                                }
                                return;
                            }
                            te6.i("Starting value need to be in between min value and max value");
                            return;
                        }
                        return;
                    }
                    throw new AndroidRuntimeException("Animations may only be started on the main thread");
                }
                nic.f("Final position of the spring cannot be less than the min value.");
                return;
            }
            nic.f("Final position of the spring cannot be greater than the max value.");
            return;
        }
        nic.f("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
    }

    public uua(Object obj, tm4 tm4Var, float f) {
        this(obj, tm4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
        this.m = new vua(f);
    }

    public uua(vm4 vm4Var) {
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
        this.e = new sm(vm4Var, (byte) 1);
        this.j = 1.0f;
        this.m = null;
        this.n = Float.MAX_VALUE;
    }

    public uua(Object obj, tm4 tm4Var) {
        this(obj, tm4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
    }
}
