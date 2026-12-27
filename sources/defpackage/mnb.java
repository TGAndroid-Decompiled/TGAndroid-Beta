package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class mnb implements View.OnClickListener {
    public final byte a;
    public final bob b;

    public mnb(bob bobVar, byte b) {
        this.a = b;
        this.b = bobVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        TLRPC.StickerSet stickerSet;
        int i;
        n4b n4bVar;
        byte b = this.a;
        bob bobVar = this.b;
        switch (b) {
            case 0:
                bobVar.dismiss();
                return;
            case 1:
                q57 e0 = q57.e0(bobVar.a);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = bobVar.L1;
                if (tL_messages_stickerSet != null && e0.E0(tL_messages_stickerSet.set.id, true)) {
                    z = false;
                } else {
                    z = true;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = bobVar.L1;
                if (tL_messages_stickerSet2 != null && (stickerSet = tL_messages_stickerSet2.set) != null && stickerSet.creator && bobVar.r1 == null) {
                    bobVar.q1.e(3, 2131232813, qo6.M0(2131744304, null));
                    bobVar.q1.e(4, 2131232131, qo6.M0(2131751187, null));
                    if (z) {
                        bobVar.r1 = bobVar.q1.e(5, 2131232123, qo6.M0(2131751521, null));
                    } else {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, bobVar.K0, bobVar.getContext());
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232072, qo6.M0(2131753710, null), false, bobVar.K0).setOnClickListener(new mnb(bobVar, (byte) 4));
                        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, qo6.M0(2131744314, null), false, bobVar.K0);
                        int i2 = ord.k7;
                        bobVar.O(i2);
                        c.c(i2, i2);
                        c.i(0.1f, i2);
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, qo6.M0(2131744307, null), false, bobVar.K0).setOnClickListener(new mnb(bobVar, (byte) 5));
                        c.setOnClickListener(new mnb(bobVar, (byte) 6));
                        bobVar.r1 = bobVar.q1.i(2131232123, null, qo6.M0(2131751521, null), actionBarPopupWindow$ActionBarPopupWindowLayout);
                    }
                    bobVar.q1.a(-1);
                    rg7 rg7Var = new rg7(bobVar.a, 4, bobVar.K0, bobVar.getContext(), new ArrayList());
                    rg7Var.setOnClickListener(new mnb(bobVar, (byte) 7));
                    rg7Var.setTag(2131296439, 1);
                    t7 t7Var = bobVar.q1;
                    t7Var.q();
                    t7Var.b.a(rg7Var, new LinearLayout.LayoutParams(-1, -2));
                    int u0 = ord.u0(ord.k7, bobVar.K0);
                    bobVar.r1.d(u0, u0);
                    bobVar.r1.setSelectorColor(ord.q1(0.1f, u0));
                    if (bobVar.r1.getRightIcon() != null) {
                        bobVar.r1.getRightIcon().setColorFilter(u0);
                    }
                }
                if (bobVar.q1.getPopupLayout() != null) {
                    bobVar.q1.getPopupLayout().requestLayout();
                }
                bobVar.q1.U(null, null);
                return;
            case 2:
                bobVar.E0();
                return;
            case 3:
                if (bobVar.R1 != null) {
                    bobVar.I0(bobVar.N1);
                    bobVar.E0();
                    bobVar.N1 = null;
                    return;
                }
                bobVar.U1.e(bobVar.M1, null, bobVar.L1, null, bobVar.b2, true, 0, 0);
                bobVar.dismiss();
                return;
            case 4:
                bobVar.q1.getPopupLayout().getSwipeBack().b(true);
                return;
            case 5:
                bobVar.q1.p();
                bobVar.dismiss();
                q57.e0(bobVar.a).j2(bobVar.getContext(), bobVar.L1, 1, bobVar.E1, true, true);
                return;
            case 6:
                bobVar.q1.p();
                gob.b(bobVar.L1.set, bobVar.K0, bobVar.getContext(), new onb(bobVar, (byte) 4));
                return;
            case 7:
                bobVar.q1.p();
                bobVar.dismiss();
                an.i3(new onb(bobVar, (byte) 3), 200L);
                return;
            case 8:
                e eVar = bobVar.E1;
                if (eVar != null) {
                    new w19(eVar, 11, false).show();
                    return;
                } else if (bobVar.getContext() instanceof LaunchActivity) {
                    ((LaunchActivity) bobVar.getContext()).u0(new PremiumPreviewFragment(0, null));
                    return;
                } else {
                    return;
                }
            case 9:
                kp5 kp5Var = bobVar.W1;
                pp5 pp5Var = kp5Var.c;
                xh6 xh6Var = pp5Var.h;
                boolean z2 = pp5Var.R;
                int K0 = xh6Var.K0();
                yn9 yn9Var = (yn9) pp5Var.d.N(K0);
                if (yn9Var != null) {
                    i = yn9Var.a.getTop();
                } else {
                    i = Integer.MAX_VALUE;
                }
                int i3 = pp5Var.n;
                if (kp5Var.a) {
                    pp5Var.r = null;
                    pp5Var.s = true;
                } else {
                    pp5Var.r = kp5Var.b;
                    pp5Var.s = false;
                }
                if (z2) {
                    an.i3(new lb5(kp5Var, (byte) 18), 350L);
                }
                pp5Var.u0();
                pp5Var.s0(pp5Var.r, true);
                if (i3 != -1) {
                    if (!pp5Var.Q) {
                        for (int i4 = 0; i4 < pp5Var.d.getChildCount(); i4++) {
                            View childAt = pp5Var.d.getChildAt(i4);
                            if (pp5Var.d.W(childAt).b() == pp5Var.I + i3) {
                                ((zmb) childAt).b(false, true);
                            }
                        }
                    }
                    pp5Var.e.g(i3);
                }
                if (pp5Var.n != -1) {
                    if (!pp5Var.Q) {
                        for (int i5 = 0; i5 < pp5Var.d.getChildCount(); i5++) {
                            View childAt2 = pp5Var.d.getChildAt(i5);
                            if (pp5Var.d.W(childAt2).b() == pp5Var.I + pp5Var.n) {
                                ((zmb) childAt2).b(true, true);
                            }
                        }
                    }
                    pp5Var.e.g(pp5Var.n);
                }
                if (i != Integer.MAX_VALUE && !z2) {
                    pp5Var.h.g1(K0 + 1, i);
                }
                if (pp5Var.Q) {
                    pp5Var.P.P("", false);
                    n4bVar = ((e) pp5Var).simpleActionBar;
                    n4bVar.y(true);
                }
                bobVar.dismiss();
                return;
            case 10:
                bobVar.dismiss();
                znb znbVar = bobVar.V1;
                if (znbVar != null) {
                    znbVar.a();
                }
                if (bobVar.O1 != null) {
                    Runnable runnable = (Runnable) q57.e0(bobVar.a).X.f(bobVar.O1.id);
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    ?? tLMethod = new TLMethod();
                    tLMethod.stickerset = bobVar.O1;
                    ConnectionsManager.getInstance(bobVar.a).sendRequest(tLMethod, new sja(bobVar, (byte) 6));
                    return;
                }
                return;
            case 11:
                if (bobVar.K1) {
                    bobVar.B0();
                    return;
                } else {
                    bobVar.D0();
                    return;
                }
            case 12:
                bobVar.dismiss();
                q57.e0(bobVar.a).j2(bobVar.getContext(), bobVar.L1, 1, bobVar.E1, true, bobVar.c2);
                return;
            case 13:
                bobVar.dismiss();
                q57.e0(bobVar.a).j2(bobVar.getContext(), bobVar.L1, 0, bobVar.E1, true, bobVar.c2);
                return;
            default:
                bob bobVar2 = this.b;
                Context context = bobVar2.getContext();
                int[] iArr = {0};
                FrameLayout frameLayout = new FrameLayout(context);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                String M0 = qo6.M0(2131748881, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                alertDialog$Builder.j(qo6.M0(2131747819, null), new oga((byte) 8));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                linearLayout.addView(frameLayout, tzg.t(-1, 36, 51, 24, 6, 24, 0));
                TextView textView = new TextView(context);
                TextView k = de9.k(context, 1, 16.0f);
                qsd.X(k, ord.n5, bobVar2.K0);
                k.setMaxLines(1);
                k.setLines(1);
                k.setText("t.me/addstickers/");
                k.setInputType(16385);
                k.setGravity(51);
                k.setSingleLine(true);
                k.setVisibility(4);
                k.setImeOptions(6);
                k.setPadding(0, an.M(4.0f), 0, 0);
                frameLayout.addView(k, tzg.e(-2, 36, 51));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                editTextBoldCursor.setBackground(null);
                qsd.F(editTextBoldCursor, ord.o5, ord.p5, ord.k7, null);
                editTextBoldCursor.setTextSize(1, 16.0f);
                qsd.X(editTextBoldCursor, ord.d5, bobVar2.K0);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setLines(1);
                editTextBoldCursor.setInputType(16385);
                editTextBoldCursor.setGravity(51);
                editTextBoldCursor.setSingleLine(true);
                editTextBoldCursor.setImeOptions(5);
                qsd.l(editTextBoldCursor, 30, ord.A6, bobVar2.K0);
                editTextBoldCursor.setCursorSize(an.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setPadding(0, an.M(4.0f), 0, 0);
                editTextBoldCursor.addTextChangedListener(new tg8(bobVar2, iArr, textView, editTextBoldCursor));
                frameLayout.addView(editTextBoldCursor, tzg.e(-1, 36, 51));
                editTextBoldCursor.setOnEditorActionListener(new qm4(alertDialog$Builder, (byte) 3));
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                alertDialog$Builder.g(qo6.M0(2131752532, null), new pm4(editTextBoldCursor, (byte) 5));
                textView.setText(an.X2(qo6.M0(2131748880, null)));
                textView.setTextSize(1, 14.0f);
                textView.setPadding(an.M(23.0f), an.M(12.0f), an.M(23.0f), an.M(6.0f));
                qsd.X(textView, ord.k5, bobVar2.K0);
                linearLayout.addView(textView, tzg.o(-1, -2));
                dfVar.setOnShowListener(new rm4(editTextBoldCursor, (byte) 3));
                dfVar.show();
                editTextBoldCursor.requestFocus();
                dfVar.d(-1).setOnClickListener(new rh(bobVar2, iArr, editTextBoldCursor, textView, k, alertDialog$Builder, (byte) 4));
                return;
        }
    }
}
