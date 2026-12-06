package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
public abstract class n2a extends be9 {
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
    public u2a f;
    public qm6 h;
    public Timer n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public long y;

    @Override
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        if (i != 0 && i != 2 && i != 3) {
            return false;
        }
        return true;
    }

    public final Object E(int i) {
        int size = this.d.size();
        int size2 = this.I.size();
        u2a u2aVar = this.f;
        int size3 = u2aVar.e.size();
        ArrayList arrayList = u2aVar.j;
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
            return u2aVar.e.get(i3 - 1);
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
            if4.g(e, true);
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
            timer2.schedule(new k03(this, str, (byte) 3), 200L, 300L);
        }
    }

    @Override
    public final int b() {
        u2a u2aVar = this.f;
        this.K = -1;
        int size = this.d.size();
        if (!this.I.isEmpty()) {
            this.K = size;
            size += this.I.size() + 1;
        }
        int size2 = u2aVar.e.size();
        if (size2 != 0) {
            size += size2 + 1;
        }
        int size3 = u2aVar.j.size();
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
        } else if (E instanceof kx2) {
            return 3;
        } else {
            return 0;
        }
    }

    @Override
    public final void t(defpackage.ef9 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n2a.t(ef9, int):void");
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        c29 c29Var;
        View view;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            view = new ksb(16, context, false);
                        } else {
                            wn4 wn4Var = new wn4(context, null);
                            wn4Var.setIsSingleCell(true);
                            wn4Var.setViewType(29);
                            qwb.h(svb.d6, null, wn4Var);
                            c29Var = wn4Var;
                        }
                    } else {
                        view = new m82(context, (byte) 23);
                        view.setId(9);
                        view.setTag(-33024);
                    }
                    return new ef9(view);
                }
                c29 c29Var2 = new c29(context, null);
                c29Var2.N0 = true;
                c29Var2.F0 = true;
                c29Var = c29Var2;
            } else {
                w95 w95Var = new w95(26, null, context);
                w95Var.setNoBackground(true);
                c29Var = w95Var;
            }
        } else {
            c29 c29Var3 = new c29(context, null);
            c29Var3.N0 = true;
            c29Var3.F0 = true;
            c29Var = c29Var3;
        }
        view = c29Var;
        return new ef9(view);
    }
}
