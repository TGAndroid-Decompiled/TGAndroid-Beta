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
public class qxb extends FrameLayout implements h0c {
    public final j1b a;
    public final pxb b;
    public final pxb c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final k0c n;

    public qxb(int i, k0c k0cVar, Context context, boolean z, boolean z2) {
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
        this.n = k0cVar;
        if (!z && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.h = z3;
        j1b j1bVar = new j1b(k0cVar, context, true);
        this.a = j1bVar;
        j1bVar.setOnLinkLongPressListener(new td6(this) {
            public final qxb b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                qxb qxbVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                qxbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(qxbVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                qxbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(qxbVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                qxbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(qxbVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        j1bVar.setTextSize(1, 16.0f);
        if (wi6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        j1bVar.setGravity(i2);
        if (z) {
            setMinimumHeight(bm.M(60.0f));
        } else {
            j1bVar.setLines(1);
            j1bVar.setMaxLines(1);
            j1bVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        j1bVar.setEllipsize(truncateAt);
        j1bVar.setImportantForAccessibility(2);
        j1bVar.setPadding(bm.M(6.0f), bm.M(2.0f), bm.M(6.0f), bm.M(5.0f));
        if (wi6.a0) {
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
        addView(j1bVar, n6f.d(-2, -2.0f, i3, f2, 6.0f, f2, f));
        pxb pxbVar = new pxb(this, context, k0cVar, (byte) 0);
        this.b = pxbVar;
        pxbVar.setOnLinkLongPressListener(new td6(this) {
            public final qxb b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                qxb qxbVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                qxbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(qxbVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                qxbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(qxbVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                qxbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(qxbVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        if (z2) {
            setMinimumHeight(bm.M(60.0f));
        } else {
            pxbVar.setLines(1);
            pxbVar.setSingleLine(true);
        }
        pxbVar.setTextSize(1, 13.0f);
        if (wi6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        pxbVar.setGravity(i4);
        pxbVar.setImportantForAccessibility(2);
        pxbVar.setEllipsize(truncateAt);
        pxbVar.setPadding(0, bm.M(1.0f), 0, bm.M(6.0f));
        boolean z4 = wi6.a0;
        if (z) {
            if (z4) {
                i9 = 5;
            } else {
                i9 = 3;
            }
            int i10 = i9 | 80;
            float f3 = i;
            addView(pxbVar, n6f.d(-1, -2.0f, i10, f3, 32.0f, f3, 4.0f));
        } else {
            if (z4) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            float f4 = i;
            addView(pxbVar, n6f.d(-1, -2.0f, i5, f4, 32.0f, f4, 4.0f));
        }
        pxb pxbVar2 = new pxb(this, context, k0cVar, (byte) 1);
        this.c = pxbVar2;
        pxbVar2.setOnLinkLongPressListener(new td6(this) {
            public final qxb b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                qxb qxbVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                qxbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(qxbVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                qxbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(qxbVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                qxbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(qxbVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        this.h = z3;
        if (z3) {
            setMinimumHeight(bm.M(60.0f));
        } else {
            pxbVar2.setLines(1);
            pxbVar2.setSingleLine(true);
        }
        pxbVar2.setTextSize(1, 13.0f);
        if (wi6.a0) {
            i6 = 3;
        } else {
            i6 = 5;
        }
        pxbVar2.setGravity(i6);
        pxbVar2.setImportantForAccessibility(2);
        pxbVar2.setEllipsize(truncateAt);
        pxbVar2.setPadding(0, bm.M(1.0f), 0, bm.M(6.0f));
        boolean z5 = wi6.a0;
        if (z) {
            if (z5) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            float f5 = i;
            addView(pxbVar2, n6f.d(-1, -2.0f, i8 | 80, f5, 32.0f, f5, 4.0f));
        } else {
            if (z5) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            float f6 = i;
            addView(pxbVar2, n6f.d(-1, -2.0f, i7, f6, 32.0f, f6, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, n6f.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        int M;
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
        if (!wi6.a0 && drawable != null) {
            M = bm.M(58.0f);
        } else {
            M = bm.M(23.0f);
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
            int M2 = bm.M(48.0f);
            int i2 = p0c.c6;
            k0c k0cVar = this.n;
            tx9 g0 = p0c.g0(M2, 0, p0c.u0(i2, k0cVar));
            n1c M3 = r1c.M(i2);
            imageView.setBackground(g0);
            r1c.j(imageView, g0, null, M3, k0cVar);
            imageView.setImportantForAccessibility(1);
        }
        int M4 = bm.M(23.0f);
        if (drawable != null) {
            i = bm.M(48.0f);
        }
        int i3 = M4 + i;
        boolean z2 = wi6.a0;
        j1b j1bVar = this.a;
        if (z2) {
            ((ViewGroup.MarginLayoutParams) j1bVar.getLayoutParams()).leftMargin = i3;
        } else {
            ((ViewGroup.MarginLayoutParams) j1bVar.getLayoutParams()).rightMargin = i3;
        }
        j1bVar.requestLayout();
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
        pxb pxbVar = this.c;
        pxbVar.setVisibility(0);
        pxbVar.setText(str2);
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
            k0c k0cVar = this.n;
            if (k0cVar != null) {
                paint = k0cVar.c("paintDivider");
            } else {
                paint = p0c.h0;
            }
            if (paint == null) {
                paint = p0c.h0;
            }
            Paint paint2 = paint;
            if (wi6.a0) {
                M = 0.0f;
            } else {
                M = bm.M(20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (wi6.a0) {
                i = bm.M(20.0f);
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
            i2 = View.MeasureSpec.makeMeasureSpec(bm.M(60.0f) + (this.e ? 1 : 0), 1073741824);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        pxb pxbVar = this.b;
        ClickableSpan b = pxbVar.b(((int) motionEvent.getX()) - pxbVar.getLeft(), ((int) motionEvent.getY()) - pxbVar.getTop());
        boolean z2 = false;
        if (b != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            j1b j1bVar = this.a;
            if (j1bVar.a(((int) motionEvent.getX()) - j1bVar.getLeft(), ((int) motionEvent.getY()) - j1bVar.getTop()) != null) {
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
        int i = p0c.Rc;
        k0c k0cVar = this.n;
        int a = a(p0c.u0(i, k0cVar));
        j1b j1bVar = this.a;
        j1bVar.setLinkTextColor(a);
        j1bVar.setTextColor(p0c.u0(p0c.A6, k0cVar));
        j1bVar.invalidate();
        int a2 = a(p0c.u0(i, k0cVar));
        pxb pxbVar = this.b;
        pxbVar.setLinkTextColor(a2);
        int i2 = p0c.t6;
        pxbVar.setTextColor(p0c.u0(i2, k0cVar));
        this.c.setTextColor(p0c.u0(i2, k0cVar));
        pxbVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public qxb(k0c k0cVar, Context context, boolean z) {
        this(23, k0cVar, context, z, false);
    }
}
