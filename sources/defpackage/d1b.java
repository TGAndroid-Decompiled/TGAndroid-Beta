package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
public final class d1b extends no9 {
    public final Context c;
    public final iba d;
    public boolean h;
    public bza s;
    public final s1b y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final yja n = new yja(this, (byte) 20);
    public final hp9 r = new hp9();
    public final e76 w = new e76(new i40(this, (byte) 7));
    public final HashSet x = new HashSet();

    public d1b(s1b s1bVar, Context context) {
        this.y = s1bVar;
        this.c = context;
        iba J1 = s1bVar.k1.getMessagesController().J1();
        this.d = J1;
        if (s1bVar.k0()) {
            J1.g(false);
        }
        C(true);
        F(false);
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        return true;
    }

    public final void E(View view) {
        ArrayList arrayList;
        hba hbaVar;
        boolean z;
        int i;
        if (view instanceof vl3) {
            vl3 vl3Var = (vl3) view;
            long dialogId = vl3Var.getDialogId();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                arrayList = this.f;
                if (i3 < arrayList.size()) {
                    if (((hba) arrayList.get(i3)).a == dialogId) {
                        hbaVar = (hba) arrayList.get(i3);
                        break;
                    }
                    i3++;
                } else {
                    hbaVar = null;
                    break;
                }
            }
            if (hbaVar == null) {
                return;
            }
            Long valueOf = Long.valueOf(hbaVar.a);
            HashSet hashSet = this.x;
            boolean contains = hashSet.contains(valueOf);
            long j = hbaVar.a;
            s1b s1bVar = this.y;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                if (hashSet.size() <= 0 && s1bVar.r1) {
                    s1bVar.r1(false);
                }
            } else {
                hashSet.add(Long.valueOf(j));
                if (hashSet.size() > 0 && !s1bVar.r1) {
                    s1bVar.r1(true);
                    t7 t7Var = s1bVar.l0;
                    if (t7Var != null) {
                        t7Var.setVisibility(8);
                    }
                    t7 t7Var2 = s1bVar.k0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                }
            }
            s1bVar.p1(hashSet.size(), true);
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
                        hba hbaVar2 = (hba) arrayList.get(i4);
                        if (hbaVar2.a == longValue) {
                            if (hbaVar2.b) {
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
            t7 t7Var3 = s1bVar.m0;
            if (t7Var3 != null) {
                if (z) {
                    i = 8;
                } else {
                    i = 0;
                }
                t7Var3.setVisibility(i);
            }
            t7 t7Var4 = s1bVar.n0;
            if (t7Var4 != null) {
                if (!z) {
                    i2 = 8;
                }
                t7Var4.setVisibility(i2);
            }
            vl3Var.a0(hashSet.contains(Long.valueOf(hbaVar.a)), true);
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
                return ((hba) arrayList.get(i)).a;
            }
        }
        return i;
    }

    @Override
    public final int d(int i) {
        return 13;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        View view = pp9Var.a;
        if (!(view instanceof vl3)) {
            return;
        }
        vl3 vl3Var = (vl3) view;
        ArrayList arrayList = this.f;
        hba hbaVar = (hba) arrayList.get(i);
        vl3Var.b0(hbaVar.a, hbaVar.d, hbaVar.c(), false, false);
        boolean z = true;
        vl3Var.v0 = true;
        vl3Var.a0(this.x.contains(Long.valueOf(hbaVar.a)), false);
        if (i + 1 >= arrayList.size()) {
            z = false;
        }
        vl3Var.w2 = z;
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        s1b s1bVar = this.y;
        int currentAccount = s1bVar.k1.getCurrentAccount();
        krd krdVar = s1bVar.u1;
        c1b c1bVar = new c1b(this, this.c, currentAccount, krdVar);
        c1bVar.setDialogCellDelegate(s1bVar);
        c1bVar.u0 = true;
        qsd.h(ord.X5, krdVar, c1bVar);
        return new pp9(c1bVar);
    }
}
