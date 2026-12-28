package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
public final class uh implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;

    public uh(Object obj, Object obj2, long j, byte b) {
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
                ((ze[]) obj2)[0].dismiss();
                ((rh3) obj).run(-j);
                return;
            case 1:
                ((ze[]) obj2)[0].dismiss();
                ((rh3) obj).run(-j);
                return;
            case 2:
                final ab2 ab2Var = (ab2) obj2;
                final boolean[] zArr = (boolean[]) obj;
                if (!zArr[0]) {
                    final ze zeVar = new ze(3, null, ab2Var.getParentActivity());
                    zeVar.r(400L);
                    zArr[0] = true;
                    final boolean z = !ab2Var.R.d();
                    if (ab2Var.R.getCheckBox().J == null) {
                        ab2Var.R.setChecked(z);
                    }
                    ki1 I0 = ab2Var.getMessagesController().I0();
                    final long j2 = this.c;
                    I0.a(j2, new d8f() {
                        @Override
                        public final void a(Object obj3) {
                            int i;
                            ahd ahdVar = (ahd) obj3;
                            ab2 ab2Var2 = ab2.this;
                            tub tubVar = ab2Var2.B0;
                            int i2 = tubVar.level;
                            int i3 = ahdVar.level;
                            if (i2 != i3) {
                                tubVar.level = i3;
                                ab2Var2.getMessagesController().h4(ab2Var2.B0, false);
                            }
                            Switch checkBox = ab2Var2.R.getCheckBox();
                            if (ahdVar.level < ab2Var2.getMessagesController().r4.k2.f()) {
                                i = 2131232544;
                            } else {
                                i = 0;
                            }
                            checkBox.setIcon(i);
                            boolean z2 = z;
                            boolean[] zArr2 = zArr;
                            ze zeVar2 = zeVar;
                            if (z2 && ahdVar.level < ab2Var2.getMessagesController().r4.k2.f()) {
                                ab2Var2.R.setChecked(false);
                                zArr2[0] = false;
                                ki1 I02 = ab2Var2.getMessagesController().I0();
                                long j3 = j2;
                                I02.b(j3, ahdVar, new yze(ab2Var2, zeVar2, ahdVar, j3, (byte) 1));
                                return;
                            }
                            ?? tLMethod = new TLMethod();
                            ab2Var2.getMessagesController();
                            tLMethod.channel = gj7.k1(ab2Var2.B0);
                            tLMethod.enabled = z2;
                            ab2Var2.R.setChecked(z2);
                            zArr2[0] = false;
                            zeVar2.dismiss();
                            ab2Var2.getConnectionsManager().sendRequest(tLMethod, new ka1(ab2Var2, z2, (byte) 2), 64);
                        }
                    });
                    return;
                }
                return;
            case 3:
                zm3 zm3Var = (zm3) obj2;
                boolean hasUnread = ((xi3) obj).getHasUnread();
                long j3 = this.c;
                if (hasUnread) {
                    zm3Var.G4(j3);
                } else {
                    zm3Var.getMessagesController().x3(j3, null, 0L);
                }
                zm3Var.finishPreviewFragment();
                return;
            case 4:
                k06 k06Var = (k06) obj2;
                Context context = (Context) obj;
                xo6 xo6Var = k06Var.Y1;
                if ((k06Var.f2 != null || !xo6Var.i()) && (X = nm.X(context)) != null) {
                    if (k06Var.f2 != null) {
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < xo6Var.m(); i++) {
                            arrayList.add(Long.valueOf(xo6Var.j(i)));
                        }
                        hy3 hy3Var = (hy3) k06Var.f2.b;
                        ArrayList arrayList2 = hy3Var.e;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        hy3Var.m0();
                        gy3 gy3Var = hy3Var.f;
                        if (gy3Var != null) {
                            gy3Var.a();
                        }
                        k06Var.dismiss();
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(X);
                    String G = ki6.G(xo6Var.m(), "AddManyMembersAlertTitle", new Object[0]);
                    ze zeVar2 = alertDialog$Builder.a;
                    zeVar2.V = G;
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < xo6Var.m(); i2++) {
                        qzc b2 = gj7.w1(k06Var.a).b2(Long.valueOf(xo6Var.j(i2)));
                        if (b2 != null) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append("**");
                            sb.append(hx2.m(0, b2.first_name, b2.last_name));
                            sb.append("**");
                        }
                    }
                    tub O0 = gj7.w1(k06Var.a).O0(Long.valueOf(j));
                    if (xo6Var.m() > 5) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nm.X2(ki6.G(xo6Var.m(), "AddManyMembersAlertNamesText", O0.title)));
                        String format = String.format("%d", Integer.valueOf(xo6Var.m()));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                        if (indexOf >= 0) {
                            spannableStringBuilder.setSpan(new a3f(nm.o()), indexOf, format.length() + indexOf, 33);
                        }
                        zeVar2.X = spannableStringBuilder;
                    } else {
                        zeVar2.X = nm.X2(ki6.a0("AddMembersAlertNamesText", null, 2131754392, sb, O0.title));
                    }
                    alertDialog$Builder.j(ki6.M0(2131754479, null), new s15(k06Var, (byte) 18));
                    alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                    alertDialog$Builder.o();
                    return;
                }
                return;
            case 5:
                m mVar = (m) obj2;
                long longValue = ((Long) ((TextView) obj).getTag()).longValue();
                Long l = mVar.L0;
                if (l != null && longValue == l.longValue()) {
                    mVar.q0 = true;
                    mVar.f[0].setText("");
                    mVar.q0 = false;
                    mVar.L0 = 0L;
                    mVar.Z0();
                } else {
                    mVar.f[0].setText(ki6.D0().q(this.c, false, true, true, mVar.G0.invoice.currency));
                }
                EditTextBoldCursor editTextBoldCursor = mVar.f[0];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                return;
            default:
                c3b c3bVar = (c3b) obj2;
                String str = (String) obj;
                e R = LaunchActivity.R();
                if (R != 0) {
                    ?? obj3 = new Object();
                    obj3.a = true;
                    ol9 ol9Var = new ol9(c3bVar.R1, str, this.c, c3bVar.K0);
                    ol9Var.f = new oza(c3bVar, (byte) 1);
                    R.showAsSheet(ol9Var, obj3);
                    return;
                }
                return;
        }
    }
}
