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
public final class hh9 extends LinearLayout {
    public static final int c = 0;
    public TLRPC.RequestPeerType a;
    public ArrayList b;

    public final void a(Boolean bool, int i, int i2) {
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            ArrayList arrayList = this.b;
            if (booleanValue) {
                arrayList.add(ih9.a(ol.T2(of6.M0(i, null))));
            } else {
                arrayList.add(ih9.a(ol.T2(of6.M0(i2, null))));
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
                        arrayList.add(ih9.a(ol.T2(of6.M0(2131747064, null))));
                    }
                    Boolean bool2 = requestPeerType.creator;
                    if (bool2 != null && bool2.booleanValue()) {
                        arrayList.add(ih9.a(ol.T2(of6.M0(2131747063, null))));
                    }
                } else {
                    a(requestPeerType.has_username, 2131747055, 2131747056);
                    a(requestPeerType.forum, 2131747059, 2131747060);
                    Boolean bool3 = requestPeerType.bot_participant;
                    if (bool3 != null && bool3.booleanValue()) {
                        arrayList.add(ih9.a(ol.T2(of6.M0(2131747058, null))));
                    }
                    Boolean bool4 = requestPeerType.creator;
                    if (bool4 != null && bool4.booleanValue()) {
                        arrayList.add(ih9.a(ol.T2(of6.M0(2131747057, null))));
                    }
                }
                Boolean bool5 = requestPeerType.creator;
                if (bool5 == null || !bool5.booleanValue()) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.user_admin_rights;
                    SpannableStringBuilder T2 = ol.T2(of6.M0(2131747051, null));
                    SpannableStringBuilder T22 = ol.T2(of6.M0(2131747052, null));
                    if (tL_chatAdminRights != null) {
                        ArrayList arrayList2 = new ArrayList();
                        if (tL_chatAdminRights.change_info) {
                            if (z) {
                                M0 = of6.M0(2131751281, null);
                            } else {
                                M0 = of6.M0(2131751280, null);
                            }
                            my6.q(1, M0, arrayList2);
                        }
                        if (tL_chatAdminRights.post_messages && z) {
                            my6.q(1, of6.M0(2131751269, null), arrayList2);
                        }
                        if (tL_chatAdminRights.edit_messages && z) {
                            my6.q(1, of6.M0(2131751276, null), arrayList2);
                        }
                        if (tL_chatAdminRights.delete_messages) {
                            if (z) {
                                i = 2131751278;
                            } else {
                                i = 2131751273;
                            }
                            my6.q(1, of6.M0(i, null), arrayList2);
                        }
                        if (tL_chatAdminRights.ban_users && !z) {
                            my6.q(1, of6.M0(2131751285, null), arrayList2);
                        }
                        if (tL_chatAdminRights.invite_users) {
                            my6.q(1, of6.M0(2131751287, null), arrayList2);
                        }
                        if (tL_chatAdminRights.pin_messages && !z) {
                            my6.q(1, of6.M0(2131751270, null), arrayList2);
                        }
                        if (tL_chatAdminRights.add_admins) {
                            my6.q(1, of6.M0(2131751288, null), arrayList2);
                        }
                        if (tL_chatAdminRights.anonymous && !z) {
                            my6.q(1, of6.M0(2131751260, null), arrayList2);
                        }
                        if (tL_chatAdminRights.manage_call) {
                            my6.q(1, of6.M0(2131744544, null), arrayList2);
                        }
                        if (tL_chatAdminRights.manage_topics && !z) {
                            my6.q(1, of6.M0(2131748435, null), arrayList2);
                        }
                        if (arrayList2.size() == 1) {
                            arrayList.add(ih9.a(TextUtils.concat(T22, " ", ((ih9) arrayList2.get(0)).b)));
                        } else if (!arrayList2.isEmpty()) {
                            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(T2);
                            valueOf.append((CharSequence) " ");
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                if (i3 > 0) {
                                    valueOf.append((CharSequence) ", ");
                                }
                                valueOf.append((CharSequence) ((ih9) arrayList2.get(i3)).b.toString().toLowerCase());
                            }
                            valueOf.append((CharSequence) ".");
                            arrayList.add(ih9.a(valueOf));
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                fj5 fj5Var = new fj5(getContext(), 20);
                fj5Var.setText(of6.M0(2131747050, null));
                int i4 = wtb.d6;
                uub.h(i4, null, fj5Var);
                addView(fj5Var, sye.o(-1, -2));
                View sm4Var = new sm4(getContext(), 9, (byte) 1);
                sm4Var.setBackground(null);
                uub.h(i4, null, sm4Var);
                addView(sm4Var, sye.o(-1, -2));
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList.get(i5);
                    i5++;
                    ih9 ih9Var = (ih9) obj;
                    Context context = getContext();
                    u1 u1Var = new u1((byte) 8, context, false);
                    uub.h(wtb.d6, null, u1Var);
                    u1Var.setOrientation(0);
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    if (ih9Var.a <= 0) {
                        i2 = 2131231629;
                    } else {
                        i2 = 2131231630;
                    }
                    imageView.setImageResource(i2);
                    uub.s(imageView, wtb.L6, null, PorterDuff.Mode.MULTIPLY);
                    u1Var.addView(imageView, sye.q(20, 20, 0.0f, 51, ((ih9Var.a ? 1 : 0) << 4) + 17, -1, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 14.0f);
                    uub.X(textView, wtb.z6, null);
                    textView.setSingleLine(false);
                    textView.setText(ih9Var.b);
                    u1Var.addView(textView, sye.t(-1, -2, 1, 6, 4, 24, 4));
                    addView(u1Var, sye.o(-1, -2));
                }
                int i6 = wtb.d6;
                View sm4Var2 = new sm4(getContext(), 12, (byte) 1);
                sm4Var2.setBackground(null);
                uub.h(i6, null, sm4Var2);
                addView(sm4Var2, sye.o(-1, -2));
                Drawable W0 = wtb.W0(getContext(), 2131231236, wtb.b7);
                View sm4Var3 = new sm4(getContext(), 12, (byte) 1);
                sm4Var3.setBackground(W0);
                addView(sm4Var3, sye.o(-1, -2));
            }
        }
    }
}
