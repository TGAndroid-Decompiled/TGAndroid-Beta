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
public final class vlb implements View.OnClickListener {
    public final byte a;
    public final lmb b;

    public vlb(lmb lmbVar, byte b) {
        this.a = b;
        this.b = lmbVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        TLRPC.StickerSet stickerSet;
        int i;
        z2b z2bVar;
        byte b = this.a;
        lmb lmbVar = this.b;
        switch (b) {
            case 0:
                lmbVar.dismiss();
                return;
            case 1:
                l47 d0 = l47.d0(lmbVar.a);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = lmbVar.L1;
                if (tL_messages_stickerSet != null && d0.D0(tL_messages_stickerSet.set.id, true)) {
                    z = false;
                } else {
                    z = true;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = lmbVar.L1;
                if (tL_messages_stickerSet2 != null && (stickerSet = tL_messages_stickerSet2.set) != null && stickerSet.creator && lmbVar.r1 == null) {
                    lmbVar.q1.e(3, 2131232812, on6.M0(2131744375, null));
                    lmbVar.q1.e(4, 2131232130, on6.M0(2131751223, null));
                    if (z) {
                        lmbVar.r1 = lmbVar.q1.e(5, 2131232122, on6.M0(2131751557, null));
                    } else {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, lmbVar.K0, lmbVar.getContext());
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232071, on6.M0(2131753742, null), false, lmbVar.K0).setOnClickListener(new vlb(lmbVar, (byte) 4));
                        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, on6.M0(2131744385, null), false, lmbVar.K0);
                        int i2 = j6c.k7;
                        lmbVar.O(i2);
                        c.c(i2, i2);
                        c.i(0.1f, i2);
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, on6.M0(2131744378, null), false, lmbVar.K0).setOnClickListener(new vlb(lmbVar, (byte) 5));
                        c.setOnClickListener(new vlb(lmbVar, (byte) 6));
                        lmbVar.r1 = lmbVar.q1.i(2131232122, null, on6.M0(2131751557, null), actionBarPopupWindow$ActionBarPopupWindowLayout);
                    }
                    lmbVar.q1.a(-1);
                    of7 of7Var = new of7(lmbVar.a, 4, lmbVar.K0, lmbVar.getContext(), new ArrayList());
                    of7Var.setOnClickListener(new vlb(lmbVar, (byte) 7));
                    of7Var.setTag(2131296439, 1);
                    t7 t7Var = lmbVar.q1;
                    t7Var.q();
                    t7Var.b.a(of7Var, new LinearLayout.LayoutParams(-1, -2));
                    int u0 = j6c.u0(j6c.k7, lmbVar.K0);
                    lmbVar.r1.d(u0, u0);
                    lmbVar.r1.setSelectorColor(j6c.p1(0.1f, u0));
                    if (lmbVar.r1.getRightIcon() != null) {
                        lmbVar.r1.getRightIcon().setColorFilter(u0);
                    }
                }
                if (lmbVar.q1.getPopupLayout() != null) {
                    lmbVar.q1.getPopupLayout().requestLayout();
                }
                lmbVar.q1.U(null, null);
                return;
            case 2:
                lmbVar.D0();
                return;
            case 3:
                if (lmbVar.R1 != null) {
                    lmbVar.H0(lmbVar.N1);
                    lmbVar.D0();
                    lmbVar.N1 = null;
                    return;
                }
                lmbVar.U1.e(lmbVar.M1, null, lmbVar.L1, null, lmbVar.b2, true, 0, 0);
                lmbVar.dismiss();
                return;
            case 4:
                lmbVar.q1.getPopupLayout().getSwipeBack().b(true);
                return;
            case 5:
                lmbVar.q1.p();
                lmbVar.dismiss();
                l47.d0(lmbVar.a).i2(lmbVar.getContext(), lmbVar.L1, 1, lmbVar.E1, true, true);
                return;
            case 6:
                lmbVar.q1.p();
                qmb.b(lmbVar.L1.set, lmbVar.K0, lmbVar.getContext(), new xlb(lmbVar, (byte) 4));
                return;
            case 7:
                lmbVar.q1.p();
                lmbVar.dismiss();
                cm.g3(new xlb(lmbVar, (byte) 3), 200L);
                return;
            case 8:
                e eVar = lmbVar.E1;
                if (eVar != null) {
                    new m09(eVar, 11, false).show();
                    return;
                } else if (lmbVar.getContext() instanceof LaunchActivity) {
                    ((LaunchActivity) lmbVar.getContext()).t0(new PremiumPreviewFragment(0, null));
                    return;
                } else {
                    return;
                }
            case 9:
                mo5 mo5Var = lmbVar.W1;
                ro5 ro5Var = mo5Var.c;
                ug6 ug6Var = ro5Var.h;
                boolean z2 = ro5Var.R;
                int K0 = ug6Var.K0();
                lm9 lm9Var = (lm9) ro5Var.d.N(K0);
                if (lm9Var != null) {
                    i = lm9Var.a.getTop();
                } else {
                    i = Integer.MAX_VALUE;
                }
                int i3 = ro5Var.n;
                if (mo5Var.a) {
                    ro5Var.r = null;
                    ro5Var.s = true;
                } else {
                    ro5Var.r = mo5Var.b;
                    ro5Var.s = false;
                }
                if (z2) {
                    cm.g3(new ff5(mo5Var, (byte) 12), 350L);
                }
                ro5Var.t0();
                ro5Var.r0(ro5Var.r, true);
                if (i3 != -1) {
                    if (!ro5Var.Q) {
                        for (int i4 = 0; i4 < ro5Var.d.getChildCount(); i4++) {
                            View childAt = ro5Var.d.getChildAt(i4);
                            if (ro5Var.d.W(childAt).b() == ro5Var.I + i3) {
                                ((ilb) childAt).b(false, true);
                            }
                        }
                    }
                    ro5Var.e.g(i3);
                }
                if (ro5Var.n != -1) {
                    if (!ro5Var.Q) {
                        for (int i5 = 0; i5 < ro5Var.d.getChildCount(); i5++) {
                            View childAt2 = ro5Var.d.getChildAt(i5);
                            if (ro5Var.d.W(childAt2).b() == ro5Var.I + ro5Var.n) {
                                ((ilb) childAt2).b(true, true);
                            }
                        }
                    }
                    ro5Var.e.g(ro5Var.n);
                }
                if (i != Integer.MAX_VALUE && !z2) {
                    ro5Var.h.g1(K0 + 1, i);
                }
                if (ro5Var.Q) {
                    ro5Var.P.P("", false);
                    z2bVar = ((e) ro5Var).simpleActionBar;
                    z2bVar.w(true);
                }
                lmbVar.dismiss();
                return;
            case 10:
                lmbVar.dismiss();
                jmb jmbVar = lmbVar.V1;
                if (jmbVar != null) {
                    jmbVar.a();
                }
                if (lmbVar.O1 != null) {
                    Runnable runnable = (Runnable) l47.d0(lmbVar.a).X.f(lmbVar.O1.id);
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    TLRPC.TL_messages_installStickerSet tL_messages_installStickerSet = new TLRPC.TL_messages_installStickerSet();
                    tL_messages_installStickerSet.stickerset = lmbVar.O1;
                    ConnectionsManager.getInstance(lmbVar.a).sendRequest(tL_messages_installStickerSet, new u2a(lmbVar, (byte) 8));
                    return;
                }
                return;
            case 11:
                if (lmbVar.K1) {
                    lmbVar.A0();
                    return;
                } else {
                    lmbVar.C0();
                    return;
                }
            case 12:
                lmbVar.dismiss();
                l47.d0(lmbVar.a).i2(lmbVar.getContext(), lmbVar.L1, 1, lmbVar.E1, true, lmbVar.c2);
                return;
            case 13:
                lmbVar.dismiss();
                l47.d0(lmbVar.a).i2(lmbVar.getContext(), lmbVar.L1, 0, lmbVar.E1, true, lmbVar.c2);
                return;
            default:
                lmb lmbVar2 = this.b;
                Context context = lmbVar2.getContext();
                int[] iArr = {0};
                FrameLayout frameLayout = new FrameLayout(context);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                String M0 = on6.M0(2131748924, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                alertDialog$Builder.j(on6.M0(2131747860, null), new ffa((byte) 8));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                linearLayout.addView(frameLayout, zdf.t(-1, 36, 51, 24, 6, 24, 0));
                TextView textView = new TextView(context);
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 16.0f);
                m7c.X(textView2, j6c.n5, lmbVar2.K0);
                textView2.setMaxLines(1);
                textView2.setLines(1);
                textView2.setText("t.me/addstickers/");
                textView2.setInputType(16385);
                textView2.setGravity(51);
                textView2.setSingleLine(true);
                textView2.setVisibility(4);
                textView2.setImeOptions(6);
                textView2.setPadding(0, cm.M(4.0f), 0, 0);
                frameLayout.addView(textView2, zdf.e(-2, 36, 51));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                editTextBoldCursor.setBackground(null);
                m7c.F(editTextBoldCursor, j6c.o5, j6c.p5, j6c.k7, null);
                editTextBoldCursor.setTextSize(1, 16.0f);
                m7c.X(editTextBoldCursor, j6c.d5, lmbVar2.K0);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setLines(1);
                editTextBoldCursor.setInputType(16385);
                editTextBoldCursor.setGravity(51);
                editTextBoldCursor.setSingleLine(true);
                editTextBoldCursor.setImeOptions(5);
                m7c.l(editTextBoldCursor, 30, j6c.A6, lmbVar2.K0);
                editTextBoldCursor.setCursorSize(cm.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setPadding(0, cm.M(4.0f), 0, 0);
                editTextBoldCursor.addTextChangedListener(new lf8(lmbVar2, iArr, textView, editTextBoldCursor));
                frameLayout.addView(editTextBoldCursor, zdf.e(-1, 36, 51));
                editTextBoldCursor.setOnEditorActionListener(new tl4(alertDialog$Builder, (byte) 3));
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                alertDialog$Builder.g(on6.M0(2131752564, null), new sl4(editTextBoldCursor, (byte) 5));
                textView.setText(cm.V2(on6.M0(2131748923, null)));
                textView.setTextSize(1, 14.0f);
                textView.setPadding(cm.M(23.0f), cm.M(12.0f), cm.M(23.0f), cm.M(6.0f));
                m7c.X(textView, j6c.k5, lmbVar2.K0);
                linearLayout.addView(textView, zdf.o(-1, -2));
                eeVar.setOnShowListener(new ul4(editTextBoldCursor, (byte) 3));
                eeVar.show();
                editTextBoldCursor.requestFocus();
                eeVar.d(-1).setOnClickListener(new sg(lmbVar2, iArr, editTextBoldCursor, textView, textView2, alertDialog$Builder, (byte) 4));
                return;
        }
    }
}
