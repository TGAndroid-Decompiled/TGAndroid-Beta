package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class ae5 extends k99 {
    public final Context c;
    public final be5 d;

    public ae5(be5 be5Var, Context context) {
        this.d = be5Var;
        this.c = context;
    }

    @Override
    public final boolean D(na9 na9Var) {
        int b = na9Var.b();
        be5 be5Var = this.d;
        if (b != be5Var.r && b != be5Var.n && b != be5Var.s && b != 0) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        be5 be5Var = this.d;
        if (be5Var.e) {
            return 0;
        }
        return be5Var.x;
    }

    @Override
    public final int d(int i) {
        be5 be5Var = this.d;
        if (i != be5Var.n && i != be5Var.s && i != be5Var.r) {
            if (i != be5Var.w && i != be5Var.h) {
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
    public final void t(na9 na9Var, int i) {
        String str;
        int i2 = na9Var.f;
        View view = na9Var.a;
        be5 be5Var = this.d;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    gnb gnbVar = (gnb) view;
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = be5Var.f;
                    if (tL_chatInviteExported != null) {
                        str = tL_chatInviteExported.link;
                    } else {
                        str = "error";
                    }
                    gnbVar.a.setText(str);
                    gnbVar.setWillNotDraw(true);
                    return;
                }
                return;
            }
            xnb xnbVar = (xnb) view;
            if (i == be5Var.w) {
                xnbVar.setText("");
                return;
            } else if (i == be5Var.h) {
                TLRPC.Chat M0 = be5Var.getMessagesController().M0(Long.valueOf(be5Var.d));
                if (fd2.T(M0) && !M0.megagroup) {
                    xnbVar.setText(sc6.M0(2131752350, null));
                    return;
                } else {
                    xnbVar.setText(sc6.M0(2131748657, null));
                    return;
                }
            } else {
                return;
            }
        }
        gpb gpbVar = (gpb) view;
        if (i == be5Var.n) {
            gpbVar.b(sc6.M0(2131751719, null), true);
        } else if (i == be5Var.s) {
            gpbVar.b(sc6.M0(2131745178, null), false);
        } else if (i == be5Var.r) {
            gpbVar.b(sc6.M0(2131745742, null), true);
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                ?? frameLayout2 = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout2.a = textView;
                nrb.X(textView, pqb.G6, null);
                textView.setTextSize(1, 16.0f);
                int i3 = 3;
                if (sc6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                if (sc6.a0) {
                    i3 = 5;
                }
                frameLayout2.addView(textView, que.d(-1, -2.0f, i3 | 48, 23.0f, 10.0f, 23.0f, 10.0f));
                nrb.h(pqb.d6, null, frameLayout2);
                frameLayout = frameLayout2;
            } else {
                frameLayout = new xnb(context);
            }
        } else {
            FrameLayout gpbVar = new gpb(context);
            nrb.h(pqb.d6, null, gpbVar);
            frameLayout = gpbVar;
        }
        return new na9(frameLayout);
    }
}
