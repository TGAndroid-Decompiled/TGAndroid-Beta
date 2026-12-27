package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class ep5 extends no9 {
    public final Context c;
    public final fp5 d;

    public ep5(fp5 fp5Var, Context context) {
        this.d = fp5Var;
        this.c = context;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        int b = pp9Var.b();
        fp5 fp5Var = this.d;
        if (b != fp5Var.r && b != fp5Var.n && b != fp5Var.s && b != 0) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        fp5 fp5Var = this.d;
        if (fp5Var.e) {
            return 0;
        }
        return fp5Var.x;
    }

    @Override
    public final int d(int i) {
        fp5 fp5Var = this.d;
        if (i != fp5Var.n && i != fp5Var.s && i != fp5Var.r) {
            if (i != fp5Var.w && i != fp5Var.h) {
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
    public final void t(pp9 pp9Var, int i) {
        String str;
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        fp5 fp5Var = this.d;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    god godVar = (god) view;
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = fp5Var.f;
                    if (tL_chatInviteExported != null) {
                        str = tL_chatInviteExported.link;
                    } else {
                        str = "error";
                    }
                    godVar.a.setText(str);
                    godVar.setWillNotDraw(true);
                    return;
                }
                return;
            }
            xod xodVar = (xod) view;
            if (i == fp5Var.w) {
                xodVar.setText("");
                return;
            } else if (i == fp5Var.h) {
                TLRPC.Chat O0 = fp5Var.getMessagesController().O0(Long.valueOf(fp5Var.d));
                if (yg2.T(O0) && !O0.megagroup) {
                    xodVar.setText(qo6.M0(2131752317, null));
                    return;
                } else {
                    xodVar.setText(qo6.M0(2131748550, null));
                    return;
                }
            } else {
                return;
            }
        }
        fqd fqdVar = (fqd) view;
        if (i == fp5Var.n) {
            fqdVar.b(qo6.M0(2131751685, null), true);
        } else if (i == fp5Var.s) {
            fqdVar.b(qo6.M0(2131745014, null), false);
        } else if (i == fp5Var.r) {
            fqdVar.b(qo6.M0(2131745584, null), true);
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                ?? frameLayout2 = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout2.a = textView;
                qsd.X(textView, ord.A6, null);
                textView.setTextSize(1, 16.0f);
                int i3 = 3;
                if (qo6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                if (qo6.a0) {
                    i3 = 5;
                }
                frameLayout2.addView(textView, tzg.d(-1, -2.0f, i3 | 48, 23.0f, 10.0f, 23.0f, 10.0f));
                qsd.h(ord.X5, null, frameLayout2);
                frameLayout = frameLayout2;
            } else {
                frameLayout = new xod(context);
            }
        } else {
            FrameLayout fqdVar = new fqd(context);
            qsd.h(ord.X5, null, fqdVar);
            frameLayout = fqdVar;
        }
        return new pp9(frameLayout);
    }
}
