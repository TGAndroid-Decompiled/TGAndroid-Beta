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
public final class qm4 implements View.OnClickListener {
    public final byte a;
    public final zm4 b;

    public qm4(zm4 zm4Var, byte b) {
        this.a = b;
        this.b = zm4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        zm4 zm4Var = this.b;
        switch (b) {
            case 0:
                String str = zm4Var.s;
                if (str != null) {
                    cn.g(str);
                    b61.b0(zm4Var.r).i(uo6.M0(2131748560, null)).j();
                    return;
                }
                return;
            case 1:
                zm4 zm4Var2 = this.b;
                FrameLayout frameLayout = zm4Var2.a;
                if (frameLayout.getBackground() instanceof RippleDrawable) {
                    frameLayout.getBackground().setState(new int[]{16842919, 16842910});
                    zm4Var2.postDelayed(new b24(zm4Var2, (byte) 29), 180L);
                }
                float[] fArr = zm4Var2.H;
                if (zm4Var2.y == null && zm4Var2.s != null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(zm4Var2.getContext(), null);
                    c8 c8Var = new c8(zm4Var2.getContext(), true, false);
                    c8Var.k(uo6.M0(2131751187, null), 2131232131, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var, eff.o(-1, 48));
                    c8Var.setOnClickListener(new qm4(zm4Var2, (byte) 4));
                    c8 c8Var2 = new c8(zm4Var2.getContext(), false, false);
                    c8Var2.k(uo6.M0(2131750352, null), 2131232335, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, eff.o(-1, 48));
                    c8Var2.setOnClickListener(new qm4(zm4Var2, (byte) 5));
                    c8 c8Var3 = new c8(zm4Var2.getContext(), false, true);
                    c8Var3.k(uo6.M0(2131751457, null), 2131232123, null);
                    int i = d7c.j7;
                    c8Var3.c(i, i);
                    c8Var3.i(0.12f, i);
                    c8Var3.setOnClickListener(new qm4(zm4Var2, (byte) 6));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var3, eff.o(-1, 48));
                    FrameLayout overlayContainerView = zm4Var2.r.getParentLayout().getOverlayContainerView();
                    if (overlayContainerView != null) {
                        tm4.a(frameLayout, overlayContainerView, fArr);
                        float f = fArr[1];
                        cb1 cb1Var = new cb1(zm4Var2, zm4Var2.getContext(), overlayContainerView, (byte) 6);
                        jb jbVar = new jb(cb1Var, (byte) 3);
                        overlayContainerView.getViewTreeObserver().addOnPreDrawListener(jbVar);
                        overlayContainerView.addView(cb1Var, eff.c(-1.0f, -1));
                        float f2 = 0.0f;
                        cb1Var.setAlpha(0.0f);
                        cb1Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), 0));
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        zm4Var2.y = o8Var;
                        o8Var.setOnDismissListener(new rm4(zm4Var2, cb1Var, overlayContainerView, jbVar, (byte) 0));
                        zm4Var2.y.setOutsideTouchable(true);
                        zm4Var2.y.setFocusable(true);
                        zm4Var2.y.setBackgroundDrawable(new ColorDrawable(0));
                        zm4Var2.y.setAnimationStyle(2131755192);
                        zm4Var2.y.setInputMethodMode(2);
                        zm4Var2.y.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new yx3(zm4Var2, (byte) 22));
                        if (cn.S1()) {
                            f += overlayContainerView.getPaddingTop();
                            f2 = 0.0f - overlayContainerView.getPaddingLeft();
                        }
                        zm4Var2.y.showAtLocation(overlayContainerView, 0, (int) (overlayContainerView.getX() + ((overlayContainerView.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - cn.M(16.0f)) + f2), (int) (overlayContainerView.getY() + f + frameLayout.getMeasuredHeight()));
                        return;
                    }
                    return;
                }
                return;
            case 2:
                String str2 = zm4Var.s;
                if (str2 != null) {
                    cn.g(str2);
                    b61.b0(zm4Var.r).i(uo6.M0(2131748560, null)).j();
                    return;
                }
                return;
            case 3:
                if (zm4Var.s != null) {
                    try {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.putExtra("android.intent.extra.TEXT", zm4Var.s);
                        zm4Var.r.startActivityForResult(Intent.createChooser(intent, uo6.M0(2131748752, null)), 500);
                        return;
                    } catch (Exception e) {
                        rk4.g(e, true);
                        return;
                    }
                }
                return;
            case 4:
                zm4 zm4Var3 = this.b;
                o8 o8Var2 = zm4Var3.y;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                }
                bn4 bn4Var = zm4Var3.I.c;
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = bn4Var.d;
                if (tL_exportedChatlistInvite != null && tL_exportedChatlistInvite.url != null) {
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(zm4Var3.getContext());
                    editTextBoldCursor.setBackgroundDrawable(d7c.R(zm4Var3.getContext()));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zm4Var3.getContext());
                    int i2 = d7c.B5;
                    ef efVar = alertDialog$Builder.a;
                    efVar.M = i2;
                    efVar.V = uo6.M0(2131750687, null);
                    alertDialog$Builder.g(uo6.M0(2131752532, null), new um4(editTextBoldCursor, (byte) 0));
                    LinearLayout linearLayout = new LinearLayout(zm4Var3.getContext());
                    linearLayout.setOrientation(1);
                    alertDialog$Builder.n(linearLayout);
                    editTextBoldCursor.setTextSize(1, 16.0f);
                    int i3 = d7c.d5;
                    f8c.X(editTextBoldCursor, i3, null);
                    editTextBoldCursor.setMaxLines(1);
                    editTextBoldCursor.setLines(1);
                    editTextBoldCursor.setInputType(16385);
                    editTextBoldCursor.setGravity(51);
                    editTextBoldCursor.setSingleLine(true);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setHint(bn4Var.c.b);
                    f8c.D(editTextBoldCursor, d7c.n5, null);
                    f8c.l(editTextBoldCursor, 30, i3, null);
                    editTextBoldCursor.setCursorSize(cn.M(20.0f));
                    editTextBoldCursor.setCursorWidth(1.5f);
                    editTextBoldCursor.setPadding(0, cn.M(4.0f), 0, 0);
                    linearLayout.addView(editTextBoldCursor, eff.t(-1, 36, 51, 24, 6, 24, 0));
                    editTextBoldCursor.setOnEditorActionListener(new vm4(alertDialog$Builder, (byte) 0));
                    editTextBoldCursor.addTextChangedListener(new ym4(editTextBoldCursor, (byte) 0));
                    if (!TextUtils.isEmpty(tL_exportedChatlistInvite.title)) {
                        editTextBoldCursor.setText(tL_exportedChatlistInvite.title);
                        editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    }
                    alertDialog$Builder.j(uo6.M0(2131745508, null), new cz2(zm4Var3, editTextBoldCursor, alertDialog$Builder, false, (byte) 11));
                    efVar.setOnShowListener(new wm4(editTextBoldCursor, (byte) 0));
                    efVar.setOnDismissListener(new xm4(editTextBoldCursor, (byte) 0));
                    efVar.show();
                    efVar.p(d7c.v0(null, i3, false));
                    editTextBoldCursor.requestFocus();
                    return;
                }
                return;
            case 5:
                o8 o8Var3 = zm4Var.y;
                if (o8Var3 != null) {
                    o8Var3.d(true);
                }
                if (zm4Var.s != null) {
                    df9 df9Var = new df9(zm4Var.getContext(), uo6.M0(2131748812, null), zm4Var.s, uo6.M0(2131746070, null), false);
                    df9Var.z0();
                    df9Var.show();
                    return;
                }
                return;
            default:
                o8 o8Var4 = zm4Var.y;
                if (o8Var4 != null) {
                    o8Var4.d(true);
                }
                TLMethod_chatlists_deleteExportedInvite tLMethod_chatlists_deleteExportedInvite = new TLMethod_chatlists_deleteExportedInvite();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tLMethod_chatlists_deleteExportedInvite.chatlist = tL_inputChatlistDialogFilter;
                bn4 bn4Var2 = zm4Var.I.c;
                tL_inputChatlistDialogFilter.filter_id = bn4Var2.c.a;
                tLMethod_chatlists_deleteExportedInvite.slug = bn4Var2.l0();
                ef efVar2 = new ef(3, null, zm4Var.getContext());
                efVar2.r(180L);
                bn4Var2.getConnectionsManager().sendRequest(tLMethod_chatlists_deleteExportedInvite, new o34(zm4Var, efVar2, (byte) 2));
                return;
        }
    }
}
