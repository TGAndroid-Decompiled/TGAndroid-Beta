package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
public final class vqa extends gf9 {
    public final Context c;
    public final k1a d;
    public boolean h;
    public ooa s;
    public final kra y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final jea n = new jea(this, (byte) 10);
    public final ag9 r = new ag9();
    public final c06 w = new c06(new a30(this, (byte) 7));
    public final HashSet x = new HashSet();

    public vqa(kra kraVar, Context context) {
        this.y = kraVar;
        this.c = context;
        k1a F1 = kraVar.y1.getMessagesController().F1();
        this.d = F1;
        if (kraVar.k0()) {
            F1.g(false);
        }
        C(true);
        F(false);
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        return true;
    }

    public final void E(View view) {
        ArrayList arrayList;
        j1a j1aVar;
        boolean z;
        int i;
        if (view instanceof yh3) {
            yh3 yh3Var = (yh3) view;
            long dialogId = yh3Var.getDialogId();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                arrayList = this.f;
                if (i3 < arrayList.size()) {
                    if (((j1a) arrayList.get(i3)).a == dialogId) {
                        j1aVar = (j1a) arrayList.get(i3);
                        break;
                    }
                    i3++;
                } else {
                    j1aVar = null;
                    break;
                }
            }
            if (j1aVar == null) {
                return;
            }
            Long valueOf = Long.valueOf(j1aVar.a);
            HashSet hashSet = this.x;
            boolean contains = hashSet.contains(valueOf);
            long j = j1aVar.a;
            kra kraVar = this.y;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                if (hashSet.size() <= 0 && kraVar.F1) {
                    kraVar.p1(false);
                }
            } else {
                hashSet.add(Long.valueOf(j));
                if (hashSet.size() > 0 && !kraVar.F1) {
                    kraVar.p1(true);
                    t7 t7Var = kraVar.x0;
                    if (t7Var != null) {
                        t7Var.setVisibility(8);
                    }
                    t7 t7Var2 = kraVar.w0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                }
            }
            kraVar.n1(hashSet.size(), true);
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
                        j1a j1aVar2 = (j1a) arrayList.get(i4);
                        if (j1aVar2.a == longValue) {
                            if (j1aVar2.b) {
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
            t7 t7Var3 = kraVar.y0;
            if (t7Var3 != null) {
                if (z) {
                    i = 8;
                } else {
                    i = 0;
                }
                t7Var3.setVisibility(i);
            }
            t7 t7Var4 = kraVar.z0;
            if (t7Var4 != null) {
                if (!z) {
                    i2 = 8;
                }
                t7Var4.setVisibility(i2);
            }
            yh3Var.c0(hashSet.contains(Long.valueOf(j1aVar.a)), true);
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
                return ((j1a) arrayList.get(i)).a;
            }
        }
        return i;
    }

    @Override
    public final int d(int i) {
        return 13;
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        View view = ig9Var.a;
        if (!(view instanceof yh3)) {
            return;
        }
        yh3 yh3Var = (yh3) view;
        ArrayList arrayList = this.f;
        j1a j1aVar = (j1a) arrayList.get(i);
        yh3Var.d0(j1aVar.a, j1aVar.d, j1aVar.c(), false, false);
        boolean z = true;
        yh3Var.s0 = true;
        yh3Var.c0(this.x.contains(Long.valueOf(j1aVar.a)), false);
        if (i + 1 >= arrayList.size()) {
            z = false;
        }
        yh3Var.s2 = z;
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        kra kraVar = this.y;
        int currentAccount = kraVar.y1.getCurrentAccount();
        iwb iwbVar = kraVar.I1;
        uqa uqaVar = new uqa(this, this.c, currentAccount, iwbVar);
        uqaVar.setDialogCellDelegate(kraVar);
        uqaVar.r0 = true;
        lxb.h(nwb.d6, iwbVar, uqaVar);
        return new ig9(uqaVar);
    }
}
