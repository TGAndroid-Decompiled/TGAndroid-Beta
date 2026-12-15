package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class aeb implements View.OnClickListener {
    public final byte a;
    public final peb b;

    public aeb(peb pebVar, byte b) {
        this.a = b;
        this.b = pebVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        TLRPC.StickerSet stickerSet;
        int i;
        bva bvaVar;
        byte b = this.a;
        peb pebVar = this.b;
        switch (b) {
            case 0:
                pebVar.dismiss();
                return;
            case 1:
                py6 d0 = py6.d0(pebVar.a);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = pebVar.I1;
                if (tL_messages_stickerSet != null && d0.D0(tL_messages_stickerSet.set.id, true)) {
                    z = false;
                } else {
                    z = true;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = pebVar.I1;
                if (tL_messages_stickerSet2 != null && (stickerSet = tL_messages_stickerSet2.set) != null && stickerSet.creator && pebVar.o1 == null) {
                    pebVar.n1.e(3, 2131232808, hi6.M0(2131744411, null));
                    pebVar.n1.e(4, 2131232126, hi6.M0(2131751223, null));
                    if (z) {
                        pebVar.o1 = pebVar.n1.e(5, 2131232118, hi6.M0(2131751557, null));
                    } else {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, pebVar.H0, pebVar.getContext());
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232067, hi6.M0(2131753742, null), false, pebVar.H0).setOnClickListener(new aeb(pebVar, (byte) 4));
                        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, hi6.M0(2131744421, null), false, pebVar.H0);
                        int i2 = cyb.k7;
                        pebVar.Q(i2);
                        c.c(i2, i2);
                        c.i(0.1f, i2);
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, hi6.M0(2131744414, null), false, pebVar.H0).setOnClickListener(new aeb(pebVar, (byte) 5));
                        c.setOnClickListener(new aeb(pebVar, (byte) 6));
                        pebVar.o1 = pebVar.n1.i(2131232118, null, hi6.M0(2131751557, null), actionBarPopupWindow$ActionBarPopupWindowLayout);
                    }
                    pebVar.n1.a(-1);
                    v97 v97Var = new v97(pebVar.a, 4, pebVar.H0, pebVar.getContext(), new ArrayList());
                    v97Var.setOnClickListener(new aeb(pebVar, (byte) 7));
                    v97Var.setTag(2131296439, 1);
                    t7 t7Var = pebVar.n1;
                    t7Var.q();
                    t7Var.b.a(v97Var, new LinearLayout.LayoutParams(-1, -2));
                    int u0 = cyb.u0(cyb.k7, pebVar.H0);
                    pebVar.o1.d(u0, u0);
                    pebVar.o1.setSelectorColor(cyb.p1(0.1f, u0));
                    if (pebVar.o1.getRightIcon() != null) {
                        pebVar.o1.getRightIcon().setColorFilter(u0);
                    }
                }
                if (pebVar.n1.getPopupLayout() != null) {
                    pebVar.n1.getPopupLayout().requestLayout();
                }
                pebVar.n1.U(null, null);
                return;
            case 2:
                pebVar.D0();
                return;
            case 3:
                if (pebVar.O1 != null) {
                    pebVar.H0(pebVar.K1);
                    pebVar.D0();
                    pebVar.K1 = null;
                    return;
                }
                pebVar.R1.e(pebVar.J1, null, pebVar.I1, null, pebVar.Y1, true, 0, 0);
                pebVar.dismiss();
                return;
            case 4:
                pebVar.n1.getPopupLayout().getSwipeBack().b(true);
                return;
            case 5:
                pebVar.n1.p();
                pebVar.dismiss();
                py6.d0(pebVar.a).i2(pebVar.getContext(), pebVar.I1, 1, pebVar.B1, true, true);
                return;
            case 6:
                pebVar.n1.p();
                veb.b(pebVar.I1.set, pebVar.H0, pebVar.getContext(), new ceb(pebVar, (byte) 4));
                return;
            case 7:
                pebVar.n1.p();
                pebVar.dismiss();
                bm.g3(new ceb(pebVar, (byte) 3), 200L);
                return;
            case 8:
                e eVar = pebVar.B1;
                if (eVar != null) {
                    new rt8(eVar, 11, false).show();
                    return;
                } else if (pebVar.getContext() instanceof LaunchActivity) {
                    ((LaunchActivity) pebVar.getContext()).t0(new PremiumPreviewFragment(0, null));
                    return;
                } else {
                    return;
                }
            case 9:
                qj5 qj5Var = pebVar.T1;
                wj5 wj5Var = qj5Var.c;
                nb6 nb6Var = wj5Var.h;
                boolean z2 = wj5Var.O;
                int K0 = nb6Var.K0();
                nf9 nf9Var = (nf9) wj5Var.d.M(K0);
                if (nf9Var != null) {
                    i = nf9Var.a.getTop();
                } else {
                    i = Integer.MAX_VALUE;
                }
                int i3 = wj5Var.n;
                if (qj5Var.a) {
                    wj5Var.r = null;
                    wj5Var.s = true;
                } else {
                    wj5Var.r = qj5Var.b;
                    wj5Var.s = false;
                }
                if (z2) {
                    bm.g3(new wb5(qj5Var, (byte) 11), 350L);
                }
                wj5Var.n0();
                wj5Var.l0(wj5Var.r, true);
                if (i3 != -1) {
                    if (!wj5Var.N) {
                        for (int i4 = 0; i4 < wj5Var.d.getChildCount(); i4++) {
                            View childAt = wj5Var.d.getChildAt(i4);
                            if (wj5Var.d.V(childAt).b() == wj5Var.F + i3) {
                                ((ndb) childAt).b(false, true);
                            }
                        }
                    }
                    wj5Var.e.g(i3);
                }
                if (wj5Var.n != -1) {
                    if (!wj5Var.N) {
                        for (int i5 = 0; i5 < wj5Var.d.getChildCount(); i5++) {
                            View childAt2 = wj5Var.d.getChildAt(i5);
                            if (wj5Var.d.V(childAt2).b() == wj5Var.F + wj5Var.n) {
                                ((ndb) childAt2).b(true, true);
                            }
                        }
                    }
                    wj5Var.e.g(wj5Var.n);
                }
                if (i != Integer.MAX_VALUE && !z2) {
                    wj5Var.h.g1(K0 + 1, i);
                }
                if (wj5Var.N) {
                    wj5Var.M.P("", false);
                    bvaVar = ((e) wj5Var).simpleActionBar;
                    bvaVar.x(true);
                }
                pebVar.dismiss();
                return;
            case 10:
                pebVar.dismiss();
                neb nebVar = pebVar.S1;
                if (nebVar != null) {
                    nebVar.a();
                }
                if (pebVar.L1 != null) {
                    Runnable runnable = (Runnable) py6.d0(pebVar.a).U.f(pebVar.L1.id);
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    TLRPC.TL_messages_installStickerSet tL_messages_installStickerSet = new TLRPC.TL_messages_installStickerSet();
                    tL_messages_installStickerSet.stickerset = pebVar.L1;
                    ConnectionsManager.getInstance(pebVar.a).sendRequest(tL_messages_installStickerSet, new uv9(pebVar, (byte) 8));
                    return;
                }
                return;
            case 11:
                if (pebVar.H1) {
                    pebVar.A0();
                    return;
                } else {
                    pebVar.C0();
                    return;
                }
            case 12:
                pebVar.dismiss();
                py6.d0(pebVar.a).i2(pebVar.getContext(), pebVar.I1, 1, pebVar.B1, true, pebVar.Z1);
                return;
            case 13:
                pebVar.dismiss();
                py6.d0(pebVar.a).i2(pebVar.getContext(), pebVar.I1, 0, pebVar.B1, true, pebVar.Z1);
                return;
            default:
                peb pebVar2 = this.b;
                Context context = pebVar2.getContext();
                int[] iArr = {0};
                FrameLayout frameLayout = new FrameLayout(context);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                String M0 = hi6.M0(2131748960, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                alertDialog$Builder.j(hi6.M0(2131747896, null), new jja((byte) 3));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                linearLayout.addView(frameLayout, h3f.t(-1, 36, 51, 24, 6, 24, 0));
                TextView textView = new TextView(context);
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 16.0f);
                ezb.X(textView2, cyb.n5, pebVar2.H0);
                textView2.setMaxLines(1);
                textView2.setLines(1);
                textView2.setText("t.me/addstickers/");
                textView2.setInputType(16385);
                textView2.setGravity(51);
                textView2.setSingleLine(true);
                textView2.setVisibility(4);
                textView2.setImeOptions(6);
                textView2.setPadding(0, bm.M(4.0f), 0, 0);
                frameLayout.addView(textView2, h3f.e(-2, 36, 51));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                editTextBoldCursor.setBackground(null);
                ezb.F(editTextBoldCursor, cyb.o5, cyb.p5, cyb.k7, null);
                editTextBoldCursor.setTextSize(1, 16.0f);
                ezb.X(editTextBoldCursor, cyb.d5, pebVar2.H0);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setLines(1);
                editTextBoldCursor.setInputType(16385);
                editTextBoldCursor.setGravity(51);
                editTextBoldCursor.setSingleLine(true);
                editTextBoldCursor.setImeOptions(5);
                ezb.l(editTextBoldCursor, 30, cyb.A6, pebVar2.H0);
                editTextBoldCursor.setCursorSize(bm.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setPadding(0, bm.M(4.0f), 0, 0);
                editTextBoldCursor.addTextChangedListener(new s88(pebVar2, iArr, textView, editTextBoldCursor));
                frameLayout.addView(editTextBoldCursor, h3f.e(-1, 36, 51));
                editTextBoldCursor.setOnEditorActionListener(new di4(alertDialog$Builder, (byte) 3));
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                alertDialog$Builder.g(hi6.M0(2131752564, null), new ci4(editTextBoldCursor, (byte) 5));
                textView.setText(bm.V2(hi6.M0(2131748959, null)));
                textView.setTextSize(1, 14.0f);
                textView.setPadding(bm.M(23.0f), bm.M(12.0f), bm.M(23.0f), bm.M(6.0f));
                ezb.X(textView, cyb.k5, pebVar2.H0);
                linearLayout.addView(textView, h3f.o(-1, -2));
                deVar.setOnShowListener(new ei4(editTextBoldCursor, (byte) 3));
                deVar.show();
                editTextBoldCursor.requestFocus();
                deVar.d(-1).setOnClickListener(new rg(pebVar2, iArr, editTextBoldCursor, textView, textView2, alertDialog$Builder, (byte) 4));
                return;
        }
    }
}
