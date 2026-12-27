package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public abstract class qsb extends FrameLayout implements ft4 {
    public final psb a;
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
    public qhe x;
    public qhe y;

    public qsb(Activity activity) {
        super(activity);
        psb psbVar = new psb(this, activity);
        this.a = psbVar;
        psbVar.setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(an.o());
        textView.setTextColor(-1);
        textView.setText(qo6.M0(2131744081, null));
        frameLayout.addView(textView, tzg.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        psbVar.addView(frameLayout, tzg.s(-2, -1, 112, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final qsb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                qsb qsbVar = this.b;
                switch (b) {
                    case 0:
                        qsbVar.b(-1);
                        return;
                    case 1:
                        qsbVar.b(0);
                        return;
                    default:
                        qsbVar.b(1);
                        return;
                }
            }
        });
        m6h.a(frameLayout);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.d = frameLayout2;
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(an.o());
        textView2.setTextColor(-1);
        textView2.setText(qo6.M0(2131744035, null));
        frameLayout2.addView(textView2, tzg.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        psbVar.addView(frameLayout2, tzg.s(-2, -1, 112, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout2.setOnClickListener(new View.OnClickListener(this) {
            public final qsb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                qsb qsbVar = this.b;
                switch (b) {
                    case 0:
                        qsbVar.b(-1);
                        return;
                    case 1:
                        qsbVar.b(0);
                        return;
                    default:
                        qsbVar.b(1);
                        return;
                }
            }
        });
        m6h.a(frameLayout2);
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.f = frameLayout3;
        TextView textView3 = new TextView(activity);
        this.h = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(an.o());
        textView3.setTextColor(-1);
        textView3.setText(qo6.M0(2131743900, null));
        frameLayout3.addView(textView3, tzg.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        psbVar.addView(frameLayout3, tzg.t(-2, -1, 112, 0, 0, 0, 0));
        frameLayout3.setOnClickListener(new View.OnClickListener(this) {
            public final qsb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                qsb qsbVar = this.b;
                switch (b) {
                    case 0:
                        qsbVar.b(-1);
                        return;
                    case 1:
                        qsbVar.b(0);
                        return;
                    default:
                        qsbVar.b(1);
                        return;
                }
            }
        });
        m6h.a(frameLayout3);
        addView(psbVar, tzg.e(-2, -1, 113));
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
        ofFloat.addUpdateListener(new yrb(this, (byte) 1));
        this.w.setDuration(320L);
        this.w.setInterpolator(d93.h);
        this.w.start();
    }

    public final void b(int i) {
        if (this.s != i) {
            a(i);
            qhe qheVar = this.x;
            if (qheVar != null) {
                qheVar.a(Integer.valueOf(i));
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (((iub) this).H.H()) {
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
        this.c.setTextColor(gr2.f(f, -1, -16777216));
        this.e.setTextColor(gr2.f(f, -1, -16777216));
        this.h.setTextColor(gr2.f(f, -1, -16777216));
    }

    public void setOnSwitchModeListener(qhe qheVar) {
        this.x = qheVar;
    }

    public void setOnSwitchingModeListener(qhe qheVar) {
        this.y = qheVar;
    }
}
