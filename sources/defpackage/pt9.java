package defpackage;

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class pt9 extends d6 {
    public final wt9 a;

    public pt9(wt9 wt9Var) {
        this.a = wt9Var;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        final wt9 wt9Var = this.a;
        be2 be2Var = wt9Var.c;
        wt9Var.j();
        if (i == -1) {
            wt9Var.onBackPressed();
        } else if (i == 1) {
            bu9.e(wt9Var.a);
        } else if (i == 9) {
            wt9Var.f();
        } else if (i == 10) {
            AlertDialog$Builder c = wt9Var.c();
            ie ieVar = c.a;
            if (de2.W(wt9Var.d)) {
                i5 = 2131743073;
            } else {
                i5 = 2131742940;
            }
            ieVar.S = nd6.M0(i5, null);
            TLRPC.Chat chat = wt9Var.d;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
            final EditTextBoldCursor d = wt9Var.d(c, str);
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(be2Var.b.title)) {
                d.setText(be2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(nd6.M0(2131745642, null), new fe() {
                @Override
                public final void v(ie ieVar2, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d;
                    wt9 wt9Var2 = wt9Var;
                    switch (b) {
                        case 0:
                            hm.t1(editTextBoldCursor);
                            wt9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            wt9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            hm.t1(editTextBoldCursor);
                            wt9Var2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c.g(nd6.M0(2131752538, null), new gf4(d, (byte) 4));
            ieVar.setOnShowListener(new if4(d, (byte) 2));
            d.setOnEditorActionListener(new kt9(ieVar, (byte) 0));
            wt9.o(ieVar);
        } else if (i == 11) {
            AlertDialog$Builder c2 = wt9Var.c();
            ie ieVar2 = c2.a;
            if (be2Var.w) {
                boolean z = be2Var.b.record_video_active;
                ieVar2.S = nd6.M0(2131742941, null);
                if (de2.W(wt9Var.d)) {
                    i4 = 2131743074;
                } else {
                    i4 = 2131742942;
                }
                ieVar2.U = nd6.M0(i4, null);
                c2.j(nd6.M0(2131744466, null), new t51((byte) 13, wt9Var, z));
                c2.g(nd6.M0(2131752538, null), null);
                wt9.o(ieVar2);
                return;
            }
            ieVar2.S = nd6.M0(2131742946, null);
            ieVar2.U = nd6.M0(2131742948, null);
            final EditTextBoldCursor d2 = wt9Var.d(c2, nd6.M0(2131742963, null));
            c2.j(nd6.M0(2131744540, null), new fe() {
                @Override
                public final void v(ie ieVar22, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d2;
                    wt9 wt9Var2 = wt9Var;
                    switch (b) {
                        case 0:
                            hm.t1(editTextBoldCursor);
                            wt9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            wt9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            hm.t1(editTextBoldCursor);
                            wt9Var2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c2.g(nd6.M0(2131752538, null), new gf4(d2, (byte) 3));
            ieVar2.setOnShowListener(new if4(d2, (byte) 2));
            d2.setOnEditorActionListener(new kt9(ieVar2, (byte) 0));
            wt9.o(ieVar2);
        } else if (i == 12) {
            AlertDialog$Builder c3 = wt9Var.c();
            ie ieVar3 = c3.a;
            boolean W = de2.W(wt9Var.d);
            if (W) {
                i2 = 2131743102;
            } else {
                i2 = 2131743001;
            }
            ieVar3.S = nd6.M0(i2, null);
            if (W) {
                i3 = 2131743103;
            } else {
                i3 = 2131743002;
            }
            ieVar3.U = nd6.M0(i3, null);
            c3.j(nd6.M0(2131743003, null), new jt9(wt9Var));
            c3.g(nd6.M0(2131752538, null), null);
            wt9.o(ieVar3);
            View c4 = ieVar3.c(-1);
            if (c4 instanceof TextView) {
                ((TextView) c4).setTextColor(brb.w0(null, brb.mh, false));
            }
        }
    }
}
