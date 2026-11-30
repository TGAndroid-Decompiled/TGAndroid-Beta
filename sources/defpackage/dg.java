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
public final class dg implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;

    public dg(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
    }

    @Override
    public final void onClick(View view) {
        Activity X;
        byte b = this.a;
        long j = this.c;
        Object obj = this.d;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((id[]) obj2)[0].dismiss();
                ((te3) obj).run(-j);
                return;
            case 1:
                ((id[]) obj2)[0].dismiss();
                ((te3) obj).run(-j);
                return;
            case 2:
                final n92 n92Var = (n92) obj2;
                final boolean[] zArr = (boolean[]) obj;
                if (!zArr[0]) {
                    final id idVar = new id(3, null, n92Var.getParentActivity());
                    idVar.q(400L);
                    zArr[0] = true;
                    final boolean z = !n92Var.N.d();
                    if (n92Var.N.getCheckBox().G == null) {
                        n92Var.N.setChecked(z);
                    }
                    zg1 G0 = n92Var.getMessagesController().G0();
                    final long j2 = this.c;
                    G0.a(j2, new ngc() {
                        @Override
                        public final void a(Object obj3) {
                            int i;
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj3;
                            n92 n92Var2 = n92.this;
                            TLRPC.Chat chat = n92Var2.x0;
                            int i2 = chat.level;
                            int i3 = tL_premium_boostsStatus.level;
                            if (i2 != i3) {
                                chat.level = i3;
                                n92Var2.getMessagesController().a4(n92Var2.x0, false);
                            }
                            Switch checkBox = n92Var2.N.getCheckBox();
                            if (tL_premium_boostsStatus.level < n92Var2.getMessagesController().l4.d2.f()) {
                                i = 2131232532;
                            } else {
                                i = 0;
                            }
                            checkBox.setIcon(i);
                            boolean z2 = z;
                            boolean[] zArr2 = zArr;
                            id idVar2 = idVar;
                            if (z2 && tL_premium_boostsStatus.level < n92Var2.getMessagesController().l4.d2.f()) {
                                n92Var2.N.setChecked(false);
                                zArr2[0] = false;
                                zg1 G02 = n92Var2.getMessagesController().G0();
                                long j3 = j2;
                                G02.b(j3, tL_premium_boostsStatus, new p8c(n92Var2, idVar2, tL_premium_boostsStatus, j3, (byte) 1));
                                return;
                            }
                            TLRPC.TL_channels_toggleAutotranslation tL_channels_toggleAutotranslation = new TLRPC.TL_channels_toggleAutotranslation();
                            n92Var2.getMessagesController();
                            tL_channels_toggleAutotranslation.channel = ef7.i1(n92Var2.x0);
                            tL_channels_toggleAutotranslation.enabled = z2;
                            n92Var2.N.setChecked(z2);
                            zArr2[0] = false;
                            idVar2.dismiss();
                            n92Var2.getConnectionsManager().sendRequest(tL_channels_toggleAutotranslation, new s81((byte) 2, n92Var2, z2), 64);
                        }
                    });
                    return;
                }
                return;
            case 3:
                gk3 gk3Var = (gk3) obj2;
                boolean hasUnread = ((ag3) obj).getHasUnread();
                long j3 = this.c;
                if (hasUnread) {
                    gk3Var.x4(j3);
                } else {
                    gk3Var.getMessagesController().s3(j3, null, 0L);
                }
                gk3Var.finishPreviewFragment();
                return;
            case 4:
                ov5 ov5Var = (ov5) obj2;
                Context context = (Context) obj;
                ik6 ik6Var = ov5Var.Z1;
                if ((ov5Var.g2 != null || !ik6Var.i()) && (X = hl.X(context)) != null) {
                    if (ov5Var.g2 != null) {
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < ik6Var.m(); i++) {
                            arrayList.add(Long.valueOf(ik6Var.j(i)));
                        }
                        ev3 ev3Var = (ev3) ov5Var.g2.b;
                        ArrayList arrayList2 = ev3Var.e;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        ev3Var.d0();
                        dv3 dv3Var = ev3Var.f;
                        if (dv3Var != null) {
                            dv3Var.a();
                        }
                        ov5Var.dismiss();
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(X);
                    String G = xd6.G(ik6Var.m(), "AddManyMembersAlertTitle", new Object[0]);
                    id idVar2 = alertDialog$Builder.a;
                    idVar2.S = G;
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < ik6Var.m(); i2++) {
                        TLRPC.User X1 = ef7.s1(ov5Var.a).X1(Long.valueOf(ik6Var.j(i2)));
                        if (X1 != null) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append("**");
                            sb.append(wv2.m(0, X1.first_name, X1.last_name));
                            sb.append("**");
                        }
                    }
                    TLRPC.Chat M0 = ef7.s1(ov5Var.a).M0(Long.valueOf(j));
                    if (ik6Var.m() > 5) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hl.T2(xd6.G(ik6Var.m(), "AddManyMembersAlertNamesText", M0.title)));
                        String format = String.format("%d", Integer.valueOf(ik6Var.m()));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                        if (indexOf >= 0) {
                            spannableStringBuilder.setSpan(new xbc(hl.o()), indexOf, format.length() + indexOf, 33);
                        }
                        idVar2.U = spannableStringBuilder;
                    } else {
                        idVar2.U = hl.T2(xd6.a0("AddMembersAlertNamesText", null, 2131754392, sb, M0.title));
                    }
                    alertDialog$Builder.j(xd6.M0(2131754479, null), new n25(ov5Var, (byte) 13));
                    alertDialog$Builder.g(xd6.M0(2131752562, null), null);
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
                    pVar.Q0();
                } else {
                    pVar.f[0].setText(xd6.D0().q(this.c, false, true, true, pVar.D0.invoice.currency));
                }
                EditTextBoldCursor editTextBoldCursor = pVar.f[0];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                return;
            default:
                sya syaVar = (sya) obj2;
                String str = (String) obj;
                e Q = LaunchActivity.Q();
                if (Q != 0) {
                    ?? obj3 = new Object();
                    obj3.a = true;
                    eh9 eh9Var = new eh9(syaVar.S1, str, this.c, syaVar.J0);
                    eh9Var.f = new gva(syaVar, (byte) 1);
                    Q.showAsSheet(eh9Var, obj3);
                    return;
                }
                return;
        }
    }
}
