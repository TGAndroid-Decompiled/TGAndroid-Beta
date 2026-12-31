package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class ea2 extends a06 {
    public final Object H;
    public final byte x;
    public final Object y;

    public ea2(Object obj, Context context, iqb iqbVar, Object obj2, byte b) {
        super(context, iqbVar);
        this.x = b;
        this.H = obj;
        this.y = obj2;
    }

    @Override
    public final boolean a(final boolean z, yz5 yz5Var) {
        lqb lqbVar;
        int i;
        String str;
        wue wueVar;
        byte b = this.x;
        Object obj = this.y;
        Object obj2 = this.H;
        switch (b) {
            case 0:
                ga2 ga2Var = (ga2) obj2;
                if (!ga2Var.Z || (lqbVar = ga2Var.c0) == null || (i = lqbVar.invitesCount) == 0) {
                    return true;
                }
                if (ga2Var.e0) {
                    if (z) {
                        str = "ApproveNewMembersEnableForLinksChannel";
                    } else {
                        str = "ApproveNewMembersDisableForLinksChannel";
                    }
                } else if (z) {
                    str = "ApproveNewMembersEnableForLinks";
                } else {
                    str = "ApproveNewMembersDisableForLinks";
                }
                wueVar = ((e) ga2Var).resourceProvider;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, (Context) obj);
                String M0 = rf6.M0(2131754157, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = pm.X2(rf6.G(i, str, new Object[0]));
                alertDialog$Builder.j(rf6.M0(2131754159, null), new te(this) {
                    public final ea2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void q(bf bfVar2, int i2) {
                        byte b2 = r3;
                        boolean z2 = z;
                        ea2 ea2Var = this.b;
                        switch (b2) {
                            case 0:
                                ea2Var.setJoinRequest(z2);
                                ((ga2) ea2Var.H).a0 = true;
                                return;
                            default:
                                ea2Var.setJoinRequest(z2);
                                ((ga2) ea2Var.H).a0 = false;
                                return;
                        }
                    }
                });
                alertDialog$Builder.g(rf6.M0(2131754158, null), new te(this) {
                    public final ea2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void q(bf bfVar2, int i2) {
                        byte b2 = r3;
                        boolean z2 = z;
                        ea2 ea2Var = this.b;
                        switch (b2) {
                            case 0:
                                ea2Var.setJoinRequest(z2);
                                ((ga2) ea2Var.H).a0 = true;
                                return;
                            default:
                                ea2Var.setJoinRequest(z2);
                                ((ga2) ea2Var.H).a0 = false;
                                return;
                        }
                    }
                });
                ga2Var.showDialog(bfVar);
                return false;
            default:
                wa2 wa2Var = (wa2) ((st) obj2).e;
                if (wa2Var.T) {
                    return false;
                }
                wa2Var.T = true;
                e(new sa2(this, yz5Var, (byte) 3), new gi(this, (iqb) obj, z, (Runnable) yz5Var, (byte) 11));
                return true;
        }
    }

    @Override
    public final boolean b(boolean z, zz5 zz5Var) {
        switch (this.x) {
            case 1:
                wa2 wa2Var = (wa2) ((st) this.H).e;
                if (wa2Var.S) {
                    return false;
                }
                wa2Var.S = true;
                e(new sa2(this, zz5Var, (byte) 3), new gi(this, (iqb) this.y, z, (Runnable) zz5Var, (byte) 10));
                return true;
            default:
                return super.b(z, zz5Var);
        }
    }

    public final void e(sa2 sa2Var, Runnable runnable) {
        wa2 wa2Var = (wa2) ((st) this.H).e;
        if (!gd2.T(wa2Var.f)) {
            wa2Var.getMessagesController().R(wa2Var.getParentActivity(), ((iqb) this.y).id, wa2Var, new y72(this, runnable, (byte) 4), sa2Var);
        } else {
            runnable.run();
        }
    }
}
