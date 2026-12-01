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
public class hqb extends FrameLayout implements xsb {
    public final sua a;
    public final gqb b;
    public final gqb c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final atb n;

    public hqb(int i, atb atbVar, Context context, boolean z, boolean z2) {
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
        this.n = atbVar;
        if (!z && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.h = z3;
        sua suaVar = new sua(atbVar, context, true);
        this.a = suaVar;
        suaVar.setOnLinkLongPressListener(new s96(this) {
            public final hqb b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                hqb hqbVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                hqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(hqbVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                hqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(hqbVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                hqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(hqbVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        suaVar.setTextSize(1, 16.0f);
        if (ue6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        suaVar.setGravity(i2);
        if (z) {
            setMinimumHeight(gl.M(60.0f));
        } else {
            suaVar.setLines(1);
            suaVar.setMaxLines(1);
            suaVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        suaVar.setEllipsize(truncateAt);
        suaVar.setImportantForAccessibility(2);
        suaVar.setPadding(gl.M(6.0f), gl.M(2.0f), gl.M(6.0f), gl.M(5.0f));
        if (ue6.a0) {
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
        addView(suaVar, vxe.d(-2, -2.0f, i3, f2, 6.0f, f2, f));
        gqb gqbVar = new gqb(this, context, atbVar, (byte) 0);
        this.b = gqbVar;
        gqbVar.setOnLinkLongPressListener(new s96(this) {
            public final hqb b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                hqb hqbVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                hqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(hqbVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                hqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(hqbVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                hqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(hqbVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        if (z2) {
            setMinimumHeight(gl.M(60.0f));
        } else {
            gqbVar.setLines(1);
            gqbVar.setSingleLine(true);
        }
        gqbVar.setTextSize(1, 13.0f);
        if (ue6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        gqbVar.setGravity(i4);
        gqbVar.setImportantForAccessibility(2);
        gqbVar.setEllipsize(truncateAt);
        gqbVar.setPadding(0, gl.M(1.0f), 0, gl.M(6.0f));
        boolean z4 = ue6.a0;
        if (z) {
            if (z4) {
                i9 = 5;
            } else {
                i9 = 3;
            }
            int i10 = i9 | 80;
            float f3 = i;
            addView(gqbVar, vxe.d(-1, -2.0f, i10, f3, 32.0f, f3, 4.0f));
        } else {
            if (z4) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            float f4 = i;
            addView(gqbVar, vxe.d(-1, -2.0f, i5, f4, 32.0f, f4, 4.0f));
        }
        gqb gqbVar2 = new gqb(this, context, atbVar, (byte) 1);
        this.c = gqbVar2;
        gqbVar2.setOnLinkLongPressListener(new s96(this) {
            public final hqb b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                hqb hqbVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                hqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(hqbVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                hqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(hqbVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                hqbVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(hqbVar.b);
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
            gqbVar2.setLines(1);
            gqbVar2.setSingleLine(true);
        }
        gqbVar2.setTextSize(1, 13.0f);
        if (ue6.a0) {
            i6 = 3;
        } else {
            i6 = 5;
        }
        gqbVar2.setGravity(i6);
        gqbVar2.setImportantForAccessibility(2);
        gqbVar2.setEllipsize(truncateAt);
        gqbVar2.setPadding(0, gl.M(1.0f), 0, gl.M(6.0f));
        boolean z5 = ue6.a0;
        if (z) {
            if (z5) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            float f5 = i;
            addView(gqbVar2, vxe.d(-1, -2.0f, i8 | 80, f5, 32.0f, f5, 4.0f));
        } else {
            if (z5) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            float f6 = i;
            addView(gqbVar2, vxe.d(-1, -2.0f, i7, f6, 32.0f, f6, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, vxe.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        int M;
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
        if (!ue6.a0 && drawable != null) {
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
            int i2 = etb.i6;
            atb atbVar = this.n;
            rf0 h0 = etb.h0(M2, 0, etb.v0(i2, atbVar));
            ytb M3 = cub.M(i2);
            imageView.setBackground(h0);
            cub.j(imageView, h0, null, M3, atbVar);
            imageView.setImportantForAccessibility(1);
        }
        int M4 = gl.M(23.0f);
        if (drawable != null) {
            i = gl.M(48.0f);
        }
        int i3 = M4 + i;
        boolean z2 = ue6.a0;
        sua suaVar = this.a;
        if (z2) {
            ((ViewGroup.MarginLayoutParams) suaVar.getLayoutParams()).leftMargin = i3;
        } else {
            ((ViewGroup.MarginLayoutParams) suaVar.getLayoutParams()).rightMargin = i3;
        }
        suaVar.requestLayout();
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
        gqb gqbVar = this.c;
        gqbVar.setVisibility(0);
        gqbVar.setText(str2);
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
            atb atbVar = this.n;
            if (atbVar != null) {
                paint = atbVar.e("paintDivider");
            } else {
                paint = etb.j0;
            }
            if (paint == null) {
                paint = etb.j0;
            }
            Paint paint2 = paint;
            if (ue6.a0) {
                M = 0.0f;
            } else {
                M = gl.M(20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ue6.a0) {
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
        gqb gqbVar = this.b;
        ClickableSpan b = gqbVar.b(((int) motionEvent.getX()) - gqbVar.getLeft(), ((int) motionEvent.getY()) - gqbVar.getTop());
        boolean z2 = false;
        if (b != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            sua suaVar = this.a;
            if (suaVar.a(((int) motionEvent.getX()) - suaVar.getLeft(), ((int) motionEvent.getY()) - suaVar.getTop()) != null) {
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
        int i = etb.Xc;
        atb atbVar = this.n;
        int a = a(etb.v0(i, atbVar));
        sua suaVar = this.a;
        suaVar.setLinkTextColor(a);
        suaVar.setTextColor(etb.v0(etb.G6, atbVar));
        suaVar.invalidate();
        int a2 = a(etb.v0(i, atbVar));
        gqb gqbVar = this.b;
        gqbVar.setLinkTextColor(a2);
        int i2 = etb.z6;
        gqbVar.setTextColor(etb.v0(i2, atbVar));
        this.c.setTextColor(etb.v0(i2, atbVar));
        gqbVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public hqb(atb atbVar, Context context, boolean z) {
        this(23, atbVar, context, z, false);
    }
}
