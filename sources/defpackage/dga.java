package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Pair;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
public class dga extends FrameLayout implements w6c {
    public static float[] o0;
    private static Path p0;
    public boolean H;
    public float I;
    public final k3a J;
    public float K;
    public final int[] L;
    public float M;
    public int N;
    public int O;
    public int P;
    public boolean Q;
    public final z6c R;
    public final r40 S;
    public boolean T;
    public float U;
    public float V;
    public int W;
    public int a;
    public ArrayList a0;
    public final w7 b;
    public CharSequence b0;
    public final Paint c;
    public long c0;
    public final Paint d;
    public float d0;
    public final int e;
    public int e0;
    public final int f;
    public StaticLayout[] f0;
    public TextPaint g0;
    public int h;
    public float h0;
    public int i0;
    public long j0;
    public float k0;
    public final RectF l0;
    public int m0;
    public final io n;
    public int n0;
    public int r;
    public float s;
    public float w;
    public boolean x;
    public cga y;

    public dga(z6c z6cVar, Context context, boolean z) {
        super(context);
        this.n = new io(this, 0L, 60L, k93.g);
        this.s = -100.0f;
        this.w = -1.0f;
        this.L = new int[]{16842910, 16842919};
        this.M = 1.0f;
        this.P = 3;
        this.d0 = 0.0f;
        this.e0 = -1;
        this.h0 = 1.0f;
        this.k0 = -1.0f;
        this.l0 = new RectF();
        this.m0 = -1;
        this.R = z6cVar;
        setWillNotDraw(false);
        this.c = new Paint(1);
        Paint paint = new Paint(1);
        this.d = paint;
        int i = d7c.Ej;
        int u0 = d7c.u0(i, z6cVar);
        this.a = u0;
        paint.setColor(u0);
        this.f = cn.M(32.0f);
        this.e = cn.M(24.0f);
        this.K = cn.M(6.0f);
        k3a d0 = d7c.d0(mr2.p(d7c.u0(i, z6cVar), 40), 1, cn.M(16.0f));
        this.J = d0;
        d0.setCallback(this);
        d0.setVisible(true, false);
        r40 r40Var = new r40(this, context, context, (byte) 2);
        this.S = r40Var;
        r40Var.y = true;
        addView(r40Var, eff.c(-2.0f, -1));
        setImportantForAccessibility(1);
        w7 w7Var = new w7(this, z);
        this.b = w7Var;
        setAccessibilityDelegate(w7Var);
    }

    private int getTimestampLabelWidth() {
        int i;
        int i2 = this.f;
        float f = i2 / 2.0f;
        int i3 = 0;
        if (this.c0 > 600000) {
            i = cn.M(42.0f);
        } else {
            i = 0;
        }
        float f2 = f + i;
        float measuredWidth = getMeasuredWidth() - (i2 / 2.0f);
        if (this.c0 > 600000) {
            i3 = cn.M(42.0f);
        }
        return (int) (Math.abs(f2 - (measuredWidth - i3)) - cn.M(66.0f));
    }

    private void setTimestampIndex(int i) {
        if (this.m0 != i) {
            this.m0 = i;
            if (i >= 0 && i < this.a0.size()) {
                this.S.setText((CharSequence) ((Pair) this.a0.get(this.m0)).second);
            }
        }
    }

