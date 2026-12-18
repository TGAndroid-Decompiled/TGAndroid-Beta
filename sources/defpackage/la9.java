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
public abstract class la9 extends LinearLayout {
    public boolean H;
    public boolean I;
    public boolean J;
    public final e79 a;
    public final TextView b;
    public final TextView[] c;
    public final ImageView d;
    public final FrameLayout e;
    public final ViewGroup[] f;
    public final TextView[] h;
    public final TextView[][] n;
    public final rm2 r;
    public final FrameLayout s;
    public final LinearLayout w;
    public int x;
    public int y;

    public la9(Context context, e79 e79Var) {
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
        this.a = e79Var;
        setOrientation(1);
        setClipChildren(false);
        int i8 = 0;
        for (int i9 = 7; i8 < i9; i9 = 7) {
            if (i8 == 0) {
                ViewGroup d79Var = new d79(context, (byte) 1);
                d79Var.setMinimumHeight(cm.M(60.0f));
                TextView textView = new TextView(context);
                this.b = textView;
                if (on6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                textView.setGravity(i3);
                textView.setTextSize(1, 16.0f);
                d79Var.addView(textView, zdf.i(-1.0f, -2.0f, 8388659, 0.0f, 9.33f, 0.0f, 0.0f));
                this.h[i8] = new TextView(context);
                TextView textView2 = this.h[i8];
                if (on6.a0) {
                    i4 = 5;
                } else {
                    i4 = 3;
                }
                textView2.setGravity(i4);
                this.h[i8].setTextSize(1, 13.0f);
                m7c.X(this.h[i8], j6c.t6, e79Var);
                d79Var.addView(this.h[i8], zdf.i(-2.0f, -2.0f, 8388659, 0.0f, 33.0f, 0.0f, 10.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                this.w = linearLayout;
                linearLayout.setOrientation(1);
                this.s = new FrameLayout(context);
                this.n[i8] = new TextView[2];
                for (int i10 = 0; i10 < 2; i10++) {
                    this.n[i8][i10] = new TextView(context);
                    this.n[i8][i10].setTextSize(1, 14.0f);
                    m7c.X(this.n[i8][i10], j6c.t6, e79Var);
                    TextView textView3 = this.n[i8][i10];
                    if (on6.a0) {
                        i7 = 3;
                    } else {
                        i7 = 5;
                    }
                    textView3.setGravity(i7);
                    this.s.addView(this.n[i8][i10], zdf.i(-1.0f, -1.0f, 119, 0.0f, 0.0f, 20.0f, 0.0f));
                }
                for (int i11 = 0; i11 < 2; i11++) {
                    this.c[i11] = new TextView(context);
                    this.c[i11].setTextSize(1, 14.0f);
                    m7c.X(this.c[i11], j6c.t6, e79Var);
                    TextView textView4 = this.c[i11];
                    if (on6.a0) {
                        i6 = 3;
                    } else {
                        i6 = 5;
                    }
                    textView4.setGravity(i6);
                    this.s.addView(this.c[i11], zdf.i(-1.0f, -1.0f, 119, 0.0f, 0.0f, 20.0f, 0.0f));
                }
                ImageView imageView = new ImageView(context);
                this.d = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setScaleX(0.6f);
                imageView.setScaleY(0.6f);
                imageView.setImageResource(2131230874);
                m7c.s(imageView, j6c.t6, e79Var, PorterDuff.Mode.SRC_IN);
                this.s.addView(imageView, zdf.h(20.0f, 20.0f, 8388629));
                this.w.addView(this.s, new LinearLayout.LayoutParams(zdf.z(-1.0f), zdf.z(-1.0f), Gravity.getAbsoluteGravity(119, on6.a0 ? 1 : 0)));
                rm2 rm2Var = new rm2(context);
                this.r = rm2Var;
                rm2Var.getDrawable().M = true;
                rm2Var.setTextSize(cm.M(13.0f));
                rm2Var.setPadding(cm.M(6.0f), 0, cm.M(6.0f), 0);
                if (on6.a0) {
                    i5 = 3;
                } else {
                    i5 = 5;
                }
                rm2Var.setGravity(i5);
                int M = cm.M(8.0f);
                int i12 = j6c.i6;
                int u0 = j6c.u0(i12, e79Var);
                RectF rectF = ProfileActivity.v7;
                int p1 = j6c.p1(0.1f, u0);
                int p12 = j6c.p1(0.22f, j6c.u0(i12, e79Var));
                rm2Var.setBackground(j6c.g0(M, M, M, M, p1, p12, p12));
                rm2Var.setTextColor(j6c.u0(i12, e79Var));
                rm2Var.getDrawable().B = 0.6f;
                rm2Var.setVisibility(8);
                this.w.addView(rm2Var, zdf.u(-1.0f, 17.0f, 8388613, 0.0f, 4.0f, 18.0f, 0.0f));
                FrameLayout frameLayout = new FrameLayout(context);
                this.e = frameLayout;
                frameLayout.addView(this.w, zdf.i(-1.0f, -2.0f, 8388693, 0.0f, 0.0f, 0.0f, 0.0f));
                d79Var.addView(frameLayout, zdf.i(-1.0f, -2.0f, 8388693, 0.0f, 0.0f, 0.0f, 12.0f));
                this.f[i8] = d79Var;
                addView(d79Var, zdf.i(-1.0f, -2.0f, 51, 18.0f, 0.0f, 8.0f, 0.0f));
            } else {
                ViewGroup k = le9.k(context, 0);
                this.h[i8] = new TextView(context);
                this.h[i8].setTextSize(1, 14.0f);
                m7c.X(this.h[i8], j6c.A6, e79Var);
                TextView textView5 = this.h[i8];
                if (on6.a0) {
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
                    m7c.X(this.n[i8][i13], j6c.t6, e79Var);
                    TextView textView6 = this.n[i8][i13];
                    if (on6.a0) {
                        i2 = 3;
                    } else {
                        i2 = 5;
                    }
                    textView6.setGravity(i2);
                    frameLayout2.addView(this.n[i8][i13], zdf.e(-1, -1, 119));
                }
                if (on6.a0) {
                    k.addView(frameLayout2, zdf.r(-2, -1, 51));
                    k.addView(this.h[i8], zdf.r(-1, -1, 53));
                } else {
                    k.addView(this.h[i8], zdf.r(-2, -1, 51));
                    k.addView(frameLayout2, zdf.r(-1, -1, 53));
                }
                this.f[i8] = k;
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
                addView(k, zdf.u(-1.0f, -2.0f, 51, 18.0f, f3, 28.0f, f2));
            }
            i8++;
        }
        setWillNotDraw(false);
    }

    public final void a(org.telegram.tgnet.tl.TL_account.TL_businessWorkHours r31, boolean r32, boolean r33, boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.la9.a(org.telegram.tgnet.tl.TL_account$TL_businessWorkHours, boolean, boolean, boolean):void");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.I) {
            Paint T0 = j6c.T0(this.a);
            if (T0 == null) {
                T0 = j6c.h0;
            }
            Paint paint = T0;
            float f2 = 21.33f;
            if (on6.a0) {
                f = 0.0f;
            } else {
                f = 21.33f;
            }
            float M = cm.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!on6.a0) {
                f2 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width - cm.M(f2), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int M;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        if (!this.J) {
            int M2 = cm.M(60.0f);
            int i3 = this.x;
            rm2 rm2Var = this.r;
            if (i3 <= 2 && rm2Var.getVisibility() != 0) {
                M = 0;
            } else {
                int M3 = cm.M(15.0f) + this.y;
                if (rm2Var.getVisibility() == 0) {
                    f = 21.0f;
                } else {
                    f = 0.0f;
                }
                M = cm.M(f) + M3;
            }
            i2 = View.MeasureSpec.makeMeasureSpec(Math.max(M2, M) + (this.I ? 1 : 0), 1073741824);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        rm2 rm2Var = this.r;
        if (rm2Var != null && rm2Var.getVisibility() == 0) {
            float x = motionEvent.getX();
            ViewGroup[] viewGroupArr = this.f;
            float x2 = x - viewGroupArr[0].getX();
            FrameLayout frameLayout = this.e;
            FrameLayout frameLayout2 = this.s;
            return rm2Var.getClickBounds().contains((int) (((x2 - frameLayout.getX()) - frameLayout2.getX()) - rm2Var.getX()), (int) ((((motionEvent.getY() - viewGroupArr[0].getY()) - frameLayout.getY()) - frameLayout2.getY()) - rm2Var.getY()));
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setOnTimezoneSwitchClick(View.OnClickListener onClickListener) {
        rm2 rm2Var = this.r;
        if (rm2Var != null) {
            rm2Var.setOnClickListener(onClickListener);
        }
    }
}
