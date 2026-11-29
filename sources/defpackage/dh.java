package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.p;
public final class dh implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;

    public dh(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
    }

    @Override
    public final void onClick(View view) {
        Activity W;
        byte b = this.a;
        long j = this.c;
        Object obj = this.d;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((ie[]) obj2)[0].dismiss();
                ((qf3) obj).run(-j);
                return;
            case 1:
                ((ie[]) obj2)[0].dismiss();
                ((qf3) obj).run(-j);
                return;
            case 2:
                final ja2 ja2Var = (ja2) obj2;
                final boolean[] zArr = (boolean[]) obj;
                if (!zArr[0]) {
                    final ie ieVar = new ie(3, null, ja2Var.getParentActivity());
                    ieVar.q(400L);
                    zArr[0] = true;
                    final boolean z = !ja2Var.N.d();
                    if (ja2Var.N.getCheckBox().G == null) {
                        ja2Var.N.setChecked(z);
                    }
                    xh1 H0 = ja2Var.getMessagesController().H0();
                    final long j2 = this.c;
                    H0.a(j2, new rfc() {
                        @Override
                        public final void a(Object obj3) {
                            int i;
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj3;
                            ja2 ja2Var2 = ja2.this;
                            TLRPC.Chat chat = ja2Var2.x0;
                            int i2 = chat.level;
                            int i3 = tL_premium_boostsStatus.level;
                            if (i2 != i3) {
                                chat.level = i3;
                                ja2Var2.getMessagesController().b4(ja2Var2.x0, false);
                            }
                            Switch checkBox = ja2Var2.N.getCheckBox();
                            if (tL_premium_boostsStatus.level < ja2Var2.getMessagesController().m4.c2.f()) {
                                i = 2131232530;
                            } else {
                                i = 0;
                            }
                            checkBox.setIcon(i);
                            boolean z2 = z;
                            boolean[] zArr2 = zArr;
                            ie ieVar2 = ieVar;
                            if (z2 && tL_premium_boostsStatus.level < ja2Var2.getMessagesController().m4.c2.f()) {
                                ja2Var2.N.setChecked(false);
                                zArr2[0] = false;
                                xh1 H02 = ja2Var2.getMessagesController().H0();
                                long j3 = j2;
                                H02.b(j3, tL_premium_boostsStatus, new s7c(ja2Var2, ieVar2, tL_premium_boostsStatus, j3, (byte) 1));
                                return;
                            }
                            TLRPC.TL_channels_toggleAutotranslation tL_channels_toggleAutotranslation = new TLRPC.TL_channels_toggleAutotranslation();
                            ja2Var2.getMessagesController();
                            tL_channels_toggleAutotranslation.channel = ye7.j1(ja2Var2.x0);
                            tL_channels_toggleAutotranslation.enabled = z2;
                            ja2Var2.N.setChecked(z2);
                            zArr2[0] = false;
                            ieVar2.dismiss();
                            ja2Var2.getConnectionsManager().sendRequest(tL_channels_toggleAutotranslation, new t91((byte) 2, ja2Var2, z2), 64);
                        }
                    });
                    return;
                }
                return;
            case 3:
                bl3 bl3Var = (bl3) obj2;
                boolean hasUnread = ((xg3) obj).getHasUnread();
                long j3 = this.c;
                if (hasUnread) {
                    bl3Var.y4(j3);
                } else {
                    bl3Var.getMessagesController().t3(j3, null, 0L);
                }
                bl3Var.finishPreviewFragment();
                return;
            case 4:
                gv5 gv5Var = (gv5) obj2;
                Context context = (Context) obj;
                zj6 zj6Var = gv5Var.Z1;
                if ((gv5Var.g2 != null || !zj6Var.i()) && (W = hm.W(context)) != null) {
                    if (gv5Var.g2 != null) {
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < zj6Var.m(); i++) {
                            arrayList.add(Long.valueOf(zj6Var.j(i)));
                        }
                        xv3 xv3Var = (xv3) gv5Var.g2.b;
                        ArrayList arrayList2 = xv3Var.e;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        xv3Var.e0();
                        wv3 wv3Var = xv3Var.f;
                        if (wv3Var != null) {
                            wv3Var.a();
                        }
                        gv5Var.dismiss();
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(W);
                    String G = nd6.G(zj6Var.m(), "AddManyMembersAlertTitle", new Object[0]);
                    ie ieVar2 = alertDialog$Builder.a;
                    ieVar2.S = G;
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < zj6Var.m(); i2++) {
                        TLRPC.User Y1 = ye7.t1(gv5Var.a).Y1(Long.valueOf(zj6Var.j(i2)));
                        if (Y1 != null) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append("**");
                            sb.append(rw2.m(0, Y1.first_name, Y1.last_name));
                            sb.append("**");
                        }
                    }
                    TLRPC.Chat N0 = ye7.t1(gv5Var.a).N0(Long.valueOf(j));
                    if (zj6Var.m() > 5) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hm.S2(nd6.G(zj6Var.m(), "AddManyMembersAlertNamesText", N0.title)));
                        String format = String.format("%d", Integer.valueOf(zj6Var.m()));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                        if (indexOf >= 0) {
                            spannableStringBuilder.setSpan(new bbc(hm.o()), indexOf, format.length() + indexOf, 33);
                        }
                        ieVar2.U = spannableStringBuilder;
                    } else {
                        ieVar2.U = hm.S2(nd6.a0("AddMembersAlertNamesText", null, 2131754392, sb, N0.title));
                    }
                    alertDialog$Builder.j(nd6.M0(2131754479, null), new ux4(gv5Var, (byte) 17));
                    alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                    alertDialog$Builder.o();
                    return;
                }
                return;
            case 5:
                p pVar = (p) obj2;
                long longValue = ((Long) ((TextView) obj).getTag()).longValue();
                Long l = pVar.I0;
                if (l != null && longValue == l.longValue()) {
                    pVar.n0 = true;
                    pVar.f[0].setText("");
                    pVar.n0 = false;
                    pVar.I0 = 0L;
                    pVar.R0();
                } else {
                    pVar.f[0].setText(nd6.D0().q(this.c, false, true, true, pVar.D0.invoice.currency));
                }
                EditTextBoldCursor editTextBoldCursor = pVar.f[0];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                return;
            default:
                sxa sxaVar = (sxa) obj2;
                String str = (String) obj;
                e Q = LaunchActivity.Q();
                if (Q != 0) {
                    ?? obj3 = new Object();
                    obj3.a = true;
                    hg9 hg9Var = new hg9(sxaVar.S1, str, this.c, sxaVar.J0);
                    hg9Var.f = new hua(sxaVar, (byte) 1);
                    Q.showAsSheet(hg9Var, obj3);
                    return;
                }
                return;
        }
    }
}
