package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.nio.ByteBuffer;
import java.util.concurrent.CountDownLatch;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Components.RadioButton;
public final class ge8 extends FrameLayout implements ei4, keb {
    public final boolean A0;
    public final boolean B0;
    public byte C0;
    public final ImageView D0;
    public final ImageView E0;
    public final ImageView F0;
    public final Bitmap G0;
    public final int H;
    public final Bitmap H0;
    public final int I;
    public final Rect I0;
    public final int J;
    public final Matrix J0;
    public float K;
    public final Paint K0;
    public float L;
    public final int L0;
    public float M;
    public final wue M0;
    public float N;
    public int N0;
    public float O;
    public int O0;
    public float P;
    public float Q;
    public int R;
    public int S;
    public float T;
    public float U;
    public float V;
    public float W;
    public boolean a;
    public int a0;
    public final boolean b;
    public float b0;
    public final int c;
    public boolean c0;
    public final int d;
    public final dx4 d0;
    public final int e;
    public float e0;
    public final int f;
    public PointF f0;
    public float g0;
    public final int h;
    public float h0;
    public fs6 i0;
    public final FrameLayout j0;
    public final TextView k0;
    public final TextView l0;
    public final TextureView m0;
    public final int n;
    public final boolean n0;
    public final boolean o0;
    public ci4 p0;
    public final fe8 q0;
    public final int r;
    public final FrameLayout r0;
    public final int s;
    public final wd8 s0;
    public final yd8 t0;
    public final TextView u0;
    public final TextView v0;
    public final int w;
    public final TextView w0;
    public final int x;
    public final FrameLayout x0;
    public final int y;
    public final RadioButton[] y0;
    public final t38 z0;

