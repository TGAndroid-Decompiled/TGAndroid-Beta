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
public abstract class n39 extends LinearLayout {
    public boolean E;
    public boolean F;
    public boolean G;
    public final f09 a;
    public final TextView b;
    public final TextView[] c;
    public final ImageView d;
    public final FrameLayout e;
    public final ViewGroup[] f;
    public final TextView[] h;
    public final TextView[][] n;
    public final ol2 r;
    public final FrameLayout s;
    public final LinearLayout w;
    public int x;
    public int y;

    public n39(Context context, f09 f09Var) {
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
        this.E = true;
        this.a = f09Var;
        setOrientation(1);
        setClipChildren(false);
        int i8 = 0;
        for (int i9 = 7; i8 < i9; i9 = 7) {
            if (i8 == 0) {
                ViewGroup e09Var = new e09(context, (byte) 1);
                e09Var.setMinimumHeight(bm.M(60.0f));
                TextView textView = new TextView(context);
                this.b = textView;
                if (fi6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                textView.setGravity(i3);
                textView.setTextSize(1, 16.0f);
                e09Var.addView(textView, x2f.i(-1.0f, -2.0f, 8388659, 0.0f, 9.33f, 0.0f, 0.0f));
                this.h[i8] = new TextView(context);
                TextView textView2 = this.h[i8];
                if (fi6.a0) {
                    i4 = 5;
                } else {
                    i4 = 3;
                }
                textView2.setGravity(i4);
                this.h[i8].setTextSize(1, 13.0f);
                xyb.X(this.h[i8], vxb.t6, f09Var);
                e09Var.addView(this.h[i8], x2f.i(-2.0f, -2.0f, 8388659, 0.0f, 33.0f, 0.0f, 10.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                this.w = linearLayout;
                linearLayout.setOrientation(1);
                this.s = new FrameLayout(context);
                this.n[i8] = new TextView[2];
                for (int i10 = 0; i10 < 2; i10++) {
                    this.n[i8][i10] = new TextView(context);
                    this.n[i8][i10].setTextSize(1, 14.0f);
                    xyb.X(this.n[i8][i10], vxb.t6, f09Var);
                    TextView textView3 = this.n[i8][i10];
                    if (fi6.a0) {
                        i7 = 3;
                    } else {
                        i7 = 5;
                    }
                    textView3.setGravity(i7);
                    this.s.addView(this.n[i8][i10], x2f.i(-1.0f, -1.0f, 119, 0.0f, 0.0f, 20.0f, 0.0f));
                }
                for (int i11 = 0; i11 < 2; i11++) {
                    this.c[i11] = new TextView(context);
                    this.c[i11].setTextSize(1, 14.0f);
                    xyb.X(this.c[i11], vxb.t6, f09Var);
                    TextView textView4 = this.c[i11];
                    if (fi6.a0) {
                        i6 = 3;
                    } else {
                        i6 = 5;
                    }
                    textView4.setGravity(i6);
                    this.s.addView(this.c[i11], x2f.i(-1.0f, -1.0f, 119, 0.0f, 0.0f, 20.0f, 0.0f));
                }
                ImageView imageView = new ImageView(context);
                this.d = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setScaleX(0.6f);
                imageView.setScaleY(0.6f);
                imageView.setImageResource(2131230874);
                xyb.s(imageView, vxb.t6, f09Var, PorterDuff.Mode.SRC_IN);
                this.s.addView(imageView, x2f.h(20.0f, 20.0f, 8388629));
                this.w.addView(this.s, new LinearLayout.LayoutParams(x2f.z(-1.0f), x2f.z(-1.0f), Gravity.getAbsoluteGravity(119, fi6.a0 ? 1 : 0)));
                ol2 ol2Var = new ol2(context);
                this.r = ol2Var;
                ol2Var.getDrawable().M = true;
                ol2Var.setTextSize(bm.M(13.0f));
                ol2Var.setPadding(bm.M(6.0f), 0, bm.M(6.0f), 0);
                if (fi6.a0) {
                    i5 = 3;
                } else {
                    i5 = 5;
                }
                ol2Var.setGravity(i5);
                int M = bm.M(8.0f);
                int i12 = vxb.i6;
                int u0 = vxb.u0(i12, f09Var);
                RectF rectF = ProfileActivity.s7;
                int p1 = vxb.p1(0.1f, u0);
                int p12 = vxb.p1(0.22f, vxb.u0(i12, f09Var));
                ol2Var.setBackground(vxb.g0(M, M, M, M, p1, p12, p12));
                ol2Var.setTextColor(vxb.u0(i12, f09Var));
                ol2Var.getDrawable().B = 0.6f;
                ol2Var.setVisibility(8);
                this.w.addView(ol2Var, x2f.u(-1.0f, 17.0f, 8388613, 0.0f, 4.0f, 18.0f, 0.0f));
                FrameLayout frameLayout = new FrameLayout(context);
                this.e = frameLayout;
                frameLayout.addView(this.w, x2f.i(-1.0f, -2.0f, 8388693, 0.0f, 0.0f, 0.0f, 0.0f));
                e09Var.addView(frameLayout, x2f.i(-1.0f, -2.0f, 8388693, 0.0f, 0.0f, 0.0f, 12.0f));
                this.f[i8] = e09Var;
                addView(e09Var, x2f.i(-1.0f, -2.0f, 51, 18.0f, 0.0f, 8.0f, 0.0f));
            } else {
                ViewGroup i13 = ms9.i(context, 0);
                this.h[i8] = new TextView(context);
                this.h[i8].setTextSize(1, 14.0f);
                xyb.X(this.h[i8], vxb.A6, f09Var);
                TextView textView5 = this.h[i8];
                if (fi6.a0) {
                    i = 5;
                } else {
                    i = 3;
                }
                textView5.setGravity(i);
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.n[i8] = new TextView[2];
                for (int i14 = 0; i14 < 2; i14++) {
                    this.n[i8][i14] = new TextView(context);
                    this.n[i8][i14].setTextSize(1, 14.0f);
                    xyb.X(this.n[i8][i14], vxb.t6, f09Var);
                    TextView textView6 = this.n[i8][i14];
                    if (fi6.a0) {
                        i2 = 3;
                    } else {
                        i2 = 5;
                    }
                    textView6.setGravity(i2);
                    frameLayout2.addView(this.n[i8][i14], x2f.e(-1, -1, 119));
                }
                if (fi6.a0) {
                    i13.addView(frameLayout2, x2f.r(-2, -1, 51));
                    i13.addView(this.h[i8], x2f.r(-1, -1, 53));
                } else {
                    i13.addView(this.h[i8], x2f.r(-2, -1, 51));
                    i13.addView(frameLayout2, x2f.r(-1, -1, 53));
                }
                this.f[i8] = i13;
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
                addView(i13, x2f.u(-1.0f, -2.0f, 51, 18.0f, f3, 28.0f, f2));
            }
            i8++;
        }
        setWillNotDraw(false);
    }

    public final void a(org.telegram.tgnet.tl.TL_account.TL_businessWorkHours r31, boolean r32, boolean r33, boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n39.a(org.telegram.tgnet.tl.TL_account$TL_businessWorkHours, boolean, boolean, boolean):void");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.F) {
            Paint T0 = vxb.T0(this.a);
            if (T0 == null) {
                T0 = vxb.h0;
            }
            Paint paint = T0;
            float f2 = 21.33f;
            if (fi6.a0) {
                f = 0.0f;
            } else {
                f = 21.33f;
            }
            float M = bm.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!fi6.a0) {
                f2 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width - bm.M(f2), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int M;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        if (!this.G) {
            int M2 = bm.M(60.0f);
            int i3 = this.x;
            ol2 ol2Var = this.r;
            if (i3 <= 2 && ol2Var.getVisibility() != 0) {
                M = 0;
            } else {
                int M3 = bm.M(15.0f) + this.y;
                if (ol2Var.getVisibility() == 0) {
                    f = 21.0f;
                } else {
                    f = 0.0f;
                }
                M = bm.M(f) + M3;
            }
            i2 = View.MeasureSpec.makeMeasureSpec(Math.max(M2, M) + (this.F ? 1 : 0), 1073741824);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ol2 ol2Var = this.r;
        if (ol2Var != null && ol2Var.getVisibility() == 0) {
            float x = motionEvent.getX();
            ViewGroup[] viewGroupArr = this.f;
            float x2 = x - viewGroupArr[0].getX();
            FrameLayout frameLayout = this.e;
            FrameLayout frameLayout2 = this.s;
            return ol2Var.getClickBounds().contains((int) (((x2 - frameLayout.getX()) - frameLayout2.getX()) - ol2Var.getX()), (int) ((((motionEvent.getY() - viewGroupArr[0].getY()) - frameLayout.getY()) - frameLayout2.getY()) - ol2Var.getY()));
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setOnTimezoneSwitchClick(View.OnClickListener onClickListener) {
        ol2 ol2Var = this.r;
        if (ol2Var != null) {
            ol2Var.setOnClickListener(onClickListener);
        }
    }
}
