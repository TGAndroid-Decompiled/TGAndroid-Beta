package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class ef5 extends qa9 {
    public final Context c;
    public final ff5 d;

    public ef5(ff5 ff5Var, Context context) {
        this.d = ff5Var;
        this.c = context;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        int b = ub9Var.b();
        ff5 ff5Var = this.d;
        if (b != ff5Var.r && b != ff5Var.n && b != ff5Var.s && b != 0) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        ff5 ff5Var = this.d;
        if (ff5Var.e) {
            return 0;
        }
        return ff5Var.x;
    }

    @Override
    public final int d(int i) {
        ff5 ff5Var = this.d;
        if (i != ff5Var.n && i != ff5Var.s && i != ff5Var.r) {
            if (i != ff5Var.w && i != ff5Var.h) {
                if (i == 0) {
                    return 2;
                }
                return 0;
            }
            return 1;
        }
        return 0;
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        String str;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        ff5 ff5Var = this.d;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    oob oobVar = (oob) view;
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = ff5Var.f;
                    if (tL_chatInviteExported != null) {
                        str = tL_chatInviteExported.link;
                    } else {
                        str = "error";
                    }
                    oobVar.a.setText(str);
                    oobVar.setWillNotDraw(true);
                    return;
                }
                return;
            }
            fpb fpbVar = (fpb) view;
            if (i == ff5Var.w) {
                fpbVar.setText("");
                return;
            } else if (i == ff5Var.h) {
                TLRPC.Chat M0 = ff5Var.getMessagesController().M0(Long.valueOf(ff5Var.d));
                if (gd2.T(M0) && !M0.megagroup) {
                    fpbVar.setText(xd6.M0(2131752350, null));
                    return;
                } else {
                    fpbVar.setText(xd6.M0(2131748657, null));
                    return;
                }
            } else {
                return;
            }
        }
        oqb oqbVar = (oqb) view;
        if (i == ff5Var.n) {
            oqbVar.b(xd6.M0(2131751719, null), true);
        } else if (i == ff5Var.s) {
            oqbVar.b(xd6.M0(2131745178, null), false);
        } else if (i == ff5Var.r) {
            oqbVar.b(xd6.M0(2131745742, null), true);
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                ?? frameLayout2 = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout2.a = textView;
                vsb.X(textView, xrb.G6, null);
                textView.setTextSize(1, 16.0f);
                int i3 = 3;
                if (xd6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                if (xd6.a0) {
                    i3 = 5;
                }
                frameLayout2.addView(textView, rwe.d(-1, -2.0f, i3 | 48, 23.0f, 10.0f, 23.0f, 10.0f));
                vsb.h(xrb.d6, null, frameLayout2);
                frameLayout = frameLayout2;
            } else {
                frameLayout = new fpb(context);
            }
        } else {
            FrameLayout oqbVar = new oqb(context);
            vsb.h(xrb.d6, null, oqbVar);
            frameLayout = oqbVar;
        }
        return new ub9(frameLayout);
    }
}
