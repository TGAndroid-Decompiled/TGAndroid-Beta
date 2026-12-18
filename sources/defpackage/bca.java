package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
public abstract class bca extends an9 {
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
    public ica f;
    public cu6 h;
    public Timer n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public long y;

    @Override
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        if (i != 0 && i != 2 && i != 3) {
            return false;
        }
        return true;
    }

    public final Object E(int i) {
        int size = this.d.size();
        int size2 = this.L.size();
        ica icaVar = this.f;
        int size3 = icaVar.e.size();
        ArrayList arrayList = icaVar.j;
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
            return icaVar.e.get(i3 - 1);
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
            pj4.g(e, true);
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
            timer2.schedule(new e23(this, str, (byte) 3), 200L, 300L);
        }
    }

    @Override
    public final int b() {
        ica icaVar = this.f;
        this.N = -1;
        int size = this.d.size();
        if (!this.L.isEmpty()) {
            this.N = size;
            size += this.L.size() + 1;
        }
        int size2 = icaVar.e.size();
        if (size2 != 0) {
            size += size2 + 1;
        }
        int size3 = icaVar.j.size();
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
        } else if (E instanceof dz2) {
            return 3;
        } else {
            return 0;
        }
    }

    @Override
    public final void t(defpackage.co9 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bca.t(co9, int):void");
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        cb9 cb9Var;
        View view;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            view = new b3c(16, context, false);
                        } else {
                            js4 js4Var = new js4(context, null);
                            js4Var.setIsSingleCell(true);
                            js4Var.setViewType(29);
                            m7c.h(j6c.X5, null, js4Var);
                            cb9Var = js4Var;
                        }
                    } else {
                        view = new q92(context, (byte) 23);
                        view.setId(9);
                        view.setTag(-33024);
                    }
                    return new co9(view);
                }
                cb9 cb9Var2 = new cb9(context, null);
                cb9Var2.Q0 = true;
                cb9Var2.I0 = true;
                cb9Var = cb9Var2;
            } else {
                og5 og5Var = new og5(26, null, context);
                og5Var.setNoBackground(true);
                cb9Var = og5Var;
            }
        } else {
            cb9 cb9Var3 = new cb9(context, null);
            cb9Var3.Q0 = true;
            cb9Var3.I0 = true;
            cb9Var = cb9Var3;
        }
        view = cb9Var;
        return new co9(view);
    }
}
