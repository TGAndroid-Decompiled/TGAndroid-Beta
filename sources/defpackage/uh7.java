package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class uh7 extends be9 implements ut7 {
    public jdb E;
    public final Context c;
    public final gw1 f;
    public int h;
    public int n;
    public final nvb s;
    public final int w;
    public final boolean x;
    public String y;
    public final HashSet d = new HashSet();
    public final ArrayList e = new ArrayList();
    public final int r = uic.t0;
    public final ub7 F = new ub7(this, (byte) 2);

    public uh7(Context context, gw1 gw1Var, nvb nvbVar, int i, boolean z) {
        this.s = nvbVar;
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
        if (i == yt7.C5 && objArr[0] == this.E) {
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
            arrayList = yw6.d0(i2).Z0;
        } else {
            arrayList = mj5.a(i2).b(i).a;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            k97 k97Var = (k97) arrayList.get(i4);
            if ((!k97Var.A2() || k97Var.S2) && !hashSet.contains(Integer.valueOf(k97Var.f1()))) {
                arrayList2.add(k97Var);
                hashSet.add(Integer.valueOf(k97Var.f1()));
            }
        }
        int i5 = this.n;
        this.h = arrayList2.size();
        if (i != 0) {
            if (!mj5.a(i2).b(i).n && this.h != 0) {
                i3 = Utilities.j(mj5.a(i2).b(i).m - this.h, 3, 0);
            }
            this.n = i3;
        } else {
            if (!yw6.d0(i2).Z1() && this.h != 0) {
                i3 = Utilities.j(yw6.d0(i2).k0() - this.h, 3, 0);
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
    public final void t(ef9 ef9Var, int i) {
        boolean z;
        int i2;
        int i3 = ef9Var.f;
        View view = ef9Var.a;
        if (i3 == 0) {
            sh3 sh3Var = (sh3) view;
            sh3Var.s2 = true;
            k97 k97Var = (k97) E(i);
            long B0 = k97.B0(k97Var.k);
            int i4 = k97Var.k.date;
            if (this.x) {
                sh3Var.r0 = true;
                long Q1 = k97Var.Q1();
                TLRPC.Message message = k97Var.k;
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
                if (k97Var.P3() || se2.o0(this.r, B0)) {
                    B0 = k97Var.a1();
                }
                z = true;
                i2 = i4;
            }
            sh3Var.e0(B0, k97Var, i2, z, false);
            sh3Var.setDialogCellDelegate(new rh7(this));
        } else if (i3 == 2) {
            ((th7) view).a(this.E);
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        wn4 sh3Var;
        Context context = this.c;
        if (i != 0) {
            nvb nvbVar = this.s;
            if (i != 1) {
                if (i != 2) {
                    sh3Var = null;
                } else {
                    sh3Var = new th7(context, nvbVar);
                }
            } else {
                wn4 wn4Var = new wn4(context, nvbVar);
                wn4Var.setIsSingleCell(true);
                wn4Var.setViewType(7);
                sh3Var = wn4Var;
            }
        } else {
            sh3Var = new sh3(null, context, true, this.r, this.s);
        }
        return ez6.h(sh3Var, sh3Var, -1, -2);
    }
}
