package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class p87 extends Dialog {
    public final o87 H;
    public final q87 I;
    public final int a;
    public final int b;
    public final Drawable c;
    public final TextView d;
    public final TextView e;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public final j39 h;
    public final m87 n;
    public myb r;
    public ValueAnimator s;
    public cg0 w;
    public BitmapDrawable x;
    public float y;

    public p87(q87 q87Var, Activity activity, ch9 ch9Var, ule uleVar, boolean z) {
        super(activity, 2131755353);
        int i;
        this.I = q87Var;
        Drawable mutate = getContext().getResources().getDrawable(2131232596).mutate();
        this.c = mutate;
        TextView textView = new TextView(getContext());
        this.d = textView;
        TextView textView2 = new TextView(getContext());
        this.e = textView2;
        o87 o87Var = new o87(this, getContext());
        this.H = o87Var;
        setCancelable(true);
        o87Var.setVisibility(4);
        int i2 = yle.A8;
        e eVar = q87Var.g;
        yle.u0(i2, eVar.getResourceProvider());
        ane.x(o87Var, mutate, i2, eVar.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        mutate.setCallback(o87Var);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        this.a = rect.top;
        this.b = rect.left;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, uleVar);
        this.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        ane.h(i2, eVar.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        o87Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout);
        ?? td0Var = new td0(getContext());
        this.n = td0Var;
        j39 j39Var = new j39(activity, eVar.getActionBar(), ch9Var, td0Var);
        this.h = j39Var;
        j39Var.setCreateThumbFromParent(true);
        o87Var.addView(j39Var);
        td0Var.setProfileGalleryView(j39Var);
        o87Var.addView(td0Var);
        textView.setMaxLines(1);
        ane.X(textView, yle.A6, eVar.getResourceProvider());
        textView.setTextSize(16.0f);
        textView.setTypeface(nm.o());
        o87Var.addView(textView);
        ane.X(textView2, yle.s6, eVar.getResourceProvider());
        textView2.setTextSize(14.0f);
        o87Var.addView(textView2);
        a8 a8Var = new a8(0, uleVar, activity, true, false);
        int i3 = yle.y8;
        int i4 = yle.z8;
        a8Var.c(i3, i4);
        int i5 = yle.C5;
        a8Var.i(1.0f, i5);
        if (z) {
            i = 2131754371;
        } else {
            i = 2131754366;
        }
        a8Var.k(fj6.M0(i, null), 2131232355, null);
        a8Var.setOnClickListener(new View.OnClickListener(this) {
            public final p87 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                p87 p87Var = this.b;
                switch (b) {
                    case 0:
                        q87 q87Var2 = p87Var.I;
                        myb mybVar = p87Var.r;
                        if (mybVar != null) {
                            q87Var2.d(mybVar, true);
                        }
                        q87Var2.s.e(false);
                        q87Var2.r = null;
                        return;
                    case 1:
                        p87Var.d();
                        return;
                    default:
                        q87 q87Var3 = p87Var.I;
                        myb mybVar2 = p87Var.r;
                        if (mybVar2 != null) {
                            q87Var3.d(mybVar2, false);
                        }
                        q87Var3.s.e(false);
                        q87Var3.r = null;
                        return;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
        a8 a8Var2 = new a8(0, uleVar, activity, false, false);
        a8Var2.c(i3, i4);
        a8Var2.i(1.0f, i5);
        a8Var2.k(fj6.M0(2131745124, null), 2131232270, null);
        a8Var2.setOnClickListener(new View.OnClickListener(this) {
            public final p87 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                p87 p87Var = this.b;
                switch (b) {
                    case 0:
                        q87 q87Var2 = p87Var.I;
                        myb mybVar = p87Var.r;
                        if (mybVar != null) {
                            q87Var2.d(mybVar, true);
                        }
                        q87Var2.s.e(false);
                        q87Var2.r = null;
                        return;
                    case 1:
                        p87Var.d();
                        return;
                    default:
                        q87 q87Var3 = p87Var.I;
                        myb mybVar2 = p87Var.r;
                        if (mybVar2 != null) {
                            q87Var3.d(mybVar2, false);
                        }
                        q87Var3.s.e(false);
                        q87Var3.r = null;
                        return;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
        a8 a8Var3 = new a8(0, uleVar, activity, false, true);
        a8Var3.c(yle.k7, yle.j7);
        a8Var3.i(1.0f, i5);
        a8Var3.k(fj6.M0(2131751291, null), 2131232343, null);
        a8Var3.setOnClickListener(new View.OnClickListener(this) {
            public final p87 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                p87 p87Var = this.b;
                switch (b) {
                    case 0:
                        q87 q87Var2 = p87Var.I;
                        myb mybVar = p87Var.r;
                        if (mybVar != null) {
                            q87Var2.d(mybVar, true);
                        }
                        q87Var2.s.e(false);
                        q87Var2.r = null;
                        return;
                    case 1:
                        p87Var.d();
                        return;
                    default:
                        q87 q87Var3 = p87Var.I;
                        myb mybVar2 = p87Var.r;
                        if (mybVar2 != null) {
                            q87Var3.d(mybVar2, false);
                        }
                        q87Var3.s.e(false);
                        q87Var3.r = null;
                        return;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var3);
    }

    public final int c() {
        int measuredHeight = this.d.getMeasuredHeight() + nm.M(12.0f) + this.h.getMeasuredHeight();
        TextView textView = this.e;
        if (textView.getVisibility() != 8) {
            measuredHeight += textView.getMeasuredHeight() + nm.M(4.0f);
        }
        return this.f.getMeasuredHeight() + nm.M(12.0f) + measuredHeight;
    }

    public final void d() {
        q87 q87Var = this.I;
        e eVar = q87Var.g;
        if (this.r != null) {
            q87Var.b = true;
            super.dismiss();
            eVar.dismissCurrentDialog();
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.r.user_id);
            eVar.presentFragment(new yv1(bundle));
        }
    }

    @Override
    public final void dismiss() {
        e(false);
    }

    public final void e(boolean z) {
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int[] iArr = new int[2];
        this.w.getLocationOnScreen(iArr);
        float f = 1.0f;
        j39 j39Var = this.h;
        float width = (this.w.getWidth() * 1.0f) / j39Var.getMeasuredWidth();
        float width2 = (this.w.getWidth() / 2.0f) / width;
        float f2 = 1.0f - width;
        float left = iArr[0] - (j39Var.getLeft() + ((int) ((j39Var.getMeasuredWidth() * f2) / 2.0f)));
        float top = iArr[1] - (j39Var.getTop() + ((int) ((c() * f2) / 2.0f)));
        int i = (-this.f.getTop()) / 2;
        float f3 = 0.0f;
        if (!z) {
            f3 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
        this.s = ofFloat;
        ofFloat.addUpdateListener(new k87(this, width, left, top, width2, i, (byte) 0));
        this.s.addListener(new n87(this, z, width, (byte) 0));
        this.s.setDuration(220L);
        this.s.setInterpolator(i63.f);
        this.s.start();
    }

    public final void f() {
        int i;
        BitmapDrawable bitmapDrawable = this.x;
        if (bitmapDrawable != null) {
            i = bitmapDrawable.getAlpha();
        } else {
            i = 255;
        }
        Resources resources = getContext().getResources();
        o87 o87Var = this.H;
        int measuredWidth = (int) (o87Var.getMeasuredWidth() / 6.0f);
        int measuredHeight = (int) (o87Var.getMeasuredHeight() / 6.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.16666667f, 0.16666667f);
        canvas.save();
        e eVar = this.I.g;
        ((LaunchActivity) eVar.getParentActivity()).O().getView().draw(canvas);
        canvas.drawColor(so2.p(-16777216, 76));
        Dialog visibleDialog = eVar.getVisibleDialog();
        if (visibleDialog != null) {
            visibleDialog.getWindow().getDecorView().draw(canvas);
        }
        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / 180));
        BitmapDrawable bitmapDrawable2 = new BitmapDrawable(resources, createBitmap);
        this.x = bitmapDrawable2;
        bitmapDrawable2.setAlpha(i);
        getWindow().setBackgroundDrawable(this.x);
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setWindowAnimations(2131755178);
        setContentView(this.H, new ViewGroup.LayoutParams(-1, -1));
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.dimAmount = 0.0f;
        attributes.gravity = 51;
        attributes.flags = (attributes.flags & (-3)) | (-2147417856);
        if (Build.VERSION.SDK_INT >= 28) {
            attributes.layoutInDisplayCutoutMode = 1;
        }
        getWindow().setAttributes(attributes);
    }

    @Override
    public final void show() {
        super.show();
        nm.i3(new yv6(this, (byte) 7), 80L);
    }
}
