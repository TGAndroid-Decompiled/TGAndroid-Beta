package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class j40 extends an9 {
    public final byte c;
    public final Context d;

    public j40(Context context, byte b) {
        this.c = b;
        this.d = context;
    }

    @Override
    public final boolean D(co9 co9Var) {
        switch (this.c) {
            case 0:
                if (co9Var.b() != 1) {
                    return false;
                }
                return true;
            default:
                int b = co9Var.b();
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
    public final void t(co9 co9Var, int i) {
        int i2;
        String M0;
        String M02;
        String M03;
        switch (this.c) {
            case 0:
                int i3 = co9Var.f;
                View view = co9Var.a;
                if (i3 == 0) {
                    ((qq5) view).setText(on6.M0(2131753909, null));
                    return;
                } else if (i3 == 1) {
                    z4c z4cVar = (z4c) view;
                    String M04 = on6.M0(2131753907, null);
                    if (((w40) d3e.a.a()) == w40.b) {
                        i2 = 2131753905;
                    } else {
                        i2 = 2131753906;
                    }
                    z4cVar.c(M04, on6.M0(i2, null), false, false);
                    return;
                } else {
                    ((r3c) view).setText(on6.M0(2131753908, null));
                    return;
                }
            default:
                int i4 = co9Var.f;
                View view2 = co9Var.a;
                if (i4 == 0) {
                    qq5 qq5Var = (qq5) view2;
                    if (i == 0) {
                        M03 = on6.M0(2131745591, null);
                    } else {
                        M03 = on6.M0(2131745595, null);
                    }
                    qq5Var.setText(M03);
                    return;
                } else if (i4 == 1) {
                    ((f3c) view2).f(on6.M0(2131745594, null), d3e.f.a(), false);
                    return;
                } else if (i4 == 2) {
                    z4c z4cVar2 = (z4c) view2;
                    if (i == 1) {
                        z4cVar2.c(on6.M0(2131745589, null), cyb.h(new StringBuilder(), ((p5a) d3e.b.a()).a, "p"), false, true);
                        return;
                    } else if (i == 2) {
                        String M05 = on6.M0(2131745599, null);
                        l5a l5aVar = (l5a) d3e.c.a();
                        if (l5aVar == l5a.a) {
                            M02 = on6.M0(2131745598, null);
                        } else if (l5aVar == l5a.b) {
                            M02 = on6.M0(2131745596, null);
                        } else {
                            M02 = on6.M0(2131745597, null);
                        }
                        z4cVar2.c(M05, M02, false, true);
                        return;
                    } else if (i == 3) {
                        z4cVar2.c(on6.M0(2131745592, null), cyb.h(new StringBuilder(), ((m5a) d3e.d.a()).a, " FPS"), false, true);
                        return;
                    } else {
                        z4cVar2.c(on6.M0(2131745600, null), s5a.g0(d3e.e.a()), false, false);
                        return;
                    }
                } else {
                    r3c r3cVar = (r3c) view2;
                    if (i == 5) {
                        M0 = on6.M0(2131745590, null);
                    } else {
                        M0 = on6.M0(2131745593, null);
                    }
                    r3cVar.setText(M0);
                    return;
                }
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        View r3cVar;
        View r3cVar2;
        switch (this.c) {
            case 0:
                Context context = this.d;
                if (i == 0) {
                    r3cVar = new qq5(context);
                } else if (i == 1) {
                    r3cVar = new z4c(context);
                } else {
                    r3cVar = new r3c(context);
                }
                r3cVar.setLayoutParams(new on9(-1, -2));
                return new co9(r3cVar);
            default:
                Context context2 = this.d;
                if (i == 0) {
                    r3cVar2 = new qq5(context2);
                } else if (i == 1) {
                    r3cVar2 = new f3c(context2);
                } else if (i == 2) {
                    z4c z4cVar = new z4c(context2);
                    z4cVar.setCanDisable(true);
                    r3cVar2 = z4cVar;
                } else {
                    r3cVar2 = new r3c(context2);
                }
                r3cVar2.setLayoutParams(new on9(-1, -2));
                return new co9(r3cVar2);
        }
    }
}
