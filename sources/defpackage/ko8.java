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
public final class ko8 extends FrameLayout implements jn4, ntb {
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
    public final f6c M0;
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
    public final u25 d0;
    public final int e;
    public float e0;
    public final int f;
    public PointF f0;
    public float g0;
    public final int h;
    public float h0;
    public r07 i0;
    public final FrameLayout j0;
    public final TextView k0;
    public final TextView l0;
    public final TextureView m0;
    public final int n;
    public final boolean n0;
    public final boolean o0;
    public gn4 p0;
    public final jo8 q0;
    public final int r;
    public final FrameLayout r0;
    public final int s;
    public final ao8 s0;
    public final co8 t0;
    public final TextView u0;
    public final TextView v0;
    public final int w;
    public final TextView w0;
    public final int x;
    public final FrameLayout x0;
    public final int y;
    public final RadioButton[] y0;
    public final vc8 z0;

    public ko8(Context context, xxc xxcVar, Bitmap bitmap, Bitmap bitmap2, int i, r07 r07Var, vc8 vc8Var, int i2, boolean z, boolean z2, tn0 tn0Var, final f6c f6cVar) {
        super(context);
        ?? r13;
        u25 u25Var;
        this.y0 = new RadioButton[4];
        this.I0 = new Rect();
        this.J0 = new Matrix();
        this.K0 = new Paint(2);
        this.o0 = z2;
        this.M0 = f6cVar;
        boolean z3 = context instanceof BubbleActivity;
        this.B0 = z3;
        this.z0 = vc8Var;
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
        if (xxcVar == null) {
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
        if (r07Var != null) {
            this.K = r07Var.a;
            this.Q = r07Var.b;
            this.L = r07Var.c;
            this.M = r07Var.d;
            this.N = r07Var.e;
            this.O = r07Var.f;
            this.P = r07Var.g;
            this.R = r07Var.h;
            this.S = r07Var.i;
            this.T = r07Var.j;
            this.U = r07Var.k;
            this.V = r07Var.l;
            this.W = r07Var.m;
            this.a0 = r07Var.n;
            this.b0 = r07Var.o;
            u25Var = r07Var.p;
            this.d0 = u25Var;
            this.e0 = r07Var.q;
            this.f0 = r07Var.r;
            this.g0 = r07Var.s;
            this.c0 = r07Var.a();
            this.h0 = r07Var.t;
            this.i0 = r07Var;
        } else {
            u25Var = new u25();
            this.d0 = u25Var;
            this.e0 = 0.35f;
            this.f0 = new PointF(0.5f, 0.5f);
            this.g0 = 0.15f;
            this.h0 = 1.5707964f;
            this.c0 = true;
        }
        this.G0 = bitmap;
        this.H0 = bitmap2;
        this.L0 = i;
        if (xxcVar != null) {
            this.m0 = xxcVar;
            xxcVar.setDelegate(new do8(this));
        } else {
            this.n0 = true;
            i26 i26Var = new i26((byte) 1, context, this);
            this.m0 = i26Var;
            if (z2) {
                addView(i26Var, zdf.e(-1, -1, 51));
            }
            i26Var.setVisibility(4);
            i26Var.setSurfaceTextureListener(new go8(this, z2, tn0Var));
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
        paint2.setStrokeWidth(cm.M(2.0f));
        paint2.setStyle(Paint.Style.STROKE);
        frameLayout.O = z3;
        this.s0 = frameLayout;
        frameLayout.setVisibility(4);
        if (z2) {
            addView((View) frameLayout, zdf.e(-1, -1, 51));
        }
        frameLayout.setDelegate(new do8(this));
        co8 co8Var = new co8(context, u25Var);
        this.t0 = co8Var;
        co8Var.setDelegate(new do8(this));
        co8Var.setVisibility(4);
        if (z2) {
            addView(co8Var, zdf.e(-1, -1, 51));
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.j0 = frameLayout2;
        addView(frameLayout2, zdf.e(-1, (!z2 ? 40 : 0) + 186, 83));
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout3.setBackgroundColor(-16777216);
        frameLayout2.addView(frameLayout3, zdf.e(-1, 48, 83));
        TextView textView = new TextView(context);
        this.l0 = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setBackgroundDrawable(j6c.c0(-12763843, 0, -1));
        textView.setPadding(cm.M(20.0f), 0, cm.M(20.0f), 0);
        textView.setText(on6.M0(2131752564, null).toUpperCase());
        textView.setTypeface(cm.o());
        frameLayout3.addView(textView, zdf.e(-2, -1, 51));
        TextView textView2 = new TextView(context);
        this.k0 = textView2;
        textView2.setTextSize(1, 14.0f);
        int i6 = j6c.ig;
        m7c.X(textView2, i6, f6cVar);
        textView2.setGravity(17);
        textView2.setBackgroundDrawable(j6c.c0(-12763843, 0, -1));
        textView2.setPadding(cm.M(20.0f), 0, cm.M(20.0f), 0);
        textView2.setText(on6.M0(2131751313, null).toUpperCase());
        textView2.setTypeface(cm.o());
        frameLayout3.addView(textView2, zdf.e(-2, -1, 53));
        LinearLayout linearLayout = new LinearLayout(context);
        frameLayout3.addView(linearLayout, zdf.e(-2, -1, 1));
        ImageView imageView = new ImageView(context);
        this.D0 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232297);
        m7c.s(imageView, i6, f6cVar, PorterDuff.Mode.MULTIPLY);
        imageView.setBackgroundDrawable(j6c.c0(1090519039, 1, -1));
        linearLayout.addView(imageView, zdf.o(56, 48));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final ko8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                f6c f6cVar2 = f6cVar;
                ko8 ko8Var = this.b;
                switch (b) {
                    case 0:
                        ko8Var.C0 = (byte) 0;
                        m7c.s(ko8Var.D0, j6c.ig, f6cVar2, PorterDuff.Mode.MULTIPLY);
                        ko8Var.E0.setColorFilter((ColorFilter) null);
                        ko8Var.F0.setColorFilter((ColorFilter) null);
                        ko8Var.c();
                        return;
                    case 1:
                        ko8Var.C0 = (byte) 1;
                        ko8Var.D0.setColorFilter((ColorFilter) null);
                        m7c.s(ko8Var.E0, j6c.ig, f6cVar2, PorterDuff.Mode.MULTIPLY);
                        ko8Var.F0.setColorFilter((ColorFilter) null);
                        ko8Var.c();
                        return;
                    default:
                        ko8Var.C0 = (byte) 2;
                        ko8Var.D0.setColorFilter((ColorFilter) null);
                        ko8Var.E0.setColorFilter((ColorFilter) null);
                        m7c.s(ko8Var.F0, j6c.ig, f6cVar2, PorterDuff.Mode.MULTIPLY);
                        ko8Var.c();
                        return;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.E0 = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232292);
        imageView2.setBackgroundDrawable(j6c.c0(1090519039, 1, -1));
        linearLayout.addView(imageView2, zdf.o(56, 48));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final ko8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                f6c f6cVar2 = f6cVar;
                ko8 ko8Var = this.b;
                switch (b) {
                    case 0:
                        ko8Var.C0 = (byte) 0;
                        m7c.s(ko8Var.D0, j6c.ig, f6cVar2, PorterDuff.Mode.MULTIPLY);
                        ko8Var.E0.setColorFilter((ColorFilter) null);
                        ko8Var.F0.setColorFilter((ColorFilter) null);
                        ko8Var.c();
                        return;
                    case 1:
                        ko8Var.C0 = (byte) 1;
                        ko8Var.D0.setColorFilter((ColorFilter) null);
                        m7c.s(ko8Var.E0, j6c.ig, f6cVar2, PorterDuff.Mode.MULTIPLY);
                        ko8Var.F0.setColorFilter((ColorFilter) null);
                        ko8Var.c();
                        return;
                    default:
                        ko8Var.C0 = (byte) 2;
                        ko8Var.D0.setColorFilter((ColorFilter) null);
                        ko8Var.E0.setColorFilter((ColorFilter) null);
                        m7c.s(ko8Var.F0, j6c.ig, f6cVar2, PorterDuff.Mode.MULTIPLY);
                        ko8Var.c();
                        return;
                }
            }
        });
        if (xxcVar != null) {
            imageView2.setVisibility(8);
        }
        ImageView imageView3 = new ImageView(context);
        this.F0 = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131232294);
        imageView3.setBackgroundDrawable(j6c.c0(1090519039, 1, -1));
        linearLayout.addView(imageView3, zdf.o(56, 48));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final ko8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                f6c f6cVar2 = f6cVar;
                ko8 ko8Var = this.b;
                switch (b) {
                    case 0:
                        ko8Var.C0 = (byte) 0;
                        m7c.s(ko8Var.D0, j6c.ig, f6cVar2, PorterDuff.Mode.MULTIPLY);
                        ko8Var.E0.setColorFilter((ColorFilter) null);
                        ko8Var.F0.setColorFilter((ColorFilter) null);
                        ko8Var.c();
                        return;
                    case 1:
                        ko8Var.C0 = (byte) 1;
                        ko8Var.D0.setColorFilter((ColorFilter) null);
                        m7c.s(ko8Var.E0, j6c.ig, f6cVar2, PorterDuff.Mode.MULTIPLY);
                        ko8Var.F0.setColorFilter((ColorFilter) null);
                        ko8Var.c();
                        return;
                    default:
                        ko8Var.C0 = (byte) 2;
                        ko8Var.D0.setColorFilter((ColorFilter) null);
                        ko8Var.E0.setColorFilter((ColorFilter) null);
                        m7c.s(ko8Var.F0, j6c.ig, f6cVar2, PorterDuff.Mode.MULTIPLY);
                        ko8Var.c();
                        return;
                }
            }
        });
        jo8 jo8Var = new jo8(context);
        this.q0 = jo8Var;
        ug6 ug6Var = new ug6();
        ug6Var.i1(1);
        jo8Var.setLayoutManager(ug6Var);
        jo8Var.setClipToPadding(false);
        jo8Var.setOverScrollMode(2);
        jo8Var.setAdapter(new w92(this, context, (byte) 10));
        frameLayout2.addView(jo8Var, zdf.e(-1, (!z2 ? 60 : 0) + 120, 51));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.x0 = frameLayout4;
        frameLayout4.setVisibility(4);
        frameLayout2.addView(frameLayout4, zdf.d(-1, 78.0f, 1, 0.0f, (!z2 ? 40 : 0) + 40, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        frameLayout4.addView(linearLayout2, zdf.e(-2, -2, 1));
        int i7 = 0;
        while (i7 < 4) {
            FrameLayout frameLayout5 = new FrameLayout(context);
            frameLayout5.setTag(Integer.valueOf(i7));
            this.y0[i7] = new RadioButton(context);
            this.y0[i7].setSize(cm.M(20.0f));
            frameLayout5.addView(this.y0[i7], zdf.e(30, 30, 49));
            TextView textView3 = new TextView(context);
            textView3.setTextSize(1, 12.0f);
            textView3.setGravity(16);
            if (i7 == 0) {
                String M0 = on6.M0(2131751651, null);
                textView3.setText(M0.substring(0, 1).toUpperCase() + M0.substring(1).toLowerCase());
                textView3.setTextColor(-1);
                this.y0[i7].b(-1, -1);
            } else if (i7 == 1) {
                String M02 = on6.M0(2131751648, null);
                textView3.setText(M02.substring(0, 1).toUpperCase() + M02.substring(1).toLowerCase());
                textView3.setTextColor(-1684147);
                this.y0[i7].b(-1684147, -1684147);
            } else if (i7 == 2) {
                String M03 = on6.M0(2131751649, null);
                textView3.setText(M03.substring(0, 1).toUpperCase() + M03.substring(1).toLowerCase());
                textView3.setTextColor(-10831009);
                this.y0[i7].b(-10831009, -10831009);
            } else if (i7 == 3) {
                String M04 = on6.M0(2131751650, null);
                textView3.setText(M04.substring(0, 1).toUpperCase() + M04.substring(1).toLowerCase());
                textView3.setTextColor(-12734994);
                this.y0[i7].b(-12734994, -12734994);
            }
            frameLayout5.addView(textView3, zdf.d(-2, -2.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
            linearLayout2.addView(frameLayout5, zdf.k(i7 == 0 ? 0.0f : 30.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            frameLayout5.setOnClickListener(new View.OnClickListener(this) {
                public final ko8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    boolean z4;
                    byte b = r2;
                    ko8 ko8Var = this.b;
                    switch (b) {
                        case 0:
                            int intValue = ((Integer) view.getTag()).intValue();
                            ko8Var.d0.a = intValue;
                            for (int i8 = 0; i8 < 4; i8++) {
                                RadioButton radioButton = ko8Var.y0[i8];
                                if (i8 == intValue) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                radioButton.a(z4, true);
                            }
                            ko8Var.t0.invalidate();
                            return;
                        case 1:
                            ko8Var.a0 = 0;
                            ko8Var.e();
                            ko8Var.s0.setVisibility(4);
                            gn4 gn4Var = ko8Var.p0;
                            if (gn4Var != null) {
                                gn4Var.b(false, false, false);
                                return;
                            }
                            return;
                        case 2:
                            ko8Var.a0 = 1;
                            ko8Var.e();
                            ao8 ao8Var = ko8Var.s0;
                            ao8Var.setVisibility(0);
                            ao8Var.setType(1);
                            gn4 gn4Var2 = ko8Var.p0;
                            if (gn4Var2 != null) {
                                gn4Var2.b(false, false, false);
                                return;
                            }
                            return;
                        default:
                            ko8Var.a0 = 2;
                            ko8Var.e();
                            ao8 ao8Var2 = ko8Var.s0;
                            ao8Var2.setVisibility(0);
                            ao8Var2.setType(0);
                            gn4 gn4Var3 = ko8Var.p0;
                            if (gn4Var3 != null) {
                                gn4Var3.b(false, false, false);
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
        this.j0.addView(frameLayout6, zdf.d(280, 60.0f, 1, 0.0f, (!z2 ? 40 : 0) + 40, 0.0f, 0.0f));
        TextView textView4 = new TextView(context);
        this.u0 = textView4;
        textView4.setCompoundDrawablePadding(cm.M(2.0f));
        textView4.setTextSize(1, 13.0f);
        textView4.setGravity(1);
        textView4.setText(on6.M0(2131753660, null));
        frameLayout6.addView(textView4, zdf.c(60.0f, 80));
        textView4.setOnClickListener(new View.OnClickListener(this) {
            public final ko8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z4;
                byte b = r2;
                ko8 ko8Var = this.b;
                switch (b) {
                    case 0:
                        int intValue = ((Integer) view.getTag()).intValue();
                        ko8Var.d0.a = intValue;
                        for (int i8 = 0; i8 < 4; i8++) {
                            RadioButton radioButton = ko8Var.y0[i8];
                            if (i8 == intValue) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            radioButton.a(z4, true);
                        }
                        ko8Var.t0.invalidate();
                        return;
                    case 1:
                        ko8Var.a0 = 0;
                        ko8Var.e();
                        ko8Var.s0.setVisibility(4);
                        gn4 gn4Var = ko8Var.p0;
                        if (gn4Var != null) {
                            gn4Var.b(false, false, false);
                            return;
                        }
                        return;
                    case 2:
                        ko8Var.a0 = 1;
                        ko8Var.e();
                        ao8 ao8Var = ko8Var.s0;
                        ao8Var.setVisibility(0);
                        ao8Var.setType(1);
                        gn4 gn4Var2 = ko8Var.p0;
                        if (gn4Var2 != null) {
                            gn4Var2.b(false, false, false);
                            return;
                        }
                        return;
                    default:
                        ko8Var.a0 = 2;
                        ko8Var.e();
                        ao8 ao8Var2 = ko8Var.s0;
                        ao8Var2.setVisibility(0);
                        ao8Var2.setType(0);
                        gn4 gn4Var3 = ko8Var.p0;
                        if (gn4Var3 != null) {
                            gn4Var3.b(false, false, false);
                            return;
                        }
                        return;
                }
            }
        });
        TextView textView5 = new TextView(context);
        this.v0 = textView5;
        textView5.setCompoundDrawablePadding(cm.M(2.0f));
        textView5.setTextSize(1, 13.0f);
        textView5.setGravity(1);
        textView5.setText(on6.M0(2131753659, null));
        frameLayout6.addView(textView5, zdf.d(80, 80.0f, 51, 100.0f, 0.0f, 0.0f, 0.0f));
        textView5.setOnClickListener(new View.OnClickListener(this) {
            public final ko8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z4;
                byte b = r2;
                ko8 ko8Var = this.b;
                switch (b) {
                    case 0:
                        int intValue = ((Integer) view.getTag()).intValue();
                        ko8Var.d0.a = intValue;
                        for (int i8 = 0; i8 < 4; i8++) {
                            RadioButton radioButton = ko8Var.y0[i8];
                            if (i8 == intValue) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            radioButton.a(z4, true);
                        }
                        ko8Var.t0.invalidate();
                        return;
                    case 1:
                        ko8Var.a0 = 0;
                        ko8Var.e();
                        ko8Var.s0.setVisibility(4);
                        gn4 gn4Var = ko8Var.p0;
                        if (gn4Var != null) {
                            gn4Var.b(false, false, false);
                            return;
                        }
                        return;
                    case 2:
                        ko8Var.a0 = 1;
                        ko8Var.e();
                        ao8 ao8Var = ko8Var.s0;
                        ao8Var.setVisibility(0);
                        ao8Var.setType(1);
                        gn4 gn4Var2 = ko8Var.p0;
                        if (gn4Var2 != null) {
                            gn4Var2.b(false, false, false);
                            return;
                        }
                        return;
                    default:
                        ko8Var.a0 = 2;
                        ko8Var.e();
                        ao8 ao8Var2 = ko8Var.s0;
                        ao8Var2.setVisibility(0);
                        ao8Var2.setType(0);
                        gn4 gn4Var3 = ko8Var.p0;
                        if (gn4Var3 != null) {
                            gn4Var3.b(false, false, false);
                            return;
                        }
                        return;
                }
            }
        });
        TextView textView6 = new TextView(context);
        this.w0 = textView6;
        textView6.setCompoundDrawablePadding(cm.M(2.0f));
        textView6.setTextSize(1, 13.0f);
        textView6.setGravity(1);
        textView6.setText(on6.M0(2131753661, null));
        frameLayout6.addView(textView6, zdf.d(80, 80.0f, 51, 200.0f, 0.0f, 0.0f, 0.0f));
        textView6.setOnClickListener(new View.OnClickListener(this) {
            public final ko8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z4;
                byte b = r2;
                ko8 ko8Var = this.b;
                switch (b) {
                    case 0:
                        int intValue = ((Integer) view.getTag()).intValue();
                        ko8Var.d0.a = intValue;
                        for (int i8 = 0; i8 < 4; i8++) {
                            RadioButton radioButton = ko8Var.y0[i8];
                            if (i8 == intValue) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            radioButton.a(z4, true);
                        }
                        ko8Var.t0.invalidate();
                        return;
                    case 1:
                        ko8Var.a0 = 0;
                        ko8Var.e();
                        ko8Var.s0.setVisibility(4);
                        gn4 gn4Var = ko8Var.p0;
                        if (gn4Var != null) {
                            gn4Var.b(false, false, false);
                            return;
                        }
                        return;
                    case 2:
                        ko8Var.a0 = 1;
                        ko8Var.e();
                        ao8 ao8Var = ko8Var.s0;
                        ao8Var.setVisibility(0);
                        ao8Var.setType(1);
                        gn4 gn4Var2 = ko8Var.p0;
                        if (gn4Var2 != null) {
                            gn4Var2.b(false, false, false);
                            return;
                        }
                        return;
                    default:
                        ko8Var.a0 = 2;
                        ko8Var.e();
                        ao8 ao8Var2 = ko8Var.s0;
                        ao8Var2.setVisibility(0);
                        ao8Var2.setType(0);
                        gn4 gn4Var3 = ko8Var.p0;
                        if (gn4Var3 != null) {
                            gn4Var3.b(false, false, false);
                            return;
                        }
                        return;
                }
            }
        });
        e();
        if (this.B0 || !z2) {
            return;
        }
        if (this.n0) {
            ((FrameLayout.LayoutParams) this.m0.getLayoutParams()).topMargin = cm.m;
        }
        ((FrameLayout.LayoutParams) this.t0.getLayoutParams()).topMargin = cm.m;
    }

    private void setShowOriginal(boolean z) {
        if (this.a != z) {
            this.a = z;
            gn4 gn4Var = this.p0;
            if (gn4Var != null) {
                gn4Var.b(false, false, false);
            }
        }
    }

    @Override
    public final boolean C0() {
        if (!this.a && !this.c0) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean F0() {
        return !this.d0.r();
    }

    @Override
    public final ByteBuffer X() {
        u25 u25Var = this.d0;
        u25Var.c();
        return (ByteBuffer) u25Var.f;
    }

    public final boolean a() {
        r07 r07Var = this.i0;
        float f = this.K;
        u25 u25Var = this.d0;
        if (r07Var != null) {
            if (f == r07Var.a && this.M == r07Var.d && this.T == r07Var.j && this.L == r07Var.c && this.N == r07Var.e && this.O == r07Var.f && this.V == r07Var.l && this.U == r07Var.k && this.W == r07Var.m && this.b0 == r07Var.o && this.P == r07Var.g && this.Q == r07Var.b && this.S == r07Var.i && this.R == r07Var.h && u25Var.r()) {
                return false;
            }
            return true;
        } else if (f == 0.0f && this.M == 0.0f && this.T == 0.0f && this.L == 0.0f && this.N == 0.0f && this.O == 0.0f && this.V == 0.0f && this.U == 0.0f && this.W == 0.0f && this.b0 == 0.0f && this.P == 0.0f && this.Q == 0.0f && this.S == 0 && this.R == 0 && u25Var.r()) {
            return false;
        } else {
            return true;
        }
    }

    public final void b() {
        boolean z = this.n0;
        TextureView textureView = this.m0;
        if (z) {
            gn4 gn4Var = this.p0;
            if (gn4Var != null) {
                gn4Var.postRunnable(new en4(gn4Var, (byte) 0));
                this.p0 = null;
            }
            textureView.setVisibility(8);
        } else if (textureView instanceof xxc) {
            xxc xxcVar = (xxc) textureView;
            r07 r07Var = this.i0;
            if (r07Var == null) {
                xxcVar.setDelegate(null);
                return;
            }
            gn4 gn4Var2 = this.p0;
            if (gn4Var2 != null) {
                gn4Var2.c(new hn4(r07Var, (byte) 0));
            }
        }
    }

    public final void c() {
        boolean z;
        byte b = this.C0;
        jo8 jo8Var = this.q0;
        co8 co8Var = this.t0;
        FrameLayout frameLayout = this.x0;
        FrameLayout frameLayout2 = this.r0;
        ao8 ao8Var = this.s0;
        if (b == 0) {
            ao8Var.setVisibility(4);
            frameLayout2.setVisibility(4);
            frameLayout.setVisibility(4);
            co8Var.setVisibility(4);
            jo8Var.setVisibility(0);
        } else if (b == 1) {
            jo8Var.setVisibility(4);
            frameLayout.setVisibility(4);
            co8Var.setVisibility(4);
            frameLayout2.setVisibility(0);
            if (this.a0 != 0) {
                ao8Var.setVisibility(0);
            }
            e();
        } else if (b == 2) {
            jo8Var.setVisibility(4);
            frameLayout2.setVisibility(4);
            ao8Var.setVisibility(4);
            frameLayout.setVisibility(0);
            co8Var.setVisibility(0);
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

    public final void d() {
        boolean z;
        if (Math.abs(this.K) < 0.1f && Math.abs(this.Q) < 0.1f && Math.abs(this.L) < 0.1f && Math.abs(this.M) < 0.1f && Math.abs(this.N) < 0.1f && Math.abs(this.O) < 0.1f && Math.abs(this.P) < 0.1f && this.R == 0 && this.S == 0 && Math.abs(this.T) < 0.1f && Math.abs(this.U) < 0.1f && Math.abs(this.V) < 0.1f && Math.abs(this.W) < 0.1f && this.a0 == 0 && Math.abs(this.b0) < 0.1f && this.d0.r()) {
            z = true;
        } else {
            z = false;
        }
        this.c0 = z;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        TextureView textureView;
        boolean drawChild = super.drawChild(canvas, view, j);
        vc8 vc8Var = this.z0;
        if (vc8Var != null && view == (textureView = this.m0)) {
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
            float measuredWidth2 = textureView.getMeasuredWidth() / vc8Var.getMeasuredWidth();
            canvas.scale(measuredWidth2, measuredWidth2);
            vc8Var.draw(canvas);
            canvas.restore();
        }
        return drawChild;
    }

    public final void e() {
        int i = this.a0;
        TextView textView = this.w0;
        TextView textView2 = this.v0;
        f6c f6cVar = this.M0;
        TextView textView3 = this.u0;
        if (i == 0) {
            Drawable mutate = textView3.getContext().getResources().getDrawable(2131232084).mutate();
            int i2 = j6c.ig;
            m7c.x(this, mutate, i2, f6cVar, PorterDuff.Mode.MULTIPLY);
            textView3.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, mutate, (Drawable) null, (Drawable) null);
            textView3.setTextColor(j6c.u0(i2, f6cVar));
            textView2.setCompoundDrawablesWithIntrinsicBounds(0, 2131232085, 0, 0);
            textView2.setTextColor(-1);
            textView.setCompoundDrawablesWithIntrinsicBounds(0, 2131232083, 0, 0);
            textView.setTextColor(-1);
        } else if (i == 1) {
            textView3.setCompoundDrawablesWithIntrinsicBounds(0, 2131232084, 0, 0);
            textView3.setTextColor(-1);
            Drawable mutate2 = textView3.getContext().getResources().getDrawable(2131232085).mutate();
            int i3 = j6c.ig;
            m7c.x(this, mutate2, i3, f6cVar, PorterDuff.Mode.MULTIPLY);
            textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, mutate2, (Drawable) null, (Drawable) null);
            textView2.setTextColor(j6c.u0(i3, f6cVar));
            textView.setCompoundDrawablesWithIntrinsicBounds(0, 2131232083, 0, 0);
            textView.setTextColor(-1);
        } else if (i == 2) {
            textView3.setCompoundDrawablesWithIntrinsicBounds(0, 2131232084, 0, 0);
            textView3.setTextColor(-1);
            textView2.setCompoundDrawablesWithIntrinsicBounds(0, 2131232085, 0, 0);
            textView2.setTextColor(-1);
            Drawable mutate3 = textView3.getContext().getResources().getDrawable(2131232083).mutate();
            int i4 = j6c.ig;
            m7c.x(this, mutate3, i4, f6cVar, PorterDuff.Mode.MULTIPLY);
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, mutate3, (Drawable) null, (Drawable) null);
            textView.setTextColor(j6c.u0(i4, f6cVar));
        }
        d();
    }

    public Bitmap getBitmap() {
        gn4 gn4Var = this.p0;
        if (gn4Var != null && gn4Var.f && gn4Var.isAlive()) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Bitmap[] bitmapArr = new Bitmap[1];
            try {
                if (gn4Var.postRunnable(new dn4(gn4Var, bitmapArr, countDownLatch, (byte) 0))) {
                    countDownLatch.await();
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
            return bitmapArr[0];
        }
        return null;
    }

    @Override
    public float getBlurAngle() {
        return this.h0;
    }

    public ao8 getBlurControl() {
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
        return y40.B(this.M, 100.0f, 0.3f, 1.0f);
    }

    public co8 getCurveControl() {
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
        return y40.A(this.T, 0.75f, 100.0f, 100.0f);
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

    public r07 getSavedFilterState() {
        r07 r07Var = new r07();
        r07Var.a = this.K;
        r07Var.c = this.L;
        r07Var.d = this.M;
        r07Var.e = this.N;
        r07Var.f = this.O;
        r07Var.g = this.P;
        r07Var.b = this.Q;
        r07Var.h = this.R;
        r07Var.i = this.S;
        r07Var.j = this.T;
        r07Var.k = this.U;
        r07Var.l = this.V;
        r07Var.m = this.W;
        r07Var.n = this.a0;
        r07Var.o = this.b0;
        r07Var.p = this.d0;
        r07Var.q = this.e0;
        r07Var.r = this.f0;
        r07Var.s = this.g0;
        r07Var.t = this.h0;
        this.i0 = r07Var;
        return r07Var;
    }

    @Override
    public float getShadowsValue() {
        return y40.A(this.U, 0.55f, 100.0f, 100.0f);
    }

    @Override
    public float getSharpenValue() {
        return y40.B(this.b0, 100.0f, 0.6f, 0.11f);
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
        yn0 yn0Var;
        gn4 gn4Var = this.p0;
        if (gn4Var == null || (yn0Var = gn4Var.M) == null) {
            return null;
        }
        synchronized (yn0Var.n) {
            if (!yn0Var.q) {
                return null;
            }
            return yn0Var.p;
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
            if (textureView instanceof xxc) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                yl9 yl9Var = ((xxc) textureView).c;
                float f = yl9Var.a;
                if (x >= f && x <= f + yl9Var.c) {
                    float f2 = yl9Var.b;
                    if (y >= f2 && y <= f2 + yl9Var.d) {
                        setShowOriginal(true);
                    }
                }
            } else if (motionEvent.getX() >= textureView.getX() && motionEvent.getY() >= textureView.getY() && motionEvent.getX() <= textureView.getX() + textureView.getWidth() && motionEvent.getY() <= textureView.getY() + textureView.getHeight()) {
                setShowOriginal(true);
            }
        }
        return true;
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
            int M = size - cm.M(28.0f);
            int M2 = cm.M(214.0f);
            boolean z = this.B0;
            if (!z) {
                i3 = cm.m;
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
            int ceil2 = (int) Math.ceil(((f5 - f4) / 2.0f) + cm.M(14.0f));
            float M3 = ((f6 - ceil) / 2.0f) + cm.M(14.0f);
            if (!z) {
                i4 = cm.m;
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
                i5 = cm.m;
            } else {
                i5 = 0;
            }
            float f8 = ceil3 - i5;
            float f9 = i8;
            float f10 = i9;
            co8 co8Var = this.t0;
            yl9 yl9Var = co8Var.e;
            yl9Var.a = f7;
            yl9Var.b = f8;
            yl9Var.c = f9;
            yl9Var.d = f10;
            ao8 ao8Var = this.s0;
            g4b g4bVar = ao8Var.d;
            g4bVar.a = f9;
            g4bVar.b = f10;
            ((FrameLayout.LayoutParams) ao8Var.getLayoutParams()).height = cm.M(38.0f) + i6;
            ((FrameLayout.LayoutParams) co8Var.getLayoutParams()).height = cm.M(28.0f) + i6;
            if (cm.R1()) {
                int M4 = cm.M(86.0f) * 10;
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
        d();
        int i = 0;
        while (true) {
            jo8 jo8Var = this.q0;
            if (i >= jo8Var.getChildCount()) {
                break;
            }
            View childAt = jo8Var.getChildAt(i);
            if ((childAt instanceof vn8) && RecyclerView.U(childAt) == this.b) {
                ((vn8) childAt).a(on6.M0(2131751085, null), 0, this.K);
                break;
            }
            i++;
        }
        gn4 gn4Var = this.p0;
        if (gn4Var != null) {
            gn4Var.b(true, false, false);
        }
    }
}
