package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class hi5 extends xe9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final ji5 f;

    public hi5(ji5 ji5Var, Context context) {
        this.f = ji5Var;
        this.c = context;
    }

    @Override
    public final void A(zf9 zf9Var) {
        if (zf9Var.f == 2) {
            ((mi5) zf9Var.a).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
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
        return ((gi5) this.e.get(i)).a;
    }

    @Override
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new ma(7, true));
        arrayList.add(new ma(0, true));
        ji5 ji5Var = this.f;
        if (ji5Var.O == 5) {
            arrayList.add(new ma(6, true));
            arrayList.add(new gi5(5, jh6.M0(2131750542, null)));
        } else {
            arrayList.add(new ma(4, true));
            arrayList.add(new gi5(5, jh6.M0(2131749185, null)));
        }
        if (ji5Var.S != null) {
            arrayList.add(new gi5(1, jh6.M0(2131753946, null)));
            arrayList.add(new ma(3, true));
            arrayList.add(new ma(0, true));
        }
        if (ji5Var.J.size() > 0) {
            arrayList.add(new gi5(1, jh6.G(ji5Var.J.size(), "Members", new Object[0])));
            this.d = arrayList.size();
            for (int i = 0; i < ji5Var.J.size(); i++) {
                arrayList.add(new ma(2, true));
            }
        }
        super.f();
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        String c0;
        boolean z;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        ArrayList arrayList = this.e;
        boolean z2 = false;
        ji5 ji5Var = this.f;
        switch (i2) {
            case 1:
                ((yk5) view).setText(((gi5) arrayList.get(i)).c);
                return;
            case 2:
                mi5 mi5Var = (mi5) view;
                mi5Var.d(ji5Var.getMessagesController().X1((Long) ji5Var.J.get(i - this.d)), null, null);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                }
                mi5Var.setDrawDivider(z2);
                return;
            case 3:
                ((avb) view).b(ji5Var.S, false);
                return;
            case 4:
                btb btbVar = (btb) view;
                int i3 = ji5Var.V;
                if (i3 == 0) {
                    c0 = jh6.M0(2131747097, null);
                } else {
                    c0 = jh6.c0(i3);
                }
                String str = c0;
                String M0 = jh6.M0(2131753836, null);
                z = ((e) ji5Var).fragmentBeginToShow;
                btbVar.u(M0, str, z, 2131232070, false);
                return;
            case 5:
                ((rtb) view).setText(((gi5) arrayList.get(i)).c);
                return;
            case 6:
                btb btbVar2 = (btb) view;
                btbVar2.n(2131232417, jh6.M0(2131752241, null), true);
                btbVar2.getCheckBox().setAlpha(0.75f);
                return;
            default:
                return;
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        yk5 yk5Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            ji5 ji5Var = this.f;
                            if (i != 6) {
                                if (i != 7) {
                                    yk5Var = new avb(context);
                                } else {
                                    am.E2(ji5Var.s);
                                    zf9 zf9Var = new zf9(ji5Var.s);
                                    zf9Var.q(false);
                                    return zf9Var;
                                }
                            } else {
                                yk5Var = new btb(23, ji5Var.getResourceProvider(), this.c, false, true);
                            }
                        } else {
                            yk5Var = new rtb(context);
                        }
                    } else {
                        yk5Var = new btb(context);
                    }
                } else {
                    yk5Var = new mi5(context, 0, 3, false);
                }
            } else {
                yk5 yk5Var2 = new yk5(context);
                yk5Var2.setHeight(46);
                yk5Var = yk5Var2;
            }
        } else {
            yk5Var = new mka(context, (gp9) null);
        }
        return new zf9(yk5Var);
    }
}
