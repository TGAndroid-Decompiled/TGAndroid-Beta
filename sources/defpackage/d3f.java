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
public abstract class d3f {
    public static void a(sy5 sy5Var, LinearLayout linearLayout, nvb nvbVar, String str, String str2, boolean z, HashSet hashSet, String str3, ns7 ns7Var) {
        int i = svb.E8;
        c8 c8Var = new c8(0, nvbVar, linearLayout.getContext(), false, false);
        c8Var.setPadding(ul.M(16.0f), 0, ul.M(15.0f), 0);
        c8Var.setText(str2);
        c8Var.getTextView().setTextSize(1, 16.0f);
        int i2 = svb.G6;
        c8Var.d(svb.w0(i2, nvbVar), svb.w0(i2, nvbVar));
        c8Var.setSelectorColor(svb.r1(0.12f, svb.w0(i, nvbVar)));
        cea ceaVar = new cea(str, str3, z, hashSet, c8Var, nvbVar);
        ceaVar.run();
        if (z) {
            c8Var.setOnClickListener(new qg(str, str3, hashSet, ceaVar, (byte) 13));
        } else {
            c8Var.setOnClickListener(new i93(sy5Var, TextUtils.equals(str, str3), ns7Var, str));
        }
        linearLayout.addView(c8Var, n0f.o(-1, -2));
    }

    public static void b(e eVar, View view, String str, HashSet hashSet, ns7 ns7Var, mkc mkcVar) {
        boolean z;
        int i;
        boolean z2;
        int width;
        Context context = eVar.getContext();
        if (context == null) {
            return;
        }
        nvb resourceProvider = eVar.getResourceProvider();
        if (hashSet != null) {
            z = true;
        } else {
            z = false;
        }
        sy5 K = sy5.K(eVar, view);
        K.u = false;
        K.v = true;
        K.C = ul.M(16.0f);
        if (z) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            view.getWindowVisibleDisplayFrame(rect);
            i = er8.D(6.0f, view.getHeight() + iArr[1], rect.bottom - ul.M(8.0f));
        } else {
            i = 0;
        }
        if (z && i >= ul.M(192.0f) + ul.M(48.0f) + 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            K.Y(5);
            int[] iArr2 = new int[2];
            view.getLocationOnScreen(iArr2);
            int min = Math.min(view.getRootView().getWidth() - ul.M(12.0f), Math.max(ul.M(220.0f) + ul.M(12.0f), view.getWidth() + iArr2[0]));
            if (z2) {
                K.n0 = true;
                K.d0(min - width, ul.M(6.0f) + view.getHeight());
            } else {
                K.l0 = true;
                K.d0(min - width, ul.M(8.0f) + (-ul.M(6.0f)));
            }
        } else {
            K.n0 = true;
            K.i = (byte) 3;
            int M = ul.M(1.0f);
            K.d0(-ul.M(16.0f), ul.M(6.0f) + view.getHeight() + M);
            K.G.set(-ul.M(2.0f), M, -ul.M(3.0f), M);
            K.Z(svb.b0(ul.M(10.0f), svb.w0(svb.d6, resourceProvider)));
        }
        K.t = !z;
        K.q0 = true;
        K.s = (short) 51;
        LinearLayout j = to9.j(context, 1);
        int w0 = svb.w0(svb.E8, resourceProvider);
        svb.w0(svb.F8, resourceProvider);
        K.i0 = true;
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageResource(2131232529);
        int r1 = svb.r1(0.6f, svb.w0(svb.G6, resourceProvider));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView.setColorFilter(r1, mode);
        frameLayout.addView(imageView, n0f.d(24, 24.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        boolean z3 = z;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setTextColor(w0);
        editTextBoldCursor.setHintText(fg6.M0(2131745509, null));
        editTextBoldCursor.setHintColor(svb.w0(svb.y6, resourceProvider));
        editTextBoldCursor.setCursorColor(svb.w0(svb.Di, resourceProvider));
        editTextBoldCursor.setCursorSize(ul.M(18.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setInputType(524289);
        editTextBoldCursor.setImeOptions(268435459);
        editTextBoldCursor.setGravity(19);
        editTextBoldCursor.setOnEditorActionListener(new j(editTextBoldCursor, (byte) 1));
        frameLayout.addView(editTextBoldCursor, n0f.d(-1, -1.0f, 119, 52.0f, 0.0f, 40.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131231990);
        imageView2.setColorFilter(r1, mode);
        imageView2.setBackground(svb.f0(svb.r1(0.12f, w0), 1, -1));
        imageView2.setContentDescription(fg6.M0(2131752057, null));
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new k(editTextBoldCursor, (byte) 1));
        frameLayout.addView(imageView2, n0f.d(32, 32.0f, 21, 0.0f, 0.0f, 8.0f, 0.0f));
        j.addView(frameLayout, n0f.o(-1, 48));
        View view2 = new View(context);
        view2.setBackgroundColor(svb.w0(svb.d7, resourceProvider));
        j.addView(view2, new LinearLayout.LayoutParams(-1, 1));
        xk3 xk3Var = new xk3(context, (byte) 4);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        xk3Var.addView(linearLayout);
        j.addView(xk3Var, n0f.l(1.0f, -1, 0));
        int i2 = i;
        cv6 cv6Var = new cv6(linearLayout, editTextBoldCursor, str, z3, hashSet, K, resourceProvider, ns7Var, (byte) 5);
        cv6Var.run();
        editTextBoldCursor.addTextChangedListener(new mo2(imageView2, cv6Var, xk3Var));
        K.p = new hg7(editTextBoldCursor, z3, mkcVar, hashSet, (byte) 4);
        int M2 = ul.M(384.0f);
        if (z2) {
            M2 = Math.min(M2, i2);
        } else if (!z3) {
            int[] iArr3 = new int[2];
            view.getLocationOnScreen(iArr3);
            Rect rect2 = new Rect();
            view.getWindowVisibleDisplayFrame(rect2);
            M2 = Math.max(ul.M(144.0f), Math.min(M2, (rect2.bottom - ul.M(8.0f)) - (ul.M(6.0f) + (ul.M(2.0f) + (view.getHeight() + iArr3[1])))));
        }
        K.r(j, new LinearLayout.LayoutParams(ul.M(220.0f), M2));
        K.c0();
        j.getViewTreeObserver().addOnGlobalLayoutListener(new as7(j, new int[]{Integer.MIN_VALUE, 0}, M2, Math.min(M2, ul.M(216.0f) + ul.M(48.0f) + 1), new ValueAnimator[1], new float[]{0.0f, M2}, K));
    }
}
