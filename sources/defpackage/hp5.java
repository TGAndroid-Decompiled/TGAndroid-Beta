package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class hp5 extends to9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final jp5 f;

    public hp5(jp5 jp5Var, Context context) {
        this.f = jp5Var;
        this.c = context;
    }

    @Override
    public final void A(vp9 vp9Var) {
        if (vp9Var.f == 2) {
            ((mp5) vp9Var.a).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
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
        return ((gp5) this.e.get(i)).a;
    }

    @Override
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new na(7, true));
        arrayList.add(new na(0, true));
        jp5 jp5Var = this.f;
        if (jp5Var.R == 5) {
            arrayList.add(new na(6, true));
            arrayList.add(new gp5(5, xo6.M0(2131750506, null)));
        } else {
            arrayList.add(new na(4, true));
            arrayList.add(new gp5(5, xo6.M0(2131749094, null)));
        }
        if (jp5Var.V != null) {
            arrayList.add(new gp5(1, xo6.M0(2131753914, null)));
            arrayList.add(new na(3, true));
            arrayList.add(new na(0, true));
        }
        if (jp5Var.M.size() > 0) {
            arrayList.add(new gp5(1, xo6.G(jp5Var.M.size(), "Members", new Object[0])));
            this.d = arrayList.size();
            for (int i = 0; i < jp5Var.M.size(); i++) {
                arrayList.add(new na(2, true));
            }
        }
        super.f();
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        String c0;
        boolean z;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        ArrayList arrayList = this.e;
        boolean z2 = false;
        jp5 jp5Var = this.f;
        switch (i2) {
            case 1:
                ((xr5) view).setText(((gp5) arrayList.get(i)).c);
                return;
            case 2:
                mp5 mp5Var = (mp5) view;
                mp5Var.d(jp5Var.getMessagesController().a2((Long) jp5Var.M.get(i - this.d)), null, null);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                }
                mp5Var.setDrawDivider(z2);
                return;
            case 3:
                ((b7c) view).b(jp5Var.V, false);
                return;
            case 4:
                c5c c5cVar = (c5c) view;
                int i3 = jp5Var.Y;
                if (i3 == 0) {
                    c0 = xo6.M0(2131747001, null);
                } else {
                    c0 = xo6.c0(i3);
                }
                String str = c0;
                String M0 = xo6.M0(2131753804, null);
                z = ((e) jp5Var).fragmentBeginToShow;
                c5cVar.u(M0, str, z, 2131232075, false);
                return;
            case 5:
                ((s5c) view).setText(((gp5) arrayList.get(i)).c);
                return;
            case 6:
                c5c c5cVar2 = (c5c) view;
                c5cVar2.n(2131232422, xo6.M0(2131752206, null), true);
                c5cVar2.getCheckBox().setAlpha(0.75f);
                return;
            default:
                return;
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        xr5 xr5Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            jp5 jp5Var = this.f;
                            if (i != 6) {
                                if (i != 7) {
                                    xr5Var = new b7c(context);
                                } else {
                                    cn.F2(jp5Var.s);
                                    vp9 vp9Var = new vp9(jp5Var.s);
                                    vp9Var.q(false);
                                    return vp9Var;
                                }
                            } else {
                                xr5Var = new c5c(23, jp5Var.getResourceProvider(), this.c, false, true);
                            }
                        } else {
                            xr5Var = new s5c(context);
                        }
                    } else {
                        xr5Var = new c5c(context);
                    }
                } else {
                    xr5Var = new mp5(context, 0, 3, false);
                }
            } else {
                xr5 xr5Var2 = new xr5(context);
                xr5Var2.setHeight(46);
                xr5Var = xr5Var2;
            }
        } else {
            xr5Var = new qva(context, (dg9) null);
        }
        return new vp9(xr5Var);
    }
}
