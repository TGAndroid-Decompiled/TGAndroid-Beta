package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class qe2 extends to9 {
    public final Context c;
    public final te2 d;

    public qe2(te2 te2Var, Context context) {
        this.d = te2Var;
        this.c = context;
    }

    @Override
    public final void A(vp9 vp9Var) {
        View view = vp9Var.a;
        if (view instanceof yw6) {
            ((yw6) view).a();
        }
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        if (i != 0 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        te2 te2Var = this.d;
        if (te2Var.x && !te2Var.y) {
            return 0;
        }
        return te2Var.Q;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 3;
        }
        te2 te2Var = this.d;
        if (i != te2Var.J && i != te2Var.M) {
            if (i >= te2Var.K && i < te2Var.L) {
                return 0;
            }
            if (i == te2Var.O) {
                return 4;
            }
            return 1;
        }
        return 2;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        String i2;
        te2 te2Var = this.d;
        boolean z = te2Var.s;
        int i3 = vp9Var.f;
        View view = vp9Var.a;
        boolean z2 = false;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    vw6 vw6Var = (vw6) view;
                    if (z) {
                        if (te2Var.h.linked_chat_id != 0) {
                            int i4 = l8c.j7;
                            vw6Var.a(i4, i4);
                            vw6Var.b(2131232343, 5, xo6.M0(2131751294, null), false);
                            return;
                        }
                        vw6Var.a(l8c.p6, l8c.o6);
                        vw6Var.b(2131232190, 5, xo6.M0(2131751308, null), true);
                        return;
                    }
                    int i5 = l8c.j7;
                    vw6Var.a(i5, i5);
                    vw6Var.b(2131232343, 5, xo6.M0(2131751296, null), false);
                    return;
                }
                return;
            }
            s5c s5cVar = (s5c) view;
            if (i == te2Var.P) {
                s5cVar.setText(xo6.M0(2131752228, null));
                return;
            } else if (i == te2Var.N) {
                if (z) {
                    s5cVar.setText(xo6.M0(2131751310, null));
                    return;
                } else {
                    s5cVar.setText(xo6.M0(2131751306, null));
                    return;
                }
            } else {
                return;
            }
        }
        yw6 yw6Var = (yw6) view;
        yw6Var.setTag(Integer.valueOf(i));
        TLRPC.Chat chat = (TLRPC.Chat) te2Var.w.get(i - te2Var.K);
        String K = hh2.K(chat, false);
        if (TextUtils.isEmpty(K)) {
            i2 = null;
        } else {
            i2 = y50.i("@", K);
        }
        if (i != te2Var.L - 1 || te2Var.h.linked_chat_id != 0) {
            z2 = true;
        }
        yw6Var.c(chat, null, i2, z2);
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        FrameLayout yw6Var;
        TLRPC.Chat chat;
        te2 te2Var = this.d;
        boolean z = te2Var.s;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        FrameLayout frameLayout = new FrameLayout(context);
                        ?? linearLayout = new LinearLayout(context);
                        linearLayout.c = hwc.w0;
                        linearLayout.setPadding(0, cn.M(12.0f), 0, cn.M(12.0f));
                        linearLayout.setOrientation(1);
                        yg0 yg0Var = new yg0(context);
                        linearLayout.a = yg0Var;
                        ho6 ho6Var = new ho6(yg0Var, "M476.1,397.4c25.8-47.2,0.3-105.9-50.9-120c-2.5-6.9-7.8-12.7-15-16.4l0.4-229.4c0-12.3-10-22.4-22.4-22.4H128.5c-12.3,0-22.4,10-22.4,22.4l-0.4,229.8v0c0,6.7,2.9,12.6,7.6,16.7c-51.6,15.9-79.2,77.2-48.1,116.4c-8.7,11.7-13.4,27.5-14,47.2c-1.7,34.5,21.6,45.8,55.9,45.8c52.3,0,99.1,4.6,105.1-36.2c16.5,0.9,7.1-37.3-6.5-53.3c18.4-22.4,18.3-52.9,4.9-78.2c-0.7-5.3-3.8-9.8-8.1-12.6c-1.5-2-1.6-2-2.1-2.7c0.2-1,1.2-11.8-3.4-20.9h138.5c-4.8,8.8-4.7,17-2.9,22.1c-5.3,4.8-6.8,12.3-5.2,17c-11.4,24.9-10,53.8,4.3,77.5c-6.8,9.7-11.2,21.7-12.6,31.6c-0.2-0.2-0.4-0.3-0.6-0.5c0.8-3.3,0.4-6.4-1.3-7.8c9.3-12.1-4.5-29.2-17-21.7c-3.8-2.8-10.6-3.2-18.1-0.5c-2.4-10.6-21.1-10.6-28.6-1c-1.3,0.3-2.9,0.8-4.5,1.9c-5.2-0.9-10.9,0.1-14.1,4.4c-6.9,3-9.5,10.4-7.8,17c-0.9,1.8-1.1,4-0.8,6.3c-1.6,1.2-2.3,3.1-2,4.9c0.1,0.6,10.4,56.6,11.2,62c0.3,1.8,1.5,3.2,3.1,3.9c8.7,3.4,12,3.8,30.1,9.4c2.7,0.8,2.4,0.8,6.7-0.1c16.4-3.5,30.2-8.9,30.8-9.2c1.6-0.6,2.7-2,3.1-3.7c0.1-0.4,6.8-36.5,10-53.2c0.9,4.2,3.3,7.3,7.4,7.5c1.2,7.8,4.4,14.5,9.5,19.9c16.4,17.3,44.9,15.7,64.9,16.1c38.3,0.8,74.5,1.5,84.4-24.4C488.9,453.5,491.3,421.3,476.1,397.4z", cn.M(104.0f), cn.M(104.0f));
                        linearLayout.b = ho6Var;
                        yg0Var.setImageDrawable(ho6Var);
                        linearLayout.addView(yg0Var, mgf.t(104, 104, 49, 0, 2, 0, 0));
                        frameLayout.addView((View) linearLayout, mgf.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                        TextView textView = new TextView(context);
                        n9c.X(textView, l8c.a9, null);
                        textView.setTextSize(1, 14.0f);
                        textView.setGravity(17);
                        if (z) {
                            TLRPC.ChatFull chatFull = te2Var.h;
                            if (chatFull != null && chatFull.linked_chat_id != 0) {
                                TLRPC.Chat N0 = te2Var.getMessagesController().N0(Long.valueOf(te2Var.h.linked_chat_id));
                                if (N0 != null) {
                                    dg9.r("DiscussionChannelGroupSetHelp2", null, 2131751311, new Object[]{N0.title}, textView);
                                }
                            } else {
                                textView.setText(xo6.M0(2131751309, null));
                            }
                        } else {
                            TLRPC.Chat N02 = te2Var.getMessagesController().N0(Long.valueOf(te2Var.h.linked_chat_id));
                            if (N02 != null) {
                                dg9.r("DiscussionGroupHelp", null, 2131751307, new Object[]{N02.title}, textView);
                            }
                        }
                        frameLayout.addView(textView, mgf.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                        frameLayout.setTag(-33024);
                        yw6Var = frameLayout;
                    } else {
                        if (z) {
                            chat = (TLRPC.Chat) te2Var.w.get(0);
                        } else {
                            chat = te2Var.f;
                        }
                        pe2 pe2Var = new pe2(this, context, chat, chat);
                        te2Var.H = pe2Var;
                        yw6Var = pe2Var;
                    }
                } else {
                    yw6Var = new vw6(context, null);
                }
            } else {
                yw6Var = new s5c(context);
            }
        } else {
            yw6Var = new yw6(6, 2, null, this.c, false);
        }
        return new vp9(yw6Var);
    }
}
