package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class lu implements View.OnLongClickListener {
    public final byte a;
    public final Object b;

    public lu(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(View view) {
        int measuredHeight;
        wu1 wu1Var;
        final bia biaVar = (bia) this.b;
        wj3 wj3Var = biaVar.n1;
        boolean z = biaVar.b2;
        Activity activity = biaVar.a2;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(biaVar.getContext());
        linearLayout.setOrientation(1);
        if (biaVar.H1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, biaVar.K0);
            if (z) {
                bwe.h(ave.Og, biaVar.K0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new lha(biaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new xga(biaVar, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final c8 c8Var = new c8(1, biaVar.K0, biaVar.getContext(), true, false);
            if (z) {
                c8Var.setTextColor(ave.u0(ave.Wg, biaVar.K0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var, g2i.o(-1, 48));
            c8Var.k(rf6.M0(2131744854, null), 0, null);
            biaVar.C2 = true;
            c8Var.setChecked(true);
            final c8 c8Var2 = new c8(1, biaVar.K0, biaVar.getContext(), false, true);
            if (z) {
                c8Var2.setTextColor(ave.u0(ave.Wg, biaVar.K0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, g2i.o(-1, 48));
            c8Var2.k(rf6.M0(2131748950, null), 0, null);
            c8Var2.setChecked(!biaVar.C2);
            c8Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    bia biaVar2 = biaVar;
                    switch (b) {
                        case 0:
                            biaVar2.C2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!biaVar2.C2);
                            return;
                        default:
                            biaVar2.C2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!biaVar2.C2);
                            return;
                    }
                }
            });
            c8Var2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    bia biaVar2 = biaVar;
                    switch (b) {
                        case 0:
                            biaVar2.C2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!biaVar2.C2);
                            return;
                        default:
                            biaVar2.C2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!biaVar2.C2);
                            return;
                    }
                }
            });
            bia.M0(actionBarPopupWindow$ActionBarPopupWindowLayout, ave.C5, biaVar.K0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, g2i.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, biaVar.K0);
        if (z) {
            bwe.h(ave.Og, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new lha(biaVar, (byte) 1));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new xga(biaVar, (byte) 3));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        c8 c8Var3 = new c8(0, biaVar.K0, biaVar.getContext(), true, true);
        if (z) {
            c8Var3.setTextColor(ave.u0(ave.Wg, biaVar.K0));
            c8Var3.setIconColor(ave.u0(ave.B6, biaVar.K0));
        }
        c8Var3.k(rf6.M0(2131745106, null), 2131231518, null);
        c8Var3.setMinimumWidth(pm.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var3, g2i.o(-1, 48));
        c8Var3.setOnClickListener(new wga(biaVar, (byte) 2));
        c8 c8Var4 = new c8(0, biaVar.K0, biaVar.getContext(), true, true);
        if (z) {
            c8Var4.setTextColor(ave.u0(ave.Wg, biaVar.K0));
            c8Var4.setIconColor(ave.u0(ave.B6, biaVar.K0));
        }
        c8Var4.k(rf6.M0(2131745124, null), 2131232373, null);
        c8Var4.setMinimumWidth(pm.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var4, g2i.o(-1, 48));
        c8Var4.setOnClickListener(new wga(biaVar, (byte) 3));
        bia.M0(actionBarPopupWindow$ActionBarPopupWindowLayout2, ave.C5, biaVar.K0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, g2i.o(-1, -2));
        o8 o8Var = new o8(linearLayout, -2, -2);
        biaVar.D2 = o8Var;
        o8Var.b = false;
        o8Var.setAnimationStyle(2131755193);
        biaVar.D2.setOutsideTouchable(true);
        biaVar.D2.setClippingEnabled(true);
        biaVar.D2.setInputMethodMode(2);
        biaVar.D2.setSoftInputMode(0);
        biaVar.D2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = oia.a;
        SharedPreferences.Editor edit = gg7.g1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), Integer.MIN_VALUE));
        biaVar.D2.setFocusable(true);
        int[] iArr = new int[2];
        wj3Var.getLocationInWindow(iArr);
        if (biaVar.d && (wu1Var = biaVar.Z1) != null && wu1Var.q1.getMeasuredHeight() > pm.M(58.0f)) {
            measuredHeight = wj3Var.getMeasuredHeight() + iArr[1];
        } else {
            measuredHeight = (iArr[1] - linearLayout.getMeasuredHeight()) - pm.M(2.0f);
        }
        biaVar.D2.showAtLocation(wj3Var, 51, pm.M(8.0f) + ((wj3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), measuredHeight);
        biaVar.D2.b();
        try {
            wj3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    @Override
    public final boolean onLongClick(android.view.View r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lu.onLongClick(android.view.View):boolean");
    }
}
