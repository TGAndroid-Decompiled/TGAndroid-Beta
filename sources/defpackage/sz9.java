package defpackage;

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class sz9 extends d6 {
    public final zz9 a;

    public sz9(zz9 zz9Var) {
        this.a = zz9Var;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        final zz9 zz9Var = this.a;
        ze2 ze2Var = zz9Var.c;
        zz9Var.j();
        if (i == -1) {
            zz9Var.onBackPressed();
        } else if (i == 1) {
            d0a.d(zz9Var.a);
        } else if (i == 9) {
            zz9Var.f();
        } else if (i == 10) {
            AlertDialog$Builder c = zz9Var.c();
            de deVar = c.a;
            if (bf2.W(zz9Var.d)) {
                i5 = 2131743007;
            } else {
                i5 = 2131742874;
            }
            deVar.S = fi6.M0(i5, null);
            TLRPC.Chat chat = zz9Var.d;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
            final EditTextBoldCursor d = zz9Var.d(c, str);
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(ze2Var.b.title)) {
                d.setText(ze2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(fi6.M0(2131745586, null), new vd() {
                @Override
                public final void o(de deVar2, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d;
                    zz9 zz9Var2 = zz9Var;
                    switch (b) {
                        case 0:
                            bm.w1(editTextBoldCursor);
                            zz9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            zz9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            bm.w1(editTextBoldCursor);
                            zz9Var2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c.g(fi6.M0(2131752564, null), new ai4(d, (byte) 4));
            deVar.setOnShowListener(new ci4(d, (byte) 2));
            d.setOnEditorActionListener(new nz9(deVar, (byte) 0));
            zz9.o(deVar);
        } else if (i == 11) {
            AlertDialog$Builder c2 = zz9Var.c();
            de deVar2 = c2.a;
            if (ze2Var.w) {
                boolean z = ze2Var.b.record_video_active;
                deVar2.S = fi6.M0(2131742875, null);
                if (bf2.W(zz9Var.d)) {
                    i4 = 2131743008;
                } else {
                    i4 = 2131742876;
                }
                deVar2.U = fi6.M0(i4, null);
                c2.j(fi6.M0(2131744401, null), new c61((byte) 13, zz9Var, z));
                c2.g(fi6.M0(2131752564, null), null);
                zz9.o(deVar2);
                return;
            }
            deVar2.S = fi6.M0(2131742880, null);
            deVar2.U = fi6.M0(2131742882, null);
            final EditTextBoldCursor d2 = zz9Var.d(c2, fi6.M0(2131742897, null));
            c2.j(fi6.M0(2131744475, null), new vd() {
                @Override
                public final void o(de deVar22, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d2;
                    zz9 zz9Var2 = zz9Var;
                    switch (b) {
                        case 0:
                            bm.w1(editTextBoldCursor);
                            zz9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            zz9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            bm.w1(editTextBoldCursor);
                            zz9Var2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c2.g(fi6.M0(2131752564, null), new ai4(d2, (byte) 3));
            deVar2.setOnShowListener(new ci4(d2, (byte) 2));
            d2.setOnEditorActionListener(new nz9(deVar2, (byte) 0));
            zz9.o(deVar2);
        } else if (i == 12) {
            AlertDialog$Builder c3 = zz9Var.c();
            de deVar3 = c3.a;
            boolean W = bf2.W(zz9Var.d);
            if (W) {
                i2 = 2131743036;
            } else {
                i2 = 2131742935;
            }
            deVar3.S = fi6.M0(i2, null);
            if (W) {
                i3 = 2131743037;
            } else {
                i3 = 2131742936;
            }
            deVar3.U = fi6.M0(i3, null);
            c3.j(fi6.M0(2131742937, null), new mz9(zz9Var));
            c3.g(fi6.M0(2131752564, null), null);
            zz9.o(deVar3);
            View d3 = deVar3.d(-1);
            if (d3 instanceof TextView) {
                ((TextView) d3).setTextColor(vxb.v0(null, vxb.eh, false));
            }
        }
    }
}
