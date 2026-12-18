package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.SpannableString;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class b29 extends FrameLayout {
    public final int a;
    public int b;
    public final ga1 c;
    public final FrameLayout d;
    public final zob e;
    public boolean f;
    public boolean h;

    public b29(Activity activity, int i, y93 y93Var) {
        super(activity);
        this.b = 1;
        this.f = false;
        this.h = false;
        this.a = i;
        TLRPC.User f = ztc.h(i).f();
        ga1 ga1Var = new ga1(this, getContext());
        this.c = ga1Var;
        ul8 ul8Var = new ul8(getContext(), null);
        gd0 gd0Var = ul8Var.a;
        gd0Var.getAvatarDrawable().q(f);
        gd0Var.g(f, gd0Var.getAvatarDrawable());
        String r = muc.r(f);
        zg0 zg0Var = ul8Var.b;
        zg0Var.l(m14.m(r, zg0Var.getPaint().getFontMetricsInt(), false, null, 0), false);
        ul8Var.b(on6.M0(2131745601, null), false);
        ga1Var.addView(ul8Var, zdf.d(-1, -2.0f, 55, 0.0f, 17.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setImageDrawable(getContext().getResources().getDrawable(2131231277).mutate());
        imageView.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
        ga1Var.addView(imageView, zdf.d(40, 40.0f, 53, 12.0f, 15.0f, 12.0f, 0.0f));
        addView(ga1Var, zdf.c(-2.0f, -1));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.d = frameLayout;
        zob zobVar = new zob(getContext(), y93Var);
        this.e = zobVar;
        zobVar.v0 = true;
        zobVar.setTranslationY(cm.M(8.0f));
        frameLayout.addView(zobVar, zdf.d(-1, -1.0f, 87, 0.0f, 0.0f, 0.0f, 64.0f));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(2131232377);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        frameLayout.addView(imageView2, zdf.d(28, 28.0f, 85, 0.0f, 0.0f, 12.0f, 16.0f));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        frameLayout2.setBackground(j6c.Y(cm.M(22.0f), lq2.o(-16777216, 122)));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 18.0f);
        textView.setTextColor(1694498815);
        textView.setText(on6.M0(2131745859, null));
        frameLayout2.addView(textView, zdf.d(-2, -2.0f, 19, 24.0f, 0.0f, 24.0f, 0.0f));
        ImageView imageView3 = new ImageView(activity);
        imageView3.setImageResource(2131231503);
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        frameLayout2.addView(imageView3, zdf.d(28, 28.0f, 21, 0.0f, 0.0f, 9.0f, 0.0f));
        frameLayout.addView(frameLayout2, zdf.d(-1, 44.0f, 87, 9.0f, 8.0f, 55.0f, 8.0f));
        addView(frameLayout, zdf.c(-1.0f, -1));
        ga1Var.setAlpha(0.0f);
        frameLayout.setAlpha(0.0f);
        setImportantForAccessibility(4);
    }

    public final void a(boolean z, boolean z2, FrameLayout frameLayout) {
        View view;
        float f;
        if (z) {
            if (this.f != z2) {
                this.f = z2;
                view = this.c;
            } else {
                return;
            }
        } else if (this.h != z2) {
            this.h = z2;
            view = this.d;
        } else {
            return;
        }
        view.clearAnimation();
        ViewPropertyAnimator animate = view.animate();
        float f2 = 0.0f;
        if (z2) {
            if (z) {
                f = 0.5f;
            } else {
                f = 0.2f;
            }
        } else {
            f = 0.0f;
        }
        animate.alpha(f).start();
        if (frameLayout != null) {
            frameLayout.clearAnimation();
            ViewPropertyAnimator animate2 = frameLayout.animate();
            if (!z2) {
                f2 = 1.0f;
            }
            animate2.alpha(f2).start();
        }
    }

    public final void b(CharSequence charSequence) {
        this.e.e0.b(cn.cloneSpans(new SpannableString(charSequence)), null, null, false, false);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }
}
