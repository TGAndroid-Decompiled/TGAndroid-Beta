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
public final class ek9 extends LinearLayout {
    public static final int c = 0;
    public TLRPC.RequestPeerType a;
    public ArrayList b;

    public final void a(Boolean bool, int i, int i2) {
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            ArrayList arrayList = this.b;
            if (booleanValue) {
                arrayList.add(fk9.a(bm.V2(kh6.M0(i, null))));
            } else {
                arrayList.add(fk9.a(bm.V2(kh6.M0(i2, null))));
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
                a(((TLRPC.TL_requestPeerTypeUser) requestPeerType).premium, 2131747005, 2131747006);
            } else {
                boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
                if (z) {
                    a(requestPeerType.has_username, 2131747013, 2131747014);
                    Boolean bool = requestPeerType.bot_participant;
                    if (bool != null && bool.booleanValue()) {
                        arrayList.add(fk9.a(bm.V2(kh6.M0(2131747016, null))));
                    }
                    Boolean bool2 = requestPeerType.creator;
                    if (bool2 != null && bool2.booleanValue()) {
                        arrayList.add(fk9.a(bm.V2(kh6.M0(2131747015, null))));
                    }
                } else {
                    a(requestPeerType.has_username, 2131747007, 2131747008);
                    a(requestPeerType.forum, 2131747011, 2131747012);
                    Boolean bool3 = requestPeerType.bot_participant;
                    if (bool3 != null && bool3.booleanValue()) {
                        arrayList.add(fk9.a(bm.V2(kh6.M0(2131747010, null))));
                    }
                    Boolean bool4 = requestPeerType.creator;
                    if (bool4 != null && bool4.booleanValue()) {
                        arrayList.add(fk9.a(bm.V2(kh6.M0(2131747009, null))));
                    }
                }
                Boolean bool5 = requestPeerType.creator;
                if (bool5 == null || !bool5.booleanValue()) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.user_admin_rights;
                    SpannableStringBuilder V2 = bm.V2(kh6.M0(2131747003, null));
                    SpannableStringBuilder V22 = bm.V2(kh6.M0(2131747004, null));
                    if (tL_chatAdminRights != null) {
                        ArrayList arrayList2 = new ArrayList();
                        if (tL_chatAdminRights.change_info) {
                            if (z) {
                                M0 = kh6.M0(2131751282, null);
                            } else {
                                M0 = kh6.M0(2131751281, null);
                            }
                            j07.q(1, M0, arrayList2);
                        }
                        if (tL_chatAdminRights.post_messages && z) {
                            j07.q(1, kh6.M0(2131751270, null), arrayList2);
                        }
                        if (tL_chatAdminRights.edit_messages && z) {
                            j07.q(1, kh6.M0(2131751277, null), arrayList2);
                        }
                        if (tL_chatAdminRights.delete_messages) {
                            if (z) {
                                i = 2131751279;
                            } else {
                                i = 2131751274;
                            }
                            j07.q(1, kh6.M0(i, null), arrayList2);
                        }
                        if (tL_chatAdminRights.ban_users && !z) {
                            j07.q(1, kh6.M0(2131751286, null), arrayList2);
                        }
                        if (tL_chatAdminRights.invite_users) {
                            j07.q(1, kh6.M0(2131751288, null), arrayList2);
                        }
                        if (tL_chatAdminRights.pin_messages && !z) {
                            j07.q(1, kh6.M0(2131751271, null), arrayList2);
                        }
                        if (tL_chatAdminRights.add_admins) {
                            j07.q(1, kh6.M0(2131751289, null), arrayList2);
                        }
                        if (tL_chatAdminRights.anonymous && !z) {
                            j07.q(1, kh6.M0(2131751261, null), arrayList2);
                        }
                        if (tL_chatAdminRights.manage_call) {
                            j07.q(1, kh6.M0(2131744491, null), arrayList2);
                        }
                        if (tL_chatAdminRights.manage_topics && !z) {
                            j07.q(1, kh6.M0(2131748427, null), arrayList2);
                        }
                        if (arrayList2.size() == 1) {
                            arrayList.add(fk9.a(TextUtils.concat(V22, " ", ((fk9) arrayList2.get(0)).b)));
                        } else if (!arrayList2.isEmpty()) {
                            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(V2);
                            valueOf.append((CharSequence) " ");
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                if (i3 > 0) {
                                    valueOf.append((CharSequence) ", ");
                                }
                                valueOf.append((CharSequence) ((fk9) arrayList2.get(i3)).b.toString().toLowerCase());
                            }
                            valueOf.append((CharSequence) ".");
                            arrayList.add(fk9.a(valueOf));
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                zk5 zk5Var = new zk5(getContext(), 20);
                zk5Var.setText(kh6.M0(2131747002, null));
                int i4 = nwb.d6;
                lxb.h(i4, null, zk5Var);
                addView(zk5Var, k1f.o(-1, -2));
                View in4Var = new in4(getContext(), 9, (byte) 1);
                in4Var.setBackground(null);
                lxb.h(i4, null, in4Var);
                addView(in4Var, k1f.o(-1, -2));
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList.get(i5);
                    i5++;
                    fk9 fk9Var = (fk9) obj;
                    Context context = getContext();
                    u1 u1Var = new u1((byte) 8, context, false);
                    lxb.h(nwb.d6, null, u1Var);
                    u1Var.setOrientation(0);
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    if (fk9Var.a <= 0) {
                        i2 = 2131231629;
                    } else {
                        i2 = 2131231630;
                    }
                    imageView.setImageResource(i2);
                    lxb.s(imageView, nwb.L6, null, PorterDuff.Mode.MULTIPLY);
                    u1Var.addView(imageView, k1f.q(20, 20, 0.0f, 51, ((fk9Var.a ? 1 : 0) << 4) + 17, -1, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 14.0f);
                    lxb.X(textView, nwb.z6, null);
                    textView.setSingleLine(false);
                    textView.setText(fk9Var.b);
                    u1Var.addView(textView, k1f.t(-1, -2, 1, 6, 4, 24, 4));
                    addView(u1Var, k1f.o(-1, -2));
                }
                int i6 = nwb.d6;
                View in4Var2 = new in4(getContext(), 12, (byte) 1);
                in4Var2.setBackground(null);
                lxb.h(i6, null, in4Var2);
                addView(in4Var2, k1f.o(-1, -2));
                Drawable X0 = nwb.X0(getContext(), 2131231236, nwb.b7);
                View in4Var3 = new in4(getContext(), 12, (byte) 1);
                in4Var3.setBackground(X0);
                addView(in4Var3, k1f.o(-1, -2));
            }
        }
    }
}
