package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.Stack;
public class q4b extends View implements Drawable.Callback {
    public float A0;
    public int B0;
    public int C0;
    public final ArrayList D0;
    public final Stack E0;
    private Path F0;
    public boolean G0;
    public tkb H;
    public boolean H0;
    public String I;
    public View.OnClickListener I0;
    public int J;
    public boolean J0;
    public float K;
    public float K0;
    public float L;
    public float L0;
    public int M;
    public yn M0;
    public int N;
    public int N0;
    public int O;
    public PorterDuffColorFilter O0;
    public boolean P;
    public boolean P0;
    public float Q;
    public Layout.Alignment Q0;
    public boolean R;
    public Drawable S;
    public boolean T;
    public boolean U;
    public float V;
    public long W;
    public float a;
    public int a0;
    public float b;
    public Paint b0;
    public StaticLayout c;
    public Paint c0;
    public StaticLayout d;
    public Paint d0;
    public StaticLayout e;
    public int e0;
    public StaticLayout f;
    public int f0;
    public int g0;
    public final TextPaint h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public int m0;
    public int n;
    public int n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public int r;
    public boolean r0;
    public CharSequence s;
    public boolean s0;
    public boolean t0;
    public Boolean u0;
    public int v0;
    public Drawable w;
    public int w0;
    public Drawable x;
    public int x0;
    public Drawable y;
    public int y0;
    public int z0;

    public q4b(Context context) {
        super(context);
        this.n = 51;
        this.r = 1;
        this.L = 1.0f;
        this.M = cn.M(4.0f);
        this.v0 = 16;
        this.C0 = 3;
        this.D0 = new ArrayList();
        this.E0 = new Stack();
        this.F0 = new Path();
        this.N0 = 0;
        this.Q0 = Layout.Alignment.ALIGN_NORMAL;
        this.h = new TextPaint(1);
        setImportantForAccessibility(1);
    }

    private Layout.Alignment getAlignment() {
        return this.Q0;
    }

    public final void a(int i) {
        int i2;
        Drawable drawable;
        Drawable drawable2;
        StaticLayout staticLayout = this.c;
        if (staticLayout == null) {
            return;
        }
        if (staticLayout.getLineCount() > 0) {
            this.j0 = (int) Math.max(Math.ceil(this.c.getLineWidth(0)), Math.ceil(this.c.getLineRight(0) - this.c.getLineLeft(0)));
            StaticLayout staticLayout2 = this.e;
            boolean z = true;
            if (staticLayout2 != null) {
                this.l0 = staticLayout2.getLineBottom(staticLayout2.getLineCount() - 1);
            } else if (this.r > 1 && this.c.getLineCount() > 0) {
                StaticLayout staticLayout3 = this.c;
                this.l0 = staticLayout3.getLineBottom(staticLayout3.getLineCount() - 1);
            } else {
                this.l0 = this.c.getLineBottom(0);
            }
            this.h0 = 0;
            int i3 = this.n & 7;
            if (i3 == 1) {
                this.g0 = (i - this.j0) / 2;
                this.h0 = -((int) this.c.getLineLeft(0));
            } else if (i3 == 3) {
                StaticLayout staticLayout4 = this.d;
                if (staticLayout4 != null) {
                    this.g0 = -((int) staticLayout4.getLineLeft(0));
                } else {
                    this.g0 = -((int) this.c.getLineLeft(0));
                }
            } else if (this.c.getLineLeft(0) == 0.0f) {
                StaticLayout staticLayout5 = this.d;
                if (staticLayout5 != null) {
                    this.g0 = (int) (i - staticLayout5.getLineWidth(0));
                } else {
                    this.g0 = i - this.j0;
                }
            } else {
                this.g0 = -cn.M(8.0f);
            }
            this.g0 = getPaddingLeft() + this.g0;
            if (this.r0) {
                if (this.x != null && !this.q0) {
                    i2 = (int) (drawable.getIntrinsicWidth() * this.L);
                } else {
                    i2 = 0;
                }
                if (this.y != null && !this.q0) {
                    i2 += (int) (drawable2.getIntrinsicWidth() * this.L);
                }
            } else {
                i2 = 0;
            }
            if (this.j0 + i2 <= i - this.w0) {
                z = false;
            }
            this.U = z;
            b();
            StaticLayout staticLayout6 = this.e;
            if (staticLayout6 != null && this.y0 > 0) {
                this.A0 = staticLayout6.getPrimaryHorizontal(0) - this.d.getPrimaryHorizontal(0);
            }
        }
        int i4 = this.J;
        if (i4 >= 0) {
            this.K = this.c.getPrimaryHorizontal(i4);
        } else {
            this.K = 0.0f;
        }
    }

    public final void b() {
        int i;
        if ((this.T && (this.U || this.V != 0.0f)) || this.s0) {
            i = 2;
        } else {
            i = 0;
        }
        if (getLayerType() != i) {
            setLayerType(i, null);
            invalidate();
        }
    }

