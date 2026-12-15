package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class kj5 extends cg9 {
    public final Context c;
    public final lj5 d;

    public kj5(lj5 lj5Var, Context context) {
        this.d = lj5Var;
        this.c = context;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        int b = eh9Var.b();
        lj5 lj5Var = this.d;
        if (b != lj5Var.r && b != lj5Var.n && b != lj5Var.s && b != 0) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        lj5 lj5Var = this.d;
        if (lj5Var.e) {
            return 0;
        }
        return lj5Var.x;
    }

    @Override
    public final int d(int i) {
        lj5 lj5Var = this.d;
        if (i != lj5Var.n && i != lj5Var.s && i != lj5Var.r) {
            if (i != lj5Var.w && i != lj5Var.h) {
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
    public final void t(eh9 eh9Var, int i) {
        String str;
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        lj5 lj5Var = this.d;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    vub vubVar = (vub) view;
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = lj5Var.f;
                    if (tL_chatInviteExported != null) {
                        str = tL_chatInviteExported.link;
                    } else {
                        str = "error";
                    }
                    vubVar.a.setText(str);
                    vubVar.setWillNotDraw(true);
                    return;
                }
                return;
            }
            mvb mvbVar = (mvb) view;
            if (i == lj5Var.w) {
                mvbVar.setText("");
                return;
            } else if (i == lj5Var.h) {
                TLRPC.Chat M0 = lj5Var.getMessagesController().M0(Long.valueOf(lj5Var.d));
                if (bf2.T(M0) && !M0.megagroup) {
                    mvbVar.setText(hi6.M0(2131752352, null));
                    return;
                } else {
                    mvbVar.setText(hi6.M0(2131748629, null));
                    return;
                }
            } else {
                return;
            }
        }
        uwb uwbVar = (uwb) view;
        if (i == lj5Var.n) {
            uwbVar.b(hi6.M0(2131751721, null), true);
        } else if (i == lj5Var.s) {
            uwbVar.b(hi6.M0(2131745092, null), false);
        } else if (i == lj5Var.r) {
            uwbVar.b(hi6.M0(2131745662, null), true);
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                ?? frameLayout2 = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout2.a = textView;
                ezb.X(textView, cyb.A6, null);
                textView.setTextSize(1, 16.0f);
                int i3 = 3;
                if (hi6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                if (hi6.a0) {
                    i3 = 5;
                }
                frameLayout2.addView(textView, h3f.d(-1, -2.0f, i3 | 48, 23.0f, 10.0f, 23.0f, 10.0f));
                ezb.h(cyb.X5, null, frameLayout2);
                frameLayout = frameLayout2;
            } else {
                frameLayout = new mvb(context);
            }
        } else {
            FrameLayout uwbVar = new uwb(context);
            ezb.h(cyb.X5, null, uwbVar);
            frameLayout = uwbVar;
        }
        return new eh9(frameLayout);
    }
}
