package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
public final class qna extends tb9 {
    public final Context c;
    public final hy9 d;
    public boolean h;
    public jla s;
    public final foa y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ona n = new ona(this, (byte) 0);
    public final rc9 r = new rc9();
    public final nx5 w = new nx5(new c20(this, (byte) 7));
    public final HashSet x = new HashSet();

    public qna(foa foaVar, Context context) {
        this.y = foaVar;
        this.c = context;
        hy9 F1 = foaVar.y1.getMessagesController().F1();
        this.d = F1;
        if (foaVar.h0()) {
            F1.g(false);
        }
        C(true);
        F(false);
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        return true;
    }

    public final void E(View view) {
        ArrayList arrayList;
        gy9 gy9Var;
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
                    if (((gy9) arrayList.get(i3)).a == dialogId) {
                        gy9Var = (gy9) arrayList.get(i3);
                        break;
                    }
                    i3++;
                } else {
                    gy9Var = null;
                    break;
                }
            }
            if (gy9Var == null) {
                return;
            }
            Long valueOf = Long.valueOf(gy9Var.a);
            HashSet hashSet = this.x;
            boolean contains = hashSet.contains(valueOf);
            long j = gy9Var.a;
            foa foaVar = this.y;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                if (hashSet.size() <= 0 && foaVar.F1) {
                    foaVar.l1(false);
                }
            } else {
                hashSet.add(Long.valueOf(j));
                if (hashSet.size() > 0 && !foaVar.F1) {
                    foaVar.l1(true);
                    r7 r7Var = foaVar.x0;
                    if (r7Var != null) {
                        r7Var.setVisibility(8);
                    }
                    r7 r7Var2 = foaVar.w0;
                    if (r7Var2 != null) {
                        r7Var2.setVisibility(8);
                    }
                }
            }
            foaVar.j1(hashSet.size(), true);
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
                        gy9 gy9Var2 = (gy9) arrayList.get(i4);
                        if (gy9Var2.a == longValue) {
                            if (gy9Var2.b) {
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
            r7 r7Var3 = foaVar.y0;
            if (r7Var3 != null) {
                if (z) {
                    i = 8;
                } else {
                    i = 0;
                }
                r7Var3.setVisibility(i);
            }
            r7 r7Var4 = foaVar.z0;
            if (r7Var4 != null) {
                if (!z) {
                    i2 = 8;
                }
                r7Var4.setVisibility(i2);
            }
            tg3Var.d0(hashSet.contains(Long.valueOf(gy9Var.a)), true);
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
                return ((gy9) arrayList.get(i)).a;
            }
        }
        return i;
    }

    @Override
    public final int d(int i) {
        return 13;
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        View view = zc9Var.a;
        if (!(view instanceof tg3)) {
            return;
        }
        tg3 tg3Var = (tg3) view;
        ArrayList arrayList = this.f;
        gy9 gy9Var = (gy9) arrayList.get(i);
        tg3Var.e0(gy9Var.a, gy9Var.d, gy9Var.c(), false, false);
        boolean z = true;
        tg3Var.t0 = true;
        tg3Var.d0(this.x.contains(Long.valueOf(gy9Var.a)), false);
        if (i + 1 >= arrayList.size()) {
            z = false;
        }
        tg3Var.t2 = z;
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        pna pnaVar = new pna(this, this.c);
        foa foaVar = this.y;
        pnaVar.setDialogCellDelegate(foaVar);
        pnaVar.s0 = true;
        cub.h(etb.d6, foaVar.I1, pnaVar);
        return new zc9(pnaVar);
    }
}
