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
public final class kh4 implements View.OnClickListener {
    public final byte a;
    public final th4 b;

    public kh4(th4 th4Var, byte b) {
        this.a = b;
        this.b = th4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        th4 th4Var = this.b;
        switch (b) {
            case 0:
                String str = th4Var.s;
                if (str != null) {
                    bm.g(str);
                    m41.b0(th4Var.r).i(kh6.M0(2131748656, null)).j();
                    return;
                }
                return;
            case 1:
                th4 th4Var2 = this.b;
                FrameLayout frameLayout = th4Var2.a;
                if (frameLayout.getBackground() instanceof RippleDrawable) {
                    frameLayout.getBackground().setState(new int[]{16842919, 16842910});
                    th4Var2.postDelayed(new ux3(th4Var2, (byte) 26), 180L);
                }
                float[] fArr = th4Var2.E;
                if (th4Var2.y == null && th4Var2.s != null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(th4Var2.getContext(), null);
                    c8 c8Var = new c8(th4Var2.getContext(), true, false);
                    c8Var.k(kh6.M0(2131751222, null), 2131232126, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var, k1f.o(-1, 48));
                    c8Var.setOnClickListener(new kh4(th4Var2, (byte) 4));
                    c8 c8Var2 = new c8(th4Var2.getContext(), false, false);
                    c8Var2.k(kh6.M0(2131750426, null), 2131232330, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, k1f.o(-1, 48));
                    c8Var2.setOnClickListener(new kh4(th4Var2, (byte) 5));
                    c8 c8Var3 = new c8(th4Var2.getContext(), false, true);
                    c8Var3.k(kh6.M0(2131751492, null), 2131232118, null);
                    int i = nwb.p7;
                    c8Var3.c(i, i);
                    c8Var3.i(0.12f, i);
                    c8Var3.setOnClickListener(new kh4(th4Var2, (byte) 6));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var3, k1f.o(-1, 48));
                    FrameLayout overlayContainerView = th4Var2.r.getParentLayout().getOverlayContainerView();
                    if (overlayContainerView != null) {
                        nh4.a(frameLayout, overlayContainerView, fArr);
                        float f = fArr[1];
                        k91 k91Var = new k91(th4Var2, th4Var2.getContext(), overlayContainerView, (byte) 7);
                        jb jbVar = new jb(k91Var, (byte) 3);
                        overlayContainerView.getViewTreeObserver().addOnPreDrawListener(jbVar);
                        overlayContainerView.addView(k91Var, k1f.c(-1.0f, -1));
                        float f2 = 0.0f;
                        k91Var.setAlpha(0.0f);
                        k91Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), 0));
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        th4Var2.y = o8Var;
                        o8Var.setOnDismissListener(new lh4(th4Var2, k91Var, overlayContainerView, jbVar, (byte) 0));
                        th4Var2.y.setOutsideTouchable(true);
                        th4Var2.y.setFocusable(true);
                        th4Var2.y.setBackgroundDrawable(new ColorDrawable(0));
                        th4Var2.y.setAnimationStyle(2131755192);
                        th4Var2.y.setInputMethodMode(2);
                        th4Var2.y.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new nw3(th4Var2, (byte) 20));
                        if (bm.R1()) {
                            f += overlayContainerView.getPaddingTop();
                            f2 = 0.0f - overlayContainerView.getPaddingLeft();
                        }
                        th4Var2.y.showAtLocation(overlayContainerView, 0, (int) (overlayContainerView.getX() + ((overlayContainerView.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - bm.M(16.0f)) + f2), (int) (overlayContainerView.getY() + f + frameLayout.getMeasuredHeight()));
                        return;
                    }
                    return;
                }
                return;
            case 2:
                String str2 = th4Var.s;
                if (str2 != null) {
                    bm.g(str2);
                    m41.b0(th4Var.r).i(kh6.M0(2131748656, null)).j();
                    return;
                }
                return;
            case 3:
                if (th4Var.s != null) {
                    try {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.putExtra("android.intent.extra.TEXT", th4Var.s);
                        th4Var.r.startActivityForResult(Intent.createChooser(intent, kh6.M0(2131748848, null)), 500);
                        return;
                    } catch (Exception e) {
                        mf4.g(e, true);
                        return;
                    }
                }
                return;
            case 4:
                th4 th4Var3 = this.b;
                o8 o8Var2 = th4Var3.y;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                }
                vh4 vh4Var = th4Var3.F.c;
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = vh4Var.d;
                if (tL_exportedChatlistInvite != null && tL_exportedChatlistInvite.url != null) {
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(th4Var3.getContext());
                    editTextBoldCursor.setBackgroundDrawable(nwb.T(th4Var3.getContext()));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(th4Var3.getContext());
                    int i2 = nwb.H5;
                    de deVar = alertDialog$Builder.a;
                    deVar.J = i2;
                    deVar.S = kh6.M0(2131750722, null);
                    alertDialog$Builder.g(kh6.M0(2131752563, null), new oh4(editTextBoldCursor, (byte) 0));
                    LinearLayout linearLayout = new LinearLayout(th4Var3.getContext());
                    linearLayout.setOrientation(1);
                    alertDialog$Builder.n(linearLayout);
                    editTextBoldCursor.setTextSize(1, 16.0f);
                    int i3 = nwb.j5;
                    lxb.X(editTextBoldCursor, i3, null);
                    editTextBoldCursor.setMaxLines(1);
                    editTextBoldCursor.setLines(1);
                    editTextBoldCursor.setInputType(16385);
                    editTextBoldCursor.setGravity(51);
                    editTextBoldCursor.setSingleLine(true);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setHint(vh4Var.c.b);
                    lxb.D(editTextBoldCursor, nwb.t5, null);
                    lxb.l(editTextBoldCursor, 30, i3, null);
                    editTextBoldCursor.setCursorSize(bm.M(20.0f));
                    editTextBoldCursor.setCursorWidth(1.5f);
                    editTextBoldCursor.setPadding(0, bm.M(4.0f), 0, 0);
                    linearLayout.addView(editTextBoldCursor, k1f.t(-1, 36, 51, 24, 6, 24, 0));
                    editTextBoldCursor.setOnEditorActionListener(new ph4(alertDialog$Builder, (byte) 0));
                    editTextBoldCursor.addTextChangedListener(new sh4(editTextBoldCursor, (byte) 0));
                    if (!TextUtils.isEmpty(tL_exportedChatlistInvite.title)) {
                        editTextBoldCursor.setText(tL_exportedChatlistInvite.title);
                        editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    }
                    alertDialog$Builder.j(kh6.M0(2131745610, null), new lw2(th4Var3, editTextBoldCursor, alertDialog$Builder, false, (byte) 11));
                    deVar.setOnShowListener(new qh4(editTextBoldCursor, (byte) 0));
                    deVar.setOnDismissListener(new rh4(editTextBoldCursor, (byte) 0));
                    deVar.show();
                    deVar.p(nwb.x0(null, i3, false));
                    editTextBoldCursor.requestFocus();
                    return;
                }
                return;
            case 5:
                o8 o8Var3 = th4Var.y;
                if (o8Var3 != null) {
                    o8Var3.d(true);
                }
                if (th4Var.s != null) {
                    u69 u69Var = new u69(th4Var.getContext(), kh6.M0(2131748908, null), th4Var.s, kh6.M0(2131746172, null), false);
                    u69Var.y0();
                    u69Var.show();
                    return;
                }
                return;
            default:
                o8 o8Var4 = th4Var.y;
                if (o8Var4 != null) {
                    o8Var4.d(true);
                }
                TL_chatlists.TL_chatlists_deleteExportedInvite tL_chatlists_deleteExportedInvite = new TL_chatlists.TL_chatlists_deleteExportedInvite();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tL_chatlists_deleteExportedInvite.chatlist = tL_inputChatlistDialogFilter;
                vh4 vh4Var2 = th4Var.F.c;
                tL_inputChatlistDialogFilter.filter_id = vh4Var2.c.a;
                tL_chatlists_deleteExportedInvite.slug = vh4Var2.e0();
                de deVar2 = new de(3, null, th4Var.getContext());
                deVar2.r(180L);
                vh4Var2.getConnectionsManager().sendRequest(tL_chatlists_deleteExportedInvite, new zy3(th4Var, deVar2, (byte) 1));
                return;
        }
    }
}
