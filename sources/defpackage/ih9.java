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
public final class ih9 extends LinearLayout {
    public static final int c = 0;
    public TLRPC.RequestPeerType a;
    public ArrayList b;

    public final void a(Boolean bool, int i, int i2) {
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            ArrayList arrayList = this.b;
            if (booleanValue) {
                arrayList.add(jh9.a(ol.T2(pf6.M0(i, null))));
            } else {
                arrayList.add(jh9.a(ol.T2(pf6.M0(i2, null))));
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
                a(((TLRPC.TL_requestPeerTypeUser) requestPeerType).premium, 2131747053, 2131747054);
            } else {
                boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
                if (z) {
                    a(requestPeerType.has_username, 2131747061, 2131747062);
                    Boolean bool = requestPeerType.bot_participant;
                    if (bool != null && bool.booleanValue()) {
                        arrayList.add(jh9.a(ol.T2(pf6.M0(2131747064, null))));
                    }
                    Boolean bool2 = requestPeerType.creator;
                    if (bool2 != null && bool2.booleanValue()) {
                        arrayList.add(jh9.a(ol.T2(pf6.M0(2131747063, null))));
                    }
                } else {
                    a(requestPeerType.has_username, 2131747055, 2131747056);
                    a(requestPeerType.forum, 2131747059, 2131747060);
                    Boolean bool3 = requestPeerType.bot_participant;
                    if (bool3 != null && bool3.booleanValue()) {
                        arrayList.add(jh9.a(ol.T2(pf6.M0(2131747058, null))));
                    }
                    Boolean bool4 = requestPeerType.creator;
                    if (bool4 != null && bool4.booleanValue()) {
                        arrayList.add(jh9.a(ol.T2(pf6.M0(2131747057, null))));
                    }
                }
                Boolean bool5 = requestPeerType.creator;
                if (bool5 == null || !bool5.booleanValue()) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.user_admin_rights;
                    SpannableStringBuilder T2 = ol.T2(pf6.M0(2131747051, null));
                    SpannableStringBuilder T22 = ol.T2(pf6.M0(2131747052, null));
                    if (tL_chatAdminRights != null) {
                        ArrayList arrayList2 = new ArrayList();
                        if (tL_chatAdminRights.change_info) {
                            if (z) {
                                M0 = pf6.M0(2131751281, null);
                            } else {
                                M0 = pf6.M0(2131751280, null);
                            }
                            ny6.q(1, M0, arrayList2);
                        }
                        if (tL_chatAdminRights.post_messages && z) {
                            ny6.q(1, pf6.M0(2131751269, null), arrayList2);
                        }
                        if (tL_chatAdminRights.edit_messages && z) {
                            ny6.q(1, pf6.M0(2131751276, null), arrayList2);
                        }
                        if (tL_chatAdminRights.delete_messages) {
                            if (z) {
                                i = 2131751278;
                            } else {
                                i = 2131751273;
                            }
                            ny6.q(1, pf6.M0(i, null), arrayList2);
                        }
                        if (tL_chatAdminRights.ban_users && !z) {
                            ny6.q(1, pf6.M0(2131751285, null), arrayList2);
                        }
                        if (tL_chatAdminRights.invite_users) {
                            ny6.q(1, pf6.M0(2131751287, null), arrayList2);
                        }
                        if (tL_chatAdminRights.pin_messages && !z) {
                            ny6.q(1, pf6.M0(2131751270, null), arrayList2);
                        }
                        if (tL_chatAdminRights.add_admins) {
                            ny6.q(1, pf6.M0(2131751288, null), arrayList2);
                        }
                        if (tL_chatAdminRights.anonymous && !z) {
                            ny6.q(1, pf6.M0(2131751260, null), arrayList2);
                        }
                        if (tL_chatAdminRights.manage_call) {
                            ny6.q(1, pf6.M0(2131744544, null), arrayList2);
                        }
                        if (tL_chatAdminRights.manage_topics && !z) {
                            ny6.q(1, pf6.M0(2131748435, null), arrayList2);
                        }
                        if (arrayList2.size() == 1) {
                            arrayList.add(jh9.a(TextUtils.concat(T22, " ", ((jh9) arrayList2.get(0)).b)));
                        } else if (!arrayList2.isEmpty()) {
                            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(T2);
                            valueOf.append((CharSequence) " ");
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                if (i3 > 0) {
                                    valueOf.append((CharSequence) ", ");
                                }
                                valueOf.append((CharSequence) ((jh9) arrayList2.get(i3)).b.toString().toLowerCase());
                            }
                            valueOf.append((CharSequence) ".");
                            arrayList.add(jh9.a(valueOf));
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                gj5 gj5Var = new gj5(getContext(), 20);
                gj5Var.setText(pf6.M0(2131747050, null));
                int i4 = xtb.d6;
                vub.h(i4, null, gj5Var);
                addView(gj5Var, tye.o(-1, -2));
                View tm4Var = new tm4(getContext(), 9, (byte) 1);
                tm4Var.setBackground(null);
                vub.h(i4, null, tm4Var);
                addView(tm4Var, tye.o(-1, -2));
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList.get(i5);
                    i5++;
                    jh9 jh9Var = (jh9) obj;
                    Context context = getContext();
                    u1 u1Var = new u1((byte) 8, context, false);
                    vub.h(xtb.d6, null, u1Var);
                    u1Var.setOrientation(0);
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    if (jh9Var.a <= 0) {
                        i2 = 2131231629;
                    } else {
                        i2 = 2131231630;
                    }
                    imageView.setImageResource(i2);
                    vub.s(imageView, xtb.L6, null, PorterDuff.Mode.MULTIPLY);
                    u1Var.addView(imageView, tye.q(20, 20, 0.0f, 51, ((jh9Var.a ? 1 : 0) << 4) + 17, -1, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 14.0f);
                    vub.X(textView, xtb.z6, null);
                    textView.setSingleLine(false);
                    textView.setText(jh9Var.b);
                    u1Var.addView(textView, tye.t(-1, -2, 1, 6, 4, 24, 4));
                    addView(u1Var, tye.o(-1, -2));
                }
                int i6 = xtb.d6;
                View tm4Var2 = new tm4(getContext(), 12, (byte) 1);
                tm4Var2.setBackground(null);
                vub.h(i6, null, tm4Var2);
                addView(tm4Var2, tye.o(-1, -2));
                Drawable W0 = xtb.W0(getContext(), 2131231236, xtb.b7);
                View tm4Var3 = new tm4(getContext(), 12, (byte) 1);
                tm4Var3.setBackground(W0);
                addView(tm4Var3, tye.o(-1, -2));
            }
        }
    }
}
