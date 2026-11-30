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
public final class cg implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;

    public cg(Object obj, Object obj2, long j, byte b) {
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
                ((hd[]) obj2)[0].dismiss();
                ((qe3) obj).run(-j);
                return;
            case 1:
                ((hd[]) obj2)[0].dismiss();
                ((qe3) obj).run(-j);
                return;
            case 2:
                final m92 m92Var = (m92) obj2;
                final boolean[] zArr = (boolean[]) obj;
                if (!zArr[0]) {
                    final hd hdVar = new hd(3, null, m92Var.getParentActivity());
                    hdVar.q(400L);
                    zArr[0] = true;
                    final boolean z = !m92Var.N.d();
                    if (m92Var.N.getCheckBox().G == null) {
                        m92Var.N.setChecked(z);
                    }
                    zg1 G0 = m92Var.getMessagesController().G0();
                    final long j2 = this.c;
                    G0.a(j2, new gfc() {
                        @Override
                        public final void a(Object obj3) {
                            int i;
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj3;
                            m92 m92Var2 = m92.this;
                            TLRPC.Chat chat = m92Var2.x0;
                            int i2 = chat.level;
                            int i3 = tL_premium_boostsStatus.level;
                            if (i2 != i3) {
                                chat.level = i3;
                                m92Var2.getMessagesController().a4(m92Var2.x0, false);
                            }
                            Switch checkBox = m92Var2.N.getCheckBox();
                            if (tL_premium_boostsStatus.level < m92Var2.getMessagesController().l4.c2.f()) {
                                i = 2131232532;
                            } else {
                                i = 0;
                            }
                            checkBox.setIcon(i);
                            boolean z2 = z;
                            boolean[] zArr2 = zArr;
                            hd hdVar2 = hdVar;
                            if (z2 && tL_premium_boostsStatus.level < m92Var2.getMessagesController().l4.c2.f()) {
                                m92Var2.N.setChecked(false);
                                zArr2[0] = false;
                                zg1 G02 = m92Var2.getMessagesController().G0();
                                long j3 = j2;
                                G02.b(j3, tL_premium_boostsStatus, new i7c(m92Var2, hdVar2, tL_premium_boostsStatus, j3, (byte) 1));
                                return;
                            }
                            TLRPC.TL_channels_toggleAutotranslation tL_channels_toggleAutotranslation = new TLRPC.TL_channels_toggleAutotranslation();
                            m92Var2.getMessagesController();
                            tL_channels_toggleAutotranslation.channel = ce7.i1(m92Var2.x0);
                            tL_channels_toggleAutotranslation.enabled = z2;
                            m92Var2.N.setChecked(z2);
                            zArr2[0] = false;
                            hdVar2.dismiss();
                            m92Var2.getConnectionsManager().sendRequest(tL_channels_toggleAutotranslation, new s81((byte) 2, m92Var2, z2), 64);
                        }
                    });
                    return;
                }
                return;
            case 3:
                dk3 dk3Var = (dk3) obj2;
                boolean hasUnread = ((xf3) obj).getHasUnread();
                long j3 = this.c;
                if (hasUnread) {
                    dk3Var.x4(j3);
                } else {
                    dk3Var.getMessagesController().s3(j3, null, 0L);
                }
                dk3Var.finishPreviewFragment();
                return;
            case 4:
                lu5 lu5Var = (lu5) obj2;
                Context context = (Context) obj;
                ej6 ej6Var = lu5Var.Z1;
                if ((lu5Var.g2 != null || !ej6Var.i()) && (X = gl.X(context)) != null) {
                    if (lu5Var.g2 != null) {
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < ej6Var.m(); i++) {
                            arrayList.add(Long.valueOf(ej6Var.j(i)));
                        }
                        av3 av3Var = (av3) lu5Var.g2.b;
                        ArrayList arrayList2 = av3Var.e;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        av3Var.c0();
                        zu3 zu3Var = av3Var.f;
                        if (zu3Var != null) {
                            zu3Var.a();
                        }
                        lu5Var.dismiss();
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(X);
                    String G = sc6.G(ej6Var.m(), "AddManyMembersAlertTitle", new Object[0]);
                    hd hdVar2 = alertDialog$Builder.a;
                    hdVar2.S = G;
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < ej6Var.m(); i2++) {
                        TLRPC.User X1 = ce7.s1(lu5Var.a).X1(Long.valueOf(ej6Var.j(i2)));
                        if (X1 != null) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append("**");
                            sb.append(uv2.m(0, X1.first_name, X1.last_name));
                            sb.append("**");
                        }
                    }
                    TLRPC.Chat M0 = ce7.s1(lu5Var.a).M0(Long.valueOf(j));
                    if (ej6Var.m() > 5) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(gl.T2(sc6.G(ej6Var.m(), "AddManyMembersAlertNamesText", M0.title)));
                        String format = String.format("%d", Integer.valueOf(ej6Var.m()));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                        if (indexOf >= 0) {
                            spannableStringBuilder.setSpan(new qac(gl.o()), indexOf, format.length() + indexOf, 33);
                        }
                        hdVar2.U = spannableStringBuilder;
                    } else {
                        hdVar2.U = gl.T2(sc6.a0("AddMembersAlertNamesText", null, 2131754392, sb, M0.title));
                    }
                    alertDialog$Builder.j(sc6.M0(2131754479, null), new b15(lu5Var, (byte) 14));
                    alertDialog$Builder.g(sc6.M0(2131752562, null), null);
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
                    pVar.f[0].setText(sc6.D0().q(this.c, false, true, true, pVar.D0.invoice.currency));
                }
                EditTextBoldCursor editTextBoldCursor = pVar.f[0];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                return;
            default:
                kxa kxaVar = (kxa) obj2;
                String str = (String) obj;
                e Q = LaunchActivity.Q();
                if (Q != 0) {
                    ?? obj3 = new Object();
                    obj3.a = true;
                    xf9 xf9Var = new xf9(kxaVar.S1, str, this.c, kxaVar.J0);
                    xf9Var.f = new yta(kxaVar, (byte) 1);
                    Q.showAsSheet(xf9Var, obj3);
                    return;
                }
                return;
        }
    }
}
