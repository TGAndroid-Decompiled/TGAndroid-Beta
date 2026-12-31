package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.Utilities;
public final class q32 extends qb9 {
    public final byte c;
    public final Context d;
    public ArrayList e;
    public ArrayList f;
    public Object h;
    public final Object n;

    public q32(sy2 sy2Var, Context context, HashMap hashMap) {
        this.c = (byte) 2;
        this.n = sy2Var;
        this.f = new ArrayList();
        this.d = context;
        for (List<oy2> list : hashMap.values()) {
            for (oy2 oy2Var : list) {
                this.f.add(oy2Var);
            }
        }
    }

    @Override
    public final void A(rc9 rc9Var) {
        switch (this.c) {
            case 1:
                View view = rc9Var.a;
                if (view instanceof nn6) {
                    ((nn6) view).a();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        switch (this.c) {
            case 0:
                if (rc9Var.f != 1) {
                    return false;
                }
                return true;
            case 1:
                if (rc9Var.f == 1) {
                    return false;
                }
                return true;
            default:
                return true;
        }
    }

    public final r32 E(int i) {
        int l;
        ArrayList arrayList = (ArrayList) this.h;
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        if (i < size) {
            return (r32) arrayList2.get(i);
        }
        if (this.f.isEmpty() && !arrayList.isEmpty() && i != size && i != size + 1 && (l = os2.l(2, i, arrayList2)) < arrayList.size()) {
            return (r32) arrayList.get(l);
        }
        return null;
    }

    public final void F(ArrayList arrayList, ArrayList arrayList2) {
        wa2 wa2Var = (wa2) this.n;
        if (!wa2Var.R) {
            return;
        }
        this.e = arrayList;
        this.f = arrayList2;
        if (wa2Var.b.getAdapter() == wa2Var.e) {
            wa2Var.d.c();
        }
        super.f();
    }

    public final void G(String str) {
        if (((va2) this.h) != null) {
            Utilities.g.a((va2) this.h);
            this.h = null;
        }
        if (TextUtils.isEmpty(str)) {
            this.e.clear();
            this.f.clear();
            super.f();
            return;
        }
        tq3 tq3Var = Utilities.g;
        va2 va2Var = new va2(this, str, (byte) 0);
        this.h = va2Var;
        tq3Var.c(va2Var, 300L);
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
                ((y32) this.n).l0();
                return;
            default:
                super.f();
                return;
        }
    }

    @Override
    public final void t(defpackage.rc9 r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q32.t(rc9, int):void");
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        View xi5Var;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                wue wueVar = ((y32) this.n).c;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            xi5Var = new View(context);
                            xi5Var.setTag(-33024);
                        } else {
                            xi5Var = new iga(context, (dd8) null);
                        }
                    } else {
                        xi5Var = new qia(1, wueVar, context);
                    }
                } else {
                    xi5Var = new xi5(context, wueVar);
                }
                return new rc9(xi5Var);
            case 1:
                nn6 nn6Var = new nn6(6, 2, null, this.d, false);
                bwe.h(ave.X5, null, nn6Var);
                return new rc9(nn6Var);
            default:
                return new rc9(sy2.e0(context));
        }
    }

    public q32(wa2 wa2Var, Context context) {
        this.c = (byte) 1;
        this.n = wa2Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.d = context;
    }

    public q32(y32 y32Var, Context context) {
        this.c = (byte) 0;
        this.n = y32Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.d = context;
    }
}
