package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class nk2 extends tn9 {
    public final ok2 H;
    public final Context c;
    public final wca h;
    public mk2 n;
    public boolean s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public jv6 e = new jv6();
    public ArrayList f = new ArrayList();
    public int r = 0;

    public nk2(ok2 ok2Var, Context context) {
        this.H = ok2Var;
        this.c = context;
        wca wcaVar = new wca(true);
        this.h = wcaVar;
        wcaVar.a = new lk2(this);
    }

    @Override
    public final void A(vo9 vo9Var) {
        View view = vo9Var.a;
        if (view instanceof ww6) {
            ((ww6) view).a();
        }
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        if (vo9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        wca wcaVar = this.h;
        ArrayList arrayList = wcaVar.e;
        ArrayList arrayList2 = wcaVar.g;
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
        wca wcaVar = this.h;
        ok2 ok2Var = this.H;
        if (ok2Var.R != 0) {
            z = true;
        } else {
            z = false;
        }
        if (fh2.T(ok2Var.n)) {
            j = this.H.Q;
        } else {
            j = 0;
        }
        wcaVar.g(null, z, false, true, false, j, false, this.H.R, 0);
        f();
        if (!TextUtils.isEmpty(str)) {
            this.s = true;
            this.H.b.e(true, true);
            nv3 nv3Var = Utilities.g;
            mk2 mk2Var = new mk2(this, str, (byte) 0);
            this.n = mk2Var;
            nv3Var.c(mk2Var, 300L);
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
        ew ewVar;
        this.r = 0;
        wca wcaVar = this.h;
        int size = wcaVar.g.size();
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
        int size3 = wcaVar.e.size();
        if (size3 != 0) {
            int i2 = this.r;
            this.y = i2;
            this.r = size3 + 1 + i2;
        } else {
            this.y = -1;
        }
        ok2 ok2Var = this.H;
        if (ok2Var.r1 && (ewVar = ok2Var.c) != null) {
            zn9 adapter = ewVar.getAdapter();
            nk2 nk2Var = ok2Var.e;
            if (adapter != nk2Var) {
                ew ewVar2 = ok2Var.c;
                ewVar2.a2 = true;
                ewVar2.b2 = false;
                ewVar2.setAdapter(nk2Var);
                ok2Var.c.setFastScrollVisible(false);
                ok2Var.c.setVerticalScrollBarEnabled(true);
            }
        }
        super.f();
    }

    @Override
    public final void t(defpackage.vo9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nk2.t(vo9, int):void");
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View view;
        z6c z6cVar;
        ok2 ok2Var = this.H;
        if (i != 0) {
            z6cVar = ((e) ok2Var).resourceProvider;
            view = new rh5(26, z6cVar, this.c);
            view.setBackground(null);
        } else {
            if (ok2Var.h1 == 0) {
                z = true;
            } else {
                z = false;
            }
            ww6 ww6Var = new ww6(2, 2, null, this.c, z);
            ww6Var.K = true;
            ww6Var.setDelegate(new lk2(this));
            view = ww6Var;
        }
        return new vo9(view);
    }
}
