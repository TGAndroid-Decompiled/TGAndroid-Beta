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
public final class ae7 extends Dialog {
    public final zd7 H;
    public final be7 I;
    public final int a;
    public final int b;
    public final Drawable c;
    public final TextView d;
    public final TextView e;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public final q99 h;
    public final xd7 n;
    public TLRPC.TL_chatInviteImporter r;
    public ValueAnimator s;
    public yg0 w;
    public BitmapDrawable x;
    public float y;

    public ae7(be7 be7Var, Activity activity, un9 un9Var, z6c z6cVar, boolean z) {
        super(activity, 2131755353);
        int i;
        this.I = be7Var;
        Drawable mutate = getContext().getResources().getDrawable(2131232596).mutate();
        this.c = mutate;
        TextView textView = new TextView(getContext());
        this.d = textView;
        TextView textView2 = new TextView(getContext());
        this.e = textView2;
        zd7 zd7Var = new zd7(this, getContext());
        this.H = zd7Var;
        setCancelable(true);
        zd7Var.setVisibility(4);
        int i2 = d7c.A8;
        e eVar = be7Var.g;
        d7c.u0(i2, eVar.getResourceProvider());
        f8c.x(zd7Var, mutate, i2, eVar.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        mutate.setCallback(zd7Var);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        this.a = rect.top;
        this.b = rect.left;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, z6cVar);
        this.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        f8c.h(i2, eVar.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        zd7Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout);
        ?? me0Var = new me0(getContext());
        this.n = me0Var;
        q99 q99Var = new q99(activity, eVar.getActionBar(), un9Var, me0Var);
        this.h = q99Var;
        q99Var.setCreateThumbFromParent(true);
        zd7Var.addView(q99Var);
        me0Var.setProfileGalleryView(q99Var);
        zd7Var.addView(me0Var);
        textView.setMaxLines(1);
        f8c.X(textView, d7c.A6, eVar.getResourceProvider());
        textView.setTextSize(16.0f);
        textView.setTypeface(cn.o());
        zd7Var.addView(textView);
        f8c.X(textView2, d7c.s6, eVar.getResourceProvider());
        textView2.setTextSize(14.0f);
        zd7Var.addView(textView2);
        c8 c8Var = new c8(0, z6cVar, activity, true, false);
        int i3 = d7c.y8;
        int i4 = d7c.z8;
        c8Var.c(i3, i4);
        int i5 = d7c.C5;
        c8Var.i(1.0f, i5);
        if (z) {
            i = 2131754371;
        } else {
            i = 2131754366;
        }
        c8Var.k(uo6.M0(i, null), 2131232355, null);
        c8Var.setOnClickListener(new View.OnClickListener(this) {
            public final ae7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ae7 ae7Var = this.b;
                switch (b) {
                    case 0:
                        be7 be7Var2 = ae7Var.I;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = ae7Var.r;
                        if (tL_chatInviteImporter != null) {
                            be7Var2.d(tL_chatInviteImporter, true);
                        }
                        be7Var2.s.e(false);
                        be7Var2.r = null;
                        return;
                    case 1:
                        ae7Var.d();
                        return;
                    default:
                        be7 be7Var3 = ae7Var.I;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = ae7Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            be7Var3.d(tL_chatInviteImporter2, false);
                        }
                        be7Var3.s.e(false);
                        be7Var3.r = null;
                        return;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        c8 c8Var2 = new c8(0, z6cVar, activity, false, false);
        c8Var2.c(i3, i4);
        c8Var2.i(1.0f, i5);
        c8Var2.k(uo6.M0(2131745157, null), 2131232270, null);
        c8Var2.setOnClickListener(new View.OnClickListener(this) {
            public final ae7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ae7 ae7Var = this.b;
                switch (b) {
                    case 0:
                        be7 be7Var2 = ae7Var.I;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = ae7Var.r;
                        if (tL_chatInviteImporter != null) {
                            be7Var2.d(tL_chatInviteImporter, true);
                        }
                        be7Var2.s.e(false);
                        be7Var2.r = null;
                        return;
                    case 1:
                        ae7Var.d();
                        return;
                    default:
                        be7 be7Var3 = ae7Var.I;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = ae7Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            be7Var3.d(tL_chatInviteImporter2, false);
                        }
                        be7Var3.s.e(false);
                        be7Var3.r = null;
                        return;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
        c8 c8Var3 = new c8(0, z6cVar, activity, false, true);
        c8Var3.c(d7c.k7, d7c.j7);
        c8Var3.i(1.0f, i5);
        c8Var3.k(uo6.M0(2131751291, null), 2131232343, null);
        c8Var3.setOnClickListener(new View.OnClickListener(this) {
            public final ae7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ae7 ae7Var = this.b;
                switch (b) {
                    case 0:
                        be7 be7Var2 = ae7Var.I;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = ae7Var.r;
                        if (tL_chatInviteImporter != null) {
                            be7Var2.d(tL_chatInviteImporter, true);
                        }
                        be7Var2.s.e(false);
                        be7Var2.r = null;
                        return;
                    case 1:
                        ae7Var.d();
                        return;
                    default:
                        be7 be7Var3 = ae7Var.I;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = ae7Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            be7Var3.d(tL_chatInviteImporter2, false);
                        }
                        be7Var3.s.e(false);
                        be7Var3.r = null;
                        return;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var3);
    }

    public final int c() {
        int measuredHeight = this.d.getMeasuredHeight() + cn.M(12.0f) + this.h.getMeasuredHeight();
        TextView textView = this.e;
        if (textView.getVisibility() != 8) {
            measuredHeight += textView.getMeasuredHeight() + cn.M(4.0f);
        }
        return this.f.getMeasuredHeight() + cn.M(12.0f) + measuredHeight;
    }

    public final void d() {
        be7 be7Var = this.I;
        e eVar = be7Var.g;
        if (this.r != null) {
            be7Var.b = true;
            super.dismiss();
            eVar.dismissCurrentDialog();
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.r.user_id);
            eVar.presentFragment(new wx1(bundle));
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
        q99 q99Var = this.h;
        float width = (this.w.getWidth() * 1.0f) / q99Var.getMeasuredWidth();
        float width2 = (this.w.getWidth() / 2.0f) / width;
        float f2 = 1.0f - width;
        float left = iArr[0] - (q99Var.getLeft() + ((int) ((q99Var.getMeasuredWidth() * f2) / 2.0f)));
        float top = iArr[1] - (q99Var.getTop() + ((int) ((c() * f2) / 2.0f)));
        int i = (-this.f.getTop()) / 2;
        float f3 = 0.0f;
        if (!z) {
            f3 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
        this.s = ofFloat;
        ofFloat.addUpdateListener(new vd7(this, width, left, top, width2, i, (byte) 0));
        this.s.addListener(new yd7(this, z, width, (byte) 0));
        this.s.setDuration(220L);
        this.s.setInterpolator(k93.f);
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
        zd7 zd7Var = this.H;
        int measuredWidth = (int) (zd7Var.getMeasuredWidth() / 6.0f);
        int measuredHeight = (int) (zd7Var.getMeasuredHeight() / 6.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.16666667f, 0.16666667f);
        canvas.save();
        e eVar = this.I.g;
        ((LaunchActivity) eVar.getParentActivity()).O().getView().draw(canvas);
        canvas.drawColor(mr2.p(-16777216, 76));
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
        cn.h3(new r17(this, (byte) 5), 80L);
    }
}
