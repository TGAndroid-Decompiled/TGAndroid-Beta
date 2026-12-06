package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
public final class uc5 extends d6 {
    public final LaunchActivity a;
    public final td5 b;

    public uc5(td5 td5Var, LaunchActivity launchActivity) {
        this.b = td5Var;
        this.a = launchActivity;
    }

    @Override
    public final void b(int i) {
        VoIPService sharedInstance;
        int i2;
        int x0;
        int i3;
        int i4;
        int i5;
        String str;
        td5 td5Var = this.b;
        c8 c8Var = td5Var.e3;
        if (i == -1) {
            td5Var.onBackPressed();
        } else if (i == 1) {
            td5Var.P2.b.join_muted = false;
            td5Var.x1();
        } else if (i == 2) {
            td5Var.P2.b.join_muted = true;
            td5Var.x1();
        } else if (i == 3) {
            td5Var.V0(false);
        } else if (i == 12) {
            td5Var.q1(true);
        } else if (i == 13) {
            td5Var.q1(false);
        } else if (i == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(td5Var.getContext());
            boolean W = se2.W(td5Var.O2);
            wd wdVar = alertDialog$Builder.a;
            if (W) {
                wdVar.S = fg6.M0(2131743076, null);
                wdVar.U = fg6.M0(2131743077, null);
            } else {
                wdVar.S = fg6.M0(2131742975, null);
                wdVar.U = fg6.M0(2131742976, null);
            }
            wdVar.J = svb.eh;
            alertDialog$Builder.j(fg6.M0(2131742977, null), new nc5(this));
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            wdVar.m(svb.x0(null, svb.jh, false));
            wdVar.show();
            TextView textView = (TextView) wdVar.f(-1);
            if (textView != null) {
                qwb.X(textView, svb.kh, null);
            }
            wdVar.r(svb.x0(null, svb.Wg, false));
        } else if (i == 9) {
            td5Var.Z2.callOnClick();
        } else if (i == 5) {
            qe2 qe2Var = td5Var.P2;
            if (qe2Var.w) {
                boolean z = qe2Var.b.record_video_active;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(td5Var.getContext());
                int i6 = svb.eh;
                wd wdVar2 = alertDialog$Builder2.a;
                wdVar2.J = i6;
                wdVar2.S = fg6.M0(2131742915, null);
                if (se2.W(td5Var.O2)) {
                    wdVar2.U = fg6.M0(2131743048, null);
                } else {
                    wdVar2.U = fg6.M0(2131742916, null);
                }
                alertDialog$Builder2.j(fg6.M0(2131744440, null), new x51((byte) 7, this, z));
                alertDialog$Builder2.g(fg6.M0(2131752563, null), null);
                wdVar2.m(svb.x0(null, svb.jh, false));
                wdVar2.show();
                wdVar2.r(svb.x0(null, svb.ch, false));
                return;
            }
            pc5 pc5Var = new pc5(this, td5Var.getContext(), td5Var.O2, td5Var.u4);
            if (td5Var.d1()) {
                pc5Var.z0(2);
            } else {
                pc5Var.show();
            }
        } else if (i == 7) {
            td5Var.a2 = true;
            td5Var.l3.setVisibility(0);
            td5Var.m3.setVisibility(0);
            td5Var.a3.setVisibility(8);
            td5Var.o3.setVisibility(8);
            td5Var.p3.setVisibility(8);
            td5Var.n3.setVisibility(8);
            td5Var.i3.setVisibility(8);
            td5Var.b3.setVisibility(8);
            td5Var.j3.setVisibility(8);
            td5Var.k3.setVisibility(8);
            td5Var.Z1.setVisibility(8);
            td5Var.c3.setVisibility(8);
            td5Var.d3.setVisibility(8);
            c8Var.setVisibility(8);
            t7 t7Var = td5Var.X2;
            o8 o8Var = t7Var.d;
            if (o8Var != null && o8Var.isShowing()) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = t7Var.b;
                Point point = ul.q;
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(er8.f(40.0f, point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                t7Var.W(true, true);
            }
        } else if (i == 6) {
            td5Var.m2 = false;
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(td5Var.getContext());
            editTextBoldCursor.setBackgroundDrawable(svb.T(td5Var.getContext()));
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(td5Var.getContext());
            int i7 = svb.eh;
            wd wdVar3 = alertDialog$Builder3.a;
            wdVar3.J = i7;
            if (se2.W(td5Var.O2)) {
                wdVar3.S = fg6.M0(2131743047, null);
            } else {
                wdVar3.S = fg6.M0(2131742914, null);
            }
            wdVar3.z0 = false;
            alertDialog$Builder3.g(fg6.M0(2131752563, null), new kh4(editTextBoldCursor, (byte) 1));
            LinearLayout linearLayout = new LinearLayout(td5Var.getContext());
            linearLayout.setOrientation(1);
            alertDialog$Builder3.n(linearLayout);
            editTextBoldCursor.setTextSize(1, 16.0f);
            int i8 = svb.ch;
            qwb.X(editTextBoldCursor, i8, null);
            editTextBoldCursor.setMaxLines(1);
            editTextBoldCursor.setLines(1);
            editTextBoldCursor.setInputType(16385);
            editTextBoldCursor.setGravity(51);
            editTextBoldCursor.setSingleLine(true);
            editTextBoldCursor.setImeOptions(6);
            TLRPC.Chat chat = td5Var.O2;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
            editTextBoldCursor.setHint(str);
            qwb.D(editTextBoldCursor, svb.dh, null);
            qwb.l(editTextBoldCursor, 30, i8, null);
            editTextBoldCursor.setCursorSize(ul.M(20.0f));
            editTextBoldCursor.setCursorWidth(1.5f);
            editTextBoldCursor.setPadding(0, ul.M(4.0f), 0, 0);
            linearLayout.addView(editTextBoldCursor, n0f.t(-1, 36, 51, 24, 6, 24, 0));
            editTextBoldCursor.setOnEditorActionListener(new lh4(alertDialog$Builder3, (byte) 1));
            editTextBoldCursor.addTextChangedListener(new oh4(editTextBoldCursor, (byte) 1));
            if (!TextUtils.isEmpty(td5Var.P2.b.title)) {
                editTextBoldCursor.setText(td5Var.P2.b.title);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            alertDialog$Builder3.j(fg6.M0(2131745619, null), new gw2(this, editTextBoldCursor, alertDialog$Builder3, false, (byte) 14));
            wdVar3.m(svb.x0(null, svb.Ug, false));
            wdVar3.setOnShowListener(new oc5(this, wdVar3, editTextBoldCursor, (byte) 0));
            wdVar3.setOnDismissListener(new nh4(editTextBoldCursor, (byte) 1));
            wdVar3.show();
            wdVar3.r(svb.x0(null, i8, false));
            editTextBoldCursor.requestFocus();
        } else if (i == 8) {
            n06.z0(td5Var.getContext(), -td5Var.U0(), td5Var.j1, null, 2, td5Var.q2, new nc5(this));
        } else if (i == 14) {
            qh7.e1().edit().putBoolean("asr_live_captions", !id6.a()).apply();
            boolean a = id6.a();
            td5Var.f3.a(a, true);
            if (a) {
                i5 = 2131744909;
            } else {
                i5 = 2131744910;
            }
            c8Var.setSubtext(fg6.M0(i5, null));
            td5Var.B1();
        } else if (i == 11) {
            fma.D0 = !fma.D0;
            SharedPreferences.Editor edit = qh7.e1().edit();
            edit.putBoolean("noiseSupression", fma.D0);
            edit.apply();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setNoiseSupressionEnabled(fma.D0);
            }
        } else if (i == 10 && (sharedInstance = VoIPService.getSharedInstance()) != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            f10.s(null, 2131743093, arrayList, 2131232438, arrayList2);
            arrayList3.add(0);
            if (sharedInstance.hasEarpiece()) {
                if (sharedInstance.isHeadsetPlugged()) {
                    i3 = 2131743095;
                } else {
                    i3 = 2131743094;
                }
                arrayList.add(fg6.M0(i3, null));
                if (sharedInstance.isHeadsetPlugged()) {
                    i4 = 2131232434;
                } else {
                    i4 = 2131232436;
                }
                arrayList2.add(Integer.valueOf(i4));
                arrayList3.add(1);
            }
            if (sharedInstance.isBluetoothHeadsetConnected()) {
                String str2 = sharedInstance.currentBluetoothDeviceName;
                if (str2 == null) {
                    str2 = fg6.M0(2131743097, null);
                }
                arrayList.add(str2);
                arrayList2.add(2131232433);
                arrayList3.add(2);
            }
            int size = arrayList.size();
            CharSequence[] charSequenceArr = new CharSequence[size];
            int[] iArr = new int[size];
            for (int i9 = 0; i9 < size; i9++) {
                charSequenceArr[i9] = (CharSequence) arrayList.get(i9);
                iArr[i9] = ((Integer) arrayList2.get(i9)).intValue();
            }
            qy0 qy0Var = new qy0(1, (nvb) null, (Context) this.a, false);
            qy0Var.F();
            qy0Var.O = fg6.M0(2131742837, null);
            qy0Var.P = true;
            ci ciVar = new ci((Object) this, arrayList3, (byte) 6);
            qy0Var.L = charSequenceArr;
            qy0Var.M = iArr;
            qy0Var.K = ciVar;
            int i10 = svb.Zg;
            qy0Var.o0(svb.x0(null, i10, false));
            qy0Var.G(svb.x0(null, i10, false));
            if (sharedInstance.getCurrentAudioRoute() == 1) {
                i2 = 0;
            } else if (sharedInstance.getCurrentAudioRoute() == 0) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            qy0Var.show();
            int x02 = svb.x0(null, svb.ch, false);
            iy0 iy0Var = qy0Var.k0;
            if (iy0Var != null) {
                iy0Var.setTextColor(x02);
            }
            int i11 = 0;
            while (true) {
                ArrayList arrayList4 = qy0Var.v0;
                if (i11 < arrayList4.size()) {
                    ky0 ky0Var = (ky0) arrayList4.get(i11);
                    if (i11 == i2) {
                        x0 = svb.x0(null, svb.eh, false);
                        ky0Var.f = true;
                    } else {
                        x0 = svb.x0(null, svb.ch, false);
                    }
                    ky0Var.setTextColor(x0);
                    ky0Var.setIconColor(x0);
                    int i12 = svb.Wg;
                    kg0 f0 = svb.f0(qo2.o(svb.x0(null, i12, false), 12), 2, -1);
                    mwb g = qwb.g(i12, 12);
                    ky0Var.setBackground(f0);
                    qwb.j(ky0Var, f0, null, g, null);
                    i11++;
                } else {
                    return;
                }
            }
        }
    }
}
