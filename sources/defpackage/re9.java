package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class re9 extends LinearLayout {
    public static final int c = 0;
    public TLRPC.RequestPeerType a;
    public ArrayList b;

    public final void a(Boolean bool, int i, int i2) {
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            ArrayList arrayList = this.b;
            if (booleanValue) {
                arrayList.add(se9.a(hm.S2(nd6.M0(i, null))));
            } else {
                arrayList.add(se9.a(hm.S2(nd6.M0(i2, null))));
            }
        }
    }

    public void set(TLRPC.RequestPeerType requestPeerType) {
        int i;
        String M0;
        int i2;
        ArrayList arrayList = this.b;
        if (this.a != requestPeerType) {
            this.a = requestPeerType;
            removeAllViews();
            arrayList.clear();
            if (requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) {
                a(((TLRPC.TL_requestPeerTypeUser) requestPeerType).premium, 2131747034, 2131747035);
            } else {
                boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
                if (z) {
                    a(requestPeerType.has_username, 2131747042, 2131747043);
                    Boolean bool = requestPeerType.bot_participant;
                    if (bool != null && bool.booleanValue()) {
                        arrayList.add(se9.a(hm.S2(nd6.M0(2131747045, null))));
                    }
                    Boolean bool2 = requestPeerType.creator;
                    if (bool2 != null && bool2.booleanValue()) {
                        arrayList.add(se9.a(hm.S2(nd6.M0(2131747044, null))));
                    }
                } else {
                    a(requestPeerType.has_username, 2131747036, 2131747037);
                    a(requestPeerType.forum, 2131747040, 2131747041);
                    Boolean bool3 = requestPeerType.bot_participant;
                    if (bool3 != null && bool3.booleanValue()) {
                        arrayList.add(se9.a(hm.S2(nd6.M0(2131747039, null))));
                    }
                    Boolean bool4 = requestPeerType.creator;
                    if (bool4 != null && bool4.booleanValue()) {
                        arrayList.add(se9.a(hm.S2(nd6.M0(2131747038, null))));
                    }
                }
                Boolean bool5 = requestPeerType.creator;
                if (bool5 == null || !bool5.booleanValue()) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.user_admin_rights;
                    SpannableStringBuilder S2 = hm.S2(nd6.M0(2131747032, null));
                    SpannableStringBuilder S22 = hm.S2(nd6.M0(2131747033, null));
                    if (tL_chatAdminRights != null) {
                        ArrayList arrayList2 = new ArrayList();
                        if (tL_chatAdminRights.change_info) {
                            if (z) {
                                M0 = nd6.M0(2131751257, null);
                            } else {
                                M0 = nd6.M0(2131751256, null);
                            }
                            ow6.q(1, M0, arrayList2);
                        }
                        if (tL_chatAdminRights.post_messages && z) {
                            ow6.q(1, nd6.M0(2131751245, null), arrayList2);
                        }
                        if (tL_chatAdminRights.edit_messages && z) {
                            ow6.q(1, nd6.M0(2131751252, null), arrayList2);
                        }
                        if (tL_chatAdminRights.delete_messages) {
                            if (z) {
                                i = 2131751254;
                            } else {
                                i = 2131751249;
                            }
                            ow6.q(1, nd6.M0(i, null), arrayList2);
                        }
                        if (tL_chatAdminRights.ban_users && !z) {
                            ow6.q(1, nd6.M0(2131751261, null), arrayList2);
                        }
                        if (tL_chatAdminRights.invite_users) {
                            ow6.q(1, nd6.M0(2131751263, null), arrayList2);
                        }
                        if (tL_chatAdminRights.pin_messages && !z) {
                            ow6.q(1, nd6.M0(2131751246, null), arrayList2);
                        }
                        if (tL_chatAdminRights.add_admins) {
                            ow6.q(1, nd6.M0(2131751264, null), arrayList2);
                        }
                        if (tL_chatAdminRights.anonymous && !z) {
                            ow6.q(1, nd6.M0(2131751236, null), arrayList2);
                        }
                        if (tL_chatAdminRights.manage_call) {
                            ow6.q(1, nd6.M0(2131744526, null), arrayList2);
                        }
                        if (tL_chatAdminRights.manage_topics && !z) {
                            ow6.q(1, nd6.M0(2131748414, null), arrayList2);
                        }
                        if (arrayList2.size() == 1) {
                            arrayList.add(se9.a(TextUtils.concat(S22, " ", ((se9) arrayList2.get(0)).b)));
                        } else if (!arrayList2.isEmpty()) {
                            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(S2);
                            valueOf.append((CharSequence) " ");
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                if (i3 > 0) {
                                    valueOf.append((CharSequence) ", ");
                                }
                                valueOf.append((CharSequence) ((se9) arrayList2.get(i3)).b.toString().toLowerCase());
                            }
                            valueOf.append((CharSequence) ".");
                            arrayList.add(se9.a(valueOf));
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                fh5 fh5Var = new fh5(getContext(), 20);
                fh5Var.setText(nd6.M0(2131747031, null));
                int i4 = brb.d6;
                asb.h(i4, null, fh5Var);
                addView(fh5Var, dve.o(-1, -2));
                View el4Var = new el4(getContext(), 9, (byte) 1);
                el4Var.setBackground(null);
                asb.h(i4, null, el4Var);
                addView(el4Var, dve.o(-1, -2));
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList.get(i5);
                    i5++;
                    se9 se9Var = (se9) obj;
                    Context context = getContext();
                    u1 u1Var = new u1((byte) 8, context, false);
                    asb.h(brb.d6, null, u1Var);
                    u1Var.setOrientation(0);
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    if (se9Var.a <= 0) {
                        i2 = 2131231627;
                    } else {
                        i2 = 2131231628;
                    }
                    imageView.setImageResource(i2);
                    asb.s(imageView, brb.L6, null, PorterDuff.Mode.MULTIPLY);
                    u1Var.addView(imageView, dve.q(20, 20, 0.0f, 51, ((se9Var.a ? 1 : 0) << 4) + 17, -1, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 14.0f);
                    asb.X(textView, brb.z6, null);
                    textView.setSingleLine(false);
                    textView.setText(se9Var.b);
                    u1Var.addView(textView, dve.t(-1, -2, 1, 6, 4, 24, 4));
                    addView(u1Var, dve.o(-1, -2));
                }
                int i6 = brb.d6;
                View el4Var2 = new el4(getContext(), 12, (byte) 1);
                el4Var2.setBackground(null);
                asb.h(i6, null, el4Var2);
                addView(el4Var2, dve.o(-1, -2));
                Drawable W0 = brb.W0(getContext(), 2131231234, brb.b7);
                View el4Var3 = new el4(getContext(), 12, (byte) 1);
                el4Var3.setBackground(W0);
                addView(el4Var3, dve.o(-1, -2));
            }
        }
    }
}
