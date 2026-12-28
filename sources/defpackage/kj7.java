package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class kj7 extends jf9 implements uv7 {
    public rdb H;
    public final Context c;
    public final yv1 f;
    public int h;
    public int n;
    public final wie s;
    public final int w;
    public final boolean x;
    public String y;
    public final HashSet d = new HashSet();
    public final ArrayList e = new ArrayList();
    public final int r = b6f.w0;
    public final av6 I = new av6(this, (byte) 13);

    public kj7(Context context, yv1 yv1Var, wie wieVar, int i, boolean z) {
        this.s = wieVar;
        this.c = context;
        this.f = yv1Var;
        this.w = i;
        this.x = z;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
        if (i != 0 && i != 2) {
            return false;
        }
        return true;
    }

    public final Object E(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.e;
            if (i < arrayList.size()) {
                return arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    @Override
    public final int b() {
        return this.e.size() + this.n;
    }

    @Override
    public final int d(int i) {
        if (i < this.e.size()) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.G5 && objArr[0] == this.H) {
            f();
        }
    }

    @Override
    public final void f() {
        ArrayList arrayList;
        int b = b();
        ArrayList arrayList2 = this.e;
        arrayList2.clear();
        HashSet hashSet = this.d;
        hashSet.clear();
        int i = this.w;
        int i2 = this.r;
        if (i == 0) {
            arrayList = sy6.e0(i2).c1;
        } else {
            arrayList = rl5.a(i2).b(i).a;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            xa7 xa7Var = (xa7) arrayList.get(i4);
            if ((!xa7Var.K2() || xa7Var.V2) && !hashSet.contains(Integer.valueOf(xa7Var.j1()))) {
                arrayList2.add(xa7Var);
                hashSet.add(Integer.valueOf(xa7Var.j1()));
            }
        }
        int i5 = this.n;
        this.h = arrayList2.size();
        if (i != 0) {
            if (!rl5.a(i2).b(i).n && this.h != 0) {
                i3 = Utilities.j(rl5.a(i2).b(i).m - this.h, 3, 0);
            }
            this.n = i3;
        } else {
            if (!sy6.e0(i2).a2() && this.h != 0) {
                i3 = Utilities.j(sy6.e0(i2).l0() - this.h, 3, 0);
            }
            this.n = i3;
        }
        int b2 = b();
        if (b < b2) {
            if (i5 > 0) {
                m(b - i5, i5);
            }
            p(b, b2 - b);
            return;
        }
        super.f();
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        boolean z;
        int i2;
        int i3 = kg9Var.f;
        View view = kg9Var.a;
        if (i3 == 0) {
            xi3 xi3Var = (xi3) view;
            xi3Var.w2 = true;
            xa7 xa7Var = (xa7) E(i);
            long E0 = xa7.E0(xa7Var.k);
            int i4 = xa7Var.k.date;
            if (this.x) {
                xi3Var.u0 = true;
                long X1 = xa7Var.X1();
                TLRPC.Message message = xa7Var.k;
                hfc hfcVar = message.fwd_from;
                if (hfcVar != null) {
                    i2 = hfcVar.date;
                    if (i2 == 0) {
                        int i5 = hfcVar.saved_date;
                        if (i5 != 0) {
                            i2 = i5;
                        }
                    }
                    z = false;
                    E0 = X1;
                }
                i2 = message.date;
                z = false;
                E0 = X1;
            } else {
                if (xa7Var.b4() || pe2.o0(this.r, E0)) {
                    E0 = xa7Var.d1();
                }
                z = true;
                i2 = i4;
            }
            xi3Var.d0(E0, xa7Var, i2, z, false);
            xi3Var.setDialogCellDelegate(new hj7(this));
        } else if (i3 == 2) {
            ((jj7) view).a(this.H);
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        kp4 xi3Var;
        Context context = this.c;
        if (i != 0) {
            wie wieVar = this.s;
            if (i != 1) {
                if (i != 2) {
                    xi3Var = null;
                } else {
                    xi3Var = new jj7(context, wieVar);
                }
            } else {
                kp4 kp4Var = new kp4(context, wieVar);
                kp4Var.setIsSingleCell(true);
                kp4Var.setViewType(7);
                xi3Var = kp4Var;
            }
        } else {
            xi3Var = new xi3(null, context, true, this.r, this.s);
        }
        return ss6.i(xi3Var, xi3Var, -1, -2);
    }
}
