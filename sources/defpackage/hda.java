package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
public abstract class hda extends no9 {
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
    public oda f;
    public fv6 h;
    public Timer n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public long y;

    @Override
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        if (i != 0 && i != 2 && i != 3) {
            return false;
        }
        return true;
    }

    public final Object E(int i) {
        int size = this.d.size();
        int size2 = this.L.size();
        oda odaVar = this.f;
        int size3 = odaVar.e.size();
        ArrayList arrayList = odaVar.j;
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
            return odaVar.e.get(i3 - 1);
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
            mk4.g(e, true);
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
            timer2.schedule(new y23(this, str, (byte) 3), 200L, 300L);
        }
    }

    @Override
    public final int b() {
        oda odaVar = this.f;
        this.N = -1;
        int size = this.d.size();
        if (!this.L.isEmpty()) {
            this.N = size;
            size += this.L.size() + 1;
        }
        int size2 = odaVar.e.size();
        if (size2 != 0) {
            size += size2 + 1;
        }
        int size3 = odaVar.j.size();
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
        } else if (E instanceof yz2) {
            return 3;
        } else {
            return 0;
        }
    }

    @Override
    public final void t(defpackage.pp9 r18, int r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hda.t(pp9, int):void");
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        pc9 pc9Var;
        View view;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            view = new hod(16, context, false);
                        } else {
                            it4 it4Var = new it4(context, null);
                            it4Var.setIsSingleCell(true);
                            it4Var.setViewType(29);
                            qsd.h(ord.X5, null, it4Var);
                            pc9Var = it4Var;
                        }
                    } else {
                        view = new ga2(context, (byte) 23);
                        view.setId(9);
                        view.setTag(-33024);
                    }
                    return new pp9(view);
                }
                pc9 pc9Var2 = new pc9(context, null);
                pc9Var2.Q0 = true;
                pc9Var2.I0 = true;
                pc9Var = pc9Var2;
            } else {
                mh5 mh5Var = new mh5(26, null, context);
                mh5Var.setNoBackground(true);
                pc9Var = mh5Var;
            }
        } else {
            pc9 pc9Var3 = new pc9(context, null);
            pc9Var3.Q0 = true;
            pc9Var3.I0 = true;
            pc9Var = pc9Var3;
        }
        view = pc9Var;
        return new pp9(view);
    }
}
