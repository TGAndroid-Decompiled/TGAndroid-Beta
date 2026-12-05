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
public final class ch4 implements View.OnClickListener {
    public final byte a;
    public final lh4 b;

    public ch4(lh4 lh4Var, byte b) {
        this.a = b;
        this.b = lh4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        lh4 lh4Var = this.b;
        switch (b) {
            case 0:
                String str = lh4Var.s;
                if (str != null) {
                    pl.g(str);
                    c41.b0(lh4Var.r).i(ag6.M0(2131748664, null)).j();
                    return;
                }
                return;
            case 1:
                lh4 lh4Var2 = this.b;
                FrameLayout frameLayout = lh4Var2.a;
                if (frameLayout.getBackground() instanceof RippleDrawable) {
                    frameLayout.getBackground().setState(new int[]{16842919, 16842910});
                    lh4Var2.postDelayed(new zx3(lh4Var2, (byte) 24), 180L);
                }
                float[] fArr = lh4Var2.E;
                if (lh4Var2.y == null && lh4Var2.s != null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(lh4Var2.getContext(), null);
                    b8 b8Var = new b8(lh4Var2.getContext(), true, false);
                    b8Var.j(ag6.M0(2131751221, null), 2131232124, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(b8Var, j0f.o(-1, 48));
                    b8Var.setOnClickListener(new ch4(lh4Var2, (byte) 4));
                    b8 b8Var2 = new b8(lh4Var2.getContext(), false, false);
                    b8Var2.j(ag6.M0(2131750425, null), 2131232328, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(b8Var2, j0f.o(-1, 48));
                    b8Var2.setOnClickListener(new ch4(lh4Var2, (byte) 5));
                    b8 b8Var3 = new b8(lh4Var2.getContext(), false, true);
                    b8Var3.j(ag6.M0(2131751491, null), 2131232116, null);
                    int i = lvb.p7;
                    b8Var3.c(i, i);
                    b8Var3.h(0.12f, i);
                    b8Var3.setOnClickListener(new ch4(lh4Var2, (byte) 6));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(b8Var3, j0f.o(-1, 48));
                    FrameLayout overlayContainerView = lh4Var2.r.getParentLayout().getOverlayContainerView();
                    if (overlayContainerView != null) {
                        fh4.a(frameLayout, overlayContainerView, fArr);
                        float f = fArr[1];
                        z81 z81Var = new z81(lh4Var2, lh4Var2.getContext(), overlayContainerView, (byte) 7);
                        gb gbVar = new gb(z81Var, (byte) 3);
                        overlayContainerView.getViewTreeObserver().addOnPreDrawListener(gbVar);
                        overlayContainerView.addView(z81Var, j0f.c(-1.0f, -1));
                        float f2 = 0.0f;
                        z81Var.setAlpha(0.0f);
                        z81Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), 0));
                        n8 n8Var = new n8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        lh4Var2.y = n8Var;
                        n8Var.setOnDismissListener(new dh4(lh4Var2, z81Var, overlayContainerView, gbVar, (byte) 0));
                        lh4Var2.y.setOutsideTouchable(true);
                        lh4Var2.y.setFocusable(true);
                        lh4Var2.y.setBackgroundDrawable(new ColorDrawable(0));
                        lh4Var2.y.setAnimationStyle(2131755192);
                        lh4Var2.y.setInputMethodMode(2);
                        lh4Var2.y.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new kw3(lh4Var2, (byte) 19));
                        if (pl.Q1()) {
                            f += overlayContainerView.getPaddingTop();
                            f2 = 0.0f - overlayContainerView.getPaddingLeft();
                        }
                        lh4Var2.y.showAtLocation(overlayContainerView, 0, (int) (overlayContainerView.getX() + ((overlayContainerView.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - pl.M(16.0f)) + f2), (int) (overlayContainerView.getY() + f + frameLayout.getMeasuredHeight()));
                        return;
                    }
                    return;
                }
                return;
            case 2:
                String str2 = lh4Var.s;
                if (str2 != null) {
                    pl.g(str2);
                    c41.b0(lh4Var.r).i(ag6.M0(2131748664, null)).j();
                    return;
                }
                return;
            case 3:
                if (lh4Var.s != null) {
                    try {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.putExtra("android.intent.extra.TEXT", lh4Var.s);
                        lh4Var.r.startActivityForResult(Intent.createChooser(intent, ag6.M0(2131748856, null)), 500);
                        return;
                    } catch (Exception e) {
                        ef4.g(e, true);
                        return;
                    }
                }
                return;
            case 4:
                lh4 lh4Var3 = this.b;
                n8 n8Var2 = lh4Var3.y;
                if (n8Var2 != null) {
                    n8Var2.d(true);
                }
                nh4 nh4Var = lh4Var3.F.c;
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = nh4Var.d;
                if (tL_exportedChatlistInvite != null && tL_exportedChatlistInvite.url != null) {
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(lh4Var3.getContext());
                    editTextBoldCursor.setBackgroundDrawable(lvb.T(lh4Var3.getContext()));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lh4Var3.getContext());
                    int i2 = lvb.H5;
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.J = i2;
                    qdVar.S = ag6.M0(2131750721, null);
                    alertDialog$Builder.g(ag6.M0(2131752562, null), new gh4(editTextBoldCursor, (byte) 0));
                    LinearLayout linearLayout = new LinearLayout(lh4Var3.getContext());
                    linearLayout.setOrientation(1);
                    alertDialog$Builder.n(linearLayout);
                    editTextBoldCursor.setTextSize(1, 16.0f);
                    int i3 = lvb.j5;
                    jwb.X(editTextBoldCursor, i3, null);
                    editTextBoldCursor.setMaxLines(1);
                    editTextBoldCursor.setLines(1);
                    editTextBoldCursor.setInputType(16385);
                    editTextBoldCursor.setGravity(51);
                    editTextBoldCursor.setSingleLine(true);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setHint(nh4Var.c.b);
                    jwb.D(editTextBoldCursor, lvb.t5, null);
                    jwb.l(editTextBoldCursor, 30, i3, null);
                    editTextBoldCursor.setCursorSize(pl.M(20.0f));
                    editTextBoldCursor.setCursorWidth(1.5f);
                    editTextBoldCursor.setPadding(0, pl.M(4.0f), 0, 0);
                    linearLayout.addView(editTextBoldCursor, j0f.t(-1, 36, 51, 24, 6, 24, 0));
                    editTextBoldCursor.setOnEditorActionListener(new hh4(alertDialog$Builder, (byte) 0));
                    editTextBoldCursor.addTextChangedListener(new kh4(editTextBoldCursor, (byte) 0));
                    if (!TextUtils.isEmpty(tL_exportedChatlistInvite.title)) {
                        editTextBoldCursor.setText(tL_exportedChatlistInvite.title);
                        editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    }
                    alertDialog$Builder.j(ag6.M0(2131745618, null), new bw2(lh4Var3, editTextBoldCursor, alertDialog$Builder, false, (byte) 11));
                    qdVar.setOnShowListener(new ih4(editTextBoldCursor, (byte) 0));
                    qdVar.setOnDismissListener(new jh4(editTextBoldCursor, (byte) 0));
                    qdVar.show();
                    qdVar.o(lvb.w0(null, i3, false));
                    editTextBoldCursor.requestFocus();
                    return;
                }
                return;
            case 5:
                n8 n8Var3 = lh4Var.y;
                if (n8Var3 != null) {
                    n8Var3.d(true);
                }
                if (lh4Var.s != null) {
                    d59 d59Var = new d59(lh4Var.getContext(), ag6.M0(2131748916, null), lh4Var.s, ag6.M0(2131746180, null), false);
                    d59Var.y0();
                    d59Var.show();
                    return;
                }
                return;
            default:
                n8 n8Var4 = lh4Var.y;
                if (n8Var4 != null) {
                    n8Var4.d(true);
                }
                TL_chatlists.TL_chatlists_deleteExportedInvite tL_chatlists_deleteExportedInvite = new TL_chatlists.TL_chatlists_deleteExportedInvite();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tL_chatlists_deleteExportedInvite.chatlist = tL_inputChatlistDialogFilter;
                nh4 nh4Var2 = lh4Var.F.c;
                tL_inputChatlistDialogFilter.filter_id = nh4Var2.c.a;
                tL_chatlists_deleteExportedInvite.slug = nh4Var2.e0();
                qd qdVar2 = new qd(3, null, lh4Var.getContext());
                qdVar2.q(180L);
                nh4Var2.getConnectionsManager().sendRequest(tL_chatlists_deleteExportedInvite, new ry3(lh4Var, qdVar2, (byte) 1));
                return;
        }
    }
}
