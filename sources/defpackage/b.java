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
    public final b1 b;

    public b(b1 b1Var, byte b) {
        this.a = b;
        this.b = b1Var;
    }

    @Override
    public final void onClick(View view) {
        int i;
        int i2;
        LinearLayout linearLayout;
        byte b = this.a;
        b1 b1Var = this.b;
        switch (b) {
            case 0:
                b1Var.dismiss();
                return;
            case 1:
                xw3 xw3Var = b1Var.t2;
                bm.w1(xw3Var.d);
                b1Var.B2 = xw3Var.getText().toString();
                b1Var.p1();
                b1Var.o1(true);
                b1Var.g1();
                return;
            case 2:
                if (b1Var.b2 != null) {
                    TL_iv.RichMessage a1 = b1Var.a1();
                    if (a1 != null) {
                        b1Var.b2.a(a1);
                    }
                } else if (b1Var.a2 != null && b1Var.b1() != null) {
                    b1Var.a2.a(b1Var.b1());
                }
                b1Var.dismiss();
                return;
            case 3:
                b1Var.dismiss();
                return;
            case 4:
                b1Var.N2 = false;
                b1Var.N0();
                b1Var.M2.O(true);
                b1Var.y0();
                return;
            case 5:
                final b1 b1Var2 = this.b;
                q06 I = q06.I(b1Var2.c, b1Var2.H0, view);
                I.p0 = bm.M(450.0f);
                I.t = false;
                I.q0 = true;
                I.s = (short) 51;
                I.u = false;
                I.v = true;
                ScrollView scrollView = new ScrollView(b1Var2.getContext());
                scrollView.setVerticalScrollBarEnabled(false);
                LinearLayout linearLayout2 = new LinearLayout(b1Var2.getContext());
                linearLayout2.setOrientation(1);
                scrollView.addView(linearLayout2);
                int min = Math.min(bm.M(468.0f), bm.M(48.0f) + (bm.q.y / 2));
                I.i0 = true;
                int u0 = vxb.u0(vxb.y8, b1Var2.H0);
                int u02 = vxb.u0(vxb.z8, b1Var2.H0);
                LinearLayout linearLayout3 = new LinearLayout(b1Var2.getContext());
                linearLayout3.setOrientation(1);
                FrameLayout frameLayout = new FrameLayout(b1Var2.getContext());
                ImageView imageView = new ImageView(b1Var2.getContext());
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setImageResource(2131232364);
                int p1 = vxb.p1(0.45f, u0);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                imageView.setColorFilter(new PorterDuffColorFilter(p1, mode));
                frameLayout.addView(imageView, x2f.d(18, 18.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(b1Var2.getContext());
                editTextBoldCursor.setTextSize(1, 16.0f);
                editTextBoldCursor.setTextColor(u0);
                editTextBoldCursor.setHintText(fi6.M0(2131745476, null));
                editTextBoldCursor.setHintColor(vxb.p1(0.45f, u0));
                editTextBoldCursor.setCursorColor(vxb.u0(vxb.xi, b1Var2.H0));
                editTextBoldCursor.setCursorSize(bm.M(18.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setBackground(null);
                editTextBoldCursor.setPadding(0, 0, 0, 0);
                editTextBoldCursor.setSingleLine(true);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setInputType(524289);
                editTextBoldCursor.setImeOptions(268435459);
                editTextBoldCursor.setGravity(19);
                editTextBoldCursor.setOnEditorActionListener(new j(editTextBoldCursor, (byte) 0));
                frameLayout.addView(editTextBoldCursor, x2f.d(-1, -1.0f, 119, 42.0f, 0.0f, 40.0f, 0.0f));
                ImageView imageView2 = new ImageView(b1Var2.getContext());
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.setImageResource(2131231275);
                imageView2.setColorFilter(new PorterDuffColorFilter(vxb.p1(0.75f, u02), mode));
                imageView2.setBackground(vxb.c0(vxb.p1(0.12f, u0), 1, -1));
                imageView2.setContentDescription(fi6.M0(2131752058, null));
                imageView2.setVisibility(8);
                imageView2.setOnClickListener(new k(editTextBoldCursor, (byte) 0));
                frameLayout.addView(imageView2, x2f.d(36, 36.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
                linearLayout3.addView(frameLayout, x2f.o(-1, 48));
                View view2 = new View(b1Var2.getContext());
                view2.setBackgroundColor(vxb.p1(0.1f, u0));
                linearLayout3.addView(view2, new LinearLayout.LayoutParams(-1, Math.max(1, bm.M(0.66f))));
                linearLayout3.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
                TextView textView = new TextView(b1Var2.getContext());
                textView.setTextSize(1, 15.0f);
                textView.setTextColor(vxb.p1(0.5f, u0));
                textView.setGravity(17);
                textView.setText(fi6.M0(2131747813, null));
                textView.setVisibility(8);
                linearLayout2.addView(textView, x2f.o(-1, 96));
                I.r(linearLayout3, new LinearLayout.LayoutParams(bm.M(196.0f), min));
                I.p = new l(editTextBoldCursor, (byte) 0);
                I.o(false);
                a1 a1Var = new a1(b1Var2.getContext(), b1Var2.a, 1, true, b1Var2.H0);
                a1Var.setPadding(bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f));
                a1Var.setRoundRadius(12);
                String M0 = fi6.M0(2131754952, null);
                m mVar = new m(b1Var2, a1Var, (byte) 0);
                x0 x0Var = a1Var.c;
                int childCount = x0Var.getChildCount();
                z0 z0Var = new z0(a1Var.a, a1Var.b, a1Var.getContext());
                z0Var.c = a1Var.e;
                z0Var.updateColors();
                z0Var.a("❌", M0, null);
                z0Var.setOnClickListener(new w0(mVar, childCount, (byte) 1));
                if (x0Var.getOrientation() == 0) {
                    i = 0;
                } else {
                    i = -1;
                }
                if (x0Var.getOrientation() == 1) {
                    i2 = 0;
                } else {
                    i2 = -1;
                }
                x0Var.addView(z0Var, x2f.p(i, i2, 1.0f, 119));
                ArrayList arrayList = b1Var2.n2.b;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    a1Var.b((TL_aicompose.AiComposeTone) obj, new m(b1Var2, a1Var, (byte) 1));
                }
                TL_aicompose.AiComposeTone aiComposeTone = b1Var2.l2;
                if (aiComposeTone != null) {
                    a1Var.d(aiComposeTone, false);
                } else {
                    a1Var.c(0, false);
                }
                I.r(a1Var, new LinearLayout.LayoutParams(bm.M(84.0f), min));
                ViewParent parent = linearLayout3.getParent();
                while (parent != null && !(parent instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
                    parent = parent.getParent();
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) parent;
                ViewParent parent2 = a1Var.getParent();
                while (parent2 != null && !(parent2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
                    parent2 = parent2.getParent();
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) parent2;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null && actionBarPopupWindow$ActionBarPopupWindowLayout2 != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.leftMargin = (bm.M(8.0f) - actionBarPopupWindow$ActionBarPopupWindowLayout.getPadding().right) - actionBarPopupWindow$ActionBarPopupWindowLayout2.getPadding().left;
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.setLayoutParams(layoutParams);
                }
                ArrayList o = afc.o(null);
                ArrayList n = afc.n();
                int childCount2 = linearLayout2.getChildCount();
                if (!TextUtils.isEmpty(b1Var2.j2)) {
                    linearLayout = linearLayout2;
                    b1Var2.T0(I, linearLayout, true, qdc.A0(qdc.F0(b1Var2.j2, null, null, false)), null);
                } else {
                    linearLayout = linearLayout2;
                }
                int size2 = o.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = o.get(i4);
                    i4++;
                    final sec secVar = (sec) obj2;
                    if (!TextUtils.equals(secVar.a, b1Var2.j2)) {
                        b1Var2.T0(I, linearLayout, false, secVar.b, new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                sec secVar2 = secVar;
                                b1 b1Var3 = b1Var2;
                                switch (b2) {
                                    case 0:
                                        b1Var3.V0();
                                        b1Var3.j2 = secVar2.a;
                                        b1Var3.g1();
                                        return;
                                    default:
                                        b1Var3.V0();
                                        b1Var3.j2 = secVar2.a;
                                        b1Var3.g1();
                                        return;
                                }
                            }
                        });
                    }
                }
                l8 l8Var = new l8(b1Var2.getContext(), b1Var2.H0);
                l8Var.setTag(2131296439, 1);
                linearLayout.addView(l8Var, x2f.o(-1, 8));
                int childCount3 = linearLayout.getChildCount();
                int size3 = n.size();
                int i5 = 0;
                while (i5 < size3) {
                    int i6 = i5 + 1;
                    final sec secVar2 = (sec) n.get(i5);
                    boolean equals = TextUtils.equals(secVar2.a, b1Var2.j2);
                    String str = secVar2.b;
                    Runnable runnable = new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            sec secVar22 = secVar2;
                            b1 b1Var3 = b1Var2;
                            switch (b2) {
                                case 0:
                                    b1Var3.V0();
                                    b1Var3.j2 = secVar22.a;
                                    b1Var3.g1();
                                    return;
                                default:
                                    b1Var3.V0();
                                    b1Var3.j2 = secVar22.a;
                                    b1Var3.g1();
                                    return;
                            }
                        }
                    };
                    LinearLayout linearLayout4 = linearLayout;
                    b1 b1Var3 = b1Var2;
                    q06 q06Var = I;
                    b1Var3.T0(q06Var, linearLayout4, equals, str, runnable);
                    linearLayout = linearLayout4;
                    I = q06Var;
                    size3 = size3;
                    b1Var2 = b1Var3;
                    i5 = i6;
                }
                editTextBoldCursor.addTextChangedListener(new a0(imageView2, childCount2, childCount3, linearLayout, n, textView, scrollView));
                I.c0();
                return;
            case 6:
                b1Var.m2 = !b1Var.m2;
                b1Var.g1();
                if (view instanceof LinearLayout) {
                    LinearLayout linearLayout5 = (LinearLayout) view;
                    if (linearLayout5.getChildAt(0) instanceof yi2) {
                        ((yi2) linearLayout5.getChildAt(0)).a(b1Var.m2, true);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                if (!b1Var.T2) {
                    bm.g(b1Var.b1());
                    return;
                }
                return;
            case 8:
                if (qc.b(b1Var.a, b1Var.c2) != null) {
                    qc.e(b1Var.a, b1Var.c2, null);
                } else {
                    pc W0 = b1Var.W0();
                    if (W0 == null) {
                        bm.D3(4.0f, b1Var.O2, null);
                        return;
                    }
                    qc.e(b1Var.a, b1Var.c2, W0);
                }
                b1Var.n1();
                mx1 mx1Var = b1Var.P2;
                if (mx1Var != null) {
                    mx1Var.run();
                    return;
                }
                return;
            case 9:
                b1Var.dismiss();
                return;
            default:
                b1Var.h1(0, 0, true);
                b1Var.dismiss();
                return;
        }
    }
}
