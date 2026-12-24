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
public abstract class e9f {
    public static void a(g16 g16Var, LinearLayout linearLayout, k0c k0cVar, String str, String str2, boolean z, HashSet hashSet, String str3, nv7 nv7Var) {
        int i = p0c.y8;
        c8 c8Var = new c8(0, k0cVar, linearLayout.getContext(), false, false);
        c8Var.setPadding(bm.M(16.0f), 0, bm.M(15.0f), 0);
        c8Var.setText(str2);
        c8Var.getTextView().setTextSize(1, 16.0f);
        int i2 = p0c.A6;
        c8Var.d(p0c.u0(i2, k0cVar), p0c.u0(i2, k0cVar));
        c8Var.setSelectorColor(p0c.p1(0.12f, p0c.u0(i, k0cVar)));
        kha khaVar = new kha(str, str3, z, hashSet, c8Var, k0cVar);
        khaVar.run();
        if (z) {
            c8Var.setOnClickListener(new wg(str, str3, hashSet, khaVar, (byte) 13));
        } else {
            c8Var.setOnClickListener(new u93(g16Var, TextUtils.equals(str, str3), nv7Var, str));
        }
        linearLayout.addView(c8Var, o6f.o(-1, -2));
    }

    public static void b(e eVar, View view, String str, HashSet hashSet, nv7 nv7Var, cqc cqcVar) {
        boolean z;
        int i;
        boolean z2;
        float f;
        int width;
        Context context = eVar.getContext();
        if (context == null) {
            return;
        }
        k0c resourceProvider = eVar.getResourceProvider();
        if (hashSet != null) {
            z = true;
        } else {
            z = false;
        }
        g16 K = g16.K(eVar, view);
        K.u = false;
        K.v = true;
        K.C = bm.M(16.0f);
        if (z) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            view.getWindowVisibleDisplayFrame(rect);
            i = vu8.C(6.0f, view.getHeight() + iArr[1], rect.bottom - bm.M(8.0f));
        } else {
            i = 0;
        }
        if (z && i >= bm.M(192.0f) + bm.M(48.0f) + 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            K.Y(5);
            int[] iArr2 = new int[2];
            view.getLocationOnScreen(iArr2);
            int min = Math.min(view.getRootView().getWidth() - bm.M(12.0f), Math.max(bm.M(220.0f) + bm.M(12.0f), view.getWidth() + iArr2[0]));
            if (z2) {
                K.n0 = true;
                K.d0(min - width, bm.M(6.0f) + view.getHeight());
            } else {
                K.l0 = true;
                K.d0(min - width, bm.M(8.0f) + (-bm.M(6.0f)));
            }
            f = 8.0f;
        } else {
            K.n0 = true;
            K.i = (byte) 3;
            int M = bm.M(1.0f);
            K.d0(-bm.M(16.0f), bm.M(6.0f) + view.getHeight() + M);
            f = 8.0f;
            K.G.set(-bm.M(2.0f), M, -bm.M(3.0f), M);
            K.Z(p0c.Z(bm.M(10.0f), p0c.u0(p0c.X5, resourceProvider)));
        }
        K.t = !z;
        K.q0 = true;
        K.s = (short) 51;
        LinearLayout i2 = nu9.i(context, 1);
        int u0 = p0c.u0(p0c.y8, resourceProvider);
        p0c.u0(p0c.z8, resourceProvider);
        K.i0 = true;
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageResource(2131232535);
        int p1 = p0c.p1(0.6f, p0c.u0(p0c.A6, resourceProvider));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView.setColorFilter(p1, mode);
        frameLayout.addView(imageView, o6f.d(24, 24.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        int i3 = i;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setTextColor(u0);
        editTextBoldCursor.setHintText(wi6.M0(2131745426, null));
        editTextBoldCursor.setHintColor(p0c.u0(p0c.s6, resourceProvider));
        editTextBoldCursor.setCursorColor(p0c.u0(p0c.xi, resourceProvider));
        editTextBoldCursor.setCursorSize(bm.M(18.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setInputType(524289);
        editTextBoldCursor.setImeOptions(268435459);
        editTextBoldCursor.setGravity(19);
        editTextBoldCursor.setOnEditorActionListener(new j(editTextBoldCursor, (byte) 1));
        frameLayout.addView(editTextBoldCursor, o6f.d(-1, -1.0f, 119, 52.0f, 0.0f, 40.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131231996);
        imageView2.setColorFilter(p1, mode);
        imageView2.setBackground(p0c.d0(p0c.p1(0.12f, u0), 1, -1));
        imageView2.setContentDescription(wi6.M0(2131752055, null));
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new k(editTextBoldCursor, (byte) 2));
        frameLayout.addView(imageView2, o6f.d(32, 32.0f, 21, 0.0f, 0.0f, 8.0f, 0.0f));
        i2.addView(frameLayout, o6f.o(-1, 48));
        View view2 = new View(context);
        view2.setBackgroundColor(p0c.u0(p0c.X6, resourceProvider));
        i2.addView(view2, new LinearLayout.LayoutParams(-1, 1));
        nl3 nl3Var = new nl3(context, (byte) 4);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        nl3Var.addView(linearLayout);
        i2.addView(nl3Var, o6f.l(1.0f, -1, 0));
        vx6 vx6Var = new vx6(linearLayout, editTextBoldCursor, str, z, hashSet, K, resourceProvider, nv7Var, (byte) 5);
        vx6Var.run();
        editTextBoldCursor.addTextChangedListener(new bp2(imageView2, vx6Var, nl3Var));
        K.p = new sj7(editTextBoldCursor, z, cqcVar, hashSet);
        int M2 = bm.M(384.0f);
        if (z2) {
            M2 = Math.min(M2, i3);
        } else if (!z) {
            int[] iArr3 = new int[2];
            view.getLocationOnScreen(iArr3);
            Rect rect2 = new Rect();
            view.getWindowVisibleDisplayFrame(rect2);
            M2 = Math.max(bm.M(144.0f), Math.min(M2, (rect2.bottom - bm.M(f)) - (bm.M(6.0f) + (bm.M(2.0f) + (view.getHeight() + iArr3[1])))));
        }
        K.r(i2, new LinearLayout.LayoutParams(bm.M(220.0f), M2));
        K.c0();
        i2.getViewTreeObserver().addOnGlobalLayoutListener(new av7(i2, new int[]{Integer.MIN_VALUE, 0}, M2, Math.min(M2, bm.M(216.0f) + bm.M(48.0f) + 1), new ValueAnimator[1], new float[]{0.0f, M2}, K));
    }
}