    public final void a(Canvas canvas, RectF rectF, Paint paint) {
        int i;
        char c;
        float floatValue;
        float floatValue2;
        char c2;
        float f;
        char c3;
        float f2;
        float M = cn.M(2.0f);
        ArrayList arrayList = this.a0;
        if (arrayList != null && !arrayList.isEmpty()) {
            float f3 = rectF.bottom;
            int i2 = this.f;
            float f4 = i2 / 2.0f;
            float measuredWidth = getMeasuredWidth() - (i2 / 2.0f);
            cn.P.set(rectF);
            float M2 = cn.M(this.d0 * 1.0f) / 2.0f;
            Path path = p0;
            if (path == null) {
                path = new Path();
                p0 = path;
            }
            path.reset();
            float M3 = cn.M(4.0f) / (measuredWidth - f4);
            int i3 = 0;
            while (true) {
                i = -1;
                if (i3 < this.a0.size()) {
                    if (((Float) ((Pair) this.a0.get(i3)).first).floatValue() >= M3) {
                        break;
                    }
                    i3++;
                } else {
                    i3 = -1;
                    break;
                }
            }
            if (i3 < 0) {
                i3 = 0;
            }
            char c4 = 1;
            int size = this.a0.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                } else if (1.0f - ((Float) ((Pair) this.a0.get(size)).first).floatValue() >= M3) {
                    i = size + 1;
                    break;
                } else {
                    size--;
                }
            }
            if (i < 0) {
                i = this.a0.size();
            }
            int i4 = i3;
            while (i4 <= i) {
                float f5 = 0.0f;
                if (i4 == i3) {
                    floatValue = 0.0f;
                    c = 0;
                } else {
                    c = 0;
                    floatValue = ((Float) ((Pair) this.a0.get(i4 - 1)).first).floatValue();
                }
                if (i4 == i) {
                    floatValue2 = 1.0f;
                } else {
                    floatValue2 = ((Float) ((Pair) this.a0.get(i4)).first).floatValue();
                }
                while (i4 != i && i4 != 0) {
                    c2 = c4;
                    if (i4 >= this.a0.size() - 1 || ((Float) ((Pair) this.a0.get(i4)).first).floatValue() - floatValue > M3) {
                        break;
                    }
                    i4++;
                    floatValue2 = ((Float) ((Pair) this.a0.get(i4)).first).floatValue();
                    c4 = c2;
                }
                c2 = c4;
                RectF rectF2 = cn.P;
                float V1 = cn.V1(f4, measuredWidth, floatValue);
                if (i4 > 0) {
                    f = M2;
                } else {
                    f = 0.0f;
                }
                rectF2.left = V1 + f;
                float V12 = cn.V1(f4, measuredWidth, floatValue2);
                if (i4 < i) {
                    f5 = M2;
                }
                float f6 = V12 - f5;
                rectF2.right = f6;
                float f7 = rectF.right;
                if (f6 > f7) {
                    c3 = c2;
                } else {
                    c3 = c;
                }
                if (c3 != 0) {
                    rectF2.right = f7;
                    f6 = f7;
                }
                float f8 = rectF.left;
                if (f6 < f8) {
                    f2 = M3;
                } else {
                    float f9 = rectF2.left;
                    if (f9 < f8) {
                        rectF2.left = f8;
                    } else {
                        f8 = f9;
                    }
                    float[] fArr = o0;
                    if (fArr == null) {
                        fArr = new float[8];
                        o0 = fArr;
                    }
                    f2 = M3;
                    if (i4 != i3 && (c3 == 0 || f8 < rectF.left)) {
                        float f10 = 0.7f * M * this.d0;
                        if (i4 >= i) {
                            fArr[7] = f10;
                            fArr[6] = f10;
                            fArr[c2] = f10;
                            fArr[c] = f10;
                            fArr[5] = M;
                            fArr[4] = M;
                            fArr[3] = M;
                            fArr[2] = M;
                        } else {
                            fArr[5] = f10;
                            fArr[4] = f10;
                            fArr[3] = f10;
                            fArr[2] = f10;
                            fArr[7] = f10;
                            fArr[6] = f10;
                            fArr[c2] = f10;
                            fArr[c] = f10;
                        }
                    } else {
                        fArr[7] = M;
                        fArr[6] = M;
                        fArr[c2] = M;
                        fArr[c] = M;
                        float f11 = 0.7f * M * this.d0;
                        fArr[5] = f11;
                        fArr[4] = f11;
                        fArr[3] = f11;
                        fArr[2] = f11;
                    }
                    p0.addRoundRect(rectF2, fArr, Path.Direction.CW);
                    if (c3 != 0) {
                        break;
                    }
                }
                i4++;
                c4 = c2;
                M3 = f2;
            }
            canvas.drawPath(p0, paint);
            return;
        }
        canvas.drawRoundRect(rectF, M, M, paint);
    }

    public final StaticLayout b(int i, CharSequence charSequence) {
        if (this.g0 == null) {
            TextPaint textPaint = new TextPaint(1);
            this.g0 = textPaint;
            textPaint.setTextSize(cn.M(12.0f));
        }
        this.g0.setColor(d7c.u0(d7c.Bj, this.R));
        if (charSequence == null) {
            charSequence = "";
        }
        return StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), this.g0, i).setMaxLines(1).setAlignment(Layout.Alignment.ALIGN_CENTER).setEllipsize(TextUtils.TruncateAt.END).setEllipsizedWidth(Math.min(cn.M(400.0f), i)).build();
    }

    public final int c() {
        return Math.max((int) (this.w * (getMeasuredWidth() - this.f)), 0);
    }

    public boolean d(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.U = motionEvent.getX();
            this.V = motionEvent.getY();
            return true;
        }
        int action = motionEvent.getAction();
        k3a k3aVar = this.J;
        int i = this.e;
        int i2 = this.f;
        if (action != 1 && motionEvent.getAction() != 3) {
            if (motionEvent.getAction() == 2) {
                if (!this.T) {
                    ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
                    if (Math.abs(motionEvent.getY() - this.V) <= viewConfiguration.getScaledTouchSlop() && Math.abs(motionEvent.getX() - this.U) > viewConfiguration.getScaledTouchSlop()) {
                        this.T = true;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        int measuredHeight = (getMeasuredHeight() - i) / 2;
                        if (motionEvent.getY() >= 0.0f && motionEvent.getY() <= getMeasuredHeight()) {
                            if (this.h - measuredHeight > motionEvent.getX() || motionEvent.getX() > this.h + i + measuredHeight) {
                                int x = ((int) motionEvent.getX()) - (i / 2);
                                this.h = x;
                                if (x < c()) {
                                    this.h = c();
                                } else if (this.h > getMeasuredWidth() - i2) {
                                    this.h = getMeasuredWidth() - i2;
                                }
                            }
                            this.r = (int) (motionEvent.getX() - this.h);
                            this.x = true;
                            this.y.w();
                            if (k3aVar != null) {
                                k3aVar.setState(this.L);
                                k3aVar.setHotspot(motionEvent.getX(), motionEvent.getY());
                            }
                            invalidate();
                            return true;
                        }
                    }
                } else if (this.x) {
                    int x2 = (int) (motionEvent.getX() - this.r);
                    this.h = x2;
                    if (x2 < c()) {
                        this.h = c();
                    } else if (this.h > getMeasuredWidth() - i2) {
                        this.h = getMeasuredWidth() - i2;
                    }
                    if (this.H) {
                        if (this.Q) {
                            float measuredWidth = (getMeasuredWidth() - i2) / 2;
                            float f = this.h;
                            if (f >= measuredWidth) {
                                f(false, (f - measuredWidth) / measuredWidth);
                            } else {
                                f(false, -Math.max(0.01f, 1.0f - ((measuredWidth - f) / measuredWidth)));
                            }
                        } else {
                            f(false, this.h / (getMeasuredWidth() - i2));
                        }
                    }
                    if (k3aVar != null) {
                        k3aVar.setHotspot(motionEvent.getX(), motionEvent.getY());
                    }
                    invalidate();
                    return true;
                }
            }
        } else {
            this.T = false;
            if (motionEvent.getAction() == 1) {
                if (Math.abs(motionEvent.getY() - this.V) < ViewConfiguration.get(getContext()).getScaledTouchSlop()) {
                    int measuredHeight2 = (getMeasuredHeight() - i) / 2;
                    if (this.h - measuredHeight2 > motionEvent.getX() || motionEvent.getX() > this.h + i + measuredHeight2) {
                        int x3 = ((int) motionEvent.getX()) - (i / 2);
                        this.h = x3;
                        if (x3 < c()) {
                            this.h = c();
                        } else if (this.h > getMeasuredWidth() - i2) {
                            this.h = getMeasuredWidth() - i2;
                        }
                    }
                    this.r = (int) (motionEvent.getX() - this.h);
                    this.x = true;
                }
            }
            if (this.x) {
                if (motionEvent.getAction() == 1) {
                    if (this.Q) {
                        float measuredWidth2 = (getMeasuredWidth() - i2) / 2;
                        float f2 = this.h;
                        if (f2 >= measuredWidth2) {
                            f(false, (f2 - measuredWidth2) / measuredWidth2);
                        } else {
                            f(false, -Math.max(0.01f, 1.0f - ((measuredWidth2 - f2) / measuredWidth2)));
                        }
                    } else {
                        f(true, this.h / (getMeasuredWidth() - i2));
                    }
                }
                if (k3aVar != null) {
                    k3aVar.setState(StateSet.NOTHING);
                }
                this.y.w();
                this.x = false;
                cn.h3(new sy6(this, (byte) 22), 50L);
                invalidate();
                return true;
            }
        }
        return false;
    }

    public final void e(boolean z, float f) {
        double ceil;
        if (getMeasuredWidth() == 0) {
            this.s = f;
            return;
        }
        this.s = -100.0f;
        boolean z2 = this.Q;
        int i = this.f;
        if (z2) {
            float measuredWidth = (getMeasuredWidth() - i) / 2;
            if (f < 0.0f) {
                ceil = Math.ceil(((-(f + 1.0f)) * measuredWidth) + measuredWidth);
            } else {
                ceil = Math.ceil((f * measuredWidth) + measuredWidth);
            }
        } else {
            ceil = Math.ceil((getMeasuredWidth() - i) * f);
        }
        int i2 = (int) ceil;
        int i3 = this.h;
        if (i3 != i2) {
            if (z) {
                this.N = i3;
                this.M = 0.0f;
            }
            this.h = i2;
            if (i2 < c()) {
                this.h = c();
            } else if (this.h > getMeasuredWidth() - i) {
                this.h = getMeasuredWidth() - i;
            }
            invalidate();
        }
    }

    public final void f(boolean z, float f) {
        cga cgaVar = this.y;
        if (cgaVar != null) {
            cgaVar.n(z, f);
        }
        int i = this.O;
        if (i > 1) {
            int round = Math.round((i - 1) * f);
            if (!z && round != this.W) {
                cn.b4(this);
            }
            this.W = round;
        }
    }

    public final void g(qh7 qh7Var) {
        boolean z;
        Integer z2;
        String str;
        if (qh7Var == null) {
            this.a0 = null;
            this.e0 = -1;
            this.d0 = 0.0f;
            StaticLayout[] staticLayoutArr = this.f0;
            if (staticLayoutArr != null) {
                staticLayoutArr[1] = null;
                staticLayoutArr[0] = null;
            }
            this.b0 = null;
            this.c0 = -1L;
            return;
        }
        Long valueOf = Long.valueOf(((long) qh7Var.P0()) * 1000);
        if (valueOf.longValue() < 0) {
            this.a0 = null;
            this.e0 = -1;
            this.d0 = 0.0f;
            StaticLayout[] staticLayoutArr2 = this.f0;
            if (staticLayoutArr2 != null) {
                staticLayoutArr2[1] = null;
                staticLayoutArr2[0] = null;
            }
            this.b0 = null;
            this.c0 = -1L;
            return;
        }
        CharSequence charSequence = qh7Var.z;
        if (qh7Var.q5()) {
            if (qh7Var.B == null && (str = qh7Var.k.media.webpage.description) != null) {
                qh7Var.B = SpannableString.valueOf(str);
                qh7.h(qh7Var.Z3(), qh7Var.B, false, 3, (int) valueOf.longValue(), false);
            }
            charSequence = qh7Var.B;
        }
        if (charSequence != this.b0) {
            z = true;
        } else {
            z = false;
        }
        if (z || this.c0 != valueOf.longValue()) {
            this.b0 = charSequence;
            this.c0 = valueOf.longValue() * 10;
            if (getTimestampLabelWidth() != this.n0) {
                requestLayout();
            }
            if (!(charSequence instanceof Spanned)) {
                this.a0 = null;
                this.e0 = -1;
                this.d0 = 0.0f;
                StaticLayout[] staticLayoutArr3 = this.f0;
                if (staticLayoutArr3 != null) {
                    staticLayoutArr3[1] = null;
                    staticLayoutArr3[0] = null;
                    return;
                }
                return;
            }
            Spanned spanned = (Spanned) charSequence;
            try {
                csc[] cscVarArr = (csc[]) spanned.getSpans(0, spanned.length(), csc.class);
                this.a0 = new ArrayList();
                if (z) {
                    this.d0 = 0.0f;
                }
                if (this.g0 == null) {
                    TextPaint textPaint = new TextPaint(1);
                    this.g0 = textPaint;
                    textPaint.setTextSize(cn.M(12.0f));
                    this.g0.setColor(-1);
                }
                for (csc cscVar : cscVarArr) {
                    if (cscVar != null && cscVar.getURL() != null && cscVar.d != null && cscVar.getURL().startsWith("audio?")) {
                        if (Utilities.z(cscVar.getURL().substring(6)).intValue() >= 0) {
                            float intValue = ((float) (z2.intValue() * 1000)) / ((float) valueOf.longValue());
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cscVar.d);
                            s24.l(spannableStringBuilder, this.g0.getFontMetricsInt(), false);
                            this.a0.add(new Pair(Float.valueOf(intValue), spannableStringBuilder));
                        }
                    }
                }
                Collections.sort(this.a0, new zea((byte) 2));
            } catch (Exception e) {
                rk4.g(e, true);
                this.a0 = null;
                this.e0 = -1;
                this.d0 = 0.0f;
                StaticLayout[] staticLayoutArr4 = this.f0;
                if (staticLayoutArr4 != null) {
                    staticLayoutArr4[1] = null;
                    staticLayoutArr4[0] = null;
                }
            }
        }
    }

    public float getProgress() {
        if (getMeasuredWidth() == 0) {
            return this.s;
        }
        return this.h / (getMeasuredWidth() - this.f);
    }

    public bga getSeekBarAccessibilityDelegate() {
        return this.b;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dga.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return d(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        int M = cn.M(14.0f) + (getMeasuredHeight() / 2);
        r40 r40Var = this.S;
        int measuredHeight = (r40Var.getMeasuredHeight() / 2) + M;
        int i6 = this.f / 2;
        if (this.c0 > 600000) {
            i5 = cn.M(42.0f);
        } else {
            i5 = 0;
        }
        int M2 = cn.M(8.0f) + cn.M(25.0f) + i6 + i5;
        r40Var.layout(M2, measuredHeight - r40Var.getMeasuredHeight(), r40Var.getMeasuredWidth() + M2, measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int timestampLabelWidth = getTimestampLabelWidth();
        this.n0 = timestampLabelWidth;
        this.S.measure(View.MeasureSpec.makeMeasureSpec(timestampLabelWidth, 1073741824), 0);
        if (this.s != -100.0f && getMeasuredWidth() > 0) {
            setProgress(this.s);
            this.s = -100.0f;
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return d(motionEvent);
    }

    public void setBufferedProgress(float f) {
        this.I = f;
        invalidate();
    }

    public void setDelegate(cga cgaVar) {
        this.y = cgaVar;
    }

    public void setInnerColor(int i) {
        this.c.setColor(i);
    }

    public void setLineWidth(int i) {
        this.P = i;
    }

    public void setMinProgress(float f) {
        this.w = f;
        float progress = getProgress();
        float f2 = this.w;
        if (progress < f2) {
            e(false, f2);
        }
        invalidate();
    }

    public void setOuterColor(int i) {
        this.d.setColor(i);
        k3a k3aVar = this.J;
        if (k3aVar != null) {
            d7c.G1(k3aVar, mr2.p(i, 40), true);
        }
    }

    public void setProgress(float f) {
        e(false, f);
    }

    public void setReportChanges(boolean z) {
        this.H = z;
    }

    public void setSeparatorsCount(int i) {
        this.O = i;
    }

    public void setTwoSided(boolean z) {
        this.Q = z;
    }

    @Override
    public final void updateColors() {
        int u0;
        try {
            Paint paint = this.d;
            if (paint != null && paint.getColor() == this.a && (u0 = d7c.u0(d7c.Ej, this.R)) != this.a) {
                this.a = u0;
                setOuterColor(u0);
                invalidate();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.J) {
            return false;
        }
        return true;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public dga(Context context) {
        this(null, context, false);
    }
}
