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
public final class kf5 extends d6 {
    public final LaunchActivity a;
    public final jg5 b;

    public kf5(jg5 jg5Var, LaunchActivity launchActivity) {
        this.b = jg5Var;
        this.a = launchActivity;
    }

    @Override
    public final void b(int i) {
        VoIPService sharedInstance;
        int i2;
        int v0;
        int i3;
        int i4;
        int i5;
        String str;
        jg5 jg5Var = this.b;
        c8 c8Var = jg5Var.e3;
        if (i == -1) {
            jg5Var.onBackPressed();
        } else if (i == 1) {
            jg5Var.P2.b.join_muted = false;
            jg5Var.y1();
        } else if (i == 2) {
            jg5Var.P2.b.join_muted = true;
            jg5Var.y1();
        } else if (i == 3) {
            jg5Var.W0(false);
        } else if (i == 12) {
            jg5Var.r1(true);
        } else if (i == 13) {
            jg5Var.r1(false);
        } else if (i == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(jg5Var.getContext());
            boolean W = bf2.W(jg5Var.O2);
            de deVar = alertDialog$Builder.a;
            if (W) {
                deVar.S = wi6.M0(2131742955, null);
                deVar.U = wi6.M0(2131742956, null);
            } else {
                deVar.S = wi6.M0(2131742854, null);
                deVar.U = wi6.M0(2131742855, null);
            }
            deVar.J = p0c.Yg;
            alertDialog$Builder.j(wi6.M0(2131742856, null), new cf5(this));
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
            deVar.k(p0c.v0(null, p0c.dh, false));
            deVar.show();
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                r1c.X(textView, p0c.eh, null);
            }
            deVar.p(p0c.v0(null, p0c.Qg, false));
        } else if (i == 9) {
            jg5Var.Z2.callOnClick();
        } else if (i == 5) {
            ze2 ze2Var = jg5Var.P2;
            if (ze2Var.w) {
                boolean z = ze2Var.b.record_video_active;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(jg5Var.getContext());
                int i6 = p0c.Yg;
                de deVar2 = alertDialog$Builder2.a;
                deVar2.J = i6;
                deVar2.S = wi6.M0(2131742794, null);
                if (bf2.W(jg5Var.O2)) {
                    deVar2.U = wi6.M0(2131742927, null);
                } else {
                    deVar2.U = wi6.M0(2131742795, null);
                }
                alertDialog$Builder2.j(wi6.M0(2131744322, null), new z51((byte) 7, this, z));
                alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
                deVar2.k(p0c.v0(null, p0c.dh, false));
                deVar2.show();
                deVar2.p(p0c.v0(null, p0c.Wg, false));
                return;
            }
            ff5 ff5Var = new ff5(this, jg5Var.getContext(), jg5Var.O2, jg5Var.u4);
            if (jg5Var.e1()) {
                ff5Var.A0(2);
            } else {
                ff5Var.show();
            }
        } else if (i == 7) {
            jg5Var.a2 = true;
            jg5Var.l3.setVisibility(0);
            jg5Var.m3.setVisibility(0);
            jg5Var.a3.setVisibility(8);
            jg5Var.o3.setVisibility(8);
            jg5Var.p3.setVisibility(8);
            jg5Var.n3.setVisibility(8);
            jg5Var.i3.setVisibility(8);
            jg5Var.b3.setVisibility(8);
            jg5Var.j3.setVisibility(8);
            jg5Var.k3.setVisibility(8);
            jg5Var.Z1.setVisibility(8);
            jg5Var.c3.setVisibility(8);
            jg5Var.d3.setVisibility(8);
            c8Var.setVisibility(8);
            t7 t7Var = jg5Var.X2;
            o8 o8Var = t7Var.d;
            if (o8Var != null && o8Var.isShowing()) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = t7Var.b;
                Point point = bm.q;
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(vu8.g(40.0f, point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                t7Var.W(true, true);
            }
        } else if (i == 6) {
            jg5Var.m2 = false;
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(jg5Var.getContext());
            editTextBoldCursor.setBackgroundDrawable(p0c.R(jg5Var.getContext()));
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(jg5Var.getContext());
            int i7 = p0c.Yg;
            de deVar3 = alertDialog$Builder3.a;
            deVar3.J = i7;
            if (bf2.W(jg5Var.O2)) {
                deVar3.S = wi6.M0(2131742926, null);
            } else {
                deVar3.S = wi6.M0(2131742793, null);
            }
            deVar3.y0 = false;
            alertDialog$Builder3.g(wi6.M0(2131752564, null), new ai4(editTextBoldCursor, (byte) 1));
            LinearLayout linearLayout = new LinearLayout(jg5Var.getContext());
            linearLayout.setOrientation(1);
            alertDialog$Builder3.n(linearLayout);
            editTextBoldCursor.setTextSize(1, 16.0f);
            int i8 = p0c.Wg;
            r1c.X(editTextBoldCursor, i8, null);
            editTextBoldCursor.setMaxLines(1);
            editTextBoldCursor.setLines(1);
            editTextBoldCursor.setInputType(16385);
            editTextBoldCursor.setGravity(51);
            editTextBoldCursor.setSingleLine(true);
            editTextBoldCursor.setImeOptions(6);
            TLRPC.Chat chat = jg5Var.O2;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
            editTextBoldCursor.setHint(str);
            r1c.D(editTextBoldCursor, p0c.Xg, null);
            r1c.l(editTextBoldCursor, 30, i8, null);
            editTextBoldCursor.setCursorSize(bm.M(20.0f));
            editTextBoldCursor.setCursorWidth(1.5f);
            editTextBoldCursor.setPadding(0, bm.M(4.0f), 0, 0);
            linearLayout.addView(editTextBoldCursor, o6f.t(-1, 36, 51, 24, 6, 24, 0));
            editTextBoldCursor.setOnEditorActionListener(new bi4(alertDialog$Builder3, (byte) 1));
            editTextBoldCursor.addTextChangedListener(new ei4(editTextBoldCursor, (byte) 1));
            if (!TextUtils.isEmpty(jg5Var.P2.b.title)) {
                editTextBoldCursor.setText(jg5Var.P2.b.title);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            alertDialog$Builder3.j(wi6.M0(2131745536, null), new tw2(this, editTextBoldCursor, alertDialog$Builder3, false, (byte) 14));
            deVar3.k(p0c.v0(null, p0c.Og, false));
            deVar3.setOnShowListener(new df5(this, deVar3, editTextBoldCursor, (byte) 0));
            deVar3.setOnDismissListener(new di4(editTextBoldCursor, (byte) 1));
            deVar3.show();
            deVar3.p(p0c.v0(null, i8, false));
            editTextBoldCursor.requestFocus();
        } else if (i == 8) {
            b36.A0(jg5Var.getContext(), -jg5Var.V0(), jg5Var.j1, null, 2, jg5Var.q2, new cf5(this));
        } else if (i == 14) {
            pk7.e1().edit().putBoolean("asr_live_captions", !zf6.a()).apply();
            boolean a = zf6.a();
            jg5Var.f3.a(a, true);
            if (a) {
                i5 = 2131744791;
            } else {
                i5 = 2131744792;
            }
            c8Var.setSubtext(wi6.M0(i5, null));
            jg5Var.C1();
        } else if (i == 11) {
            hqa.F0 = !hqa.F0;
            SharedPreferences.Editor edit = pk7.e1().edit();
            edit.putBoolean("noiseSupression", hqa.F0);
            edit.apply();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setNoiseSupressionEnabled(hqa.F0);
            }
        } else if (i == 10 && (sharedInstance = VoIPService.getSharedInstance()) != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            o40.t(null, 2131742972, arrayList, 2131232444, arrayList2);
            arrayList3.add(0);
            if (sharedInstance.hasEarpiece()) {
                if (sharedInstance.isHeadsetPlugged()) {
                    i3 = 2131742974;
                } else {
                    i3 = 2131742973;
                }
                arrayList.add(wi6.M0(i3, null));
                if (sharedInstance.isHeadsetPlugged()) {
                    i4 = 2131232440;
                } else {
                    i4 = 2131232442;
                }
                arrayList2.add(Integer.valueOf(i4));
                arrayList3.add(1);
            }
            if (sharedInstance.isBluetoothHeadsetConnected()) {
                String str2 = sharedInstance.currentBluetoothDeviceName;
                if (str2 == null) {
                    str2 = wi6.M0(2131742976, null);
                }
                arrayList.add(str2);
                arrayList2.add(2131232439);
                arrayList3.add(2);
            }
            int size = arrayList.size();
            CharSequence[] charSequenceArr = new CharSequence[size];
            int[] iArr = new int[size];
            for (int i9 = 0; i9 < size; i9++) {
                charSequenceArr[i9] = (CharSequence) arrayList.get(i9);
                iArr[i9] = ((Integer) arrayList2.get(i9)).intValue();
            }
            ry0 ry0Var = new ry0(1, (k0c) null, (Context) this.a, false);
            ry0Var.F();
            ry0Var.O = wi6.M0(2131742716, null);
            ry0Var.P = true;
            ii iiVar = new ii((Object) this, arrayList3, (byte) 6);
            ry0Var.L = charSequenceArr;
            ry0Var.M = iArr;
            ry0Var.K = iiVar;
            int i10 = p0c.Tg;
            ry0Var.p0(p0c.v0(null, i10, false));
            ry0Var.G(p0c.v0(null, i10, false));
            if (sharedInstance.getCurrentAudioRoute() == 1) {
                i2 = 0;
            } else if (sharedInstance.getCurrentAudioRoute() == 0) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            ry0Var.show();
            int v02 = p0c.v0(null, p0c.Wg, false);
            jy0 jy0Var = ry0Var.k0;
            if (jy0Var != null) {
                jy0Var.setTextColor(v02);
            }
            int i11 = 0;
            while (true) {
                ArrayList arrayList4 = ry0Var.v0;
                if (i11 < arrayList4.size()) {
                    ly0 ly0Var = (ly0) arrayList4.get(i11);
                    if (i11 == i2) {
                        v0 = p0c.v0(null, p0c.Yg, false);
                        ly0Var.f = true;
                    } else {
                        v0 = p0c.v0(null, p0c.Wg, false);
                    }
                    ly0Var.setTextColor(v0);
                    ly0Var.setIconColor(v0);
                    int i12 = p0c.Qg;
                    tx9 d0 = p0c.d0(fp2.p(p0c.v0(null, i12, false), 12), 2, -1);
                    n1c g = r1c.g(i12, 12);
                    ly0Var.setBackground(d0);
                    r1c.j(ly0Var, d0, null, g, null);
                    i11++;
                } else {
                    return;
                }
            }
        }
    }
}