    public final void c(Canvas canvas) {
        ArrayList arrayList = this.D0;
        if (arrayList.isEmpty()) {
            return;
        }
        this.F0.rewind();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Rect bounds = ((z7b) obj).getBounds();
            this.F0.addRect(bounds.left, bounds.top, bounds.right, bounds.bottom, Path.Direction.CW);
        }
        canvas.clipPath(this.F0, Region.Op.DIFFERENCE);
    }

    public void d(int i) {
        int i2;
        int i3;
        int i4;
        CharSequence charSequence;
        int M;
        CharSequence charSequence2;
        int i5;
        int M2;
        CharSequence charSequence3;
        int M3;
        int M4;
        int M5;
        Drawable drawable;
        Drawable drawable2;
        Stack stack = this.E0;
        ArrayList arrayList = this.D0;
        CharSequence charSequence4 = this.s;
        this.J = -1;
        this.H0 = false;
        if (charSequence4 != null) {
            try {
                Drawable drawable3 = this.w;
                if (drawable3 != null && !this.p0) {
                    drawable3.getIntrinsicWidth();
                    i2 = (i - this.w.getIntrinsicWidth()) - this.M;
                } else {
                    i2 = i;
                }
                if (!this.r0) {
                    if (this.x != null && !this.q0) {
                        i3 = (int) (drawable.getIntrinsicWidth() * this.L);
                        i2 = (i2 - i3) - this.M;
                    } else {
                        i3 = 0;
                    }
                    if (this.y != null && !this.q0) {
                        i3 += (int) (drawable2.getIntrinsicWidth() * this.L);
                        i2 = (i2 - i3) - this.M;
                    }
                } else {
                    i3 = 0;
                }
                SpannableStringBuilder spannableStringBuilder = charSequence4;
                if (this.I != null) {
                    spannableStringBuilder = charSequence4;
                    if (this.H != null) {
                        int indexOf = charSequence4.toString().indexOf(this.I);
                        this.J = indexOf;
                        if (indexOf >= 0) {
                            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence4);
                            yl3 yl3Var = new yl3(this.H.getIntrinsicWidth());
                            int i6 = this.J;
                            valueOf.setSpan(yl3Var, i6, this.I.length() + i6, 0);
                            spannableStringBuilder = valueOf;
                        } else {
                            i2 = (i2 - this.H.getIntrinsicWidth()) - this.M;
                            spannableStringBuilder = charSequence4;
                        }
                    }
                }
                CharSequence charSequence5 = spannableStringBuilder;
                boolean z = this.G0;
                TextPaint textPaint = this.h;
                if (z && i3 != 0 && !this.q0 && !charSequence5.equals(TextUtils.ellipsize(charSequence5, textPaint, i2, TextUtils.TruncateAt.END))) {
                    this.H0 = true;
                    i2 = i2 + i3 + this.M;
                }
                int i7 = i2;
                if (this.P) {
                    if (!this.s0) {
                        charSequence2 = TextUtils.ellipsize(charSequence5, textPaint, i7, TextUtils.TruncateAt.END);
                    } else {
                        charSequence2 = charSequence5;
                    }
                    if (!this.s0 && !charSequence2.equals(charSequence5)) {
                        Layout.Alignment alignment = getAlignment();
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        StaticLayout c = fjb.c(charSequence5, textPaint, i7, alignment, 0.0f, truncateAt, i7, this.C0, false);
                        i5 = i7;
                        this.e = c;
                        if (c != null) {
                            int lineEnd = c.getLineEnd(0);
                            int lineStart = this.e.getLineStart(1);
                            CharSequence subSequence = charSequence5.subSequence(0, lineEnd);
                            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(charSequence5);
                            valueOf2.setSpan(new b33((byte) 1), 0, lineStart, 0);
                            if (lineEnd < charSequence2.length()) {
                                charSequence3 = charSequence2.subSequence(lineEnd, charSequence2.length());
                            } else {
                                charSequence3 = "…";
                            }
                            int length = charSequence2.length();
                            if (this.T) {
                                M3 = cn.M(2000.0f);
                            } else {
                                M3 = i5 + cn.M(8.0f);
                            }
                            this.d = new StaticLayout(charSequence2, 0, length, textPaint, M3, getAlignment(), 1.0f, 0.0f, false);
                            int length2 = subSequence.length();
                            if (this.T) {
                                M4 = cn.M(2000.0f);
                            } else {
                                M4 = i5 + cn.M(8.0f);
                            }
                            StaticLayout staticLayout = new StaticLayout(subSequence, 0, length2, textPaint, M4, getAlignment(), 1.0f, 0.0f, false);
                            this.c = staticLayout;
                            String str = charSequence3;
                            if (staticLayout.getLineLeft(0) != 0.0f) {
                                str = "\u200f" + ((Object) charSequence3);
                            }
                            CharSequence charSequence6 = str;
                            int length3 = charSequence6.length();
                            if (this.T) {
                                M5 = cn.M(2000.0f);
                            } else {
                                M5 = i5 + cn.M(8.0f);
                            }
                            this.f = new StaticLayout(charSequence6, 0, length3, textPaint, M5, getAlignment(), 1.0f, 0.0f, false);
                            this.e = fjb.c(valueOf2, textPaint, i5 + cn.M(8.0f) + this.y0, getAlignment(), 0.0f, truncateAt, i5 + this.y0, this.C0, false);
                        }
                    } else {
                        i5 = i7;
                        CharSequence charSequence7 = charSequence2;
                        int length4 = charSequence7.length();
                        if (!this.T && !this.s0) {
                            M2 = i5 + cn.M(8.0f);
                        } else {
                            M2 = cn.M(2000.0f);
                        }
                        this.c = new StaticLayout(charSequence7, 0, length4, textPaint, M2, getAlignment(), 1.0f, 0.0f, false);
                        this.e = null;
                        this.f = null;
                        this.d = null;
                    }
                    i4 = i5;
                } else if (this.r > 1) {
                    StaticLayout c2 = fjb.c(charSequence5, textPaint, i7, getAlignment(), 0.0f, TextUtils.TruncateAt.END, i7, this.r, false);
                    i4 = i7;
                    this.c = c2;
                } else {
                    i4 = i7;
                    if (!this.T && !this.s0) {
                        charSequence = TextUtils.ellipsize(charSequence5, textPaint, i4, TextUtils.TruncateAt.END);
                    } else {
                        charSequence = charSequence5;
                    }
                    int length5 = charSequence.length();
                    if (!this.T && !this.s0) {
                        M = cn.M(8.0f) + i4;
                    } else {
                        M = cn.M(2000.0f);
                    }
                    this.c = new StaticLayout(charSequence, 0, length5, textPaint, M, getAlignment(), 1.0f, 0.0f, false);
                }
                stack.addAll(arrayList);
                arrayList.clear();
                StaticLayout staticLayout2 = this.c;
                if (staticLayout2 != null && (staticLayout2.getText() instanceof Spannable)) {
                    z7b.b(this, this.c, -2, -2, stack, arrayList);
                }
                a(i4);
            } catch (Exception unused) {
            }
        } else {
            this.c = null;
            this.j0 = 0;
            this.l0 = 0;
        }
        co.release(this, this.M0);
        if (this.P0) {
            this.M0 = co.update(this.N0, this, this.M0, this.c);
        }
        invalidate();
    }

    public final void e(Canvas canvas) {
        int i = (this.Q > 0.0f ? 1 : (this.Q == 0.0f ? 0 : -1));
        int i2 = 0;
        ArrayList arrayList = this.D0;
        if (i > 0 && this.z0 != 0) {
            canvas.save();
            float f = this.Q;
            canvas.translate((this.A0 * f) + ((-this.z0) * f), 0.0f);
            float f2 = this.a;
            float f3 = this.Q;
            this.a = yw2.i(this.A0, f3, (-this.z0) * f3, f2);
            canvas.save();
            c(canvas);
            yn ynVar = this.M0;
            if (ynVar != null) {
                ynVar.a();
            }
            this.c.draw(canvas);
            canvas.restore();
            co.drawAnimatedEmojis(canvas, this.c, this.M0, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, this.O0);
            int size = arrayList.size();
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((z7b) obj).draw(canvas);
            }
            canvas.restore();
            return;
        }
        canvas.save();
        c(canvas);
        yn ynVar2 = this.M0;
        if (ynVar2 != null) {
            ynVar2.a();
        }
        this.c.draw(canvas);
        canvas.restore();
        co.drawAnimatedEmojis(canvas, this.c, this.M0, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, this.O0);
        int size2 = arrayList.size();
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            ((z7b) obj2).draw(canvas);
        }
    }

    public final boolean f() {
        if (this.o0 && getMeasuredHeight() != 0 && !this.P) {
            d(((getMaxTextWidth() - getPaddingLeft()) - getPaddingRight()) - this.B0);
            if ((this.n & 112) == 16) {
                this.i0 = (getMeasuredHeight() - this.l0) / 2;
                return true;
            }
            this.i0 = getPaddingTop();
            return true;
        }
        requestLayout();
        return true;
    }

    public final void g(tkb tkbVar, String str) {
        tkb tkbVar2 = this.H;
        if (tkbVar2 == tkbVar) {
            return;
        }
        if (tkbVar2 != null) {
            tkbVar2.setCallback(null);
        }
        this.H = tkbVar;
        if (tkbVar != null) {
            tkbVar.setCallback(this);
        }
        f();
        this.I = str;
    }

    @Override
    public Drawable getBackground() {
        Drawable drawable = this.S;
        if (drawable != null) {
            return drawable;
        }
        return super.getBackground();
    }

    public float getExactWidth() {
        int i;
        float measureText = getPaint().measureText(getText().toString()) + getSideDrawablesSize();
        if (this.w == null && this.x == null && this.y == null) {
            i = 0;
        } else {
            i = this.M;
        }
        return measureText - i;
    }

    public float getExactWidthIncludeDrawables() {
        int i;
        int i2;
        float exactWidth = getExactWidth();
        Drawable drawable = this.w;
        int i3 = 0;
        if (drawable != null) {
            i = drawable.getIntrinsicWidth();
        } else {
            i = 0;
        }
        float f = exactWidth + i;
        Drawable drawable2 = this.x;
        if (drawable2 != null) {
            i2 = drawable2.getIntrinsicWidth();
        } else {
            i2 = 0;
        }
        float f2 = f + i2;
        Drawable drawable3 = this.y;
        if (drawable3 != null) {
            i3 = drawable3.getIntrinsicWidth();
        }
        return f2 + i3;
    }

    public float getFullAlpha() {
        return this.Q;
    }

    public Layout getLayout() {
        return this.c;
    }

    public float getLayoutX() {
        return this.a;
    }

    public float getLayoutY() {
        return this.b;
    }

    public Drawable getLeftDrawable() {
        return this.w;
    }

    public int getLineCount() {
        int i;
        StaticLayout staticLayout = this.c;
        if (staticLayout != null) {
            i = staticLayout.getLineCount();
        } else {
            i = 0;
        }
        StaticLayout staticLayout2 = this.e;
        if (staticLayout2 != null) {
            return staticLayout2.getLineCount() + i;
        }
        return i;
    }

    public int getMaxTextWidth() {
        int i;
        Drawable drawable;
        Drawable drawable2;
        int measuredWidth = getMeasuredWidth();
        int i2 = 0;
        if (this.q0 && (drawable2 = this.x) != null) {
            i = drawable2.getIntrinsicWidth() + this.M;
        } else {
            i = 0;
        }
        int i3 = measuredWidth - i;
        if (this.q0 && (drawable = this.y) != null) {
            i2 = drawable.getIntrinsicWidth() + this.M;
        }
        return i3 - i2;
    }

    public TextPaint getPaint() {
        return this.h;
    }

    public Drawable getRightDrawable() {
        return this.x;
    }

    public Drawable getRightDrawable2() {
        return this.y;
    }

    public boolean getRightDrawableOutside() {
        return this.q0;
    }

    public int getRightDrawableWidth() {
        Drawable drawable = this.x;
        if (drawable == null) {
            return 0;
        }
        return (int) ((drawable.getIntrinsicWidth() * this.L) + this.M);
    }

    public int getRightDrawableX() {
        return this.m0;
    }

    public int getRightDrawableY() {
        return this.n0;
    }

    public int getSideDrawablesSize() {
        int i;
        Drawable drawable = this.w;
        if (drawable != null) {
            i = drawable.getIntrinsicWidth() + this.M;
        } else {
            i = 0;
        }
        Drawable drawable2 = this.x;
        if (drawable2 != null) {
            i += ((int) (drawable2.getIntrinsicWidth() * this.L)) + this.M;
        }
        Drawable drawable3 = this.y;
        if (drawable3 != null) {
            return ((int) (drawable3.getIntrinsicWidth() * this.L)) + this.M + i;
        }
        return i;
    }

    public CharSequence getText() {
        CharSequence charSequence = this.s;
        if (charSequence == null) {
            return "";
        }
        return charSequence;
    }

    public int getTextColor() {
        return this.h.getColor();
    }

    public int getTextHeight() {
        return this.l0;
    }

    public int getTextOffsetY() {
        return this.i0;
    }

    public TextPaint getTextPaint() {
        return this.h;
    }

    public int getTextStartX() {
        int i = 0;
        if (this.c == null) {
            return 0;
        }
        Drawable drawable = this.w;
        if (drawable != null && (this.n & 7) == 3) {
            i = this.M + drawable.getIntrinsicWidth();
        }
        tkb tkbVar = this.H;
        if (tkbVar != null && this.J < 0 && (this.n & 7) == 3) {
            i += tkbVar.getIntrinsicWidth() + this.M;
        }
        return ((int) getX()) + this.g0 + i;
    }

    public int getTextStartY() {
        if (this.c == null) {
            return 0;
        }
        return (int) getY();
    }

    public int getTextWidth() {
        Drawable drawable;
        int i;
        Drawable drawable2;
        int i2 = this.j0;
        int i3 = 0;
        if (this.r0) {
            if (this.x != null) {
                i = (int) (drawable.getIntrinsicWidth() * this.L);
            } else {
                i = 0;
            }
            if (this.y != null) {
                i3 = (int) (drawable2.getIntrinsicWidth() * this.L);
            }
            i3 += i;
        }
        return i2 + i3;
    }

    public final void h(int i, int i2) {
        if (this.y0 == i && this.z0 == i2) {
            return;
        }
        this.y0 = i;
        this.z0 = i2;
        d(((getMaxTextWidth() - getPaddingLeft()) - getPaddingRight()) - this.B0);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void i(Drawable drawable) {
        Drawable drawable2 = this.x;
        if (drawable2 == drawable) {
            return;
        }
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.x = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        f();
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = this.w;
        if (drawable == drawable2) {
            invalidate(drawable2.getBounds());
            return;
        }
        Drawable drawable3 = this.x;
        if (drawable == drawable3) {
            invalidate(drawable3.getBounds());
            return;
        }
        Drawable drawable4 = this.y;
        if (drawable == drawable4) {
            invalidate(drawable4.getBounds());
            return;
        }
        tkb tkbVar = this.H;
        if (drawable == tkbVar) {
            invalidate(tkbVar.getBounds());
        }
    }

    public final void j(Drawable drawable) {
        Drawable drawable2 = this.y;
        if (drawable2 == drawable) {
            return;
        }
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.y = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        f();
    }

    public boolean k(CharSequence charSequence) {
        return l(charSequence, false);
    }

    public boolean l(CharSequence charSequence, boolean z) {
        CharSequence charSequence2 = this.s;
        if (charSequence2 != null || charSequence != null) {
            if (!z && charSequence2 != null && charSequence2.equals(charSequence)) {
                return false;
            }
            this.s = charSequence;
            this.a0 = 500;
            f();
            return true;
        }
        return false;
    }

    public final void m() {
        boolean z;
        if ((this.b0 == null || this.c0 == null) && this.T) {
            Paint paint = new Paint();
            this.b0 = paint;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint.setShader(new LinearGradient(0.0f, 0.0f, cn.M(6.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, tileMode));
            Paint paint2 = this.b0;
            PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
            paint2.setXfermode(new PorterDuffXfermode(mode));
            Paint paint3 = new Paint();
            this.c0 = paint3;
            paint3.setShader(new LinearGradient(0.0f, 0.0f, cn.M(6.0f), 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
            this.c0.setXfermode(new PorterDuffXfermode(mode));
        }
        Boolean bool = this.u0;
        if (bool != null) {
            z = bool.booleanValue();
        } else {
            z = false;
        }
        if ((this.d0 == null || this.e0 != cn.M(this.v0) || this.t0 != z) && this.s0) {
            Paint paint4 = this.d0;
            if (paint4 == null) {
                paint4 = new Paint();
                this.d0 = paint4;
            }
            this.t0 = z;
            if (z) {
                int M = cn.M(this.v0);
                this.e0 = M;
                paint4.setShader(new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            } else {
                int M2 = cn.M(this.v0);
                this.e0 = M2;
                paint4.setShader(new LinearGradient(0.0f, 0.0f, M2, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            }
            this.d0.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        }
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.P0 = true;
        this.M0 = co.update(this.N0, this, this.M0, this.c);
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.P0 = false;
        co.release(this, this.M0);
        this.o0 = false;
    }

    @Override
    public void onDraw(Canvas canvas) {
        boolean z;
        int i;
        Drawable drawable;
        float f;
        float f2;
        int i2;
        Drawable drawable2;
        int h;
        int i3;
        int i4;
        int h2;
        int i5;
        int h3;
        int i6;
        float f3;
        float f4;
        Drawable drawable3;
        float f5;
        boolean z2;
        float f6;
        Drawable drawable4;
        int h4;
        int i7;
        int h5;
        int i8;
        float f7;
        float f8;
        Drawable drawable5;
        Drawable drawable6;
        Drawable drawable7;
        int h6;
        int i9;
        int h7;
        int i10;
        int intrinsicHeight;
        Drawable drawable8;
        int h8;
        int i11;
        int h9;
        int i12;
        int intrinsicHeight2;
        int intrinsicHeight3;
        super.onDraw(canvas);
        this.a = 0.0f;
        this.b = 0.0f;
        if (this.T && (this.U || this.V != 0.0f)) {
            z = true;
        } else {
            z = false;
        }
        this.k0 = this.j0;
        Drawable drawable9 = this.w;
        if (drawable9 != null && !this.p0) {
            int i13 = (int) (-this.V);
            int i14 = this.n;
            if ((i14 & 7) == 1) {
                i13 += this.g0;
            }
            if ((i14 & 112) == 16) {
                intrinsicHeight3 = ((getMeasuredHeight() - this.w.getIntrinsicHeight()) / 2) + this.N;
            } else {
                intrinsicHeight3 = this.N + ((this.l0 - this.w.getIntrinsicHeight()) / 2) + getPaddingTop();
            }
            Drawable drawable10 = this.w;
            drawable10.setBounds(i13, intrinsicHeight3, drawable10.getIntrinsicWidth() + i13, this.w.getIntrinsicHeight() + intrinsicHeight3);
            this.w.draw(canvas);
            int i15 = this.n & 7;
            if (i15 != 3 && i15 != 1) {
                i = 0;
            } else {
                i = this.w.getIntrinsicWidth() + this.M;
            }
            this.k0 = this.w.getIntrinsicWidth() + this.M + this.k0;
        } else if (this.p0 && drawable9 != null) {
            i = this.M + drawable9.getIntrinsicWidth();
        } else {
            i = 0;
        }
        tkb tkbVar = this.H;
        if (tkbVar != null && this.I != null) {
            int i16 = (int) ((-this.V) + this.K);
            int i17 = this.n;
            if ((i17 & 7) == 1) {
                i16 += this.g0 + this.h0;
            }
            if ((i17 & 112) == 16) {
                intrinsicHeight2 = ((getMeasuredHeight() - this.H.getIntrinsicHeight()) / 2) + this.N;
            } else {
                intrinsicHeight2 = this.N + ((this.l0 - tkbVar.getIntrinsicHeight()) / 2);
            }
            tkb tkbVar2 = this.H;
            tkbVar2.setBounds(i16, intrinsicHeight2, tkbVar2.getIntrinsicWidth() + i16, this.H.getIntrinsicHeight() + intrinsicHeight2);
            this.H.draw(canvas);
            if (this.J < 0) {
                int i18 = this.n & 7;
                if (i18 == 3 || i18 == 1) {
                    i += this.H.getIntrinsicWidth() + this.M;
                }
                this.k0 = this.H.getIntrinsicWidth() + this.M + this.k0;
            }
        }
        int i19 = i;
        if (this.x != null && !this.H0 && this.L > 0.0f && !this.q0 && !this.r0) {
            int i20 = this.j0 + i19 + this.M + ((int) (-this.V));
            int i21 = this.n & 7;
            if (i21 == 1 || i21 == 5) {
                i20 += this.g0;
            }
            int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * this.L);
            int intrinsicHeight4 = (int) (this.x.getIntrinsicHeight() * this.L);
            if ((this.n & 112) == 16) {
                h9 = (getMeasuredHeight() - intrinsicHeight4) / 2;
                i12 = this.O;
            } else {
                h9 = k09.h(this.l0, intrinsicHeight4, 2, getPaddingTop());
                i12 = this.O;
            }
            int i22 = h9 + i12;
            f = 0.0f;
            this.x.setBounds(i20, i22, i20 + intrinsicWidth, i22 + intrinsicHeight4);
            this.m0 = i20 + (intrinsicWidth >> 1);
            this.n0 = i22 + (intrinsicHeight4 >> 1);
            this.x.draw(canvas);
            this.k0 = this.M + intrinsicWidth + this.k0;
        } else {
            f = 0.0f;
        }
        if (this.y != null && !this.H0 && this.L > f && !this.q0 && !this.r0) {
            int i23 = this.j0 + i19 + this.M + ((int) (-this.V));
            if (this.x != null) {
                i23 += ((int) (drawable8.getIntrinsicWidth() * this.L)) + this.M;
            }
            int i24 = this.n & 7;
            if (i24 == 1 || i24 == 5) {
                i23 += this.g0;
            }
            int intrinsicWidth2 = (int) (this.y.getIntrinsicWidth() * this.L);
            int intrinsicHeight5 = (int) (this.y.getIntrinsicHeight() * this.L);
            if ((this.n & 112) == 16) {
                h8 = (getMeasuredHeight() - intrinsicHeight5) / 2;
                i11 = this.O;
            } else {
                h8 = k09.h(this.l0, intrinsicHeight5, 2, getPaddingTop());
                i11 = this.O;
            }
            int i25 = h8 + i11;
            this.y.setBounds(i23, i25, i23 + intrinsicWidth2, intrinsicHeight5 + i25);
            this.y.draw(canvas);
            this.k0 = this.M + intrinsicWidth2 + this.k0;
        }
        int M = cn.M(16.0f) + this.k0;
        float f9 = this.V;
        if (f9 != f) {
            if (this.w != null && !this.p0) {
                int i26 = ((int) (-f9)) + M;
                if ((this.n & 112) == 16) {
                    intrinsicHeight = ((getMeasuredHeight() - this.w.getIntrinsicHeight()) / 2) + this.N;
                } else {
                    intrinsicHeight = this.N + ((this.l0 - this.w.getIntrinsicHeight()) / 2) + getPaddingTop();
                }
                Drawable drawable11 = this.w;
                drawable11.setBounds(i26, intrinsicHeight, drawable11.getIntrinsicWidth() + i26, this.w.getIntrinsicHeight() + intrinsicHeight);
                this.w.draw(canvas);
            }
            if (this.x != null && !this.q0) {
                int intrinsicWidth3 = (int) (drawable5.getIntrinsicWidth() * this.L);
                int intrinsicHeight6 = (int) (this.x.getIntrinsicHeight() * this.L);
                int i27 = this.j0 + i19 + this.M + ((int) (-this.V)) + M;
                if ((this.n & 112) == 16) {
                    h7 = (getMeasuredHeight() - intrinsicHeight6) / 2;
                    i10 = this.O;
                } else {
                    h7 = k09.h(this.l0, intrinsicHeight6, 2, getPaddingTop());
                    i10 = this.O;
                }
                int i28 = h7 + i10;
                f2 = 16.0f;
                this.x.setBounds(i27, i28, i27 + intrinsicWidth3, i28 + intrinsicHeight6);
                this.m0 = i27 + (intrinsicWidth3 >> 1);
                this.n0 = i28 + (intrinsicHeight6 >> 1);
                this.x.draw(canvas);
            } else {
                f2 = 16.0f;
            }
            if (this.y != null && !this.q0) {
                int intrinsicWidth4 = (int) (drawable6.getIntrinsicWidth() * this.L);
                int intrinsicHeight7 = (int) (this.y.getIntrinsicHeight() * this.L);
                int i29 = this.j0 + i19 + this.M + ((int) (-this.V)) + M;
                if (this.x != null) {
                    i29 += ((int) (drawable7.getIntrinsicWidth() * this.L)) + this.M;
                }
                if ((this.n & 112) == 16) {
                    h6 = (getMeasuredHeight() - intrinsicHeight7) / 2;
                    i9 = this.O;
                } else {
                    h6 = k09.h(this.l0, intrinsicHeight7, 2, getPaddingTop());
                    i9 = this.O;
                }
                int i30 = h6 + i9;
                this.y.setBounds(i29, i30, intrinsicWidth4 + i29, intrinsicHeight7 + i30);
                this.y.draw(canvas);
            }
        } else {
            f2 = 16.0f;
        }
        if (this.c != null) {
            if (this.p0 || this.q0 || this.s0 || this.w0 > 0) {
                canvas.save();
                int maxTextWidth = getMaxTextWidth() - this.w0;
                Drawable drawable12 = this.x;
                if (drawable12 != null && !(drawable12 instanceof pn) && this.q0) {
                    f3 = 2.0f;
                } else {
                    f3 = f;
                }
                canvas.clipRect(i19, 0, maxTextWidth - cn.M(f3), getMeasuredHeight());
            }
            s24.n = false;
            if (this.S != null) {
                int i31 = this.j0;
                int i32 = (i31 / 2) + ((int) ((this.g0 + i19) - this.V));
                int max = Math.max(getPaddingRight() + getPaddingLeft() + i31, this.x0);
                int i33 = i32 - (max / 2);
                this.S.setBounds(i33, 0, max + i33, getMeasuredHeight());
                this.S.draw(canvas);
            }
            if (this.g0 + this.h0 + i19 != 0 || this.i0 != 0 || this.V != f) {
                canvas.save();
                canvas.translate(((this.g0 + this.h0) + i19) - this.V, this.i0);
                this.a = (((this.g0 + this.h0) + i19) - this.V) + this.a;
                this.b += this.i0;
            }
            e(canvas);
            StaticLayout staticLayout = this.f;
            TextPaint textPaint = this.h;
            if (staticLayout != null && this.Q < 1.0f) {
                int alpha = textPaint.getAlpha();
                textPaint.setAlpha((int) ((1.0f - this.Q) * 255.0f));
                canvas.save();
                if (this.f.getText().length() == 1) {
                    if (this.C0 == 1) {
                        f8 = 0.5f;
                    } else {
                        f8 = 4.0f;
                    }
                    f7 = cn.M(f8);
                } else {
                    f7 = f;
                }
                int i34 = (this.c.getLineLeft(0) > f ? 1 : (this.c.getLineLeft(0) == f ? 0 : -1));
                StaticLayout staticLayout2 = this.c;
                if (i34 != 0) {
                    f4 = f;
                    canvas.translate((-staticLayout2.getLineWidth(0)) + f7, f4);
                } else {
                    f4 = f;
                    canvas.translate(staticLayout2.getLineWidth(0) - f7, f4);
                }
                float f10 = this.Q;
                canvas.translate((this.A0 * f10) + ((-this.z0) * f10), f4);
                this.f.draw(canvas);
                canvas.restore();
                textPaint.setAlpha(alpha);
            } else {
                f4 = f;
            }
            if (this.e != null) {
                if (this.Q > f4) {
                    int alpha2 = textPaint.getAlpha();
                    textPaint.setAlpha((int) (this.Q * 255.0f));
                    float f11 = this.Q;
                    float f12 = this.A0;
                    f4 = 0.0f;
                    canvas.translate(((f11 * f12) + ((-this.z0) * f11)) - f12, 0.0f);
                    this.e.draw(canvas);
                    textPaint.setAlpha(alpha2);
                } else {
                    f4 = 0.0f;
                }
            }
            if (this.V != f4) {
                canvas.translate(M, f4);
                e(canvas);
            }
            if (this.g0 + this.h0 + i19 != 0 || this.i0 != 0 || this.V != 0.0f) {
                canvas.restore();
            }
            if (this.x != null && !this.H0 && this.L > 0.0f && !this.q0 && this.r0) {
                int i35 = this.j0 + i19 + this.M + ((int) (-this.V));
                int i36 = this.n & 7;
                if (i36 == 1 || i36 == 5) {
                    i35 += this.g0;
                }
                int intrinsicWidth5 = (int) (drawable3.getIntrinsicWidth() * this.L);
                int intrinsicHeight8 = (int) (this.x.getIntrinsicHeight() * this.L);
                if ((this.n & 112) == 16) {
                    h5 = (getMeasuredHeight() - intrinsicHeight8) / 2;
                    i8 = this.O;
                } else {
                    h5 = k09.h(this.l0, intrinsicHeight8, 2, getPaddingTop());
                    i8 = this.O;
                }
                int i37 = h5 + i8;
                this.x.setBounds(i35, i37, i35 + intrinsicWidth5, i37 + intrinsicHeight8);
                this.m0 = i35 + (intrinsicWidth5 >> 1);
                this.n0 = i37 + (intrinsicHeight8 >> 1);
                this.x.draw(canvas);
                this.k0 = this.M + intrinsicWidth5 + this.k0;
            }
            if (this.y != null && !this.H0 && this.L > 0.0f && !this.q0 && this.r0) {
                int i38 = this.j0 + i19 + this.M + ((int) (-this.V));
                if (this.x != null) {
                    i38 += ((int) (drawable4.getIntrinsicWidth() * this.L)) + this.M;
                }
                int i39 = this.n & 7;
                if (i39 == 1 || i39 == 5) {
                    i38 += this.g0;
                }
                int intrinsicWidth6 = (int) (this.y.getIntrinsicWidth() * this.L);
                int intrinsicHeight9 = (int) (this.y.getIntrinsicHeight() * this.L);
                if ((this.n & 112) == 16) {
                    h4 = (getMeasuredHeight() - intrinsicHeight9) / 2;
                    i7 = this.O;
                } else {
                    h4 = k09.h(this.l0, intrinsicHeight9, 2, getPaddingTop());
                    i7 = this.O;
                }
                int i40 = h4 + i7;
                this.y.setBounds(i38, i40, i38 + intrinsicWidth6, intrinsicHeight9 + i40);
                this.y.draw(canvas);
                this.k0 = this.M + intrinsicWidth6 + this.k0;
            }
            if (z) {
                if (this.V < cn.M(10.0f)) {
                    this.b0.setAlpha((int) ((this.V / cn.M(10.0f)) * 255.0f));
                } else {
                    if (this.V > (cn.M(f2) + this.k0) - cn.M(10.0f)) {
                        this.b0.setAlpha((int) hd9.u(this.V - ((cn.M(f2) + this.k0) - cn.M(10.0f)), cn.M(10.0f), 1.0f, 255.0f));
                    } else {
                        this.b0.setAlpha(255);
                    }
                }
                canvas.drawRect(i19, 0.0f, cn.M(6.0f) + i19, getMeasuredHeight(), this.b0);
                canvas.save();
                canvas.translate((getMaxTextWidth() - this.w0) - cn.M(6.0f), 0.0f);
                canvas.drawRect(0.0f, 0.0f, cn.M(6.0f), getMeasuredHeight(), this.c0);
                canvas.restore();
            } else if (this.s0 && this.U && this.d0 != null) {
                canvas.save();
                m();
                if (!this.t0) {
                    int maxTextWidth2 = (getMaxTextWidth() - this.w0) - this.e0;
                    Drawable drawable13 = this.x;
                    if (drawable13 != null && !(drawable13 instanceof pn) && this.q0) {
                        f5 = 2.0f;
                    } else {
                        f5 = 0.0f;
                    }
                    canvas.translate(maxTextWidth2 - cn.M(f5), 0.0f);
                }
                canvas.drawRect(i19, 0.0f, this.e0, getMeasuredHeight(), this.d0);
                canvas.restore();
            }
            if (this.T && (this.U || this.V != 0.0f)) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = elapsedRealtime - this.W;
                if (j > 17) {
                    j = 17;
                }
                int i41 = this.a0;
                if (i41 > 0) {
                    this.a0 = (int) (i41 - j);
                    z2 = true;
                } else {
                    int M2 = cn.M(f2) + this.k0;
                    int i42 = (this.V > cn.M(100.0f) ? 1 : (this.V == cn.M(100.0f) ? 0 : -1));
                    float f13 = this.V;
                    if (i42 < 0) {
                        f6 = y50.B(f13, cn.M(100.0f), 20.0f, 30.0f);
                        z2 = true;
                    } else if (f13 >= M2 - cn.M(100.0f)) {
                        z2 = true;
                        f6 = bxb.x(this.V - (M2 - cn.M(100.0f)), cn.M(100.0f), 20.0f, 50.0f);
                    } else {
                        z2 = true;
                        f6 = 50.0f;
                    }
                    float M3 = ((((float) j) / 1000.0f) * cn.M(f6)) + this.V;
                    this.V = M3;
                    this.W = elapsedRealtime;
                    if (M3 > M2) {
                        this.V = 0.0f;
                        this.a0 = 500;
                    }
                    b();
                }
                invalidate();
            } else {
                z2 = true;
            }
            s24.n = z2;
            if (this.p0 || this.q0 || this.s0 || this.w0 > 0) {
                canvas.restore();
            }
        }
        Drawable drawable14 = this.w;
        if (drawable14 != null && this.p0) {
            int intrinsicWidth7 = drawable14.getIntrinsicWidth();
            int intrinsicHeight10 = this.w.getIntrinsicHeight();
            if ((this.n & 112) == 16) {
                h3 = (getMeasuredHeight() - intrinsicHeight10) / 2;
                i6 = this.N;
            } else {
                h3 = k09.h(this.l0, intrinsicHeight10, 2, getPaddingTop());
                i6 = this.N;
            }
            int i43 = h3 + i6;
            this.w.setBounds(0, i43, intrinsicWidth7, intrinsicHeight10 + i43);
            this.w.draw(canvas);
        }
        if (this.x != null && this.q0) {
            int i44 = this.j0 + i19 + this.M;
            float f14 = this.V;
            if (f14 == 0.0f) {
                i4 = -M;
            } else {
                i4 = (int) (-f14);
            }
            int min = Math.min(i44 + i4 + M, (getMaxTextWidth() - this.w0) + this.M);
            int intrinsicWidth8 = (int) (this.x.getIntrinsicWidth() * this.L);
            int intrinsicHeight11 = (int) (this.x.getIntrinsicHeight() * this.L);
            if ((this.n & 112) == 16) {
                h2 = (getMeasuredHeight() - intrinsicHeight11) / 2;
                i5 = this.O;
            } else {
                h2 = k09.h(this.l0, intrinsicHeight11, 2, getPaddingTop());
                i5 = this.O;
            }
            int i45 = h2 + i5;
            this.x.setBounds(min, i45, min + intrinsicWidth8, i45 + intrinsicHeight11);
            this.m0 = min + (intrinsicWidth8 >> 1);
            this.n0 = i45 + (intrinsicHeight11 >> 1);
            this.x.draw(canvas);
        }
        if (this.y != null && this.q0) {
            int i46 = i19 + this.j0 + this.M;
            float f15 = this.V;
            if (f15 == 0.0f) {
                i2 = -M;
            } else {
                i2 = (int) (-f15);
            }
            int min2 = Math.min(i46 + i2 + M, (getMaxTextWidth() - this.w0) + this.M);
            if (this.x != null) {
                min2 += ((int) (drawable2.getIntrinsicWidth() * this.L)) + this.M;
            }
            int intrinsicWidth9 = (int) (this.y.getIntrinsicWidth() * this.L);
            int intrinsicHeight12 = (int) (this.y.getIntrinsicHeight() * this.L);
            if ((this.n & 112) == 16) {
                h = (getMeasuredHeight() - intrinsicHeight12) / 2;
                i3 = this.O;
            } else {
                h = k09.h(this.l0, intrinsicHeight12, 2, getPaddingTop());
                i3 = this.O;
            }
            int i47 = h + i3;
            this.y.setBounds(min2, i47, intrinsicWidth9 + min2, intrinsicHeight12 + i47);
            this.y.draw(canvas);
        }
    }

    @Override
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setVisibleToUser(true);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setText(this.s);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.o0 = true;
    }

    @Override
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        Drawable drawable4;
        Drawable drawable5;
        Drawable drawable6;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i9 = this.f0;
        int i10 = cn.q.x;
        if (i9 != i10) {
            this.f0 = i10;
            this.V = 0.0f;
            this.a0 = 500;
            b();
        }
        int paddingLeft = ((size - getPaddingLeft()) - getPaddingRight()) - this.B0;
        if (this.p0 && (drawable6 = this.w) != null) {
            i3 = drawable6.getIntrinsicWidth() + this.M;
        } else {
            i3 = 0;
        }
        int i11 = paddingLeft - i3;
        if (this.q0 && (drawable5 = this.x) != null) {
            i4 = drawable5.getIntrinsicWidth() + this.M;
        } else {
            i4 = 0;
        }
        int i12 = i11 - i4;
        if (this.q0 && (drawable4 = this.y) != null) {
            i5 = drawable4.getIntrinsicWidth() + this.M;
        } else {
            i5 = 0;
        }
        d(i12 - i5);
        if (View.MeasureSpec.getMode(i2) != 1073741824) {
            size2 = getPaddingBottom() + getPaddingTop() + this.l0;
        }
        if (this.R) {
            int paddingRight = getPaddingRight() + getPaddingLeft() + this.j0 + this.B0;
            if (this.p0 && (drawable3 = this.w) != null) {
                i6 = drawable3.getIntrinsicWidth() + this.M;
            } else {
                i6 = 0;
            }
            int i13 = paddingRight + i6;
            if (this.q0 && (drawable2 = this.x) != null) {
                i7 = drawable2.getIntrinsicWidth() + this.M;
            } else {
                i7 = 0;
            }
            int i14 = i13 + i7;
            if (this.q0 && (drawable = this.y) != null) {
                i8 = drawable.getIntrinsicWidth() + this.M;
            } else {
                i8 = 0;
            }
            size = Math.max(Math.min(size, i14 + i8), 0);
        }
        setMeasuredDimension(size, size2);
        if ((this.n & 112) == 16) {
            this.i0 = k09.h((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), this.l0, 2, getPaddingTop());
        } else {
            this.i0 = getPaddingTop();
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.I0 != null && this.x != null) {
            RectF rectF = cn.P;
            rectF.set(this.m0 - cn.M(16.0f), this.n0 - cn.M(16.0f), cn.M(16.0f) + this.m0, cn.M(16.0f) + this.n0);
            if (motionEvent.getAction() == 0 && rectF.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                this.J0 = true;
                this.K0 = motionEvent.getX();
                this.L0 = motionEvent.getY();
                getParent().requestDisallowInterceptTouchEvent(true);
                Drawable drawable = this.x;
                if (drawable instanceof s89) {
                    ((s89) drawable).f.c(true);
                }
            } else if (motionEvent.getAction() == 2 && this.J0) {
                if (Math.abs(motionEvent.getX() - this.K0) >= cn.e || Math.abs(motionEvent.getY() - this.L0) >= cn.e) {
                    this.J0 = false;
                    getParent().requestDisallowInterceptTouchEvent(false);
                    Drawable drawable2 = this.x;
                    if (drawable2 instanceof s89) {
                        ((s89) drawable2).f.c(false);
                    }
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (this.J0 && motionEvent.getAction() == 1) {
                    this.I0.onClick(this);
                    Drawable drawable3 = this.x;
                    if (drawable3 instanceof s89) {
                        ((s89) drawable3).f.c(false);
                    }
                }
                this.J0 = false;
                getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        if (super.onTouchEvent(motionEvent) || this.J0) {
            return true;
        }
        return false;
    }

    public void setAlignment(Layout.Alignment alignment) {
        this.Q0 = alignment;
        requestLayout();
    }

    @Override
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.r > 1) {
            super.setBackgroundDrawable(drawable);
        } else {
            this.S = drawable;
        }
    }

    public void setBuildFullLayout(boolean z) {
        this.P = z;
    }

    public void setCanHideRightDrawable(boolean z) {
        this.G0 = z;
    }

    public void setDrawablePadding(int i) {
        if (this.M == i) {
            return;
        }
        this.M = i;
        f();
    }

    public void setEllipsizeByGradient(int i) {
        if (!this.T) {
            this.s0 = true;
            this.u0 = null;
            m();
            b();
        }
        this.v0 = i;
        m();
    }

    public void setEmojiCacheType(int i) {
        if (i != this.N0) {
            co.release(this, this.M0);
            this.N0 = i;
            if (this.P0) {
                this.M0 = co.update(i, this, this.M0, this.c);
            }
        }
    }

    public void setEmojiColor(int i) {
        this.O0 = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
    }

    public void setFullAlpha(float f) {
        this.Q = f;
        invalidate();
    }

    public void setFullTextMaxLines(int i) {
        this.C0 = i;
    }

    public void setGravity(int i) {
        this.n = i;
    }

    public void setLeftDrawable(Drawable drawable) {
        Drawable drawable2 = this.w;
        if (drawable2 == drawable) {
            return;
        }
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.w = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        f();
    }

    public void setLeftDrawableOutside(boolean z) {
        this.p0 = z;
    }

    public void setLeftDrawableTopPadding(int i) {
        this.N = i;
    }

    public void setLinkTextColor(int i) {
        this.h.linkColor = i;
        invalidate();
    }

    public void setMaxLines(int i) {
        this.r = i;
    }

    public void setMinWidth(int i) {
        this.x0 = i;
    }

    public void setMinusWidth(int i) {
        if (i == this.B0) {
            return;
        }
        this.B0 = i;
        f();
    }

    public void setRightDrawable(int i) {
        Drawable drawable;
        if (i == 0) {
            drawable = null;
        } else {
            drawable = getContext().getResources().getDrawable(i);
        }
        i(drawable);
    }

    public void setRightDrawableInside(boolean z) {
        this.r0 = z;
    }

    public void setRightDrawableOnClick(View.OnClickListener onClickListener) {
        this.I0 = onClickListener;
    }

    public void setRightDrawableOutside(boolean z) {
        this.q0 = z;
    }

    public void setRightDrawableScale(float f) {
        this.L = f;
    }

    public void setRightDrawableTopPadding(int i) {
        this.O = i;
    }

    public void setRightPadding(int i) {
        if (this.w0 != i) {
            this.w0 = i;
            int maxTextWidth = ((getMaxTextWidth() - getPaddingLeft()) - getPaddingRight()) - this.B0;
            Drawable drawable = this.w;
            if (drawable != null && !this.p0) {
                maxTextWidth = (maxTextWidth - drawable.getIntrinsicWidth()) - this.M;
            }
            int i2 = 0;
            if (!this.r0) {
                Drawable drawable2 = this.x;
                if (drawable2 != null && !this.q0) {
                    i2 = (int) (drawable2.getIntrinsicWidth() * this.L);
                    maxTextWidth = (maxTextWidth - i2) - this.M;
                }
                Drawable drawable3 = this.y;
                if (drawable3 != null && !this.q0) {
                    i2 = (int) (drawable3.getIntrinsicWidth() * this.L);
                    maxTextWidth = (maxTextWidth - i2) - this.M;
                }
            }
            if (this.I != null && this.H != null) {
                int indexOf = this.s.toString().indexOf(this.I);
                this.J = indexOf;
                if (indexOf < 0) {
                    maxTextWidth = (maxTextWidth - this.H.getIntrinsicWidth()) - this.M;
                }
            }
            if (this.G0 && i2 != 0 && !this.q0) {
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                if (!this.s.equals(TextUtils.ellipsize(this.s, this.h, maxTextWidth, truncateAt))) {
                    this.H0 = true;
                    maxTextWidth = maxTextWidth + i2 + this.M;
                }
            }
            a(maxTextWidth);
            invalidate();
        }
    }

    public void setScrollNonFitText(boolean z) {
        if (this.T == z) {
            return;
        }
        this.T = z;
        m();
        requestLayout();
        b();
    }

    public void setSideDrawablesColor(int i) {
        d7c.B1(i, this.x);
        d7c.B1(i, this.w);
    }

    public void setTextColor(int i) {
        this.h.setColor(i);
        invalidate();
    }

    public void setTextSize(int i) {
        setTextSizePx(cn.M(i));
    }

    public void setTextSizePx(int i) {
        float f = i;
        TextPaint textPaint = this.h;
        if (f == textPaint.getTextSize()) {
            return;
        }
        textPaint.setTextSize(f);
        f();
    }

    public void setTypeface(Typeface typeface) {
        this.h.setTypeface(typeface);
    }

    public void setWidthWrapContent(boolean z) {
        this.R = z;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.x && drawable != this.y && drawable != this.w && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public final void w(int i, float f, float f2, gg4 gg4Var) {
        invalidate();
    }

    public void setEllipsizeByGradient(boolean z) {
        if (this.T == z) {
            return;
        }
        this.s0 = z;
        this.u0 = null;
        m();
        b();
    }

    public void setLeftDrawable(int i) {
        setLeftDrawable(i == 0 ? null : getContext().getResources().getDrawable(i));
    }
}
