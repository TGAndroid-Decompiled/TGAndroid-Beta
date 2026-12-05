package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public class nsb extends FrameLayout implements evb {
    public final ywa a;
    public final msb b;
    public final msb c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final hvb n;

    public nsb(int i, hvb hvbVar, Context context, boolean z, boolean z2) {
        super(context);
        boolean z3;
        int i2;
        int i3;
        float f;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        this.n = hvbVar;
        if (!z && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.h = z3;
        ywa ywaVar = new ywa(hvbVar, context, true);
        this.a = ywaVar;
        ywaVar.setOnLinkLongPressListener(new xa6(this) {
            public final nsb b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                nsb nsbVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                nsbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(nsbVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                nsbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(nsbVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                nsbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(nsbVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        ywaVar.setTextSize(1, 16.0f);
        if (ag6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        ywaVar.setGravity(i2);
        if (z) {
            setMinimumHeight(pl.M(60.0f));
        } else {
            ywaVar.setLines(1);
            ywaVar.setMaxLines(1);
            ywaVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        ywaVar.setEllipsize(truncateAt);
        ywaVar.setImportantForAccessibility(2);
        ywaVar.setPadding(pl.M(6.0f), pl.M(2.0f), pl.M(6.0f), pl.M(5.0f));
        if (ag6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        float f2 = i - 6;
        if (z) {
            f = 27.0f;
        } else {
            f = 0.0f;
        }
        addView(ywaVar, j0f.d(-2, -2.0f, i3, f2, 6.0f, f2, f));
        msb msbVar = new msb(this, context, hvbVar, (byte) 0);
        this.b = msbVar;
        msbVar.setOnLinkLongPressListener(new xa6(this) {
            public final nsb b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                nsb nsbVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                nsbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(nsbVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                nsbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(nsbVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                nsbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(nsbVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        if (z2) {
            setMinimumHeight(pl.M(60.0f));
        } else {
            msbVar.setLines(1);
            msbVar.setSingleLine(true);
        }
        msbVar.setTextSize(1, 13.0f);
        if (ag6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        msbVar.setGravity(i4);
        msbVar.setImportantForAccessibility(2);
        msbVar.setEllipsize(truncateAt);
        msbVar.setPadding(0, pl.M(1.0f), 0, pl.M(6.0f));
        boolean z4 = ag6.a0;
        if (z) {
            if (z4) {
                i9 = 5;
            } else {
                i9 = 3;
            }
            int i10 = i9 | 80;
            float f3 = i;
            addView(msbVar, j0f.d(-1, -2.0f, i10, f3, 32.0f, f3, 4.0f));
        } else {
            if (z4) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            float f4 = i;
            addView(msbVar, j0f.d(-1, -2.0f, i5, f4, 32.0f, f4, 4.0f));
        }
        msb msbVar2 = new msb(this, context, hvbVar, (byte) 1);
        this.c = msbVar2;
        msbVar2.setOnLinkLongPressListener(new xa6(this) {
            public final nsb b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                nsb nsbVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                nsbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(nsbVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                nsbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(nsbVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                nsbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(nsbVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        this.h = z3;
        if (z3) {
            setMinimumHeight(pl.M(60.0f));
        } else {
            msbVar2.setLines(1);
            msbVar2.setSingleLine(true);
        }
        msbVar2.setTextSize(1, 13.0f);
        if (ag6.a0) {
            i6 = 3;
        } else {
            i6 = 5;
        }
        msbVar2.setGravity(i6);
        msbVar2.setImportantForAccessibility(2);
        msbVar2.setEllipsize(truncateAt);
        msbVar2.setPadding(0, pl.M(1.0f), 0, pl.M(6.0f));
        boolean z5 = ag6.a0;
        if (z) {
            if (z5) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            float f5 = i;
            addView(msbVar2, j0f.d(-1, -2.0f, i8 | 80, f5, 32.0f, f5, 4.0f));
        } else {
            if (z5) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            float f6 = i;
            addView(msbVar2, j0f.d(-1, -2.0f, i7, f6, 32.0f, f6, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, j0f.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        int M;
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
        if (!ag6.a0 && drawable != null) {
            M = pl.M(58.0f);
        } else {
            M = pl.M(23.0f);
        }
        marginLayoutParams.rightMargin = M;
        ImageView imageView = this.d;
        imageView.setImageDrawable(drawable);
        int i = 0;
        if (drawable != null) {
            z = true;
        } else {
            z = false;
        }
        imageView.setFocusable(z);
        imageView.setContentDescription(str);
        if (drawable == null) {
            imageView.setBackground(null);
            imageView.setImportantForAccessibility(2);
        } else {
            int M2 = pl.M(48.0f);
            int i2 = lvb.i6;
            hvb hvbVar = this.n;
            fg0 h0 = lvb.h0(M2, 0, lvb.v0(i2, hvbVar));
            fwb M3 = jwb.M(i2);
            imageView.setBackground(h0);
            jwb.j(imageView, h0, null, M3, hvbVar);
            imageView.setImportantForAccessibility(1);
        }
        int M4 = pl.M(23.0f);
        if (drawable != null) {
            i = pl.M(48.0f);
        }
        int i3 = M4 + i;
        boolean z2 = ag6.a0;
        ywa ywaVar = this.a;
        if (z2) {
            ((ViewGroup.MarginLayoutParams) ywaVar.getLayoutParams()).leftMargin = i3;
        } else {
            ((ViewGroup.MarginLayoutParams) ywaVar.getLayoutParams()).rightMargin = i3;
        }
        ywaVar.requestLayout();
    }

    public final void c(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        this.a.setText(charSequence);
        this.b.setText(charSequence2);
        this.c.setVisibility(8);
        this.e = z;
        setWillNotDraw(!z);
    }

    public final void d(CharSequence charSequence, String str, String str2) {
        this.a.setText(charSequence);
        this.b.setText(str);
        msb msbVar = this.c;
        msbVar.setVisibility(0);
        msbVar.setText(str2);
        this.e = false;
        setWillNotDraw(true);
    }

    public ImageView getImageView() {
        return this.d;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Paint paint;
        float M;
        int i;
        if (this.e) {
            hvb hvbVar = this.n;
            if (hvbVar != null) {
                paint = hvbVar.e("paintDivider");
            } else {
                paint = lvb.j0;
            }
            if (paint == null) {
                paint = lvb.j0;
            }
            Paint paint2 = paint;
            if (ag6.a0) {
                M = 0.0f;
            } else {
                M = pl.M(20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ag6.a0) {
                i = pl.M(20.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, paint2);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        CharSequence text = this.a.getText();
        CharSequence text2 = this.b.getText();
        if (!TextUtils.isEmpty(text) && !TextUtils.isEmpty(text2)) {
            StringBuilder sb = new StringBuilder();
            if (this.f) {
                charSequence = text2;
            } else {
                charSequence = text;
            }
            sb.append((Object) charSequence);
            sb.append(": ");
            if (!this.f) {
                text = text2;
            }
            sb.append((Object) text);
            accessibilityNodeInfo.setText(sb.toString());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        if (!this.h) {
            i2 = View.MeasureSpec.makeMeasureSpec(pl.M(60.0f) + (this.e ? 1 : 0), 1073741824);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        msb msbVar = this.b;
        ClickableSpan b = msbVar.b(((int) motionEvent.getX()) - msbVar.getLeft(), ((int) motionEvent.getY()) - msbVar.getTop());
        boolean z2 = false;
        if (b != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            ywa ywaVar = this.a;
            if (ywaVar.a(((int) motionEvent.getX()) - ywaVar.getLeft(), ((int) motionEvent.getY()) - ywaVar.getTop()) != null) {
                z2 = true;
            }
            z = z2;
        }
        if (z) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setContentDescriptionValueFirst(boolean z) {
        this.f = z;
    }

    public void setImage(Drawable drawable) {
        b(drawable, null);
    }

    public void setImageClickListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.d;
        imageView.setOnClickListener(onClickListener);
        if (onClickListener == null) {
            imageView.setClickable(false);
        }
    }

    @Override
    public final void updateColors() {
        int i = lvb.Xc;
        hvb hvbVar = this.n;
        int a = a(lvb.v0(i, hvbVar));
        ywa ywaVar = this.a;
        ywaVar.setLinkTextColor(a);
        ywaVar.setTextColor(lvb.v0(lvb.G6, hvbVar));
        ywaVar.invalidate();
        int a2 = a(lvb.v0(i, hvbVar));
        msb msbVar = this.b;
        msbVar.setLinkTextColor(a2);
        int i2 = lvb.z6;
        msbVar.setTextColor(lvb.v0(i2, hvbVar));
        this.c.setTextColor(lvb.v0(i2, hvbVar));
        msbVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public nsb(hvb hvbVar, Context context, boolean z) {
        this(23, hvbVar, context, z, false);
    }
}
