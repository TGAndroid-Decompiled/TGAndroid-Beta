package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
public final class kla extends t99 {
    public final Context c;
    public final gw9 d;
    public boolean h;
    public eja s;
    public final zla y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final xy9 n = new xy9(this, (byte) 27);
    public final pa9 r = new pa9();
    public final hw5 w = new hw5(new r20(this, (byte) 7));
    public final HashSet x = new HashSet();

    public kla(zla zlaVar, Context context) {
        this.y = zlaVar;
        this.c = context;
        gw9 G1 = zlaVar.y1.getMessagesController().G1();
        this.d = G1;
        if (zlaVar.h0()) {
            G1.g(false);
        }
        C(true);
        F(false);
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        return true;
    }

    public final void E(View view) {
        ArrayList arrayList;
        fw9 fw9Var;
        boolean z;
        int i;
        if (view instanceof xg3) {
            xg3 xg3Var = (xg3) view;
            long dialogId = xg3Var.getDialogId();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                arrayList = this.f;
                if (i3 < arrayList.size()) {
                    if (((fw9) arrayList.get(i3)).a == dialogId) {
                        fw9Var = (fw9) arrayList.get(i3);
                        break;
                    }
                    i3++;
                } else {
                    fw9Var = null;
                    break;
                }
            }
            if (fw9Var == null) {
                return;
            }
            Long valueOf = Long.valueOf(fw9Var.a);
            HashSet hashSet = this.x;
            boolean contains = hashSet.contains(valueOf);
            long j = fw9Var.a;
            zla zlaVar = this.y;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                if (hashSet.size() <= 0 && zlaVar.F1) {
                    zlaVar.l1(false);
                }
            } else {
                hashSet.add(Long.valueOf(j));
                if (hashSet.size() > 0 && !zlaVar.F1) {
                    zlaVar.l1(true);
                    r7 r7Var = zlaVar.x0;
                    if (r7Var != null) {
                        r7Var.setVisibility(8);
                    }
                    r7 r7Var2 = zlaVar.w0;
                    if (r7Var2 != null) {
                        r7Var2.setVisibility(8);
                    }
                }
            }
            zlaVar.j1(hashSet.size(), true);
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
                        fw9 fw9Var2 = (fw9) arrayList.get(i4);
                        if (fw9Var2.a == longValue) {
                            if (fw9Var2.b) {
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
            r7 r7Var3 = zlaVar.y0;
            if (r7Var3 != null) {
                if (z) {
                    i = 8;
                } else {
                    i = 0;
                }
                r7Var3.setVisibility(i);
            }
            r7 r7Var4 = zlaVar.z0;
            if (r7Var4 != null) {
                if (!z) {
                    i2 = 8;
                }
                r7Var4.setVisibility(i2);
            }
            xg3Var.e0(hashSet.contains(Long.valueOf(fw9Var.a)), true);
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
                return ((fw9) arrayList.get(i)).a;
            }
        }
        return i;
    }

    @Override
    public final int d(int i) {
        return 13;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        View view = xa9Var.a;
        if (!(view instanceof xg3)) {
            return;
        }
        xg3 xg3Var = (xg3) view;
        ArrayList arrayList = this.f;
        fw9 fw9Var = (fw9) arrayList.get(i);
        xg3Var.f0(fw9Var.a, fw9Var.d, fw9Var.c(), false, false);
        boolean z = true;
        xg3Var.t0 = true;
        xg3Var.e0(this.x.contains(Long.valueOf(fw9Var.a)), false);
        if (i + 1 >= arrayList.size()) {
            z = false;
        }
        xg3Var.t2 = z;
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        jla jlaVar = new jla(this, this.c);
        zla zlaVar = this.y;
        jlaVar.setDialogCellDelegate(zlaVar);
        jlaVar.s0 = true;
        asb.h(brb.d6, zlaVar.I1, jlaVar);
        return new xa9(jlaVar);
    }
}
