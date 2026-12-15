package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
public final class csa extends dg9 {
    public final Context c;
    public final l2a d;
    public boolean h;
    public upa s;
    public final rsa y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final afa n = new afa(this, (byte) 11);
    public final xg9 r = new xg9();
    public final z06 w = new z06(new z20(this, (byte) 7));
    public final HashSet x = new HashSet();

    public csa(rsa rsaVar, Context context) {
        this.y = rsaVar;
        this.c = context;
        l2a F1 = rsaVar.y1.getMessagesController().F1();
        this.d = F1;
        if (rsaVar.k0()) {
            F1.g(false);
        }
        C(true);
        F(false);
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        return true;
    }

    public final void E(View view) {
        ArrayList arrayList;
        k2a k2aVar;
        boolean z;
        int i;
        if (view instanceof ki3) {
            ki3 ki3Var = (ki3) view;
            long dialogId = ki3Var.getDialogId();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                arrayList = this.f;
                if (i3 < arrayList.size()) {
                    if (((k2a) arrayList.get(i3)).a == dialogId) {
                        k2aVar = (k2a) arrayList.get(i3);
                        break;
                    }
                    i3++;
                } else {
                    k2aVar = null;
                    break;
                }
            }
            if (k2aVar == null) {
                return;
            }
            Long valueOf = Long.valueOf(k2aVar.a);
            HashSet hashSet = this.x;
            boolean contains = hashSet.contains(valueOf);
            long j = k2aVar.a;
            rsa rsaVar = this.y;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                if (hashSet.size() <= 0 && rsaVar.F1) {
                    rsaVar.p1(false);
                }
            } else {
                hashSet.add(Long.valueOf(j));
                if (hashSet.size() > 0 && !rsaVar.F1) {
                    rsaVar.p1(true);
                    t7 t7Var = rsaVar.x0;
                    if (t7Var != null) {
                        t7Var.setVisibility(8);
                    }
                    t7 t7Var2 = rsaVar.w0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                }
            }
            rsaVar.n1(hashSet.size(), true);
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
                        k2a k2aVar2 = (k2a) arrayList.get(i4);
                        if (k2aVar2.a == longValue) {
                            if (k2aVar2.b) {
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
            t7 t7Var3 = rsaVar.y0;
            if (t7Var3 != null) {
                if (z) {
                    i = 8;
                } else {
                    i = 0;
                }
                t7Var3.setVisibility(i);
            }
            t7 t7Var4 = rsaVar.z0;
            if (t7Var4 != null) {
                if (!z) {
                    i2 = 8;
                }
                t7Var4.setVisibility(i2);
            }
            ki3Var.c0(hashSet.contains(Long.valueOf(k2aVar.a)), true);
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
                return ((k2a) arrayList.get(i)).a;
            }
        }
        return i;
    }

    @Override
    public final int d(int i) {
        return 13;
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        View view = fh9Var.a;
        if (!(view instanceof ki3)) {
            return;
        }
        ki3 ki3Var = (ki3) view;
        ArrayList arrayList = this.f;
        k2a k2aVar = (k2a) arrayList.get(i);
        ki3Var.d0(k2aVar.a, k2aVar.d, k2aVar.c(), false, false);
        boolean z = true;
        ki3Var.s0 = true;
        ki3Var.c0(this.x.contains(Long.valueOf(k2aVar.a)), false);
        if (i + 1 >= arrayList.size()) {
            z = false;
        }
        ki3Var.s2 = z;
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        rsa rsaVar = this.y;
        int currentAccount = rsaVar.y1.getCurrentAccount();
        ayb aybVar = rsaVar.I1;
        bsa bsaVar = new bsa(this, this.c, currentAccount, aybVar);
        bsaVar.setDialogCellDelegate(rsaVar);
        bsaVar.r0 = true;
        gzb.h(eyb.X5, aybVar, bsaVar);
        return new fh9(bsaVar);
    }
}
