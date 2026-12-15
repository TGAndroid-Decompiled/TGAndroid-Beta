package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class cj5 extends zf9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final ej5 f;

    public cj5(ej5 ej5Var, Context context) {
        this.f = ej5Var;
        this.c = context;
    }

    @Override
    public final void A(bh9 bh9Var) {
        if (bh9Var.f == 2) {
            ((hj5) bh9Var.a).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
        if (i != 3 && i != 4) {
            if (i != 6 || !this.f.P) {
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
        return ((bj5) this.e.get(i)).a;
    }

    @Override
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new na(7, true));
        arrayList.add(new na(0, true));
        ej5 ej5Var = this.f;
        if (ej5Var.O == 5) {
            arrayList.add(new na(6, true));
            arrayList.add(new bj5(5, fi6.M0(2131750542, null)));
        } else {
            arrayList.add(new na(4, true));
            arrayList.add(new bj5(5, fi6.M0(2131749176, null)));
        }
        if (ej5Var.S != null) {
            arrayList.add(new bj5(1, fi6.M0(2131753946, null)));
            arrayList.add(new na(3, true));
            arrayList.add(new na(0, true));
        }
        if (ej5Var.J.size() > 0) {
            arrayList.add(new bj5(1, fi6.G(ej5Var.J.size(), "Members", new Object[0])));
            this.d = arrayList.size();
            for (int i = 0; i < ej5Var.J.size(); i++) {
                arrayList.add(new na(2, true));
            }
        }
        super.f();
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        String c0;
        boolean z;
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        ArrayList arrayList = this.e;
        boolean z2 = false;
        ej5 ej5Var = this.f;
        switch (i2) {
            case 1:
                ((tl5) view).setText(((bj5) arrayList.get(i)).c);
                return;
            case 2:
                hj5 hj5Var = (hj5) view;
                hj5Var.d(ej5Var.getMessagesController().X1((Long) ej5Var.J.get(i - this.d)), null, null);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                }
                hj5Var.setDrawDivider(z2);
                return;
            case 3:
                ((nwb) view).b(ej5Var.S, false);
                return;
            case 4:
                pub pubVar = (pub) view;
                int i3 = ej5Var.V;
                if (i3 == 0) {
                    c0 = fi6.M0(2131747081, null);
                } else {
                    c0 = fi6.c0(i3);
                }
                String str = c0;
                String M0 = fi6.M0(2131753836, null);
                z = ((e) ej5Var).fragmentBeginToShow;
                pubVar.u(M0, str, z, 2131232070, false);
                return;
            case 5:
                ((fvb) view).setText(((bj5) arrayList.get(i)).c);
                return;
            case 6:
                pub pubVar2 = (pub) view;
                pubVar2.n(2131232417, fi6.M0(2131752241, null), true);
                pubVar2.getCheckBox().setAlpha(0.75f);
                return;
            default:
                return;
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        tl5 tl5Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            ej5 ej5Var = this.f;
                            if (i != 6) {
                                if (i != 7) {
                                    tl5Var = new nwb(context);
                                } else {
                                    bm.E2(ej5Var.s);
                                    bh9 bh9Var = new bh9(ej5Var.s);
                                    bh9Var.q(false);
                                    return bh9Var;
                                }
                            } else {
                                tl5Var = new pub(23, ej5Var.getResourceProvider(), this.c, false, true);
                            }
                        } else {
                            tl5Var = new fvb(context);
                        }
                    } else {
                        tl5Var = new pub(context);
                    }
                } else {
                    tl5Var = new hj5(context, 0, 3, false);
                }
            } else {
                tl5 tl5Var2 = new tl5(context);
                tl5Var2.setHeight(46);
                tl5Var = tl5Var2;
            }
        } else {
            tl5Var = new wla(context, (ms9) null);
        }
        return new bh9(tl5Var);
    }
}
