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
public final class m57 extends Dialog {
    public final l57 E;
    public final n57 F;
    public final int a;
    public final int b;
    public final Drawable c;
    public final TextView d;
    public final TextView e;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public final wz8 h;
    public final j57 n;
    public TLRPC.TL_chatInviteImporter r;
    public ValueAnimator s;
    public bf0 w;
    public BitmapDrawable x;
    public float y;

    public m57(n57 n57Var, Activity activity, td9 td9Var, hvb hvbVar, boolean z) {
        super(activity, 2131755353);
        int i;
        this.F = n57Var;
        Drawable mutate = getContext().getResources().getDrawable(2131232589).mutate();
        this.c = mutate;
        TextView textView = new TextView(getContext());
        this.d = textView;
        TextView textView2 = new TextView(getContext());
        this.e = textView2;
        l57 l57Var = new l57(this, getContext());
        this.E = l57Var;
        setCancelable(true);
        l57Var.setVisibility(4);
        int i2 = lvb.G8;
        e eVar = n57Var.g;
        lvb.v0(i2, eVar.getResourceProvider());
        jwb.x(l57Var, mutate, i2, eVar.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
        mutate.setCallback(l57Var);
        Rect rect = new Rect();
        mutate.getPadding(rect);
        this.a = rect.top;
        this.b = rect.left;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, hvbVar);
        this.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        jwb.h(i2, eVar.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        l57Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout);
        ?? qc0Var = new qc0(getContext());
        this.n = qc0Var;
        wz8 wz8Var = new wz8(activity, eVar.getActionBar(), td9Var, qc0Var);
        this.h = wz8Var;
        wz8Var.setCreateThumbFromParent(true);
        l57Var.addView(wz8Var);
        qc0Var.setProfileGalleryView(wz8Var);
        l57Var.addView(qc0Var);
        textView.setMaxLines(1);
        jwb.X(textView, lvb.G6, eVar.getResourceProvider());
        textView.setTextSize(16.0f);
        textView.setTypeface(pl.o());
        l57Var.addView(textView);
        jwb.X(textView2, lvb.y6, eVar.getResourceProvider());
        textView2.setTextSize(14.0f);
        l57Var.addView(textView2);
        b8 b8Var = new b8(0, hvbVar, activity, true, false);
        int i3 = lvb.E8;
        int i4 = lvb.F8;
        b8Var.c(i3, i4);
        int i5 = lvb.I5;
        b8Var.h(1.0f, i5);
        if (z) {
            i = 2131754371;
        } else {
            i = 2131754366;
        }
        b8Var.j(ag6.M0(i, null), 2131232348, null);
        b8Var.setOnClickListener(new View.OnClickListener(this) {
            public final m57 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                m57 m57Var = this.b;
                switch (b) {
                    case 0:
                        n57 n57Var2 = m57Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = m57Var.r;
                        if (tL_chatInviteImporter != null) {
                            n57Var2.d(tL_chatInviteImporter, true);
                        }
                        n57Var2.s.e(false);
                        n57Var2.r = null;
                        return;
                    case 1:
                        m57Var.d();
                        return;
                    default:
                        n57 n57Var3 = m57Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = m57Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            n57Var3.d(tL_chatInviteImporter2, false);
                        }
                        n57Var3.s.e(false);
                        n57Var3.r = null;
                        return;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(b8Var);
        b8 b8Var2 = new b8(0, hvbVar, activity, false, false);
        b8Var2.c(i3, i4);
        b8Var2.h(1.0f, i5);
        b8Var2.j(ag6.M0(2131745273, null), 2131232263, null);
        b8Var2.setOnClickListener(new View.OnClickListener(this) {
            public final m57 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                m57 m57Var = this.b;
                switch (b) {
                    case 0:
                        n57 n57Var2 = m57Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = m57Var.r;
                        if (tL_chatInviteImporter != null) {
                            n57Var2.d(tL_chatInviteImporter, true);
                        }
                        n57Var2.s.e(false);
                        n57Var2.r = null;
                        return;
                    case 1:
                        m57Var.d();
                        return;
                    default:
                        n57 n57Var3 = m57Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = m57Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            n57Var3.d(tL_chatInviteImporter2, false);
                        }
                        n57Var3.s.e(false);
                        n57Var3.r = null;
                        return;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(b8Var2);
        b8 b8Var3 = new b8(0, hvbVar, activity, false, true);
        b8Var3.c(lvb.q7, lvb.p7);
        b8Var3.h(1.0f, i5);
        b8Var3.j(ag6.M0(2131751325, null), 2131232336, null);
        b8Var3.setOnClickListener(new View.OnClickListener(this) {
            public final m57 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                m57 m57Var = this.b;
                switch (b) {
                    case 0:
                        n57 n57Var2 = m57Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = m57Var.r;
                        if (tL_chatInviteImporter != null) {
                            n57Var2.d(tL_chatInviteImporter, true);
                        }
                        n57Var2.s.e(false);
                        n57Var2.r = null;
                        return;
                    case 1:
                        m57Var.d();
                        return;
                    default:
                        n57 n57Var3 = m57Var.F;
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = m57Var.r;
                        if (tL_chatInviteImporter2 != null) {
                            n57Var3.d(tL_chatInviteImporter2, false);
                        }
                        n57Var3.s.e(false);
                        n57Var3.r = null;
                        return;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(b8Var3);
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
        n57 n57Var = this.F;
        e eVar = n57Var.g;
        if (this.r != null) {
            n57Var.b = true;
            super.dismiss();
            eVar.dismissCurrentDialog();
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.r.user_id);
            eVar.presentFragment(new bw1(bundle));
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
        wz8 wz8Var = this.h;
        float width = (this.w.getWidth() * 1.0f) / wz8Var.getMeasuredWidth();
        float width2 = (this.w.getWidth() / 2.0f) / width;
        float f2 = 1.0f - width;
        float left = iArr[0] - (wz8Var.getLeft() + ((int) ((wz8Var.getMeasuredWidth() * f2) / 2.0f)));
        float top = iArr[1] - (wz8Var.getTop() + ((int) ((c() * f2) / 2.0f)));
        int i = (-this.f.getTop()) / 2;
        float f3 = 0.0f;
        if (!z) {
            f3 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
        this.s = ofFloat;
        ofFloat.addUpdateListener(new h57(this, width, left, top, width2, i, (byte) 0));
        this.s.addListener(new k57(this, z, width, (byte) 0));
        this.s.setDuration(220L);
        this.s.setInterpolator(j63.f);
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
        l57 l57Var = this.E;
        int measuredWidth = (int) (l57Var.getMeasuredWidth() / 6.0f);
        int measuredHeight = (int) (l57Var.getMeasuredHeight() / 6.0f);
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
        pl.f3(new ka6(this, (byte) 24), 80L);
    }
}
