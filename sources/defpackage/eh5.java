package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class eh5 extends sd9 {
    public final Context c;
    public final fh5 d;

    public eh5(fh5 fh5Var, Context context) {
        this.d = fh5Var;
        this.c = context;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        int b = ue9Var.b();
        fh5 fh5Var = this.d;
        if (b != fh5Var.r && b != fh5Var.n && b != fh5Var.s && b != 0) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        fh5 fh5Var = this.d;
        if (fh5Var.e) {
            return 0;
        }
        return fh5Var.x;
    }

    @Override
    public final int d(int i) {
        fh5 fh5Var = this.d;
        if (i != fh5Var.n && i != fh5Var.s && i != fh5Var.r) {
            if (i != fh5Var.w && i != fh5Var.h) {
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
    public final void t(ue9 ue9Var, int i) {
        String str;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        fh5 fh5Var = this.d;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    csb csbVar = (csb) view;
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = fh5Var.f;
                    if (tL_chatInviteExported != null) {
                        str = tL_chatInviteExported.link;
                    } else {
                        str = "error";
                    }
                    csbVar.a.setText(str);
                    csbVar.setWillNotDraw(true);
                    return;
                }
                return;
            }
            tsb tsbVar = (tsb) view;
            if (i == fh5Var.w) {
                tsbVar.setText("");
                return;
            } else if (i == fh5Var.h) {
                TLRPC.Chat M0 = fh5Var.getMessagesController().M0(Long.valueOf(fh5Var.d));
                if (ne2.T(M0) && !M0.megagroup) {
                    tsbVar.setText(ag6.M0(2131752350, null));
                    return;
                } else {
                    tsbVar.setText(ag6.M0(2131748654, null));
                    return;
                }
            } else {
                return;
            }
        }
        bub bubVar = (bub) view;
        if (i == fh5Var.n) {
            bubVar.b(ag6.M0(2131751719, null), true);
        } else if (i == fh5Var.s) {
            bubVar.b(ag6.M0(2131745130, null), false);
        } else if (i == fh5Var.r) {
            bubVar.b(ag6.M0(2131745694, null), true);
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                ?? frameLayout2 = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout2.a = textView;
                jwb.X(textView, lvb.G6, null);
                textView.setTextSize(1, 16.0f);
                int i3 = 3;
                if (ag6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                if (ag6.a0) {
                    i3 = 5;
                }
                frameLayout2.addView(textView, j0f.d(-1, -2.0f, i3 | 48, 23.0f, 10.0f, 23.0f, 10.0f));
                jwb.h(lvb.d6, null, frameLayout2);
                frameLayout = frameLayout2;
            } else {
                frameLayout = new tsb(context);
            }
        } else {
            FrameLayout bubVar = new bub(context);
            jwb.h(lvb.d6, null, bubVar);
            frameLayout = bubVar;
        }
        return new ue9(frameLayout);
    }
}
