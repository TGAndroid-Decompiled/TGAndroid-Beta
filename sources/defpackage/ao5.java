package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class ao5 extends an9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final co5 f;

    public ao5(co5 co5Var, Context context) {
        this.f = co5Var;
        this.c = context;
    }

    @Override
    public final void A(co9 co9Var) {
        if (co9Var.f == 2) {
            ((fo5) co9Var.a).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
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
        return ((zn5) this.e.get(i)).a;
    }

    @Override
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new na(7, true));
        arrayList.add(new na(0, true));
        co5 co5Var = this.f;
        if (co5Var.R == 5) {
            arrayList.add(new na(6, true));
            arrayList.add(new zn5(5, on6.M0(2131750542, null)));
        } else {
            arrayList.add(new na(4, true));
            arrayList.add(new zn5(5, on6.M0(2131749140, null)));
        }
        if (co5Var.V != null) {
            arrayList.add(new zn5(1, on6.M0(2131753946, null)));
            arrayList.add(new na(3, true));
            arrayList.add(new na(0, true));
        }
        if (co5Var.M.size() > 0) {
            arrayList.add(new zn5(1, on6.G(co5Var.M.size(), "Members", new Object[0])));
            this.d = arrayList.size();
            for (int i = 0; i < co5Var.M.size(); i++) {
                arrayList.add(new na(2, true));
            }
        }
        super.f();
    }

    @Override
    public final void t(co9 co9Var, int i) {
        String c0;
        boolean z;
        int i2 = co9Var.f;
        View view = co9Var.a;
        ArrayList arrayList = this.e;
        boolean z2 = false;
        co5 co5Var = this.f;
        switch (i2) {
            case 1:
                ((qq5) view).setText(((zn5) arrayList.get(i)).c);
                return;
            case 2:
                fo5 fo5Var = (fo5) view;
                fo5Var.d(co5Var.getMessagesController().X1((Long) co5Var.M.get(i - this.d)), null, null);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                }
                fo5Var.setDrawDivider(z2);
                return;
            case 3:
                ((z4c) view).b(co5Var.V, false);
                return;
            case 4:
                b3c b3cVar = (b3c) view;
                int i3 = co5Var.Y;
                if (i3 == 0) {
                    c0 = on6.M0(2131747045, null);
                } else {
                    c0 = on6.c0(i3);
                }
                String str = c0;
                String M0 = on6.M0(2131753836, null);
                z = ((e) co5Var).fragmentBeginToShow;
                b3cVar.u(M0, str, z, 2131232074, false);
                return;
            case 5:
                ((r3c) view).setText(((zn5) arrayList.get(i)).c);
                return;
            case 6:
                b3c b3cVar2 = (b3c) view;
                b3cVar2.n(2131232421, on6.M0(2131752241, null), true);
                b3cVar2.getCheckBox().setAlpha(0.75f);
                return;
            default:
                return;
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        qq5 qq5Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            co5 co5Var = this.f;
                            if (i != 6) {
                                if (i != 7) {
                                    qq5Var = new z4c(context);
                                } else {
                                    cm.E2(co5Var.s);
                                    co9 co9Var = new co9(co5Var.s);
                                    co9Var.q(false);
                                    return co9Var;
                                }
                            } else {
                                qq5Var = new b3c(23, co5Var.getResourceProvider(), this.c, false, true);
                            }
                        } else {
                            qq5Var = new r3c(context);
                        }
                    } else {
                        qq5Var = new b3c(context);
                    }
                } else {
                    qq5Var = new fo5(context, 0, 3, false);
                }
            } else {
                qq5 qq5Var2 = new qq5(context);
                qq5Var2.setHeight(46);
                qq5Var = qq5Var2;
            }
        } else {
            qq5Var = new aua(context, (le9) null);
        }
        return new co9(qq5Var);
    }
}
