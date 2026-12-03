package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class rg5 extends lc9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final tg5 f;

    public rg5(tg5 tg5Var, Context context) {
        this.f = tg5Var;
        this.c = context;
    }

    @Override
    public final void A(pd9 pd9Var) {
        if (pd9Var.f == 2) {
            ((wg5) pd9Var.a).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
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
        return ((qg5) this.e.get(i)).a;
    }

    @Override
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new ka(0, true));
        tg5 tg5Var = this.f;
        if (tg5Var.Q == 5) {
            arrayList.add(new ka(6, true));
            arrayList.add(new qg5(qf6.M0(2131750540, null)));
        } else {
            arrayList.add(new ka(4, true));
            arrayList.add(new qg5(qf6.M0(2131749201, null)));
        }
        if (tg5Var.U != null) {
            arrayList.add(new ka(1, true));
            arrayList.add(new ka(3, true));
            arrayList.add(new ka(0, true));
        }
        if (tg5Var.L.size() > 0) {
            arrayList.add(new ka(1, true));
            this.d = arrayList.size();
            for (int i = 0; i < tg5Var.L.size(); i++) {
                arrayList.add(new ka(2, true));
            }
            arrayList.add(new ka(7, true));
        }
        super.f();
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        String c0;
        boolean z;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        ArrayList arrayList = this.e;
        boolean z2 = false;
        tg5 tg5Var = this.f;
        switch (i2) {
            case 1:
                hj5 hj5Var = (hj5) view;
                if (tg5Var.U != null && i == 1) {
                    hj5Var.setText(qf6.M0(2131753946, null));
                    return;
                } else {
                    hj5Var.setText(qf6.G(tg5Var.L.size(), "Members", new Object[0]));
                    return;
                }
            case 2:
                wg5 wg5Var = (wg5) view;
                wg5Var.d(tg5Var.getMessagesController().X1((Long) tg5Var.L.get(i - this.d)), null, null);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                }
                wg5Var.setDrawDivider(z2);
                return;
            case 3:
                ((osb) view).b(tg5Var.U, false);
                return;
            case 4:
                qqb qqbVar = (qqb) view;
                int i3 = tg5Var.X;
                if (i3 == 0) {
                    c0 = qf6.M0(2131747153, null);
                } else {
                    c0 = qf6.c0(i3);
                }
                String str = c0;
                String M0 = qf6.M0(2131753835, null);
                z = ((e) tg5Var).fragmentBeginToShow;
                qqbVar.u(M0, str, z, 2131232068, false);
                return;
            case 5:
                ((grb) view).setText(((qg5) arrayList.get(i)).c);
                return;
            case 6:
                qqb qqbVar2 = (qqb) view;
                qqbVar2.n(2131232415, qf6.M0(2131752239, null), true);
                qqbVar2.getCheckBox().setAlpha(0.75f);
                return;
            default:
                return;
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        hj5 hj5Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i != 7) {
                                    hj5Var = new osb(context);
                                } else {
                                    View view = new View(context);
                                    view.setTag(-33024);
                                    hj5Var = view;
                                }
                            } else {
                                hj5Var = new qqb(23, this.f.getResourceProvider(), context, false, true);
                            }
                        } else {
                            hj5Var = new grb(context);
                        }
                    } else {
                        hj5Var = new qqb(context);
                    }
                } else {
                    hj5Var = new wg5(context, 0, 3, false);
                }
            } else {
                hj5 hj5Var2 = new hj5(context);
                hj5Var2.setHeight(46);
                hj5Var = hj5Var2;
            }
        } else {
            hj5Var = new fia(context, (ep9) null);
        }
        return new pd9(hj5Var);
    }
}
