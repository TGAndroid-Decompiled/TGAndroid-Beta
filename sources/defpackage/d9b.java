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
public final class d9b implements View.OnClickListener {
    public final byte a;
    public final t9b b;

    public d9b(t9b t9bVar, byte b) {
        this.a = b;
        this.b = t9bVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        TLRPC.StickerSet stickerSet;
        int i;
        kqa kqaVar;
        byte b = this.a;
        t9b t9bVar = this.b;
        switch (b) {
            case 0:
                t9bVar.dismiss();
                return;
            case 1:
                ov6 d0 = ov6.d0(t9bVar.a);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = t9bVar.I1;
                if (tL_messages_stickerSet != null && d0.D0(tL_messages_stickerSet.set.id, true)) {
                    z = false;
                } else {
                    z = true;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = t9bVar.I1;
                if (tL_messages_stickerSet2 != null && (stickerSet = tL_messages_stickerSet2.set) != null && stickerSet.creator && t9bVar.o1 == null) {
                    t9bVar.n1.e(3, 2131232800, ve6.M0(2131744500, null));
                    t9bVar.n1.e(4, 2131232124, ve6.M0(2131751221, null));
                    if (z) {
                        t9bVar.o1 = t9bVar.n1.e(5, 2131232116, ve6.M0(2131751555, null));
                    } else {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, t9bVar.H0, t9bVar.getContext());
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
                        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232065, ve6.M0(2131753741, null), false, t9bVar.H0).setOnClickListener(new d9b(t9bVar, (byte) 4));
                        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ve6.M0(2131744510, null), false, t9bVar.H0);
                        int i2 = ctb.q7;
                        t9bVar.Q(i2);
                        c.c(i2, i2);
                        c.h(0.1f, i2);
                        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ve6.M0(2131744503, null), false, t9bVar.H0).setOnClickListener(new d9b(t9bVar, (byte) 5));
                        c.setOnClickListener(new d9b(t9bVar, (byte) 6));
                        t9bVar.o1 = t9bVar.n1.i(2131232116, null, ve6.M0(2131751555, null), actionBarPopupWindow$ActionBarPopupWindowLayout);
                    }
                    t9bVar.n1.a(-1);
                    v67 v67Var = new v67(t9bVar.a, 4, t9bVar.H0, t9bVar.getContext(), new ArrayList());
                    v67Var.setOnClickListener(new d9b(t9bVar, (byte) 7));
                    v67Var.setTag(2131296439, 1);
                    r7 r7Var = t9bVar.n1;
                    r7Var.q();
                    r7Var.b.a(v67Var, new LinearLayout.LayoutParams(-1, -2));
                    int v0 = ctb.v0(ctb.q7, t9bVar.H0);
                    t9bVar.o1.d(v0, v0);
                    t9bVar.o1.setSelectorColor(ctb.p1(0.1f, v0));
                    if (t9bVar.o1.getRightIcon() != null) {
                        t9bVar.o1.getRightIcon().setColorFilter(v0);
                    }
                }
                if (t9bVar.n1.getPopupLayout() != null) {
                    t9bVar.n1.getPopupLayout().requestLayout();
                }
                t9bVar.n1.U(null, null);
                return;
            case 2:
                t9bVar.D0();
                return;
            case 3:
                if (t9bVar.O1 != null) {
                    t9bVar.H0(t9bVar.K1);
                    t9bVar.D0();
                    t9bVar.K1 = null;
                    return;
                }
                t9bVar.R1.e(t9bVar.J1, null, t9bVar.I1, null, t9bVar.Y1, true, 0, 0);
                t9bVar.dismiss();
                return;
            case 4:
                t9bVar.n1.getPopupLayout().getSwipeBack().b(true);
                return;
            case 5:
                t9bVar.n1.p();
                t9bVar.dismiss();
                ov6.d0(t9bVar.a).i2(t9bVar.getContext(), t9bVar.I1, 1, t9bVar.B1, true, true);
                return;
            case 6:
                t9bVar.n1.p();
                y9b.b(t9bVar.I1.set, t9bVar.H0, t9bVar.getContext(), new f9b(t9bVar, (byte) 4));
                return;
            case 7:
                t9bVar.n1.p();
                t9bVar.dismiss();
                gl.e3(new f9b(t9bVar, (byte) 3), 200L);
                return;
            case 8:
                e eVar = t9bVar.B1;
                if (eVar != null) {
                    new np8(eVar, 11, false).show();
                    return;
                } else if (t9bVar.getContext() instanceof LaunchActivity) {
                    ((LaunchActivity) t9bVar.getContext()).t0(new PremiumPreviewFragment(0, null));
                    return;
                } else {
                    return;
                }
            case 9:
                ig5 ig5Var = t9bVar.T1;
                ng5 ng5Var = ig5Var.c;
                b86 b86Var = ng5Var.h;
                boolean z2 = ng5Var.O;
                int K0 = b86Var.K0();
                db9 db9Var = (db9) ng5Var.d.L(K0);
                if (db9Var != null) {
                    i = db9Var.a.getTop();
                } else {
                    i = Integer.MAX_VALUE;
                }
                int i3 = ng5Var.n;
                if (ig5Var.a) {
                    ng5Var.r = null;
                    ng5Var.s = true;
                } else {
                    ng5Var.r = ig5Var.b;
                    ng5Var.s = false;
                }
                if (z2) {
                    gl.e3(new kc5(ig5Var, (byte) 7), 350L);
                }
                ng5Var.l0();
                ng5Var.j0(ng5Var.r, true);
                if (i3 != -1) {
                    if (!ng5Var.N) {
                        for (int i4 = 0; i4 < ng5Var.d.getChildCount(); i4++) {
                            View childAt = ng5Var.d.getChildAt(i4);
                            if (ng5Var.d.U(childAt).b() == ng5Var.F + i3) {
                                ((q8b) childAt).b(false, true);
                            }
                        }
                    }
                    ng5Var.e.g(i3);
                }
                if (ng5Var.n != -1) {
                    if (!ng5Var.N) {
                        for (int i5 = 0; i5 < ng5Var.d.getChildCount(); i5++) {
                            View childAt2 = ng5Var.d.getChildAt(i5);
                            if (ng5Var.d.U(childAt2).b() == ng5Var.F + ng5Var.n) {
                                ((q8b) childAt2).b(true, true);
                            }
                        }
                    }
                    ng5Var.e.g(ng5Var.n);
                }
                if (i != Integer.MAX_VALUE && !z2) {
                    ng5Var.h.g1(K0 + 1, i);
                }
                if (ng5Var.N) {
                    ng5Var.M.P("", false);
                    kqaVar = ((e) ng5Var).simpleActionBar;
                    kqaVar.x(true);
                }
                t9bVar.dismiss();
                return;
            case 10:
                t9bVar.dismiss();
                r9b r9bVar = t9bVar.S1;
                if (r9bVar != null) {
                    r9bVar.a();
                }
                if (t9bVar.L1 != null) {
                    Runnable runnable = (Runnable) ov6.d0(t9bVar.a).U.f(t9bVar.L1.id);
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    TLRPC.TL_messages_installStickerSet tL_messages_installStickerSet = new TLRPC.TL_messages_installStickerSet();
                    tL_messages_installStickerSet.stickerset = t9bVar.L1;
                    ConnectionsManager.getInstance(t9bVar.a).sendRequest(tL_messages_installStickerSet, new ru9(t9bVar, (byte) 7));
                    return;
                }
                return;
            case 11:
                if (t9bVar.H1) {
                    t9bVar.A0();
                    return;
                } else {
                    t9bVar.C0();
                    return;
                }
            case 12:
                t9bVar.dismiss();
                ov6.d0(t9bVar.a).i2(t9bVar.getContext(), t9bVar.I1, 1, t9bVar.B1, true, t9bVar.Z1);
                return;
            case 13:
                t9bVar.dismiss();
                ov6.d0(t9bVar.a).i2(t9bVar.getContext(), t9bVar.I1, 0, t9bVar.B1, true, t9bVar.Z1);
                return;
            default:
                t9b t9bVar2 = this.b;
                Context context = t9bVar2.getContext();
                int[] iArr = {0};
                FrameLayout frameLayout = new FrameLayout(context);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                String M0 = ve6.M0(2131748985, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                alertDialog$Builder.j(ve6.M0(2131747973, null), new dw9((byte) 27));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                linearLayout.addView(frameLayout, uxe.t(-1, 36, 51, 24, 6, 24, 0));
                TextView textView = new TextView(context);
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 16.0f);
                aub.X(textView2, ctb.t5, t9bVar2.H0);
                textView2.setMaxLines(1);
                textView2.setLines(1);
                textView2.setText("t.me/addstickers/");
                textView2.setInputType(16385);
                textView2.setGravity(51);
                textView2.setSingleLine(true);
                textView2.setVisibility(4);
                textView2.setImeOptions(6);
                textView2.setPadding(0, gl.M(4.0f), 0, 0);
                frameLayout.addView(textView2, uxe.e(-2, 36, 51));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                editTextBoldCursor.setBackground(null);
                aub.F(editTextBoldCursor, ctb.u5, ctb.v5, ctb.q7, null);
                editTextBoldCursor.setTextSize(1, 16.0f);
                aub.X(editTextBoldCursor, ctb.j5, t9bVar2.H0);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setLines(1);
                editTextBoldCursor.setInputType(16385);
                editTextBoldCursor.setGravity(51);
                editTextBoldCursor.setSingleLine(true);
                editTextBoldCursor.setImeOptions(5);
                aub.l(editTextBoldCursor, 30, ctb.G6, t9bVar2.H0);
                editTextBoldCursor.setCursorSize(gl.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setPadding(0, gl.M(4.0f), 0, 0);
                editTextBoldCursor.addTextChangedListener(new m48(t9bVar2, iArr, textView, editTextBoldCursor));
                frameLayout.addView(editTextBoldCursor, uxe.e(-1, 36, 51));
                editTextBoldCursor.setOnEditorActionListener(new cg4(alertDialog$Builder, (byte) 3));
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                alertDialog$Builder.g(ve6.M0(2131752562, null), new bg4(editTextBoldCursor, (byte) 5));
                textView.setText(gl.T2(ve6.M0(2131748984, null)));
                textView.setTextSize(1, 14.0f);
                textView.setPadding(gl.M(23.0f), gl.M(12.0f), gl.M(23.0f), gl.M(6.0f));
                aub.X(textView, ctb.q5, t9bVar2.H0);
                linearLayout.addView(textView, uxe.o(-1, -2));
                hdVar.setOnShowListener(new dg4(editTextBoldCursor, (byte) 3));
                hdVar.show();
                editTextBoldCursor.requestFocus();
                hdVar.c(-1).setOnClickListener(new wf(t9bVar2, iArr, editTextBoldCursor, textView, textView2, alertDialog$Builder, (byte) 4));
                return;
        }
    }
}
