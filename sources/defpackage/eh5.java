package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class eh5 extends be9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final gh5 f;

    public eh5(gh5 gh5Var, Context context) {
        this.f = gh5Var;
        this.c = context;
    }

    @Override
    public final void A(ef9 ef9Var) {
        if (ef9Var.f == 2) {
            ((jh5) ef9Var.a).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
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
        return ((dh5) this.e.get(i)).a;
    }

    @Override
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new ma(0, true));
        gh5 gh5Var = this.f;
        if (gh5Var.Q == 5) {
            arrayList.add(new ma(6, true));
            arrayList.add(new dh5(fg6.M0(2131750541, null)));
        } else {
            arrayList.add(new ma(4, true));
            arrayList.add(new dh5(fg6.M0(2131749202, null)));
        }
        if (gh5Var.U != null) {
            arrayList.add(new ma(1, true));
            arrayList.add(new ma(3, true));
            arrayList.add(new ma(0, true));
        }
        if (gh5Var.L.size() > 0) {
            arrayList.add(new ma(1, true));
            this.d = arrayList.size();
            for (int i = 0; i < gh5Var.L.size(); i++) {
                arrayList.add(new ma(2, true));
            }
            arrayList.add(new ma(7, true));
        }
        super.f();
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        String c0;
        boolean z;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        ArrayList arrayList = this.e;
        boolean z2 = false;
        gh5 gh5Var = this.f;
        switch (i2) {
            case 1:
                vj5 vj5Var = (vj5) view;
                if (gh5Var.U != null && i == 1) {
                    vj5Var.setText(fg6.M0(2131753946, null));
                    return;
                } else {
                    vj5Var.setText(fg6.G(gh5Var.L.size(), "Members", new Object[0]));
                    return;
                }
            case 2:
                jh5 jh5Var = (jh5) view;
                jh5Var.d(gh5Var.getMessagesController().X1((Long) gh5Var.L.get(i - this.d)), null, null);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                }
                jh5Var.setDrawDivider(z2);
                return;
            case 3:
                ((iub) view).b(gh5Var.U, false);
                return;
            case 4:
                ksb ksbVar = (ksb) view;
                int i3 = gh5Var.X;
                if (i3 == 0) {
                    c0 = fg6.M0(2131747114, null);
                } else {
                    c0 = fg6.c0(i3);
                }
                String str = c0;
                String M0 = fg6.M0(2131753835, null);
                z = ((e) gh5Var).fragmentBeginToShow;
                ksbVar.u(M0, str, z, 2131232068, false);
                return;
            case 5:
                ((atb) view).setText(((dh5) arrayList.get(i)).c);
                return;
            case 6:
                ksb ksbVar2 = (ksb) view;
                ksbVar2.n(2131232415, fg6.M0(2131752240, null), true);
                ksbVar2.getCheckBox().setAlpha(0.75f);
                return;
            default:
                return;
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        vj5 vj5Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i != 7) {
                                    vj5Var = new iub(context);
                                } else {
                                    View view = new View(context);
                                    view.setTag(-33024);
                                    vj5Var = view;
                                }
                            } else {
                                vj5Var = new ksb(23, this.f.getResourceProvider(), context, false, true);
                            }
                        } else {
                            vj5Var = new atb(context);
                        }
                    } else {
                        vj5Var = new ksb(context);
                    }
                } else {
                    vj5Var = new jh5(context, 0, 3, false);
                }
            } else {
                vj5 vj5Var2 = new vj5(context);
                vj5Var2.setHeight(46);
                vj5Var = vj5Var2;
            }
        } else {
            vj5Var = new xja(context, (to9) null);
        }
        return new ef9(vj5Var);
    }
}
