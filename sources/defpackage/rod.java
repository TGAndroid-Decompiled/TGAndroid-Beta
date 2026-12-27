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
public class rod extends FrameLayout implements hrd {
    public final x8b a;
    public final qod b;
    public final qod c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final krd n;

    public rod(int i, krd krdVar, Context context, boolean z, boolean z2) {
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
        this.n = krdVar;
        if (!z && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.h = z3;
        x8b x8bVar = new x8b(krdVar, context, true);
        this.a = x8bVar;
        x8bVar.setOnLinkLongPressListener(new oj6(this) {
            public final rod b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                rod rodVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                rodVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(rodVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                rodVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(rodVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                rodVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(rodVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        x8bVar.setTextSize(1, 16.0f);
        if (qo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        x8bVar.setGravity(i2);
        if (z) {
            setMinimumHeight(an.M(60.0f));
        } else {
            x8bVar.setLines(1);
            x8bVar.setMaxLines(1);
            x8bVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        x8bVar.setEllipsize(truncateAt);
        x8bVar.setImportantForAccessibility(2);
        x8bVar.setPadding(an.M(6.0f), an.M(2.0f), an.M(6.0f), an.M(5.0f));
        if (qo6.a0) {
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
        addView(x8bVar, tzg.d(-2, -2.0f, i3, f2, 6.0f, f2, f));
        qod qodVar = new qod(this, context, krdVar, (byte) 0);
        this.b = qodVar;
        qodVar.setOnLinkLongPressListener(new oj6(this) {
            public final rod b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                rod rodVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                rodVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(rodVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                rodVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(rodVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                rodVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(rodVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        if (z2) {
            setMinimumHeight(an.M(60.0f));
        } else {
            qodVar.setLines(1);
            qodVar.setSingleLine(true);
        }
        qodVar.setTextSize(1, 13.0f);
        if (qo6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        qodVar.setGravity(i4);
        qodVar.setImportantForAccessibility(2);
        qodVar.setEllipsize(truncateAt);
        qodVar.setPadding(0, an.M(1.0f), 0, an.M(6.0f));
        boolean z4 = qo6.a0;
        if (z) {
            if (z4) {
                i9 = 5;
            } else {
                i9 = 3;
            }
            int i10 = i9 | 80;
            float f3 = i;
            addView(qodVar, tzg.d(-1, -2.0f, i10, f3, 32.0f, f3, 4.0f));
        } else {
            if (z4) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            float f4 = i;
            addView(qodVar, tzg.d(-1, -2.0f, i5, f4, 32.0f, f4, 4.0f));
        }
        qod qodVar2 = new qod(this, context, krdVar, (byte) 1);
        this.c = qodVar2;
        qodVar2.setOnLinkLongPressListener(new oj6(this) {
            public final rod b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                rod rodVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                rodVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(rodVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                rodVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(rodVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                rodVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(rodVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        this.h = z3;
        if (z3) {
            setMinimumHeight(an.M(60.0f));
        } else {
            qodVar2.setLines(1);
            qodVar2.setSingleLine(true);
        }
        qodVar2.setTextSize(1, 13.0f);
        if (qo6.a0) {
            i6 = 3;
        } else {
            i6 = 5;
        }
        qodVar2.setGravity(i6);
        qodVar2.setImportantForAccessibility(2);
        qodVar2.setEllipsize(truncateAt);
        qodVar2.setPadding(0, an.M(1.0f), 0, an.M(6.0f));
        boolean z5 = qo6.a0;
        if (z) {
            if (z5) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            float f5 = i;
            addView(qodVar2, tzg.d(-1, -2.0f, i8 | 80, f5, 32.0f, f5, 4.0f));
        } else {
            if (z5) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            float f6 = i;
            addView(qodVar2, tzg.d(-1, -2.0f, i7, f6, 32.0f, f6, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, tzg.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        int M;
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
        if (!qo6.a0 && drawable != null) {
            M = an.M(58.0f);
        } else {
            M = an.M(23.0f);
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
            int M2 = an.M(48.0f);
            int i2 = ord.c6;
            krd krdVar = this.n;
            e4a g0 = ord.g0(M2, 0, ord.u0(i2, krdVar));
            msd M3 = qsd.M(i2);
            imageView.setBackground(g0);
            qsd.j(imageView, g0, null, M3, krdVar);
            imageView.setImportantForAccessibility(1);
        }
        int M4 = an.M(23.0f);
        if (drawable != null) {
            i = an.M(48.0f);
        }
        int i3 = M4 + i;
        boolean z2 = qo6.a0;
        x8b x8bVar = this.a;
        if (z2) {
            ((ViewGroup.MarginLayoutParams) x8bVar.getLayoutParams()).leftMargin = i3;
        } else {
            ((ViewGroup.MarginLayoutParams) x8bVar.getLayoutParams()).rightMargin = i3;
        }
        x8bVar.requestLayout();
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
        qod qodVar = this.c;
        qodVar.setVisibility(0);
        qodVar.setText(str2);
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
            krd krdVar = this.n;
            if (krdVar != null) {
                paint = krdVar.c("paintDivider");
            } else {
                paint = ord.h0;
            }
            if (paint == null) {
                paint = ord.h0;
            }
            Paint paint2 = paint;
            if (qo6.a0) {
                M = 0.0f;
            } else {
                M = an.M(20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (qo6.a0) {
                i = an.M(20.0f);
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
            i2 = View.MeasureSpec.makeMeasureSpec(an.M(60.0f) + (this.e ? 1 : 0), 1073741824);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        qod qodVar = this.b;
        ClickableSpan b = qodVar.b(((int) motionEvent.getX()) - qodVar.getLeft(), ((int) motionEvent.getY()) - qodVar.getTop());
        boolean z2 = false;
        if (b != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            x8b x8bVar = this.a;
            if (x8bVar.a(((int) motionEvent.getX()) - x8bVar.getLeft(), ((int) motionEvent.getY()) - x8bVar.getTop()) != null) {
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
        int i = ord.Rc;
        krd krdVar = this.n;
        int a = a(ord.u0(i, krdVar));
        x8b x8bVar = this.a;
        x8bVar.setLinkTextColor(a);
        x8bVar.setTextColor(ord.u0(ord.A6, krdVar));
        x8bVar.invalidate();
        int a2 = a(ord.u0(i, krdVar));
        qod qodVar = this.b;
        qodVar.setLinkTextColor(a2);
        int i2 = ord.t6;
        qodVar.setTextColor(ord.u0(i2, krdVar));
        this.c.setTextColor(ord.u0(i2, krdVar));
        qodVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public rod(krd krdVar, Context context, boolean z) {
        this(23, krdVar, context, z, false);
    }
}
