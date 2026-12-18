package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;
public final class pn5 implements View.OnKeyListener {
    public final byte a;
    public boolean b;
    public final e c;

    public pn5(e eVar, byte b) {
        this.a = b;
        this.c = eVar;
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        byte b = this.a;
        e eVar = this.c;
        boolean z = true;
        switch (b) {
            case 0:
                xn5 xn5Var = (xn5) eVar;
                if (i == 67) {
                    if (keyEvent.getAction() == 0) {
                        if (xn5Var.f.r.length() != 0) {
                            z = false;
                        }
                        this.b = z;
                    } else if (keyEvent.getAction() == 1 && this.b && !xn5Var.e0.isEmpty()) {
                        xn5Var.h.c((eo5) y40.g(1, xn5Var.e0));
                        xn5Var.F0();
                        xn5Var.t0();
                        return true;
                    }
                }
                return false;
            default:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) eVar;
                ArrayList arrayList = usersSelectActivity.T;
                if (i == 67) {
                    if (keyEvent.getAction() == 0) {
                        if (usersSelectActivity.c.length() != 0) {
                            z = false;
                        }
                        this.b = z;
                    } else if (keyEvent.getAction() == 1 && this.b && !arrayList.isEmpty()) {
                        eo5 eo5Var = (eo5) y40.g(1, arrayList);
                        usersSelectActivity.b.b(eo5Var);
                        if (usersSelectActivity.y == 2) {
                            if (eo5Var.getUid() == -9223372036854775800L) {
                                usersSelectActivity.O &= -2;
                            } else if (eo5Var.getUid() == -9223372036854775799L) {
                                usersSelectActivity.O &= -3;
                            } else if (eo5Var.getUid() == Long.MIN_VALUE) {
                                usersSelectActivity.O &= -5;
                            } else if (eo5Var.getUid() == -9223372036854775807L) {
                                usersSelectActivity.O &= -9;
                            }
                        } else if (eo5Var.getUid() == Long.MIN_VALUE) {
                            int i2 = usersSelectActivity.O;
                            int i3 = ep7.z5;
                            usersSelectActivity.O = i2 & (-2);
                        } else if (eo5Var.getUid() == -9223372036854775807L) {
                            int i4 = usersSelectActivity.O;
                            int i5 = ep7.z5;
                            usersSelectActivity.O = i4 & (-3);
                        } else if (eo5Var.getUid() == -9223372036854775806L) {
                            int i6 = usersSelectActivity.O;
                            int i7 = ep7.z5;
                            usersSelectActivity.O = i6 & (-5);
                        } else if (eo5Var.getUid() == -9223372036854775805L) {
                            int i8 = usersSelectActivity.O;
                            int i9 = ep7.z5;
                            usersSelectActivity.O = i8 & (-9);
                        } else if (eo5Var.getUid() == -9223372036854775804L) {
                            int i10 = usersSelectActivity.O;
                            int i11 = ep7.z5;
                            usersSelectActivity.O = i10 & (-17);
                        } else if (eo5Var.getUid() == -9223372036854775803L) {
                            int i12 = usersSelectActivity.O;
                            int i13 = ep7.z5;
                            usersSelectActivity.O = i12 & (-33);
                        } else if (eo5Var.getUid() == -9223372036854775802L) {
                            int i14 = usersSelectActivity.O;
                            int i15 = ep7.z5;
                            usersSelectActivity.O = i14 & (-65);
                        } else if (eo5Var.getUid() == -9223372036854775801L) {
                            int i16 = usersSelectActivity.O;
                            int i17 = ep7.z5;
                            usersSelectActivity.O = i16 & (-129);
                        }
                        usersSelectActivity.k0();
                        usersSelectActivity.h0();
                        return true;
                    }
                }
                return false;
        }
    }
}
