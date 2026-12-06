package defpackage;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import java.util.ArrayList;
public final class jxa {
    public static final wu3 o = new wu3((byte) 1);
    public static final wu3 p = new wu3((byte) 2);
    public static final wu3 q = new wu3((byte) 3);
    public static final wu3 r = new wu3((byte) 4);
    public static final wu3 s = new wu3((byte) 5);
    public static final wu3 t = new wu3((byte) 6);
    public static final wu3 u = new wu3((byte) 7);
    public static final wu3 v = new wu3((byte) 0);
    public float a;
    public float b;
    public boolean c;
    public final Object d;
    public final yn4 e;
    public boolean f;
    public float g;
    public float h;
    public long i;
    public float j;
    public final ArrayList k;
    public final ArrayList l;
    public kxa m;
    public float n;

    public jxa(Object obj, yn4 yn4Var, int i) {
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
        this.e = yn4Var;
        if (yn4Var != s && yn4Var != t && yn4Var != u) {
            if (yn4Var == v) {
                this.j = 0.00390625f;
                return;
            } else if (yn4Var != q && yn4Var != r) {
                this.j = 1.0f;
                return;
            } else {
                this.j = 0.00390625f;
                return;
            }
        }
        this.j = 0.1f;
    }

    public final void a(xu3 xu3Var) {
        ArrayList arrayList = this.k;
        if (!arrayList.contains(xu3Var)) {
            arrayList.add(xu3Var);
        }
    }

    public final void b(yu3 yu3Var) {
        if (!this.f) {
            ArrayList arrayList = this.l;
            if (!arrayList.contains(yu3Var)) {
                arrayList.add(yu3Var);
                return;
            }
            return;
        }
        lec.f("Error: Update listeners must be added beforethe animation.");
    }

    public final void c(float f) {
        if (this.f) {
            this.n = f;
            return;
        }
        kxa kxaVar = this.m;
        if (kxaVar == null) {
            kxaVar = new kxa(f);
            this.m = kxaVar;
        }
        kxaVar.i = f;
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
        ThreadLocal threadLocal = ho.f;
        if (threadLocal.get() == null) {
            threadLocal.set(new ho());
        }
        ho hoVar = (ho) threadLocal.get();
        hoVar.a.remove(this);
        ArrayList arrayList2 = hoVar.b;
        int indexOf = arrayList2.indexOf(this);
        if (indexOf >= 0) {
            arrayList2.set(indexOf, null);
            hoVar.e = true;
        }
        this.i = 0L;
        this.c = false;
        while (true) {
            arrayList = this.k;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((xu3) arrayList.get(i)).a(this, z, this.b, this.a);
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
            eg6.i("Minimum visible change must be positive.");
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
                ((yu3) arrayList.get(i)).a(this, this.b, this.a);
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
        kxa kxaVar = this.m;
        if (kxaVar != null) {
            double d = (float) kxaVar.i;
            if (d <= this.g) {
                if (d >= this.h) {
                    double abs = Math.abs(this.j * 0.75f);
                    kxaVar.d = abs;
                    kxaVar.e = abs * 62.5d;
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        boolean z = this.f;
                        if (!z && !z) {
                            this.f = true;
                            if (!this.c) {
                                this.b = this.e.a(this.d);
                            }
                            float f = this.b;
                            if (f <= this.g && f >= this.h) {
                                ThreadLocal threadLocal = ho.f;
                                if (threadLocal.get() == null) {
                                    threadLocal.set(new ho());
                                }
                                ho hoVar = (ho) threadLocal.get();
                                ArrayList arrayList = hoVar.b;
                                if (arrayList.size() == 0) {
                                    f27 f27Var = hoVar.d;
                                    if (f27Var == null) {
                                        f27Var = new f27(hoVar.c);
                                        hoVar.d = f27Var;
                                    }
                                    ((Choreographer) f27Var.c).postFrameCallback((go) f27Var.d);
                                }
                                if (!arrayList.contains(this)) {
                                    arrayList.add(this);
                                    return;
                                }
                                return;
                            }
                            eg6.i("Starting value need to be in between min value and max value");
                            return;
                        }
                        return;
                    }
                    throw new AndroidRuntimeException("Animations may only be started on the main thread");
                }
                lec.f("Final position of the spring cannot be less than the min value.");
                return;
            }
            lec.f("Final position of the spring cannot be greater than the max value.");
            return;
        }
        lec.f("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
    }

    public jxa(Object obj, yn4 yn4Var, float f) {
        this(obj, yn4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
        this.m = new kxa(f);
    }

    public jxa(ao4 ao4Var) {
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
        this.e = new ln(ao4Var, (byte) 1);
        this.j = 1.0f;
        this.m = null;
        this.n = Float.MAX_VALUE;
    }

    public jxa(Object obj, yn4 yn4Var) {
        this(obj, yn4Var, 0);
        this.m = null;
        this.n = Float.MAX_VALUE;
    }
}
