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
public class fqb extends FrameLayout implements vsb {
    public final rua a;
    public final eqb b;
    public final eqb c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final ysb n;

    public fqb(int i, ysb ysbVar, Context context, boolean z, boolean z2) {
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
        this.n = ysbVar;
        if (!z && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.h = z3;
        rua ruaVar = new rua(ysbVar, context, true);
        this.a = ruaVar;
        ruaVar.setOnLinkLongPressListener(new s96(this) {
            public final fqb b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                fqb fqbVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                fqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(fqbVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                fqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(fqbVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                fqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(fqbVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        ruaVar.setTextSize(1, 16.0f);
        if (ve6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        ruaVar.setGravity(i2);
        if (z) {
            setMinimumHeight(gl.M(60.0f));
        } else {
            ruaVar.setLines(1);
            ruaVar.setMaxLines(1);
            ruaVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        ruaVar.setEllipsize(truncateAt);
        ruaVar.setImportantForAccessibility(2);
        ruaVar.setPadding(gl.M(6.0f), gl.M(2.0f), gl.M(6.0f), gl.M(5.0f));
        if (ve6.a0) {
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
        addView(ruaVar, uxe.d(-2, -2.0f, i3, f2, 6.0f, f2, f));
        eqb eqbVar = new eqb(this, context, ysbVar, (byte) 0);
        this.b = eqbVar;
        eqbVar.setOnLinkLongPressListener(new s96(this) {
            public final fqb b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                fqb fqbVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                fqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(fqbVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                fqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(fqbVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                fqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(fqbVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        if (z2) {
            setMinimumHeight(gl.M(60.0f));
        } else {
            eqbVar.setLines(1);
            eqbVar.setSingleLine(true);
        }
        eqbVar.setTextSize(1, 13.0f);
        if (ve6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        eqbVar.setGravity(i4);
        eqbVar.setImportantForAccessibility(2);
        eqbVar.setEllipsize(truncateAt);
        eqbVar.setPadding(0, gl.M(1.0f), 0, gl.M(6.0f));
        boolean z4 = ve6.a0;
        if (z) {
            if (z4) {
                i9 = 5;
            } else {
                i9 = 3;
            }
            int i10 = i9 | 80;
            float f3 = i;
            addView(eqbVar, uxe.d(-1, -2.0f, i10, f3, 32.0f, f3, 4.0f));
        } else {
            if (z4) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            float f4 = i;
            addView(eqbVar, uxe.d(-1, -2.0f, i5, f4, 32.0f, f4, 4.0f));
        }
        eqb eqbVar2 = new eqb(this, context, ysbVar, (byte) 1);
        this.c = eqbVar2;
        eqbVar2.setOnLinkLongPressListener(new s96(this) {
            public final fqb b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                fqb fqbVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                fqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(fqbVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                fqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(fqbVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                fqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(fqbVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        this.h = z3;
        if (z3) {
            setMinimumHeight(gl.M(60.0f));
        } else {
            eqbVar2.setLines(1);
            eqbVar2.setSingleLine(true);
        }
        eqbVar2.setTextSize(1, 13.0f);
        if (ve6.a0) {
            i6 = 3;
        } else {
            i6 = 5;
        }
        eqbVar2.setGravity(i6);
        eqbVar2.setImportantForAccessibility(2);
        eqbVar2.setEllipsize(truncateAt);
        eqbVar2.setPadding(0, gl.M(1.0f), 0, gl.M(6.0f));
        boolean z5 = ve6.a0;
        if (z) {
            if (z5) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            float f5 = i;
            addView(eqbVar2, uxe.d(-1, -2.0f, i8 | 80, f5, 32.0f, f5, 4.0f));
        } else {
            if (z5) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            float f6 = i;
            addView(eqbVar2, uxe.d(-1, -2.0f, i7, f6, 32.0f, f6, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, uxe.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        int M;
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
        if (!ve6.a0 && drawable != null) {
            M = gl.M(58.0f);
        } else {
            M = gl.M(23.0f);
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
            int M2 = gl.M(48.0f);
            int i2 = ctb.i6;
            ysb ysbVar = this.n;
            rf0 h0 = ctb.h0(M2, 0, ctb.v0(i2, ysbVar));
            wtb M3 = aub.M(i2);
            imageView.setBackground(h0);
            aub.j(imageView, h0, null, M3, ysbVar);
            imageView.setImportantForAccessibility(1);
        }
        int M4 = gl.M(23.0f);
        if (drawable != null) {
            i = gl.M(48.0f);
        }
        int i3 = M4 + i;
        boolean z2 = ve6.a0;
        rua ruaVar = this.a;
        if (z2) {
            ((ViewGroup.MarginLayoutParams) ruaVar.getLayoutParams()).leftMargin = i3;
        } else {
            ((ViewGroup.MarginLayoutParams) ruaVar.getLayoutParams()).rightMargin = i3;
        }
        ruaVar.requestLayout();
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
        eqb eqbVar = this.c;
        eqbVar.setVisibility(0);
        eqbVar.setText(str2);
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
            ysb ysbVar = this.n;
            if (ysbVar != null) {
                paint = ysbVar.e("paintDivider");
            } else {
                paint = ctb.j0;
            }
            if (paint == null) {
                paint = ctb.j0;
            }
            Paint paint2 = paint;
            if (ve6.a0) {
                M = 0.0f;
            } else {
                M = gl.M(20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ve6.a0) {
                i = gl.M(20.0f);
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
            i2 = View.MeasureSpec.makeMeasureSpec(gl.M(60.0f) + (this.e ? 1 : 0), 1073741824);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        eqb eqbVar = this.b;
        ClickableSpan b = eqbVar.b(((int) motionEvent.getX()) - eqbVar.getLeft(), ((int) motionEvent.getY()) - eqbVar.getTop());
        boolean z2 = false;
        if (b != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            rua ruaVar = this.a;
            if (ruaVar.a(((int) motionEvent.getX()) - ruaVar.getLeft(), ((int) motionEvent.getY()) - ruaVar.getTop()) != null) {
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
        int i = ctb.Xc;
        ysb ysbVar = this.n;
        int a = a(ctb.v0(i, ysbVar));
        rua ruaVar = this.a;
        ruaVar.setLinkTextColor(a);
        ruaVar.setTextColor(ctb.v0(ctb.G6, ysbVar));
        ruaVar.invalidate();
        int a2 = a(ctb.v0(i, ysbVar));
        eqb eqbVar = this.b;
        eqbVar.setLinkTextColor(a2);
        int i2 = ctb.z6;
        eqbVar.setTextColor(ctb.v0(i2, ysbVar));
        this.c.setTextColor(ctb.v0(i2, ysbVar));
        eqbVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public fqb(ysb ysbVar, Context context, boolean z) {
        this(23, ysbVar, context, z, false);
    }
}
