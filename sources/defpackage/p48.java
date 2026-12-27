package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.Components.Switch;
public class p48 extends FrameLayout {
    public final TextView a;
    public final ip b;
    public final TextView c;
    public final ImageView d;
    public final o48 e;
    public boolean f;
    public boolean h;
    public boolean n;
    public final byte r;
    public boolean s;

    public p48(int i, int i2, krd krdVar, Context context, boolean z) {
        super(context);
        int i3;
        int i4;
        int i5;
        float f;
        float f2;
        int i6;
        int i7;
        int i8;
        float f3;
        int i9;
        float f4;
        int i10;
        int i11;
        int i12;
        float f5;
        float f6;
        int i13;
        int i14;
        int i15;
        this.h = true;
        setWillNotDraw(false);
        this.r = i2;
        if (z) {
            ImageView imageView = new ImageView(context);
            this.d = imageView;
            imageView.setFocusable(false);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            if (qo6.a0) {
                i15 = 5;
            } else {
                i15 = 3;
            }
            addView(imageView, tzg.d(48, 48.0f, i15 | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        }
        TextView textView = new TextView(context);
        this.a = textView;
        qsd.X(textView, ord.A6, krdVar);
        g19.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        if (qo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView.setGravity(i3 | 16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        boolean z2 = qo6.a0;
        if (z2) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        int i16 = i4 | 48;
        if (z2) {
            f = 80.0f;
        } else {
            if (z) {
                i5 = 64;
            } else {
                i5 = i;
            }
            f = i5;
        }
        int i17 = (i2 - 70) / 2;
        float f7 = i17 + 13;
        if (z2) {
            if (z) {
                i14 = 64;
            } else {
                i14 = i;
            }
            f2 = i14;
        } else {
            f2 = 80.0f;
        }
        addView(textView, tzg.d(-1, -2.0f, i16, f, f7, f2, 0.0f));
        ip ipVar = new ip(context, false, false, false);
        this.b = ipVar;
        ipVar.b(0.55f, 320L, d93.h);
        int i18 = ord.t6;
        qsd.U(ipVar, i18, krdVar);
        ipVar.setTextSize(an.M(13.0f));
        if (qo6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        ipVar.setGravity(i6);
        ipVar.setPadding(0, 0, 0, 0);
        ipVar.setEllipsizeByGradient(true);
        boolean z3 = qo6.a0;
        if (z3) {
            i7 = 5;
        } else {
            i7 = 3;
        }
        int i19 = i7 | 48;
        if (z3) {
            f3 = 80.0f;
        } else {
            if (z) {
                i8 = 64;
            } else {
                i8 = i;
            }
            f3 = i8;
        }
        if (z) {
            i9 = 2;
        } else {
            i9 = 0;
        }
        float f8 = (29 - i9) + i17;
        if (z3) {
            if (z) {
                i13 = 64;
            } else {
                i13 = i;
            }
            f4 = i13;
        } else {
            f4 = 80.0f;
        }
        addView(ipVar, tzg.d(-1, -2.0f, i19, f3, f8, f4, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        qsd.X(textView2, i18, krdVar);
        textView2.setTextSize(1, 13.0f);
        if (qo6.a0) {
            i10 = 5;
        } else {
            i10 = 3;
        }
        textView2.setGravity(i10);
        textView2.setLines(0);
        textView2.setMaxLines(0);
        textView2.setSingleLine(false);
        textView2.setEllipsize(null);
        textView2.setPadding(0, 0, 0, 0);
        textView2.setVisibility(8);
        boolean z4 = qo6.a0;
        if (z4) {
            i11 = 5;
        } else {
            i11 = 3;
        }
        int i20 = i11 | 48;
        if (z4) {
            f5 = 80.0f;
        } else {
            if (z) {
                i12 = 64;
            } else {
                i12 = i;
            }
            f5 = i12;
        }
        float f9 = (38 - (z ? 2 : 0)) + i17;
        if (z4) {
            f6 = z ? 64 : i;
        } else {
            f6 = 80.0f;
        }
        addView(textView2, tzg.d(-2, -2.0f, i20, f5, f9, f6, 0.0f));
        o48 o48Var = new o48(this, context, krdVar);
        this.e = o48Var;
        int i21 = ord.G6;
        int i22 = ord.H6;
        int i23 = ord.X5;
        o48Var.d(i21, i22, i23, i23);
        addView(o48Var, tzg.d(37, 40.0f, (qo6.a0 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        o48Var.setFocusable(false);
    }

    public final void b(CharSequence charSequence, CharSequence charSequence2, int i, boolean z, int i2, boolean z2, boolean z3, boolean z4) {
        this.a.setText(charSequence);
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setImageResource(i);
            qsd.s(imageView, ord.D5, null, PorterDuff.Mode.MULTIPLY);
        }
        boolean z5 = this.s;
        o48 o48Var = this.e;
        o48Var.b(i2, z, z5);
        setMultiline(z2);
        boolean z6 = this.n;
        ip ipVar = this.b;
        TextView textView = this.c;
        if (z6) {
            textView.setText(charSequence2);
        } else {
            ipVar.c(charSequence2, z4, true);
        }
        if (this.n) {
            ipVar = textView;
        }
        ipVar.setVisibility(0);
        o48Var.setContentDescription(charSequence);
        this.f = z3;
    }

    public Switch getCheckBox() {
        return this.e;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int z;
        int E;
        float f;
        float M;
        int i;
        if (this.f) {
            boolean z2 = qo6.a0;
            float f2 = 20.0f;
            ImageView imageView = this.d;
            if (z2) {
                M = 0.0f;
            } else {
                if (imageView != null) {
                    f = 64.0f;
                } else {
                    f = 20.0f;
                }
                M = an.M(f);
            }
            float f3 = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (qo6.a0) {
                if (imageView != null) {
                    f2 = 64.0f;
                }
                i = an.M(f2);
            } else {
                i = 0;
            }
            canvas.drawLine(f3, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, ord.h0);
        }
        if (this.h) {
            if (qo6.a0) {
                z = an.M(76.0f);
            } else {
                z = qz6.z(76.0f, getMeasuredWidth(), 1);
            }
            canvas.drawRect(z, g19.E(22.0f, getMeasuredHeight(), 2), z + 2, an.M(22.0f) + E, ord.h0);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        StringBuilder sb = new StringBuilder();
        sb.append(this.a.getText());
        if (this.n) {
            TextView textView = this.c;
            if (textView != null && !TextUtils.isEmpty(textView.getText())) {
                sb.append("\n");
                sb.append(textView.getText());
            }
        } else {
            ip ipVar = this.b;
            if (ipVar != null && !TextUtils.isEmpty(ipVar.getText())) {
                sb.append("\n");
                sb.append(ipVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(this.e.h);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.n) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), 0);
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(this.r), 1073741824));
        }
    }

    public void setAnimationsEnabled(boolean z) {
        this.s = z;
    }

    public void setChecked(boolean z) {
        this.e.c(z, true);
    }

    public void setDrawLine(boolean z) {
        this.h = z;
    }

    public void setMultiline(boolean z) {
        this.n = z;
        ip ipVar = this.b;
        TextView textView = this.c;
        if (z) {
            textView.setVisibility(0);
            ipVar.setVisibility(8);
            textView.setPadding(0, 0, 0, an.M(14.0f));
            return;
        }
        textView.setVisibility(8);
        ipVar.setVisibility(0);
        ipVar.setPadding(0, 0, 0, 0);
    }

    public void setValue(CharSequence charSequence) {
        if (this.n) {
            this.c.setText(charSequence);
        } else {
            this.b.c(charSequence, true, true);
        }
    }

    public int a(int i) {
        return i;
    }

    public p48(Context context) {
        this(21, 70, null, context, false);
    }
}
