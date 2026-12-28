package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public abstract class fhb extends FrameLayout implements hp4 {
    public final ehb a;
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
    public d8f x;
    public d8f y;

    public fhb(Activity activity) {
        super(activity);
        ehb ehbVar = new ehb(this, activity);
        this.a = ehbVar;
        ehbVar.setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(nm.o());
        textView.setTextColor(-1);
        textView.setText(ki6.M0(2131744081, null));
        frameLayout.addView(textView, nqh.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        ehbVar.addView(frameLayout, nqh.s(-2, -1, 112, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final fhb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                fhb fhbVar = this.b;
                switch (b) {
                    case 0:
                        fhbVar.b(-1);
                        return;
                    case 1:
                        fhbVar.b(0);
                        return;
                    default:
                        fhbVar.b(1);
                        return;
                }
            }
        });
        cxh.a(frameLayout);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.d = frameLayout2;
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(nm.o());
        textView2.setTextColor(-1);
        textView2.setText(ki6.M0(2131744035, null));
        frameLayout2.addView(textView2, nqh.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        ehbVar.addView(frameLayout2, nqh.s(-2, -1, 112, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout2.setOnClickListener(new View.OnClickListener(this) {
            public final fhb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                fhb fhbVar = this.b;
                switch (b) {
                    case 0:
                        fhbVar.b(-1);
                        return;
                    case 1:
                        fhbVar.b(0);
                        return;
                    default:
                        fhbVar.b(1);
                        return;
                }
            }
        });
        cxh.a(frameLayout2);
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.f = frameLayout3;
        TextView textView3 = new TextView(activity);
        this.h = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(nm.o());
        textView3.setTextColor(-1);
        textView3.setText(ki6.M0(2131743900, null));
        frameLayout3.addView(textView3, nqh.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        ehbVar.addView(frameLayout3, nqh.t(-2, -1, 112, 0, 0, 0, 0));
        frameLayout3.setOnClickListener(new View.OnClickListener(this) {
            public final fhb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                fhb fhbVar = this.b;
                switch (b) {
                    case 0:
                        fhbVar.b(-1);
                        return;
                    case 1:
                        fhbVar.b(0);
                        return;
                    default:
                        fhbVar.b(1);
                        return;
                }
            }
        });
        cxh.a(frameLayout3);
        addView(ehbVar, nqh.e(-2, -1, 113));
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
        ofFloat.addUpdateListener(new ogb(this, (byte) 1));
        this.w.setDuration(320L);
        this.w.setInterpolator(h63.h);
        this.w.start();
    }

    public final void b(int i) {
        if (this.s != i) {
            a(i);
            d8f d8fVar = this.x;
            if (d8fVar != null) {
                d8fVar.a(Integer.valueOf(i));
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (((uib) this).H.H()) {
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
        this.c.setTextColor(ro2.f(f, -1, -16777216));
        this.e.setTextColor(ro2.f(f, -1, -16777216));
        this.h.setTextColor(ro2.f(f, -1, -16777216));
    }

    public void setOnSwitchModeListener(d8f d8fVar) {
        this.x = d8fVar;
    }

    public void setOnSwitchingModeListener(d8f d8fVar) {
        this.y = d8fVar;
    }
}
