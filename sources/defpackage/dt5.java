package defpackage;

import android.graphics.drawable.Drawable;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class dt5 {
    public final pt5 A;
    public Runnable b;
    public boolean c;
    public String d;
    public String e;
    public String f;
    public String g;
    public h7a h;
    public qt5 i;
    public Object j;
    public long k;
    public byte l;
    public int m;
    public int n;
    public int o;
    public File p;
    public File q;
    public File r;
    public ct5 s;
    public kt5 t;
    public et5 u;
    public boolean a = true;
    public final ArrayList v = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final ArrayList x = new ArrayList();
    public final ArrayList y = new ArrayList();
    public final ArrayList z = new ArrayList();

    public dt5(pt5 pt5Var) {
        this.A = pt5Var;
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
                qt5 qt5Var = this.i;
                if (qt5Var.f != null) {
                    uf4.H(this.o).e(null, null, null, this.i.f, this.g, null);
                } else if (qt5Var.i != null) {
                    uf4.H(this.o).g(this.i.i);
                } else if (qt5Var.h != null) {
                    uf4.H(this.o).e(null, this.i.h, null, null, null, null);
                } else if (qt5Var.v != null) {
                    uf4.H(this.o).e(null, null, this.i.v, null, null, null);
                }
            }
            et5 et5Var = this.u;
            if (et5Var != null) {
                pt5 pt5Var = this.A;
                if (i == 1) {
                    pt5Var.q.a(et5Var);
                } else {
                    ((tr3) pt5Var.p.b).remove(et5Var);
                    jz2 jz2Var = this.A.p;
                    Runnable runnable = this.b;
                    if (runnable == null) {
                        jz2Var.getClass();
                    } else {
                        ((tr3) jz2Var.b).remove(runnable);
                    }
                }
                et5 et5Var2 = this.u;
                synchronized (et5Var2.b) {
                    try {
                        et5Var2.d = true;
                        Thread thread = et5Var2.a;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Exception unused) {
                    }
                }
                this.u = null;
            }
            kt5 kt5Var = this.t;
            if (kt5Var != null) {
                this.A.n.remove(kt5Var);
                this.t.cancel(true);
                this.t = null;
            }
            ct5 ct5Var = this.s;
            if (ct5Var != null) {
                this.A.o.remove(ct5Var);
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
                this.A.j.remove(pt5.j(this.d));
            }
        }
    }

    public final void c(Drawable drawable, String str) {
        dt5 dt5Var;
        pt5 pt5Var;
        ArrayList arrayList = this.w;
        ArrayList arrayList2 = this.v;
        if (drawable != null) {
            dt5Var = this;
            bm.f3(new j25(dt5Var, drawable, new ArrayList(arrayList2), new ArrayList(arrayList), str, (byte) 8));
        } else {
            dt5Var = this;
        }
        int i = 0;
        while (true) {
            int size = arrayList2.size();
            pt5Var = dt5Var.A;
            if (i >= size) {
                break;
            }
            pt5Var.k.remove(((ImageReceiver) arrayList2.get(i)).A(dt5Var.m));
            i++;
        }
        arrayList2.clear();
        arrayList.clear();
        String str2 = dt5Var.e;
        if (str2 != null) {
            pt5Var.g.remove(str2);
        }
        String str3 = dt5Var.e;
        if (str3 != null) {
            pt5Var.h.remove(str3);
        }
        String str4 = dt5Var.d;
        if (str4 != null) {
            pt5Var.i.remove(str4);
            pt5Var.j.remove(pt5.j(dt5Var.d));
        }
    }
}
