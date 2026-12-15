package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
public abstract class l4a extends fg9 {
    public boolean E;
    public int F;
    public int G;
    public ArrayList H;
    public ArrayList I;
    public String J;
    public int K;
    public Context c;
    public ArrayList d;
    public ArrayList e;
    public s4a f;
    public wo6 h;
    public Timer n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public long y;

    @Override
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
        if (i != 0 && i != 2 && i != 3) {
            return false;
        }
        return true;
    }

    public final Object E(int i) {
        int size = this.d.size();
        int size2 = this.I.size();
        s4a s4aVar = this.f;
        int size3 = s4aVar.e.size();
        ArrayList arrayList = s4aVar.j;
        int size4 = arrayList.size();
        if (i >= 0 && i < size) {
            return this.d.get(i);
        }
        int i2 = i - size;
        if (size2 > 0) {
            if (i2 != 0) {
                if (i2 > 0 && i2 <= size2) {
                    return this.I.get(i2 - 1);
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
            return s4aVar.e.get(i3 - 1);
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
            cg4.g(e, true);
        }
        this.d.clear();
        this.I.clear();
        this.e.clear();
        if (this.r) {
            this.f.g(null, true, false, this.s, this.w, this.y, this.x, 0, 0);
        }
        f();
        if (!TextUtils.isEmpty(str)) {
            Timer timer2 = new Timer();
            this.n = timer2;
            timer2.schedule(new z03(this, str, (byte) 3), 200L, 300L);
        }
    }

    @Override
    public final int b() {
        s4a s4aVar = this.f;
        this.K = -1;
        int size = this.d.size();
        if (!this.I.isEmpty()) {
            this.K = size;
            size += this.I.size() + 1;
        }
        int size2 = s4aVar.e.size();
        if (size2 != 0) {
            size += size2 + 1;
        }
        int size3 = s4aVar.j.size();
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
        } else if (E instanceof yx2) {
            return 3;
        } else {
            return 0;
        }
    }

    @Override
    public final void t(defpackage.hh9 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l4a.t(hh9, int):void");
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        k49 k49Var;
        View view;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            view = new avb(16, context, false);
                        } else {
                            ro4 ro4Var = new ro4(context, null);
                            ro4Var.setIsSingleCell(true);
                            ro4Var.setViewType(29);
                            izb.h(gyb.X5, null, ro4Var);
                            k49Var = ro4Var;
                        }
                    } else {
                        view = new n82(context, (byte) 23);
                        view.setId(9);
                        view.setTag(-33024);
                    }
                    return new hh9(view);
                }
                k49 k49Var2 = new k49(context, null);
                k49Var2.N0 = true;
                k49Var2.F0 = true;
                k49Var = k49Var2;
            } else {
                yb5 yb5Var = new yb5(26, null, context);
                yb5Var.setNoBackground(true);
                k49Var = yb5Var;
            }
        } else {
            k49 k49Var3 = new k49(context, null);
            k49Var3.N0 = true;
            k49Var3.F0 = true;
            k49Var = k49Var3;
        }
        view = k49Var;
        return new hh9(view);
    }
}
