package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class lt implements View.OnLongClickListener {
    public final byte a;
    public final Object b;

    public lt(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(View view) {
        int measuredHeight;
        bw1 bw1Var;
        final zja zjaVar = (zja) this.b;
        bk3 bk3Var = zjaVar.k1;
        boolean z = zjaVar.Y1;
        Activity activity = zjaVar.X1;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(zjaVar.getContext());
        linearLayout.setOrientation(1);
        if (zjaVar.E1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, zjaVar.H0);
            if (z) {
                vub.h(xtb.Wg, zjaVar.H0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new ija(zjaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new tia(zjaVar, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final a8 a8Var = new a8(1, zjaVar.H0, zjaVar.getContext(), true, false);
            if (z) {
                a8Var.setTextColor(xtb.v0(xtb.eh, zjaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var, tye.o(-1, 48));
            a8Var.j(pf6.M0(2131745046, null), 0, null);
            zjaVar.z2 = true;
            a8Var.setChecked(true);
            final a8 a8Var2 = new a8(1, zjaVar.H0, zjaVar.getContext(), false, true);
            if (z) {
                a8Var2.setTextColor(xtb.v0(xtb.eh, zjaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, tye.o(-1, 48));
            a8Var2.j(pf6.M0(2131749054, null), 0, null);
            a8Var2.setChecked(!zjaVar.z2);
            a8Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    a8 a8Var3 = a8Var2;
                    a8 a8Var4 = a8Var;
                    zja zjaVar2 = zjaVar;
                    switch (b) {
                        case 0:
                            zjaVar2.z2 = true;
                            a8Var4.setChecked(true);
                            a8Var3.setChecked(!zjaVar2.z2);
                            return;
                        default:
                            zjaVar2.z2 = false;
                            a8Var4.setChecked(false);
                            a8Var3.setChecked(!zjaVar2.z2);
                            return;
                    }
                }
            });
            a8Var2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    a8 a8Var3 = a8Var2;
                    a8 a8Var4 = a8Var;
                    zja zjaVar2 = zjaVar;
                    switch (b) {
                        case 0:
                            zjaVar2.z2 = true;
                            a8Var4.setChecked(true);
                            a8Var3.setChecked(!zjaVar2.z2);
                            return;
                        default:
                            zjaVar2.z2 = false;
                            a8Var4.setChecked(false);
                            a8Var3.setChecked(!zjaVar2.z2);
                            return;
                    }
                }
            });
            zja.L0(actionBarPopupWindow$ActionBarPopupWindowLayout, xtb.I5, zjaVar.H0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, tye.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, zjaVar.H0);
        if (z) {
            vub.h(xtb.Wg, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new ija(zjaVar, (byte) 1));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new tia(zjaVar, (byte) 3));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        a8 a8Var3 = new a8(0, zjaVar.H0, zjaVar.getContext(), true, true);
        if (z) {
            a8Var3.setTextColor(xtb.v0(xtb.eh, zjaVar.H0));
            a8Var3.setIconColor(xtb.v0(xtb.H6, zjaVar.H0));
        }
        a8Var3.j(pf6.M0(2131745298, null), 2131231515, null);
        a8Var3.setMinimumWidth(ol.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(a8Var3, tye.o(-1, 48));
        a8Var3.setOnClickListener(new sia(zjaVar, (byte) 2));
        a8 a8Var4 = new a8(0, zjaVar.H0, zjaVar.getContext(), true, true);
        if (z) {
            a8Var4.setTextColor(xtb.v0(xtb.eh, zjaVar.H0));
            a8Var4.setIconColor(xtb.v0(xtb.H6, zjaVar.H0));
        }
        a8Var4.j(pf6.M0(2131745316, null), 2131232366, null);
        a8Var4.setMinimumWidth(ol.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(a8Var4, tye.o(-1, 48));
        a8Var4.setOnClickListener(new sia(zjaVar, (byte) 3));
        zja.L0(actionBarPopupWindow$ActionBarPopupWindowLayout2, xtb.I5, zjaVar.H0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, tye.o(-1, -2));
        m8 m8Var = new m8(linearLayout, -2, -2);
        zjaVar.A2 = m8Var;
        m8Var.b = false;
        m8Var.setAnimationStyle(2131755193);
        zjaVar.A2.setOutsideTouchable(true);
        zjaVar.A2.setClippingEnabled(true);
        zjaVar.A2.setInputMethodMode(2);
        zjaVar.A2.setSoftInputMode(0);
        zjaVar.A2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = mka.a;
        SharedPreferences.Editor edit = zg7.e1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), Integer.MIN_VALUE));
        zjaVar.A2.setFocusable(true);
        int[] iArr = new int[2];
        bk3Var.getLocationInWindow(iArr);
        if (zjaVar.d && (bw1Var = zjaVar.W1) != null && bw1Var.m1.getMeasuredHeight() > ol.M(58.0f)) {
            measuredHeight = bk3Var.getMeasuredHeight() + iArr[1];
        } else {
            measuredHeight = (iArr[1] - linearLayout.getMeasuredHeight()) - ol.M(2.0f);
        }
        zjaVar.A2.showAtLocation(bk3Var, 51, ol.M(8.0f) + ((bk3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), measuredHeight);
        zjaVar.A2.b();
        try {
            bk3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    @Override
    public final boolean onLongClick(android.view.View r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lt.onLongClick(android.view.View):boolean");
    }
}
