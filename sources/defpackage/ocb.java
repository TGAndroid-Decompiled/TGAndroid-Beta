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
public final class ocb implements View.OnClickListener {
    public final byte a;
    public final fdb b;

    public ocb(fdb fdbVar, byte b) {
        this.a = b;
        this.b = fdbVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        TLRPC.StickerSet stickerSet;
        int i;
        xta xtaVar;
        byte b = this.a;
        fdb fdbVar = this.b;
        switch (b) {
            case 0:
                fdbVar.dismiss();
                return;
            case 1:
                dy6 d0 = dy6.d0(fdbVar.a);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = fdbVar.I1;
                if (tL_messages_stickerSet != null && d0.D0(tL_messages_stickerSet.set.id, true)) {
                    z = false;
                } else {
                    z = true;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = fdbVar.I1;
                if (tL_messages_stickerSet2 != null && (stickerSet = tL_messages_stickerSet2.set) != null && stickerSet.creator && fdbVar.o1 == null) {
                    fdbVar.n1.e(3, 2131232808, kh6.M0(2131744441, null));
                    fdbVar.n1.e(4, 2131232126, kh6.M0(2131751222, null));
                    if (z) {
                        fdbVar.o1 = fdbVar.n1.e(5, 2131232118, kh6.M0(2131751556, null));
                    } else {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, fdbVar.H0, fdbVar.getContext());
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232067, kh6.M0(2131753741, null), false, fdbVar.H0).setOnClickListener(new ocb(fdbVar, (byte) 4));
                        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, kh6.M0(2131744451, null), false, fdbVar.H0);
                        int i2 = nwb.q7;
                        fdbVar.Q(i2);
                        c.c(i2, i2);
                        c.i(0.1f, i2);
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, kh6.M0(2131744444, null), false, fdbVar.H0).setOnClickListener(new ocb(fdbVar, (byte) 5));
                        c.setOnClickListener(new ocb(fdbVar, (byte) 6));
                        fdbVar.o1 = fdbVar.n1.i(2131232118, null, kh6.M0(2131751556, null), actionBarPopupWindow$ActionBarPopupWindowLayout);
                    }
                    fdbVar.n1.a(-1);
                    j97 j97Var = new j97(fdbVar.a, 4, fdbVar.H0, fdbVar.getContext(), new ArrayList());
                    j97Var.setOnClickListener(new ocb(fdbVar, (byte) 7));
                    j97Var.setTag(2131296439, 1);
                    t7 t7Var = fdbVar.n1;
                    t7Var.q();
                    t7Var.b.a(j97Var, new LinearLayout.LayoutParams(-1, -2));
                    int w0 = nwb.w0(nwb.q7, fdbVar.H0);
                    fdbVar.o1.d(w0, w0);
                    fdbVar.o1.setSelectorColor(nwb.r1(0.1f, w0));
                    if (fdbVar.o1.getRightIcon() != null) {
                        fdbVar.o1.getRightIcon().setColorFilter(w0);
                    }
                }
                if (fdbVar.n1.getPopupLayout() != null) {
                    fdbVar.n1.getPopupLayout().requestLayout();
                }
                fdbVar.n1.U(null, null);
                return;
            case 2:
                fdbVar.D0();
                return;
            case 3:
                if (fdbVar.O1 != null) {
                    fdbVar.H0(fdbVar.K1);
                    fdbVar.D0();
                    fdbVar.K1 = null;
                    return;
                }
                fdbVar.R1.e(fdbVar.J1, null, fdbVar.I1, null, fdbVar.Y1, true, 0, 0);
                fdbVar.dismiss();
                return;
            case 4:
                fdbVar.n1.getPopupLayout().getSwipeBack().b(true);
                return;
            case 5:
                fdbVar.n1.p();
                fdbVar.dismiss();
                dy6.d0(fdbVar.a).i2(fdbVar.getContext(), fdbVar.I1, 1, fdbVar.B1, true, true);
                return;
            case 6:
                fdbVar.n1.p();
                kdb.b(fdbVar.I1.set, fdbVar.H0, fdbVar.getContext(), new qcb(fdbVar, (byte) 4));
                return;
            case 7:
                fdbVar.n1.p();
                fdbVar.dismiss();
                bm.g3(new qcb(fdbVar, (byte) 3), 200L);
                return;
            case 8:
                e eVar = fdbVar.B1;
                if (eVar != null) {
                    new ys8(eVar, 11, false).show();
                    return;
                } else if (fdbVar.getContext() instanceof LaunchActivity) {
                    ((LaunchActivity) fdbVar.getContext()).t0(new PremiumPreviewFragment(0, null));
                    return;
                } else {
                    return;
                }
            case 9:
                vi5 vi5Var = fdbVar.T1;
                aj5 aj5Var = vi5Var.c;
                ra6 ra6Var = aj5Var.h;
                boolean z2 = aj5Var.O;
                int K0 = ra6Var.K0();
                re9 re9Var = (re9) aj5Var.d.L(K0);
                if (re9Var != null) {
                    i = re9Var.a.getTop();
                } else {
                    i = Integer.MAX_VALUE;
                }
                int i3 = aj5Var.n;
                if (vi5Var.a) {
                    aj5Var.r = null;
                    aj5Var.s = true;
                } else {
                    aj5Var.r = vi5Var.b;
                    aj5Var.s = false;
                }
                if (z2) {
                    bm.g3(new k75(vi5Var, (byte) 13), 350L);
                }
                aj5Var.m0();
                aj5Var.k0(aj5Var.r, true);
                if (i3 != -1) {
                    if (!aj5Var.N) {
                        for (int i4 = 0; i4 < aj5Var.d.getChildCount(); i4++) {
                            View childAt = aj5Var.d.getChildAt(i4);
                            if (aj5Var.d.U(childAt).b() == aj5Var.F + i3) {
                                ((bcb) childAt).b(false, true);
                            }
                        }
                    }
                    aj5Var.e.g(i3);
                }
                if (aj5Var.n != -1) {
                    if (!aj5Var.N) {
                        for (int i5 = 0; i5 < aj5Var.d.getChildCount(); i5++) {
                            View childAt2 = aj5Var.d.getChildAt(i5);
                            if (aj5Var.d.U(childAt2).b() == aj5Var.F + aj5Var.n) {
                                ((bcb) childAt2).b(true, true);
                            }
                        }
                    }
                    aj5Var.e.g(aj5Var.n);
                }
                if (i != Integer.MAX_VALUE && !z2) {
                    aj5Var.h.g1(K0 + 1, i);
                }
                if (aj5Var.N) {
                    aj5Var.M.P("", false);
                    xtaVar = ((e) aj5Var).simpleActionBar;
                    xtaVar.x(true);
                }
                fdbVar.dismiss();
                return;
            case 10:
                fdbVar.dismiss();
                ddb ddbVar = fdbVar.S1;
                if (ddbVar != null) {
                    ddbVar.a();
                }
                if (fdbVar.L1 != null) {
                    Runnable runnable = (Runnable) dy6.d0(fdbVar.a).U.f(fdbVar.L1.id);
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    TLRPC.TL_messages_installStickerSet tL_messages_installStickerSet = new TLRPC.TL_messages_installStickerSet();
                    tL_messages_installStickerSet.stickerset = fdbVar.L1;
                    ConnectionsManager.getInstance(fdbVar.a).sendRequest(tL_messages_installStickerSet, new uu9(fdbVar, (byte) 8));
                    return;
                }
                return;
            case 11:
                if (fdbVar.H1) {
                    fdbVar.A0();
                    return;
                } else {
                    fdbVar.C0();
                    return;
                }
            case 12:
                fdbVar.dismiss();
                dy6.d0(fdbVar.a).i2(fdbVar.getContext(), fdbVar.I1, 1, fdbVar.B1, true, fdbVar.Z1);
                return;
            case 13:
                fdbVar.dismiss();
                dy6.d0(fdbVar.a).i2(fdbVar.getContext(), fdbVar.I1, 0, fdbVar.B1, true, fdbVar.Z1);
                return;
            default:
                fdb fdbVar2 = this.b;
                Context context = fdbVar2.getContext();
                int[] iArr = {0};
                FrameLayout frameLayout = new FrameLayout(context);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                String M0 = kh6.M0(2131748977, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                alertDialog$Builder.j(kh6.M0(2131747920, null), new zma((byte) 0));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                linearLayout.addView(frameLayout, k1f.t(-1, 36, 51, 24, 6, 24, 0));
                TextView textView = new TextView(context);
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 16.0f);
                lxb.X(textView2, nwb.t5, fdbVar2.H0);
                textView2.setMaxLines(1);
                textView2.setLines(1);
                textView2.setText("t.me/addstickers/");
                textView2.setInputType(16385);
                textView2.setGravity(51);
                textView2.setSingleLine(true);
                textView2.setVisibility(4);
                textView2.setImeOptions(6);
                textView2.setPadding(0, bm.M(4.0f), 0, 0);
                frameLayout.addView(textView2, k1f.e(-2, 36, 51));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                editTextBoldCursor.setBackground(null);
                lxb.F(editTextBoldCursor, nwb.u5, nwb.v5, nwb.q7, null);
                editTextBoldCursor.setTextSize(1, 16.0f);
                lxb.X(editTextBoldCursor, nwb.j5, fdbVar2.H0);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setLines(1);
                editTextBoldCursor.setInputType(16385);
                editTextBoldCursor.setGravity(51);
                editTextBoldCursor.setSingleLine(true);
                editTextBoldCursor.setImeOptions(5);
                lxb.l(editTextBoldCursor, 30, nwb.G6, fdbVar2.H0);
                editTextBoldCursor.setCursorSize(bm.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setPadding(0, bm.M(4.0f), 0, 0);
                editTextBoldCursor.addTextChangedListener(new z78(fdbVar2, iArr, textView, editTextBoldCursor));
                frameLayout.addView(editTextBoldCursor, k1f.e(-1, 36, 51));
                editTextBoldCursor.setOnEditorActionListener(new ph4(alertDialog$Builder, (byte) 3));
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                alertDialog$Builder.g(kh6.M0(2131752563, null), new oh4(editTextBoldCursor, (byte) 5));
                textView.setText(bm.V2(kh6.M0(2131748976, null)));
                textView.setTextSize(1, 14.0f);
                textView.setPadding(bm.M(23.0f), bm.M(12.0f), bm.M(23.0f), bm.M(6.0f));
                lxb.X(textView, nwb.q5, fdbVar2.H0);
                linearLayout.addView(textView, k1f.o(-1, -2));
                deVar.setOnShowListener(new qh4(editTextBoldCursor, (byte) 3));
                deVar.show();
                editTextBoldCursor.requestFocus();
                deVar.d(-1).setOnClickListener(new rg(fdbVar2, iArr, editTextBoldCursor, textView, textView2, alertDialog$Builder, (byte) 4));
                return;
        }
    }
}
