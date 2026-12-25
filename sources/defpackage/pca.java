package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
public abstract class pca extends tn9 {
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
    public wca f;
    public jv6 h;
    public Timer n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public long y;

    @Override
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        if (i != 0 && i != 2 && i != 3) {
            return false;
        }
        return true;
    }

    public final Object E(int i) {
        int size = this.d.size();
        int size2 = this.L.size();
        wca wcaVar = this.f;
        int size3 = wcaVar.e.size();
        ArrayList arrayList = wcaVar.j;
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
            return wcaVar.e.get(i3 - 1);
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
            rk4.g(e, true);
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
            timer2.schedule(new e33((ez2) this, str, (byte) 3), 200L, 300L);
        }
    }

    @Override
    public final int b() {
        wca wcaVar = this.f;
        this.N = -1;
        int size = this.d.size();
        if (!this.L.isEmpty()) {
            this.N = size;
            size += this.L.size() + 1;
        }
        int size2 = wcaVar.e.size();
        if (size2 != 0) {
            size += size2 + 1;
        }
        int size3 = wcaVar.j.size();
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
        } else if (E instanceof e03) {
            return 3;
        } else {
            return 0;
        }
    }

    @Override
    public final void t(defpackage.vo9 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pca.t(vo9, int):void");
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        ub9 ub9Var;
        View view;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            view = new w3c(16, context, false);
                        } else {
                            nt4 nt4Var = new nt4(context, null);
                            nt4Var.setIsSingleCell(true);
                            nt4Var.setViewType(29);
                            f8c.h(d7c.X5, null, nt4Var);
                            ub9Var = nt4Var;
                        }
                    } else {
                        view = new la2(context, (byte) 23);
                        view.setId(9);
                        view.setTag(-33024);
                    }
                    return new vo9(view);
                }
                ub9 ub9Var2 = new ub9(context, null);
                ub9Var2.Q0 = true;
                ub9Var2.I0 = true;
                ub9Var = ub9Var2;
            } else {
                rh5 rh5Var = new rh5(26, null, context);
                rh5Var.setNoBackground(true);
                ub9Var = rh5Var;
            }
        } else {
            ub9 ub9Var3 = new ub9(context, null);
            ub9Var3.Q0 = true;
            ub9Var3.I0 = true;
            ub9Var = ub9Var3;
        }
        view = ub9Var;
        return new vo9(view);
    }
}
