package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class qg5 extends lc9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final sg5 f;

    public qg5(sg5 sg5Var, Context context) {
        this.f = sg5Var;
        this.c = context;
    }

    @Override
    public final void A(pd9 pd9Var) {
        if (pd9Var.f == 2) {
            ((vg5) pd9Var.a).a.getImageReceiver().c();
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
        return ((pg5) this.e.get(i)).a;
    }

    @Override
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new ka(0, true));
        sg5 sg5Var = this.f;
        if (sg5Var.Q == 5) {
            arrayList.add(new ka(6, true));
            arrayList.add(new pg5(pf6.M0(2131750540, null)));
        } else {
            arrayList.add(new ka(4, true));
            arrayList.add(new pg5(pf6.M0(2131749201, null)));
        }
        if (sg5Var.U != null) {
            arrayList.add(new ka(1, true));
            arrayList.add(new ka(3, true));
            arrayList.add(new ka(0, true));
        }
        if (sg5Var.L.size() > 0) {
            arrayList.add(new ka(1, true));
            this.d = arrayList.size();
            for (int i = 0; i < sg5Var.L.size(); i++) {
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
        sg5 sg5Var = this.f;
        switch (i2) {
            case 1:
                gj5 gj5Var = (gj5) view;
                if (sg5Var.U != null && i == 1) {
                    gj5Var.setText(pf6.M0(2131753946, null));
                    return;
                } else {
                    gj5Var.setText(pf6.G(sg5Var.L.size(), "Members", new Object[0]));
                    return;
                }
            case 2:
                vg5 vg5Var = (vg5) view;
                vg5Var.d(sg5Var.getMessagesController().X1((Long) sg5Var.L.get(i - this.d)), null, null);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                }
                vg5Var.setDrawDivider(z2);
                return;
            case 3:
                ((osb) view).b(sg5Var.U, false);
                return;
            case 4:
                qqb qqbVar = (qqb) view;
                int i3 = sg5Var.X;
                if (i3 == 0) {
                    c0 = pf6.M0(2131747153, null);
                } else {
                    c0 = pf6.c0(i3);
                }
                String str = c0;
                String M0 = pf6.M0(2131753835, null);
                z = ((e) sg5Var).fragmentBeginToShow;
                qqbVar.u(M0, str, z, 2131232068, false);
                return;
            case 5:
                ((grb) view).setText(((pg5) arrayList.get(i)).c);
                return;
            case 6:
                qqb qqbVar2 = (qqb) view;
                qqbVar2.n(2131232415, pf6.M0(2131752239, null), true);
                qqbVar2.getCheckBox().setAlpha(0.75f);
                return;
            default:
                return;
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        gj5 gj5Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i != 7) {
                                    gj5Var = new osb(context);
                                } else {
                                    View view = new View(context);
                                    view.setTag(-33024);
                                    gj5Var = view;
                                }
                            } else {
                                gj5Var = new qqb(23, this.f.getResourceProvider(), context, false, true);
                            }
                        } else {
                            gj5Var = new grb(context);
                        }
                    } else {
                        gj5Var = new qqb(context);
                    }
                } else {
                    gj5Var = new vg5(context, 0, 3, false);
                }
            } else {
                gj5 gj5Var2 = new gj5(context);
                gj5Var2.setHeight(46);
                gj5Var = gj5Var2;
            }
        } else {
            gj5Var = new fia(context, (dn9) null);
        }
        return new pd9(gj5Var);
    }
}
