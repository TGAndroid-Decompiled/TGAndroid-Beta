package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
public abstract class j5a extends bh9 {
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
    public q5a f;
    public sp6 h;
    public Timer n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public long y;

    @Override
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        if (i != 0 && i != 2 && i != 3) {
            return false;
        }
        return true;
    }

    public final Object E(int i) {
        int size = this.d.size();
        int size2 = this.L.size();
        q5a q5aVar = this.f;
        int size3 = q5aVar.e.size();
        ArrayList arrayList = q5aVar.j;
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
            return q5aVar.e.get(i3 - 1);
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
            ug4.g(e, true);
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
            timer2.schedule(new f03(this, str, (byte) 3), 200L, 300L);
        }
    }

    @Override
    public final int b() {
        q5a q5aVar = this.f;
        this.N = -1;
        int size = this.d.size();
        if (!this.L.isEmpty()) {
            this.N = size;
            size += this.L.size() + 1;
        }
        int size2 = q5aVar.e.size();
        if (size2 != 0) {
            size += size2 + 1;
        }
        int size3 = q5aVar.j.size();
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
        } else if (E instanceof gx2) {
            return 3;
        } else {
            return 0;
        }
    }

    @Override
    public final void t(defpackage.ci9 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j5a.t(ci9, int):void");
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        l59 l59Var;
        View view;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            view = new pie(16, context, false);
                        } else {
                            lp4 lp4Var = new lp4(context, null);
                            lp4Var.setIsSingleCell(true);
                            lp4Var.setViewType(29);
                            ane.h(yle.X5, null, lp4Var);
                            l59Var = lp4Var;
                        }
                    } else {
                        view = new h82(context, (byte) 24);
                        view.setId(9);
                        view.setTag(-33024);
                    }
                    return new ci9(view);
                }
                l59 l59Var2 = new l59(context, null);
                l59Var2.Q0 = true;
                l59Var2.I0 = true;
                l59Var = l59Var2;
            } else {
                kd5 kd5Var = new kd5(26, null, context);
                kd5Var.setNoBackground(true);
                l59Var = kd5Var;
            }
        } else {
            l59 l59Var3 = new l59(context, null);
            l59Var3.Q0 = true;
            l59Var3.I0 = true;
            l59Var = l59Var3;
        }
        view = l59Var;
        return new ci9(view);
    }
}
