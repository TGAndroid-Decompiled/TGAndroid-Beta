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
public final class i77 extends Dialog {
    public final h77 E;
    public final j77 F;
    public final int a;
    public final int b;
    public final Drawable c;
    public final TextView d;
    public final TextView e;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public final k29 h;
    public final f77 n;
    public TLRPC.TL_chatInviteImporter r;
    public ValueAnimator s;
    public mf0 w;
    public BitmapDrawable x;
    public float y;

    public i77(j77 j77Var, Activity activity, dg9 dg9Var, yxb yxbVar, boolean z) {
        super(activity, 2131755353);
        int i;
        this.F = j77Var;
        Drawable mutate = getContext().getResources().getDrawable(2131232591).mutate();
        this.c = mutate;
        TextView textView = new TextView(getContext());
        this.d = textView;
        TextView textView2 = new TextView(getContext());
        this.e = textView2;
        h77 h77Var = new h77(this, getContext());
        this.E = h77Var;
        setCancelable(true);
        h77Var.setVisibility(4);
        int i2 = cyb.A8;
        e eVar = j77Var.g;
        cyb.u0(i2, eVar.getResourceProvider());
        ezb.x(h77Var, mutate, i2, eVar.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        mutate.setCallback(h77Var);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        this.a = rect.top;
        this.b = rect.left;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, yxbVar);
        this.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        ezb.h(i2, eVar.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        h77Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout);
        ?? bd0Var = new bd0(getContext());
        this.n = bd0Var;
        k29 k29Var = new k29(activity, eVar.getActionBar(), dg9Var, bd0Var);
        this.h = k29Var;
        k29Var.setCreateThumbFromParent(true);
        h77Var.addView(k29Var);
        bd0Var.setProfileGalleryView(k29Var);
        h77Var.addView(bd0Var);
        textView.setMaxLines(1);
        ezb.X(textView, cyb.A6, eVar.getResourceProvider());
        textView.setTextSize(16.0f);
        textView.setTypeface(bm.o());
        h77Var.addView(textView);
        ezb.X(textView2, cyb.s6, eVar.getResourceProvider());
        textView2.setTextSize(14.0f);
        h77Var.addView(textView2);
        c8 c8Var = new c8(0, yxbVar, activity, true, false);
        int i3 = cyb.y8;
        int i4 = cyb.z8;
        c8Var.c(i3, i4);
        int i5 = cyb.C5;
        c8Var.i(1.0f, i5);
        if (z) {
            i = 2131754371;
        } else {
            i = 2131754366;
        }
        c8Var.k(hi6.M0(i, null), 2131232350, null);
        c8Var.setOnClickListener(new View.OnClickListener(this) {
            public final i77 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                i77 i77Var = this.b;
                switch (b) {
                    case 0:
                        j77 j77Var2 = i77Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = i77Var.r;
                        if (tL_chatInviteImporter != null) {
                            j77Var2.d(tL_chatInviteImporter, true);
                        }
                        j77Var2.s.e(false);
                        j77Var2.r = null;
                        return;
                    case 1:
                        i77Var.d();
                        return;
                    default:
                        j77 j77Var3 = i77Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = i77Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            j77Var3.d(tL_chatInviteImporter2, false);
                        }
                        j77Var3.s.e(false);
                        j77Var3.r = null;
                        return;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        c8 c8Var2 = new c8(0, yxbVar, activity, false, false);
        c8Var2.c(i3, i4);
        c8Var2.i(1.0f, i5);
        c8Var2.k(hi6.M0(2131745235, null), 2131232265, null);
        c8Var2.setOnClickListener(new View.OnClickListener(this) {
            public final i77 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                i77 i77Var = this.b;
                switch (b) {
                    case 0:
                        j77 j77Var2 = i77Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = i77Var.r;
                        if (tL_chatInviteImporter != null) {
                            j77Var2.d(tL_chatInviteImporter, true);
                        }
                        j77Var2.s.e(false);
                        j77Var2.r = null;
                        return;
                    case 1:
                        i77Var.d();
                        return;
                    default:
                        j77 j77Var3 = i77Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = i77Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            j77Var3.d(tL_chatInviteImporter2, false);
                        }
                        j77Var3.s.e(false);
                        j77Var3.r = null;
                        return;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
        c8 c8Var3 = new c8(0, yxbVar, activity, false, true);
        c8Var3.c(cyb.k7, cyb.j7);
        c8Var3.i(1.0f, i5);
        c8Var3.k(hi6.M0(2131751327, null), 2131232338, null);
        c8Var3.setOnClickListener(new View.OnClickListener(this) {
            public final i77 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                i77 i77Var = this.b;
                switch (b) {
                    case 0:
                        j77 j77Var2 = i77Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = i77Var.r;
                        if (tL_chatInviteImporter != null) {
                            j77Var2.d(tL_chatInviteImporter, true);
                        }
                        j77Var2.s.e(false);
                        j77Var2.r = null;
                        return;
                    case 1:
                        i77Var.d();
                        return;
                    default:
                        j77 j77Var3 = i77Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = i77Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            j77Var3.d(tL_chatInviteImporter2, false);
                        }
                        j77Var3.s.e(false);
                        j77Var3.r = null;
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
        j77 j77Var = this.F;
        e eVar = j77Var.g;
        if (this.r != null) {
            j77Var.b = true;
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
        k29 k29Var = this.h;
        float width = (this.w.getWidth() * 1.0f) / k29Var.getMeasuredWidth();
        float width2 = (this.w.getWidth() / 2.0f) / width;
        float f2 = 1.0f - width;
        float left = iArr[0] - (k29Var.getLeft() + ((int) ((k29Var.getMeasuredWidth() * f2) / 2.0f)));
        float top = iArr[1] - (k29Var.getTop() + ((int) ((c() * f2) / 2.0f)));
        int i = (-this.f.getTop()) / 2;
        float f3 = 0.0f;
        if (!z) {
            f3 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
        this.s = ofFloat;
        ofFloat.addUpdateListener(new d77(this, width, left, top, width2, i, (byte) 0));
        this.s.addListener(new g77(this, z, width, (byte) 0));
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
        h77 h77Var = this.E;
        int measuredWidth = (int) (h77Var.getMeasuredWidth() / 6.0f);
        int measuredHeight = (int) (h77Var.getMeasuredHeight() / 6.0f);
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
        bm.g3(new f86(this, (byte) 27), 80L);
    }
}
