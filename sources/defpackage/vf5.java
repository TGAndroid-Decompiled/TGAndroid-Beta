package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class vf5 extends tb9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final xf5 f;

    public vf5(xf5 xf5Var, Context context) {
        this.f = xf5Var;
        this.c = context;
    }

    @Override
    public final void A(zc9 zc9Var) {
        if (zc9Var.f == 2) {
            ((ag5) zc9Var.a).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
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
    public final void t(zc9 zc9Var, int i) {
        String c0;
        boolean z;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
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
                ((vrb) view).b(xf5Var.U, false);
                return;
            case 4:
                xpb xpbVar = (xpb) view;
                int i3 = xf5Var.X;
                if (i3 == 0) {
                    c0 = ue6.M0(2131747156, null);
                } else {
                    c0 = ue6.c0(i3);
                }
                String str = c0;
                String M0 = ue6.M0(2131753835, null);
                z = ((e) xf5Var).fragmentBeginToShow;
                xpbVar.u(M0, str, z, 2131232068, false);
                return;
            case 5:
                ((nqb) view).setText(((uf5) arrayList.get(i)).c);
                return;
            case 6:
                xpb xpbVar2 = (xpb) view;
                xpbVar2.n(2131232415, ue6.M0(2131752239, null), true);
                xpbVar2.getCheckBox().setAlpha(0.75f);
                return;
            default:
                return;
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        li5 li5Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i != 7) {
                                    li5Var = new vrb(context);
                                } else {
                                    View view = new View(context);
                                    view.setTag(-33024);
                                    li5Var = view;
                                }
                            } else {
                                li5Var = new xpb(23, this.f.getResourceProvider(), context, false, true);
                            }
                        } else {
                            li5Var = new nqb(context);
                        }
                    } else {
                        li5Var = new xpb(context);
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
            li5Var = new pha(context, (nm9) null);
        }
        return new zc9(li5Var);
    }
}
