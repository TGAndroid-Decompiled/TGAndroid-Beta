package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
public final class ag7 extends ug5 {
    public final byte S;
    public final KeyEvent.Callback T;

    public ag7(KeyEvent.Callback callback, byte b) {
        super(true);
        this.S = b;
        this.T = callback;
    }

    @Override
    public final boolean A1(View view) {
        switch (this.S) {
            case 0:
                if (!(view instanceof bf2)) {
                    return false;
                }
                return !((bf2) view).getMessageObject().T3();
            case 1:
                return false;
            default:
                if (!(view instanceof bf2)) {
                    return false;
                }
                return !((bf2) view).getMessageObject().T3();
        }
    }

    @Override
    public final void a0(bl2 bl2Var, zn9 zn9Var) {
        switch (this.S) {
            case 1:
                boolean z = g31.a;
                try {
                    super.a0(bl2Var, zn9Var);
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    cm.f3(new vf7(this, (byte) 1));
                    return;
                }
            default:
                super.a0(bl2Var, zn9Var);
                return;
        }
    }

    @Override
    public final int j(zn9 zn9Var) {
        switch (this.S) {
            case 2:
                return A0(zn9Var);
            default:
                return super.j(zn9Var);
        }
    }

    @Override
    public final int k(zn9 zn9Var) {
        switch (this.S) {
            case 2:
                return B0(zn9Var);
            default:
                return super.k(zn9Var);
        }
    }

    @Override
    public final int l(zn9 zn9Var) {
        switch (this.S) {
            case 2:
                return C0(zn9Var);
            default:
                return super.l(zn9Var);
        }
    }

    @Override
    public final boolean x0() {
        switch (this.S) {
            case 0:
                return false;
            case 1:
            default:
                return super.x0();
            case 2:
                return true;
        }
    }

    @Override
    public final boolean z1(int i) {
        mg7 d;
        byte b;
        byte b2;
        byte b3;
        byte b4 = this.S;
        KeyEvent.Callback callback = this.T;
        switch (b4) {
            case 0:
                zb8 zb8Var = (zb8) callback;
                ArrayList arrayList = zb8Var.x0;
                int size = (arrayList.size() - 1) - i;
                pg7 pg7Var = zb8Var.y0;
                if (pg7Var != null && size >= 0 && size < arrayList.size() && (d = pg7Var.d((ug7) arrayList.get(size))) != null && d.a != d.b && (b = d.c) == d.d && b != 0) {
                    int size2 = pg7Var.e.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        mg7 mg7Var = (mg7) pg7Var.e.get(i2);
                        if (mg7Var != d) {
                            byte b5 = mg7Var.c;
                            byte b6 = d.c;
                            if (b5 <= b6 && mg7Var.d >= b6) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            case 1:
                ph7 ph7Var = (ph7) callback;
                ug7 ug7Var = (ug7) ph7Var.r.f.get(i);
                pg7 c = ph7Var.c(ug7Var);
                if (c != null) {
                    ArrayList arrayList2 = c.e;
                    mg7 d2 = c.d(ug7Var);
                    if (d2.a != d2.b && (b2 = d2.c) == d2.d && b2 != 0) {
                        int size3 = arrayList2.size();
                        for (int i3 = 0; i3 < size3; i3++) {
                            mg7 mg7Var2 = (mg7) arrayList2.get(i3);
                            if (mg7Var2 != d2) {
                                byte b7 = mg7Var2.c;
                                byte b8 = d2.c;
                                if (b7 <= b8 && mg7Var2.d >= b8) {
                                    return true;
                                }
                            }
                        }
                    }
                }
                return false;
            default:
                ui7 ui7Var = (ui7) callback;
                ug7 ug7Var2 = (ug7) ui7Var.Q.get((A() - 1) - i);
                pg7 j = ui7Var.j(ug7Var2);
                if (j != null) {
                    ArrayList arrayList3 = j.e;
                    mg7 d3 = j.d(ug7Var2);
                    if (d3.a != d3.b && (b3 = d3.c) == d3.d && b3 != 0) {
                        int size4 = arrayList3.size();
                        for (int i4 = 0; i4 < size4; i4++) {
                            mg7 mg7Var3 = (mg7) arrayList3.get(i4);
                            if (mg7Var3 != d3) {
                                byte b9 = mg7Var3.c;
                                byte b10 = d3.c;
                                if (b9 <= b10 && mg7Var3.d >= b10) {
                                    return true;
                                }
                            }
                        }
                    }
                }
                return false;
        }
    }
}
