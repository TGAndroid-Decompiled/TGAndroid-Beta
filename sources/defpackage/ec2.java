package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class ec2 extends be9 {
    public final Context c;
    public final hc2 d;

    public ec2(hc2 hc2Var, Context context) {
        this.d = hc2Var;
        this.c = context;
    }

    @Override
    public final void A(ef9 ef9Var) {
        View view = ef9Var.a;
        if (view instanceof co6) {
            ((co6) view).a();
        }
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        if (i != 0 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        hc2 hc2Var = this.d;
        if (hc2Var.x && !hc2Var.y) {
            return 0;
        }
        return hc2Var.N;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 3;
        }
        hc2 hc2Var = this.d;
        if (i != hc2Var.G && i != hc2Var.J) {
            if (i >= hc2Var.H && i < hc2Var.I) {
                return 0;
            }
            if (i == hc2Var.L) {
                return 4;
            }
            return 1;
        }
        return 2;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        String i2;
        hc2 hc2Var = this.d;
        boolean z = hc2Var.s;
        int i3 = ef9Var.f;
        View view = ef9Var.a;
        boolean z2 = false;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    zn6 zn6Var = (zn6) view;
                    if (z) {
                        if (hc2Var.h.linked_chat_id != 0) {
                            int i4 = svb.p7;
                            zn6Var.a(i4, i4);
                            zn6Var.b(2131232336, 5, fg6.M0(2131751329, null), false);
                            return;
                        }
                        zn6Var.a(svb.v6, svb.u6);
                        zn6Var.b(2131232183, 5, fg6.M0(2131751343, null), true);
                        return;
                    }
                    int i5 = svb.p7;
                    zn6Var.a(i5, i5);
                    zn6Var.b(2131232336, 5, fg6.M0(2131751331, null), false);
                    return;
                }
                return;
            }
            atb atbVar = (atb) view;
            if (i == hc2Var.M) {
                atbVar.setText(fg6.M0(2131752262, null));
                return;
            } else if (i == hc2Var.K) {
                if (z) {
                    atbVar.setText(fg6.M0(2131751345, null));
                    return;
                } else {
                    atbVar.setText(fg6.M0(2131751341, null));
                    return;
                }
            } else {
                return;
            }
        }
        co6 co6Var = (co6) view;
        co6Var.setTag(Integer.valueOf(i));
        TLRPC.Chat chat = (TLRPC.Chat) hc2Var.w.get(i - hc2Var.H);
        String K = se2.K(chat, false);
        if (TextUtils.isEmpty(K)) {
            i2 = null;
        } else {
            i2 = f10.i("@", K);
        }
        if (i != hc2Var.I - 1 || hc2Var.h.linked_chat_id != 0) {
            z2 = true;
        }
        co6Var.c(chat, null, i2, z2);
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        FrameLayout co6Var;
        TLRPC.Chat chat;
        hc2 hc2Var = this.d;
        boolean z = hc2Var.s;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        FrameLayout frameLayout = new FrameLayout(context);
                        ?? linearLayout = new LinearLayout(context);
                        linearLayout.c = uic.t0;
                        linearLayout.setPadding(0, ul.M(12.0f), 0, ul.M(12.0f));
                        linearLayout.setOrientation(1);
                        gf0 gf0Var = new gf0(context);
                        linearLayout.a = gf0Var;
                        pf6 pf6Var = new pf6(gf0Var, "M476.1,397.4c25.8-47.2,0.3-105.9-50.9-120c-2.5-6.9-7.8-12.7-15-16.4l0.4-229.4c0-12.3-10-22.4-22.4-22.4H128.5c-12.3,0-22.4,10-22.4,22.4l-0.4,229.8v0c0,6.7,2.9,12.6,7.6,16.7c-51.6,15.9-79.2,77.2-48.1,116.4c-8.7,11.7-13.4,27.5-14,47.2c-1.7,34.5,21.6,45.8,55.9,45.8c52.3,0,99.1,4.6,105.1-36.2c16.5,0.9,7.1-37.3-6.5-53.3c18.4-22.4,18.3-52.9,4.9-78.2c-0.7-5.3-3.8-9.8-8.1-12.6c-1.5-2-1.6-2-2.1-2.7c0.2-1,1.2-11.8-3.4-20.9h138.5c-4.8,8.8-4.7,17-2.9,22.1c-5.3,4.8-6.8,12.3-5.2,17c-11.4,24.9-10,53.8,4.3,77.5c-6.8,9.7-11.2,21.7-12.6,31.6c-0.2-0.2-0.4-0.3-0.6-0.5c0.8-3.3,0.4-6.4-1.3-7.8c9.3-12.1-4.5-29.2-17-21.7c-3.8-2.8-10.6-3.2-18.1-0.5c-2.4-10.6-21.1-10.6-28.6-1c-1.3,0.3-2.9,0.8-4.5,1.9c-5.2-0.9-10.9,0.1-14.1,4.4c-6.9,3-9.5,10.4-7.8,17c-0.9,1.8-1.1,4-0.8,6.3c-1.6,1.2-2.3,3.1-2,4.9c0.1,0.6,10.4,56.6,11.2,62c0.3,1.8,1.5,3.2,3.1,3.9c8.7,3.4,12,3.8,30.1,9.4c2.7,0.8,2.4,0.8,6.7-0.1c16.4-3.5,30.2-8.9,30.8-9.2c1.6-0.6,2.7-2,3.1-3.7c0.1-0.4,6.8-36.5,10-53.2c0.9,4.2,3.3,7.3,7.4,7.5c1.2,7.8,4.4,14.5,9.5,19.9c16.4,17.3,44.9,15.7,64.9,16.1c38.3,0.8,74.5,1.5,84.4-24.4C488.9,453.5,491.3,421.3,476.1,397.4z", ul.M(104.0f), ul.M(104.0f));
                        linearLayout.b = pf6Var;
                        gf0Var.setImageDrawable(pf6Var);
                        linearLayout.addView(gf0Var, n0f.t(104, 104, 49, 0, 2, 0, 0));
                        frameLayout.addView((View) linearLayout, n0f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                        TextView textView = new TextView(context);
                        qwb.X(textView, svb.g9, null);
                        textView.setTextSize(1, 14.0f);
                        textView.setGravity(17);
                        if (z) {
                            TLRPC.ChatFull chatFull = hc2Var.h;
                            if (chatFull != null && chatFull.linked_chat_id != 0) {
                                TLRPC.Chat M0 = hc2Var.getMessagesController().M0(Long.valueOf(hc2Var.h.linked_chat_id));
                                if (M0 != null) {
                                    to9.r("DiscussionChannelGroupSetHelp2", null, 2131751346, new Object[]{M0.title}, textView);
                                }
                            } else {
                                textView.setText(fg6.M0(2131751344, null));
                            }
                        } else {
                            TLRPC.Chat M02 = hc2Var.getMessagesController().M0(Long.valueOf(hc2Var.h.linked_chat_id));
                            if (M02 != null) {
                                to9.r("DiscussionGroupHelp", null, 2131751342, new Object[]{M02.title}, textView);
                            }
                        }
                        frameLayout.addView(textView, n0f.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                        frameLayout.setTag(-33024);
                        co6Var = frameLayout;
                    } else {
                        if (z) {
                            chat = (TLRPC.Chat) hc2Var.w.get(0);
                        } else {
                            chat = hc2Var.f;
                        }
                        dc2 dc2Var = new dc2(this, context, chat, chat);
                        hc2Var.E = dc2Var;
                        co6Var = dc2Var;
                    }
                } else {
                    co6Var = new zn6(context, null);
                }
            } else {
                co6Var = new atb(context);
            }
        } else {
            co6Var = new co6(this.c, 6, 2, false, null);
        }
        return new ef9(co6Var);
    }
}
