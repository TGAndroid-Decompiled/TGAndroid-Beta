package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;
public abstract class nz8 extends LinearLayout {
    public boolean H;
    public boolean I;
    public boolean J;
    public final wue a;
    public final TextView b;
    public final TextView[] c;
    public final ImageView d;
    public final FrameLayout e;
    public final ViewGroup[] f;
    public final TextView[] h;
    public final TextView[][] n;
    public final lj2 r;
    public final FrameLayout s;
    public final LinearLayout w;
    public int x;
    public int y;

    public nz8(Context context, wue wueVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        this.c = new TextView[2];
        this.f = new ViewGroup[7];
        this.h = new TextView[7];
        this.n = new TextView[7];
        this.x = 1;
        this.y = 0;
        this.H = true;
        this.a = wueVar;
        setOrientation(1);
        setClipChildren(false);
        int i8 = 0;
        for (int i9 = 7; i8 < i9; i9 = 7) {
            if (i8 == 0) {
                ViewGroup yi8Var = new yi8(context, (byte) 5);
                yi8Var.setMinimumHeight(pm.M(60.0f));
                TextView textView = new TextView(context);
                this.b = textView;
                if (rf6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                textView.setGravity(i3);
                textView.setTextSize(1, 16.0f);
                yi8Var.addView(textView, g2i.i(-1.0f, -2.0f, 8388659, 0.0f, 9.33f, 0.0f, 0.0f));
                this.h[i8] = new TextView(context);
                TextView textView2 = this.h[i8];
                if (rf6.a0) {
                    i4 = 5;
                } else {
                    i4 = 3;
                }
                textView2.setGravity(i4);
                this.h[i8].setTextSize(1, 13.0f);
                bwe.X(this.h[i8], ave.t6, wueVar);
                yi8Var.addView(this.h[i8], g2i.i(-2.0f, -2.0f, 8388659, 0.0f, 33.0f, 0.0f, 10.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                this.w = linearLayout;
                linearLayout.setOrientation(1);
                this.s = new FrameLayout(context);
                this.n[i8] = new TextView[2];
                for (int i10 = 0; i10 < 2; i10++) {
                    this.n[i8][i10] = new TextView(context);
                    this.n[i8][i10].setTextSize(1, 14.0f);
                    bwe.X(this.n[i8][i10], ave.t6, wueVar);
                    TextView textView3 = this.n[i8][i10];
                    if (rf6.a0) {
                        i7 = 3;
                    } else {
                        i7 = 5;
                    }
                    textView3.setGravity(i7);
                    this.s.addView(this.n[i8][i10], g2i.i(-1.0f, -1.0f, 119, 0.0f, 0.0f, 20.0f, 0.0f));
                }
                for (int i11 = 0; i11 < 2; i11++) {
                    this.c[i11] = new TextView(context);
                    this.c[i11].setTextSize(1, 14.0f);
                    bwe.X(this.c[i11], ave.t6, wueVar);
                    TextView textView4 = this.c[i11];
                    if (rf6.a0) {
                        i6 = 3;
                    } else {
                        i6 = 5;
                    }
                    textView4.setGravity(i6);
                    this.s.addView(this.c[i11], g2i.i(-1.0f, -1.0f, 119, 0.0f, 0.0f, 20.0f, 0.0f));
                }
                ImageView imageView = new ImageView(context);
                this.d = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setScaleX(0.6f);
                imageView.setScaleY(0.6f);
                imageView.setImageResource(2131230875);
                bwe.s(imageView, ave.t6, wueVar, PorterDuff.Mode.SRC_IN);
                this.s.addView(imageView, g2i.h(20.0f, 20.0f, 8388629));
                this.w.addView(this.s, new LinearLayout.LayoutParams(g2i.z(-1.0f), g2i.z(-1.0f), Gravity.getAbsoluteGravity(119, rf6.a0 ? 1 : 0)));
                lj2 lj2Var = new lj2(context);
                this.r = lj2Var;
                lj2Var.getDrawable().M = true;
                lj2Var.setTextSize(pm.M(13.0f));
                lj2Var.setPadding(pm.M(6.0f), 0, pm.M(6.0f), 0);
                if (rf6.a0) {
                    i5 = 3;
                } else {
                    i5 = 5;
                }
                lj2Var.setGravity(i5);
                int M = pm.M(8.0f);
                int i12 = ave.i6;
                int u0 = ave.u0(i12, wueVar);
                RectF rectF = ProfileActivity.o7;
                int q1 = ave.q1(0.1f, u0);
                int q12 = ave.q1(0.22f, ave.u0(i12, wueVar));
                lj2Var.setBackground(ave.h0(M, M, M, M, q1, q12, q12));
                lj2Var.setTextColor(ave.u0(i12, wueVar));
                lj2Var.getDrawable().B = 0.6f;
                lj2Var.setVisibility(8);
                this.w.addView(lj2Var, g2i.u(-1.0f, 17.0f, 8388613, 0.0f, 4.0f, 18.0f, 0.0f));
                FrameLayout frameLayout = new FrameLayout(context);
                this.e = frameLayout;
                frameLayout.addView(this.w, g2i.i(-1.0f, -2.0f, 8388693, 0.0f, 0.0f, 0.0f, 0.0f));
                yi8Var.addView(frameLayout, g2i.i(-1.0f, -2.0f, 8388693, 0.0f, 0.0f, 0.0f, 12.0f));
                this.f[i8] = yi8Var;
                addView(yi8Var, g2i.i(-1.0f, -2.0f, 51, 18.0f, 0.0f, 8.0f, 0.0f));
            } else {
                ViewGroup j = dd8.j(context, 0);
                this.h[i8] = new TextView(context);
                this.h[i8].setTextSize(1, 14.0f);
                bwe.X(this.h[i8], ave.A6, wueVar);
                TextView textView5 = this.h[i8];
                if (rf6.a0) {
                    i = 5;
                } else {
                    i = 3;
                }
                textView5.setGravity(i);
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.n[i8] = new TextView[2];
                for (int i13 = 0; i13 < 2; i13++) {
                    this.n[i8][i13] = new TextView(context);
                    this.n[i8][i13].setTextSize(1, 14.0f);
                    bwe.X(this.n[i8][i13], ave.t6, wueVar);
                    TextView textView6 = this.n[i8][i13];
                    if (rf6.a0) {
                        i2 = 3;
                    } else {
                        i2 = 5;
                    }
                    textView6.setGravity(i2);
                    frameLayout2.addView(this.n[i8][i13], g2i.e(-1, -1, 119));
                }
                if (rf6.a0) {
                    j.addView(frameLayout2, g2i.r(-2, -1, 51));
                    j.addView(this.h[i8], g2i.r(-1, -1, 53));
                } else {
                    j.addView(this.h[i8], g2i.r(-2, -1, 51));
                    j.addView(frameLayout2, g2i.r(-1, -1, 53));
                }
                this.f[i8] = j;
                if (i8 == 1) {
                    f = 1.0f;
                } else {
                    f = 11.66f;
                }
                float f3 = f;
                if (i8 == 6) {
                    f2 = 16.66f;
                } else {
                    f2 = 0.0f;
                }
                addView(j, g2i.u(-1.0f, -2.0f, 51, 18.0f, f3, 28.0f, f2));
            }
            i8++;
        }
        setWillNotDraw(false);
    }

    public final void a(defpackage.rnb r29, boolean r30, boolean r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nz8.a(rnb, boolean, boolean, boolean):void");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.I) {
            Paint V0 = ave.V0(this.a);
            if (V0 == null) {
                V0 = ave.h0;
            }
            Paint paint = V0;
            float f2 = 21.33f;
            if (rf6.a0) {
                f = 0.0f;
            } else {
                f = 21.33f;
            }
            float M = pm.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!rf6.a0) {
                f2 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width - pm.M(f2), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int M;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        if (!this.J) {
            int M2 = pm.M(60.0f);
            int i3 = this.x;
            lj2 lj2Var = this.r;
            if (i3 <= 2 && lj2Var.getVisibility() != 0) {
                M = 0;
            } else {
                int M3 = pm.M(15.0f) + this.y;
                if (lj2Var.getVisibility() == 0) {
                    f = 21.0f;
                } else {
                    f = 0.0f;
                }
                M = pm.M(f) + M3;
            }
            i2 = View.MeasureSpec.makeMeasureSpec(Math.max(M2, M) + (this.I ? 1 : 0), 1073741824);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        lj2 lj2Var = this.r;
        if (lj2Var != null && lj2Var.getVisibility() == 0) {
            float x = motionEvent.getX();
            ViewGroup[] viewGroupArr = this.f;
            float x2 = x - viewGroupArr[0].getX();
            FrameLayout frameLayout = this.e;
            FrameLayout frameLayout2 = this.s;
            return lj2Var.getClickBounds().contains((int) (((x2 - frameLayout.getX()) - frameLayout2.getX()) - lj2Var.getX()), (int) ((((motionEvent.getY() - viewGroupArr[0].getY()) - frameLayout.getY()) - frameLayout2.getY()) - lj2Var.getY()));
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setOnTimezoneSwitchClick(View.OnClickListener onClickListener) {
        lj2 lj2Var = this.r;
        if (lj2Var != null) {
            lj2Var.setOnClickListener(onClickListener);
        }
    }
}
