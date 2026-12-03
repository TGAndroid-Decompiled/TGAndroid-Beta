package defpackage;

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class gw9 extends d6 {
    public final nw9 a;

    public gw9(nw9 nw9Var) {
        this.a = nw9Var;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        final nw9 nw9Var = this.a;
        le2 le2Var = nw9Var.c;
        nw9Var.j();
        if (i == -1) {
            nw9Var.onBackPressed();
        } else if (i == 1) {
            sw9.f(nw9Var.a);
        } else if (i == 9) {
            nw9Var.f();
        } else if (i == 10) {
            AlertDialog$Builder c = nw9Var.c();
            pd pdVar = c.a;
            if (ne2.W(nw9Var.d)) {
                i5 = 2131743091;
            } else {
                i5 = 2131742958;
            }
            pdVar.S = of6.M0(i5, null);
            TLRPC.Chat chat = nw9Var.d;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
            final EditTextBoldCursor d = nw9Var.d(c, str);
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(le2Var.b.title)) {
                d.setText(le2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(of6.M0(2131745661, null), new md() {
                @Override
                public final void n(pd pdVar2, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d;
                    nw9 nw9Var2 = nw9Var;
                    switch (b) {
                        case 0:
                            ol.u1(editTextBoldCursor);
                            nw9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            nw9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            ol.u1(editTextBoldCursor);
                            nw9Var2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c.g(of6.M0(2131752562, null), new vg4(d, (byte) 4));
            pdVar.setOnShowListener(new xg4(d, (byte) 2));
            d.setOnEditorActionListener(new bw9(pdVar, (byte) 0));
            nw9.o(pdVar);
        } else if (i == 11) {
            AlertDialog$Builder c2 = nw9Var.c();
            pd pdVar2 = c2.a;
            if (le2Var.w) {
                boolean z = le2Var.b.record_video_active;
                pdVar2.S = of6.M0(2131742959, null);
                if (ne2.W(nw9Var.d)) {
                    i4 = 2131743092;
                } else {
                    i4 = 2131742960;
                }
                pdVar2.U = of6.M0(i4, null);
                c2.j(of6.M0(2131744484, null), new r51((byte) 13, nw9Var, z));
                c2.g(of6.M0(2131752562, null), null);
                nw9.o(pdVar2);
                return;
            }
            pdVar2.S = of6.M0(2131742964, null);
            pdVar2.U = of6.M0(2131742966, null);
            final EditTextBoldCursor d2 = nw9Var.d(c2, of6.M0(2131742981, null));
            c2.j(of6.M0(2131744558, null), new md() {
                @Override
                public final void n(pd pdVar22, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d2;
                    nw9 nw9Var2 = nw9Var;
                    switch (b) {
                        case 0:
                            ol.u1(editTextBoldCursor);
                            nw9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            nw9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            ol.u1(editTextBoldCursor);
                            nw9Var2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c2.g(of6.M0(2131752562, null), new vg4(d2, (byte) 3));
            pdVar2.setOnShowListener(new xg4(d2, (byte) 2));
            d2.setOnEditorActionListener(new bw9(pdVar2, (byte) 0));
            nw9.o(pdVar2);
        } else if (i == 12) {
            AlertDialog$Builder c3 = nw9Var.c();
            pd pdVar3 = c3.a;
            boolean W = ne2.W(nw9Var.d);
            if (W) {
                i2 = 2131743120;
            } else {
                i2 = 2131743019;
            }
            pdVar3.S = of6.M0(i2, null);
            if (W) {
                i3 = 2131743121;
            } else {
                i3 = 2131743020;
            }
            pdVar3.U = of6.M0(i3, null);
            c3.j(of6.M0(2131743021, null), new aw9(nw9Var));
            c3.g(of6.M0(2131752562, null), null);
            nw9.o(pdVar3);
            View c4 = pdVar3.c(-1);
            if (c4 instanceof TextView) {
                ((TextView) c4).setTextColor(wtb.w0(null, wtb.mh, false));
            }
        }
    }
}
