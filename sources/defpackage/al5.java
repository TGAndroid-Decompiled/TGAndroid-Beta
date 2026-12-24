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
public final class al5 extends d6 {
    public final LaunchActivity a;
    public final yl5 b;

    public al5(yl5 yl5Var, LaunchActivity launchActivity) {
        this.b = yl5Var;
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
        yl5 yl5Var = this.b;
        c8 c8Var = yl5Var.h3;
        if (i == -1) {
            yl5Var.onBackPressed();
        } else if (i == 1) {
            yl5Var.S2.b.join_muted = false;
            yl5Var.y1();
        } else if (i == 2) {
            yl5Var.S2.b.join_muted = true;
            yl5Var.y1();
        } else if (i == 3) {
            yl5Var.W0(false);
        } else if (i == 12) {
            yl5Var.r1(true);
        } else if (i == 13) {
            yl5Var.r1(false);
        } else if (i == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yl5Var.getContext());
            boolean W = hh2.W(yl5Var.R2);
            ef efVar = alertDialog$Builder.a;
            if (W) {
                efVar.V = xo6.M0(2131742924, null);
                efVar.X = xo6.M0(2131742925, null);
            } else {
                efVar.V = xo6.M0(2131742823, null);
                efVar.X = xo6.M0(2131742824, null);
            }
            efVar.M = l8c.Yg;
            alertDialog$Builder.j(xo6.M0(2131742825, null), new sk5(this));
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
            efVar.k(l8c.v0(null, l8c.dh, false));
            efVar.show();
            TextView textView = (TextView) efVar.d(-1);
            if (textView != null) {
                n9c.X(textView, l8c.eh, null);
            }
            efVar.p(l8c.v0(null, l8c.Qg, false));
        } else if (i == 9) {
            yl5Var.c3.callOnClick();
        } else if (i == 5) {
            fh2 fh2Var = yl5Var.S2;
            if (fh2Var.w) {
                boolean z = fh2Var.b.record_video_active;
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(yl5Var.getContext());
                int i6 = l8c.Yg;
                ef efVar2 = alertDialog$Builder2.a;
                efVar2.M = i6;
                efVar2.V = xo6.M0(2131742763, null);
                if (hh2.W(yl5Var.R2)) {
                    efVar2.X = xo6.M0(2131742896, null);
                } else {
                    efVar2.X = xo6.M0(2131742764, null);
                }
                alertDialog$Builder2.j(xo6.M0(2131744291, null), new t71((byte) 7, this, z));
                alertDialog$Builder2.g(xo6.M0(2131752532, null), null);
                efVar2.k(l8c.v0(null, l8c.dh, false));
                efVar2.show();
                efVar2.p(l8c.v0(null, l8c.Wg, false));
                return;
            }
            vk5 vk5Var = new vk5(this, yl5Var.getContext(), yl5Var.R2, yl5Var.x4);
            if (yl5Var.e1()) {
                vk5Var.A0(2);
            } else {
                vk5Var.show();
            }
        } else if (i == 7) {
            yl5Var.d2 = true;
            yl5Var.o3.setVisibility(0);
            yl5Var.p3.setVisibility(0);
            yl5Var.d3.setVisibility(8);
            yl5Var.r3.setVisibility(8);
            yl5Var.s3.setVisibility(8);
            yl5Var.q3.setVisibility(8);
            yl5Var.l3.setVisibility(8);
            yl5Var.e3.setVisibility(8);
            yl5Var.m3.setVisibility(8);
            yl5Var.n3.setVisibility(8);
            yl5Var.c2.setVisibility(8);
            yl5Var.f3.setVisibility(8);
            yl5Var.g3.setVisibility(8);
            c8Var.setVisibility(8);
            t7 t7Var = yl5Var.a3;
            o8 o8Var = t7Var.d;
            if (o8Var != null && o8Var.isShowing()) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = t7Var.b;
                Point point = cn.q;
                actionBarPopupWindow$ActionBarPopupWindowLayout.measure(j19.g(40.0f, point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                t7Var.W(true, true);
            }
        } else if (i == 6) {
            yl5Var.p2 = false;
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(yl5Var.getContext());
            editTextBoldCursor.setBackgroundDrawable(l8c.R(yl5Var.getContext()));
            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(yl5Var.getContext());
            int i7 = l8c.Yg;
            ef efVar3 = alertDialog$Builder3.a;
            efVar3.M = i7;
            if (hh2.W(yl5Var.R2)) {
                efVar3.V = xo6.M0(2131742895, null);
            } else {
                efVar3.V = xo6.M0(2131742762, null);
            }
            efVar3.B0 = false;
            alertDialog$Builder3.g(xo6.M0(2131752532, null), new wm4(editTextBoldCursor, (byte) 1));
            LinearLayout linearLayout = new LinearLayout(yl5Var.getContext());
            linearLayout.setOrientation(1);
            alertDialog$Builder3.n(linearLayout);
            editTextBoldCursor.setTextSize(1, 16.0f);
            int i8 = l8c.Wg;
            n9c.X(editTextBoldCursor, i8, null);
            editTextBoldCursor.setMaxLines(1);
            editTextBoldCursor.setLines(1);
            editTextBoldCursor.setInputType(16385);
            editTextBoldCursor.setGravity(51);
            editTextBoldCursor.setSingleLine(true);
            editTextBoldCursor.setImeOptions(6);
            TLRPC.Chat chat = yl5Var.R2;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
            editTextBoldCursor.setHint(str);
            n9c.D(editTextBoldCursor, l8c.Xg, null);
            n9c.l(editTextBoldCursor, 30, i8, null);
            editTextBoldCursor.setCursorSize(cn.M(20.0f));
            editTextBoldCursor.setCursorWidth(1.5f);
            editTextBoldCursor.setPadding(0, cn.M(4.0f), 0, 0);
            linearLayout.addView(editTextBoldCursor, mgf.t(-1, 36, 51, 24, 6, 24, 0));
            editTextBoldCursor.setOnEditorActionListener(new xm4(alertDialog$Builder3, (byte) 1));
            editTextBoldCursor.addTextChangedListener(new an4(editTextBoldCursor, (byte) 1));
            if (!TextUtils.isEmpty(yl5Var.S2.b.title)) {
                editTextBoldCursor.setText(yl5Var.S2.b.title);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            alertDialog$Builder3.j(xo6.M0(2131745505, null), new ez2(this, editTextBoldCursor, alertDialog$Builder3, false, (byte) 14));
            efVar3.k(l8c.v0(null, l8c.Og, false));
            efVar3.setOnShowListener(new tk5(this, efVar3, editTextBoldCursor, (byte) 0));
            efVar3.setOnDismissListener(new zm4(editTextBoldCursor, (byte) 1));
            efVar3.show();
            efVar3.p(l8c.v0(null, i8, false));
            editTextBoldCursor.requestFocus();
        } else if (i == 8) {
            d96.A0(yl5Var.getContext(), -yl5Var.V0(), yl5Var.m1, null, 2, yl5Var.t2, new sk5(this));
        } else if (i == 14) {
            pq7.f1().edit().putBoolean("asr_live_captions", !am6.a()).apply();
            boolean a = am6.a();
            yl5Var.i3.a(a, true);
            if (a) {
                i5 = 2131744760;
            } else {
                i5 = 2131744761;
            }
            c8Var.setSubtext(xo6.M0(i5, null));
            yl5Var.C1();
        } else if (i == 11) {
            yxa.E0 = !yxa.E0;
            SharedPreferences.Editor edit = pq7.f1().edit();
            edit.putBoolean("noiseSupression", yxa.E0);
            edit.apply();
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (sharedInstance2 != null) {
                sharedInstance2.setNoiseSupressionEnabled(yxa.E0);
            }
        } else if (i == 10 && (sharedInstance = VoIPService.getSharedInstance()) != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            y50.t(null, 2131742941, arrayList, 2131232445, arrayList2);
            arrayList3.add(0);
            if (sharedInstance.hasEarpiece()) {
                if (sharedInstance.isHeadsetPlugged()) {
                    i3 = 2131742943;
                } else {
                    i3 = 2131742942;
                }
                arrayList.add(xo6.M0(i3, null));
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
                    str2 = xo6.M0(2131742945, null);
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
            i01 i01Var = new i01(1, (h8c) null, (Context) this.a, false);
            i01Var.E();
            i01Var.R = xo6.M0(2131742685, null);
            i01Var.S = true;
            jj jjVar = new jj((Object) this, arrayList3, (byte) 6);
            i01Var.O = charSequenceArr;
            i01Var.P = iArr;
            i01Var.N = jjVar;
            int i10 = l8c.Tg;
            i01Var.o0(l8c.v0(null, i10, false));
            i01Var.F(l8c.v0(null, i10, false));
            if (sharedInstance.getCurrentAudioRoute() == 1) {
                i2 = 0;
            } else if (sharedInstance.getCurrentAudioRoute() == 0) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            i01Var.show();
            int v02 = l8c.v0(null, l8c.Wg, false);
            a01 a01Var = i01Var.n0;
            if (a01Var != null) {
                a01Var.setTextColor(v02);
            }
            int i11 = 0;
            while (true) {
                ArrayList arrayList4 = i01Var.y0;
                if (i11 < arrayList4.size()) {
                    c01 c01Var = (c01) arrayList4.get(i11);
                    if (i11 == i2) {
                        v0 = l8c.v0(null, l8c.Yg, false);
                        c01Var.f = true;
                    } else {
                        v0 = l8c.v0(null, l8c.Wg, false);
                    }
                    c01Var.setTextColor(v0);
                    c01Var.setIconColor(v0);
                    int i12 = l8c.Qg;
                    l4a d0 = l8c.d0(or2.p(l8c.v0(null, i12, false), 12), 2, -1);
                    j9c g = n9c.g(i12, 12);
                    c01Var.setBackground(d0);
                    n9c.j(c01Var, d0, null, g, null);
                    i11++;
                } else {
                    return;
                }
            }
        }
    }
}
