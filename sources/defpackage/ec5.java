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
public final class ec5 extends d6 {
    public final LaunchActivity a;
    public final dd5 b;

    public ec5(dd5 dd5Var, LaunchActivity launchActivity) {
        this.b = dd5Var;
        this.a = launchActivity;
    }

    @Override
    public final void b(int i) {
        VoIPService sharedInstance;
        int i2;
        int w0;
        int i3;
        int i4;
        int i5;
        String str;
        dd5 dd5Var = this.b;
        a8 a8Var = dd5Var.e3;
        if (i == -1) {
            dd5Var.onBackPressed();
        } else if (i == 1) {
            dd5Var.P2.b.join_muted = false;
            dd5Var.x1();
        } else if (i == 2) {
            dd5Var.P2.b.join_muted = true;
            dd5Var.x1();
        } else if (i == 3) {
            dd5Var.V0(false);
        } else if (i == 12) {
            dd5Var.q1(true);
        } else if (i == 13) {
            dd5Var.q1(false);
        } else if (i == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dd5Var.getContext());
            boolean W = ne2.W(dd5Var.O2);
            pd pdVar = alertDialog$Builder.a;
            if (W) {
                pdVar.S = of6.M0(2131743120, null);
                pdVar.U = of6.M0(2131743121, null);
            } else {
                pdVar.S = of6.M0(2131743019, null);
                pdVar.U = of6.M0(2131743020, null);
            }
            pdVar.J = wtb.gh;
            alertDialog$Builder.j(of6.M0(2131743021, null), new xb5(this));
            alertDialog$Builder.g(of6.M0(2131752562, null), null);
            pdVar.j(wtb.w0(null, wtb.lh, false));
            pdVar.show();
            TextView textView = (TextView) pdVar.c(-1);
            if (textView != null) {
                uub.X(textView, wtb.mh, null);
            }
            pdVar.o(wtb.w0(null, wtb.Yg, false));
        } else if (i == 9) {
            dd5Var.Z2.callOnClick();
        } else if (i == 5) {
            le2 le2Var = dd5Var.P2;
            if (le2Var.w) {
                boolean z = le2Var.b.record_video_active;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(dd5Var.getContext());
                int i6 = wtb.gh;
                pd pdVar2 = alertDialog$Builder2.a;
                pdVar2.J = i6;
                pdVar2.S = of6.M0(2131742959, null);
                if (ne2.W(dd5Var.O2)) {
                    pdVar2.U = of6.M0(2131743092, null);
                } else {
                    pdVar2.U = of6.M0(2131742960, null);
                }
                alertDialog$Builder2.j(of6.M0(2131744484, null), new r51((byte) 7, this, z));
                alertDialog$Builder2.g(of6.M0(2131752562, null), null);
                pdVar2.j(wtb.w0(null, wtb.lh, false));
                pdVar2.show();
                pdVar2.o(wtb.w0(null, wtb.eh, false));
                return;
            }
            zb5 zb5Var = new zb5(this, dd5Var.getContext(), dd5Var.O2, dd5Var.u4);
            if (dd5Var.d1()) {
                zb5Var.z0(2);
            } else {
                zb5Var.show();
            }
        } else if (i == 7) {
            dd5Var.a2 = true;
            dd5Var.l3.setVisibility(0);
            dd5Var.m3.setVisibility(0);
            dd5Var.a3.setVisibility(8);
            dd5Var.o3.setVisibility(8);
            dd5Var.p3.setVisibility(8);
            dd5Var.n3.setVisibility(8);
            dd5Var.i3.setVisibility(8);
            dd5Var.b3.setVisibility(8);
            dd5Var.j3.setVisibility(8);
            dd5Var.k3.setVisibility(8);
            dd5Var.Z1.setVisibility(8);
            dd5Var.c3.setVisibility(8);
            dd5Var.d3.setVisibility(8);
            a8Var.setVisibility(8);
            r7 r7Var = dd5Var.X2;
            m8 m8Var = r7Var.d;
            if (m8Var != null && m8Var.isShowing()) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = r7Var.b;
                Point point = ol.q;
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(np8.f(40.0f, point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                r7Var.W(true, true);
            }
        } else if (i == 6) {
            dd5Var.m2 = false;
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(dd5Var.getContext());
            editTextBoldCursor.setBackgroundDrawable(wtb.T(dd5Var.getContext()));
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(dd5Var.getContext());
            int i7 = wtb.gh;
            pd pdVar3 = alertDialog$Builder3.a;
            pdVar3.J = i7;
            if (ne2.W(dd5Var.O2)) {
                pdVar3.S = of6.M0(2131743091, null);
            } else {
                pdVar3.S = of6.M0(2131742958, null);
            }
            pdVar3.z0 = false;
            alertDialog$Builder3.g(of6.M0(2131752562, null), new vg4(editTextBoldCursor, (byte) 1));
            LinearLayout linearLayout = new LinearLayout(dd5Var.getContext());
            linearLayout.setOrientation(1);
            alertDialog$Builder3.n(linearLayout);
            editTextBoldCursor.setTextSize(1, 16.0f);
            int i8 = wtb.eh;
            uub.X(editTextBoldCursor, i8, null);
            editTextBoldCursor.setMaxLines(1);
            editTextBoldCursor.setLines(1);
            editTextBoldCursor.setInputType(16385);
            editTextBoldCursor.setGravity(51);
            editTextBoldCursor.setSingleLine(true);
            editTextBoldCursor.setImeOptions(6);
            TLRPC.Chat chat = dd5Var.O2;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
            editTextBoldCursor.setHint(str);
            uub.D(editTextBoldCursor, wtb.fh, null);
            uub.l(editTextBoldCursor, 30, i8, null);
            editTextBoldCursor.setCursorSize(ol.M(20.0f));
            editTextBoldCursor.setCursorWidth(1.5f);
            editTextBoldCursor.setPadding(0, ol.M(4.0f), 0, 0);
            linearLayout.addView(editTextBoldCursor, sye.t(-1, 36, 51, 24, 6, 24, 0));
            editTextBoldCursor.setOnEditorActionListener(new wg4(alertDialog$Builder3, (byte) 1));
            editTextBoldCursor.addTextChangedListener(new zg4(editTextBoldCursor, (byte) 1));
            if (!TextUtils.isEmpty(dd5Var.P2.b.title)) {
                editTextBoldCursor.setText(dd5Var.P2.b.title);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            alertDialog$Builder3.j(of6.M0(2131745661, null), new bw2(this, editTextBoldCursor, alertDialog$Builder3, false, (byte) 14));
            pdVar3.j(wtb.w0(null, wtb.Wg, false));
            pdVar3.setOnShowListener(new yb5(this, pdVar3, editTextBoldCursor, (byte) 0));
            pdVar3.setOnDismissListener(new yg4(editTextBoldCursor, (byte) 1));
            pdVar3.show();
            pdVar3.o(wtb.w0(null, i8, false));
            editTextBoldCursor.requestFocus();
        } else if (i == 8) {
            xz5.z0(dd5Var.getContext(), -dd5Var.U0(), dd5Var.j1, null, 2, dd5Var.q2, new xb5(this));
        } else if (i == 14) {
            yg7.e1().edit().putBoolean("asr_live_captions", !sc6.a()).apply();
            boolean a = sc6.a();
            dd5Var.f3.a(a, true);
            if (a) {
                i5 = 2131744951;
            } else {
                i5 = 2131744952;
            }
            a8Var.setSubtext(of6.M0(i5, null));
            dd5Var.B1();
        } else if (i == 11) {
            lka.D0 = !lka.D0;
            SharedPreferences.Editor edit = yg7.e1().edit();
            edit.putBoolean("noiseSupression", lka.D0);
            edit.apply();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setNoiseSupressionEnabled(lka.D0);
            }
        } else if (i == 10 && (sharedInstance = VoIPService.getSharedInstance()) != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            z00.s(null, 2131743137, arrayList, 2131232438, arrayList2);
            arrayList3.add(0);
            if (sharedInstance.hasEarpiece()) {
                if (sharedInstance.isHeadsetPlugged()) {
                    i3 = 2131743139;
                } else {
                    i3 = 2131743138;
                }
                arrayList.add(of6.M0(i3, null));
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
                    str2 = of6.M0(2131743141, null);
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
            ky0 ky0Var = new ky0(1, (rtb) null, (Context) this.a, false);
            ky0Var.F();
            ky0Var.O = of6.M0(2131742881, null);
            ky0Var.P = true;
            vh vhVar = new vh((Object) this, arrayList3, (byte) 6);
            ky0Var.L = charSequenceArr;
            ky0Var.M = iArr;
            ky0Var.K = vhVar;
            int i10 = wtb.bh;
            ky0Var.o0(wtb.w0(null, i10, false));
            ky0Var.H(wtb.w0(null, i10, false));
            if (sharedInstance.getCurrentAudioRoute() == 1) {
                i2 = 0;
            } else if (sharedInstance.getCurrentAudioRoute() == 0) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            ky0Var.show();
            int w02 = wtb.w0(null, wtb.eh, false);
            cy0 cy0Var = ky0Var.k0;
            if (cy0Var != null) {
                cy0Var.setTextColor(w02);
            }
            int i11 = 0;
            while (true) {
                ArrayList arrayList4 = ky0Var.v0;
                if (i11 < arrayList4.size()) {
                    ey0 ey0Var = (ey0) arrayList4.get(i11);
                    if (i11 == i2) {
                        w0 = wtb.w0(null, wtb.gh, false);
                        ey0Var.f = true;
                    } else {
                        w0 = wtb.w0(null, wtb.eh, false);
                    }
                    ey0Var.setTextColor(w0);
                    ey0Var.setIconColor(w0);
                    int i12 = wtb.Yg;
                    eg0 f0 = wtb.f0(lo2.o(wtb.w0(null, i12, false), 12), 2, -1);
                    qub g = uub.g(i12, 12);
                    ey0Var.setBackground(f0);
                    uub.j(ey0Var, f0, null, g, null);
                    i11++;
                } else {
                    return;
                }
            }
        }
    }
}
