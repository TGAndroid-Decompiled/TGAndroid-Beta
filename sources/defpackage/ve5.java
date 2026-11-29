package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class ve5 extends t99 {
    public final Context c;
    public final we5 d;

    public ve5(we5 we5Var, Context context) {
        this.d = we5Var;
        this.c = context;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        int b = xa9Var.b();
        we5 we5Var = this.d;
        if (b != we5Var.r && b != we5Var.n && b != we5Var.s && b != 0) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        we5 we5Var = this.d;
        if (we5Var.e) {
            return 0;
        }
        return we5Var.x;
    }

    @Override
    public final int d(int i) {
        we5 we5Var = this.d;
        if (i != we5Var.n && i != we5Var.s && i != we5Var.r) {
            if (i != we5Var.w && i != we5Var.h) {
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
    public final void t(xa9 xa9Var, int i) {
        String str;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        we5 we5Var = this.d;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    snb snbVar = (snb) view;
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = we5Var.f;
                    if (tL_chatInviteExported != null) {
                        str = tL_chatInviteExported.link;
                    } else {
                        str = "error";
                    }
                    snbVar.a.setText(str);
                    snbVar.setWillNotDraw(true);
                    return;
                }
                return;
            }
            job jobVar = (job) view;
            if (i == we5Var.w) {
                jobVar.setText("");
                return;
            } else if (i == we5Var.h) {
                TLRPC.Chat N0 = we5Var.getMessagesController().N0(Long.valueOf(we5Var.d));
                if (de2.T(N0) && !N0.megagroup) {
                    jobVar.setText(nd6.M0(2131752326, null));
                    return;
                } else {
                    jobVar.setText(nd6.M0(2131748633, null));
                    return;
                }
            } else {
                return;
            }
        }
        rpb rpbVar = (rpb) view;
        if (i == we5Var.n) {
            rpbVar.b(nd6.M0(2131751695, null), true);
        } else if (i == we5Var.s) {
            rpbVar.b(nd6.M0(2131745154, null), false);
        } else if (i == we5Var.r) {
            rpbVar.b(nd6.M0(2131745718, null), true);
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                ?? frameLayout2 = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout2.a = textView;
                asb.X(textView, brb.G6, null);
                textView.setTextSize(1, 16.0f);
                int i3 = 3;
                if (nd6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                if (nd6.a0) {
                    i3 = 5;
                }
                frameLayout2.addView(textView, dve.d(-1, -2.0f, i3 | 48, 23.0f, 10.0f, 23.0f, 10.0f));
                asb.h(brb.d6, null, frameLayout2);
                frameLayout = frameLayout2;
            } else {
                frameLayout = new job(context);
            }
        } else {
            FrameLayout rpbVar = new rpb(context);
            asb.h(brb.d6, null, rpbVar);
            frameLayout = rpbVar;
        }
        return new xa9(frameLayout);
    }
}
