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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class h47 extends Dialog {
    public final g47 E;
    public final i47 F;
    public final int a;
    public final int b;
    public final Drawable c;
    public final TextView d;
    public final TextView e;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public final xx8 h;
    public final e47 n;
    public TLRPC.TL_chatInviteImporter r;
    public ValueAnimator s;
    public ne0 w;
    public BitmapDrawable x;
    public float y;

    public h47(i47 i47Var, Activity activity, ub9 ub9Var, atb atbVar, boolean z) {
        super(activity, 2131755353);
        int i;
        this.F = i47Var;
        Drawable mutate = getContext().getResources().getDrawable(2131232585).mutate();
        this.c = mutate;
        TextView textView = new TextView(getContext());
        this.d = textView;
        TextView textView2 = new TextView(getContext());
        this.e = textView2;
        g47 g47Var = new g47(this, getContext());
        this.E = g47Var;
        setCancelable(true);
        g47Var.setVisibility(4);
        int i2 = etb.G8;
        e eVar = i47Var.g;
        etb.v0(i2, eVar.getResourceProvider());
        cub.x(g47Var, mutate, i2, eVar.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        mutate.setCallback(g47Var);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        this.a = rect.top;
        this.b = rect.left;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, atbVar);
        this.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        cub.h(i2, eVar.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        g47Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout);
        ?? cc0Var = new cc0(getContext());
        this.n = cc0Var;
        xx8 xx8Var = new xx8(activity, eVar.getActionBar(), ub9Var, cc0Var);
        this.h = xx8Var;
        xx8Var.setCreateThumbFromParent(true);
        g47Var.addView(xx8Var);
        cc0Var.setProfileGalleryView(xx8Var);
        g47Var.addView(cc0Var);
        textView.setMaxLines(1);
        cub.X(textView, etb.G6, eVar.getResourceProvider());
        textView.setTextSize(16.0f);
        textView.setTypeface(gl.o());
        g47Var.addView(textView);
        cub.X(textView2, etb.y6, eVar.getResourceProvider());
        textView2.setTextSize(14.0f);
        g47Var.addView(textView2);
        a8 a8Var = new a8(0, atbVar, activity, true, false);
        int i3 = etb.E8;
        int i4 = etb.F8;
        a8Var.c(i3, i4);
        int i5 = etb.I5;
        a8Var.h(1.0f, i5);
        if (z) {
            i = 2131754371;
        } else {
            i = 2131754366;
        }
        a8Var.j(ue6.M0(i, null), 2131232348, null);
        a8Var.setOnClickListener(new View.OnClickListener(this) {
            public final h47 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                h47 h47Var = this.b;
                switch (b) {
                    case 0:
                        i47 i47Var2 = h47Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = h47Var.r;
                        if (tL_chatInviteImporter != null) {
                            i47Var2.d(tL_chatInviteImporter, true);
                        }
                        i47Var2.s.e(false);
                        i47Var2.r = null;
                        return;
                    case 1:
                        h47Var.d();
                        return;
                    default:
                        i47 i47Var3 = h47Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = h47Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            i47Var3.d(tL_chatInviteImporter2, false);
                        }
                        i47Var3.s.e(false);
                        i47Var3.r = null;
                        return;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
        a8 a8Var2 = new a8(0, atbVar, activity, false, false);
        a8Var2.c(i3, i4);
        a8Var2.h(1.0f, i5);
        a8Var2.j(ue6.M0(2131745319, null), 2131232263, null);
        a8Var2.setOnClickListener(new View.OnClickListener(this) {
            public final h47 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                h47 h47Var = this.b;
                switch (b) {
                    case 0:
                        i47 i47Var2 = h47Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = h47Var.r;
                        if (tL_chatInviteImporter != null) {
                            i47Var2.d(tL_chatInviteImporter, true);
                        }
                        i47Var2.s.e(false);
                        i47Var2.r = null;
                        return;
                    case 1:
                        h47Var.d();
                        return;
                    default:
                        i47 i47Var3 = h47Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = h47Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            i47Var3.d(tL_chatInviteImporter2, false);
                        }
                        i47Var3.s.e(false);
                        i47Var3.r = null;
                        return;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
        a8 a8Var3 = new a8(0, atbVar, activity, false, true);
        a8Var3.c(etb.q7, etb.p7);
        a8Var3.h(1.0f, i5);
        a8Var3.j(ue6.M0(2131751325, null), 2131232336, null);
        a8Var3.setOnClickListener(new View.OnClickListener(this) {
            public final h47 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                h47 h47Var = this.b;
                switch (b) {
                    case 0:
                        i47 i47Var2 = h47Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = h47Var.r;
                        if (tL_chatInviteImporter != null) {
                            i47Var2.d(tL_chatInviteImporter, true);
                        }
                        i47Var2.s.e(false);
                        i47Var2.r = null;
                        return;
                    case 1:
                        h47Var.d();
                        return;
                    default:
                        i47 i47Var3 = h47Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = h47Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            i47Var3.d(tL_chatInviteImporter2, false);
                        }
                        i47Var3.s.e(false);
                        i47Var3.r = null;
                        return;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var3);
    }

    public final int c() {
        int measuredHeight = this.d.getMeasuredHeight() + gl.M(12.0f) + this.h.getMeasuredHeight();
        TextView textView = this.e;
        if (textView.getVisibility() != 8) {
            measuredHeight += textView.getMeasuredHeight() + gl.M(4.0f);
        }
        return this.f.getMeasuredHeight() + gl.M(12.0f) + measuredHeight;
    }

    public final void d() {
        i47 i47Var = this.F;
        e eVar = i47Var.g;
        if (this.r != null) {
            i47Var.b = true;
            super.dismiss();
            eVar.dismissCurrentDialog();
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.r.user_id);
            eVar.presentFragment(new ov1(bundle));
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
        xx8 xx8Var = this.h;
        float width = (this.w.getWidth() * 1.0f) / xx8Var.getMeasuredWidth();
        float width2 = (this.w.getWidth() / 2.0f) / width;
        float f2 = 1.0f - width;
        float left = iArr[0] - (xx8Var.getLeft() + ((int) ((xx8Var.getMeasuredWidth() * f2) / 2.0f)));
        float top = iArr[1] - (xx8Var.getTop() + ((int) ((c() * f2) / 2.0f)));
        int i = (-this.f.getTop()) / 2;
        float f3 = 0.0f;
        if (!z) {
            f3 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
        this.s = ofFloat;
        ofFloat.addUpdateListener(new c47(this, width, left, top, width2, i, (byte) 0));
        this.s.addListener(new f47(this, z, width, (byte) 0));
        this.s.setDuration(220L);
        this.s.setInterpolator(q53.f);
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
        g47 g47Var = this.E;
        int measuredWidth = (int) (g47Var.getMeasuredWidth() / 6.0f);
        int measuredHeight = (int) (g47Var.getMeasuredHeight() / 6.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.16666667f, 0.16666667f);
        canvas.save();
        e eVar = this.F.g;
        ((LaunchActivity) eVar.getParentActivity()).N().getView().draw(canvas);
        canvas.drawColor(yn2.o(-16777216, 76));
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
        setContentView(this.E, new ViewGroup.LayoutParams(-1, -1));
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
        gl.e3(new f96(this, (byte) 24), 80L);
    }
}
