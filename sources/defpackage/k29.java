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
public abstract class k29 extends LinearLayout {
    public boolean E;
    public boolean F;
    public boolean G;
    public final ez8 a;
    public final TextView b;
    public final TextView[] c;
    public final ImageView d;
    public final FrameLayout e;
    public final ViewGroup[] f;
    public final TextView[] h;
    public final TextView[][] n;
    public final cl2 r;
    public final FrameLayout s;
    public final LinearLayout w;
    public int x;
    public int y;

    public k29(Context context, ez8 ez8Var) {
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
        this.a = ez8Var;
        setOrientation(1);
        setClipChildren(false);
        int i8 = 0;
        for (int i9 = 7; i8 < i9; i9 = 7) {
            if (i8 == 0) {
                ViewGroup dz8Var = new dz8(context, (byte) 1);
                dz8Var.setMinimumHeight(am.M(60.0f));
                TextView textView = new TextView(context);
                this.b = textView;
                if (jh6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                textView.setGravity(i3);
                textView.setTextSize(1, 16.0f);
                dz8Var.addView(textView, b1f.i(-1.0f, -2.0f, 8388659, 0.0f, 9.33f, 0.0f, 0.0f));
                this.h[i8] = new TextView(context);
                TextView textView2 = this.h[i8];
                if (jh6.a0) {
                    i4 = 5;
                } else {
                    i4 = 3;
                }
                textView2.setGravity(i4);
                this.h[i8].setTextSize(1, 13.0f);
                hxb.X(this.h[i8], jwb.z6, ez8Var);
                dz8Var.addView(this.h[i8], b1f.i(-2.0f, -2.0f, 8388659, 0.0f, 33.0f, 0.0f, 10.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                this.w = linearLayout;
                linearLayout.setOrientation(1);
                this.s = new FrameLayout(context);
                this.n[i8] = new TextView[2];
                for (int i10 = 0; i10 < 2; i10++) {
                    this.n[i8][i10] = new TextView(context);
                    this.n[i8][i10].setTextSize(1, 14.0f);
                    hxb.X(this.n[i8][i10], jwb.z6, ez8Var);
                    TextView textView3 = this.n[i8][i10];
                    if (jh6.a0) {
                        i7 = 3;
                    } else {
                        i7 = 5;
                    }
                    textView3.setGravity(i7);
                    this.s.addView(this.n[i8][i10], b1f.i(-1.0f, -1.0f, 119, 0.0f, 0.0f, 20.0f, 0.0f));
                }
                for (int i11 = 0; i11 < 2; i11++) {
                    this.c[i11] = new TextView(context);
                    this.c[i11].setTextSize(1, 14.0f);
                    hxb.X(this.c[i11], jwb.z6, ez8Var);
                    TextView textView4 = this.c[i11];
                    if (jh6.a0) {
                        i6 = 3;
                    } else {
                        i6 = 5;
                    }
                    textView4.setGravity(i6);
                    this.s.addView(this.c[i11], b1f.i(-1.0f, -1.0f, 119, 0.0f, 0.0f, 20.0f, 0.0f));
                }
                ImageView imageView = new ImageView(context);
                this.d = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setScaleX(0.6f);
                imageView.setScaleY(0.6f);
                imageView.setImageResource(2131230874);
                hxb.s(imageView, jwb.z6, ez8Var, PorterDuff.Mode.SRC_IN);
                this.s.addView(imageView, b1f.h(20.0f, 20.0f, 8388629));
                this.w.addView(this.s, new LinearLayout.LayoutParams(b1f.z(-1.0f), b1f.z(-1.0f), Gravity.getAbsoluteGravity(119, jh6.a0 ? 1 : 0)));
                cl2 cl2Var = new cl2(context);
                this.r = cl2Var;
                cl2Var.getDrawable().M = true;
                cl2Var.setTextSize(am.M(13.0f));
                cl2Var.setPadding(am.M(6.0f), 0, am.M(6.0f), 0);
                if (jh6.a0) {
                    i5 = 3;
                } else {
                    i5 = 5;
                }
                cl2Var.setGravity(i5);
                int M = am.M(8.0f);
                int i12 = jwb.o6;
                int w0 = jwb.w0(i12, ez8Var);
                RectF rectF = ProfileActivity.s7;
                int r1 = jwb.r1(0.1f, w0);
                int r12 = jwb.r1(0.22f, jwb.w0(i12, ez8Var));
                cl2Var.setBackground(jwb.i0(M, M, M, M, r1, r12, r12));
                cl2Var.setTextColor(jwb.w0(i12, ez8Var));
                cl2Var.getDrawable().B = 0.6f;
                cl2Var.setVisibility(8);
                this.w.addView(cl2Var, b1f.u(-1.0f, 17.0f, 8388613, 0.0f, 4.0f, 18.0f, 0.0f));
                FrameLayout frameLayout = new FrameLayout(context);
                this.e = frameLayout;
                frameLayout.addView(this.w, b1f.i(-1.0f, -2.0f, 8388693, 0.0f, 0.0f, 0.0f, 0.0f));
                dz8Var.addView(frameLayout, b1f.i(-1.0f, -2.0f, 8388693, 0.0f, 0.0f, 0.0f, 12.0f));
                this.f[i8] = dz8Var;
                addView(dz8Var, b1f.i(-1.0f, -2.0f, 51, 18.0f, 0.0f, 8.0f, 0.0f));
            } else {
                ViewGroup j = gp9.j(context, 0);
                this.h[i8] = new TextView(context);
                this.h[i8].setTextSize(1, 14.0f);
                hxb.X(this.h[i8], jwb.G6, ez8Var);
                TextView textView5 = this.h[i8];
                if (jh6.a0) {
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
                    hxb.X(this.n[i8][i13], jwb.z6, ez8Var);
                    TextView textView6 = this.n[i8][i13];
                    if (jh6.a0) {
                        i2 = 3;
                    } else {
                        i2 = 5;
                    }
                    textView6.setGravity(i2);
                    frameLayout2.addView(this.n[i8][i13], b1f.e(-1, -1, 119));
                }
                if (jh6.a0) {
                    j.addView(frameLayout2, b1f.r(-2, -1, 51));
                    j.addView(this.h[i8], b1f.r(-1, -1, 53));
                } else {
                    j.addView(this.h[i8], b1f.r(-2, -1, 51));
                    j.addView(frameLayout2, b1f.r(-1, -1, 53));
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
                addView(j, b1f.u(-1.0f, -2.0f, 51, 18.0f, f3, 28.0f, f2));
            }
            i8++;
        }
        setWillNotDraw(false);
    }

    public final void a(org.telegram.tgnet.tl.TL_account.TL_businessWorkHours r31, boolean r32, boolean r33, boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k29.a(org.telegram.tgnet.tl.TL_account$TL_businessWorkHours, boolean, boolean, boolean):void");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.F) {
            Paint V0 = jwb.V0("paintDivider", this.a);
            if (V0 == null) {
                V0 = jwb.j0;
            }
            Paint paint = V0;
            float f2 = 21.33f;
            if (jh6.a0) {
                f = 0.0f;
            } else {
                f = 21.33f;
            }
            float M = am.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!jh6.a0) {
                f2 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width - am.M(f2), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int M;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        if (!this.G) {
            int M2 = am.M(60.0f);
            int i3 = this.x;
            cl2 cl2Var = this.r;
            if (i3 <= 2 && cl2Var.getVisibility() != 0) {
                M = 0;
            } else {
                int M3 = am.M(15.0f) + this.y;
                if (cl2Var.getVisibility() == 0) {
                    f = 21.0f;
                } else {
                    f = 0.0f;
                }
                M = am.M(f) + M3;
            }
            i2 = View.MeasureSpec.makeMeasureSpec(Math.max(M2, M) + (this.F ? 1 : 0), 1073741824);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        cl2 cl2Var = this.r;
        if (cl2Var != null && cl2Var.getVisibility() == 0) {
            float x = motionEvent.getX();
            ViewGroup[] viewGroupArr = this.f;
            float x2 = x - viewGroupArr[0].getX();
            FrameLayout frameLayout = this.e;
            FrameLayout frameLayout2 = this.s;
            return cl2Var.getClickBounds().contains((int) (((x2 - frameLayout.getX()) - frameLayout2.getX()) - cl2Var.getX()), (int) ((((motionEvent.getY() - viewGroupArr[0].getY()) - frameLayout.getY()) - frameLayout2.getY()) - cl2Var.getY()));
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setOnTimezoneSwitchClick(View.OnClickListener onClickListener) {
        cl2 cl2Var = this.r;
        if (cl2Var != null) {
            cl2Var.setOnClickListener(onClickListener);
        }
    }
}
