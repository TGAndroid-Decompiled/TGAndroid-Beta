package defpackage;

import android.graphics.drawable.Drawable;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class gz5 {
    public final sz5 A;
    public Runnable b;
    public boolean c;
    public String d;
    public String e;
    public String f;
    public String g;
    public ufa h;
    public tz5 i;
    public Object j;
    public long k;
    public byte l;
    public int m;
    public int n;
    public int o;
    public File p;
    public File q;
    public File r;
    public fz5 s;
    public nz5 t;
    public hz5 u;
    public boolean a = true;
    public final ArrayList v = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final ArrayList x = new ArrayList();
    public final ArrayList y = new ArrayList();
    public final ArrayList z = new ArrayList();

    public gz5(sz5 sz5Var) {
        this.A = sz5Var;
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
                tz5 tz5Var = this.i;
                if (tz5Var.f != null) {
                    mk4.I(this.o).e(null, null, null, this.i.f, this.g, null);
                } else if (tz5Var.i != null) {
                    mk4.I(this.o).g(this.i.i);
                } else if (tz5Var.h != null) {
                    mk4.I(this.o).e(null, this.i.h, null, null, null, null);
                } else if (tz5Var.v != null) {
                    mk4.I(this.o).e(null, null, this.i.v, null, null, null);
                }
            }
            hz5 hz5Var = this.u;
            if (hz5Var != null) {
                sz5 sz5Var = this.A;
                if (i == 1) {
                    sz5Var.q.a(hz5Var);
                } else {
                    ((qv3) sz5Var.p.b).remove(hz5Var);
                    o13 o13Var = this.A.p;
                    Runnable runnable = this.b;
                    if (runnable == null) {
                        o13Var.getClass();
                    } else {
                        ((qv3) o13Var.b).remove(runnable);
                    }
                }
                hz5 hz5Var2 = this.u;
                synchronized (hz5Var2.b) {
                    try {
                        hz5Var2.d = true;
                        Thread thread = hz5Var2.a;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Exception unused) {
                    }
                }
                this.u = null;
            }
            nz5 nz5Var = this.t;
            if (nz5Var != null) {
                this.A.n.remove(nz5Var);
                this.t.cancel(true);
                this.t = null;
            }
            fz5 fz5Var = this.s;
            if (fz5Var != null) {
                this.A.o.remove(fz5Var);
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
                this.A.j.remove(sz5.j(this.d));
            }
        }
    }

    public final void c(Drawable drawable, String str) {
        gz5 gz5Var;
        sz5 sz5Var;
        ArrayList arrayList = this.w;
        ArrayList arrayList2 = this.v;
        if (drawable != null) {
            gz5Var = this;
            cn.g3(new m75(gz5Var, drawable, new ArrayList(arrayList2), new ArrayList(arrayList), str, (byte) 9));
        } else {
            gz5Var = this;
        }
        int i = 0;
        while (true) {
            int size = arrayList2.size();
            sz5Var = gz5Var.A;
            if (i >= size) {
                break;
            }
            sz5Var.k.remove(((ImageReceiver) arrayList2.get(i)).z(gz5Var.m));
            i++;
        }
        arrayList2.clear();
        arrayList.clear();
        String str2 = gz5Var.e;
        if (str2 != null) {
            sz5Var.g.remove(str2);
        }
        String str3 = gz5Var.e;
        if (str3 != null) {
            sz5Var.h.remove(str3);
        }
        String str4 = gz5Var.d;
        if (str4 != null) {
            sz5Var.i.remove(str4);
            sz5Var.j.remove(sz5.j(gz5Var.d));
        }
    }
}
