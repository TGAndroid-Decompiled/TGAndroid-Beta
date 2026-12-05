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
public final class lg implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;

    public lg(Object obj, Object obj2, long j, byte b) {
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
                ((qd[]) obj2)[0].dismiss();
                ((gg3) obj).run(-j);
                return;
            case 1:
                ((qd[]) obj2)[0].dismiss();
                ((gg3) obj).run(-j);
                return;
            case 2:
                final ua2 ua2Var = (ua2) obj2;
                final boolean[] zArr = (boolean[]) obj;
                if (!zArr[0]) {
                    final qd qdVar = new qd(3, null, ua2Var.getParentActivity());
                    qdVar.q(400L);
                    zArr[0] = true;
                    final boolean z = !ua2Var.N.d();
                    if (ua2Var.N.getCheckBox().G == null) {
                        ua2Var.N.setChecked(z);
                    }
                    yh1 G0 = ua2Var.getMessagesController().G0();
                    final long j2 = this.c;
                    G0.a(j2, new fkc() {
                        @Override
                        public final void a(Object obj3) {
                            int i;
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj3;
                            ua2 ua2Var2 = ua2.this;
                            TLRPC.Chat chat = ua2Var2.x0;
                            int i2 = chat.level;
                            int i3 = tL_premium_boostsStatus.level;
                            if (i2 != i3) {
                                chat.level = i3;
                                ua2Var2.getMessagesController().b4(ua2Var2.x0, false);
                            }
                            Switch checkBox = ua2Var2.N.getCheckBox();
                            if (tL_premium_boostsStatus.level < ua2Var2.getMessagesController().n4.f2.f()) {
                                i = 2131232537;
                            } else {
                                i = 0;
                            }
                            checkBox.setIcon(i);
                            boolean z2 = z;
                            boolean[] zArr2 = zArr;
                            qd qdVar2 = qdVar;
                            if (z2 && tL_premium_boostsStatus.level < ua2Var2.getMessagesController().n4.f2.f()) {
                                ua2Var2.N.setChecked(false);
                                zArr2[0] = false;
                                yh1 G02 = ua2Var2.getMessagesController().G0();
                                long j3 = j2;
                                G02.b(j3, tL_premium_boostsStatus, new dcc(ua2Var2, qdVar2, tL_premium_boostsStatus, j3, (byte) 1));
                                return;
                            }
                            TLRPC.TL_channels_toggleAutotranslation tL_channels_toggleAutotranslation = new TLRPC.TL_channels_toggleAutotranslation();
                            ua2Var2.getMessagesController();
                            tL_channels_toggleAutotranslation.channel = kh7.i1(ua2Var2.x0);
                            tL_channels_toggleAutotranslation.enabled = z2;
                            ua2Var2.N.setChecked(z2);
                            zArr2[0] = false;
                            qdVar2.dismiss();
                            ua2Var2.getConnectionsManager().sendRequest(tL_channels_toggleAutotranslation, new r91((byte) 2, ua2Var2, z2), 64);
                        }
                    });
                    return;
                }
                return;
            case 3:
                rl3 rl3Var = (rl3) obj2;
                boolean hasUnread = ((mh3) obj).getHasUnread();
                long j3 = this.c;
                if (hasUnread) {
                    rl3Var.y4(j3);
                } else {
                    rl3Var.getMessagesController().s3(j3, null, 0L);
                }
                rl3Var.finishPreviewFragment();
                return;
            case 4:
                qx5 qx5Var = (qx5) obj2;
                Context context = (Context) obj;
                lm6 lm6Var = qx5Var.V1;
                if ((qx5Var.c2 != null || !lm6Var.i()) && (X = pl.X(context)) != null) {
                    if (qx5Var.c2 != null) {
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < lm6Var.m(); i++) {
                            arrayList.add(Long.valueOf(lm6Var.j(i)));
                        }
                        xw3 xw3Var = (xw3) qx5Var.c2.b;
                        ArrayList arrayList2 = xw3Var.e;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        xw3Var.e0();
                        ww3 ww3Var = xw3Var.f;
                        if (ww3Var != null) {
                            ww3Var.a();
                        }
                        qx5Var.dismiss();
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(X);
                    String G = ag6.G(lm6Var.m(), "AddManyMembersAlertTitle", new Object[0]);
                    qd qdVar2 = alertDialog$Builder.a;
                    qdVar2.S = G;
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < lm6Var.m(); i2++) {
                        TLRPC.User X1 = kh7.s1(qx5Var.a).X1(Long.valueOf(lm6Var.j(i2)));
                        if (X1 != null) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append("**");
                            sb.append(ix2.m(0, X1.first_name, X1.last_name));
                            sb.append("**");
                        }
                    }
                    TLRPC.Chat M0 = kh7.s1(qx5Var.a).M0(Long.valueOf(j));
                    if (lm6Var.m() > 5) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pl.U2(ag6.G(lm6Var.m(), "AddManyMembersAlertNamesText", M0.title)));
                        String format = String.format("%d", Integer.valueOf(lm6Var.m()));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                        if (indexOf >= 0) {
                            spannableStringBuilder.setSpan(new ofc(pl.o()), indexOf, format.length() + indexOf, 33);
                        }
                        qdVar2.U = spannableStringBuilder;
                    } else {
                        qdVar2.U = pl.U2(ag6.a0("AddMembersAlertNamesText", null, 2131754392, sb, M0.title));
                    }
                    alertDialog$Builder.j(ag6.M0(2131754479, null), new x35(qx5Var, (byte) 14));
                    alertDialog$Builder.g(ag6.M0(2131752562, null), null);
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
                    pVar.f[0].setText(ag6.D0().q(this.c, false, true, true, pVar.D0.invoice.currency));
                }
                EditTextBoldCursor editTextBoldCursor = pVar.f[0];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                return;
            default:
                d2b d2bVar = (d2b) obj2;
                String str = (String) obj;
                e Q = LaunchActivity.Q();
                if (Q != 0) {
                    ?? obj3 = new Object();
                    obj3.a = true;
                    ek9 ek9Var = new ek9(d2bVar.O1, str, this.c, d2bVar.H0);
                    ek9Var.f = new sya(d2bVar, (byte) 1);
                    Q.showAsSheet(ek9Var, obj3);
                    return;
                }
                return;
        }
    }
}
