package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
public abstract class pda extends to9 {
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
    public wda f;
    public mv6 h;
    public Timer n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public long y;

    @Override
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        if (i != 0 && i != 2 && i != 3) {
            return false;
        }
        return true;
    }

    public final Object E(int i) {
        int size = this.d.size();
        int size2 = this.L.size();
        wda wdaVar = this.f;
        int size3 = wdaVar.e.size();
        ArrayList arrayList = wdaVar.j;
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
            return wdaVar.e.get(i3 - 1);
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
            tk4.g(e, true);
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
            timer2.schedule(new g33((gz2) this, str, (byte) 3), 200L, 300L);
        }
    }

    @Override
    public final int b() {
        wda wdaVar = this.f;
        this.N = -1;
        int size = this.d.size();
        if (!this.L.isEmpty()) {
            this.N = size;
            size += this.L.size() + 1;
        }
        int size2 = wdaVar.e.size();
        if (size2 != 0) {
            size += size2 + 1;
        }
        int size3 = wdaVar.j.size();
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
        } else if (E instanceof g03) {
            return 3;
        } else {
            return 0;
        }
    }

    @Override
    public final void t(defpackage.vp9 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pda.t(vp9, int):void");
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        tc9 tc9Var;
        View view;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            view = new c5c(16, context, false);
                        } else {
                            pt4 pt4Var = new pt4(context, null);
                            pt4Var.setIsSingleCell(true);
                            pt4Var.setViewType(29);
                            n9c.h(l8c.X5, null, pt4Var);
                            tc9Var = pt4Var;
                        }
                    } else {
                        view = new na2(context, (byte) 23);
                        view.setId(9);
                        view.setTag(-33024);
                    }
                    return new vp9(view);
                }
                tc9 tc9Var2 = new tc9(context, null);
                tc9Var2.Q0 = true;
                tc9Var2.I0 = true;
                tc9Var = tc9Var2;
            } else {
                vh5 vh5Var = new vh5(26, null, context);
                vh5Var.setNoBackground(true);
                tc9Var = vh5Var;
            }
        } else {
            tc9 tc9Var3 = new tc9(context, null);
            tc9Var3.Q0 = true;
            tc9Var3.I0 = true;
            tc9Var = tc9Var3;
        }
        view = tc9Var;
        return new vp9(view);
    }
}
