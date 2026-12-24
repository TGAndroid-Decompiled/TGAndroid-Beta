package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class tk7 extends ai9 implements tw7 {
    public mhb E;
    public final Context c;
    public final zv1 f;
    public int h;
    public int n;
    public final k0c s;
    public final int w;
    public final boolean x;
    public String y;
    public final HashSet d = new HashSet();
    public final ArrayList e = new ArrayList();
    public final int r = znc.t0;
    public final hb7 F = new hb7(this, (byte) 5);

    public tk7(Context context, zv1 zv1Var, k0c k0cVar, int i, boolean z) {
        this.s = k0cVar;
        this.c = context;
        this.f = zv1Var;
        this.w = i;
        this.x = z;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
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
        if (i == xw7.F5 && objArr[0] == this.E) {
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
            arrayList = uz6.e0(i2).Z0;
        } else {
            arrayList = am5.a(i2).b(i).a;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            fc7 fc7Var = (fc7) arrayList.get(i4);
            if ((!fc7Var.F2() || fc7Var.V2) && !hashSet.contains(Integer.valueOf(fc7Var.i1()))) {
                arrayList2.add(fc7Var);
                hashSet.add(Integer.valueOf(fc7Var.i1()));
            }
        }
        int i5 = this.n;
        this.h = arrayList2.size();
        if (i != 0) {
            if (!am5.a(i2).b(i).n && this.h != 0) {
                i3 = Utilities.j(am5.a(i2).b(i).m - this.h, 3, 0);
            }
            this.n = i3;
        } else {
            if (!uz6.e0(i2).a2() && this.h != 0) {
                i3 = Utilities.j(uz6.e0(i2).l0() - this.h, 3, 0);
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
    public final void t(cj9 cj9Var, int i) {
        boolean z;
        int i2;
        int i3 = cj9Var.f;
        View view = cj9Var.a;
        if (i3 == 0) {
            ii3 ii3Var = (ii3) view;
            ii3Var.s2 = true;
            fc7 fc7Var = (fc7) E(i);
            long E0 = fc7.E0(fc7Var.k);
            int i4 = fc7Var.k.date;
            if (this.x) {
                ii3Var.r0 = true;
                long T1 = fc7Var.T1();
                TLRPC.Message message = fc7Var.k;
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
                    E0 = T1;
                }
                i2 = message.date;
                z = false;
                E0 = T1;
            } else {
                if (fc7Var.Y3() || bf2.o0(this.r, E0)) {
                    E0 = fc7Var.d1();
                }
                z = true;
                i2 = i4;
            }
            ii3Var.c0(E0, fc7Var, i2, z, false);
            ii3Var.setDialogCellDelegate(new qk7(this));
        } else if (i3 == 2) {
            ((sk7) view).a(this.E);
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        po4 ii3Var;
        Context context = this.c;
        if (i != 0) {
            k0c k0cVar = this.s;
            if (i != 1) {
                if (i != 2) {
                    ii3Var = null;
                } else {
                    ii3Var = new sk7(context, k0cVar);
                }
            } else {
                po4 po4Var = new po4(context, k0cVar);
                po4Var.setIsSingleCell(true);
                po4Var.setViewType(7);
                ii3Var = po4Var;
            }
        } else {
            ii3Var = new ii3(null, context, true, this.r, this.s);
        }
        return j47.h(ii3Var, ii3Var, -1, -2);
    }
}
