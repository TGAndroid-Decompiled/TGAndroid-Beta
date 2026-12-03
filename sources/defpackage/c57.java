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
public final class c57 extends Dialog {
    public final b57 E;
    public final d57 F;
    public final int a;
    public final int b;
    public final Drawable c;
    public final TextView d;
    public final TextView e;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public final py8 h;
    public final z47 n;
    public TLRPC.TL_chatInviteImporter r;
    public ValueAnimator s;
    public bf0 w;
    public BitmapDrawable x;
    public float y;

    public c57(d57 d57Var, Activity activity, mc9 mc9Var, stb stbVar, boolean z) {
        super(activity, 2131755353);
        int i;
        this.F = d57Var;
        Drawable mutate = getContext().getResources().getDrawable(2131232585).mutate();
        this.c = mutate;
        TextView textView = new TextView(getContext());
        this.d = textView;
        TextView textView2 = new TextView(getContext());
        this.e = textView2;
        b57 b57Var = new b57(this, getContext());
        this.E = b57Var;
        setCancelable(true);
        b57Var.setVisibility(4);
        int i2 = wtb.G8;
        e eVar = d57Var.g;
        wtb.v0(i2, eVar.getResourceProvider());
        uub.x(b57Var, mutate, i2, eVar.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        mutate.setCallback(b57Var);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        this.a = rect.top;
        this.b = rect.left;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, stbVar);
        this.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        uub.h(i2, eVar.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        b57Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout);
        ?? qc0Var = new qc0(getContext());
        this.n = qc0Var;
        py8 py8Var = new py8(activity, eVar.getActionBar(), mc9Var, qc0Var);
        this.h = py8Var;
        py8Var.setCreateThumbFromParent(true);
        b57Var.addView(py8Var);
        qc0Var.setProfileGalleryView(py8Var);
        b57Var.addView(qc0Var);
        textView.setMaxLines(1);
        uub.X(textView, wtb.G6, eVar.getResourceProvider());
        textView.setTextSize(16.0f);
        textView.setTypeface(pl.o());
        b57Var.addView(textView);
        uub.X(textView2, wtb.y6, eVar.getResourceProvider());
        textView2.setTextSize(14.0f);
        b57Var.addView(textView2);
        a8 a8Var = new a8(0, stbVar, activity, true, false);
        int i3 = wtb.E8;
        int i4 = wtb.F8;
        a8Var.c(i3, i4);
        int i5 = wtb.I5;
        a8Var.h(1.0f, i5);
        if (z) {
            i = 2131754371;
        } else {
            i = 2131754366;
        }
        a8Var.j(qf6.M0(i, null), 2131232348, null);
        a8Var.setOnClickListener(new View.OnClickListener(this) {
            public final c57 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                c57 c57Var = this.b;
                switch (b) {
                    case 0:
                        d57 d57Var2 = c57Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = c57Var.r;
                        if (tL_chatInviteImporter != null) {
                            d57Var2.d(tL_chatInviteImporter, true);
                        }
                        d57Var2.s.e(false);
                        d57Var2.r = null;
                        return;
                    case 1:
                        c57Var.d();
                        return;
                    default:
                        d57 d57Var3 = c57Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = c57Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            d57Var3.d(tL_chatInviteImporter2, false);
                        }
                        d57Var3.s.e(false);
                        d57Var3.r = null;
                        return;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
        a8 a8Var2 = new a8(0, stbVar, activity, false, false);
        a8Var2.c(i3, i4);
        a8Var2.h(1.0f, i5);
        a8Var2.j(qf6.M0(2131745313, null), 2131232263, null);
        a8Var2.setOnClickListener(new View.OnClickListener(this) {
            public final c57 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                c57 c57Var = this.b;
                switch (b) {
                    case 0:
                        d57 d57Var2 = c57Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = c57Var.r;
                        if (tL_chatInviteImporter != null) {
                            d57Var2.d(tL_chatInviteImporter, true);
                        }
                        d57Var2.s.e(false);
                        d57Var2.r = null;
                        return;
                    case 1:
                        c57Var.d();
                        return;
                    default:
                        d57 d57Var3 = c57Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = c57Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            d57Var3.d(tL_chatInviteImporter2, false);
                        }
                        d57Var3.s.e(false);
                        d57Var3.r = null;
                        return;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
        a8 a8Var3 = new a8(0, stbVar, activity, false, true);
        a8Var3.c(wtb.q7, wtb.p7);
        a8Var3.h(1.0f, i5);
        a8Var3.j(qf6.M0(2131751325, null), 2131232336, null);
        a8Var3.setOnClickListener(new View.OnClickListener(this) {
            public final c57 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                c57 c57Var = this.b;
                switch (b) {
                    case 0:
                        d57 d57Var2 = c57Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = c57Var.r;
                        if (tL_chatInviteImporter != null) {
                            d57Var2.d(tL_chatInviteImporter, true);
                        }
                        d57Var2.s.e(false);
                        d57Var2.r = null;
                        return;
                    case 1:
                        c57Var.d();
                        return;
                    default:
                        d57 d57Var3 = c57Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = c57Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            d57Var3.d(tL_chatInviteImporter2, false);
                        }
                        d57Var3.s.e(false);
                        d57Var3.r = null;
                        return;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var3);
    }

    public final int c() {
        int measuredHeight = this.d.getMeasuredHeight() + pl.M(12.0f) + this.h.getMeasuredHeight();
        TextView textView = this.e;
        if (textView.getVisibility() != 8) {
            measuredHeight += textView.getMeasuredHeight() + pl.M(4.0f);
        }
        return this.f.getMeasuredHeight() + pl.M(12.0f) + measuredHeight;
    }

    public final void d() {
        d57 d57Var = this.F;
        e eVar = d57Var.g;
        if (this.r != null) {
            d57Var.b = true;
            super.dismiss();
            eVar.dismissCurrentDialog();
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.r.user_id);
            eVar.presentFragment(new cw1(bundle));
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
        py8 py8Var = this.h;
        float width = (this.w.getWidth() * 1.0f) / py8Var.getMeasuredWidth();
        float width2 = (this.w.getWidth() / 2.0f) / width;
        float f2 = 1.0f - width;
        float left = iArr[0] - (py8Var.getLeft() + ((int) ((py8Var.getMeasuredWidth() * f2) / 2.0f)));
        float top = iArr[1] - (py8Var.getTop() + ((int) ((c() * f2) / 2.0f)));
        int i = (-this.f.getTop()) / 2;
        float f3 = 0.0f;
        if (!z) {
            f3 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
        this.s = ofFloat;
        ofFloat.addUpdateListener(new x47(this, width, left, top, width2, i, (byte) 0));
        this.s.addListener(new a57(this, z, width, (byte) 0));
        this.s.setDuration(220L);
        this.s.setInterpolator(k63.f);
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
        b57 b57Var = this.E;
        int measuredWidth = (int) (b57Var.getMeasuredWidth() / 6.0f);
        int measuredHeight = (int) (b57Var.getMeasuredHeight() / 6.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.16666667f, 0.16666667f);
        canvas.save();
        e eVar = this.F.g;
        ((LaunchActivity) eVar.getParentActivity()).N().getView().draw(canvas);
        canvas.drawColor(mo2.o(-16777216, 76));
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
        pl.f3(new rc6(this, (byte) 23), 80L);
    }
}
