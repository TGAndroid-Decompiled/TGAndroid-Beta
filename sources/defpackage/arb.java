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
public class arb extends FrameLayout implements ptb {
    public final lva a;
    public final zqb b;
    public final zqb c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final stb n;

    public arb(int i, stb stbVar, Context context, boolean z, boolean z2) {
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
        this.n = stbVar;
        if (!z && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.h = z3;
        lva lvaVar = new lva(stbVar, context, true);
        this.a = lvaVar;
        lvaVar.setOnLinkLongPressListener(new na6(this) {
            public final arb b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                arb arbVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                arbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(arbVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                arbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(arbVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                arbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(arbVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        lvaVar.setTextSize(1, 16.0f);
        if (qf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        lvaVar.setGravity(i2);
        if (z) {
            setMinimumHeight(pl.M(60.0f));
        } else {
            lvaVar.setLines(1);
            lvaVar.setMaxLines(1);
            lvaVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        lvaVar.setEllipsize(truncateAt);
        lvaVar.setImportantForAccessibility(2);
        lvaVar.setPadding(pl.M(6.0f), pl.M(2.0f), pl.M(6.0f), pl.M(5.0f));
        if (qf6.a0) {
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
        addView(lvaVar, sye.d(-2, -2.0f, i3, f2, 6.0f, f2, f));
        zqb zqbVar = new zqb(this, context, stbVar, (byte) 0);
        this.b = zqbVar;
        zqbVar.setOnLinkLongPressListener(new na6(this) {
            public final arb b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                arb arbVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                arbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(arbVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                arbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(arbVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                arbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(arbVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        if (z2) {
            setMinimumHeight(pl.M(60.0f));
        } else {
            zqbVar.setLines(1);
            zqbVar.setSingleLine(true);
        }
        zqbVar.setTextSize(1, 13.0f);
        if (qf6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        zqbVar.setGravity(i4);
        zqbVar.setImportantForAccessibility(2);
        zqbVar.setEllipsize(truncateAt);
        zqbVar.setPadding(0, pl.M(1.0f), 0, pl.M(6.0f));
        boolean z4 = qf6.a0;
        if (z) {
            if (z4) {
                i9 = 5;
            } else {
                i9 = 3;
            }
            int i10 = i9 | 80;
            float f3 = i;
            addView(zqbVar, sye.d(-1, -2.0f, i10, f3, 32.0f, f3, 4.0f));
        } else {
            if (z4) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            float f4 = i;
            addView(zqbVar, sye.d(-1, -2.0f, i5, f4, 32.0f, f4, 4.0f));
        }
        zqb zqbVar2 = new zqb(this, context, stbVar, (byte) 1);
        this.c = zqbVar2;
        zqbVar2.setOnLinkLongPressListener(new na6(this) {
            public final arb b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                arb arbVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                arbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(arbVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                arbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(arbVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                arbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(arbVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        this.h = z3;
        if (z3) {
            setMinimumHeight(pl.M(60.0f));
        } else {
            zqbVar2.setLines(1);
            zqbVar2.setSingleLine(true);
        }
        zqbVar2.setTextSize(1, 13.0f);
        if (qf6.a0) {
            i6 = 3;
        } else {
            i6 = 5;
        }
        zqbVar2.setGravity(i6);
        zqbVar2.setImportantForAccessibility(2);
        zqbVar2.setEllipsize(truncateAt);
        zqbVar2.setPadding(0, pl.M(1.0f), 0, pl.M(6.0f));
        boolean z5 = qf6.a0;
        if (z) {
            if (z5) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            float f5 = i;
            addView(zqbVar2, sye.d(-1, -2.0f, i8 | 80, f5, 32.0f, f5, 4.0f));
        } else {
            if (z5) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            float f6 = i;
            addView(zqbVar2, sye.d(-1, -2.0f, i7, f6, 32.0f, f6, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, sye.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        int M;
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
        if (!qf6.a0 && drawable != null) {
            M = pl.M(58.0f);
        } else {
            M = pl.M(23.0f);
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
            int M2 = pl.M(48.0f);
            int i2 = wtb.i6;
            stb stbVar = this.n;
            fg0 h0 = wtb.h0(M2, 0, wtb.v0(i2, stbVar));
            qub M3 = uub.M(i2);
            imageView.setBackground(h0);
            uub.j(imageView, h0, null, M3, stbVar);
            imageView.setImportantForAccessibility(1);
        }
        int M4 = pl.M(23.0f);
        if (drawable != null) {
            i = pl.M(48.0f);
        }
        int i3 = M4 + i;
        boolean z2 = qf6.a0;
        lva lvaVar = this.a;
        if (z2) {
            ((ViewGroup.MarginLayoutParams) lvaVar.getLayoutParams()).leftMargin = i3;
        } else {
            ((ViewGroup.MarginLayoutParams) lvaVar.getLayoutParams()).rightMargin = i3;
        }
        lvaVar.requestLayout();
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
        zqb zqbVar = this.c;
        zqbVar.setVisibility(0);
        zqbVar.setText(str2);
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
            stb stbVar = this.n;
            if (stbVar != null) {
                paint = stbVar.e("paintDivider");
            } else {
                paint = wtb.j0;
            }
            if (paint == null) {
                paint = wtb.j0;
            }
            Paint paint2 = paint;
            if (qf6.a0) {
                M = 0.0f;
            } else {
                M = pl.M(20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (qf6.a0) {
                i = pl.M(20.0f);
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
            i2 = View.MeasureSpec.makeMeasureSpec(pl.M(60.0f) + (this.e ? 1 : 0), 1073741824);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        zqb zqbVar = this.b;
        ClickableSpan b = zqbVar.b(((int) motionEvent.getX()) - zqbVar.getLeft(), ((int) motionEvent.getY()) - zqbVar.getTop());
        boolean z2 = false;
        if (b != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            lva lvaVar = this.a;
            if (lvaVar.a(((int) motionEvent.getX()) - lvaVar.getLeft(), ((int) motionEvent.getY()) - lvaVar.getTop()) != null) {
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
        int i = wtb.Xc;
        stb stbVar = this.n;
        int a = a(wtb.v0(i, stbVar));
        lva lvaVar = this.a;
        lvaVar.setLinkTextColor(a);
        lvaVar.setTextColor(wtb.v0(wtb.G6, stbVar));
        lvaVar.invalidate();
        int a2 = a(wtb.v0(i, stbVar));
        zqb zqbVar = this.b;
        zqbVar.setLinkTextColor(a2);
        int i2 = wtb.z6;
        zqbVar.setTextColor(wtb.v0(i2, stbVar));
        this.c.setTextColor(wtb.v0(i2, stbVar));
        zqbVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public arb(stb stbVar, Context context, boolean z) {
        this(23, stbVar, context, z, false);
    }
}
