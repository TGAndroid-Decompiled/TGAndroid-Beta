package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
public final class qrb extends FrameLayout {
    public byte E;
    public boolean F;
    public int G;
    public Paint H;
    public boolean I;
    public final vsb a;
    public final TextView b;
    public final hn c;
    public final r69 d;
    public ne0 e;
    public final ImageView f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final byte s;
    public boolean w;
    public float x;
    public float y;

    public qrb(int i, vsb vsbVar, Context context) {
        super(context);
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z = r11.a;
        this.I = false;
        this.a = vsbVar;
        this.s = (byte) 21;
        TextView textView = new TextView(context);
        this.b = textView;
        vo8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (ue6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 16);
        xtb.X(textView, zsb.G6, vsbVar);
        if (ue6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        addView(textView, rxe.d(-1, -1.0f, i3 | 48, 21.0f, 0.0f, 21.0f, 0.0f));
        hn hnVar = new hn(context, true, true, !ue6.a0);
        this.c = hnVar;
        hnVar.b(0.55f, 320L, q53.h);
        hnVar.setTextSize(gl.M(16.0f));
        if (ue6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        hnVar.setGravity(i4 | 16);
        xtb.U(hnVar, zsb.I6, vsbVar);
        if (ue6.a0) {
            i5 = 3;
        } else {
            i5 = 5;
        }
        addView(hnVar, rxe.d(-2, -1.0f, i5 | 48, 17.0f, 0.0f, 17.0f, 0.0f));
        ?? imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i7 = zsb.m6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        xtb.s(imageView, i7, vsbVar, mode);
        imageView.setVisibility(8);
        if (ue6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        addView((View) imageView, rxe.d(-2, -2.0f, i6 | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setVisibility(4);
        xtb.s(imageView2, i7, vsbVar, mode);
        addView(imageView2, rxe.d(-2, -2.0f, (ue6.a0 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
    }

    public final void a(ArrayList arrayList, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        setEnabled(z);
        ImageView imageView = this.f;
        hn hnVar = this.c;
        float f5 = 0.5f;
        TextView textView = this.b;
        if (arrayList != null) {
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.5f;
            }
            arrayList.add(ObjectAnimator.ofFloat(textView, "alpha", f3));
            if (hnVar.getVisibility() == 0) {
                if (z) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.5f;
                }
                arrayList.add(ObjectAnimator.ofFloat(hnVar, "alpha", f4));
            }
            if (imageView.getVisibility() == 0) {
                if (z) {
                    f5 = 1.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(imageView, "alpha", f5));
                return;
            }
            return;
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        textView.setAlpha(f);
        if (hnVar.getVisibility() == 0) {
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.5f;
            }
            hnVar.setAlpha(f2);
        }
        if (imageView.getVisibility() == 0) {
            if (z) {
                f5 = 1.0f;
            }
            imageView.setAlpha(f5);
        }
    }

    public final void b(CharSequence charSequence, boolean z) {
        this.b.setText(charSequence);
        this.c.setVisibility(4);
        this.f.setVisibility(4);
        this.h = z;
        setWillNotDraw(!z);
    }

    public final void c(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        this.b.setText(charSequence);
        this.f.setVisibility(4);
        hn hnVar = this.c;
        if (charSequence2 != null) {
            hnVar.c(charSequence2, z, true);
            hnVar.setVisibility(0);
        } else {
            hnVar.setVisibility(4);
        }
        this.h = z2;
        setWillNotDraw(!z2);
        requestLayout();
    }

    public final void d() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = 3;
        if (ue6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        TextView textView = this.b;
        textView.setGravity(i | 16);
        removeView(textView);
        if (ue6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        float f = this.s;
        addView(textView, rxe.d(-1, -1.0f, i2 | 48, f, 0.0f, f, 0.0f));
        if (ue6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        hn hnVar = this.c;
        hnVar.setGravity(i3 | 16);
        removeView(hnVar);
        if (ue6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        addView(hnVar, rxe.d(-2, -1.0f, i4 | 48, f, 0.0f, f, 0.0f));
        View view = this.d;
        removeView(view);
        if (ue6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        addView(view, rxe.d(-2, -2.0f, i5 | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        View view2 = this.f;
        removeView(view2);
        if (!ue6.a0) {
            i6 = 5;
        }
        addView(view2, rxe.d(-2, -2.0f, i6 | 16, f, 0.0f, f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        int i = 0;
        float f3 = 0.0f;
        if (this.r || this.y != 0.0f) {
            if (this.H == null) {
                Paint paint = new Paint(1);
                this.H = paint;
                paint.setColor(zsb.v0(zsb.O5, this.a));
            }
            boolean z = this.w;
            float f4 = this.x;
            if (z) {
                f = f4 + 0.016f;
                this.x = f;
                if (f > 1.0f) {
                    this.x = 1.0f;
                    this.w = false;
                    f = 1.0f;
                }
            } else {
                f = f4 - 0.016f;
                this.x = f;
                if (f < 0.0f) {
                    this.x = 0.0f;
                    this.w = true;
                    f = 0.0f;
                }
            }
            int i2 = this.G;
            if (i2 > 0) {
                this.G = i2 - 15;
            } else {
                boolean z2 = this.r;
                float f5 = this.y;
                if (z2) {
                    if (f5 != 1.0f) {
                        float f6 = f5 + 0.10666667f;
                        this.y = f6;
                        if (f6 > 1.0f) {
                            this.y = 1.0f;
                        }
                    }
                } else if (f5 != 0.0f) {
                    float f7 = f5 - 0.10666667f;
                    this.y = f7;
                    if (f7 < 0.0f) {
                        this.y = 0.0f;
                    }
                }
            }
            this.H.setAlpha((int) (((f * 0.4f) + 0.6f) * this.y * 255.0f));
            int measuredHeight = getMeasuredHeight() >> 1;
            RectF rectF = gl.P;
            int measuredWidth = getMeasuredWidth();
            float f8 = this.s;
            rectF.set((measuredWidth - gl.M(f8)) - gl.M(this.E), measuredHeight - gl.M(3.0f), getMeasuredWidth() - gl.M(f8), gl.M(3.0f) + measuredHeight);
            if (ue6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, gl.M(3.0f), gl.M(3.0f), this.H);
            invalidate();
        }
        this.c.setAlpha(1.0f - this.y);
        super.dispatchDraw(canvas);
        if (this.h) {
            if (this.d.getVisibility() == 0) {
                f2 = 58.0f;
            } else {
                f2 = 20.0f;
            }
            int M = gl.M(f2);
            if (!ue6.a0) {
                f3 = M;
            }
            float f9 = f3;
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth2 = getMeasuredWidth();
            if (ue6.a0) {
                i = M;
            }
            canvas.drawLine(f9, measuredHeight2, measuredWidth2 - i, getMeasuredHeight() - 1, zsb.j0);
        }
    }

    public TextView getTextView() {
        return this.b;
    }

    public ne0 getValueBackupImageView() {
        int i;
        if (this.e == null) {
            ne0 ne0Var = new ne0(getContext());
            this.e = ne0Var;
            if (ue6.a0) {
                i = 3;
            } else {
                i = 5;
            }
            float f = this.s - 4;
            addView(ne0Var, rxe.d(24, 24.0f, i | 16, f, 0.0f, f, 0.0f));
        }
        return this.e;
    }

    public ImageView getValueImageView() {
        return this.f;
    }

    public hn getValueTextView() {
        return this.c;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ne0 ne0Var = this.e;
        if (ne0Var != null && ne0Var.getImageReceiver() != null && (this.e.getImageReceiver().t() instanceof vl)) {
            ((vl) this.e.getImageReceiver().t()).o(this);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.b.getText());
        hn hnVar = this.c;
        if (hnVar != null && hnVar.getVisibility() == 0) {
            str = "\n" + ((Object) hnVar.getText());
        } else {
            str = "";
        }
        sb.append(str);
        accessibilityNodeInfo.setText(sb.toString());
        accessibilityNodeInfo.setEnabled(isEnabled());
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.F && getParent() != null) {
            this.G = (int) ((getTop() / ((View) getParent()).getMeasuredHeight()) * 150.0f);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        setMeasuredDimension(View.MeasureSpec.getSize(i), gl.M(50.0f) + (this.h ? 1 : 0));
        int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - gl.M(34.0f);
        if (this.I) {
            i3 = measuredWidth;
        } else {
            i3 = measuredWidth / 2;
        }
        ImageView imageView = this.f;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
        }
        r69 r69Var = this.d;
        if (r69Var.getVisibility() == 0) {
            r69Var.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), Integer.MIN_VALUE));
            if (this.I) {
                i3 = vo8.B(8.0f, r69Var.getMeasuredWidth(), i3);
            }
        }
        ne0 ne0Var = this.e;
        if (ne0Var != null) {
            ne0Var.measure(View.MeasureSpec.makeMeasureSpec(ne0Var.getLayoutParams().height, 1073741824), View.MeasureSpec.makeMeasureSpec(this.e.getLayoutParams().width, 1073741824));
            if (this.I) {
                i3 = vo8.B(8.0f, this.e.getMeasuredWidth(), i3);
            }
        }
        hn hnVar = this.c;
        if (hnVar.getVisibility() == 0) {
            hnVar.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
            if (this.I) {
                measuredWidth = vo8.B(8.0f, hnVar.getMeasuredWidth(), i3);
            } else {
                measuredWidth = (measuredWidth - hnVar.getMeasuredWidth()) - gl.M(8.0f);
            }
            if (imageView.getVisibility() == 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                boolean z = ue6.a0;
                int i4 = this.s + 4;
                if (z) {
                    marginLayoutParams.leftMargin = hnVar.getMeasuredWidth() + gl.M(i4);
                } else {
                    marginLayoutParams.rightMargin = hnVar.getMeasuredWidth() + gl.M(i4);
                }
            }
        }
        this.b.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
    }

    public void setBetterLayout(boolean z) {
        this.I = z;
    }

    public void setCanDisable(boolean z) {
        this.n = z;
    }

    @Override
    public void setEnabled(boolean z) {
        float f;
        float f2;
        super.setEnabled(z);
        float f3 = 1.0f;
        if (!z && this.n) {
            f = 0.5f;
        } else {
            f = 1.0f;
        }
        this.b.setAlpha(f);
        hn hnVar = this.c;
        if (hnVar.getVisibility() == 0) {
            if (!z && this.n) {
                f2 = 0.5f;
            } else {
                f2 = 1.0f;
            }
            hnVar.setAlpha(f2);
        }
        ImageView imageView = this.f;
        if (imageView.getVisibility() == 0) {
            if (!z && this.n) {
                f3 = 0.5f;
            }
            imageView.setAlpha(f3);
        }
    }

    public void setIcon(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
        r69 r69Var = this.d;
        if (i == 0) {
            r69Var.setVisibility(8);
            boolean z = ue6.a0;
            float f = this.s;
            if (z) {
                marginLayoutParams.rightMargin = gl.M(f);
                return;
            } else {
                marginLayoutParams.leftMargin = gl.M(f);
                return;
            }
        }
        r69Var.setImageResource(i);
        xtb.s(r69Var, zsb.m6, this.a, PorterDuff.Mode.MULTIPLY);
        r69Var.setBackground(null);
        r69Var.setVisibility(0);
        if (ue6.a0) {
            marginLayoutParams.rightMargin = gl.M(58.0f);
        } else {
            marginLayoutParams.leftMargin = gl.M(58.0f);
        }
    }

    public void setTextColor(int i) {
        TextView textView = this.b;
        xtb.q(textView);
        textView.setTextColor(i);
    }

    public void setTextValueColor(int i) {
        hn hnVar = this.c;
        xtb.q(hnVar);
        hnVar.setTextColor(i);
    }

    public qrb(Context context) {
        this(0, null, context);
    }

    public qrb(Context context, vsb vsbVar) {
        this(0, vsbVar, context);
    }
}
