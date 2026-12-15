package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class pj7 extends cg9 implements nv7 {
    public pfb E;
    public final Context c;
    public final gw1 f;
    public int h;
    public int n;
    public final yxb s;
    public final int w;
    public final boolean x;
    public String y;
    public final HashSet d = new HashSet();
    public final ArrayList e = new ArrayList();
    public final int r = dlc.t0;
    public final ca7 F = new ca7(this, (byte) 5);

    public pj7(Context context, gw1 gw1Var, yxb yxbVar, int i, boolean z) {
        this.s = yxbVar;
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
        if (i == rv7.C5 && objArr[0] == this.E) {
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
            arrayList = py6.d0(i2).Z0;
        } else {
            arrayList = ml5.a(i2).b(i).a;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            ab7 ab7Var = (ab7) arrayList.get(i4);
            if ((!ab7Var.B2() || ab7Var.T2) && !hashSet.contains(Integer.valueOf(ab7Var.f1()))) {
                arrayList2.add(ab7Var);
                hashSet.add(Integer.valueOf(ab7Var.f1()));
            }
        }
        int i5 = this.n;
        this.h = arrayList2.size();
        if (i != 0) {
            if (!ml5.a(i2).b(i).n && this.h != 0) {
                i3 = Utilities.j(ml5.a(i2).b(i).m - this.h, 3, 0);
            }
            this.n = i3;
        } else {
            if (!py6.d0(i2).Z1() && this.h != 0) {
                i3 = Utilities.j(py6.d0(i2).k0() - this.h, 3, 0);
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
    public final void t(eh9 eh9Var, int i) {
        boolean z;
        int i2;
        int i3 = eh9Var.f;
        View view = eh9Var.a;
        if (i3 == 0) {
            ki3 ki3Var = (ki3) view;
            ki3Var.s2 = true;
            ab7 ab7Var = (ab7) E(i);
            long B0 = ab7.B0(ab7Var.k);
            int i4 = ab7Var.k.date;
            if (this.x) {
                ki3Var.r0 = true;
                long Q1 = ab7Var.Q1();
                TLRPC.Message message = ab7Var.k;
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
                if (ab7Var.Q3() || bf2.o0(this.r, B0)) {
                    B0 = ab7Var.a1();
                }
                z = true;
                i2 = i4;
            }
            ki3Var.d0(B0, ab7Var, i2, z, false);
            ki3Var.setDialogCellDelegate(new mj7(this));
        } else if (i3 == 2) {
            ((oj7) view).a(this.E);
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        qo4 ki3Var;
        Context context = this.c;
        if (i != 0) {
            yxb yxbVar = this.s;
            if (i != 1) {
                if (i != 2) {
                    ki3Var = null;
                } else {
                    ki3Var = new oj7(context, yxbVar);
                }
            } else {
                qo4 qo4Var = new qo4(context, yxbVar);
                qo4Var.setIsSingleCell(true);
                qo4Var.setViewType(7);
                ki3Var = qo4Var;
            }
        } else {
            ki3Var = new ki3(null, context, true, this.r, this.s);
        }
        return d37.h(ki3Var, ki3Var, -1, -2);
    }
}
