package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
public abstract class c2a extends sd9 {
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
    public j2a f;
    public lm6 h;
    public Timer n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public long y;

    @Override
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        if (i != 0 && i != 2 && i != 3) {
            return false;
        }
        return true;
    }

    public final Object E(int i) {
        int size = this.d.size();
        int size2 = this.I.size();
        j2a j2aVar = this.f;
        int size3 = j2aVar.e.size();
        ArrayList arrayList = j2aVar.j;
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
            return j2aVar.e.get(i3 - 1);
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
            ef4.g(e, true);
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
            timer2.schedule(new f03((ew2) this, str, (byte) 3), 200L, 300L);
        }
    }

    @Override
    public final int b() {
        j2a j2aVar = this.f;
        this.K = -1;
        int size = this.d.size();
        if (!this.I.isEmpty()) {
            this.K = size;
            size += this.I.size() + 1;
        }
        int size2 = j2aVar.e.size();
        if (size2 != 0) {
            size += size2 + 1;
        }
        int size3 = j2aVar.j.size();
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
        } else if (E instanceof fx2) {
            return 3;
        } else {
            return 0;
        }
    }

    @Override
    public final void t(defpackage.ue9 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c2a.t(ue9, int):void");
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        t19 t19Var;
        View view;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            view = new dsb(16, context, false);
                        } else {
                            vn4 vn4Var = new vn4(context, null);
                            vn4Var.setIsSingleCell(true);
                            vn4Var.setViewType(29);
                            jwb.h(lvb.d6, null, vn4Var);
                            t19Var = vn4Var;
                        }
                    } else {
                        view = new h82(context, (byte) 23);
                        view.setId(9);
                        view.setTag(-33024);
                    }
                    return new ue9(view);
                }
                t19 t19Var2 = new t19(context, null);
                t19Var2.O0 = true;
                t19Var2.G0 = true;
                t19Var = t19Var2;
            } else {
                q95 q95Var = new q95(26, null, context);
                q95Var.setNoBackground(true);
                t19Var = q95Var;
            }
        } else {
            t19 t19Var3 = new t19(context, null);
            t19Var3.O0 = true;
            t19Var3.G0 = true;
            t19Var = t19Var3;
        }
        view = t19Var;
        return new ue9(view);
    }
}
