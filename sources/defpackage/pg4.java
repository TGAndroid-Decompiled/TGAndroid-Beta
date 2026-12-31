package defpackage;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class pg4 implements View.OnClickListener {
    public final byte a;
    public final yg4 b;

    public pg4(yg4 yg4Var, byte b) {
        this.a = b;
        this.b = yg4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        yg4 yg4Var = this.b;
        switch (b) {
            case 0:
                String str = yg4Var.s;
                if (str != null) {
                    pm.g(str);
                    j41.b0(yg4Var.r).i(rf6.M0(2131748557, null)).j();
                    return;
                }
                return;
            case 1:
                yg4 yg4Var2 = this.b;
                FrameLayout frameLayout = yg4Var2.a;
                if (frameLayout.getBackground() instanceof RippleDrawable) {
                    frameLayout.getBackground().setState(new int[]{16842919, 16842910});
                    yg4Var2.postDelayed(new xx3(yg4Var2, (byte) 26), 180L);
                }
                float[] fArr = yg4Var2.H;
                if (yg4Var2.y == null && yg4Var2.s != null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(yg4Var2.getContext(), null);
                    c8 c8Var = new c8(yg4Var2.getContext(), true, false);
                    c8Var.k(rf6.M0(2131751187, null), 2131232131, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var, g2i.o(-1, 48));
                    c8Var.setOnClickListener(new pg4(yg4Var2, (byte) 4));
                    c8 c8Var2 = new c8(yg4Var2.getContext(), false, false);
                    c8Var2.k(rf6.M0(2131750352, null), 2131232335, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, g2i.o(-1, 48));
                    c8Var2.setOnClickListener(new pg4(yg4Var2, (byte) 5));
                    c8 c8Var3 = new c8(yg4Var2.getContext(), false, true);
                    c8Var3.k(rf6.M0(2131751457, null), 2131232123, null);
                    int i = ave.j7;
                    c8Var3.c(i, i);
                    c8Var3.i(0.12f, i);
                    c8Var3.setOnClickListener(new pg4(yg4Var2, (byte) 6));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var3, g2i.o(-1, 48));
                    FrameLayout overlayContainerView = yg4Var2.r.getParentLayout().getOverlayContainerView();
                    if (overlayContainerView != null) {
                        yg4.a(frameLayout, overlayContainerView, fArr);
                        float f = fArr[1];
                        i91 i91Var = new i91(yg4Var2, yg4Var2.getContext(), overlayContainerView, (byte) 6);
                        jb jbVar = new jb(i91Var, (byte) 3);
                        overlayContainerView.getViewTreeObserver().addOnPreDrawListener(jbVar);
                        overlayContainerView.addView(i91Var, g2i.c(-1.0f, -1));
                        float f2 = 0.0f;
                        i91Var.setAlpha(0.0f);
                        i91Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), 0));
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        yg4Var2.y = o8Var;
                        o8Var.setOnDismissListener(new rg4(yg4Var2, i91Var, overlayContainerView, jbVar, (byte) 0));
                        yg4Var2.y.setOutsideTouchable(true);
                        yg4Var2.y.setFocusable(true);
                        yg4Var2.y.setBackgroundDrawable(new ColorDrawable(0));
                        yg4Var2.y.setAnimationStyle(2131755192);
                        yg4Var2.y.setInputMethodMode(2);
                        yg4Var2.y.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new et3(yg4Var2, (byte) 22));
                        if (pm.S1()) {
                            f += overlayContainerView.getPaddingTop();
                            f2 = 0.0f - overlayContainerView.getPaddingLeft();
                        }
                        yg4Var2.y.showAtLocation(overlayContainerView, 0, (int) (overlayContainerView.getX() + ((overlayContainerView.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - pm.M(16.0f)) + f2), (int) (overlayContainerView.getY() + f + frameLayout.getMeasuredHeight()));
                        return;
                    }
                    return;
                }
                return;
            case 2:
                String str2 = yg4Var.s;
                if (str2 != null) {
                    pm.g(str2);
                    j41.b0(yg4Var.r).i(rf6.M0(2131748557, null)).j();
                    return;
                }
                return;
            case 3:
                if (yg4Var.s != null) {
                    try {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.putExtra("android.intent.extra.TEXT", yg4Var.s);
                        yg4Var.r.startActivityForResult(Intent.createChooser(intent, rf6.M0(2131748752, null)), 500);
                        return;
                    } catch (Exception e) {
                        qe4.g(e, true);
                        return;
                    }
                }
                return;
            case 4:
                yg4 yg4Var3 = this.b;
                o8 o8Var2 = yg4Var3.y;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                }
                zg4 zg4Var = (zg4) yg4Var3.I.d;
                oxb oxbVar = zg4Var.d;
                if (oxbVar != null && oxbVar.url != null) {
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(yg4Var3.getContext());
                    editTextBoldCursor.setBackgroundDrawable(ave.R(yg4Var3.getContext()));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yg4Var3.getContext());
                    int i2 = ave.B5;
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.M = i2;
                    bfVar.V = rf6.M0(2131750687, null);
                    alertDialog$Builder.g(rf6.M0(2131752532, null), new tg4(editTextBoldCursor, (byte) 0));
                    LinearLayout linearLayout = new LinearLayout(yg4Var3.getContext());
                    linearLayout.setOrientation(1);
                    alertDialog$Builder.n(linearLayout);
                    editTextBoldCursor.setTextSize(1, 16.0f);
                    int i3 = ave.d5;
                    bwe.X(editTextBoldCursor, i3, null);
                    editTextBoldCursor.setMaxLines(1);
                    editTextBoldCursor.setLines(1);
                    editTextBoldCursor.setInputType(16385);
                    editTextBoldCursor.setGravity(51);
                    editTextBoldCursor.setSingleLine(true);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setHint(zg4Var.c.b);
                    bwe.D(editTextBoldCursor, ave.n5, null);
                    bwe.l(editTextBoldCursor, 30, i3, null);
                    editTextBoldCursor.setCursorSize(pm.M(20.0f));
                    editTextBoldCursor.setCursorWidth(1.5f);
                    editTextBoldCursor.setPadding(0, pm.M(4.0f), 0, 0);
                    linearLayout.addView(editTextBoldCursor, g2i.t(-1, 36, 51, 24, 6, 24, 0));
                    editTextBoldCursor.setOnEditorActionListener(new ug4(alertDialog$Builder, (byte) 0));
                    editTextBoldCursor.addTextChangedListener(new xg4(editTextBoldCursor, (byte) 0));
                    if (!TextUtils.isEmpty(oxbVar.title)) {
                        editTextBoldCursor.setText(oxbVar.title);
                        editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    }
                    alertDialog$Builder.j(rf6.M0(2131745475, null), new qu2(yg4Var3, editTextBoldCursor, alertDialog$Builder, false, (byte) 11));
                    bfVar.setOnShowListener(new vg4(editTextBoldCursor, (byte) 0));
                    bfVar.setOnDismissListener(new wg4(editTextBoldCursor, (byte) 0));
                    bfVar.show();
                    bfVar.p(ave.v0(null, i3, false));
                    editTextBoldCursor.requestFocus();
                    return;
                }
                return;
            case 5:
                o8 o8Var3 = yg4Var.y;
                if (o8Var3 != null) {
                    o8Var3.d(true);
                }
                if (yg4Var.s != null) {
                    j39 j39Var = new j39(yg4Var.getContext(), rf6.M0(2131748812, null), yg4Var.s, rf6.M0(2131746037, null), false);
                    j39Var.y0();
                    j39Var.show();
                    return;
                }
                return;
            default:
                o8 o8Var4 = yg4Var.y;
                if (o8Var4 != null) {
                    o8Var4.d(true);
                }
                ?? tLMethod = new TLMethod();
                ?? tLObject = new TLObject();
                tLMethod.chatlist = tLObject;
                zg4 zg4Var2 = (zg4) yg4Var.I.d;
                tLObject.filter_id = zg4Var2.c.a;
                tLMethod.slug = zg4Var2.l0();
                bf bfVar2 = new bf(3, null, yg4Var.getContext());
                bfVar2.r(180L);
                zg4Var2.getConnectionsManager().sendRequest(tLMethod, new sy3(yg4Var, bfVar2, (byte) 2));
                return;
        }
    }
}
