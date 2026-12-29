package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.UsersSelectActivity;
public final class gbf extends kg9 {
    public final Context c;
    public final q5a f;
    public Runnable h;
    public boolean n;
    public final int s;
    public final UsersSelectActivity w;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public final ArrayList r = new ArrayList();

    public gbf(UsersSelectActivity usersSelectActivity, Context context) {
        boolean z;
        boolean z2;
        this.w = usersSelectActivity;
        this.c = context;
        if (usersSelectActivity.J) {
            this.s = 0;
        } else {
            byte b = usersSelectActivity.y;
            if (b == 2) {
                this.s = (!usersSelectActivity.M ? 1 : 0) + 5;
            } else if (b == 0) {
                if (usersSelectActivity.N) {
                    this.s = 7;
                } else {
                    this.s = 5;
                }
            } else {
                this.s = 0;
            }
        }
        byte b2 = usersSelectActivity.y;
        if (b2 == 2 && !usersSelectActivity.L) {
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
            g0c g0cVar = (g0c) arrayList.get(i);
            if (!gj3.B(g0cVar.id)) {
                if (gj3.D(g0cVar.id)) {
                    k2d b22 = usersSelectActivity.getMessagesController().b2(Long.valueOf(g0cVar.id));
                    if (b22 != null && ((usersSelectActivity.K || !faf.D(b22)) && (!b22.bot || z))) {
                        this.r.add(b22);
                        if (faf.D(b22)) {
                            z3 = true;
                        }
                    }
                } else {
                    bxb O0 = usersSelectActivity.getMessagesController().O0(Long.valueOf(-g0cVar.id));
                    if (z2 && O0 != null) {
                        this.r.add(O0);
                    }
                }
            }
            i++;
            z3 = z3;
        }
        if (!z3 && usersSelectActivity.K) {
            this.r.add(0, usersSelectActivity.getMessagesController().b2(Long.valueOf(usersSelectActivity.getUserConfig().n)));
        }
        q5a q5aVar = new q5a(false);
        this.f = q5aVar;
        q5aVar.p = false;
        q5aVar.a = new tlb(this, (byte) 24);
    }

    @Override
    public final void A(ci9 ci9Var) {
        View view = ci9Var.a;
        if (view instanceof sj5) {
            ((sj5) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        if (ci9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(ch9 ch9Var, float f, int[] iArr) {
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
        if (b == 2 && !usersSelectActivity.L) {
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
        js3 js3Var = Utilities.g;
        fbf fbfVar = new fbf(this, str, z2, z, (byte) 0);
        this.h = fbfVar;
        js3Var.c(fbfVar, 300L);
    }

    @Override
    public final int b() {
        if (this.n) {
            int size = this.d.size();
            q5a q5aVar = this.f;
            return q5aVar.e.size() + q5aVar.d.size() + size;
        }
        UsersSelectActivity usersSelectActivity = this.w;
        int i = 0;
        if (!usersSelectActivity.J) {
            byte b = usersSelectActivity.y;
            if (b == 2) {
                i = (!usersSelectActivity.M ? 1 : 0) + 3;
            } else if (b == 0) {
                i = usersSelectActivity.N ? 7 : 5;
            }
        }
        return this.r.size() + i;
    }

    @Override
    public final int d(int i) {
        byte b;
        if (!this.n) {
            UsersSelectActivity usersSelectActivity = this.w;
            if (!usersSelectActivity.J ? !((b = usersSelectActivity.y) != 2 ? b != 0 || (!usersSelectActivity.N ? !(i == 0 || i == 4) : !(i == 0 || i == 6)) : i != 0 && i != (!usersSelectActivity.M ? 1 : 0) + 4) : i == 0) {
                return 2;
            }
        }
        return 1;
    }

    @Override
    public final void t(defpackage.ci9 r19, int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gbf.t(ci9, int):void");
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        View sj5Var;
        Context context = this.c;
        if (i != 1) {
            sj5Var = new kd5(context, null);
        } else {
            sj5Var = new sj5(context, 1, 0, true);
        }
        return new ci9(sj5Var);
    }
}
