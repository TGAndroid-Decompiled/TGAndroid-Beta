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
        final rma rmaVar = (rma) this.b;
        ll3 ll3Var = rmaVar.n1;
        boolean z = rmaVar.b2;
        Activity activity = rmaVar.a2;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(rmaVar.getContext());
        linearLayout.setOrientation(1);
        if (rmaVar.H1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, rmaVar.K0);
            if (z) {
                cke.h(aje.Og, rmaVar.K0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new ama(rmaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new mla(rmaVar, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final a8 a8Var = new a8(1, rmaVar.K0, rmaVar.getContext(), true, false);
            if (z) {
                a8Var.setTextColor(aje.u0(aje.Wg, rmaVar.K0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var, nqh.o(-1, 48));
            a8Var.k(ki6.M0(2131744887, null), 0, null);
            rmaVar.C2 = true;
            a8Var.setChecked(true);
            final a8 a8Var2 = new a8(1, rmaVar.K0, rmaVar.getContext(), false, true);
            if (z) {
                a8Var2.setTextColor(aje.u0(aje.Wg, rmaVar.K0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, nqh.o(-1, 48));
            a8Var2.k(ki6.M0(2131748950, null), 0, null);
            a8Var2.setChecked(!rmaVar.C2);
            a8Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    a8 a8Var3 = a8Var2;
                    a8 a8Var4 = a8Var;
                    rma rmaVar2 = rmaVar;
                    switch (b) {
                        case 0:
                            rmaVar2.C2 = true;
                            a8Var4.setChecked(true);
                            a8Var3.setChecked(!rmaVar2.C2);
                            return;
                        default:
                            rmaVar2.C2 = false;
                            a8Var4.setChecked(false);
                            a8Var3.setChecked(!rmaVar2.C2);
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
                    rma rmaVar2 = rmaVar;
                    switch (b) {
                        case 0:
                            rmaVar2.C2 = true;
                            a8Var4.setChecked(true);
                            a8Var3.setChecked(!rmaVar2.C2);
                            return;
                        default:
                            rmaVar2.C2 = false;
                            a8Var4.setChecked(false);
                            a8Var3.setChecked(!rmaVar2.C2);
                            return;
                    }
                }
            });
            rma.M0(actionBarPopupWindow$ActionBarPopupWindowLayout, aje.C5, rmaVar.K0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, nqh.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, rmaVar.K0);
        if (z) {
            cke.h(aje.Og, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new ama(rmaVar, (byte) 1));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new mla(rmaVar, (byte) 3));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        a8 a8Var3 = new a8(0, rmaVar.K0, rmaVar.getContext(), true, true);
        if (z) {
            a8Var3.setTextColor(aje.u0(aje.Wg, rmaVar.K0));
            a8Var3.setIconColor(aje.u0(aje.B6, rmaVar.K0));
        }
        a8Var3.k(ki6.M0(2131745139, null), 2131231518, null);
        a8Var3.setMinimumWidth(nm.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(a8Var3, nqh.o(-1, 48));
        a8Var3.setOnClickListener(new lla(rmaVar, (byte) 2));
        a8 a8Var4 = new a8(0, rmaVar.K0, rmaVar.getContext(), true, true);
        if (z) {
            a8Var4.setTextColor(aje.u0(aje.Wg, rmaVar.K0));
            a8Var4.setIconColor(aje.u0(aje.B6, rmaVar.K0));
        }
        a8Var4.k(ki6.M0(2131745157, null), 2131232373, null);
        a8Var4.setMinimumWidth(nm.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(a8Var4, nqh.o(-1, 48));
        a8Var4.setOnClickListener(new lla(rmaVar, (byte) 3));
        rma.M0(actionBarPopupWindow$ActionBarPopupWindowLayout2, aje.C5, rmaVar.K0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, nqh.o(-1, -2));
        m8 m8Var = new m8(linearLayout, -2, -2);
        rmaVar.D2 = m8Var;
        m8Var.b = false;
        m8Var.setAnimationStyle(2131755193);
        rmaVar.D2.setOutsideTouchable(true);
        rmaVar.D2.setClippingEnabled(true);
        rmaVar.D2.setInputMethodMode(2);
        rmaVar.D2.setSoftInputMode(0);
        rmaVar.D2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = fna.a;
        SharedPreferences.Editor edit = gj7.g1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), Integer.MIN_VALUE));
        rmaVar.D2.setFocusable(true);
        int[] iArr = new int[2];
        ll3Var.getLocationInWindow(iArr);
        if (rmaVar.d && (yv1Var = rmaVar.Z1) != null && yv1Var.q1.getMeasuredHeight() > nm.M(58.0f)) {
            measuredHeight = ll3Var.getMeasuredHeight() + iArr[1];
        } else {
            measuredHeight = (iArr[1] - linearLayout.getMeasuredHeight()) - nm.M(2.0f);
        }
        rmaVar.D2.showAtLocation(ll3Var, 51, nm.M(8.0f) + ((ll3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), measuredHeight);
        rmaVar.D2.b();
        try {
            ll3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    @Override
    public final boolean onLongClick(android.view.View r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ku.onLongClick(android.view.View):boolean");
    }
}
