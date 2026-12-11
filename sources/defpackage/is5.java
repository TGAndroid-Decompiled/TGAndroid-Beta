package defpackage;

import android.graphics.drawable.Drawable;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class is5 {
    public final us5 A;
    public Runnable b;
    public boolean c;
    public String d;
    public String e;
    public String f;
    public String g;
    public d6a h;
    public vs5 i;
    public Object j;
    public long k;
    public byte l;
    public int m;
    public int n;
    public int o;
    public File p;
    public File q;
    public File r;
    public hs5 s;
    public ps5 t;
    public js5 u;
    public boolean a = true;
    public final ArrayList v = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final ArrayList x = new ArrayList();
    public final ArrayList y = new ArrayList();
    public final ArrayList z = new ArrayList();

    public is5(us5 us5Var) {
        this.A = us5Var;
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
                vs5 vs5Var = this.i;
                if (vs5Var.f != null) {
                    gf4.H(this.o).e(null, null, null, this.i.f, this.g, null);
                } else if (vs5Var.i != null) {
                    gf4.H(this.o).g(this.i.i);
                } else if (vs5Var.h != null) {
                    gf4.H(this.o).e(null, this.i.h, null, null, null, null);
                } else if (vs5Var.v != null) {
                    gf4.H(this.o).e(null, null, this.i.v, null, null, null);
                }
            }
            js5 js5Var = this.u;
            if (js5Var != null) {
                us5 us5Var = this.A;
                if (i == 1) {
                    us5Var.q.a(js5Var);
                } else {
                    ((fr3) us5Var.p.b).remove(js5Var);
                    wy2 wy2Var = this.A.p;
                    Runnable runnable = this.b;
                    if (runnable == null) {
                        wy2Var.getClass();
                    } else {
                        ((fr3) wy2Var.b).remove(runnable);
                    }
                }
                js5 js5Var2 = this.u;
                synchronized (js5Var2.b) {
                    try {
                        js5Var2.d = true;
                        Thread thread = js5Var2.a;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Exception unused) {
                    }
                }
                this.u = null;
            }
            ps5 ps5Var = this.t;
            if (ps5Var != null) {
                this.A.n.remove(ps5Var);
                this.t.cancel(true);
                this.t = null;
            }
            hs5 hs5Var = this.s;
            if (hs5Var != null) {
                this.A.o.remove(hs5Var);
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
                this.A.j.remove(us5.j(this.d));
            }
        }
    }

    public final void c(Drawable drawable, String str) {
        is5 is5Var;
        us5 us5Var;
        ArrayList arrayList = this.w;
        ArrayList arrayList2 = this.v;
        if (drawable != null) {
            is5Var = this;
            am.f3(new v15(is5Var, drawable, new ArrayList(arrayList2), new ArrayList(arrayList), str, (byte) 8));
        } else {
            is5Var = this;
        }
        int i = 0;
        while (true) {
            int size = arrayList2.size();
            us5Var = is5Var.A;
            if (i >= size) {
                break;
            }
            us5Var.k.remove(((ImageReceiver) arrayList2.get(i)).A(is5Var.m));
            i++;
        }
        arrayList2.clear();
        arrayList.clear();
        String str2 = is5Var.e;
        if (str2 != null) {
            us5Var.g.remove(str2);
        }
        String str3 = is5Var.e;
        if (str3 != null) {
            us5Var.h.remove(str3);
        }
        String str4 = is5Var.d;
        if (str4 != null) {
            us5Var.i.remove(str4);
            us5Var.j.remove(us5.j(is5Var.d));
        }
    }
}
