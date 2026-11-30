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
public abstract class ay8 extends LinearLayout {
    public boolean E;
    public boolean F;
    public boolean G;
    public final trb a;
    public final TextView b;
    public final TextView[] c;
    public final ImageView d;
    public final FrameLayout e;
    public final ViewGroup[] f;
    public final TextView[] h;
    public final TextView[][] n;
    public final nj2 r;
    public final FrameLayout s;
    public final LinearLayout w;
    public int x;
    public int y;

    public ay8(Context context, trb trbVar) {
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
        this.a = trbVar;
        setOrientation(1);
        setClipChildren(false);
        int i8 = 0;
        for (int i9 = 7; i8 < i9; i9 = 7) {
            if (i8 == 0) {
                ViewGroup xu8Var = new xu8(context, (byte) 1);
                xu8Var.setMinimumHeight(hl.M(60.0f));
                TextView textView = new TextView(context);
                this.b = textView;
                if (xd6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                textView.setGravity(i3);
                textView.setTextSize(1, 16.0f);
                xu8Var.addView(textView, rwe.i(-1.0f, -2.0f, 8388659, 0.0f, 9.33f, 0.0f, 0.0f));
                this.h[i8] = new TextView(context);
                TextView textView2 = this.h[i8];
                if (xd6.a0) {
                    i4 = 5;
                } else {
                    i4 = 3;
                }
                textView2.setGravity(i4);
                this.h[i8].setTextSize(1, 13.0f);
                vsb.X(this.h[i8], xrb.z6, trbVar);
                xu8Var.addView(this.h[i8], rwe.i(-2.0f, -2.0f, 8388659, 0.0f, 33.0f, 0.0f, 10.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                this.w = linearLayout;
                linearLayout.setOrientation(1);
                this.s = new FrameLayout(context);
                this.n[i8] = new TextView[2];
                for (int i10 = 0; i10 < 2; i10++) {
                    this.n[i8][i10] = new TextView(context);
                    this.n[i8][i10].setTextSize(1, 14.0f);
                    vsb.X(this.n[i8][i10], xrb.z6, trbVar);
                    TextView textView3 = this.n[i8][i10];
                    if (xd6.a0) {
                        i7 = 3;
                    } else {
                        i7 = 5;
                    }
                    textView3.setGravity(i7);
                    this.s.addView(this.n[i8][i10], rwe.i(-1.0f, -1.0f, 119, 0.0f, 0.0f, 20.0f, 0.0f));
                }
                for (int i11 = 0; i11 < 2; i11++) {
                    this.c[i11] = new TextView(context);
                    this.c[i11].setTextSize(1, 14.0f);
                    vsb.X(this.c[i11], xrb.z6, trbVar);
                    TextView textView4 = this.c[i11];
                    if (xd6.a0) {
                        i6 = 3;
                    } else {
                        i6 = 5;
                    }
                    textView4.setGravity(i6);
                    this.s.addView(this.c[i11], rwe.i(-1.0f, -1.0f, 119, 0.0f, 0.0f, 20.0f, 0.0f));
                }
                ImageView imageView = new ImageView(context);
                this.d = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setScaleX(0.6f);
                imageView.setScaleY(0.6f);
                imageView.setImageResource(2131230874);
                vsb.s(imageView, xrb.z6, trbVar, PorterDuff.Mode.SRC_IN);
                this.s.addView(imageView, rwe.h(20.0f, 20.0f, 8388629));
                this.w.addView(this.s, new LinearLayout.LayoutParams(rwe.z(-1.0f), rwe.z(-1.0f), Gravity.getAbsoluteGravity(119, xd6.a0 ? 1 : 0)));
                nj2 nj2Var = new nj2(context);
                this.r = nj2Var;
                nj2Var.getDrawable().M = true;
                nj2Var.setTextSize(hl.M(13.0f));
                nj2Var.setPadding(hl.M(6.0f), 0, hl.M(6.0f), 0);
                if (xd6.a0) {
                    i5 = 3;
                } else {
                    i5 = 5;
                }
                nj2Var.setGravity(i5);
                int M = hl.M(8.0f);
                int i12 = xrb.o6;
                int v0 = xrb.v0(i12, trbVar);
                RectF rectF = ProfileActivity.Z6;
                int p1 = xrb.p1(0.1f, v0);
                int p12 = xrb.p1(0.22f, xrb.v0(i12, trbVar));
                nj2Var.setBackground(xrb.i0(M, M, M, M, p1, p12, p12));
                nj2Var.setTextColor(xrb.v0(i12, trbVar));
                nj2Var.getDrawable().B = 0.6f;
                nj2Var.setVisibility(8);
                this.w.addView(nj2Var, rwe.u(-1.0f, 17.0f, 8388613, 0.0f, 4.0f, 18.0f, 0.0f));
                FrameLayout frameLayout = new FrameLayout(context);
                this.e = frameLayout;
                frameLayout.addView(this.w, rwe.i(-1.0f, -2.0f, 8388693, 0.0f, 0.0f, 0.0f, 0.0f));
                xu8Var.addView(frameLayout, rwe.i(-1.0f, -2.0f, 8388693, 0.0f, 0.0f, 0.0f, 12.0f));
                this.f[i8] = xu8Var;
                addView(xu8Var, rwe.i(-1.0f, -2.0f, 51, 18.0f, 0.0f, 8.0f, 0.0f));
            } else {
                ViewGroup i13 = jl9.i(context, 0);
                this.h[i8] = new TextView(context);
                this.h[i8].setTextSize(1, 14.0f);
                vsb.X(this.h[i8], xrb.G6, trbVar);
                TextView textView5 = this.h[i8];
                if (xd6.a0) {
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
                    vsb.X(this.n[i8][i14], xrb.z6, trbVar);
                    TextView textView6 = this.n[i8][i14];
                    if (xd6.a0) {
                        i2 = 3;
                    } else {
                        i2 = 5;
                    }
                    textView6.setGravity(i2);
                    frameLayout2.addView(this.n[i8][i14], rwe.e(-1, -1, 119));
                }
                if (xd6.a0) {
                    i13.addView(frameLayout2, rwe.r(-2, -1, 51));
                    i13.addView(this.h[i8], rwe.r(-1, -1, 53));
                } else {
                    i13.addView(this.h[i8], rwe.r(-2, -1, 51));
                    i13.addView(frameLayout2, rwe.r(-1, -1, 53));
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
                addView(i13, rwe.u(-1.0f, -2.0f, 51, 18.0f, f3, 28.0f, f2));
            }
            i8++;
        }
        setWillNotDraw(false);
    }

    public final void a(org.telegram.tgnet.tl.TL_account.TL_businessWorkHours r31, boolean r32, boolean r33, boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ay8.a(org.telegram.tgnet.tl.TL_account$TL_businessWorkHours, boolean, boolean, boolean):void");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.F) {
            Paint U0 = xrb.U0("paintDivider", this.a);
            if (U0 == null) {
                U0 = xrb.j0;
            }
            Paint paint = U0;
            float f2 = 21.33f;
            if (xd6.a0) {
                f = 0.0f;
            } else {
                f = 21.33f;
            }
            float M = hl.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!xd6.a0) {
                f2 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width - hl.M(f2), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int M;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        if (!this.G) {
            int M2 = hl.M(60.0f);
            int i3 = this.x;
            nj2 nj2Var = this.r;
            if (i3 <= 2 && nj2Var.getVisibility() != 0) {
                M = 0;
            } else {
                int M3 = hl.M(15.0f) + this.y;
                if (nj2Var.getVisibility() == 0) {
                    f = 21.0f;
                } else {
                    f = 0.0f;
                }
                M = hl.M(f) + M3;
            }
            i2 = View.MeasureSpec.makeMeasureSpec(Math.max(M2, M) + (this.F ? 1 : 0), 1073741824);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        nj2 nj2Var = this.r;
        if (nj2Var != null && nj2Var.getVisibility() == 0) {
            float x = motionEvent.getX();
            ViewGroup[] viewGroupArr = this.f;
            float x2 = x - viewGroupArr[0].getX();
            FrameLayout frameLayout = this.e;
            FrameLayout frameLayout2 = this.s;
            return nj2Var.getClickBounds().contains((int) (((x2 - frameLayout.getX()) - frameLayout2.getX()) - nj2Var.getX()), (int) ((((motionEvent.getY() - viewGroupArr[0].getY()) - frameLayout.getY()) - frameLayout2.getY()) - nj2Var.getY()));
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setOnTimezoneSwitchClick(View.OnClickListener onClickListener) {
        nj2 nj2Var = this.r;
        if (nj2Var != null) {
            nj2Var.setOnClickListener(onClickListener);
        }
    }
}
