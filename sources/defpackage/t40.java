package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class t40 extends jf9 {
    public final byte c;
    public final Context d;

    public t40(Context context, byte b) {
        this.c = b;
        this.d = context;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        switch (this.c) {
            case 0:
                if (kg9Var.b() != 1) {
                    return false;
                }
                return true;
            default:
                int b = kg9Var.b();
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
    public final void t(kg9 kg9Var, int i) {
        int i2;
        String M0;
        String M02;
        String M03;
        switch (this.c) {
            case 0:
                int i3 = kg9Var.f;
                View view = kg9Var.a;
                if (i3 == 0) {
                    ((zl5) view).setText(ki6.M0(2131753877, null));
                    return;
                } else if (i3 == 1) {
                    rhe rheVar = (rhe) view;
                    String M04 = ki6.M0(2131753875, null);
                    if (((f50) kfg.a.a()) == f50.b) {
                        i2 = 2131753873;
                    } else {
                        i2 = 2131753874;
                    }
                    rheVar.c(M04, ki6.M0(i2, null), false, false);
                    return;
                } else {
                    ((jge) view).setText(ki6.M0(2131753876, null));
                    return;
                }
            default:
                int i4 = kg9Var.f;
                View view2 = kg9Var.a;
                if (i4 == 0) {
                    zl5 zl5Var = (zl5) view2;
                    if (i == 0) {
                        M03 = ki6.M0(2131745549, null);
                    } else {
                        M03 = ki6.M0(2131745553, null);
                    }
                    zl5Var.setText(M03);
                    return;
                } else if (i4 == 1) {
                    ((xfe) view2).f(ki6.M0(2131745552, null), kfg.f.a(), false);
                    return;
                } else if (i4 == 2) {
                    rhe rheVar2 = (rhe) view2;
                    if (i == 1) {
                        rheVar2.c(ki6.M0(2131745547, null), emb.k(new StringBuilder(), ((mx9) kfg.b.a()).a, "p"), false, true);
                        return;
                    } else if (i == 2) {
                        String M05 = ki6.M0(2131745557, null);
                        jx9 jx9Var = (jx9) kfg.c.a();
                        if (jx9Var == jx9.a) {
                            M02 = ki6.M0(2131745556, null);
                        } else if (jx9Var == jx9.b) {
                            M02 = ki6.M0(2131745554, null);
                        } else {
                            M02 = ki6.M0(2131745555, null);
                        }
                        rheVar2.c(M05, M02, false, true);
                        return;
                    } else if (i == 3) {
                        rheVar2.c(ki6.M0(2131745550, null), emb.k(new StringBuilder(), ((kx9) kfg.d.a()).a, " FPS"), false, true);
                        return;
                    } else {
                        rheVar2.c(ki6.M0(2131745558, null), px9.h0(kfg.e.a()), false, false);
                        return;
                    }
                } else {
                    jge jgeVar = (jge) view2;
                    if (i == 5) {
                        M0 = ki6.M0(2131745548, null);
                    } else {
                        M0 = ki6.M0(2131745551, null);
                    }
                    jgeVar.setText(M0);
                    return;
                }
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        View jgeVar;
        View jgeVar2;
        switch (this.c) {
            case 0:
                Context context = this.d;
                if (i == 0) {
                    jgeVar = new zl5(context);
                } else if (i == 1) {
                    jgeVar = new rhe(context);
                } else {
                    jgeVar = new jge(context);
                }
                jgeVar.setLayoutParams(new wf9(-1, -2));
                return new kg9(jgeVar);
            default:
                Context context2 = this.d;
                if (i == 0) {
                    jgeVar2 = new zl5(context2);
                } else if (i == 1) {
                    jgeVar2 = new xfe(context2);
                } else if (i == 2) {
                    rhe rheVar = new rhe(context2);
                    rheVar.setCanDisable(true);
                    jgeVar2 = rheVar;
                } else {
                    jgeVar2 = new jge(context2);
                }
                jgeVar2.setLayoutParams(new wf9(-1, -2));
                return new kg9(jgeVar2);
        }
    }
}
