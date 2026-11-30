package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class sa2 extends qa9 {
    public final Context c;
    public final va2 d;

    public sa2(va2 va2Var, Context context) {
        this.d = va2Var;
        this.c = context;
    }

    @Override
    public final void A(ub9 ub9Var) {
        View view = ub9Var.a;
        if (view instanceof ul6) {
            ((ul6) view).a();
        }
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        if (i != 0 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        va2 va2Var = this.d;
        if (va2Var.x && !va2Var.y) {
            return 0;
        }
        return va2Var.N;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 3;
        }
        va2 va2Var = this.d;
        if (i != va2Var.G && i != va2Var.J) {
            if (i >= va2Var.H && i < va2Var.I) {
                return 0;
            }
            if (i == va2Var.L) {
                return 4;
            }
            return 1;
        }
        return 2;
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        String i2;
        va2 va2Var = this.d;
        boolean z = va2Var.s;
        int i3 = ub9Var.f;
        View view = ub9Var.a;
        boolean z2 = false;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    rl6 rl6Var = (rl6) view;
                    if (z) {
                        if (va2Var.h.linked_chat_id != 0) {
                            int i4 = xrb.p7;
                            rl6Var.a(i4, i4);
                            rl6Var.b(2131232336, 5, xd6.M0(2131751328, null), false);
                            return;
                        }
                        rl6Var.a(xrb.v6, xrb.u6);
                        rl6Var.b(2131232183, 5, xd6.M0(2131751342, null), true);
                        return;
                    }
                    int i5 = xrb.p7;
                    rl6Var.a(i5, i5);
                    rl6Var.b(2131232336, 5, xd6.M0(2131751330, null), false);
                    return;
                }
                return;
            }
            fpb fpbVar = (fpb) view;
            if (i == va2Var.M) {
                fpbVar.setText(xd6.M0(2131752261, null));
                return;
            } else if (i == va2Var.K) {
                if (z) {
                    fpbVar.setText(xd6.M0(2131751344, null));
                    return;
                } else {
                    fpbVar.setText(xd6.M0(2131751340, null));
                    return;
                }
            } else {
                return;
            }
        }
        ul6 ul6Var = (ul6) view;
        ul6Var.setTag(Integer.valueOf(i));
        TLRPC.Chat chat = (TLRPC.Chat) va2Var.w.get(i - va2Var.H);
        String K = gd2.K(chat, false);
        if (TextUtils.isEmpty(K)) {
            i2 = null;
        } else {
            i2 = b00.i("@", K);
        }
        if (i != va2Var.I - 1 || va2Var.h.linked_chat_id != 0) {
            z2 = true;
        }
        ul6Var.c(chat, null, i2, z2);
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        FrameLayout ul6Var;
        TLRPC.Chat chat;
        va2 va2Var = this.d;
        boolean z = va2Var.s;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        FrameLayout frameLayout = new FrameLayout(context);
                        ?? linearLayout = new LinearLayout(context);
                        linearLayout.c = wec.t0;
                        linearLayout.setPadding(0, hl.M(12.0f), 0, hl.M(12.0f));
                        linearLayout.setOrientation(1);
                        de0 de0Var = new de0(context);
                        linearLayout.a = de0Var;
                        hd6 hd6Var = new hd6(de0Var, "M476.1,397.4c25.8-47.2,0.3-105.9-50.9-120c-2.5-6.9-7.8-12.7-15-16.4l0.4-229.4c0-12.3-10-22.4-22.4-22.4H128.5c-12.3,0-22.4,10-22.4,22.4l-0.4,229.8v0c0,6.7,2.9,12.6,7.6,16.7c-51.6,15.9-79.2,77.2-48.1,116.4c-8.7,11.7-13.4,27.5-14,47.2c-1.7,34.5,21.6,45.8,55.9,45.8c52.3,0,99.1,4.6,105.1-36.2c16.5,0.9,7.1-37.3-6.5-53.3c18.4-22.4,18.3-52.9,4.9-78.2c-0.7-5.3-3.8-9.8-8.1-12.6c-1.5-2-1.6-2-2.1-2.7c0.2-1,1.2-11.8-3.4-20.9h138.5c-4.8,8.8-4.7,17-2.9,22.1c-5.3,4.8-6.8,12.3-5.2,17c-11.4,24.9-10,53.8,4.3,77.5c-6.8,9.7-11.2,21.7-12.6,31.6c-0.2-0.2-0.4-0.3-0.6-0.5c0.8-3.3,0.4-6.4-1.3-7.8c9.3-12.1-4.5-29.2-17-21.7c-3.8-2.8-10.6-3.2-18.1-0.5c-2.4-10.6-21.1-10.6-28.6-1c-1.3,0.3-2.9,0.8-4.5,1.9c-5.2-0.9-10.9,0.1-14.1,4.4c-6.9,3-9.5,10.4-7.8,17c-0.9,1.8-1.1,4-0.8,6.3c-1.6,1.2-2.3,3.1-2,4.9c0.1,0.6,10.4,56.6,11.2,62c0.3,1.8,1.5,3.2,3.1,3.9c8.7,3.4,12,3.8,30.1,9.4c2.7,0.8,2.4,0.8,6.7-0.1c16.4-3.5,30.2-8.9,30.8-9.2c1.6-0.6,2.7-2,3.1-3.7c0.1-0.4,6.8-36.5,10-53.2c0.9,4.2,3.3,7.3,7.4,7.5c1.2,7.8,4.4,14.5,9.5,19.9c16.4,17.3,44.9,15.7,64.9,16.1c38.3,0.8,74.5,1.5,84.4-24.4C488.9,453.5,491.3,421.3,476.1,397.4z", hl.M(104.0f), hl.M(104.0f));
                        linearLayout.b = hd6Var;
                        de0Var.setImageDrawable(hd6Var);
                        linearLayout.addView(de0Var, rwe.t(104, 104, 49, 0, 2, 0, 0));
                        frameLayout.addView((View) linearLayout, rwe.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                        TextView textView = new TextView(context);
                        vsb.X(textView, xrb.g9, null);
                        textView.setTextSize(1, 14.0f);
                        textView.setGravity(17);
                        if (z) {
                            TLRPC.ChatFull chatFull = va2Var.h;
                            if (chatFull != null && chatFull.linked_chat_id != 0) {
                                TLRPC.Chat M0 = va2Var.getMessagesController().M0(Long.valueOf(va2Var.h.linked_chat_id));
                                if (M0 != null) {
                                    jl9.q("DiscussionChannelGroupSetHelp2", null, 2131751345, new Object[]{M0.title}, textView);
                                }
                            } else {
                                textView.setText(xd6.M0(2131751343, null));
                            }
                        } else {
                            TLRPC.Chat M02 = va2Var.getMessagesController().M0(Long.valueOf(va2Var.h.linked_chat_id));
                            if (M02 != null) {
                                jl9.q("DiscussionGroupHelp", null, 2131751341, new Object[]{M02.title}, textView);
                            }
                        }
                        frameLayout.addView(textView, rwe.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                        frameLayout.setTag(-33024);
                        ul6Var = frameLayout;
                    } else {
                        if (z) {
                            chat = (TLRPC.Chat) va2Var.w.get(0);
                        } else {
                            chat = va2Var.f;
                        }
                        ra2 ra2Var = new ra2(this, context, chat, chat);
                        va2Var.E = ra2Var;
                        ul6Var = ra2Var;
                    }
                } else {
                    ul6Var = new rl6(context);
                }
            } else {
                ul6Var = new fpb(context);
            }
        } else {
            ul6Var = new ul6(this.c, 6, 2, false, null);
        }
        return new ub9(ul6Var);
    }
}
