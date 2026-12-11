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
public final class jh4 implements View.OnClickListener {
    public final byte a;
    public final sh4 b;

    public jh4(sh4 sh4Var, byte b) {
        this.a = b;
        this.b = sh4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        sh4 sh4Var = this.b;
        switch (b) {
            case 0:
                String str = sh4Var.s;
                if (str != null) {
                    am.g(str);
                    m41.b0(sh4Var.r).i(jh6.M0(2131748648, null)).j();
                    return;
                }
                return;
            case 1:
                sh4 sh4Var2 = this.b;
                FrameLayout frameLayout = sh4Var2.a;
                if (frameLayout.getBackground() instanceof RippleDrawable) {
                    frameLayout.getBackground().setState(new int[]{16842919, 16842910});
                    sh4Var2.postDelayed(new fy3(sh4Var2, (byte) 24), 180L);
                }
                float[] fArr = sh4Var2.E;
                if (sh4Var2.y == null && sh4Var2.s != null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(sh4Var2.getContext(), null);
                    c8 c8Var = new c8(sh4Var2.getContext(), true, false);
                    c8Var.k(jh6.M0(2131751223, null), 2131232126, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var, b1f.o(-1, 48));
                    c8Var.setOnClickListener(new jh4(sh4Var2, (byte) 4));
                    c8 c8Var2 = new c8(sh4Var2.getContext(), false, false);
                    c8Var2.k(jh6.M0(2131750427, null), 2131232330, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, b1f.o(-1, 48));
                    c8Var2.setOnClickListener(new jh4(sh4Var2, (byte) 5));
                    c8 c8Var3 = new c8(sh4Var2.getContext(), false, true);
                    c8Var3.k(jh6.M0(2131751493, null), 2131232118, null);
                    int i = jwb.p7;
                    c8Var3.c(i, i);
                    c8Var3.i(0.12f, i);
                    c8Var3.setOnClickListener(new jh4(sh4Var2, (byte) 6));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var3, b1f.o(-1, 48));
                    FrameLayout overlayContainerView = sh4Var2.r.getParentLayout().getOverlayContainerView();
                    if (overlayContainerView != null) {
                        mh4.a(frameLayout, overlayContainerView, fArr);
                        float f = fArr[1];
                        k91 k91Var = new k91(sh4Var2, sh4Var2.getContext(), overlayContainerView, (byte) 7);
                        ib ibVar = new ib(k91Var, (byte) 3);
                        overlayContainerView.getViewTreeObserver().addOnPreDrawListener(ibVar);
                        overlayContainerView.addView(k91Var, b1f.c(-1.0f, -1));
                        float f2 = 0.0f;
                        k91Var.setAlpha(0.0f);
                        k91Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), 0));
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        sh4Var2.y = o8Var;
                        o8Var.setOnDismissListener(new kh4(sh4Var2, k91Var, overlayContainerView, ibVar, (byte) 0));
                        sh4Var2.y.setOutsideTouchable(true);
                        sh4Var2.y.setFocusable(true);
                        sh4Var2.y.setBackgroundDrawable(new ColorDrawable(0));
                        sh4Var2.y.setAnimationStyle(2131755192);
                        sh4Var2.y.setInputMethodMode(2);
                        sh4Var2.y.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new lw3(sh4Var2, (byte) 20));
                        if (am.R1()) {
                            f += overlayContainerView.getPaddingTop();
                            f2 = 0.0f - overlayContainerView.getPaddingLeft();
                        }
                        sh4Var2.y.showAtLocation(overlayContainerView, 0, (int) (overlayContainerView.getX() + ((overlayContainerView.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - am.M(16.0f)) + f2), (int) (overlayContainerView.getY() + f + frameLayout.getMeasuredHeight()));
                        return;
                    }
                    return;
                }
                return;
            case 2:
                String str2 = sh4Var.s;
                if (str2 != null) {
                    am.g(str2);
                    m41.b0(sh4Var.r).i(jh6.M0(2131748648, null)).j();
                    return;
                }
                return;
            case 3:
                if (sh4Var.s != null) {
                    try {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.putExtra("android.intent.extra.TEXT", sh4Var.s);
                        sh4Var.r.startActivityForResult(Intent.createChooser(intent, jh6.M0(2131748840, null)), 500);
                        return;
                    } catch (Exception e) {
                        lf4.g(e, true);
                        return;
                    }
                }
                return;
            case 4:
                sh4 sh4Var3 = this.b;
                o8 o8Var2 = sh4Var3.y;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                }
                uh4 uh4Var = sh4Var3.F.c;
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = uh4Var.d;
                if (tL_exportedChatlistInvite != null && tL_exportedChatlistInvite.url != null) {
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(sh4Var3.getContext());
                    editTextBoldCursor.setBackgroundDrawable(jwb.T(sh4Var3.getContext()));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(sh4Var3.getContext());
                    int i2 = jwb.H5;
                    ce ceVar = alertDialog$Builder.a;
                    ceVar.J = i2;
                    ceVar.S = jh6.M0(2131750723, null);
                    alertDialog$Builder.g(jh6.M0(2131752564, null), new nh4(editTextBoldCursor, (byte) 0));
                    LinearLayout linearLayout = new LinearLayout(sh4Var3.getContext());
                    linearLayout.setOrientation(1);
                    alertDialog$Builder.n(linearLayout);
                    editTextBoldCursor.setTextSize(1, 16.0f);
                    int i3 = jwb.j5;
                    hxb.X(editTextBoldCursor, i3, null);
                    editTextBoldCursor.setMaxLines(1);
                    editTextBoldCursor.setLines(1);
                    editTextBoldCursor.setInputType(16385);
                    editTextBoldCursor.setGravity(51);
                    editTextBoldCursor.setSingleLine(true);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setHint(uh4Var.c.b);
                    hxb.D(editTextBoldCursor, jwb.t5, null);
                    hxb.l(editTextBoldCursor, 30, i3, null);
                    editTextBoldCursor.setCursorSize(am.M(20.0f));
                    editTextBoldCursor.setCursorWidth(1.5f);
                    editTextBoldCursor.setPadding(0, am.M(4.0f), 0, 0);
                    linearLayout.addView(editTextBoldCursor, b1f.t(-1, 36, 51, 24, 6, 24, 0));
                    editTextBoldCursor.setOnEditorActionListener(new oh4(alertDialog$Builder, (byte) 0));
                    editTextBoldCursor.addTextChangedListener(new rh4(editTextBoldCursor, (byte) 0));
                    if (!TextUtils.isEmpty(tL_exportedChatlistInvite.title)) {
                        editTextBoldCursor.setText(tL_exportedChatlistInvite.title);
                        editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    }
                    alertDialog$Builder.j(jh6.M0(2131745602, null), new jw2(sh4Var3, editTextBoldCursor, alertDialog$Builder, false, (byte) 11));
                    ceVar.setOnShowListener(new ph4(editTextBoldCursor, (byte) 0));
                    ceVar.setOnDismissListener(new qh4(editTextBoldCursor, (byte) 0));
                    ceVar.show();
                    ceVar.p(jwb.x0(null, i3, false));
                    editTextBoldCursor.requestFocus();
                    return;
                }
                return;
            case 5:
                o8 o8Var3 = sh4Var.y;
                if (o8Var3 != null) {
                    o8Var3.d(true);
                }
                if (sh4Var.s != null) {
                    k69 k69Var = new k69(sh4Var.getContext(), jh6.M0(2131748900, null), sh4Var.s, jh6.M0(2131746164, null), false);
                    k69Var.y0();
                    k69Var.show();
                    return;
                }
                return;
            default:
                o8 o8Var4 = sh4Var.y;
                if (o8Var4 != null) {
                    o8Var4.d(true);
                }
                TL_chatlists.TL_chatlists_deleteExportedInvite tL_chatlists_deleteExportedInvite = new TL_chatlists.TL_chatlists_deleteExportedInvite();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tL_chatlists_deleteExportedInvite.chatlist = tL_inputChatlistDialogFilter;
                uh4 uh4Var2 = sh4Var.F.c;
                tL_inputChatlistDialogFilter.filter_id = uh4Var2.c.a;
                tL_chatlists_deleteExportedInvite.slug = uh4Var2.f0();
                ce ceVar2 = new ce(3, null, sh4Var.getContext());
                ceVar2.r(180L);
                uh4Var2.getConnectionsManager().sendRequest(tL_chatlists_deleteExportedInvite, new xy3(sh4Var, ceVar2, (byte) 1));
                return;
        }
    }
}
