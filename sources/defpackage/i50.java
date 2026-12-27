package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class i50 extends no9 {
    public final byte c;
    public final Context d;

    public i50(Context context, byte b) {
        this.c = b;
        this.d = context;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        switch (this.c) {
            case 0:
                if (pp9Var.b() != 1) {
                    return false;
                }
                return true;
            default:
                int b = pp9Var.b();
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
    public final void t(pp9 pp9Var, int i) {
        int i2;
        String M0;
        String M02;
        String M03;
        switch (this.c) {
            case 0:
                int i3 = pp9Var.f;
                View view = pp9Var.a;
                if (i3 == 0) {
                    ((or5) view).setText(qo6.M0(2131753877, null));
                    return;
                } else if (i3 == 1) {
                    fqd fqdVar = (fqd) view;
                    String M04 = qo6.M0(2131753875, null);
                    if (((u50) dpf.a.a()) == u50.b) {
                        i2 = 2131753873;
                    } else {
                        i2 = 2131753874;
                    }
                    fqdVar.c(M04, qo6.M0(i2, null), false, false);
                    return;
                } else {
                    ((xod) view).setText(qo6.M0(2131753876, null));
                    return;
                }
            default:
                int i4 = pp9Var.f;
                View view2 = pp9Var.a;
                if (i4 == 0) {
                    or5 or5Var = (or5) view2;
                    if (i == 0) {
                        M03 = qo6.M0(2131745549, null);
                    } else {
                        M03 = qo6.M0(2131745553, null);
                    }
                    or5Var.setText(M03);
                    return;
                } else if (i4 == 1) {
                    ((lod) view2).f(qo6.M0(2131745552, null), dpf.f.a(), false);
                    return;
                } else if (i4 == 2) {
                    fqd fqdVar2 = (fqd) view2;
                    if (i == 1) {
                        fqdVar2.c(qo6.M0(2131745547, null), ayb.j(new StringBuilder(), ((w6a) dpf.b.a()).a, "p"), false, true);
                        return;
                    } else if (i == 2) {
                        String M05 = qo6.M0(2131745557, null);
                        s6a s6aVar = (s6a) dpf.c.a();
                        if (s6aVar == s6a.a) {
                            M02 = qo6.M0(2131745556, null);
                        } else if (s6aVar == s6a.b) {
                            M02 = qo6.M0(2131745554, null);
                        } else {
                            M02 = qo6.M0(2131745555, null);
                        }
                        fqdVar2.c(M05, M02, false, true);
                        return;
                    } else if (i == 3) {
                        fqdVar2.c(qo6.M0(2131745550, null), ayb.j(new StringBuilder(), ((t6a) dpf.d.a()).a, " FPS"), false, true);
                        return;
                    } else {
                        fqdVar2.c(qo6.M0(2131745558, null), z6a.h0(dpf.e.a()), false, false);
                        return;
                    }
                } else {
                    xod xodVar = (xod) view2;
                    if (i == 5) {
                        M0 = qo6.M0(2131745548, null);
                    } else {
                        M0 = qo6.M0(2131745551, null);
                    }
                    xodVar.setText(M0);
                    return;
                }
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        View xodVar;
        View xodVar2;
        switch (this.c) {
            case 0:
                Context context = this.d;
                if (i == 0) {
                    xodVar = new or5(context);
                } else if (i == 1) {
                    xodVar = new fqd(context);
                } else {
                    xodVar = new xod(context);
                }
                xodVar.setLayoutParams(new bp9(-1, -2));
                return new pp9(xodVar);
            default:
                Context context2 = this.d;
                if (i == 0) {
                    xodVar2 = new or5(context2);
                } else if (i == 1) {
                    xodVar2 = new lod(context2);
                } else if (i == 2) {
                    fqd fqdVar = new fqd(context2);
                    fqdVar.setCanDisable(true);
                    xodVar2 = fqdVar;
                } else {
                    xodVar2 = new xod(context2);
                }
                xodVar2.setLayoutParams(new bp9(-1, -2));
                return new pp9(xodVar2);
        }
    }
}
