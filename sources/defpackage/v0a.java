package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
public abstract class v0a extends lc9 {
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
    public c1a f;
    public bm6 h;
    public Timer n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public long y;

    @Override
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        if (i != 0 && i != 2 && i != 3) {
            return false;
        }
        return true;
    }

    public final Object E(int i) {
        int size = this.d.size();
        int size2 = this.I.size();
        c1a c1aVar = this.f;
        int size3 = c1aVar.e.size();
        ArrayList arrayList = c1aVar.j;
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
            return c1aVar.e.get(i3 - 1);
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
            ve4.g(e, true);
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
            timer2.schedule(new g03((fw2) this, str, (byte) 3), 200L, 300L);
        }
    }

    @Override
    public final int b() {
        c1a c1aVar = this.f;
        this.K = -1;
        int size = this.d.size();
        if (!this.I.isEmpty()) {
            this.K = size;
            size += this.I.size() + 1;
        }
        int size2 = c1aVar.e.size();
        if (size2 != 0) {
            size += size2 + 1;
        }
        int size3 = c1aVar.j.size();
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
    public final void t(defpackage.pd9 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v0a.t(pd9, int):void");
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        m09 m09Var;
        View view;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            view = new qqb(16, context, false);
                        } else {
                            mn4 mn4Var = new mn4(context, null);
                            mn4Var.setIsSingleCell(true);
                            mn4Var.setViewType(29);
                            uub.h(wtb.d6, null, mn4Var);
                            m09Var = mn4Var;
                        }
                    } else {
                        view = new i82(context, (byte) 23);
                        view.setId(9);
                        view.setTag(-33024);
                    }
                    return new pd9(view);
                }
                m09 m09Var2 = new m09(context, null);
                m09Var2.O0 = true;
                m09Var2.G0 = true;
                m09Var = m09Var2;
            } else {
                i95 i95Var = new i95(26, null, context);
                i95Var.setNoBackground(true);
                m09Var = i95Var;
            }
        } else {
            m09 m09Var3 = new m09(context, null);
            m09Var3.O0 = true;
            m09Var3.G0 = true;
            m09Var = m09Var3;
        }
        view = m09Var;
        return new pd9(view);
    }
}
