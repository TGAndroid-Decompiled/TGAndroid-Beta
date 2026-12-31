package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
public abstract class lz9 extends qb9 {
    public boolean H;
    public int I;
    public int J;
    public ArrayList K;
    public ArrayList L;
    public String M;
    public int N;
    public Context c;
    public ArrayList d;
    public ArrayList e;
    public sz9 f;
    public bm6 h;
    public Timer n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public long y;

    @Override
    public final boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
        if (i != 0 && i != 2 && i != 3) {
            return false;
        }
        return true;
    }

    public final Object E(int i) {
        int size = this.d.size();
        int size2 = this.L.size();
        sz9 sz9Var = this.f;
        int size3 = sz9Var.e.size();
        ArrayList arrayList = sz9Var.j;
        int size4 = arrayList.size();
        if (i >= 0 && i < size) {
            return this.d.get(i);
        }
        int i2 = i - size;
        if (size2 > 0) {
            if (i2 != 0) {
                if (i2 > 0 && i2 <= size2) {
                    return this.L.get(i2 - 1);
                }
                i2 -= size2 + 1;
            } else {
                return null;
            }
        }
        if (i2 >= 0 && i2 < size4) {
            return arrayList.get(i2);
        }
        int i3 = i2 - size4;
        if (i3 > 0 && i3 <= size3) {
            return sz9Var.e.get(i3 - 1);
        }
        return null;
    }

    public abstract void F();

    public final void G(String str) {
        try {
            Timer timer = this.n;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
        this.d.clear();
        this.L.clear();
        this.e.clear();
        if (this.r) {
            this.f.g(null, true, false, this.s, this.w, this.y, this.x, 0, 0);
        }
        f();
        if (!TextUtils.isEmpty(str)) {
            Timer timer2 = new Timer();
            this.n = timer2;
            timer2.schedule(new qy2(this, str, (byte) 3), 200L, 300L);
        }
    }

    @Override
    public final int b() {
        sz9 sz9Var = this.f;
        this.N = -1;
        int size = this.d.size();
        if (!this.L.isEmpty()) {
            this.N = size;
            size += this.L.size() + 1;
        }
        int size2 = sz9Var.e.size();
        if (size2 != 0) {
            size += size2 + 1;
        }
        int size3 = sz9Var.j.size();
        if (size3 != 0) {
            return size + size3;
        }
        return size;
    }

    @Override
    public final int d(int i) {
        Object E = E(i);
        if (E == null) {
            return 1;
        }
        if (E instanceof String) {
            if ("section".equals((String) E)) {
                return 1;
            }
            return 2;
        } else if (E instanceof rv2) {
            return 3;
        } else {
            return 0;
        }
    }

    @Override
    public final void t(defpackage.rc9 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lz9.t(rc9, int):void");
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        f09 f09Var;
        View view;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            view = new rre(16, context, false);
                        } else {
                            zm4 zm4Var = new zm4(context, null);
                            zm4Var.setIsSingleCell(true);
                            zm4Var.setViewType(29);
                            bwe.h(ave.X5, null, zm4Var);
                            f09Var = zm4Var;
                        }
                    } else {
                        view = new b72(context, (byte) 24);
                        view.setId(9);
                        view.setTag(-33024);
                    }
                    return new rc9(view);
                }
                f09 f09Var2 = new f09(context, null);
                f09Var2.Q0 = true;
                f09Var2.I0 = true;
                f09Var = f09Var2;
            } else {
                qa5 qa5Var = new qa5(26, null, context);
                qa5Var.setNoBackground(true);
                f09Var = qa5Var;
            }
        } else {
            f09 f09Var3 = new f09(context, null);
            f09Var3.Q0 = true;
            f09Var3.I0 = true;
            f09Var = f09Var3;
        }
        view = f09Var;
        return new rc9(view);
    }
}
