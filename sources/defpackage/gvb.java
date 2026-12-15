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
public class gvb extends FrameLayout implements vxb {
    public final kza a;
    public final fvb b;
    public final fvb c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final yxb n;

    public gvb(int i, yxb yxbVar, Context context, boolean z, boolean z2) {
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
        this.n = yxbVar;
        if (!z && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.h = z3;
        kza kzaVar = new kza(yxbVar, context, true);
        this.a = kzaVar;
        kzaVar.setOnLinkLongPressListener(new ed6(this) {
            public final gvb b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                gvb gvbVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                gvbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(gvbVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                gvbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(gvbVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                gvbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(gvbVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        kzaVar.setTextSize(1, 16.0f);
        if (hi6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        kzaVar.setGravity(i2);
        if (z) {
            setMinimumHeight(bm.M(60.0f));
        } else {
            kzaVar.setLines(1);
            kzaVar.setMaxLines(1);
            kzaVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        kzaVar.setEllipsize(truncateAt);
        kzaVar.setImportantForAccessibility(2);
        kzaVar.setPadding(bm.M(6.0f), bm.M(2.0f), bm.M(6.0f), bm.M(5.0f));
        if (hi6.a0) {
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
        addView(kzaVar, h3f.d(-2, -2.0f, i3, f2, 6.0f, f2, f));
        fvb fvbVar = new fvb(this, context, yxbVar, (byte) 0);
        this.b = fvbVar;
        fvbVar.setOnLinkLongPressListener(new ed6(this) {
            public final gvb b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                gvb gvbVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                gvbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(gvbVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                gvbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(gvbVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                gvbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(gvbVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        if (z2) {
            setMinimumHeight(bm.M(60.0f));
        } else {
            fvbVar.setLines(1);
            fvbVar.setSingleLine(true);
        }
        fvbVar.setTextSize(1, 13.0f);
        if (hi6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        fvbVar.setGravity(i4);
        fvbVar.setImportantForAccessibility(2);
        fvbVar.setEllipsize(truncateAt);
        fvbVar.setPadding(0, bm.M(1.0f), 0, bm.M(6.0f));
        boolean z4 = hi6.a0;
        if (z) {
            if (z4) {
                i9 = 5;
            } else {
                i9 = 3;
            }
            int i10 = i9 | 80;
            float f3 = i;
            addView(fvbVar, h3f.d(-1, -2.0f, i10, f3, 32.0f, f3, 4.0f));
        } else {
            if (z4) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            float f4 = i;
            addView(fvbVar, h3f.d(-1, -2.0f, i5, f4, 32.0f, f4, 4.0f));
        }
        fvb fvbVar2 = new fvb(this, context, yxbVar, (byte) 1);
        this.c = fvbVar2;
        fvbVar2.setOnLinkLongPressListener(new ed6(this) {
            public final gvb b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                gvb gvbVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                gvbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(gvbVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                gvbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(gvbVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                gvbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(gvbVar.b);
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
            fvbVar2.setLines(1);
            fvbVar2.setSingleLine(true);
        }
        fvbVar2.setTextSize(1, 13.0f);
        if (hi6.a0) {
            i6 = 3;
        } else {
            i6 = 5;
        }
        fvbVar2.setGravity(i6);
        fvbVar2.setImportantForAccessibility(2);
        fvbVar2.setEllipsize(truncateAt);
        fvbVar2.setPadding(0, bm.M(1.0f), 0, bm.M(6.0f));
        boolean z5 = hi6.a0;
        if (z) {
            if (z5) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            float f5 = i;
            addView(fvbVar2, h3f.d(-1, -2.0f, i8 | 80, f5, 32.0f, f5, 4.0f));
        } else {
            if (z5) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            float f6 = i;
            addView(fvbVar2, h3f.d(-1, -2.0f, i7, f6, 32.0f, f6, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, h3f.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        int M;
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
        if (!hi6.a0 && drawable != null) {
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
            int i2 = cyb.c6;
            yxb yxbVar = this.n;
            wv9 f0 = cyb.f0(M2, 0, cyb.u0(i2, yxbVar));
            azb M3 = ezb.M(i2);
            imageView.setBackground(f0);
            ezb.j(imageView, f0, null, M3, yxbVar);
            imageView.setImportantForAccessibility(1);
        }
        int M4 = bm.M(23.0f);
        if (drawable != null) {
            i = bm.M(48.0f);
        }
        int i3 = M4 + i;
        boolean z2 = hi6.a0;
        kza kzaVar = this.a;
        if (z2) {
            ((ViewGroup.MarginLayoutParams) kzaVar.getLayoutParams()).leftMargin = i3;
        } else {
            ((ViewGroup.MarginLayoutParams) kzaVar.getLayoutParams()).rightMargin = i3;
        }
        kzaVar.requestLayout();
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
        fvb fvbVar = this.c;
        fvbVar.setVisibility(0);
        fvbVar.setText(str2);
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
            yxb yxbVar = this.n;
            if (yxbVar != null) {
                paint = yxbVar.c("paintDivider");
            } else {
                paint = cyb.h0;
            }
            if (paint == null) {
                paint = cyb.h0;
            }
            Paint paint2 = paint;
            if (hi6.a0) {
                M = 0.0f;
            } else {
                M = bm.M(20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (hi6.a0) {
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
        fvb fvbVar = this.b;
        ClickableSpan b = fvbVar.b(((int) motionEvent.getX()) - fvbVar.getLeft(), ((int) motionEvent.getY()) - fvbVar.getTop());
        boolean z2 = false;
        if (b != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            kza kzaVar = this.a;
            if (kzaVar.a(((int) motionEvent.getX()) - kzaVar.getLeft(), ((int) motionEvent.getY()) - kzaVar.getTop()) != null) {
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
        int i = cyb.Rc;
        yxb yxbVar = this.n;
        int a = a(cyb.u0(i, yxbVar));
        kza kzaVar = this.a;
        kzaVar.setLinkTextColor(a);
        kzaVar.setTextColor(cyb.u0(cyb.A6, yxbVar));
        kzaVar.invalidate();
        int a2 = a(cyb.u0(i, yxbVar));
        fvb fvbVar = this.b;
        fvbVar.setLinkTextColor(a2);
        int i2 = cyb.t6;
        fvbVar.setTextColor(cyb.u0(i2, yxbVar));
        this.c.setTextColor(cyb.u0(i2, yxbVar));
        fvbVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public gvb(yxb yxbVar, Context context, boolean z) {
        this(23, yxbVar, context, z, false);
    }
}
