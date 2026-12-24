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
public abstract class ejf {
    public static void a(g76 g76Var, LinearLayout linearLayout, h8c h8cVar, String str, String str2, boolean z, HashSet hashSet, String str3, x18 x18Var) {
        int i = l8c.y8;
        c8 c8Var = new c8(0, h8cVar, linearLayout.getContext(), false, false);
        c8Var.setPadding(cn.M(16.0f), 0, cn.M(15.0f), 0);
        c8Var.setText(str2);
        c8Var.getTextView().setTextSize(1, 16.0f);
        int i2 = l8c.A6;
        c8Var.d(l8c.u0(i2, h8cVar), l8c.u0(i2, h8cVar));
        c8Var.setSelectorColor(l8c.q1(0.12f, l8c.u0(i, h8cVar)));
        zoa zoaVar = new zoa(str, str3, z, hashSet, c8Var, h8cVar);
        zoaVar.run();
        if (z) {
            c8Var.setOnClickListener(new xh(str, str3, hashSet, zoaVar, (byte) 13));
        } else {
            c8Var.setOnClickListener(new jc3(g76Var, TextUtils.equals(str, str3), x18Var, str));
        }
        linearLayout.addView(c8Var, mgf.o(-1, -2));
    }

    public static void b(e eVar, View view, String str, HashSet hashSet, x18 x18Var, kyc kycVar) {
        boolean z;
        int i;
        boolean z2;
        float f;
        int width;
        Context context = eVar.getContext();
        if (context == null) {
            return;
        }
        h8c resourceProvider = eVar.getResourceProvider();
        if (hashSet != null) {
            z = true;
        } else {
            z = false;
        }
        g76 K = g76.K(eVar, view);
        K.u = false;
        K.v = true;
        K.C = cn.M(16.0f);
        if (z) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            view.getWindowVisibleDisplayFrame(rect);
            i = j19.C(6.0f, view.getHeight() + iArr[1], rect.bottom - cn.M(8.0f));
        } else {
            i = 0;
        }
        if (z && i >= cn.M(192.0f) + cn.M(48.0f) + 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            K.Y(5);
            int[] iArr2 = new int[2];
            view.getLocationOnScreen(iArr2);
            int min = Math.min(view.getRootView().getWidth() - cn.M(12.0f), Math.max(cn.M(220.0f) + cn.M(12.0f), view.getWidth() + iArr2[0]));
            if (z2) {
                K.n0 = true;
                K.d0(min - width, cn.M(6.0f) + view.getHeight());
            } else {
                K.l0 = true;
                K.d0(min - width, cn.M(8.0f) + (-cn.M(6.0f)));
            }
            f = 8.0f;
        } else {
            K.n0 = true;
            K.i = (byte) 3;
            int M = cn.M(1.0f);
            K.d0(-cn.M(16.0f), cn.M(6.0f) + view.getHeight() + M);
            f = 8.0f;
            K.G.set(-cn.M(2.0f), M, -cn.M(3.0f), M);
            K.Z(l8c.Z(cn.M(10.0f), l8c.u0(l8c.X5, resourceProvider)));
        }
        K.t = !z;
        K.q0 = true;
        K.s = (short) 51;
        LinearLayout j = dg9.j(context, 1);
        int u0 = l8c.u0(l8c.y8, resourceProvider);
        l8c.u0(l8c.z8, resourceProvider);
        K.i0 = true;
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageResource(2131232536);
        int q1 = l8c.q1(0.6f, l8c.u0(l8c.A6, resourceProvider));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView.setColorFilter(q1, mode);
        frameLayout.addView(imageView, mgf.d(24, 24.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        int i2 = i;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setTextColor(u0);
        editTextBoldCursor.setHintText(xo6.M0(2131745395, null));
        editTextBoldCursor.setHintColor(l8c.u0(l8c.s6, resourceProvider));
        editTextBoldCursor.setCursorColor(l8c.u0(l8c.xi, resourceProvider));
        editTextBoldCursor.setCursorSize(cn.M(18.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setInputType(524289);
        editTextBoldCursor.setImeOptions(268435459);
        editTextBoldCursor.setGravity(19);
        editTextBoldCursor.setOnEditorActionListener(new i(editTextBoldCursor, (byte) 1));
        frameLayout.addView(editTextBoldCursor, mgf.d(-1, -1.0f, 119, 52.0f, 0.0f, 40.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131231997);
        imageView2.setColorFilter(q1, mode);
        imageView2.setBackground(l8c.d0(l8c.q1(0.12f, u0), 1, -1));
        imageView2.setContentDescription(xo6.M0(2131752022, null));
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new j(editTextBoldCursor, (byte) 2));
        frameLayout.addView(imageView2, mgf.d(32, 32.0f, 21, 0.0f, 0.0f, 8.0f, 0.0f));
        j.addView(frameLayout, mgf.o(-1, 48));
        View view2 = new View(context);
        view2.setBackgroundColor(l8c.u0(l8c.X6, resourceProvider));
        j.addView(view2, new LinearLayout.LayoutParams(-1, 1));
        gp3 gp3Var = new gp3(context, (byte) 4);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        gp3Var.addView(linearLayout);
        j.addView(gp3Var, mgf.l(1.0f, -1, 0));
        x37 x37Var = new x37(linearLayout, editTextBoldCursor, str, z, hashSet, K, resourceProvider, x18Var, (byte) 5);
        x37Var.run();
        editTextBoldCursor.addTextChangedListener(new kr2(imageView2, x37Var, gp3Var));
        K.p = new sp7(editTextBoldCursor, z, kycVar, hashSet);
        int M2 = cn.M(384.0f);
        if (z2) {
            M2 = Math.min(M2, i2);
        } else if (!z) {
            int[] iArr3 = new int[2];
            view.getLocationOnScreen(iArr3);
            Rect rect2 = new Rect();
            view.getWindowVisibleDisplayFrame(rect2);
            M2 = Math.max(cn.M(144.0f), Math.min(M2, (rect2.bottom - cn.M(f)) - (cn.M(6.0f) + (cn.M(2.0f) + (view.getHeight() + iArr3[1])))));
        }
        K.r(j, new LinearLayout.LayoutParams(cn.M(220.0f), M2));
        K.c0();
        j.getViewTreeObserver().addOnGlobalLayoutListener(new k18(j, new int[]{Integer.MIN_VALUE, 0}, M2, Math.min(M2, cn.M(216.0f) + cn.M(48.0f) + 1), new ValueAnimator[1], new float[]{0.0f, M2}, K));
    }
}
