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
public abstract class b5i {
    public static void a(wx5 wx5Var, LinearLayout linearLayout, wue wueVar, String str, String str2, boolean z, HashSet hashSet, String str3, lr7 lr7Var) {
        int i = ave.y8;
        c8 c8Var = new c8(0, wueVar, linearLayout.getContext(), false, false);
        c8Var.setPadding(pm.M(16.0f), 0, pm.M(15.0f), 0);
        c8Var.setText(str2);
        c8Var.getTextView().setTextSize(1, 16.0f);
        int i2 = ave.A6;
        c8Var.d(ave.u0(i2, wueVar), ave.u0(i2, wueVar));
        c8Var.setSelectorColor(ave.q1(0.12f, ave.u0(i, wueVar)));
        oaa oaaVar = new oaa(str, str3, z, hashSet, c8Var, wueVar);
        oaaVar.run();
        if (z) {
            c8Var.setOnClickListener(new vh(str, str3, hashSet, oaaVar, (byte) 13));
        } else {
            c8Var.setOnClickListener(new q73(wx5Var, TextUtils.equals(str, str3), lr7Var, str));
        }
        linearLayout.addView(c8Var, g2i.o(-1, -2));
    }

    public static void b(e eVar, View view, String str, HashSet hashSet, lr7 lr7Var, yjf yjfVar) {
        boolean z;
        int i;
        boolean z2;
        float f;
        int width;
        Context context = eVar.getContext();
        if (context == null) {
            return;
        }
        wue resourceProvider = eVar.getResourceProvider();
        if (hashSet != null) {
            z = true;
        } else {
            z = false;
        }
        wx5 K = wx5.K(eVar, view);
        K.u = false;
        K.v = true;
        K.C = pm.M(16.0f);
        if (z) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            view.getWindowVisibleDisplayFrame(rect);
            i = qp8.C(6.0f, view.getHeight() + iArr[1], rect.bottom - pm.M(8.0f));
        } else {
            i = 0;
        }
        if (z && i >= pm.M(192.0f) + pm.M(48.0f) + 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            K.Y(5);
            int[] iArr2 = new int[2];
            view.getLocationOnScreen(iArr2);
            int min = Math.min(view.getRootView().getWidth() - pm.M(12.0f), Math.max(pm.M(220.0f) + pm.M(12.0f), view.getWidth() + iArr2[0]));
            if (z2) {
                K.n0 = true;
                K.d0(min - width, pm.M(6.0f) + view.getHeight());
            } else {
                K.l0 = true;
                K.d0(min - width, pm.M(8.0f) + (-pm.M(6.0f)));
            }
            f = 8.0f;
        } else {
            K.n0 = true;
            K.i = (byte) 3;
            int M = pm.M(1.0f);
            K.d0(-pm.M(16.0f), pm.M(6.0f) + view.getHeight() + M);
            f = 8.0f;
            K.G.set(-pm.M(2.0f), M, -pm.M(3.0f), M);
            K.Z(ave.Z(pm.M(10.0f), ave.u0(ave.X5, resourceProvider)));
        }
        K.t = !z;
        K.q0 = true;
        K.s = (short) 51;
        LinearLayout j = dd8.j(context, 1);
        int u0 = ave.u0(ave.y8, resourceProvider);
        ave.u0(ave.z8, resourceProvider);
        K.i0 = true;
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageResource(2131232536);
        int q1 = ave.q1(0.6f, ave.u0(ave.A6, resourceProvider));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView.setColorFilter(q1, mode);
        frameLayout.addView(imageView, g2i.d(24, 24.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        int i2 = i;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setTextColor(u0);
        editTextBoldCursor.setHintText(rf6.M0(2131745365, null));
        editTextBoldCursor.setHintColor(ave.u0(ave.s6, resourceProvider));
        editTextBoldCursor.setCursorColor(ave.u0(ave.xi, resourceProvider));
        editTextBoldCursor.setCursorSize(pm.M(18.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setInputType(524289);
        editTextBoldCursor.setImeOptions(268435459);
        editTextBoldCursor.setGravity(19);
        editTextBoldCursor.setOnEditorActionListener(new i(editTextBoldCursor, (byte) 1));
        frameLayout.addView(editTextBoldCursor, g2i.d(-1, -1.0f, 119, 52.0f, 0.0f, 40.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131231997);
        imageView2.setColorFilter(q1, mode);
        imageView2.setBackground(ave.d0(ave.q1(0.12f, u0), 1, -1));
        imageView2.setContentDescription(rf6.M0(2131752022, null));
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new j(editTextBoldCursor, (byte) 2));
        frameLayout.addView(imageView2, g2i.d(32, 32.0f, 21, 0.0f, 0.0f, 8.0f, 0.0f));
        j.addView(frameLayout, g2i.o(-1, 48));
        View view2 = new View(context);
        view2.setBackgroundColor(ave.u0(ave.X6, resourceProvider));
        j.addView(view2, new LinearLayout.LayoutParams(-1, 1));
        mk3 mk3Var = new mk3(context, (byte) 4);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        mk3Var.addView(linearLayout);
        j.addView(mk3Var, g2i.l(1.0f, -1, 0));
        eu6 eu6Var = new eu6(linearLayout, editTextBoldCursor, str, z, hashSet, K, resourceProvider, lr7Var, (byte) 5);
        eu6Var.run();
        editTextBoldCursor.addTextChangedListener(new an2(imageView2, eu6Var, mk3Var));
        K.p = new jf7(editTextBoldCursor, z, yjfVar, hashSet);
        int M2 = pm.M(384.0f);
        if (z2) {
            M2 = Math.min(M2, i2);
        } else if (!z) {
            int[] iArr3 = new int[2];
            view.getLocationOnScreen(iArr3);
            Rect rect2 = new Rect();
            view.getWindowVisibleDisplayFrame(rect2);
            M2 = Math.max(pm.M(144.0f), Math.min(M2, (rect2.bottom - pm.M(f)) - (pm.M(6.0f) + (pm.M(2.0f) + (view.getHeight() + iArr3[1])))));
        }
        K.r(j, new LinearLayout.LayoutParams(pm.M(220.0f), M2));
        K.c0();
        j.getViewTreeObserver().addOnGlobalLayoutListener(new yq7(j, new int[]{Integer.MIN_VALUE, 0}, M2, Math.min(M2, pm.M(216.0f) + pm.M(48.0f) + 1), new ValueAnimator[1], new float[]{0.0f, M2}, K));
    }
}
