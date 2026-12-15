package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class fj5 extends dg9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final hj5 f;

    public fj5(hj5 hj5Var, Context context) {
        this.f = hj5Var;
        this.c = context;
    }

    @Override
    public final void A(fh9 fh9Var) {
        if (fh9Var.f == 2) {
            ((kj5) fh9Var.a).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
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
        return ((ej5) this.e.get(i)).a;
    }

    @Override
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new na(7, true));
        arrayList.add(new na(0, true));
        hj5 hj5Var = this.f;
        if (hj5Var.O == 5) {
            arrayList.add(new na(6, true));
            arrayList.add(new ej5(5, ii6.M0(2131750542, null)));
        } else {
            arrayList.add(new na(4, true));
            arrayList.add(new ej5(5, ii6.M0(2131749176, null)));
        }
        if (hj5Var.S != null) {
            arrayList.add(new ej5(1, ii6.M0(2131753946, null)));
            arrayList.add(new na(3, true));
            arrayList.add(new na(0, true));
        }
        if (hj5Var.J.size() > 0) {
            arrayList.add(new ej5(1, ii6.G(hj5Var.J.size(), "Members", new Object[0])));
            this.d = arrayList.size();
            for (int i = 0; i < hj5Var.J.size(); i++) {
                arrayList.add(new na(2, true));
            }
        }
        super.f();
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        String c0;
        boolean z;
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        ArrayList arrayList = this.e;
        boolean z2 = false;
        hj5 hj5Var = this.f;
        switch (i2) {
            case 1:
                ((wl5) view).setText(((ej5) arrayList.get(i)).c);
                return;
            case 2:
                kj5 kj5Var = (kj5) view;
                kj5Var.d(hj5Var.getMessagesController().X1((Long) hj5Var.J.get(i - this.d)), null, null);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                }
                kj5Var.setDrawDivider(z2);
                return;
            case 3:
                ((wwb) view).b(hj5Var.S, false);
                return;
            case 4:
                yub yubVar = (yub) view;
                int i3 = hj5Var.V;
                if (i3 == 0) {
                    c0 = ii6.M0(2131747081, null);
                } else {
                    c0 = ii6.c0(i3);
                }
                String str = c0;
                String M0 = ii6.M0(2131753836, null);
                z = ((e) hj5Var).fragmentBeginToShow;
                yubVar.u(M0, str, z, 2131232070, false);
                return;
            case 5:
                ((ovb) view).setText(((ej5) arrayList.get(i)).c);
                return;
            case 6:
                yub yubVar2 = (yub) view;
                yubVar2.n(2131232417, ii6.M0(2131752241, null), true);
                yubVar2.getCheckBox().setAlpha(0.75f);
                return;
            default:
                return;
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        wl5 wl5Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            hj5 hj5Var = this.f;
                            if (i != 6) {
                                if (i != 7) {
                                    wl5Var = new wwb(context);
                                } else {
                                    bm.E2(hj5Var.s);
                                    fh9 fh9Var = new fh9(hj5Var.s);
                                    fh9Var.q(false);
                                    return fh9Var;
                                }
                            } else {
                                wl5Var = new yub(23, hj5Var.getResourceProvider(), this.c, false, true);
                            }
                        } else {
                            wl5Var = new ovb(context);
                        }
                    } else {
                        wl5Var = new yub(context);
                    }
                } else {
                    wl5Var = new kj5(context, 0, 3, false);
                }
            } else {
                wl5 wl5Var2 = new wl5(context);
                wl5Var2.setHeight(46);
                wl5Var = wl5Var2;
            }
        } else {
            wl5Var = new ama(context, (qs9) null);
        }
        return new fh9(wl5Var);
    }
}
