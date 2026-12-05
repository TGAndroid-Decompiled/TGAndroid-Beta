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
public final class oi9 extends LinearLayout {
    public static final int c = 0;
    public TLRPC.RequestPeerType a;
    public ArrayList b;

    public final void a(Boolean bool, int i, int i2) {
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            ArrayList arrayList = this.b;
            if (booleanValue) {
                arrayList.add(pi9.a(pl.U2(ag6.M0(i, null))));
            } else {
                arrayList.add(pi9.a(pl.U2(ag6.M0(i2, null))));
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
                a(((TLRPC.TL_requestPeerTypeUser) requestPeerType).premium, 2131747013, 2131747014);
            } else {
                boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
                if (z) {
                    a(requestPeerType.has_username, 2131747021, 2131747022);
                    Boolean bool = requestPeerType.bot_participant;
                    if (bool != null && bool.booleanValue()) {
                        arrayList.add(pi9.a(pl.U2(ag6.M0(2131747024, null))));
                    }
                    Boolean bool2 = requestPeerType.creator;
                    if (bool2 != null && bool2.booleanValue()) {
                        arrayList.add(pi9.a(pl.U2(ag6.M0(2131747023, null))));
                    }
                } else {
                    a(requestPeerType.has_username, 2131747015, 2131747016);
                    a(requestPeerType.forum, 2131747019, 2131747020);
                    Boolean bool3 = requestPeerType.bot_participant;
                    if (bool3 != null && bool3.booleanValue()) {
                        arrayList.add(pi9.a(pl.U2(ag6.M0(2131747018, null))));
                    }
                    Boolean bool4 = requestPeerType.creator;
                    if (bool4 != null && bool4.booleanValue()) {
                        arrayList.add(pi9.a(pl.U2(ag6.M0(2131747017, null))));
                    }
                }
                Boolean bool5 = requestPeerType.creator;
                if (bool5 == null || !bool5.booleanValue()) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.user_admin_rights;
                    SpannableStringBuilder U2 = pl.U2(ag6.M0(2131747011, null));
                    SpannableStringBuilder U22 = pl.U2(ag6.M0(2131747012, null));
                    if (tL_chatAdminRights != null) {
                        ArrayList arrayList2 = new ArrayList();
                        if (tL_chatAdminRights.change_info) {
                            if (z) {
                                M0 = ag6.M0(2131751281, null);
                            } else {
                                M0 = ag6.M0(2131751280, null);
                            }
                            wx6.r(1, M0, arrayList2);
                        }
                        if (tL_chatAdminRights.post_messages && z) {
                            wx6.r(1, ag6.M0(2131751269, null), arrayList2);
                        }
                        if (tL_chatAdminRights.edit_messages && z) {
                            wx6.r(1, ag6.M0(2131751276, null), arrayList2);
                        }
                        if (tL_chatAdminRights.delete_messages) {
                            if (z) {
                                i = 2131751278;
                            } else {
                                i = 2131751273;
                            }
                            wx6.r(1, ag6.M0(i, null), arrayList2);
                        }
                        if (tL_chatAdminRights.ban_users && !z) {
                            wx6.r(1, ag6.M0(2131751285, null), arrayList2);
                        }
                        if (tL_chatAdminRights.invite_users) {
                            wx6.r(1, ag6.M0(2131751287, null), arrayList2);
                        }
                        if (tL_chatAdminRights.pin_messages && !z) {
                            wx6.r(1, ag6.M0(2131751270, null), arrayList2);
                        }
                        if (tL_chatAdminRights.add_admins) {
                            wx6.r(1, ag6.M0(2131751288, null), arrayList2);
                        }
                        if (tL_chatAdminRights.anonymous && !z) {
                            wx6.r(1, ag6.M0(2131751260, null), arrayList2);
                        }
                        if (tL_chatAdminRights.manage_call) {
                            wx6.r(1, ag6.M0(2131744499, null), arrayList2);
                        }
                        if (tL_chatAdminRights.manage_topics && !z) {
                            wx6.r(1, ag6.M0(2131748435, null), arrayList2);
                        }
                        if (arrayList2.size() == 1) {
                            arrayList.add(pi9.a(TextUtils.concat(U22, " ", ((pi9) arrayList2.get(0)).b)));
                        } else if (!arrayList2.isEmpty()) {
                            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(U2);
                            valueOf.append((CharSequence) " ");
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                if (i3 > 0) {
                                    valueOf.append((CharSequence) ", ");
                                }
                                valueOf.append((CharSequence) ((pi9) arrayList2.get(i3)).b.toString().toLowerCase());
                            }
                            valueOf.append((CharSequence) ".");
                            arrayList.add(pi9.a(valueOf));
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                pj5 pj5Var = new pj5(getContext(), 20);
                pj5Var.setText(ag6.M0(2131747010, null));
                int i4 = lvb.d6;
                jwb.h(i4, null, pj5Var);
                addView(pj5Var, j0f.o(-1, -2));
                View cn4Var = new cn4(getContext(), 9, (byte) 1);
                cn4Var.setBackground(null);
                jwb.h(i4, null, cn4Var);
                addView(cn4Var, j0f.o(-1, -2));
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList.get(i5);
                    i5++;
                    pi9 pi9Var = (pi9) obj;
                    Context context = getContext();
                    u1 u1Var = new u1((byte) 8, context, false);
                    jwb.h(lvb.d6, null, u1Var);
                    u1Var.setOrientation(0);
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    if (pi9Var.a <= 0) {
                        i2 = 2131231629;
                    } else {
                        i2 = 2131231630;
                    }
                    imageView.setImageResource(i2);
                    jwb.s(imageView, lvb.L6, null, PorterDuff.Mode.MULTIPLY);
                    u1Var.addView(imageView, j0f.q(20, 20, 0.0f, 51, ((pi9Var.a ? 1 : 0) << 4) + 17, -1, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 14.0f);
                    jwb.X(textView, lvb.z6, null);
                    textView.setSingleLine(false);
                    textView.setText(pi9Var.b);
                    u1Var.addView(textView, j0f.t(-1, -2, 1, 6, 4, 24, 4));
                    addView(u1Var, j0f.o(-1, -2));
                }
                int i6 = lvb.d6;
                View cn4Var2 = new cn4(getContext(), 12, (byte) 1);
                cn4Var2.setBackground(null);
                jwb.h(i6, null, cn4Var2);
                addView(cn4Var2, j0f.o(-1, -2));
                Drawable W0 = lvb.W0(getContext(), 2131231236, lvb.b7);
                View cn4Var3 = new cn4(getContext(), 12, (byte) 1);
                cn4Var3.setBackground(W0);
                addView(cn4Var3, j0f.o(-1, -2));
            }
        }
    }
}
