package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class oq7 extends no9 implements a38 {
    public apb H;
    public final Context c;
    public final rx1 f;
    public int h;
    public int n;
    public final krd s;
    public final int w;
    public final boolean x;
    public String y;
    public final HashSet d = new HashSet();
    public final ArrayList e = new ArrayList();
    public final int r = mfe.w0;
    public final c57 I = new c57(this, (byte) 11);

    public oq7(Context context, rx1 rx1Var, krd krdVar, int i, boolean z) {
        this.s = krdVar;
        this.c = context;
        this.f = rx1Var;
        this.w = i;
        this.x = z;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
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
        if (i == e38.G5 && objArr[0] == this.H) {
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
            arrayList = q57.e0(i2).c1;
        } else {
            arrayList = fr5.a(i2).b(i).a;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            vh7 vh7Var = (vh7) arrayList.get(i4);
            if ((!vh7Var.J2() || vh7Var.V2) && !hashSet.contains(Integer.valueOf(vh7Var.i1()))) {
                arrayList2.add(vh7Var);
                hashSet.add(Integer.valueOf(vh7Var.i1()));
            }
        }
        int i5 = this.n;
        this.h = arrayList2.size();
        if (i != 0) {
            if (!fr5.a(i2).b(i).n && this.h != 0) {
                i3 = Utilities.j(fr5.a(i2).b(i).m - this.h, 3, 0);
            }
            this.n = i3;
        } else {
            if (!q57.e0(i2).a2() && this.h != 0) {
                i3 = Utilities.j(q57.e0(i2).l0() - this.h, 3, 0);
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
    public final void t(pp9 pp9Var, int i) {
        boolean z;
        int i2;
        int i3 = pp9Var.f;
        View view = pp9Var.a;
        if (i3 == 0) {
            vl3 vl3Var = (vl3) view;
            vl3Var.w2 = true;
            vh7 vh7Var = (vh7) E(i);
            long E0 = vh7.E0(vh7Var.k);
            int i4 = vh7Var.k.date;
            if (this.x) {
                vl3Var.u0 = true;
                long W1 = vh7Var.W1();
                TLRPC.Message message = vh7Var.k;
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
                    E0 = W1;
                }
                i2 = message.date;
                z = false;
                E0 = W1;
            } else {
                if (vh7Var.a4() || yg2.o0(this.r, E0)) {
                    E0 = vh7Var.d1();
                }
                z = true;
                i2 = i4;
            }
            vl3Var.b0(E0, vh7Var, i2, z, false);
            vl3Var.setDialogCellDelegate(new lq7(this));
        } else if (i3 == 2) {
            ((nq7) view).a(this.H);
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        it4 vl3Var;
        Context context = this.c;
        if (i != 0) {
            krd krdVar = this.s;
            if (i != 1) {
                if (i != 2) {
                    vl3Var = null;
                } else {
                    vl3Var = new nq7(context, krdVar);
                }
            } else {
                it4 it4Var = new it4(context, krdVar);
                it4Var.setIsSingleCell(true);
                it4Var.setViewType(7);
                vl3Var = it4Var;
            }
        } else {
            vl3Var = new vl3(null, context, true, this.r, this.s);
        }
        return qz6.h(vl3Var, vl3Var, -1, -2);
    }
}
