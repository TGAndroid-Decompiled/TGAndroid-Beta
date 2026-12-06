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
public final class gh4 implements View.OnClickListener {
    public final byte a;
    public final ph4 b;

    public gh4(ph4 ph4Var, byte b) {
        this.a = b;
        this.b = ph4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ph4 ph4Var = this.b;
        switch (b) {
            case 0:
                String str = ph4Var.s;
                if (str != null) {
                    ul.g(str);
                    h41.b0(ph4Var.r).i(fg6.M0(2131748665, null)).j();
                    return;
                }
                return;
            case 1:
                ph4 ph4Var2 = this.b;
                FrameLayout frameLayout = ph4Var2.a;
                if (frameLayout.getBackground() instanceof RippleDrawable) {
                    frameLayout.getBackground().setState(new int[]{16842919, 16842910});
                    ph4Var2.postDelayed(new dy3(ph4Var2, (byte) 24), 180L);
                }
                float[] fArr = ph4Var2.E;
                if (ph4Var2.y == null && ph4Var2.s != null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(ph4Var2.getContext(), null);
                    c8 c8Var = new c8(ph4Var2.getContext(), true, false);
                    c8Var.k(fg6.M0(2131751222, null), 2131232124, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var, n0f.o(-1, 48));
                    c8Var.setOnClickListener(new gh4(ph4Var2, (byte) 4));
                    c8 c8Var2 = new c8(ph4Var2.getContext(), false, false);
                    c8Var2.k(fg6.M0(2131750426, null), 2131232328, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, n0f.o(-1, 48));
                    c8Var2.setOnClickListener(new gh4(ph4Var2, (byte) 5));
                    c8 c8Var3 = new c8(ph4Var2.getContext(), false, true);
                    c8Var3.k(fg6.M0(2131751492, null), 2131232116, null);
                    int i = svb.p7;
                    c8Var3.c(i, i);
                    c8Var3.i(0.12f, i);
                    c8Var3.setOnClickListener(new gh4(ph4Var2, (byte) 6));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var3, n0f.o(-1, 48));
                    FrameLayout overlayContainerView = ph4Var2.r.getParentLayout().getOverlayContainerView();
                    if (overlayContainerView != null) {
                        jh4.a(frameLayout, overlayContainerView, fArr);
                        float f = fArr[1];
                        e91 e91Var = new e91(ph4Var2, ph4Var2.getContext(), overlayContainerView, (byte) 7);
                        ib ibVar = new ib(e91Var, (byte) 3);
                        overlayContainerView.getViewTreeObserver().addOnPreDrawListener(ibVar);
                        overlayContainerView.addView(e91Var, n0f.c(-1.0f, -1));
                        float f2 = 0.0f;
                        e91Var.setAlpha(0.0f);
                        e91Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), 0));
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        ph4Var2.y = o8Var;
                        o8Var.setOnDismissListener(new hh4(ph4Var2, e91Var, overlayContainerView, ibVar, (byte) 0));
                        ph4Var2.y.setOutsideTouchable(true);
                        ph4Var2.y.setFocusable(true);
                        ph4Var2.y.setBackgroundDrawable(new ColorDrawable(0));
                        ph4Var2.y.setAnimationStyle(2131755192);
                        ph4Var2.y.setInputMethodMode(2);
                        ph4Var2.y.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new ow3(ph4Var2, (byte) 19));
                        if (ul.Q1()) {
                            f += overlayContainerView.getPaddingTop();
                            f2 = 0.0f - overlayContainerView.getPaddingLeft();
                        }
                        ph4Var2.y.showAtLocation(overlayContainerView, 0, (int) (overlayContainerView.getX() + ((overlayContainerView.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - ul.M(16.0f)) + f2), (int) (overlayContainerView.getY() + f + frameLayout.getMeasuredHeight()));
                        return;
                    }
                    return;
                }
                return;
            case 2:
                String str2 = ph4Var.s;
                if (str2 != null) {
                    ul.g(str2);
                    h41.b0(ph4Var.r).i(fg6.M0(2131748665, null)).j();
                    return;
                }
                return;
            case 3:
                if (ph4Var.s != null) {
                    try {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.putExtra("android.intent.extra.TEXT", ph4Var.s);
                        ph4Var.r.startActivityForResult(Intent.createChooser(intent, fg6.M0(2131748857, null)), 500);
                        return;
                    } catch (Exception e) {
                        if4.g(e, true);
                        return;
                    }
                }
                return;
            case 4:
                ph4 ph4Var3 = this.b;
                o8 o8Var2 = ph4Var3.y;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                }
                rh4 rh4Var = ph4Var3.F.c;
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = rh4Var.d;
                if (tL_exportedChatlistInvite != null && tL_exportedChatlistInvite.url != null) {
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(ph4Var3.getContext());
                    editTextBoldCursor.setBackgroundDrawable(svb.T(ph4Var3.getContext()));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ph4Var3.getContext());
                    int i2 = svb.H5;
                    wd wdVar = alertDialog$Builder.a;
                    wdVar.J = i2;
                    wdVar.S = fg6.M0(2131750722, null);
                    alertDialog$Builder.g(fg6.M0(2131752563, null), new kh4(editTextBoldCursor, (byte) 0));
                    LinearLayout linearLayout = new LinearLayout(ph4Var3.getContext());
                    linearLayout.setOrientation(1);
                    alertDialog$Builder.n(linearLayout);
                    editTextBoldCursor.setTextSize(1, 16.0f);
                    int i3 = svb.j5;
                    qwb.X(editTextBoldCursor, i3, null);
                    editTextBoldCursor.setMaxLines(1);
                    editTextBoldCursor.setLines(1);
                    editTextBoldCursor.setInputType(16385);
                    editTextBoldCursor.setGravity(51);
                    editTextBoldCursor.setSingleLine(true);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setHint(rh4Var.c.b);
                    qwb.D(editTextBoldCursor, svb.t5, null);
                    qwb.l(editTextBoldCursor, 30, i3, null);
                    editTextBoldCursor.setCursorSize(ul.M(20.0f));
                    editTextBoldCursor.setCursorWidth(1.5f);
                    editTextBoldCursor.setPadding(0, ul.M(4.0f), 0, 0);
                    linearLayout.addView(editTextBoldCursor, n0f.t(-1, 36, 51, 24, 6, 24, 0));
                    editTextBoldCursor.setOnEditorActionListener(new lh4(alertDialog$Builder, (byte) 0));
                    editTextBoldCursor.addTextChangedListener(new oh4(editTextBoldCursor, (byte) 0));
                    if (!TextUtils.isEmpty(tL_exportedChatlistInvite.title)) {
                        editTextBoldCursor.setText(tL_exportedChatlistInvite.title);
                        editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    }
                    alertDialog$Builder.j(fg6.M0(2131745619, null), new gw2(ph4Var3, editTextBoldCursor, alertDialog$Builder, false, (byte) 11));
                    wdVar.setOnShowListener(new mh4(editTextBoldCursor, (byte) 0));
                    wdVar.setOnDismissListener(new nh4(editTextBoldCursor, (byte) 0));
                    wdVar.show();
                    wdVar.r(svb.x0(null, i3, false));
                    editTextBoldCursor.requestFocus();
                    return;
                }
                return;
            case 5:
                o8 o8Var3 = ph4Var.y;
                if (o8Var3 != null) {
                    o8Var3.d(true);
                }
                if (ph4Var.s != null) {
                    m59 m59Var = new m59(ph4Var.getContext(), fg6.M0(2131748917, null), ph4Var.s, fg6.M0(2131746181, null), false);
                    m59Var.y0();
                    m59Var.show();
                    return;
                }
                return;
            default:
                o8 o8Var4 = ph4Var.y;
                if (o8Var4 != null) {
                    o8Var4.d(true);
                }
                TL_chatlists.TL_chatlists_deleteExportedInvite tL_chatlists_deleteExportedInvite = new TL_chatlists.TL_chatlists_deleteExportedInvite();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tL_chatlists_deleteExportedInvite.chatlist = tL_inputChatlistDialogFilter;
                rh4 rh4Var2 = ph4Var.F.c;
                tL_inputChatlistDialogFilter.filter_id = rh4Var2.c.a;
                tL_chatlists_deleteExportedInvite.slug = rh4Var2.e0();
                wd wdVar2 = new wd(3, null, ph4Var.getContext());
                wdVar2.t(180L);
                rh4Var2.getConnectionsManager().sendRequest(tL_chatlists_deleteExportedInvite, new vy3(ph4Var, wdVar2, (byte) 1));
                return;
        }
    }
}
