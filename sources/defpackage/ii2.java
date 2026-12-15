package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class ii2 extends cg9 {
    public final ji2 E;
    public final Context c;
    public final p4a h;
    public hi2 n;
    public boolean s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public to6 e = new to6();
    public ArrayList f = new ArrayList();
    public int r = 0;

    public ii2(ji2 ji2Var, Context context) {
        this.E = ji2Var;
        this.c = context;
        p4a p4aVar = new p4a(true);
        this.h = p4aVar;
        p4aVar.a = new gi2(this);
    }

    @Override
    public final void A(eh9 eh9Var) {
        View view = eh9Var.a;
        if (view instanceof eq6) {
            ((eq6) view).a();
        }
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        if (eh9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        p4a p4aVar = this.h;
        ArrayList arrayList = p4aVar.e;
        ArrayList arrayList2 = p4aVar.g;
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
        p4a p4aVar = this.h;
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
        p4aVar.g(null, z, false, true, false, j, false, this.E.O, 0);
        f();
        if (!TextUtils.isEmpty(str)) {
            this.s = true;
            this.E.b.e(true, true);
            sr3 sr3Var = Utilities.g;
            hi2 hi2Var = new hi2(this, str, (byte) 0);
            this.n = hi2Var;
            sr3Var.c(hi2Var, 300L);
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
        p4a p4aVar = this.h;
        int size = p4aVar.g.size();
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
        int size3 = p4aVar.e.size();
        if (size3 != 0) {
            int i2 = this.r;
            this.y = i2;
            this.r = size3 + 1 + i2;
        } else {
            this.y = -1;
        }
        ji2 ji2Var = this.E;
        if (ji2Var.o1 && (cvVar = ji2Var.c) != null) {
            ig9 adapter = cvVar.getAdapter();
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
    public final void t(defpackage.eh9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ii2.t(eh9, int):void");
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View view;
        yxb yxbVar;
        ji2 ji2Var = this.E;
        if (i != 0) {
            yxbVar = ((e) ji2Var).resourceProvider;
            view = new ub5(26, yxbVar, this.c);
            view.setBackground(null);
        } else {
            if (ji2Var.e1 == 0) {
                z = true;
            } else {
                z = false;
            }
            eq6 eq6Var = new eq6(this.c, 2, 2, z, null);
            eq6Var.H = true;
            eq6Var.setDelegate(new gi2(this));
            view = eq6Var;
        }
        return new eh9(view);
    }
}
