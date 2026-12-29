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
public final class nke extends FrameLayout {
    public byte H;
    public boolean I;
    public int J;
    public Paint K;
    public boolean L;
    public final ule a;
    public final TextView b;
    public final vo c;
    public final lc9 d;
    public cg0 e;
    public final ImageView f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final byte s;
    public boolean w;
    public float x;
    public float y;

    public nke(int i, ule uleVar, Context context) {
        super(context);
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z = z21.a;
        this.L = false;
        this.a = uleVar;
        this.s = (byte) 21;
        TextView textView = new TextView(context);
        this.b = textView;
        nu8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (fj6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 16);
        ane.X(textView, yle.A6, uleVar);
        if (fj6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        addView(textView, euh.d(-1, -1.0f, i3 | 48, 21.0f, 0.0f, 21.0f, 0.0f));
        vo voVar = new vo(context, true, true, !fj6.a0);
        this.c = voVar;
        voVar.b(0.55f, 320L, i63.h);
        voVar.setTextSize(nm.M(16.0f));
        if (fj6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        voVar.setGravity(i4 | 16);
        ane.U(voVar, yle.C6, uleVar);
        if (fj6.a0) {
            i5 = 3;
        } else {
            i5 = 5;
        }
        addView(voVar, euh.d(-2, -1.0f, i5 | 48, 17.0f, 0.0f, 17.0f, 0.0f));
        ?? imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i7 = yle.g6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ane.s(imageView, i7, uleVar, mode);
        imageView.setVisibility(8);
        if (fj6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        addView((View) imageView, euh.d(-2, -2.0f, i6 | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setVisibility(4);
        ane.s(imageView2, i7, uleVar, mode);
        addView(imageView2, euh.d(-2, -2.0f, (fj6.a0 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
    }

    public final void a(ArrayList arrayList, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        setEnabled(z);
        ImageView imageView = this.f;
        vo voVar = this.c;
        float f5 = 0.5f;
        TextView textView = this.b;
        if (arrayList != null) {
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.5f;
            }
            arrayList.add(ObjectAnimator.ofFloat(textView, "alpha", f3));
            if (voVar.getVisibility() == 0) {
                if (z) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.5f;
                }
                arrayList.add(ObjectAnimator.ofFloat(voVar, "alpha", f4));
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
        if (voVar.getVisibility() == 0) {
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.5f;
            }
            voVar.setAlpha(f2);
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
        vo voVar = this.c;
        if (charSequence2 != null) {
            voVar.c(charSequence2, z, true);
            voVar.setVisibility(0);
        } else {
            voVar.setVisibility(4);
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
        if (fj6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        TextView textView = this.b;
        textView.setGravity(i | 16);
        removeView(textView);
        if (fj6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        float f = this.s;
        addView(textView, euh.d(-1, -1.0f, i2 | 48, f, 0.0f, f, 0.0f));
        if (fj6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        vo voVar = this.c;
        voVar.setGravity(i3 | 16);
        removeView(voVar);
        if (fj6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        addView(voVar, euh.d(-2, -1.0f, i4 | 48, f, 0.0f, f, 0.0f));
        View view = this.d;
        removeView(view);
        if (fj6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        addView(view, euh.d(-2, -2.0f, i5 | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        View view2 = this.f;
        removeView(view2);
        if (!fj6.a0) {
            i6 = 5;
        }
        addView(view2, euh.d(-2, -2.0f, i6 | 16, f, 0.0f, f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        int i = 0;
        float f3 = 0.0f;
        if (this.r || this.y != 0.0f) {
            if (this.K == null) {
                Paint paint = new Paint(1);
                this.K = paint;
                paint.setColor(yle.u0(yle.I5, this.a));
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
            int i2 = this.J;
            if (i2 > 0) {
                this.J = i2 - 15;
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
            this.K.setAlpha((int) (((f * 0.4f) + 0.6f) * this.y * 255.0f));
            int measuredHeight = getMeasuredHeight() >> 1;
            RectF rectF = nm.P;
            int measuredWidth = getMeasuredWidth();
            float f8 = this.s;
            rectF.set((measuredWidth - nm.M(f8)) - nm.M(this.H), measuredHeight - nm.M(3.0f), getMeasuredWidth() - nm.M(f8), nm.M(3.0f) + measuredHeight);
            if (fj6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, nm.M(3.0f), nm.M(3.0f), this.K);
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
            int M = nm.M(f2);
            if (!fj6.a0) {
                f3 = M;
            }
            float f9 = f3;
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth2 = getMeasuredWidth();
            if (fj6.a0) {
                i = M;
            }
            canvas.drawLine(f9, measuredHeight2, measuredWidth2 - i, getMeasuredHeight() - 1, yle.h0);
        }
    }

    public TextView getTextView() {
        return this.b;
    }

    public cg0 getValueBackupImageView() {
        int i;
        if (this.e == null) {
            cg0 cg0Var = new cg0(getContext());
            this.e = cg0Var;
            if (fj6.a0) {
                i = 3;
            } else {
                i = 5;
            }
            float f = this.s - 4;
            addView(cg0Var, euh.d(24, 24.0f, i | 16, f, 0.0f, f, 0.0f));
        }
        return this.e;
    }

    public ImageView getValueImageView() {
        return this.f;
    }

    public vo getValueTextView() {
        return this.c;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cg0 cg0Var = this.e;
        if (cg0Var != null && cg0Var.getImageReceiver() != null && (this.e.getImageReceiver().s() instanceof cn)) {
            ((cn) this.e.getImageReceiver().s()).o(this);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.b.getText());
        vo voVar = this.c;
        if (voVar != null && voVar.getVisibility() == 0) {
            str = "\n" + ((Object) voVar.getText());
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
        if (this.I && getParent() != null) {
            this.J = (int) ((getTop() / ((View) getParent()).getMeasuredHeight()) * 150.0f);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        setMeasuredDimension(View.MeasureSpec.getSize(i), nm.M(50.0f) + (this.h ? 1 : 0));
        int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - nm.M(34.0f);
        if (this.L) {
            i3 = measuredWidth;
        } else {
            i3 = measuredWidth / 2;
        }
        ImageView imageView = this.f;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
        }
        lc9 lc9Var = this.d;
        if (lc9Var.getVisibility() == 0) {
            lc9Var.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), Integer.MIN_VALUE));
            if (this.L) {
                i3 = nu8.C(8.0f, lc9Var.getMeasuredWidth(), i3);
            }
        }
        cg0 cg0Var = this.e;
        if (cg0Var != null) {
            cg0Var.measure(View.MeasureSpec.makeMeasureSpec(cg0Var.getLayoutParams().height, 1073741824), View.MeasureSpec.makeMeasureSpec(this.e.getLayoutParams().width, 1073741824));
            if (this.L) {
                i3 = nu8.C(8.0f, this.e.getMeasuredWidth(), i3);
            }
        }
        vo voVar = this.c;
        if (voVar.getVisibility() == 0) {
            voVar.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
            if (this.L) {
                measuredWidth = nu8.C(8.0f, voVar.getMeasuredWidth(), i3);
            } else {
                measuredWidth = (measuredWidth - voVar.getMeasuredWidth()) - nm.M(8.0f);
            }
            if (imageView.getVisibility() == 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                boolean z = fj6.a0;
                int i4 = this.s + 4;
                if (z) {
                    marginLayoutParams.leftMargin = voVar.getMeasuredWidth() + nm.M(i4);
                } else {
                    marginLayoutParams.rightMargin = voVar.getMeasuredWidth() + nm.M(i4);
                }
            }
        }
        this.b.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
    }

    public void setBetterLayout(boolean z) {
        this.L = z;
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
        vo voVar = this.c;
        if (voVar.getVisibility() == 0) {
            if (!z && this.n) {
                f2 = 0.5f;
            } else {
                f2 = 1.0f;
            }
            voVar.setAlpha(f2);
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
        lc9 lc9Var = this.d;
        if (i == 0) {
            lc9Var.setVisibility(8);
            boolean z = fj6.a0;
            float f = this.s;
            if (z) {
                marginLayoutParams.rightMargin = nm.M(f);
                return;
            } else {
                marginLayoutParams.leftMargin = nm.M(f);
                return;
            }
        }
        lc9Var.setImageResource(i);
        ane.s(lc9Var, yle.g6, this.a, PorterDuff.Mode.MULTIPLY);
        lc9Var.setBackground(null);
        lc9Var.setVisibility(0);
        if (fj6.a0) {
            marginLayoutParams.rightMargin = nm.M(58.0f);
        } else {
            marginLayoutParams.leftMargin = nm.M(58.0f);
        }
    }

    public void setTextColor(int i) {
        TextView textView = this.b;
        ane.q(textView);
        textView.setTextColor(i);
    }

    public void setTextValueColor(int i) {
        vo voVar = this.c;
        ane.q(voVar);
        voVar.setTextColor(i);
    }

    public nke(Context context) {
        this(0, null, context);
    }

    public nke(Context context, ule uleVar) {
        this(0, uleVar, context);
    }
}
