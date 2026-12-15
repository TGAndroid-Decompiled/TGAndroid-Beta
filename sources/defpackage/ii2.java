package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class ii2 extends fg9 {
    public final ji2 E;
    public final Context c;
    public final s4a h;
    public hi2 n;
    public boolean s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public wo6 e = new wo6();
    public ArrayList f = new ArrayList();
    public int r = 0;

    public ii2(ji2 ji2Var, Context context) {
        this.E = ji2Var;
        this.c = context;
        s4a s4aVar = new s4a(true);
        this.h = s4aVar;
        s4aVar.a = new gi2(this);
    }

    @Override
    public final void A(hh9 hh9Var) {
        View view = hh9Var.a;
        if (view instanceof hq6) {
            ((hq6) view).a();
        }
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        if (hh9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        s4a s4aVar = this.h;
        ArrayList arrayList = s4aVar.e;
        ArrayList arrayList2 = s4aVar.g;
        int size = arrayList2.size();
        if (size != 0) {
            int i2 = size + 1;
            if (i2 > i) {
                if (i != 0) {
                    return (TLObject) arrayList2.get(i - 1);
                }
                return null;
            }
            i -= i2;
        }
        int size2 = this.d.size();
        if (size2 != 0) {
            int i3 = size2 + 1;
            if (i3 > i) {
                if (i != 0) {
                    return (TLObject) this.d.get(i - 1);
                }
                return null;
            }
            i -= i3;
        }
        int size3 = arrayList.size();
        if (size3 != 0 && size3 + 1 > i && i != 0) {
            return (TLObject) arrayList.get(i - 1);
        }
        return null;
    }

    public final void F(String str) {
        boolean z;
        long j;
        if (this.n != null) {
            Utilities.g.a(this.n);
            this.n = null;
        }
        this.d.clear();
        this.e.b();
        this.f.clear();
        this.h.f(null, null);
        s4a s4aVar = this.h;
        ji2 ji2Var = this.E;
        if (ji2Var.O != 0) {
            z = true;
        } else {
            z = false;
        }
        if (bf2.T(ji2Var.n)) {
            j = this.E.N;
        } else {
            j = 0;
        }
        s4aVar.g(null, z, false, true, false, j, false, this.E.O, 0);
        f();
        if (!TextUtils.isEmpty(str)) {
            this.s = true;
            this.E.b.e(true, true);
            tr3 tr3Var = Utilities.g;
            hi2 hi2Var = new hi2(this, str, (byte) 0);
            this.n = hi2Var;
            tr3Var.c(hi2Var, 300L);
        }
    }

    @Override
    public final int b() {
        return this.r;
    }

    @Override
    public final int d(int i) {
        if (i != this.y && i != this.w && i != this.x) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void f() {
        cv cvVar;
        this.r = 0;
        s4a s4aVar = this.h;
        int size = s4aVar.g.size();
        if (size != 0) {
            this.w = 0;
            this.r = size + 1 + this.r;
        } else {
            this.w = -1;
        }
        int size2 = this.d.size();
        if (size2 != 0) {
            int i = this.r;
            this.x = i;
            this.r = size2 + 1 + i;
        } else {
            this.x = -1;
        }
        int size3 = s4aVar.e.size();
        if (size3 != 0) {
            int i2 = this.r;
            this.y = i2;
            this.r = size3 + 1 + i2;
        } else {
            this.y = -1;
        }
        ji2 ji2Var = this.E;
        if (ji2Var.o1 && (cvVar = ji2Var.c) != null) {
            lg9 adapter = cvVar.getAdapter();
            ii2 ii2Var = ji2Var.e;
            if (adapter != ii2Var) {
                cv cvVar2 = ji2Var.c;
                cvVar2.X1 = true;
                cvVar2.Y1 = false;
                cvVar2.setAdapter(ii2Var);
                ji2Var.c.setFastScrollVisible(false);
                ji2Var.c.setVerticalScrollBarEnabled(true);
            }
        }
        super.f();
    }

    @Override
    public final void t(defpackage.hh9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ii2.t(hh9, int):void");
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View view;
        cyb cybVar;
        ji2 ji2Var = this.E;
        if (i != 0) {
            cybVar = ((e) ji2Var).resourceProvider;
            view = new yb5(26, cybVar, this.c);
            view.setBackground(null);
        } else {
            if (ji2Var.e1 == 0) {
                z = true;
            } else {
                z = false;
            }
            hq6 hq6Var = new hq6(this.c, 2, 2, z, null);
            hq6Var.H = true;
            hq6Var.setDelegate(new gi2(this));
            view = hq6Var;
        }
        return new hh9(view);
    }
}
