package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
public final class doa extends kc9 {
    public final Context c;
    public final wy9 d;
    public boolean h;
    public xla s;
    public final toa y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final e1a n = new e1a(this, (byte) 29);
    public final gd9 r = new gd9();
    public final hy5 w = new hy5(new p20(this, (byte) 7));
    public final HashSet x = new HashSet();

    public doa(toa toaVar, Context context) {
        this.y = toaVar;
        this.c = context;
        wy9 F1 = toaVar.y1.getMessagesController().F1();
        this.d = F1;
        if (toaVar.h0()) {
            F1.g(false);
        }
        C(true);
        F(false);
    }

    @Override
    public final boolean D(od9 od9Var) {
        return true;
    }

    public final void E(View view) {
        ArrayList arrayList;
        vy9 vy9Var;
        boolean z;
        int i;
        if (view instanceof mh3) {
            mh3 mh3Var = (mh3) view;
            long dialogId = mh3Var.getDialogId();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                arrayList = this.f;
                if (i3 < arrayList.size()) {
                    if (((vy9) arrayList.get(i3)).a == dialogId) {
                        vy9Var = (vy9) arrayList.get(i3);
                        break;
                    }
                    i3++;
                } else {
                    vy9Var = null;
                    break;
                }
            }
            if (vy9Var == null) {
                return;
            }
            Long valueOf = Long.valueOf(vy9Var.a);
            HashSet hashSet = this.x;
            boolean contains = hashSet.contains(valueOf);
            long j = vy9Var.a;
            toa toaVar = this.y;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                if (hashSet.size() <= 0 && toaVar.F1) {
                    toaVar.l1(false);
                }
            } else {
                hashSet.add(Long.valueOf(j));
                if (hashSet.size() > 0 && !toaVar.F1) {
                    toaVar.l1(true);
                    r7 r7Var = toaVar.x0;
                    if (r7Var != null) {
                        r7Var.setVisibility(8);
                    }
                    r7 r7Var2 = toaVar.w0;
                    if (r7Var2 != null) {
                        r7Var2.setVisibility(8);
                    }
                }
            }
            toaVar.j1(hashSet.size(), true);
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
                        vy9 vy9Var2 = (vy9) arrayList.get(i4);
                        if (vy9Var2.a == longValue) {
                            if (vy9Var2.b) {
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
            r7 r7Var3 = toaVar.y0;
            if (r7Var3 != null) {
                if (z) {
                    i = 8;
                } else {
                    i = 0;
                }
                r7Var3.setVisibility(i);
            }
            r7 r7Var4 = toaVar.z0;
            if (r7Var4 != null) {
                if (!z) {
                    i2 = 8;
                }
                r7Var4.setVisibility(i2);
            }
            mh3Var.e0(hashSet.contains(Long.valueOf(vy9Var.a)), true);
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
                return ((vy9) arrayList.get(i)).a;
            }
        }
        return i;
    }

    @Override
    public final int d(int i) {
        return 13;
    }

    @Override
    public final void t(od9 od9Var, int i) {
        View view = od9Var.a;
        if (!(view instanceof mh3)) {
            return;
        }
        mh3 mh3Var = (mh3) view;
        ArrayList arrayList = this.f;
        vy9 vy9Var = (vy9) arrayList.get(i);
        mh3Var.f0(vy9Var.a, vy9Var.d, vy9Var.c(), false, false);
        boolean z = true;
        mh3Var.t0 = true;
        mh3Var.e0(this.x.contains(Long.valueOf(vy9Var.a)), false);
        if (i + 1 >= arrayList.size()) {
            z = false;
        }
        mh3Var.t2 = z;
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        coa coaVar = new coa(this, this.c);
        toa toaVar = this.y;
        coaVar.setDialogCellDelegate(toaVar);
        coaVar.s0 = true;
        uub.h(wtb.d6, toaVar.I1, coaVar);
        return new od9(coaVar);
    }
}
