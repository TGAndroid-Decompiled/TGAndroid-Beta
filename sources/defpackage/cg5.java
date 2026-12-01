package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class cg5 extends sb9 {
    public final Context c;
    public final dg5 d;

    public cg5(dg5 dg5Var, Context context) {
        this.d = dg5Var;
        this.c = context;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        int b = yc9Var.b();
        dg5 dg5Var = this.d;
        if (b != dg5Var.r && b != dg5Var.n && b != dg5Var.s && b != 0) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        dg5 dg5Var = this.d;
        if (dg5Var.e) {
            return 0;
        }
        return dg5Var.x;
    }

    @Override
    public final int d(int i) {
        dg5 dg5Var = this.d;
        if (i != dg5Var.n && i != dg5Var.s && i != dg5Var.r) {
            if (i != dg5Var.w && i != dg5Var.h) {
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
    public final void t(yc9 yc9Var, int i) {
        String str;
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        dg5 dg5Var = this.d;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    upb upbVar = (upb) view;
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = dg5Var.f;
                    if (tL_chatInviteExported != null) {
                        str = tL_chatInviteExported.link;
                    } else {
                        str = "error";
                    }
                    upbVar.a.setText(str);
                    upbVar.setWillNotDraw(true);
                    return;
                }
                return;
            }
            lqb lqbVar = (lqb) view;
            if (i == dg5Var.w) {
                lqbVar.setText("");
                return;
            } else if (i == dg5Var.h) {
                TLRPC.Chat M0 = dg5Var.getMessagesController().M0(Long.valueOf(dg5Var.d));
                if (ae2.T(M0) && !M0.megagroup) {
                    lqbVar.setText(ve6.M0(2131752350, null));
                    return;
                } else {
                    lqbVar.setText(ve6.M0(2131748657, null));
                    return;
                }
            } else {
                return;
            }
        }
        trb trbVar = (trb) view;
        if (i == dg5Var.n) {
            trbVar.b(ve6.M0(2131751719, null), true);
        } else if (i == dg5Var.s) {
            trbVar.b(ve6.M0(2131745178, null), false);
        } else if (i == dg5Var.r) {
            trbVar.b(ve6.M0(2131745742, null), true);
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                ?? frameLayout2 = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout2.a = textView;
                aub.X(textView, ctb.G6, null);
                textView.setTextSize(1, 16.0f);
                int i3 = 3;
                if (ve6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                if (ve6.a0) {
                    i3 = 5;
                }
                frameLayout2.addView(textView, uxe.d(-1, -2.0f, i3 | 48, 23.0f, 10.0f, 23.0f, 10.0f));
                aub.h(ctb.d6, null, frameLayout2);
                frameLayout = frameLayout2;
            } else {
                frameLayout = new lqb(context);
            }
        } else {
            FrameLayout trbVar = new trb(context);
            aub.h(ctb.d6, null, trbVar);
            frameLayout = trbVar;
        }
        return new yc9(frameLayout);
    }
}
