package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class bg5 extends tb9 {
    public final Context c;
    public final cg5 d;

    public bg5(cg5 cg5Var, Context context) {
        this.d = cg5Var;
        this.c = context;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        int b = zc9Var.b();
        cg5 cg5Var = this.d;
        if (b != cg5Var.r && b != cg5Var.n && b != cg5Var.s && b != 0) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        cg5 cg5Var = this.d;
        if (cg5Var.e) {
            return 0;
        }
        return cg5Var.x;
    }

    @Override
    public final int d(int i) {
        cg5 cg5Var = this.d;
        if (i != cg5Var.n && i != cg5Var.s && i != cg5Var.r) {
            if (i != cg5Var.w && i != cg5Var.h) {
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
    public final void t(zc9 zc9Var, int i) {
        String str;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        cg5 cg5Var = this.d;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    wpb wpbVar = (wpb) view;
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = cg5Var.f;
                    if (tL_chatInviteExported != null) {
                        str = tL_chatInviteExported.link;
                    } else {
                        str = "error";
                    }
                    wpbVar.a.setText(str);
                    wpbVar.setWillNotDraw(true);
                    return;
                }
                return;
            }
            nqb nqbVar = (nqb) view;
            if (i == cg5Var.w) {
                nqbVar.setText("");
                return;
            } else if (i == cg5Var.h) {
                TLRPC.Chat M0 = cg5Var.getMessagesController().M0(Long.valueOf(cg5Var.d));
                if (ae2.T(M0) && !M0.megagroup) {
                    nqbVar.setText(ue6.M0(2131752350, null));
                    return;
                } else {
                    nqbVar.setText(ue6.M0(2131748654, null));
                    return;
                }
            } else {
                return;
            }
        }
        vrb vrbVar = (vrb) view;
        if (i == cg5Var.n) {
            vrbVar.b(ue6.M0(2131751719, null), true);
        } else if (i == cg5Var.s) {
            vrbVar.b(ue6.M0(2131745173, null), false);
        } else if (i == cg5Var.r) {
            vrbVar.b(ue6.M0(2131745737, null), true);
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                ?? frameLayout2 = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout2.a = textView;
                cub.X(textView, etb.G6, null);
                textView.setTextSize(1, 16.0f);
                int i3 = 3;
                if (ue6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                if (ue6.a0) {
                    i3 = 5;
                }
                frameLayout2.addView(textView, vxe.d(-1, -2.0f, i3 | 48, 23.0f, 10.0f, 23.0f, 10.0f));
                cub.h(etb.d6, null, frameLayout2);
                frameLayout = frameLayout2;
            } else {
                frameLayout = new nqb(context);
            }
        } else {
            FrameLayout vrbVar = new vrb(context);
            cub.h(etb.d6, null, vrbVar);
            frameLayout = vrbVar;
        }
        return new zc9(frameLayout);
    }
}
