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
public final class j77 extends Dialog {
    public final i77 E;
    public final k77 F;
    public final int a;
    public final int b;
    public final Drawable c;
    public final TextView d;
    public final TextView e;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public final l29 h;
    public final g77 n;
    public TLRPC.TL_chatInviteImporter r;
    public ValueAnimator s;
    public mf0 w;
    public BitmapDrawable x;
    public float y;

    public j77(k77 k77Var, Activity activity, eg9 eg9Var, ayb aybVar, boolean z) {
        super(activity, 2131755353);
        int i;
        this.F = k77Var;
        Drawable mutate = getContext().getResources().getDrawable(2131232591).mutate();
        this.c = mutate;
        TextView textView = new TextView(getContext());
        this.d = textView;
        TextView textView2 = new TextView(getContext());
        this.e = textView2;
        i77 i77Var = new i77(this, getContext());
        this.E = i77Var;
        setCancelable(true);
        i77Var.setVisibility(4);
        int i2 = eyb.A8;
        e eVar = k77Var.g;
        eyb.u0(i2, eVar.getResourceProvider());
        gzb.x(i77Var, mutate, i2, eVar.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        mutate.setCallback(i77Var);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        this.a = rect.top;
        this.b = rect.left;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, aybVar);
        this.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        gzb.h(i2, eVar.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        i77Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout);
        ?? bd0Var = new bd0(getContext());
        this.n = bd0Var;
        l29 l29Var = new l29(activity, eVar.getActionBar(), eg9Var, bd0Var);
        this.h = l29Var;
        l29Var.setCreateThumbFromParent(true);
        i77Var.addView(l29Var);
        bd0Var.setProfileGalleryView(l29Var);
        i77Var.addView(bd0Var);
        textView.setMaxLines(1);
        gzb.X(textView, eyb.A6, eVar.getResourceProvider());
        textView.setTextSize(16.0f);
        textView.setTypeface(bm.o());
        i77Var.addView(textView);
        gzb.X(textView2, eyb.s6, eVar.getResourceProvider());
        textView2.setTextSize(14.0f);
        i77Var.addView(textView2);
        c8 c8Var = new c8(0, aybVar, activity, true, false);
        int i3 = eyb.y8;
        int i4 = eyb.z8;
        c8Var.c(i3, i4);
        int i5 = eyb.C5;
        c8Var.i(1.0f, i5);
        if (z) {
            i = 2131754371;
        } else {
            i = 2131754366;
        }
        c8Var.k(ii6.M0(i, null), 2131232350, null);
        c8Var.setOnClickListener(new View.OnClickListener(this) {
            public final j77 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j77 j77Var = this.b;
                switch (b) {
                    case 0:
                        k77 k77Var2 = j77Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = j77Var.r;
                        if (tL_chatInviteImporter != null) {
                            k77Var2.d(tL_chatInviteImporter, true);
                        }
                        k77Var2.s.e(false);
                        k77Var2.r = null;
                        return;
                    case 1:
                        j77Var.d();
                        return;
                    default:
                        k77 k77Var3 = j77Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = j77Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            k77Var3.d(tL_chatInviteImporter2, false);
                        }
                        k77Var3.s.e(false);
                        k77Var3.r = null;
                        return;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        c8 c8Var2 = new c8(0, aybVar, activity, false, false);
        c8Var2.c(i3, i4);
        c8Var2.i(1.0f, i5);
        c8Var2.k(ii6.M0(2131745235, null), 2131232265, null);
        c8Var2.setOnClickListener(new View.OnClickListener(this) {
            public final j77 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j77 j77Var = this.b;
                switch (b) {
                    case 0:
                        k77 k77Var2 = j77Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = j77Var.r;
                        if (tL_chatInviteImporter != null) {
                            k77Var2.d(tL_chatInviteImporter, true);
                        }
                        k77Var2.s.e(false);
                        k77Var2.r = null;
                        return;
                    case 1:
                        j77Var.d();
                        return;
                    default:
                        k77 k77Var3 = j77Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = j77Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            k77Var3.d(tL_chatInviteImporter2, false);
                        }
                        k77Var3.s.e(false);
                        k77Var3.r = null;
                        return;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
        c8 c8Var3 = new c8(0, aybVar, activity, false, true);
        c8Var3.c(eyb.k7, eyb.j7);
        c8Var3.i(1.0f, i5);
        c8Var3.k(ii6.M0(2131751327, null), 2131232338, null);
        c8Var3.setOnClickListener(new View.OnClickListener(this) {
            public final j77 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j77 j77Var = this.b;
                switch (b) {
                    case 0:
                        k77 k77Var2 = j77Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = j77Var.r;
                        if (tL_chatInviteImporter != null) {
                            k77Var2.d(tL_chatInviteImporter, true);
                        }
                        k77Var2.s.e(false);
                        k77Var2.r = null;
                        return;
                    case 1:
                        j77Var.d();
                        return;
                    default:
                        k77 k77Var3 = j77Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = j77Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            k77Var3.d(tL_chatInviteImporter2, false);
                        }
                        k77Var3.s.e(false);
                        k77Var3.r = null;
                        return;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var3);
    }

    public final int c() {
        int measuredHeight = this.d.getMeasuredHeight() + bm.M(12.0f) + this.h.getMeasuredHeight();
        TextView textView = this.e;
        if (textView.getVisibility() != 8) {
            measuredHeight += textView.getMeasuredHeight() + bm.M(4.0f);
        }
        return this.f.getMeasuredHeight() + bm.M(12.0f) + measuredHeight;
    }

    public final void d() {
        k77 k77Var = this.F;
        e eVar = k77Var.g;
        if (this.r != null) {
            k77Var.b = true;
            super.dismiss();
            eVar.dismissCurrentDialog();
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.r.user_id);
            eVar.presentFragment(new gw1(bundle));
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
        l29 l29Var = this.h;
        float width = (this.w.getWidth() * 1.0f) / l29Var.getMeasuredWidth();
        float width2 = (this.w.getWidth() / 2.0f) / width;
        float f2 = 1.0f - width;
        float left = iArr[0] - (l29Var.getLeft() + ((int) ((l29Var.getMeasuredWidth() * f2) / 2.0f)));
        float top = iArr[1] - (l29Var.getTop() + ((int) ((c() * f2) / 2.0f)));
        int i = (-this.f.getTop()) / 2;
        float f3 = 0.0f;
        if (!z) {
            f3 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
        this.s = ofFloat;
        ofFloat.addUpdateListener(new e77(this, width, left, top, width2, i, (byte) 0));
        this.s.addListener(new h77(this, z, width, (byte) 0));
        this.s.setDuration(220L);
        this.s.setInterpolator(f73.f);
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
        i77 i77Var = this.E;
        int measuredWidth = (int) (i77Var.getMeasuredWidth() / 6.0f);
        int measuredHeight = (int) (i77Var.getMeasuredHeight() / 6.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.16666667f, 0.16666667f);
        canvas.save();
        e eVar = this.F.g;
        ((LaunchActivity) eVar.getParentActivity()).N().getView().draw(canvas);
        canvas.drawColor(hp2.o(-16777216, 76));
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
        bm.g3(new g86(this, (byte) 27), 80L);
    }
}
