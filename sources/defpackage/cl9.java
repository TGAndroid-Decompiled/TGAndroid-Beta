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
public final class cl9 extends LinearLayout {
    public static final int c = 0;
    public TLRPC.RequestPeerType a;
    public ArrayList b;

    public final void a(Boolean bool, int i, int i2) {
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            ArrayList arrayList = this.b;
            if (booleanValue) {
                arrayList.add(dl9.a(bm.V2(ki6.M0(i, null))));
            } else {
                arrayList.add(dl9.a(bm.V2(ki6.M0(i2, null))));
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
                a(((TLRPC.TL_requestPeerTypeUser) requestPeerType).premium, 2131746981, 2131746982);
            } else {
                boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
                if (z) {
                    a(requestPeerType.has_username, 2131746989, 2131746990);
                    Boolean bool = requestPeerType.bot_participant;
                    if (bool != null && bool.booleanValue()) {
                        arrayList.add(dl9.a(bm.V2(ki6.M0(2131746992, null))));
                    }
                    Boolean bool2 = requestPeerType.creator;
                    if (bool2 != null && bool2.booleanValue()) {
                        arrayList.add(dl9.a(bm.V2(ki6.M0(2131746991, null))));
                    }
                } else {
                    a(requestPeerType.has_username, 2131746983, 2131746984);
                    a(requestPeerType.forum, 2131746987, 2131746988);
                    Boolean bool3 = requestPeerType.bot_participant;
                    if (bool3 != null && bool3.booleanValue()) {
                        arrayList.add(dl9.a(bm.V2(ki6.M0(2131746986, null))));
                    }
                    Boolean bool4 = requestPeerType.creator;
                    if (bool4 != null && bool4.booleanValue()) {
                        arrayList.add(dl9.a(bm.V2(ki6.M0(2131746985, null))));
                    }
                }
                Boolean bool5 = requestPeerType.creator;
                if (bool5 == null || !bool5.booleanValue()) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.user_admin_rights;
                    SpannableStringBuilder V2 = bm.V2(ki6.M0(2131746979, null));
                    SpannableStringBuilder V22 = bm.V2(ki6.M0(2131746980, null));
                    if (tL_chatAdminRights != null) {
                        ArrayList arrayList2 = new ArrayList();
                        if (tL_chatAdminRights.change_info) {
                            if (z) {
                                M0 = ki6.M0(2131751283, null);
                            } else {
                                M0 = ki6.M0(2131751282, null);
                            }
                            g37.q(1, M0, arrayList2);
                        }
                        if (tL_chatAdminRights.post_messages && z) {
                            g37.q(1, ki6.M0(2131751271, null), arrayList2);
                        }
                        if (tL_chatAdminRights.edit_messages && z) {
                            g37.q(1, ki6.M0(2131751278, null), arrayList2);
                        }
                        if (tL_chatAdminRights.delete_messages) {
                            if (z) {
                                i = 2131751280;
                            } else {
                                i = 2131751275;
                            }
                            g37.q(1, ki6.M0(i, null), arrayList2);
                        }
                        if (tL_chatAdminRights.ban_users && !z) {
                            g37.q(1, ki6.M0(2131751287, null), arrayList2);
                        }
                        if (tL_chatAdminRights.invite_users) {
                            g37.q(1, ki6.M0(2131751289, null), arrayList2);
                        }
                        if (tL_chatAdminRights.pin_messages && !z) {
                            g37.q(1, ki6.M0(2131751272, null), arrayList2);
                        }
                        if (tL_chatAdminRights.add_admins) {
                            g37.q(1, ki6.M0(2131751290, null), arrayList2);
                        }
                        if (tL_chatAdminRights.anonymous && !z) {
                            g37.q(1, ki6.M0(2131751262, null), arrayList2);
                        }
                        if (tL_chatAdminRights.manage_call) {
                            g37.q(1, ki6.M0(2131744461, null), arrayList2);
                        }
                        if (tL_chatAdminRights.manage_topics && !z) {
                            g37.q(1, ki6.M0(2131748410, null), arrayList2);
                        }
                        if (arrayList2.size() == 1) {
                            arrayList.add(dl9.a(TextUtils.concat(V22, " ", ((dl9) arrayList2.get(0)).b)));
                        } else if (!arrayList2.isEmpty()) {
                            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(V2);
                            valueOf.append((CharSequence) " ");
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                if (i3 > 0) {
                                    valueOf.append((CharSequence) ", ");
                                }
                                valueOf.append((CharSequence) ((dl9) arrayList2.get(i3)).b.toString().toLowerCase());
                            }
                            valueOf.append((CharSequence) ".");
                            arrayList.add(dl9.a(valueOf));
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                yl5 yl5Var = new yl5(getContext(), 20);
                yl5Var.setText(ki6.M0(2131746978, null));
                int i4 = gyb.X5;
                izb.h(i4, null, yl5Var);
                addView(yl5Var, l3f.o(-1, -2));
                View yn4Var = new yn4(getContext(), 9, (byte) 1);
                yn4Var.setBackground(null);
                izb.h(i4, null, yn4Var);
                addView(yn4Var, l3f.o(-1, -2));
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList.get(i5);
                    i5++;
                    dl9 dl9Var = (dl9) obj;
                    Context context = getContext();
                    u1 u1Var = new u1((byte) 8, context, false);
                    izb.h(gyb.X5, null, u1Var);
                    u1Var.setOrientation(0);
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    if (dl9Var.a <= 0) {
                        i2 = 2131231629;
                    } else {
                        i2 = 2131231630;
                    }
                    imageView.setImageResource(i2);
                    izb.s(imageView, gyb.F6, null, PorterDuff.Mode.MULTIPLY);
                    u1Var.addView(imageView, l3f.q(20, 20, 0.0f, 51, ((dl9Var.a ? 1 : 0) << 4) + 17, -1, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 14.0f);
                    izb.X(textView, gyb.t6, null);
                    textView.setSingleLine(false);
                    textView.setText(dl9Var.b);
                    u1Var.addView(textView, l3f.t(-1, -2, 1, 6, 4, 24, 4));
                    addView(u1Var, l3f.o(-1, -2));
                }
                int i6 = gyb.X5;
                View yn4Var2 = new yn4(getContext(), 12, (byte) 1);
                yn4Var2.setBackground(null);
                izb.h(i6, null, yn4Var2);
                addView(yn4Var2, l3f.o(-1, -2));
                Drawable W0 = gyb.W0(getContext(), 2131231236, gyb.V6);
                View yn4Var3 = new yn4(getContext(), 12, (byte) 1);
                yn4Var3.setBackground(W0);
                addView(yn4Var3, l3f.o(-1, -2));
            }
        }
    }
}
