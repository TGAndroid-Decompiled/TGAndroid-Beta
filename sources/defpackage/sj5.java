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
public final class sj5 extends d6 {
    public final LaunchActivity a;
    public final rk5 b;

    public sj5(rk5 rk5Var, LaunchActivity launchActivity) {
        this.b = rk5Var;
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
        rk5 rk5Var = this.b;
        c8 c8Var = rk5Var.h3;
        if (i == -1) {
            rk5Var.onBackPressed();
        } else if (i == 1) {
            rk5Var.S2.b.join_muted = false;
            rk5Var.x1();
        } else if (i == 2) {
            rk5Var.S2.b.join_muted = true;
            rk5Var.x1();
        } else if (i == 3) {
            rk5Var.V0(false);
        } else if (i == 12) {
            rk5Var.q1(true);
        } else if (i == 13) {
            rk5Var.q1(false);
        } else if (i == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rk5Var.getContext());
            boolean W = dg2.W(rk5Var.R2);
            ee eeVar = alertDialog$Builder.a;
            if (W) {
                eeVar.V = on6.M0(2131743000, null);
                eeVar.X = on6.M0(2131743001, null);
            } else {
                eeVar.V = on6.M0(2131742899, null);
                eeVar.X = on6.M0(2131742900, null);
            }
            eeVar.M = j6c.Yg;
            alertDialog$Builder.j(on6.M0(2131742901, null), new lj5(this));
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
            eeVar.k(j6c.v0(null, j6c.dh, false));
            eeVar.show();
            TextView textView = (TextView) eeVar.d(-1);
            if (textView != null) {
                m7c.X(textView, j6c.eh, null);
            }
            eeVar.p(j6c.v0(null, j6c.Qg, false));
        } else if (i == 9) {
            rk5Var.c3.callOnClick();
        } else if (i == 5) {
            bg2 bg2Var = rk5Var.S2;
            if (bg2Var.w) {
                boolean z = bg2Var.b.record_video_active;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(rk5Var.getContext());
                int i6 = j6c.Yg;
                ee eeVar2 = alertDialog$Builder2.a;
                eeVar2.M = i6;
                eeVar2.V = on6.M0(2131742839, null);
                if (dg2.W(rk5Var.R2)) {
                    eeVar2.X = on6.M0(2131742972, null);
                } else {
                    eeVar2.X = on6.M0(2131742840, null);
                }
                alertDialog$Builder2.j(on6.M0(2131744365, null), new t61((byte) 7, this, z));
                alertDialog$Builder2.g(on6.M0(2131752564, null), null);
                eeVar2.k(j6c.v0(null, j6c.dh, false));
                eeVar2.show();
                eeVar2.p(j6c.v0(null, j6c.Wg, false));
                return;
            }
            nj5 nj5Var = new nj5(this, rk5Var.getContext(), rk5Var.R2, rk5Var.x4);
            if (rk5Var.d1()) {
                nj5Var.y0(2);
            } else {
                nj5Var.show();
            }
        } else if (i == 7) {
            rk5Var.d2 = true;
            rk5Var.o3.setVisibility(0);
            rk5Var.p3.setVisibility(0);
            rk5Var.d3.setVisibility(8);
            rk5Var.r3.setVisibility(8);
            rk5Var.s3.setVisibility(8);
            rk5Var.q3.setVisibility(8);
            rk5Var.l3.setVisibility(8);
            rk5Var.e3.setVisibility(8);
            rk5Var.m3.setVisibility(8);
            rk5Var.n3.setVisibility(8);
            rk5Var.c2.setVisibility(8);
            rk5Var.f3.setVisibility(8);
            rk5Var.g3.setVisibility(8);
            c8Var.setVisibility(8);
            t7 t7Var = rk5Var.a3;
            o8 o8Var = t7Var.d;
            if (o8Var != null && o8Var.isShowing()) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = t7Var.b;
                Point point = cm.q;
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(wz8.f(40.0f, point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                t7Var.W(true, true);
            }
        } else if (i == 6) {
            rk5Var.p2 = false;
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(rk5Var.getContext());
            editTextBoldCursor.setBackgroundDrawable(j6c.Q(rk5Var.getContext()));
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(rk5Var.getContext());
            int i7 = j6c.Yg;
            ee eeVar3 = alertDialog$Builder3.a;
            eeVar3.M = i7;
            if (dg2.W(rk5Var.R2)) {
                eeVar3.V = on6.M0(2131742971, null);
            } else {
                eeVar3.V = on6.M0(2131742838, null);
            }
            eeVar3.B0 = false;
            alertDialog$Builder3.g(on6.M0(2131752564, null), new sl4(editTextBoldCursor, (byte) 1));
            LinearLayout linearLayout = new LinearLayout(rk5Var.getContext());
            linearLayout.setOrientation(1);
            alertDialog$Builder3.n(linearLayout);
            editTextBoldCursor.setTextSize(1, 16.0f);
            int i8 = j6c.Wg;
            m7c.X(editTextBoldCursor, i8, null);
            editTextBoldCursor.setMaxLines(1);
            editTextBoldCursor.setLines(1);
            editTextBoldCursor.setInputType(16385);
            editTextBoldCursor.setGravity(51);
            editTextBoldCursor.setSingleLine(true);
            editTextBoldCursor.setImeOptions(6);
            TLRPC.Chat chat = rk5Var.R2;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
            editTextBoldCursor.setHint(str);
            m7c.D(editTextBoldCursor, j6c.Xg, null);
            m7c.l(editTextBoldCursor, 30, i8, null);
            editTextBoldCursor.setCursorSize(cm.M(20.0f));
            editTextBoldCursor.setCursorWidth(1.5f);
            editTextBoldCursor.setPadding(0, cm.M(4.0f), 0, 0);
            linearLayout.addView(editTextBoldCursor, zdf.t(-1, 36, 51, 24, 6, 24, 0));
            editTextBoldCursor.setOnEditorActionListener(new tl4(alertDialog$Builder3, (byte) 1));
            editTextBoldCursor.addTextChangedListener(new wl4(editTextBoldCursor, (byte) 1));
            if (!TextUtils.isEmpty(rk5Var.S2.b.title)) {
                editTextBoldCursor.setText(rk5Var.S2.b.title);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            alertDialog$Builder3.j(on6.M0(2131745550, null), new by2(this, editTextBoldCursor, alertDialog$Builder3, false, (byte) 14));
            eeVar3.k(j6c.v0(null, j6c.Og, false));
            eeVar3.setOnShowListener(new mj5(this, eeVar3, editTextBoldCursor, (byte) 0));
            eeVar3.setOnDismissListener(new vl4(editTextBoldCursor, (byte) 1));
            eeVar3.show();
            eeVar3.p(j6c.v0(null, i8, false));
            editTextBoldCursor.requestFocus();
        } else if (i == 8) {
            v76.y0(rk5Var.getContext(), -rk5Var.U0(), rk5Var.m1, null, 2, rk5Var.t2, new lj5(this));
        } else if (i == 14) {
            ep7.e1().edit().putBoolean("asr_live_captions", !rk6.a()).apply();
            boolean a = rk6.a();
            rk5Var.i3.a(a, true);
            if (a) {
                i5 = 2131744834;
            } else {
                i5 = 2131744835;
            }
            c8Var.setSubtext(on6.M0(i5, null));
            rk5Var.B1();
        } else if (i == 11) {
            hwa.E0 = !hwa.E0;
            SharedPreferences.Editor edit = ep7.e1().edit();
            edit.putBoolean("noiseSupression", hwa.E0);
            edit.apply();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setNoiseSupressionEnabled(hwa.E0);
            }
        } else if (i == 10 && (sharedInstance = VoIPService.getSharedInstance()) != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            y40.t(null, 2131743017, arrayList, 2131232444, arrayList2);
            arrayList3.add(0);
            if (sharedInstance.hasEarpiece()) {
                if (sharedInstance.isHeadsetPlugged()) {
                    i3 = 2131743019;
                } else {
                    i3 = 2131743018;
                }
                arrayList.add(on6.M0(i3, null));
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
                    str2 = on6.M0(2131743021, null);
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
            jz0 jz0Var = new jz0(1, (f6c) null, (Context) this.a, false);
            jz0Var.D();
            jz0Var.R = on6.M0(2131742761, null);
            jz0Var.S = true;
            ji jiVar = new ji((Object) this, arrayList3, (byte) 6);
            jz0Var.O = charSequenceArr;
            jz0Var.P = iArr;
            jz0Var.N = jiVar;
            int i10 = j6c.Tg;
            jz0Var.n0(j6c.v0(null, i10, false));
            jz0Var.E(j6c.v0(null, i10, false));
            if (sharedInstance.getCurrentAudioRoute() == 1) {
                i2 = 0;
            } else if (sharedInstance.getCurrentAudioRoute() == 0) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            jz0Var.show();
            int v02 = j6c.v0(null, j6c.Wg, false);
            bz0 bz0Var = jz0Var.n0;
            if (bz0Var != null) {
                bz0Var.setTextColor(v02);
            }
            int i11 = 0;
            while (true) {
                ArrayList arrayList4 = jz0Var.y0;
                if (i11 < arrayList4.size()) {
                    dz0 dz0Var = (dz0) arrayList4.get(i11);
                    if (i11 == i2) {
                        v0 = j6c.v0(null, j6c.Yg, false);
                        dz0Var.f = true;
                    } else {
                        v0 = j6c.v0(null, j6c.Wg, false);
                    }
                    dz0Var.setTextColor(v0);
                    dz0Var.setIconColor(v0);
                    int i12 = j6c.Qg;
                    w2a c0 = j6c.c0(lq2.o(j6c.v0(null, i12, false), 12), 2, -1);
                    i7c g = m7c.g(i12, 12);
                    dz0Var.setBackground(c0);
                    m7c.j(dz0Var, c0, null, g, null);
                    i11++;
                } else {
                    return;
                }
            }
        }
    }
}
