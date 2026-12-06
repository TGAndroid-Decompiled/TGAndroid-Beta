package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public abstract class pgb extends FrameLayout implements tn4 {
    public final ogb a;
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
    public mkc x;
    public mkc y;

    public pgb(Activity activity) {
        super(activity);
        ogb ogbVar = new ogb(this, activity);
        this.a = ogbVar;
        ogbVar.setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(ul.o());
        textView.setTextColor(-1);
        textView.setText(fg6.M0(2131744227, null));
        frameLayout.addView(textView, n0f.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        ogbVar.addView(frameLayout, n0f.s(-2, -1, 112, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final pgb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                pgb pgbVar = this.b;
                switch (b) {
                    case 0:
                        pgbVar.b(-1);
                        return;
                    case 1:
                        pgbVar.b(0);
                        return;
                    default:
                        pgbVar.b(1);
                        return;
                }
            }
        });
        b7f.a(frameLayout);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.d = frameLayout2;
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(ul.o());
        textView2.setTextColor(-1);
        textView2.setText(fg6.M0(2131744181, null));
        frameLayout2.addView(textView2, n0f.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        ogbVar.addView(frameLayout2, n0f.s(-2, -1, 112, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout2.setOnClickListener(new View.OnClickListener(this) {
            public final pgb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                pgb pgbVar = this.b;
                switch (b) {
                    case 0:
                        pgbVar.b(-1);
                        return;
                    case 1:
                        pgbVar.b(0);
                        return;
                    default:
                        pgbVar.b(1);
                        return;
                }
            }
        });
        b7f.a(frameLayout2);
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.f = frameLayout3;
        TextView textView3 = new TextView(activity);
        this.h = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(ul.o());
        textView3.setTextColor(-1);
        textView3.setText(fg6.M0(2131744046, null));
        frameLayout3.addView(textView3, n0f.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        ogbVar.addView(frameLayout3, n0f.t(-2, -1, 112, 0, 0, 0, 0));
        frameLayout3.setOnClickListener(new View.OnClickListener(this) {
            public final pgb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                pgb pgbVar = this.b;
                switch (b) {
                    case 0:
                        pgbVar.b(-1);
                        return;
                    case 1:
                        pgbVar.b(0);
                        return;
                    default:
                        pgbVar.b(1);
                        return;
                }
            }
        });
        b7f.a(frameLayout3);
        addView(ogbVar, n0f.e(-2, -1, 113));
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
        ofFloat.addUpdateListener(new dba(this, (byte) 25));
        this.w.setDuration(320L);
        this.w.setInterpolator(n63.h);
        this.w.start();
    }

    public final void b(int i) {
        if (this.s != i) {
            a(i);
            mkc mkcVar = this.x;
            if (mkcVar != null) {
                mkcVar.a(Integer.valueOf(i));
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (((hib) this).E.H()) {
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
        this.c.setTextColor(qo2.f(f, -1, -16777216));
        this.e.setTextColor(qo2.f(f, -1, -16777216));
        this.h.setTextColor(qo2.f(f, -1, -16777216));
    }

    public void setOnSwitchModeListener(mkc mkcVar) {
        this.x = mkcVar;
    }

    public void setOnSwitchingModeListener(mkc mkcVar) {
        this.y = mkcVar;
    }
}
