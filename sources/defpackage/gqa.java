package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
public final class gqa extends jf9 {
    public final Context c;
    public final s1a d;
    public boolean h;
    public roa s;
    public final uqa y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final i7a n = new i7a(this, (byte) 23);
    public final cg9 r = new cg9();
    public final m16 w = new m16(new t30(this, (byte) 7));
    public final HashSet x = new HashSet();

    public gqa(uqa uqaVar, Context context) {
        this.y = uqaVar;
        this.c = context;
        s1a J1 = uqaVar.k1.getMessagesController().J1();
        this.d = J1;
        if (uqaVar.l0()) {
            J1.g(false);
        }
        C(true);
        F(false);
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        return true;
    }

    public final void E(View view) {
        ArrayList arrayList;
        r1a r1aVar;
        boolean z;
        int i;
        if (view instanceof xi3) {
            xi3 xi3Var = (xi3) view;
            long dialogId = xi3Var.getDialogId();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                arrayList = this.f;
                if (i3 < arrayList.size()) {
                    if (((r1a) arrayList.get(i3)).a == dialogId) {
                        r1aVar = (r1a) arrayList.get(i3);
                        break;
                    }
                    i3++;
                } else {
                    r1aVar = null;
                    break;
                }
            }
            if (r1aVar == null) {
                return;
            }
            Long valueOf = Long.valueOf(r1aVar.a);
            HashSet hashSet = this.x;
            boolean contains = hashSet.contains(valueOf);
            long j = r1aVar.a;
            uqa uqaVar = this.y;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                if (hashSet.size() <= 0 && uqaVar.r1) {
                    uqaVar.s1(false);
                }
            } else {
                hashSet.add(Long.valueOf(j));
                if (hashSet.size() > 0 && !uqaVar.r1) {
                    uqaVar.s1(true);
                    r7 r7Var = uqaVar.l0;
                    if (r7Var != null) {
                        r7Var.setVisibility(8);
                    }
                    r7 r7Var2 = uqaVar.k0;
                    if (r7Var2 != null) {
                        r7Var2.setVisibility(8);
                    }
                }
            }
            uqaVar.q1(hashSet.size(), true);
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
                        r1a r1aVar2 = (r1a) arrayList.get(i4);
                        if (r1aVar2.a == longValue) {
                            if (r1aVar2.b) {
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
            r7 r7Var3 = uqaVar.m0;
            if (r7Var3 != null) {
                if (z) {
                    i = 8;
                } else {
                    i = 0;
                }
                r7Var3.setVisibility(i);
            }
            r7 r7Var4 = uqaVar.n0;
            if (r7Var4 != null) {
                if (!z) {
                    i2 = 8;
                }
                r7Var4.setVisibility(i2);
            }
            xi3Var.c0(hashSet.contains(Long.valueOf(r1aVar.a)), true);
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
                return ((r1a) arrayList.get(i)).a;
            }
        }
        return i;
    }

    @Override
    public final int d(int i) {
        return 13;
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        View view = kg9Var.a;
        if (!(view instanceof xi3)) {
            return;
        }
        xi3 xi3Var = (xi3) view;
        ArrayList arrayList = this.f;
        r1a r1aVar = (r1a) arrayList.get(i);
        xi3Var.d0(r1aVar.a, r1aVar.d, r1aVar.c(), false, false);
        boolean z = true;
        xi3Var.v0 = true;
        xi3Var.c0(this.x.contains(Long.valueOf(r1aVar.a)), false);
        if (i + 1 >= arrayList.size()) {
            z = false;
        }
        xi3Var.w2 = z;
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        uqa uqaVar = this.y;
        int currentAccount = uqaVar.k1.getCurrentAccount();
        wie wieVar = uqaVar.u1;
        fqa fqaVar = new fqa(this, this.c, currentAccount, wieVar);
        fqaVar.setDialogCellDelegate(uqaVar);
        fqaVar.u0 = true;
        cke.h(aje.X5, wieVar, fqaVar);
        return new kg9(fqaVar);
    }
}
