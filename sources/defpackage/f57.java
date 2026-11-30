package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
public final class f57 extends s65 {
    public final byte S;
    public final KeyEvent.Callback T;

    public f57(KeyEvent.Callback callback, byte b) {
        super(true);
        this.S = b;
        this.T = callback;
    }

    @Override
    public final boolean A1(View view) {
        switch (this.S) {
            case 0:
                if (!(view instanceof ec2)) {
                    return false;
                }
                return !((ec2) view).getMessageObject().O3();
            case 1:
                return false;
            default:
                if (!(view instanceof ec2)) {
                    return false;
                }
                return !((ec2) view).getMessageObject().O3();
        }
    }

    @Override
    public final void a0(wh2 wh2Var, ka9 ka9Var) {
        switch (this.S) {
            case 1:
                boolean z = g11.a;
                try {
                    super.a0(wh2Var, ka9Var);
                    return;
                } catch (Exception e) {
                    yc4.g(e, true);
                    gl.d3(new gb6(this, (byte) 24));
                    return;
                }
            default:
                super.a0(wh2Var, ka9Var);
                return;
        }
    }

    @Override
    public final int j(ka9 ka9Var) {
        switch (this.S) {
            case 2:
                return A0(ka9Var);
            default:
                return super.j(ka9Var);
        }
    }

    @Override
    public final int k(ka9 ka9Var) {
        switch (this.S) {
            case 2:
                return B0(ka9Var);
            default:
                return super.k(ka9Var);
        }
    }

    @Override
    public final int l(ka9 ka9Var) {
        switch (this.S) {
            case 2:
                return C0(ka9Var);
            default:
                return super.l(ka9Var);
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
        q57 d;
        byte b;
        byte b2;
        byte b3;
        byte b4 = this.S;
        KeyEvent.Callback callback = this.T;
        switch (b4) {
            case 0:
                ry7 ry7Var = (ry7) callback;
                ArrayList arrayList = ry7Var.u0;
                int size = (arrayList.size() - 1) - i;
                t57 t57Var = ry7Var.v0;
                if (t57Var != null && size >= 0 && size < arrayList.size() && (d = t57Var.d((y57) arrayList.get(size))) != null && d.a != d.b && (b = d.c) == d.d && b != 0) {
                    int size2 = t57Var.e.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        q57 q57Var = (q57) t57Var.e.get(i2);
                        if (q57Var != d) {
                            byte b5 = q57Var.c;
                            byte b6 = d.c;
                            if (b5 <= b6 && q57Var.d >= b6) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            case 1:
                t67 t67Var = (t67) callback;
                y57 y57Var = (y57) t67Var.r.f.get(i);
                t57 c = t67Var.c(y57Var);
                if (c != null) {
                    ArrayList arrayList2 = c.e;
                    q57 d2 = c.d(y57Var);
                    if (d2.a != d2.b && (b2 = d2.c) == d2.d && b2 != 0) {
                        int size3 = arrayList2.size();
                        for (int i3 = 0; i3 < size3; i3++) {
                            q57 q57Var2 = (q57) arrayList2.get(i3);
                            if (q57Var2 != d2) {
                                byte b7 = q57Var2.c;
                                byte b8 = d2.c;
                                if (b7 <= b8 && q57Var2.d >= b8) {
                                    return true;
                                }
                            }
                        }
                    }
                }
                return false;
            default:
                x77 x77Var = (x77) callback;
                y57 y57Var2 = (y57) x77Var.N.get((A() - 1) - i);
                t57 j = x77Var.j(y57Var2);
                if (j != null) {
                    ArrayList arrayList3 = j.e;
                    q57 d3 = j.d(y57Var2);
                    if (d3.a != d3.b && (b3 = d3.c) == d3.d && b3 != 0) {
                        int size4 = arrayList3.size();
                        for (int i4 = 0; i4 < size4; i4++) {
                            q57 q57Var3 = (q57) arrayList3.get(i4);
                            if (q57Var3 != d3) {
                                byte b9 = q57Var3.c;
                                byte b10 = d3.c;
                                if (b9 <= b10 && q57Var3.d >= b10) {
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
