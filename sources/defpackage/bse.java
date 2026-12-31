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
public class bse extends FrameLayout implements tue {
    public final ysa a;
    public final ase b;
    public final ase c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final wue n;

    public bse(int i, wue wueVar, Context context, boolean z, boolean z2) {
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
        this.n = wueVar;
        if (!z && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.h = z3;
        ysa ysaVar = new ysa(wueVar, context, true);
        this.a = ysaVar;
        ysaVar.setOnLinkLongPressListener(new z96(this) {
            public final bse b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                bse bseVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                bseVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(bseVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                bseVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(bseVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                bseVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(bseVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        ysaVar.setTextSize(1, 16.0f);
        if (rf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        ysaVar.setGravity(i2);
        if (z) {
            setMinimumHeight(pm.M(60.0f));
        } else {
            ysaVar.setLines(1);
            ysaVar.setMaxLines(1);
            ysaVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        ysaVar.setEllipsize(truncateAt);
        ysaVar.setImportantForAccessibility(2);
        ysaVar.setPadding(pm.M(6.0f), pm.M(2.0f), pm.M(6.0f), pm.M(5.0f));
        if (rf6.a0) {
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
        addView(ysaVar, g2i.d(-2, -2.0f, i3, f2, 6.0f, f2, f));
        ase aseVar = new ase(this, context, wueVar, (byte) 0);
        this.b = aseVar;
        aseVar.setOnLinkLongPressListener(new z96(this) {
            public final bse b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                bse bseVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                bseVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(bseVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                bseVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(bseVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                bseVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(bseVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        if (z2) {
            setMinimumHeight(pm.M(60.0f));
        } else {
            aseVar.setLines(1);
            aseVar.setSingleLine(true);
        }
        aseVar.setTextSize(1, 13.0f);
        if (rf6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        aseVar.setGravity(i4);
        aseVar.setImportantForAccessibility(2);
        aseVar.setEllipsize(truncateAt);
        aseVar.setPadding(0, pm.M(1.0f), 0, pm.M(6.0f));
        boolean z4 = rf6.a0;
        if (z) {
            if (z4) {
                i9 = 5;
            } else {
                i9 = 3;
            }
            int i10 = i9 | 80;
            float f3 = i;
            addView(aseVar, g2i.d(-1, -2.0f, i10, f3, 32.0f, f3, 4.0f));
        } else {
            if (z4) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            float f4 = i;
            addView(aseVar, g2i.d(-1, -2.0f, i5, f4, 32.0f, f4, 4.0f));
        }
        ase aseVar2 = new ase(this, context, wueVar, (byte) 1);
        this.c = aseVar2;
        aseVar2.setOnLinkLongPressListener(new z96(this) {
            public final bse b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                bse bseVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                bseVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(bseVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                bseVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(bseVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                bseVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(bseVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        this.h = z3;
        if (z3) {
            setMinimumHeight(pm.M(60.0f));
        } else {
            aseVar2.setLines(1);
            aseVar2.setSingleLine(true);
        }
        aseVar2.setTextSize(1, 13.0f);
        if (rf6.a0) {
            i6 = 3;
        } else {
            i6 = 5;
        }
        aseVar2.setGravity(i6);
        aseVar2.setImportantForAccessibility(2);
        aseVar2.setEllipsize(truncateAt);
        aseVar2.setPadding(0, pm.M(1.0f), 0, pm.M(6.0f));
        boolean z5 = rf6.a0;
        if (z) {
            if (z5) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            float f5 = i;
            addView(aseVar2, g2i.d(-1, -2.0f, i8 | 80, f5, 32.0f, f5, 4.0f));
        } else {
            if (z5) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            float f6 = i;
            addView(aseVar2, g2i.d(-1, -2.0f, i7, f6, 32.0f, f6, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, g2i.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        int M;
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
        if (!rf6.a0 && drawable != null) {
            M = pm.M(58.0f);
        } else {
            M = pm.M(23.0f);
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
            int M2 = pm.M(48.0f);
            int i2 = ave.c6;
            wue wueVar = this.n;
            rq9 g0 = ave.g0(M2, 0, ave.u0(i2, wueVar));
            xve M3 = bwe.M(i2);
            imageView.setBackground(g0);
            bwe.j(imageView, g0, null, M3, wueVar);
            imageView.setImportantForAccessibility(1);
        }
        int M4 = pm.M(23.0f);
        if (drawable != null) {
            i = pm.M(48.0f);
        }
        int i3 = M4 + i;
        boolean z2 = rf6.a0;
        ysa ysaVar = this.a;
        if (z2) {
            ((ViewGroup.MarginLayoutParams) ysaVar.getLayoutParams()).leftMargin = i3;
        } else {
            ((ViewGroup.MarginLayoutParams) ysaVar.getLayoutParams()).rightMargin = i3;
        }
        ysaVar.requestLayout();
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
        ase aseVar = this.c;
        aseVar.setVisibility(0);
        aseVar.setText(str2);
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
            wue wueVar = this.n;
            if (wueVar != null) {
                paint = wueVar.c("paintDivider");
            } else {
                paint = ave.h0;
            }
            if (paint == null) {
                paint = ave.h0;
            }
            Paint paint2 = paint;
            if (rf6.a0) {
                M = 0.0f;
            } else {
                M = pm.M(20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (rf6.a0) {
                i = pm.M(20.0f);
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
            i2 = View.MeasureSpec.makeMeasureSpec(pm.M(60.0f) + (this.e ? 1 : 0), 1073741824);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        ase aseVar = this.b;
        ClickableSpan b = aseVar.b(((int) motionEvent.getX()) - aseVar.getLeft(), ((int) motionEvent.getY()) - aseVar.getTop());
        boolean z2 = false;
        if (b != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            ysa ysaVar = this.a;
            if (ysaVar.a(((int) motionEvent.getX()) - ysaVar.getLeft(), ((int) motionEvent.getY()) - ysaVar.getTop()) != null) {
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
        int i = ave.Rc;
        wue wueVar = this.n;
        int a = a(ave.u0(i, wueVar));
        ysa ysaVar = this.a;
        ysaVar.setLinkTextColor(a);
        ysaVar.setTextColor(ave.u0(ave.A6, wueVar));
        ysaVar.invalidate();
        int a2 = a(ave.u0(i, wueVar));
        ase aseVar = this.b;
        aseVar.setLinkTextColor(a2);
        int i2 = ave.t6;
        aseVar.setTextColor(ave.u0(i2, wueVar));
        this.c.setTextColor(ave.u0(i2, wueVar));
        aseVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public bse(wue wueVar, Context context, boolean z) {
        this(23, wueVar, context, z, false);
    }
}
