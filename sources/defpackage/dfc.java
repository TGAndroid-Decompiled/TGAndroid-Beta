package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.UsersSelectActivity;
public final class dfc extends c99 {
    public final Context c;
    public final ky9 f;
    public Runnable h;
    public boolean n;
    public final int s;
    public final UsersSelectActivity w;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public final ArrayList r = new ArrayList();

    public dfc(UsersSelectActivity usersSelectActivity, Context context) {
        boolean z;
        boolean z2;
        this.w = usersSelectActivity;
        this.c = context;
        if (usersSelectActivity.G) {
            this.s = 0;
        } else {
            byte b = usersSelectActivity.y;
            if (b == 2) {
                this.s = (!usersSelectActivity.J ? 1 : 0) + 5;
            } else if (b == 0) {
                if (usersSelectActivity.K) {
                    this.s = 7;
                } else {
                    this.s = 5;
                }
            } else {
                this.s = 0;
            }
        }
        byte b2 = usersSelectActivity.y;
        if (b2 == 2 && !usersSelectActivity.I) {
            z = false;
        } else {
            z = true;
        }
        if (b2 != 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        ArrayList arrayList = usersSelectActivity.getMessagesController().y;
        int size = arrayList.size();
        int i = 0;
        boolean z3 = false;
        while (i < size) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
            if (!fh3.B(dialog.id)) {
                if (fh3.D(dialog.id)) {
                    TLRPC.User Y1 = usersSelectActivity.getMessagesController().Y1(Long.valueOf(dialog.id));
                    if (Y1 != null && ((usersSelectActivity.H || !nec.D(Y1)) && (!Y1.bot || z))) {
                        this.r.add(Y1);
                        if (nec.D(Y1)) {
                            z3 = true;
                        }
                    }
                } else {
                    TLRPC.Chat N0 = usersSelectActivity.getMessagesController().N0(Long.valueOf(-dialog.id));
                    if (z2 && N0 != null) {
                        this.r.add(N0);
                    }
                }
            }
            i++;
            z3 = z3;
        }
        if (!z3 && usersSelectActivity.H) {
            this.r.add(0, usersSelectActivity.getMessagesController().Y1(Long.valueOf(usersSelectActivity.getUserConfig().n)));
        }
        ky9 ky9Var = new ky9(false);
        this.f = ky9Var;
        ky9Var.p = false;
        ky9Var.a = new lrb(this, (byte) 10);
    }

    @Override
    public final void A(xa9 xa9Var) {
        View view = xa9Var.a;
        if (view instanceof ue5) {
            ((ue5) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        if (xa9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(u99 u99Var, float f, int[] iArr) {
        iArr[0] = (int) (b() * f);
        iArr[1] = 0;
    }

    public final void L(String str) {
        boolean z;
        boolean z2;
        if (this.h != null) {
            Utilities.g.a(this.h);
            this.h = null;
        }
        UsersSelectActivity usersSelectActivity = this.w;
        byte b = usersSelectActivity.y;
        if (b == 2 && !usersSelectActivity.I) {
            z = false;
        } else {
            z = true;
        }
        if (b != 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            this.f.f(null, null);
            this.f.g(null, true, false, false, false, 0L, false, 0, 0);
            f();
            return;
        }
        aq3 aq3Var = Utilities.g;
        cfc cfcVar = new cfc(this, str, z2, z, (byte) 0);
        this.h = cfcVar;
        aq3Var.d(cfcVar, 300L);
    }

    @Override
    public final int b() {
        if (this.n) {
            int size = this.d.size();
            ky9 ky9Var = this.f;
            return ky9Var.e.size() + ky9Var.d.size() + size;
        }
        UsersSelectActivity usersSelectActivity = this.w;
        int i = 0;
        if (!usersSelectActivity.G) {
            byte b = usersSelectActivity.y;
            if (b == 2) {
                i = (!usersSelectActivity.J ? 1 : 0) + 3;
            } else if (b == 0) {
                i = usersSelectActivity.K ? 7 : 5;
            }
        }
        return this.r.size() + i;
    }

    @Override
    public final int d(int i) {
        byte b;
        if (!this.n) {
            UsersSelectActivity usersSelectActivity = this.w;
            if (!usersSelectActivity.G ? !((b = usersSelectActivity.y) != 2 ? b != 0 || (!usersSelectActivity.K ? !(i == 0 || i == 4) : !(i == 0 || i == 6)) : i != 0 && i != (!usersSelectActivity.J ? 1 : 0) + 4) : i == 0) {
                return 2;
            }
        }
        return 1;
    }

    @Override
    public final void t(defpackage.xa9 r19, int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dfc.t(xa9, int):void");
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        View ue5Var;
        Context context = this.c;
        if (i != 1) {
            ue5Var = new h75(context, null);
        } else {
            ue5Var = new ue5(context, 1, 0, true);
        }
        return new xa9(ue5Var);
    }
}
