package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class ii5 extends gf9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final ki5 f;

    public ii5(ki5 ki5Var, Context context) {
        this.f = ki5Var;
        this.c = context;
    }

    @Override
    public final void A(ig9 ig9Var) {
        if (ig9Var.f == 2) {
            ((ni5) ig9Var.a).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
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
        return ((hi5) this.e.get(i)).a;
    }

    @Override
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new na(0, true));
        ki5 ki5Var = this.f;
        if (ki5Var.Q == 5) {
            arrayList.add(new na(6, true));
            arrayList.add(new hi5(kh6.M0(2131750541, null)));
        } else {
            arrayList.add(new na(4, true));
            arrayList.add(new hi5(kh6.M0(2131749193, null)));
        }
        if (ki5Var.U != null) {
            arrayList.add(new na(1, true));
            arrayList.add(new na(3, true));
            arrayList.add(new na(0, true));
        }
        if (ki5Var.L.size() > 0) {
            arrayList.add(new na(1, true));
            this.d = arrayList.size();
            for (int i = 0; i < ki5Var.L.size(); i++) {
                arrayList.add(new na(2, true));
            }
            arrayList.add(new na(7, true));
        }
        super.f();
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        String c0;
        boolean z;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        ArrayList arrayList = this.e;
        boolean z2 = false;
        ki5 ki5Var = this.f;
        switch (i2) {
            case 1:
                zk5 zk5Var = (zk5) view;
                if (ki5Var.U != null && i == 1) {
                    zk5Var.setText(kh6.M0(2131753946, null));
                    return;
                } else {
                    zk5Var.setText(kh6.G(ki5Var.L.size(), "Members", new Object[0]));
                    return;
                }
            case 2:
                ni5 ni5Var = (ni5) view;
                ni5Var.d(ki5Var.getMessagesController().X1((Long) ki5Var.L.get(i - this.d)), null, null);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                }
                ni5Var.setDrawDivider(z2);
                return;
            case 3:
                ((evb) view).b(ki5Var.U, false);
                return;
            case 4:
                gtb gtbVar = (gtb) view;
                int i3 = ki5Var.X;
                if (i3 == 0) {
                    c0 = kh6.M0(2131747105, null);
                } else {
                    c0 = kh6.c0(i3);
                }
                String str = c0;
                String M0 = kh6.M0(2131753835, null);
                z = ((e) ki5Var).fragmentBeginToShow;
                gtbVar.u(M0, str, z, 2131232070, false);
                return;
            case 5:
                ((wtb) view).setText(((hi5) arrayList.get(i)).c);
                return;
            case 6:
                gtb gtbVar2 = (gtb) view;
                gtbVar2.n(2131232417, kh6.M0(2131752240, null), true);
                gtbVar2.getCheckBox().setAlpha(0.75f);
                return;
            default:
                return;
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        zk5 zk5Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i != 7) {
                                    zk5Var = new evb(context);
                                } else {
                                    View view = new View(context);
                                    view.setTag(-33024);
                                    zk5Var = view;
                                }
                            } else {
                                zk5Var = new gtb(23, this.f.getResourceProvider(), context, false, true);
                            }
                        } else {
                            zk5Var = new wtb(context);
                        }
                    } else {
                        zk5Var = new gtb(context);
                    }
                } else {
                    zk5Var = new ni5(context, 0, 3, false);
                }
            } else {
                zk5 zk5Var2 = new zk5(context);
                zk5Var2.setHeight(46);
                zk5Var = zk5Var2;
            }
        } else {
            zk5Var = new ska(context, (op9) null);
        }
        return new ig9(zk5Var);
    }
}
