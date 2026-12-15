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
public final class beb implements View.OnClickListener {
    public final byte a;
    public final qeb b;

    public beb(qeb qebVar, byte b) {
        this.a = b;
        this.b = qebVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        TLRPC.StickerSet stickerSet;
        int i;
        cva cvaVar;
        byte b = this.a;
        qeb qebVar = this.b;
        switch (b) {
            case 0:
                qebVar.dismiss();
                return;
            case 1:
                qy6 d0 = qy6.d0(qebVar.a);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = qebVar.I1;
                if (tL_messages_stickerSet != null && d0.D0(tL_messages_stickerSet.set.id, true)) {
                    z = false;
                } else {
                    z = true;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = qebVar.I1;
                if (tL_messages_stickerSet2 != null && (stickerSet = tL_messages_stickerSet2.set) != null && stickerSet.creator && qebVar.o1 == null) {
                    qebVar.n1.e(3, 2131232808, ii6.M0(2131744411, null));
                    qebVar.n1.e(4, 2131232126, ii6.M0(2131751223, null));
                    if (z) {
                        qebVar.o1 = qebVar.n1.e(5, 2131232118, ii6.M0(2131751557, null));
                    } else {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, qebVar.H0, qebVar.getContext());
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232067, ii6.M0(2131753742, null), false, qebVar.H0).setOnClickListener(new beb(qebVar, (byte) 4));
                        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ii6.M0(2131744421, null), false, qebVar.H0);
                        int i2 = eyb.k7;
                        qebVar.Q(i2);
                        c.c(i2, i2);
                        c.i(0.1f, i2);
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ii6.M0(2131744414, null), false, qebVar.H0).setOnClickListener(new beb(qebVar, (byte) 5));
                        c.setOnClickListener(new beb(qebVar, (byte) 6));
                        qebVar.o1 = qebVar.n1.i(2131232118, null, ii6.M0(2131751557, null), actionBarPopupWindow$ActionBarPopupWindowLayout);
                    }
                    qebVar.n1.a(-1);
                    w97 w97Var = new w97(qebVar.a, 4, qebVar.H0, qebVar.getContext(), new ArrayList());
                    w97Var.setOnClickListener(new beb(qebVar, (byte) 7));
                    w97Var.setTag(2131296439, 1);
                    t7 t7Var = qebVar.n1;
                    t7Var.q();
                    t7Var.b.a(w97Var, new LinearLayout.LayoutParams(-1, -2));
                    int u0 = eyb.u0(eyb.k7, qebVar.H0);
                    qebVar.o1.d(u0, u0);
                    qebVar.o1.setSelectorColor(eyb.p1(0.1f, u0));
                    if (qebVar.o1.getRightIcon() != null) {
                        qebVar.o1.getRightIcon().setColorFilter(u0);
                    }
                }
                if (qebVar.n1.getPopupLayout() != null) {
                    qebVar.n1.getPopupLayout().requestLayout();
                }
                qebVar.n1.U(null, null);
                return;
            case 2:
                qebVar.D0();
                return;
            case 3:
                if (qebVar.O1 != null) {
                    qebVar.H0(qebVar.K1);
                    qebVar.D0();
                    qebVar.K1 = null;
                    return;
                }
                qebVar.R1.e(qebVar.J1, null, qebVar.I1, null, qebVar.Y1, true, 0, 0);
                qebVar.dismiss();
                return;
            case 4:
                qebVar.n1.getPopupLayout().getSwipeBack().b(true);
                return;
            case 5:
                qebVar.n1.p();
                qebVar.dismiss();
                qy6.d0(qebVar.a).i2(qebVar.getContext(), qebVar.I1, 1, qebVar.B1, true, true);
                return;
            case 6:
                qebVar.n1.p();
                web.b(qebVar.I1.set, qebVar.H0, qebVar.getContext(), new deb(qebVar, (byte) 4));
                return;
            case 7:
                qebVar.n1.p();
                qebVar.dismiss();
                bm.g3(new deb(qebVar, (byte) 3), 200L);
                return;
            case 8:
                e eVar = qebVar.B1;
                if (eVar != null) {
                    new st8(eVar, 11, false).show();
                    return;
                } else if (qebVar.getContext() instanceof LaunchActivity) {
                    ((LaunchActivity) qebVar.getContext()).t0(new PremiumPreviewFragment(0, null));
                    return;
                } else {
                    return;
                }
            case 9:
                rj5 rj5Var = qebVar.T1;
                xj5 xj5Var = rj5Var.c;
                ob6 ob6Var = xj5Var.h;
                boolean z2 = xj5Var.O;
                int K0 = ob6Var.K0();
                of9 of9Var = (of9) xj5Var.d.M(K0);
                if (of9Var != null) {
                    i = of9Var.a.getTop();
                } else {
                    i = Integer.MAX_VALUE;
                }
                int i3 = xj5Var.n;
                if (rj5Var.a) {
                    xj5Var.r = null;
                    xj5Var.s = true;
                } else {
                    xj5Var.r = rj5Var.b;
                    xj5Var.s = false;
                }
                if (z2) {
                    bm.g3(new xb5(rj5Var, (byte) 11), 350L);
                }
                xj5Var.n0();
                xj5Var.l0(xj5Var.r, true);
                if (i3 != -1) {
                    if (!xj5Var.N) {
                        for (int i4 = 0; i4 < xj5Var.d.getChildCount(); i4++) {
                            View childAt = xj5Var.d.getChildAt(i4);
                            if (xj5Var.d.V(childAt).b() == xj5Var.F + i3) {
                                ((odb) childAt).b(false, true);
                            }
                        }
                    }
                    xj5Var.e.g(i3);
                }
                if (xj5Var.n != -1) {
                    if (!xj5Var.N) {
                        for (int i5 = 0; i5 < xj5Var.d.getChildCount(); i5++) {
                            View childAt2 = xj5Var.d.getChildAt(i5);
                            if (xj5Var.d.V(childAt2).b() == xj5Var.F + xj5Var.n) {
                                ((odb) childAt2).b(true, true);
                            }
                        }
                    }
                    xj5Var.e.g(xj5Var.n);
                }
                if (i != Integer.MAX_VALUE && !z2) {
                    xj5Var.h.g1(K0 + 1, i);
                }
                if (xj5Var.N) {
                    xj5Var.M.P("", false);
                    cvaVar = ((e) xj5Var).simpleActionBar;
                    cvaVar.x(true);
                }
                qebVar.dismiss();
                return;
            case 10:
                qebVar.dismiss();
                oeb oebVar = qebVar.S1;
                if (oebVar != null) {
                    oebVar.a();
                }
                if (qebVar.L1 != null) {
                    Runnable runnable = (Runnable) qy6.d0(qebVar.a).U.f(qebVar.L1.id);
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    TLRPC.TL_messages_installStickerSet tL_messages_installStickerSet = new TLRPC.TL_messages_installStickerSet();
                    tL_messages_installStickerSet.stickerset = qebVar.L1;
                    ConnectionsManager.getInstance(qebVar.a).sendRequest(tL_messages_installStickerSet, new vv9(qebVar, (byte) 8));
                    return;
                }
                return;
            case 11:
                if (qebVar.H1) {
                    qebVar.A0();
                    return;
                } else {
                    qebVar.C0();
                    return;
                }
            case 12:
                qebVar.dismiss();
                qy6.d0(qebVar.a).i2(qebVar.getContext(), qebVar.I1, 1, qebVar.B1, true, qebVar.Z1);
                return;
            case 13:
                qebVar.dismiss();
                qy6.d0(qebVar.a).i2(qebVar.getContext(), qebVar.I1, 0, qebVar.B1, true, qebVar.Z1);
                return;
            default:
                qeb qebVar2 = this.b;
                Context context = qebVar2.getContext();
                int[] iArr = {0};
                FrameLayout frameLayout = new FrameLayout(context);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                String M0 = ii6.M0(2131748960, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                alertDialog$Builder.j(ii6.M0(2131747896, null), new kja((byte) 3));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                linearLayout.addView(frameLayout, j3f.t(-1, 36, 51, 24, 6, 24, 0));
                TextView textView = new TextView(context);
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 16.0f);
                gzb.X(textView2, eyb.n5, qebVar2.H0);
                textView2.setMaxLines(1);
                textView2.setLines(1);
                textView2.setText("t.me/addstickers/");
                textView2.setInputType(16385);
                textView2.setGravity(51);
                textView2.setSingleLine(true);
                textView2.setVisibility(4);
                textView2.setImeOptions(6);
                textView2.setPadding(0, bm.M(4.0f), 0, 0);
                frameLayout.addView(textView2, j3f.e(-2, 36, 51));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                editTextBoldCursor.setBackground(null);
                gzb.F(editTextBoldCursor, eyb.o5, eyb.p5, eyb.k7, null);
                editTextBoldCursor.setTextSize(1, 16.0f);
                gzb.X(editTextBoldCursor, eyb.d5, qebVar2.H0);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setLines(1);
                editTextBoldCursor.setInputType(16385);
                editTextBoldCursor.setGravity(51);
                editTextBoldCursor.setSingleLine(true);
                editTextBoldCursor.setImeOptions(5);
                gzb.l(editTextBoldCursor, 30, eyb.A6, qebVar2.H0);
                editTextBoldCursor.setCursorSize(bm.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setPadding(0, bm.M(4.0f), 0, 0);
                editTextBoldCursor.addTextChangedListener(new t88(qebVar2, iArr, textView, editTextBoldCursor));
                frameLayout.addView(editTextBoldCursor, j3f.e(-1, 36, 51));
                editTextBoldCursor.setOnEditorActionListener(new ei4(alertDialog$Builder, (byte) 3));
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                alertDialog$Builder.g(ii6.M0(2131752564, null), new di4(editTextBoldCursor, (byte) 5));
                textView.setText(bm.V2(ii6.M0(2131748959, null)));
                textView.setTextSize(1, 14.0f);
                textView.setPadding(bm.M(23.0f), bm.M(12.0f), bm.M(23.0f), bm.M(6.0f));
                gzb.X(textView, eyb.k5, qebVar2.H0);
                linearLayout.addView(textView, j3f.o(-1, -2));
                deVar.setOnShowListener(new fi4(editTextBoldCursor, (byte) 3));
                deVar.show();
                editTextBoldCursor.requestFocus();
                deVar.d(-1).setOnClickListener(new rg(qebVar2, iArr, editTextBoldCursor, textView, textView2, alertDialog$Builder, (byte) 4));
                return;
        }
    }
}
