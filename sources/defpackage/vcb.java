package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public abstract class vcb extends FrameLayout implements rl4 {
    public final ucb a;
    public final FrameLayout b;
    public final TextView c;
    public final FrameLayout d;
    public final TextView e;
    public final FrameLayout f;
    public final TextView h;
    public float n;
    public float r;
    public int s;
    public ValueAnimator w;
    public ngc x;
    public ngc y;

    public vcb(Activity activity) {
        super(activity);
        ucb ucbVar = new ucb(this, activity);
        this.a = ucbVar;
        ucbVar.setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(hl.o());
        textView.setTextColor(-1);
        textView.setText(xd6.M0(2131744277, null));
        frameLayout.addView(textView, rwe.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        ucbVar.addView(frameLayout, rwe.s(-2, -1, 112, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final vcb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                vcb vcbVar = this.b;
                switch (b) {
                    case 0:
                        vcbVar.b(-1);
                        return;
                    case 1:
                        vcbVar.b(0);
                        return;
                    default:
                        vcbVar.b(1);
                        return;
                }
            }
        });
        c3f.a(frameLayout);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.d = frameLayout2;
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(hl.o());
        textView2.setTextColor(-1);
        textView2.setText(xd6.M0(2131744231, null));
        frameLayout2.addView(textView2, rwe.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        ucbVar.addView(frameLayout2, rwe.s(-2, -1, 112, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout2.setOnClickListener(new View.OnClickListener(this) {
            public final vcb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                vcb vcbVar = this.b;
                switch (b) {
                    case 0:
                        vcbVar.b(-1);
                        return;
                    case 1:
                        vcbVar.b(0);
                        return;
                    default:
                        vcbVar.b(1);
                        return;
                }
            }
        });
        c3f.a(frameLayout2);
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.f = frameLayout3;
        TextView textView3 = new TextView(activity);
        this.h = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(hl.o());
        textView3.setTextColor(-1);
        textView3.setText(xd6.M0(2131744096, null));
        frameLayout3.addView(textView3, rwe.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        ucbVar.addView(frameLayout3, rwe.t(-2, -1, 112, 0, 0, 0, 0));
        frameLayout3.setOnClickListener(new View.OnClickListener(this) {
            public final vcb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                vcb vcbVar = this.b;
                switch (b) {
                    case 0:
                        vcbVar.b(-1);
                        return;
                    case 1:
                        vcbVar.b(0);
                        return;
                    default:
                        vcbVar.b(1);
                        return;
                }
            }
        });
        c3f.a(frameLayout3);
        addView(ucbVar, rwe.e(-2, -1, 113));
    }

    public final void a(int i) {
        if (this.s == i) {
            return;
        }
        this.s = i;
        ValueAnimator valueAnimator = this.w;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.r, i);
        this.w = ofFloat;
        ofFloat.addUpdateListener(new opa(this, (byte) 17));
        this.w.setDuration(320L);
        this.w.setInterpolator(v43.h);
        this.w.start();
    }

    public final void b(int i) {
        if (this.s != i) {
            a(i);
            ngc ngcVar = this.x;
            if (ngcVar != null) {
                ngcVar.a(Integer.valueOf(i));
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (((neb) this).E.H()) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override
    public void setInvert(float f) {
        this.n = f;
        this.c.setTextColor(fn2.f(f, -1, -16777216));
        this.e.setTextColor(fn2.f(f, -1, -16777216));
        this.h.setTextColor(fn2.f(f, -1, -16777216));
    }

    public void setOnSwitchModeListener(ngc ngcVar) {
        this.x = ngcVar;
    }

    public void setOnSwitchingModeListener(ngc ngcVar) {
        this.y = ngcVar;
    }
}
