package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class kh5 extends be9 {
    public final Context c;
    public final lh5 d;

    public kh5(lh5 lh5Var, Context context) {
        this.d = lh5Var;
        this.c = context;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        int b = ef9Var.b();
        lh5 lh5Var = this.d;
        if (b != lh5Var.r && b != lh5Var.n && b != lh5Var.s && b != 0) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        lh5 lh5Var = this.d;
        if (lh5Var.e) {
            return 0;
        }
        return lh5Var.x;
    }

    @Override
    public final int d(int i) {
        lh5 lh5Var = this.d;
        if (i != lh5Var.n && i != lh5Var.s && i != lh5Var.r) {
            if (i != lh5Var.w && i != lh5Var.h) {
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
    public final void t(ef9 ef9Var, int i) {
        String str;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        lh5 lh5Var = this.d;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    jsb jsbVar = (jsb) view;
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = lh5Var.f;
                    if (tL_chatInviteExported != null) {
                        str = tL_chatInviteExported.link;
                    } else {
                        str = "error";
                    }
                    jsbVar.a.setText(str);
                    jsbVar.setWillNotDraw(true);
                    return;
                }
                return;
            }
            atb atbVar = (atb) view;
            if (i == lh5Var.w) {
                atbVar.setText("");
                return;
            } else if (i == lh5Var.h) {
                TLRPC.Chat M0 = lh5Var.getMessagesController().M0(Long.valueOf(lh5Var.d));
                if (se2.T(M0) && !M0.megagroup) {
                    atbVar.setText(fg6.M0(2131752351, null));
                    return;
                } else {
                    atbVar.setText(fg6.M0(2131748655, null));
                    return;
                }
            } else {
                return;
            }
        }
        iub iubVar = (iub) view;
        if (i == lh5Var.n) {
            iubVar.b(fg6.M0(2131751720, null), true);
        } else if (i == lh5Var.s) {
            iubVar.b(fg6.M0(2131745131, null), false);
        } else if (i == lh5Var.r) {
            iubVar.b(fg6.M0(2131745695, null), true);
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                ?? frameLayout2 = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout2.a = textView;
                qwb.X(textView, svb.G6, null);
                textView.setTextSize(1, 16.0f);
                int i3 = 3;
                if (fg6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                if (fg6.a0) {
                    i3 = 5;
                }
                frameLayout2.addView(textView, n0f.d(-1, -2.0f, i3 | 48, 23.0f, 10.0f, 23.0f, 10.0f));
                qwb.h(svb.d6, null, frameLayout2);
                frameLayout = frameLayout2;
            } else {
                frameLayout = new atb(context);
            }
        } else {
            FrameLayout iubVar = new iub(context);
            qwb.h(svb.d6, null, iubVar);
            frameLayout = iubVar;
        }
        return new ef9(frameLayout);
    }
}
