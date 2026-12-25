package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class av implements View.OnLongClickListener {
    public final byte a;
    public final Object b;

    public av(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(View view) {
        int measuredHeight;
        wx1 wx1Var;
        final jwa jwaVar = (jwa) this.b;
        oo3 oo3Var = jwaVar.n1;
        boolean z = jwaVar.b2;
        Activity activity = jwaVar.a2;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(jwaVar.getContext());
        linearLayout.setOrientation(1);
        if (jwaVar.H1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, jwaVar.K0);
            if (z) {
                f8c.h(d7c.Og, jwaVar.K0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new sva(jwaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new eva(jwaVar, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final c8 c8Var = new c8(1, jwaVar.K0, jwaVar.getContext(), true, false);
            if (z) {
                c8Var.setTextColor(d7c.u0(d7c.Wg, jwaVar.K0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var, eff.o(-1, 48));
            c8Var.k(uo6.M0(2131744887, null), 0, null);
            jwaVar.C2 = true;
            c8Var.setChecked(true);
            final c8 c8Var2 = new c8(1, jwaVar.K0, jwaVar.getContext(), false, true);
            if (z) {
                c8Var2.setTextColor(d7c.u0(d7c.Wg, jwaVar.K0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, eff.o(-1, 48));
            c8Var2.k(uo6.M0(2131748950, null), 0, null);
            c8Var2.setChecked(!jwaVar.C2);
            c8Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    jwa jwaVar2 = jwaVar;
                    switch (b) {
                        case 0:
                            jwaVar2.C2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!jwaVar2.C2);
                            return;
                        default:
                            jwaVar2.C2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!jwaVar2.C2);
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
                    jwa jwaVar2 = jwaVar;
                    switch (b) {
                        case 0:
                            jwaVar2.C2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!jwaVar2.C2);
                            return;
                        default:
                            jwaVar2.C2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!jwaVar2.C2);
                            return;
                    }
                }
            });
            jwa.M0(actionBarPopupWindow$ActionBarPopupWindowLayout, d7c.C5, jwaVar.K0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, eff.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, jwaVar.K0);
        if (z) {
            f8c.h(d7c.Og, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new sva(jwaVar, (byte) 1));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new eva(jwaVar, (byte) 3));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        c8 c8Var3 = new c8(0, jwaVar.K0, jwaVar.getContext(), true, true);
        if (z) {
            c8Var3.setTextColor(d7c.u0(d7c.Wg, jwaVar.K0));
            c8Var3.setIconColor(d7c.u0(d7c.B6, jwaVar.K0));
        }
        c8Var3.k(uo6.M0(2131745139, null), 2131231518, null);
        c8Var3.setMinimumWidth(cn.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var3, eff.o(-1, 48));
        c8Var3.setOnClickListener(new dva(jwaVar, (byte) 2));
        c8 c8Var4 = new c8(0, jwaVar.K0, jwaVar.getContext(), true, true);
        if (z) {
            c8Var4.setTextColor(d7c.u0(d7c.Wg, jwaVar.K0));
            c8Var4.setIconColor(d7c.u0(d7c.B6, jwaVar.K0));
        }
        c8Var4.k(uo6.M0(2131745157, null), 2131232373, null);
        c8Var4.setMinimumWidth(cn.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var4, eff.o(-1, 48));
        c8Var4.setOnClickListener(new dva(jwaVar, (byte) 3));
        jwa.M0(actionBarPopupWindow$ActionBarPopupWindowLayout2, d7c.C5, jwaVar.K0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, eff.o(-1, -2));
        o8 o8Var = new o8(linearLayout, -2, -2);
        jwaVar.D2 = o8Var;
        o8Var.b = false;
        o8Var.setAnimationStyle(2131755193);
        jwaVar.D2.setOutsideTouchable(true);
        jwaVar.D2.setClippingEnabled(true);
        jwaVar.D2.setInputMethodMode(2);
        jwaVar.D2.setSoftInputMode(0);
        jwaVar.D2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = xwa.a;
        SharedPreferences.Editor edit = cq7.g1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), Integer.MIN_VALUE));
        jwaVar.D2.setFocusable(true);
        int[] iArr = new int[2];
        oo3Var.getLocationInWindow(iArr);
        if (jwaVar.d && (wx1Var = jwaVar.Z1) != null && wx1Var.q1.getMeasuredHeight() > cn.M(58.0f)) {
            measuredHeight = oo3Var.getMeasuredHeight() + iArr[1];
        } else {
            measuredHeight = (iArr[1] - linearLayout.getMeasuredHeight()) - cn.M(2.0f);
        }
        jwaVar.D2.showAtLocation(oo3Var, 51, cn.M(8.0f) + ((oo3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), measuredHeight);
        jwaVar.D2.b();
        try {
            oo3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    @Override
    public final boolean onLongClick(android.view.View r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.av.onLongClick(android.view.View):boolean");
    }
}
