package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class ji1 extends qb9 {
    public final byte c;
    public int d;
    public final Context e;
    public final Object f;
    public final Object h;

    public ji1(qg5 qg5Var, Context context) {
        this.c = (byte) 1;
        this.h = qg5Var;
        this.f = new ArrayList();
        this.e = context;
    }

    @Override
    public final void A(rc9 rc9Var) {
        switch (this.c) {
            case 1:
                if (rc9Var.f == 2) {
                    ((tg5) rc9Var.a).a.getImageReceiver().c();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        switch (this.c) {
            case 0:
                return true;
            default:
                int i = rc9Var.f;
                if (i == 3 || i == 4) {
                    return true;
                }
                if (i == 6 && ((qg5) this.h).S) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int b() {
        switch (this.c) {
            case 0:
                a01 a01Var = gg7.w1(this.d).K3;
                if (a01Var == null) {
                    return 0;
                }
                return ((ArrayList) a01Var.d).size();
            default:
                return ((ArrayList) this.f).size();
        }
    }

    @Override
    public final int d(int i) {
        switch (this.c) {
            case 1:
                return ((og5) ((ArrayList) this.f).get(i)).a;
            default:
                return super.d(i);
        }
    }

    @Override
    public final void f() {
        switch (this.c) {
            case 1:
                ArrayList arrayList = (ArrayList) this.f;
                arrayList.clear();
                arrayList.add(new na(7, true));
                arrayList.add(new na(0, true));
                qg5 qg5Var = (qg5) this.h;
                if (qg5Var.R == 5) {
                    arrayList.add(new na(6, true));
                    arrayList.add(new og5(5, rf6.M0(2131750506, null)));
                } else {
                    arrayList.add(new na(4, true));
                    arrayList.add(new og5(5, rf6.M0(2131749097, null)));
                }
                if (qg5Var.V != null) {
                    arrayList.add(new og5(1, rf6.M0(2131753914, null)));
                    arrayList.add(new na(3, true));
                    arrayList.add(new na(0, true));
                }
                if (qg5Var.M.size() > 0) {
                    arrayList.add(new og5(1, rf6.G(qg5Var.M.size(), "Members", new Object[0])));
                    this.d = arrayList.size();
                    for (int i = 0; i < qg5Var.M.size(); i++) {
                        arrayList.add(new na(2, true));
                    }
                }
                super.f();
                return;
            default:
                super.f();
                return;
        }
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        String c0;
        boolean z;
        byte b = this.c;
        Object obj = this.h;
        boolean z2 = true;
        boolean z3 = false;
        Object obj2 = this.f;
        switch (b) {
            case 0:
                ki1 ki1Var = (ki1) rc9Var.a;
                bwe.h(ave.X5, (wue) obj2, ki1Var);
                if (i == ((li1) obj).e) {
                    z3 = true;
                }
                ki1Var.s = z3;
                ki1Var.w.g(z3, true);
                ki1Var.invalidate();
                a01 a01Var = gg7.w1(this.d).K3;
                if (a01Var != null) {
                    ArrayList arrayList = (ArrayList) a01Var.d;
                    if (i >= 0 && i < arrayList.size()) {
                        ki1Var.a((wf7) arrayList.get(i));
                        return;
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = (ArrayList) obj2;
                qg5 qg5Var = (qg5) obj;
                int i2 = rc9Var.f;
                View view = rc9Var.a;
                switch (i2) {
                    case 1:
                        ((xi5) view).setText(((og5) arrayList2.get(i)).c);
                        return;
                    case 2:
                        tg5 tg5Var = (tg5) view;
                        tg5Var.d(qg5Var.getMessagesController().b2((Long) qg5Var.M.get(i - this.d)), null, null);
                        if (i == arrayList2.size() - 1) {
                            z2 = false;
                        }
                        tg5Var.setDrawDivider(z2);
                        return;
                    case 3:
                        ((pte) view).b(qg5Var.V, false);
                        return;
                    case 4:
                        rre rreVar = (rre) view;
                        int i3 = qg5Var.Y;
                        if (i3 == 0) {
                            c0 = rf6.M0(2131746971, null);
                        } else {
                            c0 = rf6.c0(i3);
                        }
                        String str = c0;
                        String M0 = rf6.M0(2131753804, null);
                        z = ((e) qg5Var).fragmentBeginToShow;
                        rreVar.u(M0, str, z, 2131232075, false);
                        return;
                    case 5:
                        ((hse) view).setText(((og5) arrayList2.get(i)).c);
                        return;
                    case 6:
                        rre rreVar2 = (rre) view;
                        rreVar2.n(2131232422, rf6.M0(2131752206, null), true);
                        rreVar2.getCheckBox().setAlpha(0.75f);
                        return;
                    default:
                        return;
                }
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        xi5 xi5Var;
        byte b = this.c;
        Context context = this.e;
        Object obj = this.h;
        switch (b) {
            case 0:
                return new rc9(new ki1((li1) obj, (Activity) context));
            default:
                qg5 qg5Var = (qg5) obj;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 4) {
                                if (i != 5) {
                                    if (i != 6) {
                                        if (i != 7) {
                                            xi5Var = new pte(context);
                                        } else {
                                            pm.F2(qg5Var.s);
                                            rc9 rc9Var = new rc9(qg5Var.s);
                                            rc9Var.q(false);
                                            return rc9Var;
                                        }
                                    } else {
                                        xi5Var = new rre(23, qg5Var.getResourceProvider(), this.e, false, true);
                                    }
                                } else {
                                    xi5Var = new hse(context);
                                }
                            } else {
                                xi5Var = new rre(context);
                            }
                        } else {
                            xi5Var = new tg5(context, 0, 3, false);
                        }
                    } else {
                        xi5 xi5Var2 = new xi5(context);
                        xi5Var2.setHeight(46);
                        xi5Var = xi5Var2;
                    }
                } else {
                    xi5Var = new iga(context, (dd8) null);
                }
                return new rc9(xi5Var);
        }
    }

    public ji1(li1 li1Var, Activity activity, wue wueVar, int i) {
        this.c = (byte) 0;
        this.h = li1Var;
        this.e = activity;
        this.f = wueVar;
        this.d = i;
    }
}
