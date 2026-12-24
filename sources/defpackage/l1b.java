package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
public final class l1b extends to9 {
    public final Context c;
    public final qba d;
    public boolean h;
    public kza s;
    public final a2b y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final fka n = new fka(this, (byte) 20);
    public final np9 r = new np9();
    public final m76 w = new m76(new k40(this, (byte) 7));
    public final HashSet x = new HashSet();

    public l1b(a2b a2bVar, Context context) {
        this.y = a2bVar;
        this.c = context;
        qba I1 = a2bVar.k1.getMessagesController().I1();
        this.d = I1;
        if (a2bVar.k0()) {
            I1.g(false);
        }
        C(true);
        F(false);
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        return true;
    }

    public final void E(View view) {
        ArrayList arrayList;
        pba pbaVar;
        boolean z;
        int i;
        if (view instanceof cm3) {
            cm3 cm3Var = (cm3) view;
            long dialogId = cm3Var.getDialogId();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                arrayList = this.f;
                if (i3 < arrayList.size()) {
                    if (((pba) arrayList.get(i3)).a == dialogId) {
                        pbaVar = (pba) arrayList.get(i3);
                        break;
                    }
                    i3++;
                } else {
                    pbaVar = null;
                    break;
                }
            }
            if (pbaVar == null) {
                return;
            }
            Long valueOf = Long.valueOf(pbaVar.a);
            HashSet hashSet = this.x;
            boolean contains = hashSet.contains(valueOf);
            long j = pbaVar.a;
            a2b a2bVar = this.y;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                if (hashSet.size() <= 0 && a2bVar.r1) {
                    a2bVar.r1(false);
                }
            } else {
                hashSet.add(Long.valueOf(j));
                if (hashSet.size() > 0 && !a2bVar.r1) {
                    a2bVar.r1(true);
                    t7 t7Var = a2bVar.l0;
                    if (t7Var != null) {
                        t7Var.setVisibility(8);
                    }
                    t7 t7Var2 = a2bVar.k0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                }
            }
            a2bVar.p1(hashSet.size(), true);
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
                        pba pbaVar2 = (pba) arrayList.get(i4);
                        if (pbaVar2.a == longValue) {
                            if (pbaVar2.b) {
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
            t7 t7Var3 = a2bVar.m0;
            if (t7Var3 != null) {
                if (z) {
                    i = 8;
                } else {
                    i = 0;
                }
                t7Var3.setVisibility(i);
            }
            t7 t7Var4 = a2bVar.n0;
            if (t7Var4 != null) {
                if (!z) {
                    i2 = 8;
                }
                t7Var4.setVisibility(i2);
            }
            cm3Var.a0(hashSet.contains(Long.valueOf(pbaVar.a)), true);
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
                return ((pba) arrayList.get(i)).a;
            }
        }
        return i;
    }

    @Override
    public final int d(int i) {
        return 13;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        View view = vp9Var.a;
        if (!(view instanceof cm3)) {
            return;
        }
        cm3 cm3Var = (cm3) view;
        ArrayList arrayList = this.f;
        pba pbaVar = (pba) arrayList.get(i);
        cm3Var.b0(pbaVar.a, pbaVar.d, pbaVar.c(), false, false);
        boolean z = true;
        cm3Var.v0 = true;
        cm3Var.a0(this.x.contains(Long.valueOf(pbaVar.a)), false);
        if (i + 1 >= arrayList.size()) {
            z = false;
        }
        cm3Var.v2 = z;
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        a2b a2bVar = this.y;
        int currentAccount = a2bVar.k1.getCurrentAccount();
        h8c h8cVar = a2bVar.u1;
        k1b k1bVar = new k1b(this, this.c, currentAccount, h8cVar);
        k1bVar.setDialogCellDelegate(a2bVar);
        k1bVar.u0 = true;
        n9c.h(l8c.X5, h8cVar, k1bVar);
        return new vp9(k1bVar);
    }
}
