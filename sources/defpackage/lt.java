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
        final yja yjaVar = (yja) this.b;
        bk3 bk3Var = yjaVar.k1;
        boolean z = yjaVar.Y1;
        Activity activity = yjaVar.X1;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(yjaVar.getContext());
        linearLayout.setOrientation(1);
        if (yjaVar.E1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, yjaVar.H0);
            if (z) {
                uub.h(wtb.Wg, yjaVar.H0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new hja(yjaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new sia(yjaVar, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final a8 a8Var = new a8(1, yjaVar.H0, yjaVar.getContext(), true, false);
            if (z) {
                a8Var.setTextColor(wtb.v0(wtb.eh, yjaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var, sye.o(-1, 48));
            a8Var.j(of6.M0(2131745046, null), 0, null);
            yjaVar.z2 = true;
            a8Var.setChecked(true);
            final a8 a8Var2 = new a8(1, yjaVar.H0, yjaVar.getContext(), false, true);
            if (z) {
                a8Var2.setTextColor(wtb.v0(wtb.eh, yjaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, sye.o(-1, 48));
            a8Var2.j(of6.M0(2131749054, null), 0, null);
            a8Var2.setChecked(!yjaVar.z2);
            a8Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    a8 a8Var3 = a8Var2;
                    a8 a8Var4 = a8Var;
                    yja yjaVar2 = yjaVar;
                    switch (b) {
                        case 0:
                            yjaVar2.z2 = true;
                            a8Var4.setChecked(true);
                            a8Var3.setChecked(!yjaVar2.z2);
                            return;
                        default:
                            yjaVar2.z2 = false;
                            a8Var4.setChecked(false);
                            a8Var3.setChecked(!yjaVar2.z2);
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
                    yja yjaVar2 = yjaVar;
                    switch (b) {
                        case 0:
                            yjaVar2.z2 = true;
                            a8Var4.setChecked(true);
                            a8Var3.setChecked(!yjaVar2.z2);
                            return;
                        default:
                            yjaVar2.z2 = false;
                            a8Var4.setChecked(false);
                            a8Var3.setChecked(!yjaVar2.z2);
                            return;
                    }
                }
            });
            yja.L0(actionBarPopupWindow$ActionBarPopupWindowLayout, wtb.I5, yjaVar.H0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, sye.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, yjaVar.H0);
        if (z) {
            uub.h(wtb.Wg, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new hja(yjaVar, (byte) 1));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new sia(yjaVar, (byte) 3));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        a8 a8Var3 = new a8(0, yjaVar.H0, yjaVar.getContext(), true, true);
        if (z) {
            a8Var3.setTextColor(wtb.v0(wtb.eh, yjaVar.H0));
            a8Var3.setIconColor(wtb.v0(wtb.H6, yjaVar.H0));
        }
        a8Var3.j(of6.M0(2131745298, null), 2131231515, null);
        a8Var3.setMinimumWidth(ol.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(a8Var3, sye.o(-1, 48));
        a8Var3.setOnClickListener(new ria(yjaVar, (byte) 2));
        a8 a8Var4 = new a8(0, yjaVar.H0, yjaVar.getContext(), true, true);
        if (z) {
            a8Var4.setTextColor(wtb.v0(wtb.eh, yjaVar.H0));
            a8Var4.setIconColor(wtb.v0(wtb.H6, yjaVar.H0));
        }
        a8Var4.j(of6.M0(2131745316, null), 2131232366, null);
        a8Var4.setMinimumWidth(ol.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(a8Var4, sye.o(-1, 48));
        a8Var4.setOnClickListener(new ria(yjaVar, (byte) 3));
        yja.L0(actionBarPopupWindow$ActionBarPopupWindowLayout2, wtb.I5, yjaVar.H0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, sye.o(-1, -2));
        m8 m8Var = new m8(linearLayout, -2, -2);
        yjaVar.A2 = m8Var;
        m8Var.b = false;
        m8Var.setAnimationStyle(2131755193);
        yjaVar.A2.setOutsideTouchable(true);
        yjaVar.A2.setClippingEnabled(true);
        yjaVar.A2.setInputMethodMode(2);
        yjaVar.A2.setSoftInputMode(0);
        yjaVar.A2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = lka.a;
        SharedPreferences.Editor edit = yg7.e1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), Integer.MIN_VALUE));
        yjaVar.A2.setFocusable(true);
        int[] iArr = new int[2];
        bk3Var.getLocationInWindow(iArr);
        if (yjaVar.d && (bw1Var = yjaVar.W1) != null && bw1Var.m1.getMeasuredHeight() > ol.M(58.0f)) {
            measuredHeight = bk3Var.getMeasuredHeight() + iArr[1];
        } else {
            measuredHeight = (iArr[1] - linearLayout.getMeasuredHeight()) - ol.M(2.0f);
        }
        yjaVar.A2.showAtLocation(bk3Var, 51, ol.M(8.0f) + ((bk3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), measuredHeight);
        yjaVar.A2.b();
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
