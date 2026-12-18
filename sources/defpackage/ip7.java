package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class ip7 extends an9 implements r18 {
    public jnb H;
    public final Context c;
    public final zw1 f;
    public int h;
    public int n;
    public final f6c s;
    public final int w;
    public final boolean x;
    public String y;
    public final HashSet d = new HashSet();
    public final ArrayList e = new ArrayList();
    public final int r = ztc.w0;
    public final vf7 I = new vf7(this, (byte) 5);

    public ip7(Context context, zw1 zw1Var, f6c f6cVar, int i, boolean z) {
        this.s = f6cVar;
        this.c = context;
        this.f = zw1Var;
        this.w = i;
        this.x = z;
    }

    @Override
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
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
        if (i == v18.C5 && objArr[0] == this.H) {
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
            arrayList = l47.d0(i2).c1;
        } else {
            arrayList = hq5.a(i2).b(i).a;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            ug7 ug7Var = (ug7) arrayList.get(i4);
            if ((!ug7Var.E2() || ug7Var.T2) && !hashSet.contains(Integer.valueOf(ug7Var.f1()))) {
                arrayList2.add(ug7Var);
                hashSet.add(Integer.valueOf(ug7Var.f1()));
            }
        }
        int i5 = this.n;
        this.h = arrayList2.size();
        if (i != 0) {
            if (!hq5.a(i2).b(i).n && this.h != 0) {
                i3 = Utilities.j(hq5.a(i2).b(i).m - this.h, 3, 0);
            }
            this.n = i3;
        } else {
            if (!l47.d0(i2).Z1() && this.h != 0) {
                i3 = Utilities.j(l47.d0(i2).k0() - this.h, 3, 0);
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
    public final void t(co9 co9Var, int i) {
        boolean z;
        int i2;
        int i3 = co9Var.f;
        View view = co9Var.a;
        if (i3 == 0) {
            yk3 yk3Var = (yk3) view;
            yk3Var.v2 = true;
            ug7 ug7Var = (ug7) E(i);
            long B0 = ug7.B0(ug7Var.k);
            int i4 = ug7Var.k.date;
            if (this.x) {
                yk3Var.u0 = true;
                long S1 = ug7Var.S1();
                TLRPC.Message message = ug7Var.k;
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
                    B0 = S1;
                }
                i2 = message.date;
                z = false;
                B0 = S1;
            } else {
                if (ug7Var.T3() || dg2.o0(this.r, B0)) {
                    B0 = ug7Var.a1();
                }
                z = true;
                i2 = i4;
            }
            yk3Var.c0(B0, ug7Var, i2, z, false);
            yk3Var.setDialogCellDelegate(new fp7(this));
        } else if (i3 == 2) {
            ((hp7) view).a(this.H);
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        js4 yk3Var;
        Context context = this.c;
        if (i != 0) {
            f6c f6cVar = this.s;
            if (i != 1) {
                if (i != 2) {
                    yk3Var = null;
                } else {
                    yk3Var = new hp7(context, f6cVar);
                }
            } else {
                js4 js4Var = new js4(context, f6cVar);
                js4Var.setIsSingleCell(true);
                js4Var.setViewType(7);
                yk3Var = js4Var;
            }
        } else {
            yk3Var = new yk3(null, context, true, this.r, this.s);
        }
        return ny6.g(yk3Var, yk3Var, -1, -2);
    }
}
