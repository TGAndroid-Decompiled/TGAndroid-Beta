package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.UsersSelectActivity;
public final class o7f extends se9 {
    public final Context c;
    public final v3a f;
    public Runnable h;
    public boolean n;
    public final int s;
    public final UsersSelectActivity w;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public final ArrayList r = new ArrayList();

    public o7f(UsersSelectActivity usersSelectActivity, Context context) {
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
            yxb yxbVar = (yxb) arrayList.get(i);
            if (!fj3.B(yxbVar.id)) {
                if (fj3.D(yxbVar.id)) {
                    qzc b22 = usersSelectActivity.getMessagesController().b2(Long.valueOf(yxbVar.id));
                    if (b22 != null && ((usersSelectActivity.K || !n6f.D(b22)) && (!b22.bot || z))) {
                        this.r.add(b22);
                        if (n6f.D(b22)) {
                            z3 = true;
                        }
                    }
                } else {
                    tub O0 = usersSelectActivity.getMessagesController().O0(Long.valueOf(-yxbVar.id));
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
        v3a v3aVar = new v3a(false);
        this.f = v3aVar;
        v3aVar.p = false;
        v3aVar.a = new uce(this, (byte) 19);
    }

    @Override
    public final void A(kg9 kg9Var) {
        View view = kg9Var.a;
        if (view instanceof qj5) {
            ((qj5) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        if (kg9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(kf9 kf9Var, float f, int[] iArr) {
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
        is3 is3Var = Utilities.g;
        n7f n7fVar = new n7f(this, str, z2, z, (byte) 0);
        this.h = n7fVar;
        is3Var.c(n7fVar, 300L);
    }

    @Override
    public final int b() {
        if (this.n) {
            int size = this.d.size();
            v3a v3aVar = this.f;
            return v3aVar.e.size() + v3aVar.d.size() + size;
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
    public final void t(defpackage.kg9 r19, int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o7f.t(kg9, int):void");
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        View qj5Var;
        Context context = this.c;
        if (i != 1) {
            qj5Var = new id5(context, null);
        } else {
            qj5Var = new qj5(context, 1, 0, true);
        }
        return new kg9(qj5Var);
    }
}
