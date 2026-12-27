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
public final class k39 extends FrameLayout {
    public final int a;
    public int b;
    public final za1 c;
    public final FrameLayout d;
    public final qqb e;
    public boolean f;
    public boolean h;

    public k39(Activity activity, int i, ua3 ua3Var) {
        super(activity);
        this.b = 1;
        this.f = false;
        this.h = false;
        this.a = i;
        TLRPC.User f = mfe.h(i).f();
        za1 za1Var = new za1(this, getContext());
        this.c = za1Var;
        cn8 cn8Var = new cn8(getContext(), null);
        ee0 ee0Var = cn8Var.a;
        ee0Var.getAvatarDrawable().q(f);
        ee0Var.g(f, ee0Var.getAvatarDrawable());
        String r = zfe.r(f);
        xh0 xh0Var = cn8Var.b;
        xh0Var.l(p24.m(r, xh0Var.getPaint().getFontMetricsInt(), false, null, 0), false);
        cn8Var.b(qo6.M0(2131745559, null), false);
        za1Var.addView(cn8Var, tzg.d(-1, -2.0f, 55, 0.0f, 17.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setImageDrawable(getContext().getResources().getDrawable(2131231278).mutate());
        imageView.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        za1Var.addView(imageView, tzg.d(40, 40.0f, 53, 12.0f, 15.0f, 12.0f, 0.0f));
        addView(za1Var, tzg.c(-2.0f, -1));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.d = frameLayout;
        qqb qqbVar = new qqb(getContext(), ua3Var);
        this.e = qqbVar;
        qqbVar.v0 = true;
        qqbVar.setTranslationY(an.M(8.0f));
        frameLayout.addView(qqbVar, tzg.d(-1, -1.0f, 87, 0.0f, 0.0f, 0.0f, 64.0f));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(2131232378);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        frameLayout.addView(imageView2, tzg.d(28, 28.0f, 85, 0.0f, 0.0f, 12.0f, 16.0f));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        frameLayout2.setBackground(ord.Z(an.M(22.0f), gr2.p(-16777216, 122)));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 18.0f);
        textView.setTextColor(1694498815);
        textView.setText(qo6.M0(2131745817, null));
        frameLayout2.addView(textView, tzg.d(-2, -2.0f, 19, 24.0f, 0.0f, 24.0f, 0.0f));
        ImageView imageView3 = new ImageView(activity);
        imageView3.setImageResource(2131231504);
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        frameLayout2.addView(imageView3, tzg.d(28, 28.0f, 21, 0.0f, 0.0f, 9.0f, 0.0f));
        frameLayout.addView(frameLayout2, tzg.d(-1, 44.0f, 87, 9.0f, 8.0f, 55.0f, 8.0f));
        addView(frameLayout, tzg.c(-1.0f, -1));
        za1Var.setAlpha(0.0f);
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
        this.e.e0.b(ao.cloneSpans(new SpannableString(charSequence)), null, null, false, false);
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
