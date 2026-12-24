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
public class m5c extends FrameLayout implements e8c {
    public final e9b a;
    public final l5c b;
    public final l5c c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final h8c n;

    public m5c(int i, h8c h8cVar, Context context, boolean z, boolean z2) {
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
        this.n = h8cVar;
        if (!z && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.h = z3;
        e9b e9bVar = new e9b(h8cVar, context, true);
        this.a = e9bVar;
        e9bVar.setOnLinkLongPressListener(new uj6(this) {
            public final m5c b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                m5c m5cVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                m5cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(m5cVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                m5cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(m5cVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                m5cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(m5cVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        e9bVar.setTextSize(1, 16.0f);
        if (xo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        e9bVar.setGravity(i2);
        if (z) {
            setMinimumHeight(cn.M(60.0f));
        } else {
            e9bVar.setLines(1);
            e9bVar.setMaxLines(1);
            e9bVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        e9bVar.setEllipsize(truncateAt);
        e9bVar.setImportantForAccessibility(2);
        e9bVar.setPadding(cn.M(6.0f), cn.M(2.0f), cn.M(6.0f), cn.M(5.0f));
        if (xo6.a0) {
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
        addView(e9bVar, mgf.d(-2, -2.0f, i3, f2, 6.0f, f2, f));
        l5c l5cVar = new l5c(this, context, h8cVar, (byte) 0);
        this.b = l5cVar;
        l5cVar.setOnLinkLongPressListener(new uj6(this) {
            public final m5c b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                m5c m5cVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                m5cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(m5cVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                m5cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(m5cVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                m5cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(m5cVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        if (z2) {
            setMinimumHeight(cn.M(60.0f));
        } else {
            l5cVar.setLines(1);
            l5cVar.setSingleLine(true);
        }
        l5cVar.setTextSize(1, 13.0f);
        if (xo6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        l5cVar.setGravity(i4);
        l5cVar.setImportantForAccessibility(2);
        l5cVar.setEllipsize(truncateAt);
        l5cVar.setPadding(0, cn.M(1.0f), 0, cn.M(6.0f));
        boolean z4 = xo6.a0;
        if (z) {
            if (z4) {
                i9 = 5;
            } else {
                i9 = 3;
            }
            int i10 = i9 | 80;
            float f3 = i;
            addView(l5cVar, mgf.d(-1, -2.0f, i10, f3, 32.0f, f3, 4.0f));
        } else {
            if (z4) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            float f4 = i;
            addView(l5cVar, mgf.d(-1, -2.0f, i5, f4, 32.0f, f4, 4.0f));
        }
        l5c l5cVar2 = new l5c(this, context, h8cVar, (byte) 1);
        this.c = l5cVar2;
        l5cVar2.setOnLinkLongPressListener(new uj6(this) {
            public final m5c b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                m5c m5cVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                m5cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(m5cVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                m5cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(m5cVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                m5cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(m5cVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        this.h = z3;
        if (z3) {
            setMinimumHeight(cn.M(60.0f));
        } else {
            l5cVar2.setLines(1);
            l5cVar2.setSingleLine(true);
        }
        l5cVar2.setTextSize(1, 13.0f);
        if (xo6.a0) {
            i6 = 3;
        } else {
            i6 = 5;
        }
        l5cVar2.setGravity(i6);
        l5cVar2.setImportantForAccessibility(2);
        l5cVar2.setEllipsize(truncateAt);
        l5cVar2.setPadding(0, cn.M(1.0f), 0, cn.M(6.0f));
        boolean z5 = xo6.a0;
        if (z) {
            if (z5) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            float f5 = i;
            addView(l5cVar2, mgf.d(-1, -2.0f, i8 | 80, f5, 32.0f, f5, 4.0f));
        } else {
            if (z5) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            float f6 = i;
            addView(l5cVar2, mgf.d(-1, -2.0f, i7, f6, 32.0f, f6, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, mgf.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        int M;
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
        if (!xo6.a0 && drawable != null) {
            M = cn.M(58.0f);
        } else {
            M = cn.M(23.0f);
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
            int M2 = cn.M(48.0f);
            int i2 = l8c.c6;
            h8c h8cVar = this.n;
            l4a g0 = l8c.g0(M2, 0, l8c.u0(i2, h8cVar));
            j9c M3 = n9c.M(i2);
            imageView.setBackground(g0);
            n9c.j(imageView, g0, null, M3, h8cVar);
            imageView.setImportantForAccessibility(1);
        }
        int M4 = cn.M(23.0f);
        if (drawable != null) {
            i = cn.M(48.0f);
        }
        int i3 = M4 + i;
        boolean z2 = xo6.a0;
        e9b e9bVar = this.a;
        if (z2) {
            ((ViewGroup.MarginLayoutParams) e9bVar.getLayoutParams()).leftMargin = i3;
        } else {
            ((ViewGroup.MarginLayoutParams) e9bVar.getLayoutParams()).rightMargin = i3;
        }
        e9bVar.requestLayout();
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
        l5c l5cVar = this.c;
        l5cVar.setVisibility(0);
        l5cVar.setText(str2);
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
            h8c h8cVar = this.n;
            if (h8cVar != null) {
                paint = h8cVar.c("paintDivider");
            } else {
                paint = l8c.h0;
            }
            if (paint == null) {
                paint = l8c.h0;
            }
            Paint paint2 = paint;
            if (xo6.a0) {
                M = 0.0f;
            } else {
                M = cn.M(20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (xo6.a0) {
                i = cn.M(20.0f);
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
            i2 = View.MeasureSpec.makeMeasureSpec(cn.M(60.0f) + (this.e ? 1 : 0), 1073741824);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        l5c l5cVar = this.b;
        ClickableSpan b = l5cVar.b(((int) motionEvent.getX()) - l5cVar.getLeft(), ((int) motionEvent.getY()) - l5cVar.getTop());
        boolean z2 = false;
        if (b != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            e9b e9bVar = this.a;
            if (e9bVar.a(((int) motionEvent.getX()) - e9bVar.getLeft(), ((int) motionEvent.getY()) - e9bVar.getTop()) != null) {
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
        int i = l8c.Rc;
        h8c h8cVar = this.n;
        int a = a(l8c.u0(i, h8cVar));
        e9b e9bVar = this.a;
        e9bVar.setLinkTextColor(a);
        e9bVar.setTextColor(l8c.u0(l8c.A6, h8cVar));
        e9bVar.invalidate();
        int a2 = a(l8c.u0(i, h8cVar));
        l5c l5cVar = this.b;
        l5cVar.setLinkTextColor(a2);
        int i2 = l8c.t6;
        l5cVar.setTextColor(l8c.u0(i2, h8cVar));
        this.c.setTextColor(l8c.u0(i2, h8cVar));
        l5cVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public m5c(h8c h8cVar, Context context, boolean z) {
        this(23, h8cVar, context, z, false);
    }
}
