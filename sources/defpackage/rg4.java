package defpackage;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class rg4 implements View.OnClickListener {
    public final byte a;
    public final ah4 b;

    public rg4(ah4 ah4Var, byte b) {
        this.a = b;
        this.b = ah4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ah4 ah4Var = this.b;
        switch (b) {
            case 0:
                String str = ah4Var.s;
                if (str != null) {
                    ol.g(str);
                    b41.b0(ah4Var.r).i(of6.M0(2131748664, null)).j();
                    return;
                }
                return;
            case 1:
                ah4 ah4Var2 = this.b;
                FrameLayout frameLayout = ah4Var2.a;
                if (frameLayout.getBackground() instanceof RippleDrawable) {
                    frameLayout.getBackground().setState(new int[]{16842919, 16842910});
                    ah4Var2.postDelayed(new xx3(ah4Var2, (byte) 23), 180L);
                }
                float[] fArr = ah4Var2.E;
                if (ah4Var2.y == null && ah4Var2.s != null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(ah4Var2.getContext(), null);
                    a8 a8Var = new a8(ah4Var2.getContext(), true, false);
                    a8Var.j(of6.M0(2131751221, null), 2131232124, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var, sye.o(-1, 48));
                    a8Var.setOnClickListener(new rg4(ah4Var2, (byte) 4));
                    a8 a8Var2 = new a8(ah4Var2.getContext(), false, false);
                    a8Var2.j(of6.M0(2131750425, null), 2131232328, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, sye.o(-1, 48));
                    a8Var2.setOnClickListener(new rg4(ah4Var2, (byte) 5));
                    a8 a8Var3 = new a8(ah4Var2.getContext(), false, true);
                    a8Var3.j(of6.M0(2131751491, null), 2131232116, null);
                    int i = wtb.p7;
                    a8Var3.c(i, i);
                    a8Var3.h(0.12f, i);
                    a8Var3.setOnClickListener(new rg4(ah4Var2, (byte) 6));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var3, sye.o(-1, 48));
                    FrameLayout overlayContainerView = ah4Var2.r.getParentLayout().getOverlayContainerView();
                    if (overlayContainerView != null) {
                        ug4.a(frameLayout, overlayContainerView, fArr);
                        float f = fArr[1];
                        y81 y81Var = new y81(ah4Var2, ah4Var2.getContext(), overlayContainerView, (byte) 7);
                        gb gbVar = new gb(y81Var, (byte) 3);
                        overlayContainerView.getViewTreeObserver().addOnPreDrawListener(gbVar);
                        overlayContainerView.addView(y81Var, sye.c(-1.0f, -1));
                        float f2 = 0.0f;
                        y81Var.setAlpha(0.0f);
                        y81Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), 0));
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        ah4Var2.y = m8Var;
                        m8Var.setOnDismissListener(new sg4(ah4Var2, y81Var, overlayContainerView, gbVar, (byte) 0));
                        ah4Var2.y.setOutsideTouchable(true);
                        ah4Var2.y.setFocusable(true);
                        ah4Var2.y.setBackgroundDrawable(new ColorDrawable(0));
                        ah4Var2.y.setAnimationStyle(2131755192);
                        ah4Var2.y.setInputMethodMode(2);
                        ah4Var2.y.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new iw3(ah4Var2, (byte) 19));
                        if (ol.P1()) {
                            f += overlayContainerView.getPaddingTop();
                            f2 = 0.0f - overlayContainerView.getPaddingLeft();
                        }
                        ah4Var2.y.showAtLocation(overlayContainerView, 0, (int) (overlayContainerView.getX() + ((overlayContainerView.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - ol.M(16.0f)) + f2), (int) (overlayContainerView.getY() + f + frameLayout.getMeasuredHeight()));
                        return;
                    }
                    return;
                }
                return;
            case 2:
                String str2 = ah4Var.s;
                if (str2 != null) {
                    ol.g(str2);
                    b41.b0(ah4Var.r).i(of6.M0(2131748664, null)).j();
                    return;
                }
                return;
            case 3:
                if (ah4Var.s != null) {
                    try {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.putExtra("android.intent.extra.TEXT", ah4Var.s);
                        ah4Var.r.startActivityForResult(Intent.createChooser(intent, of6.M0(2131748856, null)), 500);
                        return;
                    } catch (Exception e) {
                        ue4.g(e, true);
                        return;
                    }
                }
                return;
            case 4:
                ah4 ah4Var3 = this.b;
                m8 m8Var2 = ah4Var3.y;
                if (m8Var2 != null) {
                    m8Var2.d(true);
                }
                ch4 ch4Var = ah4Var3.F.c;
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = ch4Var.d;
                if (tL_exportedChatlistInvite != null && tL_exportedChatlistInvite.url != null) {
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(ah4Var3.getContext());
                    editTextBoldCursor.setBackgroundDrawable(wtb.T(ah4Var3.getContext()));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ah4Var3.getContext());
                    int i2 = wtb.H5;
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.J = i2;
                    pdVar.S = of6.M0(2131750721, null);
                    alertDialog$Builder.g(of6.M0(2131752562, null), new vg4(editTextBoldCursor, (byte) 0));
                    LinearLayout linearLayout = new LinearLayout(ah4Var3.getContext());
                    linearLayout.setOrientation(1);
                    alertDialog$Builder.n(linearLayout);
                    editTextBoldCursor.setTextSize(1, 16.0f);
                    int i3 = wtb.j5;
                    uub.X(editTextBoldCursor, i3, null);
                    editTextBoldCursor.setMaxLines(1);
                    editTextBoldCursor.setLines(1);
                    editTextBoldCursor.setInputType(16385);
                    editTextBoldCursor.setGravity(51);
                    editTextBoldCursor.setSingleLine(true);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setHint(ch4Var.c.b);
                    uub.D(editTextBoldCursor, wtb.t5, null);
                    uub.l(editTextBoldCursor, 30, i3, null);
                    editTextBoldCursor.setCursorSize(ol.M(20.0f));
                    editTextBoldCursor.setCursorWidth(1.5f);
                    editTextBoldCursor.setPadding(0, ol.M(4.0f), 0, 0);
                    linearLayout.addView(editTextBoldCursor, sye.t(-1, 36, 51, 24, 6, 24, 0));
                    editTextBoldCursor.setOnEditorActionListener(new wg4(alertDialog$Builder, (byte) 0));
                    editTextBoldCursor.addTextChangedListener(new zg4(editTextBoldCursor, (byte) 0));
                    if (!TextUtils.isEmpty(tL_exportedChatlistInvite.title)) {
                        editTextBoldCursor.setText(tL_exportedChatlistInvite.title);
                        editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    }
                    alertDialog$Builder.j(of6.M0(2131745661, null), new bw2(ah4Var3, editTextBoldCursor, alertDialog$Builder, false, (byte) 11));
                    pdVar.setOnShowListener(new xg4(editTextBoldCursor, (byte) 0));
                    pdVar.setOnDismissListener(new yg4(editTextBoldCursor, (byte) 0));
                    pdVar.show();
                    pdVar.o(wtb.w0(null, i3, false));
                    editTextBoldCursor.requestFocus();
                    return;
                }
                return;
            case 5:
                m8 m8Var3 = ah4Var.y;
                if (m8Var3 != null) {
                    m8Var3.d(true);
                }
                if (ah4Var.s != null) {
                    t39 t39Var = new t39(ah4Var.getContext(), of6.M0(2131748916, null), ah4Var.s, of6.M0(2131746220, null), false);
                    t39Var.y0();
                    t39Var.show();
                    return;
                }
                return;
            default:
                m8 m8Var4 = ah4Var.y;
                if (m8Var4 != null) {
                    m8Var4.d(true);
                }
                TL_chatlists.TL_chatlists_deleteExportedInvite tL_chatlists_deleteExportedInvite = new TL_chatlists.TL_chatlists_deleteExportedInvite();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tL_chatlists_deleteExportedInvite.chatlist = tL_inputChatlistDialogFilter;
                ch4 ch4Var2 = ah4Var.F.c;
                tL_inputChatlistDialogFilter.filter_id = ch4Var2.c.a;
                tL_chatlists_deleteExportedInvite.slug = ch4Var2.e0();
                pd pdVar2 = new pd(3, null, ah4Var.getContext());
                pdVar2.q(180L);
                ch4Var2.getConnectionsManager().sendRequest(tL_chatlists_deleteExportedInvite, new py3(ah4Var, pdVar2, (byte) 1));
                return;
        }
    }
}
