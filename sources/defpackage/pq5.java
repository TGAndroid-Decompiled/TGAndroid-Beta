package defpackage;

import android.graphics.drawable.Drawable;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class pq5 {
    public final br5 A;
    public Runnable b;
    public boolean c;
    public String d;
    public String e;
    public String f;
    public String g;
    public y3a h;
    public cr5 i;
    public Object j;
    public long k;
    public byte l;
    public int m;
    public int n;
    public int o;
    public File p;
    public File q;
    public File r;
    public oq5 s;
    public wq5 t;
    public qq5 u;
    public boolean a = true;
    public final ArrayList v = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final ArrayList x = new ArrayList();
    public final ArrayList y = new ArrayList();
    public final ArrayList z = new ArrayList();

    public pq5(br5 br5Var) {
        this.A = br5Var;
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
                cr5 cr5Var = this.i;
                if (cr5Var.f != null) {
                    pe4.H(this.o).e(null, null, null, this.i.f, this.g, null);
                } else if (cr5Var.i != null) {
                    pe4.H(this.o).g(this.i.i);
                } else if (cr5Var.h != null) {
                    pe4.H(this.o).e(null, this.i.h, null, null, null, null);
                } else if (cr5Var.v != null) {
                    pe4.H(this.o).e(null, null, this.i.v, null, null, null);
                }
            }
            qq5 qq5Var = this.u;
            if (qq5Var != null) {
                br5 br5Var = this.A;
                if (i == 1) {
                    br5Var.q.a(qq5Var);
                } else {
                    ((xq3) br5Var.p.b).remove(qq5Var);
                    py2 py2Var = this.A.p;
                    Runnable runnable = this.b;
                    if (runnable == null) {
                        py2Var.getClass();
                    } else {
                        ((xq3) py2Var.b).remove(runnable);
                    }
                }
                qq5 qq5Var2 = this.u;
                synchronized (qq5Var2.b) {
                    try {
                        qq5Var2.d = true;
                        Thread thread = qq5Var2.a;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Exception unused) {
                    }
                }
                this.u = null;
            }
            wq5 wq5Var = this.t;
            if (wq5Var != null) {
                this.A.n.remove(wq5Var);
                this.t.cancel(true);
                this.t = null;
            }
            oq5 oq5Var = this.s;
            if (oq5Var != null) {
                this.A.o.remove(oq5Var);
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
                this.A.j.remove(br5.j(this.d));
            }
        }
    }

    public final void c(Drawable drawable, String str) {
        pq5 pq5Var;
        br5 br5Var;
        ArrayList arrayList = this.w;
        ArrayList arrayList2 = this.v;
        if (drawable != null) {
            pq5Var = this;
            ol.d3(new b05(pq5Var, drawable, new ArrayList(arrayList2), new ArrayList(arrayList), str, (byte) 8));
        } else {
            pq5Var = this;
        }
        int i = 0;
        while (true) {
            int size = arrayList2.size();
            br5Var = pq5Var.A;
            if (i >= size) {
                break;
            }
            br5Var.k.remove(((ImageReceiver) arrayList2.get(i)).A(pq5Var.m));
            i++;
        }
        arrayList2.clear();
        arrayList.clear();
        String str2 = pq5Var.e;
        if (str2 != null) {
            br5Var.g.remove(str2);
        }
        String str3 = pq5Var.e;
        if (str3 != null) {
            br5Var.h.remove(str3);
        }
        String str4 = pq5Var.d;
        if (str4 != null) {
            br5Var.i.remove(str4);
            br5Var.j.remove(br5.j(pq5Var.d));
        }
    }
}
