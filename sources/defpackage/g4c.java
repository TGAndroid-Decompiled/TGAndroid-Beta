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
public class g4c extends FrameLayout implements w6c {
    public final f8b a;
    public final f4c b;
    public final f4c c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final z6c n;

    public g4c(int i, z6c z6cVar, Context context, boolean z, boolean z2) {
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
        this.n = z6cVar;
        if (!z && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.h = z3;
        f8b f8bVar = new f8b(z6cVar, context, true);
        this.a = f8bVar;
        f8bVar.setOnLinkLongPressListener(new sj6(this) {
            public final g4c b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                g4c g4cVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                g4cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(g4cVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                g4cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(g4cVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                g4cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(g4cVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        f8bVar.setTextSize(1, 16.0f);
        if (uo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        f8bVar.setGravity(i2);
        if (z) {
            setMinimumHeight(cn.M(60.0f));
        } else {
            f8bVar.setLines(1);
            f8bVar.setMaxLines(1);
            f8bVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        f8bVar.setEllipsize(truncateAt);
        f8bVar.setImportantForAccessibility(2);
        f8bVar.setPadding(cn.M(6.0f), cn.M(2.0f), cn.M(6.0f), cn.M(5.0f));
        if (uo6.a0) {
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
        addView(f8bVar, eff.d(-2, -2.0f, i3, f2, 6.0f, f2, f));
        f4c f4cVar = new f4c(this, context, z6cVar, (byte) 0);
        this.b = f4cVar;
        f4cVar.setOnLinkLongPressListener(new sj6(this) {
            public final g4c b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                g4c g4cVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                g4cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(g4cVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                g4cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(g4cVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                g4cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(g4cVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        if (z2) {
            setMinimumHeight(cn.M(60.0f));
        } else {
            f4cVar.setLines(1);
            f4cVar.setSingleLine(true);
        }
        f4cVar.setTextSize(1, 13.0f);
        if (uo6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        f4cVar.setGravity(i4);
        f4cVar.setImportantForAccessibility(2);
        f4cVar.setEllipsize(truncateAt);
        f4cVar.setPadding(0, cn.M(1.0f), 0, cn.M(6.0f));
        boolean z4 = uo6.a0;
        if (z) {
            if (z4) {
                i9 = 5;
            } else {
                i9 = 3;
            }
            int i10 = i9 | 80;
            float f3 = i;
            addView(f4cVar, eff.d(-1, -2.0f, i10, f3, 32.0f, f3, 4.0f));
        } else {
            if (z4) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            float f4 = i;
            addView(f4cVar, eff.d(-1, -2.0f, i5, f4, 32.0f, f4, 4.0f));
        }
        f4c f4cVar2 = new f4c(this, context, z6cVar, (byte) 1);
        this.c = f4cVar2;
        f4cVar2.setOnLinkLongPressListener(new sj6(this) {
            public final g4c b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                g4c g4cVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                g4cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(g4cVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                g4cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(g4cVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                g4cVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(g4cVar.b);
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
            f4cVar2.setLines(1);
            f4cVar2.setSingleLine(true);
        }
        f4cVar2.setTextSize(1, 13.0f);
        if (uo6.a0) {
            i6 = 3;
        } else {
            i6 = 5;
        }
        f4cVar2.setGravity(i6);
        f4cVar2.setImportantForAccessibility(2);
        f4cVar2.setEllipsize(truncateAt);
        f4cVar2.setPadding(0, cn.M(1.0f), 0, cn.M(6.0f));
        boolean z5 = uo6.a0;
        if (z) {
            if (z5) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            float f5 = i;
            addView(f4cVar2, eff.d(-1, -2.0f, i8 | 80, f5, 32.0f, f5, 4.0f));
        } else {
            if (z5) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            float f6 = i;
            addView(f4cVar2, eff.d(-1, -2.0f, i7, f6, 32.0f, f6, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, eff.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        int M;
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
        if (!uo6.a0 && drawable != null) {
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
            int i2 = d7c.c6;
            z6c z6cVar = this.n;
            k3a g0 = d7c.g0(M2, 0, d7c.u0(i2, z6cVar));
            b8c M3 = f8c.M(i2);
            imageView.setBackground(g0);
            f8c.j(imageView, g0, null, M3, z6cVar);
            imageView.setImportantForAccessibility(1);
        }
        int M4 = cn.M(23.0f);
        if (drawable != null) {
            i = cn.M(48.0f);
        }
        int i3 = M4 + i;
        boolean z2 = uo6.a0;
        f8b f8bVar = this.a;
        if (z2) {
            ((ViewGroup.MarginLayoutParams) f8bVar.getLayoutParams()).leftMargin = i3;
        } else {
            ((ViewGroup.MarginLayoutParams) f8bVar.getLayoutParams()).rightMargin = i3;
        }
        f8bVar.requestLayout();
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
        f4c f4cVar = this.c;
        f4cVar.setVisibility(0);
        f4cVar.setText(str2);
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
            z6c z6cVar = this.n;
            if (z6cVar != null) {
                paint = z6cVar.c("paintDivider");
            } else {
                paint = d7c.h0;
            }
            if (paint == null) {
                paint = d7c.h0;
            }
            Paint paint2 = paint;
            if (uo6.a0) {
                M = 0.0f;
            } else {
                M = cn.M(20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (uo6.a0) {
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
        f4c f4cVar = this.b;
        ClickableSpan b = f4cVar.b(((int) motionEvent.getX()) - f4cVar.getLeft(), ((int) motionEvent.getY()) - f4cVar.getTop());
        boolean z2 = false;
        if (b != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            f8b f8bVar = this.a;
            if (f8bVar.a(((int) motionEvent.getX()) - f8bVar.getLeft(), ((int) motionEvent.getY()) - f8bVar.getTop()) != null) {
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
        int i = d7c.Rc;
        z6c z6cVar = this.n;
        int a = a(d7c.u0(i, z6cVar));
        f8b f8bVar = this.a;
        f8bVar.setLinkTextColor(a);
        f8bVar.setTextColor(d7c.u0(d7c.A6, z6cVar));
        f8bVar.invalidate();
        int a2 = a(d7c.u0(i, z6cVar));
        f4c f4cVar = this.b;
        f4cVar.setLinkTextColor(a2);
        int i2 = d7c.t6;
        f4cVar.setTextColor(d7c.u0(i2, z6cVar));
        this.c.setTextColor(d7c.u0(i2, z6cVar));
        f4cVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public g4c(z6c z6cVar, Context context, boolean z) {
        this(23, z6cVar, context, z, false);
    }
}
