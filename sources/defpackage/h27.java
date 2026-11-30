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
public final class h27 extends Dialog {
    public final g27 E;
    public final i27 F;
    public final int a;
    public final int b;
    public final Drawable c;
    public final TextView d;
    public final TextView e;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public final kv8 h;
    public final e27 n;
    public TLRPC.TL_chatInviteImporter r;
    public ValueAnimator s;
    public de0 w;
    public BitmapDrawable x;
    public float y;

    public h27(i27 i27Var, Activity activity, l99 l99Var, kqb kqbVar, boolean z) {
        super(activity, 2131755353);
        int i;
        this.F = i27Var;
        Drawable mutate = getContext().getResources().getDrawable(2131232584).mutate();
        this.c = mutate;
        TextView textView = new TextView(getContext());
        this.d = textView;
        TextView textView2 = new TextView(getContext());
        this.e = textView2;
        g27 g27Var = new g27(this, getContext());
        this.E = g27Var;
        setCancelable(true);
        g27Var.setVisibility(4);
        int i2 = pqb.G8;
        e eVar = i27Var.g;
        pqb.v0(i2, eVar.getResourceProvider());
        nrb.x(g27Var, mutate, i2, eVar.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        mutate.setCallback(g27Var);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        this.a = rect.top;
        this.b = rect.left;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, kqbVar);
        this.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        nrb.h(i2, eVar.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        g27Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout);
        ?? sb0Var = new sb0(getContext());
        this.n = sb0Var;
        kv8 kv8Var = new kv8(activity, eVar.getActionBar(), l99Var, sb0Var);
        this.h = kv8Var;
        kv8Var.setCreateThumbFromParent(true);
        g27Var.addView(kv8Var);
        sb0Var.setProfileGalleryView(kv8Var);
        g27Var.addView(sb0Var);
        textView.setMaxLines(1);
        nrb.X(textView, pqb.G6, eVar.getResourceProvider());
        textView.setTextSize(16.0f);
        textView.setTypeface(gl.o());
        g27Var.addView(textView);
        nrb.X(textView2, pqb.y6, eVar.getResourceProvider());
        textView2.setTextSize(14.0f);
        g27Var.addView(textView2);
        a8 a8Var = new a8(0, kqbVar, activity, true, false);
        int i3 = pqb.E8;
        int i4 = pqb.F8;
        a8Var.c(i3, i4);
        int i5 = pqb.I5;
        a8Var.h(1.0f, i5);
        if (z) {
            i = 2131754371;
        } else {
            i = 2131754366;
        }
        a8Var.j(sc6.M0(i, null), 2131232348, null);
        a8Var.setOnClickListener(new View.OnClickListener(this) {
            public final h27 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                h27 h27Var = this.b;
                switch (b) {
                    case 0:
                        i27 i27Var2 = h27Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = h27Var.r;
                        if (tL_chatInviteImporter != null) {
                            i27Var2.d(tL_chatInviteImporter, true);
                        }
                        i27Var2.s.e(false);
                        i27Var2.r = null;
                        return;
                    case 1:
                        h27Var.d();
                        return;
                    default:
                        i27 i27Var3 = h27Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = h27Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            i27Var3.d(tL_chatInviteImporter2, false);
                        }
                        i27Var3.s.e(false);
                        i27Var3.r = null;
                        return;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
        a8 a8Var2 = new a8(0, kqbVar, activity, false, false);
        a8Var2.c(i3, i4);
        a8Var2.h(1.0f, i5);
        a8Var2.j(sc6.M0(2131745321, null), 2131232263, null);
        a8Var2.setOnClickListener(new View.OnClickListener(this) {
            public final h27 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                h27 h27Var = this.b;
                switch (b) {
                    case 0:
                        i27 i27Var2 = h27Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = h27Var.r;
                        if (tL_chatInviteImporter != null) {
                            i27Var2.d(tL_chatInviteImporter, true);
                        }
                        i27Var2.s.e(false);
                        i27Var2.r = null;
                        return;
                    case 1:
                        h27Var.d();
                        return;
                    default:
                        i27 i27Var3 = h27Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = h27Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            i27Var3.d(tL_chatInviteImporter2, false);
                        }
                        i27Var3.s.e(false);
                        i27Var3.r = null;
                        return;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
        a8 a8Var3 = new a8(0, kqbVar, activity, false, true);
        a8Var3.c(pqb.q7, pqb.p7);
        a8Var3.h(1.0f, i5);
        a8Var3.j(sc6.M0(2131751325, null), 2131232336, null);
        a8Var3.setOnClickListener(new View.OnClickListener(this) {
            public final h27 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                h27 h27Var = this.b;
                switch (b) {
                    case 0:
                        i27 i27Var2 = h27Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = h27Var.r;
                        if (tL_chatInviteImporter != null) {
                            i27Var2.d(tL_chatInviteImporter, true);
                        }
                        i27Var2.s.e(false);
                        i27Var2.r = null;
                        return;
                    case 1:
                        h27Var.d();
                        return;
                    default:
                        i27 i27Var3 = h27Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = h27Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            i27Var3.d(tL_chatInviteImporter2, false);
                        }
                        i27Var3.s.e(false);
                        i27Var3.r = null;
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
        i27 i27Var = this.F;
        e eVar = i27Var.g;
        if (this.r != null) {
            i27Var.b = true;
            super.dismiss();
            eVar.dismissCurrentDialog();
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.r.user_id);
            eVar.presentFragment(new cv1(bundle));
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
        kv8 kv8Var = this.h;
        float width = (this.w.getWidth() * 1.0f) / kv8Var.getMeasuredWidth();
        float width2 = (this.w.getWidth() / 2.0f) / width;
        float f2 = 1.0f - width;
        float left = iArr[0] - (kv8Var.getLeft() + ((int) ((kv8Var.getMeasuredWidth() * f2) / 2.0f)));
        float top = iArr[1] - (kv8Var.getTop() + ((int) ((c() * f2) / 2.0f)));
        int i = (-this.f.getTop()) / 2;
        float f3 = 0.0f;
        if (!z) {
            f3 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
        this.s = ofFloat;
        ofFloat.addUpdateListener(new c27(this, width, left, top, width2, i, (byte) 0));
        this.s.addListener(new f27(this, z, width, (byte) 0));
        this.s.setDuration(220L);
        this.s.setInterpolator(t43.f);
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
        g27 g27Var = this.E;
        int measuredWidth = (int) (g27Var.getMeasuredWidth() / 6.0f);
        int measuredHeight = (int) (g27Var.getMeasuredHeight() / 6.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.16666667f, 0.16666667f);
        canvas.save();
        e eVar = this.F.g;
        ((LaunchActivity) eVar.getParentActivity()).N().getView().draw(canvas);
        canvas.drawColor(en2.o(-16777216, 76));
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
        gl.e3(new gb6(this, (byte) 20), 80L);
    }
}
