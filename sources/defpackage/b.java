package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class b implements View.OnClickListener {
    public final byte a;
    public final a1 b;

    public b(a1 a1Var, byte b) {
        this.a = b;
        this.b = a1Var;
    }

    @Override
    public final void onClick(View view) {
        int i;
        int i2;
        LinearLayout linearLayout;
        byte b = this.a;
        a1 a1Var = this.b;
        switch (b) {
            case 0:
                a1Var.dismiss();
                return;
            case 1:
                nz3 nz3Var = a1Var.w2;
                cm.w1(nz3Var.d);
                a1Var.E2 = nz3Var.getText().toString();
                a1Var.p1();
                a1Var.o1(true);
                a1Var.g1();
                return;
            case 2:
                if (a1Var.e2 != null) {
                    TL_iv.RichMessage a1 = a1Var.a1();
                    if (a1 != null) {
                        a1Var.e2.a(a1);
                    }
                } else if (a1Var.d2 != null && a1Var.b1() != null) {
                    a1Var.d2.a(a1Var.b1());
                }
                a1Var.dismiss();
                return;
            case 3:
                a1Var.dismiss();
                return;
            case 4:
                a1Var.Q2 = false;
                a1Var.N0();
                a1Var.P2.O(true);
                a1Var.x0();
                return;
            case 5:
                final a1 a1Var2 = this.b;
                y56 I = y56.I(a1Var2.c, a1Var2.K0, view);
                I.p0 = cm.M(450.0f);
                I.t = false;
                I.q0 = true;
                I.s = (short) 51;
                I.u = false;
                I.v = true;
                ScrollView scrollView = new ScrollView(a1Var2.getContext());
                scrollView.setVerticalScrollBarEnabled(false);
                LinearLayout linearLayout2 = new LinearLayout(a1Var2.getContext());
                linearLayout2.setOrientation(1);
                scrollView.addView(linearLayout2);
                int min = Math.min(cm.M(468.0f), cm.M(48.0f) + (cm.q.y / 2));
                I.i0 = true;
                int u0 = j6c.u0(j6c.y8, a1Var2.K0);
                int u02 = j6c.u0(j6c.z8, a1Var2.K0);
                LinearLayout linearLayout3 = new LinearLayout(a1Var2.getContext());
                linearLayout3.setOrientation(1);
                FrameLayout frameLayout = new FrameLayout(a1Var2.getContext());
                ImageView imageView = new ImageView(a1Var2.getContext());
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setImageResource(2131232368);
                int p1 = j6c.p1(0.45f, u0);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                imageView.setColorFilter(new PorterDuffColorFilter(p1, mode));
                frameLayout.addView(imageView, zdf.d(18, 18.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(a1Var2.getContext());
                editTextBoldCursor.setTextSize(1, 16.0f);
                editTextBoldCursor.setTextColor(u0);
                editTextBoldCursor.setHintText(on6.M0(2131745440, null));
                editTextBoldCursor.setHintColor(j6c.p1(0.45f, u0));
                editTextBoldCursor.setCursorColor(j6c.u0(j6c.xi, a1Var2.K0));
                editTextBoldCursor.setCursorSize(cm.M(18.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setBackground(null);
                editTextBoldCursor.setPadding(0, 0, 0, 0);
                editTextBoldCursor.setSingleLine(true);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setInputType(524289);
                editTextBoldCursor.setImeOptions(268435459);
                editTextBoldCursor.setGravity(19);
                editTextBoldCursor.setOnEditorActionListener(new i(editTextBoldCursor, (byte) 0));
                frameLayout.addView(editTextBoldCursor, zdf.d(-1, -1.0f, 119, 42.0f, 0.0f, 40.0f, 0.0f));
                ImageView imageView2 = new ImageView(a1Var2.getContext());
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.setImageResource(2131231277);
                imageView2.setColorFilter(new PorterDuffColorFilter(j6c.p1(0.75f, u02), mode));
                imageView2.setBackground(j6c.c0(j6c.p1(0.12f, u0), 1, -1));
                imageView2.setContentDescription(on6.M0(2131752058, null));
                imageView2.setVisibility(8);
                imageView2.setOnClickListener(new j(editTextBoldCursor, (byte) 0));
                frameLayout.addView(imageView2, zdf.d(36, 36.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
                linearLayout3.addView(frameLayout, zdf.o(-1, 48));
                View view2 = new View(a1Var2.getContext());
                view2.setBackgroundColor(j6c.p1(0.1f, u0));
                linearLayout3.addView(view2, new LinearLayout.LayoutParams(-1, Math.max(1, cm.M(0.66f))));
                linearLayout3.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
                TextView textView = new TextView(a1Var2.getContext());
                textView.setTextSize(1, 15.0f);
                textView.setTextColor(j6c.p1(0.5f, u0));
                textView.setGravity(17);
                textView.setText(on6.M0(2131747777, null));
                textView.setVisibility(8);
                linearLayout2.addView(textView, zdf.o(-1, 96));
                I.r(linearLayout3, new LinearLayout.LayoutParams(cm.M(196.0f), min));
                I.p = new k(editTextBoldCursor, (byte) 0);
                I.o(false);
                z0 z0Var = new z0(a1Var2.getContext(), a1Var2.a, 1, true, a1Var2.K0);
                z0Var.setPadding(cm.M(6.0f), cm.M(6.0f), cm.M(6.0f), cm.M(6.0f));
                z0Var.setRoundRadius(12);
                String M0 = on6.M0(2131754952, null);
                l lVar = new l(a1Var2, z0Var, (byte) 0);
                w0 w0Var = z0Var.c;
                int childCount = w0Var.getChildCount();
                y0 y0Var = new y0(z0Var.a, z0Var.b, z0Var.getContext());
                y0Var.c = z0Var.e;
                y0Var.updateColors();
                y0Var.a("❌", M0, null);
                y0Var.setOnClickListener(new v0(lVar, childCount, (byte) 1));
                if (w0Var.getOrientation() == 0) {
                    i = 0;
                } else {
                    i = -1;
                }
                if (w0Var.getOrientation() == 1) {
                    i2 = 0;
                } else {
                    i2 = -1;
                }
                w0Var.addView(y0Var, zdf.p(i, i2, 1.0f, 119));
                ArrayList arrayList = a1Var2.q2.b;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    z0Var.b((TL_aicompose.AiComposeTone) obj, new l(a1Var2, z0Var, (byte) 1));
                }
                TL_aicompose.AiComposeTone aiComposeTone = a1Var2.o2;
                if (aiComposeTone != null) {
                    z0Var.d(aiComposeTone, false);
                } else {
                    z0Var.c(0, false);
                }
                I.r(z0Var, new LinearLayout.LayoutParams(cm.M(84.0f), min));
                ViewParent parent = linearLayout3.getParent();
                while (parent != null && !(parent instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
                    parent = parent.getParent();
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) parent;
                ViewParent parent2 = z0Var.getParent();
                while (parent2 != null && !(parent2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
                    parent2 = parent2.getParent();
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) parent2;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null && actionBarPopupWindow$ActionBarPopupWindowLayout2 != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.leftMargin = (cm.M(8.0f) - actionBarPopupWindow$ActionBarPopupWindowLayout.getPadding().right) - actionBarPopupWindow$ActionBarPopupWindowLayout2.getPadding().left;
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.setLayoutParams(layoutParams);
                }
                ArrayList o = boc.o(null);
                ArrayList n = boc.n();
                int childCount2 = linearLayout2.getChildCount();
                if (!TextUtils.isEmpty(a1Var2.m2)) {
                    linearLayout = linearLayout2;
                    a1Var2.T0(I, linearLayout, true, rmc.A0(rmc.F0(a1Var2.m2, null, null, false)), null);
                } else {
                    linearLayout = linearLayout2;
                }
                int size2 = o.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = o.get(i4);
                    i4++;
                    final tnc tncVar = (tnc) obj2;
                    if (!TextUtils.equals(tncVar.a, a1Var2.m2)) {
                        a1Var2.T0(I, linearLayout, false, tncVar.b, new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                tnc tncVar2 = tncVar;
                                a1 a1Var3 = a1Var2;
                                switch (b2) {
                                    case 0:
                                        a1Var3.V0();
                                        a1Var3.m2 = tncVar2.a;
                                        a1Var3.g1();
                                        return;
                                    default:
                                        a1Var3.V0();
                                        a1Var3.m2 = tncVar2.a;
                                        a1Var3.g1();
                                        return;
                                }
                            }
                        });
                    }
                }
                l8 l8Var = new l8(a1Var2.getContext(), a1Var2.K0);
                l8Var.setTag(2131296439, 1);
                linearLayout.addView(l8Var, zdf.o(-1, 8));
                int childCount3 = linearLayout.getChildCount();
                int size3 = n.size();
                int i5 = 0;
                while (i5 < size3) {
                    int i6 = i5 + 1;
                    final tnc tncVar2 = (tnc) n.get(i5);
                    boolean equals = TextUtils.equals(tncVar2.a, a1Var2.m2);
                    String str = tncVar2.b;
                    Runnable runnable = new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            tnc tncVar22 = tncVar2;
                            a1 a1Var3 = a1Var2;
                            switch (b2) {
                                case 0:
                                    a1Var3.V0();
                                    a1Var3.m2 = tncVar22.a;
                                    a1Var3.g1();
                                    return;
                                default:
                                    a1Var3.V0();
                                    a1Var3.m2 = tncVar22.a;
                                    a1Var3.g1();
                                    return;
                            }
                        }
                    };
                    LinearLayout linearLayout4 = linearLayout;
                    a1 a1Var3 = a1Var2;
                    y56 y56Var = I;
                    a1Var3.T0(y56Var, linearLayout4, equals, str, runnable);
                    linearLayout = linearLayout4;
                    I = y56Var;
                    size3 = size3;
                    a1Var2 = a1Var3;
                    i5 = i6;
                }
                editTextBoldCursor.addTextChangedListener(new z(imageView2, childCount2, childCount3, linearLayout, n, textView, scrollView));
                I.c0();
                return;
            case 6:
                a1Var.p2 = !a1Var.p2;
                a1Var.g1();
                if (view instanceof LinearLayout) {
                    LinearLayout linearLayout5 = (LinearLayout) view;
                    if (linearLayout5.getChildAt(0) instanceof ck2) {
                        ((ck2) linearLayout5.getChildAt(0)).a(a1Var.p2, true);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                if (!a1Var.W2) {
                    cm.g(a1Var.b1());
                    return;
                }
                return;
            case 8:
                if (qc.b(a1Var.a, a1Var.f2) != null) {
                    qc.e(a1Var.a, a1Var.f2, null);
                } else {
                    pc W0 = a1Var.W0();
                    if (W0 == null) {
                        cm.D3(4.0f, a1Var.R2, null);
                        return;
                    }
                    qc.e(a1Var.a, a1Var.f2, W0);
                }
                a1Var.n1();
                iy1 iy1Var = a1Var.S2;
                if (iy1Var != null) {
                    iy1Var.run();
                    return;
                }
                return;
            case 9:
                a1Var.dismiss();
                return;
            default:
                a1Var.h1(0, 0, true);
                a1Var.dismiss();
                return;
        }
    }
}
