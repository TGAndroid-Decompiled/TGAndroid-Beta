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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
public final class tf5 extends c6 {
    public final LaunchActivity a;
    public final og5 b;

    public tf5(og5 og5Var, LaunchActivity launchActivity) {
        this.b = og5Var;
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
        og5 og5Var = this.b;
        a8 a8Var = og5Var.h3;
        if (i == -1) {
            og5Var.onBackPressed();
        } else if (i == 1) {
            og5Var.S2.b.join_muted = false;
            og5Var.y1();
        } else if (i == 2) {
            og5Var.S2.b.join_muted = true;
            og5Var.y1();
        } else if (i == 3) {
            og5Var.W0(false);
        } else if (i == 12) {
            og5Var.r1(true);
        } else if (i == 13) {
            og5Var.r1(false);
        } else if (i == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(og5Var.getContext());
            boolean W = qe2.W(og5Var.R2);
            ze zeVar = alertDialog$Builder.a;
            if (W) {
                zeVar.V = fj6.M0(2131742892, null);
                zeVar.X = fj6.M0(2131742893, null);
            } else {
                zeVar.V = fj6.M0(2131742791, null);
                zeVar.X = fj6.M0(2131742792, null);
            }
            zeVar.M = yle.Yg;
            alertDialog$Builder.j(fj6.M0(2131742793, null), new nf5(this));
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
            zeVar.k(yle.v0(null, yle.dh, false));
            zeVar.show();
            TextView textView = (TextView) zeVar.d(-1);
            if (textView != null) {
                ane.X(textView, yle.eh, null);
            }
            zeVar.p(yle.v0(null, yle.Qg, false));
        } else if (i == 9) {
            og5Var.c3.callOnClick();
        } else if (i == 5) {
            oe2 oe2Var = og5Var.S2;
            if (oe2Var.w) {
                boolean z = oe2Var.b.record_video_active;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(og5Var.getContext());
                int i6 = yle.Yg;
                ze zeVar2 = alertDialog$Builder2.a;
                zeVar2.M = i6;
                zeVar2.V = fj6.M0(2131742731, null);
                if (qe2.W(og5Var.R2)) {
                    zeVar2.X = fj6.M0(2131742864, null);
                } else {
                    zeVar2.X = fj6.M0(2131742732, null);
                }
                alertDialog$Builder2.j(fj6.M0(2131744261, null), new k61(this, z, (byte) 7));
                alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                zeVar2.k(yle.v0(null, yle.dh, false));
                zeVar2.show();
                zeVar2.p(yle.v0(null, yle.Wg, false));
                return;
            }
            pf5 pf5Var = new pf5(this, og5Var.getContext(), og5Var.R2, og5Var.x4);
            if (og5Var.e1()) {
                pf5Var.z0(2);
            } else {
                pf5Var.show();
            }
        } else if (i == 7) {
            og5Var.d2 = true;
            og5Var.o3.setVisibility(0);
            og5Var.p3.setVisibility(0);
            og5Var.d3.setVisibility(8);
            og5Var.r3.setVisibility(8);
            og5Var.s3.setVisibility(8);
            og5Var.q3.setVisibility(8);
            og5Var.l3.setVisibility(8);
            og5Var.e3.setVisibility(8);
            og5Var.m3.setVisibility(8);
            og5Var.n3.setVisibility(8);
            og5Var.c2.setVisibility(8);
            og5Var.f3.setVisibility(8);
            og5Var.g3.setVisibility(8);
            a8Var.setVisibility(8);
            r7 r7Var = og5Var.a3;
            m8 m8Var = r7Var.d;
            if (m8Var != null && m8Var.isShowing()) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = r7Var.b;
                Point point = nm.q;
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(nu8.g(40.0f, point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                r7Var.X(true, true);
            }
        } else if (i == 6) {
            og5Var.p2 = false;
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(og5Var.getContext());
            editTextBoldCursor.setBackgroundDrawable(yle.R(og5Var.getContext()));
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(og5Var.getContext());
            int i7 = yle.Yg;
            ze zeVar3 = alertDialog$Builder3.a;
            zeVar3.M = i7;
            if (qe2.W(og5Var.R2)) {
                zeVar3.V = fj6.M0(2131742863, null);
            } else {
                zeVar3.V = fj6.M0(2131742730, null);
            }
            zeVar3.B0 = false;
            alertDialog$Builder3.g(fj6.M0(2131752532, null), new yi4(editTextBoldCursor, (byte) 1));
            LinearLayout linearLayout = new LinearLayout(og5Var.getContext());
            linearLayout.setOrientation(1);
            alertDialog$Builder3.n(linearLayout);
            editTextBoldCursor.setTextSize(1, 16.0f);
            int i8 = yle.Wg;
            ane.X(editTextBoldCursor, i8, null);
            editTextBoldCursor.setMaxLines(1);
            editTextBoldCursor.setLines(1);
            editTextBoldCursor.setInputType(16385);
            editTextBoldCursor.setGravity(51);
            editTextBoldCursor.setSingleLine(true);
            editTextBoldCursor.setImeOptions(6);
            bxb bxbVar = og5Var.R2;
            if (bxbVar != null) {
                str = bxbVar.title;
            } else {
                str = "";
            }
            editTextBoldCursor.setHint(str);
            ane.D(editTextBoldCursor, yle.Xg, null);
            ane.l(editTextBoldCursor, 30, i8, null);
            editTextBoldCursor.setCursorSize(nm.M(20.0f));
            editTextBoldCursor.setCursorWidth(1.5f);
            editTextBoldCursor.setPadding(0, nm.M(4.0f), 0, 0);
            linearLayout.addView(editTextBoldCursor, euh.t(-1, 36, 51, 24, 6, 24, 0));
            editTextBoldCursor.setOnEditorActionListener(new zi4(alertDialog$Builder3, (byte) 1));
            editTextBoldCursor.addTextChangedListener(new cj4(editTextBoldCursor, (byte) 1));
            if (!TextUtils.isEmpty(og5Var.S2.b.title)) {
                editTextBoldCursor.setText(og5Var.S2.b.title);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            alertDialog$Builder3.j(fj6.M0(2131745475, null), new fw2(this, editTextBoldCursor, alertDialog$Builder3, false, (byte) 14));
            zeVar3.k(yle.v0(null, yle.Og, false));
            zeVar3.setOnShowListener(new of5(this, zeVar3, editTextBoldCursor, (byte) 0));
            zeVar3.setOnDismissListener(new bj4(editTextBoldCursor, (byte) 1));
            zeVar3.show();
            zeVar3.p(yle.v0(null, i8, false));
            editTextBoldCursor.requestFocus();
        } else if (i == 8) {
            z26.A0(og5Var.getContext(), -og5Var.V0(), og5Var.m1, null, 2, og5Var.t2, new nf5(this));
        } else if (i == 14) {
            mk7.g1().edit().putBoolean("asr_live_captions", !sf6.a()).apply();
            boolean a = sf6.a();
            og5Var.i3.a(a, true);
            if (a) {
                i5 = 2131744730;
            } else {
                i5 = 2131744731;
            }
            a8Var.setSubtext(fj6.M0(i5, null));
            og5Var.C1();
        } else if (i == 11) {
            apa.E0 = !apa.E0;
            SharedPreferences.Editor edit = mk7.g1().edit();
            edit.putBoolean("noiseSupression", apa.E0);
            edit.apply();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setNoiseSupressionEnabled(apa.E0);
            }
        } else if (i == 10 && (sharedInstance = VoIPService.getSharedInstance()) != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            h50.t(null, 2131742909, arrayList, 2131232445, arrayList2);
            arrayList3.add(0);
            if (sharedInstance.hasEarpiece()) {
                if (sharedInstance.isHeadsetPlugged()) {
                    i3 = 2131742911;
                } else {
                    i3 = 2131742910;
                }
                arrayList.add(fj6.M0(i3, null));
                if (sharedInstance.isHeadsetPlugged()) {
                    i4 = 2131232441;
                } else {
                    i4 = 2131232443;
                }
                arrayList2.add(Integer.valueOf(i4));
                arrayList3.add(1);
            }
            if (sharedInstance.isBluetoothHeadsetConnected()) {
                String str2 = sharedInstance.currentBluetoothDeviceName;
                if (str2 == null) {
                    str2 = fj6.M0(2131742913, null);
                }
                arrayList.add(str2);
                arrayList2.add(2131232440);
                arrayList3.add(2);
            }
            int size = arrayList.size();
            CharSequence[] charSequenceArr = new CharSequence[size];
            int[] iArr = new int[size];
            for (int i9 = 0; i9 < size; i9++) {
                charSequenceArr[i9] = (CharSequence) arrayList.get(i9);
                iArr[i9] = ((Integer) arrayList2.get(i9)).intValue();
            }
            dz0 dz0Var = new dz0(1, (ule) null, (Context) this.a, false);
            dz0Var.D();
            dz0Var.R = fj6.M0(2131742653, null);
            dz0Var.S = true;
            zi ziVar = new zi((Object) this, arrayList3, (byte) 6);
            dz0Var.O = charSequenceArr;
            dz0Var.P = iArr;
            dz0Var.N = ziVar;
            int i10 = yle.Tg;
            dz0Var.p0(yle.v0(null, i10, false));
            dz0Var.E(yle.v0(null, i10, false));
            if (sharedInstance.getCurrentAudioRoute() == 1) {
                i2 = 0;
            } else if (sharedInstance.getCurrentAudioRoute() == 0) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            dz0Var.show();
            int v02 = yle.v0(null, yle.Wg, false);
            vy0 vy0Var = dz0Var.n0;
            if (vy0Var != null) {
                vy0Var.setTextColor(v02);
            }
            int i11 = 0;
            while (true) {
                ArrayList arrayList4 = dz0Var.y0;
                if (i11 < arrayList4.size()) {
                    xy0 xy0Var = (xy0) arrayList4.get(i11);
                    if (i11 == i2) {
                        v0 = yle.v0(null, yle.Yg, false);
                        xy0Var.f = true;
                    } else {
                        v0 = yle.v0(null, yle.Wg, false);
                    }
                    xy0Var.setTextColor(v0);
                    xy0Var.setIconColor(v0);
                    int i12 = yle.Qg;
                    qw9 d0 = yle.d0(so2.p(yle.v0(null, i12, false), 12), 2, -1);
                    wme g = ane.g(i12, 12);
                    xy0Var.setBackground(d0);
                    ane.j(xy0Var, d0, null, g, null);
                    i11++;
                } else {
                    return;
                }
            }
        }
    }
}
