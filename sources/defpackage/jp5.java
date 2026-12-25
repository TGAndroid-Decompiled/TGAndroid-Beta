package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class jp5 extends tn9 {
    public final Context c;
    public final kp5 d;

    public jp5(kp5 kp5Var, Context context) {
        this.d = kp5Var;
        this.c = context;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        int b = vo9Var.b();
        kp5 kp5Var = this.d;
        if (b != kp5Var.r && b != kp5Var.n && b != kp5Var.s && b != 0) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        kp5 kp5Var = this.d;
        if (kp5Var.e) {
            return 0;
        }
        return kp5Var.x;
    }

    @Override
    public final int d(int i) {
        kp5 kp5Var = this.d;
        if (i != kp5Var.n && i != kp5Var.s && i != kp5Var.r) {
            if (i != kp5Var.w && i != kp5Var.h) {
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
    public final void t(vo9 vo9Var, int i) {
        String str;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        kp5 kp5Var = this.d;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    v3c v3cVar = (v3c) view;
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = kp5Var.f;
                    if (tL_chatInviteExported != null) {
                        str = tL_chatInviteExported.link;
                    } else {
                        str = "error";
                    }
                    v3cVar.a.setText(str);
                    v3cVar.setWillNotDraw(true);
                    return;
                }
                return;
            }
            m4c m4cVar = (m4c) view;
            if (i == kp5Var.w) {
                m4cVar.setText("");
                return;
            } else if (i == kp5Var.h) {
                TLRPC.Chat O0 = kp5Var.getMessagesController().O0(Long.valueOf(kp5Var.d));
                if (fh2.T(O0) && !O0.megagroup) {
                    m4cVar.setText(uo6.M0(2131752317, null));
                    return;
                } else {
                    m4cVar.setText(uo6.M0(2131748550, null));
                    return;
                }
            } else {
                return;
            }
        }
        u5c u5cVar = (u5c) view;
        if (i == kp5Var.n) {
            u5cVar.b(uo6.M0(2131751685, null), true);
        } else if (i == kp5Var.s) {
            u5cVar.b(uo6.M0(2131745014, null), false);
        } else if (i == kp5Var.r) {
            u5cVar.b(uo6.M0(2131745584, null), true);
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                ?? frameLayout2 = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout2.a = textView;
                f8c.X(textView, d7c.A6, null);
                textView.setTextSize(1, 16.0f);
                int i3 = 3;
                if (uo6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                if (uo6.a0) {
                    i3 = 5;
                }
                frameLayout2.addView(textView, eff.d(-1, -2.0f, i3 | 48, 23.0f, 10.0f, 23.0f, 10.0f));
                f8c.h(d7c.X5, null, frameLayout2);
                frameLayout = frameLayout2;
            } else {
                frameLayout = new m4c(context);
            }
        } else {
            FrameLayout u5cVar = new u5c(context);
            f8c.h(d7c.X5, null, u5cVar);
            frameLayout = u5cVar;
        }
        return new vo9(frameLayout);
    }
}
