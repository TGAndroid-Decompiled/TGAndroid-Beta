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
        me2 me2Var = ow9Var.c;
        ow9Var.j();
        if (i == -1) {
            ow9Var.onBackPressed();
        } else if (i == 1) {
            tw9.f(ow9Var.a);
        } else if (i == 9) {
            ow9Var.f();
        } else if (i == 10) {
            AlertDialog$Builder c = ow9Var.c();
            qd qdVar = c.a;
            if (oe2.W(ow9Var.d)) {
                i5 = 2131743089;
            } else {
                i5 = 2131742956;
            }
            qdVar.S = qf6.M0(i5, null);
            TLRPC.Chat chat = ow9Var.d;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
            final EditTextBoldCursor d = ow9Var.d(c, str);
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(me2Var.b.title)) {
                d.setText(me2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(qf6.M0(2131745659, null), new nd() {
                @Override
                public final void n(qd qdVar2, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d;
                    ow9 ow9Var2 = ow9Var;
                    switch (b) {
                        case 0:
                            pl.v1(editTextBoldCursor);
                            ow9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            ow9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            pl.v1(editTextBoldCursor);
                            ow9Var2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c.g(qf6.M0(2131752562, null), new wg4(d, (byte) 4));
            qdVar.setOnShowListener(new yg4(d, (byte) 2));
            d.setOnEditorActionListener(new cw9(qdVar, (byte) 0));
            ow9.o(qdVar);
        } else if (i == 11) {
            AlertDialog$Builder c2 = ow9Var.c();
            qd qdVar2 = c2.a;
            if (me2Var.w) {
                boolean z = me2Var.b.record_video_active;
                qdVar2.S = qf6.M0(2131742957, null);
                if (oe2.W(ow9Var.d)) {
                    i4 = 2131743090;
                } else {
                    i4 = 2131742958;
                }
                qdVar2.U = qf6.M0(i4, null);
                c2.j(qf6.M0(2131744482, null), new s51((byte) 13, ow9Var, z));
                c2.g(qf6.M0(2131752562, null), null);
                ow9.o(qdVar2);
                return;
            }
            qdVar2.S = qf6.M0(2131742962, null);
            qdVar2.U = qf6.M0(2131742964, null);
            final EditTextBoldCursor d2 = ow9Var.d(c2, qf6.M0(2131742979, null));
            c2.j(qf6.M0(2131744556, null), new nd() {
                @Override
                public final void n(qd qdVar22, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d2;
                    ow9 ow9Var2 = ow9Var;
                    switch (b) {
                        case 0:
                            pl.v1(editTextBoldCursor);
                            ow9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            ow9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            pl.v1(editTextBoldCursor);
                            ow9Var2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c2.g(qf6.M0(2131752562, null), new wg4(d2, (byte) 3));
            qdVar2.setOnShowListener(new yg4(d2, (byte) 2));
            d2.setOnEditorActionListener(new cw9(qdVar2, (byte) 0));
            ow9.o(qdVar2);
        } else if (i == 12) {
            AlertDialog$Builder c3 = ow9Var.c();
            qd qdVar3 = c3.a;
            boolean W = oe2.W(ow9Var.d);
            if (W) {
                i2 = 2131743118;
            } else {
                i2 = 2131743017;
            }
            qdVar3.S = qf6.M0(i2, null);
            if (W) {
                i3 = 2131743119;
            } else {
                i3 = 2131743018;
            }
            qdVar3.U = qf6.M0(i3, null);
            c3.j(qf6.M0(2131743019, null), new bw9(ow9Var));
            c3.g(qf6.M0(2131752562, null), null);
            ow9.o(qdVar3);
            View c4 = qdVar3.c(-1);
            if (c4 instanceof TextView) {
                ((TextView) c4).setTextColor(wtb.w0(null, wtb.mh, false));
            }
        }
    }
}
