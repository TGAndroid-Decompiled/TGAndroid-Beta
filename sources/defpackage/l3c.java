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
public class l3c extends FrameLayout implements c6c {
    public final h7b a;
    public final k3c b;
    public final k3c c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final f6c n;

    public l3c(int i, f6c f6cVar, Context context, boolean z, boolean z2) {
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
        this.n = f6cVar;
        if (!z && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.h = z3;
        h7b h7bVar = new h7b(f6cVar, context, true);
        this.a = h7bVar;
        h7bVar.setOnLinkLongPressListener(new li6(this) {
            public final l3c b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                l3c l3cVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                l3cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(l3cVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                l3cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(l3cVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                l3cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(l3cVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        h7bVar.setTextSize(1, 16.0f);
        if (on6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        h7bVar.setGravity(i2);
        if (z) {
            setMinimumHeight(cm.M(60.0f));
        } else {
            h7bVar.setLines(1);
            h7bVar.setMaxLines(1);
            h7bVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        h7bVar.setEllipsize(truncateAt);
        h7bVar.setImportantForAccessibility(2);
        h7bVar.setPadding(cm.M(6.0f), cm.M(2.0f), cm.M(6.0f), cm.M(5.0f));
        if (on6.a0) {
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
        addView(h7bVar, zdf.d(-2, -2.0f, i3, f2, 6.0f, f2, f));
        k3c k3cVar = new k3c(this, context, f6cVar, (byte) 0);
        this.b = k3cVar;
        k3cVar.setOnLinkLongPressListener(new li6(this) {
            public final l3c b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                l3c l3cVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                l3cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(l3cVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                l3cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(l3cVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                l3cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(l3cVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        if (z2) {
            setMinimumHeight(cm.M(60.0f));
        } else {
            k3cVar.setLines(1);
            k3cVar.setSingleLine(true);
        }
        k3cVar.setTextSize(1, 13.0f);
        if (on6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        k3cVar.setGravity(i4);
        k3cVar.setImportantForAccessibility(2);
        k3cVar.setEllipsize(truncateAt);
        k3cVar.setPadding(0, cm.M(1.0f), 0, cm.M(6.0f));
        boolean z4 = on6.a0;
        if (z) {
            if (z4) {
                i9 = 5;
            } else {
                i9 = 3;
            }
            int i10 = i9 | 80;
            float f3 = i;
            addView(k3cVar, zdf.d(-1, -2.0f, i10, f3, 32.0f, f3, 4.0f));
        } else {
            if (z4) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            float f4 = i;
            addView(k3cVar, zdf.d(-1, -2.0f, i5, f4, 32.0f, f4, 4.0f));
        }
        k3c k3cVar2 = new k3c(this, context, f6cVar, (byte) 1);
        this.c = k3cVar2;
        k3cVar2.setOnLinkLongPressListener(new li6(this) {
            public final l3c b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                l3c l3cVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                l3cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(l3cVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                l3cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(l3cVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                l3cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(l3cVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        this.h = z3;
        if (z3) {
            setMinimumHeight(cm.M(60.0f));
        } else {
            k3cVar2.setLines(1);
            k3cVar2.setSingleLine(true);
        }
        k3cVar2.setTextSize(1, 13.0f);
        if (on6.a0) {
            i6 = 3;
        } else {
            i6 = 5;
        }
        k3cVar2.setGravity(i6);
        k3cVar2.setImportantForAccessibility(2);
        k3cVar2.setEllipsize(truncateAt);
        k3cVar2.setPadding(0, cm.M(1.0f), 0, cm.M(6.0f));
        boolean z5 = on6.a0;
        if (z) {
            if (z5) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            float f5 = i;
            addView(k3cVar2, zdf.d(-1, -2.0f, i8 | 80, f5, 32.0f, f5, 4.0f));
        } else {
            if (z5) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            float f6 = i;
            addView(k3cVar2, zdf.d(-1, -2.0f, i7, f6, 32.0f, f6, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, zdf.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        int M;
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
        if (!on6.a0 && drawable != null) {
            M = cm.M(58.0f);
        } else {
            M = cm.M(23.0f);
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
            int M2 = cm.M(48.0f);
            int i2 = j6c.c6;
            f6c f6cVar = this.n;
            w2a f0 = j6c.f0(M2, 0, j6c.u0(i2, f6cVar));
            i7c M3 = m7c.M(i2);
            imageView.setBackground(f0);
            m7c.j(imageView, f0, null, M3, f6cVar);
            imageView.setImportantForAccessibility(1);
        }
        int M4 = cm.M(23.0f);
        if (drawable != null) {
            i = cm.M(48.0f);
        }
        int i3 = M4 + i;
        boolean z2 = on6.a0;
        h7b h7bVar = this.a;
        if (z2) {
            ((ViewGroup.MarginLayoutParams) h7bVar.getLayoutParams()).leftMargin = i3;
        } else {
            ((ViewGroup.MarginLayoutParams) h7bVar.getLayoutParams()).rightMargin = i3;
        }
        h7bVar.requestLayout();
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
        k3c k3cVar = this.c;
        k3cVar.setVisibility(0);
        k3cVar.setText(str2);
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
            f6c f6cVar = this.n;
            if (f6cVar != null) {
                paint = f6cVar.c("paintDivider");
            } else {
                paint = j6c.h0;
            }
            if (paint == null) {
                paint = j6c.h0;
            }
            Paint paint2 = paint;
            if (on6.a0) {
                M = 0.0f;
            } else {
                M = cm.M(20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (on6.a0) {
                i = cm.M(20.0f);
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
            i2 = View.MeasureSpec.makeMeasureSpec(cm.M(60.0f) + (this.e ? 1 : 0), 1073741824);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        k3c k3cVar = this.b;
        ClickableSpan b = k3cVar.b(((int) motionEvent.getX()) - k3cVar.getLeft(), ((int) motionEvent.getY()) - k3cVar.getTop());
        boolean z2 = false;
        if (b != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            h7b h7bVar = this.a;
            if (h7bVar.a(((int) motionEvent.getX()) - h7bVar.getLeft(), ((int) motionEvent.getY()) - h7bVar.getTop()) != null) {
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
        int i = j6c.Rc;
        f6c f6cVar = this.n;
        int a = a(j6c.u0(i, f6cVar));
        h7b h7bVar = this.a;
        h7bVar.setLinkTextColor(a);
        h7bVar.setTextColor(j6c.u0(j6c.A6, f6cVar));
        h7bVar.invalidate();
        int a2 = a(j6c.u0(i, f6cVar));
        k3c k3cVar = this.b;
        k3cVar.setLinkTextColor(a2);
        int i2 = j6c.t6;
        k3cVar.setTextColor(j6c.u0(i2, f6cVar));
        this.c.setTextColor(j6c.u0(i2, f6cVar));
        k3cVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public l3c(f6c f6cVar, Context context, boolean z) {
        this(23, f6cVar, context, z, false);
    }
}
