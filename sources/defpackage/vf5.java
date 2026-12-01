package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class vf5 extends pb9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final xf5 f;

    public vf5(xf5 xf5Var, Context context) {
        this.f = xf5Var;
        this.c = context;
    }

    @Override
    public final void A(vc9 vc9Var) {
        if (vc9Var.f == 2) {
            ((ag5) vc9Var.a).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        int i = vc9Var.f;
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
        return ((uf5) this.e.get(i)).a;
    }

    @Override
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new ja(0, true));
        xf5 xf5Var = this.f;
        if (xf5Var.Q == 5) {
            arrayList.add(new ja(6, true));
            arrayList.add(new uf5(ue6.M0(2131750540, null)));
        } else {
            arrayList.add(new ja(4, true));
            arrayList.add(new uf5(ue6.M0(2131749201, null)));
        }
        if (xf5Var.U != null) {
            arrayList.add(new ja(1, true));
            arrayList.add(new ja(3, true));
            arrayList.add(new ja(0, true));
        }
        if (xf5Var.L.size() > 0) {
            arrayList.add(new ja(1, true));
            this.d = arrayList.size();
            for (int i = 0; i < xf5Var.L.size(); i++) {
                arrayList.add(new ja(2, true));
            }
            arrayList.add(new ja(7, true));
        }
        super.f();
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        String c0;
        boolean z;
        int i2 = vc9Var.f;
        View view = vc9Var.a;
        ArrayList arrayList = this.e;
        boolean z2 = false;
        xf5 xf5Var = this.f;
        switch (i2) {
            case 1:
                li5 li5Var = (li5) view;
                if (xf5Var.U != null && i == 1) {
                    li5Var.setText(ue6.M0(2131753946, null));
                    return;
                } else {
                    li5Var.setText(ue6.G(xf5Var.L.size(), "Members", new Object[0]));
                    return;
                }
            case 2:
                ag5 ag5Var = (ag5) view;
                ag5Var.d(xf5Var.getMessagesController().X1((Long) xf5Var.L.get(i - this.d)), null, null);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                }
                ag5Var.setDrawDivider(z2);
                return;
            case 3:
                ((qrb) view).b(xf5Var.U, false);
                return;
            case 4:
                spb spbVar = (spb) view;
                int i3 = xf5Var.X;
                if (i3 == 0) {
                    c0 = ue6.M0(2131747158, null);
                } else {
                    c0 = ue6.c0(i3);
                }
                String str = c0;
                String M0 = ue6.M0(2131753835, null);
                z = ((e) xf5Var).fragmentBeginToShow;
                spbVar.u(M0, str, z, 2131232068, false);
                return;
            case 5:
                ((iqb) view).setText(((uf5) arrayList.get(i)).c);
                return;
            case 6:
                spb spbVar2 = (spb) view;
                spbVar2.n(2131232415, ue6.M0(2131752239, null), true);
                spbVar2.getCheckBox().setAlpha(0.75f);
                return;
            default:
                return;
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        li5 li5Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i != 7) {
                                    li5Var = new qrb(context);
                                } else {
                                    View view = new View(context);
                                    view.setTag(-33024);
                                    li5Var = view;
                                }
                            } else {
                                li5Var = new spb(23, this.f.getResourceProvider(), context, false, true);
                            }
                        } else {
                            li5Var = new iqb(context);
                        }
                    } else {
                        li5Var = new spb(context);
                    }
                } else {
                    li5Var = new ag5(context, 0, 3, false);
                }
            } else {
                li5 li5Var2 = new li5(context);
                li5Var2.setHeight(46);
                li5Var = li5Var2;
            }
        } else {
            li5Var = new lha(context, (jm9) null);
        }
        return new vc9(li5Var);
    }
}
