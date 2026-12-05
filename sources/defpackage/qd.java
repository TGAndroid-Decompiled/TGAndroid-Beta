package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.RadialProgressView;
public class qd extends Dialog implements Drawable.Callback, nt7 {
    public static final int k1 = 0;
    public final Drawable A0;
    public final Rect B0;
    public final float C0;
    public Bitmap D0;
    public final BitmapDrawable[] E;
    public Matrix E0;
    public final boolean[] F;
    public BitmapShader F0;
    public final AnimatorSet[] G;
    public Paint G0;
    public byte H;
    public Paint H0;
    public boolean I;
    public boolean I0;
    public int J;
    public boolean J0;
    public DialogInterface.OnCancelListener K;
    public boolean K0;
    public qd L;
    public boolean L0;
    public int M;
    public final cd M0;
    public DialogInterface.OnClickListener N;
    public final cd N0;
    public DialogInterface.OnDismissListener O;
    public final ArrayList O0;
    public fkc P;
    public float P0;
    public CharSequence[] Q;
    public boolean Q0;
    public int[] R;
    public float R0;
    public CharSequence S;
    public final hvb S0;
    public String T;
    public boolean T0;
    public CharSequence U;
    public boolean U0;
    public int V;
    public int V0;
    public View W;
    public int W0;
    public boolean X;
    public long X0;
    public int Y;
    public boolean Y0;
    public byte Z;
    public FrameLayout Z0;
    public int a;
    public HashMap a0;
    public gf0 a1;
    public View b;
    public short b0;
    public ld b1;
    public TextView c;
    public Drawable c0;
    public int c1;
    public zw3 d;
    public int d0;
    public int d1;
    public int e;
    public int e0;
    public int e1;
    public ywa f;
    public hvb f0;
    public int f1;
    public final byte g0;
    public int g1;
    public TextView h;
    public int h0;
    public boolean h1;
    public boolean i0;
    public boolean i1;
    public boolean j0;
    public final od j1;
    public boolean k0;
    public x89 l0;
    public CharSequence m0;
    public zw3 n;
    public nd n0;
    public String o0;
    public nd p0;
    public String q0;
    public FrameLayout r;
    public lp9 r0;
    public FrameLayout s;
    public String s0;
    public nd t0;
    public ViewGroup u0;
    public w86 v0;
    public gd w;
    public TextView w0;
    public LinearLayout x;
    public n56 x0;
    public kd y;
    public final int[] y0;
    public boolean z0;

