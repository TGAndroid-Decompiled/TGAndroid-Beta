package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class vg5 extends kc9 {
    public final Context c;
    public final wg5 d;

    public vg5(wg5 wg5Var, Context context) {
        this.d = wg5Var;
        this.c = context;
    }

    @Override
    public final boolean D(od9 od9Var) {
        int b = od9Var.b();
        wg5 wg5Var = this.d;
        if (b != wg5Var.r && b != wg5Var.n && b != wg5Var.s && b != 0) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        wg5 wg5Var = this.d;
        if (wg5Var.e) {
            return 0;
        }
        return wg5Var.x;
    }

    @Override
    public final int d(int i) {
        wg5 wg5Var = this.d;
        if (i != wg5Var.n && i != wg5Var.s && i != wg5Var.r) {
            if (i != wg5Var.w && i != wg5Var.h) {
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
    public final void t(od9 od9Var, int i) {
        String str;
        int i2 = od9Var.f;
        View view = od9Var.a;
        wg5 wg5Var = this.d;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    oqb oqbVar = (oqb) view;
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = wg5Var.f;
                    if (tL_chatInviteExported != null) {
                        str = tL_chatInviteExported.link;
                    } else {
                        str = "error";
                    }
                    oqbVar.a.setText(str);
                    oqbVar.setWillNotDraw(true);
                    return;
                }
                return;
            }
            frb frbVar = (frb) view;
            if (i == wg5Var.w) {
                frbVar.setText("");
                return;
            } else if (i == wg5Var.h) {
                TLRPC.Chat M0 = wg5Var.getMessagesController().M0(Long.valueOf(wg5Var.d));
                if (ne2.T(M0) && !M0.megagroup) {
                    frbVar.setText(of6.M0(2131752350, null));
                    return;
                } else {
                    frbVar.setText(of6.M0(2131748654, null));
                    return;
                }
            } else {
                return;
            }
        }
        nsb nsbVar = (nsb) view;
        if (i == wg5Var.n) {
            nsbVar.b(of6.M0(2131751719, null), true);
        } else if (i == wg5Var.s) {
            nsbVar.b(of6.M0(2131745173, null), false);
        } else if (i == wg5Var.r) {
            nsbVar.b(of6.M0(2131745737, null), true);
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                ?? frameLayout2 = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout2.a = textView;
                uub.X(textView, wtb.G6, null);
                textView.setTextSize(1, 16.0f);
                int i3 = 3;
                if (of6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                if (of6.a0) {
                    i3 = 5;
                }
                frameLayout2.addView(textView, sye.d(-1, -2.0f, i3 | 48, 23.0f, 10.0f, 23.0f, 10.0f));
                uub.h(wtb.d6, null, frameLayout2);
                frameLayout = frameLayout2;
            } else {
                frameLayout = new frb(context);
            }
        } else {
            FrameLayout nsbVar = new nsb(context);
            uub.h(wtb.d6, null, nsbVar);
            frameLayout = nsbVar;
        }
        return new od9(frameLayout);
    }
}
