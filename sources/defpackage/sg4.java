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
public final class sg4 implements View.OnClickListener {
    public final byte a;
    public final bh4 b;

    public sg4(bh4 bh4Var, byte b) {
        this.a = b;
        this.b = bh4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        bh4 bh4Var = this.b;
        switch (b) {
            case 0:
                String str = bh4Var.s;
                if (str != null) {
                    pl.g(str);
                    c41.b0(bh4Var.r).i(qf6.M0(2131748664, null)).j();
                    return;
                }
                return;
            case 1:
                bh4 bh4Var2 = this.b;
                FrameLayout frameLayout = bh4Var2.a;
                if (frameLayout.getBackground() instanceof RippleDrawable) {
                    frameLayout.getBackground().setState(new int[]{16842919, 16842910});
                    bh4Var2.postDelayed(new yx3(bh4Var2, (byte) 23), 180L);
                }
                float[] fArr = bh4Var2.E;
                if (bh4Var2.y == null && bh4Var2.s != null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(bh4Var2.getContext(), null);
                    a8 a8Var = new a8(bh4Var2.getContext(), true, false);
                    a8Var.j(qf6.M0(2131751221, null), 2131232124, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var, sye.o(-1, 48));
                    a8Var.setOnClickListener(new sg4(bh4Var2, (byte) 4));
                    a8 a8Var2 = new a8(bh4Var2.getContext(), false, false);
                    a8Var2.j(qf6.M0(2131750425, null), 2131232328, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, sye.o(-1, 48));
                    a8Var2.setOnClickListener(new sg4(bh4Var2, (byte) 5));
                    a8 a8Var3 = new a8(bh4Var2.getContext(), false, true);
                    a8Var3.j(qf6.M0(2131751491, null), 2131232116, null);
                    int i = wtb.p7;
                    a8Var3.c(i, i);
                    a8Var3.h(0.12f, i);
                    a8Var3.setOnClickListener(new sg4(bh4Var2, (byte) 6));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var3, sye.o(-1, 48));
                    FrameLayout overlayContainerView = bh4Var2.r.getParentLayout().getOverlayContainerView();
                    if (overlayContainerView != null) {
                        vg4.a(frameLayout, overlayContainerView, fArr);
                        float f = fArr[1];
                        z81 z81Var = new z81(bh4Var2, bh4Var2.getContext(), overlayContainerView, (byte) 7);
                        gb gbVar = new gb(z81Var, (byte) 3);
                        overlayContainerView.getViewTreeObserver().addOnPreDrawListener(gbVar);
                        overlayContainerView.addView(z81Var, sye.c(-1.0f, -1));
                        float f2 = 0.0f;
                        z81Var.setAlpha(0.0f);
                        z81Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), 0));
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        bh4Var2.y = m8Var;
                        m8Var.setOnDismissListener(new tg4(bh4Var2, z81Var, overlayContainerView, gbVar, (byte) 0));
                        bh4Var2.y.setOutsideTouchable(true);
                        bh4Var2.y.setFocusable(true);
                        bh4Var2.y.setBackgroundDrawable(new ColorDrawable(0));
                        bh4Var2.y.setAnimationStyle(2131755192);
                        bh4Var2.y.setInputMethodMode(2);
                        bh4Var2.y.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new jw3(bh4Var2, (byte) 19));
                        if (pl.Q1()) {
                            f += overlayContainerView.getPaddingTop();
                            f2 = 0.0f - overlayContainerView.getPaddingLeft();
                        }
                        bh4Var2.y.showAtLocation(overlayContainerView, 0, (int) (overlayContainerView.getX() + ((overlayContainerView.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - pl.M(16.0f)) + f2), (int) (overlayContainerView.getY() + f + frameLayout.getMeasuredHeight()));
                        return;
                    }
                    return;
                }
                return;
            case 2:
                String str2 = bh4Var.s;
                if (str2 != null) {
                    pl.g(str2);
                    c41.b0(bh4Var.r).i(qf6.M0(2131748664, null)).j();
                    return;
                }
                return;
            case 3:
                if (bh4Var.s != null) {
                    try {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.putExtra("android.intent.extra.TEXT", bh4Var.s);
                        bh4Var.r.startActivityForResult(Intent.createChooser(intent, qf6.M0(2131748856, null)), 500);
                        return;
                    } catch (Exception e) {
                        ve4.g(e, true);
                        return;
                    }
                }
                return;
            case 4:
                bh4 bh4Var3 = this.b;
                m8 m8Var2 = bh4Var3.y;
                if (m8Var2 != null) {
                    m8Var2.d(true);
                }
                dh4 dh4Var = bh4Var3.F.c;
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = dh4Var.d;
                if (tL_exportedChatlistInvite != null && tL_exportedChatlistInvite.url != null) {
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(bh4Var3.getContext());
                    editTextBoldCursor.setBackgroundDrawable(wtb.T(bh4Var3.getContext()));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bh4Var3.getContext());
                    int i2 = wtb.H5;
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.J = i2;
                    qdVar.S = qf6.M0(2131750721, null);
                    alertDialog$Builder.g(qf6.M0(2131752562, null), new wg4(editTextBoldCursor, (byte) 0));
                    LinearLayout linearLayout = new LinearLayout(bh4Var3.getContext());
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
                    editTextBoldCursor.setHint(dh4Var.c.b);
                    uub.D(editTextBoldCursor, wtb.t5, null);
                    uub.l(editTextBoldCursor, 30, i3, null);
                    editTextBoldCursor.setCursorSize(pl.M(20.0f));
                    editTextBoldCursor.setCursorWidth(1.5f);
                    editTextBoldCursor.setPadding(0, pl.M(4.0f), 0, 0);
                    linearLayout.addView(editTextBoldCursor, sye.t(-1, 36, 51, 24, 6, 24, 0));
                    editTextBoldCursor.setOnEditorActionListener(new xg4(alertDialog$Builder, (byte) 0));
                    editTextBoldCursor.addTextChangedListener(new ah4(editTextBoldCursor, (byte) 0));
                    if (!TextUtils.isEmpty(tL_exportedChatlistInvite.title)) {
                        editTextBoldCursor.setText(tL_exportedChatlistInvite.title);
                        editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    }
                    alertDialog$Builder.j(qf6.M0(2131745658, null), new cw2(bh4Var3, editTextBoldCursor, alertDialog$Builder, false, (byte) 11));
                    qdVar.setOnShowListener(new yg4(editTextBoldCursor, (byte) 0));
                    qdVar.setOnDismissListener(new zg4(editTextBoldCursor, (byte) 0));
                    qdVar.show();
                    qdVar.o(wtb.w0(null, i3, false));
                    editTextBoldCursor.requestFocus();
                    return;
                }
                return;
            case 5:
                m8 m8Var3 = bh4Var.y;
                if (m8Var3 != null) {
                    m8Var3.d(true);
                }
                if (bh4Var.s != null) {
                    u39 u39Var = new u39(bh4Var.getContext(), qf6.M0(2131748916, null), bh4Var.s, qf6.M0(2131746220, null), false);
                    u39Var.y0();
                    u39Var.show();
                    return;
                }
                return;
            default:
                m8 m8Var4 = bh4Var.y;
                if (m8Var4 != null) {
                    m8Var4.d(true);
                }
                TL_chatlists.TL_chatlists_deleteExportedInvite tL_chatlists_deleteExportedInvite = new TL_chatlists.TL_chatlists_deleteExportedInvite();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tL_chatlists_deleteExportedInvite.chatlist = tL_inputChatlistDialogFilter;
                dh4 dh4Var2 = bh4Var.F.c;
                tL_inputChatlistDialogFilter.filter_id = dh4Var2.c.a;
                tL_chatlists_deleteExportedInvite.slug = dh4Var2.e0();
                qd qdVar2 = new qd(3, null, bh4Var.getContext());
                qdVar2.q(180L);
                dh4Var2.getConnectionsManager().sendRequest(tL_chatlists_deleteExportedInvite, new qy3(bh4Var, qdVar2, (byte) 1));
                return;
        }
    }
}
