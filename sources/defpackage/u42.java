package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.Utilities;
public final class u42 extends bh9 {
    public final byte c;
    public final Context d;
    public ArrayList e;
    public ArrayList f;
    public Object h;
    public final Object n;

    public u42(h03 h03Var, Context context, HashMap hashMap) {
        this.c = (byte) 2;
        this.n = h03Var;
        this.f = new ArrayList();
        this.d = context;
        for (List<d03> list : hashMap.values()) {
            for (d03 d03Var : list) {
                this.f.add(d03Var);
            }
        }
    }

    @Override
    public final void A(ci9 ci9Var) {
        switch (this.c) {
            case 1:
                View view = ci9Var.a;
                if (view instanceof fr6) {
                    ((fr6) view).a();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        switch (this.c) {
            case 0:
                if (ci9Var.f != 1) {
                    return false;
                }
                return true;
            case 1:
                if (ci9Var.f == 1) {
                    return false;
                }
                return true;
            default:
                return true;
        }
    }

    public final v42 E(int i) {
        int l;
        ArrayList arrayList = (ArrayList) this.h;
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        if (i < size) {
            return (v42) arrayList2.get(i);
        }
        if (this.f.isEmpty() && !arrayList.isEmpty() && i != size && i != size + 1 && (l = eu2.l(2, i, arrayList2)) < arrayList.size()) {
            return (v42) arrayList.get(l);
        }
        return null;
    }

    public final void F(ArrayList arrayList, ArrayList arrayList2) {
        ec2 ec2Var = (ec2) this.n;
        if (!ec2Var.R) {
            return;
        }
        this.e = arrayList;
        this.f = arrayList2;
        if (ec2Var.b.getAdapter() == ec2Var.e) {
            ec2Var.d.c();
        }
        super.f();
    }

    public final void G(String str) {
        if (((dc2) this.h) != null) {
            Utilities.g.a((dc2) this.h);
            this.h = null;
        }
        if (TextUtils.isEmpty(str)) {
            this.e.clear();
            this.f.clear();
            super.f();
            return;
        }
        js3 js3Var = Utilities.g;
        dc2 dc2Var = new dc2(this, str, (byte) 0);
        this.h = dc2Var;
        js3Var.c(dc2Var, 300L);
    }

    @Override
    public final int b() {
        switch (this.c) {
            case 0:
                ArrayList arrayList = (ArrayList) this.h;
                int size = this.e.size();
                if (this.f.isEmpty() && !arrayList.isEmpty()) {
                    size += arrayList.size() + 2;
                }
                return size + 1;
            case 1:
                return this.e.size();
            default:
                ArrayList arrayList2 = this.e;
                if (arrayList2 == null) {
                    return 0;
                }
                return arrayList2.size();
        }
    }

    @Override
    public final int d(int i) {
        switch (this.c) {
            case 0:
                if (i == b() - 1) {
                    return 3;
                }
                int size = this.e.size();
                if (i == size) {
                    return 2;
                }
                if (i == size + 1) {
                    return 0;
                }
                return 1;
            case 1:
            default:
                return 0;
        }
    }

    @Override
    public final void f() {
        switch (this.c) {
            case 0:
                super.f();
                ((c52) this.n).m0();
                return;
            default:
                super.f();
                return;
        }
    }

    @Override
    public final void t(defpackage.ci9 r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u42.t(ci9, int):void");
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        View bm5Var;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                ule uleVar = ((c52) this.n).c;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            bm5Var = new View(context);
                            bm5Var.setTag(-33024);
                        } else {
                            bm5Var = new tma(context, (y69) null);
                        }
                    } else {
                        bm5Var = new cpa(1, uleVar, context);
                    }
                } else {
                    bm5Var = new bm5(context, uleVar);
                }
                return new ci9(bm5Var);
            case 1:
                fr6 fr6Var = new fr6(6, 2, null, this.d, false);
                ane.h(yle.X5, null, fr6Var);
                return new ci9(fr6Var);
            default:
                return new ci9(h03.h0(context));
        }
    }

    public u42(ec2 ec2Var, Context context) {
        this.c = (byte) 1;
        this.n = ec2Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.d = context;
    }

    public u42(c52 c52Var, Context context) {
        this.c = (byte) 0;
        this.n = c52Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.d = context;
    }
}
