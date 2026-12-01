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
public final class pg9 extends LinearLayout {
    public static final int c = 0;
    public TLRPC.RequestPeerType a;
    public ArrayList b;

    public final void a(Boolean bool, int i, int i2) {
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            ArrayList arrayList = this.b;
            if (booleanValue) {
                arrayList.add(qg9.a(gl.T2(ue6.M0(i, null))));
            } else {
                arrayList.add(qg9.a(gl.T2(ue6.M0(i2, null))));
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
                        arrayList.add(qg9.a(gl.T2(ue6.M0(2131747069, null))));
                    }
                    Boolean bool2 = requestPeerType.creator;
                    if (bool2 != null && bool2.booleanValue()) {
                        arrayList.add(qg9.a(gl.T2(ue6.M0(2131747068, null))));
                    }
                } else {
                    a(requestPeerType.has_username, 2131747060, 2131747061);
                    a(requestPeerType.forum, 2131747064, 2131747065);
                    Boolean bool3 = requestPeerType.bot_participant;
                    if (bool3 != null && bool3.booleanValue()) {
                        arrayList.add(qg9.a(gl.T2(ue6.M0(2131747063, null))));
                    }
                    Boolean bool4 = requestPeerType.creator;
                    if (bool4 != null && bool4.booleanValue()) {
                        arrayList.add(qg9.a(gl.T2(ue6.M0(2131747062, null))));
                    }
                }
                Boolean bool5 = requestPeerType.creator;
                if (bool5 == null || !bool5.booleanValue()) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.user_admin_rights;
                    SpannableStringBuilder T2 = gl.T2(ue6.M0(2131747056, null));
                    SpannableStringBuilder T22 = gl.T2(ue6.M0(2131747057, null));
                    if (tL_chatAdminRights != null) {
                        ArrayList arrayList2 = new ArrayList();
                        if (tL_chatAdminRights.change_info) {
                            if (z) {
                                M0 = ue6.M0(2131751281, null);
                            } else {
                                M0 = ue6.M0(2131751280, null);
                            }
                            rw6.r(1, M0, arrayList2);
                        }
                        if (tL_chatAdminRights.post_messages && z) {
                            rw6.r(1, ue6.M0(2131751269, null), arrayList2);
                        }
                        if (tL_chatAdminRights.edit_messages && z) {
                            rw6.r(1, ue6.M0(2131751276, null), arrayList2);
                        }
                        if (tL_chatAdminRights.delete_messages) {
                            if (z) {
                                i = 2131751278;
                            } else {
                                i = 2131751273;
                            }
                            rw6.r(1, ue6.M0(i, null), arrayList2);
                        }
                        if (tL_chatAdminRights.ban_users && !z) {
                            rw6.r(1, ue6.M0(2131751285, null), arrayList2);
                        }
                        if (tL_chatAdminRights.invite_users) {
                            rw6.r(1, ue6.M0(2131751287, null), arrayList2);
                        }
                        if (tL_chatAdminRights.pin_messages && !z) {
                            rw6.r(1, ue6.M0(2131751270, null), arrayList2);
                        }
                        if (tL_chatAdminRights.add_admins) {
                            rw6.r(1, ue6.M0(2131751288, null), arrayList2);
                        }
                        if (tL_chatAdminRights.anonymous && !z) {
                            rw6.r(1, ue6.M0(2131751260, null), arrayList2);
                        }
                        if (tL_chatAdminRights.manage_call) {
                            rw6.r(1, ue6.M0(2131744550, null), arrayList2);
                        }
                        if (tL_chatAdminRights.manage_topics && !z) {
                            rw6.r(1, ue6.M0(2131748438, null), arrayList2);
                        }
                        if (arrayList2.size() == 1) {
                            arrayList.add(qg9.a(TextUtils.concat(T22, " ", ((qg9) arrayList2.get(0)).b)));
                        } else if (!arrayList2.isEmpty()) {
                            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(T2);
                            valueOf.append((CharSequence) " ");
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                if (i3 > 0) {
                                    valueOf.append((CharSequence) ", ");
                                }
                                valueOf.append((CharSequence) ((qg9) arrayList2.get(i3)).b.toString().toLowerCase());
                            }
                            valueOf.append((CharSequence) ".");
                            arrayList.add(qg9.a(valueOf));
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                li5 li5Var = new li5(getContext(), 20);
                li5Var.setText(ue6.M0(2131747055, null));
                int i4 = zsb.d6;
                xtb.h(i4, null, li5Var);
                addView(li5Var, rxe.o(-1, -2));
                View yl4Var = new yl4(getContext(), 9, (byte) 1);
                yl4Var.setBackground(null);
                xtb.h(i4, null, yl4Var);
                addView(yl4Var, rxe.o(-1, -2));
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList.get(i5);
                    i5++;
                    qg9 qg9Var = (qg9) obj;
                    Context context = getContext();
                    u1 u1Var = new u1((byte) 8, context, false);
                    xtb.h(zsb.d6, null, u1Var);
                    u1Var.setOrientation(0);
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    if (qg9Var.a <= 0) {
                        i2 = 2131231629;
                    } else {
                        i2 = 2131231630;
                    }
                    imageView.setImageResource(i2);
                    xtb.s(imageView, zsb.L6, null, PorterDuff.Mode.MULTIPLY);
                    u1Var.addView(imageView, rxe.q(20, 20, 0.0f, 51, ((qg9Var.a ? 1 : 0) << 4) + 17, -1, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 14.0f);
                    xtb.X(textView, zsb.z6, null);
                    textView.setSingleLine(false);
                    textView.setText(qg9Var.b);
                    u1Var.addView(textView, rxe.t(-1, -2, 1, 6, 4, 24, 4));
                    addView(u1Var, rxe.o(-1, -2));
                }
                int i6 = zsb.d6;
                View yl4Var2 = new yl4(getContext(), 12, (byte) 1);
                yl4Var2.setBackground(null);
                xtb.h(i6, null, yl4Var2);
                addView(yl4Var2, rxe.o(-1, -2));
                Drawable W0 = zsb.W0(getContext(), 2131231236, zsb.b7);
                View yl4Var3 = new yl4(getContext(), 12, (byte) 1);
                yl4Var3.setBackground(W0);
                addView(yl4Var3, rxe.o(-1, -2));
            }
        }
    }
}
