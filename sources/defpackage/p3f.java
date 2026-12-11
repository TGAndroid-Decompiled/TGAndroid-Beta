package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public abstract class p3f {
    public static void a(uz5 uz5Var, LinearLayout linearLayout, ewb ewbVar, String str, String str2, boolean z, HashSet hashSet, String str3, ht7 ht7Var) {
        int i = jwb.E8;
        c8 c8Var = new c8(0, ewbVar, linearLayout.getContext(), false, false);
        c8Var.setPadding(am.M(16.0f), 0, am.M(15.0f), 0);
        c8Var.setText(str2);
        c8Var.getTextView().setTextSize(1, 16.0f);
        int i2 = jwb.G6;
        c8Var.d(jwb.w0(i2, ewbVar), jwb.w0(i2, ewbVar));
        c8Var.setSelectorColor(jwb.r1(0.12f, jwb.w0(i, ewbVar)));
        pea peaVar = new pea(str, str3, z, hashSet, c8Var, ewbVar);
        peaVar.run();
        if (z) {
            c8Var.setOnClickListener(new vg(str, str3, hashSet, peaVar, (byte) 13));
        } else {
            c8Var.setOnClickListener(new l93(uz5Var, TextUtils.equals(str, str3), ht7Var, str));
        }
        linearLayout.addView(c8Var, b1f.o(-1, -2));
    }

    public static void b(e eVar, View view, String str, HashSet hashSet, ht7 ht7Var, xkc xkcVar) {
        boolean z;
        int i;
        boolean z2;
        float f;
        int width;
        Context context = eVar.getContext();
        if (context == null) {
            return;
        }
        ewb resourceProvider = eVar.getResourceProvider();
        if (hashSet != null) {
            z = true;
        } else {
            z = false;
        }
        uz5 K = uz5.K(eVar, view);
        K.u = false;
        K.v = true;
        K.C = am.M(16.0f);
        if (z) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            view.getWindowVisibleDisplayFrame(rect);
            i = zr8.D(6.0f, view.getHeight() + iArr[1], rect.bottom - am.M(8.0f));
        } else {
            i = 0;
        }
        if (z && i >= am.M(192.0f) + am.M(48.0f) + 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            K.Y(5);
            int[] iArr2 = new int[2];
            view.getLocationOnScreen(iArr2);
            int min = Math.min(view.getRootView().getWidth() - am.M(12.0f), Math.max(am.M(220.0f) + am.M(12.0f), view.getWidth() + iArr2[0]));
            if (z2) {
                K.n0 = true;
                K.d0(min - width, am.M(6.0f) + view.getHeight());
            } else {
                K.l0 = true;
                K.d0(min - width, am.M(8.0f) + (-am.M(6.0f)));
            }
            f = 8.0f;
        } else {
            K.n0 = true;
            K.i = (byte) 3;
            int M = am.M(1.0f);
            K.d0(-am.M(16.0f), am.M(6.0f) + view.getHeight() + M);
            f = 8.0f;
            K.G.set(-am.M(2.0f), M, -am.M(3.0f), M);
            K.Z(jwb.b0(am.M(10.0f), jwb.w0(jwb.d6, resourceProvider)));
        }
        K.t = !z;
        K.q0 = true;
        K.s = (short) 51;
        LinearLayout j = gp9.j(context, 1);
        int w0 = jwb.w0(jwb.E8, resourceProvider);
        jwb.w0(jwb.F8, resourceProvider);
        K.i0 = true;
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageResource(2131232531);
        int r1 = jwb.r1(0.6f, jwb.w0(jwb.G6, resourceProvider));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView.setColorFilter(r1, mode);
        frameLayout.addView(imageView, b1f.d(24, 24.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        int i2 = i;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setTextColor(w0);
        editTextBoldCursor.setHintText(jh6.M0(2131745492, null));
        editTextBoldCursor.setHintColor(jwb.w0(jwb.y6, resourceProvider));
        editTextBoldCursor.setCursorColor(jwb.w0(jwb.Di, resourceProvider));
        editTextBoldCursor.setCursorSize(am.M(18.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setInputType(524289);
        editTextBoldCursor.setImeOptions(268435459);
        editTextBoldCursor.setGravity(19);
        editTextBoldCursor.setOnEditorActionListener(new j(editTextBoldCursor, (byte) 1));
        frameLayout.addView(editTextBoldCursor, b1f.d(-1, -1.0f, 119, 52.0f, 0.0f, 40.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131231992);
        imageView2.setColorFilter(r1, mode);
        imageView2.setBackground(jwb.f0(jwb.r1(0.12f, w0), 1, -1));
        imageView2.setContentDescription(jh6.M0(2131752058, null));
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new k(editTextBoldCursor, (byte) 2));
        frameLayout.addView(imageView2, b1f.d(32, 32.0f, 21, 0.0f, 0.0f, 8.0f, 0.0f));
        j.addView(frameLayout, b1f.o(-1, 48));
        View view2 = new View(context);
        view2.setBackgroundColor(jwb.w0(jwb.d7, resourceProvider));
        j.addView(view2, new LinearLayout.LayoutParams(-1, 1));
        al3 al3Var = new al3(context, (byte) 4);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        al3Var.addView(linearLayout);
        j.addView(al3Var, b1f.l(1.0f, -1, 0));
        vv6 vv6Var = new vv6(linearLayout, editTextBoldCursor, str, z, hashSet, K, resourceProvider, ht7Var, (byte) 5);
        vv6Var.run();
        editTextBoldCursor.addTextChangedListener(new ro2(imageView2, vv6Var, al3Var));
        K.p = new nh7(editTextBoldCursor, z, xkcVar, hashSet);
        int M2 = am.M(384.0f);
        if (z2) {
            M2 = Math.min(M2, i2);
        } else if (!z) {
            int[] iArr3 = new int[2];
            view.getLocationOnScreen(iArr3);
            Rect rect2 = new Rect();
            view.getWindowVisibleDisplayFrame(rect2);
            M2 = Math.max(am.M(144.0f), Math.min(M2, (rect2.bottom - am.M(f)) - (am.M(6.0f) + (am.M(2.0f) + (view.getHeight() + iArr3[1])))));
        }
        K.r(j, new LinearLayout.LayoutParams(am.M(220.0f), M2));
        K.c0();
        j.getViewTreeObserver().addOnGlobalLayoutListener(new us7(j, new int[]{Integer.MIN_VALUE, 0}, M2, Math.min(M2, am.M(216.0f) + am.M(48.0f) + 1), new ValueAnimator[1], new float[]{0.0f, M2}, K));
    }
}
