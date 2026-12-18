package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class au implements View.OnLongClickListener {
    public final byte a;
    public final Object b;

    public au(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(View view) {
        int measuredHeight;
        zw1 zw1Var;
        final tva tvaVar = (tva) this.b;
        ln3 ln3Var = tvaVar.n1;
        boolean z = tvaVar.b2;
        Activity activity = tvaVar.a2;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(tvaVar.getContext());
        linearLayout.setOrientation(1);
        if (tvaVar.H1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, tvaVar.K0);
            if (z) {
                m7c.h(j6c.Og, tvaVar.K0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new cva(tvaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new oua(tvaVar, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final c8 c8Var = new c8(1, tvaVar.K0, tvaVar.getContext(), true, false);
            if (z) {
                c8Var.setTextColor(j6c.u0(j6c.Wg, tvaVar.K0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var, zdf.o(-1, 48));
            c8Var.k(on6.M0(2131744929, null), 0, null);
            tvaVar.C2 = true;
            c8Var.setChecked(true);
            final c8 c8Var2 = new c8(1, tvaVar.K0, tvaVar.getContext(), false, true);
            if (z) {
                c8Var2.setTextColor(j6c.u0(j6c.Wg, tvaVar.K0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, zdf.o(-1, 48));
            c8Var2.k(on6.M0(2131748993, null), 0, null);
            c8Var2.setChecked(!tvaVar.C2);
            c8Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    tva tvaVar2 = tvaVar;
                    switch (b) {
                        case 0:
                            tvaVar2.C2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!tvaVar2.C2);
                            return;
                        default:
                            tvaVar2.C2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!tvaVar2.C2);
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
                    tva tvaVar2 = tvaVar;
                    switch (b) {
                        case 0:
                            tvaVar2.C2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!tvaVar2.C2);
                            return;
                        default:
                            tvaVar2.C2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!tvaVar2.C2);
                            return;
                    }
                }
            });
            tva.L0(actionBarPopupWindow$ActionBarPopupWindowLayout, j6c.C5, tvaVar.K0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, zdf.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, tvaVar.K0);
        if (z) {
            m7c.h(j6c.Og, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new cva(tvaVar, (byte) 1));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new oua(tvaVar, (byte) 3));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        c8 c8Var3 = new c8(0, tvaVar.K0, tvaVar.getContext(), true, true);
        if (z) {
            c8Var3.setTextColor(j6c.u0(j6c.Wg, tvaVar.K0));
            c8Var3.setIconColor(j6c.u0(j6c.B6, tvaVar.K0));
        }
        c8Var3.k(on6.M0(2131745181, null), 2131231517, null);
        c8Var3.setMinimumWidth(cm.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var3, zdf.o(-1, 48));
        c8Var3.setOnClickListener(new nua(tvaVar, (byte) 2));
        c8 c8Var4 = new c8(0, tvaVar.K0, tvaVar.getContext(), true, true);
        if (z) {
            c8Var4.setTextColor(j6c.u0(j6c.Wg, tvaVar.K0));
            c8Var4.setIconColor(j6c.u0(j6c.B6, tvaVar.K0));
        }
        c8Var4.k(on6.M0(2131745199, null), 2131232372, null);
        c8Var4.setMinimumWidth(cm.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var4, zdf.o(-1, 48));
        c8Var4.setOnClickListener(new nua(tvaVar, (byte) 3));
        tva.L0(actionBarPopupWindow$ActionBarPopupWindowLayout2, j6c.C5, tvaVar.K0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, zdf.o(-1, -2));
        o8 o8Var = new o8(linearLayout, -2, -2);
        tvaVar.D2 = o8Var;
        o8Var.b = false;
        o8Var.setAnimationStyle(2131755193);
        tvaVar.D2.setOutsideTouchable(true);
        tvaVar.D2.setClippingEnabled(true);
        tvaVar.D2.setInputMethodMode(2);
        tvaVar.D2.setSoftInputMode(0);
        tvaVar.D2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = hwa.a;
        SharedPreferences.Editor edit = ep7.e1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), Integer.MIN_VALUE));
        tvaVar.D2.setFocusable(true);
        int[] iArr = new int[2];
        ln3Var.getLocationInWindow(iArr);
        if (tvaVar.d && (zw1Var = tvaVar.Z1) != null && zw1Var.p1.getMeasuredHeight() > cm.M(58.0f)) {
            measuredHeight = ln3Var.getMeasuredHeight() + iArr[1];
        } else {
            measuredHeight = (iArr[1] - linearLayout.getMeasuredHeight()) - cm.M(2.0f);
        }
        tvaVar.D2.showAtLocation(ln3Var, 51, cm.M(8.0f) + ((ln3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), measuredHeight);
        tvaVar.D2.b();
        try {
            ln3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    @Override
    public final boolean onLongClick(android.view.View r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.au.onLongClick(android.view.View):boolean");
    }
}
