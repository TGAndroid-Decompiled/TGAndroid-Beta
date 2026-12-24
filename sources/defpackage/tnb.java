package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_installStickerSet;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class tnb implements View.OnClickListener {
    public final byte a;
    public final iob b;

    public tnb(iob iobVar, byte b) {
        this.a = b;
        this.b = iobVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        TLRPC.StickerSet stickerSet;
        int i;
        v4b v4bVar;
        byte b = this.a;
        iob iobVar = this.b;
        switch (b) {
            case 0:
                iobVar.dismiss();
                return;
            case 1:
                x57 e0 = x57.e0(iobVar.a);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = iobVar.L1;
                if (tL_messages_stickerSet != null && e0.E0(tL_messages_stickerSet.set.id, true)) {
                    z = false;
                } else {
                    z = true;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = iobVar.L1;
                if (tL_messages_stickerSet2 != null && (stickerSet = tL_messages_stickerSet2.set) != null && stickerSet.creator && iobVar.r1 == null) {
                    iobVar.q1.e(3, 2131232813, xo6.M0(2131744301, null));
                    iobVar.q1.e(4, 2131232131, xo6.M0(2131751187, null));
                    if (z) {
                        iobVar.r1 = iobVar.q1.e(5, 2131232123, xo6.M0(2131751521, null));
                    } else {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, iobVar.K0, iobVar.getContext());
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232072, xo6.M0(2131753710, null), false, iobVar.K0).setOnClickListener(new tnb(iobVar, (byte) 4));
                        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, xo6.M0(2131744311, null), false, iobVar.K0);
                        int i2 = l8c.k7;
                        iobVar.P(i2);
                        c.c(i2, i2);
                        c.i(0.1f, i2);
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, xo6.M0(2131744304, null), false, iobVar.K0).setOnClickListener(new tnb(iobVar, (byte) 5));
                        c.setOnClickListener(new tnb(iobVar, (byte) 6));
                        iobVar.r1 = iobVar.q1.i(2131232123, null, xo6.M0(2131751521, null), actionBarPopupWindow$ActionBarPopupWindowLayout);
                    }
                    iobVar.q1.a(-1);
                    bh7 bh7Var = new bh7(iobVar.a, 4, iobVar.K0, iobVar.getContext(), new ArrayList());
                    bh7Var.setOnClickListener(new tnb(iobVar, (byte) 7));
                    bh7Var.setTag(2131296439, 1);
                    t7 t7Var = iobVar.q1;
                    t7Var.q();
                    t7Var.b.a(bh7Var, new LinearLayout.LayoutParams(-1, -2));
                    int u0 = l8c.u0(l8c.k7, iobVar.K0);
                    iobVar.r1.d(u0, u0);
                    iobVar.r1.setSelectorColor(l8c.q1(0.1f, u0));
                    if (iobVar.r1.getRightIcon() != null) {
                        iobVar.r1.getRightIcon().setColorFilter(u0);
                    }
                }
                if (iobVar.q1.getPopupLayout() != null) {
                    iobVar.q1.getPopupLayout().requestLayout();
                }
                iobVar.q1.U(null, null);
                return;
            case 2:
                iobVar.E0();
                return;
            case 3:
                if (iobVar.R1 != null) {
                    iobVar.I0(iobVar.N1);
                    iobVar.E0();
                    iobVar.N1 = null;
                    return;
                }
                iobVar.U1.e(iobVar.M1, null, iobVar.L1, null, iobVar.b2, true, 0, 0);
                iobVar.dismiss();
                return;
            case 4:
                iobVar.q1.getPopupLayout().getSwipeBack().b(true);
                return;
            case 5:
                iobVar.q1.p();
                iobVar.dismiss();
                x57.e0(iobVar.a).j2(iobVar.getContext(), iobVar.L1, 1, iobVar.E1, true, true);
                return;
            case 6:
                iobVar.q1.p();
                nob.b(iobVar.L1.set, iobVar.K0, iobVar.getContext(), new vnb(iobVar, (byte) 4));
                return;
            case 7:
                iobVar.q1.p();
                iobVar.dismiss();
                cn.h3(new vnb(iobVar, (byte) 3), 200L);
                return;
            case 8:
                e eVar = iobVar.E1;
                if (eVar != null) {
                    new z19(eVar, 11, false).show();
                    return;
                } else if (iobVar.getContext() instanceof LaunchActivity) {
                    ((LaunchActivity) iobVar.getContext()).u0(new PremiumPreviewFragment(0, null));
                    return;
                } else {
                    return;
                }
            case 9:
                tp5 tp5Var = iobVar.W1;
                yp5 yp5Var = tp5Var.c;
                di6 di6Var = yp5Var.h;
                boolean z2 = yp5Var.R;
                int K0 = di6Var.K0();
                eo9 eo9Var = (eo9) yp5Var.d.N(K0);
                if (eo9Var != null) {
                    i = eo9Var.a.getTop();
                } else {
                    i = Integer.MAX_VALUE;
                }
                int i3 = yp5Var.n;
                if (tp5Var.a) {
                    yp5Var.r = null;
                    yp5Var.s = true;
                } else {
                    yp5Var.r = tp5Var.b;
                    yp5Var.s = false;
                }
                if (z2) {
                    cn.h3(new rb5(tp5Var, (byte) 18), 350L);
                }
                yp5Var.t0();
                yp5Var.r0(yp5Var.r, true);
                if (i3 != -1) {
                    if (!yp5Var.Q) {
                        for (int i4 = 0; i4 < yp5Var.d.getChildCount(); i4++) {
                            View childAt = yp5Var.d.getChildAt(i4);
                            if (yp5Var.d.W(childAt).b() == yp5Var.I + i3) {
                                ((gnb) childAt).b(false, true);
                            }
                        }
                    }
                    yp5Var.e.g(i3);
                }
                if (yp5Var.n != -1) {
                    if (!yp5Var.Q) {
                        for (int i5 = 0; i5 < yp5Var.d.getChildCount(); i5++) {
                            View childAt2 = yp5Var.d.getChildAt(i5);
                            if (yp5Var.d.W(childAt2).b() == yp5Var.I + yp5Var.n) {
                                ((gnb) childAt2).b(true, true);
                            }
                        }
                    }
                    yp5Var.e.g(yp5Var.n);
                }
                if (i != Integer.MAX_VALUE && !z2) {
                    yp5Var.h.g1(K0 + 1, i);
                }
                if (yp5Var.Q) {
                    yp5Var.P.P("", false);
                    v4bVar = ((e) yp5Var).simpleActionBar;
                    v4bVar.y(true);
                }
                iobVar.dismiss();
                return;
            case 10:
                iobVar.dismiss();
                gob gobVar = iobVar.V1;
                if (gobVar != null) {
                    gobVar.a();
                }
                if (iobVar.O1 != null) {
                    Runnable runnable = (Runnable) x57.e0(iobVar.a).X.f(iobVar.O1.id);
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    TLMethod_messages_installStickerSet tLMethod_messages_installStickerSet = new TLMethod_messages_installStickerSet();
                    tLMethod_messages_installStickerSet.stickerset = iobVar.O1;
                    ConnectionsManager.getInstance(iobVar.a).sendRequest(tLMethod_messages_installStickerSet, new aka(iobVar, (byte) 6));
                    return;
                }
                return;
            case 11:
                if (iobVar.K1) {
                    iobVar.B0();
                    return;
                } else {
                    iobVar.D0();
                    return;
                }
            case 12:
                iobVar.dismiss();
                x57.e0(iobVar.a).j2(iobVar.getContext(), iobVar.L1, 1, iobVar.E1, true, iobVar.c2);
                return;
            case 13:
                iobVar.dismiss();
                x57.e0(iobVar.a).j2(iobVar.getContext(), iobVar.L1, 0, iobVar.E1, true, iobVar.c2);
                return;
            default:
                iob iobVar2 = this.b;
                Context context = iobVar2.getContext();
                int[] iArr = {0};
                FrameLayout frameLayout = new FrameLayout(context);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                String M0 = xo6.M0(2131748878, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                alertDialog$Builder.j(xo6.M0(2131747816, null), new vga((byte) 8));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                linearLayout.addView(frameLayout, mgf.t(-1, 36, 51, 24, 6, 24, 0));
                TextView textView = new TextView(context);
                TextView k = dg9.k(context, 1, 16.0f);
                n9c.X(k, l8c.n5, iobVar2.K0);
                k.setMaxLines(1);
                k.setLines(1);
                k.setText("t.me/addstickers/");
                k.setInputType(16385);
                k.setGravity(51);
                k.setSingleLine(true);
                k.setVisibility(4);
                k.setImeOptions(6);
                k.setPadding(0, cn.M(4.0f), 0, 0);
                frameLayout.addView(k, mgf.e(-2, 36, 51));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                editTextBoldCursor.setBackground(null);
                n9c.F(editTextBoldCursor, l8c.o5, l8c.p5, l8c.k7, null);
                editTextBoldCursor.setTextSize(1, 16.0f);
                n9c.X(editTextBoldCursor, l8c.d5, iobVar2.K0);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setLines(1);
                editTextBoldCursor.setInputType(16385);
                editTextBoldCursor.setGravity(51);
                editTextBoldCursor.setSingleLine(true);
                editTextBoldCursor.setImeOptions(5);
                n9c.l(editTextBoldCursor, 30, l8c.A6, iobVar2.K0);
                editTextBoldCursor.setCursorSize(cn.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setPadding(0, cn.M(4.0f), 0, 0);
                editTextBoldCursor.addTextChangedListener(new yg8(iobVar2, iArr, textView, editTextBoldCursor));
                frameLayout.addView(editTextBoldCursor, mgf.e(-1, 36, 51));
                editTextBoldCursor.setOnEditorActionListener(new xm4(alertDialog$Builder, (byte) 3));
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                alertDialog$Builder.g(xo6.M0(2131752532, null), new wm4(editTextBoldCursor, (byte) 5));
                textView.setText(cn.W2(xo6.M0(2131748877, null)));
                textView.setTextSize(1, 14.0f);
                textView.setPadding(cn.M(23.0f), cn.M(12.0f), cn.M(23.0f), cn.M(6.0f));
                n9c.X(textView, l8c.k5, iobVar2.K0);
                linearLayout.addView(textView, mgf.o(-1, -2));
                efVar.setOnShowListener(new ym4(editTextBoldCursor, (byte) 3));
                efVar.show();
                editTextBoldCursor.requestFocus();
                efVar.d(-1).setOnClickListener(new sh(iobVar2, iArr, editTextBoldCursor, textView, k, alertDialog$Builder, (byte) 4));
                return;
        }
    }
}
