package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class np5 extends to9 {
    public final Context c;
    public final op5 d;

    public np5(op5 op5Var, Context context) {
        this.d = op5Var;
        this.c = context;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        int b = vp9Var.b();
        op5 op5Var = this.d;
        if (b != op5Var.r && b != op5Var.n && b != op5Var.s && b != 0) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        op5 op5Var = this.d;
        if (op5Var.e) {
            return 0;
        }
        return op5Var.x;
    }

    @Override
    public final int d(int i) {
        op5 op5Var = this.d;
        if (i != op5Var.n && i != op5Var.s && i != op5Var.r) {
            if (i != op5Var.w && i != op5Var.h) {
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
    public final void t(vp9 vp9Var, int i) {
        String str;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        op5 op5Var = this.d;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    b5c b5cVar = (b5c) view;
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = op5Var.f;
                    if (tL_chatInviteExported != null) {
                        str = tL_chatInviteExported.link;
                    } else {
                        str = "error";
                    }
                    b5cVar.a.setText(str);
                    b5cVar.setWillNotDraw(true);
                    return;
                }
                return;
            }
            s5c s5cVar = (s5c) view;
            if (i == op5Var.w) {
                s5cVar.setText("");
                return;
            } else if (i == op5Var.h) {
                TLRPC.Chat N0 = op5Var.getMessagesController().N0(Long.valueOf(op5Var.d));
                if (hh2.T(N0) && !N0.megagroup) {
                    s5cVar.setText(xo6.M0(2131752317, null));
                    return;
                } else {
                    s5cVar.setText(xo6.M0(2131748547, null));
                    return;
                }
            } else {
                return;
            }
        }
        b7c b7cVar = (b7c) view;
        if (i == op5Var.n) {
            b7cVar.b(xo6.M0(2131751685, null), true);
        } else if (i == op5Var.s) {
            b7cVar.b(xo6.M0(2131745011, null), false);
        } else if (i == op5Var.r) {
            b7cVar.b(xo6.M0(2131745581, null), true);
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                ?? frameLayout2 = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout2.a = textView;
                n9c.X(textView, l8c.A6, null);
                textView.setTextSize(1, 16.0f);
                int i3 = 3;
                if (xo6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                if (xo6.a0) {
                    i3 = 5;
                }
                frameLayout2.addView(textView, mgf.d(-1, -2.0f, i3 | 48, 23.0f, 10.0f, 23.0f, 10.0f));
                n9c.h(l8c.X5, null, frameLayout2);
                frameLayout = frameLayout2;
            } else {
                frameLayout = new s5c(context);
            }
        } else {
            FrameLayout b7cVar = new b7c(context);
            n9c.h(l8c.X5, null, b7cVar);
            frameLayout = b7cVar;
        }
        return new vp9(frameLayout);
    }
}
