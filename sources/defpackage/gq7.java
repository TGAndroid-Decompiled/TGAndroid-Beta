package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class gq7 extends tn9 implements r28 {
    public iob H;
    public final Context c;
    public final wx1 f;
    public int h;
    public int n;
    public final z6c s;
    public final int w;
    public final boolean x;
    public String y;
    public final HashSet d = new HashSet();
    public final ArrayList e = new ArrayList();
    public final int r = yuc.w0;
    public final r17 I = new r17(this, (byte) 13);

    public gq7(Context context, wx1 wx1Var, z6c z6cVar, int i, boolean z) {
        this.s = z6cVar;
        this.c = context;
        this.f = wx1Var;
        this.w = i;
        this.x = z;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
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
        if (i == v28.G5 && objArr[0] == this.H) {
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
            arrayList = i57.e0(i2).c1;
        } else {
            arrayList = kr5.a(i2).b(i).a;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            qh7 qh7Var = (qh7) arrayList.get(i4);
            if ((!qh7Var.J2() || qh7Var.V2) && !hashSet.contains(Integer.valueOf(qh7Var.i1()))) {
                arrayList2.add(qh7Var);
                hashSet.add(Integer.valueOf(qh7Var.i1()));
            }
        }
        int i5 = this.n;
        this.h = arrayList2.size();
        if (i != 0) {
            if (!kr5.a(i2).b(i).n && this.h != 0) {
                i3 = Utilities.j(kr5.a(i2).b(i).m - this.h, 3, 0);
            }
            this.n = i3;
        } else {
            if (!i57.e0(i2).a2() && this.h != 0) {
                i3 = Utilities.j(i57.e0(i2).l0() - this.h, 3, 0);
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
    public final void t(vo9 vo9Var, int i) {
        boolean z;
        int i2;
        int i3 = vo9Var.f;
        View view = vo9Var.a;
        if (i3 == 0) {
            am3 am3Var = (am3) view;
            am3Var.v2 = true;
            qh7 qh7Var = (qh7) E(i);
            long E0 = qh7.E0(qh7Var.k);
            int i4 = qh7Var.k.date;
            if (this.x) {
                am3Var.u0 = true;
                long W1 = qh7Var.W1();
                TLRPC.Message message = qh7Var.k;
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
                if (qh7Var.a4() || fh2.o0(this.r, E0)) {
                    E0 = qh7Var.d1();
                }
                z = true;
                i2 = i4;
            }
            am3Var.b0(E0, qh7Var, i2, z, false);
            am3Var.setDialogCellDelegate(new dq7(this));
        } else if (i3 == 2) {
            ((fq7) view).a(this.H);
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        nt4 am3Var;
        Context context = this.c;
        if (i != 0) {
            z6c z6cVar = this.s;
            if (i != 1) {
                if (i != 2) {
                    am3Var = null;
                } else {
                    am3Var = new fq7(context, z6cVar);
                }
            } else {
                nt4 nt4Var = new nt4(context, z6cVar);
                nt4Var.setIsSingleCell(true);
                nt4Var.setViewType(7);
                am3Var = nt4Var;
            }
        } else {
            am3Var = new am3(null, context, true, this.r, this.s);
        }
        return jz6.h(am3Var, am3Var, -1, -2);
    }
}
