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
public class dge extends FrameLayout implements tie {
    public final vxa a;
    public final cge b;
    public final cge c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final wie n;

    public dge(int i, wie wieVar, Context context, boolean z, boolean z2) {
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
        this.n = wieVar;
        if (!z && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.h = z3;
        vxa vxaVar = new vxa(wieVar, context, true);
        this.a = vxaVar;
        vxaVar.setOnLinkLongPressListener(new jd6(this) {
            public final dge b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                dge dgeVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                dgeVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(dgeVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                dgeVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(dgeVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                dgeVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(dgeVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        vxaVar.setTextSize(1, 16.0f);
        if (ki6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        vxaVar.setGravity(i2);
        if (z) {
            setMinimumHeight(nm.M(60.0f));
        } else {
            vxaVar.setLines(1);
            vxaVar.setMaxLines(1);
            vxaVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        vxaVar.setEllipsize(truncateAt);
        vxaVar.setImportantForAccessibility(2);
        vxaVar.setPadding(nm.M(6.0f), nm.M(2.0f), nm.M(6.0f), nm.M(5.0f));
        if (ki6.a0) {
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
        addView(vxaVar, nqh.d(-2, -2.0f, i3, f2, 6.0f, f2, f));
        cge cgeVar = new cge(this, context, wieVar, (byte) 0);
        this.b = cgeVar;
        cgeVar.setOnLinkLongPressListener(new jd6(this) {
            public final dge b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                dge dgeVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                dgeVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(dgeVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                dgeVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(dgeVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                dgeVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(dgeVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        if (z2) {
            setMinimumHeight(nm.M(60.0f));
        } else {
            cgeVar.setLines(1);
            cgeVar.setSingleLine(true);
        }
        cgeVar.setTextSize(1, 13.0f);
        if (ki6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        cgeVar.setGravity(i4);
        cgeVar.setImportantForAccessibility(2);
        cgeVar.setEllipsize(truncateAt);
        cgeVar.setPadding(0, nm.M(1.0f), 0, nm.M(6.0f));
        boolean z4 = ki6.a0;
        if (z) {
            if (z4) {
                i9 = 5;
            } else {
                i9 = 3;
            }
            int i10 = i9 | 80;
            float f3 = i;
            addView(cgeVar, nqh.d(-1, -2.0f, i10, f3, 32.0f, f3, 4.0f));
        } else {
            if (z4) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            float f4 = i;
            addView(cgeVar, nqh.d(-1, -2.0f, i5, f4, 32.0f, f4, 4.0f));
        }
        cge cgeVar2 = new cge(this, context, wieVar, (byte) 1);
        this.c = cgeVar2;
        cgeVar2.setOnLinkLongPressListener(new jd6(this) {
            public final dge b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                dge dgeVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                dgeVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(dgeVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                dgeVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(dgeVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                dgeVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(dgeVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        this.h = z3;
        if (z3) {
            setMinimumHeight(nm.M(60.0f));
        } else {
            cgeVar2.setLines(1);
            cgeVar2.setSingleLine(true);
        }
        cgeVar2.setTextSize(1, 13.0f);
        if (ki6.a0) {
            i6 = 3;
        } else {
            i6 = 5;
        }
        cgeVar2.setGravity(i6);
        cgeVar2.setImportantForAccessibility(2);
        cgeVar2.setEllipsize(truncateAt);
        cgeVar2.setPadding(0, nm.M(1.0f), 0, nm.M(6.0f));
        boolean z5 = ki6.a0;
        if (z) {
            if (z5) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            float f5 = i;
            addView(cgeVar2, nqh.d(-1, -2.0f, i8 | 80, f5, 32.0f, f5, 4.0f));
        } else {
            if (z5) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            float f6 = i;
            addView(cgeVar2, nqh.d(-1, -2.0f, i7, f6, 32.0f, f6, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, nqh.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        int M;
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
        if (!ki6.a0 && drawable != null) {
            M = nm.M(58.0f);
        } else {
            M = nm.M(23.0f);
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
            int M2 = nm.M(48.0f);
            int i2 = aje.c6;
            wie wieVar = this.n;
            wu9 g0 = aje.g0(M2, 0, aje.u0(i2, wieVar));
            yje M3 = cke.M(i2);
            imageView.setBackground(g0);
            cke.j(imageView, g0, null, M3, wieVar);
            imageView.setImportantForAccessibility(1);
        }
        int M4 = nm.M(23.0f);
        if (drawable != null) {
            i = nm.M(48.0f);
        }
        int i3 = M4 + i;
        boolean z2 = ki6.a0;
        vxa vxaVar = this.a;
        if (z2) {
            ((ViewGroup.MarginLayoutParams) vxaVar.getLayoutParams()).leftMargin = i3;
        } else {
            ((ViewGroup.MarginLayoutParams) vxaVar.getLayoutParams()).rightMargin = i3;
        }
        vxaVar.requestLayout();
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
        cge cgeVar = this.c;
        cgeVar.setVisibility(0);
        cgeVar.setText(str2);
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
            wie wieVar = this.n;
            if (wieVar != null) {
                paint = wieVar.c("paintDivider");
            } else {
                paint = aje.h0;
            }
            if (paint == null) {
                paint = aje.h0;
            }
            Paint paint2 = paint;
            if (ki6.a0) {
                M = 0.0f;
            } else {
                M = nm.M(20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ki6.a0) {
                i = nm.M(20.0f);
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
            i2 = View.MeasureSpec.makeMeasureSpec(nm.M(60.0f) + (this.e ? 1 : 0), 1073741824);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        cge cgeVar = this.b;
        ClickableSpan b = cgeVar.b(((int) motionEvent.getX()) - cgeVar.getLeft(), ((int) motionEvent.getY()) - cgeVar.getTop());
        boolean z2 = false;
        if (b != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            vxa vxaVar = this.a;
            if (vxaVar.a(((int) motionEvent.getX()) - vxaVar.getLeft(), ((int) motionEvent.getY()) - vxaVar.getTop()) != null) {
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
        int i = aje.Rc;
        wie wieVar = this.n;
        int a = a(aje.u0(i, wieVar));
        vxa vxaVar = this.a;
        vxaVar.setLinkTextColor(a);
        vxaVar.setTextColor(aje.u0(aje.A6, wieVar));
        vxaVar.invalidate();
        int a2 = a(aje.u0(i, wieVar));
        cge cgeVar = this.b;
        cgeVar.setLinkTextColor(a2);
        int i2 = aje.t6;
        cgeVar.setTextColor(aje.u0(i2, wieVar));
        this.c.setTextColor(aje.u0(i2, wieVar));
        cgeVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public dge(wie wieVar, Context context, boolean z) {
        this(23, wieVar, context, z, false);
    }
}
