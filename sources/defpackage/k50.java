package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class k50 extends tn9 {
    public final byte c;
    public final Context d;

    public k50(Context context, byte b) {
        this.c = b;
        this.d = context;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        switch (this.c) {
            case 0:
                if (vo9Var.b() != 1) {
                    return false;
                }
                return true;
            default:
                int b = vo9Var.b();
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
    public final void t(vo9 vo9Var, int i) {
        int i2;
        String M0;
        String M02;
        String M03;
        switch (this.c) {
            case 0:
                int i3 = vo9Var.f;
                View view = vo9Var.a;
                if (i3 == 0) {
                    ((tr5) view).setText(uo6.M0(2131753877, null));
                    return;
                } else if (i3 == 1) {
                    u5c u5cVar = (u5c) view;
                    String M04 = uo6.M0(2131753875, null);
                    if (((w50) n4e.a.a()) == w50.b) {
                        i2 = 2131753873;
                    } else {
                        i2 = 2131753874;
                    }
                    u5cVar.c(M04, uo6.M0(i2, null), false, false);
                    return;
                } else {
                    ((m4c) view).setText(uo6.M0(2131753876, null));
                    return;
                }
            default:
                int i4 = vo9Var.f;
                View view2 = vo9Var.a;
                if (i4 == 0) {
                    tr5 tr5Var = (tr5) view2;
                    if (i == 0) {
                        M03 = uo6.M0(2131745549, null);
                    } else {
                        M03 = uo6.M0(2131745553, null);
                    }
                    tr5Var.setText(M03);
                    return;
                } else if (i4 == 1) {
                    ((a4c) view2).f(uo6.M0(2131745552, null), n4e.f.a(), false);
                    return;
                } else if (i4 == 2) {
                    u5c u5cVar2 = (u5c) view2;
                    if (i == 1) {
                        u5cVar2.c(uo6.M0(2131745547, null), bxb.j(new StringBuilder(), ((d6a) n4e.b.a()).a, "p"), false, true);
                        return;
                    } else if (i == 2) {
                        String M05 = uo6.M0(2131745557, null);
                        z5a z5aVar = (z5a) n4e.c.a();
                        if (z5aVar == z5a.a) {
                            M02 = uo6.M0(2131745556, null);
                        } else if (z5aVar == z5a.b) {
                            M02 = uo6.M0(2131745554, null);
                        } else {
                            M02 = uo6.M0(2131745555, null);
                        }
                        u5cVar2.c(M05, M02, false, true);
                        return;
                    } else if (i == 3) {
                        u5cVar2.c(uo6.M0(2131745550, null), bxb.j(new StringBuilder(), ((a6a) n4e.d.a()).a, " FPS"), false, true);
                        return;
                    } else {
                        u5cVar2.c(uo6.M0(2131745558, null), g6a.g0(n4e.e.a()), false, false);
                        return;
                    }
                } else {
                    m4c m4cVar = (m4c) view2;
                    if (i == 5) {
                        M0 = uo6.M0(2131745548, null);
                    } else {
                        M0 = uo6.M0(2131745551, null);
                    }
                    m4cVar.setText(M0);
                    return;
                }
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        View m4cVar;
        View m4cVar2;
        switch (this.c) {
            case 0:
                Context context = this.d;
                if (i == 0) {
                    m4cVar = new tr5(context);
                } else if (i == 1) {
                    m4cVar = new u5c(context);
                } else {
                    m4cVar = new m4c(context);
                }
                m4cVar.setLayoutParams(new ho9(-1, -2));
                return new vo9(m4cVar);
            default:
                Context context2 = this.d;
                if (i == 0) {
                    m4cVar2 = new tr5(context2);
                } else if (i == 1) {
                    m4cVar2 = new a4c(context2);
                } else if (i == 2) {
                    u5c u5cVar = new u5c(context2);
                    u5cVar.setCanDisable(true);
                    m4cVar2 = u5cVar;
                } else {
                    m4cVar2 = new m4c(context2);
                }
                m4cVar2.setLayoutParams(new ho9(-1, -2));
                return new vo9(m4cVar2);
        }
    }
}
