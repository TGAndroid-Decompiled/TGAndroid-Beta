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
public final class qs9 extends LinearLayout {
    public static final int c = 0;
    public TLRPC.RequestPeerType a;
    public ArrayList b;

    public final void a(Boolean bool, int i, int i2) {
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            ArrayList arrayList = this.b;
            if (booleanValue) {
                arrayList.add(rs9.a(cn.W2(uo6.M0(i, null))));
            } else {
                arrayList.add(rs9.a(cn.W2(uo6.M0(i2, null))));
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
                a(((TLRPC.TL_requestPeerTypeUser) requestPeerType).premium, 2131746904, 2131746905);
            } else {
                boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
                if (z) {
                    a(requestPeerType.has_username, 2131746912, 2131746913);
                    Boolean bool = requestPeerType.bot_participant;
                    if (bool != null && bool.booleanValue()) {
                        arrayList.add(rs9.a(cn.W2(uo6.M0(2131746915, null))));
                    }
                    Boolean bool2 = requestPeerType.creator;
                    if (bool2 != null && bool2.booleanValue()) {
                        arrayList.add(rs9.a(cn.W2(uo6.M0(2131746914, null))));
                    }
                } else {
                    a(requestPeerType.has_username, 2131746906, 2131746907);
                    a(requestPeerType.forum, 2131746910, 2131746911);
                    Boolean bool3 = requestPeerType.bot_participant;
                    if (bool3 != null && bool3.booleanValue()) {
                        arrayList.add(rs9.a(cn.W2(uo6.M0(2131746909, null))));
                    }
                    Boolean bool4 = requestPeerType.creator;
                    if (bool4 != null && bool4.booleanValue()) {
                        arrayList.add(rs9.a(cn.W2(uo6.M0(2131746908, null))));
                    }
                }
                Boolean bool5 = requestPeerType.creator;
                if (bool5 == null || !bool5.booleanValue()) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.user_admin_rights;
                    SpannableStringBuilder W2 = cn.W2(uo6.M0(2131746902, null));
                    SpannableStringBuilder W22 = cn.W2(uo6.M0(2131746903, null));
                    if (tL_chatAdminRights != null) {
                        ArrayList arrayList2 = new ArrayList();
                        if (tL_chatAdminRights.change_info) {
                            if (z) {
                                M0 = uo6.M0(2131751247, null);
                            } else {
                                M0 = uo6.M0(2131751246, null);
                            }
                            hd9.n(1, M0, arrayList2);
                        }
                        if (tL_chatAdminRights.post_messages && z) {
                            hd9.n(1, uo6.M0(2131751235, null), arrayList2);
                        }
                        if (tL_chatAdminRights.edit_messages && z) {
                            hd9.n(1, uo6.M0(2131751242, null), arrayList2);
                        }
                        if (tL_chatAdminRights.delete_messages) {
                            if (z) {
                                i = 2131751244;
                            } else {
                                i = 2131751239;
                            }
                            hd9.n(1, uo6.M0(i, null), arrayList2);
                        }
                        if (tL_chatAdminRights.ban_users && !z) {
                            hd9.n(1, uo6.M0(2131751251, null), arrayList2);
                        }
                        if (tL_chatAdminRights.invite_users) {
                            hd9.n(1, uo6.M0(2131751253, null), arrayList2);
                        }
                        if (tL_chatAdminRights.pin_messages && !z) {
                            hd9.n(1, uo6.M0(2131751236, null), arrayList2);
                        }
                        if (tL_chatAdminRights.add_admins) {
                            hd9.n(1, uo6.M0(2131751254, null), arrayList2);
                        }
                        if (tL_chatAdminRights.anonymous && !z) {
                            hd9.n(1, uo6.M0(2131751226, null), arrayList2);
                        }
                        if (tL_chatAdminRights.manage_call) {
                            hd9.n(1, uo6.M0(2131744354, null), arrayList2);
                        }
                        if (tL_chatAdminRights.manage_topics && !z) {
                            hd9.n(1, uo6.M0(2131748331, null), arrayList2);
                        }
                        if (arrayList2.size() == 1) {
                            arrayList.add(rs9.a(TextUtils.concat(W22, " ", ((rs9) arrayList2.get(0)).b)));
                        } else if (!arrayList2.isEmpty()) {
                            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(W2);
                            valueOf.append((CharSequence) " ");
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                if (i3 > 0) {
                                    valueOf.append((CharSequence) ", ");
                                }
                                valueOf.append((CharSequence) ((rs9) arrayList2.get(i3)).b.toString().toLowerCase());
                            }
                            valueOf.append((CharSequence) ".");
                            arrayList.add(rs9.a(valueOf));
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                tr5 tr5Var = new tr5(getContext(), 20);
                tr5Var.setText(uo6.M0(2131746901, null));
                int i4 = d7c.X5;
                f8c.h(i4, null, tr5Var);
                addView(tr5Var, eff.o(-1, -2));
                View us4Var = new us4(getContext(), 9, (byte) 1);
                us4Var.setBackground(null);
                f8c.h(i4, null, us4Var);
                addView(us4Var, eff.o(-1, -2));
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList.get(i5);
                    i5++;
                    rs9 rs9Var = (rs9) obj;
                    Context context = getContext();
                    t1 t1Var = new t1((byte) 8, context, false);
                    f8c.h(d7c.X5, null, t1Var);
                    t1Var.setOrientation(0);
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    if (rs9Var.a <= 0) {
                        i2 = 2131231632;
                    } else {
                        i2 = 2131231633;
                    }
                    imageView.setImageResource(i2);
                    f8c.s(imageView, d7c.F6, null, PorterDuff.Mode.MULTIPLY);
                    t1Var.addView(imageView, eff.q(20, 20, 0.0f, 51, ((rs9Var.a ? 1 : 0) << 4) + 17, -1, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 14.0f);
                    f8c.X(textView, d7c.t6, null);
                    textView.setSingleLine(false);
                    textView.setText(rs9Var.b);
                    t1Var.addView(textView, eff.t(-1, -2, 1, 6, 4, 24, 4));
                    addView(t1Var, eff.o(-1, -2));
                }
                int i6 = d7c.X5;
                View us4Var2 = new us4(getContext(), 12, (byte) 1);
                us4Var2.setBackground(null);
                f8c.h(i6, null, us4Var2);
                addView(us4Var2, eff.o(-1, -2));
                Drawable Y0 = d7c.Y0(getContext(), 2131231239, d7c.V6);
                View us4Var3 = new us4(getContext(), 12, (byte) 1);
                us4Var3.setBackground(Y0);
                addView(us4Var3, eff.o(-1, -2));
            }
        }
    }
}
