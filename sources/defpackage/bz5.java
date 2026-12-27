package defpackage;

import android.graphics.drawable.Drawable;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class bz5 {
    public final nz5 A;
    public Runnable b;
    public boolean c;
    public String d;
    public String e;
    public String f;
    public String g;
    public mga h;
    public oz5 i;
    public Object j;
    public long k;
    public byte l;
    public int m;
    public int n;
    public int o;
    public File p;
    public File q;
    public File r;
    public az5 s;
    public iz5 t;
    public cz5 u;
    public boolean a = true;
    public final ArrayList v = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final ArrayList x = new ArrayList();
    public final ArrayList y = new ArrayList();
    public final ArrayList z = new ArrayList();

    public bz5(nz5 nz5Var) {
        this.A = nz5Var;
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
                oz5 oz5Var = this.i;
                if (oz5Var.f != null) {
                    hk4.I(this.o).e(null, null, null, this.i.f, this.g, null);
                } else if (oz5Var.i != null) {
                    hk4.I(this.o).g(this.i.i);
                } else if (oz5Var.h != null) {
                    hk4.I(this.o).e(null, this.i.h, null, null, null, null);
                } else if (oz5Var.v != null) {
                    hk4.I(this.o).e(null, null, this.i.v, null, null, null);
                }
            }
            cz5 cz5Var = this.u;
            if (cz5Var != null) {
                nz5 nz5Var = this.A;
                if (i == 1) {
                    nz5Var.q.a(cz5Var);
                } else {
                    ((mv3) nz5Var.p.b).remove(cz5Var);
                    i13 i13Var = this.A.p;
                    Runnable runnable = this.b;
                    if (runnable == null) {
                        i13Var.getClass();
                    } else {
                        ((mv3) i13Var.b).remove(runnable);
                    }
                }
                cz5 cz5Var2 = this.u;
                synchronized (cz5Var2.b) {
                    try {
                        cz5Var2.d = true;
                        Thread thread = cz5Var2.a;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Exception unused) {
                    }
                }
                this.u = null;
            }
            iz5 iz5Var = this.t;
            if (iz5Var != null) {
                this.A.n.remove(iz5Var);
                this.t.cancel(true);
                this.t = null;
            }
            az5 az5Var = this.s;
            if (az5Var != null) {
                this.A.o.remove(az5Var);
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
                this.A.j.remove(nz5.j(this.d));
            }
        }
    }

    public final void c(Drawable drawable, String str) {
        bz5 bz5Var;
        nz5 nz5Var;
        ArrayList arrayList = this.w;
        ArrayList arrayList2 = this.v;
        if (drawable != null) {
            bz5Var = this;
            an.h3(new j75(bz5Var, drawable, new ArrayList(arrayList2), new ArrayList(arrayList), str, (byte) 9));
        } else {
            bz5Var = this;
        }
        int i = 0;
        while (true) {
            int size = arrayList2.size();
            nz5Var = bz5Var.A;
            if (i >= size) {
                break;
            }
            nz5Var.k.remove(((ImageReceiver) arrayList2.get(i)).z(bz5Var.m));
            i++;
        }
        arrayList2.clear();
        arrayList.clear();
        String str2 = bz5Var.e;
        if (str2 != null) {
            nz5Var.g.remove(str2);
        }
        String str3 = bz5Var.e;
        if (str3 != null) {
            nz5Var.h.remove(str3);
        }
        String str4 = bz5Var.d;
        if (str4 != null) {
            nz5Var.i.remove(str4);
            nz5Var.j.remove(nz5.j(bz5Var.d));
        }
    }
}
