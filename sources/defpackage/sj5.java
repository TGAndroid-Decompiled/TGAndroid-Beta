package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class sj5 extends ai9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final uj5 f;

    public sj5(uj5 uj5Var, Context context) {
        this.f = uj5Var;
        this.c = context;
    }

    @Override
    public final void A(cj9 cj9Var) {
        if (cj9Var.f == 2) {
            ((xj5) cj9Var.a).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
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
        return ((rj5) this.e.get(i)).a;
    }

    @Override
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new na(7, true));
        arrayList.add(new na(0, true));
        uj5 uj5Var = this.f;
        if (uj5Var.O == 5) {
            arrayList.add(new na(6, true));
            arrayList.add(new rj5(5, wi6.M0(2131750539, null)));
        } else {
            arrayList.add(new na(4, true));
            arrayList.add(new rj5(5, wi6.M0(2131749127, null)));
        }
        if (uj5Var.S != null) {
            arrayList.add(new rj5(1, wi6.M0(2131753946, null)));
            arrayList.add(new na(3, true));
            arrayList.add(new na(0, true));
        }
        if (uj5Var.J.size() > 0) {
            arrayList.add(new rj5(1, wi6.G(uj5Var.J.size(), "Members", new Object[0])));
            this.d = arrayList.size();
            for (int i = 0; i < uj5Var.J.size(); i++) {
                arrayList.add(new na(2, true));
            }
        }
        super.f();
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        String c0;
        boolean z;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        ArrayList arrayList = this.e;
        boolean z2 = false;
        uj5 uj5Var = this.f;
        switch (i2) {
            case 1:
                ((jm5) view).setText(((rj5) arrayList.get(i)).c);
                return;
            case 2:
                xj5 xj5Var = (xj5) view;
                xj5Var.d(uj5Var.getMessagesController().Z1((Long) uj5Var.J.get(i - this.d)), null, null);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                }
                xj5Var.setDrawDivider(z2);
                return;
            case 3:
                ((fzb) view).b(uj5Var.S, false);
                return;
            case 4:
                gxb gxbVar = (gxb) view;
                int i3 = uj5Var.V;
                if (i3 == 0) {
                    c0 = wi6.M0(2131747032, null);
                } else {
                    c0 = wi6.c0(i3);
                }
                String str = c0;
                String M0 = wi6.M0(2131753836, null);
                z = ((e) uj5Var).fragmentBeginToShow;
                gxbVar.u(M0, str, z, 2131232074, false);
                return;
            case 5:
                ((wxb) view).setText(((rj5) arrayList.get(i)).c);
                return;
            case 6:
                gxb gxbVar2 = (gxb) view;
                gxbVar2.n(2131232421, wi6.M0(2131752238, null), true);
                gxbVar2.getCheckBox().setAlpha(0.75f);
                return;
            default:
                return;
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        jm5 jm5Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            uj5 uj5Var = this.f;
                            if (i != 6) {
                                if (i != 7) {
                                    jm5Var = new fzb(context);
                                } else {
                                    bm.F2(uj5Var.s);
                                    cj9 cj9Var = new cj9(uj5Var.s);
                                    cj9Var.q(false);
                                    return cj9Var;
                                }
                            } else {
                                jm5Var = new gxb(23, uj5Var.getResourceProvider(), this.c, false, true);
                            }
                        } else {
                            jm5Var = new wxb(context);
                        }
                    } else {
                        jm5Var = new gxb(context);
                    }
                } else {
                    jm5Var = new xj5(context, 0, 3, false);
                }
            } else {
                jm5 jm5Var2 = new jm5(context);
                jm5Var2.setHeight(46);
                jm5Var = jm5Var2;
            }
        } else {
            jm5Var = new aoa(context, (nu9) null);
        }
        return new cj9(jm5Var);
    }
}
