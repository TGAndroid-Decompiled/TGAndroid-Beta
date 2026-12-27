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
public abstract class l2h {
    public static void a(y66 y66Var, LinearLayout linearLayout, krd krdVar, String str, String str2, boolean z, HashSet hashSet, String str3, s18 s18Var) {
        int i = ord.y8;
        c8 c8Var = new c8(0, krdVar, linearLayout.getContext(), false, false);
        c8Var.setPadding(an.M(16.0f), 0, an.M(15.0f), 0);
        c8Var.setText(str2);
        c8Var.getTextView().setTextSize(1, 16.0f);
        int i2 = ord.A6;
        c8Var.d(ord.u0(i2, krdVar), ord.u0(i2, krdVar));
        c8Var.setSelectorColor(ord.q1(0.12f, ord.u0(i, krdVar)));
        roa roaVar = new roa(str, str3, z, hashSet, c8Var, krdVar);
        roaVar.run();
        if (z) {
            c8Var.setOnClickListener(new wh(str, str3, hashSet, roaVar, (byte) 13));
        } else {
            c8Var.setOnClickListener(new bc3(y66Var, TextUtils.equals(str, str3), s18Var, str));
        }
        linearLayout.addView(c8Var, tzg.o(-1, -2));
    }

    public static void b(e eVar, View view, String str, HashSet hashSet, s18 s18Var, qhe qheVar) {
        boolean z;
        int i;
        boolean z2;
        float f;
        int width;
        Context context = eVar.getContext();
        if (context == null) {
            return;
        }
        krd resourceProvider = eVar.getResourceProvider();
        if (hashSet != null) {
            z = true;
        } else {
            z = false;
        }
        y66 K = y66.K(eVar, view);
        K.u = false;
        K.v = true;
        K.C = an.M(16.0f);
        if (z) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            view.getWindowVisibleDisplayFrame(rect);
            i = g19.C(6.0f, view.getHeight() + iArr[1], rect.bottom - an.M(8.0f));
        } else {
            i = 0;
        }
        if (z && i >= an.M(192.0f) + an.M(48.0f) + 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            K.Y(5);
            int[] iArr2 = new int[2];
            view.getLocationOnScreen(iArr2);
            int min = Math.min(view.getRootView().getWidth() - an.M(12.0f), Math.max(an.M(220.0f) + an.M(12.0f), view.getWidth() + iArr2[0]));
            if (z2) {
                K.n0 = true;
                K.d0(min - width, an.M(6.0f) + view.getHeight());
            } else {
                K.l0 = true;
                K.d0(min - width, an.M(8.0f) + (-an.M(6.0f)));
            }
            f = 8.0f;
        } else {
            K.n0 = true;
            K.i = (byte) 3;
            int M = an.M(1.0f);
            K.d0(-an.M(16.0f), an.M(6.0f) + view.getHeight() + M);
            f = 8.0f;
            K.G.set(-an.M(2.0f), M, -an.M(3.0f), M);
            K.Z(ord.Z(an.M(10.0f), ord.u0(ord.X5, resourceProvider)));
        }
        K.t = !z;
        K.q0 = true;
        K.s = (short) 51;
        LinearLayout j = de9.j(context, 1);
        int u0 = ord.u0(ord.y8, resourceProvider);
        ord.u0(ord.z8, resourceProvider);
        K.i0 = true;
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageResource(2131232536);
        int q1 = ord.q1(0.6f, ord.u0(ord.A6, resourceProvider));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView.setColorFilter(q1, mode);
        frameLayout.addView(imageView, tzg.d(24, 24.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        int i2 = i;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setTextColor(u0);
        editTextBoldCursor.setHintText(qo6.M0(2131745398, null));
        editTextBoldCursor.setHintColor(ord.u0(ord.s6, resourceProvider));
        editTextBoldCursor.setCursorColor(ord.u0(ord.xi, resourceProvider));
        editTextBoldCursor.setCursorSize(an.M(18.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setInputType(524289);
        editTextBoldCursor.setImeOptions(268435459);
        editTextBoldCursor.setGravity(19);
        editTextBoldCursor.setOnEditorActionListener(new i(editTextBoldCursor, (byte) 1));
        frameLayout.addView(editTextBoldCursor, tzg.d(-1, -1.0f, 119, 52.0f, 0.0f, 40.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131231997);
        imageView2.setColorFilter(q1, mode);
        imageView2.setBackground(ord.d0(ord.q1(0.12f, u0), 1, -1));
        imageView2.setContentDescription(qo6.M0(2131752022, null));
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new j(editTextBoldCursor, (byte) 2));
        frameLayout.addView(imageView2, tzg.d(32, 32.0f, 21, 0.0f, 0.0f, 8.0f, 0.0f));
        j.addView(frameLayout, tzg.o(-1, 48));
        View view2 = new View(context);
        view2.setBackgroundColor(ord.u0(ord.X6, resourceProvider));
        j.addView(view2, new LinearLayout.LayoutParams(-1, 1));
        zo3 zo3Var = new zo3(context, (byte) 4);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        zo3Var.addView(linearLayout);
        j.addView(zo3Var, tzg.l(1.0f, -1, 0));
        q37 q37Var = new q37(linearLayout, editTextBoldCursor, str, z, hashSet, K, resourceProvider, s18Var, (byte) 5);
        q37Var.run();
        editTextBoldCursor.addTextChangedListener(new cr2(imageView2, q37Var, zo3Var));
        K.p = new np7(editTextBoldCursor, z, qheVar, hashSet);
        int M2 = an.M(384.0f);
        if (z2) {
            M2 = Math.min(M2, i2);
        } else if (!z) {
            int[] iArr3 = new int[2];
            view.getLocationOnScreen(iArr3);
            Rect rect2 = new Rect();
            view.getWindowVisibleDisplayFrame(rect2);
            M2 = Math.max(an.M(144.0f), Math.min(M2, (rect2.bottom - an.M(f)) - (an.M(6.0f) + (an.M(2.0f) + (view.getHeight() + iArr3[1])))));
        }
        K.r(j, new LinearLayout.LayoutParams(an.M(220.0f), M2));
        K.c0();
        j.getViewTreeObserver().addOnGlobalLayoutListener(new g18(j, new int[]{Integer.MIN_VALUE, 0}, M2, Math.min(M2, an.M(216.0f) + an.M(48.0f) + 1), new ValueAnimator[1], new float[]{0.0f, M2}, K));
    }
}
