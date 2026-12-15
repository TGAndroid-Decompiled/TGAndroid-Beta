package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public abstract class rib extends FrameLayout implements lo4 {
    public final qib a;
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
    public qmc x;
    public qmc y;

    public rib(Activity activity) {
        super(activity);
        qib qibVar = new qib(this, activity);
        this.a = qibVar;
        qibVar.setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        textView.setTextColor(-1);
        textView.setText(fi6.M0(2131744188, null));
        frameLayout.addView(textView, x2f.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        qibVar.addView(frameLayout, x2f.s(-2, -1, 112, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final rib b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                rib ribVar = this.b;
                switch (b) {
                    case 0:
                        ribVar.b(-1);
                        return;
                    case 1:
                        ribVar.b(0);
                        return;
                    default:
                        ribVar.b(1);
                        return;
                }
            }
        });
        h9f.a(frameLayout);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.d = frameLayout2;
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setTextColor(-1);
        textView2.setText(fi6.M0(2131744142, null));
        frameLayout2.addView(textView2, x2f.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        qibVar.addView(frameLayout2, x2f.s(-2, -1, 112, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout2.setOnClickListener(new View.OnClickListener(this) {
            public final rib b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                rib ribVar = this.b;
                switch (b) {
                    case 0:
                        ribVar.b(-1);
                        return;
                    case 1:
                        ribVar.b(0);
                        return;
                    default:
                        ribVar.b(1);
                        return;
                }
            }
        });
        h9f.a(frameLayout2);
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.f = frameLayout3;
        TextView textView3 = new TextView(activity);
        this.h = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(bm.o());
        textView3.setTextColor(-1);
        textView3.setText(fi6.M0(2131744007, null));
        frameLayout3.addView(textView3, x2f.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        qibVar.addView(frameLayout3, x2f.t(-2, -1, 112, 0, 0, 0, 0));
        frameLayout3.setOnClickListener(new View.OnClickListener(this) {
            public final rib b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                rib ribVar = this.b;
                switch (b) {
                    case 0:
                        ribVar.b(-1);
                        return;
                    case 1:
                        ribVar.b(0);
                        return;
                    default:
                        ribVar.b(1);
                        return;
                }
            }
        });
        h9f.a(frameLayout3);
        addView(qibVar, x2f.e(-2, -1, 113));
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
        ofFloat.addUpdateListener(new aaa(this, (byte) 28));
        this.w.setDuration(320L);
        this.w.setInterpolator(f73.h);
        this.w.start();
    }

    public final void b(int i) {
        if (this.s != i) {
            a(i);
            qmc qmcVar = this.x;
            if (qmcVar != null) {
                qmcVar.a(Integer.valueOf(i));
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (((kkb) this).E.H()) {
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

    public void setOnSwitchModeListener(qmc qmcVar) {
        this.x = qmcVar;
    }

    public void setOnSwitchingModeListener(qmc qmcVar) {
        this.y = qmcVar;
    }
}
