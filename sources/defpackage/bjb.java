package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public abstract class bjb extends FrameLayout implements ip4 {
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
    public ubf x;
    public ubf y;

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
        textView.setTypeface(nm.o());
        textView.setTextColor(-1);
        textView.setText(fj6.M0(2131744047, null));
        frameLayout.addView(textView, euh.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        ajbVar.addView(frameLayout, euh.s(-2, -1, 112, 0.0f, 0.0f, 6.66f, 0.0f));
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
        u0i.a(frameLayout);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.d = frameLayout2;
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(nm.o());
        textView2.setTextColor(-1);
        textView2.setText(fj6.M0(2131744001, null));
        frameLayout2.addView(textView2, euh.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        ajbVar.addView(frameLayout2, euh.s(-2, -1, 112, 0.0f, 0.0f, 6.66f, 0.0f));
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
        u0i.a(frameLayout2);
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.f = frameLayout3;
        TextView textView3 = new TextView(activity);
        this.h = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(nm.o());
        textView3.setTextColor(-1);
        textView3.setText(fj6.M0(2131743866, null));
        frameLayout3.addView(textView3, euh.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        ajbVar.addView(frameLayout3, euh.t(-2, -1, 112, 0, 0, 0, 0));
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
        u0i.a(frameLayout3);
        addView(ajbVar, euh.e(-2, -1, 113));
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
        ofFloat.addUpdateListener(new jib(this, (byte) 1));
        this.w.setDuration(320L);
        this.w.setInterpolator(i63.h);
        this.w.start();
    }

    public final void b(int i) {
        if (this.s != i) {
            a(i);
            ubf ubfVar = this.x;
            if (ubfVar != null) {
                ubfVar.a(Integer.valueOf(i));
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (((pkb) this).H.H()) {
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
        this.c.setTextColor(so2.f(f, -1, -16777216));
        this.e.setTextColor(so2.f(f, -1, -16777216));
        this.h.setTextColor(so2.f(f, -1, -16777216));
    }

    public void setOnSwitchModeListener(ubf ubfVar) {
        this.x = ubfVar;
    }

    public void setOnSwitchingModeListener(ubf ubfVar) {
        this.y = ubfVar;
    }
}
