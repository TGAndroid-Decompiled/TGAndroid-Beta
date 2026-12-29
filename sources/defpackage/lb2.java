package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class lb2 extends l36 {
    public final Object H;
    public final byte x;
    public final Object y;

    public lb2(Object obj, Context context, bxb bxbVar, Object obj2, byte b) {
        super(context, bxbVar);
        this.x = b;
        this.H = obj;
        this.y = obj2;
    }

    @Override
    public final boolean a(final boolean z, j36 j36Var) {
        dxb dxbVar;
        int i;
        String str;
        ule uleVar;
        byte b = this.x;
        Object obj = this.y;
        Object obj2 = this.H;
        switch (b) {
            case 0:
                ob2 ob2Var = (ob2) obj2;
                if (!ob2Var.Z || (dxbVar = ob2Var.c0) == null || (i = dxbVar.invitesCount) == 0) {
                    return true;
                }
                if (ob2Var.e0) {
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
                uleVar = ((e) ob2Var).resourceProvider;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, (Context) obj);
                String M0 = fj6.M0(2131754157, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = nm.X2(fj6.G(i, str, new Object[0]));
                alertDialog$Builder.j(fj6.M0(2131754159, null), new re(this) {
                    public final lb2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void u(ze zeVar2, int i2) {
                        byte b2 = r3;
                        boolean z2 = z;
                        lb2 lb2Var = this.b;
                        switch (b2) {
                            case 0:
                                lb2Var.setJoinRequest(z2);
                                ((ob2) lb2Var.H).a0 = true;
                                return;
                            default:
                                lb2Var.setJoinRequest(z2);
                                ((ob2) lb2Var.H).a0 = false;
                                return;
                        }
                    }
                });
                alertDialog$Builder.g(fj6.M0(2131754158, null), new re(this) {
                    public final lb2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void u(ze zeVar2, int i2) {
                        byte b2 = r3;
                        boolean z2 = z;
                        lb2 lb2Var = this.b;
                        switch (b2) {
                            case 0:
                                lb2Var.setJoinRequest(z2);
                                ((ob2) lb2Var.H).a0 = true;
                                return;
                            default:
                                lb2Var.setJoinRequest(z2);
                                ((ob2) lb2Var.H).a0 = false;
                                return;
                        }
                    }
                });
                ob2Var.showDialog(zeVar);
                return false;
            default:
                ec2 ec2Var = (ec2) ((n82) obj2).e;
                if (ec2Var.T) {
                    return false;
                }
                ec2Var.T = true;
                e(new ac2(this, j36Var, (byte) 3), new di(this, (bxb) obj, z, (Runnable) j36Var, (byte) 11));
                return true;
        }
    }

    @Override
    public final boolean b(boolean z, k36 k36Var) {
        switch (this.x) {
            case 1:
                ec2 ec2Var = (ec2) ((n82) this.H).e;
                if (ec2Var.S) {
                    return false;
                }
                ec2Var.S = true;
                e(new ac2(this, k36Var, (byte) 3), new di(this, (bxb) this.y, z, (Runnable) k36Var, (byte) 10));
                return true;
            default:
                return super.b(z, k36Var);
        }
    }

    public final void e(ac2 ac2Var, Runnable runnable) {
        ec2 ec2Var = (ec2) ((n82) this.H).e;
        if (!qe2.T(ec2Var.f)) {
            ec2Var.getMessagesController().R(ec2Var.getParentActivity(), ((bxb) this.y).id, ec2Var, new f92(this, runnable, (byte) 4), ac2Var);
        } else {
            runnable.run();
        }
    }
}
