package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public abstract class seb extends FrameLayout implements in4 {
    public final reb a;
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
    public qic x;
    public qic y;

    public seb(Activity activity) {
        super(activity);
        reb rebVar = new reb(this, activity);
        this.a = rebVar;
        rebVar.setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(ol.o());
        textView.setTextColor(-1);
        textView.setText(pf6.M0(2131744271, null));
        frameLayout.addView(textView, tye.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        rebVar.addView(frameLayout, tye.s(-2, -1, 112, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final seb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                seb sebVar = this.b;
                switch (b) {
                    case 0:
                        sebVar.b(-1);
                        return;
                    case 1:
                        sebVar.b(0);
                        return;
                    default:
                        sebVar.b(1);
                        return;
                }
            }
        });
        e5f.a(frameLayout);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.d = frameLayout2;
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(ol.o());
        textView2.setTextColor(-1);
        textView2.setText(pf6.M0(2131744225, null));
        frameLayout2.addView(textView2, tye.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        rebVar.addView(frameLayout2, tye.s(-2, -1, 112, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout2.setOnClickListener(new View.OnClickListener(this) {
            public final seb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                seb sebVar = this.b;
                switch (b) {
                    case 0:
                        sebVar.b(-1);
                        return;
                    case 1:
                        sebVar.b(0);
                        return;
                    default:
                        sebVar.b(1);
                        return;
                }
            }
        });
        e5f.a(frameLayout2);
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.f = frameLayout3;
        TextView textView3 = new TextView(activity);
        this.h = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(ol.o());
        textView3.setTextColor(-1);
        textView3.setText(pf6.M0(2131744090, null));
        frameLayout3.addView(textView3, tye.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        rebVar.addView(frameLayout3, tye.t(-2, -1, 112, 0, 0, 0, 0));
        frameLayout3.setOnClickListener(new View.OnClickListener(this) {
            public final seb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                seb sebVar = this.b;
                switch (b) {
                    case 0:
                        sebVar.b(-1);
                        return;
                    case 1:
                        sebVar.b(0);
                        return;
                    default:
                        sebVar.b(1);
                        return;
                }
            }
        });
        e5f.a(frameLayout3);
        addView(rebVar, tye.e(-2, -1, 113));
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
        ofFloat.addUpdateListener(new dja(this, (byte) 21));
        this.w.setDuration(320L);
        this.w.setInterpolator(j63.h);
        this.w.start();
    }

    public final void b(int i) {
        if (this.s != i) {
            a(i);
            qic qicVar = this.x;
            if (qicVar != null) {
                qicVar.a(Integer.valueOf(i));
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (((lgb) this).E.H()) {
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
        this.c.setTextColor(lo2.f(f, -1, -16777216));
        this.e.setTextColor(lo2.f(f, -1, -16777216));
        this.h.setTextColor(lo2.f(f, -1, -16777216));
    }

    public void setOnSwitchModeListener(qic qicVar) {
        this.x = qicVar;
    }

    public void setOnSwitchingModeListener(qic qicVar) {
        this.y = qicVar;
    }
}
