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
public class usb extends FrameLayout implements kvb {
    public final hxa a;
    public final tsb b;
    public final tsb c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final nvb n;

    public usb(int i, nvb nvbVar, Context context, boolean z, boolean z2) {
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
        this.n = nvbVar;
        if (!z && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.h = z3;
        hxa hxaVar = new hxa(nvbVar, context, true);
        this.a = hxaVar;
        hxaVar.setOnLinkLongPressListener(new cb6(this) {
            public final usb b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                usb usbVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                usbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(usbVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                usbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(usbVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                usbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(usbVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        hxaVar.setTextSize(1, 16.0f);
        if (fg6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        hxaVar.setGravity(i2);
        if (z) {
            setMinimumHeight(ul.M(60.0f));
        } else {
            hxaVar.setLines(1);
            hxaVar.setMaxLines(1);
            hxaVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        hxaVar.setEllipsize(truncateAt);
        hxaVar.setImportantForAccessibility(2);
        hxaVar.setPadding(ul.M(6.0f), ul.M(2.0f), ul.M(6.0f), ul.M(5.0f));
        if (fg6.a0) {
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
        addView(hxaVar, n0f.d(-2, -2.0f, i3, f2, 6.0f, f2, f));
        tsb tsbVar = new tsb(this, context, nvbVar, (byte) 0);
        this.b = tsbVar;
        tsbVar.setOnLinkLongPressListener(new cb6(this) {
            public final usb b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                usb usbVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                usbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(usbVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                usbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(usbVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                usbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(usbVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        if (z2) {
            setMinimumHeight(ul.M(60.0f));
        } else {
            tsbVar.setLines(1);
            tsbVar.setSingleLine(true);
        }
        tsbVar.setTextSize(1, 13.0f);
        if (fg6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        tsbVar.setGravity(i4);
        tsbVar.setImportantForAccessibility(2);
        tsbVar.setEllipsize(truncateAt);
        tsbVar.setPadding(0, ul.M(1.0f), 0, ul.M(6.0f));
        boolean z4 = fg6.a0;
        if (z) {
            if (z4) {
                i9 = 5;
            } else {
                i9 = 3;
            }
            int i10 = i9 | 80;
            float f3 = i;
            addView(tsbVar, n0f.d(-1, -2.0f, i10, f3, 32.0f, f3, 4.0f));
        } else {
            if (z4) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            float f4 = i;
            addView(tsbVar, n0f.d(-1, -2.0f, i5, f4, 32.0f, f4, 4.0f));
        }
        tsb tsbVar2 = new tsb(this, context, nvbVar, (byte) 1);
        this.c = tsbVar2;
        tsbVar2.setOnLinkLongPressListener(new cb6(this) {
            public final usb b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                usb usbVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                usbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(usbVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                usbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(usbVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                usbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(usbVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        this.h = z3;
        if (z3) {
            setMinimumHeight(ul.M(60.0f));
        } else {
            tsbVar2.setLines(1);
            tsbVar2.setSingleLine(true);
        }
        tsbVar2.setTextSize(1, 13.0f);
        if (fg6.a0) {
            i6 = 3;
        } else {
            i6 = 5;
        }
        tsbVar2.setGravity(i6);
        tsbVar2.setImportantForAccessibility(2);
        tsbVar2.setEllipsize(truncateAt);
        tsbVar2.setPadding(0, ul.M(1.0f), 0, ul.M(6.0f));
        boolean z5 = fg6.a0;
        if (z) {
            if (z5) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            float f5 = i;
            addView(tsbVar2, n0f.d(-1, -2.0f, i8 | 80, f5, 32.0f, f5, 4.0f));
        } else {
            if (z5) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            float f6 = i;
            addView(tsbVar2, n0f.d(-1, -2.0f, i7, f6, 32.0f, f6, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, n0f.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        int M;
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
        if (!fg6.a0 && drawable != null) {
            M = ul.M(58.0f);
        } else {
            M = ul.M(23.0f);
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
            int M2 = ul.M(48.0f);
            int i2 = svb.i6;
            nvb nvbVar = this.n;
            kg0 h0 = svb.h0(M2, 0, svb.w0(i2, nvbVar));
            mwb M3 = qwb.M(i2);
            imageView.setBackground(h0);
            qwb.j(imageView, h0, null, M3, nvbVar);
            imageView.setImportantForAccessibility(1);
        }
        int M4 = ul.M(23.0f);
        if (drawable != null) {
            i = ul.M(48.0f);
        }
        int i3 = M4 + i;
        boolean z2 = fg6.a0;
        hxa hxaVar = this.a;
        if (z2) {
            ((ViewGroup.MarginLayoutParams) hxaVar.getLayoutParams()).leftMargin = i3;
        } else {
            ((ViewGroup.MarginLayoutParams) hxaVar.getLayoutParams()).rightMargin = i3;
        }
        hxaVar.requestLayout();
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
        tsb tsbVar = this.c;
        tsbVar.setVisibility(0);
        tsbVar.setText(str2);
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
            nvb nvbVar = this.n;
            if (nvbVar != null) {
                paint = nvbVar.e("paintDivider");
            } else {
                paint = svb.j0;
            }
            if (paint == null) {
                paint = svb.j0;
            }
            Paint paint2 = paint;
            if (fg6.a0) {
                M = 0.0f;
            } else {
                M = ul.M(20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (fg6.a0) {
                i = ul.M(20.0f);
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
            i2 = View.MeasureSpec.makeMeasureSpec(ul.M(60.0f) + (this.e ? 1 : 0), 1073741824);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        tsb tsbVar = this.b;
        ClickableSpan b = tsbVar.b(((int) motionEvent.getX()) - tsbVar.getLeft(), ((int) motionEvent.getY()) - tsbVar.getTop());
        boolean z2 = false;
        if (b != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            hxa hxaVar = this.a;
            if (hxaVar.a(((int) motionEvent.getX()) - hxaVar.getLeft(), ((int) motionEvent.getY()) - hxaVar.getTop()) != null) {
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
        int i = svb.Xc;
        nvb nvbVar = this.n;
        int a = a(svb.w0(i, nvbVar));
        hxa hxaVar = this.a;
        hxaVar.setLinkTextColor(a);
        hxaVar.setTextColor(svb.w0(svb.G6, nvbVar));
        hxaVar.invalidate();
        int a2 = a(svb.w0(i, nvbVar));
        tsb tsbVar = this.b;
        tsbVar.setLinkTextColor(a2);
        int i2 = svb.z6;
        tsbVar.setTextColor(svb.w0(i2, nvbVar));
        this.c.setTextColor(svb.w0(i2, nvbVar));
        tsbVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public usb(nvb nvbVar, Context context, boolean z) {
        this(23, nvbVar, context, z, false);
    }
}
