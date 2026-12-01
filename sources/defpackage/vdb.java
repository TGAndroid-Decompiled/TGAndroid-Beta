package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public abstract class vdb extends FrameLayout implements om4 {
    public final udb a;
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
    public phc x;
    public phc y;

    public vdb(Activity activity) {
        super(activity);
        udb udbVar = new udb(this, activity);
        this.a = udbVar;
        udbVar.setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o());
        textView.setTextColor(-1);
        textView.setText(ue6.M0(2131744277, null));
        frameLayout.addView(textView, rxe.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        udbVar.addView(frameLayout, rxe.s(-2, -1, 112, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final vdb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                vdb vdbVar = this.b;
                switch (b) {
                    case 0:
                        vdbVar.b(-1);
                        return;
                    case 1:
                        vdbVar.b(0);
                        return;
                    default:
                        vdbVar.b(1);
                        return;
                }
            }
        });
        c4f.a(frameLayout);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.d = frameLayout2;
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(gl.o());
        textView2.setTextColor(-1);
        textView2.setText(ue6.M0(2131744231, null));
        frameLayout2.addView(textView2, rxe.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        udbVar.addView(frameLayout2, rxe.s(-2, -1, 112, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout2.setOnClickListener(new View.OnClickListener(this) {
            public final vdb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                vdb vdbVar = this.b;
                switch (b) {
                    case 0:
                        vdbVar.b(-1);
                        return;
                    case 1:
                        vdbVar.b(0);
                        return;
                    default:
                        vdbVar.b(1);
                        return;
                }
            }
        });
        c4f.a(frameLayout2);
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.f = frameLayout3;
        TextView textView3 = new TextView(activity);
        this.h = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(gl.o());
        textView3.setTextColor(-1);
        textView3.setText(ue6.M0(2131744096, null));
        frameLayout3.addView(textView3, rxe.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        udbVar.addView(frameLayout3, rxe.t(-2, -1, 112, 0, 0, 0, 0));
        frameLayout3.setOnClickListener(new View.OnClickListener(this) {
            public final vdb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                vdb vdbVar = this.b;
                switch (b) {
                    case 0:
                        vdbVar.b(-1);
                        return;
                    case 1:
                        vdbVar.b(0);
                        return;
                    default:
                        vdbVar.b(1);
                        return;
                }
            }
        });
        c4f.a(frameLayout3);
        addView(udbVar, rxe.e(-2, -1, 113));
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
        ofFloat.addUpdateListener(new jia(this, (byte) 21));
        this.w.setDuration(320L);
        this.w.setInterpolator(q53.h);
        this.w.start();
    }

    public final void b(int i) {
        if (this.s != i) {
            a(i);
            phc phcVar = this.x;
            if (phcVar != null) {
                phcVar.a(Integer.valueOf(i));
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (((ofb) this).E.H()) {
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
        this.c.setTextColor(yn2.f(f, -1, -16777216));
        this.e.setTextColor(yn2.f(f, -1, -16777216));
        this.h.setTextColor(yn2.f(f, -1, -16777216));
    }

    public void setOnSwitchModeListener(phc phcVar) {
        this.x = phcVar;
    }

    public void setOnSwitchingModeListener(phc phcVar) {
        this.y = phcVar;
    }
}
