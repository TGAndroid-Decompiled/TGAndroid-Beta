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
                arrayList.add(jh9.a(pl.U2(qf6.M0(i, null))));
            } else {
                arrayList.add(jh9.a(pl.U2(qf6.M0(i2, null))));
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
                        arrayList.add(jh9.a(pl.U2(qf6.M0(2131747064, null))));
                    }
                    Boolean bool2 = requestPeerType.creator;
                    if (bool2 != null && bool2.booleanValue()) {
                        arrayList.add(jh9.a(pl.U2(qf6.M0(2131747063, null))));
                    }
                } else {
                    a(requestPeerType.has_username, 2131747055, 2131747056);
                    a(requestPeerType.forum, 2131747059, 2131747060);
                    Boolean bool3 = requestPeerType.bot_participant;
                    if (bool3 != null && bool3.booleanValue()) {
                        arrayList.add(jh9.a(pl.U2(qf6.M0(2131747058, null))));
                    }
                    Boolean bool4 = requestPeerType.creator;
                    if (bool4 != null && bool4.booleanValue()) {
                        arrayList.add(jh9.a(pl.U2(qf6.M0(2131747057, null))));
                    }
                }
                Boolean bool5 = requestPeerType.creator;
                if (bool5 == null || !bool5.booleanValue()) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.user_admin_rights;
                    SpannableStringBuilder U2 = pl.U2(qf6.M0(2131747051, null));
                    SpannableStringBuilder U22 = pl.U2(qf6.M0(2131747052, null));
                    if (tL_chatAdminRights != null) {
                        ArrayList arrayList2 = new ArrayList();
                        if (tL_chatAdminRights.change_info) {
                            if (z) {
                                M0 = qf6.M0(2131751281, null);
                            } else {
                                M0 = qf6.M0(2131751280, null);
                            }
                            x07.q(1, M0, arrayList2);
                        }
                        if (tL_chatAdminRights.post_messages && z) {
                            x07.q(1, qf6.M0(2131751269, null), arrayList2);
                        }
                        if (tL_chatAdminRights.edit_messages && z) {
                            x07.q(1, qf6.M0(2131751276, null), arrayList2);
                        }
                        if (tL_chatAdminRights.delete_messages) {
                            if (z) {
                                i = 2131751278;
                            } else {
                                i = 2131751273;
                            }
                            x07.q(1, qf6.M0(i, null), arrayList2);
                        }
                        if (tL_chatAdminRights.ban_users && !z) {
                            x07.q(1, qf6.M0(2131751285, null), arrayList2);
                        }
                        if (tL_chatAdminRights.invite_users) {
                            x07.q(1, qf6.M0(2131751287, null), arrayList2);
                        }
                        if (tL_chatAdminRights.pin_messages && !z) {
                            x07.q(1, qf6.M0(2131751270, null), arrayList2);
                        }
                        if (tL_chatAdminRights.add_admins) {
                            x07.q(1, qf6.M0(2131751288, null), arrayList2);
                        }
                        if (tL_chatAdminRights.anonymous && !z) {
                            x07.q(1, qf6.M0(2131751260, null), arrayList2);
                        }
                        if (tL_chatAdminRights.manage_call) {
                            x07.q(1, qf6.M0(2131744541, null), arrayList2);
                        }
                        if (tL_chatAdminRights.manage_topics && !z) {
                            x07.q(1, qf6.M0(2131748435, null), arrayList2);
                        }
                        if (arrayList2.size() == 1) {
                            arrayList.add(jh9.a(TextUtils.concat(U22, " ", ((jh9) arrayList2.get(0)).b)));
                        } else if (!arrayList2.isEmpty()) {
                            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(U2);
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
                hj5 hj5Var = new hj5(getContext(), 20);
                hj5Var.setText(qf6.M0(2131747050, null));
                int i4 = wtb.d6;
                uub.h(i4, null, hj5Var);
                addView(hj5Var, sye.o(-1, -2));
                View tm4Var = new tm4(getContext(), 9, (byte) 1);
                tm4Var.setBackground(null);
                uub.h(i4, null, tm4Var);
                addView(tm4Var, sye.o(-1, -2));
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList.get(i5);
                    i5++;
                    jh9 jh9Var = (jh9) obj;
                    Context context = getContext();
                    u1 u1Var = new u1((byte) 8, context, false);
                    uub.h(wtb.d6, null, u1Var);
                    u1Var.setOrientation(0);
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    if (jh9Var.a <= 0) {
                        i2 = 2131231629;
                    } else {
                        i2 = 2131231630;
                    }
                    imageView.setImageResource(i2);
                    uub.s(imageView, wtb.L6, null, PorterDuff.Mode.MULTIPLY);
                    u1Var.addView(imageView, sye.q(20, 20, 0.0f, 51, ((jh9Var.a ? 1 : 0) << 4) + 17, -1, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 14.0f);
                    uub.X(textView, wtb.z6, null);
                    textView.setSingleLine(false);
                    textView.setText(jh9Var.b);
                    u1Var.addView(textView, sye.t(-1, -2, 1, 6, 4, 24, 4));
                    addView(u1Var, sye.o(-1, -2));
                }
                int i6 = wtb.d6;
                View tm4Var2 = new tm4(getContext(), 12, (byte) 1);
                tm4Var2.setBackground(null);
                uub.h(i6, null, tm4Var2);
                addView(tm4Var2, sye.o(-1, -2));
                Drawable W0 = wtb.W0(getContext(), 2131231236, wtb.b7);
                View tm4Var3 = new tm4(getContext(), 12, (byte) 1);
                tm4Var3.setBackground(W0);
                addView(tm4Var3, sye.o(-1, -2));
            }
        }
    }
}
