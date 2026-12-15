package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class mc2 extends zf9 {
    public final Context c;
    public final pc2 d;

    public mc2(pc2 pc2Var, Context context) {
        this.d = pc2Var;
        this.c = context;
    }

    @Override
    public final void A(bh9 bh9Var) {
        View view = bh9Var.a;
        if (view instanceof cq6) {
            ((cq6) view).a();
        }
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
        if (i != 0 && i != 2) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        pc2 pc2Var = this.d;
        if (pc2Var.x && !pc2Var.y) {
            return 0;
        }
        return pc2Var.N;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 3;
        }
        pc2 pc2Var = this.d;
        if (i != pc2Var.G && i != pc2Var.J) {
            if (i >= pc2Var.H && i < pc2Var.I) {
                return 0;
            }
            if (i == pc2Var.L) {
                return 4;
            }
            return 1;
        }
        return 2;
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        String j;
        pc2 pc2Var = this.d;
        boolean z = pc2Var.s;
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        boolean z2 = false;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    zp6 zp6Var = (zp6) view;
                    if (z) {
                        if (pc2Var.h.linked_chat_id != 0) {
                            int i3 = vxb.j7;
                            zp6Var.a(i3, i3);
                            zp6Var.b(2131232338, 5, fi6.M0(2131751330, null), false);
                            return;
                        }
                        zp6Var.a(vxb.p6, vxb.o6);
                        zp6Var.b(2131232185, 5, fi6.M0(2131751344, null), true);
                        return;
                    }
                    int i4 = vxb.j7;
                    zp6Var.a(i4, i4);
                    zp6Var.b(2131232338, 5, fi6.M0(2131751332, null), false);
                    return;
                }
                return;
            }
            fvb fvbVar = (fvb) view;
            if (i == pc2Var.M) {
                fvbVar.setText(fi6.M0(2131752263, null));
                return;
            } else if (i == pc2Var.K) {
                if (z) {
                    fvbVar.setText(fi6.M0(2131751346, null));
                    return;
                } else {
                    fvbVar.setText(fi6.M0(2131751342, null));
                    return;
                }
            } else {
                return;
            }
        }
        cq6 cq6Var = (cq6) view;
        cq6Var.setTag(Integer.valueOf(i));
        TLRPC.Chat chat = (TLRPC.Chat) pc2Var.w.get(i - pc2Var.H);
        String K = bf2.K(chat, false);
        if (TextUtils.isEmpty(K)) {
            j = null;
        } else {
            j = o40.j("@", K);
        }
        if (i != pc2Var.I - 1 || pc2Var.h.linked_chat_id != 0) {
            z2 = true;
        }
        cq6Var.c(chat, null, j, z2);
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        FrameLayout cq6Var;
        TLRPC.Chat chat;
        pc2 pc2Var = this.d;
        boolean z = pc2Var.s;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        FrameLayout frameLayout = new FrameLayout(context);
                        ?? linearLayout = new LinearLayout(context);
                        linearLayout.c = wkc.t0;
                        linearLayout.setPadding(0, bm.M(12.0f), 0, bm.M(12.0f));
                        linearLayout.setOrientation(1);
                        mf0 mf0Var = new mf0(context);
                        linearLayout.a = mf0Var;
                        ph6 ph6Var = new ph6(mf0Var, "M476.1,397.4c25.8-47.2,0.3-105.9-50.9-120c-2.5-6.9-7.8-12.7-15-16.4l0.4-229.4c0-12.3-10-22.4-22.4-22.4H128.5c-12.3,0-22.4,10-22.4,22.4l-0.4,229.8v0c0,6.7,2.9,12.6,7.6,16.7c-51.6,15.9-79.2,77.2-48.1,116.4c-8.7,11.7-13.4,27.5-14,47.2c-1.7,34.5,21.6,45.8,55.9,45.8c52.3,0,99.1,4.6,105.1-36.2c16.5,0.9,7.1-37.3-6.5-53.3c18.4-22.4,18.3-52.9,4.9-78.2c-0.7-5.3-3.8-9.8-8.1-12.6c-1.5-2-1.6-2-2.1-2.7c0.2-1,1.2-11.8-3.4-20.9h138.5c-4.8,8.8-4.7,17-2.9,22.1c-5.3,4.8-6.8,12.3-5.2,17c-11.4,24.9-10,53.8,4.3,77.5c-6.8,9.7-11.2,21.7-12.6,31.6c-0.2-0.2-0.4-0.3-0.6-0.5c0.8-3.3,0.4-6.4-1.3-7.8c9.3-12.1-4.5-29.2-17-21.7c-3.8-2.8-10.6-3.2-18.1-0.5c-2.4-10.6-21.1-10.6-28.6-1c-1.3,0.3-2.9,0.8-4.5,1.9c-5.2-0.9-10.9,0.1-14.1,4.4c-6.9,3-9.5,10.4-7.8,17c-0.9,1.8-1.1,4-0.8,6.3c-1.6,1.2-2.3,3.1-2,4.9c0.1,0.6,10.4,56.6,11.2,62c0.3,1.8,1.5,3.2,3.1,3.9c8.7,3.4,12,3.8,30.1,9.4c2.7,0.8,2.4,0.8,6.7-0.1c16.4-3.5,30.2-8.9,30.8-9.2c1.6-0.6,2.7-2,3.1-3.7c0.1-0.4,6.8-36.5,10-53.2c0.9,4.2,3.3,7.3,7.4,7.5c1.2,7.8,4.4,14.5,9.5,19.9c16.4,17.3,44.9,15.7,64.9,16.1c38.3,0.8,74.5,1.5,84.4-24.4C488.9,453.5,491.3,421.3,476.1,397.4z", bm.M(104.0f), bm.M(104.0f));
                        linearLayout.b = ph6Var;
                        mf0Var.setImageDrawable(ph6Var);
                        linearLayout.addView(mf0Var, x2f.t(104, 104, 49, 0, 2, 0, 0));
                        frameLayout.addView((View) linearLayout, x2f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                        TextView textView = new TextView(context);
                        xyb.X(textView, vxb.a9, null);
                        textView.setTextSize(1, 14.0f);
                        textView.setGravity(17);
                        if (z) {
                            TLRPC.ChatFull chatFull = pc2Var.h;
                            if (chatFull != null && chatFull.linked_chat_id != 0) {
                                TLRPC.Chat M0 = pc2Var.getMessagesController().M0(Long.valueOf(pc2Var.h.linked_chat_id));
                                if (M0 != null) {
                                    ms9.q("DiscussionChannelGroupSetHelp2", null, 2131751347, new Object[]{M0.title}, textView);
                                }
                            } else {
                                textView.setText(fi6.M0(2131751345, null));
                            }
                        } else {
                            TLRPC.Chat M02 = pc2Var.getMessagesController().M0(Long.valueOf(pc2Var.h.linked_chat_id));
                            if (M02 != null) {
                                ms9.q("DiscussionGroupHelp", null, 2131751343, new Object[]{M02.title}, textView);
                            }
                        }
                        frameLayout.addView(textView, x2f.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                        frameLayout.setTag(-33024);
                        cq6Var = frameLayout;
                    } else {
                        if (z) {
                            chat = (TLRPC.Chat) pc2Var.w.get(0);
                        } else {
                            chat = pc2Var.f;
                        }
                        lc2 lc2Var = new lc2(this, context, chat, chat);
                        pc2Var.E = lc2Var;
                        cq6Var = lc2Var;
                    }
                } else {
                    cq6Var = new zp6(context, null);
                }
            } else {
                cq6Var = new fvb(context);
            }
        } else {
            cq6Var = new cq6(this.c, 6, 2, false, null);
        }
        return new bh9(cq6Var);
    }
}
