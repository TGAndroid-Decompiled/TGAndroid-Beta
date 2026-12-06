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
public final class rg implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;

    public rg(Object obj, Object obj2, long j, byte b) {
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
                ((wd[]) obj2)[0].dismiss();
                ((mg3) obj).run(-j);
                return;
            case 1:
                ((wd[]) obj2)[0].dismiss();
                ((mg3) obj).run(-j);
                return;
            case 2:
                final za2 za2Var = (za2) obj2;
                final boolean[] zArr = (boolean[]) obj;
                if (!zArr[0]) {
                    final wd wdVar = new wd(3, null, za2Var.getParentActivity());
                    wdVar.t(400L);
                    zArr[0] = true;
                    final boolean z = !za2Var.N.d();
                    if (za2Var.N.getCheckBox().G == null) {
                        za2Var.N.setChecked(z);
                    }
                    ei1 G0 = za2Var.getMessagesController().G0();
                    final long j2 = this.c;
                    G0.a(j2, new mkc() {
                        @Override
                        public final void a(Object obj3) {
                            int i;
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj3;
                            za2 za2Var2 = za2.this;
                            TLRPC.Chat chat = za2Var2.x0;
                            int i2 = chat.level;
                            int i3 = tL_premium_boostsStatus.level;
                            if (i2 != i3) {
                                chat.level = i3;
                                za2Var2.getMessagesController().b4(za2Var2.x0, false);
                            }
                            Switch checkBox = za2Var2.N.getCheckBox();
                            if (tL_premium_boostsStatus.level < za2Var2.getMessagesController().n4.f2.f()) {
                                i = 2131232537;
                            } else {
                                i = 0;
                            }
                            checkBox.setIcon(i);
                            boolean z2 = z;
                            boolean[] zArr2 = zArr;
                            wd wdVar2 = wdVar;
                            if (z2 && tL_premium_boostsStatus.level < za2Var2.getMessagesController().n4.f2.f()) {
                                za2Var2.N.setChecked(false);
                                zArr2[0] = false;
                                ei1 G02 = za2Var2.getMessagesController().G0();
                                long j3 = j2;
                                G02.b(j3, tL_premium_boostsStatus, new jcc(za2Var2, wdVar2, tL_premium_boostsStatus, j3, (byte) 1));
                                return;
                            }
                            TLRPC.TL_channels_toggleAutotranslation tL_channels_toggleAutotranslation = new TLRPC.TL_channels_toggleAutotranslation();
                            za2Var2.getMessagesController();
                            tL_channels_toggleAutotranslation.channel = qh7.i1(za2Var2.x0);
                            tL_channels_toggleAutotranslation.enabled = z2;
                            za2Var2.N.setChecked(z2);
                            zArr2[0] = false;
                            wdVar2.dismiss();
                            za2Var2.getConnectionsManager().sendRequest(tL_channels_toggleAutotranslation, new w91((byte) 2, za2Var2, z2), 64);
                        }
                    });
                    return;
                }
                return;
            case 3:
                xl3 xl3Var = (xl3) obj2;
                boolean hasUnread = ((sh3) obj).getHasUnread();
                long j3 = this.c;
                if (hasUnread) {
                    xl3Var.y4(j3);
                } else {
                    xl3Var.getMessagesController().s3(j3, null, 0L);
                }
                xl3Var.finishPreviewFragment();
                return;
            case 4:
                vx5 vx5Var = (vx5) obj2;
                Context context = (Context) obj;
                qm6 qm6Var = vx5Var.V1;
                if ((vx5Var.c2 != null || !qm6Var.i()) && (X = ul.X(context)) != null) {
                    if (vx5Var.c2 != null) {
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < qm6Var.m(); i++) {
                            arrayList.add(Long.valueOf(qm6Var.j(i)));
                        }
                        bx3 bx3Var = (bx3) vx5Var.c2.b;
                        ArrayList arrayList2 = bx3Var.e;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        bx3Var.e0();
                        ax3 ax3Var = bx3Var.f;
                        if (ax3Var != null) {
                            ax3Var.a();
                        }
                        vx5Var.dismiss();
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(X);
                    String G = fg6.G(qm6Var.m(), "AddManyMembersAlertTitle", new Object[0]);
                    wd wdVar2 = alertDialog$Builder.a;
                    wdVar2.S = G;
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < qm6Var.m(); i2++) {
                        TLRPC.User X1 = qh7.s1(vx5Var.a).X1(Long.valueOf(qm6Var.j(i2)));
                        if (X1 != null) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append("**");
                            sb.append(nx2.m(0, X1.first_name, X1.last_name));
                            sb.append("**");
                        }
                    }
                    TLRPC.Chat M0 = qh7.s1(vx5Var.a).M0(Long.valueOf(j));
                    if (qm6Var.m() > 5) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ul.U2(fg6.G(qm6Var.m(), "AddManyMembersAlertNamesText", M0.title)));
                        String format = String.format("%d", Integer.valueOf(qm6Var.m()));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                        if (indexOf >= 0) {
                            spannableStringBuilder.setSpan(new vfc(ul.o()), indexOf, format.length() + indexOf, 33);
                        }
                        wdVar2.U = spannableStringBuilder;
                    } else {
                        wdVar2.U = ul.U2(fg6.a0("AddMembersAlertNamesText", null, 2131754392, sb, M0.title));
                    }
                    alertDialog$Builder.j(fg6.M0(2131754479, null), new d45(vx5Var, (byte) 14));
                    alertDialog$Builder.g(fg6.M0(2131752563, null), null);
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
                    pVar.f[0].setText(fg6.D0().q(this.c, false, true, true, pVar.D0.invoice.currency));
                }
                EditTextBoldCursor editTextBoldCursor = pVar.f[0];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                return;
            default:
                m2b m2bVar = (m2b) obj2;
                String str = (String) obj;
                e Q = LaunchActivity.Q();
                if (Q != 0) {
                    ?? obj3 = new Object();
                    obj3.a = true;
                    pk9 pk9Var = new pk9(m2bVar.O1, str, this.c, m2bVar.H0);
                    pk9Var.f = new bza(m2bVar, (byte) 1);
                    Q.showAsSheet(pk9Var, obj3);
                    return;
                }
                return;
        }
    }
}
