package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class o40 extends qb9 {
    public final byte c;
    public final Context d;

    public o40(Context context, byte b) {
        this.c = b;
        this.d = context;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        switch (this.c) {
            case 0:
                if (rc9Var.b() != 1) {
                    return false;
                }
                return true;
            default:
                int b = rc9Var.b();
                if (b != 1 && b != 2 && b != 3 && b != 4 && b != 7) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final int b() {
        switch (this.c) {
            case 0:
                return 3;
            default:
                return 6;
        }
    }

    @Override
    public final int d(int i) {
        switch (this.c) {
            case 0:
                if (i == 0) {
                    return 0;
                }
                if (i == 1) {
                    return 1;
                }
                return 2;
            default:
                if (i != 0 && i != 6) {
                    if (i == 7) {
                        return 1;
                    }
                    if (i != 5 && i != 8) {
                        return 2;
                    }
                    return 3;
                }
                return 0;
        }
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        int i2;
        String M0;
        String M02;
        String M03;
        switch (this.c) {
            case 0:
                int i3 = rc9Var.f;
                View view = rc9Var.a;
                if (i3 == 0) {
                    ((xi5) view).setText(rf6.M0(2131753877, null));
                    return;
                } else if (i3 == 1) {
                    pte pteVar = (pte) view;
                    String M04 = rf6.M0(2131753875, null);
                    if (((a50) vqg.a.a()) == a50.b) {
                        i2 = 2131753873;
                    } else {
                        i2 = 2131753874;
                    }
                    pteVar.c(M04, rf6.M0(i2, null), false, false);
                    return;
                } else {
                    ((hse) view).setText(rf6.M0(2131753876, null));
                    return;
                }
            default:
                int i4 = rc9Var.f;
                View view2 = rc9Var.a;
                if (i4 == 0) {
                    xi5 xi5Var = (xi5) view2;
                    if (i == 0) {
                        M03 = rf6.M0(2131745516, null);
                    } else {
                        M03 = rf6.M0(2131745520, null);
                    }
                    xi5Var.setText(M03);
                    return;
                } else if (i4 == 1) {
                    ((vre) view2).f(rf6.M0(2131745519, null), vqg.f.a(), false);
                    return;
                } else if (i4 == 2) {
                    pte pteVar2 = (pte) view2;
                    if (i == 1) {
                        pteVar2.c(rf6.M0(2131745514, null), loa.l(new StringBuilder(), ((it9) vqg.b.a()).a, "p"), false, true);
                        return;
                    } else if (i == 2) {
                        String M05 = rf6.M0(2131745524, null);
                        ft9 ft9Var = (ft9) vqg.c.a();
                        if (ft9Var == ft9.a) {
                            M02 = rf6.M0(2131745523, null);
                        } else if (ft9Var == ft9.b) {
                            M02 = rf6.M0(2131745521, null);
                        } else {
                            M02 = rf6.M0(2131745522, null);
                        }
                        pteVar2.c(M05, M02, false, true);
                        return;
                    } else if (i == 3) {
                        pteVar2.c(rf6.M0(2131745517, null), loa.l(new StringBuilder(), ((gt9) vqg.d.a()).a, " FPS"), false, true);
                        return;
                    } else {
                        pteVar2.c(rf6.M0(2131745525, null), lt9.e0(vqg.e.a()), false, false);
                        return;
                    }
                } else {
                    hse hseVar = (hse) view2;
                    if (i == 5) {
                        M0 = rf6.M0(2131745515, null);
                    } else {
                        M0 = rf6.M0(2131745518, null);
                    }
                    hseVar.setText(M0);
                    return;
                }
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        View hseVar;
        View hseVar2;
        switch (this.c) {
            case 0:
                Context context = this.d;
                if (i == 0) {
                    hseVar = new xi5(context);
                } else if (i == 1) {
                    hseVar = new pte(context);
                } else {
                    hseVar = new hse(context);
                }
                hseVar.setLayoutParams(new dc9(-1, -2));
                return new rc9(hseVar);
            default:
                Context context2 = this.d;
                if (i == 0) {
                    hseVar2 = new xi5(context2);
                } else if (i == 1) {
                    hseVar2 = new vre(context2);
                } else if (i == 2) {
                    pte pteVar = new pte(context2);
                    pteVar.setCanDisable(true);
                    hseVar2 = pteVar;
                } else {
                    hseVar2 = new hse(context2);
                }
                hseVar2.setLayoutParams(new dc9(-1, -2));
                return new rc9(hseVar2);
        }
    }
}
