package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class bj7 extends gf9 implements zu7 {
    public feb E;
    public final Context c;
    public final kw1 f;
    public int h;
    public int n;
    public final iwb s;
    public final int w;
    public final boolean x;
    public String y;
    public final HashSet d = new HashSet();
    public final ArrayList e = new ArrayList();
    public final int r = njc.t0;
    public final o97 F = new o97(this, (byte) 6);

    public bj7(Context context, kw1 kw1Var, iwb iwbVar, int i, boolean z) {
        this.s = iwbVar;
        this.c = context;
        this.f = kw1Var;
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
        if (i == dv7.C5 && objArr[0] == this.E) {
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
            arrayList = dy6.d0(i2).Z0;
        } else {
            arrayList = qk5.a(i2).b(i).a;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            pa7 pa7Var = (pa7) arrayList.get(i4);
            if ((!pa7Var.A2() || pa7Var.S2) && !hashSet.contains(Integer.valueOf(pa7Var.f1()))) {
                arrayList2.add(pa7Var);
                hashSet.add(Integer.valueOf(pa7Var.f1()));
            }
        }
        int i5 = this.n;
        this.h = arrayList2.size();
        if (i != 0) {
            if (!qk5.a(i2).b(i).n && this.h != 0) {
                i3 = Utilities.j(qk5.a(i2).b(i).m - this.h, 3, 0);
            }
            this.n = i3;
        } else {
            if (!dy6.d0(i2).Z1() && this.h != 0) {
                i3 = Utilities.j(dy6.d0(i2).k0() - this.h, 3, 0);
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
    public final void t(ig9 ig9Var, int i) {
        boolean z;
        int i2;
        int i3 = ig9Var.f;
        View view = ig9Var.a;
        if (i3 == 0) {
            yh3 yh3Var = (yh3) view;
            yh3Var.s2 = true;
            pa7 pa7Var = (pa7) E(i);
            long B0 = pa7.B0(pa7Var.k);
            int i4 = pa7Var.k.date;
            if (this.x) {
                yh3Var.r0 = true;
                long Q1 = pa7Var.Q1();
                TLRPC.Message message = pa7Var.k;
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
                if (pa7Var.P3() || we2.o0(this.r, B0)) {
                    B0 = pa7Var.a1();
                }
                z = true;
                i2 = i4;
            }
            yh3Var.d0(B0, pa7Var, i2, z, false);
            yh3Var.setDialogCellDelegate(new yi7(this));
        } else if (i3 == 2) {
            ((aj7) view).a(this.E);
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        bo4 yh3Var;
        Context context = this.c;
        if (i != 0) {
            iwb iwbVar = this.s;
            if (i != 1) {
                if (i != 2) {
                    yh3Var = null;
                } else {
                    yh3Var = new aj7(context, iwbVar);
                }
            } else {
                bo4 bo4Var = new bo4(context, iwbVar);
                bo4Var.setIsSingleCell(true);
                bo4Var.setViewType(7);
                yh3Var = bo4Var;
            }
        } else {
            yh3Var = new yh3(null, context, true, this.r, this.s);
        }
        return j07.h(yh3Var, yh3Var, -1, -2);
    }
}
