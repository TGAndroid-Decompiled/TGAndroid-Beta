package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class lj5 extends dg9 {
    public final Context c;
    public final mj5 d;

    public lj5(mj5 mj5Var, Context context) {
        this.d = mj5Var;
        this.c = context;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        int b = fh9Var.b();
        mj5 mj5Var = this.d;
        if (b != mj5Var.r && b != mj5Var.n && b != mj5Var.s && b != 0) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        mj5 mj5Var = this.d;
        if (mj5Var.e) {
            return 0;
        }
        return mj5Var.x;
    }

    @Override
    public final int d(int i) {
        mj5 mj5Var = this.d;
        if (i != mj5Var.n && i != mj5Var.s && i != mj5Var.r) {
            if (i != mj5Var.w && i != mj5Var.h) {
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
    public final void t(fh9 fh9Var, int i) {
        String str;
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        mj5 mj5Var = this.d;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    xub xubVar = (xub) view;
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = mj5Var.f;
                    if (tL_chatInviteExported != null) {
                        str = tL_chatInviteExported.link;
                    } else {
                        str = "error";
                    }
                    xubVar.a.setText(str);
                    xubVar.setWillNotDraw(true);
                    return;
                }
                return;
            }
            ovb ovbVar = (ovb) view;
            if (i == mj5Var.w) {
                ovbVar.setText("");
                return;
            } else if (i == mj5Var.h) {
                TLRPC.Chat M0 = mj5Var.getMessagesController().M0(Long.valueOf(mj5Var.d));
                if (bf2.T(M0) && !M0.megagroup) {
                    ovbVar.setText(ii6.M0(2131752352, null));
                    return;
                } else {
                    ovbVar.setText(ii6.M0(2131748629, null));
                    return;
                }
            } else {
                return;
            }
        }
        wwb wwbVar = (wwb) view;
        if (i == mj5Var.n) {
            wwbVar.b(ii6.M0(2131751721, null), true);
        } else if (i == mj5Var.s) {
            wwbVar.b(ii6.M0(2131745092, null), false);
        } else if (i == mj5Var.r) {
            wwbVar.b(ii6.M0(2131745662, null), true);
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                ?? frameLayout2 = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout2.a = textView;
                gzb.X(textView, eyb.A6, null);
                textView.setTextSize(1, 16.0f);
                int i3 = 3;
                if (ii6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                if (ii6.a0) {
                    i3 = 5;
                }
                frameLayout2.addView(textView, j3f.d(-1, -2.0f, i3 | 48, 23.0f, 10.0f, 23.0f, 10.0f));
                gzb.h(eyb.X5, null, frameLayout2);
                frameLayout = frameLayout2;
            } else {
                frameLayout = new ovb(context);
            }
        } else {
            FrameLayout wwbVar = new wwb(context);
            gzb.h(eyb.X5, null, wwbVar);
            frameLayout = wwbVar;
        }
        return new fh9(frameLayout);
    }
}
