package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class td5 extends k99 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final vd5 f;

    public td5(vd5 vd5Var, Context context) {
        this.f = vd5Var;
        this.c = context;
    }

    @Override
    public final void A(na9 na9Var) {
        if (na9Var.f == 2) {
            ((zd5) na9Var.a).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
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
        return ((sd5) this.e.get(i)).a;
    }

    @Override
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new ja(0, true));
        vd5 vd5Var = this.f;
        if (vd5Var.Q == 5) {
            arrayList.add(new ja(6, true));
            arrayList.add(new sd5(sc6.M0(2131750540, null)));
        } else {
            arrayList.add(new ja(4, true));
            arrayList.add(new sd5(sc6.M0(2131749201, null)));
        }
        if (vd5Var.U != null) {
            arrayList.add(new ja(1, true));
            arrayList.add(new ja(3, true));
            arrayList.add(new ja(0, true));
        }
        if (vd5Var.L.size() > 0) {
            arrayList.add(new ja(1, true));
            this.d = arrayList.size();
            for (int i = 0; i < vd5Var.L.size(); i++) {
                arrayList.add(new ja(2, true));
            }
            arrayList.add(new ja(7, true));
        }
        super.f();
    }

    @Override
    public final void t(na9 na9Var, int i) {
        String c0;
        boolean z;
        int i2 = na9Var.f;
        View view = na9Var.a;
        ArrayList arrayList = this.e;
        boolean z2 = false;
        vd5 vd5Var = this.f;
        switch (i2) {
            case 1:
                kg5 kg5Var = (kg5) view;
                if (vd5Var.U != null && i == 1) {
                    kg5Var.setText(sc6.M0(2131753946, null));
                    return;
                } else {
                    kg5Var.setText(sc6.G(vd5Var.L.size(), "Members", new Object[0]));
                    return;
                }
            case 2:
                zd5 zd5Var = (zd5) view;
                zd5Var.d(vd5Var.getMessagesController().X1((Long) vd5Var.L.get(i - this.d)), null, null);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                }
                zd5Var.setDrawDivider(z2);
                return;
            case 3:
                ((gpb) view).b(vd5Var.U, false);
                return;
            case 4:
                hnb hnbVar = (hnb) view;
                int i3 = vd5Var.X;
                if (i3 == 0) {
                    c0 = sc6.M0(2131747158, null);
                } else {
                    c0 = sc6.c0(i3);
                }
                String str = c0;
                String M0 = sc6.M0(2131753835, null);
                z = ((e) vd5Var).fragmentBeginToShow;
                hnbVar.u(M0, str, z, 2131232068, false);
                return;
            case 5:
                ((xnb) view).setText(((sd5) arrayList.get(i)).c);
                return;
            case 6:
                hnb hnbVar2 = (hnb) view;
                hnbVar2.n(2131232415, sc6.M0(2131752239, null), true);
                hnbVar2.getCheckBox().setAlpha(0.75f);
                return;
            default:
                return;
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        kg5 kg5Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i != 7) {
                                    kg5Var = new gpb(context);
                                } else {
                                    View view = new View(context);
                                    view.setTag(-33024);
                                    kg5Var = view;
                                }
                            } else {
                                kg5Var = new hnb(23, this.f.getResourceProvider(), context, false, true);
                            }
                        } else {
                            kg5Var = new xnb(context);
                        }
                    } else {
                        kg5Var = new hnb(context);
                    }
                } else {
                    kg5Var = new zd5(context, 0, 3, false);
                }
            } else {
                kg5 kg5Var2 = new kg5(context);
                kg5Var2.setHeight(46);
                kg5Var = kg5Var2;
            }
        } else {
            kg5Var = new efa(context, (ck9) null);
        }
        return new na9(kg5Var);
    }
}
