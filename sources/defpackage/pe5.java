package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class pe5 extends t99 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final re5 f;

    public pe5(re5 re5Var, Context context) {
        this.f = re5Var;
        this.c = context;
    }

    @Override
    public final void A(xa9 xa9Var) {
        if (xa9Var.f == 2) {
            ((ue5) xa9Var.a).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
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
        return ((oe5) this.e.get(i)).a;
    }

    @Override
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new ka(0, true));
        re5 re5Var = this.f;
        if (re5Var.Q == 5) {
            arrayList.add(new ka(6, true));
            arrayList.add(new oe5(nd6.M0(2131750516, null)));
        } else {
            arrayList.add(new ka(4, true));
            arrayList.add(new oe5(nd6.M0(2131749177, null)));
        }
        if (re5Var.U != null) {
            arrayList.add(new ka(1, true));
            arrayList.add(new ka(3, true));
            arrayList.add(new ka(0, true));
        }
        if (re5Var.L.size() > 0) {
            arrayList.add(new ka(1, true));
            this.d = arrayList.size();
            for (int i = 0; i < re5Var.L.size(); i++) {
                arrayList.add(new ka(2, true));
            }
            arrayList.add(new ka(7, true));
        }
        super.f();
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        String c0;
        boolean z;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        ArrayList arrayList = this.e;
        boolean z2 = false;
        re5 re5Var = this.f;
        switch (i2) {
            case 1:
                fh5 fh5Var = (fh5) view;
                if (re5Var.U != null && i == 1) {
                    fh5Var.setText(nd6.M0(2131753922, null));
                    return;
                } else {
                    fh5Var.setText(nd6.G(re5Var.L.size(), "Members", new Object[0]));
                    return;
                }
            case 2:
                ue5 ue5Var = (ue5) view;
                ue5Var.d(re5Var.getMessagesController().Y1((Long) re5Var.L.get(i - this.d)), null, null);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                }
                ue5Var.setDrawDivider(z2);
                return;
            case 3:
                ((rpb) view).b(re5Var.U, false);
                return;
            case 4:
                tnb tnbVar = (tnb) view;
                int i3 = re5Var.X;
                if (i3 == 0) {
                    c0 = nd6.M0(2131747134, null);
                } else {
                    c0 = nd6.c0(i3);
                }
                String str = c0;
                String M0 = nd6.M0(2131753811, null);
                z = ((e) re5Var).fragmentBeginToShow;
                tnbVar.u(M0, str, z, 2131232066, false);
                return;
            case 5:
                ((job) view).setText(((oe5) arrayList.get(i)).c);
                return;
            case 6:
                tnb tnbVar2 = (tnb) view;
                tnbVar2.n(2131232413, nd6.M0(2131752215, null), true);
                tnbVar2.getCheckBox().setAlpha(0.75f);
                return;
            default:
                return;
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        fh5 fh5Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i != 7) {
                                    fh5Var = new rpb(context);
                                } else {
                                    View view = new View(context);
                                    view.setTag(-33024);
                                    fh5Var = view;
                                }
                            } else {
                                fh5Var = new tnb(23, this.f.getResourceProvider(), context, false, true);
                            }
                        } else {
                            fh5Var = new job(context);
                        }
                    } else {
                        fh5Var = new tnb(context);
                    }
                } else {
                    fh5Var = new ue5(context, 0, 3, false);
                }
            } else {
                fh5 fh5Var2 = new fh5(context);
                fh5Var2.setHeight(46);
                fh5Var = fh5Var2;
            }
        } else {
            fh5Var = new kfa(context, (mk9) null);
        }
        return new xa9(fh5Var);
    }
}
