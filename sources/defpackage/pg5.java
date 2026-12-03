package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class pg5 extends kc9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final rg5 f;

    public pg5(rg5 rg5Var, Context context) {
        this.f = rg5Var;
        this.c = context;
    }

    @Override
    public final void A(od9 od9Var) {
        if (od9Var.f == 2) {
            ((ug5) od9Var.a).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
        if (i != 3 && i != 4) {
            if (i != 6 || !this.f.R) {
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
        return ((og5) this.e.get(i)).a;
    }

    @Override
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new ka(0, true));
        rg5 rg5Var = this.f;
        if (rg5Var.Q == 5) {
            arrayList.add(new ka(6, true));
            arrayList.add(new og5(of6.M0(2131750540, null)));
        } else {
            arrayList.add(new ka(4, true));
            arrayList.add(new og5(of6.M0(2131749201, null)));
        }
        if (rg5Var.U != null) {
            arrayList.add(new ka(1, true));
            arrayList.add(new ka(3, true));
            arrayList.add(new ka(0, true));
        }
        if (rg5Var.L.size() > 0) {
            arrayList.add(new ka(1, true));
            this.d = arrayList.size();
            for (int i = 0; i < rg5Var.L.size(); i++) {
                arrayList.add(new ka(2, true));
            }
            arrayList.add(new ka(7, true));
        }
        super.f();
    }

    @Override
    public final void t(od9 od9Var, int i) {
        String c0;
        boolean z;
        int i2 = od9Var.f;
        View view = od9Var.a;
        ArrayList arrayList = this.e;
        boolean z2 = false;
        rg5 rg5Var = this.f;
        switch (i2) {
            case 1:
                fj5 fj5Var = (fj5) view;
                if (rg5Var.U != null && i == 1) {
                    fj5Var.setText(of6.M0(2131753946, null));
                    return;
                } else {
                    fj5Var.setText(of6.G(rg5Var.L.size(), "Members", new Object[0]));
                    return;
                }
            case 2:
                ug5 ug5Var = (ug5) view;
                ug5Var.d(rg5Var.getMessagesController().X1((Long) rg5Var.L.get(i - this.d)), null, null);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                }
                ug5Var.setDrawDivider(z2);
                return;
            case 3:
                ((nsb) view).b(rg5Var.U, false);
                return;
            case 4:
                pqb pqbVar = (pqb) view;
                int i3 = rg5Var.X;
                if (i3 == 0) {
                    c0 = of6.M0(2131747153, null);
                } else {
                    c0 = of6.c0(i3);
                }
                String str = c0;
                String M0 = of6.M0(2131753835, null);
                z = ((e) rg5Var).fragmentBeginToShow;
                pqbVar.u(M0, str, z, 2131232068, false);
                return;
            case 5:
                ((frb) view).setText(((og5) arrayList.get(i)).c);
                return;
            case 6:
                pqb pqbVar2 = (pqb) view;
                pqbVar2.n(2131232415, of6.M0(2131752239, null), true);
                pqbVar2.getCheckBox().setAlpha(0.75f);
                return;
            default:
                return;
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        fj5 fj5Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i != 7) {
                                    fj5Var = new nsb(context);
                                } else {
                                    View view = new View(context);
                                    view.setTag(-33024);
                                    fj5Var = view;
                                }
                            } else {
                                fj5Var = new pqb(23, this.f.getResourceProvider(), context, false, true);
                            }
                        } else {
                            fj5Var = new frb(context);
                        }
                    } else {
                        fj5Var = new pqb(context);
                    }
                } else {
                    fj5Var = new ug5(context, 0, 3, false);
                }
            } else {
                fj5 fj5Var2 = new fj5(context);
                fj5Var2.setHeight(46);
                fj5Var = fj5Var2;
            }
        } else {
            fj5Var = new eia(context, (cn9) null);
        }
        return new od9(fj5Var);
    }
}
