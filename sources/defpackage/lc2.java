package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class lc2 extends ai9 {
    public final Context c;
    public final oc2 d;

    public lc2(oc2 oc2Var, Context context) {
        this.d = oc2Var;
        this.c = context;
    }

    @Override
    public final void A(cj9 cj9Var) {
        View view = cj9Var.a;
        if (view instanceof xq6) {
            ((xq6) view).a();
        }
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
        if (i != 0 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        oc2 oc2Var = this.d;
        if (oc2Var.x && !oc2Var.y) {
            return 0;
        }
        return oc2Var.N;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 3;
        }
        oc2 oc2Var = this.d;
        if (i != oc2Var.G && i != oc2Var.J) {
            if (i >= oc2Var.H && i < oc2Var.I) {
                return 0;
            }
            if (i == oc2Var.L) {
                return 4;
            }
            return 1;
        }
        return 2;
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        String j;
        oc2 oc2Var = this.d;
        boolean z = oc2Var.s;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        boolean z2 = false;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    uq6 uq6Var = (uq6) view;
                    if (z) {
                        if (oc2Var.h.linked_chat_id != 0) {
                            int i3 = p0c.j7;
                            uq6Var.a(i3, i3);
                            uq6Var.b(2131232342, 5, wi6.M0(2131751327, null), false);
                            return;
                        }
                        uq6Var.a(p0c.p6, p0c.o6);
                        uq6Var.b(2131232189, 5, wi6.M0(2131751341, null), true);
                        return;
                    }
                    int i4 = p0c.j7;
                    uq6Var.a(i4, i4);
                    uq6Var.b(2131232342, 5, wi6.M0(2131751329, null), false);
                    return;
                }
                return;
            }
            wxb wxbVar = (wxb) view;
            if (i == oc2Var.M) {
                wxbVar.setText(wi6.M0(2131752260, null));
                return;
            } else if (i == oc2Var.K) {
                if (z) {
                    wxbVar.setText(wi6.M0(2131751343, null));
                    return;
                } else {
                    wxbVar.setText(wi6.M0(2131751339, null));
                    return;
                }
            } else {
                return;
            }
        }
        xq6 xq6Var = (xq6) view;
        xq6Var.setTag(Integer.valueOf(i));
        TLRPC.Chat chat = (TLRPC.Chat) oc2Var.w.get(i - oc2Var.H);
        String K = bf2.K(chat, false);
        if (TextUtils.isEmpty(K)) {
            j = null;
        } else {
            j = o40.j("@", K);
        }
        if (i != oc2Var.I - 1 || oc2Var.h.linked_chat_id != 0) {
            z2 = true;
        }
        xq6Var.c(chat, null, j, z2);
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        FrameLayout xq6Var;
        TLRPC.Chat chat;
        oc2 oc2Var = this.d;
        boolean z = oc2Var.s;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        FrameLayout frameLayout = new FrameLayout(context);
                        ?? linearLayout = new LinearLayout(context);
                        linearLayout.c = znc.t0;
                        linearLayout.setPadding(0, bm.M(12.0f), 0, bm.M(12.0f));
                        linearLayout.setOrientation(1);
                        mf0 mf0Var = new mf0(context);
                        linearLayout.a = mf0Var;
                        gi6 gi6Var = new gi6(mf0Var, "M476.1,397.4c25.8-47.2,0.3-105.9-50.9-120c-2.5-6.9-7.8-12.7-15-16.4l0.4-229.4c0-12.3-10-22.4-22.4-22.4H128.5c-12.3,0-22.4,10-22.4,22.4l-0.4,229.8v0c0,6.7,2.9,12.6,7.6,16.7c-51.6,15.9-79.2,77.2-48.1,116.4c-8.7,11.7-13.4,27.5-14,47.2c-1.7,34.5,21.6,45.8,55.9,45.8c52.3,0,99.1,4.6,105.1-36.2c16.5,0.9,7.1-37.3-6.5-53.3c18.4-22.4,18.3-52.9,4.9-78.2c-0.7-5.3-3.8-9.8-8.1-12.6c-1.5-2-1.6-2-2.1-2.7c0.2-1,1.2-11.8-3.4-20.9h138.5c-4.8,8.8-4.7,17-2.9,22.1c-5.3,4.8-6.8,12.3-5.2,17c-11.4,24.9-10,53.8,4.3,77.5c-6.8,9.7-11.2,21.7-12.6,31.6c-0.2-0.2-0.4-0.3-0.6-0.5c0.8-3.3,0.4-6.4-1.3-7.8c9.3-12.1-4.5-29.2-17-21.7c-3.8-2.8-10.6-3.2-18.1-0.5c-2.4-10.6-21.1-10.6-28.6-1c-1.3,0.3-2.9,0.8-4.5,1.9c-5.2-0.9-10.9,0.1-14.1,4.4c-6.9,3-9.5,10.4-7.8,17c-0.9,1.8-1.1,4-0.8,6.3c-1.6,1.2-2.3,3.1-2,4.9c0.1,0.6,10.4,56.6,11.2,62c0.3,1.8,1.5,3.2,3.1,3.9c8.7,3.4,12,3.8,30.1,9.4c2.7,0.8,2.4,0.8,6.7-0.1c16.4-3.5,30.2-8.9,30.8-9.2c1.6-0.6,2.7-2,3.1-3.7c0.1-0.4,6.8-36.5,10-53.2c0.9,4.2,3.3,7.3,7.4,7.5c1.2,7.8,4.4,14.5,9.5,19.9c16.4,17.3,44.9,15.7,64.9,16.1c38.3,0.8,74.5,1.5,84.4-24.4C488.9,453.5,491.3,421.3,476.1,397.4z", bm.M(104.0f), bm.M(104.0f));
                        linearLayout.b = gi6Var;
                        mf0Var.setImageDrawable(gi6Var);
                        linearLayout.addView(mf0Var, o6f.t(104, 104, 49, 0, 2, 0, 0));
                        frameLayout.addView((View) linearLayout, o6f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                        TextView textView = new TextView(context);
                        r1c.X(textView, p0c.a9, null);
                        textView.setTextSize(1, 14.0f);
                        textView.setGravity(17);
                        if (z) {
                            TLRPC.ChatFull chatFull = oc2Var.h;
                            if (chatFull != null && chatFull.linked_chat_id != 0) {
                                TLRPC.Chat M0 = oc2Var.getMessagesController().M0(Long.valueOf(oc2Var.h.linked_chat_id));
                                if (M0 != null) {
                                    nu9.r("DiscussionChannelGroupSetHelp2", null, 2131751344, new Object[]{M0.title}, textView);
                                }
                            } else {
                                textView.setText(wi6.M0(2131751342, null));
                            }
                        } else {
                            TLRPC.Chat M02 = oc2Var.getMessagesController().M0(Long.valueOf(oc2Var.h.linked_chat_id));
                            if (M02 != null) {
                                nu9.r("DiscussionGroupHelp", null, 2131751340, new Object[]{M02.title}, textView);
                            }
                        }
                        frameLayout.addView(textView, o6f.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                        frameLayout.setTag(-33024);
                        xq6Var = frameLayout;
                    } else {
                        if (z) {
                            chat = (TLRPC.Chat) oc2Var.w.get(0);
                        } else {
                            chat = oc2Var.f;
                        }
                        kc2 kc2Var = new kc2(this, context, chat, chat);
                        oc2Var.E = kc2Var;
                        xq6Var = kc2Var;
                    }
                } else {
                    xq6Var = new uq6(context, null);
                }
            } else {
                xq6Var = new wxb(context);
            }
        } else {
            xq6Var = new xq6(6, 2, null, this.c, false);
        }
        return new cj9(xq6Var);
    }
}
