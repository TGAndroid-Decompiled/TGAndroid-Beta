package defpackage;

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class px9 extends d6 {
    public final wx9 a;

    public px9(wx9 wx9Var) {
        this.a = wx9Var;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        final wx9 wx9Var = this.a;
        le2 le2Var = wx9Var.c;
        wx9Var.j();
        if (i == -1) {
            wx9Var.onBackPressed();
        } else if (i == 1) {
            by9.f(wx9Var.a);
        } else if (i == 9) {
            wx9Var.f();
        } else if (i == 10) {
            AlertDialog$Builder c = wx9Var.c();
            qd qdVar = c.a;
            if (ne2.W(wx9Var.d)) {
                i5 = 2131743046;
            } else {
                i5 = 2131742913;
            }
            qdVar.S = ag6.M0(i5, null);
            TLRPC.Chat chat = wx9Var.d;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
            final EditTextBoldCursor d = wx9Var.d(c, str);
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(le2Var.b.title)) {
                d.setText(le2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(ag6.M0(2131745618, null), new nd() {
                @Override
                public final void n(qd qdVar2, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d;
                    wx9 wx9Var2 = wx9Var;
                    switch (b) {
                        case 0:
                            pl.v1(editTextBoldCursor);
                            wx9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            wx9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            pl.v1(editTextBoldCursor);
                            wx9Var2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c.g(ag6.M0(2131752562, null), new gh4(d, (byte) 4));
            qdVar.setOnShowListener(new ih4(d, (byte) 2));
            d.setOnEditorActionListener(new kx9(qdVar, (byte) 0));
            wx9.o(qdVar);
        } else if (i == 11) {
            AlertDialog$Builder c2 = wx9Var.c();
            qd qdVar2 = c2.a;
            if (le2Var.w) {
                boolean z = le2Var.b.record_video_active;
                qdVar2.S = ag6.M0(2131742914, null);
                if (ne2.W(wx9Var.d)) {
                    i4 = 2131743047;
                } else {
                    i4 = 2131742915;
                }
                qdVar2.U = ag6.M0(i4, null);
                c2.j(ag6.M0(2131744439, null), new s51((byte) 13, wx9Var, z));
                c2.g(ag6.M0(2131752562, null), null);
                wx9.o(qdVar2);
                return;
            }
            qdVar2.S = ag6.M0(2131742919, null);
            qdVar2.U = ag6.M0(2131742921, null);
            final EditTextBoldCursor d2 = wx9Var.d(c2, ag6.M0(2131742936, null));
            c2.j(ag6.M0(2131744513, null), new nd() {
                @Override
                public final void n(qd qdVar22, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d2;
                    wx9 wx9Var2 = wx9Var;
                    switch (b) {
                        case 0:
                            pl.v1(editTextBoldCursor);
                            wx9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            wx9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            pl.v1(editTextBoldCursor);
                            wx9Var2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c2.g(ag6.M0(2131752562, null), new gh4(d2, (byte) 3));
            qdVar2.setOnShowListener(new ih4(d2, (byte) 2));
            d2.setOnEditorActionListener(new kx9(qdVar2, (byte) 0));
            wx9.o(qdVar2);
        } else if (i == 12) {
            AlertDialog$Builder c3 = wx9Var.c();
            qd qdVar3 = c3.a;
            boolean W = ne2.W(wx9Var.d);
            if (W) {
                i2 = 2131743075;
            } else {
                i2 = 2131742974;
            }
            qdVar3.S = ag6.M0(i2, null);
            if (W) {
                i3 = 2131743076;
            } else {
                i3 = 2131742975;
            }
            qdVar3.U = ag6.M0(i3, null);
            c3.j(ag6.M0(2131742976, null), new jx9(wx9Var));
            c3.g(ag6.M0(2131752562, null), null);
            wx9.o(qdVar3);
            View c4 = qdVar3.c(-1);
            if (c4 instanceof TextView) {
                ((TextView) c4).setTextColor(lvb.w0(null, lvb.mh, false));
            }
        }
    }
}
