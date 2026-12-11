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
public final class kcb implements View.OnClickListener {
    public final byte a;
    public final adb b;

    public kcb(adb adbVar, byte b) {
        this.a = b;
        this.b = adbVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        TLRPC.StickerSet stickerSet;
        int i;
        qta qtaVar;
        byte b = this.a;
        adb adbVar = this.b;
        switch (b) {
            case 0:
                adbVar.dismiss();
                return;
            case 1:
                rx6 d0 = rx6.d0(adbVar.a);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = adbVar.I1;
                if (tL_messages_stickerSet != null && d0.D0(tL_messages_stickerSet.set.id, true)) {
                    z = false;
                } else {
                    z = true;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = adbVar.I1;
                if (tL_messages_stickerSet2 != null && (stickerSet = tL_messages_stickerSet2.set) != null && stickerSet.creator && adbVar.o1 == null) {
                    adbVar.n1.e(3, 2131232808, jh6.M0(2131744427, null));
                    adbVar.n1.e(4, 2131232126, jh6.M0(2131751223, null));
                    if (z) {
                        adbVar.o1 = adbVar.n1.e(5, 2131232118, jh6.M0(2131751557, null));
                    } else {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, adbVar.H0, adbVar.getContext());
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232067, jh6.M0(2131753742, null), false, adbVar.H0).setOnClickListener(new kcb(adbVar, (byte) 4));
                        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, jh6.M0(2131744437, null), false, adbVar.H0);
                        int i2 = jwb.q7;
                        adbVar.Q(i2);
                        c.c(i2, i2);
                        c.i(0.1f, i2);
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, jh6.M0(2131744430, null), false, adbVar.H0).setOnClickListener(new kcb(adbVar, (byte) 5));
                        c.setOnClickListener(new kcb(adbVar, (byte) 6));
                        adbVar.o1 = adbVar.n1.i(2131232118, null, jh6.M0(2131751557, null), actionBarPopupWindow$ActionBarPopupWindowLayout);
                    }
                    adbVar.n1.a(-1);
                    x87 x87Var = new x87(adbVar.a, 4, adbVar.H0, adbVar.getContext(), new ArrayList());
                    x87Var.setOnClickListener(new kcb(adbVar, (byte) 7));
                    x87Var.setTag(2131296439, 1);
                    t7 t7Var = adbVar.n1;
                    t7Var.q();
                    t7Var.b.a(x87Var, new LinearLayout.LayoutParams(-1, -2));
                    int w0 = jwb.w0(jwb.q7, adbVar.H0);
                    adbVar.o1.d(w0, w0);
                    adbVar.o1.setSelectorColor(jwb.r1(0.1f, w0));
                    if (adbVar.o1.getRightIcon() != null) {
                        adbVar.o1.getRightIcon().setColorFilter(w0);
                    }
                }
                if (adbVar.n1.getPopupLayout() != null) {
                    adbVar.n1.getPopupLayout().requestLayout();
                }
                adbVar.n1.U(null, null);
                return;
            case 2:
                adbVar.D0();
                return;
            case 3:
                if (adbVar.O1 != null) {
                    adbVar.H0(adbVar.K1);
                    adbVar.D0();
                    adbVar.K1 = null;
                    return;
                }
                adbVar.R1.e(adbVar.J1, null, adbVar.I1, null, adbVar.Y1, true, 0, 0);
                adbVar.dismiss();
                return;
            case 4:
                adbVar.n1.getPopupLayout().getSwipeBack().b(true);
                return;
            case 5:
                adbVar.n1.p();
                adbVar.dismiss();
                rx6.d0(adbVar.a).i2(adbVar.getContext(), adbVar.I1, 1, adbVar.B1, true, true);
                return;
            case 6:
                adbVar.n1.p();
                fdb.b(adbVar.I1.set, adbVar.H0, adbVar.getContext(), new mcb(adbVar, (byte) 4));
                return;
            case 7:
                adbVar.n1.p();
                adbVar.dismiss();
                am.g3(new mcb(adbVar, (byte) 3), 200L);
                return;
            case 8:
                e eVar = adbVar.B1;
                if (eVar != null) {
                    new os8(eVar, 11, false).show();
                    return;
                } else if (adbVar.getContext() instanceof LaunchActivity) {
                    ((LaunchActivity) adbVar.getContext()).t0(new PremiumPreviewFragment(0, null));
                    return;
                } else {
                    return;
                }
            case 9:
                ui5 ui5Var = adbVar.T1;
                zi5 zi5Var = ui5Var.c;
                pa6 pa6Var = zi5Var.h;
                boolean z2 = zi5Var.O;
                int K0 = pa6Var.K0();
                ie9 ie9Var = (ie9) zi5Var.d.L(K0);
                if (ie9Var != null) {
                    i = ie9Var.a.getTop();
                } else {
                    i = Integer.MAX_VALUE;
                }
                int i3 = zi5Var.n;
                if (ui5Var.a) {
                    zi5Var.r = null;
                    zi5Var.s = true;
                } else {
                    zi5Var.r = ui5Var.b;
                    zi5Var.s = false;
                }
                if (z2) {
                    am.g3(new cb5(ui5Var, (byte) 10), 350L);
                }
                zi5Var.n0();
                zi5Var.l0(zi5Var.r, true);
                if (i3 != -1) {
                    if (!zi5Var.N) {
                        for (int i4 = 0; i4 < zi5Var.d.getChildCount(); i4++) {
                            View childAt = zi5Var.d.getChildAt(i4);
                            if (zi5Var.d.U(childAt).b() == zi5Var.F + i3) {
                                ((xbb) childAt).b(false, true);
                            }
                        }
                    }
                    zi5Var.e.g(i3);
                }
                if (zi5Var.n != -1) {
                    if (!zi5Var.N) {
                        for (int i5 = 0; i5 < zi5Var.d.getChildCount(); i5++) {
                            View childAt2 = zi5Var.d.getChildAt(i5);
                            if (zi5Var.d.U(childAt2).b() == zi5Var.F + zi5Var.n) {
                                ((xbb) childAt2).b(true, true);
                            }
                        }
                    }
                    zi5Var.e.g(zi5Var.n);
                }
                if (i != Integer.MAX_VALUE && !z2) {
                    zi5Var.h.g1(K0 + 1, i);
                }
                if (zi5Var.N) {
                    zi5Var.M.P("", false);
                    qtaVar = ((e) zi5Var).simpleActionBar;
                    qtaVar.x(true);
                }
                adbVar.dismiss();
                return;
            case 10:
                adbVar.dismiss();
                ycb ycbVar = adbVar.S1;
                if (ycbVar != null) {
                    ycbVar.a();
                }
                if (adbVar.L1 != null) {
                    Runnable runnable = (Runnable) rx6.d0(adbVar.a).U.f(adbVar.L1.id);
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    TLRPC.TL_messages_installStickerSet tL_messages_installStickerSet = new TLRPC.TL_messages_installStickerSet();
                    tL_messages_installStickerSet.stickerset = adbVar.L1;
                    ConnectionsManager.getInstance(adbVar.a).sendRequest(tL_messages_installStickerSet, new lu9(adbVar, (byte) 8));
                    return;
                }
                return;
            case 11:
                if (adbVar.H1) {
                    adbVar.A0();
                    return;
                } else {
                    adbVar.C0();
                    return;
                }
            case 12:
                adbVar.dismiss();
                rx6.d0(adbVar.a).i2(adbVar.getContext(), adbVar.I1, 1, adbVar.B1, true, adbVar.Z1);
                return;
            case 13:
                adbVar.dismiss();
                rx6.d0(adbVar.a).i2(adbVar.getContext(), adbVar.I1, 0, adbVar.B1, true, adbVar.Z1);
                return;
            default:
                adb adbVar2 = this.b;
                Context context = adbVar2.getContext();
                int[] iArr = {0};
                FrameLayout frameLayout = new FrameLayout(context);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                String M0 = jh6.M0(2131748969, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                alertDialog$Builder.j(jh6.M0(2131747912, null), new sma((byte) 1));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                linearLayout.addView(frameLayout, b1f.t(-1, 36, 51, 24, 6, 24, 0));
                TextView textView = new TextView(context);
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 16.0f);
                hxb.X(textView2, jwb.t5, adbVar2.H0);
                textView2.setMaxLines(1);
                textView2.setLines(1);
                textView2.setText("t.me/addstickers/");
                textView2.setInputType(16385);
                textView2.setGravity(51);
                textView2.setSingleLine(true);
                textView2.setVisibility(4);
                textView2.setImeOptions(6);
                textView2.setPadding(0, am.M(4.0f), 0, 0);
                frameLayout.addView(textView2, b1f.e(-2, 36, 51));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                editTextBoldCursor.setBackground(null);
                hxb.F(editTextBoldCursor, jwb.u5, jwb.v5, jwb.q7, null);
                editTextBoldCursor.setTextSize(1, 16.0f);
                hxb.X(editTextBoldCursor, jwb.j5, adbVar2.H0);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setLines(1);
                editTextBoldCursor.setInputType(16385);
                editTextBoldCursor.setGravity(51);
                editTextBoldCursor.setSingleLine(true);
                editTextBoldCursor.setImeOptions(5);
                hxb.l(editTextBoldCursor, 30, jwb.G6, adbVar2.H0);
                editTextBoldCursor.setCursorSize(am.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setPadding(0, am.M(4.0f), 0, 0);
                editTextBoldCursor.addTextChangedListener(new o78(adbVar2, iArr, textView, editTextBoldCursor));
                frameLayout.addView(editTextBoldCursor, b1f.e(-1, 36, 51));
                editTextBoldCursor.setOnEditorActionListener(new oh4(alertDialog$Builder, (byte) 3));
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                alertDialog$Builder.g(jh6.M0(2131752564, null), new nh4(editTextBoldCursor, (byte) 5));
                textView.setText(am.V2(jh6.M0(2131748968, null)));
                textView.setTextSize(1, 14.0f);
                textView.setPadding(am.M(23.0f), am.M(12.0f), am.M(23.0f), am.M(6.0f));
                hxb.X(textView, jwb.q5, adbVar2.H0);
                linearLayout.addView(textView, b1f.o(-1, -2));
                ceVar.setOnShowListener(new ph4(editTextBoldCursor, (byte) 3));
                ceVar.show();
                editTextBoldCursor.requestFocus();
                ceVar.d(-1).setOnClickListener(new qg(adbVar2, iArr, editTextBoldCursor, textView, textView2, alertDialog$Builder, (byte) 4));
                return;
        }
    }
}