    public qd(int i, hvb hvbVar, Context context) {
        super(context, 2131755352);
        boolean z;
        boolean z2;
        float f;
        this.a = -1;
        this.e = -2;
        this.E = new BitmapDrawable[2];
        this.F = new boolean[2];
        this.G = new AnimatorSet[2];
        this.H = (byte) 12;
        this.J = lvb.H5;
        this.b0 = (short) 132;
        this.e0 = -1;
        this.i0 = true;
        this.j0 = true;
        this.k0 = true;
        this.y0 = new int[2];
        this.z0 = true;
        this.M0 = new cd(this, (byte) 0);
        this.N0 = new cd(this, (byte) 1);
        this.O0 = new ArrayList();
        this.Q0 = true;
        this.R0 = 0.5f;
        this.T0 = true;
        this.c1 = -1;
        this.j1 = new od(this, (byte) 0);
        this.S0 = hvbVar;
        this.g0 = i;
        int i2 = lvb.h5;
        this.c1 = i2;
        int e = e(i2);
        this.V0 = e;
        if (pl.B(e) < 0.721f) {
            z = true;
        } else {
            z = false;
        }
        if (tla.o() >= 2 && rc6.e(256) && z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.U0 = z2;
        Rect rect = new Rect();
        this.B0 = rect;
        if (i != 3 || this.U0) {
            Drawable e2 = a10.e(context, 2131232591);
            this.A0 = e2;
            if (i == 3) {
                f = 0.55f;
            } else if (z) {
                f = 0.8f;
            } else {
                f = 0.985f;
            }
            this.C0 = f;
            e2.setColorFilter(new PorterDuffColorFilter(this.V0, PorterDuff.Mode.MULTIPLY));
            e2.getPadding(rect);
        }
        this.I = i == 3;
    }

    public static boolean a(View view) {
        if (!view.onCheckIsTextEditor()) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                while (childCount > 0) {
                    childCount--;
                    if (a(viewGroup.getChildAt(childCount))) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void b(long j) {
        long currentTimeMillis = System.currentTimeMillis() - this.X0;
        if (currentTimeMillis < j) {
            pl.f3(new cd(this, (byte) 0), currentTimeMillis - j);
        } else {
            dismiss();
        }
    }

    public final View c(int i) {
        ViewGroup viewGroup = this.u0;
        if (viewGroup != null) {
            return viewGroup.findViewWithTag(Integer.valueOf(i));
        }
        return null;
    }

    public final int d() {
        int M;
        int M2 = (pl.q.x - pl.M(48.0f)) - (this.W0 << 1);
        if (pl.Q1()) {
            if (pl.P1()) {
                M = pl.M(446.0f);
            } else {
                M = pl.M(496.0f);
            }
        } else {
            M = pl.M(356.0f);
        }
        int min = Math.min(M, M2);
        Rect rect = this.B0;
        return min + rect.left + rect.right;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zw3 zw3Var;
        if (i == rt7.n4 && (zw3Var = this.n) != null) {
            zw3Var.invalidate();
        }
    }

    @Override
    public void dismiss() {
        Bitmap bitmap;
        fkc fkcVar = this.P;
        if (fkcVar != null) {
            this.P = null;
            fkcVar.a(new cd(this, (byte) 0));
        } else if (!this.i1) {
            this.i1 = true;
            rt7.e().n(this, rt7.n4);
            DialogInterface.OnDismissListener onDismissListener = this.O;
            if (onDismissListener != null) {
                onDismissListener.onDismiss(this);
            }
            qd qdVar = this.L;
            if (qdVar != null) {
                qdVar.dismiss();
            }
            try {
                super.dismiss();
            } catch (Throwable unused) {
            }
            pl.r(this.N0);
            if (this.F0 != null && (bitmap = this.D0) != null) {
                bitmap.recycle();
                this.F0 = null;
                this.G0 = null;
                this.D0 = null;
            }
        }
    }

    public int e(int i) {
        return lvb.v0(i, this.S0);
    }

    public final ViewGroup f(boolean z) {
        Object[] objArr;
        float f;
        float f2;
        float f3;
        float f4;
        int i;
        int i2;
        int i3;
        byte b;
        int i4;
        float f5;
        float f6;
        float f7;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        float f8;
        ld ldVar = new ld(this, getContext());
        this.b1 = ldVar;
        ldVar.setOrientation(1);
        boolean z2 = this.U0;
        byte b2 = this.g0;
        if ((z2 || b2 == 3) && b2 != 2) {
            this.b1.setBackground(null);
            this.b1.setPadding(0, 0, 0, 0);
            if (this.U0) {
                this.b1.setWillNotDraw(false);
            }
        } else {
            this.b1.setBackground(null);
            this.b1.setPadding(0, 0, 0, 0);
            this.b1.setBackground(this.A0);
            ld ldVar2 = this.b1;
            gj gjVar = ppc.a;
            ldVar2.setOutlineProvider(new npc(pl.M(8.0f), pl.M(20.0f)));
            this.b1.setClipToOutline(true);
        }
        ViewGroup viewGroup = this.b1;
        boolean z3 = this.Y0;
        hvb hvbVar = this.S0;
        if (z3) {
            if (this.Z0 == null) {
                FrameLayout frameLayout = new FrameLayout(getContext());
                this.Z0 = frameLayout;
                frameLayout.setOnClickListener(new View.OnClickListener(this) {
                    public final qd b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b3 = r2;
                        qd qdVar = this.b;
                        switch (b3) {
                            case 0:
                                qdVar.dismiss();
                                return;
                            case 1:
                                new i6b(qdVar.getContext(), qdVar.S0).show();
                                return;
                            default:
                                DialogInterface.OnClickListener onClickListener = qdVar.N;
                                if (onClickListener != null) {
                                    onClickListener.onClick(qdVar, ((Integer) view.getTag()).intValue());
                                }
                                qdVar.dismiss();
                                return;
                        }
                    }
                });
            }
            if (this.a1 == null) {
                gf0 gf0Var = new gf0(nic.t0, hvbVar, getContext());
                this.a1 = gf0Var;
                x6f.a(gf0Var);
                this.a1.setOnClickListener(new View.OnClickListener(this) {
                    public final qd b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b3 = r2;
                        qd qdVar = this.b;
                        switch (b3) {
                            case 0:
                                qdVar.dismiss();
                                return;
                            case 1:
                                new i6b(qdVar.getContext(), qdVar.S0).show();
                                return;
                            default:
                                DialogInterface.OnClickListener onClickListener = qdVar.N;
                                if (onClickListener != null) {
                                    onClickListener.onClick(qdVar, ((Integer) view.getTag()).intValue());
                                }
                                qdVar.dismiss();
                                return;
                        }
                    }
                });
            }
            pl.D2(this.b1);
            pl.D2(this.a1);
            this.Z0.addView(this.b1, j0f.e(-2, -2, 17));
            this.Z0.addView(this.a1, j0f.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
            viewGroup = this.Z0;
        }
        if (z) {
            if (this.Y0) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.gravity = 119;
                setContentView(viewGroup, layoutParams);
            } else if (this.a > 0) {
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
                layoutParams2.gravity = 17;
                setContentView(viewGroup, layoutParams2);
            } else {
                setContentView(viewGroup);
            }
        }
        if (this.m0 == null && this.o0 == null && this.q0 == null && this.s0 == null) {
            objArr = null;
        } else {
            objArr = 1;
        }
        if (this.V == 0 && this.Y == 0 && this.c0 == null) {
            View view = this.W;
            if (view != null) {
                view.setPadding(0, 0, 0, 0);
                f = 16.0f;
                this.b1.addView(this.W, j0f.t(-1, this.b0, 51, 0, 0, 0, 0));
            } else {
                f = 16.0f;
            }
        } else {
            f = 16.0f;
            ?? imageView = new ImageView(getContext());
            this.l0 = imageView;
            Drawable drawable = this.c0;
            if (drawable != null) {
                imageView.setImageDrawable(drawable);
                Drawable drawable2 = this.c0;
                if (drawable2 instanceof zy) {
                    zy zyVar = (zy) drawable2;
                    this.l0.addOnAttachStateChangeListener(new fd(zyVar, (byte) 0));
                    zyVar.a(this.l0);
                }
            } else {
                int i17 = this.V;
                if (i17 != 0) {
                    imageView.setImageResource(i17);
                } else {
                    imageView.setAutoRepeat(this.T0);
                    x89 x89Var = this.l0;
                    int i18 = this.Y;
                    byte b3 = this.Z;
                    x89Var.f(i18, b3, b3, null);
                    if (this.a0 != null) {
                        u89 animatedDrawable = this.l0.getAnimatedDrawable();
                        for (Map.Entry entry : this.a0.entrySet()) {
                            Integer num = (Integer) entry.getValue();
                            num.getClass();
                            animatedDrawable.s.put((String) entry.getKey(), num);
                            animatedDrawable.C();
                        }
                        this.d1 = this.d0;
                    }
                    this.l0.d();
                }
            }
            this.l0.setScaleType(ImageView.ScaleType.CENTER);
            if (this.X) {
                this.l0.setBackground(new pd(this.l0, this.d0, pl.M(52.0f) + this.Z, this.e0, this.f0));
                this.b0 = (short) 92;
            } else {
                int i19 = this.e0;
                x89 x89Var2 = this.l0;
                if (i19 >= 0) {
                    jwb.B(x89Var2, lvb.c0(pl.M(10.0f), 0, this.d0), jwb.M(this.e0), this.f0);
                } else {
                    x89Var2.setBackground(lvb.c0(pl.M(10.0f), 0, this.d0));
                }
            }
            boolean z4 = this.X;
            x89 x89Var3 = this.l0;
            if (z4) {
                x89Var3.setTranslationY(pl.M(16.0f));
            } else {
                x89Var3.setTranslationY(0.0f);
            }
            this.l0.setPadding(0, 0, 0, 0);
            this.b1.addView(this.l0, j0f.t(-1, this.b0, 51, 0, 0, 0, 0));
        }
        if (this.S != null) {
            FrameLayout frameLayout2 = new FrameLayout(getContext());
            this.s = frameLayout2;
            f2 = 4.0f;
            this.b1.addView(frameLayout2, j0f.t(-2, -2, this.X ? 1 : 0, 24, 0, 24, 0));
            ywa ywaVar = new ywa(null, getContext(), false);
            this.f = ywaVar;
            rt7.i(ywaVar);
            ywa ywaVar2 = this.f;
            ywaVar2.s = (byte) 3;
            ywaVar2.setText(this.S);
            ywa ywaVar3 = this.f;
            int e = e(lvb.j5);
            this.f1 = e;
            ywaVar3.setTextColor(e);
            this.f.setTextSize(1, 20.0f);
            this.f.setTypeface(pl.o());
            ywa ywaVar4 = this.f;
            if (this.X) {
                i14 = 1;
            } else if (ag6.a0) {
                i14 = 5;
            } else {
                i14 = 3;
            }
            ywaVar4.setGravity(i14 | 48);
            FrameLayout frameLayout3 = this.s;
            ywa ywaVar5 = this.f;
            boolean z5 = this.X;
            if (z5) {
                i15 = 1;
            } else if (ag6.a0) {
                i15 = 5;
            } else {
                i15 = 3;
            }
            int i20 = i15 | 48;
            if (z5) {
                f8 = 4.0f;
            } else {
                if (this.T != null) {
                    i16 = 2;
                } else if (this.Q != null) {
                    i16 = 14;
                } else {
                    i16 = 10;
                }
                f8 = i16;
            }
            frameLayout3.addView(ywaVar5, j0f.d(-2, -2.0f, i20, 0.0f, 19.0f, 0.0f, f8));
        } else {
            f2 = 4.0f;
        }
        String str = this.T;
        od odVar = this.j1;
        if (str != null) {
            TextView textView = new TextView(getContext());
            this.h = textView;
            textView.setText(this.T);
            jwb.X(this.h, lvb.J5, odVar);
            this.h.setTextSize(1, 14.0f);
            TextView textView2 = this.h;
            if (ag6.a0) {
                i11 = 5;
            } else {
                i11 = 3;
            }
            textView2.setGravity(i11 | 48);
            ld ldVar3 = this.b1;
            TextView textView3 = this.h;
            if (ag6.a0) {
                i12 = 5;
            } else {
                i12 = 3;
            }
            int i21 = i12 | 48;
            f3 = 20.0f;
            if (this.Q != null) {
                i13 = 14;
            } else {
                i13 = 10;
            }
            ldVar3.addView(textView3, j0f.t(-2, -2, i21, 24, 0, 24, i13));
        } else {
            f3 = 20.0f;
        }
        if (b2 == 0) {
            BitmapDrawable[] bitmapDrawableArr = this.E;
            bitmapDrawableArr[0] = (BitmapDrawable) getContext().getResources().getDrawable(2131231243).mutate();
            bitmapDrawableArr[1] = (BitmapDrawable) getContext().getResources().getDrawable(2131231244).mutate();
            bitmapDrawableArr[0].setAlpha(0);
            bitmapDrawableArr[1].setAlpha(0);
            bitmapDrawableArr[0].setCallback(this);
            bitmapDrawableArr[1].setCallback(this);
            gd gdVar = new gd(this, getContext(), (byte) 0);
            this.w = gdVar;
            gdVar.setVerticalScrollBarEnabled(false);
            pl.w3(this.w, e(lvb.A5));
            this.b1.addView(this.w, j0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.x = linearLayout;
            linearLayout.setOrientation(1);
            f4 = 0.0f;
            this.w.addView(this.x, new FrameLayout.LayoutParams(-1, -2));
        } else {
            f4 = 0.0f;
        }
        zw3 zw3Var = new zw3(getContext());
        this.n = zw3Var;
        rt7.i(zw3Var);
        zw3 zw3Var2 = this.n;
        if (this.X) {
            i = lvb.y6;
        } else {
            i = lvb.j5;
        }
        int e2 = e(i);
        this.g1 = e2;
        zw3Var2.setTextColor(e2);
        this.n.setTextSize(1, f);
        this.n.setMovementMethod(new ll((byte) 0));
        jwb.G(this.n, lvb.k5, odVar);
        if (!this.i0) {
            this.n.setClickable(false);
            this.n.setEnabled(false);
        }
        zw3 zw3Var3 = this.n;
        if (this.X) {
            i2 = 1;
        } else if (ag6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        zw3Var3.setGravity(i2 | 48);
        if (b2 == 2) {
            ld ldVar4 = this.b1;
            zw3 zw3Var4 = this.n;
            if (ag6.a0) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            int i22 = i7 | 48;
            if (this.S == null) {
                i8 = 19;
            } else {
                i8 = 0;
            }
            ldVar4.addView(zw3Var4, j0f.t(-2, -2, i22, 24, i8, 24, 20));
            w86 w86Var = new w86(getContext());
            this.v0 = w86Var;
            w86Var.a(false, this.h0 / 100.0f);
            this.v0.setProgressColor(e(lvb.F5));
            this.v0.setBackColor(e(lvb.G5));
            this.b1.addView(this.v0, j0f.t(-1, 4, 19, 24, 0, 24, 0));
            TextView textView4 = new TextView(getContext());
            this.w0 = textView4;
            textView4.setTypeface(pl.o());
            TextView textView5 = this.w0;
            if (ag6.a0) {
                i9 = 5;
            } else {
                i9 = 3;
            }
            textView5.setGravity(i9 | 48);
            jwb.X(this.w0, lvb.q5, odVar);
            this.w0.setTextSize(1, 14.0f);
            ld ldVar5 = this.b1;
            TextView textView6 = this.w0;
            if (ag6.a0) {
                i10 = 5;
            } else {
                i10 = 3;
            }
            ldVar5.addView(textView6, j0f.t(-2, -2, i10 | 48, 23, 4, 23, 24));
            this.w0.setText(String.format("%d%%", Integer.valueOf(this.h0)));
        } else if (b2 == 3) {
            super.setCanceledOnTouchOutside(false);
            setCancelable(false);
            this.r = new FrameLayout(getContext());
            int i23 = lvb.M5;
            this.c1 = i23;
            this.V0 = e(i23);
            if (!this.U0) {
                this.r.setBackgroundDrawable(lvb.b0(pl.M(18.0f), this.V0));
            }
            this.b1.addView(this.r, j0f.r(86, 86, 17));
            RadialProgressView radialProgressView = new RadialProgressView(getContext(), hvbVar);
            radialProgressView.setSize(pl.M(32.0f));
            radialProgressView.setProgressColor(e(lvb.N5));
            this.r.addView(radialProgressView, j0f.e(86, 86, 17));
        } else {
            zw3 zw3Var5 = this.d;
            if (zw3Var5 != null) {
                this.x.addView(zw3Var5, j0f.k(22.0f, 4.0f, 22.0f, 12.0f, -1, -2));
            }
            LinearLayout linearLayout2 = this.x;
            zw3 zw3Var6 = this.n;
            if (this.X) {
                i3 = 1;
            } else if (ag6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            int i24 = i3 | 48;
            if (this.b == null && this.Q == null) {
                b = 0;
            } else {
                b = this.H;
            }
            linearLayout2.addView(zw3Var6, j0f.t(-2, -2, i24, 24, 0, 24, b));
            TextView textView7 = this.c;
            if (textView7 != null) {
                this.x.addView(textView7, j0f.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
            }
        }
        boolean isEmpty = TextUtils.isEmpty(this.U);
        zw3 zw3Var7 = this.n;
        if (!isEmpty) {
            zw3Var7.setText(this.U);
            this.n.setVisibility(0);
        } else {
            zw3Var7.setVisibility(8);
        }
        if (this.Q != null) {
            int i25 = 0;
            while (true) {
                CharSequence[] charSequenceArr = this.Q;
                if (i25 >= charSequenceArr.length) {
                    break;
                }
                if (charSequenceArr[i25] != null) {
                    jd jdVar = new jd(getContext(), hvbVar);
                    CharSequence charSequence = this.Q[i25];
                    int[] iArr = this.R;
                    if (iArr != null) {
                        i6 = iArr[i25];
                    } else {
                        i6 = 0;
                    }
                    jdVar.a(i6, charSequence);
                    jdVar.setTag(Integer.valueOf(i25));
                    this.O0.add(jdVar);
                    this.x.addView(jdVar, j0f.o(-1, 50));
                    jdVar.setOnClickListener(new View.OnClickListener(this) {
                        public final qd b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view2) {
                            byte b32 = r2;
                            qd qdVar = this.b;
                            switch (b32) {
                                case 0:
                                    qdVar.dismiss();
                                    return;
                                case 1:
                                    new i6b(qdVar.getContext(), qdVar.S0).show();
                                    return;
                                default:
                                    DialogInterface.OnClickListener onClickListener = qdVar.N;
                                    if (onClickListener != null) {
                                        onClickListener.onClick(qdVar, ((Integer) view2.getTag()).intValue());
                                    }
                                    qdVar.dismiss();
                                    return;
                            }
                        }
                    });
                }
                i25++;
            }
        }
        View view2 = this.b;
        if (view2 != null) {
            if (view2.getParent() != null) {
                ((ViewGroup) this.b.getParent()).removeView(this.b);
            }
            this.x.addView(this.b, j0f.o(-1, this.e));
        }
        if (objArr != null) {
            if (!this.J0) {
                TextPaint textPaint = new TextPaint();
                io9.o(textPaint, pl.M(16.0f));
                CharSequence charSequence2 = this.m0;
                if (charSequence2 != null) {
                    i5 = (int) (textPaint.measureText(charSequence2, 0, charSequence2.length()) + pl.M(24.0f) + f4);
                } else {
                    i5 = 0;
                }
                if (this.o0 != null) {
                    if (i5 > 0) {
                        i5 += pl.M(8.0f);
                    }
                    String str2 = this.o0;
                    i5 = (int) (textPaint.measureText((CharSequence) str2, 0, str2.length()) + pl.M(24.0f) + i5);
                }
                if (this.q0 != null) {
                    if (i5 > 0) {
                        i5 += pl.M(8.0f);
                    }
                    String str3 = this.q0;
                    i5 = (int) (textPaint.measureText((CharSequence) str3, 0, str3.length()) + pl.M(24.0f) + i5);
                }
                if (this.s0 != null) {
                    if (i5 > 0) {
                        i5 += pl.M(8.0f);
                    }
                    String str4 = this.s0;
                    i5 = (int) (textPaint.measureText((CharSequence) str4, 0, str4.length()) + pl.M(24.0f) + i5);
                }
                if (i5 > pl.q.x - pl.M(64.0f)) {
                    if (this.K0 && this.m0 != null && this.o0 != null && this.q0 != null && this.s0 != null) {
                        this.L0 = true;
                    } else {
                        this.J0 = true;
                    }
                }
            }
            if (this.J0) {
                LinearLayout linearLayout3 = new LinearLayout(getContext());
                linearLayout3.setOrientation(1);
                this.u0 = linearLayout3;
            } else {
                this.u0 = new hd((byte) 0, getContext(), this);
            }
            TextView textView8 = this.c;
            ViewGroup viewGroup2 = this.u0;
            if (textView8 != null) {
                viewGroup2.setPadding(pl.M(16.0f), 0, pl.M(16.0f), pl.M(f2));
                this.u0.setTranslationY(-pl.M(6.0f));
            } else {
                viewGroup2.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
            }
            ld ldVar6 = this.b1;
            ViewGroup viewGroup3 = this.u0;
            if (this.L0) {
                i4 = 96;
            } else {
                i4 = 52;
            }
            ldVar6.addView(viewGroup3, j0f.o(-1, i4));
            if (this.X) {
                this.u0.setTranslationY(-pl.M(8.0f));
            }
            if (this.m0 != null) {
                f5 = 64.0f;
                id idVar = new id(getContext(), (byte) 0);
                idVar.setMinWidth(pl.M(64.0f));
                idVar.setTag(-1);
                idVar.setTextSize(1, 16.0f);
                jwb.X(idVar, this.J, odVar);
                idVar.setGravity(17);
                idVar.setTypeface(pl.o());
                idVar.setText(this.m0);
                f6 = 6.0f;
                idVar.setBackground(lvb.H0(pl.M(f3), e(this.J)));
                idVar.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
                boolean z6 = this.J0;
                ViewGroup viewGroup4 = this.u0;
                f7 = 12.0f;
                if (z6) {
                    viewGroup4.addView(idVar, j0f.r(-1, 40, 7));
                } else {
                    viewGroup4.addView(idVar, j0f.e(-2, 40, 53));
                }
                idVar.setOnClickListener(new t(this, idVar, (byte) 8));
            } else {
                f5 = 64.0f;
                f6 = 6.0f;
                f7 = 12.0f;
            }
            if (this.o0 != null) {
                id idVar2 = new id(getContext(), (byte) 1);
                idVar2.setMinWidth(pl.M(f5));
                idVar2.setTag(-2);
                idVar2.setTextSize(1, 16.0f);
                jwb.X(idVar2, this.J, odVar);
                idVar2.setGravity(17);
                idVar2.setTypeface(pl.o());
                idVar2.setEllipsize(TextUtils.TruncateAt.END);
                idVar2.setSingleLine(true);
                idVar2.setText(this.o0.toString());
                idVar2.setBackground(lvb.H0(pl.M(f3), e(this.J)));
                idVar2.setPadding(pl.M(f7), 0, pl.M(f7), 0);
                boolean z7 = this.J0;
                ViewGroup viewGroup5 = this.u0;
                if (z7) {
                    viewGroup5.addView(idVar2, 0, j0f.r(-1, 40, 7));
                } else {
                    viewGroup5.addView(idVar2, j0f.e(-2, 40, 53));
                }
                idVar2.setOnClickListener(new t(this, idVar2, (byte) 9));
            }
            if (this.s0 != null) {
                id idVar3 = new id(getContext(), (byte) 2);
                idVar3.setMinWidth(pl.M(f5));
                idVar3.setTag(-3);
                idVar3.setTextSize(1, 16.0f);
                jwb.X(idVar3, this.J, odVar);
                idVar3.setGravity(17);
                idVar3.setTypeface(pl.o());
                idVar3.setEllipsize(TextUtils.TruncateAt.END);
                idVar3.setSingleLine(true);
                idVar3.setText(this.s0.toString());
                idVar3.setBackground(lvb.H0(pl.M(f3), e(this.J)));
                idVar3.setPadding(pl.M(f7), 0, pl.M(f7), 0);
                boolean z8 = this.J0;
                ViewGroup viewGroup6 = this.u0;
                if (z8) {
                    viewGroup6.addView(idVar3, 1, j0f.r(-1, 40, 7));
                } else {
                    viewGroup6.addView(idVar3, j0f.e(-2, 40, 51));
                }
                idVar3.setOnClickListener(new t(this, idVar3, (byte) 10));
            }
            if (this.q0 != null) {
                id idVar4 = new id(getContext(), (byte) 3);
                idVar4.setMinWidth(pl.M(f5));
                idVar4.setTag(-4);
                idVar4.setTextSize(1, 16.0f);
                jwb.X(idVar4, this.J, odVar);
                idVar4.setGravity(17);
                idVar4.setTypeface(pl.o());
                idVar4.setEllipsize(TextUtils.TruncateAt.END);
                idVar4.setSingleLine(true);
                idVar4.setText(this.q0.toString());
                idVar4.setBackground(lvb.H0(pl.M(f3), e(this.J)));
                idVar4.setPadding(pl.M(f7), 0, pl.M(f7), 0);
                boolean z9 = this.J0;
                ViewGroup viewGroup7 = this.u0;
                if (z9) {
                    viewGroup7.addView(idVar4, 0, j0f.r(-1, 40, 7));
                } else {
                    viewGroup7.addView(idVar4, j0f.e(-2, 40, 53));
                }
                idVar4.setOnClickListener(new t(this, idVar4, (byte) 11));
            }
            if (this.J0) {
                for (int i26 = 1; i26 < this.u0.getChildCount(); i26++) {
                    ((ViewGroup.MarginLayoutParams) this.u0.getChildAt(i26).getLayoutParams()).topMargin = pl.M(f6);
                }
            }
        }
        Window window = getWindow();
        WindowManager.LayoutParams layoutParams3 = new WindowManager.LayoutParams();
        layoutParams3.copyFrom(window.getAttributes());
        if (this.Y0) {
            layoutParams3.width = -1;
            layoutParams3.height = -1;
            layoutParams3.flags |= 1024;
            this.M = pl.q.x;
            this.b1.getLayoutParams().width = d();
            window.setWindowAnimations(2131755178);
        } else if (b2 == 3) {
            layoutParams3.width = -1;
        } else {
            if (this.Q0) {
                layoutParams3.dimAmount = this.R0;
                layoutParams3.flags |= 2;
            } else {
                layoutParams3.dimAmount = f4;
                layoutParams3.flags ^= 2;
            }
            this.M = pl.q.x;
            layoutParams3.width = d();
        }
        View view3 = this.b;
        if (view3 != null && this.z0 && a(view3)) {
            layoutParams3.flags &= -131073;
            layoutParams3.softInputMode = 16;
        } else {
            layoutParams3.flags |= 131072;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            layoutParams3.layoutInDisplayCutoutMode = 0;
        }
        if (this.U0) {
            pl.l2(new jg2(this, (byte) 2), 8.0f);
        }
        window.setAttributes(layoutParams3);
        return viewGroup;
    }

    public final k11 g(int i, boolean z, boolean z2) {
        View c = c(i);
        if (z2) {
            this.k0 = false;
        }
        dd ddVar = new dd(c, (byte) 0);
        re7 re7Var = new re7(this, c, z, (byte) 4);
        ?? obj = new Object();
        obj.a = ddVar;
        obj.c = re7Var;
        return obj;
    }

    public final void h() {
        TextView textView = (TextView) c(-1);
        if (textView != null) {
            jwb.X(textView, lvb.q7, this.j1);
        }
    }

    public final void i(int i, boolean z) {
        int i2;
        boolean[] zArr = this.F;
        if (z) {
            if (zArr[i]) {
                return;
            }
        } else if (!zArr[i]) {
            return;
        }
        zArr[i] = z;
        AnimatorSet[] animatorSetArr = this.G;
        AnimatorSet animatorSet = animatorSetArr[i];
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSetArr[i] = animatorSet2;
        BitmapDrawable bitmapDrawable = this.E[i];
        if (bitmapDrawable != null) {
            if (z) {
                i2 = 255;
            } else {
                i2 = 0;
            }
            animatorSet2.playTogether(ObjectAnimator.ofInt(bitmapDrawable, "alpha", i2));
        }
        animatorSetArr[i].setDuration(150L);
        animatorSetArr[i].addListener(new z7(this, i, (byte) 1));
        try {
            animatorSetArr[i].start();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        this.w.invalidate();
        this.x.invalidate();
    }

    public final void j(int i) {
        this.c1 = -1;
        this.V0 = i;
        Drawable drawable = this.A0;
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(this.V0, PorterDuff.Mode.MULTIPLY));
        }
    }

    public final void k(boolean z) {
        if (this.I0) {
            return;
        }
        this.I0 = true;
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (this.I0) {
            attributes.softInputMode = 16;
            attributes.flags &= -131073;
        } else {
            attributes.softInputMode = 48;
            attributes.flags |= 131072;
        }
        window.setAttributes(attributes);
    }

    public final void l(int i, int i2, int i3) {
        if (i >= 0) {
            ArrayList arrayList = this.O0;
            if (i < arrayList.size()) {
                jd jdVar = (jd) arrayList.get(i);
                jdVar.a.setTextColor(i2);
                jdVar.b.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.MULTIPLY));
            }
        }
    }

    public final void m(String str) {
        this.U = str;
        if (this.n != null) {
            boolean isEmpty = TextUtils.isEmpty(str);
            zw3 zw3Var = this.n;
            if (!isEmpty) {
                zw3Var.setText(this.U);
                this.n.setVisibility(0);
                return;
            }
            zw3Var.setVisibility(8);
        }
    }

    public final void n(int i) {
        this.h0 = i;
        w86 w86Var = this.v0;
        if (w86Var != null) {
            w86Var.a(true, i / 100.0f);
            this.w0.setText(String.format("%d%%", Integer.valueOf(this.h0)));
        }
    }

    public final void o(int i) {
        this.h1 = true;
        ywa ywaVar = this.f;
        if (ywaVar != null) {
            ywaVar.setTextColor(i);
        }
        zw3 zw3Var = this.n;
        if (zw3Var != null) {
            zw3Var.setTextColor(i);
        }
    }

    @Override
    public final void onBackPressed() {
        super.onBackPressed();
        n56 n56Var = this.x0;
        if (n56Var != null) {
            n56Var.n(this, -2);
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        f(true);
        rt7.e().b(this, rt7.n4);
    }

    public final void p() {
        if (this.j0 && this.L == null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.S0, getContext());
            String M0 = ag6.M0(2131744430, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = ag6.M0(2131744431, null);
            alertDialog$Builder.j(ag6.M0(2131742806, null), null);
            alertDialog$Builder.g(ag6.M0(2131744439, null), new m0(this, (byte) 8));
            alertDialog$Builder.i(new o1(this, (byte) 1));
            try {
                this.L = alertDialog$Builder.o();
            } catch (Exception unused) {
            }
        }
    }

    public void q(long j) {
        cd cdVar = this.N0;
        pl.r(cdVar);
        pl.f3(cdVar, j);
    }

    public final void r() {
        x89 x89Var;
        int v0;
        if (this.e0 >= 0 && this.a0 != null && (x89Var = this.l0) != null && x89Var.getAnimatedDrawable() != null && (v0 = lvb.v0(this.e0, this.f0)) != this.d1) {
            u89 animatedDrawable = this.l0.getAnimatedDrawable();
            for (Map.Entry entry : this.a0.entrySet()) {
                if (entry.getValue() != null && ((Integer) entry.getValue()).intValue() == this.d1) {
                    entry.setValue(Integer.valueOf(v0));
                    animatedDrawable.M(v0, (String) entry.getKey());
                }
            }
            this.d1 = v0;
        }
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        gd gdVar = this.w;
        if (gdVar != null) {
            gdVar.postDelayed(runnable, j);
        }
    }

    @Override
    public final void setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        this.K = onCancelListener;
        super.setOnCancelListener(onCancelListener);
    }

    @Override
    public final void setTitle(CharSequence charSequence) {
        this.S = charSequence;
        ywa ywaVar = this.f;
        if (ywaVar != null) {
            ywaVar.setText(charSequence);
        }
    }

    @Override
    public void show() {
        if (!pl.M1(getContext())) {
            return;
        }
        this.i1 = false;
        super.show();
        FrameLayout frameLayout = this.r;
        if (frameLayout != null && this.g0 == 3) {
            frameLayout.setScaleX(0.0f);
            this.r.setScaleY(0.0f);
            this.r.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(new OvershootInterpolator(1.3f)).setDuration(190L).start();
        }
        this.X0 = System.currentTimeMillis();
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        gd gdVar = this.w;
        if (gdVar != null) {
            gdVar.removeCallbacks(runnable);
        }
    }

    public qd(Context context) {
        this(3, null, context);
    }
}
