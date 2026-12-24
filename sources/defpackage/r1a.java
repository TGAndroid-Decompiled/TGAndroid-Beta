package defpackage;

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class r1a extends d6 {
    public final y1a a;

    public r1a(y1a y1aVar) {
        this.a = y1aVar;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        final y1a y1aVar = this.a;
        ze2 ze2Var = y1aVar.c;
        y1aVar.j();
        if (i == -1) {
            y1aVar.onBackPressed();
        } else if (i == 1) {
            c2a.f(y1aVar.a);
        } else if (i == 9) {
            y1aVar.f();
        } else if (i == 10) {
            AlertDialog$Builder c = y1aVar.c();
            de deVar = c.a;
            if (bf2.W(y1aVar.d)) {
                i5 = 2131742926;
            } else {
                i5 = 2131742793;
            }
            deVar.S = wi6.M0(i5, null);
            TLRPC.Chat chat = y1aVar.d;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
            final EditTextBoldCursor d = y1aVar.d(c, str);
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(ze2Var.b.title)) {
                d.setText(ze2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(wi6.M0(2131745536, null), new vd() {
                @Override
                public final void u(de deVar2, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d;
                    y1a y1aVar2 = y1aVar;
                    switch (b) {
                        case 0:
                            bm.x1(editTextBoldCursor);
                            y1aVar2.c.C(2, editTextBoldCursor.getText().toString());
                            y1aVar2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            bm.x1(editTextBoldCursor);
                            y1aVar2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c.g(wi6.M0(2131752564, null), new ai4(d, (byte) 4));
            deVar.setOnShowListener(new ci4(d, (byte) 2));
            d.setOnEditorActionListener(new m1a(deVar, (byte) 0));
            y1a.o(deVar);
        } else if (i == 11) {
            AlertDialog$Builder c2 = y1aVar.c();
            de deVar2 = c2.a;
            if (ze2Var.w) {
                boolean z = ze2Var.b.record_video_active;
                deVar2.S = wi6.M0(2131742794, null);
                if (bf2.W(y1aVar.d)) {
                    i4 = 2131742927;
                } else {
                    i4 = 2131742795;
                }
                deVar2.U = wi6.M0(i4, null);
                c2.j(wi6.M0(2131744322, null), new z51((byte) 13, y1aVar, z));
                c2.g(wi6.M0(2131752564, null), null);
                y1a.o(deVar2);
                return;
            }
            deVar2.S = wi6.M0(2131742799, null);
            deVar2.U = wi6.M0(2131742801, null);
            final EditTextBoldCursor d2 = y1aVar.d(c2, wi6.M0(2131742816, null));
            c2.j(wi6.M0(2131744396, null), new vd() {
                @Override
                public final void u(de deVar22, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d2;
                    y1a y1aVar2 = y1aVar;
                    switch (b) {
                        case 0:
                            bm.x1(editTextBoldCursor);
                            y1aVar2.c.C(2, editTextBoldCursor.getText().toString());
                            y1aVar2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            bm.x1(editTextBoldCursor);
                            y1aVar2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c2.g(wi6.M0(2131752564, null), new ai4(d2, (byte) 3));
            deVar2.setOnShowListener(new ci4(d2, (byte) 2));
            d2.setOnEditorActionListener(new m1a(deVar2, (byte) 0));
            y1a.o(deVar2);
        } else if (i == 12) {
            AlertDialog$Builder c3 = y1aVar.c();
            de deVar3 = c3.a;
            boolean W = bf2.W(y1aVar.d);
            if (W) {
                i2 = 2131742955;
            } else {
                i2 = 2131742854;
            }
            deVar3.S = wi6.M0(i2, null);
            if (W) {
                i3 = 2131742956;
            } else {
                i3 = 2131742855;
            }
            deVar3.U = wi6.M0(i3, null);
            c3.j(wi6.M0(2131742856, null), new l1a(y1aVar));
            c3.g(wi6.M0(2131752564, null), null);
            y1a.o(deVar3);
            View d3 = deVar3.d(-1);
            if (d3 instanceof TextView) {
                ((TextView) d3).setTextColor(p0c.v0(null, p0c.eh, false));
            }
        }
    }
}
