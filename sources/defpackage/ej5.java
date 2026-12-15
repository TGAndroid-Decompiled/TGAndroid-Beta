package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class ej5 extends cg9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final gj5 f;

    public ej5(gj5 gj5Var, Context context) {
        this.f = gj5Var;
        this.c = context;
    }

    @Override
    public final void A(eh9 eh9Var) {
        if (eh9Var.f == 2) {
            ((jj5) eh9Var.a).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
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
        return ((dj5) this.e.get(i)).a;
    }

    @Override
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new na(7, true));
        arrayList.add(new na(0, true));
        gj5 gj5Var = this.f;
        if (gj5Var.O == 5) {
            arrayList.add(new na(6, true));
            arrayList.add(new dj5(5, hi6.M0(2131750542, null)));
        } else {
            arrayList.add(new na(4, true));
            arrayList.add(new dj5(5, hi6.M0(2131749176, null)));
        }
        if (gj5Var.S != null) {
            arrayList.add(new dj5(1, hi6.M0(2131753946, null)));
            arrayList.add(new na(3, true));
            arrayList.add(new na(0, true));
        }
        if (gj5Var.J.size() > 0) {
            arrayList.add(new dj5(1, hi6.G(gj5Var.J.size(), "Members", new Object[0])));
            this.d = arrayList.size();
            for (int i = 0; i < gj5Var.J.size(); i++) {
                arrayList.add(new na(2, true));
            }
        }
        super.f();
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        String c0;
        boolean z;
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        ArrayList arrayList = this.e;
        boolean z2 = false;
        gj5 gj5Var = this.f;
        switch (i2) {
            case 1:
                ((vl5) view).setText(((dj5) arrayList.get(i)).c);
                return;
            case 2:
                jj5 jj5Var = (jj5) view;
                jj5Var.d(gj5Var.getMessagesController().X1((Long) gj5Var.J.get(i - this.d)), null, null);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                }
                jj5Var.setDrawDivider(z2);
                return;
            case 3:
                ((uwb) view).b(gj5Var.S, false);
                return;
            case 4:
                wub wubVar = (wub) view;
                int i3 = gj5Var.V;
                if (i3 == 0) {
                    c0 = hi6.M0(2131747081, null);
                } else {
                    c0 = hi6.c0(i3);
                }
                String str = c0;
                String M0 = hi6.M0(2131753836, null);
                z = ((e) gj5Var).fragmentBeginToShow;
                wubVar.u(M0, str, z, 2131232070, false);
                return;
            case 5:
                ((mvb) view).setText(((dj5) arrayList.get(i)).c);
                return;
            case 6:
                wub wubVar2 = (wub) view;
                wubVar2.n(2131232417, hi6.M0(2131752241, null), true);
                wubVar2.getCheckBox().setAlpha(0.75f);
                return;
            default:
                return;
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        vl5 vl5Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            gj5 gj5Var = this.f;
                            if (i != 6) {
                                if (i != 7) {
                                    vl5Var = new uwb(context);
                                } else {
                                    bm.E2(gj5Var.s);
                                    eh9 eh9Var = new eh9(gj5Var.s);
                                    eh9Var.q(false);
                                    return eh9Var;
                                }
                            } else {
                                vl5Var = new wub(23, gj5Var.getResourceProvider(), this.c, false, true);
                            }
                        } else {
                            vl5Var = new mvb(context);
                        }
                    } else {
                        vl5Var = new wub(context);
                    }
                } else {
                    vl5Var = new jj5(context, 0, 3, false);
                }
            } else {
                vl5 vl5Var2 = new vl5(context);
                vl5Var2.setHeight(46);
                vl5Var = vl5Var2;
            }
        } else {
            vl5Var = new zla(context, (ps9) null);
        }
        return new eh9(vl5Var);
    }
}
