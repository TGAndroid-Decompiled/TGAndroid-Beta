package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public abstract class ggb extends FrameLayout implements sn4 {
    public final fgb a;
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
    public fkc x;
    public fkc y;

    public ggb(Activity activity) {
        super(activity);
        fgb fgbVar = new fgb(this, activity);
        this.a = fgbVar;
        fgbVar.setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pl.o());
        textView.setTextColor(-1);
        textView.setText(ag6.M0(2131744226, null));
        frameLayout.addView(textView, j0f.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        fgbVar.addView(frameLayout, j0f.s(-2, -1, 112, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final ggb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ggb ggbVar = this.b;
                switch (b) {
                    case 0:
                        ggbVar.b(-1);
                        return;
                    case 1:
                        ggbVar.b(0);
                        return;
                    default:
                        ggbVar.b(1);
                        return;
                }
            }
        });
        x6f.a(frameLayout);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.d = frameLayout2;
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pl.o());
        textView2.setTextColor(-1);
        textView2.setText(ag6.M0(2131744180, null));
        frameLayout2.addView(textView2, j0f.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        fgbVar.addView(frameLayout2, j0f.s(-2, -1, 112, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout2.setOnClickListener(new View.OnClickListener(this) {
            public final ggb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ggb ggbVar = this.b;
                switch (b) {
                    case 0:
                        ggbVar.b(-1);
                        return;
                    case 1:
                        ggbVar.b(0);
                        return;
                    default:
                        ggbVar.b(1);
                        return;
                }
            }
        });
        x6f.a(frameLayout2);
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.f = frameLayout3;
        TextView textView3 = new TextView(activity);
        this.h = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(pl.o());
        textView3.setTextColor(-1);
        textView3.setText(ag6.M0(2131744045, null));
        frameLayout3.addView(textView3, j0f.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        fgbVar.addView(frameLayout3, j0f.t(-2, -1, 112, 0, 0, 0, 0));
        frameLayout3.setOnClickListener(new View.OnClickListener(this) {
            public final ggb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ggb ggbVar = this.b;
                switch (b) {
                    case 0:
                        ggbVar.b(-1);
                        return;
                    case 1:
                        ggbVar.b(0);
                        return;
                    default:
                        ggbVar.b(1);
                        return;
                }
            }
        });
        x6f.a(frameLayout3);
        addView(fgbVar, j0f.e(-2, -1, 113));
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
        ofFloat.addUpdateListener(new saa(this, (byte) 25));
        this.w.setDuration(320L);
        this.w.setInterpolator(j63.h);
        this.w.start();
    }

    public final void b(int i) {
        if (this.s != i) {
            a(i);
            fkc fkcVar = this.x;
            if (fkcVar != null) {
                fkcVar.a(Integer.valueOf(i));
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (((yhb) this).E.H()) {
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
        this.c.setTextColor(mo2.f(f, -1, -16777216));
        this.e.setTextColor(mo2.f(f, -1, -16777216));
        this.h.setTextColor(mo2.f(f, -1, -16777216));
    }

    public void setOnSwitchModeListener(fkc fkcVar) {
        this.x = fkcVar;
    }

    public void setOnSwitchingModeListener(fkc fkcVar) {
        this.y = fkcVar;
    }
}
