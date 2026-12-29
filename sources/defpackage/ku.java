package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class ku implements View.OnLongClickListener {
    public final byte a;
    public final Object b;

    public ku(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(View view) {
        int measuredHeight;
        yv1 yv1Var;
        final noa noaVar = (noa) this.b;
        ml3 ml3Var = noaVar.n1;
        boolean z = noaVar.b2;
        Activity activity = noaVar.a2;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(noaVar.getContext());
        linearLayout.setOrientation(1);
        if (noaVar.H1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, noaVar.K0);
            if (z) {
                ane.h(yle.Og, noaVar.K0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new wna(noaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new ina(noaVar, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final a8 a8Var = new a8(1, noaVar.K0, noaVar.getContext(), true, false);
            if (z) {
                a8Var.setTextColor(yle.u0(yle.Wg, noaVar.K0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var, euh.o(-1, 48));
            a8Var.k(fj6.M0(2131744854, null), 0, null);
            noaVar.C2 = true;
            a8Var.setChecked(true);
            final a8 a8Var2 = new a8(1, noaVar.K0, noaVar.getContext(), false, true);
            if (z) {
                a8Var2.setTextColor(yle.u0(yle.Wg, noaVar.K0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, euh.o(-1, 48));
            a8Var2.k(fj6.M0(2131748950, null), 0, null);
            a8Var2.setChecked(!noaVar.C2);
            a8Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    a8 a8Var3 = a8Var2;
                    a8 a8Var4 = a8Var;
                    noa noaVar2 = noaVar;
                    switch (b) {
                        case 0:
                            noaVar2.C2 = true;
                            a8Var4.setChecked(true);
                            a8Var3.setChecked(!noaVar2.C2);
                            return;
                        default:
                            noaVar2.C2 = false;
                            a8Var4.setChecked(false);
                            a8Var3.setChecked(!noaVar2.C2);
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
                    noa noaVar2 = noaVar;
                    switch (b) {
                        case 0:
                            noaVar2.C2 = true;
                            a8Var4.setChecked(true);
                            a8Var3.setChecked(!noaVar2.C2);
                            return;
                        default:
                            noaVar2.C2 = false;
                            a8Var4.setChecked(false);
                            a8Var3.setChecked(!noaVar2.C2);
                            return;
                    }
                }
            });
            noa.M0(actionBarPopupWindow$ActionBarPopupWindowLayout, yle.C5, noaVar.K0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, euh.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, noaVar.K0);
        if (z) {
            ane.h(yle.Og, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new wna(noaVar, (byte) 1));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new ina(noaVar, (byte) 3));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        a8 a8Var3 = new a8(0, noaVar.K0, noaVar.getContext(), true, true);
        if (z) {
            a8Var3.setTextColor(yle.u0(yle.Wg, noaVar.K0));
            a8Var3.setIconColor(yle.u0(yle.B6, noaVar.K0));
        }
        a8Var3.k(fj6.M0(2131745106, null), 2131231518, null);
        a8Var3.setMinimumWidth(nm.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(a8Var3, euh.o(-1, 48));
        a8Var3.setOnClickListener(new hna(noaVar, (byte) 2));
        a8 a8Var4 = new a8(0, noaVar.K0, noaVar.getContext(), true, true);
        if (z) {
            a8Var4.setTextColor(yle.u0(yle.Wg, noaVar.K0));
            a8Var4.setIconColor(yle.u0(yle.B6, noaVar.K0));
        }
        a8Var4.k(fj6.M0(2131745124, null), 2131232373, null);
        a8Var4.setMinimumWidth(nm.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(a8Var4, euh.o(-1, 48));
        a8Var4.setOnClickListener(new hna(noaVar, (byte) 3));
        noa.M0(actionBarPopupWindow$ActionBarPopupWindowLayout2, yle.C5, noaVar.K0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, euh.o(-1, -2));
        m8 m8Var = new m8(linearLayout, -2, -2);
        noaVar.D2 = m8Var;
        m8Var.b = false;
        m8Var.setAnimationStyle(2131755193);
        noaVar.D2.setOutsideTouchable(true);
        noaVar.D2.setClippingEnabled(true);
        noaVar.D2.setInputMethodMode(2);
        noaVar.D2.setSoftInputMode(0);
        noaVar.D2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = apa.a;
        SharedPreferences.Editor edit = mk7.g1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), Integer.MIN_VALUE));
        noaVar.D2.setFocusable(true);
        int[] iArr = new int[2];
        ml3Var.getLocationInWindow(iArr);
        if (noaVar.d && (yv1Var = noaVar.Z1) != null && yv1Var.q1.getMeasuredHeight() > nm.M(58.0f)) {
            measuredHeight = ml3Var.getMeasuredHeight() + iArr[1];
        } else {
            measuredHeight = (iArr[1] - linearLayout.getMeasuredHeight()) - nm.M(2.0f);
        }
        noaVar.D2.showAtLocation(ml3Var, 51, nm.M(8.0f) + ((ml3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), measuredHeight);
        noaVar.D2.b();
        try {
            ml3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    @Override
    public final boolean onLongClick(android.view.View r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ku.onLongClick(android.view.View):boolean");
    }
}
