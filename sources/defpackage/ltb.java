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
public class ltb extends FrameLayout implements bwb {
    public final xxa a;
    public final ktb b;
    public final ktb c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final ewb n;

    public ltb(int i, ewb ewbVar, Context context, boolean z, boolean z2) {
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
        this.n = ewbVar;
        if (!z && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.h = z3;
        xxa xxaVar = new xxa(ewbVar, context, true);
        this.a = xxaVar;
        xxaVar.setOnLinkLongPressListener(new gc6(this) {
            public final ltb b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                ltb ltbVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                ltbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(ltbVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                ltbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(ltbVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                ltbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(ltbVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        xxaVar.setTextSize(1, 16.0f);
        if (jh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        xxaVar.setGravity(i2);
        if (z) {
            setMinimumHeight(am.M(60.0f));
        } else {
            xxaVar.setLines(1);
            xxaVar.setMaxLines(1);
            xxaVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        xxaVar.setEllipsize(truncateAt);
        xxaVar.setImportantForAccessibility(2);
        xxaVar.setPadding(am.M(6.0f), am.M(2.0f), am.M(6.0f), am.M(5.0f));
        if (jh6.a0) {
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
        addView(xxaVar, b1f.d(-2, -2.0f, i3, f2, 6.0f, f2, f));
        ktb ktbVar = new ktb(this, context, ewbVar, (byte) 0);
        this.b = ktbVar;
        ktbVar.setOnLinkLongPressListener(new gc6(this) {
            public final ltb b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                ltb ltbVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                ltbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(ltbVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                ltbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(ltbVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                ltbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(ltbVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        if (z2) {
            setMinimumHeight(am.M(60.0f));
        } else {
            ktbVar.setLines(1);
            ktbVar.setSingleLine(true);
        }
        ktbVar.setTextSize(1, 13.0f);
        if (jh6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        ktbVar.setGravity(i4);
        ktbVar.setImportantForAccessibility(2);
        ktbVar.setEllipsize(truncateAt);
        ktbVar.setPadding(0, am.M(1.0f), 0, am.M(6.0f));
        boolean z4 = jh6.a0;
        if (z) {
            if (z4) {
                i9 = 5;
            } else {
                i9 = 3;
            }
            int i10 = i9 | 80;
            float f3 = i;
            addView(ktbVar, b1f.d(-1, -2.0f, i10, f3, 32.0f, f3, 4.0f));
        } else {
            if (z4) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            float f4 = i;
            addView(ktbVar, b1f.d(-1, -2.0f, i5, f4, 32.0f, f4, 4.0f));
        }
        ktb ktbVar2 = new ktb(this, context, ewbVar, (byte) 1);
        this.c = ktbVar2;
        ktbVar2.setOnLinkLongPressListener(new gc6(this) {
            public final ltb b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                ltb ltbVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                ltbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(ltbVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                ltbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(ltbVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                ltbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(ltbVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        this.h = z3;
        if (z3) {
            setMinimumHeight(am.M(60.0f));
        } else {
            ktbVar2.setLines(1);
            ktbVar2.setSingleLine(true);
        }
        ktbVar2.setTextSize(1, 13.0f);
        if (jh6.a0) {
            i6 = 3;
        } else {
            i6 = 5;
        }
        ktbVar2.setGravity(i6);
        ktbVar2.setImportantForAccessibility(2);
        ktbVar2.setEllipsize(truncateAt);
        ktbVar2.setPadding(0, am.M(1.0f), 0, am.M(6.0f));
        boolean z5 = jh6.a0;
        if (z) {
            if (z5) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            float f5 = i;
            addView(ktbVar2, b1f.d(-1, -2.0f, i8 | 80, f5, 32.0f, f5, 4.0f));
        } else {
            if (z5) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            float f6 = i;
            addView(ktbVar2, b1f.d(-1, -2.0f, i7, f6, 32.0f, f6, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, b1f.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        int M;
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
        if (!jh6.a0 && drawable != null) {
            M = am.M(58.0f);
        } else {
            M = am.M(23.0f);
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
            int M2 = am.M(48.0f);
            int i2 = jwb.i6;
            ewb ewbVar = this.n;
            pg0 h0 = jwb.h0(M2, 0, jwb.w0(i2, ewbVar));
            dxb M3 = hxb.M(i2);
            imageView.setBackground(h0);
            hxb.j(imageView, h0, null, M3, ewbVar);
            imageView.setImportantForAccessibility(1);
        }
        int M4 = am.M(23.0f);
        if (drawable != null) {
            i = am.M(48.0f);
        }
        int i3 = M4 + i;
        boolean z2 = jh6.a0;
        xxa xxaVar = this.a;
        if (z2) {
            ((ViewGroup.MarginLayoutParams) xxaVar.getLayoutParams()).leftMargin = i3;
        } else {
            ((ViewGroup.MarginLayoutParams) xxaVar.getLayoutParams()).rightMargin = i3;
        }
        xxaVar.requestLayout();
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
        ktb ktbVar = this.c;
        ktbVar.setVisibility(0);
        ktbVar.setText(str2);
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
            ewb ewbVar = this.n;
            if (ewbVar != null) {
                paint = ewbVar.e("paintDivider");
            } else {
                paint = jwb.j0;
            }
            if (paint == null) {
                paint = jwb.j0;
            }
            Paint paint2 = paint;
            if (jh6.a0) {
                M = 0.0f;
            } else {
                M = am.M(20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (jh6.a0) {
                i = am.M(20.0f);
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
            i2 = View.MeasureSpec.makeMeasureSpec(am.M(60.0f) + (this.e ? 1 : 0), 1073741824);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        ktb ktbVar = this.b;
        ClickableSpan b = ktbVar.b(((int) motionEvent.getX()) - ktbVar.getLeft(), ((int) motionEvent.getY()) - ktbVar.getTop());
        boolean z2 = false;
        if (b != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            xxa xxaVar = this.a;
            if (xxaVar.a(((int) motionEvent.getX()) - xxaVar.getLeft(), ((int) motionEvent.getY()) - xxaVar.getTop()) != null) {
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
        int i = jwb.Xc;
        ewb ewbVar = this.n;
        int a = a(jwb.w0(i, ewbVar));
        xxa xxaVar = this.a;
        xxaVar.setLinkTextColor(a);
        xxaVar.setTextColor(jwb.w0(jwb.G6, ewbVar));
        xxaVar.invalidate();
        int a2 = a(jwb.w0(i, ewbVar));
        ktb ktbVar = this.b;
        ktbVar.setLinkTextColor(a2);
        int i2 = jwb.z6;
        ktbVar.setTextColor(jwb.w0(i2, ewbVar));
        this.c.setTextColor(jwb.w0(i2, ewbVar));
        ktbVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public ltb(ewb ewbVar, Context context, boolean z) {
        this(23, ewbVar, context, z, false);
    }
}
