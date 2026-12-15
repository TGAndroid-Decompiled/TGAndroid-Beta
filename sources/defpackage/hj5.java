package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class hj5 extends fg9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final jj5 f;

    public hj5(jj5 jj5Var, Context context) {
        this.f = jj5Var;
        this.c = context;
    }

    @Override
    public final void A(hh9 hh9Var) {
        if (hh9Var.f == 2) {
            ((mj5) hh9Var.a).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
        if (i != 3 && i != 4) {
            if (i != 6 || !this.f.P) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final int b() {
        return this.e.size();
    }

    @Override
    public final int d(int i) {
        return ((gj5) this.e.get(i)).a;
    }

    @Override
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new na(7, true));
        arrayList.add(new na(0, true));
        jj5 jj5Var = this.f;
        if (jj5Var.O == 5) {
            arrayList.add(new na(6, true));
            arrayList.add(new gj5(5, ki6.M0(2131750542, null)));
        } else {
            arrayList.add(new na(4, true));
            arrayList.add(new gj5(5, ki6.M0(2131749176, null)));
        }
        if (jj5Var.S != null) {
            arrayList.add(new gj5(1, ki6.M0(2131753946, null)));
            arrayList.add(new na(3, true));
            arrayList.add(new na(0, true));
        }
        if (jj5Var.J.size() > 0) {
            arrayList.add(new gj5(1, ki6.G(jj5Var.J.size(), "Members", new Object[0])));
            this.d = arrayList.size();
            for (int i = 0; i < jj5Var.J.size(); i++) {
                arrayList.add(new na(2, true));
            }
        }
        super.f();
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        String c0;
        boolean z;
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        ArrayList arrayList = this.e;
        boolean z2 = false;
        jj5 jj5Var = this.f;
        switch (i2) {
            case 1:
                ((yl5) view).setText(((gj5) arrayList.get(i)).c);
                return;
            case 2:
                mj5 mj5Var = (mj5) view;
                mj5Var.d(jj5Var.getMessagesController().X1((Long) jj5Var.J.get(i - this.d)), null, null);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                }
                mj5Var.setDrawDivider(z2);
                return;
            case 3:
                ((ywb) view).b(jj5Var.S, false);
                return;
            case 4:
                avb avbVar = (avb) view;
                int i3 = jj5Var.V;
                if (i3 == 0) {
                    c0 = ki6.M0(2131747081, null);
                } else {
                    c0 = ki6.c0(i3);
                }
                String str = c0;
                String M0 = ki6.M0(2131753836, null);
                z = ((e) jj5Var).fragmentBeginToShow;
                avbVar.u(M0, str, z, 2131232070, false);
                return;
            case 5:
                ((qvb) view).setText(((gj5) arrayList.get(i)).c);
                return;
            case 6:
                avb avbVar2 = (avb) view;
                avbVar2.n(2131232417, ki6.M0(2131752241, null), true);
                avbVar2.getCheckBox().setAlpha(0.75f);
                return;
            default:
                return;
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        yl5 yl5Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            jj5 jj5Var = this.f;
                            if (i != 6) {
                                if (i != 7) {
                                    yl5Var = new ywb(context);
                                } else {
                                    bm.E2(jj5Var.s);
                                    hh9 hh9Var = new hh9(jj5Var.s);
                                    hh9Var.q(false);
                                    return hh9Var;
                                }
                            } else {
                                yl5Var = new avb(23, jj5Var.getResourceProvider(), this.c, false, true);
                            }
                        } else {
                            yl5Var = new qvb(context);
                        }
                    } else {
                        yl5Var = new avb(context);
                    }
                } else {
                    yl5Var = new mj5(context, 0, 3, false);
                }
            } else {
                yl5 yl5Var2 = new yl5(context);
                yl5Var2.setHeight(46);
                yl5Var = yl5Var2;
            }
        } else {
            yl5Var = new cma(context, (ss9) null);
        }
        return new hh9(yl5Var);
    }
}
