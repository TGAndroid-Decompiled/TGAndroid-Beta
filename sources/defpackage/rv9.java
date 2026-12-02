package defpackage;

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class rv9 extends d6 {
    public final yv9 a;

    public rv9(yv9 yv9Var) {
        this.a = yv9Var;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        final yv9 yv9Var = this.a;
        yd2 yd2Var = yv9Var.c;
        yv9Var.j();
        if (i == -1) {
            yv9Var.onBackPressed();
        } else if (i == 1) {
            dw9.f(yv9Var.a);
        } else if (i == 9) {
            yv9Var.f();
        } else if (i == 10) {
            AlertDialog$Builder c = yv9Var.c();
            hd hdVar = c.a;
            if (ae2.W(yv9Var.d)) {
                i5 = 2131743092;
            } else {
                i5 = 2131742959;
            }
            hdVar.S = ue6.M0(i5, null);
            TLRPC.Chat chat = yv9Var.d;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
            final EditTextBoldCursor d = yv9Var.d(c, str);
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(yd2Var.b.title)) {
                d.setText(yd2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(ue6.M0(2131745661, null), new ed() {
                @Override
                public final void r(hd hdVar2, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d;
                    yv9 yv9Var2 = yv9Var;
                    switch (b) {
                        case 0:
                            gl.u1(editTextBoldCursor);
                            yv9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            yv9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            gl.u1(editTextBoldCursor);
                            yv9Var2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c.g(ue6.M0(2131752562, null), new ag4(d, (byte) 4));
            hdVar.setOnShowListener(new cg4(d, (byte) 2));
            d.setOnEditorActionListener(new mv9(hdVar, (byte) 0));
            yv9.o(hdVar);
        } else if (i == 11) {
            AlertDialog$Builder c2 = yv9Var.c();
            hd hdVar2 = c2.a;
            if (yd2Var.w) {
                boolean z = yd2Var.b.record_video_active;
                hdVar2.S = ue6.M0(2131742960, null);
                if (ae2.W(yv9Var.d)) {
                    i4 = 2131743093;
                } else {
                    i4 = 2131742961;
                }
                hdVar2.U = ue6.M0(i4, null);
                c2.j(ue6.M0(2131744485, null), new f51((byte) 13, yv9Var, z));
                c2.g(ue6.M0(2131752562, null), null);
                yv9.o(hdVar2);
                return;
            }
            hdVar2.S = ue6.M0(2131742965, null);
            hdVar2.U = ue6.M0(2131742967, null);
            final EditTextBoldCursor d2 = yv9Var.d(c2, ue6.M0(2131742982, null));
            c2.j(ue6.M0(2131744559, null), new ed() {
                @Override
                public final void r(hd hdVar22, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d2;
                    yv9 yv9Var2 = yv9Var;
                    switch (b) {
                        case 0:
                            gl.u1(editTextBoldCursor);
                            yv9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            yv9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            gl.u1(editTextBoldCursor);
                            yv9Var2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c2.g(ue6.M0(2131752562, null), new ag4(d2, (byte) 3));
            hdVar2.setOnShowListener(new cg4(d2, (byte) 2));
            d2.setOnEditorActionListener(new mv9(hdVar2, (byte) 0));
            yv9.o(hdVar2);
        } else if (i == 12) {
            AlertDialog$Builder c3 = yv9Var.c();
            hd hdVar3 = c3.a;
            boolean W = ae2.W(yv9Var.d);
            if (W) {
                i2 = 2131743121;
            } else {
                i2 = 2131743020;
            }
            hdVar3.S = ue6.M0(i2, null);
            if (W) {
                i3 = 2131743122;
            } else {
                i3 = 2131743021;
            }
            hdVar3.U = ue6.M0(i3, null);
            c3.j(ue6.M0(2131743022, null), new lv9(yv9Var));
            c3.g(ue6.M0(2131752562, null), null);
            yv9.o(hdVar3);
            View c4 = hdVar3.c(-1);
            if (c4 instanceof TextView) {
                ((TextView) c4).setTextColor(etb.w0(null, etb.mh, false));
            }
        }
    }
}
