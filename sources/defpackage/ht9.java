package defpackage;

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ht9 extends d6 {
    public final ot9 a;

    public ht9(ot9 ot9Var) {
        this.a = ot9Var;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        final ot9 ot9Var = this.a;
        dd2 dd2Var = ot9Var.c;
        ot9Var.j();
        if (i == -1) {
            ot9Var.onBackPressed();
        } else if (i == 1) {
            st9.e(ot9Var.a);
        } else if (i == 9) {
            ot9Var.f();
        } else if (i == 10) {
            AlertDialog$Builder c = ot9Var.c();
            hd hdVar = c.a;
            if (fd2.W(ot9Var.d)) {
                i5 = 2131743097;
            } else {
                i5 = 2131742964;
            }
            hdVar.S = sc6.M0(i5, null);
            TLRPC.Chat chat = ot9Var.d;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
            final EditTextBoldCursor d = ot9Var.d(c, str);
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(dd2Var.b.title)) {
                d.setText(dd2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(sc6.M0(2131745666, null), new ed() {
                @Override
                public final void w(hd hdVar2, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d;
                    ot9 ot9Var2 = ot9Var;
                    switch (b) {
                        case 0:
                            gl.u1(editTextBoldCursor);
                            ot9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            ot9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            gl.u1(editTextBoldCursor);
                            ot9Var2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c.g(sc6.M0(2131752562, null), new ze4(d, (byte) 4));
            hdVar.setOnShowListener(new bf4(d, (byte) 2));
            d.setOnEditorActionListener(new ct9(hdVar, (byte) 0));
            ot9.o(hdVar);
        } else if (i == 11) {
            AlertDialog$Builder c2 = ot9Var.c();
            hd hdVar2 = c2.a;
            if (dd2Var.w) {
                boolean z = dd2Var.b.record_video_active;
                hdVar2.S = sc6.M0(2131742965, null);
                if (fd2.W(ot9Var.d)) {
                    i4 = 2131743098;
                } else {
                    i4 = 2131742966;
                }
                hdVar2.U = sc6.M0(i4, null);
                c2.j(sc6.M0(2131744490, null), new u41((byte) 13, ot9Var, z));
                c2.g(sc6.M0(2131752562, null), null);
                ot9.o(hdVar2);
                return;
            }
            hdVar2.S = sc6.M0(2131742970, null);
            hdVar2.U = sc6.M0(2131742972, null);
            final EditTextBoldCursor d2 = ot9Var.d(c2, sc6.M0(2131742987, null));
            c2.j(sc6.M0(2131744564, null), new ed() {
                @Override
                public final void w(hd hdVar22, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d2;
                    ot9 ot9Var2 = ot9Var;
                    switch (b) {
                        case 0:
                            gl.u1(editTextBoldCursor);
                            ot9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            ot9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            gl.u1(editTextBoldCursor);
                            ot9Var2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c2.g(sc6.M0(2131752562, null), new ze4(d2, (byte) 3));
            hdVar2.setOnShowListener(new bf4(d2, (byte) 2));
            d2.setOnEditorActionListener(new ct9(hdVar2, (byte) 0));
            ot9.o(hdVar2);
        } else if (i == 12) {
            AlertDialog$Builder c3 = ot9Var.c();
            hd hdVar3 = c3.a;
            boolean W = fd2.W(ot9Var.d);
            if (W) {
                i2 = 2131743126;
            } else {
                i2 = 2131743025;
            }
            hdVar3.S = sc6.M0(i2, null);
            if (W) {
                i3 = 2131743127;
            } else {
                i3 = 2131743026;
            }
            hdVar3.U = sc6.M0(i3, null);
            c3.j(sc6.M0(2131743027, null), new bt9(ot9Var));
            c3.g(sc6.M0(2131752562, null), null);
            ot9.o(hdVar3);
            View c4 = hdVar3.c(-1);
            if (c4 instanceof TextView) {
                ((TextView) c4).setTextColor(pqb.w0(null, pqb.mh, false));
            }
        }
    }
}
