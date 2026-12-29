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
                ((sh3) obj).run(-j);
                return;
            case 1:
                ((ze[]) obj2)[0].dismiss();
                ((sh3) obj).run(-j);
                return;
            case 2:
                final bb2 bb2Var = (bb2) obj2;
                final boolean[] zArr = (boolean[]) obj;
                if (!zArr[0]) {
                    final ze zeVar = new ze(3, null, bb2Var.getParentActivity());
                    zeVar.r(400L);
                    zArr[0] = true;
                    final boolean z = !bb2Var.R.d();
                    if (bb2Var.R.getCheckBox().J == null) {
                        bb2Var.R.setChecked(z);
                    }
                    li1 I0 = bb2Var.getMessagesController().I0();
                    final long j2 = this.c;
                    I0.a(j2, new ubf() {
                        @Override
                        public final void a(Object obj3) {
                            int i;
                            ujd ujdVar = (ujd) obj3;
                            bb2 bb2Var2 = bb2.this;
                            bxb bxbVar = bb2Var2.B0;
                            int i2 = bxbVar.level;
                            int i3 = ujdVar.level;
                            if (i2 != i3) {
                                bxbVar.level = i3;
                                bb2Var2.getMessagesController().f4(bb2Var2.B0, false);
                            }
                            Switch checkBox = bb2Var2.R.getCheckBox();
                            if (ujdVar.level < bb2Var2.getMessagesController().r4.m2.f()) {
                                i = 2131232544;
                            } else {
                                i = 0;
                            }
                            checkBox.setIcon(i);
                            boolean z2 = z;
                            boolean[] zArr2 = zArr;
                            ze zeVar2 = zeVar;
                            if (z2 && ujdVar.level < bb2Var2.getMessagesController().r4.m2.f()) {
                                bb2Var2.R.setChecked(false);
                                zArr2[0] = false;
                                li1 I02 = bb2Var2.getMessagesController().I0();
                                long j3 = j2;
                                I02.b(j3, ujdVar, new k3f(bb2Var2, zeVar2, ujdVar, j3, (byte) 1));
                                return;
                            }
                            ?? tLMethod = new TLMethod();
                            bb2Var2.getMessagesController();
                            tLMethod.channel = mk7.k1(bb2Var2.B0);
                            tLMethod.enabled = z2;
                            bb2Var2.R.setChecked(z2);
                            zArr2[0] = false;
                            zeVar2.dismiss();
                            bb2Var2.getConnectionsManager().sendRequest(tLMethod, new la1(bb2Var2, z2, (byte) 2), 64);
                        }
                    });
                    return;
                }
                return;
            case 3:
                an3 an3Var = (an3) obj2;
                boolean hasUnread = ((yi3) obj).getHasUnread();
                long j3 = this.c;
                if (hasUnread) {
                    an3Var.G4(j3);
                } else {
                    an3Var.getMessagesController().v3(j3, null, 0L);
                }
                an3Var.finishPreviewFragment();
                return;
            case 4:
                l06 l06Var = (l06) obj2;
                Context context = (Context) obj;
                sp6 sp6Var = l06Var.Y1;
                if ((l06Var.f2 != null || !sp6Var.i()) && (X = nm.X(context)) != null) {
                    if (l06Var.f2 != null) {
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < sp6Var.m(); i++) {
                            arrayList.add(Long.valueOf(sp6Var.j(i)));
                        }
                        iy3 iy3Var = (iy3) l06Var.f2.b;
                        ArrayList arrayList2 = iy3Var.e;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        iy3Var.m0();
                        hy3 hy3Var = iy3Var.f;
                        if (hy3Var != null) {
                            hy3Var.a();
                        }
                        l06Var.dismiss();
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(X);
                    String G = fj6.G(sp6Var.m(), "AddManyMembersAlertTitle", new Object[0]);
                    ze zeVar2 = alertDialog$Builder.a;
                    zeVar2.V = G;
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < sp6Var.m(); i2++) {
                        k2d b2 = mk7.w1(l06Var.a).b2(Long.valueOf(sp6Var.j(i2)));
                        if (b2 != null) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append("**");
                            sb.append(jx2.m(0, b2.first_name, b2.last_name));
                            sb.append("**");
                        }
                    }
                    bxb O0 = mk7.w1(l06Var.a).O0(Long.valueOf(j));
                    if (sp6Var.m() > 5) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nm.X2(fj6.G(sp6Var.m(), "AddManyMembersAlertNamesText", O0.title)));
                        String format = String.format("%d", Integer.valueOf(sp6Var.m()));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                        if (indexOf >= 0) {
                            spannableStringBuilder.setSpan(new s6f(nm.o()), indexOf, format.length() + indexOf, 33);
                        }
                        zeVar2.X = spannableStringBuilder;
                    } else {
                        zeVar2.X = nm.X2(fj6.a0("AddMembersAlertNamesText", null, 2131754392, sb, O0.title));
                    }
                    alertDialog$Builder.j(fj6.M0(2131754479, null), new t15(l06Var, (byte) 18));
                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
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
                    mVar.f[0].setText(fj6.D0().q(this.c, false, true, true, mVar.G0.invoice.currency));
                }
                EditTextBoldCursor editTextBoldCursor = mVar.f[0];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                return;
            default:
                v4b v4bVar = (v4b) obj2;
                String str = (String) obj;
                e R = LaunchActivity.R();
                if (R != 0) {
                    ?? obj3 = new Object();
                    obj3.a = true;
                    hn9 hn9Var = new hn9(v4bVar.R1, str, this.c, v4bVar.K0);
                    hn9Var.f = new i1b(v4bVar, (byte) 1);
                    R.showAsSheet(hn9Var, obj3);
                    return;
                }
                return;
        }
    }
}
