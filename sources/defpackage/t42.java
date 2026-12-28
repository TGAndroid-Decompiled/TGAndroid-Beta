package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.Utilities;
public final class t42 extends jf9 {
    public final byte c;
    public final Context d;
    public ArrayList e;
    public ArrayList f;
    public Object h;
    public final Object n;

    public t42(f03 f03Var, Context context, HashMap hashMap) {
        this.c = (byte) 2;
        this.n = f03Var;
        this.f = new ArrayList();
        this.d = context;
        for (List<b03> list : hashMap.values()) {
            for (b03 b03Var : list) {
                this.f.add(b03Var);
            }
        }
    }

    @Override
    public final void A(kg9 kg9Var) {
        switch (this.c) {
            case 1:
                View view = kg9Var.a;
                if (view instanceof kq6) {
                    ((kq6) view).a();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        switch (this.c) {
            case 0:
                if (kg9Var.f != 1) {
                    return false;
                }
                return true;
            case 1:
                if (kg9Var.f == 1) {
                    return false;
                }
                return true;
            default:
                return true;
        }
    }

    public final u42 E(int i) {
        int l;
        ArrayList arrayList = (ArrayList) this.h;
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        if (i < size) {
            return (u42) arrayList2.get(i);
        }
        if (this.f.isEmpty() && !arrayList.isEmpty() && i != size && i != size + 1 && (l = du2.l(2, i, arrayList2)) < arrayList.size()) {
            return (u42) arrayList.get(l);
        }
        return null;
    }

    public final void F(ArrayList arrayList, ArrayList arrayList2) {
        dc2 dc2Var = (dc2) this.n;
        if (!dc2Var.R) {
            return;
        }
        this.e = arrayList;
        this.f = arrayList2;
        if (dc2Var.b.getAdapter() == dc2Var.e) {
            dc2Var.d.c();
        }
        super.f();
    }

    public final void G(String str) {
        if (((cc2) this.h) != null) {
            Utilities.g.a((cc2) this.h);
            this.h = null;
        }
        if (TextUtils.isEmpty(str)) {
            this.e.clear();
            this.f.clear();
            super.f();
            return;
        }
        is3 is3Var = Utilities.g;
        cc2 cc2Var = new cc2(this, str, (byte) 0);
        this.h = cc2Var;
        is3Var.c(cc2Var, 300L);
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
                ((b52) this.n).m0();
                return;
            default:
                super.f();
                return;
        }
    }

    @Override
    public final void t(defpackage.kg9 r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t42.t(kg9, int):void");
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        View zl5Var;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                wie wieVar = ((b52) this.n).c;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            zl5Var = new View(context);
                            zl5Var.setTag(-33024);
                        } else {
                            zl5Var = new yka(context, (g59) null);
                        }
                    } else {
                        zl5Var = new hna(1, wieVar, context);
                    }
                } else {
                    zl5Var = new zl5(context, wieVar);
                }
                return new kg9(zl5Var);
            case 1:
                kq6 kq6Var = new kq6(6, 2, null, this.d, false);
                cke.h(aje.X5, null, kq6Var);
                return new kg9(kq6Var);
            default:
                return new kg9(f03.h0(context));
        }
    }

    public t42(dc2 dc2Var, Context context) {
        this.c = (byte) 1;
        this.n = dc2Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.d = context;
    }

    public t42(b52 b52Var, Context context) {
        this.c = (byte) 0;
        this.n = b52Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.d = context;
    }
}
