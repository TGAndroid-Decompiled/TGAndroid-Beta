package defpackage;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tlgen.TLMethod_chatlists_deleteExportedInvite;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class sm4 implements View.OnClickListener {
    public final byte a;
    public final bn4 b;

    public sm4(bn4 bn4Var, byte b) {
        this.a = b;
        this.b = bn4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        bn4 bn4Var = this.b;
        switch (b) {
            case 0:
                String str = bn4Var.s;
                if (str != null) {
                    cn.g(str);
                    d61.b0(bn4Var.r).i(xo6.M0(2131748557, null)).j();
                    return;
                }
                return;
            case 1:
                bn4 bn4Var2 = this.b;
                FrameLayout frameLayout = bn4Var2.a;
                if (frameLayout.getBackground() instanceof RippleDrawable) {
                    frameLayout.getBackground().setState(new int[]{16842919, 16842910});
                    bn4Var2.postDelayed(new j24(bn4Var2, (byte) 28), 180L);
                }
                float[] fArr = bn4Var2.H;
                if (bn4Var2.y == null && bn4Var2.s != null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(bn4Var2.getContext(), null);
                    c8 c8Var = new c8(bn4Var2.getContext(), true, false);
                    c8Var.k(xo6.M0(2131751187, null), 2131232131, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var, mgf.o(-1, 48));
                    c8Var.setOnClickListener(new sm4(bn4Var2, (byte) 4));
                    c8 c8Var2 = new c8(bn4Var2.getContext(), false, false);
                    c8Var2.k(xo6.M0(2131750353, null), 2131232335, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, mgf.o(-1, 48));
                    c8Var2.setOnClickListener(new sm4(bn4Var2, (byte) 5));
                    c8 c8Var3 = new c8(bn4Var2.getContext(), false, true);
                    c8Var3.k(xo6.M0(2131751457, null), 2131232123, null);
                    int i = l8c.j7;
                    c8Var3.c(i, i);
                    c8Var3.i(0.12f, i);
                    c8Var3.setOnClickListener(new sm4(bn4Var2, (byte) 6));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var3, mgf.o(-1, 48));
                    FrameLayout overlayContainerView = bn4Var2.r.getParentLayout().getOverlayContainerView();
                    if (overlayContainerView != null) {
                        vm4.a(frameLayout, overlayContainerView, fArr);
                        float f = fArr[1];
                        eb1 eb1Var = new eb1(bn4Var2, bn4Var2.getContext(), overlayContainerView, (byte) 6);
                        jb jbVar = new jb(eb1Var, (byte) 3);
                        overlayContainerView.getViewTreeObserver().addOnPreDrawListener(jbVar);
                        overlayContainerView.addView(eb1Var, mgf.c(-1.0f, -1));
                        float f2 = 0.0f;
                        eb1Var.setAlpha(0.0f);
                        eb1Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), 0));
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        bn4Var2.y = o8Var;
                        o8Var.setOnDismissListener(new tm4(bn4Var2, eb1Var, overlayContainerView, jbVar, (byte) 0));
                        bn4Var2.y.setOutsideTouchable(true);
                        bn4Var2.y.setFocusable(true);
                        bn4Var2.y.setBackgroundDrawable(new ColorDrawable(0));
                        bn4Var2.y.setAnimationStyle(2131755192);
                        bn4Var2.y.setInputMethodMode(2);
                        bn4Var2.y.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new ay3(bn4Var2, (byte) 22));
                        if (cn.S1()) {
                            f += overlayContainerView.getPaddingTop();
                            f2 = 0.0f - overlayContainerView.getPaddingLeft();
                        }
                        bn4Var2.y.showAtLocation(overlayContainerView, 0, (int) (overlayContainerView.getX() + ((overlayContainerView.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - cn.M(16.0f)) + f2), (int) (overlayContainerView.getY() + f + frameLayout.getMeasuredHeight()));
                        return;
                    }
                    return;
                }
                return;
            case 2:
                String str2 = bn4Var.s;
                if (str2 != null) {
                    cn.g(str2);
                    d61.b0(bn4Var.r).i(xo6.M0(2131748557, null)).j();
                    return;
                }
                return;
            case 3:
                if (bn4Var.s != null) {
                    try {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.putExtra("android.intent.extra.TEXT", bn4Var.s);
                        bn4Var.r.startActivityForResult(Intent.createChooser(intent, xo6.M0(2131748749, null)), 500);
                        return;
                    } catch (Exception e) {
                        tk4.g(e, true);
                        return;
                    }
                }
                return;
            case 4:
                bn4 bn4Var3 = this.b;
                o8 o8Var2 = bn4Var3.y;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                }
                dn4 dn4Var = bn4Var3.I.c;
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = dn4Var.d;
                if (tL_exportedChatlistInvite != null && tL_exportedChatlistInvite.url != null) {
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(bn4Var3.getContext());
                    editTextBoldCursor.setBackgroundDrawable(l8c.R(bn4Var3.getContext()));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bn4Var3.getContext());
                    int i2 = l8c.B5;
                    ef efVar = alertDialog$Builder.a;
                    efVar.M = i2;
                    efVar.V = xo6.M0(2131750687, null);
                    alertDialog$Builder.g(xo6.M0(2131752532, null), new wm4(editTextBoldCursor, (byte) 0));
                    LinearLayout linearLayout = new LinearLayout(bn4Var3.getContext());
                    linearLayout.setOrientation(1);
                    alertDialog$Builder.n(linearLayout);
                    editTextBoldCursor.setTextSize(1, 16.0f);
                    int i3 = l8c.d5;
                    n9c.X(editTextBoldCursor, i3, null);
                    editTextBoldCursor.setMaxLines(1);
                    editTextBoldCursor.setLines(1);
                    editTextBoldCursor.setInputType(16385);
                    editTextBoldCursor.setGravity(51);
                    editTextBoldCursor.setSingleLine(true);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setHint(dn4Var.c.b);
                    n9c.D(editTextBoldCursor, l8c.n5, null);
                    n9c.l(editTextBoldCursor, 30, i3, null);
                    editTextBoldCursor.setCursorSize(cn.M(20.0f));
                    editTextBoldCursor.setCursorWidth(1.5f);
                    editTextBoldCursor.setPadding(0, cn.M(4.0f), 0, 0);
                    linearLayout.addView(editTextBoldCursor, mgf.t(-1, 36, 51, 24, 6, 24, 0));
                    editTextBoldCursor.setOnEditorActionListener(new xm4(alertDialog$Builder, (byte) 0));
                    editTextBoldCursor.addTextChangedListener(new an4(editTextBoldCursor, (byte) 0));
                    if (!TextUtils.isEmpty(tL_exportedChatlistInvite.title)) {
                        editTextBoldCursor.setText(tL_exportedChatlistInvite.title);
                        editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    }
                    alertDialog$Builder.j(xo6.M0(2131745505, null), new ez2(bn4Var3, editTextBoldCursor, alertDialog$Builder, false, (byte) 11));
                    efVar.setOnShowListener(new ym4(editTextBoldCursor, (byte) 0));
                    efVar.setOnDismissListener(new zm4(editTextBoldCursor, (byte) 0));
                    efVar.show();
                    efVar.p(l8c.v0(null, i3, false));
                    editTextBoldCursor.requestFocus();
                    return;
                }
                return;
            case 5:
                o8 o8Var3 = bn4Var.y;
                if (o8Var3 != null) {
                    o8Var3.d(true);
                }
                if (bn4Var.s != null) {
                    cg9 cg9Var = new cg9(bn4Var.getContext(), xo6.M0(2131748809, null), bn4Var.s, xo6.M0(2131746067, null), false);
                    cg9Var.z0();
                    cg9Var.show();
                    return;
                }
                return;
            default:
                o8 o8Var4 = bn4Var.y;
                if (o8Var4 != null) {
                    o8Var4.d(true);
                }
                TLMethod_chatlists_deleteExportedInvite tLMethod_chatlists_deleteExportedInvite = new TLMethod_chatlists_deleteExportedInvite();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tLMethod_chatlists_deleteExportedInvite.chatlist = tL_inputChatlistDialogFilter;
                dn4 dn4Var2 = bn4Var.I.c;
                tL_inputChatlistDialogFilter.filter_id = dn4Var2.c.a;
                tLMethod_chatlists_deleteExportedInvite.slug = dn4Var2.l0();
                ef efVar2 = new ef(3, null, bn4Var.getContext());
                efVar2.r(180L);
                dn4Var2.getConnectionsManager().sendRequest(tLMethod_chatlists_deleteExportedInvite, new q34(bn4Var, efVar2, (byte) 2));
                return;
        }
    }
}
