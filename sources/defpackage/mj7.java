package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class mj7 extends zf9 implements kv7 {
    public mfb E;
    public final Context c;
    public final gw1 f;
    public int h;
    public int n;
    public final rxb s;
    public final int w;
    public final boolean x;
    public String y;
    public final HashSet d = new HashSet();
    public final ArrayList e = new ArrayList();
    public final int r = wkc.t0;
    public final z97 F = new z97(this, (byte) 5);

    public mj7(Context context, gw1 gw1Var, rxb rxbVar, int i, boolean z) {
        this.s = rxbVar;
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
        if (i == ov7.C5 && objArr[0] == this.E) {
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
            arrayList = my6.d0(i2).Z0;
        } else {
            arrayList = kl5.a(i2).b(i).a;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            xa7 xa7Var = (xa7) arrayList.get(i4);
            if ((!xa7Var.B2() || xa7Var.T2) && !hashSet.contains(Integer.valueOf(xa7Var.f1()))) {
                arrayList2.add(xa7Var);
                hashSet.add(Integer.valueOf(xa7Var.f1()));
            }
        }
        int i5 = this.n;
        this.h = arrayList2.size();
        if (i != 0) {
            if (!kl5.a(i2).b(i).n && this.h != 0) {
                i3 = Utilities.j(kl5.a(i2).b(i).m - this.h, 3, 0);
            }
            this.n = i3;
        } else {
            if (!my6.d0(i2).Z1() && this.h != 0) {
                i3 = Utilities.j(my6.d0(i2).k0() - this.h, 3, 0);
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
    public final void t(bh9 bh9Var, int i) {
        boolean z;
        int i2;
        int i3 = bh9Var.f;
        View view = bh9Var.a;
        if (i3 == 0) {
            ji3 ji3Var = (ji3) view;
            ji3Var.s2 = true;
            xa7 xa7Var = (xa7) E(i);
            long B0 = xa7.B0(xa7Var.k);
            int i4 = xa7Var.k.date;
            if (this.x) {
                ji3Var.r0 = true;
                long Q1 = xa7Var.Q1();
                TLRPC.Message message = xa7Var.k;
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
                if (xa7Var.Q3() || bf2.o0(this.r, B0)) {
                    B0 = xa7Var.a1();
                }
                z = true;
                i2 = i4;
            }
            ji3Var.d0(B0, xa7Var, i2, z, false);
            ji3Var.setDialogCellDelegate(new jj7(this));
        } else if (i3 == 2) {
            ((lj7) view).a(this.E);
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        oo4 ji3Var;
        Context context = this.c;
        if (i != 0) {
            rxb rxbVar = this.s;
            if (i != 1) {
                if (i != 2) {
                    ji3Var = null;
                } else {
                    ji3Var = new lj7(context, rxbVar);
                }
            } else {
                oo4 oo4Var = new oo4(context, rxbVar);
                oo4Var.setIsSingleCell(true);
                oo4Var.setViewType(7);
                ji3Var = oo4Var;
            }
        } else {
            ji3Var = new ji3(null, context, true, this.r, this.s);
        }
        return a37.h(ji3Var, ji3Var, -1, -2);
    }
}
