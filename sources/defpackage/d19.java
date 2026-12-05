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
public abstract class d19 extends LinearLayout {
    public boolean E;
    public boolean F;
    public boolean G;
    public final hvb a;
    public final TextView b;
    public final TextView[] c;
    public final ImageView d;
    public final FrameLayout e;
    public final ViewGroup[] f;
    public final TextView[] h;
    public final TextView[][] n;
    public final tk2 r;
    public final FrameLayout s;
    public final LinearLayout w;
    public int x;
    public int y;

    public d19(Context context, hvb hvbVar) {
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
        this.a = hvbVar;
        setOrientation(1);
        setClipChildren(false);
        int i8 = 0;
        for (int i9 = 7; i8 < i9; i9 = 7) {
            if (i8 == 0) {
                ViewGroup yx8Var = new yx8(context, (byte) 1);
                yx8Var.setMinimumHeight(pl.M(60.0f));
                TextView textView = new TextView(context);
                this.b = textView;
                if (ag6.a0) {
                    i3 = 5;
                } else {
                    i3 = 3;
                }
                textView.setGravity(i3);
                textView.setTextSize(1, 16.0f);
                yx8Var.addView(textView, j0f.i(-1.0f, -2.0f, 8388659, 0.0f, 9.33f, 0.0f, 0.0f));
                this.h[i8] = new TextView(context);
                TextView textView2 = this.h[i8];
                if (ag6.a0) {
                    i4 = 5;
                } else {
                    i4 = 3;
                }
                textView2.setGravity(i4);
                this.h[i8].setTextSize(1, 13.0f);
                jwb.X(this.h[i8], lvb.z6, hvbVar);
                yx8Var.addView(this.h[i8], j0f.i(-2.0f, -2.0f, 8388659, 0.0f, 33.0f, 0.0f, 10.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                this.w = linearLayout;
                linearLayout.setOrientation(1);
                this.s = new FrameLayout(context);
                this.n[i8] = new TextView[2];
                for (int i10 = 0; i10 < 2; i10++) {
                    this.n[i8][i10] = new TextView(context);
                    this.n[i8][i10].setTextSize(1, 14.0f);
                    jwb.X(this.n[i8][i10], lvb.z6, hvbVar);
                    TextView textView3 = this.n[i8][i10];
                    if (ag6.a0) {
                        i7 = 3;
                    } else {
                        i7 = 5;
                    }
                    textView3.setGravity(i7);
                    this.s.addView(this.n[i8][i10], j0f.i(-1.0f, -1.0f, 119, 0.0f, 0.0f, 20.0f, 0.0f));
                }
                for (int i11 = 0; i11 < 2; i11++) {
                    this.c[i11] = new TextView(context);
                    this.c[i11].setTextSize(1, 14.0f);
                    jwb.X(this.c[i11], lvb.z6, hvbVar);
                    TextView textView4 = this.c[i11];
                    if (ag6.a0) {
                        i6 = 3;
                    } else {
                        i6 = 5;
                    }
                    textView4.setGravity(i6);
                    this.s.addView(this.c[i11], j0f.i(-1.0f, -1.0f, 119, 0.0f, 0.0f, 20.0f, 0.0f));
                }
                ImageView imageView = new ImageView(context);
                this.d = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setScaleX(0.6f);
                imageView.setScaleY(0.6f);
                imageView.setImageResource(2131230874);
                jwb.s(imageView, lvb.z6, hvbVar, PorterDuff.Mode.SRC_IN);
                this.s.addView(imageView, j0f.h(20.0f, 20.0f, 8388629));
                this.w.addView(this.s, new LinearLayout.LayoutParams(j0f.z(-1.0f), j0f.z(-1.0f), Gravity.getAbsoluteGravity(119, ag6.a0 ? 1 : 0)));
                tk2 tk2Var = new tk2(context);
                this.r = tk2Var;
                tk2Var.getDrawable().M = true;
                tk2Var.setTextSize(pl.M(13.0f));
                tk2Var.setPadding(pl.M(6.0f), 0, pl.M(6.0f), 0);
                if (ag6.a0) {
                    i5 = 3;
                } else {
                    i5 = 5;
                }
                tk2Var.setGravity(i5);
                int M = pl.M(8.0f);
                int i12 = lvb.o6;
                int v0 = lvb.v0(i12, hvbVar);
                RectF rectF = ProfileActivity.a7;
                int p1 = lvb.p1(0.1f, v0);
                int p12 = lvb.p1(0.22f, lvb.v0(i12, hvbVar));
                tk2Var.setBackground(lvb.i0(M, M, M, M, p1, p12, p12));
                tk2Var.setTextColor(lvb.v0(i12, hvbVar));
                tk2Var.getDrawable().B = 0.6f;
                tk2Var.setVisibility(8);
                this.w.addView(tk2Var, j0f.u(-1.0f, 17.0f, 8388613, 0.0f, 4.0f, 18.0f, 0.0f));
                FrameLayout frameLayout = new FrameLayout(context);
                this.e = frameLayout;
                frameLayout.addView(this.w, j0f.i(-1.0f, -2.0f, 8388693, 0.0f, 0.0f, 0.0f, 0.0f));
                yx8Var.addView(frameLayout, j0f.i(-1.0f, -2.0f, 8388693, 0.0f, 0.0f, 0.0f, 12.0f));
                this.f[i8] = yx8Var;
                addView(yx8Var, j0f.i(-1.0f, -2.0f, 51, 18.0f, 0.0f, 8.0f, 0.0f));
            } else {
                ViewGroup i13 = io9.i(context, 0);
                this.h[i8] = new TextView(context);
                this.h[i8].setTextSize(1, 14.0f);
                jwb.X(this.h[i8], lvb.G6, hvbVar);
                TextView textView5 = this.h[i8];
                if (ag6.a0) {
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
                    jwb.X(this.n[i8][i14], lvb.z6, hvbVar);
                    TextView textView6 = this.n[i8][i14];
                    if (ag6.a0) {
                        i2 = 3;
                    } else {
                        i2 = 5;
                    }
                    textView6.setGravity(i2);
                    frameLayout2.addView(this.n[i8][i14], j0f.e(-1, -1, 119));
                }
                if (ag6.a0) {
                    i13.addView(frameLayout2, j0f.r(-2, -1, 51));
                    i13.addView(this.h[i8], j0f.r(-1, -1, 53));
                } else {
                    i13.addView(this.h[i8], j0f.r(-2, -1, 51));
                    i13.addView(frameLayout2, j0f.r(-1, -1, 53));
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
                addView(i13, j0f.u(-1.0f, -2.0f, 51, 18.0f, f3, 28.0f, f2));
            }
            i8++;
        }
        setWillNotDraw(false);
    }

    public final void a(org.telegram.tgnet.tl.TL_account.TL_businessWorkHours r31, boolean r32, boolean r33, boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d19.a(org.telegram.tgnet.tl.TL_account$TL_businessWorkHours, boolean, boolean, boolean):void");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.F) {
            Paint U0 = lvb.U0("paintDivider", this.a);
            if (U0 == null) {
                U0 = lvb.j0;
            }
            Paint paint = U0;
            float f2 = 21.33f;
            if (ag6.a0) {
                f = 0.0f;
            } else {
                f = 21.33f;
            }
            float M = pl.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!ag6.a0) {
                f2 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width - pl.M(f2), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int M;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        if (!this.G) {
            int M2 = pl.M(60.0f);
            int i3 = this.x;
            tk2 tk2Var = this.r;
            if (i3 <= 2 && tk2Var.getVisibility() != 0) {
                M = 0;
            } else {
                int M3 = pl.M(15.0f) + this.y;
                if (tk2Var.getVisibility() == 0) {
                    f = 21.0f;
                } else {
                    f = 0.0f;
                }
                M = pl.M(f) + M3;
            }
            i2 = View.MeasureSpec.makeMeasureSpec(Math.max(M2, M) + (this.F ? 1 : 0), 1073741824);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        tk2 tk2Var = this.r;
        if (tk2Var != null && tk2Var.getVisibility() == 0) {
            float x = motionEvent.getX();
            ViewGroup[] viewGroupArr = this.f;
            float x2 = x - viewGroupArr[0].getX();
            FrameLayout frameLayout = this.e;
            FrameLayout frameLayout2 = this.s;
            return tk2Var.getClickBounds().contains((int) (((x2 - frameLayout.getX()) - frameLayout2.getX()) - tk2Var.getX()), (int) ((((motionEvent.getY() - viewGroupArr[0].getY()) - frameLayout.getY()) - frameLayout2.getY()) - tk2Var.getY()));
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setOnTimezoneSwitchClick(View.OnClickListener onClickListener) {
        tk2 tk2Var = this.r;
        if (tk2Var != null) {
            tk2Var.setOnClickListener(onClickListener);
        }
    }
}
