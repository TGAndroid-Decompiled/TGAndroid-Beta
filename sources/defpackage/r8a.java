package defpackage;

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class r8a extends d6 {
    public final y8a a;

    public r8a(y8a y8aVar) {
        this.a = y8aVar;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        final y8a y8aVar = this.a;
        wg2 wg2Var = y8aVar.c;
        y8aVar.j();
        if (i == -1) {
            y8aVar.onBackPressed();
        } else if (i == 1) {
            c9a.f(y8aVar.a);
        } else if (i == 9) {
            y8aVar.f();
        } else if (i == 10) {
            AlertDialog$Builder c = y8aVar.c();
            df dfVar = c.a;
            if (yg2.W(y8aVar.d)) {
                i5 = 2131742898;
            } else {
                i5 = 2131742765;
            }
            dfVar.V = qo6.M0(i5, null);
            TLRPC.Chat chat = y8aVar.d;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
            final EditTextBoldCursor d = y8aVar.d(c, str);
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(wg2Var.b.title)) {
                d.setText(wg2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(qo6.M0(2131745508, null), new ve() {
                @Override
                public final void o(df dfVar2, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d;
                    y8a y8aVar2 = y8aVar;
                    switch (b) {
                        case 0:
                            an.x1(editTextBoldCursor);
                            y8aVar2.c.C(2, editTextBoldCursor.getText().toString());
                            y8aVar2.M.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            an.x1(editTextBoldCursor);
                            y8aVar2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c.g(qo6.M0(2131752532, null), new pm4(d, (byte) 4));
            dfVar.setOnShowListener(new rm4(d, (byte) 2));
            d.setOnEditorActionListener(new m8a(dfVar, (byte) 0));
            y8a.o(dfVar);
        } else if (i == 11) {
            AlertDialog$Builder c2 = y8aVar.c();
            df dfVar2 = c2.a;
            if (wg2Var.w) {
                boolean z = wg2Var.b.record_video_active;
                dfVar2.V = qo6.M0(2131742766, null);
                if (yg2.W(y8aVar.d)) {
                    i4 = 2131742899;
                } else {
                    i4 = 2131742767;
                }
                dfVar2.X = qo6.M0(i4, null);
                c2.j(qo6.M0(2131744294, null), new n71((byte) 13, y8aVar, z));
                c2.g(qo6.M0(2131752532, null), null);
                y8a.o(dfVar2);
                return;
            }
            dfVar2.V = qo6.M0(2131742771, null);
            dfVar2.X = qo6.M0(2131742773, null);
            final EditTextBoldCursor d2 = y8aVar.d(c2, qo6.M0(2131742788, null));
            c2.j(qo6.M0(2131744368, null), new ve() {
                @Override
                public final void o(df dfVar22, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d2;
                    y8a y8aVar2 = y8aVar;
                    switch (b) {
                        case 0:
                            an.x1(editTextBoldCursor);
                            y8aVar2.c.C(2, editTextBoldCursor.getText().toString());
                            y8aVar2.M.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            an.x1(editTextBoldCursor);
                            y8aVar2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c2.g(qo6.M0(2131752532, null), new pm4(d2, (byte) 3));
            dfVar2.setOnShowListener(new rm4(d2, (byte) 2));
            d2.setOnEditorActionListener(new m8a(dfVar2, (byte) 0));
            y8a.o(dfVar2);
        } else if (i == 12) {
            AlertDialog$Builder c3 = y8aVar.c();
            df dfVar3 = c3.a;
            boolean W = yg2.W(y8aVar.d);
            if (W) {
                i2 = 2131742927;
            } else {
                i2 = 2131742826;
            }
            dfVar3.V = qo6.M0(i2, null);
            if (W) {
                i3 = 2131742928;
            } else {
                i3 = 2131742827;
            }
            dfVar3.X = qo6.M0(i3, null);
            c3.j(qo6.M0(2131742828, null), new l8a(y8aVar));
            c3.g(qo6.M0(2131752532, null), null);
            y8a.o(dfVar3);
            View d3 = dfVar3.d(-1);
            if (d3 instanceof TextView) {
                ((TextView) d3).setTextColor(ord.v0(null, ord.eh, false));
            }
        }
    }
}
