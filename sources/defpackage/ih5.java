package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ih5 extends lc9 {
    public final Context c;
    public final mh5 d;

    public ih5(mh5 mh5Var, Context context) {
        this.d = mh5Var;
        this.c = context;
    }

    @Override
    public final void A(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof ln6) {
            ((ln6) view).a();
        }
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        View view = pd9Var.a;
        if (!(view instanceof ln6) || !this.d.V1.contains(Long.valueOf(((ln6) view).getUserId()))) {
            int i = pd9Var.f;
            if (i == 0 || i == 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.h2;
    }

    @Override
    public final int d(int i) {
        mh5 mh5Var = this.d;
        if (i < mh5Var.a2 || i >= mh5Var.b2) {
            if (i < mh5Var.d2 || i >= mh5Var.e2) {
                if (i == mh5Var.Y1) {
                    return 1;
                }
                if (i != mh5Var.f2 && i != mh5Var.c2) {
                    if (i == 0) {
                        return 3;
                    }
                    if (i == mh5Var.Z1) {
                        return 4;
                    }
                    if (i == mh5Var.g2) {
                        return 5;
                    }
                    return 0;
                }
                return 2;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        TLObject tLObject;
        int i2;
        long j;
        mh5 mh5Var = this.d;
        ArrayList arrayList = mh5Var.N1;
        int i3 = pd9Var.f;
        View view = pd9Var.a;
        boolean z = false;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    h95 h95Var = (h95) view;
                    if (i == mh5Var.f2) {
                        h95Var.setText(pf6.M0(2131752298, null));
                        return;
                    } else if (i == mh5Var.c2) {
                        if (mh5Var.X1) {
                            h95Var.setText(pf6.M0(2131742369, null));
                            return;
                        } else {
                            h95Var.setText(pf6.M0(2131749202, null));
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            }
            in6 in6Var = (in6) view;
            if (i == mh5Var.Y1) {
                if ((!mh5Var.S1 || mh5Var.T1) && mh5Var.f2 == -1 && !arrayList.isEmpty()) {
                    z = true;
                }
                in6Var.b(2131232211, 7, pf6.M0(2131743028, null), z);
                return;
            }
            return;
        }
        ln6 ln6Var = (ln6) view;
        ln6Var.setTag(Integer.valueOf(i));
        int i4 = mh5Var.a2;
        if (i >= i4 && i < mh5Var.b2) {
            tLObject = (TLObject) arrayList.get(i - i4);
        } else {
            int i5 = mh5Var.d2;
            if (i >= i5 && i < mh5Var.e2) {
                tLObject = (TLObject) mh5Var.O1.get(i - i5);
            } else {
                tLObject = null;
            }
        }
        if (i < mh5Var.a2 || i >= (i2 = mh5Var.b2)) {
            i2 = mh5Var.e2;
        }
        if (tLObject instanceof TLRPC.TL_contact) {
            j = ((TLRPC.TL_contact) tLObject).user_id;
        } else if (tLObject instanceof TLRPC.User) {
            j = ((TLRPC.User) tLObject).id;
        } else if (tLObject instanceof TLRPC.ChannelParticipant) {
            j = t87.B1(((TLRPC.ChannelParticipant) tLObject).peer);
        } else {
            j = ((TLRPC.ChatParticipant) tLObject).user_id;
        }
        TLRPC.User X1 = zg7.s1(mh5Var.a).X1(Long.valueOf(j));
        if (X1 != null) {
            ln6Var.setCustomImageVisible(mh5Var.V1.contains(Long.valueOf(X1.id)));
            if (i != i2 - 1) {
                z = true;
            }
            ln6Var.c(X1, null, null, z);
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        ln6 ln6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 5) {
                            ln6Var = new View(context);
                        } else {
                            ?? ln4Var = new ln4(context, null);
                            ln4Var.setViewType(6);
                            ln4Var.setIsSingleCell(true);
                            ln4Var.e(xtb.Wg, xtb.Ih, xtb.ah);
                            ln6Var = ln4Var;
                        }
                    } else {
                        ?? view = new View(context);
                        view.setLayoutParams(new bd9(-1, ol.M(56.0f)));
                        ln6Var = view;
                    }
                } else {
                    ?? h95Var = new h95(context, null);
                    vub.h(xtb.ah, null, h95Var);
                    h95Var.setTextColor(xtb.Hh);
                    ln6Var = h95Var;
                }
            } else {
                ?? in6Var = new in6(context);
                int i2 = xtb.gh;
                in6Var.a(i2, i2);
                in6Var.setDividerColor(xtb.Xg);
                ln6Var = in6Var;
            }
        } else {
            ln6 ln6Var2 = new ln6(this.c, 6, 2, false, null);
            ln6Var2.setCustomRightImage(2131232200);
            ln6Var2.setNameColor(xtb.w0(null, xtb.eh, false));
            int w0 = xtb.w0(null, xtb.ch, false);
            int w02 = xtb.w0(null, xtb.gh, false);
            ln6Var2.P = true;
            ln6Var2.I = w0;
            ln6Var2.J = w02;
            ln6Var2.setDividerColor(xtb.Xg);
            ln6Var = ln6Var2;
        }
        return new pd9(ln6Var);
    }
}
