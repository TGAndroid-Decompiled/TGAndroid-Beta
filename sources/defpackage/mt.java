package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class mt implements View.OnLongClickListener {
    public final byte a;
    public final Object b;

    public mt(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(View view) {
        int measuredHeight;
        bw1 bw1Var;
        final fla flaVar = (fla) this.b;
        bk3 bk3Var = flaVar.k1;
        boolean z = flaVar.Y1;
        Activity activity = flaVar.X1;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(flaVar.getContext());
        linearLayout.setOrientation(1);
        if (flaVar.E1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, flaVar.H0);
            if (z) {
                jwb.h(lvb.Wg, flaVar.H0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new oka(flaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new aka(flaVar, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final b8 b8Var = new b8(1, flaVar.H0, flaVar.getContext(), true, false);
            if (z) {
                b8Var.setTextColor(lvb.v0(lvb.eh, flaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(b8Var, j0f.o(-1, 48));
            b8Var.j(ag6.M0(2131745003, null), 0, null);
            flaVar.z2 = true;
            b8Var.setChecked(true);
            final b8 b8Var2 = new b8(1, flaVar.H0, flaVar.getContext(), false, true);
            if (z) {
                b8Var2.setTextColor(lvb.v0(lvb.eh, flaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(b8Var2, j0f.o(-1, 48));
            b8Var2.j(ag6.M0(2131749054, null), 0, null);
            b8Var2.setChecked(!flaVar.z2);
            b8Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    b8 b8Var3 = b8Var2;
                    b8 b8Var4 = b8Var;
                    fla flaVar2 = flaVar;
                    switch (b) {
                        case 0:
                            flaVar2.z2 = true;
                            b8Var4.setChecked(true);
                            b8Var3.setChecked(!flaVar2.z2);
                            return;
                        default:
                            flaVar2.z2 = false;
                            b8Var4.setChecked(false);
                            b8Var3.setChecked(!flaVar2.z2);
                            return;
                    }
                }
            });
            b8Var2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    b8 b8Var3 = b8Var2;
                    b8 b8Var4 = b8Var;
                    fla flaVar2 = flaVar;
                    switch (b) {
                        case 0:
                            flaVar2.z2 = true;
                            b8Var4.setChecked(true);
                            b8Var3.setChecked(!flaVar2.z2);
                            return;
                        default:
                            flaVar2.z2 = false;
                            b8Var4.setChecked(false);
                            b8Var3.setChecked(!flaVar2.z2);
                            return;
                    }
                }
            });
            fla.L0(actionBarPopupWindow$ActionBarPopupWindowLayout, lvb.I5, flaVar.H0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, j0f.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, flaVar.H0);
        if (z) {
            jwb.h(lvb.Wg, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new oka(flaVar, (byte) 1));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new aka(flaVar, (byte) 3));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        b8 b8Var3 = new b8(0, flaVar.H0, flaVar.getContext(), true, true);
        if (z) {
            b8Var3.setTextColor(lvb.v0(lvb.eh, flaVar.H0));
            b8Var3.setIconColor(lvb.v0(lvb.H6, flaVar.H0));
        }
        b8Var3.j(ag6.M0(2131745255, null), 2131231515, null);
        b8Var3.setMinimumWidth(pl.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(b8Var3, j0f.o(-1, 48));
        b8Var3.setOnClickListener(new zja(flaVar, (byte) 2));
        b8 b8Var4 = new b8(0, flaVar.H0, flaVar.getContext(), true, true);
        if (z) {
            b8Var4.setTextColor(lvb.v0(lvb.eh, flaVar.H0));
            b8Var4.setIconColor(lvb.v0(lvb.H6, flaVar.H0));
        }
        b8Var4.j(ag6.M0(2131745273, null), 2131232366, null);
        b8Var4.setMinimumWidth(pl.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(b8Var4, j0f.o(-1, 48));
        b8Var4.setOnClickListener(new zja(flaVar, (byte) 3));
        fla.L0(actionBarPopupWindow$ActionBarPopupWindowLayout2, lvb.I5, flaVar.H0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, j0f.o(-1, -2));
        n8 n8Var = new n8(linearLayout, -2, -2);
        flaVar.A2 = n8Var;
        n8Var.b = false;
        n8Var.setAnimationStyle(2131755193);
        flaVar.A2.setOutsideTouchable(true);
        flaVar.A2.setClippingEnabled(true);
        flaVar.A2.setInputMethodMode(2);
        flaVar.A2.setSoftInputMode(0);
        flaVar.A2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = tla.a;
        SharedPreferences.Editor edit = kh7.e1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), Integer.MIN_VALUE));
        flaVar.A2.setFocusable(true);
        int[] iArr = new int[2];
        bk3Var.getLocationInWindow(iArr);
        if (flaVar.d && (bw1Var = flaVar.W1) != null && bw1Var.m1.getMeasuredHeight() > pl.M(58.0f)) {
            measuredHeight = bk3Var.getMeasuredHeight() + iArr[1];
        } else {
            measuredHeight = (iArr[1] - linearLayout.getMeasuredHeight()) - pl.M(2.0f);
        }
        flaVar.A2.showAtLocation(bk3Var, 51, pl.M(8.0f) + ((bk3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), measuredHeight);
        flaVar.A2.b();
        try {
            bk3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    @Override
    public final boolean onLongClick(android.view.View r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mt.onLongClick(android.view.View):boolean");
    }
}
