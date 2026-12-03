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
public final class gc5 extends d6 {
    public final LaunchActivity a;
    public final fd5 b;

    public gc5(fd5 fd5Var, LaunchActivity launchActivity) {
        this.b = fd5Var;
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
        fd5 fd5Var = this.b;
        a8 a8Var = fd5Var.e3;
        if (i == -1) {
            fd5Var.onBackPressed();
        } else if (i == 1) {
            fd5Var.P2.b.join_muted = false;
            fd5Var.x1();
        } else if (i == 2) {
            fd5Var.P2.b.join_muted = true;
            fd5Var.x1();
        } else if (i == 3) {
            fd5Var.V0(false);
        } else if (i == 12) {
            fd5Var.q1(true);
        } else if (i == 13) {
            fd5Var.q1(false);
        } else if (i == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fd5Var.getContext());
            boolean W = oe2.W(fd5Var.O2);
            qd qdVar = alertDialog$Builder.a;
            if (W) {
                qdVar.S = qf6.M0(2131743118, null);
                qdVar.U = qf6.M0(2131743119, null);
            } else {
                qdVar.S = qf6.M0(2131743017, null);
                qdVar.U = qf6.M0(2131743018, null);
            }
            qdVar.J = wtb.gh;
            alertDialog$Builder.j(qf6.M0(2131743019, null), new zb5(this));
            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
            qdVar.j(wtb.w0(null, wtb.lh, false));
            qdVar.show();
            TextView textView = (TextView) qdVar.c(-1);
            if (textView != null) {
                uub.X(textView, wtb.mh, null);
            }
            qdVar.o(wtb.w0(null, wtb.Yg, false));
        } else if (i == 9) {
            fd5Var.Z2.callOnClick();
        } else if (i == 5) {
            me2 me2Var = fd5Var.P2;
            if (me2Var.w) {
                boolean z = me2Var.b.record_video_active;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(fd5Var.getContext());
                int i6 = wtb.gh;
                qd qdVar2 = alertDialog$Builder2.a;
                qdVar2.J = i6;
                qdVar2.S = qf6.M0(2131742957, null);
                if (oe2.W(fd5Var.O2)) {
                    qdVar2.U = qf6.M0(2131743090, null);
                } else {
                    qdVar2.U = qf6.M0(2131742958, null);
                }
                alertDialog$Builder2.j(qf6.M0(2131744482, null), new s51((byte) 7, this, z));
                alertDialog$Builder2.g(qf6.M0(2131752562, null), null);
                qdVar2.j(wtb.w0(null, wtb.lh, false));
                qdVar2.show();
                qdVar2.o(wtb.w0(null, wtb.eh, false));
                return;
            }
            bc5 bc5Var = new bc5(this, fd5Var.getContext(), fd5Var.O2, fd5Var.u4);
            if (fd5Var.d1()) {
                bc5Var.z0(2);
            } else {
                bc5Var.show();
            }
        } else if (i == 7) {
            fd5Var.a2 = true;
            fd5Var.l3.setVisibility(0);
            fd5Var.m3.setVisibility(0);
            fd5Var.a3.setVisibility(8);
            fd5Var.o3.setVisibility(8);
            fd5Var.p3.setVisibility(8);
            fd5Var.n3.setVisibility(8);
            fd5Var.i3.setVisibility(8);
            fd5Var.b3.setVisibility(8);
            fd5Var.j3.setVisibility(8);
            fd5Var.k3.setVisibility(8);
            fd5Var.Z1.setVisibility(8);
            fd5Var.c3.setVisibility(8);
            fd5Var.d3.setVisibility(8);
            a8Var.setVisibility(8);
            r7 r7Var = fd5Var.X2;
            m8 m8Var = r7Var.d;
            if (m8Var != null && m8Var.isShowing()) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = r7Var.b;
                Point point = pl.q;
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(op8.f(40.0f, point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                r7Var.W(true, true);
            }
        } else if (i == 6) {
            fd5Var.m2 = false;
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(fd5Var.getContext());
            editTextBoldCursor.setBackgroundDrawable(wtb.T(fd5Var.getContext()));
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(fd5Var.getContext());
            int i7 = wtb.gh;
            qd qdVar3 = alertDialog$Builder3.a;
            qdVar3.J = i7;
            if (oe2.W(fd5Var.O2)) {
                qdVar3.S = qf6.M0(2131743089, null);
            } else {
                qdVar3.S = qf6.M0(2131742956, null);
            }
            qdVar3.z0 = false;
            alertDialog$Builder3.g(qf6.M0(2131752562, null), new wg4(editTextBoldCursor, (byte) 1));
            LinearLayout linearLayout = new LinearLayout(fd5Var.getContext());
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
            TLRPC.Chat chat = fd5Var.O2;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
            editTextBoldCursor.setHint(str);
            uub.D(editTextBoldCursor, wtb.fh, null);
            uub.l(editTextBoldCursor, 30, i8, null);
            editTextBoldCursor.setCursorSize(pl.M(20.0f));
            editTextBoldCursor.setCursorWidth(1.5f);
            editTextBoldCursor.setPadding(0, pl.M(4.0f), 0, 0);
            linearLayout.addView(editTextBoldCursor, sye.t(-1, 36, 51, 24, 6, 24, 0));
            editTextBoldCursor.setOnEditorActionListener(new xg4(alertDialog$Builder3, (byte) 1));
            editTextBoldCursor.addTextChangedListener(new ah4(editTextBoldCursor, (byte) 1));
            if (!TextUtils.isEmpty(fd5Var.P2.b.title)) {
                editTextBoldCursor.setText(fd5Var.P2.b.title);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            alertDialog$Builder3.j(qf6.M0(2131745659, null), new cw2(this, editTextBoldCursor, alertDialog$Builder3, false, (byte) 14));
            qdVar3.j(wtb.w0(null, wtb.Wg, false));
            qdVar3.setOnShowListener(new ac5(this, qdVar3, editTextBoldCursor, (byte) 0));
            qdVar3.setOnDismissListener(new zg4(editTextBoldCursor, (byte) 1));
            qdVar3.show();
            qdVar3.o(wtb.w0(null, i8, false));
            editTextBoldCursor.requestFocus();
        } else if (i == 8) {
            zz5.z0(fd5Var.getContext(), -fd5Var.U0(), fd5Var.j1, null, 2, fd5Var.q2, new zb5(this));
        } else if (i == 14) {
            ah7.e1().edit().putBoolean("asr_live_captions", !uc6.a()).apply();
            boolean a = uc6.a();
            fd5Var.f3.a(a, true);
            if (a) {
                i5 = 2131744949;
            } else {
                i5 = 2131744950;
            }
            a8Var.setSubtext(qf6.M0(i5, null));
            fd5Var.B1();
        } else if (i == 11) {
            mka.D0 = !mka.D0;
            SharedPreferences.Editor edit = ah7.e1().edit();
            edit.putBoolean("noiseSupression", mka.D0);
            edit.apply();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setNoiseSupressionEnabled(mka.D0);
            }
        } else if (i == 10 && (sharedInstance = VoIPService.getSharedInstance()) != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            a10.s(null, 2131743135, arrayList, 2131232438, arrayList2);
            arrayList3.add(0);
            if (sharedInstance.hasEarpiece()) {
                if (sharedInstance.isHeadsetPlugged()) {
                    i3 = 2131743137;
                } else {
                    i3 = 2131743136;
                }
                arrayList.add(qf6.M0(i3, null));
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
                    str2 = qf6.M0(2131743139, null);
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
            ly0 ly0Var = new ly0(1, (stb) null, (Context) this.a, false);
            ly0Var.F();
            ly0Var.O = qf6.M0(2131742879, null);
            ly0Var.P = true;
            wh whVar = new wh((Object) this, arrayList3, (byte) 6);
            ly0Var.L = charSequenceArr;
            ly0Var.M = iArr;
            ly0Var.K = whVar;
            int i10 = wtb.bh;
            ly0Var.o0(wtb.w0(null, i10, false));
            ly0Var.H(wtb.w0(null, i10, false));
            if (sharedInstance.getCurrentAudioRoute() == 1) {
                i2 = 0;
            } else if (sharedInstance.getCurrentAudioRoute() == 0) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            ly0Var.show();
            int w02 = wtb.w0(null, wtb.eh, false);
            dy0 dy0Var = ly0Var.k0;
            if (dy0Var != null) {
                dy0Var.setTextColor(w02);
            }
            int i11 = 0;
            while (true) {
                ArrayList arrayList4 = ly0Var.v0;
                if (i11 < arrayList4.size()) {
                    fy0 fy0Var = (fy0) arrayList4.get(i11);
                    if (i11 == i2) {
                        w0 = wtb.w0(null, wtb.gh, false);
                        fy0Var.f = true;
                    } else {
                        w0 = wtb.w0(null, wtb.eh, false);
                    }
                    fy0Var.setTextColor(w0);
                    fy0Var.setIconColor(w0);
                    int i12 = wtb.Yg;
                    fg0 f0 = wtb.f0(mo2.o(wtb.w0(null, i12, false), 12), 2, -1);
                    qub g = uub.g(i12, 12);
                    fy0Var.setBackground(f0);
                    uub.j(fy0Var, f0, null, g, null);
                    i11++;
                } else {
                    return;
                }
            }
        }
    }
}
