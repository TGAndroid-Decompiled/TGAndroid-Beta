package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
public abstract class o3a extends jf9 {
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
    public v3a f;
    public xo6 h;
    public Timer n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public long y;

    @Override
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
        if (i != 0 && i != 2 && i != 3) {
            return false;
        }
        return true;
    }

    public final Object E(int i) {
        int size = this.d.size();
        int size2 = this.L.size();
        v3a v3aVar = this.f;
        int size3 = v3aVar.e.size();
        ArrayList arrayList = v3aVar.j;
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
            return v3aVar.e.get(i3 - 1);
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
            tg4.g(e, true);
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
            timer2.schedule(new d03(this, str, (byte) 3), 200L, 300L);
        }
    }

    @Override
    public final int b() {
        v3a v3aVar = this.f;
        this.N = -1;
        int size = this.d.size();
        if (!this.L.isEmpty()) {
            this.N = size;
            size += this.L.size() + 1;
        }
        int size2 = v3aVar.e.size();
        if (size2 != 0) {
            size += size2 + 1;
        }
        int size3 = v3aVar.j.size();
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
        } else if (E instanceof ex2) {
            return 3;
        } else {
            return 0;
        }
    }

    @Override
    public final void t(defpackage.kg9 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o3a.t(kg9, int):void");
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        t39 t39Var;
        View view;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            view = new tfe(16, context, false);
                        } else {
                            kp4 kp4Var = new kp4(context, null);
                            kp4Var.setIsSingleCell(true);
                            kp4Var.setViewType(29);
                            cke.h(aje.X5, null, kp4Var);
                            t39Var = kp4Var;
                        }
                    } else {
                        view = new g82(context, (byte) 24);
                        view.setId(9);
                        view.setTag(-33024);
                    }
                    return new kg9(view);
                }
                t39 t39Var2 = new t39(context, null);
                t39Var2.Q0 = true;
                t39Var2.I0 = true;
                t39Var = t39Var2;
            } else {
                id5 id5Var = new id5(26, null, context);
                id5Var.setNoBackground(true);
                t39Var = id5Var;
            }
        } else {
            t39 t39Var3 = new t39(context, null);
            t39Var3.Q0 = true;
            t39Var3.I0 = true;
            t39Var = t39Var3;
        }
        view = t39Var;
        return new kg9(view);
    }
}
