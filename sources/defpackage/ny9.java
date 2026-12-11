package defpackage;

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ny9 extends d6 {
    public final uy9 a;

    public ny9(uy9 uy9Var) {
        this.a = uy9Var;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        final uy9 uy9Var = this.a;
        te2 te2Var = uy9Var.c;
        uy9Var.j();
        if (i == -1) {
            uy9Var.onBackPressed();
        } else if (i == 1) {
            yy9.g(uy9Var.a);
        } else if (i == 9) {
            uy9Var.f();
        } else if (i == 10) {
            AlertDialog$Builder c = uy9Var.c();
            ce ceVar = c.a;
            if (ve2.W(uy9Var.d)) {
                i5 = 2131743024;
            } else {
                i5 = 2131742891;
            }
            ceVar.S = jh6.M0(i5, null);
            TLRPC.Chat chat = uy9Var.d;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
            final EditTextBoldCursor d = uy9Var.d(c, str);
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(te2Var.b.title)) {
                d.setText(te2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(jh6.M0(2131745602, null), new ud() {
                @Override
                public final void p(ce ceVar2, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d;
                    uy9 uy9Var2 = uy9Var;
                    switch (b) {
                        case 0:
                            am.w1(editTextBoldCursor);
                            uy9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            uy9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            am.w1(editTextBoldCursor);
                            uy9Var2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c.g(jh6.M0(2131752564, null), new nh4(d, (byte) 4));
            ceVar.setOnShowListener(new ph4(d, (byte) 2));
            d.setOnEditorActionListener(new iy9(ceVar, (byte) 0));
            uy9.o(ceVar);
        } else if (i == 11) {
            AlertDialog$Builder c2 = uy9Var.c();
            ce ceVar2 = c2.a;
            if (te2Var.w) {
                boolean z = te2Var.b.record_video_active;
                ceVar2.S = jh6.M0(2131742892, null);
                if (ve2.W(uy9Var.d)) {
                    i4 = 2131743025;
                } else {
                    i4 = 2131742893;
                }
                ceVar2.U = jh6.M0(i4, null);
                c2.j(jh6.M0(2131744417, null), new c61((byte) 13, uy9Var, z));
                c2.g(jh6.M0(2131752564, null), null);
                uy9.o(ceVar2);
                return;
            }
            ceVar2.S = jh6.M0(2131742897, null);
            ceVar2.U = jh6.M0(2131742899, null);
            final EditTextBoldCursor d2 = uy9Var.d(c2, jh6.M0(2131742914, null));
            c2.j(jh6.M0(2131744491, null), new ud() {
                @Override
                public final void p(ce ceVar22, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d2;
                    uy9 uy9Var2 = uy9Var;
                    switch (b) {
                        case 0:
                            am.w1(editTextBoldCursor);
                            uy9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            uy9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            am.w1(editTextBoldCursor);
                            uy9Var2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c2.g(jh6.M0(2131752564, null), new nh4(d2, (byte) 3));
            ceVar2.setOnShowListener(new ph4(d2, (byte) 2));
            d2.setOnEditorActionListener(new iy9(ceVar2, (byte) 0));
            uy9.o(ceVar2);
        } else if (i == 12) {
            AlertDialog$Builder c3 = uy9Var.c();
            ce ceVar3 = c3.a;
            boolean W = ve2.W(uy9Var.d);
            if (W) {
                i2 = 2131743053;
            } else {
                i2 = 2131742952;
            }
            ceVar3.S = jh6.M0(i2, null);
            if (W) {
                i3 = 2131743054;
            } else {
                i3 = 2131742953;
            }
            ceVar3.U = jh6.M0(i3, null);
            c3.j(jh6.M0(2131742954, null), new hy9(uy9Var));
            c3.g(jh6.M0(2131752564, null), null);
            uy9.o(ceVar3);
            View d3 = ceVar3.d(-1);
            if (d3 instanceof TextView) {
                ((TextView) d3).setTextColor(jwb.x0(null, jwb.kh, false));
            }
        }
    }
}
