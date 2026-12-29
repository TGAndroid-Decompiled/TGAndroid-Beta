package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class t40 extends bh9 {
    public final byte c;
    public final Context d;

    public t40(Context context, byte b) {
        this.c = b;
        this.d = context;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        switch (this.c) {
            case 0:
                if (ci9Var.b() != 1) {
                    return false;
                }
                return true;
            default:
                int b = ci9Var.b();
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
    public final void t(ci9 ci9Var, int i) {
        int i2;
        String M0;
        String M02;
        String M03;
        switch (this.c) {
            case 0:
                int i3 = ci9Var.f;
                View view = ci9Var.a;
                if (i3 == 0) {
                    ((bm5) view).setText(fj6.M0(2131753877, null));
                    return;
                } else if (i3 == 1) {
                    nke nkeVar = (nke) view;
                    String M04 = fj6.M0(2131753875, null);
                    if (((f50) djg.a.a()) == f50.b) {
                        i2 = 2131753873;
                    } else {
                        i2 = 2131753874;
                    }
                    nkeVar.c(M04, fj6.M0(i2, null), false, false);
                    return;
                } else {
                    ((fje) view).setText(fj6.M0(2131753876, null));
                    return;
                }
            default:
                int i4 = ci9Var.f;
                View view2 = ci9Var.a;
                if (i4 == 0) {
                    bm5 bm5Var = (bm5) view2;
                    if (i == 0) {
                        M03 = fj6.M0(2131745516, null);
                    } else {
                        M03 = fj6.M0(2131745520, null);
                    }
                    bm5Var.setText(M03);
                    return;
                } else if (i4 == 1) {
                    ((tie) view2).f(fj6.M0(2131745519, null), djg.f.a(), false);
                    return;
                } else if (i4 == 2) {
                    nke nkeVar2 = (nke) view2;
                    if (i == 1) {
                        nkeVar2.c(fj6.M0(2131745514, null), mob.k(new StringBuilder(), ((gz9) djg.b.a()).a, "p"), false, true);
                        return;
                    } else if (i == 2) {
                        String M05 = fj6.M0(2131745524, null);
                        dz9 dz9Var = (dz9) djg.c.a();
                        if (dz9Var == dz9.a) {
                            M02 = fj6.M0(2131745523, null);
                        } else if (dz9Var == dz9.b) {
                            M02 = fj6.M0(2131745521, null);
                        } else {
                            M02 = fj6.M0(2131745522, null);
                        }
                        nkeVar2.c(M05, M02, false, true);
                        return;
                    } else if (i == 3) {
                        nkeVar2.c(fj6.M0(2131745517, null), mob.k(new StringBuilder(), ((ez9) djg.d.a()).a, " FPS"), false, true);
                        return;
                    } else {
                        nkeVar2.c(fj6.M0(2131745525, null), jz9.h0(djg.e.a()), false, false);
                        return;
                    }
                } else {
                    fje fjeVar = (fje) view2;
                    if (i == 5) {
                        M0 = fj6.M0(2131745515, null);
                    } else {
                        M0 = fj6.M0(2131745518, null);
                    }
                    fjeVar.setText(M0);
                    return;
                }
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        View fjeVar;
        View fjeVar2;
        switch (this.c) {
            case 0:
                Context context = this.d;
                if (i == 0) {
                    fjeVar = new bm5(context);
                } else if (i == 1) {
                    fjeVar = new nke(context);
                } else {
                    fjeVar = new fje(context);
                }
                fjeVar.setLayoutParams(new oh9(-1, -2));
                return new ci9(fjeVar);
            default:
                Context context2 = this.d;
                if (i == 0) {
                    fjeVar2 = new bm5(context2);
                } else if (i == 1) {
                    fjeVar2 = new tie(context2);
                } else if (i == 2) {
                    nke nkeVar = new nke(context2);
                    nkeVar.setCanDisable(true);
                    fjeVar2 = nkeVar;
                } else {
                    fjeVar2 = new fje(context2);
                }
                fjeVar2.setLayoutParams(new oh9(-1, -2));
                return new ci9(fjeVar2);
        }
    }
}
