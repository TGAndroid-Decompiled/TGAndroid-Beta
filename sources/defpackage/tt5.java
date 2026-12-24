package defpackage;

import android.graphics.drawable.Drawable;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class tt5 {
    public final fu5 A;
    public Runnable b;
    public boolean c;
    public String d;
    public String e;
    public String f;
    public String g;
    public i9a h;
    public gu5 i;
    public Object j;
    public long k;
    public byte l;
    public int m;
    public int n;
    public int o;
    public File p;
    public File q;
    public File r;
    public st5 s;
    public au5 t;
    public ut5 u;
    public boolean a = true;
    public final ArrayList v = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final ArrayList x = new ArrayList();
    public final ArrayList y = new ArrayList();
    public final ArrayList z = new ArrayList();

    public tt5(fu5 fu5Var) {
        this.A = fu5Var;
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
        this.A.k.put(imageReceiver.z(i), this);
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
                    this.A.k.remove(imageReceiver2.z(i));
                }
                i2--;
            }
            i2++;
        }
        if (arrayList.isEmpty()) {
            if (this.i != null && !this.A.w.containsKey(this.d)) {
                gu5 gu5Var = this.i;
                if (gu5Var.f != null) {
                    uf4.I(this.o).e(null, null, null, this.i.f, this.g, null);
                } else if (gu5Var.i != null) {
                    uf4.I(this.o).g(this.i.i);
                } else if (gu5Var.h != null) {
                    uf4.I(this.o).e(null, this.i.h, null, null, null, null);
                } else if (gu5Var.v != null) {
                    uf4.I(this.o).e(null, null, this.i.v, null, null, null);
                }
            }
            ut5 ut5Var = this.u;
            if (ut5Var != null) {
                fu5 fu5Var = this.A;
                if (i == 1) {
                    fu5Var.q.a(ut5Var);
                } else {
                    ((zr3) fu5Var.p.b).remove(ut5Var);
                    gz2 gz2Var = this.A.p;
                    Runnable runnable = this.b;
                    if (runnable == null) {
                        gz2Var.getClass();
                    } else {
                        ((zr3) gz2Var.b).remove(runnable);
                    }
                }
                ut5 ut5Var2 = this.u;
                synchronized (ut5Var2.b) {
                    try {
                        ut5Var2.d = true;
                        Thread thread = ut5Var2.a;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Exception unused) {
                    }
                }
                this.u = null;
            }
            au5 au5Var = this.t;
            if (au5Var != null) {
                this.A.n.remove(au5Var);
                this.t.cancel(true);
                this.t = null;
            }
            st5 st5Var = this.s;
            if (st5Var != null) {
                this.A.o.remove(st5Var);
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
                this.A.j.remove(fu5.j(this.d));
            }
        }
    }

    public final void c(Drawable drawable, String str) {
        tt5 tt5Var;
        fu5 fu5Var;
        ArrayList arrayList = this.w;
        ArrayList arrayList2 = this.v;
        if (drawable != null) {
            tt5Var = this;
            bm.g3(new n25(tt5Var, drawable, new ArrayList(arrayList2), new ArrayList(arrayList), str, (byte) 9));
        } else {
            tt5Var = this;
        }
        int i = 0;
        while (true) {
            int size = arrayList2.size();
            fu5Var = tt5Var.A;
            if (i >= size) {
                break;
            }
            fu5Var.k.remove(((ImageReceiver) arrayList2.get(i)).z(tt5Var.m));
            i++;
        }
        arrayList2.clear();
        arrayList.clear();
        String str2 = tt5Var.e;
        if (str2 != null) {
            fu5Var.g.remove(str2);
        }
        String str3 = tt5Var.e;
        if (str3 != null) {
            fu5Var.h.remove(str3);
        }
        String str4 = tt5Var.d;
        if (str4 != null) {
            fu5Var.i.remove(str4);
            fu5Var.j.remove(fu5.j(tt5Var.d));
        }
    }
}
