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
public final class s6b implements View.OnClickListener {
    public final byte a;
    public final i7b b;

    public s6b(i7b i7bVar, byte b) {
        this.a = b;
        this.b = i7bVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        TLRPC.StickerSet stickerSet;
        int i;
        vna vnaVar;
        byte b = this.a;
        i7b i7bVar = this.b;
        switch (b) {
            case 0:
                i7bVar.dismiss();
                return;
            case 1:
                ot6 d0 = ot6.d0(i7bVar.a);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = i7bVar.M1;
                if (tL_messages_stickerSet != null && d0.D0(tL_messages_stickerSet.set.id, true)) {
                    z = false;
                } else {
                    z = true;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = i7bVar.M1;
                if (tL_messages_stickerSet2 != null && (stickerSet = tL_messages_stickerSet2.set) != null && stickerSet.creator && i7bVar.s1 == null) {
                    i7bVar.r1.e(3, 2131232800, sc6.M0(2131744500, null));
                    i7bVar.r1.e(4, 2131232124, sc6.M0(2131751221, null));
                    if (z) {
                        i7bVar.s1 = i7bVar.r1.e(5, 2131232116, sc6.M0(2131751555, null));
                    } else {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, i7bVar.J0, i7bVar.getContext());
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
                        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232065, sc6.M0(2131753741, null), false, i7bVar.J0).setOnClickListener(new s6b(i7bVar, (byte) 4));
                        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, sc6.M0(2131744510, null), false, i7bVar.J0);
                        int i2 = pqb.q7;
                        i7bVar.T(i2);
                        c.c(i2, i2);
                        c.h(0.1f, i2);
                        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, sc6.M0(2131744503, null), false, i7bVar.J0).setOnClickListener(new s6b(i7bVar, (byte) 5));
                        c.setOnClickListener(new s6b(i7bVar, (byte) 6));
                        i7bVar.s1 = i7bVar.r1.i(2131232116, null, sc6.M0(2131751555, null), actionBarPopupWindow$ActionBarPopupWindowLayout);
                    }
                    i7bVar.r1.a(-1);
                    u47 u47Var = new u47(i7bVar.a, 4, i7bVar.J0, i7bVar.getContext(), new ArrayList());
                    u47Var.setOnClickListener(new s6b(i7bVar, (byte) 7));
                    u47Var.setTag(2131296439, 1);
                    r7 r7Var = i7bVar.r1;
                    r7Var.q();
                    r7Var.b.a(u47Var, new LinearLayout.LayoutParams(-1, -2));
                    int v0 = pqb.v0(pqb.q7, i7bVar.J0);
                    i7bVar.s1.d(v0, v0);
                    i7bVar.s1.setSelectorColor(pqb.p1(0.1f, v0));
                    if (i7bVar.s1.getRightIcon() != null) {
                        i7bVar.s1.getRightIcon().setColorFilter(v0);
                    }
                }
                if (i7bVar.r1.getPopupLayout() != null) {
                    i7bVar.r1.getPopupLayout().requestLayout();
                }
                i7bVar.r1.U(null, null);
                return;
            case 2:
                i7bVar.J0();
                return;
            case 3:
                if (i7bVar.S1 != null) {
                    i7bVar.N0(i7bVar.O1);
                    i7bVar.J0();
                    i7bVar.O1 = null;
                    return;
                }
                i7bVar.V1.e(i7bVar.N1, null, i7bVar.M1, null, i7bVar.c2, true, 0, 0);
                i7bVar.dismiss();
                return;
            case 4:
                i7bVar.r1.getPopupLayout().getSwipeBack().b(true);
                return;
            case 5:
                i7bVar.r1.p();
                i7bVar.dismiss();
                ot6.d0(i7bVar.a).i2(i7bVar.getContext(), i7bVar.M1, 1, i7bVar.F1, true, true);
                return;
            case 6:
                i7bVar.r1.p();
                n7b.b(i7bVar.M1.set, i7bVar.J0, i7bVar.getContext(), new u6b(i7bVar, (byte) 4));
                return;
            case 7:
                i7bVar.r1.p();
                i7bVar.dismiss();
                gl.e3(new u6b(i7bVar, (byte) 3), 200L);
                return;
            case 8:
                e eVar = i7bVar.F1;
                if (eVar != null) {
                    new an8(eVar, 11, false).show();
                    return;
                } else if (i7bVar.getContext() instanceof LaunchActivity) {
                    ((LaunchActivity) i7bVar.getContext()).t0(new PremiumPreviewFragment(0, null));
                    return;
                } else {
                    return;
                }
            case 9:
                ge5 ge5Var = i7bVar.X1;
                le5 le5Var = ge5Var.c;
                a66 a66Var = le5Var.h;
                boolean z2 = le5Var.O;
                int K0 = a66Var.K0();
                v89 v89Var = (v89) le5Var.d.L(K0);
                if (v89Var != null) {
                    i = v89Var.a.getTop();
                } else {
                    i = Integer.MAX_VALUE;
                }
                int i3 = le5Var.n;
                if (ge5Var.a) {
                    le5Var.r = null;
                    le5Var.s = true;
                } else {
                    le5Var.r = ge5Var.b;
                    le5Var.s = false;
                }
                if (z2) {
                    gl.e3(new ib5(ge5Var, (byte) 4), 350L);
                }
                le5Var.k0();
                le5Var.i0(le5Var.r, true);
                if (i3 != -1) {
                    if (!le5Var.N) {
                        for (int i4 = 0; i4 < le5Var.d.getChildCount(); i4++) {
                            View childAt = le5Var.d.getChildAt(i4);
                            if (le5Var.d.U(childAt).b() == le5Var.F + i3) {
                                ((f6b) childAt).b(false, true);
                            }
                        }
                    }
                    le5Var.e.g(i3);
                }
                if (le5Var.n != -1) {
                    if (!le5Var.N) {
                        for (int i5 = 0; i5 < le5Var.d.getChildCount(); i5++) {
                            View childAt2 = le5Var.d.getChildAt(i5);
                            if (le5Var.d.U(childAt2).b() == le5Var.F + le5Var.n) {
                                ((f6b) childAt2).b(true, true);
                            }
                        }
                    }
                    le5Var.e.g(le5Var.n);
                }
                if (i != Integer.MAX_VALUE && !z2) {
                    le5Var.h.g1(K0 + 1, i);
                }
                if (le5Var.N) {
                    le5Var.M.P("", false);
                    vnaVar = ((e) le5Var).simpleActionBar;
                    vnaVar.o(true);
                }
                i7bVar.dismiss();
                return;
            case 10:
                i7bVar.dismiss();
                g7b g7bVar = i7bVar.W1;
                if (g7bVar != null) {
                    g7bVar.a();
                }
                if (i7bVar.P1 != null) {
                    Runnable runnable = (Runnable) ot6.d0(i7bVar.a).U.f(i7bVar.P1.id);
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    TLRPC.TL_messages_installStickerSet tL_messages_installStickerSet = new TLRPC.TL_messages_installStickerSet();
                    tL_messages_installStickerSet.stickerset = i7bVar.P1;
                    ConnectionsManager.getInstance(i7bVar.a).sendRequest(tL_messages_installStickerSet, new is9(i7bVar, (byte) 7));
                    return;
                }
                return;
            case 11:
                if (i7bVar.L1) {
                    i7bVar.G0();
                    return;
                } else {
                    i7bVar.I0();
                    return;
                }
            case 12:
                i7bVar.dismiss();
                ot6.d0(i7bVar.a).i2(i7bVar.getContext(), i7bVar.M1, 1, i7bVar.F1, true, i7bVar.d2);
                return;
            case 13:
                i7bVar.dismiss();
                ot6.d0(i7bVar.a).i2(i7bVar.getContext(), i7bVar.M1, 0, i7bVar.F1, true, i7bVar.d2);
                return;
            default:
                i7b i7bVar2 = this.b;
                Context context = i7bVar2.getContext();
                int[] iArr = {0};
                FrameLayout frameLayout = new FrameLayout(context);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                String M0 = sc6.M0(2131748985, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                alertDialog$Builder.j(sc6.M0(2131747973, null), new eu9((byte) 16));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                linearLayout.addView(frameLayout, que.t(-1, 36, 51, 24, 6, 24, 0));
                TextView textView = new TextView(context);
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 16.0f);
                nrb.X(textView2, pqb.t5, i7bVar2.J0);
                textView2.setMaxLines(1);
                textView2.setLines(1);
                textView2.setText("t.me/addstickers/");
                textView2.setInputType(16385);
                textView2.setGravity(51);
                textView2.setSingleLine(true);
                textView2.setVisibility(4);
                textView2.setImeOptions(6);
                textView2.setPadding(0, gl.M(4.0f), 0, 0);
                frameLayout.addView(textView2, que.e(-2, 36, 51));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                editTextBoldCursor.setBackground(null);
                nrb.F(editTextBoldCursor, pqb.u5, pqb.v5, pqb.q7, null);
                editTextBoldCursor.setTextSize(1, 16.0f);
                nrb.X(editTextBoldCursor, pqb.j5, i7bVar2.J0);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setLines(1);
                editTextBoldCursor.setInputType(16385);
                editTextBoldCursor.setGravity(51);
                editTextBoldCursor.setSingleLine(true);
                editTextBoldCursor.setImeOptions(5);
                nrb.l(editTextBoldCursor, 30, pqb.G6, i7bVar2.J0);
                editTextBoldCursor.setCursorSize(gl.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setPadding(0, gl.M(4.0f), 0, 0);
                editTextBoldCursor.addTextChangedListener(new c28(i7bVar2, iArr, textView, editTextBoldCursor));
                frameLayout.addView(editTextBoldCursor, que.e(-1, 36, 51));
                editTextBoldCursor.setOnEditorActionListener(new af4(alertDialog$Builder, (byte) 3));
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                alertDialog$Builder.g(sc6.M0(2131752562, null), new ze4(editTextBoldCursor, (byte) 5));
                textView.setText(gl.T2(sc6.M0(2131748984, null)));
                textView.setTextSize(1, 14.0f);
                textView.setPadding(gl.M(23.0f), gl.M(12.0f), gl.M(23.0f), gl.M(6.0f));
                nrb.X(textView, pqb.q5, i7bVar2.J0);
                linearLayout.addView(textView, que.o(-1, -2));
                hdVar.setOnShowListener(new bf4(editTextBoldCursor, (byte) 3));
                hdVar.show();
                editTextBoldCursor.requestFocus();
                hdVar.c(-1).setOnClickListener(new wf(i7bVar2, iArr, editTextBoldCursor, textView, textView2, alertDialog$Builder, (byte) 4));
                return;
        }
    }
}
