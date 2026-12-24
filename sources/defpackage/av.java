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
        yx1 yx1Var;
        final jxa jxaVar = (jxa) this.b;
        qo3 qo3Var = jxaVar.n1;
        boolean z = jxaVar.b2;
        Activity activity = jxaVar.a2;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(jxaVar.getContext());
        linearLayout.setOrientation(1);
        if (jxaVar.H1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, jxaVar.K0);
            if (z) {
                n9c.h(l8c.Og, jxaVar.K0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new swa(jxaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new ewa(jxaVar, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final c8 c8Var = new c8(1, jxaVar.K0, jxaVar.getContext(), true, false);
            if (z) {
                c8Var.setTextColor(l8c.u0(l8c.Wg, jxaVar.K0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var, mgf.o(-1, 48));
            c8Var.k(xo6.M0(2131744884, null), 0, null);
            jxaVar.C2 = true;
            c8Var.setChecked(true);
            final c8 c8Var2 = new c8(1, jxaVar.K0, jxaVar.getContext(), false, true);
            if (z) {
                c8Var2.setTextColor(l8c.u0(l8c.Wg, jxaVar.K0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, mgf.o(-1, 48));
            c8Var2.k(xo6.M0(2131748947, null), 0, null);
            c8Var2.setChecked(!jxaVar.C2);
            c8Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    jxa jxaVar2 = jxaVar;
                    switch (b) {
                        case 0:
                            jxaVar2.C2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!jxaVar2.C2);
                            return;
                        default:
                            jxaVar2.C2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!jxaVar2.C2);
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
                    jxa jxaVar2 = jxaVar;
                    switch (b) {
                        case 0:
                            jxaVar2.C2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!jxaVar2.C2);
                            return;
                        default:
                            jxaVar2.C2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!jxaVar2.C2);
                            return;
                    }
                }
            });
            jxa.M0(actionBarPopupWindow$ActionBarPopupWindowLayout, l8c.C5, jxaVar.K0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, mgf.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, jxaVar.K0);
        if (z) {
            n9c.h(l8c.Og, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new swa(jxaVar, (byte) 1));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new ewa(jxaVar, (byte) 3));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        c8 c8Var3 = new c8(0, jxaVar.K0, jxaVar.getContext(), true, true);
        if (z) {
            c8Var3.setTextColor(l8c.u0(l8c.Wg, jxaVar.K0));
            c8Var3.setIconColor(l8c.u0(l8c.B6, jxaVar.K0));
        }
        c8Var3.k(xo6.M0(2131745136, null), 2131231518, null);
        c8Var3.setMinimumWidth(cn.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var3, mgf.o(-1, 48));
        c8Var3.setOnClickListener(new dwa(jxaVar, (byte) 2));
        c8 c8Var4 = new c8(0, jxaVar.K0, jxaVar.getContext(), true, true);
        if (z) {
            c8Var4.setTextColor(l8c.u0(l8c.Wg, jxaVar.K0));
            c8Var4.setIconColor(l8c.u0(l8c.B6, jxaVar.K0));
        }
        c8Var4.k(xo6.M0(2131745154, null), 2131232373, null);
        c8Var4.setMinimumWidth(cn.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var4, mgf.o(-1, 48));
        c8Var4.setOnClickListener(new dwa(jxaVar, (byte) 3));
        jxa.M0(actionBarPopupWindow$ActionBarPopupWindowLayout2, l8c.C5, jxaVar.K0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, mgf.o(-1, -2));
        o8 o8Var = new o8(linearLayout, -2, -2);
        jxaVar.D2 = o8Var;
        o8Var.b = false;
        o8Var.setAnimationStyle(2131755193);
        jxaVar.D2.setOutsideTouchable(true);
        jxaVar.D2.setClippingEnabled(true);
        jxaVar.D2.setInputMethodMode(2);
        jxaVar.D2.setSoftInputMode(0);
        jxaVar.D2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = yxa.a;
        SharedPreferences.Editor edit = pq7.f1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), Integer.MIN_VALUE));
        jxaVar.D2.setFocusable(true);
        int[] iArr = new int[2];
        qo3Var.getLocationInWindow(iArr);
        if (jxaVar.d && (yx1Var = jxaVar.Z1) != null && yx1Var.q1.getMeasuredHeight() > cn.M(58.0f)) {
            measuredHeight = qo3Var.getMeasuredHeight() + iArr[1];
        } else {
            measuredHeight = (iArr[1] - linearLayout.getMeasuredHeight()) - cn.M(2.0f);
        }
        jxaVar.D2.showAtLocation(qo3Var, 51, cn.M(8.0f) + ((qo3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), measuredHeight);
        jxaVar.D2.b();
        try {
            qo3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    @Override
    public final boolean onLongClick(android.view.View r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.av.onLongClick(android.view.View):boolean");
    }
}
