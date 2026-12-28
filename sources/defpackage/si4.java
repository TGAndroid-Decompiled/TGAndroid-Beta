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
public final class si4 implements View.OnClickListener {
    public final byte a;
    public final cj4 b;

    public si4(cj4 cj4Var, byte b) {
        this.a = b;
        this.b = cj4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        cj4 cj4Var = this.b;
        switch (b) {
            case 0:
                String str = cj4Var.s;
                if (str != null) {
                    nm.g(str);
                    u41.b0(cj4Var.r).i(ki6.M0(2131748560, null)).j();
                    return;
                }
                return;
            case 1:
                cj4 cj4Var2 = this.b;
                FrameLayout frameLayout = cj4Var2.a;
                if (frameLayout.getBackground() instanceof RippleDrawable) {
                    frameLayout.getBackground().setState(new int[]{16842919, 16842910});
                    cj4Var2.postDelayed(new wy3(cj4Var2, (byte) 29), 180L);
                }
                float[] fArr = cj4Var2.H;
                if (cj4Var2.y == null && cj4Var2.s != null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(cj4Var2.getContext(), null);
                    a8 a8Var = new a8(cj4Var2.getContext(), true, false);
                    a8Var.k(ki6.M0(2131751187, null), 2131232131, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var, nqh.o(-1, 48));
                    a8Var.setOnClickListener(new si4(cj4Var2, (byte) 4));
                    a8 a8Var2 = new a8(cj4Var2.getContext(), false, false);
                    a8Var2.k(ki6.M0(2131750352, null), 2131232335, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, nqh.o(-1, 48));
                    a8Var2.setOnClickListener(new si4(cj4Var2, (byte) 5));
                    a8 a8Var3 = new a8(cj4Var2.getContext(), false, true);
                    a8Var3.k(ki6.M0(2131751457, null), 2131232123, null);
                    int i = aje.j7;
                    a8Var3.c(i, i);
                    a8Var3.i(0.12f, i);
                    a8Var3.setOnClickListener(new si4(cj4Var2, (byte) 6));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var3, nqh.o(-1, 48));
                    FrameLayout overlayContainerView = cj4Var2.r.getParentLayout().getOverlayContainerView();
                    if (overlayContainerView != null) {
                        wi4.a(frameLayout, overlayContainerView, fArr);
                        float f = fArr[1];
                        t91 t91Var = new t91(cj4Var2, cj4Var2.getContext(), overlayContainerView, (byte) 6);
                        hb hbVar = new hb(t91Var, (byte) 3);
                        overlayContainerView.getViewTreeObserver().addOnPreDrawListener(hbVar);
                        overlayContainerView.addView(t91Var, nqh.c(-1.0f, -1));
                        float f2 = 0.0f;
                        t91Var.setAlpha(0.0f);
                        t91Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), 0));
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        cj4Var2.y = m8Var;
                        m8Var.setOnDismissListener(new ui4(cj4Var2, t91Var, overlayContainerView, hbVar, (byte) 0));
                        cj4Var2.y.setOutsideTouchable(true);
                        cj4Var2.y.setFocusable(true);
                        cj4Var2.y.setBackgroundDrawable(new ColorDrawable(0));
                        cj4Var2.y.setAnimationStyle(2131755192);
                        cj4Var2.y.setInputMethodMode(2);
                        cj4Var2.y.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new tu3(cj4Var2, (byte) 22));
                        if (nm.S1()) {
                            f += overlayContainerView.getPaddingTop();
                            f2 = 0.0f - overlayContainerView.getPaddingLeft();
                        }
                        cj4Var2.y.showAtLocation(overlayContainerView, 0, (int) (overlayContainerView.getX() + ((overlayContainerView.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - nm.M(16.0f)) + f2), (int) (overlayContainerView.getY() + f + frameLayout.getMeasuredHeight()));
                        return;
                    }
                    return;
                }
                return;
            case 2:
                String str2 = cj4Var.s;
                if (str2 != null) {
                    nm.g(str2);
                    u41.b0(cj4Var.r).i(ki6.M0(2131748560, null)).j();
                    return;
                }
                return;
            case 3:
                if (cj4Var.s != null) {
                    try {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.putExtra("android.intent.extra.TEXT", cj4Var.s);
                        cj4Var.r.startActivityForResult(Intent.createChooser(intent, ki6.M0(2131748752, null)), 500);
                        return;
                    } catch (Exception e) {
                        tg4.g(e, true);
                        return;
                    }
                }
                return;
            case 4:
                cj4 cj4Var3 = this.b;
                m8 m8Var2 = cj4Var3.y;
                if (m8Var2 != null) {
                    m8Var2.d(true);
                }
                ej4 ej4Var = cj4Var3.I.c;
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = ej4Var.d;
                if (tL_exportedChatlistInvite != null && tL_exportedChatlistInvite.url != null) {
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(cj4Var3.getContext());
                    editTextBoldCursor.setBackgroundDrawable(aje.R(cj4Var3.getContext()));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(cj4Var3.getContext());
                    int i2 = aje.B5;
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.M = i2;
                    zeVar.V = ki6.M0(2131750687, null);
                    alertDialog$Builder.g(ki6.M0(2131752532, null), new xi4(editTextBoldCursor, (byte) 0));
                    LinearLayout linearLayout = new LinearLayout(cj4Var3.getContext());
                    linearLayout.setOrientation(1);
                    alertDialog$Builder.n(linearLayout);
                    editTextBoldCursor.setTextSize(1, 16.0f);
                    int i3 = aje.d5;
                    cke.X(editTextBoldCursor, i3, null);
                    editTextBoldCursor.setMaxLines(1);
                    editTextBoldCursor.setLines(1);
                    editTextBoldCursor.setInputType(16385);
                    editTextBoldCursor.setGravity(51);
                    editTextBoldCursor.setSingleLine(true);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setHint(ej4Var.c.b);
                    cke.D(editTextBoldCursor, aje.n5, null);
                    cke.l(editTextBoldCursor, 30, i3, null);
                    editTextBoldCursor.setCursorSize(nm.M(20.0f));
                    editTextBoldCursor.setCursorWidth(1.5f);
                    editTextBoldCursor.setPadding(0, nm.M(4.0f), 0, 0);
                    linearLayout.addView(editTextBoldCursor, nqh.t(-1, 36, 51, 24, 6, 24, 0));
                    editTextBoldCursor.setOnEditorActionListener(new yi4(alertDialog$Builder, (byte) 0));
                    editTextBoldCursor.addTextChangedListener(new bj4(editTextBoldCursor, (byte) 0));
                    if (!TextUtils.isEmpty(tL_exportedChatlistInvite.title)) {
                        editTextBoldCursor.setText(tL_exportedChatlistInvite.title);
                        editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    }
                    alertDialog$Builder.j(ki6.M0(2131745508, null), new ew2(cj4Var3, editTextBoldCursor, alertDialog$Builder, false, (byte) 11));
                    zeVar.setOnShowListener(new zi4(editTextBoldCursor, (byte) 0));
                    zeVar.setOnDismissListener(new aj4(editTextBoldCursor, (byte) 0));
                    zeVar.show();
                    zeVar.p(aje.v0(null, i3, false));
                    editTextBoldCursor.requestFocus();
                    return;
                }
                return;
            case 5:
                m8 m8Var3 = cj4Var.y;
                if (m8Var3 != null) {
                    m8Var3.d(true);
                }
                if (cj4Var.s != null) {
                    z69 z69Var = new z69(cj4Var.getContext(), ki6.M0(2131748812, null), cj4Var.s, ki6.M0(2131746070, null), false);
                    z69Var.z0();
                    z69Var.show();
                    return;
                }
                return;
            default:
                m8 m8Var4 = cj4Var.y;
                if (m8Var4 != null) {
                    m8Var4.d(true);
                }
                ?? tLMethod = new TLMethod();
                ?? tLObject = new TLObject();
                tLMethod.chatlist = tLObject;
                ej4 ej4Var2 = cj4Var.I.c;
                tLObject.filter_id = ej4Var2.c.a;
                tLMethod.slug = ej4Var2.m0();
                ze zeVar2 = new ze(3, null, cj4Var.getContext());
                zeVar2.r(180L);
                ej4Var2.getConnectionsManager().sendRequest(tLMethod, new i04(cj4Var, zeVar2, (byte) 2));
                return;
        }
    }
}
