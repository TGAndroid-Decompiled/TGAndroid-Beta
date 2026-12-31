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
public final class lg9 extends LinearLayout {
    public static final int c = 0;
    public TLRPC.RequestPeerType a;
    public ArrayList b;

    public final void a(Boolean bool, int i, int i2) {
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            ArrayList arrayList = this.b;
            if (booleanValue) {
                arrayList.add(mg9.a(pm.X2(rf6.M0(i, null))));
            } else {
                arrayList.add(mg9.a(pm.X2(rf6.M0(i2, null))));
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
                a(((TLRPC.TL_requestPeerTypeUser) requestPeerType).premium, 2131746871, 2131746872);
            } else {
                boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
                if (z) {
                    a(requestPeerType.has_username, 2131746879, 2131746880);
                    Boolean bool = requestPeerType.bot_participant;
                    if (bool != null && bool.booleanValue()) {
                        arrayList.add(mg9.a(pm.X2(rf6.M0(2131746882, null))));
                    }
                    Boolean bool2 = requestPeerType.creator;
                    if (bool2 != null && bool2.booleanValue()) {
                        arrayList.add(mg9.a(pm.X2(rf6.M0(2131746881, null))));
                    }
                } else {
                    a(requestPeerType.has_username, 2131746873, 2131746874);
                    a(requestPeerType.forum, 2131746877, 2131746878);
                    Boolean bool3 = requestPeerType.bot_participant;
                    if (bool3 != null && bool3.booleanValue()) {
                        arrayList.add(mg9.a(pm.X2(rf6.M0(2131746876, null))));
                    }
                    Boolean bool4 = requestPeerType.creator;
                    if (bool4 != null && bool4.booleanValue()) {
                        arrayList.add(mg9.a(pm.X2(rf6.M0(2131746875, null))));
                    }
                }
                Boolean bool5 = requestPeerType.creator;
                if (bool5 == null || !bool5.booleanValue()) {
                    jqb jqbVar = requestPeerType.user_admin_rights;
                    SpannableStringBuilder X2 = pm.X2(rf6.M0(2131746869, null));
                    SpannableStringBuilder X22 = pm.X2(rf6.M0(2131746870, null));
                    if (jqbVar != null) {
                        ArrayList arrayList2 = new ArrayList();
                        if (jqbVar.change_info) {
                            if (z) {
                                M0 = rf6.M0(2131751247, null);
                            } else {
                                M0 = rf6.M0(2131751246, null);
                            }
                            dd8.m(1, M0, arrayList2);
                        }
                        if (jqbVar.post_messages && z) {
                            dd8.m(1, rf6.M0(2131751235, null), arrayList2);
                        }
                        if (jqbVar.edit_messages && z) {
                            dd8.m(1, rf6.M0(2131751242, null), arrayList2);
                        }
                        if (jqbVar.delete_messages) {
                            if (z) {
                                i = 2131751244;
                            } else {
                                i = 2131751239;
                            }
                            dd8.m(1, rf6.M0(i, null), arrayList2);
                        }
                        if (jqbVar.ban_users && !z) {
                            dd8.m(1, rf6.M0(2131751251, null), arrayList2);
                        }
                        if (jqbVar.invite_users) {
                            dd8.m(1, rf6.M0(2131751253, null), arrayList2);
                        }
                        if (jqbVar.pin_messages && !z) {
                            dd8.m(1, rf6.M0(2131751236, null), arrayList2);
                        }
                        if (jqbVar.add_admins) {
                            dd8.m(1, rf6.M0(2131751254, null), arrayList2);
                        }
                        if (jqbVar.anonymous && !z) {
                            dd8.m(1, rf6.M0(2131751226, null), arrayList2);
                        }
                        if (jqbVar.manage_call) {
                            dd8.m(1, rf6.M0(2131744319, null), arrayList2);
                        }
                        if (jqbVar.manage_topics && !z) {
                            dd8.m(1, rf6.M0(2131748298, null), arrayList2);
                        }
                        if (arrayList2.size() == 1) {
                            arrayList.add(mg9.a(TextUtils.concat(X22, " ", ((mg9) arrayList2.get(0)).b)));
                        } else if (!arrayList2.isEmpty()) {
                            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(X2);
                            valueOf.append((CharSequence) " ");
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                if (i3 > 0) {
                                    valueOf.append((CharSequence) ", ");
                                }
                                valueOf.append((CharSequence) ((mg9) arrayList2.get(i3)).b.toString().toLowerCase());
                            }
                            valueOf.append((CharSequence) ".");
                            arrayList.add(mg9.a(valueOf));
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                xi5 xi5Var = new xi5(getContext(), 20);
                xi5Var.setText(rf6.M0(2131746868, null));
                int i4 = ave.X5;
                bwe.h(i4, null, xi5Var);
                addView(xi5Var, g2i.o(-1, -2));
                View gm4Var = new gm4(getContext(), 9, (byte) 1);
                gm4Var.setBackground(null);
                bwe.h(i4, null, gm4Var);
                addView(gm4Var, g2i.o(-1, -2));
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList.get(i5);
                    i5++;
                    mg9 mg9Var = (mg9) obj;
                    Context context = getContext();
                    t1 t1Var = new t1((byte) 11, context, false);
                    bwe.h(ave.X5, null, t1Var);
                    t1Var.setOrientation(0);
                    ImageView imageView = new ImageView(context);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    if (mg9Var.a <= 0) {
                        i2 = 2131231632;
                    } else {
                        i2 = 2131231633;
                    }
                    imageView.setImageResource(i2);
                    bwe.s(imageView, ave.F6, null, PorterDuff.Mode.MULTIPLY);
                    t1Var.addView(imageView, g2i.q(20, 20, 0.0f, 51, ((mg9Var.a ? 1 : 0) << 4) + 17, -1, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 14.0f);
                    bwe.X(textView, ave.t6, null);
                    textView.setSingleLine(false);
                    textView.setText(mg9Var.b);
                    t1Var.addView(textView, g2i.t(-1, -2, 1, 6, 4, 24, 4));
                    addView(t1Var, g2i.o(-1, -2));
                }
                int i6 = ave.X5;
                View gm4Var2 = new gm4(getContext(), 12, (byte) 1);
                gm4Var2.setBackground(null);
                bwe.h(i6, null, gm4Var2);
                addView(gm4Var2, g2i.o(-1, -2));
                Drawable Y0 = ave.Y0(getContext(), 2131231239, ave.V6);
                View gm4Var3 = new gm4(getContext(), 12, (byte) 1);
                gm4Var3.setBackground(Y0);
                addView(gm4Var3, g2i.o(-1, -2));
            }
        }
    }
}
