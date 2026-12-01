package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
public abstract class b0a extends pb9 {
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
    public i0a f;
    public fl6 h;
    public Timer n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public long y;

    @Override
    public final boolean D(vc9 vc9Var) {
        int i = vc9Var.f;
        if (i != 0 && i != 2 && i != 3) {
            return false;
        }
        return true;
    }

    public final Object E(int i) {
        int size = this.d.size();
        int size2 = this.I.size();
        i0a i0aVar = this.f;
        int size3 = i0aVar.e.size();
        ArrayList arrayList = i0aVar.j;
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
            return i0aVar.e.get(i3 - 1);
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
            zd4.g(e, true);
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
            timer2.schedule(new mz2(this, str, (byte) 3), 200L, 300L);
        }
    }

    @Override
    public final int b() {
        i0a i0aVar = this.f;
        this.K = -1;
        int size = this.d.size();
        if (!this.I.isEmpty()) {
            this.K = size;
            size += this.I.size() + 1;
        }
        int size2 = i0aVar.e.size();
        if (size2 != 0) {
            size += size2 + 1;
        }
        int size3 = i0aVar.j.size();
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
        } else if (E instanceof mw2) {
            return 3;
        } else {
            return 0;
        }
    }

    @Override
    public final void t(defpackage.vc9 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b0a.t(vc9, int):void");
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        qz8 qz8Var;
        View view;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            view = new spb(16, context, false);
                        } else {
                            rm4 rm4Var = new rm4(context, null);
                            rm4Var.setIsSingleCell(true);
                            rm4Var.setViewType(29);
                            xtb.h(zsb.d6, null, rm4Var);
                            qz8Var = rm4Var;
                        }
                    } else {
                        view = new u72(context, (byte) 23);
                        view.setId(9);
                        view.setTag(-33024);
                    }
                    return new vc9(view);
                }
                qz8 qz8Var2 = new qz8(context, null);
                qz8Var2.O0 = true;
                qz8Var2.G0 = true;
                qz8Var = qz8Var2;
            } else {
                m85 m85Var = new m85(26, null, context);
                m85Var.setNoBackground(true);
                qz8Var = m85Var;
            }
        } else {
            qz8 qz8Var3 = new qz8(context, null);
            qz8Var3.O0 = true;
            qz8Var3.G0 = true;
            qz8Var = qz8Var3;
        }
        view = qz8Var;
        return new vc9(view);
    }
}
