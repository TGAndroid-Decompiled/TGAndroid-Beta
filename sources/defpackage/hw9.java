package defpackage;

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class hw9 extends d6 {
    public final ow9 a;

    public hw9(ow9 ow9Var) {
        this.a = ow9Var;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        final ow9 ow9Var = this.a;
        le2 le2Var = ow9Var.c;
        ow9Var.j();
        if (i == -1) {
            ow9Var.onBackPressed();
        } else if (i == 1) {
            tw9.f(ow9Var.a);
        } else if (i == 9) {
            ow9Var.f();
        } else if (i == 10) {
            AlertDialog$Builder c = ow9Var.c();
            pd pdVar = c.a;
            if (ne2.W(ow9Var.d)) {
                i5 = 2131743091;
            } else {
                i5 = 2131742958;
            }
            pdVar.S = pf6.M0(i5, null);
            TLRPC.Chat chat = ow9Var.d;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
            final EditTextBoldCursor d = ow9Var.d(c, str);
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(le2Var.b.title)) {
                d.setText(le2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(pf6.M0(2131745661, null), new md() {
                @Override
                public final void n(pd pdVar2, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d;
                    ow9 ow9Var2 = ow9Var;
                    switch (b) {
                        case 0:
                            ol.u1(editTextBoldCursor);
                            ow9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            ow9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            ol.u1(editTextBoldCursor);
                            ow9Var2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c.g(pf6.M0(2131752562, null), new wg4(d, (byte) 4));
            pdVar.setOnShowListener(new yg4(d, (byte) 2));
            d.setOnEditorActionListener(new cw9(pdVar, (byte) 0));
            ow9.o(pdVar);
        } else if (i == 11) {
            AlertDialog$Builder c2 = ow9Var.c();
            pd pdVar2 = c2.a;
            if (le2Var.w) {
                boolean z = le2Var.b.record_video_active;
                pdVar2.S = pf6.M0(2131742959, null);
                if (ne2.W(ow9Var.d)) {
                    i4 = 2131743092;
                } else {
                    i4 = 2131742960;
                }
                pdVar2.U = pf6.M0(i4, null);
                c2.j(pf6.M0(2131744484, null), new r51((byte) 13, ow9Var, z));
                c2.g(pf6.M0(2131752562, null), null);
                ow9.o(pdVar2);
                return;
            }
            pdVar2.S = pf6.M0(2131742964, null);
            pdVar2.U = pf6.M0(2131742966, null);
            final EditTextBoldCursor d2 = ow9Var.d(c2, pf6.M0(2131742981, null));
            c2.j(pf6.M0(2131744558, null), new md() {
                @Override
                public final void n(pd pdVar22, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d2;
                    ow9 ow9Var2 = ow9Var;
                    switch (b) {
                        case 0:
                            ol.u1(editTextBoldCursor);
                            ow9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            ow9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            ol.u1(editTextBoldCursor);
                            ow9Var2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c2.g(pf6.M0(2131752562, null), new wg4(d2, (byte) 3));
            pdVar2.setOnShowListener(new yg4(d2, (byte) 2));
            d2.setOnEditorActionListener(new cw9(pdVar2, (byte) 0));
            ow9.o(pdVar2);
        } else if (i == 12) {
            AlertDialog$Builder c3 = ow9Var.c();
            pd pdVar3 = c3.a;
            boolean W = ne2.W(ow9Var.d);
            if (W) {
                i2 = 2131743120;
            } else {
                i2 = 2131743019;
            }
            pdVar3.S = pf6.M0(i2, null);
            if (W) {
                i3 = 2131743121;
            } else {
                i3 = 2131743020;
            }
            pdVar3.U = pf6.M0(i3, null);
            c3.j(pf6.M0(2131743021, null), new bw9(ow9Var));
            c3.g(pf6.M0(2131752562, null), null);
            ow9.o(pdVar3);
            View c4 = pdVar3.c(-1);
            if (c4 instanceof TextView) {
                ((TextView) c4).setTextColor(xtb.w0(null, xtb.mh, false));
            }
        }
    }
}
