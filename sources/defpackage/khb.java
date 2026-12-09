package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public abstract class khb extends FrameLayout implements yn4 {
    public final jhb a;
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
    public glc x;
    public glc y;

    public khb(Activity activity) {
        super(activity);
        jhb jhbVar = new jhb(this, activity);
        this.a = jhbVar;
        jhbVar.setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        textView.setTextColor(-1);
        textView.setText(kh6.M0(2131744218, null));
        frameLayout.addView(textView, k1f.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        jhbVar.addView(frameLayout, k1f.s(-2, -1, 112, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final khb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                khb khbVar = this.b;
                switch (b) {
                    case 0:
                        khbVar.b(-1);
                        return;
                    case 1:
                        khbVar.b(0);
                        return;
                    default:
                        khbVar.b(1);
                        return;
                }
            }
        });
        w7f.a(frameLayout);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.d = frameLayout2;
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setTextColor(-1);
        textView2.setText(kh6.M0(2131744172, null));
        frameLayout2.addView(textView2, k1f.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        jhbVar.addView(frameLayout2, k1f.s(-2, -1, 112, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout2.setOnClickListener(new View.OnClickListener(this) {
            public final khb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                khb khbVar = this.b;
                switch (b) {
                    case 0:
                        khbVar.b(-1);
                        return;
                    case 1:
                        khbVar.b(0);
                        return;
                    default:
                        khbVar.b(1);
                        return;
                }
            }
        });
        w7f.a(frameLayout2);
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.f = frameLayout3;
        TextView textView3 = new TextView(activity);
        this.h = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(bm.o());
        textView3.setTextColor(-1);
        textView3.setText(kh6.M0(2131744037, null));
        frameLayout3.addView(textView3, k1f.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        jhbVar.addView(frameLayout3, k1f.t(-2, -1, 112, 0, 0, 0, 0));
        frameLayout3.setOnClickListener(new View.OnClickListener(this) {
            public final khb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                khb khbVar = this.b;
                switch (b) {
                    case 0:
                        khbVar.b(-1);
                        return;
                    case 1:
                        khbVar.b(0);
                        return;
                    default:
                        khbVar.b(1);
                        return;
                }
            }
        });
        w7f.a(frameLayout3);
        addView(jhbVar, k1f.e(-2, -1, 113));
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
        ofFloat.addUpdateListener(new y8a(this, (byte) 29));
        this.w.setDuration(320L);
        this.w.setInterpolator(t63.h);
        this.w.start();
    }

    public final void b(int i) {
        if (this.s != i) {
            a(i);
            glc glcVar = this.x;
            if (glcVar != null) {
                glcVar.a(Integer.valueOf(i));
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (((djb) this).E.H()) {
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
        this.c.setTextColor(vo2.f(f, -1, -16777216));
        this.e.setTextColor(vo2.f(f, -1, -16777216));
        this.h.setTextColor(vo2.f(f, -1, -16777216));
    }

    public void setOnSwitchModeListener(glc glcVar) {
        this.x = glcVar;
    }

    public void setOnSwitchingModeListener(glc glcVar) {
        this.y = glcVar;
    }
}
