package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public abstract class uqb extends FrameLayout implements gs4 {
    public final tqb a;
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
    public yvc x;
    public yvc y;

    public uqb(Activity activity) {
        super(activity);
        tqb tqbVar = new tqb(this, activity);
        this.a = tqbVar;
        tqbVar.setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cm.o());
        textView.setTextColor(-1);
        textView.setText(on6.M0(2131744152, null));
        frameLayout.addView(textView, zdf.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        tqbVar.addView(frameLayout, zdf.s(-2, -1, 112, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final uqb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                uqb uqbVar = this.b;
                switch (b) {
                    case 0:
                        uqbVar.b(-1);
                        return;
                    case 1:
                        uqbVar.b(0);
                        return;
                    default:
                        uqbVar.b(1);
                        return;
                }
            }
        });
        nkf.a(frameLayout);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.d = frameLayout2;
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cm.o());
        textView2.setTextColor(-1);
        textView2.setText(on6.M0(2131744106, null));
        frameLayout2.addView(textView2, zdf.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        tqbVar.addView(frameLayout2, zdf.s(-2, -1, 112, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout2.setOnClickListener(new View.OnClickListener(this) {
            public final uqb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                uqb uqbVar = this.b;
                switch (b) {
                    case 0:
                        uqbVar.b(-1);
                        return;
                    case 1:
                        uqbVar.b(0);
                        return;
                    default:
                        uqbVar.b(1);
                        return;
                }
            }
        });
        nkf.a(frameLayout2);
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.f = frameLayout3;
        TextView textView3 = new TextView(activity);
        this.h = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(cm.o());
        textView3.setTextColor(-1);
        textView3.setText(on6.M0(2131743971, null));
        frameLayout3.addView(textView3, zdf.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        tqbVar.addView(frameLayout3, zdf.t(-2, -1, 112, 0, 0, 0, 0));
        frameLayout3.setOnClickListener(new View.OnClickListener(this) {
            public final uqb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                uqb uqbVar = this.b;
                switch (b) {
                    case 0:
                        uqbVar.b(-1);
                        return;
                    case 1:
                        uqbVar.b(0);
                        return;
                    default:
                        uqbVar.b(1);
                        return;
                }
            }
        });
        nkf.a(frameLayout3);
        addView(tqbVar, zdf.e(-2, -1, 113));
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
        ofFloat.addUpdateListener(new vha(this, (byte) 29));
        this.w.setDuration(320L);
        this.w.setInterpolator(i83.h);
        this.w.start();
    }

    public final void b(int i) {
        if (this.s != i) {
            a(i);
            yvc yvcVar = this.x;
            if (yvcVar != null) {
                yvcVar.a(Integer.valueOf(i));
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (((osb) this).H.H()) {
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
        this.c.setTextColor(lq2.f(f, -1, -16777216));
        this.e.setTextColor(lq2.f(f, -1, -16777216));
        this.h.setTextColor(lq2.f(f, -1, -16777216));
    }

    public void setOnSwitchModeListener(yvc yvcVar) {
        this.x = yvcVar;
    }

    public void setOnSwitchingModeListener(yvc yvcVar) {
        this.y = yvcVar;
    }
}
