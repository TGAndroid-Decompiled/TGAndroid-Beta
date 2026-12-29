package defpackage;

import android.graphics.drawable.Drawable;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class nt5 {
    public final zt5 A;
    public Runnable b;
    public boolean c;
    public String d;
    public String e;
    public String f;
    public String g;
    public n8a h;
    public au5 i;
    public Object j;
    public long k;
    public byte l;
    public int m;
    public int n;
    public int o;
    public File p;
    public File q;
    public File r;
    public mt5 s;
    public ut5 t;
    public ot5 u;
    public boolean a = true;
    public final ArrayList v = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final ArrayList x = new ArrayList();
    public final ArrayList y = new ArrayList();
    public final ArrayList z = new ArrayList();

    public nt5(zt5 zt5Var) {
        this.A = zt5Var;
    }

    public final void a(ImageReceiver imageReceiver, String str, String str2, int i, int i2) {
        ArrayList arrayList = this.v;
        int indexOf = arrayList.indexOf(imageReceiver);
        ArrayList arrayList2 = this.w;
        if (indexOf >= 0 && Objects.equals(((ImageReceiver) arrayList.get(indexOf)).U, str)) {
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
                au5 au5Var = this.i;
                if (au5Var.f != null) {
                    pg4.I(this.o).e(null, null, null, this.i.f, this.g, null);
                } else if (au5Var.i != null) {
                    pg4.I(this.o).g(this.i.i);
                } else if (au5Var.h != null) {
                    pg4.I(this.o).e(null, this.i.h, null, null, null, null);
                } else if (au5Var.v != null) {
                    pg4.I(this.o).e(null, null, this.i.v, null, null, null);
                }
            }
            ot5 ot5Var = this.u;
            if (ot5Var != null) {
                zt5 zt5Var = this.A;
                if (i == 1) {
                    zt5Var.q.a(ot5Var);
                } else {
                    ((ms3) zt5Var.p.b).remove(ot5Var);
                    py2 py2Var = this.A.p;
                    Runnable runnable = this.b;
                    if (runnable == null) {
                        py2Var.getClass();
                    } else {
                        ((ms3) py2Var.b).remove(runnable);
                    }
                }
                ot5 ot5Var2 = this.u;
                synchronized (ot5Var2.b) {
                    try {
                        ot5Var2.d = true;
                        Thread thread = ot5Var2.a;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Exception unused) {
                    }
                }
                this.u = null;
            }
            ut5 ut5Var = this.t;
            if (ut5Var != null) {
                this.A.n.remove(ut5Var);
                this.t.cancel(true);
                this.t = null;
            }
            mt5 mt5Var = this.s;
            if (mt5Var != null) {
                this.A.o.remove(mt5Var);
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
                this.A.j.remove(zt5.j(this.d));
            }
        }
    }

    public final void c(Drawable drawable, String str) {
        nt5 nt5Var;
        zt5 zt5Var;
        ArrayList arrayList = this.w;
        ArrayList arrayList2 = this.v;
        if (drawable != null) {
            nt5Var = this;
            nm.h3(new j35(nt5Var, drawable, new ArrayList(arrayList2), new ArrayList(arrayList), str, (byte) 9));
        } else {
            nt5Var = this;
        }
        int i = 0;
        while (true) {
            int size = arrayList2.size();
            zt5Var = nt5Var.A;
            if (i >= size) {
                break;
            }
            zt5Var.k.remove(((ImageReceiver) arrayList2.get(i)).z(nt5Var.m));
            i++;
        }
        arrayList2.clear();
        arrayList.clear();
        String str2 = nt5Var.e;
        if (str2 != null) {
            zt5Var.g.remove(str2);
        }
        String str3 = nt5Var.e;
        if (str3 != null) {
            zt5Var.h.remove(str3);
        }
        String str4 = nt5Var.d;
        if (str4 != null) {
            zt5Var.i.remove(str4);
            zt5Var.j.remove(zt5.j(nt5Var.d));
        }
    }
}
