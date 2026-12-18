package defpackage;

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class k7a extends d6 {
    public final r7a a;

    public k7a(r7a r7aVar) {
        this.a = r7aVar;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        final r7a r7aVar = this.a;
        bg2 bg2Var = r7aVar.c;
        r7aVar.j();
        if (i == -1) {
            r7aVar.onBackPressed();
        } else if (i == 1) {
            v7a.f(r7aVar.a);
        } else if (i == 9) {
            r7aVar.f();
        } else if (i == 10) {
            AlertDialog$Builder c = r7aVar.c();
            ee eeVar = c.a;
            if (dg2.W(r7aVar.d)) {
                i5 = 2131742971;
            } else {
                i5 = 2131742838;
            }
            eeVar.V = on6.M0(i5, null);
            TLRPC.Chat chat = r7aVar.d;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
            final EditTextBoldCursor d = r7aVar.d(c, str);
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(bg2Var.b.title)) {
                d.setText(bg2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(on6.M0(2131745550, null), new wd() {
                @Override
                public final void p(ee eeVar2, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d;
                    r7a r7aVar2 = r7aVar;
                    switch (b) {
                        case 0:
                            cm.w1(editTextBoldCursor);
                            r7aVar2.c.C(2, editTextBoldCursor.getText().toString());
                            r7aVar2.M.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            cm.w1(editTextBoldCursor);
                            r7aVar2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c.g(on6.M0(2131752564, null), new sl4(d, (byte) 4));
            eeVar.setOnShowListener(new ul4(d, (byte) 2));
            d.setOnEditorActionListener(new f7a(eeVar, (byte) 0));
            r7a.o(eeVar);
        } else if (i == 11) {
            AlertDialog$Builder c2 = r7aVar.c();
            ee eeVar2 = c2.a;
            if (bg2Var.w) {
                boolean z = bg2Var.b.record_video_active;
                eeVar2.V = on6.M0(2131742839, null);
                if (dg2.W(r7aVar.d)) {
                    i4 = 2131742972;
                } else {
                    i4 = 2131742840;
                }
                eeVar2.X = on6.M0(i4, null);
                c2.j(on6.M0(2131744365, null), new t61((byte) 13, r7aVar, z));
                c2.g(on6.M0(2131752564, null), null);
                r7a.o(eeVar2);
                return;
            }
            eeVar2.V = on6.M0(2131742844, null);
            eeVar2.X = on6.M0(2131742846, null);
            final EditTextBoldCursor d2 = r7aVar.d(c2, on6.M0(2131742861, null));
            c2.j(on6.M0(2131744439, null), new wd() {
                @Override
                public final void p(ee eeVar22, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d2;
                    r7a r7aVar2 = r7aVar;
                    switch (b) {
                        case 0:
                            cm.w1(editTextBoldCursor);
                            r7aVar2.c.C(2, editTextBoldCursor.getText().toString());
                            r7aVar2.M.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            cm.w1(editTextBoldCursor);
                            r7aVar2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c2.g(on6.M0(2131752564, null), new sl4(d2, (byte) 3));
            eeVar2.setOnShowListener(new ul4(d2, (byte) 2));
            d2.setOnEditorActionListener(new f7a(eeVar2, (byte) 0));
            r7a.o(eeVar2);
        } else if (i == 12) {
            AlertDialog$Builder c3 = r7aVar.c();
            ee eeVar3 = c3.a;
            boolean W = dg2.W(r7aVar.d);
            if (W) {
                i2 = 2131743000;
            } else {
                i2 = 2131742899;
            }
            eeVar3.V = on6.M0(i2, null);
            if (W) {
                i3 = 2131743001;
            } else {
                i3 = 2131742900;
            }
            eeVar3.X = on6.M0(i3, null);
            c3.j(on6.M0(2131742901, null), new e7a(r7aVar));
            c3.g(on6.M0(2131752564, null), null);
            r7a.o(eeVar3);
            View d3 = eeVar3.d(-1);
            if (d3 instanceof TextView) {
                ((TextView) d3).setTextColor(j6c.v0(null, j6c.eh, false));
            }
        }
    }
}
