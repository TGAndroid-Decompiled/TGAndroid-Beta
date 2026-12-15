package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class qj7 extends dg9 implements ov7 {
    public qfb E;
    public final Context c;
    public final gw1 f;
    public int h;
    public int n;
    public final ayb s;
    public final int w;
    public final boolean x;
    public String y;
    public final HashSet d = new HashSet();
    public final ArrayList e = new ArrayList();
    public final int r = glc.t0;
    public final da7 F = new da7(this, (byte) 5);

    public qj7(Context context, gw1 gw1Var, ayb aybVar, int i, boolean z) {
        this.s = aybVar;
        this.c = context;
        this.f = gw1Var;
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
        if (i == sv7.C5 && objArr[0] == this.E) {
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
            arrayList = qy6.d0(i2).Z0;
        } else {
            arrayList = nl5.a(i2).b(i).a;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            bb7 bb7Var = (bb7) arrayList.get(i4);
            if ((!bb7Var.B2() || bb7Var.T2) && !hashSet.contains(Integer.valueOf(bb7Var.f1()))) {
                arrayList2.add(bb7Var);
                hashSet.add(Integer.valueOf(bb7Var.f1()));
            }
        }
        int i5 = this.n;
        this.h = arrayList2.size();
        if (i != 0) {
            if (!nl5.a(i2).b(i).n && this.h != 0) {
                i3 = Utilities.j(nl5.a(i2).b(i).m - this.h, 3, 0);
            }
            this.n = i3;
        } else {
            if (!qy6.d0(i2).Z1() && this.h != 0) {
                i3 = Utilities.j(qy6.d0(i2).k0() - this.h, 3, 0);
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
    public final void t(fh9 fh9Var, int i) {
        boolean z;
        int i2;
        int i3 = fh9Var.f;
        View view = fh9Var.a;
        if (i3 == 0) {
            ki3 ki3Var = (ki3) view;
            ki3Var.s2 = true;
            bb7 bb7Var = (bb7) E(i);
            long B0 = bb7.B0(bb7Var.k);
            int i4 = bb7Var.k.date;
            if (this.x) {
                ki3Var.r0 = true;
                long Q1 = bb7Var.Q1();
                TLRPC.Message message = bb7Var.k;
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
                    B0 = Q1;
                }
                i2 = message.date;
                z = false;
                B0 = Q1;
            } else {
                if (bb7Var.Q3() || bf2.o0(this.r, B0)) {
                    B0 = bb7Var.a1();
                }
                z = true;
                i2 = i4;
            }
            ki3Var.d0(B0, bb7Var, i2, z, false);
            ki3Var.setDialogCellDelegate(new nj7(this));
        } else if (i3 == 2) {
            ((pj7) view).a(this.E);
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        ro4 ki3Var;
        Context context = this.c;
        if (i != 0) {
            ayb aybVar = this.s;
            if (i != 1) {
                if (i != 2) {
                    ki3Var = null;
                } else {
                    ki3Var = new pj7(context, aybVar);
                }
            } else {
                ro4 ro4Var = new ro4(context, aybVar);
                ro4Var.setIsSingleCell(true);
                ro4Var.setViewType(7);
                ki3Var = ro4Var;
            }
        } else {
            ki3Var = new ki3(null, context, true, this.r, this.s);
        }
        return e37.h(ki3Var, ki3Var, -1, -2);
    }
}
