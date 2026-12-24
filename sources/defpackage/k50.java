package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class k50 extends to9 {
    public final byte c;
    public final Context d;

    public k50(Context context, byte b) {
        this.c = b;
        this.d = context;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        switch (this.c) {
            case 0:
                if (vp9Var.b() != 1) {
                    return false;
                }
                return true;
            default:
                int b = vp9Var.b();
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
    public final void t(vp9 vp9Var, int i) {
        int i2;
        String M0;
        String M02;
        String M03;
        switch (this.c) {
            case 0:
                int i3 = vp9Var.f;
                View view = vp9Var.a;
                if (i3 == 0) {
                    ((xr5) view).setText(xo6.M0(2131753877, null));
                    return;
                } else if (i3 == 1) {
                    b7c b7cVar = (b7c) view;
                    String M04 = xo6.M0(2131753875, null);
                    if (((w50) s5e.a.a()) == w50.b) {
                        i2 = 2131753873;
                    } else {
                        i2 = 2131753874;
                    }
                    b7cVar.c(M04, xo6.M0(i2, null), false, false);
                    return;
                } else {
                    ((s5c) view).setText(xo6.M0(2131753876, null));
                    return;
                }
            default:
                int i4 = vp9Var.f;
                View view2 = vp9Var.a;
                if (i4 == 0) {
                    xr5 xr5Var = (xr5) view2;
                    if (i == 0) {
                        M03 = xo6.M0(2131745546, null);
                    } else {
                        M03 = xo6.M0(2131745550, null);
                    }
                    xr5Var.setText(M03);
                    return;
                } else if (i4 == 1) {
                    ((g5c) view2).f(xo6.M0(2131745549, null), s5e.f.a(), false);
                    return;
                } else if (i4 == 2) {
                    b7c b7cVar2 = (b7c) view2;
                    if (i == 1) {
                        b7cVar2.c(xo6.M0(2131745544, null), xyb.i(new StringBuilder(), ((d7a) s5e.b.a()).a, "p"), false, true);
                        return;
                    } else if (i == 2) {
                        String M05 = xo6.M0(2131745554, null);
                        z6a z6aVar = (z6a) s5e.c.a();
                        if (z6aVar == z6a.a) {
                            M02 = xo6.M0(2131745553, null);
                        } else if (z6aVar == z6a.b) {
                            M02 = xo6.M0(2131745551, null);
                        } else {
                            M02 = xo6.M0(2131745552, null);
                        }
                        b7cVar2.c(M05, M02, false, true);
                        return;
                    } else if (i == 3) {
                        b7cVar2.c(xo6.M0(2131745547, null), xyb.i(new StringBuilder(), ((a7a) s5e.d.a()).a, " FPS"), false, true);
                        return;
                    } else {
                        b7cVar2.c(xo6.M0(2131745555, null), g7a.g0(s5e.e.a()), false, false);
                        return;
                    }
                } else {
                    s5c s5cVar = (s5c) view2;
                    if (i == 5) {
                        M0 = xo6.M0(2131745545, null);
                    } else {
                        M0 = xo6.M0(2131745548, null);
                    }
                    s5cVar.setText(M0);
                    return;
                }
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View s5cVar;
        View s5cVar2;
        switch (this.c) {
            case 0:
                Context context = this.d;
                if (i == 0) {
                    s5cVar = new xr5(context);
                } else if (i == 1) {
                    s5cVar = new b7c(context);
                } else {
                    s5cVar = new s5c(context);
                }
                s5cVar.setLayoutParams(new hp9(-1, -2));
                return new vp9(s5cVar);
            default:
                Context context2 = this.d;
                if (i == 0) {
                    s5cVar2 = new xr5(context2);
                } else if (i == 1) {
                    s5cVar2 = new g5c(context2);
                } else if (i == 2) {
                    b7c b7cVar = new b7c(context2);
                    b7cVar.setCanDisable(true);
                    s5cVar2 = b7cVar;
                } else {
                    s5cVar2 = new s5c(context2);
                }
                s5cVar2.setLayoutParams(new hp9(-1, -2));
                return new vp9(s5cVar2);
        }
    }
}
