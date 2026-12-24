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
public final class qt9 extends LinearLayout {
    public static final int c = 0;
    public TLRPC.RequestPeerType a;
    public ArrayList b;

    public final void a(Boolean bool, int i, int i2) {
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            ArrayList arrayList = this.b;
            if (booleanValue) {
                arrayList.add(rt9.a(cn.W2(xo6.M0(i, null))));
            } else {
                arrayList.add(rt9.a(cn.W2(xo6.M0(i2, null))));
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
                a(((TLRPC.TL_requestPeerTypeUser) requestPeerType).premium, 2131746901, 2131746902);
            } else {
                boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
                if (z) {
                    a(requestPeerType.has_username, 2131746909, 2131746910);
                    Boolean bool = requestPeerType.bot_participant;
                    if (bool != null && bool.booleanValue()) {
                        arrayList.add(rt9.a(cn.W2(xo6.M0(2131746912, null))));
                    }
                    Boolean bool2 = requestPeerType.creator;
                    if (bool2 != null && bool2.booleanValue()) {
                        arrayList.add(rt9.a(cn.W2(xo6.M0(2131746911, null))));
                    }
                } else {
                    a(requestPeerType.has_username, 2131746903, 2131746904);
                    a(requestPeerType.forum, 2131746907, 2131746908);
                    Boolean bool3 = requestPeerType.bot_participant;
                    if (bool3 != null && bool3.booleanValue()) {
                        arrayList.add(rt9.a(cn.W2(xo6.M0(2131746906, null))));
                    }
                    Boolean bool4 = requestPeerType.creator;
                    if (bool4 != null && bool4.booleanValue()) {
                        arrayList.add(rt9.a(cn.W2(xo6.M0(2131746905, null))));
                    }
                }
                Boolean bool5 = requestPeerType.creator;
                if (bool5 == null || !bool5.booleanValue()) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.user_admin_rights;
                    SpannableStringBuilder W2 = cn.W2(xo6.M0(2131746899, null));
                    SpannableStringBuilder W22 = cn.W2(xo6.M0(2131746900, null));
                    if (tL_chatAdminRights != null) {
                        ArrayList arrayList2 = new ArrayList();
                        if (tL_chatAdminRights.change_info) {
                            if (z) {
                                M0 = xo6.M0(2131751247, null);
                            } else {
                                M0 = xo6.M0(2131751246, null);
                            }
                            dg9.o(1, M0, arrayList2);
                        }
                        if (tL_chatAdminRights.post_messages && z) {
                            dg9.o(1, xo6.M0(2131751235, null), arrayList2);
                        }
                        if (tL_chatAdminRights.edit_messages && z) {
                            dg9.o(1, xo6.M0(2131751242, null), arrayList2);
                        }
                        if (tL_chatAdminRights.delete_messages) {
                            if (z) {
                                i = 2131751244;
                            } else {
                                i = 2131751239;
                            }
                            dg9.o(1, xo6.M0(i, null), arrayList2);
                        }
                        if (tL_chatAdminRights.ban_users && !z) {
                            dg9.o(1, xo6.M0(2131751251, null), arrayList2);
                        }
                        if (tL_chatAdminRights.invite_users) {
                            dg9.o(1, xo6.M0(2131751253, null), arrayList2);
                        }
                        if (tL_chatAdminRights.pin_messages && !z) {
                            dg9.o(1, xo6.M0(2131751236, null), arrayList2);
                        }
                        if (tL_chatAdminRights.add_admins) {
                            dg9.o(1, xo6.M0(2131751254, null), arrayList2);
                        }
                        if (tL_chatAdminRights.anonymous && !z) {
                            dg9.o(1, xo6.M0(2131751226, null), arrayList2);
                        }
                        if (tL_chatAdminRights.manage_call) {
                            dg9.o(1, xo6.M0(2131744351, null), arrayList2);
                        }
                        if (tL_chatAdminRights.manage_topics && !z) {
                            dg9.o(1, xo6.M0(2131748328, null), arrayList2);
                        }
                        if (arrayList2.size() == 1) {
                            arrayList.add(rt9.a(TextUtils.concat(W22, " ", ((rt9) arrayList2.get(0)).b)));
                        } else if (!arrayList2.isEmpty()) {
                            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(W2);
                            valueOf.append((CharSequence) " ");
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                if (i3 > 0) {
                                    valueOf.append((CharSequence) ", ");
                                }
                                valueOf.append((CharSequence) ((rt9) arrayList2.get(i3)).b.toString().toLowerCase());
                            }
                            valueOf.append((CharSequence) ".");
                            arrayList.add(rt9.a(valueOf));
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                xr5 xr5Var = new xr5(getContext(), 20);
                xr5Var.setText(xo6.M0(2131746898, null));
                int i4 = l8c.X5;
                n9c.h(i4, null, xr5Var);
                addView(xr5Var, mgf.o(-1, -2));
                View ws4Var = new ws4(getContext(), 9, (byte) 1);
                ws4Var.setBackground(null);
                n9c.h(i4, null, ws4Var);
                addView(ws4Var, mgf.o(-1, -2));
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList.get(i5);
                    i5++;
                    rt9 rt9Var = (rt9) obj;
                    Context context = getContext();
                    t1 t1Var = new t1((byte) 8, context, false);
                    n9c.h(l8c.X5, null, t1Var);
                    t1Var.setOrientation(0);
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    if (rt9Var.a <= 0) {
                        i2 = 2131231632;
                    } else {
                        i2 = 2131231633;
                    }
                    imageView.setImageResource(i2);
                    n9c.s(imageView, l8c.F6, null, PorterDuff.Mode.MULTIPLY);
                    t1Var.addView(imageView, mgf.q(20, 20, 0.0f, 51, ((rt9Var.a ? 1 : 0) << 4) + 17, -1, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 14.0f);
                    n9c.X(textView, l8c.t6, null);
                    textView.setSingleLine(false);
                    textView.setText(rt9Var.b);
                    t1Var.addView(textView, mgf.t(-1, -2, 1, 6, 4, 24, 4));
                    addView(t1Var, mgf.o(-1, -2));
                }
                int i6 = l8c.X5;
                View ws4Var2 = new ws4(getContext(), 12, (byte) 1);
                ws4Var2.setBackground(null);
                n9c.h(i6, null, ws4Var2);
                addView(ws4Var2, mgf.o(-1, -2));
                Drawable Y0 = l8c.Y0(getContext(), 2131231239, l8c.V6);
                View ws4Var3 = new ws4(getContext(), 12, (byte) 1);
                ws4Var3.setBackground(Y0);
                addView(ws4Var3, mgf.o(-1, -2));
            }
        }
    }
}
