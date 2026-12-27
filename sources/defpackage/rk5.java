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
public final class rk5 extends d6 {
    public final LaunchActivity a;
    public final pl5 b;

    public rk5(pl5 pl5Var, LaunchActivity launchActivity) {
        this.b = pl5Var;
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
        pl5 pl5Var = this.b;
        c8 c8Var = pl5Var.h3;
        if (i == -1) {
            pl5Var.onBackPressed();
        } else if (i == 1) {
            pl5Var.S2.b.join_muted = false;
            pl5Var.y1();
        } else if (i == 2) {
            pl5Var.S2.b.join_muted = true;
            pl5Var.y1();
        } else if (i == 3) {
            pl5Var.W0(false);
        } else if (i == 12) {
            pl5Var.r1(true);
        } else if (i == 13) {
            pl5Var.r1(false);
        } else if (i == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pl5Var.getContext());
            boolean W = yg2.W(pl5Var.R2);
            df dfVar = alertDialog$Builder.a;
            if (W) {
                dfVar.V = qo6.M0(2131742927, null);
                dfVar.X = qo6.M0(2131742928, null);
            } else {
                dfVar.V = qo6.M0(2131742826, null);
                dfVar.X = qo6.M0(2131742827, null);
            }
            dfVar.M = ord.Yg;
            alertDialog$Builder.j(qo6.M0(2131742828, null), new jk5(this));
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
            dfVar.k(ord.v0(null, ord.dh, false));
            dfVar.show();
            TextView textView = (TextView) dfVar.d(-1);
            if (textView != null) {
                qsd.X(textView, ord.eh, null);
            }
            dfVar.p(ord.v0(null, ord.Qg, false));
        } else if (i == 9) {
            pl5Var.c3.callOnClick();
        } else if (i == 5) {
            wg2 wg2Var = pl5Var.S2;
            if (wg2Var.w) {
                boolean z = wg2Var.b.record_video_active;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(pl5Var.getContext());
                int i6 = ord.Yg;
                df dfVar2 = alertDialog$Builder2.a;
                dfVar2.M = i6;
                dfVar2.V = qo6.M0(2131742766, null);
                if (yg2.W(pl5Var.R2)) {
                    dfVar2.X = qo6.M0(2131742899, null);
                } else {
                    dfVar2.X = qo6.M0(2131742767, null);
                }
                alertDialog$Builder2.j(qo6.M0(2131744294, null), new n71((byte) 7, this, z));
                alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
                dfVar2.k(ord.v0(null, ord.dh, false));
                dfVar2.show();
                dfVar2.p(ord.v0(null, ord.Wg, false));
                return;
            }
            mk5 mk5Var = new mk5(this, pl5Var.getContext(), pl5Var.R2, pl5Var.x4);
            if (pl5Var.e1()) {
                mk5Var.A0(2);
            } else {
                mk5Var.show();
            }
        } else if (i == 7) {
            pl5Var.d2 = true;
            pl5Var.o3.setVisibility(0);
            pl5Var.p3.setVisibility(0);
            pl5Var.d3.setVisibility(8);
            pl5Var.r3.setVisibility(8);
            pl5Var.s3.setVisibility(8);
            pl5Var.q3.setVisibility(8);
            pl5Var.l3.setVisibility(8);
            pl5Var.e3.setVisibility(8);
            pl5Var.m3.setVisibility(8);
            pl5Var.n3.setVisibility(8);
            pl5Var.c2.setVisibility(8);
            pl5Var.f3.setVisibility(8);
            pl5Var.g3.setVisibility(8);
            c8Var.setVisibility(8);
            t7 t7Var = pl5Var.a3;
            o8 o8Var = t7Var.d;
            if (o8Var != null && o8Var.isShowing()) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = t7Var.b;
                Point point = an.q;
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(g19.g(40.0f, point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                t7Var.W(true, true);
            }
        } else if (i == 6) {
            pl5Var.p2 = false;
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(pl5Var.getContext());
            editTextBoldCursor.setBackgroundDrawable(ord.R(pl5Var.getContext()));
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(pl5Var.getContext());
            int i7 = ord.Yg;
            df dfVar3 = alertDialog$Builder3.a;
            dfVar3.M = i7;
            if (yg2.W(pl5Var.R2)) {
                dfVar3.V = qo6.M0(2131742898, null);
            } else {
                dfVar3.V = qo6.M0(2131742765, null);
            }
            dfVar3.B0 = false;
            alertDialog$Builder3.g(qo6.M0(2131752532, null), new pm4(editTextBoldCursor, (byte) 1));
            LinearLayout linearLayout = new LinearLayout(pl5Var.getContext());
            linearLayout.setOrientation(1);
            alertDialog$Builder3.n(linearLayout);
            editTextBoldCursor.setTextSize(1, 16.0f);
            int i8 = ord.Wg;
            qsd.X(editTextBoldCursor, i8, null);
            editTextBoldCursor.setMaxLines(1);
            editTextBoldCursor.setLines(1);
            editTextBoldCursor.setInputType(16385);
            editTextBoldCursor.setGravity(51);
            editTextBoldCursor.setSingleLine(true);
            editTextBoldCursor.setImeOptions(6);
            TLRPC.Chat chat = pl5Var.R2;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
            editTextBoldCursor.setHint(str);
            qsd.D(editTextBoldCursor, ord.Xg, null);
            qsd.l(editTextBoldCursor, 30, i8, null);
            editTextBoldCursor.setCursorSize(an.M(20.0f));
            editTextBoldCursor.setCursorWidth(1.5f);
            editTextBoldCursor.setPadding(0, an.M(4.0f), 0, 0);
            linearLayout.addView(editTextBoldCursor, tzg.t(-1, 36, 51, 24, 6, 24, 0));
            editTextBoldCursor.setOnEditorActionListener(new qm4(alertDialog$Builder3, (byte) 1));
            editTextBoldCursor.addTextChangedListener(new tm4(editTextBoldCursor, (byte) 1));
            if (!TextUtils.isEmpty(pl5Var.S2.b.title)) {
                editTextBoldCursor.setText(pl5Var.S2.b.title);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            alertDialog$Builder3.j(qo6.M0(2131745508, null), new wy2(this, editTextBoldCursor, alertDialog$Builder3, false, (byte) 14));
            dfVar3.k(ord.v0(null, ord.Og, false));
            dfVar3.setOnShowListener(new kk5(this, dfVar3, editTextBoldCursor, (byte) 0));
            dfVar3.setOnDismissListener(new sm4(editTextBoldCursor, (byte) 1));
            dfVar3.show();
            dfVar3.p(ord.v0(null, i8, false));
            editTextBoldCursor.requestFocus();
        } else if (i == 8) {
            v86.A0(pl5Var.getContext(), -pl5Var.V0(), pl5Var.m1, null, 2, pl5Var.t2, new jk5(this));
        } else if (i == 14) {
            kq7.g1().edit().putBoolean("asr_live_captions", !ul6.a()).apply();
            boolean a = ul6.a();
            pl5Var.i3.a(a, true);
            if (a) {
                i5 = 2131744763;
            } else {
                i5 = 2131744764;
            }
            c8Var.setSubtext(qo6.M0(i5, null));
            pl5Var.C1();
        } else if (i == 11) {
            pxa.E0 = !pxa.E0;
            SharedPreferences.Editor edit = kq7.g1().edit();
            edit.putBoolean("noiseSupression", pxa.E0);
            edit.apply();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setNoiseSupressionEnabled(pxa.E0);
            }
        } else if (i == 10 && (sharedInstance = VoIPService.getSharedInstance()) != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            w50.t(null, 2131742944, arrayList, 2131232445, arrayList2);
            arrayList3.add(0);
            if (sharedInstance.hasEarpiece()) {
                if (sharedInstance.isHeadsetPlugged()) {
                    i3 = 2131742946;
                } else {
                    i3 = 2131742945;
                }
                arrayList.add(qo6.M0(i3, null));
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
                    str2 = qo6.M0(2131742948, null);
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
            d01 d01Var = new d01(1, (krd) null, (Context) this.a, false);
            d01Var.D();
            d01Var.R = qo6.M0(2131742688, null);
            d01Var.S = true;
            ij ijVar = new ij((Object) this, arrayList3, (byte) 6);
            d01Var.O = charSequenceArr;
            d01Var.P = iArr;
            d01Var.N = ijVar;
            int i10 = ord.Tg;
            d01Var.p0(ord.v0(null, i10, false));
            d01Var.E(ord.v0(null, i10, false));
            if (sharedInstance.getCurrentAudioRoute() == 1) {
                i2 = 0;
            } else if (sharedInstance.getCurrentAudioRoute() == 0) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            d01Var.show();
            int v02 = ord.v0(null, ord.Wg, false);
            vz0 vz0Var = d01Var.n0;
            if (vz0Var != null) {
                vz0Var.setTextColor(v02);
            }
            int i11 = 0;
            while (true) {
                ArrayList arrayList4 = d01Var.y0;
                if (i11 < arrayList4.size()) {
                    xz0 xz0Var = (xz0) arrayList4.get(i11);
                    if (i11 == i2) {
                        v0 = ord.v0(null, ord.Yg, false);
                        xz0Var.f = true;
                    } else {
                        v0 = ord.v0(null, ord.Wg, false);
                    }
                    xz0Var.setTextColor(v0);
                    xz0Var.setIconColor(v0);
                    int i12 = ord.Qg;
                    e4a d0 = ord.d0(gr2.p(ord.v0(null, i12, false), 12), 2, -1);
                    msd g = qsd.g(i12, 12);
                    xz0Var.setBackground(d0);
                    qsd.j(xz0Var, d0, null, g, null);
                    i11++;
                } else {
                    return;
                }
            }
        }
    }
}
