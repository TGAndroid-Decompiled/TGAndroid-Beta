package defpackage;

import android.graphics.drawable.Drawable;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class kz5 {
    public final wz5 A;
    public Runnable b;
    public boolean c;
    public String d;
    public String e;
    public String f;
    public String g;
    public tga h;
    public xz5 i;
    public Object j;
    public long k;
    public byte l;
    public int m;
    public int n;
    public int o;
    public File p;
    public File q;
    public File r;
    public jz5 s;
    public rz5 t;
    public lz5 u;
    public boolean a = true;
    public final ArrayList v = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final ArrayList x = new ArrayList();
    public final ArrayList y = new ArrayList();
    public final ArrayList z = new ArrayList();

    public kz5(wz5 wz5Var) {
        this.A = wz5Var;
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
                xz5 xz5Var = this.i;
                if (xz5Var.f != null) {
                    ok4.I(this.o).e(null, null, null, this.i.f, this.g, null);
                } else if (xz5Var.i != null) {
                    ok4.I(this.o).g(this.i.i);
                } else if (xz5Var.h != null) {
                    ok4.I(this.o).e(null, this.i.h, null, null, null, null);
                } else if (xz5Var.v != null) {
                    ok4.I(this.o).e(null, null, this.i.v, null, null, null);
                }
            }
            lz5 lz5Var = this.u;
            if (lz5Var != null) {
                wz5 wz5Var = this.A;
                if (i == 1) {
                    wz5Var.q.a(lz5Var);
                } else {
                    ((sv3) wz5Var.p.b).remove(lz5Var);
                    q13 q13Var = this.A.p;
                    Runnable runnable = this.b;
                    if (runnable == null) {
                        q13Var.getClass();
                    } else {
                        ((sv3) q13Var.b).remove(runnable);
                    }
                }
                lz5 lz5Var2 = this.u;
                synchronized (lz5Var2.b) {
                    try {
                        lz5Var2.d = true;
                        Thread thread = lz5Var2.a;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Exception unused) {
                    }
                }
                this.u = null;
            }
            rz5 rz5Var = this.t;
            if (rz5Var != null) {
                this.A.n.remove(rz5Var);
                this.t.cancel(true);
                this.t = null;
            }
            jz5 jz5Var = this.s;
            if (jz5Var != null) {
                this.A.o.remove(jz5Var);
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
                this.A.j.remove(wz5.j(this.d));
            }
        }
    }

    public final void c(Drawable drawable, String str) {
        kz5 kz5Var;
        wz5 wz5Var;
        ArrayList arrayList = this.w;
        ArrayList arrayList2 = this.v;
        if (drawable != null) {
            kz5Var = this;
            cn.g3(new p75(kz5Var, drawable, new ArrayList(arrayList2), new ArrayList(arrayList), str, (byte) 9));
        } else {
            kz5Var = this;
        }
        int i = 0;
        while (true) {
            int size = arrayList2.size();
            wz5Var = kz5Var.A;
            if (i >= size) {
                break;
            }
            wz5Var.k.remove(((ImageReceiver) arrayList2.get(i)).z(kz5Var.m));
            i++;
        }
        arrayList2.clear();
        arrayList.clear();
        String str2 = kz5Var.e;
        if (str2 != null) {
            wz5Var.g.remove(str2);
        }
        String str3 = kz5Var.e;
        if (str3 != null) {
            wz5Var.h.remove(str3);
        }
        String str4 = kz5Var.d;
        if (str4 != null) {
            wz5Var.i.remove(str4);
            wz5Var.j.remove(wz5.j(kz5Var.d));
        }
    }
}
