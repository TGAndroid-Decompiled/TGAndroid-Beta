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
public final class rf5 extends c6 {
    public final LaunchActivity a;
    public final mg5 b;

    public rf5(mg5 mg5Var, LaunchActivity launchActivity) {
        this.b = mg5Var;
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
        mg5 mg5Var = this.b;
        a8 a8Var = mg5Var.h3;
        if (i == -1) {
            mg5Var.onBackPressed();
        } else if (i == 1) {
            mg5Var.S2.b.join_muted = false;
            mg5Var.y1();
        } else if (i == 2) {
            mg5Var.S2.b.join_muted = true;
            mg5Var.y1();
        } else if (i == 3) {
            mg5Var.W0(false);
        } else if (i == 12) {
            mg5Var.r1(true);
        } else if (i == 13) {
            mg5Var.r1(false);
        } else if (i == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mg5Var.getContext());
            boolean W = pe2.W(mg5Var.R2);
            ze zeVar = alertDialog$Builder.a;
            if (W) {
                zeVar.V = ki6.M0(2131742927, null);
                zeVar.X = ki6.M0(2131742928, null);
            } else {
                zeVar.V = ki6.M0(2131742826, null);
                zeVar.X = ki6.M0(2131742827, null);
            }
            zeVar.M = aje.Yg;
            alertDialog$Builder.j(ki6.M0(2131742828, null), new lf5(this));
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
            zeVar.k(aje.v0(null, aje.dh, false));
            zeVar.show();
            TextView textView = (TextView) zeVar.d(-1);
            if (textView != null) {
                cke.X(textView, aje.eh, null);
            }
            zeVar.p(aje.v0(null, aje.Qg, false));
        } else if (i == 9) {
            mg5Var.c3.callOnClick();
        } else if (i == 5) {
            ne2 ne2Var = mg5Var.S2;
            if (ne2Var.w) {
                boolean z = ne2Var.b.record_video_active;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(mg5Var.getContext());
                int i6 = aje.Yg;
                ze zeVar2 = alertDialog$Builder2.a;
                zeVar2.M = i6;
                zeVar2.V = ki6.M0(2131742766, null);
                if (pe2.W(mg5Var.R2)) {
                    zeVar2.X = ki6.M0(2131742899, null);
                } else {
                    zeVar2.X = ki6.M0(2131742767, null);
                }
                alertDialog$Builder2.j(ki6.M0(2131744294, null), new j61(this, z, (byte) 7));
                alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                zeVar2.k(aje.v0(null, aje.dh, false));
                zeVar2.show();
                zeVar2.p(aje.v0(null, aje.Wg, false));
                return;
            }
            nf5 nf5Var = new nf5(this, mg5Var.getContext(), mg5Var.R2, mg5Var.x4);
            if (mg5Var.e1()) {
                nf5Var.z0(2);
            } else {
                nf5Var.show();
            }
        } else if (i == 7) {
            mg5Var.d2 = true;
            mg5Var.o3.setVisibility(0);
            mg5Var.p3.setVisibility(0);
            mg5Var.d3.setVisibility(8);
            mg5Var.r3.setVisibility(8);
            mg5Var.s3.setVisibility(8);
            mg5Var.q3.setVisibility(8);
            mg5Var.l3.setVisibility(8);
            mg5Var.e3.setVisibility(8);
            mg5Var.m3.setVisibility(8);
            mg5Var.n3.setVisibility(8);
            mg5Var.c2.setVisibility(8);
            mg5Var.f3.setVisibility(8);
            mg5Var.g3.setVisibility(8);
            a8Var.setVisibility(8);
            r7 r7Var = mg5Var.a3;
            m8 m8Var = r7Var.d;
            if (m8Var != null && m8Var.isShowing()) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = r7Var.b;
                Point point = nm.q;
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(vs8.g(40.0f, point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                r7Var.W(true, true);
            }
        } else if (i == 6) {
            mg5Var.p2 = false;
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(mg5Var.getContext());
            editTextBoldCursor.setBackgroundDrawable(aje.R(mg5Var.getContext()));
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(mg5Var.getContext());
            int i7 = aje.Yg;
            ze zeVar3 = alertDialog$Builder3.a;
            zeVar3.M = i7;
            if (pe2.W(mg5Var.R2)) {
                zeVar3.V = ki6.M0(2131742898, null);
            } else {
                zeVar3.V = ki6.M0(2131742765, null);
            }
            zeVar3.B0 = false;
            alertDialog$Builder3.g(ki6.M0(2131752532, null), new xi4(editTextBoldCursor, (byte) 1));
            LinearLayout linearLayout = new LinearLayout(mg5Var.getContext());
            linearLayout.setOrientation(1);
            alertDialog$Builder3.n(linearLayout);
            editTextBoldCursor.setTextSize(1, 16.0f);
            int i8 = aje.Wg;
            cke.X(editTextBoldCursor, i8, null);
            editTextBoldCursor.setMaxLines(1);
            editTextBoldCursor.setLines(1);
            editTextBoldCursor.setInputType(16385);
            editTextBoldCursor.setGravity(51);
            editTextBoldCursor.setSingleLine(true);
            editTextBoldCursor.setImeOptions(6);
            tub tubVar = mg5Var.R2;
            if (tubVar != null) {
                str = tubVar.title;
            } else {
                str = "";
            }
            editTextBoldCursor.setHint(str);
            cke.D(editTextBoldCursor, aje.Xg, null);
            cke.l(editTextBoldCursor, 30, i8, null);
            editTextBoldCursor.setCursorSize(nm.M(20.0f));
            editTextBoldCursor.setCursorWidth(1.5f);
            editTextBoldCursor.setPadding(0, nm.M(4.0f), 0, 0);
            linearLayout.addView(editTextBoldCursor, nqh.t(-1, 36, 51, 24, 6, 24, 0));
            editTextBoldCursor.setOnEditorActionListener(new yi4(alertDialog$Builder3, (byte) 1));
            editTextBoldCursor.addTextChangedListener(new bj4(editTextBoldCursor, (byte) 1));
            if (!TextUtils.isEmpty(mg5Var.S2.b.title)) {
                editTextBoldCursor.setText(mg5Var.S2.b.title);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            alertDialog$Builder3.j(ki6.M0(2131745508, null), new ew2(this, editTextBoldCursor, alertDialog$Builder3, false, (byte) 14));
            zeVar3.k(aje.v0(null, aje.Og, false));
            zeVar3.setOnShowListener(new mf5(this, zeVar3, editTextBoldCursor, (byte) 0));
            zeVar3.setOnDismissListener(new aj4(editTextBoldCursor, (byte) 1));
            zeVar3.show();
            zeVar3.p(aje.v0(null, i8, false));
            editTextBoldCursor.requestFocus();
        } else if (i == 8) {
            y26.A0(mg5Var.getContext(), -mg5Var.V0(), mg5Var.m1, null, 2, mg5Var.t2, new lf5(this));
        } else if (i == 14) {
            gj7.g1().edit().putBoolean("asr_live_captions", !of6.a()).apply();
            boolean a = of6.a();
            mg5Var.i3.a(a, true);
            if (a) {
                i5 = 2131744763;
            } else {
                i5 = 2131744764;
            }
            a8Var.setSubtext(ki6.M0(i5, null));
            mg5Var.C1();
        } else if (i == 11) {
            fna.E0 = !fna.E0;
            SharedPreferences.Editor edit = gj7.g1().edit();
            edit.putBoolean("noiseSupression", fna.E0);
            edit.apply();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setNoiseSupressionEnabled(fna.E0);
            }
        } else if (i == 10 && (sharedInstance = VoIPService.getSharedInstance()) != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            h50.t(null, 2131742944, arrayList, 2131232445, arrayList2);
            arrayList3.add(0);
            if (sharedInstance.hasEarpiece()) {
                if (sharedInstance.isHeadsetPlugged()) {
                    i3 = 2131742946;
                } else {
                    i3 = 2131742945;
                }
                arrayList.add(ki6.M0(i3, null));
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
                    str2 = ki6.M0(2131742948, null);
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
            dz0 dz0Var = new dz0(1, (wie) null, (Context) this.a, false);
            dz0Var.D();
            dz0Var.R = ki6.M0(2131742688, null);
            dz0Var.S = true;
            zi ziVar = new zi((Object) this, arrayList3, (byte) 6);
            dz0Var.O = charSequenceArr;
            dz0Var.P = iArr;
            dz0Var.N = ziVar;
            int i10 = aje.Tg;
            dz0Var.p0(aje.v0(null, i10, false));
            dz0Var.E(aje.v0(null, i10, false));
            if (sharedInstance.getCurrentAudioRoute() == 1) {
                i2 = 0;
            } else if (sharedInstance.getCurrentAudioRoute() == 0) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            dz0Var.show();
            int v02 = aje.v0(null, aje.Wg, false);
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
                        v0 = aje.v0(null, aje.Yg, false);
                        xy0Var.f = true;
                    } else {
                        v0 = aje.v0(null, aje.Wg, false);
                    }
                    xy0Var.setTextColor(v0);
                    xy0Var.setIconColor(v0);
                    int i12 = aje.Qg;
                    wu9 d0 = aje.d0(ro2.p(aje.v0(null, i12, false), 12), 2, -1);
                    yje g = cke.g(i12, 12);
                    xy0Var.setBackground(d0);
                    cke.j(xy0Var, d0, null, g, null);
                    i11++;
                } else {
                    return;
                }
            }
        }
    }
}
