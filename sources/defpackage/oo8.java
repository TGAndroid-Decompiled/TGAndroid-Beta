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
public final class oo8 extends FrameLayout {
    public final int a;
    public int b;
    public final c81 c;
    public final FrameLayout d;
    public final v9b e;
    public boolean f;
    public boolean h;

    public oo8(Activity activity, int i, g63 g63Var) {
        super(activity);
        this.b = 1;
        this.f = false;
        this.h = false;
        this.a = i;
        TLRPC.User f = pdc.h(i).f();
        c81 c81Var = new c81(this, getContext());
        this.c = c81Var;
        j88 j88Var = new j88(getContext(), null);
        mb0 mb0Var = j88Var.a;
        mb0Var.getAvatarDrawable().q(f);
        mb0Var.g(f, mb0Var.getAvatarDrawable());
        String r = cec.r(f);
        ff0 ff0Var = j88Var.b;
        ff0Var.l(yv3.m(r, ff0Var.getPaint().getFontMetricsInt(), false, null, 0), false);
        j88Var.b(sc6.M0(2131745717, null), false);
        c81Var.addView(j88Var, que.d(-1, -2.0f, 55, 0.0f, 17.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setImageDrawable(getContext().getResources().getDrawable(2131231275).mutate());
        imageView.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        c81Var.addView(imageView, que.d(40, 40.0f, 53, 12.0f, 15.0f, 12.0f, 0.0f));
        addView(c81Var, que.c(-2.0f, -1));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.d = frameLayout;
        v9b v9bVar = new v9b(getContext(), g63Var);
        this.e = v9bVar;
        v9bVar.s0 = true;
        v9bVar.setTranslationY(gl.M(8.0f));
        frameLayout.addView(v9bVar, que.d(-1, -1.0f, 87, 0.0f, 0.0f, 0.0f, 64.0f));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(2131232371);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        frameLayout.addView(imageView2, que.d(28, 28.0f, 85, 0.0f, 0.0f, 12.0f, 16.0f));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        frameLayout2.setBackground(pqb.b0(gl.M(22.0f), en2.o(-16777216, 122)));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 18.0f);
        textView.setTextColor(1694498815);
        textView.setText(sc6.M0(2131745974, null));
        frameLayout2.addView(textView, que.d(-2, -2.0f, 19, 24.0f, 0.0f, 24.0f, 0.0f));
        ImageView imageView3 = new ImageView(activity);
        imageView3.setImageResource(2131231501);
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        frameLayout2.addView(imageView3, que.d(28, 28.0f, 21, 0.0f, 0.0f, 9.0f, 0.0f));
        frameLayout.addView(frameLayout2, que.d(-1, 44.0f, 87, 9.0f, 8.0f, 55.0f, 8.0f));
        addView(frameLayout, que.c(-1.0f, -1));
        c81Var.setAlpha(0.0f);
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
        this.e.b0.b(gm.cloneSpans(new SpannableString(charSequence)), null, null, false, false);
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
