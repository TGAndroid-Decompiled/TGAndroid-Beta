package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
public final class vta extends ai9 {
    public final Context c;
    public final h4a d;
    public boolean h;
    public tra s;
    public final kua y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final jha n = new jha(this, (byte) 10);
    public final ui9 r = new ui9();
    public final m16 w = new m16(new z20(this, (byte) 7));
    public final HashSet x = new HashSet();

    public vta(kua kuaVar, Context context) {
        this.y = kuaVar;
        this.c = context;
        h4a H1 = kuaVar.h1.getMessagesController().H1();
        this.d = H1;
        if (kuaVar.k0()) {
            H1.g(false);
        }
        C(true);
        F(false);
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        return true;
    }

    public final void E(View view) {
        ArrayList arrayList;
        g4a g4aVar;
        boolean z;
        int i;
        if (view instanceof ii3) {
            ii3 ii3Var = (ii3) view;
            long dialogId = ii3Var.getDialogId();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                arrayList = this.f;
                if (i3 < arrayList.size()) {
                    if (((g4a) arrayList.get(i3)).a == dialogId) {
                        g4aVar = (g4a) arrayList.get(i3);
                        break;
                    }
                    i3++;
                } else {
                    g4aVar = null;
                    break;
                }
            }
            if (g4aVar == null) {
                return;
            }
            Long valueOf = Long.valueOf(g4aVar.a);
            HashSet hashSet = this.x;
            boolean contains = hashSet.contains(valueOf);
            long j = g4aVar.a;
            kua kuaVar = this.y;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                if (hashSet.size() <= 0 && kuaVar.o1) {
                    kuaVar.r1(false);
                }
            } else {
                hashSet.add(Long.valueOf(j));
                if (hashSet.size() > 0 && !kuaVar.o1) {
                    kuaVar.r1(true);
                    t7 t7Var = kuaVar.i0;
                    if (t7Var != null) {
                        t7Var.setVisibility(8);
                    }
                    t7 t7Var2 = kuaVar.h0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                }
            }
            kuaVar.p1(hashSet.size(), true);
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
                        g4a g4aVar2 = (g4a) arrayList.get(i4);
                        if (g4aVar2.a == longValue) {
                            if (g4aVar2.b) {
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
            t7 t7Var3 = kuaVar.j0;
            if (t7Var3 != null) {
                if (z) {
                    i = 8;
                } else {
                    i = 0;
                }
                t7Var3.setVisibility(i);
            }
            t7 t7Var4 = kuaVar.k0;
            if (t7Var4 != null) {
                if (!z) {
                    i2 = 8;
                }
                t7Var4.setVisibility(i2);
            }
            ii3Var.b0(hashSet.contains(Long.valueOf(g4aVar.a)), true);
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
                return ((g4a) arrayList.get(i)).a;
            }
        }
        return i;
    }

    @Override
    public final int d(int i) {
        return 13;
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        View view = cj9Var.a;
        if (!(view instanceof ii3)) {
            return;
        }
        ii3 ii3Var = (ii3) view;
        ArrayList arrayList = this.f;
        g4a g4aVar = (g4a) arrayList.get(i);
        ii3Var.c0(g4aVar.a, g4aVar.d, g4aVar.c(), false, false);
        boolean z = true;
        ii3Var.s0 = true;
        ii3Var.b0(this.x.contains(Long.valueOf(g4aVar.a)), false);
        if (i + 1 >= arrayList.size()) {
            z = false;
        }
        ii3Var.s2 = z;
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        kua kuaVar = this.y;
        int currentAccount = kuaVar.h1.getCurrentAccount();
        k0c k0cVar = kuaVar.r1;
        uta utaVar = new uta(this, this.c, currentAccount, k0cVar);
        utaVar.setDialogCellDelegate(kuaVar);
        utaVar.r0 = true;
        r1c.h(p0c.X5, k0cVar, utaVar);
        return new cj9(utaVar);
    }
}
