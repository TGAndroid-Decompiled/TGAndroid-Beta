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
public final class tbb implements View.OnClickListener {
    public final byte a;
    public final icb b;

    public tbb(icb icbVar, byte b) {
        this.a = b;
        this.b = icbVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        TLRPC.StickerSet stickerSet;
        int i;
        ata ataVar;
        byte b = this.a;
        icb icbVar = this.b;
        switch (b) {
            case 0:
                icbVar.dismiss();
                return;
            case 1:
                yw6 d0 = yw6.d0(icbVar.a);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = icbVar.I1;
                if (tL_messages_stickerSet != null && d0.D0(tL_messages_stickerSet.set.id, true)) {
                    z = false;
                } else {
                    z = true;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = icbVar.I1;
                if (tL_messages_stickerSet2 != null && (stickerSet = tL_messages_stickerSet2.set) != null && stickerSet.creator && icbVar.o1 == null) {
                    icbVar.n1.e(3, 2131232805, fg6.M0(2131744450, null));
                    icbVar.n1.e(4, 2131232124, fg6.M0(2131751222, null));
                    if (z) {
                        icbVar.o1 = icbVar.n1.e(5, 2131232116, fg6.M0(2131751556, null));
                    } else {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, icbVar.H0, icbVar.getContext());
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232065, fg6.M0(2131753741, null), false, icbVar.H0).setOnClickListener(new tbb(icbVar, (byte) 4));
                        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, fg6.M0(2131744460, null), false, icbVar.H0);
                        int i2 = svb.q7;
                        icbVar.Q(i2);
                        c.c(i2, i2);
                        c.i(0.1f, i2);
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, fg6.M0(2131744453, null), false, icbVar.H0).setOnClickListener(new tbb(icbVar, (byte) 5));
                        c.setOnClickListener(new tbb(icbVar, (byte) 6));
                        icbVar.o1 = icbVar.n1.i(2131232116, null, fg6.M0(2131751556, null), actionBarPopupWindow$ActionBarPopupWindowLayout);
                    }
                    icbVar.n1.a(-1);
                    f87 f87Var = new f87(icbVar.a, 4, icbVar.H0, icbVar.getContext(), new ArrayList());
                    f87Var.setOnClickListener(new tbb(icbVar, (byte) 7));
                    f87Var.setTag(2131296439, 1);
                    t7 t7Var = icbVar.n1;
                    t7Var.q();
                    t7Var.b.a(f87Var, new LinearLayout.LayoutParams(-1, -2));
                    int w0 = svb.w0(svb.q7, icbVar.H0);
                    icbVar.o1.d(w0, w0);
                    icbVar.o1.setSelectorColor(svb.r1(0.1f, w0));
                    if (icbVar.o1.getRightIcon() != null) {
                        icbVar.o1.getRightIcon().setColorFilter(w0);
                    }
                }
                if (icbVar.n1.getPopupLayout() != null) {
                    icbVar.n1.getPopupLayout().requestLayout();
                }
                icbVar.n1.U(null, null);
                return;
            case 2:
                icbVar.D0();
                return;
            case 3:
                if (icbVar.O1 != null) {
                    icbVar.H0(icbVar.K1);
                    icbVar.D0();
                    icbVar.K1 = null;
                    return;
                }
                icbVar.R1.e(icbVar.J1, null, icbVar.I1, null, icbVar.Y1, true, 0, 0);
                icbVar.dismiss();
                return;
            case 4:
                icbVar.n1.getPopupLayout().getSwipeBack().b(true);
                return;
            case 5:
                icbVar.n1.p();
                icbVar.dismiss();
                yw6.d0(icbVar.a).i2(icbVar.getContext(), icbVar.I1, 1, icbVar.B1, true, true);
                return;
            case 6:
                icbVar.n1.p();
                ncb.b(icbVar.I1.set, icbVar.H0, icbVar.getContext(), new vbb(icbVar, (byte) 4));
                return;
            case 7:
                icbVar.n1.p();
                icbVar.dismiss();
                ul.f3(new vbb(icbVar, (byte) 3), 200L);
                return;
            case 8:
                e eVar = icbVar.B1;
                if (eVar != null) {
                    new tr8(eVar, 11, false).show();
                    return;
                } else if (icbVar.getContext() instanceof LaunchActivity) {
                    ((LaunchActivity) icbVar.getContext()).t0(new PremiumPreviewFragment(0, null));
                    return;
                } else {
                    return;
                }
            case 9:
                qh5 qh5Var = icbVar.T1;
                wh5 wh5Var = qh5Var.c;
                l96 l96Var = wh5Var.h;
                boolean z2 = wh5Var.O;
                int K0 = l96Var.K0();
                md9 md9Var = (md9) wh5Var.d.L(K0);
                if (md9Var != null) {
                    i = md9Var.a.getTop();
                } else {
                    i = Integer.MAX_VALUE;
                }
                int i3 = wh5Var.n;
                if (qh5Var.a) {
                    wh5Var.r = null;
                    wh5Var.s = true;
                } else {
                    wh5Var.r = qh5Var.b;
                    wh5Var.s = false;
                }
                if (z2) {
                    ul.f3(new dd5(qh5Var, (byte) 9), 350L);
                }
                wh5Var.m0();
                wh5Var.k0(wh5Var.r, true);
                if (i3 != -1) {
                    if (!wh5Var.N) {
                        for (int i4 = 0; i4 < wh5Var.d.getChildCount(); i4++) {
                            View childAt = wh5Var.d.getChildAt(i4);
                            if (wh5Var.d.U(childAt).b() == wh5Var.F + i3) {
                                ((gbb) childAt).b(false, true);
                            }
                        }
                    }
                    wh5Var.e.g(i3);
                }
                if (wh5Var.n != -1) {
                    if (!wh5Var.N) {
                        for (int i5 = 0; i5 < wh5Var.d.getChildCount(); i5++) {
                            View childAt2 = wh5Var.d.getChildAt(i5);
                            if (wh5Var.d.U(childAt2).b() == wh5Var.F + wh5Var.n) {
                                ((gbb) childAt2).b(true, true);
                            }
                        }
                    }
                    wh5Var.e.g(wh5Var.n);
                }
                if (i != Integer.MAX_VALUE && !z2) {
                    wh5Var.h.g1(K0 + 1, i);
                }
                if (wh5Var.N) {
                    wh5Var.M.P("", false);
                    ataVar = ((e) wh5Var).simpleActionBar;
                    ataVar.x(true);
                }
                icbVar.dismiss();
                return;
            case 10:
                icbVar.dismiss();
                gcb gcbVar = icbVar.S1;
                if (gcbVar != null) {
                    gcbVar.a();
                }
                if (icbVar.L1 != null) {
                    Runnable runnable = (Runnable) yw6.d0(icbVar.a).U.f(icbVar.L1.id);
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    TLRPC.TL_messages_installStickerSet tL_messages_installStickerSet = new TLRPC.TL_messages_installStickerSet();
                    tL_messages_installStickerSet.stickerset = icbVar.L1;
                    ConnectionsManager.getInstance(icbVar.a).sendRequest(tL_messages_installStickerSet, new yt9(icbVar, (byte) 8));
                    return;
                }
                return;
            case 11:
                if (icbVar.H1) {
                    icbVar.A0();
                    return;
                } else {
                    icbVar.C0();
                    return;
                }
            case 12:
                icbVar.dismiss();
                yw6.d0(icbVar.a).i2(icbVar.getContext(), icbVar.I1, 1, icbVar.B1, true, icbVar.Z1);
                return;
            case 13:
                icbVar.dismiss();
                yw6.d0(icbVar.a).i2(icbVar.getContext(), icbVar.I1, 0, icbVar.B1, true, icbVar.Z1);
                return;
            default:
                icb icbVar2 = this.b;
                Context context = icbVar2.getContext();
                int[] iArr = {0};
                FrameLayout frameLayout = new FrameLayout(context);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                String M0 = fg6.M0(2131748986, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                alertDialog$Builder.j(fg6.M0(2131747929, null), new dma((byte) 0));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                linearLayout.addView(frameLayout, n0f.t(-1, 36, 51, 24, 6, 24, 0));
                TextView textView = new TextView(context);
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 16.0f);
                qwb.X(textView2, svb.t5, icbVar2.H0);
                textView2.setMaxLines(1);
                textView2.setLines(1);
                textView2.setText("t.me/addstickers/");
                textView2.setInputType(16385);
                textView2.setGravity(51);
                textView2.setSingleLine(true);
                textView2.setVisibility(4);
                textView2.setImeOptions(6);
                textView2.setPadding(0, ul.M(4.0f), 0, 0);
                frameLayout.addView(textView2, n0f.e(-2, 36, 51));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                editTextBoldCursor.setBackground(null);
                qwb.F(editTextBoldCursor, svb.u5, svb.v5, svb.q7, null);
                editTextBoldCursor.setTextSize(1, 16.0f);
                qwb.X(editTextBoldCursor, svb.j5, icbVar2.H0);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setLines(1);
                editTextBoldCursor.setInputType(16385);
                editTextBoldCursor.setGravity(51);
                editTextBoldCursor.setSingleLine(true);
                editTextBoldCursor.setImeOptions(5);
                qwb.l(editTextBoldCursor, 30, svb.G6, icbVar2.H0);
                editTextBoldCursor.setCursorSize(ul.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setPadding(0, ul.M(4.0f), 0, 0);
                editTextBoldCursor.addTextChangedListener(new u68(icbVar2, iArr, textView, editTextBoldCursor));
                frameLayout.addView(editTextBoldCursor, n0f.e(-1, 36, 51));
                editTextBoldCursor.setOnEditorActionListener(new lh4(alertDialog$Builder, (byte) 3));
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                alertDialog$Builder.g(fg6.M0(2131752563, null), new kh4(editTextBoldCursor, (byte) 5));
                textView.setText(ul.U2(fg6.M0(2131748985, null)));
                textView.setTextSize(1, 14.0f);
                textView.setPadding(ul.M(23.0f), ul.M(12.0f), ul.M(23.0f), ul.M(6.0f));
                qwb.X(textView, svb.q5, icbVar2.H0);
                linearLayout.addView(textView, n0f.o(-1, -2));
                wdVar.setOnShowListener(new mh4(editTextBoldCursor, (byte) 3));
                wdVar.show();
                editTextBoldCursor.requestFocus();
                wdVar.f(-1).setOnClickListener(new lg(icbVar2, iArr, editTextBoldCursor, textView, textView2, alertDialog$Builder, (byte) 4));
                return;
        }
    }
}
