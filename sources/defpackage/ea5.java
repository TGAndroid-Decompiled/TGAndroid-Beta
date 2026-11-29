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
public final class ea5 extends d6 {
    public final LaunchActivity a;
    public final db5 b;

    public ea5(db5 db5Var, LaunchActivity launchActivity) {
        this.b = db5Var;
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
        db5 db5Var = this.b;
        a8 a8Var = db5Var.i3;
        if (i == -1) {
            db5Var.onBackPressed();
        } else if (i == 1) {
            db5Var.T2.b.join_muted = false;
            db5Var.D1();
        } else if (i == 2) {
            db5Var.T2.b.join_muted = true;
            db5Var.D1();
        } else if (i == 3) {
            db5Var.b1(false);
        } else if (i == 12) {
            db5Var.w1(true);
        } else if (i == 13) {
            db5Var.w1(false);
        } else if (i == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(db5Var.getContext());
            boolean W = de2.W(db5Var.S2);
            ie ieVar = alertDialog$Builder.a;
            if (W) {
                ieVar.S = nd6.M0(2131743102, null);
                ieVar.U = nd6.M0(2131743103, null);
            } else {
                ieVar.S = nd6.M0(2131743001, null);
                ieVar.U = nd6.M0(2131743002, null);
            }
            ieVar.J = brb.gh;
            alertDialog$Builder.j(nd6.M0(2131743003, null), new x95(this));
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            ieVar.j(brb.w0(null, brb.lh, false));
            ieVar.show();
            TextView textView = (TextView) ieVar.c(-1);
            if (textView != null) {
                asb.X(textView, brb.mh, null);
            }
            ieVar.o(brb.w0(null, brb.Yg, false));
        } else if (i == 9) {
            db5Var.d3.callOnClick();
        } else if (i == 5) {
            be2 be2Var = db5Var.T2;
            if (be2Var.w) {
                boolean z = be2Var.b.record_video_active;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(db5Var.getContext());
                int i6 = brb.gh;
                ie ieVar2 = alertDialog$Builder2.a;
                ieVar2.J = i6;
                ieVar2.S = nd6.M0(2131742941, null);
                if (de2.W(db5Var.S2)) {
                    ieVar2.U = nd6.M0(2131743074, null);
                } else {
                    ieVar2.U = nd6.M0(2131742942, null);
                }
                alertDialog$Builder2.j(nd6.M0(2131744466, null), new t51((byte) 7, this, z));
                alertDialog$Builder2.g(nd6.M0(2131752538, null), null);
                ieVar2.j(brb.w0(null, brb.lh, false));
                ieVar2.show();
                ieVar2.o(brb.w0(null, brb.eh, false));
                return;
            }
            z95 z95Var = new z95(this, db5Var.getContext(), db5Var.S2, db5Var.y4);
            if (db5Var.j1()) {
                z95Var.F0(2);
            } else {
                z95Var.show();
            }
        } else if (i == 7) {
            db5Var.e2 = true;
            db5Var.p3.setVisibility(0);
            db5Var.q3.setVisibility(0);
            db5Var.e3.setVisibility(8);
            db5Var.s3.setVisibility(8);
            db5Var.t3.setVisibility(8);
            db5Var.r3.setVisibility(8);
            db5Var.m3.setVisibility(8);
            db5Var.f3.setVisibility(8);
            db5Var.n3.setVisibility(8);
            db5Var.o3.setVisibility(8);
            db5Var.d2.setVisibility(8);
            db5Var.g3.setVisibility(8);
            db5Var.h3.setVisibility(8);
            a8Var.setVisibility(8);
            r7 r7Var = db5Var.b3;
            m8 m8Var = r7Var.d;
            if (m8Var != null && m8Var.isShowing()) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = r7Var.b;
                Point point = hm.q;
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(um8.f(40.0f, point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                r7Var.W(true, true);
            }
        } else if (i == 6) {
            db5Var.q2 = false;
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(db5Var.getContext());
            editTextBoldCursor.setBackgroundDrawable(brb.T(db5Var.getContext()));
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(db5Var.getContext());
            int i7 = brb.gh;
            ie ieVar3 = alertDialog$Builder3.a;
            ieVar3.J = i7;
            if (de2.W(db5Var.S2)) {
                ieVar3.S = nd6.M0(2131743073, null);
            } else {
                ieVar3.S = nd6.M0(2131742940, null);
            }
            ieVar3.z0 = false;
            alertDialog$Builder3.g(nd6.M0(2131752538, null), new gf4(editTextBoldCursor, (byte) 1));
            LinearLayout linearLayout = new LinearLayout(db5Var.getContext());
            linearLayout.setOrientation(1);
            alertDialog$Builder3.n(linearLayout);
            editTextBoldCursor.setTextSize(1, 16.0f);
            int i8 = brb.eh;
            asb.X(editTextBoldCursor, i8, null);
            editTextBoldCursor.setMaxLines(1);
            editTextBoldCursor.setLines(1);
            editTextBoldCursor.setInputType(16385);
            editTextBoldCursor.setGravity(51);
            editTextBoldCursor.setSingleLine(true);
            editTextBoldCursor.setImeOptions(6);
            TLRPC.Chat chat = db5Var.S2;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
            editTextBoldCursor.setHint(str);
            asb.D(editTextBoldCursor, brb.fh, null);
            asb.l(editTextBoldCursor, 30, i8, null);
            editTextBoldCursor.setCursorSize(hm.L(20.0f));
            editTextBoldCursor.setCursorWidth(1.5f);
            editTextBoldCursor.setPadding(0, hm.L(4.0f), 0, 0);
            linearLayout.addView(editTextBoldCursor, dve.t(-1, 36, 51, 24, 6, 24, 0));
            editTextBoldCursor.setOnEditorActionListener(new hf4(alertDialog$Builder3, (byte) 1));
            editTextBoldCursor.addTextChangedListener(new kf4(editTextBoldCursor, (byte) 1));
            if (!TextUtils.isEmpty(db5Var.T2.b.title)) {
                editTextBoldCursor.setText(db5Var.T2.b.title);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            alertDialog$Builder3.j(nd6.M0(2131745642, null), new kv2(this, editTextBoldCursor, alertDialog$Builder3, false, (byte) 14));
            ieVar3.j(brb.w0(null, brb.Wg, false));
            ieVar3.setOnShowListener(new y95(this, ieVar3, editTextBoldCursor, (byte) 0));
            ieVar3.setOnDismissListener(new jf4(editTextBoldCursor, (byte) 1));
            ieVar3.show();
            ieVar3.o(brb.w0(null, i8, false));
            editTextBoldCursor.requestFocus();
        } else if (i == 8) {
            xx5.F0(db5Var.getContext(), -db5Var.a1(), db5Var.n1, null, 2, db5Var.u2, new x95(this));
        } else if (i == 14) {
            ye7.f1().edit().putBoolean("asr_live_captions", !sa6.a()).apply();
            boolean a = sa6.a();
            db5Var.j3.a(a, true);
            if (a) {
                i5 = 2131744932;
            } else {
                i5 = 2131744933;
            }
            a8Var.setSubtext(nd6.M0(i5, null));
            db5Var.H1();
        } else if (i == 11) {
            rha.E0 = !rha.E0;
            SharedPreferences.Editor edit = ye7.f1().edit();
            edit.putBoolean("noiseSupression", rha.E0);
            edit.apply();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setNoiseSupressionEnabled(rha.E0);
            }
        } else if (i == 10 && (sharedInstance = VoIPService.getSharedInstance()) != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            b10.s(null, 2131743119, arrayList, 2131232436, arrayList2);
            arrayList3.add(0);
            if (sharedInstance.hasEarpiece()) {
                if (sharedInstance.isHeadsetPlugged()) {
                    i3 = 2131743121;
                } else {
                    i3 = 2131743120;
                }
                arrayList.add(nd6.M0(i3, null));
                if (sharedInstance.isHeadsetPlugged()) {
                    i4 = 2131232432;
                } else {
                    i4 = 2131232434;
                }
                arrayList2.add(Integer.valueOf(i4));
                arrayList3.add(1);
            }
            if (sharedInstance.isBluetoothHeadsetConnected()) {
                String str2 = sharedInstance.currentBluetoothDeviceName;
                if (str2 == null) {
                    str2 = nd6.M0(2131743123, null);
                }
                arrayList.add(str2);
                arrayList2.add(2131232431);
                arrayList3.add(2);
            }
            int size = arrayList.size();
            CharSequence[] charSequenceArr = new CharSequence[size];
            int[] iArr = new int[size];
            for (int i9 = 0; i9 < size; i9++) {
                charSequenceArr[i9] = (CharSequence) arrayList.get(i9);
                iArr[i9] = ((Integer) arrayList2.get(i9)).intValue();
            }
            my0 my0Var = new my0(1, (wqb) null, (Context) this.a, false);
            my0Var.J();
            my0Var.P = nd6.M0(2131742863, null);
            my0Var.Q = true;
            oi oiVar = new oi((Object) this, arrayList3, (byte) 6);
            my0Var.M = charSequenceArr;
            my0Var.N = iArr;
            my0Var.L = oiVar;
            int i10 = brb.bh;
            my0Var.t0(brb.w0(null, i10, false));
            my0Var.K(brb.w0(null, i10, false));
            if (sharedInstance.getCurrentAudioRoute() == 1) {
                i2 = 0;
            } else if (sharedInstance.getCurrentAudioRoute() == 0) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            my0Var.show();
            int w02 = brb.w0(null, brb.eh, false);
            ey0 ey0Var = my0Var.m0;
            if (ey0Var != null) {
                ey0Var.setTextColor(w02);
            }
            int i11 = 0;
            while (true) {
                ArrayList arrayList4 = my0Var.x0;
                if (i11 < arrayList4.size()) {
                    gy0 gy0Var = (gy0) arrayList4.get(i11);
                    if (i11 == i2) {
                        w0 = brb.w0(null, brb.gh, false);
                        gy0Var.f = true;
                    } else {
                        w0 = brb.w0(null, brb.eh, false);
                    }
                    gy0Var.setTextColor(w0);
                    gy0Var.setIconColor(w0);
                    int i12 = brb.Yg;
                    hg0 f0 = brb.f0(co2.p(brb.w0(null, i12, false), 12), 2, -1);
                    wrb g = asb.g(i12, 12);
                    gy0Var.setBackground(f0);
                    asb.j(gy0Var, f0, null, g, null);
                    i11++;
                } else {
                    return;
                }
            }
        }
    }
}
