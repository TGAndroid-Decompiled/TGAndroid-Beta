package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public abstract class vbb extends FrameLayout implements ul4 {
    public final ubb a;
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
    public rfc x;
    public rfc y;

    public vbb(Activity activity) {
        super(activity);
        ubb ubbVar = new ubb(this, activity);
        this.a = ubbVar;
        ubbVar.setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(hm.o());
        textView.setTextColor(-1);
        textView.setText(nd6.M0(2131744253, null));
        frameLayout.addView(textView, dve.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        ubbVar.addView(frameLayout, dve.s(-2, -1, 112, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final vbb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                vbb vbbVar = this.b;
                switch (b) {
                    case 0:
                        vbbVar.b(-1);
                        return;
                    case 1:
                        vbbVar.b(0);
                        return;
                    default:
                        vbbVar.b(1);
                        return;
                }
            }
        });
        s1f.a(frameLayout);
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.d = frameLayout2;
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(hm.o());
        textView2.setTextColor(-1);
        textView2.setText(nd6.M0(2131744207, null));
        frameLayout2.addView(textView2, dve.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        ubbVar.addView(frameLayout2, dve.s(-2, -1, 112, 0.0f, 0.0f, 6.66f, 0.0f));
        frameLayout2.setOnClickListener(new View.OnClickListener(this) {
            public final vbb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                vbb vbbVar = this.b;
                switch (b) {
                    case 0:
                        vbbVar.b(-1);
                        return;
                    case 1:
                        vbbVar.b(0);
                        return;
                    default:
                        vbbVar.b(1);
                        return;
                }
            }
        });
        s1f.a(frameLayout2);
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.f = frameLayout3;
        TextView textView3 = new TextView(activity);
        this.h = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(hm.o());
        textView3.setTextColor(-1);
        textView3.setText(nd6.M0(2131744072, null));
        frameLayout3.addView(textView3, dve.d(-2, -2.0f, 80, 16.0f, 0.0f, 16.0f, 7.0f));
        ubbVar.addView(frameLayout3, dve.t(-2, -1, 112, 0, 0, 0, 0));
        frameLayout3.setOnClickListener(new View.OnClickListener(this) {
            public final vbb b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                vbb vbbVar = this.b;
                switch (b) {
                    case 0:
                        vbbVar.b(-1);
                        return;
                    case 1:
                        vbbVar.b(0);
                        return;
                    default:
                        vbbVar.b(1);
                        return;
                }
            }
        });
        s1f.a(frameLayout3);
        addView(ubbVar, dve.e(-2, -1, 113));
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
        ofFloat.addUpdateListener(new pia(this, (byte) 19));
        this.w.setDuration(320L);
        this.w.setInterpolator(r53.h);
        this.w.start();
    }

    public final void b(int i) {
        if (this.s != i) {
            a(i);
            rfc rfcVar = this.x;
            if (rfcVar != null) {
                rfcVar.a(Integer.valueOf(i));
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (((pdb) this).E.H()) {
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
        this.c.setTextColor(co2.f(f, -1, -16777216));
        this.e.setTextColor(co2.f(f, -1, -16777216));
        this.h.setTextColor(co2.f(f, -1, -16777216));
    }

    public void setOnSwitchModeListener(rfc rfcVar) {
        this.x = rfcVar;
    }

    public void setOnSwitchingModeListener(rfc rfcVar) {
        this.y = rfcVar;
    }
}