    public ge8(Context context, xlf xlfVar, Bitmap bitmap, Bitmap bitmap2, int i, fs6 fs6Var, t38 t38Var, int i2, boolean z, boolean z2, nn0 nn0Var, final wue wueVar) {
        super(context);
        ?? r13;
        dx4 dx4Var;
        this.y0 = new RadioButton[4];
        this.I0 = new Rect();
        this.J0 = new Matrix();
        this.K0 = new Paint(2);
        this.o0 = z2;
        this.M0 = wueVar;
        boolean z3 = context instanceof BubbleActivity;
        this.B0 = z3;
        this.z0 = t38Var;
        this.A0 = z;
        this.J = 0;
        if (i2 == 1) {
            this.J = 1;
            this.n = 0;
            r13 = 1;
        } else {
            if (i2 == 0) {
                this.n = -1;
            }
            r13 = 0;
        }
        this.b = r13;
        this.c = r13 + 1;
        this.d = r13 + 2;
        this.e = r13 + 3;
        this.f = r13 + 4;
        this.h = r13 + 5;
        this.r = r13 + 6;
        this.s = r13 + 7;
        int i3 = r13 + 9;
        this.J = i3;
        this.w = r13 + 8;
        if (i2 == 2) {
            int i4 = r13 + 10;
            this.J = i4;
            this.n = i3;
            i3 = i4;
        }
        if (xlfVar == null) {
            int i5 = i3 + 1;
            this.J = i5;
            this.x = i3;
            i3 = i5;
        } else {
            this.x = -1;
        }
        this.y = i3;
        this.H = i3 + 1;
        this.J = i3 + 3;
        this.I = i3 + 2;
        if (fs6Var != null) {
            this.K = fs6Var.a;
            this.Q = fs6Var.b;
            this.L = fs6Var.c;
            this.M = fs6Var.d;
            this.N = fs6Var.e;
            this.O = fs6Var.f;
            this.P = fs6Var.g;
            this.R = fs6Var.h;
            this.S = fs6Var.i;
            this.T = fs6Var.j;
            this.U = fs6Var.k;
            this.V = fs6Var.l;
            this.W = fs6Var.m;
            this.a0 = fs6Var.n;
            this.b0 = fs6Var.o;
            dx4Var = fs6Var.p;
            this.d0 = dx4Var;
            this.e0 = fs6Var.q;
            this.f0 = fs6Var.r;
            this.g0 = fs6Var.s;
            this.c0 = fs6Var.a();
            this.h0 = fs6Var.t;
            this.i0 = fs6Var;
        } else {
            dx4Var = new dx4();
            this.d0 = dx4Var;
            this.e0 = 0.35f;
            this.f0 = new PointF(0.5f, 0.5f);
            this.g0 = 0.15f;
            this.h0 = 1.5707964f;
            this.c0 = true;
        }
        this.G0 = bitmap;
        this.H0 = bitmap2;
        this.L0 = i;
        if (xlfVar != null) {
            this.m0 = xlfVar;
            xlfVar.setDelegate(new zd8(this));
        } else {
            this.n0 = true;
            iu5 iu5Var = new iu5((byte) 1, context, this);
            this.m0 = iu5Var;
            if (z2) {
                addView(iu5Var, g2i.e(-1, -1, 51));
            }
            iu5Var.setVisibility(4);
            iu5Var.setSurfaceTextureListener(new ce8(this, z2, nn0Var));
        }
        ?? frameLayout = new FrameLayout(context);
        frameLayout.a = new PointF();
        frameLayout.d = new Object();
        frameLayout.e = new PointF(0.5f, 0.5f);
        frameLayout.f = 0.15f;
        frameLayout.h = 0.35f;
        frameLayout.r = new RectF();
        frameLayout.y = 1.0f;
        frameLayout.J = true;
        Paint paint = new Paint(1);
        frameLayout.M = paint;
        Paint paint2 = new Paint(1);
        frameLayout.N = paint2;
        frameLayout.setWillNotDraw(false);
        paint.setColor(-1);
        paint2.setColor(-1);
        paint2.setStrokeWidth(pm.M(2.0f));
        paint2.setStyle(Paint.Style.STROKE);
        frameLayout.O = z3;
        this.s0 = frameLayout;
        frameLayout.setVisibility(4);
        if (z2) {
            addView((View) frameLayout, g2i.e(-1, -1, 51));
        }
        frameLayout.setDelegate(new zd8(this));
        yd8 yd8Var = new yd8(context, dx4Var);
        this.t0 = yd8Var;
        yd8Var.setDelegate(new zd8(this));
        yd8Var.setVisibility(4);
        if (z2) {
            addView(yd8Var, g2i.e(-1, -1, 51));
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.j0 = frameLayout2;
        addView(frameLayout2, g2i.e(-1, (!z2 ? 40 : 0) + 186, 83));
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout3.setBackgroundColor(-16777216);
        frameLayout2.addView(frameLayout3, g2i.e(-1, 48, 83));
        TextView textView = new TextView(context);
        this.l0 = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setBackgroundDrawable(ave.d0(-12763843, 0, -1));
        textView.setPadding(pm.M(20.0f), 0, pm.M(20.0f), 0);
        textView.setText(rf6.M0(2131752532, null).toUpperCase());
        textView.setTypeface(pm.o());
        frameLayout3.addView(textView, g2i.e(-2, -1, 51));
        TextView textView2 = new TextView(context);
        this.k0 = textView2;
        textView2.setTextSize(1, 14.0f);
        int i6 = ave.ig;
        bwe.X(textView2, i6, wueVar);
        textView2.setGravity(17);
        textView2.setBackgroundDrawable(ave.d0(-12763843, 0, -1));
        textView2.setPadding(pm.M(20.0f), 0, pm.M(20.0f), 0);
        textView2.setText(rf6.M0(2131751277, null).toUpperCase());
        textView2.setTypeface(pm.o());
        frameLayout3.addView(textView2, g2i.e(-2, -1, 53));
        LinearLayout linearLayout = new LinearLayout(context);
        frameLayout3.addView(linearLayout, g2i.e(-2, -1, 1));
        ImageView imageView = new ImageView(context);
        this.D0 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232298);
        bwe.s(imageView, i6, wueVar, PorterDuff.Mode.MULTIPLY);
        imageView.setBackgroundDrawable(ave.d0(1090519039, 1, -1));
        linearLayout.addView(imageView, g2i.o(56, 48));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final ge8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                wue wueVar2 = wueVar;
                ge8 ge8Var = this.b;
                switch (b) {
                    case 0:
                        ge8Var.C0 = (byte) 0;
                        bwe.s(ge8Var.D0, ave.ig, wueVar2, PorterDuff.Mode.MULTIPLY);
                        ge8Var.E0.setColorFilter((ColorFilter) null);
                        ge8Var.F0.setColorFilter((ColorFilter) null);
                        ge8Var.f();
                        return;
                    case 1:
                        ge8Var.C0 = (byte) 1;
                        ge8Var.D0.setColorFilter((ColorFilter) null);
                        bwe.s(ge8Var.E0, ave.ig, wueVar2, PorterDuff.Mode.MULTIPLY);
                        ge8Var.F0.setColorFilter((ColorFilter) null);
                        ge8Var.f();
                        return;
                    default:
                        ge8Var.C0 = (byte) 2;
                        ge8Var.D0.setColorFilter((ColorFilter) null);
                        ge8Var.E0.setColorFilter((ColorFilter) null);
                        bwe.s(ge8Var.F0, ave.ig, wueVar2, PorterDuff.Mode.MULTIPLY);
                        ge8Var.f();
                        return;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.E0 = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232293);
        imageView2.setBackgroundDrawable(ave.d0(1090519039, 1, -1));
        linearLayout.addView(imageView2, g2i.o(56, 48));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final ge8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                wue wueVar2 = wueVar;
                ge8 ge8Var = this.b;
                switch (b) {
                    case 0:
                        ge8Var.C0 = (byte) 0;
                        bwe.s(ge8Var.D0, ave.ig, wueVar2, PorterDuff.Mode.MULTIPLY);
                        ge8Var.E0.setColorFilter((ColorFilter) null);
                        ge8Var.F0.setColorFilter((ColorFilter) null);
                        ge8Var.f();
                        return;
                    case 1:
                        ge8Var.C0 = (byte) 1;
                        ge8Var.D0.setColorFilter((ColorFilter) null);
                        bwe.s(ge8Var.E0, ave.ig, wueVar2, PorterDuff.Mode.MULTIPLY);
                        ge8Var.F0.setColorFilter((ColorFilter) null);
                        ge8Var.f();
                        return;
                    default:
                        ge8Var.C0 = (byte) 2;
                        ge8Var.D0.setColorFilter((ColorFilter) null);
                        ge8Var.E0.setColorFilter((ColorFilter) null);
                        bwe.s(ge8Var.F0, ave.ig, wueVar2, PorterDuff.Mode.MULTIPLY);
                        ge8Var.f();
                        return;
                }
            }
        });
        if (xlfVar != null) {
            imageView2.setVisibility(8);
        }
        ImageView imageView3 = new ImageView(context);
        this.F0 = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131232295);
        imageView3.setBackgroundDrawable(ave.d0(1090519039, 1, -1));
        linearLayout.addView(imageView3, g2i.o(56, 48));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final ge8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                wue wueVar2 = wueVar;
                ge8 ge8Var = this.b;
                switch (b) {
                    case 0:
                        ge8Var.C0 = (byte) 0;
                        bwe.s(ge8Var.D0, ave.ig, wueVar2, PorterDuff.Mode.MULTIPLY);
                        ge8Var.E0.setColorFilter((ColorFilter) null);
                        ge8Var.F0.setColorFilter((ColorFilter) null);
                        ge8Var.f();
                        return;
                    case 1:
                        ge8Var.C0 = (byte) 1;
                        ge8Var.D0.setColorFilter((ColorFilter) null);
                        bwe.s(ge8Var.E0, ave.ig, wueVar2, PorterDuff.Mode.MULTIPLY);
                        ge8Var.F0.setColorFilter((ColorFilter) null);
                        ge8Var.f();
                        return;
                    default:
                        ge8Var.C0 = (byte) 2;
                        ge8Var.D0.setColorFilter((ColorFilter) null);
                        ge8Var.E0.setColorFilter((ColorFilter) null);
                        bwe.s(ge8Var.F0, ave.ig, wueVar2, PorterDuff.Mode.MULTIPLY);
                        ge8Var.f();
                        return;
                }
            }
        });
        fe8 fe8Var = new fe8(context);
        this.q0 = fe8Var;
        l86 l86Var = new l86();
        l86Var.i1(1);
        fe8Var.setLayoutManager(l86Var);
        fe8Var.setClipToPadding(false);
        fe8Var.setOverScrollMode(2);
        fe8Var.setAdapter(new st((byte) 19, context, this));
        frameLayout2.addView(fe8Var, g2i.e(-1, (!z2 ? 60 : 0) + 120, 51));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.x0 = frameLayout4;
        frameLayout4.setVisibility(4);
        frameLayout2.addView(frameLayout4, g2i.d(-1, 78.0f, 1, 0.0f, (!z2 ? 40 : 0) + 40, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        frameLayout4.addView(linearLayout2, g2i.e(-2, -2, 1));
        int i7 = 0;
        while (i7 < 4) {
            FrameLayout frameLayout5 = new FrameLayout(context);
            frameLayout5.setTag(Integer.valueOf(i7));
            this.y0[i7] = new RadioButton(context);
            this.y0[i7].setSize(pm.M(20.0f));
            frameLayout5.addView(this.y0[i7], g2i.e(30, 30, 49));
            TextView textView3 = new TextView(context);
            textView3.setTextSize(1, 12.0f);
            textView3.setGravity(16);
            if (i7 == 0) {
                String M0 = rf6.M0(2131751615, null);
                textView3.setText(M0.substring(0, 1).toUpperCase() + M0.substring(1).toLowerCase());
                textView3.setTextColor(-1);
                this.y0[i7].b(-1, -1);
            } else if (i7 == 1) {
                String M02 = rf6.M0(2131751612, null);
                textView3.setText(M02.substring(0, 1).toUpperCase() + M02.substring(1).toLowerCase());
                textView3.setTextColor(-1684147);
                this.y0[i7].b(-1684147, -1684147);
            } else if (i7 == 2) {
                String M03 = rf6.M0(2131751613, null);
                textView3.setText(M03.substring(0, 1).toUpperCase() + M03.substring(1).toLowerCase());
                textView3.setTextColor(-10831009);
                this.y0[i7].b(-10831009, -10831009);
            } else if (i7 == 3) {
                String M04 = rf6.M0(2131751614, null);
                textView3.setText(M04.substring(0, 1).toUpperCase() + M04.substring(1).toLowerCase());
                textView3.setTextColor(-12734994);
                this.y0[i7].b(-12734994, -12734994);
            }
            frameLayout5.addView(textView3, g2i.d(-2, -2.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
            linearLayout2.addView(frameLayout5, g2i.k(i7 == 0 ? 0.0f : 30.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            frameLayout5.setOnClickListener(new View.OnClickListener(this) {
                public final ge8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    boolean z4;
                    byte b = r2;
                    ge8 ge8Var = this.b;
                    switch (b) {
                        case 0:
                            int intValue = ((Integer) view.getTag()).intValue();
                            ge8Var.d0.a = intValue;
                            for (int i8 = 0; i8 < 4; i8++) {
                                RadioButton radioButton = ge8Var.y0[i8];
                                if (i8 == intValue) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                radioButton.a(z4, true);
                            }
                            ge8Var.t0.invalidate();
                            return;
                        case 1:
                            ge8Var.a0 = 0;
                            ge8Var.i();
                            ge8Var.s0.setVisibility(4);
                            ci4 ci4Var = ge8Var.p0;
                            if (ci4Var != null) {
                                ci4Var.b(false, false, false);
                                return;
                            }
                            return;
                        case 2:
                            ge8Var.a0 = 1;
                            ge8Var.i();
                            wd8 wd8Var = ge8Var.s0;
                            wd8Var.setVisibility(0);
                            wd8Var.setType(1);
                            ci4 ci4Var2 = ge8Var.p0;
                            if (ci4Var2 != null) {
                                ci4Var2.b(false, false, false);
                                return;
                            }
                            return;
                        default:
                            ge8Var.a0 = 2;
                            ge8Var.i();
                            wd8 wd8Var2 = ge8Var.s0;
                            wd8Var2.setVisibility(0);
                            wd8Var2.setType(0);
                            ci4 ci4Var3 = ge8Var.p0;
                            if (ci4Var3 != null) {
                                ci4Var3.b(false, false, false);
                                return;
                            }
                            return;
                    }
                }
            });
            i7++;
        }
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.r0 = frameLayout6;
        frameLayout6.setVisibility(4);
        this.j0.addView(frameLayout6, g2i.d(280, 60.0f, 1, 0.0f, (!z2 ? 40 : 0) + 40, 0.0f, 0.0f));
        TextView textView4 = new TextView(context);
        this.u0 = textView4;
        textView4.setCompoundDrawablePadding(pm.M(2.0f));
        textView4.setTextSize(1, 13.0f);
        textView4.setGravity(1);
        textView4.setText(rf6.M0(2131753628, null));
        frameLayout6.addView(textView4, g2i.c(60.0f, 80));
        textView4.setOnClickListener(new View.OnClickListener(this) {
            public final ge8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z4;
                byte b = r2;
                ge8 ge8Var = this.b;
                switch (b) {
                    case 0:
                        int intValue = ((Integer) view.getTag()).intValue();
                        ge8Var.d0.a = intValue;
                        for (int i8 = 0; i8 < 4; i8++) {
                            RadioButton radioButton = ge8Var.y0[i8];
                            if (i8 == intValue) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            radioButton.a(z4, true);
                        }
                        ge8Var.t0.invalidate();
                        return;
                    case 1:
                        ge8Var.a0 = 0;
                        ge8Var.i();
                        ge8Var.s0.setVisibility(4);
                        ci4 ci4Var = ge8Var.p0;
                        if (ci4Var != null) {
                            ci4Var.b(false, false, false);
                            return;
                        }
                        return;
                    case 2:
                        ge8Var.a0 = 1;
                        ge8Var.i();
                        wd8 wd8Var = ge8Var.s0;
                        wd8Var.setVisibility(0);
                        wd8Var.setType(1);
                        ci4 ci4Var2 = ge8Var.p0;
                        if (ci4Var2 != null) {
                            ci4Var2.b(false, false, false);
                            return;
                        }
                        return;
                    default:
                        ge8Var.a0 = 2;
                        ge8Var.i();
                        wd8 wd8Var2 = ge8Var.s0;
                        wd8Var2.setVisibility(0);
                        wd8Var2.setType(0);
                        ci4 ci4Var3 = ge8Var.p0;
                        if (ci4Var3 != null) {
                            ci4Var3.b(false, false, false);
                            return;
                        }
                        return;
                }
            }
        });
        TextView textView5 = new TextView(context);
        this.v0 = textView5;
        textView5.setCompoundDrawablePadding(pm.M(2.0f));
        textView5.setTextSize(1, 13.0f);
        textView5.setGravity(1);
        textView5.setText(rf6.M0(2131753627, null));
        frameLayout6.addView(textView5, g2i.d(80, 80.0f, 51, 100.0f, 0.0f, 0.0f, 0.0f));
        textView5.setOnClickListener(new View.OnClickListener(this) {
            public final ge8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z4;
                byte b = r2;
                ge8 ge8Var = this.b;
                switch (b) {
                    case 0:
                        int intValue = ((Integer) view.getTag()).intValue();
                        ge8Var.d0.a = intValue;
                        for (int i8 = 0; i8 < 4; i8++) {
                            RadioButton radioButton = ge8Var.y0[i8];
                            if (i8 == intValue) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            radioButton.a(z4, true);
                        }
                        ge8Var.t0.invalidate();
                        return;
                    case 1:
                        ge8Var.a0 = 0;
                        ge8Var.i();
                        ge8Var.s0.setVisibility(4);
                        ci4 ci4Var = ge8Var.p0;
                        if (ci4Var != null) {
                            ci4Var.b(false, false, false);
                            return;
                        }
                        return;
                    case 2:
                        ge8Var.a0 = 1;
                        ge8Var.i();
                        wd8 wd8Var = ge8Var.s0;
                        wd8Var.setVisibility(0);
                        wd8Var.setType(1);
                        ci4 ci4Var2 = ge8Var.p0;
                        if (ci4Var2 != null) {
                            ci4Var2.b(false, false, false);
                            return;
                        }
                        return;
                    default:
                        ge8Var.a0 = 2;
                        ge8Var.i();
                        wd8 wd8Var2 = ge8Var.s0;
                        wd8Var2.setVisibility(0);
                        wd8Var2.setType(0);
                        ci4 ci4Var3 = ge8Var.p0;
                        if (ci4Var3 != null) {
                            ci4Var3.b(false, false, false);
                            return;
                        }
                        return;
                }
            }
        });
        TextView textView6 = new TextView(context);
        this.w0 = textView6;
        textView6.setCompoundDrawablePadding(pm.M(2.0f));
        textView6.setTextSize(1, 13.0f);
        textView6.setGravity(1);
        textView6.setText(rf6.M0(2131753629, null));
        frameLayout6.addView(textView6, g2i.d(80, 80.0f, 51, 200.0f, 0.0f, 0.0f, 0.0f));
        textView6.setOnClickListener(new View.OnClickListener(this) {
            public final ge8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z4;
                byte b = r2;
                ge8 ge8Var = this.b;
                switch (b) {
                    case 0:
                        int intValue = ((Integer) view.getTag()).intValue();
                        ge8Var.d0.a = intValue;
                        for (int i8 = 0; i8 < 4; i8++) {
                            RadioButton radioButton = ge8Var.y0[i8];
                            if (i8 == intValue) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            radioButton.a(z4, true);
                        }
                        ge8Var.t0.invalidate();
                        return;
                    case 1:
                        ge8Var.a0 = 0;
                        ge8Var.i();
                        ge8Var.s0.setVisibility(4);
                        ci4 ci4Var = ge8Var.p0;
                        if (ci4Var != null) {
                            ci4Var.b(false, false, false);
                            return;
                        }
                        return;
                    case 2:
                        ge8Var.a0 = 1;
                        ge8Var.i();
                        wd8 wd8Var = ge8Var.s0;
                        wd8Var.setVisibility(0);
                        wd8Var.setType(1);
                        ci4 ci4Var2 = ge8Var.p0;
                        if (ci4Var2 != null) {
                            ci4Var2.b(false, false, false);
                            return;
                        }
                        return;
                    default:
                        ge8Var.a0 = 2;
                        ge8Var.i();
                        wd8 wd8Var2 = ge8Var.s0;
                        wd8Var2.setVisibility(0);
                        wd8Var2.setType(0);
                        ci4 ci4Var3 = ge8Var.p0;
                        if (ci4Var3 != null) {
                            ci4Var3.b(false, false, false);
                            return;
                        }
                        return;
                }
            }
        });
        i();
        if (this.B0 || !z2) {
            return;
        }
        if (this.n0) {
            ((FrameLayout.LayoutParams) this.m0.getLayoutParams()).topMargin = pm.m;
        }
        ((FrameLayout.LayoutParams) this.t0.getLayoutParams()).topMargin = pm.m;
    }

    private void setShowOriginal(boolean z) {
        if (this.a != z) {
            this.a = z;
            ci4 ci4Var = this.p0;
            if (ci4Var != null) {
                ci4Var.b(false, false, false);
            }
        }
    }

    public final boolean a() {
        fs6 fs6Var = this.i0;
        float f = this.K;
        dx4 dx4Var = this.d0;
        if (fs6Var != null) {
            if (f == fs6Var.a && this.M == fs6Var.d && this.T == fs6Var.j && this.L == fs6Var.c && this.N == fs6Var.e && this.O == fs6Var.f && this.V == fs6Var.l && this.U == fs6Var.k && this.W == fs6Var.m && this.b0 == fs6Var.o && this.P == fs6Var.g && this.Q == fs6Var.b && this.S == fs6Var.i && this.R == fs6Var.h && dx4Var.r()) {
                return false;
            }
            return true;
        } else if (f == 0.0f && this.M == 0.0f && this.T == 0.0f && this.L == 0.0f && this.N == 0.0f && this.O == 0.0f && this.V == 0.0f && this.U == 0.0f && this.W == 0.0f && this.b0 == 0.0f && this.P == 0.0f && this.Q == 0.0f && this.S == 0 && this.R == 0 && dx4Var.r()) {
            return false;
        } else {
            return true;
        }
    }

    @Override
    public final ByteBuffer b() {
        dx4 dx4Var = this.d0;
        dx4Var.c();
        return (ByteBuffer) dx4Var.f;
    }

    @Override
    public final boolean c() {
        if (!this.a && !this.c0) {
            return false;
        }
        return true;
    }

    public final void d() {
        boolean z = this.n0;
        TextureView textureView = this.m0;
        if (z) {
            ci4 ci4Var = this.p0;
            if (ci4Var != null) {
                ci4Var.postRunnable(new ai4(ci4Var, (byte) 0));
                this.p0 = null;
            }
            textureView.setVisibility(8);
        } else if (textureView instanceof xlf) {
            xlf xlfVar = (xlf) textureView;
            fs6 fs6Var = this.i0;
            if (fs6Var == null) {
                xlfVar.setDelegate(null);
                return;
            }
            ci4 ci4Var2 = this.p0;
            if (ci4Var2 != null) {
                ci4Var2.c(new bn3(fs6Var, (byte) 3));
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        TextureView textureView;
        boolean drawChild = super.drawChild(canvas, view, j);
        t38 t38Var = this.z0;
        if (t38Var != null && view == (textureView = this.m0)) {
            canvas.save();
            canvas.translate(textureView.getLeft(), textureView.getTop());
            Bitmap bitmap = this.H0;
            if (bitmap != null && textureView.getVisibility() == 0) {
                int measuredWidth = textureView.getMeasuredWidth();
                int measuredHeight = textureView.getMeasuredHeight();
                Rect rect = this.I0;
                rect.set(0, 0, measuredWidth, measuredHeight);
                Paint paint = this.K0;
                int i = this.L0;
                if (i != 0) {
                    Matrix matrix = this.J0;
                    matrix.reset();
                    matrix.postRotate(i, bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f);
                    float height = (bitmap.getHeight() - bitmap.getWidth()) / 2.0f;
                    matrix.postTranslate(height, -height);
                    matrix.postScale(rect.width() / bitmap.getHeight(), rect.height() / bitmap.getWidth());
                    canvas.drawBitmap(bitmap, matrix, paint);
                } else {
                    canvas.drawBitmap(bitmap, (Rect) null, rect, paint);
                }
            }
            float measuredWidth2 = textureView.getMeasuredWidth() / t38Var.getMeasuredWidth();
            canvas.scale(measuredWidth2, measuredWidth2);
            t38Var.draw(canvas);
            canvas.restore();
        }
        return drawChild;
    }

    @Override
    public final boolean e() {
        return !this.d0.r();
    }

    public final void f() {
        boolean z;
        byte b = this.C0;
        fe8 fe8Var = this.q0;
        yd8 yd8Var = this.t0;
        FrameLayout frameLayout = this.x0;
        FrameLayout frameLayout2 = this.r0;
        wd8 wd8Var = this.s0;
        if (b == 0) {
            wd8Var.setVisibility(4);
            frameLayout2.setVisibility(4);
            frameLayout.setVisibility(4);
            yd8Var.setVisibility(4);
            fe8Var.setVisibility(0);
        } else if (b == 1) {
            fe8Var.setVisibility(4);
            frameLayout.setVisibility(4);
            yd8Var.setVisibility(4);
            frameLayout2.setVisibility(0);
            if (this.a0 != 0) {
                wd8Var.setVisibility(0);
            }
            i();
        } else if (b == 2) {
            fe8Var.setVisibility(4);
            frameLayout2.setVisibility(4);
            wd8Var.setVisibility(4);
            frameLayout.setVisibility(0);
            yd8Var.setVisibility(0);
            this.d0.a = 0;
            for (int i = 0; i < 4; i++) {
                RadioButton radioButton = this.y0[i];
                if (i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                radioButton.a(z, false);
            }
        }
    }

    public final void g() {
        boolean z;
        if (Math.abs(this.K) < 0.1f && Math.abs(this.Q) < 0.1f && Math.abs(this.L) < 0.1f && Math.abs(this.M) < 0.1f && Math.abs(this.N) < 0.1f && Math.abs(this.O) < 0.1f && Math.abs(this.P) < 0.1f && this.R == 0 && this.S == 0 && Math.abs(this.T) < 0.1f && Math.abs(this.U) < 0.1f && Math.abs(this.V) < 0.1f && Math.abs(this.W) < 0.1f && this.a0 == 0 && Math.abs(this.b0) < 0.1f && this.d0.r()) {
            z = true;
        } else {
            z = false;
        }
        this.c0 = z;
    }

    public Bitmap getBitmap() {
        ci4 ci4Var = this.p0;
        if (ci4Var != null && ci4Var.f && ci4Var.isAlive()) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Bitmap[] bitmapArr = new Bitmap[1];
            try {
                if (ci4Var.postRunnable(new ih4(ci4Var, bitmapArr, countDownLatch, (byte) 3))) {
                    countDownLatch.await();
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
            return bitmapArr[0];
        }
        return null;
    }

    @Override
    public float getBlurAngle() {
        return this.h0;
    }

    public wd8 getBlurControl() {
        return this.s0;
    }

    @Override
    public float getBlurExcludeBlurSize() {
        return this.g0;
    }

    @Override
    public PointF getBlurExcludePoint() {
        return this.f0;
    }

    @Override
    public float getBlurExcludeSize() {
        return this.e0;
    }

    @Override
    public int getBlurType() {
        return this.a0;
    }

    public TextView getCancelTextView() {
        return this.l0;
    }

    @Override
    public float getContrastValue() {
        return c50.B(this.M, 100.0f, 0.3f, 1.0f);
    }

    public yd8 getCurveControl() {
        return this.t0;
    }

    public TextView getDoneTextView() {
        return this.k0;
    }

    @Override
    public float getEnhanceValue() {
        return this.K / 100.0f;
    }

    @Override
    public float getExposureValue() {
        return this.L / 100.0f;
    }

    @Override
    public float getFadeValue() {
        return this.P / 100.0f;
    }

    @Override
    public float getGrainValue() {
        return (this.W / 100.0f) * 0.04f;
    }

    @Override
    public float getHighlightsValue() {
        return c50.A(this.T, 0.75f, 100.0f, 100.0f);
    }

    public TextureView getMyTextureView() {
        if (this.n0 && !this.o0) {
            return this.m0;
        }
        return null;
    }

    @Override
    public float getSaturationValue() {
        float f = this.O / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    public fs6 getSavedFilterState() {
        fs6 fs6Var = new fs6();
        fs6Var.a = this.K;
        fs6Var.c = this.L;
        fs6Var.d = this.M;
        fs6Var.e = this.N;
        fs6Var.f = this.O;
        fs6Var.g = this.P;
        fs6Var.b = this.Q;
        fs6Var.h = this.R;
        fs6Var.i = this.S;
        fs6Var.j = this.T;
        fs6Var.k = this.U;
        fs6Var.l = this.V;
        fs6Var.m = this.W;
        fs6Var.n = this.a0;
        fs6Var.o = this.b0;
        fs6Var.p = this.d0;
        fs6Var.q = this.e0;
        fs6Var.r = this.f0;
        fs6Var.s = this.g0;
        fs6Var.t = this.h0;
        this.i0 = fs6Var;
        return fs6Var;
    }

    @Override
    public float getShadowsValue() {
        return c50.A(this.U, 0.55f, 100.0f, 100.0f);
    }

    @Override
    public float getSharpenValue() {
        return c50.B(this.b0, 100.0f, 0.6f, 0.11f);
    }

    @Override
    public float getSoftenSkinValue() {
        return this.Q / 100.0f;
    }

    @Override
    public int getTintHighlightsColor() {
        return this.S;
    }

    @Override
    public float getTintHighlightsIntensityValue() {
        if (this.S == 0) {
            return 0.0f;
        }
        return 0.5f;
    }

    @Override
    public int getTintShadowsColor() {
        return this.R;
    }

    @Override
    public float getTintShadowsIntensityValue() {
        if (this.R == 0) {
            return 0.0f;
        }
        return 0.5f;
    }

    public FrameLayout getToolsView() {
        return this.j0;
    }

    public Bitmap getUiBlurBitmap() {
        sn0 sn0Var;
        ci4 ci4Var = this.p0;
        if (ci4Var == null || (sn0Var = ci4Var.M) == null) {
            return null;
        }
        synchronized (sn0Var.n) {
            if (!sn0Var.q) {
                return null;
            }
            return sn0Var.p;
        }
    }

    @Override
    public float getVignetteValue() {
        return this.V / 100.0f;
    }

    @Override
    public float getWarmthValue() {
        return this.N / 100.0f;
    }

    @Override
    public final boolean h(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0 && motionEvent.getActionMasked() != 5) {
            if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 6) {
                setShowOriginal(false);
            }
        } else {
            TextureView textureView = this.m0;
            if (textureView instanceof xlf) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                pa9 pa9Var = ((xlf) textureView).c;
                float f = pa9Var.a;
                if (x >= f && x <= f + pa9Var.c) {
                    float f2 = pa9Var.b;
                    if (y >= f2 && y <= f2 + pa9Var.d) {
                        setShowOriginal(true);
                    }
                }
            } else if (motionEvent.getX() >= textureView.getX() && motionEvent.getY() >= textureView.getY() && motionEvent.getX() <= textureView.getX() + textureView.getWidth() && motionEvent.getY() <= textureView.getY() + textureView.getHeight()) {
                setShowOriginal(true);
            }
        }
        return true;
    }

    public final void i() {
        int i = this.a0;
        TextView textView = this.w0;
        TextView textView2 = this.v0;
        wue wueVar = this.M0;
        TextView textView3 = this.u0;
        if (i == 0) {
            Drawable mutate = textView3.getContext().getResources().getDrawable(2131232085).mutate();
            int i2 = ave.ig;
            bwe.x(this, mutate, i2, wueVar, PorterDuff.Mode.MULTIPLY);
            textView3.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, mutate, (Drawable) null, (Drawable) null);
            textView3.setTextColor(ave.u0(i2, wueVar));
            textView2.setCompoundDrawablesWithIntrinsicBounds(0, 2131232086, 0, 0);
            textView2.setTextColor(-1);
            textView.setCompoundDrawablesWithIntrinsicBounds(0, 2131232084, 0, 0);
            textView.setTextColor(-1);
        } else if (i == 1) {
            textView3.setCompoundDrawablesWithIntrinsicBounds(0, 2131232085, 0, 0);
            textView3.setTextColor(-1);
            Drawable mutate2 = textView3.getContext().getResources().getDrawable(2131232086).mutate();
            int i3 = ave.ig;
            bwe.x(this, mutate2, i3, wueVar, PorterDuff.Mode.MULTIPLY);
            textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, mutate2, (Drawable) null, (Drawable) null);
            textView2.setTextColor(ave.u0(i3, wueVar));
            textView.setCompoundDrawablesWithIntrinsicBounds(0, 2131232084, 0, 0);
            textView.setTextColor(-1);
        } else if (i == 2) {
            textView3.setCompoundDrawablesWithIntrinsicBounds(0, 2131232085, 0, 0);
            textView3.setTextColor(-1);
            textView2.setCompoundDrawablesWithIntrinsicBounds(0, 2131232086, 0, 0);
            textView2.setTextColor(-1);
            Drawable mutate3 = textView3.getContext().getResources().getDrawable(2131232084).mutate();
            int i4 = ave.ig;
            bwe.x(this, mutate3, i4, wueVar, PorterDuff.Mode.MULTIPLY);
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, mutate3, (Drawable) null, (Drawable) null);
            textView.setTextColor(ave.u0(i4, wueVar));
        }
        g();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        float width;
        int height;
        float f;
        float f2;
        float f3;
        float ceil;
        float f4;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (this.o0) {
            int M = size - pm.M(28.0f);
            int M2 = pm.M(214.0f);
            boolean z = this.B0;
            if (!z) {
                i3 = pm.m;
            } else {
                i3 = 0;
            }
            int i6 = size2 - (M2 + i3);
            TextureView textureView = this.m0;
            Bitmap bitmap = this.G0;
            if (bitmap != null) {
                int i7 = this.L0 % 360;
                if (i7 != 90 && i7 != 270) {
                    width = bitmap.getWidth();
                    height = bitmap.getHeight();
                } else {
                    width = bitmap.getHeight();
                    height = bitmap.getWidth();
                }
            } else {
                width = textureView.getWidth();
                height = textureView.getHeight();
            }
            float f5 = M;
            float f6 = i6;
            if (f5 / width > f6 / height) {
                f4 = (int) Math.ceil(width * f3);
                ceil = f6;
            } else {
                ceil = (int) Math.ceil(f * f2);
                f4 = f5;
            }
            int ceil2 = (int) Math.ceil(((f5 - f4) / 2.0f) + pm.M(14.0f));
            float M3 = ((f6 - ceil) / 2.0f) + pm.M(14.0f);
            if (!z) {
                i4 = pm.m;
            } else {
                i4 = 0;
            }
            int ceil3 = (int) Math.ceil(M3 + i4);
            int i8 = (int) f4;
            int i9 = (int) ceil;
            if (this.n0) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textureView.getLayoutParams();
                layoutParams.leftMargin = ceil2;
                layoutParams.topMargin = ceil3;
                layoutParams.width = i8;
                layoutParams.height = i9;
            }
            float f7 = ceil2;
            if (!z) {
                i5 = pm.m;
            } else {
                i5 = 0;
            }
            float f8 = ceil3 - i5;
            float f9 = i8;
            float f10 = i9;
            yd8 yd8Var = this.t0;
            pa9 pa9Var = yd8Var.e;
            pa9Var.a = f7;
            pa9Var.b = f8;
            pa9Var.c = f9;
            pa9Var.d = f10;
            wd8 wd8Var = this.s0;
            xpa xpaVar = wd8Var.d;
            xpaVar.a = f9;
            xpaVar.b = f10;
            ((FrameLayout.LayoutParams) wd8Var.getLayoutParams()).height = pm.M(38.0f) + i6;
            ((FrameLayout.LayoutParams) yd8Var.getLayoutParams()).height = pm.M(28.0f) + i6;
            if (pm.S1()) {
                int M4 = pm.M(86.0f) * 10;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.q0.getLayoutParams();
                if (M4 < M) {
                    layoutParams2.width = M4;
                    layoutParams2.leftMargin = (M - M4) / 2;
                } else {
                    layoutParams2.width = -1;
                    layoutParams2.leftMargin = 0;
                }
            }
        }
        super.onMeasure(i, i2);
    }

    public void setEnhanceValue(float f) {
        this.K = f * 100.0f;
        g();
        int i = 0;
        while (true) {
            fe8 fe8Var = this.q0;
            if (i >= fe8Var.getChildCount()) {
                break;
            }
            View childAt = fe8Var.getChildAt(i);
            if ((childAt instanceof rd8) && RecyclerView.U(childAt) == this.b) {
                ((rd8) childAt).a(rf6.M0(2131751049, null), 0, this.K);
                break;
            }
            i++;
        }
        ci4 ci4Var = this.p0;
        if (ci4Var != null) {
            ci4Var.b(true, false, false);
        }
    }
}
