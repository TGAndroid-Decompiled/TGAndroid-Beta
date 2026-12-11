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
public final class vj9 extends LinearLayout {
    public static final int c = 0;
    public TLRPC.RequestPeerType a;
    public ArrayList b;

    public final void a(Boolean bool, int i, int i2) {
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            ArrayList arrayList = this.b;
            if (booleanValue) {
                arrayList.add(wj9.a(am.V2(jh6.M0(i, null))));
            } else {
                arrayList.add(wj9.a(am.V2(jh6.M0(i2, null))));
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
                a(((TLRPC.TL_requestPeerTypeUser) requestPeerType).premium, 2131746997, 2131746998);
            } else {
                boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
                if (z) {
                    a(requestPeerType.has_username, 2131747005, 2131747006);
                    Boolean bool = requestPeerType.bot_participant;
                    if (bool != null && bool.booleanValue()) {
                        arrayList.add(wj9.a(am.V2(jh6.M0(2131747008, null))));
                    }
                    Boolean bool2 = requestPeerType.creator;
                    if (bool2 != null && bool2.booleanValue()) {
                        arrayList.add(wj9.a(am.V2(jh6.M0(2131747007, null))));
                    }
                } else {
                    a(requestPeerType.has_username, 2131746999, 2131747000);
                    a(requestPeerType.forum, 2131747003, 2131747004);
                    Boolean bool3 = requestPeerType.bot_participant;
                    if (bool3 != null && bool3.booleanValue()) {
                        arrayList.add(wj9.a(am.V2(jh6.M0(2131747002, null))));
                    }
                    Boolean bool4 = requestPeerType.creator;
                    if (bool4 != null && bool4.booleanValue()) {
                        arrayList.add(wj9.a(am.V2(jh6.M0(2131747001, null))));
                    }
                }
                Boolean bool5 = requestPeerType.creator;
                if (bool5 == null || !bool5.booleanValue()) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.user_admin_rights;
                    SpannableStringBuilder V2 = am.V2(jh6.M0(2131746995, null));
                    SpannableStringBuilder V22 = am.V2(jh6.M0(2131746996, null));
                    if (tL_chatAdminRights != null) {
                        ArrayList arrayList2 = new ArrayList();
                        if (tL_chatAdminRights.change_info) {
                            if (z) {
                                M0 = jh6.M0(2131751283, null);
                            } else {
                                M0 = jh6.M0(2131751282, null);
                            }
                            xz6.q(1, M0, arrayList2);
                        }
                        if (tL_chatAdminRights.post_messages && z) {
                            xz6.q(1, jh6.M0(2131751271, null), arrayList2);
                        }
                        if (tL_chatAdminRights.edit_messages && z) {
                            xz6.q(1, jh6.M0(2131751278, null), arrayList2);
                        }
                        if (tL_chatAdminRights.delete_messages) {
                            if (z) {
                                i = 2131751280;
                            } else {
                                i = 2131751275;
                            }
                            xz6.q(1, jh6.M0(i, null), arrayList2);
                        }
                        if (tL_chatAdminRights.ban_users && !z) {
                            xz6.q(1, jh6.M0(2131751287, null), arrayList2);
                        }
                        if (tL_chatAdminRights.invite_users) {
                            xz6.q(1, jh6.M0(2131751289, null), arrayList2);
                        }
                        if (tL_chatAdminRights.pin_messages && !z) {
                            xz6.q(1, jh6.M0(2131751272, null), arrayList2);
                        }
                        if (tL_chatAdminRights.add_admins) {
                            xz6.q(1, jh6.M0(2131751290, null), arrayList2);
                        }
                        if (tL_chatAdminRights.anonymous && !z) {
                            xz6.q(1, jh6.M0(2131751262, null), arrayList2);
                        }
                        if (tL_chatAdminRights.manage_call) {
                            xz6.q(1, jh6.M0(2131744477, null), arrayList2);
                        }
                        if (tL_chatAdminRights.manage_topics && !z) {
                            xz6.q(1, jh6.M0(2131748419, null), arrayList2);
                        }
                        if (arrayList2.size() == 1) {
                            arrayList.add(wj9.a(TextUtils.concat(V22, " ", ((wj9) arrayList2.get(0)).b)));
                        } else if (!arrayList2.isEmpty()) {
                            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(V2);
                            valueOf.append((CharSequence) " ");
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                if (i3 > 0) {
                                    valueOf.append((CharSequence) ", ");
                                }
                                valueOf.append((CharSequence) ((wj9) arrayList2.get(i3)).b.toString().toLowerCase());
                            }
                            valueOf.append((CharSequence) ".");
                            arrayList.add(wj9.a(valueOf));
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                yk5 yk5Var = new yk5(getContext(), 20);
                yk5Var.setText(jh6.M0(2131746994, null));
                int i4 = jwb.d6;
                hxb.h(i4, null, yk5Var);
                addView(yk5Var, b1f.o(-1, -2));
                View hn4Var = new hn4(getContext(), 9, (byte) 1);
                hn4Var.setBackground(null);
                hxb.h(i4, null, hn4Var);
                addView(hn4Var, b1f.o(-1, -2));
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList.get(i5);
                    i5++;
                    wj9 wj9Var = (wj9) obj;
                    Context context = getContext();
                    u1 u1Var = new u1((byte) 8, context, false);
                    hxb.h(jwb.d6, null, u1Var);
                    u1Var.setOrientation(0);
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    if (wj9Var.a <= 0) {
                        i2 = 2131231629;
                    } else {
                        i2 = 2131231630;
                    }
                    imageView.setImageResource(i2);
                    hxb.s(imageView, jwb.L6, null, PorterDuff.Mode.MULTIPLY);
                    u1Var.addView(imageView, b1f.q(20, 20, 0.0f, 51, ((wj9Var.a ? 1 : 0) << 4) + 17, -1, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 14.0f);
                    hxb.X(textView, jwb.z6, null);
                    textView.setSingleLine(false);
                    textView.setText(wj9Var.b);
                    u1Var.addView(textView, b1f.t(-1, -2, 1, 6, 4, 24, 4));
                    addView(u1Var, b1f.o(-1, -2));
                }
                int i6 = jwb.d6;
                View hn4Var2 = new hn4(getContext(), 12, (byte) 1);
                hn4Var2.setBackground(null);
                hxb.h(i6, null, hn4Var2);
                addView(hn4Var2, b1f.o(-1, -2));
                Drawable X0 = jwb.X0(getContext(), 2131231236, jwb.b7);
                View hn4Var3 = new hn4(getContext(), 12, (byte) 1);
                hn4Var3.setBackground(X0);
                addView(hn4Var3, b1f.o(-1, -2));
            }
        }
    }
}
