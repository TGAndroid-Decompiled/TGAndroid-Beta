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
public final class sp8 extends FrameLayout implements fo4, ivb {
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
    public final krd M0;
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
    public final t35 d0;
    public final int e;
    public float e0;
    public final int f;
    public PointF f0;
    public float g0;
    public final int h;
    public float h0;
    public v17 i0;
    public final FrameLayout j0;
    public final TextView k0;
    public final TextView l0;
    public final TextureView m0;
    public final int n;
    public final boolean n0;
    public final boolean o0;
    public do4 p0;
    public final rp8 q0;
    public final int r;
    public final FrameLayout r0;
    public final int s;
    public final ip8 s0;
    public final kp8 t0;
    public final TextView u0;
    public final TextView v0;
    public final int w;
    public final TextView w0;
    public final int x;
    public final FrameLayout x0;
    public final int y;
    public final RadioButton[] y0;
    public final fe8 z0;

    public sp8(Context context, oje ojeVar, Bitmap bitmap, Bitmap bitmap2, int i, v17 v17Var, fe8 fe8Var, int i2, boolean z, boolean z2, po0 po0Var, final krd krdVar) {
        super(context);
        ?? r13;
        t35 t35Var;
        this.y0 = new RadioButton[4];
        this.I0 = new Rect();
        this.J0 = new Matrix();
        this.K0 = new Paint(2);
        this.o0 = z2;
        this.M0 = krdVar;
        boolean z3 = context instanceof BubbleActivity;
        this.B0 = z3;
        this.z0 = fe8Var;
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
        if (ojeVar == null) {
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
        if (v17Var != null) {
            this.K = v17Var.a;
            this.Q = v17Var.b;
            this.L = v17Var.c;
            this.M = v17Var.d;
            this.N = v17Var.e;
            this.O = v17Var.f;
            this.P = v17Var.g;
            this.R = v17Var.h;
            this.S = v17Var.i;
            this.T = v17Var.j;
            this.U = v17Var.k;
            this.V = v17Var.l;
            this.W = v17Var.m;
            this.a0 = v17Var.n;
            this.b0 = v17Var.o;
            t35Var = v17Var.p;
            this.d0 = t35Var;
            this.e0 = v17Var.q;
            this.f0 = v17Var.r;
            this.g0 = v17Var.s;
            this.c0 = v17Var.a();
            this.h0 = v17Var.t;
            this.i0 = v17Var;
        } else {
            t35Var = new t35();
            this.d0 = t35Var;
            this.e0 = 0.35f;
            this.f0 = new PointF(0.5f, 0.5f);
            this.g0 = 0.15f;
            this.h0 = 1.5707964f;
            this.c0 = true;
        }
        this.G0 = bitmap;
        this.H0 = bitmap2;
        this.L0 = i;
        if (ojeVar != null) {
            this.m0 = ojeVar;
            ojeVar.setDelegate(new lp8(this));
        } else {
            this.n0 = true;
            g36 g36Var = new g36((byte) 1, context, this);
            this.m0 = g36Var;
            if (z2) {
                addView(g36Var, tzg.e(-1, -1, 51));
            }
            g36Var.setVisibility(4);
            g36Var.setSurfaceTextureListener(new op8(this, z2, po0Var));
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
        paint2.setStrokeWidth(an.M(2.0f));
        paint2.setStyle(Paint.Style.STROKE);
        frameLayout.O = z3;
        this.s0 = frameLayout;
        frameLayout.setVisibility(4);
        if (z2) {
            addView((View) frameLayout, tzg.e(-1, -1, 51));
        }
        frameLayout.setDelegate(new lp8(this));
        kp8 kp8Var = new kp8(context, t35Var);
        this.t0 = kp8Var;
        kp8Var.setDelegate(new lp8(this));
        kp8Var.setVisibility(4);
        if (z2) {
            addView(kp8Var, tzg.e(-1, -1, 51));
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.j0 = frameLayout2;
        addView(frameLayout2, tzg.e(-1, (!z2 ? 40 : 0) + 186, 83));
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout3.setBackgroundColor(-16777216);
        frameLayout2.addView(frameLayout3, tzg.e(-1, 48, 83));
        TextView textView = new TextView(context);
        this.l0 = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setBackgroundDrawable(ord.d0(-12763843, 0, -1));
        textView.setPadding(an.M(20.0f), 0, an.M(20.0f), 0);
        textView.setText(qo6.M0(2131752532, null).toUpperCase());
        textView.setTypeface(an.o());
        frameLayout3.addView(textView, tzg.e(-2, -1, 51));
        TextView textView2 = new TextView(context);
        this.k0 = textView2;
        textView2.setTextSize(1, 14.0f);
        int i6 = ord.ig;
        qsd.X(textView2, i6, krdVar);
        textView2.setGravity(17);
        textView2.setBackgroundDrawable(ord.d0(-12763843, 0, -1));
        textView2.setPadding(an.M(20.0f), 0, an.M(20.0f), 0);
        textView2.setText(qo6.M0(2131751277, null).toUpperCase());
        textView2.setTypeface(an.o());
        frameLayout3.addView(textView2, tzg.e(-2, -1, 53));
        LinearLayout linearLayout = new LinearLayout(context);
        frameLayout3.addView(linearLayout, tzg.e(-2, -1, 1));
        ImageView imageView = new ImageView(context);
        this.D0 = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232298);
        qsd.s(imageView, i6, krdVar, PorterDuff.Mode.MULTIPLY);
        imageView.setBackgroundDrawable(ord.d0(1090519039, 1, -1));
        linearLayout.addView(imageView, tzg.o(56, 48));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final sp8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                krd krdVar2 = krdVar;
                sp8 sp8Var = this.b;
                switch (b) {
                    case 0:
                        sp8Var.C0 = (byte) 0;
                        qsd.s(sp8Var.D0, ord.ig, krdVar2, PorterDuff.Mode.MULTIPLY);
                        sp8Var.E0.setColorFilter((ColorFilter) null);
                        sp8Var.F0.setColorFilter((ColorFilter) null);
                        sp8Var.c();
                        return;
                    case 1:
                        sp8Var.C0 = (byte) 1;
                        sp8Var.D0.setColorFilter((ColorFilter) null);
                        qsd.s(sp8Var.E0, ord.ig, krdVar2, PorterDuff.Mode.MULTIPLY);
                        sp8Var.F0.setColorFilter((ColorFilter) null);
                        sp8Var.c();
                        return;
                    default:
                        sp8Var.C0 = (byte) 2;
                        sp8Var.D0.setColorFilter((ColorFilter) null);
                        sp8Var.E0.setColorFilter((ColorFilter) null);
                        qsd.s(sp8Var.F0, ord.ig, krdVar2, PorterDuff.Mode.MULTIPLY);
                        sp8Var.c();
                        return;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.E0 = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232293);
        imageView2.setBackgroundDrawable(ord.d0(1090519039, 1, -1));
        linearLayout.addView(imageView2, tzg.o(56, 48));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final sp8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                krd krdVar2 = krdVar;
                sp8 sp8Var = this.b;
                switch (b) {
                    case 0:
                        sp8Var.C0 = (byte) 0;
                        qsd.s(sp8Var.D0, ord.ig, krdVar2, PorterDuff.Mode.MULTIPLY);
                        sp8Var.E0.setColorFilter((ColorFilter) null);
                        sp8Var.F0.setColorFilter((ColorFilter) null);
                        sp8Var.c();
                        return;
                    case 1:
                        sp8Var.C0 = (byte) 1;
                        sp8Var.D0.setColorFilter((ColorFilter) null);
                        qsd.s(sp8Var.E0, ord.ig, krdVar2, PorterDuff.Mode.MULTIPLY);
                        sp8Var.F0.setColorFilter((ColorFilter) null);
                        sp8Var.c();
                        return;
                    default:
                        sp8Var.C0 = (byte) 2;
                        sp8Var.D0.setColorFilter((ColorFilter) null);
                        sp8Var.E0.setColorFilter((ColorFilter) null);
                        qsd.s(sp8Var.F0, ord.ig, krdVar2, PorterDuff.Mode.MULTIPLY);
                        sp8Var.c();
                        return;
                }
            }
        });
        if (ojeVar != null) {
            imageView2.setVisibility(8);
        }
        ImageView imageView3 = new ImageView(context);
        this.F0 = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131232295);
        imageView3.setBackgroundDrawable(ord.d0(1090519039, 1, -1));
        linearLayout.addView(imageView3, tzg.o(56, 48));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final sp8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                krd krdVar2 = krdVar;
                sp8 sp8Var = this.b;
                switch (b) {
                    case 0:
                        sp8Var.C0 = (byte) 0;
                        qsd.s(sp8Var.D0, ord.ig, krdVar2, PorterDuff.Mode.MULTIPLY);
                        sp8Var.E0.setColorFilter((ColorFilter) null);
                        sp8Var.F0.setColorFilter((ColorFilter) null);
                        sp8Var.c();
                        return;
                    case 1:
                        sp8Var.C0 = (byte) 1;
                        sp8Var.D0.setColorFilter((ColorFilter) null);
                        qsd.s(sp8Var.E0, ord.ig, krdVar2, PorterDuff.Mode.MULTIPLY);
                        sp8Var.F0.setColorFilter((ColorFilter) null);
                        sp8Var.c();
                        return;
                    default:
                        sp8Var.C0 = (byte) 2;
                        sp8Var.D0.setColorFilter((ColorFilter) null);
                        sp8Var.E0.setColorFilter((ColorFilter) null);
                        qsd.s(sp8Var.F0, ord.ig, krdVar2, PorterDuff.Mode.MULTIPLY);
                        sp8Var.c();
                        return;
                }
            }
        });
        rp8 rp8Var = new rp8(context);
        this.q0 = rp8Var;
        xh6 xh6Var = new xh6();
        xh6Var.i1(1);
        rp8Var.setLayoutManager(xh6Var);
        rp8Var.setClipToPadding(false);
        rp8Var.setOverScrollMode(2);
        rp8Var.setAdapter(new ma2(this, context, (byte) 10));
        frameLayout2.addView(rp8Var, tzg.e(-1, (!z2 ? 60 : 0) + 120, 51));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.x0 = frameLayout4;
        frameLayout4.setVisibility(4);
        frameLayout2.addView(frameLayout4, tzg.d(-1, 78.0f, 1, 0.0f, (!z2 ? 40 : 0) + 40, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        frameLayout4.addView(linearLayout2, tzg.e(-2, -2, 1));
        int i7 = 0;
        while (i7 < 4) {
            FrameLayout frameLayout5 = new FrameLayout(context);
            frameLayout5.setTag(Integer.valueOf(i7));
            this.y0[i7] = new RadioButton(context);
            this.y0[i7].setSize(an.M(20.0f));
            frameLayout5.addView(this.y0[i7], tzg.e(30, 30, 49));
            TextView textView3 = new TextView(context);
            textView3.setTextSize(1, 12.0f);
            textView3.setGravity(16);
            if (i7 == 0) {
                String M0 = qo6.M0(2131751615, null);
                textView3.setText(M0.substring(0, 1).toUpperCase() + M0.substring(1).toLowerCase());
                textView3.setTextColor(-1);
                this.y0[i7].b(-1, -1);
            } else if (i7 == 1) {
                String M02 = qo6.M0(2131751612, null);
                textView3.setText(M02.substring(0, 1).toUpperCase() + M02.substring(1).toLowerCase());
                textView3.setTextColor(-1684147);
                this.y0[i7].b(-1684147, -1684147);
            } else if (i7 == 2) {
                String M03 = qo6.M0(2131751613, null);
                textView3.setText(M03.substring(0, 1).toUpperCase() + M03.substring(1).toLowerCase());
                textView3.setTextColor(-10831009);
                this.y0[i7].b(-10831009, -10831009);
            } else if (i7 == 3) {
                String M04 = qo6.M0(2131751614, null);
                textView3.setText(M04.substring(0, 1).toUpperCase() + M04.substring(1).toLowerCase());
                textView3.setTextColor(-12734994);
                this.y0[i7].b(-12734994, -12734994);
            }
            frameLayout5.addView(textView3, tzg.d(-2, -2.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
            linearLayout2.addView(frameLayout5, tzg.k(i7 == 0 ? 0.0f : 30.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            frameLayout5.setOnClickListener(new View.OnClickListener(this) {
                public final sp8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    boolean z4;
                    byte b = r2;
                    sp8 sp8Var = this.b;
                    switch (b) {
                        case 0:
                            int intValue = ((Integer) view.getTag()).intValue();
                            sp8Var.d0.a = intValue;
                            for (int i8 = 0; i8 < 4; i8++) {
                                RadioButton radioButton = sp8Var.y0[i8];
                                if (i8 == intValue) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                radioButton.a(z4, true);
                            }
                            sp8Var.t0.invalidate();
                            return;
                        case 1:
                            sp8Var.a0 = 0;
                            sp8Var.e();
                            sp8Var.s0.setVisibility(4);
                            do4 do4Var = sp8Var.p0;
                            if (do4Var != null) {
                                do4Var.b(false, false, false);
                                return;
                            }
                            return;
                        case 2:
                            sp8Var.a0 = 1;
                            sp8Var.e();
                            ip8 ip8Var = sp8Var.s0;
                            ip8Var.setVisibility(0);
                            ip8Var.setType(1);
                            do4 do4Var2 = sp8Var.p0;
                            if (do4Var2 != null) {
                                do4Var2.b(false, false, false);
                                return;
                            }
                            return;
                        default:
                            sp8Var.a0 = 2;
                            sp8Var.e();
                            ip8 ip8Var2 = sp8Var.s0;
                            ip8Var2.setVisibility(0);
                            ip8Var2.setType(0);
                            do4 do4Var3 = sp8Var.p0;
                            if (do4Var3 != null) {
                                do4Var3.b(false, false, false);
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
        this.j0.addView(frameLayout6, tzg.d(280, 60.0f, 1, 0.0f, (!z2 ? 40 : 0) + 40, 0.0f, 0.0f));
        TextView textView4 = new TextView(context);
        this.u0 = textView4;
        textView4.setCompoundDrawablePadding(an.M(2.0f));
        textView4.setTextSize(1, 13.0f);
        textView4.setGravity(1);
        textView4.setText(qo6.M0(2131753628, null));
        frameLayout6.addView(textView4, tzg.c(60.0f, 80));
        textView4.setOnClickListener(new View.OnClickListener(this) {
            public final sp8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z4;
                byte b = r2;
                sp8 sp8Var = this.b;
                switch (b) {
                    case 0:
                        int intValue = ((Integer) view.getTag()).intValue();
                        sp8Var.d0.a = intValue;
                        for (int i8 = 0; i8 < 4; i8++) {
                            RadioButton radioButton = sp8Var.y0[i8];
                            if (i8 == intValue) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            radioButton.a(z4, true);
                        }
                        sp8Var.t0.invalidate();
                        return;
                    case 1:
                        sp8Var.a0 = 0;
                        sp8Var.e();
                        sp8Var.s0.setVisibility(4);
                        do4 do4Var = sp8Var.p0;
                        if (do4Var != null) {
                            do4Var.b(false, false, false);
                            return;
                        }
                        return;
                    case 2:
                        sp8Var.a0 = 1;
                        sp8Var.e();
                        ip8 ip8Var = sp8Var.s0;
                        ip8Var.setVisibility(0);
                        ip8Var.setType(1);
                        do4 do4Var2 = sp8Var.p0;
                        if (do4Var2 != null) {
                            do4Var2.b(false, false, false);
                            return;
                        }
                        return;
                    default:
                        sp8Var.a0 = 2;
                        sp8Var.e();
                        ip8 ip8Var2 = sp8Var.s0;
                        ip8Var2.setVisibility(0);
                        ip8Var2.setType(0);
                        do4 do4Var3 = sp8Var.p0;
                        if (do4Var3 != null) {
                            do4Var3.b(false, false, false);
                            return;
                        }
                        return;
                }
            }
        });
        TextView textView5 = new TextView(context);
        this.v0 = textView5;
        textView5.setCompoundDrawablePadding(an.M(2.0f));
        textView5.setTextSize(1, 13.0f);
        textView5.setGravity(1);
        textView5.setText(qo6.M0(2131753627, null));
        frameLayout6.addView(textView5, tzg.d(80, 80.0f, 51, 100.0f, 0.0f, 0.0f, 0.0f));
        textView5.setOnClickListener(new View.OnClickListener(this) {
            public final sp8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z4;
                byte b = r2;
                sp8 sp8Var = this.b;
                switch (b) {
                    case 0:
                        int intValue = ((Integer) view.getTag()).intValue();
                        sp8Var.d0.a = intValue;
                        for (int i8 = 0; i8 < 4; i8++) {
                            RadioButton radioButton = sp8Var.y0[i8];
                            if (i8 == intValue) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            radioButton.a(z4, true);
                        }
                        sp8Var.t0.invalidate();
                        return;
                    case 1:
                        sp8Var.a0 = 0;
                        sp8Var.e();
                        sp8Var.s0.setVisibility(4);
                        do4 do4Var = sp8Var.p0;
                        if (do4Var != null) {
                            do4Var.b(false, false, false);
                            return;
                        }
                        return;
                    case 2:
                        sp8Var.a0 = 1;
                        sp8Var.e();
                        ip8 ip8Var = sp8Var.s0;
                        ip8Var.setVisibility(0);
                        ip8Var.setType(1);
                        do4 do4Var2 = sp8Var.p0;
                        if (do4Var2 != null) {
                            do4Var2.b(false, false, false);
                            return;
                        }
                        return;
                    default:
                        sp8Var.a0 = 2;
                        sp8Var.e();
                        ip8 ip8Var2 = sp8Var.s0;
                        ip8Var2.setVisibility(0);
                        ip8Var2.setType(0);
                        do4 do4Var3 = sp8Var.p0;
                        if (do4Var3 != null) {
                            do4Var3.b(false, false, false);
                            return;
                        }
                        return;
                }
            }
        });
        TextView textView6 = new TextView(context);
        this.w0 = textView6;
        textView6.setCompoundDrawablePadding(an.M(2.0f));
        textView6.setTextSize(1, 13.0f);
        textView6.setGravity(1);
        textView6.setText(qo6.M0(2131753629, null));
        frameLayout6.addView(textView6, tzg.d(80, 80.0f, 51, 200.0f, 0.0f, 0.0f, 0.0f));
        textView6.setOnClickListener(new View.OnClickListener(this) {
            public final sp8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                boolean z4;
                byte b = r2;
                sp8 sp8Var = this.b;
                switch (b) {
                    case 0:
                        int intValue = ((Integer) view.getTag()).intValue();
                        sp8Var.d0.a = intValue;
                        for (int i8 = 0; i8 < 4; i8++) {
                            RadioButton radioButton = sp8Var.y0[i8];
                            if (i8 == intValue) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            radioButton.a(z4, true);
                        }
                        sp8Var.t0.invalidate();
                        return;
                    case 1:
                        sp8Var.a0 = 0;
                        sp8Var.e();
                        sp8Var.s0.setVisibility(4);
                        do4 do4Var = sp8Var.p0;
                        if (do4Var != null) {
                            do4Var.b(false, false, false);
                            return;
                        }
                        return;
                    case 2:
                        sp8Var.a0 = 1;
                        sp8Var.e();
                        ip8 ip8Var = sp8Var.s0;
                        ip8Var.setVisibility(0);
                        ip8Var.setType(1);
                        do4 do4Var2 = sp8Var.p0;
                        if (do4Var2 != null) {
                            do4Var2.b(false, false, false);
                            return;
                        }
                        return;
                    default:
                        sp8Var.a0 = 2;
                        sp8Var.e();
                        ip8 ip8Var2 = sp8Var.s0;
                        ip8Var2.setVisibility(0);
                        ip8Var2.setType(0);
                        do4 do4Var3 = sp8Var.p0;
                        if (do4Var3 != null) {
                            do4Var3.b(false, false, false);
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
            ((FrameLayout.LayoutParams) this.m0.getLayoutParams()).topMargin = an.m;
        }
        ((FrameLayout.LayoutParams) this.t0.getLayoutParams()).topMargin = an.m;
    }

    private void setShowOriginal(boolean z) {
        if (this.a != z) {
            this.a = z;
            do4 do4Var = this.p0;
            if (do4Var != null) {
                do4Var.b(false, false, false);
            }
        }
    }

    public final boolean a() {
        v17 v17Var = this.i0;
        float f = this.K;
        t35 t35Var = this.d0;
        if (v17Var != null) {
            if (f == v17Var.a && this.M == v17Var.d && this.T == v17Var.j && this.L == v17Var.c && this.N == v17Var.e && this.O == v17Var.f && this.V == v17Var.l && this.U == v17Var.k && this.W == v17Var.m && this.b0 == v17Var.o && this.P == v17Var.g && this.Q == v17Var.b && this.S == v17Var.i && this.R == v17Var.h && t35Var.r()) {
                return false;
            }
            return true;
        } else if (f == 0.0f && this.M == 0.0f && this.T == 0.0f && this.L == 0.0f && this.N == 0.0f && this.O == 0.0f && this.V == 0.0f && this.U == 0.0f && this.W == 0.0f && this.b0 == 0.0f && this.P == 0.0f && this.Q == 0.0f && this.S == 0 && this.R == 0 && t35Var.r()) {
            return false;
        } else {
            return true;
        }
    }

    public final void b() {
        boolean z = this.n0;
        TextureView textureView = this.m0;
        if (z) {
            do4 do4Var = this.p0;
            if (do4Var != null) {
                do4Var.postRunnable(new bo4(do4Var, (byte) 0));
                this.p0 = null;
            }
            textureView.setVisibility(8);
        } else if (textureView instanceof oje) {
            oje ojeVar = (oje) textureView;
            v17 v17Var = this.i0;
            if (v17Var == null) {
                ojeVar.setDelegate(null);
                return;
            }
            do4 do4Var2 = this.p0;
            if (do4Var2 != null) {
                do4Var2.c(new hk3(v17Var, (byte) 6));
            }
        }
    }

    public final void c() {
        boolean z;
        byte b = this.C0;
        rp8 rp8Var = this.q0;
        kp8 kp8Var = this.t0;
        FrameLayout frameLayout = this.x0;
        FrameLayout frameLayout2 = this.r0;
        ip8 ip8Var = this.s0;
        if (b == 0) {
            ip8Var.setVisibility(4);
            frameLayout2.setVisibility(4);
            frameLayout.setVisibility(4);
            kp8Var.setVisibility(4);
            rp8Var.setVisibility(0);
        } else if (b == 1) {
            rp8Var.setVisibility(4);
            frameLayout.setVisibility(4);
            kp8Var.setVisibility(4);
            frameLayout2.setVisibility(0);
            if (this.a0 != 0) {
                ip8Var.setVisibility(0);
            }
            e();
        } else if (b == 2) {
            rp8Var.setVisibility(4);
            frameLayout2.setVisibility(4);
            ip8Var.setVisibility(4);
            frameLayout.setVisibility(0);
            kp8Var.setVisibility(0);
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
        fe8 fe8Var = this.z0;
        if (fe8Var != null && view == (textureView = this.m0)) {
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
            float measuredWidth2 = textureView.getMeasuredWidth() / fe8Var.getMeasuredWidth();
            canvas.scale(measuredWidth2, measuredWidth2);
            fe8Var.draw(canvas);
            canvas.restore();
        }
        return drawChild;
    }

    public final void e() {
        int i = this.a0;
        TextView textView = this.w0;
        TextView textView2 = this.v0;
        krd krdVar = this.M0;
        TextView textView3 = this.u0;
        if (i == 0) {
            Drawable mutate = textView3.getContext().getResources().getDrawable(2131232085).mutate();
            int i2 = ord.ig;
            qsd.x(this, mutate, i2, krdVar, PorterDuff.Mode.MULTIPLY);
            textView3.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, mutate, (Drawable) null, (Drawable) null);
            textView3.setTextColor(ord.u0(i2, krdVar));
            textView2.setCompoundDrawablesWithIntrinsicBounds(0, 2131232086, 0, 0);
            textView2.setTextColor(-1);
            textView.setCompoundDrawablesWithIntrinsicBounds(0, 2131232084, 0, 0);
            textView.setTextColor(-1);
        } else if (i == 1) {
            textView3.setCompoundDrawablesWithIntrinsicBounds(0, 2131232085, 0, 0);
            textView3.setTextColor(-1);
            Drawable mutate2 = textView3.getContext().getResources().getDrawable(2131232086).mutate();
            int i3 = ord.ig;
            qsd.x(this, mutate2, i3, krdVar, PorterDuff.Mode.MULTIPLY);
            textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, mutate2, (Drawable) null, (Drawable) null);
            textView2.setTextColor(ord.u0(i3, krdVar));
            textView.setCompoundDrawablesWithIntrinsicBounds(0, 2131232084, 0, 0);
            textView.setTextColor(-1);
        } else if (i == 2) {
            textView3.setCompoundDrawablesWithIntrinsicBounds(0, 2131232085, 0, 0);
            textView3.setTextColor(-1);
            textView2.setCompoundDrawablesWithIntrinsicBounds(0, 2131232086, 0, 0);
            textView2.setTextColor(-1);
            Drawable mutate3 = textView3.getContext().getResources().getDrawable(2131232084).mutate();
            int i4 = ord.ig;
            qsd.x(this, mutate3, i4, krdVar, PorterDuff.Mode.MULTIPLY);
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, mutate3, (Drawable) null, (Drawable) null);
            textView.setTextColor(ord.u0(i4, krdVar));
        }
        d();
    }

    public Bitmap getBitmap() {
        do4 do4Var = this.p0;
        if (do4Var != null && do4Var.f && do4Var.isAlive()) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Bitmap[] bitmapArr = new Bitmap[1];
            try {
                if (do4Var.postRunnable(new jn4(do4Var, bitmapArr, countDownLatch, (byte) 2))) {
                    countDownLatch.await();
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
            return bitmapArr[0];
        }
        return null;
    }

    @Override
    public float getBlurAngle() {
        return this.h0;
    }

    public ip8 getBlurControl() {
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
        return w50.B(this.M, 100.0f, 0.3f, 1.0f);
    }

    public kp8 getCurveControl() {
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
        return w50.A(this.T, 0.75f, 100.0f, 100.0f);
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

    public v17 getSavedFilterState() {
        v17 v17Var = new v17();
        v17Var.a = this.K;
        v17Var.c = this.L;
        v17Var.d = this.M;
        v17Var.e = this.N;
        v17Var.f = this.O;
        v17Var.g = this.P;
        v17Var.b = this.Q;
        v17Var.h = this.R;
        v17Var.i = this.S;
        v17Var.j = this.T;
        v17Var.k = this.U;
        v17Var.l = this.V;
        v17Var.m = this.W;
        v17Var.n = this.a0;
        v17Var.o = this.b0;
        v17Var.p = this.d0;
        v17Var.q = this.e0;
        v17Var.r = this.f0;
        v17Var.s = this.g0;
        v17Var.t = this.h0;
        this.i0 = v17Var;
        return v17Var;
    }

    @Override
    public float getShadowsValue() {
        return w50.A(this.U, 0.55f, 100.0f, 100.0f);
    }

    @Override
    public float getSharpenValue() {
        return w50.B(this.b0, 100.0f, 0.6f, 0.11f);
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
        uo0 uo0Var;
        do4 do4Var = this.p0;
        if (do4Var == null || (uo0Var = do4Var.M) == null) {
            return null;
        }
        synchronized (uo0Var.n) {
            if (!uo0Var.q) {
                return null;
            }
            return uo0Var.p;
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
            if (textureView instanceof oje) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                mn9 mn9Var = ((oje) textureView).c;
                float f = mn9Var.a;
                if (x >= f && x <= f + mn9Var.c) {
                    float f2 = mn9Var.b;
                    if (y >= f2 && y <= f2 + mn9Var.d) {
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
    public final ByteBuffer n() {
        t35 t35Var = this.d0;
        t35Var.c();
        return (ByteBuffer) t35Var.f;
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
            int M = size - an.M(28.0f);
            int M2 = an.M(214.0f);
            boolean z = this.B0;
            if (!z) {
                i3 = an.m;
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
            int ceil2 = (int) Math.ceil(((f5 - f4) / 2.0f) + an.M(14.0f));
            float M3 = ((f6 - ceil) / 2.0f) + an.M(14.0f);
            if (!z) {
                i4 = an.m;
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
                i5 = an.m;
            } else {
                i5 = 0;
            }
            float f8 = ceil3 - i5;
            float f9 = i8;
            float f10 = i9;
            kp8 kp8Var = this.t0;
            mn9 mn9Var = kp8Var.e;
            mn9Var.a = f7;
            mn9Var.b = f8;
            mn9Var.c = f9;
            mn9Var.d = f10;
            ip8 ip8Var = this.s0;
            v5b v5bVar = ip8Var.d;
            v5bVar.a = f9;
            v5bVar.b = f10;
            ((FrameLayout.LayoutParams) ip8Var.getLayoutParams()).height = an.M(38.0f) + i6;
            ((FrameLayout.LayoutParams) kp8Var.getLayoutParams()).height = an.M(28.0f) + i6;
            if (an.S1()) {
                int M4 = an.M(86.0f) * 10;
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
            rp8 rp8Var = this.q0;
            if (i >= rp8Var.getChildCount()) {
                break;
            }
            View childAt = rp8Var.getChildAt(i);
            if ((childAt instanceof dp8) && RecyclerView.U(childAt) == this.b) {
                ((dp8) childAt).a(qo6.M0(2131751049, null), 0, this.K);
                break;
            }
            i++;
        }
        do4 do4Var = this.p0;
        if (do4Var != null) {
            do4Var.b(true, false, false);
        }
    }

    @Override
    public final boolean x() {
        if (!this.a && !this.c0) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean y() {
        return !this.d0.r();
    }
}
