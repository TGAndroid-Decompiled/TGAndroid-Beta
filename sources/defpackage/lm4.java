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
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class lm4 implements View.OnClickListener {
    public final byte a;
    public final um4 b;

    public lm4(um4 um4Var, byte b) {
        this.a = b;
        this.b = um4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        um4 um4Var = this.b;
        switch (b) {
            case 0:
                String str = um4Var.s;
                if (str != null) {
                    an.g(str);
                    x51.b0(um4Var.r).i(qo6.M0(2131748560, null)).j();
                    return;
                }
                return;
            case 1:
                um4 um4Var2 = this.b;
                FrameLayout frameLayout = um4Var2.a;
                if (frameLayout.getBackground() instanceof RippleDrawable) {
                    frameLayout.getBackground().setState(new int[]{16842919, 16842910});
                    um4Var2.postDelayed(new g24(um4Var2, (byte) 27), 180L);
                }
                float[] fArr = um4Var2.H;
                if (um4Var2.y == null && um4Var2.s != null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(um4Var2.getContext(), null);
                    c8 c8Var = new c8(um4Var2.getContext(), true, false);
                    c8Var.k(qo6.M0(2131751187, null), 2131232131, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var, tzg.o(-1, 48));
                    c8Var.setOnClickListener(new lm4(um4Var2, (byte) 4));
                    c8 c8Var2 = new c8(um4Var2.getContext(), false, false);
                    c8Var2.k(qo6.M0(2131750352, null), 2131232335, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, tzg.o(-1, 48));
                    c8Var2.setOnClickListener(new lm4(um4Var2, (byte) 5));
                    c8 c8Var3 = new c8(um4Var2.getContext(), false, true);
                    c8Var3.k(qo6.M0(2131751457, null), 2131232123, null);
                    int i = ord.j7;
                    c8Var3.c(i, i);
                    c8Var3.i(0.12f, i);
                    c8Var3.setOnClickListener(new lm4(um4Var2, (byte) 6));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var3, tzg.o(-1, 48));
                    FrameLayout overlayContainerView = um4Var2.r.getParentLayout().getOverlayContainerView();
                    if (overlayContainerView != null) {
                        om4.a(frameLayout, overlayContainerView, fArr);
                        float f = fArr[1];
                        ya1 ya1Var = new ya1(um4Var2, um4Var2.getContext(), overlayContainerView, (byte) 6);
                        jb jbVar = new jb(ya1Var, (byte) 3);
                        overlayContainerView.getViewTreeObserver().addOnPreDrawListener(jbVar);
                        overlayContainerView.addView(ya1Var, tzg.c(-1.0f, -1));
                        float f2 = 0.0f;
                        ya1Var.setAlpha(0.0f);
                        ya1Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), 0));
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        um4Var2.y = o8Var;
                        o8Var.setOnDismissListener(new mm4(um4Var2, ya1Var, overlayContainerView, jbVar, (byte) 0));
                        um4Var2.y.setOutsideTouchable(true);
                        um4Var2.y.setFocusable(true);
                        um4Var2.y.setBackgroundDrawable(new ColorDrawable(0));
                        um4Var2.y.setAnimationStyle(2131755192);
                        um4Var2.y.setInputMethodMode(2);
                        um4Var2.y.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new ux3(um4Var2, (byte) 22));
                        if (an.S1()) {
                            f += overlayContainerView.getPaddingTop();
                            f2 = 0.0f - overlayContainerView.getPaddingLeft();
                        }
                        um4Var2.y.showAtLocation(overlayContainerView, 0, (int) (overlayContainerView.getX() + ((overlayContainerView.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - an.M(16.0f)) + f2), (int) (overlayContainerView.getY() + f + frameLayout.getMeasuredHeight()));
                        return;
                    }
                    return;
                }
                return;
            case 2:
                String str2 = um4Var.s;
                if (str2 != null) {
                    an.g(str2);
                    x51.b0(um4Var.r).i(qo6.M0(2131748560, null)).j();
                    return;
                }
                return;
            case 3:
                if (um4Var.s != null) {
                    try {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.putExtra("android.intent.extra.TEXT", um4Var.s);
                        um4Var.r.startActivityForResult(Intent.createChooser(intent, qo6.M0(2131748752, null)), 500);
                        return;
                    } catch (Exception e) {
                        mk4.g(e, true);
                        return;
                    }
                }
                return;
            case 4:
                um4 um4Var3 = this.b;
                o8 o8Var2 = um4Var3.y;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                }
                wm4 wm4Var = um4Var3.I.c;
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = wm4Var.d;
                if (tL_exportedChatlistInvite != null && tL_exportedChatlistInvite.url != null) {
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(um4Var3.getContext());
                    editTextBoldCursor.setBackgroundDrawable(ord.R(um4Var3.getContext()));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(um4Var3.getContext());
                    int i2 = ord.B5;
                    df dfVar = alertDialog$Builder.a;
                    dfVar.M = i2;
                    dfVar.V = qo6.M0(2131750687, null);
                    alertDialog$Builder.g(qo6.M0(2131752532, null), new pm4(editTextBoldCursor, (byte) 0));
                    LinearLayout linearLayout = new LinearLayout(um4Var3.getContext());
                    linearLayout.setOrientation(1);
                    alertDialog$Builder.n(linearLayout);
                    editTextBoldCursor.setTextSize(1, 16.0f);
                    int i3 = ord.d5;
                    qsd.X(editTextBoldCursor, i3, null);
                    editTextBoldCursor.setMaxLines(1);
                    editTextBoldCursor.setLines(1);
                    editTextBoldCursor.setInputType(16385);
                    editTextBoldCursor.setGravity(51);
                    editTextBoldCursor.setSingleLine(true);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setHint(wm4Var.c.b);
                    qsd.D(editTextBoldCursor, ord.n5, null);
                    qsd.l(editTextBoldCursor, 30, i3, null);
                    editTextBoldCursor.setCursorSize(an.M(20.0f));
                    editTextBoldCursor.setCursorWidth(1.5f);
                    editTextBoldCursor.setPadding(0, an.M(4.0f), 0, 0);
                    linearLayout.addView(editTextBoldCursor, tzg.t(-1, 36, 51, 24, 6, 24, 0));
                    editTextBoldCursor.setOnEditorActionListener(new qm4(alertDialog$Builder, (byte) 0));
                    editTextBoldCursor.addTextChangedListener(new tm4(editTextBoldCursor, (byte) 0));
                    if (!TextUtils.isEmpty(tL_exportedChatlistInvite.title)) {
                        editTextBoldCursor.setText(tL_exportedChatlistInvite.title);
                        editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    }
                    alertDialog$Builder.j(qo6.M0(2131745508, null), new wy2(um4Var3, editTextBoldCursor, alertDialog$Builder, false, (byte) 11));
                    dfVar.setOnShowListener(new rm4(editTextBoldCursor, (byte) 0));
                    dfVar.setOnDismissListener(new sm4(editTextBoldCursor, (byte) 0));
                    dfVar.show();
                    dfVar.p(ord.v0(null, i3, false));
                    editTextBoldCursor.requestFocus();
                    return;
                }
                return;
            case 5:
                o8 o8Var3 = um4Var.y;
                if (o8Var3 != null) {
                    o8Var3.d(true);
                }
                if (um4Var.s != null) {
                    zf9 zf9Var = new zf9(um4Var.getContext(), qo6.M0(2131748812, null), um4Var.s, qo6.M0(2131746070, null), false);
                    zf9Var.z0();
                    zf9Var.show();
                    return;
                }
                return;
            default:
                o8 o8Var4 = um4Var.y;
                if (o8Var4 != null) {
                    o8Var4.d(true);
                }
                ?? tLMethod = new TLMethod();
                ?? tLObject = new TLObject();
                tLMethod.chatlist = tLObject;
                wm4 wm4Var2 = um4Var.I.c;
                tLObject.filter_id = wm4Var2.c.a;
                tLMethod.slug = wm4Var2.m0();
                df dfVar2 = new df(3, null, um4Var.getContext());
                dfVar2.r(180L);
                wm4Var2.getConnectionsManager().sendRequest(tLMethod, new l34(um4Var, dfVar2, (byte) 2));
                return;
        }
    }
}
