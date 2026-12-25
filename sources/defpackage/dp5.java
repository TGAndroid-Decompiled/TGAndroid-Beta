package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class dp5 extends tn9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final fp5 f;

    public dp5(fp5 fp5Var, Context context) {
        this.f = fp5Var;
        this.c = context;
    }

    @Override
    public final void A(vo9 vo9Var) {
        if (vo9Var.f == 2) {
            ((ip5) vo9Var.a).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        if (i != 3 && i != 4) {
            if (i != 6 || !this.f.S) {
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
        return ((cp5) this.e.get(i)).a;
    }

    @Override
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new na(7, true));
        arrayList.add(new na(0, true));
        fp5 fp5Var = this.f;
        if (fp5Var.R == 5) {
            arrayList.add(new na(6, true));
            arrayList.add(new cp5(5, uo6.M0(2131750506, null)));
        } else {
            arrayList.add(new na(4, true));
            arrayList.add(new cp5(5, uo6.M0(2131749097, null)));
        }
        if (fp5Var.V != null) {
            arrayList.add(new cp5(1, uo6.M0(2131753914, null)));
            arrayList.add(new na(3, true));
            arrayList.add(new na(0, true));
        }
        if (fp5Var.M.size() > 0) {
            arrayList.add(new cp5(1, uo6.G(fp5Var.M.size(), "Members", new Object[0])));
            this.d = arrayList.size();
            for (int i = 0; i < fp5Var.M.size(); i++) {
                arrayList.add(new na(2, true));
            }
        }
        super.f();
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        String c0;
        boolean z;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        ArrayList arrayList = this.e;
        boolean z2 = false;
        fp5 fp5Var = this.f;
        switch (i2) {
            case 1:
                ((tr5) view).setText(((cp5) arrayList.get(i)).c);
                return;
            case 2:
                ip5 ip5Var = (ip5) view;
                ip5Var.d(fp5Var.getMessagesController().b2((Long) fp5Var.M.get(i - this.d)), null, null);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                }
                ip5Var.setDrawDivider(z2);
                return;
            case 3:
                ((u5c) view).b(fp5Var.V, false);
                return;
            case 4:
                w3c w3cVar = (w3c) view;
                int i3 = fp5Var.Y;
                if (i3 == 0) {
                    c0 = uo6.M0(2131747004, null);
                } else {
                    c0 = uo6.c0(i3);
                }
                String str = c0;
                String M0 = uo6.M0(2131753804, null);
                z = ((e) fp5Var).fragmentBeginToShow;
                w3cVar.u(M0, str, z, 2131232075, false);
                return;
            case 5:
                ((m4c) view).setText(((cp5) arrayList.get(i)).c);
                return;
            case 6:
                w3c w3cVar2 = (w3c) view;
                w3cVar2.n(2131232422, uo6.M0(2131752206, null), true);
                w3cVar2.getCheckBox().setAlpha(0.75f);
                return;
            default:
                return;
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        tr5 tr5Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            fp5 fp5Var = this.f;
                            if (i != 6) {
                                if (i != 7) {
                                    tr5Var = new u5c(context);
                                } else {
                                    cn.F2(fp5Var.s);
                                    vo9 vo9Var = new vo9(fp5Var.s);
                                    vo9Var.q(false);
                                    return vo9Var;
                                }
                            } else {
                                tr5Var = new w3c(23, fp5Var.getResourceProvider(), this.c, false, true);
                            }
                        } else {
                            tr5Var = new m4c(context);
                        }
                    } else {
                        tr5Var = new w3c(context);
                    }
                } else {
                    tr5Var = new ip5(context, 0, 3, false);
                }
            } else {
                tr5 tr5Var2 = new tr5(context);
                tr5Var2.setHeight(46);
                tr5Var = tr5Var2;
            }
        } else {
            tr5Var = new qua(context, (hd9) null);
        }
        return new vo9(tr5Var);
    }
}
