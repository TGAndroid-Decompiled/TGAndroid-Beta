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
public final class k67 extends Dialog {
    public final j67 E;
    public final l67 F;
    public final int a;
    public final int b;
    public final Drawable c;
    public final TextView d;
    public final TextView e;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public final e19 h;
    public final h67 n;
    public TLRPC.TL_chatInviteImporter r;
    public ValueAnimator s;
    public lf0 w;
    public BitmapDrawable x;
    public float y;

    public k67(l67 l67Var, Activity activity, ye9 ye9Var, ewb ewbVar, boolean z) {
        super(activity, 2131755353);
        int i;
        this.F = l67Var;
        Drawable mutate = getContext().getResources().getDrawable(2131232591).mutate();
        this.c = mutate;
        TextView textView = new TextView(getContext());
        this.d = textView;
        TextView textView2 = new TextView(getContext());
        this.e = textView2;
        j67 j67Var = new j67(this, getContext());
        this.E = j67Var;
        setCancelable(true);
        j67Var.setVisibility(4);
        int i2 = jwb.G8;
        e eVar = l67Var.g;
        jwb.w0(i2, eVar.getResourceProvider());
        hxb.x(j67Var, mutate, i2, eVar.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        mutate.setCallback(j67Var);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        this.a = rect.top;
        this.b = rect.left;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, ewbVar);
        this.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        hxb.h(i2, eVar.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        j67Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout);
        ?? ad0Var = new ad0(getContext());
        this.n = ad0Var;
        e19 e19Var = new e19(activity, eVar.getActionBar(), ye9Var, ad0Var);
        this.h = e19Var;
        e19Var.setCreateThumbFromParent(true);
        j67Var.addView(e19Var);
        ad0Var.setProfileGalleryView(e19Var);
        j67Var.addView(ad0Var);
        textView.setMaxLines(1);
        hxb.X(textView, jwb.G6, eVar.getResourceProvider());
        textView.setTextSize(16.0f);
        textView.setTypeface(am.o());
        j67Var.addView(textView);
        hxb.X(textView2, jwb.y6, eVar.getResourceProvider());
        textView2.setTextSize(14.0f);
        j67Var.addView(textView2);
        c8 c8Var = new c8(0, ewbVar, activity, true, false);
        int i3 = jwb.E8;
        int i4 = jwb.F8;
        c8Var.c(i3, i4);
        int i5 = jwb.I5;
        c8Var.i(1.0f, i5);
        if (z) {
            i = 2131754371;
        } else {
            i = 2131754366;
        }
        c8Var.k(jh6.M0(i, null), 2131232350, null);
        c8Var.setOnClickListener(new View.OnClickListener(this) {
            public final k67 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                k67 k67Var = this.b;
                switch (b) {
                    case 0:
                        l67 l67Var2 = k67Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = k67Var.r;
                        if (tL_chatInviteImporter != null) {
                            l67Var2.d(tL_chatInviteImporter, true);
                        }
                        l67Var2.s.e(false);
                        l67Var2.r = null;
                        return;
                    case 1:
                        k67Var.d();
                        return;
                    default:
                        l67 l67Var3 = k67Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = k67Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            l67Var3.d(tL_chatInviteImporter2, false);
                        }
                        l67Var3.s.e(false);
                        l67Var3.r = null;
                        return;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        c8 c8Var2 = new c8(0, ewbVar, activity, false, false);
        c8Var2.c(i3, i4);
        c8Var2.i(1.0f, i5);
        c8Var2.k(jh6.M0(2131745251, null), 2131232265, null);
        c8Var2.setOnClickListener(new View.OnClickListener(this) {
            public final k67 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                k67 k67Var = this.b;
                switch (b) {
                    case 0:
                        l67 l67Var2 = k67Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = k67Var.r;
                        if (tL_chatInviteImporter != null) {
                            l67Var2.d(tL_chatInviteImporter, true);
                        }
                        l67Var2.s.e(false);
                        l67Var2.r = null;
                        return;
                    case 1:
                        k67Var.d();
                        return;
                    default:
                        l67 l67Var3 = k67Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = k67Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            l67Var3.d(tL_chatInviteImporter2, false);
                        }
                        l67Var3.s.e(false);
                        l67Var3.r = null;
                        return;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
        c8 c8Var3 = new c8(0, ewbVar, activity, false, true);
        c8Var3.c(jwb.q7, jwb.p7);
        c8Var3.i(1.0f, i5);
        c8Var3.k(jh6.M0(2131751327, null), 2131232338, null);
        c8Var3.setOnClickListener(new View.OnClickListener(this) {
            public final k67 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                k67 k67Var = this.b;
                switch (b) {
                    case 0:
                        l67 l67Var2 = k67Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = k67Var.r;
                        if (tL_chatInviteImporter != null) {
                            l67Var2.d(tL_chatInviteImporter, true);
                        }
                        l67Var2.s.e(false);
                        l67Var2.r = null;
                        return;
                    case 1:
                        k67Var.d();
                        return;
                    default:
                        l67 l67Var3 = k67Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = k67Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            l67Var3.d(tL_chatInviteImporter2, false);
                        }
                        l67Var3.s.e(false);
                        l67Var3.r = null;
                        return;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var3);
    }

    public final int c() {
        int measuredHeight = this.d.getMeasuredHeight() + am.M(12.0f) + this.h.getMeasuredHeight();
        TextView textView = this.e;
        if (textView.getVisibility() != 8) {
            measuredHeight += textView.getMeasuredHeight() + am.M(4.0f);
        }
        return this.f.getMeasuredHeight() + am.M(12.0f) + measuredHeight;
    }

    public final void d() {
        l67 l67Var = this.F;
        e eVar = l67Var.g;
        if (this.r != null) {
            l67Var.b = true;
            super.dismiss();
            eVar.dismissCurrentDialog();
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.r.user_id);
            eVar.presentFragment(new hw1(bundle));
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
        e19 e19Var = this.h;
        float width = (this.w.getWidth() * 1.0f) / e19Var.getMeasuredWidth();
        float width2 = (this.w.getWidth() / 2.0f) / width;
        float f2 = 1.0f - width;
        float left = iArr[0] - (e19Var.getLeft() + ((int) ((e19Var.getMeasuredWidth() * f2) / 2.0f)));
        float top = iArr[1] - (e19Var.getTop() + ((int) ((c() * f2) / 2.0f)));
        int i = (-this.f.getTop()) / 2;
        float f3 = 0.0f;
        if (!z) {
            f3 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
        this.s = ofFloat;
        ofFloat.addUpdateListener(new f67(this, width, left, top, width2, i, (byte) 0));
        this.s.addListener(new i67(this, z, width, (byte) 0));
        this.s.setDuration(220L);
        this.s.setInterpolator(r63.f);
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
        j67 j67Var = this.E;
        int measuredWidth = (int) (j67Var.getMeasuredWidth() / 6.0f);
        int measuredHeight = (int) (j67Var.getMeasuredHeight() / 6.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.16666667f, 0.16666667f);
        canvas.save();
        e eVar = this.F.g;
        ((LaunchActivity) eVar.getParentActivity()).N().getView().draw(canvas);
        canvas.drawColor(vo2.o(-16777216, 76));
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
        am.g3(new s76(this, (byte) 26), 80L);
    }
}
