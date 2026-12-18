package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class go5 extends an9 {
    public final Context c;
    public final ho5 d;

    public go5(ho5 ho5Var, Context context) {
        this.d = ho5Var;
        this.c = context;
    }

    @Override
    public final boolean D(co9 co9Var) {
        int b = co9Var.b();
        ho5 ho5Var = this.d;
        if (b != ho5Var.r && b != ho5Var.n && b != ho5Var.s && b != 0) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        ho5 ho5Var = this.d;
        if (ho5Var.e) {
            return 0;
        }
        return ho5Var.x;
    }

    @Override
    public final int d(int i) {
        ho5 ho5Var = this.d;
        if (i != ho5Var.n && i != ho5Var.s && i != ho5Var.r) {
            if (i != ho5Var.w && i != ho5Var.h) {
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
    public final void t(co9 co9Var, int i) {
        String str;
        int i2 = co9Var.f;
        View view = co9Var.a;
        ho5 ho5Var = this.d;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    a3c a3cVar = (a3c) view;
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = ho5Var.f;
                    if (tL_chatInviteExported != null) {
                        str = tL_chatInviteExported.link;
                    } else {
                        str = "error";
                    }
                    a3cVar.a.setText(str);
                    a3cVar.setWillNotDraw(true);
                    return;
                }
                return;
            }
            r3c r3cVar = (r3c) view;
            if (i == ho5Var.w) {
                r3cVar.setText("");
                return;
            } else if (i == ho5Var.h) {
                TLRPC.Chat M0 = ho5Var.getMessagesController().M0(Long.valueOf(ho5Var.d));
                if (dg2.T(M0) && !M0.megagroup) {
                    r3cVar.setText(on6.M0(2131752352, null));
                    return;
                } else {
                    r3cVar.setText(on6.M0(2131748593, null));
                    return;
                }
            } else {
                return;
            }
        }
        z4c z4cVar = (z4c) view;
        if (i == ho5Var.n) {
            z4cVar.b(on6.M0(2131751721, null), true);
        } else if (i == ho5Var.s) {
            z4cVar.b(on6.M0(2131745056, null), false);
        } else if (i == ho5Var.r) {
            z4cVar.b(on6.M0(2131745626, null), true);
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                ?? frameLayout2 = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout2.a = textView;
                m7c.X(textView, j6c.A6, null);
                textView.setTextSize(1, 16.0f);
                int i3 = 3;
                if (on6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView.setGravity(i2 | 16);
                if (on6.a0) {
                    i3 = 5;
                }
                frameLayout2.addView(textView, zdf.d(-1, -2.0f, i3 | 48, 23.0f, 10.0f, 23.0f, 10.0f));
                m7c.h(j6c.X5, null, frameLayout2);
                frameLayout = frameLayout2;
            } else {
                frameLayout = new r3c(context);
            }
        } else {
            FrameLayout z4cVar = new z4c(context);
            m7c.h(j6c.X5, null, z4cVar);
            frameLayout = z4cVar;
        }
        return new co9(frameLayout);
    }
}
