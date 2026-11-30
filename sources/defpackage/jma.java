package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
public final class jma extends qa9 {
    public final Context c;
    public final ex9 d;
    public boolean h;
    public dka s;
    public final yma y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final q0a n = new q0a(this, (byte) 26);
    public final mb9 r = new mb9();
    public final pw5 w = new pw5(new r10(this, (byte) 7));
    public final HashSet x = new HashSet();

    public jma(yma ymaVar, Context context) {
        this.y = ymaVar;
        this.c = context;
        ex9 F1 = ymaVar.y1.getMessagesController().F1();
        this.d = F1;
        if (ymaVar.h0()) {
            F1.g(false);
        }
        C(true);
        F(false);
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        return true;
    }

    public final void E(View view) {
        ArrayList arrayList;
        dx9 dx9Var;
        boolean z;
        int i;
        if (view instanceof ag3) {
            ag3 ag3Var = (ag3) view;
            long dialogId = ag3Var.getDialogId();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                arrayList = this.f;
                if (i3 < arrayList.size()) {
                    if (((dx9) arrayList.get(i3)).a == dialogId) {
                        dx9Var = (dx9) arrayList.get(i3);
                        break;
                    }
                    i3++;
                } else {
                    dx9Var = null;
                    break;
                }
            }
            if (dx9Var == null) {
                return;
            }
            Long valueOf = Long.valueOf(dx9Var.a);
            HashSet hashSet = this.x;
            boolean contains = hashSet.contains(valueOf);
            long j = dx9Var.a;
            yma ymaVar = this.y;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                if (hashSet.size() <= 0 && ymaVar.F1) {
                    ymaVar.l1(false);
                }
            } else {
                hashSet.add(Long.valueOf(j));
                if (hashSet.size() > 0 && !ymaVar.F1) {
                    ymaVar.l1(true);
                    r7 r7Var = ymaVar.x0;
                    if (r7Var != null) {
                        r7Var.setVisibility(8);
                    }
                    r7 r7Var2 = ymaVar.w0;
                    if (r7Var2 != null) {
                        r7Var2.setVisibility(8);
                    }
                }
            }
            ymaVar.j1(hashSet.size(), true);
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
                        dx9 dx9Var2 = (dx9) arrayList.get(i4);
                        if (dx9Var2.a == longValue) {
                            if (dx9Var2.b) {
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
            r7 r7Var3 = ymaVar.y0;
            if (r7Var3 != null) {
                if (z) {
                    i = 8;
                } else {
                    i = 0;
                }
                r7Var3.setVisibility(i);
            }
            r7 r7Var4 = ymaVar.z0;
            if (r7Var4 != null) {
                if (!z) {
                    i2 = 8;
                }
                r7Var4.setVisibility(i2);
            }
            ag3Var.e0(hashSet.contains(Long.valueOf(dx9Var.a)), true);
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
                return ((dx9) arrayList.get(i)).a;
            }
        }
        return i;
    }

    @Override
    public final int d(int i) {
        return 13;
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        View view = ub9Var.a;
        if (!(view instanceof ag3)) {
            return;
        }
        ag3 ag3Var = (ag3) view;
        ArrayList arrayList = this.f;
        dx9 dx9Var = (dx9) arrayList.get(i);
        ag3Var.f0(dx9Var.a, dx9Var.d, dx9Var.c(), false, false);
        boolean z = true;
        ag3Var.t0 = true;
        ag3Var.e0(this.x.contains(Long.valueOf(dx9Var.a)), false);
        if (i + 1 >= arrayList.size()) {
            z = false;
        }
        ag3Var.t2 = z;
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        ima imaVar = new ima(this, this.c);
        yma ymaVar = this.y;
        imaVar.setDialogCellDelegate(ymaVar);
        imaVar.s0 = true;
        vsb.h(xrb.d6, ymaVar.I1, imaVar);
        return new ub9(imaVar);
    }
}
