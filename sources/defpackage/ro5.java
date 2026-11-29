package defpackage;

import android.graphics.drawable.Drawable;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class ro5 {
    public final dp5 A;
    public Runnable b;
    public boolean c;
    public String d;
    public String e;
    public String f;
    public String g;
    public h1a h;
    public ep5 i;
    public Object j;
    public long k;
    public byte l;
    public int m;
    public int n;
    public int o;
    public File p;
    public File q;
    public File r;
    public qo5 s;
    public yo5 t;
    public so5 u;
    public boolean a = true;
    public final ArrayList v = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final ArrayList x = new ArrayList();
    public final ArrayList y = new ArrayList();
    public final ArrayList z = new ArrayList();

    public ro5(dp5 dp5Var) {
        this.A = dp5Var;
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
                ep5 ep5Var = this.i;
                if (ep5Var.f != null) {
                    ad4.G(this.o).e(null, null, null, this.i.f, this.g, null);
                } else if (ep5Var.i != null) {
                    ad4.G(this.o).f(this.i.i);
                } else if (ep5Var.h != null) {
                    ad4.G(this.o).e(null, this.i.h, null, null, null, null);
                } else if (ep5Var.v != null) {
                    ad4.G(this.o).e(null, null, this.i.v, null, null, null);
                }
            }
            so5 so5Var = this.u;
            if (so5Var != null) {
                dp5 dp5Var = this.A;
                if (i == 1) {
                    dp5Var.q.a(so5Var);
                } else {
                    ((dq3) dp5Var.p.b).remove(so5Var);
                    yx2 yx2Var = this.A.p;
                    Runnable runnable = this.b;
                    if (runnable == null) {
                        yx2Var.getClass();
                    } else {
                        ((dq3) yx2Var.b).remove(runnable);
                    }
                }
                so5 so5Var2 = this.u;
                synchronized (so5Var2.b) {
                    try {
                        so5Var2.d = true;
                        Thread thread = so5Var2.a;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Exception unused) {
                    }
                }
                this.u = null;
            }
            yo5 yo5Var = this.t;
            if (yo5Var != null) {
                this.A.n.remove(yo5Var);
                this.t.cancel(true);
                this.t = null;
            }
            qo5 qo5Var = this.s;
            if (qo5Var != null) {
                this.A.o.remove(qo5Var);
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
                this.A.j.remove(dp5.j(this.d));
            }
        }
    }

    public final void c(Drawable drawable, String str) {
        ro5 ro5Var;
        dp5 dp5Var;
        ArrayList arrayList = this.w;
        ArrayList arrayList2 = this.v;
        if (drawable != null) {
            ro5Var = this;
            hm.c3(new my4(ro5Var, drawable, new ArrayList(arrayList2), new ArrayList(arrayList), str, (byte) 8));
        } else {
            ro5Var = this;
        }
        int i = 0;
        while (true) {
            int size = arrayList2.size();
            dp5Var = ro5Var.A;
            if (i >= size) {
                break;
            }
            dp5Var.k.remove(((ImageReceiver) arrayList2.get(i)).A(ro5Var.m));
            i++;
        }
        arrayList2.clear();
        arrayList.clear();
        String str2 = ro5Var.e;
        if (str2 != null) {
            dp5Var.g.remove(str2);
        }
        String str3 = ro5Var.e;
        if (str3 != null) {
            dp5Var.h.remove(str3);
        }
        String str4 = ro5Var.d;
        if (str4 != null) {
            dp5Var.i.remove(str4);
            dp5Var.j.remove(dp5.j(ro5Var.d));
        }
    }
}
