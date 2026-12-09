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
public class qtb extends FrameLayout implements fwb {
    public final dya a;
    public final ptb b;
    public final ptb c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final iwb n;

    public qtb(int i, iwb iwbVar, Context context, boolean z, boolean z2) {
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
        this.n = iwbVar;
        if (!z && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.h = z3;
        dya dyaVar = new dya(iwbVar, context, true);
        this.a = dyaVar;
        dyaVar.setOnLinkLongPressListener(new hc6(this) {
            public final qtb b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                qtb qtbVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                qtbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(qtbVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                qtbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(qtbVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                qtbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(qtbVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        dyaVar.setTextSize(1, 16.0f);
        if (kh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        dyaVar.setGravity(i2);
        if (z) {
            setMinimumHeight(bm.M(60.0f));
        } else {
            dyaVar.setLines(1);
            dyaVar.setMaxLines(1);
            dyaVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        dyaVar.setEllipsize(truncateAt);
        dyaVar.setImportantForAccessibility(2);
        dyaVar.setPadding(bm.M(6.0f), bm.M(2.0f), bm.M(6.0f), bm.M(5.0f));
        if (kh6.a0) {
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
        addView(dyaVar, k1f.d(-2, -2.0f, i3, f2, 6.0f, f2, f));
        ptb ptbVar = new ptb(this, context, iwbVar, (byte) 0);
        this.b = ptbVar;
        ptbVar.setOnLinkLongPressListener(new hc6(this) {
            public final qtb b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                qtb qtbVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                qtbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(qtbVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                qtbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(qtbVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                qtbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(qtbVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        if (z2) {
            setMinimumHeight(bm.M(60.0f));
        } else {
            ptbVar.setLines(1);
            ptbVar.setSingleLine(true);
        }
        ptbVar.setTextSize(1, 13.0f);
        if (kh6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        ptbVar.setGravity(i4);
        ptbVar.setImportantForAccessibility(2);
        ptbVar.setEllipsize(truncateAt);
        ptbVar.setPadding(0, bm.M(1.0f), 0, bm.M(6.0f));
        boolean z4 = kh6.a0;
        if (z) {
            if (z4) {
                i9 = 5;
            } else {
                i9 = 3;
            }
            int i10 = i9 | 80;
            float f3 = i;
            addView(ptbVar, k1f.d(-1, -2.0f, i10, f3, 32.0f, f3, 4.0f));
        } else {
            if (z4) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            float f4 = i;
            addView(ptbVar, k1f.d(-1, -2.0f, i5, f4, 32.0f, f4, 4.0f));
        }
        ptb ptbVar2 = new ptb(this, context, iwbVar, (byte) 1);
        this.c = ptbVar2;
        ptbVar2.setOnLinkLongPressListener(new hc6(this) {
            public final qtb b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                qtb qtbVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                qtbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(qtbVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                qtbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(qtbVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                qtbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(qtbVar.b);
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
            ptbVar2.setLines(1);
            ptbVar2.setSingleLine(true);
        }
        ptbVar2.setTextSize(1, 13.0f);
        if (kh6.a0) {
            i6 = 3;
        } else {
            i6 = 5;
        }
        ptbVar2.setGravity(i6);
        ptbVar2.setImportantForAccessibility(2);
        ptbVar2.setEllipsize(truncateAt);
        ptbVar2.setPadding(0, bm.M(1.0f), 0, bm.M(6.0f));
        boolean z5 = kh6.a0;
        if (z) {
            if (z5) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            float f5 = i;
            addView(ptbVar2, k1f.d(-1, -2.0f, i8 | 80, f5, 32.0f, f5, 4.0f));
        } else {
            if (z5) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            float f6 = i;
            addView(ptbVar2, k1f.d(-1, -2.0f, i7, f6, 32.0f, f6, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, k1f.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        int M;
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
        if (!kh6.a0 && drawable != null) {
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
            int i2 = nwb.i6;
            iwb iwbVar = this.n;
            pg0 h0 = nwb.h0(M2, 0, nwb.w0(i2, iwbVar));
            hxb M3 = lxb.M(i2);
            imageView.setBackground(h0);
            lxb.j(imageView, h0, null, M3, iwbVar);
            imageView.setImportantForAccessibility(1);
        }
        int M4 = bm.M(23.0f);
        if (drawable != null) {
            i = bm.M(48.0f);
        }
        int i3 = M4 + i;
        boolean z2 = kh6.a0;
        dya dyaVar = this.a;
        if (z2) {
            ((ViewGroup.MarginLayoutParams) dyaVar.getLayoutParams()).leftMargin = i3;
        } else {
            ((ViewGroup.MarginLayoutParams) dyaVar.getLayoutParams()).rightMargin = i3;
        }
        dyaVar.requestLayout();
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
        ptb ptbVar = this.c;
        ptbVar.setVisibility(0);
        ptbVar.setText(str2);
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
            iwb iwbVar = this.n;
            if (iwbVar != null) {
                paint = iwbVar.e("paintDivider");
            } else {
                paint = nwb.j0;
            }
            if (paint == null) {
                paint = nwb.j0;
            }
            Paint paint2 = paint;
            if (kh6.a0) {
                M = 0.0f;
            } else {
                M = bm.M(20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (kh6.a0) {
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
        ptb ptbVar = this.b;
        ClickableSpan b = ptbVar.b(((int) motionEvent.getX()) - ptbVar.getLeft(), ((int) motionEvent.getY()) - ptbVar.getTop());
        boolean z2 = false;
        if (b != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            dya dyaVar = this.a;
            if (dyaVar.a(((int) motionEvent.getX()) - dyaVar.getLeft(), ((int) motionEvent.getY()) - dyaVar.getTop()) != null) {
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
        int i = nwb.Xc;
        iwb iwbVar = this.n;
        int a = a(nwb.w0(i, iwbVar));
        dya dyaVar = this.a;
        dyaVar.setLinkTextColor(a);
        dyaVar.setTextColor(nwb.w0(nwb.G6, iwbVar));
        dyaVar.invalidate();
        int a2 = a(nwb.w0(i, iwbVar));
        ptb ptbVar = this.b;
        ptbVar.setLinkTextColor(a2);
        int i2 = nwb.z6;
        ptbVar.setTextColor(nwb.w0(i2, iwbVar));
        this.c.setTextColor(nwb.w0(i2, iwbVar));
        ptbVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public qtb(iwb iwbVar, Context context, boolean z) {
        this(23, iwbVar, context, z, false);
    }
}
