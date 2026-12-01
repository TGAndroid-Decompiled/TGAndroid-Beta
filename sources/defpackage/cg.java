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
                ((nf3) obj).run(-j);
                return;
            case 1:
                ((hd[]) obj2)[0].dismiss();
                ((nf3) obj).run(-j);
                return;
            case 2:
                final ha2 ha2Var = (ha2) obj2;
                final boolean[] zArr = (boolean[]) obj;
                if (!zArr[0]) {
                    final hd hdVar = new hd(3, null, ha2Var.getParentActivity());
                    hdVar.q(400L);
                    zArr[0] = true;
                    final boolean z = !ha2Var.N.d();
                    if (ha2Var.N.getCheckBox().G == null) {
                        ha2Var.N.setChecked(z);
                    }
                    lh1 G0 = ha2Var.getMessagesController().G0();
                    final long j2 = this.c;
                    G0.a(j2, new phc() {
                        @Override
                        public final void a(Object obj3) {
                            int i;
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj3;
                            ha2 ha2Var2 = ha2.this;
                            TLRPC.Chat chat = ha2Var2.x0;
                            int i2 = chat.level;
                            int i3 = tL_premium_boostsStatus.level;
                            if (i2 != i3) {
                                chat.level = i3;
                                ha2Var2.getMessagesController().a4(ha2Var2.x0, false);
                            }
                            Switch checkBox = ha2Var2.N.getCheckBox();
                            if (tL_premium_boostsStatus.level < ha2Var2.getMessagesController().l4.d2.f()) {
                                i = 2131232532;
                            } else {
                                i = 0;
                            }
                            checkBox.setIcon(i);
                            boolean z2 = z;
                            boolean[] zArr2 = zArr;
                            hd hdVar2 = hdVar;
                            if (z2 && tL_premium_boostsStatus.level < ha2Var2.getMessagesController().l4.d2.f()) {
                                ha2Var2.N.setChecked(false);
                                zArr2[0] = false;
                                lh1 G02 = ha2Var2.getMessagesController().G0();
                                long j3 = j2;
                                G02.b(j3, tL_premium_boostsStatus, new r9c(ha2Var2, hdVar2, tL_premium_boostsStatus, j3, (byte) 1));
                                return;
                            }
                            TLRPC.TL_channels_toggleAutotranslation tL_channels_toggleAutotranslation = new TLRPC.TL_channels_toggleAutotranslation();
                            ha2Var2.getMessagesController();
                            tL_channels_toggleAutotranslation.channel = fg7.i1(ha2Var2.x0);
                            tL_channels_toggleAutotranslation.enabled = z2;
                            ha2Var2.N.setChecked(z2);
                            zArr2[0] = false;
                            hdVar2.dismiss();
                            ha2Var2.getConnectionsManager().sendRequest(tL_channels_toggleAutotranslation, new e91((byte) 2, ha2Var2, z2), 64);
                        }
                    });
                    return;
                }
                return;
            case 3:
                yk3 yk3Var = (yk3) obj2;
                boolean hasUnread = ((tg3) obj).getHasUnread();
                long j3 = this.c;
                if (hasUnread) {
                    yk3Var.x4(j3);
                } else {
                    yk3Var.getMessagesController().s3(j3, null, 0L);
                }
                yk3Var.finishPreviewFragment();
                return;
            case 4:
                mw5 mw5Var = (mw5) obj2;
                Context context = (Context) obj;
                fl6 fl6Var = mw5Var.V1;
                if ((mw5Var.c2 != null || !fl6Var.i()) && (X = gl.X(context)) != null) {
                    if (mw5Var.c2 != null) {
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < fl6Var.m(); i++) {
                            arrayList.add(Long.valueOf(fl6Var.j(i)));
                        }
                        bw3 bw3Var = (bw3) mw5Var.c2.b;
                        ArrayList arrayList2 = bw3Var.e;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        bw3Var.d0();
                        aw3 aw3Var = bw3Var.f;
                        if (aw3Var != null) {
                            aw3Var.a();
                        }
                        mw5Var.dismiss();
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(X);
                    String G = ue6.G(fl6Var.m(), "AddManyMembersAlertTitle", new Object[0]);
                    hd hdVar2 = alertDialog$Builder.a;
                    hdVar2.S = G;
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < fl6Var.m(); i2++) {
                        TLRPC.User X1 = fg7.s1(mw5Var.a).X1(Long.valueOf(fl6Var.j(i2)));
                        if (X1 != null) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append("**");
                            sb.append(pw2.m(0, X1.first_name, X1.last_name));
                            sb.append("**");
                        }
                    }
                    TLRPC.Chat M0 = fg7.s1(mw5Var.a).M0(Long.valueOf(j));
                    if (fl6Var.m() > 5) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(gl.T2(ue6.G(fl6Var.m(), "AddManyMembersAlertNamesText", M0.title)));
                        String format = String.format("%d", Integer.valueOf(fl6Var.m()));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                        if (indexOf >= 0) {
                            spannableStringBuilder.setSpan(new zcc(gl.o()), indexOf, format.length() + indexOf, 33);
                        }
                        hdVar2.U = spannableStringBuilder;
                    } else {
                        hdVar2.U = gl.T2(ue6.a0("AddMembersAlertNamesText", null, 2131754392, sb, M0.title));
                    }
                    alertDialog$Builder.j(ue6.M0(2131754479, null), new t25(mw5Var, (byte) 14));
                    alertDialog$Builder.g(ue6.M0(2131752562, null), null);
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
                    pVar.f[0].setText(ue6.D0().q(this.c, false, true, true, pVar.D0.invoice.currency));
                }
                EditTextBoldCursor editTextBoldCursor = pVar.f[0];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                return;
            default:
                tza tzaVar = (tza) obj2;
                String str = (String) obj;
                e Q = LaunchActivity.Q();
                if (Q != 0) {
                    ?? obj3 = new Object();
                    obj3.a = true;
                    fi9 fi9Var = new fi9(tzaVar.O1, str, this.c, tzaVar.H0);
                    fi9Var.f = new hwa(tzaVar, (byte) 1);
                    Q.showAsSheet(fi9Var, obj3);
                    return;
                }
                return;
        }
    }
}
