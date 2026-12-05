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
public final class kbb implements View.OnClickListener {
    public final byte a;
    public final zbb b;

    public kbb(zbb zbbVar, byte b) {
        this.a = b;
        this.b = zbbVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        TLRPC.StickerSet stickerSet;
        int i;
        nsa nsaVar;
        byte b = this.a;
        zbb zbbVar = this.b;
        switch (b) {
            case 0:
                zbbVar.dismiss();
                return;
            case 1:
                sw6 d0 = sw6.d0(zbbVar.a);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = zbbVar.I1;
                if (tL_messages_stickerSet != null && d0.D0(tL_messages_stickerSet.set.id, true)) {
                    z = false;
                } else {
                    z = true;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = zbbVar.I1;
                if (tL_messages_stickerSet2 != null && (stickerSet = tL_messages_stickerSet2.set) != null && stickerSet.creator && zbbVar.o1 == null) {
                    zbbVar.n1.e(3, 2131232805, ag6.M0(2131744449, null));
                    zbbVar.n1.e(4, 2131232124, ag6.M0(2131751221, null));
                    if (z) {
                        zbbVar.o1 = zbbVar.n1.e(5, 2131232116, ag6.M0(2131751555, null));
                    } else {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, zbbVar.H0, zbbVar.getContext());
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
                        s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232065, ag6.M0(2131753741, null), false, zbbVar.H0).setOnClickListener(new kbb(zbbVar, (byte) 4));
                        b8 c = s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ag6.M0(2131744459, null), false, zbbVar.H0);
                        int i2 = lvb.q7;
                        zbbVar.Q(i2);
                        c.c(i2, i2);
                        c.h(0.1f, i2);
                        s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ag6.M0(2131744452, null), false, zbbVar.H0).setOnClickListener(new kbb(zbbVar, (byte) 5));
                        c.setOnClickListener(new kbb(zbbVar, (byte) 6));
                        zbbVar.o1 = zbbVar.n1.i(2131232116, null, ag6.M0(2131751555, null), actionBarPopupWindow$ActionBarPopupWindowLayout);
                    }
                    zbbVar.n1.a(-1);
                    z77 z77Var = new z77(zbbVar.a, 4, zbbVar.H0, zbbVar.getContext(), new ArrayList());
                    z77Var.setOnClickListener(new kbb(zbbVar, (byte) 7));
                    z77Var.setTag(2131296439, 1);
                    s7 s7Var = zbbVar.n1;
                    s7Var.q();
                    s7Var.b.a(z77Var, new LinearLayout.LayoutParams(-1, -2));
                    int v0 = lvb.v0(lvb.q7, zbbVar.H0);
                    zbbVar.o1.d(v0, v0);
                    zbbVar.o1.setSelectorColor(lvb.p1(0.1f, v0));
                    if (zbbVar.o1.getRightIcon() != null) {
                        zbbVar.o1.getRightIcon().setColorFilter(v0);
                    }
                }
                if (zbbVar.n1.getPopupLayout() != null) {
                    zbbVar.n1.getPopupLayout().requestLayout();
                }
                zbbVar.n1.U(null, null);
                return;
            case 2:
                zbbVar.D0();
                return;
            case 3:
                if (zbbVar.O1 != null) {
                    zbbVar.H0(zbbVar.K1);
                    zbbVar.D0();
                    zbbVar.K1 = null;
                    return;
                }
                zbbVar.R1.e(zbbVar.J1, null, zbbVar.I1, null, zbbVar.Y1, true, 0, 0);
                zbbVar.dismiss();
                return;
            case 4:
                zbbVar.n1.getPopupLayout().getSwipeBack().b(true);
                return;
            case 5:
                zbbVar.n1.p();
                zbbVar.dismiss();
                sw6.d0(zbbVar.a).i2(zbbVar.getContext(), zbbVar.I1, 1, zbbVar.B1, true, true);
                return;
            case 6:
                zbbVar.n1.p();
                ecb.b(zbbVar.I1.set, zbbVar.H0, zbbVar.getContext(), new mbb(zbbVar, (byte) 4));
                return;
            case 7:
                zbbVar.n1.p();
                zbbVar.dismiss();
                pl.f3(new mbb(zbbVar, (byte) 3), 200L);
                return;
            case 8:
                e eVar = zbbVar.B1;
                if (eVar != null) {
                    new mr8(eVar, 11, false).show();
                    return;
                } else if (zbbVar.getContext() instanceof LaunchActivity) {
                    ((LaunchActivity) zbbVar.getContext()).t0(new PremiumPreviewFragment(0, null));
                    return;
                } else {
                    return;
                }
            case 9:
                kh5 kh5Var = zbbVar.T1;
                qh5 qh5Var = kh5Var.c;
                g96 g96Var = qh5Var.h;
                boolean z2 = qh5Var.O;
                int K0 = g96Var.K0();
                dd9 dd9Var = (dd9) qh5Var.d.L(K0);
                if (dd9Var != null) {
                    i = dd9Var.a.getTop();
                } else {
                    i = Integer.MAX_VALUE;
                }
                int i3 = qh5Var.n;
                if (kh5Var.a) {
                    qh5Var.r = null;
                    qh5Var.s = true;
                } else {
                    qh5Var.r = kh5Var.b;
                    qh5Var.s = false;
                }
                if (z2) {
                    pl.f3(new xc5(kh5Var, (byte) 9), 350L);
                }
                qh5Var.m0();
                qh5Var.k0(qh5Var.r, true);
                if (i3 != -1) {
                    if (!qh5Var.N) {
                        for (int i4 = 0; i4 < qh5Var.d.getChildCount(); i4++) {
                            View childAt = qh5Var.d.getChildAt(i4);
                            if (qh5Var.d.U(childAt).b() == qh5Var.F + i3) {
                                ((xab) childAt).b(false, true);
                            }
                        }
                    }
                    qh5Var.e.g(i3);
                }
                if (qh5Var.n != -1) {
                    if (!qh5Var.N) {
                        for (int i5 = 0; i5 < qh5Var.d.getChildCount(); i5++) {
                            View childAt2 = qh5Var.d.getChildAt(i5);
                            if (qh5Var.d.U(childAt2).b() == qh5Var.F + qh5Var.n) {
                                ((xab) childAt2).b(true, true);
                            }
                        }
                    }
                    qh5Var.e.g(qh5Var.n);
                }
                if (i != Integer.MAX_VALUE && !z2) {
                    qh5Var.h.g1(K0 + 1, i);
                }
                if (qh5Var.N) {
                    qh5Var.M.P("", false);
                    nsaVar = ((e) qh5Var).simpleActionBar;
                    nsaVar.w(true);
                }
                zbbVar.dismiss();
                return;
            case 10:
                zbbVar.dismiss();
                xbb xbbVar = zbbVar.S1;
                if (xbbVar != null) {
                    xbbVar.a();
                }
                if (zbbVar.L1 != null) {
                    Runnable runnable = (Runnable) sw6.d0(zbbVar.a).U.f(zbbVar.L1.id);
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    TLRPC.TL_messages_installStickerSet tL_messages_installStickerSet = new TLRPC.TL_messages_installStickerSet();
                    tL_messages_installStickerSet.stickerset = zbbVar.L1;
                    ConnectionsManager.getInstance(zbbVar.a).sendRequest(tL_messages_installStickerSet, new lt9(zbbVar, (byte) 9));
                    return;
                }
                return;
            case 11:
                if (zbbVar.H1) {
                    zbbVar.A0();
                    return;
                } else {
                    zbbVar.C0();
                    return;
                }
            case 12:
                zbbVar.dismiss();
                sw6.d0(zbbVar.a).i2(zbbVar.getContext(), zbbVar.I1, 1, zbbVar.B1, true, zbbVar.Z1);
                return;
            case 13:
                zbbVar.dismiss();
                sw6.d0(zbbVar.a).i2(zbbVar.getContext(), zbbVar.I1, 0, zbbVar.B1, true, zbbVar.Z1);
                return;
            default:
                zbb zbbVar2 = this.b;
                Context context = zbbVar2.getContext();
                int[] iArr = {0};
                FrameLayout frameLayout = new FrameLayout(context);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                String M0 = ag6.M0(2131748985, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                alertDialog$Builder.j(ag6.M0(2131747928, null), new rla((byte) 1));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                linearLayout.addView(frameLayout, j0f.t(-1, 36, 51, 24, 6, 24, 0));
                TextView textView = new TextView(context);
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 16.0f);
                jwb.X(textView2, lvb.t5, zbbVar2.H0);
                textView2.setMaxLines(1);
                textView2.setLines(1);
                textView2.setText("t.me/addstickers/");
                textView2.setInputType(16385);
                textView2.setGravity(51);
                textView2.setSingleLine(true);
                textView2.setVisibility(4);
                textView2.setImeOptions(6);
                textView2.setPadding(0, pl.M(4.0f), 0, 0);
                frameLayout.addView(textView2, j0f.e(-2, 36, 51));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                editTextBoldCursor.setBackground(null);
                jwb.F(editTextBoldCursor, lvb.u5, lvb.v5, lvb.q7, null);
                editTextBoldCursor.setTextSize(1, 16.0f);
                jwb.X(editTextBoldCursor, lvb.j5, zbbVar2.H0);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setLines(1);
                editTextBoldCursor.setInputType(16385);
                editTextBoldCursor.setGravity(51);
                editTextBoldCursor.setSingleLine(true);
                editTextBoldCursor.setImeOptions(5);
                jwb.l(editTextBoldCursor, 30, lvb.G6, zbbVar2.H0);
                editTextBoldCursor.setCursorSize(pl.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setPadding(0, pl.M(4.0f), 0, 0);
                editTextBoldCursor.addTextChangedListener(new n68(zbbVar2, iArr, textView, editTextBoldCursor));
                frameLayout.addView(editTextBoldCursor, j0f.e(-1, 36, 51));
                editTextBoldCursor.setOnEditorActionListener(new hh4(alertDialog$Builder, (byte) 3));
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                alertDialog$Builder.g(ag6.M0(2131752562, null), new gh4(editTextBoldCursor, (byte) 5));
                textView.setText(pl.U2(ag6.M0(2131748984, null)));
                textView.setTextSize(1, 14.0f);
                textView.setPadding(pl.M(23.0f), pl.M(12.0f), pl.M(23.0f), pl.M(6.0f));
                jwb.X(textView, lvb.q5, zbbVar2.H0);
                linearLayout.addView(textView, j0f.o(-1, -2));
                qdVar.setOnShowListener(new ih4(editTextBoldCursor, (byte) 3));
                qdVar.show();
                editTextBoldCursor.requestFocus();
                qdVar.c(-1).setOnClickListener(new fg(zbbVar2, iArr, editTextBoldCursor, textView, textView2, alertDialog$Builder, (byte) 4));
                return;
        }
    }
}
