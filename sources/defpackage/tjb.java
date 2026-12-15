package defpackage;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class tjb extends oa {
    public final Context d;
    public final cyb e;
    public final rjb f;
    public gg9 h;
    public final xjb n;

    public tjb(xjb xjbVar, Context context, cyb cybVar, rjb rjbVar, ve8 ve8Var) {
        this.n = xjbVar;
        this.d = context;
        this.e = cybVar;
        this.f = rjbVar;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
        if ((i != 3 || !this.n.a0.v1) && i != 7 && i != 9 && i != 10) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        ArrayList arrayList = this.n.M;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.n.M;
        if (arrayList != null && i >= 0 && i < arrayList.size()) {
            return ((njb) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        njb njbVar;
        boolean z;
        int i2;
        int i3;
        int i4;
        xjb xjbVar = this.n;
        dkb dkbVar = xjbVar.a0;
        ArrayList arrayList = xjbVar.M;
        if (arrayList != null && i >= 0 && i < arrayList.size()) {
            njb njbVar2 = (njb) arrayList.get(i);
            int i5 = hh9Var.f;
            View view = hh9Var.a;
            boolean z2 = true;
            int i6 = i + 1;
            if (i6 < arrayList.size()) {
                njbVar = (njb) arrayList.get(i6);
            } else {
                njbVar = null;
            }
            if (njbVar != null && ((i4 = njbVar.a) == i5 || (i4 == 9 && njbVar.q == 1))) {
                z = true;
            } else {
                z = false;
            }
            if (i5 == 3) {
                ckb ckbVar = (ckb) view;
                boolean z3 = njbVar2.n;
                ckbVar.d(z3, !z3);
                byte b = njbVar2.i;
                float f = 1.0f;
                if (b > 0) {
                    ckbVar.e(b, njbVar2.j, njbVar2.g);
                    ckbVar.b(false, 1.0f);
                } else {
                    TLRPC.User user = njbVar2.g;
                    if (user != null) {
                        ckbVar.setUser(user);
                        if (njbVar2.l && !njbVar2.k) {
                            f = 0.5f;
                        }
                        ckbVar.b(false, f);
                    } else {
                        TLRPC.Chat chat = njbVar2.h;
                        if (chat != null) {
                            int i7 = dkb.T1;
                            ckbVar.a(dkbVar.E0(chat), chat);
                        }
                    }
                }
                if (!njbVar2.k && !njbVar2.l) {
                    z2 = false;
                }
                ckbVar.c(z2, false);
                ckbVar.setDivider(z);
                ckbVar.setRedCheckbox(njbVar2.m);
                ckbVar.w = dkbVar.v1;
            } else if (i5 != 2) {
                if (i5 == 0) {
                    view.setLayoutParams(new tg9(-1, bm.M(56.0f)));
                } else if (i5 == -1) {
                    if (njbVar2.o > 0) {
                        gg9 gg9Var = this.h;
                        if (gg9Var != null && gg9Var.getMeasuredHeight() > 0) {
                            i3 = this.h.getMeasuredHeight() + xjbVar.U;
                        } else {
                            i3 = bm.q.y;
                        }
                        i2 = Math.max(i3 - njbVar2.o, bm.M(120.0f));
                        view.setTag(33);
                    } else {
                        i2 = njbVar2.p;
                        if (i2 >= 0) {
                            view.setTag(null);
                        } else {
                            i2 = (int) (bm.q.y * 0.3f);
                            view.setTag(33);
                        }
                    }
                    view.setLayoutParams(new tg9(-1, i2));
                } else if (i5 == 1) {
                    view.setLayoutParams(new tg9(-1, Math.min(bm.M(150.0f), this.f.L)));
                } else if (i5 == 4) {
                    mjb mjbVar = (mjb) view;
                    CharSequence charSequence = njbVar2.e;
                    CharSequence charSequence2 = njbVar2.f;
                    mjbVar.a.setText(charSequence);
                    mjbVar.b.setText(charSequence2);
                } else if (i5 == 11) {
                    mjb mjbVar2 = (mjb) view;
                    mjbVar2.a.setText(njbVar2.e);
                    mjbVar2.b.setText((CharSequence) null);
                } else if (i5 == 5) {
                    try {
                        ((zcb) view).b.getImageReceiver().w0(false);
                    } catch (Exception unused) {
                    }
                } else if (i5 == 6) {
                    qvb qvbVar = (qvb) view;
                    if (njbVar2.e == null) {
                        qvbVar.setFixedSize(12);
                        qvbVar.setText(null);
                        return;
                    }
                    qvbVar.setFixedSize(0);
                    qvbVar.setText(njbVar2.e);
                } else if (i5 == 7) {
                    byte b2 = njbVar2.c;
                    if (b2 == 0) {
                        ((avb) view).l(njbVar2.e, dkbVar.s1, z);
                    } else if (b2 == 1) {
                        ((avb) view).l(njbVar2.e, dkbVar.t1, z);
                    } else if (b2 == 2) {
                        ((avb) view).l(njbVar2.e, dkbVar.r1, z);
                    }
                } else if (i5 == 9) {
                    BitmapDrawable bitmapDrawable = njbVar2.d;
                    if (bitmapDrawable != null) {
                        ((avb) view).v(njbVar2.e, bitmapDrawable, z);
                    } else {
                        ((avb) view).q(njbVar2.e, njbVar2.f, false, z);
                    }
                } else if (i5 == 8) {
                    ((yl5) view).setText(njbVar2.e);
                } else if (i5 == 10) {
                    int i8 = dkb.T1;
                    int f2 = (int) oj7.s1(dkbVar.a).n4.Q1.f();
                    int[] a = uwa.a(new int[]{0, 1, 10, 50, 100, 200, 250, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                    int j = Utilities.j(dkbVar.x1, f2, 0);
                    mja mjaVar = new mja((byte) 20);
                    twa twaVar = new twa();
                    twaVar.c = a;
                    twaVar.d = (byte) 20;
                    twaVar.e = mjaVar;
                    ((uwa) view).d(j, twaVar, new kp9(this, (byte) 19));
                }
            }
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        View avbVar;
        zcb zcbVar;
        Context context = this.d;
        if (i == -1) {
            zcbVar = new View(context);
        } else if (i == 0) {
            View view = new View(context);
            view.setTag(35);
            zcbVar = view;
        } else if (i == 1) {
            View view2 = new View(context);
            view2.setTag(34);
            zcbVar = view2;
        } else {
            cyb cybVar = this.e;
            if (i == 3) {
                zcbVar = new ckb(context, cybVar);
            } else if (i == 4) {
                zcbVar = new mjb(cybVar, context, true);
            } else if (i == 11) {
                zcbVar = new mjb(cybVar, context, false);
            } else if (i == 8) {
                View yl5Var = new yl5(context, cybVar);
                izb.h(gyb.b5, cybVar, yl5Var);
                zcbVar = yl5Var;
            } else if (i == 5) {
                zcb zcbVar2 = new zcb(context, null, 1, cybVar);
                zcbVar2.d.setText(ki6.M0(2131747813, null));
                zcbVar2.e.setText(ki6.M0(2131745447, null));
                zcbVar2.a.setTranslationY(bm.M(24.0f));
                zcbVar = zcbVar2;
            } else if (i == 6) {
                View qvbVar = new qvb(context, cybVar);
                qvbVar.setBackgroundColor(-15921907);
                zcbVar = qvbVar;
            } else {
                if (i == 7) {
                    avbVar = new avb(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    avbVar = new avb(23, this.e, this.d, true, false);
                } else if (i == 10) {
                    zcbVar = new uwa(context, cybVar);
                } else {
                    zcbVar = new n82(context, (byte) 26);
                }
                zcbVar = avbVar;
            }
        }
        return new hh9(zcbVar);
    }
}
