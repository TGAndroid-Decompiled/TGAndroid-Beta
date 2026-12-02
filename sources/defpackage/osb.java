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
public final class osb extends FrameLayout {
    public byte E;
    public boolean F;
    public int G;
    public Paint H;
    public boolean I;
    public final stb a;
    public final TextView b;
    public final un c;
    public final o79 d;
    public af0 e;
    public final ImageView f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final byte s;
    public boolean w;
    public float x;
    public float y;

    public osb(int i, stb stbVar, Context context) {
        super(context);
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z = d21.a;
        this.I = false;
        this.a = stbVar;
        this.s = (byte) 21;
        TextView textView = new TextView(context);
        this.b = textView;
        op8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (pf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 16);
        vub.X(textView, xtb.G6, stbVar);
        if (pf6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        addView(textView, tye.d(-1, -1.0f, i3 | 48, 21.0f, 0.0f, 21.0f, 0.0f));
        un unVar = new un(context, true, true, !pf6.a0);
        this.c = unVar;
        unVar.b(0.55f, 320L, j63.h);
        unVar.setTextSize(ol.M(16.0f));
        if (pf6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        unVar.setGravity(i4 | 16);
        vub.U(unVar, xtb.I6, stbVar);
        if (pf6.a0) {
            i5 = 3;
        } else {
            i5 = 5;
        }
        addView(unVar, tye.d(-2, -1.0f, i5 | 48, 17.0f, 0.0f, 17.0f, 0.0f));
        ?? imageView = new ImageView(context);
        this.d = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i7 = xtb.m6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        vub.s(imageView, i7, stbVar, mode);
        imageView.setVisibility(8);
        if (pf6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        addView((View) imageView, tye.d(-2, -2.0f, i6 | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setVisibility(4);
        vub.s(imageView2, i7, stbVar, mode);
        addView(imageView2, tye.d(-2, -2.0f, (pf6.a0 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
    }

    public final void a(ArrayList arrayList, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        setEnabled(z);
        ImageView imageView = this.f;
        un unVar = this.c;
        float f5 = 0.5f;
        TextView textView = this.b;
        if (arrayList != null) {
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.5f;
            }
            arrayList.add(ObjectAnimator.ofFloat(textView, "alpha", f3));
            if (unVar.getVisibility() == 0) {
                if (z) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.5f;
                }
                arrayList.add(ObjectAnimator.ofFloat(unVar, "alpha", f4));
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
        if (unVar.getVisibility() == 0) {
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.5f;
            }
            unVar.setAlpha(f2);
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
        un unVar = this.c;
        if (charSequence2 != null) {
            unVar.c(charSequence2, z, true);
            unVar.setVisibility(0);
        } else {
            unVar.setVisibility(4);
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
        if (pf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        TextView textView = this.b;
        textView.setGravity(i | 16);
        removeView(textView);
        if (pf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        float f = this.s;
        addView(textView, tye.d(-1, -1.0f, i2 | 48, f, 0.0f, f, 0.0f));
        if (pf6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        un unVar = this.c;
        unVar.setGravity(i3 | 16);
        removeView(unVar);
        if (pf6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        addView(unVar, tye.d(-2, -1.0f, i4 | 48, f, 0.0f, f, 0.0f));
        View view = this.d;
        removeView(view);
        if (pf6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        addView(view, tye.d(-2, -2.0f, i5 | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        View view2 = this.f;
        removeView(view2);
        if (!pf6.a0) {
            i6 = 5;
        }
        addView(view2, tye.d(-2, -2.0f, i6 | 16, f, 0.0f, f, 0.0f));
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
                paint.setColor(xtb.v0(xtb.O5, this.a));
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
            RectF rectF = ol.P;
            int measuredWidth = getMeasuredWidth();
            float f8 = this.s;
            rectF.set((measuredWidth - ol.M(f8)) - ol.M(this.E), measuredHeight - ol.M(3.0f), getMeasuredWidth() - ol.M(f8), ol.M(3.0f) + measuredHeight);
            if (pf6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, ol.M(3.0f), ol.M(3.0f), this.H);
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
            int M = ol.M(f2);
            if (!pf6.a0) {
                f3 = M;
            }
            float f9 = f3;
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth2 = getMeasuredWidth();
            if (pf6.a0) {
                i = M;
            }
            canvas.drawLine(f9, measuredHeight2, measuredWidth2 - i, getMeasuredHeight() - 1, xtb.j0);
        }
    }

    public TextView getTextView() {
        return this.b;
    }

    public af0 getValueBackupImageView() {
        int i;
        if (this.e == null) {
            af0 af0Var = new af0(getContext());
            this.e = af0Var;
            if (pf6.a0) {
                i = 3;
            } else {
                i = 5;
            }
            float f = this.s - 4;
            addView(af0Var, tye.d(24, 24.0f, i | 16, f, 0.0f, f, 0.0f));
        }
        return this.e;
    }

    public ImageView getValueImageView() {
        return this.f;
    }

    public un getValueTextView() {
        return this.c;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        af0 af0Var = this.e;
        if (af0Var != null && af0Var.getImageReceiver() != null && (this.e.getImageReceiver().t() instanceof dm)) {
            ((dm) this.e.getImageReceiver().t()).o(this);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.b.getText());
        un unVar = this.c;
        if (unVar != null && unVar.getVisibility() == 0) {
            str = "\n" + ((Object) unVar.getText());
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
        setMeasuredDimension(View.MeasureSpec.getSize(i), ol.M(50.0f) + (this.h ? 1 : 0));
        int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - ol.M(34.0f);
        if (this.I) {
            i3 = measuredWidth;
        } else {
            i3 = measuredWidth / 2;
        }
        ImageView imageView = this.f;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
        }
        o79 o79Var = this.d;
        if (o79Var.getVisibility() == 0) {
            o79Var.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), Integer.MIN_VALUE));
            if (this.I) {
                i3 = op8.B(8.0f, o79Var.getMeasuredWidth(), i3);
            }
        }
        af0 af0Var = this.e;
        if (af0Var != null) {
            af0Var.measure(View.MeasureSpec.makeMeasureSpec(af0Var.getLayoutParams().height, 1073741824), View.MeasureSpec.makeMeasureSpec(this.e.getLayoutParams().width, 1073741824));
            if (this.I) {
                i3 = op8.B(8.0f, this.e.getMeasuredWidth(), i3);
            }
        }
        un unVar = this.c;
        if (unVar.getVisibility() == 0) {
            unVar.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
            if (this.I) {
                measuredWidth = op8.B(8.0f, unVar.getMeasuredWidth(), i3);
            } else {
                measuredWidth = (measuredWidth - unVar.getMeasuredWidth()) - ol.M(8.0f);
            }
            if (imageView.getVisibility() == 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                boolean z = pf6.a0;
                int i4 = this.s + 4;
                if (z) {
                    marginLayoutParams.leftMargin = unVar.getMeasuredWidth() + ol.M(i4);
                } else {
                    marginLayoutParams.rightMargin = unVar.getMeasuredWidth() + ol.M(i4);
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
        un unVar = this.c;
        if (unVar.getVisibility() == 0) {
            if (!z && this.n) {
                f2 = 0.5f;
            } else {
                f2 = 1.0f;
            }
            unVar.setAlpha(f2);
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
        o79 o79Var = this.d;
        if (i == 0) {
            o79Var.setVisibility(8);
            boolean z = pf6.a0;
            float f = this.s;
            if (z) {
                marginLayoutParams.rightMargin = ol.M(f);
                return;
            } else {
                marginLayoutParams.leftMargin = ol.M(f);
                return;
            }
        }
        o79Var.setImageResource(i);
        vub.s(o79Var, xtb.m6, this.a, PorterDuff.Mode.MULTIPLY);
        o79Var.setBackground(null);
        o79Var.setVisibility(0);
        if (pf6.a0) {
            marginLayoutParams.rightMargin = ol.M(58.0f);
        } else {
            marginLayoutParams.leftMargin = ol.M(58.0f);
        }
    }

    public void setTextColor(int i) {
        TextView textView = this.b;
        vub.q(textView);
        textView.setTextColor(i);
    }

    public void setTextValueColor(int i) {
        un unVar = this.c;
        vub.q(unVar);
        unVar.setTextColor(i);
    }

    public osb(Context context) {
        this(0, null, context);
    }

    public osb(Context context, stb stbVar) {
        this(0, stbVar, context);
    }
}
