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
public final class j95 extends d6 {
    public final LaunchActivity a;
    public final ha5 b;

    public j95(ha5 ha5Var, LaunchActivity launchActivity) {
        this.b = ha5Var;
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
        ha5 ha5Var = this.b;
        a8 a8Var = ha5Var.i3;
        if (i == -1) {
            ha5Var.onBackPressed();
        } else if (i == 1) {
            ha5Var.T2.b.join_muted = false;
            ha5Var.D1();
        } else if (i == 2) {
            ha5Var.T2.b.join_muted = true;
            ha5Var.D1();
        } else if (i == 3) {
            ha5Var.b1(false);
        } else if (i == 12) {
            ha5Var.w1(true);
        } else if (i == 13) {
            ha5Var.w1(false);
        } else if (i == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ha5Var.getContext());
            boolean W = fd2.W(ha5Var.S2);
            hd hdVar = alertDialog$Builder.a;
            if (W) {
                hdVar.S = sc6.M0(2131743126, null);
                hdVar.U = sc6.M0(2131743127, null);
            } else {
                hdVar.S = sc6.M0(2131743025, null);
                hdVar.U = sc6.M0(2131743026, null);
            }
            hdVar.J = pqb.gh;
            alertDialog$Builder.j(sc6.M0(2131743027, null), new c95(this));
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
            hdVar.j(pqb.w0(null, pqb.lh, false));
            hdVar.show();
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                nrb.X(textView, pqb.mh, null);
            }
            hdVar.o(pqb.w0(null, pqb.Yg, false));
        } else if (i == 9) {
            ha5Var.d3.callOnClick();
        } else if (i == 5) {
            dd2 dd2Var = ha5Var.T2;
            if (dd2Var.w) {
                boolean z = dd2Var.b.record_video_active;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ha5Var.getContext());
                int i6 = pqb.gh;
                hd hdVar2 = alertDialog$Builder2.a;
                hdVar2.J = i6;
                hdVar2.S = sc6.M0(2131742965, null);
                if (fd2.W(ha5Var.S2)) {
                    hdVar2.U = sc6.M0(2131743098, null);
                } else {
                    hdVar2.U = sc6.M0(2131742966, null);
                }
                alertDialog$Builder2.j(sc6.M0(2131744490, null), new u41((byte) 7, this, z));
                alertDialog$Builder2.g(sc6.M0(2131752562, null), null);
                hdVar2.j(pqb.w0(null, pqb.lh, false));
                hdVar2.show();
                hdVar2.o(pqb.w0(null, pqb.eh, false));
                return;
            }
            e95 e95Var = new e95(this, ha5Var.getContext(), ha5Var.S2, ha5Var.y4);
            if (ha5Var.j1()) {
                e95Var.F0(2);
            } else {
                e95Var.show();
            }
        } else if (i == 7) {
            ha5Var.e2 = true;
            ha5Var.p3.setVisibility(0);
            ha5Var.q3.setVisibility(0);
            ha5Var.e3.setVisibility(8);
            ha5Var.s3.setVisibility(8);
            ha5Var.t3.setVisibility(8);
            ha5Var.r3.setVisibility(8);
            ha5Var.m3.setVisibility(8);
            ha5Var.f3.setVisibility(8);
            ha5Var.n3.setVisibility(8);
            ha5Var.o3.setVisibility(8);
            ha5Var.d2.setVisibility(8);
            ha5Var.g3.setVisibility(8);
            ha5Var.h3.setVisibility(8);
            a8Var.setVisibility(8);
            r7 r7Var = ha5Var.b3;
            m8 m8Var = r7Var.d;
            if (m8Var != null && m8Var.isShowing()) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = r7Var.b;
                Point point = gl.q;
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(km8.f(40.0f, point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                r7Var.W(true, true);
            }
        } else if (i == 6) {
            ha5Var.q2 = false;
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(ha5Var.getContext());
            editTextBoldCursor.setBackgroundDrawable(pqb.T(ha5Var.getContext()));
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(ha5Var.getContext());
            int i7 = pqb.gh;
            hd hdVar3 = alertDialog$Builder3.a;
            hdVar3.J = i7;
            if (fd2.W(ha5Var.S2)) {
                hdVar3.S = sc6.M0(2131743097, null);
            } else {
                hdVar3.S = sc6.M0(2131742964, null);
            }
            hdVar3.z0 = false;
            alertDialog$Builder3.g(sc6.M0(2131752562, null), new ze4(editTextBoldCursor, (byte) 1));
            LinearLayout linearLayout = new LinearLayout(ha5Var.getContext());
            linearLayout.setOrientation(1);
            alertDialog$Builder3.n(linearLayout);
            editTextBoldCursor.setTextSize(1, 16.0f);
            int i8 = pqb.eh;
            nrb.X(editTextBoldCursor, i8, null);
            editTextBoldCursor.setMaxLines(1);
            editTextBoldCursor.setLines(1);
            editTextBoldCursor.setInputType(16385);
            editTextBoldCursor.setGravity(51);
            editTextBoldCursor.setSingleLine(true);
            editTextBoldCursor.setImeOptions(6);
            TLRPC.Chat chat = ha5Var.S2;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
            editTextBoldCursor.setHint(str);
            nrb.D(editTextBoldCursor, pqb.fh, null);
            nrb.l(editTextBoldCursor, 30, i8, null);
            editTextBoldCursor.setCursorSize(gl.M(20.0f));
            editTextBoldCursor.setCursorWidth(1.5f);
            editTextBoldCursor.setPadding(0, gl.M(4.0f), 0, 0);
            linearLayout.addView(editTextBoldCursor, que.t(-1, 36, 51, 24, 6, 24, 0));
            editTextBoldCursor.setOnEditorActionListener(new af4(alertDialog$Builder3, (byte) 1));
            editTextBoldCursor.addTextChangedListener(new df4(editTextBoldCursor, (byte) 1));
            if (!TextUtils.isEmpty(ha5Var.T2.b.title)) {
                editTextBoldCursor.setText(ha5Var.T2.b.title);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            alertDialog$Builder3.j(sc6.M0(2131745666, null), new ou2(this, editTextBoldCursor, alertDialog$Builder3, false, (byte) 14));
            hdVar3.j(pqb.w0(null, pqb.Wg, false));
            hdVar3.setOnShowListener(new d95(this, hdVar3, editTextBoldCursor, (byte) 0));
            hdVar3.setOnDismissListener(new cf4(editTextBoldCursor, (byte) 1));
            hdVar3.show();
            hdVar3.o(pqb.w0(null, i8, false));
            editTextBoldCursor.requestFocus();
        } else if (i == 8) {
            cx5.F0(ha5Var.getContext(), -ha5Var.a1(), ha5Var.n1, null, 2, ha5Var.u2, new c95(this));
        } else if (i == 14) {
            ce7.e1().edit().putBoolean("asr_live_captions", !x96.a()).apply();
            boolean a = x96.a();
            ha5Var.j3.a(a, true);
            if (a) {
                i5 = 2131744956;
            } else {
                i5 = 2131744957;
            }
            a8Var.setSubtext(sc6.M0(i5, null));
            ha5Var.H1();
        } else if (i == 11) {
            kha.E0 = !kha.E0;
            SharedPreferences.Editor edit = ce7.e1().edit();
            edit.putBoolean("noiseSupression", kha.E0);
            edit.apply();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setNoiseSupressionEnabled(kha.E0);
            }
        } else if (i == 10 && (sharedInstance = VoIPService.getSharedInstance()) != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            b00.s(null, 2131743143, arrayList, 2131232438, arrayList2);
            arrayList3.add(0);
            if (sharedInstance.hasEarpiece()) {
                if (sharedInstance.isHeadsetPlugged()) {
                    i3 = 2131743145;
                } else {
                    i3 = 2131743144;
                }
                arrayList.add(sc6.M0(i3, null));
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
                    str2 = sc6.M0(2131743147, null);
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
            nx0 nx0Var = new nx0(1, (kqb) null, (Context) this.a, false);
            nx0Var.J();
            nx0Var.P = sc6.M0(2131742887, null);
            nx0Var.Q = true;
            nh nhVar = new nh((Object) this, arrayList3, (byte) 6);
            nx0Var.M = charSequenceArr;
            nx0Var.N = iArr;
            nx0Var.L = nhVar;
            int i10 = pqb.bh;
            nx0Var.s0(pqb.w0(null, i10, false));
            nx0Var.K(pqb.w0(null, i10, false));
            if (sharedInstance.getCurrentAudioRoute() == 1) {
                i2 = 0;
            } else if (sharedInstance.getCurrentAudioRoute() == 0) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            nx0Var.show();
            int w02 = pqb.w0(null, pqb.eh, false);
            fx0 fx0Var = nx0Var.m0;
            if (fx0Var != null) {
                fx0Var.setTextColor(w02);
            }
            int i11 = 0;
            while (true) {
                ArrayList arrayList4 = nx0Var.x0;
                if (i11 < arrayList4.size()) {
                    hx0 hx0Var = (hx0) arrayList4.get(i11);
                    if (i11 == i2) {
                        w0 = pqb.w0(null, pqb.gh, false);
                        hx0Var.f = true;
                    } else {
                        w0 = pqb.w0(null, pqb.eh, false);
                    }
                    hx0Var.setTextColor(w0);
                    hx0Var.setIconColor(w0);
                    int i12 = pqb.Yg;
                    hf0 f0 = pqb.f0(en2.o(pqb.w0(null, i12, false), 12), 2, -1);
                    jrb g = nrb.g(i12, 12);
                    hx0Var.setBackground(f0);
                    nrb.j(hx0Var, f0, null, g, null);
                    i11++;
                } else {
                    return;
                }
            }
        }
    }
}
