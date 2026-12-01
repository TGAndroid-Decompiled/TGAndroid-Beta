package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
public final class nna extends pb9 {
    public final Context c;
    public final dy9 d;
    public boolean h;
    public gla s;
    public final coa y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final lna n = new lna(this, (byte) 0);
    public final nc9 r = new nc9();
    public final nx5 w = new nx5(new c20(this, (byte) 7));
    public final HashSet x = new HashSet();

    public nna(coa coaVar, Context context) {
        this.y = coaVar;
        this.c = context;
        dy9 F1 = coaVar.y1.getMessagesController().F1();
        this.d = F1;
        if (coaVar.h0()) {
            F1.g(false);
        }
        C(true);
        F(false);
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        return true;
    }

    public final void E(View view) {
        ArrayList arrayList;
        cy9 cy9Var;
        boolean z;
        int i;
        if (view instanceof tg3) {
            tg3 tg3Var = (tg3) view;
            long dialogId = tg3Var.getDialogId();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                arrayList = this.f;
                if (i3 < arrayList.size()) {
                    if (((cy9) arrayList.get(i3)).a == dialogId) {
                        cy9Var = (cy9) arrayList.get(i3);
                        break;
                    }
                    i3++;
                } else {
                    cy9Var = null;
                    break;
                }
            }
            if (cy9Var == null) {
                return;
            }
            Long valueOf = Long.valueOf(cy9Var.a);
            HashSet hashSet = this.x;
            boolean contains = hashSet.contains(valueOf);
            long j = cy9Var.a;
            coa coaVar = this.y;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                if (hashSet.size() <= 0 && coaVar.F1) {
                    coaVar.l1(false);
                }
            } else {
                hashSet.add(Long.valueOf(j));
                if (hashSet.size() > 0 && !coaVar.F1) {
                    coaVar.l1(true);
                    r7 r7Var = coaVar.x0;
                    if (r7Var != null) {
                        r7Var.setVisibility(8);
                    }
                    r7 r7Var2 = coaVar.w0;
                    if (r7Var2 != null) {
                        r7Var2.setVisibility(8);
                    }
                }
            }
            coaVar.j1(hashSet.size(), true);
            if (hashSet.size() > 0) {
                z = true;
            } else {
                z = false;
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                long longValue = ((Long) it.next()).longValue();
                int i4 = 0;
                while (true) {
                    if (i4 < arrayList.size()) {
                        cy9 cy9Var2 = (cy9) arrayList.get(i4);
                        if (cy9Var2.a == longValue) {
                            if (cy9Var2.b) {
                                continue;
                            } else {
                                z = false;
                                continue;
                            }
                        } else {
                            i4++;
                        }
                    }
                }
                if (!z) {
                    break;
                }
            }
            r7 r7Var3 = coaVar.y0;
            if (r7Var3 != null) {
                if (z) {
                    i = 8;
                } else {
                    i = 0;
                }
                r7Var3.setVisibility(i);
            }
            r7 r7Var4 = coaVar.z0;
            if (r7Var4 != null) {
                if (!z) {
                    i2 = 8;
                }
                r7Var4.setVisibility(i2);
            }
            tg3Var.d0(hashSet.contains(Long.valueOf(cy9Var.a)), true);
        }
    }

    public final void F(boolean z) {
        ArrayList arrayList = this.e;
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.addAll(this.d.j);
        if (z) {
            f();
        }
    }

    @Override
    public final int b() {
        return this.f.size();
    }

    @Override
    public final long c(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.f;
            if (i < arrayList.size()) {
                return ((cy9) arrayList.get(i)).a;
            }
        }
        return i;
    }

    @Override
    public final int d(int i) {
        return 13;
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        View view = vc9Var.a;
        if (!(view instanceof tg3)) {
            return;
        }
        tg3 tg3Var = (tg3) view;
        ArrayList arrayList = this.f;
        cy9 cy9Var = (cy9) arrayList.get(i);
        tg3Var.e0(cy9Var.a, cy9Var.d, cy9Var.c(), false, false);
        boolean z = true;
        tg3Var.t0 = true;
        tg3Var.d0(this.x.contains(Long.valueOf(cy9Var.a)), false);
        if (i + 1 >= arrayList.size()) {
            z = false;
        }
        tg3Var.t2 = z;
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        mna mnaVar = new mna(this, this.c);
        coa coaVar = this.y;
        mnaVar.setDialogCellDelegate(coaVar);
        mnaVar.s0 = true;
        xtb.h(zsb.d6, coaVar.I1, mnaVar);
        return new vc9(mnaVar);
    }
}
