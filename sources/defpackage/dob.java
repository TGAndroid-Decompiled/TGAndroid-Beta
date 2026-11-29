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
public class dob extends FrameLayout implements tqb {
    public final osa a;
    public final cob b;
    public final cob c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public final boolean h;
    public final wqb n;

    public dob(int i, wqb wqbVar, Context context, boolean z, boolean z2) {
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
        this.n = wqbVar;
        if (!z && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.h = z3;
        osa osaVar = new osa(wqbVar, context, true);
        this.a = osaVar;
        osaVar.setOnLinkLongPressListener(new m86(this) {
            public final dob b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                dob dobVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                dobVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(dobVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                dobVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(dobVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                dobVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(dobVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        osaVar.setTextSize(1, 16.0f);
        if (nd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        osaVar.setGravity(i2);
        if (z) {
            setMinimumHeight(hm.L(60.0f));
        } else {
            osaVar.setLines(1);
            osaVar.setMaxLines(1);
            osaVar.setSingleLine(true);
        }
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        osaVar.setEllipsize(truncateAt);
        osaVar.setImportantForAccessibility(2);
        osaVar.setPadding(hm.L(6.0f), hm.L(2.0f), hm.L(6.0f), hm.L(5.0f));
        if (nd6.a0) {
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
        addView(osaVar, dve.d(-2, -2.0f, i3, f2, 6.0f, f2, f));
        cob cobVar = new cob(this, context, wqbVar, (byte) 0);
        this.b = cobVar;
        cobVar.setOnLinkLongPressListener(new m86(this) {
            public final dob b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                dob dobVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                dobVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(dobVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                dobVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(dobVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                dobVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(dobVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        if (z2) {
            setMinimumHeight(hm.L(60.0f));
        } else {
            cobVar.setLines(1);
            cobVar.setSingleLine(true);
        }
        cobVar.setTextSize(1, 13.0f);
        if (nd6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        cobVar.setGravity(i4);
        cobVar.setImportantForAccessibility(2);
        cobVar.setEllipsize(truncateAt);
        cobVar.setPadding(0, hm.L(1.0f), 0, hm.L(6.0f));
        boolean z4 = nd6.a0;
        if (z) {
            if (z4) {
                i9 = 5;
            } else {
                i9 = 3;
            }
            int i10 = i9 | 80;
            float f3 = i;
            addView(cobVar, dve.d(-1, -2.0f, i10, f3, 32.0f, f3, 4.0f));
        } else {
            if (z4) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            float f4 = i;
            addView(cobVar, dve.d(-1, -2.0f, i5, f4, 32.0f, f4, 4.0f));
        }
        cob cobVar2 = new cob(this, context, wqbVar, (byte) 1);
        this.c = cobVar2;
        cobVar2.setOnLinkLongPressListener(new m86(this) {
            public final dob b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                byte b = r2;
                dob dobVar = this.b;
                switch (b) {
                    case 0:
                        if (clickableSpan != null) {
                            try {
                                dobVar.performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                            clickableSpan.onClick(dobVar.a);
                            return;
                        }
                        return;
                    case 1:
                        if (clickableSpan != null) {
                            try {
                                dobVar.performHapticFeedback(0, 1);
                            } catch (Exception unused2) {
                            }
                            clickableSpan.onClick(dobVar.b);
                            return;
                        }
                        return;
                    default:
                        if (clickableSpan != null) {
                            try {
                                dobVar.performHapticFeedback(0, 1);
                            } catch (Exception unused3) {
                            }
                            clickableSpan.onClick(dobVar.b);
                            return;
                        }
                        return;
                }
            }
        });
        this.h = z3;
        if (z3) {
            setMinimumHeight(hm.L(60.0f));
        } else {
            cobVar2.setLines(1);
            cobVar2.setSingleLine(true);
        }
        cobVar2.setTextSize(1, 13.0f);
        if (nd6.a0) {
            i6 = 3;
        } else {
            i6 = 5;
        }
        cobVar2.setGravity(i6);
        cobVar2.setImportantForAccessibility(2);
        cobVar2.setEllipsize(truncateAt);
        cobVar2.setPadding(0, hm.L(1.0f), 0, hm.L(6.0f));
        boolean z5 = nd6.a0;
        if (z) {
            if (z5) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            float f5 = i;
            addView(cobVar2, dve.d(-1, -2.0f, i8 | 80, f5, 32.0f, f5, 4.0f));
        } else {
            if (z5) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            float f6 = i;
            addView(cobVar2, dve.d(-1, -2.0f, i7, f6, 32.0f, f6, 4.0f));
        }
        updateColors();
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImportantForAccessibility(2);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, dve.i(48.0f, 48.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    public final void b(Drawable drawable, String str) {
        int L;
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
        if (!nd6.a0 && drawable != null) {
            L = hm.L(58.0f);
        } else {
            L = hm.L(23.0f);
        }
        marginLayoutParams.rightMargin = L;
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
            int L2 = hm.L(48.0f);
            int i2 = brb.i6;
            wqb wqbVar = this.n;
            hg0 h0 = brb.h0(L2, 0, brb.v0(i2, wqbVar));
            wrb M = asb.M(i2);
            imageView.setBackground(h0);
            asb.j(imageView, h0, null, M, wqbVar);
            imageView.setImportantForAccessibility(1);
        }
        int L3 = hm.L(23.0f);
        if (drawable != null) {
            i = hm.L(48.0f);
        }
        int i3 = L3 + i;
        boolean z2 = nd6.a0;
        osa osaVar = this.a;
        if (z2) {
            ((ViewGroup.MarginLayoutParams) osaVar.getLayoutParams()).leftMargin = i3;
        } else {
            ((ViewGroup.MarginLayoutParams) osaVar.getLayoutParams()).rightMargin = i3;
        }
        osaVar.requestLayout();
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
        cob cobVar = this.c;
        cobVar.setVisibility(0);
        cobVar.setText(str2);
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
        float L;
        int i;
        if (this.e) {
            wqb wqbVar = this.n;
            if (wqbVar != null) {
                paint = wqbVar.d("paintDivider");
            } else {
                paint = brb.j0;
            }
            if (paint == null) {
                paint = brb.j0;
            }
            Paint paint2 = paint;
            if (nd6.a0) {
                L = 0.0f;
            } else {
                L = hm.L(20.0f);
            }
            float f = L;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (nd6.a0) {
                i = hm.L(20.0f);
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
            i2 = View.MeasureSpec.makeMeasureSpec(hm.L(60.0f) + (this.e ? 1 : 0), 1073741824);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        cob cobVar = this.b;
        ClickableSpan b = cobVar.b(((int) motionEvent.getX()) - cobVar.getLeft(), ((int) motionEvent.getY()) - cobVar.getTop());
        boolean z2 = false;
        if (b != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            osa osaVar = this.a;
            if (osaVar.a(((int) motionEvent.getX()) - osaVar.getLeft(), ((int) motionEvent.getY()) - osaVar.getTop()) != null) {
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
        int i = brb.Xc;
        wqb wqbVar = this.n;
        int a = a(brb.v0(i, wqbVar));
        osa osaVar = this.a;
        osaVar.setLinkTextColor(a);
        osaVar.setTextColor(brb.v0(brb.G6, wqbVar));
        osaVar.invalidate();
        int a2 = a(brb.v0(i, wqbVar));
        cob cobVar = this.b;
        cobVar.setLinkTextColor(a2);
        int i2 = brb.z6;
        cobVar.setTextColor(brb.v0(i2, wqbVar));
        this.c.setTextColor(brb.v0(i2, wqbVar));
        cobVar.invalidate();
    }

    public int a(int i) {
        return i;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public dob(wqb wqbVar, Context context, boolean z) {
        this(23, wqbVar, context, z, false);
    }
}
