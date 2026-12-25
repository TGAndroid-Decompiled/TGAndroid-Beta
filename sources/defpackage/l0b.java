package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
public final class l0b extends tn9 {
    public final Context c;
    public final qaa d;
    public boolean h;
    public kya s;
    public final a1b y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final kia n = new kia(this, (byte) 22);
    public final no9 r = new no9();
    public final j76 w = new j76(new k40(this, (byte) 7));
    public final HashSet x = new HashSet();

    public l0b(a1b a1bVar, Context context) {
        this.y = a1bVar;
        this.c = context;
        qaa J1 = a1bVar.k1.getMessagesController().J1();
        this.d = J1;
        if (a1bVar.k0()) {
            J1.g(false);
        }
        C(true);
        F(false);
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        return true;
    }

    public final void E(View view) {
        ArrayList arrayList;
        paa paaVar;
        boolean z;
        int i;
        if (view instanceof am3) {
            am3 am3Var = (am3) view;
            long dialogId = am3Var.getDialogId();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                arrayList = this.f;
                if (i3 < arrayList.size()) {
                    if (((paa) arrayList.get(i3)).a == dialogId) {
                        paaVar = (paa) arrayList.get(i3);
                        break;
                    }
                    i3++;
                } else {
                    paaVar = null;
                    break;
                }
            }
            if (paaVar == null) {
                return;
            }
            Long valueOf = Long.valueOf(paaVar.a);
            HashSet hashSet = this.x;
            boolean contains = hashSet.contains(valueOf);
            long j = paaVar.a;
            a1b a1bVar = this.y;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                if (hashSet.size() <= 0 && a1bVar.r1) {
                    a1bVar.r1(false);
                }
            } else {
                hashSet.add(Long.valueOf(j));
                if (hashSet.size() > 0 && !a1bVar.r1) {
                    a1bVar.r1(true);
                    t7 t7Var = a1bVar.l0;
                    if (t7Var != null) {
                        t7Var.setVisibility(8);
                    }
                    t7 t7Var2 = a1bVar.k0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                }
            }
            a1bVar.p1(hashSet.size(), true);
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
                        paa paaVar2 = (paa) arrayList.get(i4);
                        if (paaVar2.a == longValue) {
                            if (paaVar2.b) {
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
            t7 t7Var3 = a1bVar.m0;
            if (t7Var3 != null) {
                if (z) {
                    i = 8;
                } else {
                    i = 0;
                }
                t7Var3.setVisibility(i);
            }
            t7 t7Var4 = a1bVar.n0;
            if (t7Var4 != null) {
                if (!z) {
                    i2 = 8;
                }
                t7Var4.setVisibility(i2);
            }
            am3Var.a0(hashSet.contains(Long.valueOf(paaVar.a)), true);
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
                return ((paa) arrayList.get(i)).a;
            }
        }
        return i;
    }

    @Override
    public final int d(int i) {
        return 13;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        View view = vo9Var.a;
        if (!(view instanceof am3)) {
            return;
        }
        am3 am3Var = (am3) view;
        ArrayList arrayList = this.f;
        paa paaVar = (paa) arrayList.get(i);
        am3Var.b0(paaVar.a, paaVar.d, paaVar.c(), false, false);
        boolean z = true;
        am3Var.v0 = true;
        am3Var.a0(this.x.contains(Long.valueOf(paaVar.a)), false);
        if (i + 1 >= arrayList.size()) {
            z = false;
        }
        am3Var.v2 = z;
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        a1b a1bVar = this.y;
        int currentAccount = a1bVar.k1.getCurrentAccount();
        z6c z6cVar = a1bVar.u1;
        k0b k0bVar = new k0b(this, this.c, currentAccount, z6cVar);
        k0bVar.setDialogCellDelegate(a1bVar);
        k0bVar.u0 = true;
        f8c.h(d7c.X5, z6cVar, k0bVar);
        return new vo9(k0bVar);
    }
}
