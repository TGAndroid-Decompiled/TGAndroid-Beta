package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
public abstract class dy9 extends t99 {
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
    public ky9 f;
    public zj6 h;
    public Timer n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public long y;

    @Override
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        if (i != 0 && i != 2 && i != 3) {
            return false;
        }
        return true;
    }

    public final Object E(int i) {
        int size = this.d.size();
        int size2 = this.I.size();
        ky9 ky9Var = this.f;
        int size3 = ky9Var.e.size();
        ArrayList arrayList = ky9Var.j;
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
            return ky9Var.e.get(i3 - 1);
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
            fd4.g(e, true);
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
            timer2.schedule(new oz2(this, str, (byte) 3), 200L, 300L);
        }
    }

    @Override
    public final int b() {
        ky9 ky9Var = this.f;
        this.K = -1;
        int size = this.d.size();
        if (!this.I.isEmpty()) {
            this.K = size;
            size += this.I.size() + 1;
        }
        int size2 = ky9Var.e.size();
        if (size2 != 0) {
            size += size2 + 1;
        }
        int size3 = ky9Var.j.size();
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
        } else if (E instanceof ow2) {
            return 3;
        } else {
            return 0;
        }
    }

    @Override
    public final void t(defpackage.xa9 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dy9.t(xa9, int):void");
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        rx8 rx8Var;
        View view;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            view = new tnb(16, context, false);
                        } else {
                            xl4 xl4Var = new xl4(context, null);
                            xl4Var.setIsSingleCell(true);
                            xl4Var.setViewType(29);
                            asb.h(brb.d6, null, xl4Var);
                            rx8Var = xl4Var;
                        }
                    } else {
                        view = new w72(context, (byte) 23);
                        view.setId(9);
                        view.setTag(-33024);
                    }
                    return new xa9(view);
                }
                rx8 rx8Var2 = new rx8(context, null);
                rx8Var2.O0 = true;
                rx8Var2.G0 = true;
                rx8Var = rx8Var2;
            } else {
                h75 h75Var = new h75(26, null, context);
                h75Var.setNoBackground(true);
                rx8Var = h75Var;
            }
        } else {
            rx8 rx8Var3 = new rx8(context, null);
            rx8Var3.O0 = true;
            rx8Var3.G0 = true;
            rx8Var = rx8Var3;
        }
        view = rx8Var;
        return new xa9(view);
    }
}
