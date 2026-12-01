package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class mb2 extends sb9 {
    public final Context c;
    public final pb2 d;

    public mb2(pb2 pb2Var, Context context) {
        this.d = pb2Var;
        this.c = context;
    }

    @Override
    public final void A(yc9 yc9Var) {
        View view = yc9Var.a;
        if (view instanceof sm6) {
            ((sm6) view).a();
        }
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
        if (i != 0 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        pb2 pb2Var = this.d;
        if (pb2Var.x && !pb2Var.y) {
            return 0;
        }
        return pb2Var.N;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 3;
        }
        pb2 pb2Var = this.d;
        if (i != pb2Var.G && i != pb2Var.J) {
            if (i >= pb2Var.H && i < pb2Var.I) {
                return 0;
            }
            if (i == pb2Var.L) {
                return 4;
            }
            return 1;
        }
        return 2;
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        String i2;
        pb2 pb2Var = this.d;
        boolean z = pb2Var.s;
        int i3 = yc9Var.f;
        View view = yc9Var.a;
        boolean z2 = false;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    pm6 pm6Var = (pm6) view;
                    if (z) {
                        if (pb2Var.h.linked_chat_id != 0) {
                            int i4 = ctb.p7;
                            pm6Var.a(i4, i4);
                            pm6Var.b(2131232336, 5, ve6.M0(2131751328, null), false);
                            return;
                        }
                        pm6Var.a(ctb.v6, ctb.u6);
                        pm6Var.b(2131232183, 5, ve6.M0(2131751342, null), true);
                        return;
                    }
                    int i5 = ctb.p7;
                    pm6Var.a(i5, i5);
                    pm6Var.b(2131232336, 5, ve6.M0(2131751330, null), false);
                    return;
                }
                return;
            }
            lqb lqbVar = (lqb) view;
            if (i == pb2Var.M) {
                lqbVar.setText(ve6.M0(2131752261, null));
                return;
            } else if (i == pb2Var.K) {
                if (z) {
                    lqbVar.setText(ve6.M0(2131751344, null));
                    return;
                } else {
                    lqbVar.setText(ve6.M0(2131751340, null));
                    return;
                }
            } else {
                return;
            }
        }
        sm6 sm6Var = (sm6) view;
        sm6Var.setTag(Integer.valueOf(i));
        TLRPC.Chat chat = (TLRPC.Chat) pb2Var.w.get(i - pb2Var.H);
        String K = ae2.K(chat, false);
        if (TextUtils.isEmpty(K)) {
            i2 = null;
        } else {
            i2 = m00.i("@", K);
        }
        if (i != pb2Var.I - 1 || pb2Var.h.linked_chat_id != 0) {
            z2 = true;
        }
        sm6Var.c(chat, null, i2, z2);
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        FrameLayout sm6Var;
        TLRPC.Chat chat;
        pb2 pb2Var = this.d;
        boolean z = pb2Var.s;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        FrameLayout frameLayout = new FrameLayout(context);
                        ?? linearLayout = new LinearLayout(context);
                        linearLayout.c = bgc.t0;
                        linearLayout.setPadding(0, gl.M(12.0f), 0, gl.M(12.0f));
                        linearLayout.setOrientation(1);
                        ne0 ne0Var = new ne0(context);
                        linearLayout.a = ne0Var;
                        fe6 fe6Var = new fe6(ne0Var, "M476.1,397.4c25.8-47.2,0.3-105.9-50.9-120c-2.5-6.9-7.8-12.7-15-16.4l0.4-229.4c0-12.3-10-22.4-22.4-22.4H128.5c-12.3,0-22.4,10-22.4,22.4l-0.4,229.8v0c0,6.7,2.9,12.6,7.6,16.7c-51.6,15.9-79.2,77.2-48.1,116.4c-8.7,11.7-13.4,27.5-14,47.2c-1.7,34.5,21.6,45.8,55.9,45.8c52.3,0,99.1,4.6,105.1-36.2c16.5,0.9,7.1-37.3-6.5-53.3c18.4-22.4,18.3-52.9,4.9-78.2c-0.7-5.3-3.8-9.8-8.1-12.6c-1.5-2-1.6-2-2.1-2.7c0.2-1,1.2-11.8-3.4-20.9h138.5c-4.8,8.8-4.7,17-2.9,22.1c-5.3,4.8-6.8,12.3-5.2,17c-11.4,24.9-10,53.8,4.3,77.5c-6.8,9.7-11.2,21.7-12.6,31.6c-0.2-0.2-0.4-0.3-0.6-0.5c0.8-3.3,0.4-6.4-1.3-7.8c9.3-12.1-4.5-29.2-17-21.7c-3.8-2.8-10.6-3.2-18.1-0.5c-2.4-10.6-21.1-10.6-28.6-1c-1.3,0.3-2.9,0.8-4.5,1.9c-5.2-0.9-10.9,0.1-14.1,4.4c-6.9,3-9.5,10.4-7.8,17c-0.9,1.8-1.1,4-0.8,6.3c-1.6,1.2-2.3,3.1-2,4.9c0.1,0.6,10.4,56.6,11.2,62c0.3,1.8,1.5,3.2,3.1,3.9c8.7,3.4,12,3.8,30.1,9.4c2.7,0.8,2.4,0.8,6.7-0.1c16.4-3.5,30.2-8.9,30.8-9.2c1.6-0.6,2.7-2,3.1-3.7c0.1-0.4,6.8-36.5,10-53.2c0.9,4.2,3.3,7.3,7.4,7.5c1.2,7.8,4.4,14.5,9.5,19.9c16.4,17.3,44.9,15.7,64.9,16.1c38.3,0.8,74.5,1.5,84.4-24.4C488.9,453.5,491.3,421.3,476.1,397.4z", gl.M(104.0f), gl.M(104.0f));
                        linearLayout.b = fe6Var;
                        ne0Var.setImageDrawable(fe6Var);
                        linearLayout.addView(ne0Var, uxe.t(104, 104, 49, 0, 2, 0, 0));
                        frameLayout.addView((View) linearLayout, uxe.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                        TextView textView = new TextView(context);
                        aub.X(textView, ctb.g9, null);
                        textView.setTextSize(1, 14.0f);
                        textView.setGravity(17);
                        if (z) {
                            TLRPC.ChatFull chatFull = pb2Var.h;
                            if (chatFull != null && chatFull.linked_chat_id != 0) {
                                TLRPC.Chat M0 = pb2Var.getMessagesController().M0(Long.valueOf(pb2Var.h.linked_chat_id));
                                if (M0 != null) {
                                    mm9.q("DiscussionChannelGroupSetHelp2", null, 2131751345, new Object[]{M0.title}, textView);
                                }
                            } else {
                                textView.setText(ve6.M0(2131751343, null));
                            }
                        } else {
                            TLRPC.Chat M02 = pb2Var.getMessagesController().M0(Long.valueOf(pb2Var.h.linked_chat_id));
                            if (M02 != null) {
                                mm9.q("DiscussionGroupHelp", null, 2131751341, new Object[]{M02.title}, textView);
                            }
                        }
                        frameLayout.addView(textView, uxe.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                        frameLayout.setTag(-33024);
                        sm6Var = frameLayout;
                    } else {
                        if (z) {
                            chat = (TLRPC.Chat) pb2Var.w.get(0);
                        } else {
                            chat = pb2Var.f;
                        }
                        lb2 lb2Var = new lb2(this, context, chat, chat);
                        pb2Var.E = lb2Var;
                        sm6Var = lb2Var;
                    }
                } else {
                    sm6Var = new pm6(context);
                }
            } else {
                sm6Var = new lqb(context);
            }
        } else {
            sm6Var = new sm6(this.c, 6, 2, false, null);
        }
        return new yc9(sm6Var);
    }
}
