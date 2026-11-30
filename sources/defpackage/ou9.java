package defpackage;

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ou9 extends d6 {
    public final vu9 a;

    public ou9(vu9 vu9Var) {
        this.a = vu9Var;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        final vu9 vu9Var = this.a;
        ed2 ed2Var = vu9Var.c;
        vu9Var.j();
        if (i == -1) {
            vu9Var.onBackPressed();
        } else if (i == 1) {
            av9.e(vu9Var.a);
        } else if (i == 9) {
            vu9Var.f();
        } else if (i == 10) {
            AlertDialog$Builder c = vu9Var.c();
            id idVar = c.a;
            if (gd2.W(vu9Var.d)) {
                i5 = 2131743097;
            } else {
                i5 = 2131742964;
            }
            idVar.S = xd6.M0(i5, null);
            TLRPC.Chat chat = vu9Var.d;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
            final EditTextBoldCursor d = vu9Var.d(c, str);
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(ed2Var.b.title)) {
                d.setText(ed2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(xd6.M0(2131745666, null), new fd() {
                @Override
                public final void u(id idVar2, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d;
                    vu9 vu9Var2 = vu9Var;
                    switch (b) {
                        case 0:
                            hl.u1(editTextBoldCursor);
                            vu9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            vu9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            hl.u1(editTextBoldCursor);
                            vu9Var2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c.g(xd6.M0(2131752562, null), new ff4(d, (byte) 4));
            idVar.setOnShowListener(new hf4(d, (byte) 2));
            d.setOnEditorActionListener(new ju9(idVar, (byte) 0));
            vu9.o(idVar);
        } else if (i == 11) {
            AlertDialog$Builder c2 = vu9Var.c();
            id idVar2 = c2.a;
            if (ed2Var.w) {
                boolean z = ed2Var.b.record_video_active;
                idVar2.S = xd6.M0(2131742965, null);
                if (gd2.W(vu9Var.d)) {
                    i4 = 2131743098;
                } else {
                    i4 = 2131742966;
                }
                idVar2.U = xd6.M0(i4, null);
                c2.j(xd6.M0(2131744490, null), new u41((byte) 13, vu9Var, z));
                c2.g(xd6.M0(2131752562, null), null);
                vu9.o(idVar2);
                return;
            }
            idVar2.S = xd6.M0(2131742970, null);
            idVar2.U = xd6.M0(2131742972, null);
            final EditTextBoldCursor d2 = vu9Var.d(c2, xd6.M0(2131742987, null));
            c2.j(xd6.M0(2131744564, null), new fd() {
                @Override
                public final void u(id idVar22, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d2;
                    vu9 vu9Var2 = vu9Var;
                    switch (b) {
                        case 0:
                            hl.u1(editTextBoldCursor);
                            vu9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            vu9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            hl.u1(editTextBoldCursor);
                            vu9Var2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c2.g(xd6.M0(2131752562, null), new ff4(d2, (byte) 3));
            idVar2.setOnShowListener(new hf4(d2, (byte) 2));
            d2.setOnEditorActionListener(new ju9(idVar2, (byte) 0));
            vu9.o(idVar2);
        } else if (i == 12) {
            AlertDialog$Builder c3 = vu9Var.c();
            id idVar3 = c3.a;
            boolean W = gd2.W(vu9Var.d);
            if (W) {
                i2 = 2131743126;
            } else {
                i2 = 2131743025;
            }
            idVar3.S = xd6.M0(i2, null);
            if (W) {
                i3 = 2131743127;
            } else {
                i3 = 2131743026;
            }
            idVar3.U = xd6.M0(i3, null);
            c3.j(xd6.M0(2131743027, null), new iu9(vu9Var));
            c3.g(xd6.M0(2131752562, null), null);
            vu9.o(idVar3);
            View c4 = idVar3.c(-1);
            if (c4 instanceof TextView) {
                ((TextView) c4).setTextColor(xrb.w0(null, xrb.mh, false));
            }
        }
    }
}
