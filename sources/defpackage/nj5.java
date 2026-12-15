package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class nj5 extends fg9 {
    public final Context c;
    public final oj5 d;

    public nj5(oj5 oj5Var, Context context) {
        this.d = oj5Var;
        this.c = context;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        int b = hh9Var.b();
        oj5 oj5Var = this.d;
        if (b != oj5Var.r && b != oj5Var.n && b != oj5Var.s && b != 0) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        oj5 oj5Var = this.d;
        if (oj5Var.e) {
            return 0;
        }
        return oj5Var.x;
    }

    @Override
    public final int d(int i) {
        oj5 oj5Var = this.d;
        if (i != oj5Var.n && i != oj5Var.s && i != oj5Var.r) {
            if (i != oj5Var.w && i != oj5Var.h) {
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
    public final void t(hh9 hh9Var, int i) {
        String str;
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        oj5 oj5Var = this.d;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    zub zubVar = (zub) view;
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = oj5Var.f;
                    if (tL_chatInviteExported != null) {
                        str = tL_chatInviteExported.link;
                    } else {
                        str = "error";
                    }
                    zubVar.a.setText(str);
                    zubVar.setWillNotDraw(true);
                    return;
                }
                return;
            }
            qvb qvbVar = (qvb) view;
            if (i == oj5Var.w) {
                qvbVar.setText("");
                return;
            } else if (i == oj5Var.h) {
                TLRPC.Chat M0 = oj5Var.getMessagesController().M0(Long.valueOf(oj5Var.d));
                if (bf2.T(M0) && !M0.megagroup) {
                    qvbVar.setText(ki6.M0(2131752352, null));
                    return;
                } else {
                    qvbVar.setText(ki6.M0(2131748629, null));
                    return;
                }
            } else {
                return;
            }
        }
        ywb ywbVar = (ywb) view;
        if (i == oj5Var.n) {
            ywbVar.b(ki6.M0(2131751721, null), true);
        } else if (i == oj5Var.s) {
            ywbVar.b(ki6.M0(2131745092, null), false);
        } else if (i == oj5Var.r) {
            ywbVar.b(ki6.M0(2131745662, null), true);
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                ?? frameLayout2 = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout2.a = textView;
                izb.X(textView, gyb.A6, null);
                textView.setTextSize(1, 16.0f);
                int i3 = 3;
                if (ki6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                if (ki6.a0) {
                    i3 = 5;
                }
                frameLayout2.addView(textView, l3f.d(-1, -2.0f, i3 | 48, 23.0f, 10.0f, 23.0f, 10.0f));
                izb.h(gyb.X5, null, frameLayout2);
                frameLayout = frameLayout2;
            } else {
                frameLayout = new qvb(context);
            }
        } else {
            FrameLayout ywbVar = new ywb(context);
            izb.h(gyb.X5, null, ywbVar);
            frameLayout = ywbVar;
        }
        return new hh9(frameLayout);
    }
}
