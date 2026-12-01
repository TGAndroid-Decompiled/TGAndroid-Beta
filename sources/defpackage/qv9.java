package defpackage;

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class qv9 extends d6 {
    public final xv9 a;

    public qv9(xv9 xv9Var) {
        this.a = xv9Var;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        final xv9 xv9Var = this.a;
        yd2 yd2Var = xv9Var.c;
        xv9Var.j();
        if (i == -1) {
            xv9Var.onBackPressed();
        } else if (i == 1) {
            cw9.f(xv9Var.a);
        } else if (i == 9) {
            xv9Var.f();
        } else if (i == 10) {
            AlertDialog$Builder c = xv9Var.c();
            hd hdVar = c.a;
            if (ae2.W(xv9Var.d)) {
                i5 = 2131743097;
            } else {
                i5 = 2131742964;
            }
            hdVar.S = ve6.M0(i5, null);
            TLRPC.Chat chat = xv9Var.d;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
            final EditTextBoldCursor d = xv9Var.d(c, str);
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(yd2Var.b.title)) {
                d.setText(yd2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(ve6.M0(2131745666, null), new ed() {
                @Override
                public final void r(hd hdVar2, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d;
                    xv9 xv9Var2 = xv9Var;
                    switch (b) {
                        case 0:
                            gl.u1(editTextBoldCursor);
                            xv9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            xv9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            gl.u1(editTextBoldCursor);
                            xv9Var2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c.g(ve6.M0(2131752562, null), new bg4(d, (byte) 4));
            hdVar.setOnShowListener(new dg4(d, (byte) 2));
            d.setOnEditorActionListener(new lv9(hdVar, (byte) 0));
            xv9.o(hdVar);
        } else if (i == 11) {
            AlertDialog$Builder c2 = xv9Var.c();
            hd hdVar2 = c2.a;
            if (yd2Var.w) {
                boolean z = yd2Var.b.record_video_active;
                hdVar2.S = ve6.M0(2131742965, null);
                if (ae2.W(xv9Var.d)) {
                    i4 = 2131743098;
                } else {
                    i4 = 2131742966;
                }
                hdVar2.U = ve6.M0(i4, null);
                c2.j(ve6.M0(2131744490, null), new f51((byte) 13, xv9Var, z));
                c2.g(ve6.M0(2131752562, null), null);
                xv9.o(hdVar2);
                return;
            }
            hdVar2.S = ve6.M0(2131742970, null);
            hdVar2.U = ve6.M0(2131742972, null);
            final EditTextBoldCursor d2 = xv9Var.d(c2, ve6.M0(2131742987, null));
            c2.j(ve6.M0(2131744564, null), new ed() {
                @Override
                public final void r(hd hdVar22, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d2;
                    xv9 xv9Var2 = xv9Var;
                    switch (b) {
                        case 0:
                            gl.u1(editTextBoldCursor);
                            xv9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            xv9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            gl.u1(editTextBoldCursor);
                            xv9Var2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c2.g(ve6.M0(2131752562, null), new bg4(d2, (byte) 3));
            hdVar2.setOnShowListener(new dg4(d2, (byte) 2));
            d2.setOnEditorActionListener(new lv9(hdVar2, (byte) 0));
            xv9.o(hdVar2);
        } else if (i == 12) {
            AlertDialog$Builder c3 = xv9Var.c();
            hd hdVar3 = c3.a;
            boolean W = ae2.W(xv9Var.d);
            if (W) {
                i2 = 2131743126;
            } else {
                i2 = 2131743025;
            }
            hdVar3.S = ve6.M0(i2, null);
            if (W) {
                i3 = 2131743127;
            } else {
                i3 = 2131743026;
            }
            hdVar3.U = ve6.M0(i3, null);
            c3.j(ve6.M0(2131743027, null), new kv9(xv9Var));
            c3.g(ve6.M0(2131752562, null), null);
            xv9.o(hdVar3);
            View c4 = hdVar3.c(-1);
            if (c4 instanceof TextView) {
                ((TextView) c4).setTextColor(ctb.w0(null, ctb.mh, false));
            }
        }
    }
}
