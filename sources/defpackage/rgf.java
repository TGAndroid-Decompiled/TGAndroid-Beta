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
public abstract class rgf {
    public static void a(y56 y56Var, LinearLayout linearLayout, f6c f6cVar, String str, String str2, boolean z, HashSet hashSet, String str3, k08 k08Var) {
        int i = j6c.y8;
        c8 c8Var = new c8(0, f6cVar, linearLayout.getContext(), false, false);
        c8Var.setPadding(cm.M(16.0f), 0, cm.M(15.0f), 0);
        c8Var.setText(str2);
        c8Var.getTextView().setTextSize(1, 16.0f);
        int i2 = j6c.A6;
        c8Var.d(j6c.u0(i2, f6cVar), j6c.u0(i2, f6cVar));
        c8Var.setSelectorColor(j6c.p1(0.12f, j6c.u0(i, f6cVar)));
        una unaVar = new una(str, str3, z, hashSet, c8Var, f6cVar);
        unaVar.run();
        if (z) {
            c8Var.setOnClickListener(new xg(str, str3, hashSet, unaVar, (byte) 13));
        } else {
            c8Var.setOnClickListener(new fb3(y56Var, TextUtils.equals(str, str3), k08Var, str));
        }
        linearLayout.addView(c8Var, zdf.o(-1, -2));
    }

    public static void b(e eVar, View view, String str, HashSet hashSet, k08 k08Var, yvc yvcVar) {
        boolean z;
        int i;
        boolean z2;
        float f;
        int width;
        Context context = eVar.getContext();
        if (context == null) {
            return;
        }
        f6c resourceProvider = eVar.getResourceProvider();
        if (hashSet != null) {
            z = true;
        } else {
            z = false;
        }
        y56 K = y56.K(eVar, view);
        K.u = false;
        K.v = true;
        K.C = cm.M(16.0f);
        if (z) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            view.getWindowVisibleDisplayFrame(rect);
            i = wz8.C(6.0f, view.getHeight() + iArr[1], rect.bottom - cm.M(8.0f));
        } else {
            i = 0;
        }
        if (z && i >= cm.M(192.0f) + cm.M(48.0f) + 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            K.Y(5);
            int[] iArr2 = new int[2];
            view.getLocationOnScreen(iArr2);
            int min = Math.min(view.getRootView().getWidth() - cm.M(12.0f), Math.max(cm.M(220.0f) + cm.M(12.0f), view.getWidth() + iArr2[0]));
            if (z2) {
                K.n0 = true;
                K.d0(min - width, cm.M(6.0f) + view.getHeight());
            } else {
                K.l0 = true;
                K.d0(min - width, cm.M(8.0f) + (-cm.M(6.0f)));
            }
            f = 8.0f;
        } else {
            K.n0 = true;
            K.i = (byte) 3;
            int M = cm.M(1.0f);
            K.d0(-cm.M(16.0f), cm.M(6.0f) + view.getHeight() + M);
            f = 8.0f;
            K.G.set(-cm.M(2.0f), M, -cm.M(3.0f), M);
            K.Z(j6c.Y(cm.M(10.0f), j6c.u0(j6c.X5, resourceProvider)));
        }
        K.t = !z;
        K.q0 = true;
        K.s = (short) 51;
        LinearLayout k = le9.k(context, 1);
        int u0 = j6c.u0(j6c.y8, resourceProvider);
        j6c.u0(j6c.z8, resourceProvider);
        K.i0 = true;
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageResource(2131232535);
        int p1 = j6c.p1(0.6f, j6c.u0(j6c.A6, resourceProvider));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView.setColorFilter(p1, mode);
        frameLayout.addView(imageView, zdf.d(24, 24.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        int i2 = i;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setTextColor(u0);
        editTextBoldCursor.setHintText(on6.M0(2131745440, null));
        editTextBoldCursor.setHintColor(j6c.u0(j6c.s6, resourceProvider));
        editTextBoldCursor.setCursorColor(j6c.u0(j6c.xi, resourceProvider));
        editTextBoldCursor.setCursorSize(cm.M(18.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setInputType(524289);
        editTextBoldCursor.setImeOptions(268435459);
        editTextBoldCursor.setGravity(19);
        editTextBoldCursor.setOnEditorActionListener(new i(editTextBoldCursor, (byte) 1));
        frameLayout.addView(editTextBoldCursor, zdf.d(-1, -1.0f, 119, 52.0f, 0.0f, 40.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131231996);
        imageView2.setColorFilter(p1, mode);
        imageView2.setBackground(j6c.c0(j6c.p1(0.12f, u0), 1, -1));
        imageView2.setContentDescription(on6.M0(2131752058, null));
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new j(editTextBoldCursor, (byte) 2));
        frameLayout.addView(imageView2, zdf.d(32, 32.0f, 21, 0.0f, 0.0f, 8.0f, 0.0f));
        k.addView(frameLayout, zdf.o(-1, 48));
        View view2 = new View(context);
        view2.setBackgroundColor(j6c.u0(j6c.X6, resourceProvider));
        k.addView(view2, new LinearLayout.LayoutParams(-1, 1));
        bo3 bo3Var = new bo3(context, (byte) 4);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        bo3Var.addView(linearLayout);
        k.addView(bo3Var, zdf.l(1.0f, -1, 0));
        o27 o27Var = new o27(linearLayout, editTextBoldCursor, str, z, hashSet, K, resourceProvider, k08Var, (byte) 5);
        o27Var.run();
        editTextBoldCursor.addTextChangedListener(new hq2(imageView2, o27Var, bo3Var));
        K.p = new ho7(editTextBoldCursor, z, yvcVar, hashSet);
        int M2 = cm.M(384.0f);
        if (z2) {
            M2 = Math.min(M2, i2);
        } else if (!z) {
            int[] iArr3 = new int[2];
            view.getLocationOnScreen(iArr3);
            Rect rect2 = new Rect();
            view.getWindowVisibleDisplayFrame(rect2);
            M2 = Math.max(cm.M(144.0f), Math.min(M2, (rect2.bottom - cm.M(f)) - (cm.M(6.0f) + (cm.M(2.0f) + (view.getHeight() + iArr3[1])))));
        }
        K.r(k, new LinearLayout.LayoutParams(cm.M(220.0f), M2));
        K.c0();
        k.getViewTreeObserver().addOnGlobalLayoutListener(new xz7(k, new int[]{Integer.MIN_VALUE, 0}, M2, Math.min(M2, cm.M(216.0f) + cm.M(48.0f) + 1), new ValueAnimator[1], new float[]{0.0f, M2}, K));
    }
}
