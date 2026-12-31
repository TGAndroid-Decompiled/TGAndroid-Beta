package defpackage;

import android.graphics.drawable.Drawable;
import java.util.ArrayList;
public final class s6 {
    public t6 a;
    public byte b;
    public int c;
    public String d;
    public int e;
    public Drawable f;
    public int g;
    public wue h;
    public float i;
    public Boolean j;
    public Boolean k;
    public byte l;
    public t7 m;
    public ArrayList n;

    public final void a() {
        t6 t6Var = this.a;
        if (this.m == null) {
            int childCount = t6Var.getChildCount();
            ArrayList arrayList = t6Var.e;
            int i = 0;
            if (arrayList != null) {
                int indexOf = arrayList.indexOf(Integer.valueOf(this.b));
                int i2 = 0;
                while (true) {
                    if (i2 >= t6Var.getChildCount()) {
                        break;
                    }
                    Object tag = t6Var.getChildAt(i2).getTag();
                    if (tag instanceof Integer) {
                        if (t6Var.e.indexOf((Integer) tag) > indexOf) {
                            childCount = i2;
                            break;
                        }
                    }
                    i2++;
                }
            }
            t7 e = t6Var.e(childCount, this.b, this.c, null, this.e, this.f, this.g, null, this.h);
            this.m = e;
            e.setVisibility(this.l);
            String str = this.d;
            if (str != null) {
                this.m.setContentDescription(str);
            }
            Boolean bool = this.k;
            if (bool != null) {
                this.m.V = bool.booleanValue();
            }
            Boolean bool2 = this.j;
            if (bool2 != null) {
                this.m.W = bool2.booleanValue();
            }
            this.m.setAlpha(this.i);
            ArrayList arrayList2 = this.n;
            if (arrayList2 != null) {
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    ((yjf) obj).a(this.m);
                }
                this.n = null;
            }
        }
    }

    public final void b(zl1 zl1Var) {
        t7 t7Var = this.m;
        if (t7Var != null) {
            zl1Var.a(t7Var);
            return;
        }
        ArrayList arrayList = this.n;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.n = arrayList;
        }
        arrayList.add(zl1Var);
    }

    public final void c() {
        this.k = Boolean.FALSE;
        t7 t7Var = this.m;
        if (t7Var != null) {
            t7Var.V = false;
        }
    }

    public final void d() {
        this.j = Boolean.TRUE;
        t7 t7Var = this.m;
        if (t7Var != null) {
            t7Var.W = true;
        }
    }

    public final void e(int i) {
        if (this.l != i) {
            this.l = i;
            if (i == 0) {
                a();
            }
            t7 t7Var = this.m;
            if (t7Var != null) {
                t7Var.setVisibility(i);
            }
        }
    }
}
