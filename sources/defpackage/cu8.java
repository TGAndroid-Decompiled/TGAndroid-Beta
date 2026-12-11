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
public final class cu8 extends FrameLayout {
    public final int a;
    public int b;
    public final m91 c;
    public final FrameLayout d;
    public final pfb e;
    public boolean f;
    public boolean h;

    public cu8(Activity activity, int i, e83 e83Var) {
        super(activity);
        this.b = 1;
        this.f = false;
        this.h = false;
        this.a = i;
        TLRPC.User f = djc.h(i).f();
        m91 m91Var = new m91(this, getContext());
        this.c = m91Var;
        wd8 wd8Var = new wd8(getContext(), null);
        uc0 uc0Var = wd8Var.a;
        uc0Var.getAvatarDrawable().q(f);
        uc0Var.g(f, uc0Var.getAvatarDrawable());
        String r = rjc.r(f);
        ng0 ng0Var = wd8Var.b;
        ng0Var.l(ay3.m(r, ng0Var.getPaint().getFontMetricsInt(), false, null, 0), false);
        wd8Var.b(jh6.M0(2131745653, null), false);
        m91Var.addView(wd8Var, b1f.d(-1, -2.0f, 55, 0.0f, 17.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setImageDrawable(getContext().getResources().getDrawable(2131231275).mutate());
        imageView.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
        m91Var.addView(imageView, b1f.d(40, 40.0f, 53, 12.0f, 15.0f, 12.0f, 0.0f));
        addView(m91Var, b1f.c(-2.0f, -1));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.d = frameLayout;
        pfb pfbVar = new pfb(getContext(), e83Var);
        this.e = pfbVar;
        pfbVar.s0 = true;
        pfbVar.setTranslationY(am.M(8.0f));
        frameLayout.addView(pfbVar, b1f.d(-1, -1.0f, 87, 0.0f, 0.0f, 0.0f, 64.0f));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(2131232373);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        frameLayout.addView(imageView2, b1f.d(28, 28.0f, 85, 0.0f, 0.0f, 12.0f, 16.0f));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        frameLayout2.setBackground(jwb.b0(am.M(22.0f), vo2.o(-16777216, 122)));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 18.0f);
        textView.setTextColor(1694498815);
        textView.setText(jh6.M0(2131745911, null));
        frameLayout2.addView(textView, b1f.d(-2, -2.0f, 19, 24.0f, 0.0f, 24.0f, 0.0f));
        ImageView imageView3 = new ImageView(activity);
        imageView3.setImageResource(2131231501);
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        frameLayout2.addView(imageView3, b1f.d(28, 28.0f, 21, 0.0f, 0.0f, 9.0f, 0.0f));
        frameLayout.addView(frameLayout2, b1f.d(-1, 44.0f, 87, 9.0f, 8.0f, 55.0f, 8.0f));
        addView(frameLayout, b1f.c(-1.0f, -1));
        m91Var.setAlpha(0.0f);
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
        this.e.b0.b(an.cloneSpans(new SpannableString(charSequence)), null, null, false, false);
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
