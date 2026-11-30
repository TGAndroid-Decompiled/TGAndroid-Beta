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
public final class of9 extends LinearLayout {
    public static final int c = 0;
    public TLRPC.RequestPeerType a;
    public ArrayList b;

    public final void a(Boolean bool, int i, int i2) {
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            ArrayList arrayList = this.b;
            if (booleanValue) {
                arrayList.add(pf9.a(hl.T2(xd6.M0(i, null))));
            } else {
                arrayList.add(pf9.a(hl.T2(xd6.M0(i2, null))));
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
                a(((TLRPC.TL_requestPeerTypeUser) requestPeerType).premium, 2131747058, 2131747059);
            } else {
                boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
                if (z) {
                    a(requestPeerType.has_username, 2131747066, 2131747067);
                    Boolean bool = requestPeerType.bot_participant;
                    if (bool != null && bool.booleanValue()) {
                        arrayList.add(pf9.a(hl.T2(xd6.M0(2131747069, null))));
                    }
                    Boolean bool2 = requestPeerType.creator;
                    if (bool2 != null && bool2.booleanValue()) {
                        arrayList.add(pf9.a(hl.T2(xd6.M0(2131747068, null))));
                    }
                } else {
                    a(requestPeerType.has_username, 2131747060, 2131747061);
                    a(requestPeerType.forum, 2131747064, 2131747065);
                    Boolean bool3 = requestPeerType.bot_participant;
                    if (bool3 != null && bool3.booleanValue()) {
                        arrayList.add(pf9.a(hl.T2(xd6.M0(2131747063, null))));
                    }
                    Boolean bool4 = requestPeerType.creator;
                    if (bool4 != null && bool4.booleanValue()) {
                        arrayList.add(pf9.a(hl.T2(xd6.M0(2131747062, null))));
                    }
                }
                Boolean bool5 = requestPeerType.creator;
                if (bool5 == null || !bool5.booleanValue()) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.user_admin_rights;
                    SpannableStringBuilder T2 = hl.T2(xd6.M0(2131747056, null));
                    SpannableStringBuilder T22 = hl.T2(xd6.M0(2131747057, null));
                    if (tL_chatAdminRights != null) {
                        ArrayList arrayList2 = new ArrayList();
                        if (tL_chatAdminRights.change_info) {
                            if (z) {
                                M0 = xd6.M0(2131751281, null);
                            } else {
                                M0 = xd6.M0(2131751280, null);
                            }
                            uv6.r(1, M0, arrayList2);
                        }
                        if (tL_chatAdminRights.post_messages && z) {
                            uv6.r(1, xd6.M0(2131751269, null), arrayList2);
                        }
                        if (tL_chatAdminRights.edit_messages && z) {
                            uv6.r(1, xd6.M0(2131751276, null), arrayList2);
                        }
                        if (tL_chatAdminRights.delete_messages) {
                            if (z) {
                                i = 2131751278;
                            } else {
                                i = 2131751273;
                            }
                            uv6.r(1, xd6.M0(i, null), arrayList2);
                        }
                        if (tL_chatAdminRights.ban_users && !z) {
                            uv6.r(1, xd6.M0(2131751285, null), arrayList2);
                        }
                        if (tL_chatAdminRights.invite_users) {
                            uv6.r(1, xd6.M0(2131751287, null), arrayList2);
                        }
                        if (tL_chatAdminRights.pin_messages && !z) {
                            uv6.r(1, xd6.M0(2131751270, null), arrayList2);
                        }
                        if (tL_chatAdminRights.add_admins) {
                            uv6.r(1, xd6.M0(2131751288, null), arrayList2);
                        }
                        if (tL_chatAdminRights.anonymous && !z) {
                            uv6.r(1, xd6.M0(2131751260, null), arrayList2);
                        }
                        if (tL_chatAdminRights.manage_call) {
                            uv6.r(1, xd6.M0(2131744550, null), arrayList2);
                        }
                        if (tL_chatAdminRights.manage_topics && !z) {
                            uv6.r(1, xd6.M0(2131748438, null), arrayList2);
                        }
                        if (arrayList2.size() == 1) {
                            arrayList.add(pf9.a(TextUtils.concat(T22, " ", ((pf9) arrayList2.get(0)).b)));
                        } else if (!arrayList2.isEmpty()) {
                            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(T2);
                            valueOf.append((CharSequence) " ");
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                if (i3 > 0) {
                                    valueOf.append((CharSequence) ", ");
                                }
                                valueOf.append((CharSequence) ((pf9) arrayList2.get(i3)).b.toString().toLowerCase());
                            }
                            valueOf.append((CharSequence) ".");
                            arrayList.add(pf9.a(valueOf));
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                oh5 oh5Var = new oh5(getContext(), 20);
                oh5Var.setText(xd6.M0(2131747055, null));
                int i4 = xrb.d6;
                vsb.h(i4, null, oh5Var);
                addView(oh5Var, rwe.o(-1, -2));
                View bl4Var = new bl4(getContext(), 9, (byte) 1);
                bl4Var.setBackground(null);
                vsb.h(i4, null, bl4Var);
                addView(bl4Var, rwe.o(-1, -2));
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList.get(i5);
                    i5++;
                    pf9 pf9Var = (pf9) obj;
                    Context context = getContext();
                    u1 u1Var = new u1((byte) 8, context, false);
                    vsb.h(xrb.d6, null, u1Var);
                    u1Var.setOrientation(0);
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    if (pf9Var.a <= 0) {
                        i2 = 2131231629;
                    } else {
                        i2 = 2131231630;
                    }
                    imageView.setImageResource(i2);
                    vsb.s(imageView, xrb.L6, null, PorterDuff.Mode.MULTIPLY);
                    u1Var.addView(imageView, rwe.q(20, 20, 0.0f, 51, ((pf9Var.a ? 1 : 0) << 4) + 17, -1, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 14.0f);
                    vsb.X(textView, xrb.z6, null);
                    textView.setSingleLine(false);
                    textView.setText(pf9Var.b);
                    u1Var.addView(textView, rwe.t(-1, -2, 1, 6, 4, 24, 4));
                    addView(u1Var, rwe.o(-1, -2));
                }
                int i6 = xrb.d6;
                View bl4Var2 = new bl4(getContext(), 12, (byte) 1);
                bl4Var2.setBackground(null);
                vsb.h(i6, null, bl4Var2);
                addView(bl4Var2, rwe.o(-1, -2));
                Drawable W0 = xrb.W0(getContext(), 2131231236, xrb.b7);
                View bl4Var3 = new bl4(getContext(), 12, (byte) 1);
                bl4Var3.setBackground(W0);
                addView(bl4Var3, rwe.o(-1, -2));
            }
        }
    }
}
