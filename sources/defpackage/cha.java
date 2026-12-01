package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
public final class cha extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final ImageView c;
    public boolean d;
    public byte e;

    public cha(Context context) {
        super(context);
        int i;
        int i2;
        float f;
        float f2;
        int i3;
        int i4;
        float f3;
        float f4;
        int i5;
        TextView textView = new TextView(context);
        this.a = textView;
        cub.X(textView, etb.G6, null);
        textView.setTextSize(1, 16.0f);
        if (ue6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        boolean z = ue6.a0;
        if (z) {
            f = 16.0f;
            i2 = 5;
        } else {
            i2 = 3;
            f = 71.0f;
        }
        if (z) {
            f2 = 71.0f;
        } else {
            f2 = 16.0f;
        }
        addView(textView, vxe.d(-2, -2.0f, i2, f, 10.0f, f2, 0.0f));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        cub.X(textView2, etb.z6, null);
        zo8.w(textView2, 1, 13.0f, 1, 1);
        textView2.setSingleLine(true);
        if (ue6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView2.setGravity(i3);
        boolean z2 = ue6.a0;
        if (z2) {
            f3 = 16.0f;
            i4 = 5;
        } else {
            i4 = 3;
            f3 = 71.0f;
        }
        if (z2) {
            f4 = 71.0f;
        } else {
            f4 = 16.0f;
        }
        addView(textView2, vxe.d(-2, -2.0f, i4, f3, 33.0f, f4, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        cub.s(imageView, etb.m6, null, PorterDuff.Mode.MULTIPLY);
        if (ue6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        addView(imageView, vxe.d(48, 48.0f, i5, 10.0f, 8.0f, 10.0f, 0.0f));
    }

    public final void a(CharSequence charSequence, String[] strArr, boolean z, boolean z2) {
        TextView textView = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
        TextView textView2 = this.b;
        if (z) {
            textView2.setText(charSequence);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i = 0; i < strArr.length; i++) {
                if (i != 0) {
                    spannableStringBuilder.append((CharSequence) " > ");
                    Drawable mutate = getContext().getResources().getDrawable(2131232717).mutate();
                    mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
                    cub.x(this, mutate, etb.G6, null, PorterDuff.Mode.MULTIPLY);
                    spannableStringBuilder.setSpan(new bha(mutate), spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 33);
                }
                spannableStringBuilder.append((CharSequence) strArr[i]);
            }
            textView.setText(spannableStringBuilder);
            textView2.setVisibility(0);
            layoutParams.topMargin = gl.M(10.0f);
        } else {
            textView.setText(charSequence);
            if (strArr != null) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                for (int i2 = 0; i2 < strArr.length; i2++) {
                    if (i2 != 0) {
                        spannableStringBuilder2.append((CharSequence) " > ");
                        Drawable mutate2 = getContext().getResources().getDrawable(2131232717).mutate();
                        mutate2.setBounds(0, 0, mutate2.getIntrinsicWidth(), mutate2.getIntrinsicHeight());
                        cub.x(this, mutate2, etb.z6, null, PorterDuff.Mode.MULTIPLY);
                        spannableStringBuilder2.setSpan(new bha(mutate2), spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 33);
                    }
                    spannableStringBuilder2.append((CharSequence) strArr[i2]);
                }
                textView2.setText(spannableStringBuilder2);
                textView2.setVisibility(0);
                layoutParams.topMargin = gl.M(10.0f);
            } else {
                layoutParams.topMargin = gl.M(21.0f);
                textView2.setVisibility(8);
            }
        }
        int M = gl.M(16.0f);
        layoutParams.rightMargin = M;
        layoutParams.leftMargin = M;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) textView2.getLayoutParams();
        int M2 = gl.M(16.0f);
        layoutParams2.rightMargin = M2;
        layoutParams2.leftMargin = M2;
        this.c.setVisibility(8);
        this.d = z2;
        setWillNotDraw(!z2);
        this.e = (byte) 16;
    }

    public final void b(CharSequence charSequence, String[] strArr, int i, boolean z) {
        float f;
        float f2;
        float f3;
        TextView textView = this.a;
        textView.setText(charSequence);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
        float f4 = 71.0f;
        if (ue6.a0) {
            f = 16.0f;
        } else {
            f = 71.0f;
        }
        layoutParams.leftMargin = gl.M(f);
        if (ue6.a0) {
            f2 = 71.0f;
        } else {
            f2 = 16.0f;
        }
        layoutParams.rightMargin = gl.M(f2);
        TextView textView2 = this.b;
        if (strArr != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (i2 != 0) {
                    spannableStringBuilder.append((CharSequence) " > ");
                    Drawable mutate = getContext().getResources().getDrawable(2131232717).mutate();
                    mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
                    cub.x(this, mutate, etb.z6, null, PorterDuff.Mode.MULTIPLY);
                    spannableStringBuilder.setSpan(new bha(mutate), spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 33);
                }
                spannableStringBuilder.append((CharSequence) strArr[i2]);
            }
            textView2.setText(spannableStringBuilder);
            textView2.setVisibility(0);
            layoutParams.topMargin = gl.M(10.0f);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) textView2.getLayoutParams();
            if (ue6.a0) {
                f3 = 16.0f;
            } else {
                f3 = 71.0f;
            }
            layoutParams2.leftMargin = gl.M(f3);
            if (!ue6.a0) {
                f4 = 16.0f;
            }
            layoutParams2.rightMargin = gl.M(f4);
        } else {
            layoutParams.topMargin = gl.M(21.0f);
            textView2.setVisibility(8);
        }
        ImageView imageView = this.c;
        if (i != 0) {
            imageView.setImageResource(i);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        this.e = (byte) 69;
        this.d = z;
        setWillNotDraw(!z);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.d) {
            if (ue6.a0) {
                M = 0.0f;
            } else {
                M = gl.M(this.e);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ue6.a0) {
                i = gl.M(this.e);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, etb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(64.0f) + (this.d ? 1 : 0), 1073741824));
    }
}
