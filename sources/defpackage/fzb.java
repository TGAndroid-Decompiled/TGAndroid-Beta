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
public final class fzb extends FrameLayout {
    public byte E;
    public boolean F;
    public int G;
    public Paint H;
    public boolean I;
    public final k0c a;
    public final TextView b;
    public final jo c;
    public final fd9 d;
    public mf0 e;
    public final ImageView f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final byte s;
    public boolean w;
    public float x;
    public float y;

    public fzb(int i, k0c k0cVar, Context context) {
        super(context);
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z = l21.a;
        this.I = false;
        this.a = k0cVar;
        this.s = (byte) 21;
        TextView textView = new TextView(context);
        this.b = textView;
        vu8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (wi6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 16);
        r1c.X(textView, p0c.A6, k0cVar);
        if (wi6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        addView(textView, n6f.d(-1, -1.0f, i3 | 48, 21.0f, 0.0f, 21.0f, 0.0f));
        jo joVar = new jo(context, true, true, !wi6.a0);
        this.c = joVar;
        joVar.b(0.55f, 320L, a73.h);
        joVar.setTextSize(bm.M(16.0f));
        if (wi6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        joVar.setGravity(i4 | 16);
        r1c.U(joVar, p0c.C6, k0cVar);
        if (wi6.a0) {
            i5 = 3;
        } else {
            i5 = 5;
        }
        addView(joVar, n6f.d(-2, -1.0f, i5 | 48, 17.0f, 0.0f, 17.0f, 0.0f));
        ?? imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i7 = p0c.g6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        r1c.s(imageView, i7, k0cVar, mode);
        imageView.setVisibility(8);
        if (wi6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        addView((View) imageView, n6f.d(-2, -2.0f, i6 | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setVisibility(4);
        r1c.s(imageView2, i7, k0cVar, mode);
        addView(imageView2, n6f.d(-2, -2.0f, (wi6.a0 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
    }

    public final void a(ArrayList arrayList, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        setEnabled(z);
        ImageView imageView = this.f;
        jo joVar = this.c;
        float f5 = 0.5f;
        TextView textView = this.b;
        if (arrayList != null) {
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.5f;
            }
            arrayList.add(ObjectAnimator.ofFloat(textView, "alpha", f3));
            if (joVar.getVisibility() == 0) {
                if (z) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.5f;
                }
                arrayList.add(ObjectAnimator.ofFloat(joVar, "alpha", f4));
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
        if (joVar.getVisibility() == 0) {
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.5f;
            }
            joVar.setAlpha(f2);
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
        jo joVar = this.c;
        if (charSequence2 != null) {
            joVar.c(charSequence2, z, true);
            joVar.setVisibility(0);
        } else {
            joVar.setVisibility(4);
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
        if (wi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        TextView textView = this.b;
        textView.setGravity(i | 16);
        removeView(textView);
        if (wi6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        float f = this.s;
        addView(textView, n6f.d(-1, -1.0f, i2 | 48, f, 0.0f, f, 0.0f));
        if (wi6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        jo joVar = this.c;
        joVar.setGravity(i3 | 16);
        removeView(joVar);
        if (wi6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        addView(joVar, n6f.d(-2, -1.0f, i4 | 48, f, 0.0f, f, 0.0f));
        View view = this.d;
        removeView(view);
        if (wi6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        addView(view, n6f.d(-2, -2.0f, i5 | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        View view2 = this.f;
        removeView(view2);
        if (!wi6.a0) {
            i6 = 5;
        }
        addView(view2, n6f.d(-2, -2.0f, i6 | 16, f, 0.0f, f, 0.0f));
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
                paint.setColor(p0c.u0(p0c.I5, this.a));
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
            RectF rectF = bm.P;
            int measuredWidth = getMeasuredWidth();
            float f8 = this.s;
            rectF.set((measuredWidth - bm.M(f8)) - bm.M(this.E), measuredHeight - bm.M(3.0f), getMeasuredWidth() - bm.M(f8), bm.M(3.0f) + measuredHeight);
            if (wi6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, bm.M(3.0f), bm.M(3.0f), this.H);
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
            int M = bm.M(f2);
            if (!wi6.a0) {
                f3 = M;
            }
            float f9 = f3;
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth2 = getMeasuredWidth();
            if (wi6.a0) {
                i = M;
            }
            canvas.drawLine(f9, measuredHeight2, measuredWidth2 - i, getMeasuredHeight() - 1, p0c.h0);
        }
    }

    public TextView getTextView() {
        return this.b;
    }

    public mf0 getValueBackupImageView() {
        int i;
        if (this.e == null) {
            mf0 mf0Var = new mf0(getContext());
            this.e = mf0Var;
            if (wi6.a0) {
                i = 3;
            } else {
                i = 5;
            }
            float f = this.s - 4;
            addView(mf0Var, n6f.d(24, 24.0f, i | 16, f, 0.0f, f, 0.0f));
        }
        return this.e;
    }

    public ImageView getValueImageView() {
        return this.f;
    }

    public jo getValueTextView() {
        return this.c;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        mf0 mf0Var = this.e;
        if (mf0Var != null && mf0Var.getImageReceiver() != null && (this.e.getImageReceiver().s() instanceof qm)) {
            ((qm) this.e.getImageReceiver().s()).o(this);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.b.getText());
        jo joVar = this.c;
        if (joVar != null && joVar.getVisibility() == 0) {
            str = "\n" + ((Object) joVar.getText());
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
        setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(50.0f) + (this.h ? 1 : 0));
        int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - bm.M(34.0f);
        if (this.I) {
            i3 = measuredWidth;
        } else {
            i3 = measuredWidth / 2;
        }
        ImageView imageView = this.f;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
        }
        fd9 fd9Var = this.d;
        if (fd9Var.getVisibility() == 0) {
            fd9Var.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), Integer.MIN_VALUE));
            if (this.I) {
                i3 = vu8.C(8.0f, fd9Var.getMeasuredWidth(), i3);
            }
        }
        mf0 mf0Var = this.e;
        if (mf0Var != null) {
            mf0Var.measure(View.MeasureSpec.makeMeasureSpec(mf0Var.getLayoutParams().height, 1073741824), View.MeasureSpec.makeMeasureSpec(this.e.getLayoutParams().width, 1073741824));
            if (this.I) {
                i3 = vu8.C(8.0f, this.e.getMeasuredWidth(), i3);
            }
        }
        jo joVar = this.c;
        if (joVar.getVisibility() == 0) {
            joVar.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
            if (this.I) {
                measuredWidth = vu8.C(8.0f, joVar.getMeasuredWidth(), i3);
            } else {
                measuredWidth = (measuredWidth - joVar.getMeasuredWidth()) - bm.M(8.0f);
            }
            if (imageView.getVisibility() == 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                boolean z = wi6.a0;
                int i4 = this.s + 4;
                if (z) {
                    marginLayoutParams.leftMargin = joVar.getMeasuredWidth() + bm.M(i4);
                } else {
                    marginLayoutParams.rightMargin = joVar.getMeasuredWidth() + bm.M(i4);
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
        jo joVar = this.c;
        if (joVar.getVisibility() == 0) {
            if (!z && this.n) {
                f2 = 0.5f;
            } else {
                f2 = 1.0f;
            }
            joVar.setAlpha(f2);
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
        fd9 fd9Var = this.d;
        if (i == 0) {
            fd9Var.setVisibility(8);
            boolean z = wi6.a0;
            float f = this.s;
            if (z) {
                marginLayoutParams.rightMargin = bm.M(f);
                return;
            } else {
                marginLayoutParams.leftMargin = bm.M(f);
                return;
            }
        }
        fd9Var.setImageResource(i);
        r1c.s(fd9Var, p0c.g6, this.a, PorterDuff.Mode.MULTIPLY);
        fd9Var.setBackground(null);
        fd9Var.setVisibility(0);
        if (wi6.a0) {
            marginLayoutParams.rightMargin = bm.M(58.0f);
        } else {
            marginLayoutParams.leftMargin = bm.M(58.0f);
        }
    }

    public void setTextColor(int i) {
        TextView textView = this.b;
        r1c.q(textView);
        textView.setTextColor(i);
    }

    public void setTextValueColor(int i) {
        jo joVar = this.c;
        r1c.q(joVar);
        joVar.setTextColor(i);
    }

    public fzb(Context context) {
        this(0, null, context);
    }

    public fzb(Context context, k0c k0cVar) {
        this(0, k0cVar, context);
    }
}
