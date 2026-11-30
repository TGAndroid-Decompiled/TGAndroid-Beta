package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class ge7 extends k99 implements ap7 {
    public g8b E;
    public final Context c;
    public final cv1 f;
    public int h;
    public int n;
    public final kqb s;
    public final int w;
    public final boolean x;
    public String y;
    public final HashSet d = new HashSet();
    public final ArrayList e = new ArrayList();
    public final int r = pdc.t0;
    public final gb6 F = new gb6(this, (byte) 28);

    public ge7(Context context, cv1 cv1Var, kqb kqbVar, int i, boolean z) {
        this.s = kqbVar;
        this.c = context;
        this.f = cv1Var;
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
        if (i == ep7.A5 && objArr[0] == this.E) {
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
            arrayList = ot6.d0(i2).Z0;
        } else {
            arrayList = bg5.a(i2).b(i).a;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            y57 y57Var = (y57) arrayList.get(i4);
            if ((!y57Var.z2() || y57Var.S2) && !hashSet.contains(Integer.valueOf(y57Var.e1()))) {
                arrayList2.add(y57Var);
                hashSet.add(Integer.valueOf(y57Var.e1()));
            }
        }
        int i5 = this.n;
        this.h = arrayList2.size();
        if (i != 0) {
            if (!bg5.a(i2).b(i).n && this.h != 0) {
                i3 = Utilities.j(bg5.a(i2).b(i).m - this.h, 3, 0);
            }
            this.n = i3;
        } else {
            if (!ot6.d0(i2).Z1() && this.h != 0) {
                i3 = Utilities.j(ot6.d0(i2).k0() - this.h, 3, 0);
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
    public final void t(na9 na9Var, int i) {
        boolean z;
        int i2;
        int i3 = na9Var.f;
        View view = na9Var.a;
        if (i3 == 0) {
            xf3 xf3Var = (xf3) view;
            xf3Var.t2 = true;
            y57 y57Var = (y57) E(i);
            long B0 = y57.B0(y57Var.k);
            int i4 = y57Var.k.date;
            if (this.x) {
                xf3Var.s0 = true;
                long P1 = y57Var.P1();
                TLRPC.Message message = y57Var.k;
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
                if (y57Var.O3() || fd2.o0(this.r, B0)) {
                    B0 = y57Var.Z0();
                }
                z = true;
                i2 = i4;
            }
            xf3Var.e0(B0, y57Var, i2, z, false);
            xf3Var.setDialogCellDelegate(new de7(this));
        } else if (i3 == 2) {
            ((fe7) view).a(this.E);
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        pl4 xf3Var;
        Context context = this.c;
        if (i != 0) {
            kqb kqbVar = this.s;
            if (i != 1) {
                if (i != 2) {
                    xf3Var = null;
                } else {
                    xf3Var = new fe7(context, kqbVar);
                }
            } else {
                pl4 pl4Var = new pl4(context, kqbVar);
                pl4Var.setIsSingleCell(true);
                pl4Var.setViewType(7);
                xf3Var = pl4Var;
            }
        } else {
            xf3Var = new xf3(null, context, true, this.r, this.s);
        }
        return uv6.h(xf3Var, xf3Var, -1, -2);
    }
}
