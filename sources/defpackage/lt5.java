package defpackage;

import android.graphics.drawable.Drawable;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class lt5 {
    public final xt5 A;
    public Runnable b;
    public boolean c;
    public String d;
    public String e;
    public String f;
    public String g;
    public r6a h;
    public yt5 i;
    public Object j;
    public long k;
    public byte l;
    public int m;
    public int n;
    public int o;
    public File p;
    public File q;
    public File r;
    public kt5 s;
    public st5 t;
    public mt5 u;
    public boolean a = true;
    public final ArrayList v = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final ArrayList x = new ArrayList();
    public final ArrayList y = new ArrayList();
    public final ArrayList z = new ArrayList();

    public lt5(xt5 xt5Var) {
        this.A = xt5Var;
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
                yt5 yt5Var = this.i;
                if (yt5Var.f != null) {
                    og4.I(this.o).e(null, null, null, this.i.f, this.g, null);
                } else if (yt5Var.i != null) {
                    og4.I(this.o).g(this.i.i);
                } else if (yt5Var.h != null) {
                    og4.I(this.o).e(null, this.i.h, null, null, null, null);
                } else if (yt5Var.v != null) {
                    og4.I(this.o).e(null, null, this.i.v, null, null, null);
                }
            }
            mt5 mt5Var = this.u;
            if (mt5Var != null) {
                xt5 xt5Var = this.A;
                if (i == 1) {
                    xt5Var.q.a(mt5Var);
                } else {
                    ((ls3) xt5Var.p.b).remove(mt5Var);
                    ny2 ny2Var = this.A.p;
                    Runnable runnable = this.b;
                    if (runnable == null) {
                        ny2Var.getClass();
                    } else {
                        ((ls3) ny2Var.b).remove(runnable);
                    }
                }
                mt5 mt5Var2 = this.u;
                synchronized (mt5Var2.b) {
                    try {
                        mt5Var2.d = true;
                        Thread thread = mt5Var2.a;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Exception unused) {
                    }
                }
                this.u = null;
            }
            st5 st5Var = this.t;
            if (st5Var != null) {
                this.A.n.remove(st5Var);
                this.t.cancel(true);
                this.t = null;
            }
            kt5 kt5Var = this.s;
            if (kt5Var != null) {
                this.A.o.remove(kt5Var);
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
                this.A.j.remove(xt5.j(this.d));
            }
        }
    }

    public final void c(Drawable drawable, String str) {
        lt5 lt5Var;
        xt5 xt5Var;
        ArrayList arrayList = this.w;
        ArrayList arrayList2 = this.v;
        if (drawable != null) {
            lt5Var = this;
            nm.h3(new i35(lt5Var, drawable, new ArrayList(arrayList2), new ArrayList(arrayList), str, (byte) 9));
        } else {
            lt5Var = this;
        }
        int i = 0;
        while (true) {
            int size = arrayList2.size();
            xt5Var = lt5Var.A;
            if (i >= size) {
                break;
            }
            xt5Var.k.remove(((ImageReceiver) arrayList2.get(i)).z(lt5Var.m));
            i++;
        }
        arrayList2.clear();
        arrayList.clear();
        String str2 = lt5Var.e;
        if (str2 != null) {
            xt5Var.g.remove(str2);
        }
        String str3 = lt5Var.e;
        if (str3 != null) {
            xt5Var.h.remove(str3);
        }
        String str4 = lt5Var.d;
        if (str4 != null) {
            xt5Var.i.remove(str4);
            xt5Var.j.remove(xt5.j(lt5Var.d));
        }
    }
}
