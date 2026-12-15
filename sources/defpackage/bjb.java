package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public abstract class bjb extends FrameLayout implements oo4 {
    public final ajb a;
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
    public zmc x;
    public zmc y;

    public bjb(Activity activity) {
        super(activity);
        ajb ajbVar = new ajb(this, activity);
        this.a = ajbVar;
        ajbVar.setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        textView.setTextColor(-1);
        textView.setText(ii6.M0(2131744188, null));
        frameLayout.addView(textView, j3f.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        ajbVar.addView(frameLayout, j3f.s(-2, -1, 112, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final bjb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                bjb bjbVar = this.b;
                switch (b) {
                    case 0:
                        bjbVar.b(-1);
                        return;
                    case 1:
                        bjbVar.b(0);
                        return;
                    default:
                        bjbVar.b(1);
                        return;
                }
            }
        });
        t9f.a(frameLayout);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.d = frameLayout2;
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setTextColor(-1);
        textView2.setText(ii6.M0(2131744142, null));
        frameLayout2.addView(textView2, j3f.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        ajbVar.addView(frameLayout2, j3f.s(-2, -1, 112, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout2.setOnClickListener(new View.OnClickListener(this) {
            public final bjb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                bjb bjbVar = this.b;
                switch (b) {
                    case 0:
                        bjbVar.b(-1);
                        return;
                    case 1:
                        bjbVar.b(0);
                        return;
                    default:
                        bjbVar.b(1);
                        return;
                }
            }
        });
        t9f.a(frameLayout2);
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.f = frameLayout3;
        TextView textView3 = new TextView(activity);
        this.h = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(bm.o());
        textView3.setTextColor(-1);
        textView3.setText(ii6.M0(2131744007, null));
        frameLayout3.addView(textView3, j3f.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        ajbVar.addView(frameLayout3, j3f.t(-2, -1, 112, 0, 0, 0, 0));
        frameLayout3.setOnClickListener(new View.OnClickListener(this) {
            public final bjb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                bjb bjbVar = this.b;
                switch (b) {
                    case 0:
                        bjbVar.b(-1);
                        return;
                    case 1:
                        bjbVar.b(0);
                        return;
                    default:
                        bjbVar.b(1);
                        return;
                }
            }
        });
        t9f.a(frameLayout3);
        addView(ajbVar, j3f.e(-2, -1, 113));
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
        ofFloat.addUpdateListener(new eaa(this, (byte) 28));
        this.w.setDuration(320L);
        this.w.setInterpolator(f73.h);
        this.w.start();
    }

    public final void b(int i) {
        if (this.s != i) {
            a(i);
            zmc zmcVar = this.x;
            if (zmcVar != null) {
                zmcVar.a(Integer.valueOf(i));
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (((ukb) this).E.H()) {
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
        this.c.setTextColor(hp2.f(f, -1, -16777216));
        this.e.setTextColor(hp2.f(f, -1, -16777216));
        this.h.setTextColor(hp2.f(f, -1, -16777216));
    }

    public void setOnSwitchModeListener(zmc zmcVar) {
        this.x = zmcVar;
    }

    public void setOnSwitchingModeListener(zmc zmcVar) {
        this.y = zmcVar;
    }
}
