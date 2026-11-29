package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class cf7 extends t99 implements kp7 {
    public n8b E;
    public final Context c;
    public final zv1 f;
    public int h;
    public int n;
    public final wqb s;
    public final int w;
    public final boolean x;
    public String y;
    public final HashSet d = new HashSet();
    public final ArrayList e = new ArrayList();
    public final int r = aec.t0;
    public final c97 F = new c97(this, (byte) 2);

    public cf7(Context context, zv1 zv1Var, wqb wqbVar, int i, boolean z) {
        this.s = wqbVar;
        this.c = context;
        this.f = zv1Var;
        this.w = i;
        this.x = z;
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
        if (i == op7.A5 && objArr[0] == this.E) {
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
            arrayList = iu6.d0(i2).Z0;
        } else {
            arrayList = wg5.a(i2).b(i).a;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            s67 s67Var = (s67) arrayList.get(i4);
            if ((!s67Var.z2() || s67Var.S2) && !hashSet.contains(Integer.valueOf(s67Var.e1()))) {
                arrayList2.add(s67Var);
                hashSet.add(Integer.valueOf(s67Var.e1()));
            }
        }
        int i5 = this.n;
        this.h = arrayList2.size();
        if (i != 0) {
            if (!wg5.a(i2).b(i).n && this.h != 0) {
                i3 = Utilities.j(wg5.a(i2).b(i).m - this.h, 3, 0);
            }
            this.n = i3;
        } else {
            if (!iu6.d0(i2).Z1() && this.h != 0) {
                i3 = Utilities.j(iu6.d0(i2).k0() - this.h, 3, 0);
            }
            this.n = i3;
        }
        int b2 = b();
        if (b < b2) {
            if (i5 > 0) {
                l(b - i5, i5);
            }
            p(b, b2 - b);
            return;
        }
        super.f();
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        boolean z;
        int i2;
        int i3 = xa9Var.f;
        View view = xa9Var.a;
        if (i3 == 0) {
            xg3 xg3Var = (xg3) view;
            xg3Var.t2 = true;
            s67 s67Var = (s67) E(i);
            long B0 = s67.B0(s67Var.k);
            int i4 = s67Var.k.date;
            if (this.x) {
                xg3Var.s0 = true;
                long P1 = s67Var.P1();
                TLRPC.Message message = s67Var.k;
                TLRPC.MessageFwdHeader messageFwdHeader = message.fwd_from;
                if (messageFwdHeader != null) {
                    i2 = messageFwdHeader.date;
                    if (i2 == 0) {
                        int i5 = messageFwdHeader.saved_date;
                        if (i5 != 0) {
                            i2 = i5;
                        }
                    }
                    z = false;
                    B0 = P1;
                }
                i2 = message.date;
                z = false;
                B0 = P1;
            } else {
                if (s67Var.O3() || de2.o0(this.r, B0)) {
                    B0 = s67Var.Z0();
                }
                z = true;
                i2 = i4;
            }
            xg3Var.f0(B0, s67Var, i2, z, false);
            xg3Var.setDialogCellDelegate(new ze7(this));
        } else if (i3 == 2) {
            ((bf7) view).a(this.E);
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        xl4 xg3Var;
        Context context = this.c;
        if (i != 0) {
            wqb wqbVar = this.s;
            if (i != 1) {
                if (i != 2) {
                    xg3Var = null;
                } else {
                    xg3Var = new bf7(context, wqbVar);
                }
            } else {
                xl4 xl4Var = new xl4(context, wqbVar);
                xl4Var.setIsSingleCell(true);
                xl4Var.setViewType(7);
                xg3Var = xl4Var;
            }
        } else {
            xg3Var = new xg3(null, context, true, this.r, this.s);
        }
        return ow6.h(xg3Var, xg3Var, -1, -2);
    }
}
