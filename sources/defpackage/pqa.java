package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
public final class pqa extends xe9 {
    public final Context c;
    public final b1a d;
    public boolean h;
    public hoa s;
    public final era y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final jia n = new jia(this, (byte) 8);
    public final rf9 r = new rf9();
    public final a06 w = new a06(new z20(this, (byte) 7));
    public final HashSet x = new HashSet();

    public pqa(era eraVar, Context context) {
        this.y = eraVar;
        this.c = context;
        b1a F1 = eraVar.y1.getMessagesController().F1();
        this.d = F1;
        if (eraVar.k0()) {
            F1.g(false);
        }
        C(true);
        F(false);
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        return true;
    }

    public final void E(View view) {
        ArrayList arrayList;
        a1a a1aVar;
        boolean z;
        int i;
        if (view instanceof xh3) {
            xh3 xh3Var = (xh3) view;
            long dialogId = xh3Var.getDialogId();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                arrayList = this.f;
                if (i3 < arrayList.size()) {
                    if (((a1a) arrayList.get(i3)).a == dialogId) {
                        a1aVar = (a1a) arrayList.get(i3);
                        break;
                    }
                    i3++;
                } else {
                    a1aVar = null;
                    break;
                }
            }
            if (a1aVar == null) {
                return;
            }
            Long valueOf = Long.valueOf(a1aVar.a);
            HashSet hashSet = this.x;
            boolean contains = hashSet.contains(valueOf);
            long j = a1aVar.a;
            era eraVar = this.y;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                if (hashSet.size() <= 0 && eraVar.F1) {
                    eraVar.p1(false);
                }
            } else {
                hashSet.add(Long.valueOf(j));
                if (hashSet.size() > 0 && !eraVar.F1) {
                    eraVar.p1(true);
                    t7 t7Var = eraVar.x0;
                    if (t7Var != null) {
                        t7Var.setVisibility(8);
                    }
                    t7 t7Var2 = eraVar.w0;
                    if (t7Var2 != null) {
                        t7Var2.setVisibility(8);
                    }
                }
            }
            eraVar.n1(hashSet.size(), true);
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
                        a1a a1aVar2 = (a1a) arrayList.get(i4);
                        if (a1aVar2.a == longValue) {
                            if (a1aVar2.b) {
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
            t7 t7Var3 = eraVar.y0;
            if (t7Var3 != null) {
                if (z) {
                    i = 8;
                } else {
                    i = 0;
                }
                t7Var3.setVisibility(i);
            }
            t7 t7Var4 = eraVar.z0;
            if (t7Var4 != null) {
                if (!z) {
                    i2 = 8;
                }
                t7Var4.setVisibility(i2);
            }
            xh3Var.c0(hashSet.contains(Long.valueOf(a1aVar.a)), true);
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
                return ((a1a) arrayList.get(i)).a;
            }
        }
        return i;
    }

    @Override
    public final int d(int i) {
        return 13;
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        View view = zf9Var.a;
        if (!(view instanceof xh3)) {
            return;
        }
        xh3 xh3Var = (xh3) view;
        ArrayList arrayList = this.f;
        a1a a1aVar = (a1a) arrayList.get(i);
        xh3Var.d0(a1aVar.a, a1aVar.d, a1aVar.c(), false, false);
        boolean z = true;
        xh3Var.s0 = true;
        xh3Var.c0(this.x.contains(Long.valueOf(a1aVar.a)), false);
        if (i + 1 >= arrayList.size()) {
            z = false;
        }
        xh3Var.s2 = z;
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        era eraVar = this.y;
        int currentAccount = eraVar.y1.getCurrentAccount();
        ewb ewbVar = eraVar.I1;
        oqa oqaVar = new oqa(this, this.c, currentAccount, ewbVar);
        oqaVar.setDialogCellDelegate(eraVar);
        oqaVar.r0 = true;
        hxb.h(jwb.d6, ewbVar, oqaVar);
        return new zf9(oqaVar);
    }
}
