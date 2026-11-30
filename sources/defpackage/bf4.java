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
public final class bf4 implements View.OnClickListener {
    public final byte a;
    public final kf4 b;

    public bf4(kf4 kf4Var, byte b) {
        this.a = b;
        this.b = kf4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        kf4 kf4Var = this.b;
        switch (b) {
            case 0:
                String str = kf4Var.s;
                if (str != null) {
                    hl.g(str);
                    e31.b0(kf4Var.r).i(xd6.M0(2131748667, null)).j();
                    return;
                }
                return;
            case 1:
                kf4 kf4Var2 = this.b;
                FrameLayout frameLayout = kf4Var2.a;
                if (frameLayout.getBackground() instanceof RippleDrawable) {
                    frameLayout.getBackground().setState(new int[]{16842919, 16842910});
                    kf4Var2.postDelayed(new xw3(kf4Var2, (byte) 21), 180L);
                }
                float[] fArr = kf4Var2.E;
                if (kf4Var2.y == null && kf4Var2.s != null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(kf4Var2.getContext(), null);
                    a8 a8Var = new a8(kf4Var2.getContext(), true, false);
                    a8Var.j(xd6.M0(2131751221, null), 2131232124, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var, rwe.o(-1, 48));
                    a8Var.setOnClickListener(new bf4(kf4Var2, (byte) 4));
                    a8 a8Var2 = new a8(kf4Var2.getContext(), false, false);
                    a8Var2.j(xd6.M0(2131750425, null), 2131232328, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, rwe.o(-1, 48));
                    a8Var2.setOnClickListener(new bf4(kf4Var2, (byte) 5));
                    a8 a8Var3 = new a8(kf4Var2.getContext(), false, true);
                    a8Var3.j(xd6.M0(2131751491, null), 2131232116, null);
                    int i = xrb.p7;
                    a8Var3.c(i, i);
                    a8Var3.h(0.12f, i);
                    a8Var3.setOnClickListener(new bf4(kf4Var2, (byte) 6));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var3, rwe.o(-1, 48));
                    FrameLayout overlayContainerView = kf4Var2.r.getParentLayout().getOverlayContainerView();
                    if (overlayContainerView != null) {
                        ef4.a(frameLayout, overlayContainerView, fArr);
                        float f = fArr[1];
                        b81 b81Var = new b81(kf4Var2, kf4Var2.getContext(), overlayContainerView, (byte) 7);
                        gb gbVar = new gb(b81Var, (byte) 3);
                        overlayContainerView.getViewTreeObserver().addOnPreDrawListener(gbVar);
                        overlayContainerView.addView(b81Var, rwe.c(-1.0f, -1));
                        float f2 = 0.0f;
                        b81Var.setAlpha(0.0f);
                        b81Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), 0));
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        kf4Var2.y = m8Var;
                        m8Var.setOnDismissListener(new cf4(kf4Var2, b81Var, overlayContainerView, gbVar, (byte) 0));
                        kf4Var2.y.setOutsideTouchable(true);
                        kf4Var2.y.setFocusable(true);
                        kf4Var2.y.setBackgroundDrawable(new ColorDrawable(0));
                        kf4Var2.y.setAnimationStyle(2131755192);
                        kf4Var2.y.setInputMethodMode(2);
                        kf4Var2.y.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new yu3(kf4Var2, (byte) 18));
                        if (hl.P1()) {
                            f += overlayContainerView.getPaddingTop();
                            f2 = 0.0f - overlayContainerView.getPaddingLeft();
                        }
                        kf4Var2.y.showAtLocation(overlayContainerView, 0, (int) (overlayContainerView.getX() + ((overlayContainerView.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - hl.M(16.0f)) + f2), (int) (overlayContainerView.getY() + f + frameLayout.getMeasuredHeight()));
                        return;
                    }
                    return;
                }
                return;
            case 2:
                String str2 = kf4Var.s;
                if (str2 != null) {
                    hl.g(str2);
                    e31.b0(kf4Var.r).i(xd6.M0(2131748667, null)).j();
                    return;
                }
                return;
            case 3:
                if (kf4Var.s != null) {
                    try {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.putExtra("android.intent.extra.TEXT", kf4Var.s);
                        kf4Var.r.startActivityForResult(Intent.createChooser(intent, xd6.M0(2131748856, null)), 500);
                        return;
                    } catch (Exception e) {
                        ed4.g(e, true);
                        return;
                    }
                }
                return;
            case 4:
                kf4 kf4Var3 = this.b;
                m8 m8Var2 = kf4Var3.y;
                if (m8Var2 != null) {
                    m8Var2.d(true);
                }
                mf4 mf4Var = kf4Var3.F.c;
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = mf4Var.d;
                if (tL_exportedChatlistInvite != null && tL_exportedChatlistInvite.url != null) {
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(kf4Var3.getContext());
                    editTextBoldCursor.setBackgroundDrawable(xrb.T(kf4Var3.getContext()));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kf4Var3.getContext());
                    int i2 = xrb.H5;
                    id idVar = alertDialog$Builder.a;
                    idVar.J = i2;
                    idVar.S = xd6.M0(2131750721, null);
                    alertDialog$Builder.g(xd6.M0(2131752562, null), new ff4(editTextBoldCursor, (byte) 0));
                    LinearLayout linearLayout = new LinearLayout(kf4Var3.getContext());
                    linearLayout.setOrientation(1);
                    alertDialog$Builder.n(linearLayout);
                    editTextBoldCursor.setTextSize(1, 16.0f);
                    int i3 = xrb.j5;
                    vsb.X(editTextBoldCursor, i3, null);
                    editTextBoldCursor.setMaxLines(1);
                    editTextBoldCursor.setLines(1);
                    editTextBoldCursor.setInputType(16385);
                    editTextBoldCursor.setGravity(51);
                    editTextBoldCursor.setSingleLine(true);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setHint(mf4Var.c.b);
                    vsb.D(editTextBoldCursor, xrb.t5, null);
                    vsb.l(editTextBoldCursor, 30, i3, null);
                    editTextBoldCursor.setCursorSize(hl.M(20.0f));
                    editTextBoldCursor.setCursorWidth(1.5f);
                    editTextBoldCursor.setPadding(0, hl.M(4.0f), 0, 0);
                    linearLayout.addView(editTextBoldCursor, rwe.t(-1, 36, 51, 24, 6, 24, 0));
                    editTextBoldCursor.setOnEditorActionListener(new gf4(alertDialog$Builder, (byte) 0));
                    editTextBoldCursor.addTextChangedListener(new jf4(editTextBoldCursor, (byte) 0));
                    if (!TextUtils.isEmpty(tL_exportedChatlistInvite.title)) {
                        editTextBoldCursor.setText(tL_exportedChatlistInvite.title);
                        editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    }
                    alertDialog$Builder.j(xd6.M0(2131745666, null), new pu2(kf4Var3, editTextBoldCursor, alertDialog$Builder, false, (byte) 11));
                    idVar.setOnShowListener(new hf4(editTextBoldCursor, (byte) 0));
                    idVar.setOnDismissListener(new if4(editTextBoldCursor, (byte) 0));
                    idVar.show();
                    idVar.o(xrb.w0(null, i3, false));
                    editTextBoldCursor.requestFocus();
                    return;
                }
                return;
            case 5:
                m8 m8Var3 = kf4Var.y;
                if (m8Var3 != null) {
                    m8Var3.d(true);
                }
                if (kf4Var.s != null) {
                    z19 z19Var = new z19(kf4Var.getContext(), xd6.M0(2131748916, null), kf4Var.s, xd6.M0(2131746225, null), false);
                    z19Var.E0();
                    z19Var.show();
                    return;
                }
                return;
            default:
                m8 m8Var4 = kf4Var.y;
                if (m8Var4 != null) {
                    m8Var4.d(true);
                }
                TL_chatlists.TL_chatlists_deleteExportedInvite tL_chatlists_deleteExportedInvite = new TL_chatlists.TL_chatlists_deleteExportedInvite();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tL_chatlists_deleteExportedInvite.chatlist = tL_inputChatlistDialogFilter;
                mf4 mf4Var2 = kf4Var.F.c;
                tL_inputChatlistDialogFilter.filter_id = mf4Var2.c.a;
                tL_chatlists_deleteExportedInvite.slug = mf4Var2.d0();
                id idVar2 = new id(3, null, kf4Var.getContext());
                idVar2.q(180L);
                mf4Var2.getConnectionsManager().sendRequest(tL_chatlists_deleteExportedInvite, new yw3(kf4Var, idVar2, (byte) 1));
                return;
        }
    }
}
