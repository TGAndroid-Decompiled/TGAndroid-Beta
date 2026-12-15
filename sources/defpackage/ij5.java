package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class ij5 extends zf9 {
    public final Context c;
    public final jj5 d;

    public ij5(jj5 jj5Var, Context context) {
        this.d = jj5Var;
        this.c = context;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        int b = bh9Var.b();
        jj5 jj5Var = this.d;
        if (b != jj5Var.r && b != jj5Var.n && b != jj5Var.s && b != 0) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        jj5 jj5Var = this.d;
        if (jj5Var.e) {
            return 0;
        }
        return jj5Var.x;
    }

    @Override
    public final int d(int i) {
        jj5 jj5Var = this.d;
        if (i != jj5Var.n && i != jj5Var.s && i != jj5Var.r) {
            if (i != jj5Var.w && i != jj5Var.h) {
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
    public final void t(bh9 bh9Var, int i) {
        String str;
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        jj5 jj5Var = this.d;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    oub oubVar = (oub) view;
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = jj5Var.f;
                    if (tL_chatInviteExported != null) {
                        str = tL_chatInviteExported.link;
                    } else {
                        str = "error";
                    }
                    oubVar.a.setText(str);
                    oubVar.setWillNotDraw(true);
                    return;
                }
                return;
            }
            fvb fvbVar = (fvb) view;
            if (i == jj5Var.w) {
                fvbVar.setText("");
                return;
            } else if (i == jj5Var.h) {
                TLRPC.Chat M0 = jj5Var.getMessagesController().M0(Long.valueOf(jj5Var.d));
                if (bf2.T(M0) && !M0.megagroup) {
                    fvbVar.setText(fi6.M0(2131752352, null));
                    return;
                } else {
                    fvbVar.setText(fi6.M0(2131748629, null));
                    return;
                }
            } else {
                return;
            }
        }
        nwb nwbVar = (nwb) view;
        if (i == jj5Var.n) {
            nwbVar.b(fi6.M0(2131751721, null), true);
        } else if (i == jj5Var.s) {
            nwbVar.b(fi6.M0(2131745092, null), false);
        } else if (i == jj5Var.r) {
            nwbVar.b(fi6.M0(2131745662, null), true);
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                ?? frameLayout2 = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout2.a = textView;
                xyb.X(textView, vxb.A6, null);
                textView.setTextSize(1, 16.0f);
                int i3 = 3;
                if (fi6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                if (fi6.a0) {
                    i3 = 5;
                }
                frameLayout2.addView(textView, x2f.d(-1, -2.0f, i3 | 48, 23.0f, 10.0f, 23.0f, 10.0f));
                xyb.h(vxb.X5, null, frameLayout2);
                frameLayout = frameLayout2;
            } else {
                frameLayout = new fvb(context);
            }
        } else {
            FrameLayout nwbVar = new nwb(context);
            xyb.h(vxb.X5, null, nwbVar);
            frameLayout = nwbVar;
        }
        return new bh9(frameLayout);
    }
}
