package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class oi5 extends gf9 {
    public final Context c;
    public final pi5 d;

    public oi5(pi5 pi5Var, Context context) {
        this.d = pi5Var;
        this.c = context;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        int b = ig9Var.b();
        pi5 pi5Var = this.d;
        if (b != pi5Var.r && b != pi5Var.n && b != pi5Var.s && b != 0) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        pi5 pi5Var = this.d;
        if (pi5Var.e) {
            return 0;
        }
        return pi5Var.x;
    }

    @Override
    public final int d(int i) {
        pi5 pi5Var = this.d;
        if (i != pi5Var.n && i != pi5Var.s && i != pi5Var.r) {
            if (i != pi5Var.w && i != pi5Var.h) {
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
    public final void t(ig9 ig9Var, int i) {
        String str;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        pi5 pi5Var = this.d;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    ftb ftbVar = (ftb) view;
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = pi5Var.f;
                    if (tL_chatInviteExported != null) {
                        str = tL_chatInviteExported.link;
                    } else {
                        str = "error";
                    }
                    ftbVar.a.setText(str);
                    ftbVar.setWillNotDraw(true);
                    return;
                }
                return;
            }
            wtb wtbVar = (wtb) view;
            if (i == pi5Var.w) {
                wtbVar.setText("");
                return;
            } else if (i == pi5Var.h) {
                TLRPC.Chat M0 = pi5Var.getMessagesController().M0(Long.valueOf(pi5Var.d));
                if (we2.T(M0) && !M0.megagroup) {
                    wtbVar.setText(kh6.M0(2131752351, null));
                    return;
                } else {
                    wtbVar.setText(kh6.M0(2131748646, null));
                    return;
                }
            } else {
                return;
            }
        }
        evb evbVar = (evb) view;
        if (i == pi5Var.n) {
            evbVar.b(kh6.M0(2131751720, null), true);
        } else if (i == pi5Var.s) {
            evbVar.b(kh6.M0(2131745122, null), false);
        } else if (i == pi5Var.r) {
            evbVar.b(kh6.M0(2131745686, null), true);
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                ?? frameLayout2 = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout2.a = textView;
                lxb.X(textView, nwb.G6, null);
                textView.setTextSize(1, 16.0f);
                int i3 = 3;
                if (kh6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                if (kh6.a0) {
                    i3 = 5;
                }
                frameLayout2.addView(textView, k1f.d(-1, -2.0f, i3 | 48, 23.0f, 10.0f, 23.0f, 10.0f));
                lxb.h(nwb.d6, null, frameLayout2);
                frameLayout = frameLayout2;
            } else {
                frameLayout = new wtb(context);
            }
        } else {
            FrameLayout evbVar = new evb(context);
            lxb.h(nwb.d6, null, evbVar);
            frameLayout = evbVar;
        }
        return new ig9(frameLayout);
    }
}
