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
public final class e9b implements View.OnClickListener {
    public final byte a;
    public final u9b b;

    public e9b(u9b u9bVar, byte b) {
        this.a = b;
        this.b = u9bVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        TLRPC.StickerSet stickerSet;
        int i;
        lqa lqaVar;
        byte b = this.a;
        u9b u9bVar = this.b;
        switch (b) {
            case 0:
                u9bVar.dismiss();
                return;
            case 1:
                nv6 d0 = nv6.d0(u9bVar.a);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = u9bVar.I1;
                if (tL_messages_stickerSet != null && d0.D0(tL_messages_stickerSet.set.id, true)) {
                    z = false;
                } else {
                    z = true;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = u9bVar.I1;
                if (tL_messages_stickerSet2 != null && (stickerSet = tL_messages_stickerSet2.set) != null && stickerSet.creator && u9bVar.o1 == null) {
                    u9bVar.n1.e(3, 2131232801, ue6.M0(2131744498, null));
                    u9bVar.n1.e(4, 2131232124, ue6.M0(2131751221, null));
                    if (z) {
                        u9bVar.o1 = u9bVar.n1.e(5, 2131232116, ue6.M0(2131751555, null));
                    } else {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, u9bVar.H0, u9bVar.getContext());
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
                        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232065, ue6.M0(2131753741, null), false, u9bVar.H0).setOnClickListener(new e9b(u9bVar, (byte) 4));
                        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ue6.M0(2131744508, null), false, u9bVar.H0);
                        int i2 = etb.q7;
                        u9bVar.Q(i2);
                        c.c(i2, i2);
                        c.h(0.1f, i2);
                        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ue6.M0(2131744501, null), false, u9bVar.H0).setOnClickListener(new e9b(u9bVar, (byte) 5));
                        c.setOnClickListener(new e9b(u9bVar, (byte) 6));
                        u9bVar.o1 = u9bVar.n1.i(2131232116, null, ue6.M0(2131751555, null), actionBarPopupWindow$ActionBarPopupWindowLayout);
                    }
                    u9bVar.n1.a(-1);
                    u67 u67Var = new u67(u9bVar.a, 4, u9bVar.H0, u9bVar.getContext(), new ArrayList());
                    u67Var.setOnClickListener(new e9b(u9bVar, (byte) 7));
                    u67Var.setTag(2131296439, 1);
                    r7 r7Var = u9bVar.n1;
                    r7Var.q();
                    r7Var.b.a(u67Var, new LinearLayout.LayoutParams(-1, -2));
                    int v0 = etb.v0(etb.q7, u9bVar.H0);
                    u9bVar.o1.d(v0, v0);
                    u9bVar.o1.setSelectorColor(etb.p1(0.1f, v0));
                    if (u9bVar.o1.getRightIcon() != null) {
                        u9bVar.o1.getRightIcon().setColorFilter(v0);
                    }
                }
                if (u9bVar.n1.getPopupLayout() != null) {
                    u9bVar.n1.getPopupLayout().requestLayout();
                }
                u9bVar.n1.U(null, null);
                return;
            case 2:
                u9bVar.D0();
                return;
            case 3:
                if (u9bVar.O1 != null) {
                    u9bVar.H0(u9bVar.K1);
                    u9bVar.D0();
                    u9bVar.K1 = null;
                    return;
                }
                u9bVar.R1.e(u9bVar.J1, null, u9bVar.I1, null, u9bVar.Y1, true, 0, 0);
                u9bVar.dismiss();
                return;
            case 4:
                u9bVar.n1.getPopupLayout().getSwipeBack().b(true);
                return;
            case 5:
                u9bVar.n1.p();
                u9bVar.dismiss();
                nv6.d0(u9bVar.a).i2(u9bVar.getContext(), u9bVar.I1, 1, u9bVar.B1, true, true);
                return;
            case 6:
                u9bVar.n1.p();
                z9b.b(u9bVar.I1.set, u9bVar.H0, u9bVar.getContext(), new g9b(u9bVar, (byte) 4));
                return;
            case 7:
                u9bVar.n1.p();
                u9bVar.dismiss();
                gl.e3(new g9b(u9bVar, (byte) 3), 200L);
                return;
            case 8:
                e eVar = u9bVar.B1;
                if (eVar != null) {
                    new op8(eVar, 11, false).show();
                    return;
                } else if (u9bVar.getContext() instanceof LaunchActivity) {
                    ((LaunchActivity) u9bVar.getContext()).t0(new PremiumPreviewFragment(0, null));
                    return;
                } else {
                    return;
                }
            case 9:
                hg5 hg5Var = u9bVar.T1;
                mg5 mg5Var = hg5Var.c;
                a86 a86Var = mg5Var.h;
                boolean z2 = mg5Var.O;
                int K0 = a86Var.K0();
                eb9 eb9Var = (eb9) mg5Var.d.L(K0);
                if (eb9Var != null) {
                    i = eb9Var.a.getTop();
                } else {
                    i = Integer.MAX_VALUE;
                }
                int i3 = mg5Var.n;
                if (hg5Var.a) {
                    mg5Var.r = null;
                    mg5Var.s = true;
                } else {
                    mg5Var.r = hg5Var.b;
                    mg5Var.s = false;
                }
                if (z2) {
                    gl.e3(new tb5(hg5Var, (byte) 9), 350L);
                }
                mg5Var.m0();
                mg5Var.k0(mg5Var.r, true);
                if (i3 != -1) {
                    if (!mg5Var.N) {
                        for (int i4 = 0; i4 < mg5Var.d.getChildCount(); i4++) {
                            View childAt = mg5Var.d.getChildAt(i4);
                            if (mg5Var.d.U(childAt).b() == mg5Var.F + i3) {
                                ((r8b) childAt).b(false, true);
                            }
                        }
                    }
                    mg5Var.e.g(i3);
                }
                if (mg5Var.n != -1) {
                    if (!mg5Var.N) {
                        for (int i5 = 0; i5 < mg5Var.d.getChildCount(); i5++) {
                            View childAt2 = mg5Var.d.getChildAt(i5);
                            if (mg5Var.d.U(childAt2).b() == mg5Var.F + mg5Var.n) {
                                ((r8b) childAt2).b(true, true);
                            }
                        }
                    }
                    mg5Var.e.g(mg5Var.n);
                }
                if (i != Integer.MAX_VALUE && !z2) {
                    mg5Var.h.g1(K0 + 1, i);
                }
                if (mg5Var.N) {
                    mg5Var.M.P("", false);
                    lqaVar = ((e) mg5Var).simpleActionBar;
                    lqaVar.x(true);
                }
                u9bVar.dismiss();
                return;
            case 10:
                u9bVar.dismiss();
                s9b s9bVar = u9bVar.S1;
                if (s9bVar != null) {
                    s9bVar.a();
                }
                if (u9bVar.L1 != null) {
                    Runnable runnable = (Runnable) nv6.d0(u9bVar.a).U.f(u9bVar.L1.id);
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    TLRPC.TL_messages_installStickerSet tL_messages_installStickerSet = new TLRPC.TL_messages_installStickerSet();
                    tL_messages_installStickerSet.stickerset = u9bVar.L1;
                    ConnectionsManager.getInstance(u9bVar.a).sendRequest(tL_messages_installStickerSet, new su9(u9bVar, (byte) 7));
                    return;
                }
                return;
            case 11:
                if (u9bVar.H1) {
                    u9bVar.A0();
                    return;
                } else {
                    u9bVar.C0();
                    return;
                }
            case 12:
                u9bVar.dismiss();
                nv6.d0(u9bVar.a).i2(u9bVar.getContext(), u9bVar.I1, 1, u9bVar.B1, true, u9bVar.Z1);
                return;
            case 13:
                u9bVar.dismiss();
                nv6.d0(u9bVar.a).i2(u9bVar.getContext(), u9bVar.I1, 0, u9bVar.B1, true, u9bVar.Z1);
                return;
            default:
                u9b u9bVar2 = this.b;
                Context context = u9bVar2.getContext();
                int[] iArr = {0};
                FrameLayout frameLayout = new FrameLayout(context);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                String M0 = ue6.M0(2131748985, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                alertDialog$Builder.j(ue6.M0(2131747971, null), new ew9((byte) 27));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                linearLayout.addView(frameLayout, vxe.t(-1, 36, 51, 24, 6, 24, 0));
                TextView textView = new TextView(context);
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 16.0f);
                cub.X(textView2, etb.t5, u9bVar2.H0);
                textView2.setMaxLines(1);
                textView2.setLines(1);
                textView2.setText("t.me/addstickers/");
                textView2.setInputType(16385);
                textView2.setGravity(51);
                textView2.setSingleLine(true);
                textView2.setVisibility(4);
                textView2.setImeOptions(6);
                textView2.setPadding(0, gl.M(4.0f), 0, 0);
                frameLayout.addView(textView2, vxe.e(-2, 36, 51));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                editTextBoldCursor.setBackground(null);
                cub.F(editTextBoldCursor, etb.u5, etb.v5, etb.q7, null);
                editTextBoldCursor.setTextSize(1, 16.0f);
                cub.X(editTextBoldCursor, etb.j5, u9bVar2.H0);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setLines(1);
                editTextBoldCursor.setInputType(16385);
                editTextBoldCursor.setGravity(51);
                editTextBoldCursor.setSingleLine(true);
                editTextBoldCursor.setImeOptions(5);
                cub.l(editTextBoldCursor, 30, etb.G6, u9bVar2.H0);
                editTextBoldCursor.setCursorSize(gl.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setPadding(0, gl.M(4.0f), 0, 0);
                editTextBoldCursor.addTextChangedListener(new n48(u9bVar2, iArr, textView, editTextBoldCursor));
                frameLayout.addView(editTextBoldCursor, vxe.e(-1, 36, 51));
                editTextBoldCursor.setOnEditorActionListener(new bg4(alertDialog$Builder, (byte) 3));
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                alertDialog$Builder.g(ue6.M0(2131752562, null), new ag4(editTextBoldCursor, (byte) 5));
                textView.setText(gl.T2(ue6.M0(2131748984, null)));
                textView.setTextSize(1, 14.0f);
                textView.setPadding(gl.M(23.0f), gl.M(12.0f), gl.M(23.0f), gl.M(6.0f));
                cub.X(textView, etb.q5, u9bVar2.H0);
                linearLayout.addView(textView, vxe.o(-1, -2));
                hdVar.setOnShowListener(new cg4(editTextBoldCursor, (byte) 3));
                hdVar.show();
                editTextBoldCursor.requestFocus();
                hdVar.c(-1).setOnClickListener(new wf(u9bVar2, iArr, editTextBoldCursor, textView, textView2, alertDialog$Builder, (byte) 4));
                return;
        }
    }
}
