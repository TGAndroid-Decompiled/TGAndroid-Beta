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
public final class kb5 extends d6 {
    public final LaunchActivity a;
    public final jc5 b;

    public kb5(jc5 jc5Var, LaunchActivity launchActivity) {
        this.b = jc5Var;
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
        jc5 jc5Var = this.b;
        a8 a8Var = jc5Var.e3;
        if (i == -1) {
            jc5Var.onBackPressed();
        } else if (i == 1) {
            jc5Var.P2.b.join_muted = false;
            jc5Var.x1();
        } else if (i == 2) {
            jc5Var.P2.b.join_muted = true;
            jc5Var.x1();
        } else if (i == 3) {
            jc5Var.V0(false);
        } else if (i == 12) {
            jc5Var.q1(true);
        } else if (i == 13) {
            jc5Var.q1(false);
        } else if (i == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(jc5Var.getContext());
            boolean W = ae2.W(jc5Var.O2);
            hd hdVar = alertDialog$Builder.a;
            if (W) {
                hdVar.S = ue6.M0(2131743124, null);
                hdVar.U = ue6.M0(2131743125, null);
            } else {
                hdVar.S = ue6.M0(2131743023, null);
                hdVar.U = ue6.M0(2131743024, null);
            }
            hdVar.J = etb.gh;
            alertDialog$Builder.j(ue6.M0(2131743025, null), new db5(this));
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            hdVar.j(etb.w0(null, etb.lh, false));
            hdVar.show();
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                cub.X(textView, etb.mh, null);
            }
            hdVar.o(etb.w0(null, etb.Yg, false));
        } else if (i == 9) {
            jc5Var.Z2.callOnClick();
        } else if (i == 5) {
            yd2 yd2Var = jc5Var.P2;
            if (yd2Var.w) {
                boolean z = yd2Var.b.record_video_active;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(jc5Var.getContext());
                int i6 = etb.gh;
                hd hdVar2 = alertDialog$Builder2.a;
                hdVar2.J = i6;
                hdVar2.S = ue6.M0(2131742963, null);
                if (ae2.W(jc5Var.O2)) {
                    hdVar2.U = ue6.M0(2131743096, null);
                } else {
                    hdVar2.U = ue6.M0(2131742964, null);
                }
                alertDialog$Builder2.j(ue6.M0(2131744488, null), new f51((byte) 7, this, z));
                alertDialog$Builder2.g(ue6.M0(2131752562, null), null);
                hdVar2.j(etb.w0(null, etb.lh, false));
                hdVar2.show();
                hdVar2.o(etb.w0(null, etb.eh, false));
                return;
            }
            fb5 fb5Var = new fb5(this, jc5Var.getContext(), jc5Var.O2, jc5Var.u4);
            if (jc5Var.d1()) {
                fb5Var.z0(2);
            } else {
                fb5Var.show();
            }
        } else if (i == 7) {
            jc5Var.a2 = true;
            jc5Var.l3.setVisibility(0);
            jc5Var.m3.setVisibility(0);
            jc5Var.a3.setVisibility(8);
            jc5Var.o3.setVisibility(8);
            jc5Var.p3.setVisibility(8);
            jc5Var.n3.setVisibility(8);
            jc5Var.i3.setVisibility(8);
            jc5Var.b3.setVisibility(8);
            jc5Var.j3.setVisibility(8);
            jc5Var.k3.setVisibility(8);
            jc5Var.Z1.setVisibility(8);
            jc5Var.c3.setVisibility(8);
            jc5Var.d3.setVisibility(8);
            a8Var.setVisibility(8);
            r7 r7Var = jc5Var.X2;
            m8 m8Var = r7Var.d;
            if (m8Var != null && m8Var.isShowing()) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = r7Var.b;
                Point point = gl.q;
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(zo8.f(40.0f, point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                r7Var.W(true, true);
            }
        } else if (i == 6) {
            jc5Var.m2 = false;
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(jc5Var.getContext());
            editTextBoldCursor.setBackgroundDrawable(etb.T(jc5Var.getContext()));
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(jc5Var.getContext());
            int i7 = etb.gh;
            hd hdVar3 = alertDialog$Builder3.a;
            hdVar3.J = i7;
            if (ae2.W(jc5Var.O2)) {
                hdVar3.S = ue6.M0(2131743095, null);
            } else {
                hdVar3.S = ue6.M0(2131742962, null);
            }
            hdVar3.z0 = false;
            alertDialog$Builder3.g(ue6.M0(2131752562, null), new ag4(editTextBoldCursor, (byte) 1));
            LinearLayout linearLayout = new LinearLayout(jc5Var.getContext());
            linearLayout.setOrientation(1);
            alertDialog$Builder3.n(linearLayout);
            editTextBoldCursor.setTextSize(1, 16.0f);
            int i8 = etb.eh;
            cub.X(editTextBoldCursor, i8, null);
            editTextBoldCursor.setMaxLines(1);
            editTextBoldCursor.setLines(1);
            editTextBoldCursor.setInputType(16385);
            editTextBoldCursor.setGravity(51);
            editTextBoldCursor.setSingleLine(true);
            editTextBoldCursor.setImeOptions(6);
            TLRPC.Chat chat = jc5Var.O2;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
            editTextBoldCursor.setHint(str);
            cub.D(editTextBoldCursor, etb.fh, null);
            cub.l(editTextBoldCursor, 30, i8, null);
            editTextBoldCursor.setCursorSize(gl.M(20.0f));
            editTextBoldCursor.setCursorWidth(1.5f);
            editTextBoldCursor.setPadding(0, gl.M(4.0f), 0, 0);
            linearLayout.addView(editTextBoldCursor, vxe.t(-1, 36, 51, 24, 6, 24, 0));
            editTextBoldCursor.setOnEditorActionListener(new bg4(alertDialog$Builder3, (byte) 1));
            editTextBoldCursor.addTextChangedListener(new eg4(editTextBoldCursor, (byte) 1));
            if (!TextUtils.isEmpty(jc5Var.P2.b.title)) {
                editTextBoldCursor.setText(jc5Var.P2.b.title);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            alertDialog$Builder3.j(ue6.M0(2131745664, null), new iv2(this, editTextBoldCursor, alertDialog$Builder3, false, (byte) 14));
            hdVar3.j(etb.w0(null, etb.Wg, false));
            hdVar3.setOnShowListener(new eb5(this, hdVar3, editTextBoldCursor, (byte) 0));
            hdVar3.setOnDismissListener(new dg4(editTextBoldCursor, (byte) 1));
            hdVar3.show();
            hdVar3.o(etb.w0(null, i8, false));
            editTextBoldCursor.requestFocus();
        } else if (i == 8) {
            dz5.z0(jc5Var.getContext(), -jc5Var.U0(), jc5Var.j1, null, 2, jc5Var.q2, new db5(this));
        } else if (i == 14) {
            fg7.e1().edit().putBoolean("asr_live_captions", !yb6.a()).apply();
            boolean a = yb6.a();
            jc5Var.f3.a(a, true);
            if (a) {
                i5 = 2131744954;
            } else {
                i5 = 2131744955;
            }
            a8Var.setSubtext(ue6.M0(i5, null));
            jc5Var.B1();
        } else if (i == 11) {
            wja.E0 = !wja.E0;
            SharedPreferences.Editor edit = fg7.e1().edit();
            edit.putBoolean("noiseSupression", wja.E0);
            edit.apply();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setNoiseSupressionEnabled(wja.E0);
            }
        } else if (i == 10 && (sharedInstance = VoIPService.getSharedInstance()) != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            m00.s(null, 2131743141, arrayList, 2131232438, arrayList2);
            arrayList3.add(0);
            if (sharedInstance.hasEarpiece()) {
                if (sharedInstance.isHeadsetPlugged()) {
                    i3 = 2131743143;
                } else {
                    i3 = 2131743142;
                }
                arrayList.add(ue6.M0(i3, null));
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
                    str2 = ue6.M0(2131743145, null);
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
            yx0 yx0Var = new yx0(1, (atb) null, (Context) this.a, false);
            yx0Var.G();
            yx0Var.O = ue6.M0(2131742885, null);
            yx0Var.P = true;
            nh nhVar = new nh((Object) this, arrayList3, (byte) 6);
            yx0Var.L = charSequenceArr;
            yx0Var.M = iArr;
            yx0Var.K = nhVar;
            int i10 = etb.bh;
            yx0Var.o0(etb.w0(null, i10, false));
            yx0Var.H(etb.w0(null, i10, false));
            if (sharedInstance.getCurrentAudioRoute() == 1) {
                i2 = 0;
            } else if (sharedInstance.getCurrentAudioRoute() == 0) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            yx0Var.show();
            int w02 = etb.w0(null, etb.eh, false);
            qx0 qx0Var = yx0Var.k0;
            if (qx0Var != null) {
                qx0Var.setTextColor(w02);
            }
            int i11 = 0;
            while (true) {
                ArrayList arrayList4 = yx0Var.v0;
                if (i11 < arrayList4.size()) {
                    sx0 sx0Var = (sx0) arrayList4.get(i11);
                    if (i11 == i2) {
                        w0 = etb.w0(null, etb.gh, false);
                        sx0Var.f = true;
                    } else {
                        w0 = etb.w0(null, etb.eh, false);
                    }
                    sx0Var.setTextColor(w0);
                    sx0Var.setIconColor(w0);
                    int i12 = etb.Yg;
                    rf0 f0 = etb.f0(yn2.o(etb.w0(null, i12, false), 12), 2, -1);
                    ytb g = cub.g(i12, 12);
                    sx0Var.setBackground(f0);
                    cub.j(sx0Var, f0, null, g, null);
                    i11++;
                } else {
                    return;
                }
            }
        }
    }
}
