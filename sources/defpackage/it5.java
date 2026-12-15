package defpackage;

import android.graphics.drawable.Drawable;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class it5 {
    public final ut5 A;
    public Runnable b;
    public boolean c;
    public String d;
    public String e;
    public String f;
    public String g;
    public n7a h;
    public vt5 i;
    public Object j;
    public long k;
    public byte l;
    public int m;
    public int n;
    public int o;
    public File p;
    public File q;
    public File r;
    public ht5 s;
    public pt5 t;
    public jt5 u;
    public boolean a = true;
    public final ArrayList v = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final ArrayList x = new ArrayList();
    public final ArrayList y = new ArrayList();
    public final ArrayList z = new ArrayList();

    public it5(ut5 ut5Var) {
        this.A = ut5Var;
    }

    public final void a(ImageReceiver imageReceiver, String str, String str2, int i, int i2) {
        ArrayList arrayList = this.v;
        int indexOf = arrayList.indexOf(imageReceiver);
        ArrayList arrayList2 = this.w;
        if (indexOf >= 0 && Objects.equals(((ImageReceiver) arrayList.get(indexOf)).R, str)) {
            arrayList2.set(indexOf, Integer.valueOf(i2));
            return;
        }
        arrayList.add(imageReceiver);
        arrayList2.add(Integer.valueOf(i2));
        this.x.add(str);
        this.y.add(str2);
        this.z.add(Integer.valueOf(i));
        this.A.k.put(imageReceiver.A(i), this);
    }

    public final void b(ImageReceiver imageReceiver) {
        ArrayList arrayList;
        int i = this.m;
        int i2 = 0;
        while (true) {
            int size = this.v.size();
            arrayList = this.v;
            if (i2 >= size) {
                break;
            }
            ImageReceiver imageReceiver2 = (ImageReceiver) arrayList.get(i2);
            if (imageReceiver2 == null || imageReceiver2 == imageReceiver) {
                this.v.remove(i2);
                this.w.remove(i2);
                this.x.remove(i2);
                this.y.remove(i2);
                i = ((Integer) this.z.remove(i2)).intValue();
                if (imageReceiver2 != null) {
                    this.A.k.remove(imageReceiver2.A(i));
                }
                i2--;
            }
            i2++;
        }
        if (arrayList.isEmpty()) {
            if (this.i != null && !this.A.w.containsKey(this.d)) {
                vt5 vt5Var = this.i;
                if (vt5Var.f != null) {
                    xf4.H(this.o).e(null, null, null, this.i.f, this.g, null);
                } else if (vt5Var.i != null) {
                    xf4.H(this.o).g(this.i.i);
                } else if (vt5Var.h != null) {
                    xf4.H(this.o).e(null, this.i.h, null, null, null, null);
                } else if (vt5Var.v != null) {
                    xf4.H(this.o).e(null, null, this.i.v, null, null, null);
                }
            }
            jt5 jt5Var = this.u;
            if (jt5Var != null) {
                ut5 ut5Var = this.A;
                if (i == 1) {
                    ut5Var.q.a(jt5Var);
                } else {
                    ((wr3) ut5Var.p.b).remove(jt5Var);
                    jz2 jz2Var = this.A.p;
                    Runnable runnable = this.b;
                    if (runnable == null) {
                        jz2Var.getClass();
                    } else {
                        ((wr3) jz2Var.b).remove(runnable);
                    }
                }
                jt5 jt5Var2 = this.u;
                synchronized (jt5Var2.b) {
                    try {
                        jt5Var2.d = true;
                        Thread thread = jt5Var2.a;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Exception unused) {
                    }
                }
                this.u = null;
            }
            pt5 pt5Var = this.t;
            if (pt5Var != null) {
                this.A.n.remove(pt5Var);
                this.t.cancel(true);
                this.t = null;
            }
            ht5 ht5Var = this.s;
            if (ht5Var != null) {
                this.A.o.remove(ht5Var);
                this.s.cancel(true);
                this.s = null;
            }
            String str = this.e;
            if (str != null) {
                this.A.g.remove(str);
            }
            String str2 = this.e;
            if (str2 != null) {
                this.A.h.remove(str2);
            }
            String str3 = this.d;
            if (str3 != null) {
                this.A.i.remove(str3);
                this.A.j.remove(ut5.j(this.d));
            }
        }
    }

    public final void c(Drawable drawable, String str) {
        it5 it5Var;
        ut5 ut5Var;
        ArrayList arrayList = this.w;
        ArrayList arrayList2 = this.v;
        if (drawable != null) {
            it5Var = this;
            bm.f3(new o25(it5Var, drawable, new ArrayList(arrayList2), new ArrayList(arrayList), str, (byte) 8));
        } else {
            it5Var = this;
        }
        int i = 0;
        while (true) {
            int size = arrayList2.size();
            ut5Var = it5Var.A;
            if (i >= size) {
                break;
            }
            ut5Var.k.remove(((ImageReceiver) arrayList2.get(i)).A(it5Var.m));
            i++;
        }
        arrayList2.clear();
        arrayList.clear();
        String str2 = it5Var.e;
        if (str2 != null) {
            ut5Var.g.remove(str2);
        }
        String str3 = it5Var.e;
        if (str3 != null) {
            ut5Var.h.remove(str3);
        }
        String str4 = it5Var.d;
        if (str4 != null) {
            ut5Var.i.remove(str4);
            ut5Var.j.remove(ut5.j(it5Var.d));
        }
    }
}
