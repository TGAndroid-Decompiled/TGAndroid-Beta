package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;
public final class ui5 implements View.OnKeyListener {
    public final byte a;
    public boolean b;
    public final e c;

    public ui5(e eVar, byte b) {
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
                cj5 cj5Var = (cj5) eVar;
                if (i == 67) {
                    if (keyEvent.getAction() == 0) {
                        if (cj5Var.f.r.length() != 0) {
                            z = false;
                        }
                        this.b = z;
                    } else if (keyEvent.getAction() == 1 && this.b && !cj5Var.b0.isEmpty()) {
                        cj5Var.h.c((jj5) o40.h(1, cj5Var.b0));
                        cj5Var.y0();
                        cj5Var.n0();
                        return true;
                    }
                }
                return false;
            default:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) eVar;
                ArrayList arrayList = usersSelectActivity.Q;
                if (i == 67) {
                    if (keyEvent.getAction() == 0) {
                        if (usersSelectActivity.c.length() != 0) {
                            z = false;
                        }
                        this.b = z;
                    } else if (keyEvent.getAction() == 1 && this.b && !arrayList.isEmpty()) {
                        jj5 jj5Var = (jj5) o40.h(1, arrayList);
                        usersSelectActivity.b.b(jj5Var);
                        if (usersSelectActivity.y == 2) {
                            if (jj5Var.getUid() == -9223372036854775800L) {
                                usersSelectActivity.L &= -2;
                            } else if (jj5Var.getUid() == -9223372036854775799L) {
                                usersSelectActivity.L &= -3;
                            } else if (jj5Var.getUid() == Long.MIN_VALUE) {
                                usersSelectActivity.L &= -5;
                            } else if (jj5Var.getUid() == -9223372036854775807L) {
                                usersSelectActivity.L &= -9;
                            }
                        } else if (jj5Var.getUid() == Long.MIN_VALUE) {
                            int i2 = usersSelectActivity.L;
                            int i3 = mj7.w5;
                            usersSelectActivity.L = i2 & (-2);
                        } else if (jj5Var.getUid() == -9223372036854775807L) {
                            int i4 = usersSelectActivity.L;
                            int i5 = mj7.w5;
                            usersSelectActivity.L = i4 & (-3);
                        } else if (jj5Var.getUid() == -9223372036854775806L) {
                            int i6 = usersSelectActivity.L;
                            int i7 = mj7.w5;
                            usersSelectActivity.L = i6 & (-5);
                        } else if (jj5Var.getUid() == -9223372036854775805L) {
                            int i8 = usersSelectActivity.L;
                            int i9 = mj7.w5;
                            usersSelectActivity.L = i8 & (-9);
                        } else if (jj5Var.getUid() == -9223372036854775804L) {
                            int i10 = usersSelectActivity.L;
                            int i11 = mj7.w5;
                            usersSelectActivity.L = i10 & (-17);
                        } else if (jj5Var.getUid() == -9223372036854775803L) {
                            int i12 = usersSelectActivity.L;
                            int i13 = mj7.w5;
                            usersSelectActivity.L = i12 & (-33);
                        } else if (jj5Var.getUid() == -9223372036854775802L) {
                            int i14 = usersSelectActivity.L;
                            int i15 = mj7.w5;
                            usersSelectActivity.L = i14 & (-65);
                        } else if (jj5Var.getUid() == -9223372036854775801L) {
                            int i16 = usersSelectActivity.L;
                            int i17 = mj7.w5;
                            usersSelectActivity.L = i16 & (-129);
                        }
                        usersSelectActivity.e0();
                        usersSelectActivity.b0();
                        return true;
                    }
                }
                return false;
        }
    }
}
