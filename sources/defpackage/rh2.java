package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class rh2 extends lc9 {
    public final sh2 E;
    public final Context c;
    public final c1a h;
    public qh2 n;
    public boolean s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public bm6 e = new bm6();
    public ArrayList f = new ArrayList();
    public int r = 0;

    public rh2(sh2 sh2Var, Context context) {
        this.E = sh2Var;
        this.c = context;
        c1a c1aVar = new c1a(true);
        this.h = c1aVar;
        c1aVar.a = new ph2(this);
    }

    @Override
    public final void A(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof mn6) {
            ((mn6) view).a();
        }
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        if (pd9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        c1a c1aVar = this.h;
        ArrayList arrayList = c1aVar.e;
        ArrayList arrayList2 = c1aVar.g;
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
        c1a c1aVar = this.h;
        sh2 sh2Var = this.E;
        if (sh2Var.O != 0) {
            z = true;
        } else {
            z = false;
        }
        if (oe2.T(sh2Var.n)) {
            j = this.E.N;
        } else {
            j = 0;
        }
        c1aVar.g(null, z, false, true, false, j, false, this.E.O, 0);
        f();
        if (!TextUtils.isEmpty(str)) {
            this.s = true;
            this.E.b.e(true, true);
            vq3 vq3Var = Utilities.g;
            qh2 qh2Var = new qh2(this, str, (byte) 0);
            this.n = qh2Var;
            vq3Var.c(qh2Var, 300L);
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
        su suVar;
        this.r = 0;
        c1a c1aVar = this.h;
        int size = c1aVar.g.size();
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
        int size3 = c1aVar.e.size();
        if (size3 != 0) {
            int i2 = this.r;
            this.y = i2;
            this.r = size3 + 1 + i2;
        } else {
            this.y = -1;
        }
        sh2 sh2Var = this.E;
        if (sh2Var.o1 && (suVar = sh2Var.c) != null) {
            sc9 adapter = suVar.getAdapter();
            rh2 rh2Var = sh2Var.e;
            if (adapter != rh2Var) {
                su suVar2 = sh2Var.c;
                suVar2.X1 = true;
                suVar2.Y1 = false;
                suVar2.setAdapter(rh2Var);
                sh2Var.c.setFastScrollVisible(false);
                sh2Var.c.setVerticalScrollBarEnabled(true);
            }
        }
        super.f();
    }

    @Override
    public final void t(defpackage.pd9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rh2.t(pd9, int):void");
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View view;
        stb stbVar;
        sh2 sh2Var = this.E;
        if (i != 0) {
            stbVar = ((e) sh2Var).resourceProvider;
            view = new i95(26, stbVar, this.c);
            view.setBackground(null);
        } else {
            if (sh2Var.e1 == 0) {
                z = true;
            } else {
                z = false;
            }
            mn6 mn6Var = new mn6(this.c, 2, 2, z, null);
            mn6Var.H = true;
            mn6Var.setDelegate(new ph2(this));
            view = mn6Var;
        }
        return new pd9(view);
    }
}
