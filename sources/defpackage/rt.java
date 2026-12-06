package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class rt implements View.OnLongClickListener {
    public final byte a;
    public final Object b;

    public rt(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(View view) {
        int measuredHeight;
        gw1 gw1Var;
        final qla qlaVar = (qla) this.b;
        hk3 hk3Var = qlaVar.k1;
        boolean z = qlaVar.Y1;
        Activity activity = qlaVar.X1;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(qlaVar.getContext());
        linearLayout.setOrientation(1);
        if (qlaVar.E1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, qlaVar.H0);
            if (z) {
                qwb.h(svb.Ug, qlaVar.H0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new zka(qlaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new lka(qlaVar, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final c8 c8Var = new c8(1, qlaVar.H0, qlaVar.getContext(), true, false);
            if (z) {
                c8Var.setTextColor(svb.w0(svb.ch, qlaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var, n0f.o(-1, 48));
            c8Var.k(fg6.M0(2131745004, null), 0, null);
            qlaVar.z2 = true;
            c8Var.setChecked(true);
            final c8 c8Var2 = new c8(1, qlaVar.H0, qlaVar.getContext(), false, true);
            if (z) {
                c8Var2.setTextColor(svb.w0(svb.ch, qlaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, n0f.o(-1, 48));
            c8Var2.k(fg6.M0(2131749055, null), 0, null);
            c8Var2.setChecked(!qlaVar.z2);
            c8Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    qla qlaVar2 = qlaVar;
                    switch (b) {
                        case 0:
                            qlaVar2.z2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!qlaVar2.z2);
                            return;
                        default:
                            qlaVar2.z2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!qlaVar2.z2);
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
                    qla qlaVar2 = qlaVar;
                    switch (b) {
                        case 0:
                            qlaVar2.z2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!qlaVar2.z2);
                            return;
                        default:
                            qlaVar2.z2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!qlaVar2.z2);
                            return;
                    }
                }
            });
            qla.L0(actionBarPopupWindow$ActionBarPopupWindowLayout, svb.I5, qlaVar.H0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, n0f.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, qlaVar.H0);
        if (z) {
            qwb.h(svb.Ug, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new zka(qlaVar, (byte) 1));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new lka(qlaVar, (byte) 3));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        c8 c8Var3 = new c8(0, qlaVar.H0, qlaVar.getContext(), true, true);
        if (z) {
            c8Var3.setTextColor(svb.w0(svb.ch, qlaVar.H0));
            c8Var3.setIconColor(svb.w0(svb.H6, qlaVar.H0));
        }
        c8Var3.k(fg6.M0(2131745256, null), 2131231515, null);
        c8Var3.setMinimumWidth(ul.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var3, n0f.o(-1, 48));
        c8Var3.setOnClickListener(new kka(qlaVar, (byte) 2));
        c8 c8Var4 = new c8(0, qlaVar.H0, qlaVar.getContext(), true, true);
        if (z) {
            c8Var4.setTextColor(svb.w0(svb.ch, qlaVar.H0));
            c8Var4.setIconColor(svb.w0(svb.H6, qlaVar.H0));
        }
        c8Var4.k(fg6.M0(2131745274, null), 2131232366, null);
        c8Var4.setMinimumWidth(ul.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var4, n0f.o(-1, 48));
        c8Var4.setOnClickListener(new kka(qlaVar, (byte) 3));
        qla.L0(actionBarPopupWindow$ActionBarPopupWindowLayout2, svb.I5, qlaVar.H0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, n0f.o(-1, -2));
        o8 o8Var = new o8(linearLayout, -2, -2);
        qlaVar.A2 = o8Var;
        o8Var.b = false;
        o8Var.setAnimationStyle(2131755193);
        qlaVar.A2.setOutsideTouchable(true);
        qlaVar.A2.setClippingEnabled(true);
        qlaVar.A2.setInputMethodMode(2);
        qlaVar.A2.setSoftInputMode(0);
        qlaVar.A2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = fma.a;
        SharedPreferences.Editor edit = qh7.e1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), Integer.MIN_VALUE));
        qlaVar.A2.setFocusable(true);
        int[] iArr = new int[2];
        hk3Var.getLocationInWindow(iArr);
        if (qlaVar.d && (gw1Var = qlaVar.W1) != null && gw1Var.m1.getMeasuredHeight() > ul.M(58.0f)) {
            measuredHeight = hk3Var.getMeasuredHeight() + iArr[1];
        } else {
            measuredHeight = (iArr[1] - linearLayout.getMeasuredHeight()) - ul.M(2.0f);
        }
        qlaVar.A2.showAtLocation(hk3Var, 51, ul.M(8.0f) + ((hk3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), measuredHeight);
        qlaVar.A2.b();
        try {
            hk3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    @Override
    public final boolean onLongClick(android.view.View r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rt.onLongClick(android.view.View):boolean");
    }
}
