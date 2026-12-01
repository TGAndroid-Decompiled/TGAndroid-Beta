package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class jg7 extends tb9 implements kr7 {
    public sab E;
    public final Context c;
    public final ov1 f;
    public int h;
    public int n;
    public final atb s;
    public final int w;
    public final boolean x;
    public String y;
    public final HashSet d = new HashSet();
    public final ArrayList e = new ArrayList();
    public final int r = dgc.t0;
    public final ja7 F = new ja7(this, (byte) 2);

    public jg7(Context context, ov1 ov1Var, atb atbVar, int i, boolean z) {
        this.s = atbVar;
        this.c = context;
        this.f = ov1Var;
        this.w = i;
        this.x = z;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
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
        if (i == or7.A5 && objArr[0] == this.E) {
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
            arrayList = nv6.d0(i2).Z0;
        } else {
            arrayList = ci5.a(i2).b(i).a;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            z77 z77Var = (z77) arrayList.get(i4);
            if ((!z77Var.z2() || z77Var.S2) && !hashSet.contains(Integer.valueOf(z77Var.e1()))) {
                arrayList2.add(z77Var);
                hashSet.add(Integer.valueOf(z77Var.e1()));
            }
        }
        int i5 = this.n;
        this.h = arrayList2.size();
        if (i != 0) {
            if (!ci5.a(i2).b(i).n && this.h != 0) {
                i3 = Utilities.j(ci5.a(i2).b(i).m - this.h, 3, 0);
            }
            this.n = i3;
        } else {
            if (!nv6.d0(i2).Z1() && this.h != 0) {
                i3 = Utilities.j(nv6.d0(i2).k0() - this.h, 3, 0);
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
    public final void t(zc9 zc9Var, int i) {
        boolean z;
        int i2;
        int i3 = zc9Var.f;
        View view = zc9Var.a;
        if (i3 == 0) {
            tg3 tg3Var = (tg3) view;
            tg3Var.t2 = true;
            z77 z77Var = (z77) E(i);
            long B0 = z77.B0(z77Var.k);
            int i4 = z77Var.k.date;
            if (this.x) {
                tg3Var.s0 = true;
                long P1 = z77Var.P1();
                TLRPC.Message message = z77Var.k;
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
                if (z77Var.O3() || ae2.o0(this.r, B0)) {
                    B0 = z77Var.Z0();
                }
                z = true;
                i2 = i4;
            }
            tg3Var.e0(B0, z77Var, i2, z, false);
            tg3Var.setDialogCellDelegate(new gg7(this));
        } else if (i3 == 2) {
            ((ig7) view).a(this.E);
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        rm4 tg3Var;
        Context context = this.c;
        if (i != 0) {
            atb atbVar = this.s;
            if (i != 1) {
                if (i != 2) {
                    tg3Var = null;
                } else {
                    tg3Var = new ig7(context, atbVar);
                }
            } else {
                rm4 rm4Var = new rm4(context, atbVar);
                rm4Var.setIsSingleCell(true);
                rm4Var.setViewType(7);
                tg3Var = rm4Var;
            }
        } else {
            tg3Var = new tg3(null, context, true, this.r, this.s);
        }
        return rw6.h(tg3Var, tg3Var, -1, -2);
    }
}
