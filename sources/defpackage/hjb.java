package defpackage;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class hjb extends oa {
    public final Context d;
    public final rxb e;
    public final fjb f;
    public ag9 h;
    public final ljb n;

    public hjb(ljb ljbVar, Context context, rxb rxbVar, fjb fjbVar, pe8 pe8Var) {
        this.n = ljbVar;
        this.d = context;
        this.e = rxbVar;
        this.f = fjbVar;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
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
            return ((bjb) arrayList.get(i)).a;
        }
        return -1;
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        bjb bjbVar;
        boolean z;
        int i2;
        int i3;
        int i4;
        ljb ljbVar = this.n;
        rjb rjbVar = ljbVar.a0;
        ArrayList arrayList = ljbVar.M;
        if (arrayList != null && i >= 0 && i < arrayList.size()) {
            bjb bjbVar2 = (bjb) arrayList.get(i);
            int i5 = bh9Var.f;
            View view = bh9Var.a;
            boolean z2 = true;
            int i6 = i + 1;
            if (i6 < arrayList.size()) {
                bjbVar = (bjb) arrayList.get(i6);
            } else {
                bjbVar = null;
            }
            if (bjbVar != null && ((i4 = bjbVar.a) == i5 || (i4 == 9 && bjbVar.q == 1))) {
                z = true;
            } else {
                z = false;
            }
            if (i5 == 3) {
                qjb qjbVar = (qjb) view;
                boolean z3 = bjbVar2.n;
                qjbVar.d(z3, !z3);
                byte b = bjbVar2.i;
                float f = 1.0f;
                if (b > 0) {
                    qjbVar.e(b, bjbVar2.j, bjbVar2.g);
                    qjbVar.b(false, 1.0f);
                } else {
                    TLRPC.User user = bjbVar2.g;
                    if (user != null) {
                        qjbVar.setUser(user);
                        if (bjbVar2.l && !bjbVar2.k) {
                            f = 0.5f;
                        }
                        qjbVar.b(false, f);
                    } else {
                        TLRPC.Chat chat = bjbVar2.h;
                        if (chat != null) {
                            int i7 = rjb.T1;
                            qjbVar.a(rjbVar.E0(chat), chat);
                        }
                    }
                }
                if (!bjbVar2.k && !bjbVar2.l) {
                    z2 = false;
                }
                qjbVar.c(z2, false);
                qjbVar.setDivider(z);
                qjbVar.setRedCheckbox(bjbVar2.m);
                qjbVar.w = rjbVar.v1;
            } else if (i5 != 2) {
                if (i5 == 0) {
                    view.setLayoutParams(new ng9(-1, bm.M(56.0f)));
                } else if (i5 == -1) {
                    if (bjbVar2.o > 0) {
                        ag9 ag9Var = this.h;
                        if (ag9Var != null && ag9Var.getMeasuredHeight() > 0) {
                            i3 = this.h.getMeasuredHeight() + ljbVar.U;
                        } else {
                            i3 = bm.q.y;
                        }
                        i2 = Math.max(i3 - bjbVar2.o, bm.M(120.0f));
                        view.setTag(33);
                    } else {
                        i2 = bjbVar2.p;
                        if (i2 >= 0) {
                            view.setTag(null);
                        } else {
                            i2 = (int) (bm.q.y * 0.3f);
                            view.setTag(33);
                        }
                    }
                    view.setLayoutParams(new ng9(-1, i2));
                } else if (i5 == 1) {
                    view.setLayoutParams(new ng9(-1, Math.min(bm.M(150.0f), this.f.L)));
                } else if (i5 == 4) {
                    ajb ajbVar = (ajb) view;
                    CharSequence charSequence = bjbVar2.e;
                    CharSequence charSequence2 = bjbVar2.f;
                    ajbVar.a.setText(charSequence);
                    ajbVar.b.setText(charSequence2);
                } else if (i5 == 11) {
                    ajb ajbVar2 = (ajb) view;
                    ajbVar2.a.setText(bjbVar2.e);
                    ajbVar2.b.setText((CharSequence) null);
                } else if (i5 == 5) {
                    try {
                        ((tcb) view).b.getImageReceiver().w0(false);
                    } catch (Exception unused) {
                    }
                } else if (i5 == 6) {
                    fvb fvbVar = (fvb) view;
                    if (bjbVar2.e == null) {
                        fvbVar.setFixedSize(12);
                        fvbVar.setText(null);
                        return;
                    }
                    fvbVar.setFixedSize(0);
                    fvbVar.setText(bjbVar2.e);
                } else if (i5 == 7) {
                    byte b2 = bjbVar2.c;
                    if (b2 == 0) {
                        ((pub) view).l(bjbVar2.e, rjbVar.s1, z);
                    } else if (b2 == 1) {
                        ((pub) view).l(bjbVar2.e, rjbVar.t1, z);
                    } else if (b2 == 2) {
                        ((pub) view).l(bjbVar2.e, rjbVar.r1, z);
                    }
                } else if (i5 == 9) {
                    BitmapDrawable bitmapDrawable = bjbVar2.d;
                    if (bitmapDrawable != null) {
                        ((pub) view).v(bjbVar2.e, bitmapDrawable, z);
                    } else {
                        ((pub) view).q(bjbVar2.e, bjbVar2.f, false, z);
                    }
                } else if (i5 == 8) {
                    ((tl5) view).setText(bjbVar2.e);
                } else if (i5 == 10) {
                    int i8 = rjb.T1;
                    int f2 = (int) ij7.s1(rjbVar.a).n4.Q1.f();
                    int[] a = owa.a(new int[]{0, 1, 10, 50, 100, 200, 250, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                    int j = Utilities.j(rjbVar.x1, f2, 0);
                    gja gjaVar = new gja((byte) 20);
                    nwa nwaVar = new nwa();
                    nwaVar.c = a;
                    nwaVar.d = (byte) 20;
                    nwaVar.e = gjaVar;
                    ((owa) view).d(j, nwaVar, new kq9(this, (byte) 18));
                }
            }
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        View pubVar;
        tcb tcbVar;
        Context context = this.d;
        if (i == -1) {
            tcbVar = new View(context);
        } else if (i == 0) {
            View view = new View(context);
            view.setTag(35);
            tcbVar = view;
        } else if (i == 1) {
            View view2 = new View(context);
            view2.setTag(34);
            tcbVar = view2;
        } else {
            rxb rxbVar = this.e;
            if (i == 3) {
                tcbVar = new qjb(context, rxbVar);
            } else if (i == 4) {
                tcbVar = new ajb(rxbVar, context, true);
            } else if (i == 11) {
                tcbVar = new ajb(rxbVar, context, false);
            } else if (i == 8) {
                View tl5Var = new tl5(context, rxbVar);
                xyb.h(vxb.b5, rxbVar, tl5Var);
                tcbVar = tl5Var;
            } else if (i == 5) {
                tcb tcbVar2 = new tcb(context, null, 1, rxbVar);
                tcbVar2.d.setText(fi6.M0(2131747813, null));
                tcbVar2.e.setText(fi6.M0(2131745447, null));
                tcbVar2.a.setTranslationY(bm.M(24.0f));
                tcbVar = tcbVar2;
            } else if (i == 6) {
                View fvbVar = new fvb(context, rxbVar);
                fvbVar.setBackgroundColor(-15921907);
                tcbVar = fvbVar;
            } else {
                if (i == 7) {
                    pubVar = new pub(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    pubVar = new pub(23, this.e, this.d, true, false);
                } else if (i == 10) {
                    tcbVar = new owa(context, rxbVar);
                } else {
                    tcbVar = new n82(context, (byte) 26);
                }
                tcbVar = pubVar;
            }
        }
        return new bh9(tcbVar);
    }
}
