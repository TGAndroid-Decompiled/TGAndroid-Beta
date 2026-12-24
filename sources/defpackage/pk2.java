package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class pk2 extends to9 {
    public final qk2 H;
    public final Context c;
    public final wda h;
    public ok2 n;
    public boolean s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public mv6 e = new mv6();
    public ArrayList f = new ArrayList();
    public int r = 0;

    public pk2(qk2 qk2Var, Context context) {
        this.H = qk2Var;
        this.c = context;
        wda wdaVar = new wda(true);
        this.h = wdaVar;
        wdaVar.a = new nk2(this);
    }

    @Override
    public final void A(vp9 vp9Var) {
        View view = vp9Var.a;
        if (view instanceof yw6) {
            ((yw6) view).a();
        }
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        if (vp9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        wda wdaVar = this.h;
        ArrayList arrayList = wdaVar.e;
        ArrayList arrayList2 = wdaVar.g;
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
        wda wdaVar = this.h;
        qk2 qk2Var = this.H;
        if (qk2Var.R != 0) {
            z = true;
        } else {
            z = false;
        }
        if (hh2.T(qk2Var.n)) {
            j = this.H.Q;
        } else {
            j = 0;
        }
        wdaVar.g(null, z, false, true, false, j, false, this.H.R, 0);
        f();
        if (!TextUtils.isEmpty(str)) {
            this.s = true;
            this.H.b.e(true, true);
            pv3 pv3Var = Utilities.g;
            ok2 ok2Var = new ok2(this, str, (byte) 0);
            this.n = ok2Var;
            pv3Var.c(ok2Var, 300L);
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
        wda wdaVar = this.h;
        int size = wdaVar.g.size();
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
        int size3 = wdaVar.e.size();
        if (size3 != 0) {
            int i2 = this.r;
            this.y = i2;
            this.r = size3 + 1 + i2;
        } else {
            this.y = -1;
        }
        qk2 qk2Var = this.H;
        if (qk2Var.r1 && (ewVar = qk2Var.c) != null) {
            zo9 adapter = ewVar.getAdapter();
            pk2 pk2Var = qk2Var.e;
            if (adapter != pk2Var) {
                ew ewVar2 = qk2Var.c;
                ewVar2.a2 = true;
                ewVar2.b2 = false;
                ewVar2.setAdapter(pk2Var);
                qk2Var.c.setFastScrollVisible(false);
                qk2Var.c.setVerticalScrollBarEnabled(true);
            }
        }
        super.f();
    }

    @Override
    public final void t(defpackage.vp9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk2.t(vp9, int):void");
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View view;
        h8c h8cVar;
        qk2 qk2Var = this.H;
        if (i != 0) {
            h8cVar = ((e) qk2Var).resourceProvider;
            view = new vh5(26, h8cVar, this.c);
            view.setBackground(null);
        } else {
            if (qk2Var.h1 == 0) {
                z = true;
            } else {
                z = false;
            }
            yw6 yw6Var = new yw6(2, 2, null, this.c, z);
            yw6Var.K = true;
            yw6Var.setDelegate(new nk2(this));
            view = yw6Var;
        }
        return new vp9(view);
    }
}
