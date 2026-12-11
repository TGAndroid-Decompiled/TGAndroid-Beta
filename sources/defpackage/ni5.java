package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class ni5 extends xe9 {
    public final Context c;
    public final oi5 d;

    public ni5(oi5 oi5Var, Context context) {
        this.d = oi5Var;
        this.c = context;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        int b = zf9Var.b();
        oi5 oi5Var = this.d;
        if (b != oi5Var.r && b != oi5Var.n && b != oi5Var.s && b != 0) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        oi5 oi5Var = this.d;
        if (oi5Var.e) {
            return 0;
        }
        return oi5Var.x;
    }

    @Override
    public final int d(int i) {
        oi5 oi5Var = this.d;
        if (i != oi5Var.n && i != oi5Var.s && i != oi5Var.r) {
            if (i != oi5Var.w && i != oi5Var.h) {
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
    public final void t(zf9 zf9Var, int i) {
        String str;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        oi5 oi5Var = this.d;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    atb atbVar = (atb) view;
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = oi5Var.f;
                    if (tL_chatInviteExported != null) {
                        str = tL_chatInviteExported.link;
                    } else {
                        str = "error";
                    }
                    atbVar.a.setText(str);
                    atbVar.setWillNotDraw(true);
                    return;
                }
                return;
            }
            rtb rtbVar = (rtb) view;
            if (i == oi5Var.w) {
                rtbVar.setText("");
                return;
            } else if (i == oi5Var.h) {
                TLRPC.Chat M0 = oi5Var.getMessagesController().M0(Long.valueOf(oi5Var.d));
                if (ve2.T(M0) && !M0.megagroup) {
                    rtbVar.setText(jh6.M0(2131752352, null));
                    return;
                } else {
                    rtbVar.setText(jh6.M0(2131748638, null));
                    return;
                }
            } else {
                return;
            }
        }
        avb avbVar = (avb) view;
        if (i == oi5Var.n) {
            avbVar.b(jh6.M0(2131751721, null), true);
        } else if (i == oi5Var.s) {
            avbVar.b(jh6.M0(2131745108, null), false);
        } else if (i == oi5Var.r) {
            avbVar.b(jh6.M0(2131745678, null), true);
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                ?? frameLayout2 = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout2.a = textView;
                hxb.X(textView, jwb.G6, null);
                textView.setTextSize(1, 16.0f);
                int i3 = 3;
                if (jh6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                if (jh6.a0) {
                    i3 = 5;
                }
                frameLayout2.addView(textView, b1f.d(-1, -2.0f, i3 | 48, 23.0f, 10.0f, 23.0f, 10.0f));
                hxb.h(jwb.d6, null, frameLayout2);
                frameLayout = frameLayout2;
            } else {
                frameLayout = new rtb(context);
            }
        } else {
            FrameLayout avbVar = new avb(context);
            hxb.h(jwb.d6, null, avbVar);
            frameLayout = avbVar;
        }
        return new zf9(frameLayout);
    }
}
