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
public final class cf4 implements View.OnClickListener {
    public final byte a;
    public final lf4 b;

    public cf4(lf4 lf4Var, byte b) {
        this.a = b;
        this.b = lf4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        lf4 lf4Var = this.b;
        switch (b) {
            case 0:
                String str = lf4Var.s;
                if (str != null) {
                    hm.g(str);
                    d41.b0(lf4Var.r).i(nd6.M0(2131748643, null)).j();
                    return;
                }
                return;
            case 1:
                lf4 lf4Var2 = this.b;
                FrameLayout frameLayout = lf4Var2.a;
                if (frameLayout.getBackground() instanceof RippleDrawable) {
                    frameLayout.getBackground().setState(new int[]{16842919, 16842910});
                    lf4Var2.postDelayed(new zw3(lf4Var2, (byte) 24), 180L);
                }
                float[] fArr = lf4Var2.E;
                if (lf4Var2.y == null && lf4Var2.s != null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(lf4Var2.getContext(), null);
                    a8 a8Var = new a8(lf4Var2.getContext(), true, false);
                    a8Var.j(nd6.M0(2131751197, null), 2131232122, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var, dve.o(-1, 48));
                    a8Var.setOnClickListener(new cf4(lf4Var2, (byte) 4));
                    a8 a8Var2 = new a8(lf4Var2.getContext(), false, false);
                    a8Var2.j(nd6.M0(2131750401, null), 2131232326, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, dve.o(-1, 48));
                    a8Var2.setOnClickListener(new cf4(lf4Var2, (byte) 5));
                    a8 a8Var3 = new a8(lf4Var2.getContext(), false, true);
                    a8Var3.j(nd6.M0(2131751467, null), 2131232114, null);
                    int i = brb.p7;
                    a8Var3.c(i, i);
                    a8Var3.h(0.12f, i);
                    a8Var3.setOnClickListener(new cf4(lf4Var2, (byte) 6));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var3, dve.o(-1, 48));
                    FrameLayout overlayContainerView = lf4Var2.r.getParentLayout().getOverlayContainerView();
                    if (overlayContainerView != null) {
                        ff4.a(frameLayout, overlayContainerView, fArr);
                        float f = fArr[1];
                        b91 b91Var = new b91(lf4Var2, lf4Var2.getContext(), overlayContainerView, (byte) 7);
                        gb gbVar = new gb(b91Var, (byte) 3);
                        overlayContainerView.getViewTreeObserver().addOnPreDrawListener(gbVar);
                        overlayContainerView.addView(b91Var, dve.c(-1.0f, -1));
                        float f2 = 0.0f;
                        b91Var.setAlpha(0.0f);
                        b91Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), 0));
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        lf4Var2.y = m8Var;
                        m8Var.setOnDismissListener(new df4(lf4Var2, b91Var, overlayContainerView, gbVar, (byte) 0));
                        lf4Var2.y.setOutsideTouchable(true);
                        lf4Var2.y.setFocusable(true);
                        lf4Var2.y.setBackgroundDrawable(new ColorDrawable(0));
                        lf4Var2.y.setAnimationStyle(2131755192);
                        lf4Var2.y.setInputMethodMode(2);
                        lf4Var2.y.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new ks3(lf4Var2, (byte) 22));
                        if (hm.O1()) {
                            f += overlayContainerView.getPaddingTop();
                            f2 = 0.0f - overlayContainerView.getPaddingLeft();
                        }
                        lf4Var2.y.showAtLocation(overlayContainerView, 0, (int) (overlayContainerView.getX() + ((overlayContainerView.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - hm.L(16.0f)) + f2), (int) (overlayContainerView.getY() + f + frameLayout.getMeasuredHeight()));
                        return;
                    }
                    return;
                }
                return;
            case 2:
                String str2 = lf4Var.s;
                if (str2 != null) {
                    hm.g(str2);
                    d41.b0(lf4Var.r).i(nd6.M0(2131748643, null)).j();
                    return;
                }
                return;
            case 3:
                if (lf4Var.s != null) {
                    try {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.putExtra("android.intent.extra.TEXT", lf4Var.s);
                        lf4Var.r.startActivityForResult(Intent.createChooser(intent, nd6.M0(2131748832, null)), 500);
                        return;
                    } catch (Exception e) {
                        fd4.g(e, true);
                        return;
                    }
                }
                return;
            case 4:
                lf4 lf4Var3 = this.b;
                m8 m8Var2 = lf4Var3.y;
                if (m8Var2 != null) {
                    m8Var2.d(true);
                }
                nf4 nf4Var = lf4Var3.F.c;
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = nf4Var.d;
                if (tL_exportedChatlistInvite != null && tL_exportedChatlistInvite.url != null) {
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(lf4Var3.getContext());
                    editTextBoldCursor.setBackgroundDrawable(brb.T(lf4Var3.getContext()));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lf4Var3.getContext());
                    int i2 = brb.H5;
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.J = i2;
                    ieVar.S = nd6.M0(2131750697, null);
                    alertDialog$Builder.g(nd6.M0(2131752538, null), new gf4(editTextBoldCursor, (byte) 0));
                    LinearLayout linearLayout = new LinearLayout(lf4Var3.getContext());
                    linearLayout.setOrientation(1);
                    alertDialog$Builder.n(linearLayout);
                    editTextBoldCursor.setTextSize(1, 16.0f);
                    int i3 = brb.j5;
                    asb.X(editTextBoldCursor, i3, null);
                    editTextBoldCursor.setMaxLines(1);
                    editTextBoldCursor.setLines(1);
                    editTextBoldCursor.setInputType(16385);
                    editTextBoldCursor.setGravity(51);
                    editTextBoldCursor.setSingleLine(true);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setHint(nf4Var.c.b);
                    asb.D(editTextBoldCursor, brb.t5, null);
                    asb.l(editTextBoldCursor, 30, i3, null);
                    editTextBoldCursor.setCursorSize(hm.L(20.0f));
                    editTextBoldCursor.setCursorWidth(1.5f);
                    editTextBoldCursor.setPadding(0, hm.L(4.0f), 0, 0);
                    linearLayout.addView(editTextBoldCursor, dve.t(-1, 36, 51, 24, 6, 24, 0));
                    editTextBoldCursor.setOnEditorActionListener(new hf4(alertDialog$Builder, (byte) 0));
                    editTextBoldCursor.addTextChangedListener(new kf4(editTextBoldCursor, (byte) 0));
                    if (!TextUtils.isEmpty(tL_exportedChatlistInvite.title)) {
                        editTextBoldCursor.setText(tL_exportedChatlistInvite.title);
                        editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    }
                    alertDialog$Builder.j(nd6.M0(2131745642, null), new kv2(lf4Var3, editTextBoldCursor, alertDialog$Builder, false, (byte) 11));
                    ieVar.setOnShowListener(new if4(editTextBoldCursor, (byte) 0));
                    ieVar.setOnDismissListener(new jf4(editTextBoldCursor, (byte) 0));
                    ieVar.show();
                    ieVar.o(brb.w0(null, i3, false));
                    editTextBoldCursor.requestFocus();
                    return;
                }
                return;
            case 5:
                m8 m8Var3 = lf4Var.y;
                if (m8Var3 != null) {
                    m8Var3.d(true);
                }
                if (lf4Var.s != null) {
                    z09 z09Var = new z09(lf4Var.getContext(), nd6.M0(2131748892, null), lf4Var.s, nd6.M0(2131746201, null), false);
                    z09Var.E0();
                    z09Var.show();
                    return;
                }
                return;
            default:
                m8 m8Var4 = lf4Var.y;
                if (m8Var4 != null) {
                    m8Var4.d(true);
                }
                TL_chatlists.TL_chatlists_deleteExportedInvite tL_chatlists_deleteExportedInvite = new TL_chatlists.TL_chatlists_deleteExportedInvite();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tL_chatlists_deleteExportedInvite.chatlist = tL_inputChatlistDialogFilter;
                nf4 nf4Var2 = lf4Var.F.c;
                tL_inputChatlistDialogFilter.filter_id = nf4Var2.c.a;
                tL_chatlists_deleteExportedInvite.slug = nf4Var2.e0();
                ie ieVar2 = new ie(3, null, lf4Var.getContext());
                ieVar2.q(180L);
                nf4Var2.getConnectionsManager().sendRequest(tL_chatlists_deleteExportedInvite, new sx3(lf4Var, ieVar2, (byte) 1));
                return;
        }
    }
}
