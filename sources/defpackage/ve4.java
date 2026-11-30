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
public final class ve4 implements View.OnClickListener {
    public final byte a;
    public final ef4 b;

    public ve4(ef4 ef4Var, byte b) {
        this.a = b;
        this.b = ef4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ef4 ef4Var = this.b;
        switch (b) {
            case 0:
                String str = ef4Var.s;
                if (str != null) {
                    gl.g(str);
                    e31.b0(ef4Var.r).i(sc6.M0(2131748667, null)).j();
                    return;
                }
                return;
            case 1:
                ef4 ef4Var2 = this.b;
                FrameLayout frameLayout = ef4Var2.a;
                if (frameLayout.getBackground() instanceof RippleDrawable) {
                    frameLayout.getBackground().setState(new int[]{16842919, 16842910});
                    ef4Var2.postDelayed(new uw3(ef4Var2, (byte) 21), 180L);
                }
                float[] fArr = ef4Var2.E;
                if (ef4Var2.y == null && ef4Var2.s != null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(ef4Var2.getContext(), null);
                    a8 a8Var = new a8(ef4Var2.getContext(), true, false);
                    a8Var.j(sc6.M0(2131751221, null), 2131232124, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var, que.o(-1, 48));
                    a8Var.setOnClickListener(new ve4(ef4Var2, (byte) 4));
                    a8 a8Var2 = new a8(ef4Var2.getContext(), false, false);
                    a8Var2.j(sc6.M0(2131750425, null), 2131232328, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, que.o(-1, 48));
                    a8Var2.setOnClickListener(new ve4(ef4Var2, (byte) 5));
                    a8 a8Var3 = new a8(ef4Var2.getContext(), false, true);
                    a8Var3.j(sc6.M0(2131751491, null), 2131232116, null);
                    int i = pqb.p7;
                    a8Var3.c(i, i);
                    a8Var3.h(0.12f, i);
                    a8Var3.setOnClickListener(new ve4(ef4Var2, (byte) 6));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var3, que.o(-1, 48));
                    FrameLayout overlayContainerView = ef4Var2.r.getParentLayout().getOverlayContainerView();
                    if (overlayContainerView != null) {
                        ye4.a(frameLayout, overlayContainerView, fArr);
                        float f = fArr[1];
                        b81 b81Var = new b81(ef4Var2, ef4Var2.getContext(), overlayContainerView, (byte) 7);
                        fb fbVar = new fb(b81Var, (byte) 3);
                        overlayContainerView.getViewTreeObserver().addOnPreDrawListener(fbVar);
                        overlayContainerView.addView(b81Var, que.c(-1.0f, -1));
                        float f2 = 0.0f;
                        b81Var.setAlpha(0.0f);
                        b81Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), 0));
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        ef4Var2.y = m8Var;
                        m8Var.setOnDismissListener(new we4(ef4Var2, b81Var, overlayContainerView, fbVar, (byte) 0));
                        ef4Var2.y.setOutsideTouchable(true);
                        ef4Var2.y.setFocusable(true);
                        ef4Var2.y.setBackgroundDrawable(new ColorDrawable(0));
                        ef4Var2.y.setAnimationStyle(2131755192);
                        ef4Var2.y.setInputMethodMode(2);
                        ef4Var2.y.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new ou3(ef4Var2, (byte) 19));
                        if (gl.P1()) {
                            f += overlayContainerView.getPaddingTop();
                            f2 = 0.0f - overlayContainerView.getPaddingLeft();
                        }
                        ef4Var2.y.showAtLocation(overlayContainerView, 0, (int) (overlayContainerView.getX() + ((overlayContainerView.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - gl.M(16.0f)) + f2), (int) (overlayContainerView.getY() + f + frameLayout.getMeasuredHeight()));
                        return;
                    }
                    return;
                }
                return;
            case 2:
                String str2 = ef4Var.s;
                if (str2 != null) {
                    gl.g(str2);
                    e31.b0(ef4Var.r).i(sc6.M0(2131748667, null)).j();
                    return;
                }
                return;
            case 3:
                if (ef4Var.s != null) {
                    try {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.putExtra("android.intent.extra.TEXT", ef4Var.s);
                        ef4Var.r.startActivityForResult(Intent.createChooser(intent, sc6.M0(2131748856, null)), 500);
                        return;
                    } catch (Exception e) {
                        yc4.g(e, true);
                        return;
                    }
                }
                return;
            case 4:
                ef4 ef4Var3 = this.b;
                m8 m8Var2 = ef4Var3.y;
                if (m8Var2 != null) {
                    m8Var2.d(true);
                }
                gf4 gf4Var = ef4Var3.F.c;
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = gf4Var.d;
                if (tL_exportedChatlistInvite != null && tL_exportedChatlistInvite.url != null) {
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(ef4Var3.getContext());
                    editTextBoldCursor.setBackgroundDrawable(pqb.T(ef4Var3.getContext()));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ef4Var3.getContext());
                    int i2 = pqb.H5;
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.J = i2;
                    hdVar.S = sc6.M0(2131750721, null);
                    alertDialog$Builder.g(sc6.M0(2131752562, null), new ze4(editTextBoldCursor, (byte) 0));
                    LinearLayout linearLayout = new LinearLayout(ef4Var3.getContext());
                    linearLayout.setOrientation(1);
                    alertDialog$Builder.n(linearLayout);
                    editTextBoldCursor.setTextSize(1, 16.0f);
                    int i3 = pqb.j5;
                    nrb.X(editTextBoldCursor, i3, null);
                    editTextBoldCursor.setMaxLines(1);
                    editTextBoldCursor.setLines(1);
                    editTextBoldCursor.setInputType(16385);
                    editTextBoldCursor.setGravity(51);
                    editTextBoldCursor.setSingleLine(true);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setHint(gf4Var.c.b);
                    nrb.D(editTextBoldCursor, pqb.t5, null);
                    nrb.l(editTextBoldCursor, 30, i3, null);
                    editTextBoldCursor.setCursorSize(gl.M(20.0f));
                    editTextBoldCursor.setCursorWidth(1.5f);
                    editTextBoldCursor.setPadding(0, gl.M(4.0f), 0, 0);
                    linearLayout.addView(editTextBoldCursor, que.t(-1, 36, 51, 24, 6, 24, 0));
                    editTextBoldCursor.setOnEditorActionListener(new af4(alertDialog$Builder, (byte) 0));
                    editTextBoldCursor.addTextChangedListener(new df4(editTextBoldCursor, (byte) 0));
                    if (!TextUtils.isEmpty(tL_exportedChatlistInvite.title)) {
                        editTextBoldCursor.setText(tL_exportedChatlistInvite.title);
                        editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    }
                    alertDialog$Builder.j(sc6.M0(2131745666, null), new ou2(ef4Var3, editTextBoldCursor, alertDialog$Builder, false, (byte) 11));
                    hdVar.setOnShowListener(new bf4(editTextBoldCursor, (byte) 0));
                    hdVar.setOnDismissListener(new cf4(editTextBoldCursor, (byte) 0));
                    hdVar.show();
                    hdVar.o(pqb.w0(null, i3, false));
                    editTextBoldCursor.requestFocus();
                    return;
                }
                return;
            case 5:
                m8 m8Var3 = ef4Var.y;
                if (m8Var3 != null) {
                    m8Var3.d(true);
                }
                if (ef4Var.s != null) {
                    r09 r09Var = new r09(ef4Var.getContext(), sc6.M0(2131748916, null), ef4Var.s, sc6.M0(2131746225, null), false);
                    r09Var.E0();
                    r09Var.show();
                    return;
                }
                return;
            default:
                m8 m8Var4 = ef4Var.y;
                if (m8Var4 != null) {
                    m8Var4.d(true);
                }
                TL_chatlists.TL_chatlists_deleteExportedInvite tL_chatlists_deleteExportedInvite = new TL_chatlists.TL_chatlists_deleteExportedInvite();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tL_chatlists_deleteExportedInvite.chatlist = tL_inputChatlistDialogFilter;
                gf4 gf4Var2 = ef4Var.F.c;
                tL_inputChatlistDialogFilter.filter_id = gf4Var2.c.a;
                tL_chatlists_deleteExportedInvite.slug = gf4Var2.c0();
                hd hdVar2 = new hd(3, null, ef4Var.getContext());
                hdVar2.q(180L);
                gf4Var2.getConnectionsManager().sendRequest(tL_chatlists_deleteExportedInvite, new vw3(ef4Var, hdVar2, (byte) 1));
                return;
        }
    }
}
