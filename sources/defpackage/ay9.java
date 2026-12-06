package defpackage;

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ay9 extends d6 {
    public final hy9 a;

    public ay9(hy9 hy9Var) {
        this.a = hy9Var;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        final hy9 hy9Var = this.a;
        qe2 qe2Var = hy9Var.c;
        hy9Var.j();
        if (i == -1) {
            hy9Var.onBackPressed();
        } else if (i == 1) {
            my9.e(hy9Var.a);
        } else if (i == 9) {
            hy9Var.f();
        } else if (i == 10) {
            AlertDialog$Builder c = hy9Var.c();
            wd wdVar = c.a;
            if (se2.W(hy9Var.d)) {
                i5 = 2131743047;
            } else {
                i5 = 2131742914;
            }
            wdVar.S = fg6.M0(i5, null);
            TLRPC.Chat chat = hy9Var.d;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
            final EditTextBoldCursor d = hy9Var.d(c, str);
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(qe2Var.b.title)) {
                d.setText(qe2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(fg6.M0(2131745619, null), new td() {
                @Override
                public final void r(wd wdVar2, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d;
                    hy9 hy9Var2 = hy9Var;
                    switch (b) {
                        case 0:
                            ul.v1(editTextBoldCursor);
                            hy9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            hy9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            ul.v1(editTextBoldCursor);
                            hy9Var2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c.g(fg6.M0(2131752563, null), new kh4(d, (byte) 4));
            wdVar.setOnShowListener(new mh4(d, (byte) 2));
            d.setOnEditorActionListener(new vx9(wdVar, (byte) 0));
            hy9.o(wdVar);
        } else if (i == 11) {
            AlertDialog$Builder c2 = hy9Var.c();
            wd wdVar2 = c2.a;
            if (qe2Var.w) {
                boolean z = qe2Var.b.record_video_active;
                wdVar2.S = fg6.M0(2131742915, null);
                if (se2.W(hy9Var.d)) {
                    i4 = 2131743048;
                } else {
                    i4 = 2131742916;
                }
                wdVar2.U = fg6.M0(i4, null);
                c2.j(fg6.M0(2131744440, null), new x51((byte) 13, hy9Var, z));
                c2.g(fg6.M0(2131752563, null), null);
                hy9.o(wdVar2);
                return;
            }
            wdVar2.S = fg6.M0(2131742920, null);
            wdVar2.U = fg6.M0(2131742922, null);
            final EditTextBoldCursor d2 = hy9Var.d(c2, fg6.M0(2131742937, null));
            c2.j(fg6.M0(2131744514, null), new td() {
                @Override
                public final void r(wd wdVar22, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d2;
                    hy9 hy9Var2 = hy9Var;
                    switch (b) {
                        case 0:
                            ul.v1(editTextBoldCursor);
                            hy9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            hy9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            ul.v1(editTextBoldCursor);
                            hy9Var2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c2.g(fg6.M0(2131752563, null), new kh4(d2, (byte) 3));
            wdVar2.setOnShowListener(new mh4(d2, (byte) 2));
            d2.setOnEditorActionListener(new vx9(wdVar2, (byte) 0));
            hy9.o(wdVar2);
        } else if (i == 12) {
            AlertDialog$Builder c3 = hy9Var.c();
            wd wdVar3 = c3.a;
            boolean W = se2.W(hy9Var.d);
            if (W) {
                i2 = 2131743076;
            } else {
                i2 = 2131742975;
            }
            wdVar3.S = fg6.M0(i2, null);
            if (W) {
                i3 = 2131743077;
            } else {
                i3 = 2131742976;
            }
            wdVar3.U = fg6.M0(i3, null);
            c3.j(fg6.M0(2131742977, null), new ux9(hy9Var));
            c3.g(fg6.M0(2131752563, null), null);
            hy9.o(wdVar3);
            View f = wdVar3.f(-1);
            if (f instanceof TextView) {
                ((TextView) f).setTextColor(svb.x0(null, svb.kh, false));
            }
        }
    }
}
