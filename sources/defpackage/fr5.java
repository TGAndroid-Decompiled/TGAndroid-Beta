package defpackage;

import android.graphics.drawable.Drawable;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class fr5 {
    public final rr5 A;
    public Runnable b;
    public boolean c;
    public String d;
    public String e;
    public String f;
    public String g;
    public r5a h;
    public sr5 i;
    public Object j;
    public long k;
    public byte l;
    public int m;
    public int n;
    public int o;
    public File p;
    public File q;
    public File r;
    public er5 s;
    public mr5 t;
    public gr5 u;
    public boolean a = true;
    public final ArrayList v = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final ArrayList x = new ArrayList();
    public final ArrayList y = new ArrayList();
    public final ArrayList z = new ArrayList();

    public fr5(rr5 rr5Var) {
        this.A = rr5Var;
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
                sr5 sr5Var = this.i;
                if (sr5Var.f != null) {
                    df4.H(this.o).e(null, null, null, this.i.f, this.g, null);
                } else if (sr5Var.i != null) {
                    df4.H(this.o).g(this.i.i);
                } else if (sr5Var.h != null) {
                    df4.H(this.o).e(null, this.i.h, null, null, null, null);
                } else if (sr5Var.v != null) {
                    df4.H(this.o).e(null, null, this.i.v, null, null, null);
                }
            }
            gr5 gr5Var = this.u;
            if (gr5Var != null) {
                rr5 rr5Var = this.A;
                if (i == 1) {
                    rr5Var.q.a(gr5Var);
                } else {
                    ((dr3) rr5Var.p.b).remove(gr5Var);
                    uy2 uy2Var = this.A.p;
                    Runnable runnable = this.b;
                    if (runnable == null) {
                        uy2Var.getClass();
                    } else {
                        ((dr3) uy2Var.b).remove(runnable);
                    }
                }
                gr5 gr5Var2 = this.u;
                synchronized (gr5Var2.b) {
                    try {
                        gr5Var2.d = true;
                        Thread thread = gr5Var2.a;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Exception unused) {
                    }
                }
                this.u = null;
            }
            mr5 mr5Var = this.t;
            if (mr5Var != null) {
                this.A.n.remove(mr5Var);
                this.t.cancel(true);
                this.t = null;
            }
            er5 er5Var = this.s;
            if (er5Var != null) {
                this.A.o.remove(er5Var);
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
                this.A.j.remove(rr5.j(this.d));
            }
        }
    }

    public final void c(Drawable drawable, String str) {
        fr5 fr5Var;
        rr5 rr5Var;
        ArrayList arrayList = this.w;
        ArrayList arrayList2 = this.v;
        if (drawable != null) {
            fr5Var = this;
            ul.e3(new r05(fr5Var, drawable, new ArrayList(arrayList2), new ArrayList(arrayList), str, (byte) 8));
        } else {
            fr5Var = this;
        }
        int i = 0;
        while (true) {
            int size = arrayList2.size();
            rr5Var = fr5Var.A;
            if (i >= size) {
                break;
            }
            rr5Var.k.remove(((ImageReceiver) arrayList2.get(i)).A(fr5Var.m));
            i++;
        }
        arrayList2.clear();
        arrayList.clear();
        String str2 = fr5Var.e;
        if (str2 != null) {
            rr5Var.g.remove(str2);
        }
        String str3 = fr5Var.e;
        if (str3 != null) {
            rr5Var.h.remove(str3);
        }
        String str4 = fr5Var.d;
        if (str4 != null) {
            rr5Var.i.remove(str4);
            rr5Var.j.remove(rr5.j(fr5Var.d));
        }
    }
}
