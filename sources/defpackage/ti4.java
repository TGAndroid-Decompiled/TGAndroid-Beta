package defpackage;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ti4 implements View.OnClickListener {
    public final byte a;
    public final dj4 b;

    public ti4(dj4 dj4Var, byte b) {
        this.a = b;
        this.b = dj4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        dj4 dj4Var = this.b;
        switch (b) {
            case 0:
                String str = dj4Var.s;
                if (str != null) {
                    nm.g(str);
                    v41.b0(dj4Var.r).i(fj6.M0(2131748557, null)).j();
                    return;
                }
                return;
            case 1:
                dj4 dj4Var2 = this.b;
                FrameLayout frameLayout = dj4Var2.a;
                if (frameLayout.getBackground() instanceof RippleDrawable) {
                    frameLayout.getBackground().setState(new int[]{16842919, 16842910});
                    dj4Var2.postDelayed(new xy3(dj4Var2, (byte) 29), 180L);
                }
                float[] fArr = dj4Var2.H;
                if (dj4Var2.y == null && dj4Var2.s != null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(dj4Var2.getContext(), null);
                    a8 a8Var = new a8(dj4Var2.getContext(), true, false);
                    a8Var.k(fj6.M0(2131751187, null), 2131232131, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var, euh.o(-1, 48));
                    a8Var.setOnClickListener(new ti4(dj4Var2, (byte) 4));
                    a8 a8Var2 = new a8(dj4Var2.getContext(), false, false);
                    a8Var2.k(fj6.M0(2131750352, null), 2131232335, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, euh.o(-1, 48));
                    a8Var2.setOnClickListener(new ti4(dj4Var2, (byte) 5));
                    a8 a8Var3 = new a8(dj4Var2.getContext(), false, true);
                    a8Var3.k(fj6.M0(2131751457, null), 2131232123, null);
                    int i = yle.j7;
                    a8Var3.c(i, i);
                    a8Var3.i(0.12f, i);
                    a8Var3.setOnClickListener(new ti4(dj4Var2, (byte) 6));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var3, euh.o(-1, 48));
                    FrameLayout overlayContainerView = dj4Var2.r.getParentLayout().getOverlayContainerView();
                    if (overlayContainerView != null) {
                        xi4.a(frameLayout, overlayContainerView, fArr);
                        float f = fArr[1];
                        u91 u91Var = new u91(dj4Var2, dj4Var2.getContext(), overlayContainerView, (byte) 6);
                        hb hbVar = new hb(u91Var, (byte) 3);
                        overlayContainerView.getViewTreeObserver().addOnPreDrawListener(hbVar);
                        overlayContainerView.addView(u91Var, euh.c(-1.0f, -1));
                        float f2 = 0.0f;
                        u91Var.setAlpha(0.0f);
                        u91Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), 0));
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        dj4Var2.y = m8Var;
                        m8Var.setOnDismissListener(new vi4(dj4Var2, u91Var, overlayContainerView, hbVar, (byte) 0));
                        dj4Var2.y.setOutsideTouchable(true);
                        dj4Var2.y.setFocusable(true);
                        dj4Var2.y.setBackgroundDrawable(new ColorDrawable(0));
                        dj4Var2.y.setAnimationStyle(2131755192);
                        dj4Var2.y.setInputMethodMode(2);
                        dj4Var2.y.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new uu3(dj4Var2, (byte) 22));
                        if (nm.S1()) {
                            f += overlayContainerView.getPaddingTop();
                            f2 = 0.0f - overlayContainerView.getPaddingLeft();
                        }
                        dj4Var2.y.showAtLocation(overlayContainerView, 0, (int) (overlayContainerView.getX() + ((overlayContainerView.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - nm.M(16.0f)) + f2), (int) (overlayContainerView.getY() + f + frameLayout.getMeasuredHeight()));
                        return;
                    }
                    return;
                }
                return;
            case 2:
                String str2 = dj4Var.s;
                if (str2 != null) {
                    nm.g(str2);
                    v41.b0(dj4Var.r).i(fj6.M0(2131748557, null)).j();
                    return;
                }
                return;
            case 3:
                if (dj4Var.s != null) {
                    try {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.putExtra("android.intent.extra.TEXT", dj4Var.s);
                        dj4Var.r.startActivityForResult(Intent.createChooser(intent, fj6.M0(2131748752, null)), 500);
                        return;
                    } catch (Exception e) {
                        ug4.g(e, true);
                        return;
                    }
                }
                return;
            case 4:
                dj4 dj4Var3 = this.b;
                m8 m8Var2 = dj4Var3.y;
                if (m8Var2 != null) {
                    m8Var2.d(true);
                }
                fj4 fj4Var = dj4Var3.I.c;
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = fj4Var.d;
                if (tL_exportedChatlistInvite != null && tL_exportedChatlistInvite.url != null) {
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(dj4Var3.getContext());
                    editTextBoldCursor.setBackgroundDrawable(yle.R(dj4Var3.getContext()));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dj4Var3.getContext());
                    int i2 = yle.B5;
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.M = i2;
                    zeVar.V = fj6.M0(2131750687, null);
                    alertDialog$Builder.g(fj6.M0(2131752532, null), new yi4(editTextBoldCursor, (byte) 0));
                    LinearLayout linearLayout = new LinearLayout(dj4Var3.getContext());
                    linearLayout.setOrientation(1);
                    alertDialog$Builder.n(linearLayout);
                    editTextBoldCursor.setTextSize(1, 16.0f);
                    int i3 = yle.d5;
                    ane.X(editTextBoldCursor, i3, null);
                    editTextBoldCursor.setMaxLines(1);
                    editTextBoldCursor.setLines(1);
                    editTextBoldCursor.setInputType(16385);
                    editTextBoldCursor.setGravity(51);
                    editTextBoldCursor.setSingleLine(true);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setHint(fj4Var.c.b);
                    ane.D(editTextBoldCursor, yle.n5, null);
                    ane.l(editTextBoldCursor, 30, i3, null);
                    editTextBoldCursor.setCursorSize(nm.M(20.0f));
                    editTextBoldCursor.setCursorWidth(1.5f);
                    editTextBoldCursor.setPadding(0, nm.M(4.0f), 0, 0);
                    linearLayout.addView(editTextBoldCursor, euh.t(-1, 36, 51, 24, 6, 24, 0));
                    editTextBoldCursor.setOnEditorActionListener(new zi4(alertDialog$Builder, (byte) 0));
                    editTextBoldCursor.addTextChangedListener(new cj4(editTextBoldCursor, (byte) 0));
                    if (!TextUtils.isEmpty(tL_exportedChatlistInvite.title)) {
                        editTextBoldCursor.setText(tL_exportedChatlistInvite.title);
                        editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    }
                    alertDialog$Builder.j(fj6.M0(2131745475, null), new fw2(dj4Var3, editTextBoldCursor, alertDialog$Builder, false, (byte) 11));
                    zeVar.setOnShowListener(new aj4(editTextBoldCursor, (byte) 0));
                    zeVar.setOnDismissListener(new bj4(editTextBoldCursor, (byte) 0));
                    zeVar.show();
                    zeVar.p(yle.v0(null, i3, false));
                    editTextBoldCursor.requestFocus();
                    return;
                }
                return;
            case 5:
                m8 m8Var3 = dj4Var.y;
                if (m8Var3 != null) {
                    m8Var3.d(true);
                }
                if (dj4Var.s != null) {
                    s89 s89Var = new s89(dj4Var.getContext(), fj6.M0(2131748812, null), dj4Var.s, fj6.M0(2131746037, null), false);
                    s89Var.z0();
                    s89Var.show();
                    return;
                }
                return;
            default:
                m8 m8Var4 = dj4Var.y;
                if (m8Var4 != null) {
                    m8Var4.d(true);
                }
                ?? tLMethod = new TLMethod();
                ?? tLObject = new TLObject();
                tLMethod.chatlist = tLObject;
                fj4 fj4Var2 = dj4Var.I.c;
                tLObject.filter_id = fj4Var2.c.a;
                tLMethod.slug = fj4Var2.m0();
                ze zeVar2 = new ze(3, null, dj4Var.getContext());
                zeVar2.r(180L);
                fj4Var2.getConnectionsManager().sendRequest(tLMethod, new j04(dj4Var, zeVar2, (byte) 2));
                return;
        }
    }
}
