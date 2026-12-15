package defpackage;

import android.graphics.drawable.Drawable;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class gt5 {
    public final st5 A;
    public Runnable b;
    public boolean c;
    public String d;
    public String e;
    public String f;
    public String g;
    public l7a h;
    public tt5 i;
    public Object j;
    public long k;
    public byte l;
    public int m;
    public int n;
    public int o;
    public File p;
    public File q;
    public File r;
    public ft5 s;
    public nt5 t;
    public ht5 u;
    public boolean a = true;
    public final ArrayList v = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final ArrayList x = new ArrayList();
    public final ArrayList y = new ArrayList();
    public final ArrayList z = new ArrayList();

    public gt5(st5 st5Var) {
        this.A = st5Var;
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
                tt5 tt5Var = this.i;
                if (tt5Var.f != null) {
                    xf4.H(this.o).e(null, null, null, this.i.f, this.g, null);
                } else if (tt5Var.i != null) {
                    xf4.H(this.o).g(this.i.i);
                } else if (tt5Var.h != null) {
                    xf4.H(this.o).e(null, this.i.h, null, null, null, null);
                } else if (tt5Var.v != null) {
                    xf4.H(this.o).e(null, null, this.i.v, null, null, null);
                }
            }
            ht5 ht5Var = this.u;
            if (ht5Var != null) {
                st5 st5Var = this.A;
                if (i == 1) {
                    st5Var.q.a(ht5Var);
                } else {
                    ((wr3) st5Var.p.b).remove(ht5Var);
                    jz2 jz2Var = this.A.p;
                    Runnable runnable = this.b;
                    if (runnable == null) {
                        jz2Var.getClass();
                    } else {
                        ((wr3) jz2Var.b).remove(runnable);
                    }
                }
                ht5 ht5Var2 = this.u;
                synchronized (ht5Var2.b) {
                    try {
                        ht5Var2.d = true;
                        Thread thread = ht5Var2.a;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Exception unused) {
                    }
                }
                this.u = null;
            }
            nt5 nt5Var = this.t;
            if (nt5Var != null) {
                this.A.n.remove(nt5Var);
                this.t.cancel(true);
                this.t = null;
            }
            ft5 ft5Var = this.s;
            if (ft5Var != null) {
                this.A.o.remove(ft5Var);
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
                this.A.j.remove(st5.j(this.d));
            }
        }
    }

    public final void c(Drawable drawable, String str) {
        gt5 gt5Var;
        st5 st5Var;
        ArrayList arrayList = this.w;
        ArrayList arrayList2 = this.v;
        if (drawable != null) {
            gt5Var = this;
            bm.f3(new m25(gt5Var, drawable, new ArrayList(arrayList2), new ArrayList(arrayList), str, (byte) 8));
        } else {
            gt5Var = this;
        }
        int i = 0;
        while (true) {
            int size = arrayList2.size();
            st5Var = gt5Var.A;
            if (i >= size) {
                break;
            }
            st5Var.k.remove(((ImageReceiver) arrayList2.get(i)).A(gt5Var.m));
            i++;
        }
        arrayList2.clear();
        arrayList.clear();
        String str2 = gt5Var.e;
        if (str2 != null) {
            st5Var.g.remove(str2);
        }
        String str3 = gt5Var.e;
        if (str3 != null) {
            st5Var.h.remove(str3);
        }
        String str4 = gt5Var.d;
        if (str4 != null) {
            st5Var.i.remove(str4);
            st5Var.j.remove(st5.j(gt5Var.d));
        }
    }
}
